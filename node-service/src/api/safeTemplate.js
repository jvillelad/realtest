function renderSafe(userInput) {
  const escaped = String(userInput)
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;');
  return `<div>${escaped}</div>`;
}

module.exports = { renderSafe };
