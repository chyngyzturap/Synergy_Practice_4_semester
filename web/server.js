// web/server.js
// Минимальное REST API для туров (без реальной базы данных)

const express = require('express');
const app = express();
app.use(express.json());

const tours = [
  { id: 1, title: "Экскурсия по горам", city: "Бишкек", price: 5000 },
  { id: 2, title: "Рафтинг по Чу", city: "Кара-Балта", price: 7000 }
];

// Получить все туры
app.get('/api/tours', (req, res) => {
  res.json(tours);
});

// Получить тур по id
app.get('/api/tours/:id', (req, res) => {
  const tour = tours.find(t => t.id === +req.params.id);
  if (tour) res.json(tour);
  else res.status(404).send('Тур не найден');
});

// Добавить новый тур
app.post('/api/tours', (req, res) => {
  const newTour = { id: tours.length + 1, ...req.body };
  tours.push(newTour);
  res.status(201).json(newTour);
});

// Запуск сервера
const PORT = 3000;
app.listen(PORT, () => console.log(`Сервер запущен на порту ${PORT}`));
