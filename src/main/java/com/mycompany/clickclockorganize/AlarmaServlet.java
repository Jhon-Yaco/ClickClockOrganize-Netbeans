package com.mycompany.clickclockorganize;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@WebServlet("/AlarmaServlet")
public class AlarmaServlet extends HttpServlet {

    private AlarmaDAO dao;
    private final Gson gson = new Gson();

    @Override
    public void init() throws ServletException {
        // Inicializamos el DAO una sola vez
        dao = new AlarmaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // Trae todas las alarmas desde la base de datos
        List<Alarma> lista = dao.obtenerTodas();
        response.getWriter().write(gson.toJson(lista));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try (BufferedReader reader = request.getReader()) {
            Alarma nuevaAlarma = gson.fromJson(reader, Alarma.class);

            if (nuevaAlarma == null
                    || nuevaAlarma.getHora() == null
                    || nuevaAlarma.getHora().isEmpty()) {
                throw new JsonSyntaxException("Datos de la alarma incompletos.");
            }

            // Las nuevas alarmas inician activas
            nuevaAlarma.setActiva(true);

            // Guardar en BD (el DAO asigna el id generado)
            Alarma guardada = dao.guardar(nuevaAlarma);

            // 201 Created + devolver la alarma guardada (incluye id)
            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().write(gson.toJson(guardada));

        } catch (JsonSyntaxException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"message\": \"Error en los datos enviados.\"}");
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"message\": \"Error interno al guardar la alarma.\"}");
        }
    }
}