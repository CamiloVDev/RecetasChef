const db = require('../config/db');
const Recipe = {
  async getAll() {
    const query = `
      SELECT r.*, 
             COALESCE(AVG(rev.puntuacion), 0) AS promedio_puntuacion, 
             COUNT(rev.id) AS cantidad_opiniones
      FROM recetas r
      LEFT JOIN opiniones rev ON r.id = rev.receta_id
      GROUP BY r.id
      ORDER BY r.id DESC;
    `;
    const [rows] = await db.query(query);
    return rows;
  },
  async getById(id) {
    const query = `
      SELECT r.*, 
             COALESCE(AVG(rev.puntuacion), 0) AS promedio_puntuacion, 
             COUNT(rev.id) AS cantidad_opiniones
      FROM recetas r
      LEFT JOIN opiniones rev ON r.id = rev.receta_id
      WHERE r.id = ?
      GROUP BY r.id;
    `;
    const [rows] = await db.query(query, [id]);
    return rows[0];
  },
  async create(recipeData) {
    const { titulo, descripcion, ingredientes, pasos, categoria, tiempo_preparacion, url_imagen } = recipeData;
    const query = `
      INSERT INTO recetas (titulo, descripcion, ingredientes, pasos, categoria, tiempo_preparacion, url_imagen, cantidad_preparacion)
      VALUES (?, ?, ?, ?, ?, ?, ?, 0);
    `;
    const [result] = await db.query(query, [
      titulo,
      descripcion,
      ingredientes,
      pasos,
      categoria,
      tiempo_preparacion,
      url_imagen || null
    ]);
    return result.insertId;
  },
  async update(id, recipeData) {
    const { titulo, descripcion, ingredientes, pasos, categoria, tiempo_preparacion, url_imagen, cantidad_preparacion } = recipeData;
    const query = `
      UPDATE recetas 
      SET titulo = ?, descripcion = ?, ingredientes = ?, pasos = ?, categoria = ?, tiempo_preparacion = ?, url_imagen = ?, cantidad_preparacion = ?
      WHERE id = ?;
    `;
    const [result] = await db.query(query, [
      titulo,
      descripcion,
      ingredientes,
      pasos,
      categoria,
      tiempo_preparacion,
      url_imagen || null,
      cantidad_preparacion || 0,
      id
    ]);
    return result.affectedRows > 0;
  },
  async delete(id) {
    const query = `DELETE FROM recetas WHERE id = ?;`;
    const [result] = await db.query(query, [id]);
    return result.affectedRows > 0;
  },
  async incrementPreparationCount(id) {
    const query = `UPDATE recetas SET cantidad_preparacion = cantidad_preparacion + 1 WHERE id = ?;`;
    const [result] = await db.query(query, [id]);
    return result.affectedRows > 0;
  }
};
module.exports = Recipe;
