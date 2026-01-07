
async function convertTemp(){
  const value = parseFloat(document.getElementById('tValue').value);
  const from = document.getElementById('tFrom').value;
  const to = document.getElementById('tTo').value;
  const resp = await fetch('http://localhost:8080/api/temperature/convert?value='+value+'&from='+from+'&to='+to);
  const data = await resp.json();
  document.getElementById('tOut').textContent = JSON.stringify(data, null, 2);
}
async function binarySearch(){
  const arr = document.getElementById('bArr').value.split(',').map(x => parseInt(x.trim(),10));
  const target = parseInt(document.getElementById('bTarget').value,10);
  const resp = await fetch('http://localhost:8080/api/binary/search', {method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify({array: arr, target})});
  const data = await resp.json();
  document.getElementById('bOut').textContent = JSON.stringify(data, null, 2);
}
