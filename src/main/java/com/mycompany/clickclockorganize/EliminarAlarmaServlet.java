package com.mycompany.clickclockorganize;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

@WebServlet("/EliminarAlarmaServlet")
@MultipartConfig // <- permite leer parámetros enviados como FormData (multipart/form-data)
public class EliminarAlarmaServlet extends HttpServlet {

    private AlarmaDAO dao;

    @Override
    public void init() throws ServletException {
        dao = new AlarmaDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        eliminarInterno(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        eliminarInterno(request, response);
    }

    private void eliminarInterno(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String idStr = null;

        // 1) Intentar por parámetro (query o form-data con @MultipartConfig)
        idStr = request.getParameter("id");

        // 2) Si no vino, intentar leer JSON del body: { "id": 123 }
        if (idStr == null || idStr.isBlank()) {
            try (BufferedReader reader = request.getReader()) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) sb.append(line);
                String body = sb.toString().trim();
                if (!body.isEmpty()) {
                    try {
                        JsonObject json = JsonParser.parseString(body).getAsJsonObject();
                        if (json.has("id")) idStr = json.get("id").getAsString();
                    } catch (Exception ignore) {
                        
                    }
                }
            } catch (Exception ignore) { }
        }

        if (idStr == null || idStr.isBlank()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"message\": \"Falta el parámetro id.\"}");
            return;
        }

        try {
            int id = Integer.parseInt(idStr.trim());
            dao.eliminar(id);
            response.getWriter().write("{\"message\": \"Alarma eliminada correctamente.\"}");
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"message\": \"El id no es válido.\"}");
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"message\": \"Error al eliminar la alarma.\"}");
        }
    }
}