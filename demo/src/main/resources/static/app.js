const API_URL = 'http://localhost:8080/api/v1/pixels';
const GRID_SIZE = 20;

function buildGrid() {
    const board = document.getElementById('board');
    board.innerHTML = '';

    board.style.display = 'grid';
    board.style.gridTemplateColumns = `repeat(${GRID_SIZE}, 20px)`;
    board.style.gridTemplateRows = `repeat(${GRID_SIZE}, 20px)`;
    board.style.border = '1px solid #444';
    board.style.cursor = 'crosshair';

    for (let y = 0; y < GRID_SIZE; y++) {
        for (let x = 0; x < GRID_SIZE; x++) {
            const cell = document.createElement('div');
            cell.dataset.x = x;
            cell.dataset.y = y;
            cell.style.width = '20px';
            cell.style.height = '20px';
            cell.style.backgroundColor = '#ffffff';
            cell.style.border = '1px solid #ddd';
            cell.style.boxSizing = 'border-box';
            cell.addEventListener('click', onCellClick);
            board.appendChild(cell);
        }
    }
}

async function loadPixels() {
    const response = await fetch(API_URL);
    const pixels = await response.json();

    pixels.forEach(pixel => {
        const cell = document.querySelector(
            `[data-x="${pixel.x}"][data-y="${pixel.y}"]`
        );
        if (cell && pixel.color) {
            cell.style.backgroundColor = pixel.color;
        }
    });
}

async function onCellClick(e) {
    const x = parseInt(e.target.dataset.x);
    const y = parseInt(e.target.dataset.y);
    const color = document.getElementById('color').value;

    e.target.style.backgroundColor = color;

    await fetch(API_URL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ x, y, color })
    });
}

buildGrid();
loadPixels();