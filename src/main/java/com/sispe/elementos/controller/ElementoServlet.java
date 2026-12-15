package com.sispe.elementos.controller;

import com.sispe.elementos.dao.ElementoDAO;
import com.sispe.elementos.model.Elemento;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador Frontal del Módulo de Gestión de Elementos.
 * Maneja peticiones HTTP GET y POST implementando el patrón Post-Redirect-Get.
 */
@WebServlet(name = "ElementoServlet", urlPatterns = {"/elementos"})
public class ElementoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private ElementoDAO elementoDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        this.elementoDAO = new ElementoDAO();
    }

    /**
     * Procesa peticiones GET: Carga de lista general o búsqueda por código específico.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String buscarCodigo = request.getParameter("buscarCodigo");
        List<Elemento> listaElementos;

        if (buscarCodigo != null && !buscarCodigo.trim().isEmpty()) {
            Elemento resultado = elementoDAO.buscarPorCodigo(buscarCodigo.trim());
            listaElementos = new ArrayList<>();
            if (resultado != null) {
                listaElementos.add(resultado);
                request.setAttribute("filtroActivo", buscarCodigo.trim());
            } else {
                request.setAttribute("error", "No se encontró ningún elemento registrado con el código: " + buscarCodigo.trim());
            }
        } else {
            listaElementos = elementoDAO.consultarTodos();
        }

        // Pasaje de mensajes provenientes de redirecciones POST
        String mensaje = request.getParameter("mensaje");
        String error = request.getParameter("error");
        if (mensaje != null) request.setAttribute("mensaje", mensaje);
        if (error != null) request.setAttribute("error", error);

        request.setAttribute("listaElementos", listaElementos);
        request.getRequestDispatcher("/elementos.jsp").forward(request, response);
    }

    /**
     * Procesa peticiones POST: Formularios de registro, actualización de estado y eliminación.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "";
        }

        switch (accion) {
            case "registrar":
                procesarRegistro(request, response);
                break;

            case "actualizarEstado":
                procesarActualizacionEstado(request, response);
                break;

            case "eliminar":
                procesarEliminacion(request, response);
                break;

            default:
                response.sendRedirect("elementos?error=" + encodeURL("Acción no reconocida en el sistema"));
                break;
        }
    }

    private void procesarRegistro(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String codigo = request.getParameter("codigo");
            String nombre = request.getParameter("nombre");
            String categoria = request.getParameter("categoria");
            String estado = request.getParameter("estado");
            String valorStr = request.getParameter("valorEstimado");

            if (codigo == null || nombre == null || categoria == null || estado == null || valorStr == null ||
                    codigo.trim().isEmpty() || nombre.trim().isEmpty()) {
                response.sendRedirect("elementos?error=" + encodeURL("Todos los campos obligatorios deben ser completados"));
                return;
            }

            BigDecimal valorEstimado = new BigDecimal(valorStr.trim());
            Elemento nuevoElemento = new Elemento(codigo.trim().toUpperCase(), nombre.trim(), categoria, estado, valorEstimado);

            boolean exito = elementoDAO.insertarElemento(nuevoElemento);
            if (exito) {
                response.sendRedirect("elementos?mensaje=" + encodeURL("Elemento [" + codigo.trim().toUpperCase() + "] registrado correctamente"));
            } else {
                response.sendRedirect("elementos?error=" + encodeURL("Error al guardar: Verifique si el código ya existe en la base"));
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("elementos?error=" + encodeURL("El valor estimado ingresado tiene un formato numérico inválido"));
        } catch (Exception e) {
            response.sendRedirect("elementos?error=" + encodeURL("Excepción en registro: " + e.getMessage()));
        }
    }

    private void procesarActualizacionEstado(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int idElemento = Integer.parseInt(request.getParameter("idElemento"));
            String nuevoEstado = request.getParameter("nuevoEstado");

            if (nuevoEstado == null || nuevoEstado.trim().isEmpty()) {
                response.sendRedirect("elementos?error=" + encodeURL("Debe seleccionar un estado válido"));
                return;
            }

            boolean exito = elementoDAO.actualizarEstadoElemento(idElemento, nuevoEstado);
            if (exito) {
                response.sendRedirect("elementos?mensaje=" + encodeURL("Estado actualizado a '" + nuevoEstado + "' satisfactoriamente"));
            } else {
                response.sendRedirect("elementos?error=" + encodeURL("No fue posible actualizar el estado del elemento"));
            }
        } catch (Exception e) {
            response.sendRedirect("elementos?error=" + encodeURL("Error al procesar actualización: " + e.getMessage()));
        }
    }

    private void procesarEliminacion(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int idElemento = Integer.parseInt(request.getParameter("idElemento"));
            String codigo = request.getParameter("codigoElemento");

            boolean exito = elementoDAO.eliminarElemento(idElemento);
            if (exito) {
                response.sendRedirect("elementos?mensaje=" + encodeURL("Elemento " + (codigo != null ? "[" + codigo + "]" : "") + " eliminado con éxito"));
            } else {
                response.sendRedirect("elementos?error=" + encodeURL("No se pudo eliminar el elemento de la base de datos"));
            }
        } catch (Exception e) {
            response.sendRedirect("elementos?error=" + encodeURL("Error al procesar baja/eliminación: " + e.getMessage()));
        }
    }

    private String encodeURL(String valor) {
        return URLEncoder.encode(valor, StandardCharsets.UTF_8);
    }
}

