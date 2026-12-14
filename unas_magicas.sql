-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 12-12-2026 a las 18:53:53
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.3.37

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `unas_magicas`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `clienta`
--

CREATE TABLE `clienta` (
  `rut` varchar(15) NOT NULL,
  `nombre_completo` varchar(100) NOT NULL,
  `telefono` varchar(9) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `clienta`
--

INSERT INTO `clienta` (`rut`, `nombre_completo`, `telefono`) VALUES
('19.456.789-2', 'Camila Rojas', '987654321'),
('20.123.456-K', 'Valentina Soto', '912345678');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pedido_unas`
--

CREATE TABLE `pedido_unas` (
  `codigo` varchar(10) NOT NULL,
  `tipo_pedido` varchar(30) NOT NULL,
  `fecha_solicitud` date NOT NULL,
  `tono_base` varchar(20) NOT NULL,
  `cantidad_decorativos` int(11) NOT NULL,
  `estado` varchar(20) NOT NULL,
  `rut_clienta` varchar(15) NOT NULL,
  `talla_set` varchar(5) DEFAULT NULL,
  `largo_una` varchar(15) DEFAULT NULL,
  `tecnica_aplicacion` varchar(20) DEFAULT NULL,
  `forma_punta` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `pedido_unas`
--

INSERT INTO `pedido_unas` (`codigo`, `tipo_pedido`, `fecha_solicitud`, `tono_base`, `cantidad_decorativos`, `estado`, `rut_clienta`, `talla_set`, `largo_una`, `tecnica_aplicacion`, `forma_punta`) VALUES
('UN-1001', 'Set Press-On', '2026-12-10', 'Francés', 2, 'En preparación', '19.456.789-2', 'M', 'Largo', NULL, NULL),
('UN-2340', 'Manicura Esculpida', '2026-12-11', 'Nude', 3, 'Recibido', '20.123.456-K', NULL, NULL, 'Polygel', 'Almendra');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `clienta`
--
ALTER TABLE `clienta`
  ADD PRIMARY KEY (`rut`);

--
-- Indices de la tabla `pedido_unas`
--
ALTER TABLE `pedido_unas`
  ADD PRIMARY KEY (`codigo`),
  ADD KEY `fk_pedido_clienta` (`rut_clienta`);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `pedido_unas`
--
ALTER TABLE `pedido_unas`
  ADD CONSTRAINT `fk_pedido_clienta` FOREIGN KEY (`rut_clienta`) REFERENCES `clienta` (`rut`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
