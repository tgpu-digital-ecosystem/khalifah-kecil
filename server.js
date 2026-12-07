const path = require('node:path');
const { existsSync } = require('node:fs');
const express = require('express');

const app = express();
const directory = path.join(__dirname, 'dist');
if (!existsSync(path.join(directory, 'index.html'))) {
  throw new Error('Run npm run build before starting the static server');
}
app.disable('x-powered-by');
app.use((req, res, next) => {
  if (req.path === '/_headers') return res.sendStatus(404);
  res.set('X-Content-Type-Options', 'nosniff');
  next();
});
app.use(express.static(directory, { dotfiles: 'ignore' }));
app.use((_req, res) => res.sendStatus(404));

const port = Number(process.env.PORT) || 3000;
app.listen(port, '0.0.0.0', () => console.log(`Khalifah Kecil preview listening on port ${port}`));
