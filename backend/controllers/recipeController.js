const Recipe = require('../models/recipeModel');
const Review = require('../models/reviewModel');
exports.getAllRecipes = async (req, res) => {
  try {
    const recipes = await Recipe.getAll();
    res.json(recipes);
  } catch (error) {
    console.error('Error al obtener recetas:', error);
    res.status(500).json({ error: 'Error al obtener la lista de recetas' });
  }
};
exports.getRecipeById = async (req, res) => {
  try {
    const { id } = req.params;
    const recipe = await Recipe.getById(id);
    if (!recipe) {
      return res.status(404).json({ error: 'Receta no encontrada' });
    }
    const reviews = await Review.getByRecipeId(id);
    recipe.reviews = reviews;
    res.json(recipe);
  } catch (error) {
    console.error('Error al obtener receta por ID:', error);
    res.status(500).json({ error: 'Error al obtener los detalles de la receta' });
  }
};
exports.createRecipe = async (req, res) => {
  try {
    const { titulo, descripcion, ingredientes, pasos, categoria, tiempo_preparacion, url_imagen } = req.body;
    if (!titulo || !descripcion || !ingredientes || !pasos || !categoria || !tiempo_preparacion) {
      return res.status(400).json({ error: 'Todos los campos obligatorios deben ser completados' });
    }
    const newRecipeId = await Recipe.create({
      titulo,
      descripcion,
      ingredientes,
      pasos,
      categoria,
      tiempo_preparacion: parseInt(tiempo_preparacion),
      url_imagen
    });
    const createdRecipe = await Recipe.getById(newRecipeId);
    res.status(201).json(createdRecipe);
  } catch (error) {
    console.error('Error al crear receta:', error);
    res.status(500).json({ error: 'Error al registrar la receta' });
  }
};
exports.updateRecipe = async (req, res) => {
  try {
    const { id } = req.params;
    const { titulo, descripcion, ingredientes, pasos, categoria, tiempo_preparacion, url_imagen, cantidad_preparacion } = req.body;
    const existingRecipe = await Recipe.getById(id);
    if (!existingRecipe) {
      return res.status(404).json({ error: 'Receta no encontrada para actualizar' });
    }
    const updated = await Recipe.update(id, {
      titulo: titulo || existingRecipe.titulo,
      descripcion: descripcion || existingRecipe.descripcion,
      ingredientes: ingredientes || existingRecipe.ingredientes,
      pasos: pasos || existingRecipe.pasos,
      categoria: categoria || existingRecipe.categoria,
      tiempo_preparacion: tiempo_preparacion !== undefined ? parseInt(tiempo_preparacion) : existingRecipe.tiempo_preparacion,
      url_imagen: url_imagen !== undefined ? url_imagen : existingRecipe.url_imagen,
      cantidad_preparacion: cantidad_preparacion !== undefined ? parseInt(cantidad_preparacion) : existingRecipe.cantidad_preparacion
    });
    if (updated) {
      const updatedRecipe = await Recipe.getById(id);
      res.json(updatedRecipe);
    } else {
      res.status(500).json({ error: 'No se pudo actualizar la receta' });
    }
  } catch (error) {
    console.error('Error al actualizar receta:', error);
    res.status(500).json({ error: 'Error al actualizar la receta' });
  }
};
exports.deleteRecipe = async (req, res) => {
  try {
    const { id } = req.params;
    const deleted = await Recipe.delete(id);
    if (deleted) {
      res.json({ message: 'Receta eliminada exitosamente' });
    } else {
      res.status(404).json({ error: 'Receta no encontrada para eliminar' });
    }
  } catch (error) {
    console.error('Error al eliminar receta:', error);
    res.status(500).json({ error: 'Error al eliminar la receta' });
  }
};
exports.incrementPreparationCount = async (req, res) => {
  try {
    const { id } = req.params;
    const success = await Recipe.incrementPreparationCount(id);
    if (success) {
      const recipe = await Recipe.getById(id);
      res.json({ message: 'Contador de preparación incrementado', cantidad_preparacion: recipe.cantidad_preparacion });
    } else {
      res.status(404).json({ error: 'Receta no encontrada' });
    }
  } catch (error) {
    console.error('Error al incrementar preparación:', error);
    res.status(500).json({ error: 'Error al actualizar el contador de preparación' });
  }
};
