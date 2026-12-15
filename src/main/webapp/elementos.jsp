<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.sispe.elementos.model.Elemento" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%
    List<Elemento> listaElementos = (List<Elemento>) request.getAttribute("listaElementos");
    String mensaje = (String) request.getAttribute("mensaje");
    String error = (String) request.getAttribute("error");
    String filtroActivo = (String) request.getAttribute("filtroActivo");
    NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>SISPE - Gestión Web de Elementos Artísticos</title>
    <style>
        :root {
            --primary: #1E3A8A;
            --primary-hover: #172554;
            --surface: #FFFFFF;
            --background: #F8FAFC;
            --text-main: #0F172A;
            --text-muted: #64748B;
            --border: #E2E8F0;
            --success: #15803D;
            --success-bg: #DCFCE7;
            --danger: #B91C1C;
            --danger-bg: #FEE2E2;
        }

        * { box-sizing: border-box; margin: 0; padding: 0; font-family: 'Segoe UI', Roboto, Helvetica, Arial, sans-serif; }
        body { background-color: var(--background); color: var(--text-main); line-height: 1.5; padding: 24px; }
        .container { max-width: 1200px; margin: 0 auto; }

        .header { margin-bottom: 24px; border-bottom: 2px solid var(--border); padding-bottom: 16px; display: flex; justify-content: space-between; align-items: flex-end; }
        .header h1 { font-size: 1.6rem; color: var(--primary); }
        .header p { color: var(--text-muted); font-size: 0.9rem; }

        .alert { padding: 12px 16px; border-radius: 6px; margin-bottom: 20px; font-size: 0.95rem; }
        .alert-success { background-color: var(--success-bg); color: var(--success); border: 1px solid #BBF7D0; }
        .alert-error { background-color: var(--danger-bg); color: var(--danger); border: 1px solid #FECACA; }

        .grid-forms { display: grid; grid-template-columns: 2fr 1fr; gap: 20px; margin-bottom: 24px; }
        @media (max-width: 900px) { .grid-forms { grid-template-columns: 1fr; } }

        .card { background-color: var(--surface); border: 1px solid var(--border); border-radius: 8px; padding: 20px; box-shadow: 0 1px 3px rgba(0,0,0,0.05); }
        .card h2 { font-size: 1.15rem; color: var(--text-main); margin-bottom: 14px; border-bottom: 1px solid var(--border); padding-bottom: 8px; }

        .form-row { display: grid; grid-template-columns: repeat(auto-fit, minmax(180px, 1fr)); gap: 12px; margin-bottom: 12px; }
        .form-group { display: flex; flex-direction: column; }
        .form-group label { font-size: 0.85rem; font-weight: 600; margin-bottom: 4px; color: var(--text-main); }
        .form-group input, .form-group select { padding: 8px 10px; border: 1px solid var(--border); border-radius: 4px; font-size: 0.9rem; }

        .btn { padding: 9px 16px; border: none; border-radius: 4px; font-weight: 600; font-size: 0.85rem; cursor: pointer; transition: background 0.2s ease; }
        .btn-primary { background-color: var(--primary); color: white; }
        .btn-primary:hover { background-color: var(--primary-hover); }
        .btn-secondary { background-color: #64748B; color: white; text-decoration: none; display: inline-block; padding: 8px 12px; border-radius: 4px; }
        .btn-danger { background-color: var(--danger); color: white; padding: 5px 8px; }
        .btn-danger:hover { background-color: #991B1B; }

        .table-container { overflow-x: auto; background-color: var(--surface); border: 1px solid var(--border); border-radius: 8px; }
        table { width: 100%; border-collapse: collapse; text-align: left; font-size: 0.9rem; }
        thead { background-color: #F1F5F9; border-bottom: 1px solid var(--border); }
        th, td { padding: 12px 14px; }
        tbody tr { border-bottom: 1px solid var(--border); }
        tbody tr:hover { background-color: #F8FAFC; }

        .badge { display: inline-block; padding: 3px 8px; border-radius: 9999px; font-size: 0.75rem; font-weight: bold; }
        .badge-disp { background: #DCFCE7; color: #166534; }
        .badge-pres { background: #FEF3C7; color: #92400E; }
        .badge-mant { background: #E0E7FF; color: #3730A3; }
        .badge-baja { background: #FEE2E2; color: #991B1B; }

        .action-cell { display: flex; align-items: center; gap: 8px; }
        .form-inline { display: inline-flex; align-items: center; gap: 4px; }
    </style>
</head>
<body>
<div class="container">

    <div class="header">
        <div>
            <h1>SISPE | Dotación Artística e Inventario</h1>
            <p>Gerencia Crea - Instituto Distrital de las Artes (IDARTES) | Módulo Web Servlets/JSP</p>
        </div>
        <div>
            <span class="badge" style="background: #E2E8F0; color: #334155;">Versión Web 1.0</span>
        </div>
    </div>

    <% if (mensaje != null) { %>
        <div class="alert alert-success"><strong>Operación Exitosa:</strong> <%= mensaje %></div>
    <% } %>
    <% if (error != null) { %>
        <div class="alert alert-error"><strong>Atención:</strong> <%= error %></div>
    <% } %>

    <div class="grid-forms">
        <!-- Formulario POST: Registrar Elemento -->
        <div class="card">
            <h2>Registrar Nuevo Elemento de Dotación</h2>
            <form action="elementos" method="post">
                <input type="hidden" name="accion" value="registrar">
                <div class="form-row">
                    <div class="form-group">
                        <label for="codigo">Código Inventario *</label>
                        <input type="text" id="codigo" name="codigo" placeholder="Ej. ELEM-TEAT-001" required>
                    </div>
                    <div class="form-group">
                        <label for="nombre">Nombre / Descripción *</label>
                        <input type="text" id="nombre" name="nombre" placeholder="Ej. Micrófono Shure SM58" required>
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label for="categoria">Línea Artística *</label>
                        <select id="categoria" name="categoria" required>
                            <option value="Música">Música</option>
                            <option value="Danza">Danza</option>
                            <option value="Teatro">Teatro</option>
                            <option value="Artes Plásticas">Artes Plásticas</option>
                            <option value="Audiovisuales">Audiovisuales</option>
                            <option value="Literatura">Literatura</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label for="estado">Estado Inicial *</label>
                        <select id="estado" name="estado" required>
                            <option value="Disponible">Disponible</option>
                            <option value="Prestado">Prestado</option>
                            <option value="Mantenimiento">Mantenimiento</option>
                            <option value="Baja">Baja</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label for="valorEstimado">Valor Estimado (COP) *</label>
                        <input type="number" step="0.01" id="valorEstimado" name="valorEstimado" placeholder="0.00" required>
                    </div>
                </div>
                <button type="submit" class="btn btn-primary">Guardar en Base de Datos</button>
            </form>
        </div>

        <!-- Formulario GET: Filtrar por Código -->
        <div class="card">
            <h2>Búsqueda en Inventario</h2>
            <form action="elementos" method="get">
                <div class="form-group" style="margin-bottom: 12px;">
                    <label for="buscarCodigo">Buscar por Código</label>
                    <input type="text" id="buscarCodigo" name="buscarCodigo" value="<%= (filtroActivo != null) ? filtroActivo : "" %>" placeholder="Ingrese código exacto">
                </div>
                <div style="display: flex; gap: 8px;">
                    <button type="submit" class="btn btn-primary">Filtrar</button>
                    <% if (filtroActivo != null) { %>
                        <a href="elementos" class="btn-secondary">Limpiar</a>
                    <% } %>
                </div>
            </form>
        </div>
    </div>

    <!-- Tabla de Elementos -->
    <div class="table-container">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Código</th>
                    <th>Nombre de Elemento</th>
                    <th>Línea Artística</th>
                    <th>Valor Estimado</th>
                    <th>Estado Operativo</th>
                    <th>Acciones de Fila</th>
                </tr>
            </thead>
            <tbody>
                <% if (listaElementos != null && !listaElementos.isEmpty()) {
                    for (Elemento el : listaElementos) {
                        String badgeClass = "badge-disp";
                        if ("Prestado".equalsIgnoreCase(el.getEstado())) badgeClass = "badge-pres";
                        else if ("Mantenimiento".equalsIgnoreCase(el.getEstado())) badgeClass = "badge-mant";
                        else if ("Baja".equalsIgnoreCase(el.getEstado())) badgeClass = "badge-baja";
                %>
                    <tr>
                        <td><%= el.getIdElemento() %></td>
                        <td><strong><%= el.getCodigo() %></strong></td>
                        <td><%= el.getNombre() %></td>
                        <td><%= el.getCategoria() %></td>
                        <td><%= (el.getValorEstimado() != null) ? formatoMoneda.format(el.getValorEstimado()) : "$0" %></td>
                        <td><span class="badge <%= badgeClass %>"><%= el.getEstado() %></span></td>
                        <td class="action-cell">
                            <!-- Formulario POST Fila: Actualizar Estado -->
                            <form action="elementos" method="post" class="form-inline">
                                <input type="hidden" name="accion" value="actualizarEstado">
                                <input type="hidden" name="idElemento" value="<%= el.getIdElemento() %>">
                                <select name="nuevoEstado" style="padding: 4px; font-size: 0.8rem;">
                                    <option value="Disponible" <%= "Disponible".equalsIgnoreCase(el.getEstado()) ? "selected" : "" %>>Disponible</option>
                                    <option value="Prestado" <%= "Prestado".equalsIgnoreCase(el.getEstado()) ? "selected" : "" %>>Prestado</option>
                                    <option value="Mantenimiento" <%= "Mantenimiento".equalsIgnoreCase(el.getEstado()) ? "selected" : "" %>>Mantenimiento</option>
                                    <option value="Baja" <%= "Baja".equalsIgnoreCase(el.getEstado()) ? "selected" : "" %>>Baja</option>
                                </select>
                                <button type="submit" class="btn btn-primary" style="padding: 4px 8px; font-size: 0.8rem;">Cambiar</button>
                            </form>

                            <!-- Formulario POST Fila: Eliminar Elemento -->
                            <form action="elementos" method="post" class="form-inline" onsubmit="return confirm('¿Está seguro de eliminar de forma permanente el elemento <%= el.getCodigo() %>?');">
                                <input type="hidden" name="accion" value="eliminar">
                                <input type="hidden" name="idElemento" value="<%= el.getIdElemento() %>">
                                <input type="hidden" name="codigoElemento" value="<%= el.getCodigo() %>">
                                <button type="submit" class="btn btn-danger">Eliminar</button>
                            </form>
                        </td>
                    </tr>
                <%  }
                   } else { %>
                    <tr>
                        <td colspan="7" style="text-align: center; color: var(--text-muted); padding: 24px;">
                            No se encontraron elementos registrados en el módulo de inventario.
                        </td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>

</div>
</body>
</html>
