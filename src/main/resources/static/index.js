let counter = 0;
const btn = document.getElementById('counterBtn');
const output = document.getElementById('output');

btn.addEventListener('click', () => {
  counter++;
  output.value = `Button has been pressed ${counter} times`;
});

let socket;

const wsConnectBtn = document.getElementById('wsConnectBtn');

wsConnectBtn.addEventListener('click', () => {
  if (socket && socket.readyState === WebSocket.OPEN) {
    alert('Already connected WebSocket');
    return;
  }

  socket = new WebSocket('/ws/async');

  socket.onopen = () => {
    console.log('Opening WebSocket');
  };

  socket.onmessage = (event) => {
    output.value = event.data;
  };

  socket.onclose = () => {
    console.log('WebSocket closed');
  };

  socket.onerror = (error) => {
    console.error('Error on WebSocket:', error);
  };
});
