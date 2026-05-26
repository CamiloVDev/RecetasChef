const Review = require('../models/reviewModel');
const Recipe = require('../models/recipeModel');
exports.getReviewsByRecipe = async (req, res) => {
  try {
    const { id } = req.params; 
    const recipe = await Recipe.getById(id);
    if (!recipe) {
      return res.status(404).json({ error: 'Receta no encontrada' });
    }
    const reviews = await Review.getByRecipeId(id);
    res.json(reviews);
  } catch (error) {
    console.error('Error al obtener opiniones:', error);
    res.status(500).json({ error: 'Error al obtener la lista de opiniones' });
  }
};
exports.createReview = async (req, res) => {
  try {
    const { id } = req.params; 
    const { nombre_comensal, comentario, puntuacion } = req.body;
    if (!nombre_comensal || !comentario || puntuacion === undefined) {
      return res.status(400).json({ error: 'El nombre, comentario y calificación son obligatorios' });
    }
    const ratingVal = parseInt(puntuacion);
    if (isNaN(ratingVal) || ratingVal < 1 || ratingVal > 5) {
      return res.status(400).json({ error: 'La calificación debe ser un número entero entre 1 y 5' });
    }
    const recipe = await Recipe.getById(id);
    if (!recipe) {
      return res.status(404).json({ error: 'Receta no encontrada para calificar' });
    }
    const newReviewId = await Review.create(id, {
      nombre_comensal,
      comentario,
      puntuacion: ratingVal
    });
    const reviews = await Review.getByRecipeId(id);
    const createdReview = reviews.find(r => r.id === newReviewId);
    res.status(201).json(createdReview);
  } catch (error) {
    console.error('Error al registrar opinión:', error);
    res.status(500).json({ error: 'Error al registrar la opinión' });
  }
};
exports.getRecipeStats = async (req, res) => {
  try {
    const { id } = req.params;
    const recipe = await Recipe.getById(id);
    if (!recipe) {
      return res.status(404).json({ error: 'Receta no encontrada' });
    }
    const stats = await Review.getStatsByRecipeId(id);
    res.json({
      promedio_puntuacion: parseFloat(stats.promedio_puntuacion) || 0.0,
      cantidad_opiniones: parseInt(stats.cantidad_opiniones) || 0,
      cantidad_preparacion: parseInt(stats.cantidad_preparacion) || 0
    });
  } catch (error) {
    console.error('Error al obtener estadísticas:', error);
    res.status(500).json({ error: 'Error al calcular las estadísticas de la receta' });
  }
};
