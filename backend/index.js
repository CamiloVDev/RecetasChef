const express = require('express');
const cors = require('cors');
require('dotenv').config();
const recipeRoutes = require('./routes/recipeRoutes');
const app = express();
const PORT = process.env.PORT || 3000;
app.use(cors());
app.use(express.json());
app.use((req, res, next) => {
  console.log(`[${new Date().toISOString()}] ${req.method} ${req.url}`);
  next();
});
app.use('/', recipeRoutes);
app.get('/', (req, res) => {
  res.json({
    name: "API REST Recetas del Chef",
    version: "1.0.0",
    description: "Servicio para la gestión de recetas de cocina y opiniones de comensales.",
    endpoints: {
      recipes: {
        list: "GET /recipes",
        detail: "GET /recipes/:id",
        create: "POST /recipes",
        update: "PUT /recipes/:id",
        delete: "DELETE /recipes/:id",
        incrementCooked: "PUT /recipes/:id/cooked"
      },
      reviews: {
        list: "GET /recipes/:id/reviews",
        create: "POST /recipes/:id/reviews"
      },
      stats: {
        summary: "GET /recipes/:id/stats"
      }
    }
  });
});
app.use((req, res) => {
  res.status(404).json({ error: 'Ruta no encontrada' });
});
app.listen(PORT, () => {
  console.log(`🚀 Servidor backend escuchando en http://localhost:${PORT}`);
  console.log(`👉 Presiona CTRL+C para detener el servidor.`);
});
