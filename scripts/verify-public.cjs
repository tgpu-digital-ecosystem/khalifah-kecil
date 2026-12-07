const assert = require('node:assert/strict');
const { existsSync, readFileSync, readdirSync } = require('node:fs');
const vm = require('node:vm');
const { join } = require('node:path');
const out = join(__dirname, '..', 'dist');
const path = (name) => join(out, name);
const html = readFileSync(path('index.html'), 'utf8');
const manifest = JSON.parse(readFileSync(path('manifest.webmanifest'), 'utf8'));
const sw = readFileSync(path('sw.js'), 'utf8');
let shell;
vm.runInNewContext(sw + '\ncheck(SHELL);', { self: { addEventListener() {} }, check: (v) => { shell = v; } });
for (const file of shell) {
  assert.ok(existsSync(path(file === '/' ? 'index.html' : file.split('?')[0])), file);
}
for (const icon of manifest.icons) {
  const png = readFileSync(path(icon.src));
  assert.equal(icon.sizes, `${png.readUInt32BE(16)}x${png.readUInt32BE(20)}`);
}
assert.match(html, /apple-touch-icon\.png/);
for (const file of readdirSync(out, { recursive: true })) {
  assert.doesNotMatch(file, /aistudio|\.pdf$|\.lock$|\.git|^server\.js$|^package\.json$|^scripts|^public/i);
}
for (const match of html.matchAll(/<script\b[^>]*>([\s\S]*?)<\/script>/g)) {
  const js = match[1].trim();
  if (js && !js.startsWith('{')) new vm.Script(js);
}
console.log('Public bundle, offline shell, icon dimensions, and embedded JavaScript verified.');
