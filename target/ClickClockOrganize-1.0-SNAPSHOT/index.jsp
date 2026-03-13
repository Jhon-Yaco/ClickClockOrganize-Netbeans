<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Click Clock Organize</title>
    
    <!-- RUTA CORRECTA: Desde la raíz, entra directamente a Public -->
    <link rel="stylesheet" href="Public/css/style.css">
    
    <style>
        /* Estilos generales para la página de bienvenida */
        body { 
            font-family: Arial, sans-serif; 
            margin: 0; 
            padding: 0; 
            background-color: #2c3e50; 
            color: white; 
            text-align: center; 
        }
        .contenedor-principal { 
            max-width: 400px; 
            margin: 50px auto; /* Más margen para centrarlo verticalmente */
            padding: 20px;
        }
        .logo-img { 
            width: 100px; 
            margin: 0 auto 20px; 
        }
        h1 { 
            font-size: 24px; 
            margin-bottom: 20px; 
        }
        nav#menu ul { 
            list-style: none; 
            padding: 0; 
            margin: 0 0 20px 0; 
        }
        nav#menu ul li { 
            display: block; /* Hacemos que los botones ocupen todo el ancho */
            margin-bottom: 10px; 
        }
        nav#menu ul li a { 
            display: block;
            color: white; 
            background-color: #34495e;
            text-decoration: none; 
            border: 1px solid #4a6fa5; 
            padding: 15px; 
            border-radius: 5px; 
            transition: background-color 0.3s ease;
        }
        nav#menu ul li a:hover {
            background-color: #4a6fa5;
        }
        .contenido { 
            padding: 20px; 
            background-color: rgba(0,0,0,0.3); 
            border-radius: 10px; 
        }
    </style>
</head>
<body>
    <div class="contenedor-principal">
        
        <!-- RUTA CORRECTA: Desde la raíz, entra directamente a Public -->
        <img src="Public/img/logo.png" alt="Logo" class="logo-img">

        <header class="tittle_1">
            <h1>Click Clock Organize</h1>
        </header>

        <!-- El menú de navegación que lleva a las otras páginas -->
        <nav id="menu">
            <ul>
                <!-- RUTA CRÍTICA: Desde la raíz, DEBE entrar en la carpeta 'pages' -->
                <li><a href="pages/alarma.jsp">Alarma</a></li>
                <li><a href="pages/Temporizador.html">Temporizador</a></li>
                <li><a href="pages/Cronometro.html">Cronómetro</a></li>
                <li><a href="pages/Recordatorio.html">Recordatorio</a></li>
            </ul>
        </nav>

        <div class="contenido">
            <h2>Bienvenido</h2>
            <p>Selecciona una opción del menú para comenzar.</p>
        </div>
    </div>
</body>
</html>