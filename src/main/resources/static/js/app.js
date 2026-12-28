document.querySelectorAll('form[data-confirm]').forEach(f =>
  f.addEventListener('submit', e => { if (!confirm(f.dataset.confirm)) e.preventDefault(); }));

if (window.charts && window.Chart) {
  const draw = (id, type, data) => new Chart(document.getElementById(id), {
    type,
    data: { labels: Object.keys(data), datasets: [{ label: 'Students', data: Object.values(data),
      backgroundColor: ['#0f6e66', '#e2a72e', '#3d6f99', '#b4533c', '#6b7f86'] }] },
    options: type === 'bar' ? { scales: { y: { beginAtZero: true, ticks: { precision: 0 } } } } : {}
  });
  draw('dept', 'bar', window.charts.dept);
  draw('year', 'doughnut', window.charts.year);
}
