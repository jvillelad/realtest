const express = require('express');
const axios = require('axios');
const { exec } = require('child_process');
const _ = require('lodash');
const app = express();

app.get('/search', (req, res) => {
  const id = req.query.id || '';
  const query = "SELECT * FROM users WHERE id = '" + id + "'";
  res.json({ query });
});

app.get('/fetch', async (req, res) => {
  const url = req.query.url;
  const result = await axios.get(url);
  res.json({ status: result.status });
});

app.get('/run', (req, res) => {
  const cmd = req.query.cmd || 'whoami';
  exec(cmd, (err, stdout) => {
    res.send(stdout || String(err));
  });
});

app.get('/merge', (req, res) => {
  const target = {};
  const source = JSON.parse(req.query.payload || '{}');
  res.json(_.merge(target, source));
});

app.listen(3000, () => console.log('lab node service listening'));
