<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Alarma - Click Clock Organize</title>

    <!-- Solo el CSS que existe en tu proyecto -->
    <link rel="stylesheet" href="../Public/css/style.css">
    <!-- Si más adelante confirmas que existen, descomenta estas líneas:
    <link rel="stylesheet" href="../Public/css/styles.css">
    <link rel="stylesheet" href="../Public/css/menu-styles.css">
    -->

    <style>
        .alarma-item.pausada {
            opacity: 0.6;
            border-left: 5px solid #f39c12;
        }
        .temporizador-container { max-width: 400px; margin: 20px auto; padding: 20px; }
        .logo-img { width: 80px; margin: 0 auto 15px; display:block; }
        h1 { font-size: 24px; margin-bottom: 15px; }
        .temporizador-contenido { padding: 20px; background-color: rgba(0, 0, 0, 0.3); border-radius: 10px; }
        .temporizador-config label, .dias-semana > label { display: block; margin-bottom: 10px; font-weight: bold; text-align: left; }
        .temporizador-config input, .temporizador-config select { box-sizing: border-box; width: 100%; padding: 8px; margin-bottom: 15px; background-color: #34495e; border: 1px solid #4a6fa5; color: white; border-radius: 4px; }
        .dias-semana div { display: flex; justify-content: space-around; flex-wrap: wrap; margin-bottom: 20px; }
        .dias-semana div label { font-weight: normal; }
        .temporizador-botones button { width: 100%; padding: 12px; margin: 5px 0; font-size: 16px; background-color: #2980b9; color: white; border: none; border-radius: 5px; cursor: pointer; }
        #contenedor-alarmas { text-align: left; margin-top: 20px; padding-top: 20px; border-top: 1px solid #4a6fa5; }
        .alarma-item { background-color: #34495e; border: 1px solid #4a6fa5; border-radius: 8px; padding: 15px; margin-bottom: 10px; display: flex; justify-content: space-between; align-items: center; }
        .alarma-item .actions button { font-size: 12px; padding: 5px 8px; margin-left: 6px; }
    </style>
</head>
<body class="temporizador-page">
    <div class="temporizador-container">
        <a href="../index.jsp">
            <img src="../Public/img/logo.png" alt="Logo" class="logo-img">
        </a>

        <header class="tittle_1"><h1>Click Clock Organize</h1></header>

        <nav id="menu">
            <ul>
                <li><a href="alarma.jsp" class="active">Alarma</a></li>
                <li><a href="#">Temporizador</a></li>
                <li><a href="#">Cronómetro</a></li>
                <li><a href="#">Recordatorio</a></li>
            </ul>
        </nav>

        <div class="temporizador-contenido">
            <form id="form-nueva-alarma">
                <div class="temporizador-config">
                    <label for="hora-alarma">Hora:</label>
                    <input type="time" id="hora-alarma" name="hora-alarma" required>

                    <label for="tono-alarma">Tono:</label>
                    <select id="tono-alarma" name="tono-alarma">
                        <option value="Tono 1">Tono 1</option>
                        <option value="Tono 2">Tono 2</option>
                        <option value="Tono 3">Tono 3</option>
                    </select>
                </div>

                <div class="dias-semana">
                    <label>Repetir en:</label>
                    <div>
                        <label><input type="checkbox" name="dias" value="L"> L</label>
                        <label><input type="checkbox" name="dias" value="M"> M</label>
                        <label><input type="checkbox" name="dias" value="X"> X</label>
                        <label><input type="checkbox" name="dias" value="J"> J</label>
                        <label><input type="checkbox" name="dias" value="V"> V</label>
                        <label><input type="checkbox" name="dias" value="S"> S</label>
                        <label><input type="checkbox" name="dias" value="D"> D</label>
                    </div>
                </div>

                <div class="temporizador-config">
                    <label for="posponer-minutos">Posponer (minutos):</label>
                    <select id="posponer-minutos" name="posponer-minutos">
                        <option value="0" selected>No posponer</option>
                        <option value="5">5 minutos</option>
                        <option value="10">10 minutos</option>
                        <option value="15">15 minutos</option>
                        <option value="30">30 minutos</option>
                    </select>
                </div>

                <div class="temporizador-botones">
                    <button type="submit">Agregar Alarma</button>
                </div>
            </form>

            <div id="contenedor-alarmas"></div>
        </div>
    </div>

    <!-- Tu JS está en /js/alarma.js (fuera de Public) -->
    <script src="../js/alarma.js"></script>
</body>
</html>