const { cpSync, mkdirSync, rmSync } = require('node:fs');
const { dirname, join, resolve } = require('node:path');

const root = resolve(__dirname, '..');
const out = join(root, 'dist');
const files = [
  'index.html', 'manifest.webmanifest', 'robots.txt', 'sitemap.xml', 'sw.js', '_headers',
  'khalifah-kecil-logo.png', 'apple-touch-icon.png', 'khalifah-icon-192.png', 'khalifah-icon-512.png',
  'TGPU Khalifah Kecil Digital Ecosystem.png', 'khalifah-i18n.js', 'kk-3d-characters.js',
  'kindness-missions.js', 'realworld.css', 'realworld-missions.js', 'realworld-platform.js',
  'tgpu-feedback.css', 'tgpu-feedback.js', 'vendor/three/three.module.js',
  'vendor/three/three.core.js', 'vendor/three/RoomEnvironment.js',
];
rmSync(out, { recursive: true, force: true });
for (const file of files) {
  const destination = join(out, file);
  mkdirSync(dirname(destination), { recursive: true });
  cpSync(join(root, file), destination);
}
console.log(`Packaged ${files.length} allowlisted public files.`);
