const db = require('../config/db');
const Review = {
  async getByRecipeId(recetaId) {
    const query = `
      SELECT * FROM opiniones 
      WHERE receta_id = ? 
      ORDER BY fecha_creacion DESC;
    `;
    const [rows] = await db.query(query, [recetaId]);
    return rows;
  },
  async create(recetaId, reviewData) {
    const { nombre_comensal, comentario, puntuacion } = reviewData;
    const query = `
      INSERT INTO opiniones (receta_id, nombre_comensal, comentario, puntuacion) 
      VALUES (?, ?, ?, ?);
    `;
    const [result] = await db.query(query, [recetaId, nombre_comensal, comentario, puntuacion]);
    return result.insertId;
  },
  async getStatsByRecipeId(recetaId) {
    const query = `
      SELECT 
        COALESCE(AVG(rev.puntuacion), 0) AS promedio_puntuacion,
        COUNT(rev.id) AS cantidad_opiniones,
        (SELECT cantidad_preparacion FROM recetas WHERE id = ?) AS cantidad_preparacion
      FROM opiniones rev
      WHERE rev.receta_id = ?;
    `;
    const [rows] = await db.query(query, [recetaId, recetaId]);
    return rows[0];
  }
};
module.exports = Review;
