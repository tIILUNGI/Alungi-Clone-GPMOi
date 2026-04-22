-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: db_gpmoi
-- Tempo de geração: 25/02/2026 às 14:39
-- Versão do servidor: 10.5.29-MariaDB-ubu2004
-- Versão do PHP: 8.3.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `gpmoi`
--

-- --------------------------------------------------------

--
-- Estrutura para tabela `attempts`
--

CREATE TABLE `attempts` (
  `id` varchar(255) NOT NULL,
  `allow_flagging` bit(1) DEFAULT NULL,
  `allow_review` bit(1) DEFAULT NULL,
  `attempt_type` enum('OFFICIAL','SIMULATION') NOT NULL,
  `completed_at` datetime(6) DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `domain_scores` varchar(2000) DEFAULT NULL,
  `duration_minutes` int(11) NOT NULL,
  `end_time` datetime(6) DEFAULT NULL,
  `expiry_time` datetime(6) NOT NULL,
  `notes` varchar(2000) DEFAULT NULL,
  `passed` bit(1) DEFAULT NULL,
  `passing_score` double DEFAULT NULL,
  `question_count` int(11) NOT NULL,
  `randomize_options` bit(1) DEFAULT NULL,
  `randomize_questions` bit(1) DEFAULT NULL,
  `score` double DEFAULT NULL,
  `start_time` datetime(6) NOT NULL,
  `status` enum('ABANDONED','CANCELLED','CREATED','EXPIRED','GRADED','IN_PROGRESS','SUBMITTED') NOT NULL,
  `time_limit` int(11) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL,
  `assignment_id` varchar(255) DEFAULT NULL,
  `certification_id` varchar(255) NOT NULL,
  `exam_session_id` varchar(255) DEFAULT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `attempts`
--

INSERT INTO `attempts` (`id`, `allow_flagging`, `allow_review`, `attempt_type`, `completed_at`, `created_at`, `domain_scores`, `duration_minutes`, `end_time`, `expiry_time`, `notes`, `passed`, `passing_score`, `question_count`, `randomize_options`, `randomize_questions`, `score`, `start_time`, `status`, `time_limit`, `updated_at`, `version`, `assignment_id`, `certification_id`, `exam_session_id`, `user_id`) VALUES
('014e867b-c1f2-4c1e-939d-99809f34c33e', b'1', b'1', 'SIMULATION', '2025-12-01 09:12:26.625912', '2025-12-01 09:06:32.539880', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1}}', 10, '2025-12-01 09:12:26.625912', '2025-12-01 09:16:32.539653', NULL, b'1', 60, 5, b'1', b'0', 60, '2025-12-01 09:06:32.539653', 'GRADED', 10, '2025-12-01 09:12:26.630186', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('0b6ccbae-5159-4360-8372-9d50cc267856', b'1', b'1', 'SIMULATION', '2026-01-29 12:19:19.065463', '2026-01-29 12:14:23.310510', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":2.0,\"percentage\":50.0,\"correctCount\":1,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":2.0,\"percentage\":50.0,\"correctCount\":1,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2}}', 10, '2026-01-29 12:19:19.065463', '2026-01-29 12:24:23.306352', NULL, b'1', 60, 10, b'1', b'0', 80, '2026-01-29 12:14:23.306352', 'GRADED', 10, '2026-01-29 12:19:19.075411', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('182f49d1-9676-4bd3-a108-58eb6074f693', b'1', b'1', 'SIMULATION', '2026-01-29 11:42:27.752305', '2026-01-29 11:39:56.842159', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2026-01-29 11:42:27.752305', '2026-01-29 11:49:56.840531', NULL, b'1', 60, 5, b'1', b'0', 80, '2026-01-29 11:39:56.840531', 'GRADED', 10, '2026-01-29 11:42:27.763791', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('18e46b1d-73c1-4f92-b33a-7754c7fff729', b'1', b'1', 'OFFICIAL', '2025-12-01 10:08:11.863528', '2025-12-01 09:16:59.788880', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":5.0,\"maxScore\":8.0,\"percentage\":62.5,\"correctCount\":5,\"totalCount\":8},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":5.0,\"maxScore\":7.0,\"percentage\":71.42857142857143,\"correctCount\":5,\"totalCount\":7},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":6.0,\"maxScore\":9.0,\"percentage\":66.66666666666667,\"correctCount\":6,\"totalCount\":9},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8}}', 60, '2025-12-01 10:08:11.863528', '2025-12-01 10:16:59.788700', NULL, b'1', 60, 40, b'1', b'0', 75, '2025-12-01 09:16:59.788700', 'GRADED', 60, '2025-12-01 10:08:11.872021', 2, '08ddd3e5-8057-4053-a175-89965a36ff1b', '85c04523-b855-452b-9114-6a17aefbeb8a', '1c4e5d3c-1b50-4300-b9db-0eb638ac0d80', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', b'1', b'1', 'OFFICIAL', '2025-12-01 09:38:50.348224', '2025-12-01 09:11:05.678068', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":6.0,\"maxScore\":8.0,\"percentage\":75.0,\"correctCount\":6,\"totalCount\":8},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":8.0,\"maxScore\":8.0,\"percentage\":100.0,\"correctCount\":8,\"totalCount\":8},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":8.0,\"maxScore\":8.0,\"percentage\":100.0,\"correctCount\":8,\"totalCount\":8},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8}}', 60, '2025-12-01 09:38:50.348224', '2025-12-01 10:11:05.677485', NULL, b'1', 60, 40, b'1', b'0', 90, '2025-12-01 09:11:05.677485', 'GRADED', 60, '2025-12-01 09:38:50.368514', 2, 'a8a2ec24-edfe-42aa-8749-7cf37a4bdbbd', '85c04523-b855-452b-9114-6a17aefbeb8a', '1f7374c1-88ae-41cb-8872-da569d171040', 'a2433ade-7a34-48ad-a98f-76b47c957d65'),
('1f4a3be4-ab9d-40a7-808f-a068c47780fe', b'1', b'1', 'SIMULATION', '2026-01-29 12:22:10.935976', '2026-01-29 12:20:03.166069', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2026-01-29 12:22:10.935976', '2026-01-29 12:30:03.165238', NULL, b'1', 60, 5, b'1', b'0', 100, '2026-01-29 12:20:03.165238', 'GRADED', 10, '2026-01-29 12:22:10.942095', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('21505ce5-e9ce-4336-9eee-5b92ec2710ed', b'1', b'1', 'OFFICIAL', '2026-01-29 14:17:29.491259', '2026-01-29 13:25:38.867671', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":6.0,\"maxScore\":8.0,\"percentage\":75.0,\"correctCount\":6,\"totalCount\":8},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":6.0,\"maxScore\":8.0,\"percentage\":75.0,\"correctCount\":6,\"totalCount\":8},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":7.0,\"maxScore\":9.0,\"percentage\":77.77777777777777,\"correctCount\":7,\"totalCount\":9},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":7.0,\"maxScore\":9.0,\"percentage\":77.77777777777777,\"correctCount\":7,\"totalCount\":9},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":5.0,\"maxScore\":6.0,\"percentage\":83.33333333333333,\"correctCount\":5,\"totalCount\":6}}', 60, '2026-01-29 14:17:29.491259', '2026-01-29 14:25:38.867354', NULL, b'1', 60, 40, b'1', b'0', 77.5, '2026-01-29 13:25:38.867354', 'GRADED', 60, '2026-01-29 14:17:29.510714', 2, '5fc2402f-a484-41e3-8271-d8efb307aaf7', '85c04523-b855-452b-9114-6a17aefbeb8a', 'c3b8aa76-94c6-428e-ae1d-4ee62d078cd7', '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('24e08d6b-38b6-40c0-ba20-e29b8242fc15', b'1', b'1', 'SIMULATION', '2026-01-29 13:21:39.186886', '2026-01-29 13:16:51.153207', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":2.0,\"percentage\":50.0,\"correctCount\":1,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":2.0,\"percentage\":50.0,\"correctCount\":1,\"totalCount\":2}}', 10, '2026-01-29 13:21:39.186886', '2026-01-29 13:26:51.152777', NULL, b'1', 60, 10, b'1', b'0', 80, '2026-01-29 13:16:51.152777', 'GRADED', 10, '2026-01-29 13:21:39.192160', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('2f37ca61-cdcd-4cdd-b494-3d8825e24827', b'1', b'1', 'OFFICIAL', '2025-12-01 10:08:27.676197', '2025-12-01 09:15:50.496453', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":6.0,\"maxScore\":7.0,\"percentage\":85.71428571428571,\"correctCount\":6,\"totalCount\":7},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":9.0,\"maxScore\":9.0,\"percentage\":100.0,\"correctCount\":9,\"totalCount\":9},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":8.0,\"maxScore\":9.0,\"percentage\":88.88888888888889,\"correctCount\":8,\"totalCount\":9},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":6.0,\"maxScore\":7.0,\"percentage\":85.71428571428571,\"correctCount\":6,\"totalCount\":7}}', 60, '2025-12-01 10:08:27.676197', '2025-12-01 10:15:50.496163', NULL, b'1', 60, 40, b'1', b'0', 90, '2025-12-01 09:15:50.496163', 'GRADED', 60, '2025-12-01 10:08:27.689793', 2, '045465e2-1dfe-4649-ac8a-c543b53bdc44', '85c04523-b855-452b-9114-6a17aefbeb8a', 'bca872e7-628e-4346-94fa-f72a62fc1333', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('34d560a6-6c92-476b-a92c-9f9b80e55ad5', b'1', b'1', 'SIMULATION', '2026-02-03 08:50:06.188408', '2026-02-03 08:47:15.789585', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2026-02-03 08:50:06.188408', '2026-02-03 08:57:15.789066', NULL, b'1', 60, 5, b'1', b'0', 100, '2026-02-03 08:47:15.789066', 'GRADED', 10, '2026-02-03 08:50:06.195267', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('374a4669-e9c9-4253-bdbc-ad11456eb39b', b'1', b'1', 'SIMULATION', '2026-01-22 06:55:24.644005', '2026-01-22 06:41:34.272428', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1}}', 10, '2026-01-22 06:55:24.644005', '2026-01-22 06:51:34.267127', NULL, b'0', 60, 5, b'1', b'0', 0, '2026-01-22 06:41:34.267127', 'GRADED', 10, '2026-01-22 06:55:24.742364', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '39089247-4b8e-4dcc-9fda-d8479d86770f'),
('38bf5453-629e-40d8-987e-fa7540d2e64a', b'1', b'1', 'OFFICIAL', '2025-12-01 10:05:14.074278', '2025-12-01 09:12:41.146280', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":6.0,\"maxScore\":8.0,\"percentage\":75.0,\"correctCount\":6,\"totalCount\":8},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":8.0,\"maxScore\":9.0,\"percentage\":88.88888888888889,\"correctCount\":8,\"totalCount\":9},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":8.0,\"maxScore\":8.0,\"percentage\":100.0,\"correctCount\":8,\"totalCount\":8},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":7.0,\"maxScore\":7.0,\"percentage\":100.0,\"correctCount\":7,\"totalCount\":7}}', 60, '2025-12-01 10:05:14.074278', '2025-12-01 10:12:41.145989', NULL, b'1', 60, 40, b'1', b'0', 90, '2025-12-01 09:12:41.145989', 'GRADED', 60, '2025-12-01 10:05:14.094367', 2, '91ae78ad-ac1e-4416-a882-e0f5ad185d42', '85c04523-b855-452b-9114-6a17aefbeb8a', '93a11bcc-5f72-4e96-b246-4131a3425ac4', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2'),
('43b992c4-175b-4fb3-92aa-019ca6902704', b'1', b'1', 'SIMULATION', '2026-01-29 11:00:30.187433', '2026-01-29 10:54:12.828677', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":2.0,\"percentage\":50.0,\"correctCount\":1,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2}}', 15, '2026-01-29 11:00:30.187433', '2026-01-29 11:09:12.827927', NULL, b'1', 60, 10, b'1', b'0', 90, '2026-01-29 10:54:12.827927', 'GRADED', 15, '2026-01-29 11:00:30.196476', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('460dc931-f203-432a-a275-54d3420a46f0', b'1', b'1', 'SIMULATION', '2026-01-29 11:30:04.975282', '2026-01-29 11:27:08.074267', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2026-01-29 11:30:04.975282', '2026-01-29 11:37:08.073972', NULL, b'1', 60, 5, b'1', b'0', 80, '2026-01-29 11:27:08.073972', 'GRADED', 10, '2026-01-29 11:30:04.979179', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('4acfca51-e726-47e8-9a1f-a4c898abfb52', b'1', b'1', 'SIMULATION', '2026-01-29 13:35:24.617280', '2026-01-29 13:23:27.976263', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2}}', 10, '2026-01-29 13:35:24.617280', '2026-01-29 13:33:27.976009', NULL, b'0', 60, 10, b'1', b'0', 0, '2026-01-29 13:23:27.976009', 'GRADED', 10, '2026-01-29 13:35:24.630120', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('50bc96cd-df6c-4958-bd12-f26801ddaed6', b'1', b'1', 'OFFICIAL', '2026-01-29 13:27:22.779138', '2026-01-29 12:54:09.880874', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":5.0,\"maxScore\":8.0,\"percentage\":62.5,\"correctCount\":5,\"totalCount\":8},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":7.0,\"maxScore\":7.0,\"percentage\":100.0,\"correctCount\":7,\"totalCount\":7},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":9.0,\"maxScore\":9.0,\"percentage\":100.0,\"correctCount\":9,\"totalCount\":9},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":8.0,\"maxScore\":8.0,\"percentage\":100.0,\"correctCount\":8,\"totalCount\":8},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":5.0,\"maxScore\":8.0,\"percentage\":62.5,\"correctCount\":5,\"totalCount\":8}}', 60, '2026-01-29 13:27:22.779138', '2026-01-29 13:54:09.880484', NULL, b'1', 60, 40, b'1', b'0', 85, '2026-01-29 12:54:09.880484', 'GRADED', 60, '2026-01-29 13:27:22.790643', 2, '25460fbc-7ce7-4a69-9797-a80726360b70', '85c04523-b855-452b-9114-6a17aefbeb8a', '6ead9d9b-7c40-4565-a9d5-429c0c7ba7b9', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('565a44a7-9b82-4210-9569-4dcc8cd7d220', b'1', b'1', 'SIMULATION', '2025-12-01 09:11:10.664054', '2025-12-01 09:06:36.640659', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2025-12-01 09:11:10.664054', '2025-12-01 09:16:36.640476', NULL, b'1', 60, 5, b'1', b'0', 60, '2025-12-01 09:06:36.640476', 'GRADED', 10, '2025-12-01 09:11:10.670884', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2'),
('589e68aa-25bc-44a9-8e33-ca8f90a526a4', b'1', b'1', 'SIMULATION', '2026-01-29 11:27:17.256232', '2026-01-29 11:23:47.587936', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2026-01-29 11:27:17.256232', '2026-01-29 11:33:47.587576', NULL, b'1', 60, 5, b'1', b'0', 100, '2026-01-29 11:23:47.587576', 'GRADED', 10, '2026-01-29 11:27:17.260810', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', b'1', b'1', 'OFFICIAL', '2025-12-01 10:11:52.092102', '2025-12-01 09:16:30.388959', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":6.0,\"maxScore\":8.0,\"percentage\":75.0,\"correctCount\":6,\"totalCount\":8},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":7.0,\"maxScore\":9.0,\"percentage\":77.77777777777777,\"correctCount\":7,\"totalCount\":9},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":8.0,\"maxScore\":8.0,\"percentage\":100.0,\"correctCount\":8,\"totalCount\":8},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":8.0,\"maxScore\":8.0,\"percentage\":100.0,\"correctCount\":8,\"totalCount\":8},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":6.0,\"maxScore\":7.0,\"percentage\":85.71428571428571,\"correctCount\":6,\"totalCount\":7}}', 60, '2025-12-01 10:11:52.092102', '2025-12-01 10:16:30.388764', NULL, b'1', 60, 40, b'1', b'0', 87.5, '2025-12-01 09:16:30.388764', 'GRADED', 60, '2025-12-01 10:11:52.112055', 2, '6b8a5ced-9582-4e3a-bcbf-343ec351f3ba', '85c04523-b855-452b-9114-6a17aefbeb8a', '67da7898-1396-4f7a-9483-71ddf9f689c3', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('61c509d4-1a50-480d-b87c-a2584b01387d', b'1', b'1', 'SIMULATION', '2025-12-01 09:13:58.835037', '2025-12-01 09:07:00.249945', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1}}', 10, '2025-12-01 09:13:58.835037', '2025-12-01 09:17:00.249701', NULL, b'1', 60, 5, b'1', b'0', 80, '2025-12-01 09:07:00.249701', 'GRADED', 10, '2025-12-01 09:13:58.840435', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('66bf78be-ff0a-4da6-bd96-f1ebc7596889', b'1', b'1', 'SIMULATION', '2026-01-29 05:35:24.620517', '2026-01-29 05:22:03.828925', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1}}', 10, '2026-01-29 05:35:24.620517', '2026-01-29 05:32:03.827408', NULL, b'0', 60, 5, b'1', b'0', 0, '2026-01-29 05:22:03.827408', 'GRADED', 10, '2026-01-29 05:35:24.634199', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('68f26281-ddfb-491c-ac50-3ee70fdccbee', b'1', b'1', 'SIMULATION', '2026-01-24 13:10:24.614493', '2026-01-24 13:00:18.384986', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1}}', 10, '2026-01-24 13:10:24.614493', '2026-01-24 13:10:18.383684', NULL, b'0', 60, 5, b'1', b'0', 0, '2026-01-24 13:00:18.383684', 'GRADED', 10, '2026-01-24 13:10:24.621103', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('6ea1d885-4a59-4c7f-be3a-e2a3d46d8a49', b'1', b'1', 'SIMULATION', '2025-12-01 20:48:34.290966', '2025-12-01 20:46:22.949257', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2025-12-01 20:48:34.290966', '2025-12-01 20:56:22.943053', NULL, b'1', 60, 5, b'1', b'0', 60, '2025-12-01 20:46:22.943053', 'GRADED', 10, '2025-12-01 20:48:34.300556', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('818fc942-1f2a-4322-b823-0cdcb6cb322e', b'1', b'1', 'SIMULATION', '2026-01-24 19:25:24.621245', '2026-01-24 19:09:12.100680', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2}}', 15, '2026-01-24 19:25:24.621245', '2026-01-24 19:24:12.098925', NULL, b'0', 60, 10, b'1', b'0', 0, '2026-01-24 19:09:12.098925', 'GRADED', 15, '2026-01-24 19:25:24.635038', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('89ab3c64-3cc3-47aa-9bb4-75e4a741a36c', b'1', b'1', 'SIMULATION', '2026-01-29 10:52:47.595939', '2026-01-29 10:50:12.641006', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2026-01-29 10:52:47.595939', '2026-01-29 11:00:12.640002', NULL, b'1', 60, 5, b'1', b'0', 100, '2026-01-29 10:50:12.640002', 'GRADED', 10, '2026-01-29 10:52:47.609673', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('8c3f5295-1c35-438c-b94a-cb20efab1858', b'1', b'1', 'SIMULATION', '2025-12-02 19:25:04.187691', '2025-12-02 19:23:43.200816', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2025-12-02 19:25:04.187691', '2025-12-02 19:33:43.198417', NULL, b'1', 60, 5, b'1', b'0', 80, '2025-12-02 19:23:43.198417', 'GRADED', 10, '2025-12-02 19:25:04.197628', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('98a952fa-f7ed-4285-965c-211a259c00fa', b'1', b'1', 'SIMULATION', '2026-01-29 13:55:24.607314', '2026-01-29 13:42:30.210231', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1}}', 10, '2026-01-29 13:55:24.607314', '2026-01-29 13:52:30.209908', NULL, b'0', 60, 5, b'1', b'0', 0, '2026-01-29 13:42:30.209908', 'GRADED', 10, '2026-01-29 13:55:24.611315', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('9a16d3de-773a-4396-85da-50fbac9f8188', b'1', b'1', 'SIMULATION', '2026-01-29 11:49:22.153603', '2026-01-29 11:44:02.584375', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2}}', 10, '2026-01-29 11:49:22.153603', '2026-01-29 11:54:02.584070', NULL, b'1', 60, 10, b'1', b'0', 100, '2026-01-29 11:44:02.584070', 'GRADED', 10, '2026-01-29 11:49:22.160360', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('a11bea7f-6c96-4c8b-9aeb-856bc82f0776', b'1', b'1', 'OFFICIAL', '2025-12-01 09:52:32.414035', '2025-12-01 09:13:31.870369', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":8.0,\"maxScore\":9.0,\"percentage\":88.88888888888889,\"correctCount\":8,\"totalCount\":9},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":6.0,\"maxScore\":7.0,\"percentage\":85.71428571428571,\"correctCount\":6,\"totalCount\":7},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":8.0,\"maxScore\":9.0,\"percentage\":88.88888888888889,\"correctCount\":8,\"totalCount\":9},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":7.0,\"maxScore\":7.0,\"percentage\":100.0,\"correctCount\":7,\"totalCount\":7}}', 60, '2025-12-01 09:52:32.414035', '2025-12-01 10:13:31.870121', NULL, b'1', 60, 40, b'1', b'0', 90, '2025-12-01 09:13:31.870121', 'GRADED', 60, '2025-12-01 09:52:32.434158', 2, 'f43eda8e-42b6-4c38-bbd1-ac40973c8a6f', '85c04523-b855-452b-9114-6a17aefbeb8a', '039c4f6e-1e83-430e-9010-0c0650259c7d', 'a8c35c26-3c42-4fff-8342-4f9516676fbf'),
('af085684-492b-4f85-9738-4ad2ba0b0586', b'1', b'1', 'SIMULATION', '2025-12-01 20:51:16.296177', '2025-12-01 20:49:21.454084', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2025-12-01 20:51:16.296177', '2025-12-01 20:59:21.453849', NULL, b'1', 60, 5, b'1', b'0', 60, '2025-12-01 20:49:21.453849', 'GRADED', 10, '2025-12-01 20:51:16.300346', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('b072337c-d185-4948-8821-7bf477e4b789', b'1', b'1', 'SIMULATION', '2026-01-26 21:25:24.640195', '2026-01-26 21:06:19.298863', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2}}', 15, '2026-01-26 21:25:24.640195', '2026-01-26 21:21:19.297611', NULL, b'0', 60, 10, b'1', b'0', 0, '2026-01-26 21:06:19.297611', 'GRADED', 15, '2026-01-26 21:25:24.657600', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('b58fe0f3-8b09-4ba8-b03f-49953a033abf', b'1', b'1', 'OFFICIAL', '2026-01-29 14:21:25.603941', '2026-01-29 13:56:47.736757', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":5.0,\"maxScore\":6.0,\"percentage\":83.33333333333333,\"correctCount\":5,\"totalCount\":6},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":5.0,\"maxScore\":9.0,\"percentage\":55.55555555555556,\"correctCount\":5,\"totalCount\":9},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":8.0,\"maxScore\":9.0,\"percentage\":88.88888888888889,\"correctCount\":8,\"totalCount\":9},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8}}', 60, '2026-01-29 14:21:25.603941', '2026-01-29 14:56:47.736458', NULL, b'1', 60, 40, b'1', b'0', 80, '2026-01-29 13:56:47.736458', 'GRADED', 60, '2026-01-29 14:21:25.618598', 2, '6ce432da-8e11-4415-a0ad-e451777ffec4', '85c04523-b855-452b-9114-6a17aefbeb8a', '62187fd8-0aa5-4865-a2ab-9a021d97a00b', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5');
INSERT INTO `attempts` (`id`, `allow_flagging`, `allow_review`, `attempt_type`, `completed_at`, `created_at`, `domain_scores`, `duration_minutes`, `end_time`, `expiry_time`, `notes`, `passed`, `passing_score`, `question_count`, `randomize_options`, `randomize_questions`, `score`, `start_time`, `status`, `time_limit`, `updated_at`, `version`, `assignment_id`, `certification_id`, `exam_session_id`, `user_id`) VALUES
('c4bcfde1-0f64-432b-a1a2-3aea537aba8a', b'1', b'1', 'SIMULATION', '2025-12-01 09:11:49.848746', '2025-12-01 09:06:20.998589', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":2.0,\"percentage\":50.0,\"correctCount\":1,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2}}', 10, '2025-12-01 09:11:49.848746', '2025-12-01 09:16:20.997626', NULL, b'1', 60, 10, b'1', b'0', 70, '2025-12-01 09:06:20.997626', 'GRADED', 10, '2025-12-01 09:11:49.853690', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'a8c35c26-3c42-4fff-8342-4f9516676fbf'),
('c6843fab-002b-4ce6-9e29-8ecb1637fc8a', b'1', b'1', 'SIMULATION', '2026-01-24 18:42:18.734614', '2026-01-24 18:38:28.012494', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":0.0,\"maxScore\":2.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2}}', 15, '2026-01-24 18:42:18.734614', '2026-01-24 18:53:28.010304', NULL, b'1', 60, 10, b'1', b'0', 60, '2026-01-24 18:38:28.010304', 'GRADED', 15, '2026-01-24 18:42:18.748543', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', b'1', b'1', 'OFFICIAL', '2026-02-03 09:13:24.373049', '2026-02-03 08:54:03.133614', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":7.0,\"maxScore\":9.0,\"percentage\":77.77777777777777,\"correctCount\":7,\"totalCount\":9},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":5.0,\"maxScore\":7.0,\"percentage\":71.42857142857143,\"correctCount\":5,\"totalCount\":7},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":8.0,\"maxScore\":9.0,\"percentage\":88.88888888888889,\"correctCount\":8,\"totalCount\":9},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":6.0,\"maxScore\":6.0,\"percentage\":100.0,\"correctCount\":6,\"totalCount\":6},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":8.0,\"maxScore\":9.0,\"percentage\":88.88888888888889,\"correctCount\":8,\"totalCount\":9}}', 60, '2026-02-03 09:13:24.373049', '2026-02-03 09:54:03.132976', NULL, b'1', 60, 40, b'1', b'0', 85, '2026-02-03 08:54:03.132976', 'GRADED', 60, '2026-02-03 09:13:24.387794', 2, '02c11e45-12e9-43d0-90a8-6d89ea9ed36f', '85c04523-b855-452b-9114-6a17aefbeb8a', '11164a40-fa52-4fb0-a8e1-288f446ab30c', '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('c923e106-8d01-4ec1-bef3-227e4ec179db', b'1', b'1', 'SIMULATION', '2025-12-02 19:27:44.539124', '2025-12-02 19:25:51.316483', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2025-12-02 19:27:44.539124', '2025-12-02 19:35:51.316308', NULL, b'1', 60, 5, b'1', b'0', 100, '2025-12-02 19:25:51.316308', 'GRADED', 10, '2025-12-02 19:27:44.542821', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('cac250ca-c436-46cb-b49a-c97d2297ded2', b'1', b'1', 'SIMULATION', '2026-01-29 12:13:43.125307', '2026-01-29 12:11:58.225685', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2026-01-29 12:13:43.125307', '2026-01-29 12:21:58.220993', NULL, b'1', 60, 5, b'1', b'0', 100, '2026-01-29 12:11:58.220993', 'GRADED', 10, '2026-01-29 12:13:43.132945', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('d70334ef-973d-40ee-81df-ca23047b219a', b'1', b'1', 'SIMULATION', '2025-12-01 09:08:03.218171', '2025-12-01 09:06:30.879776', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 10, '2025-12-01 09:08:03.218171', '2025-12-01 09:16:30.879462', NULL, b'1', 60, 5, b'1', b'0', 100, '2025-12-01 09:06:30.879462', 'GRADED', 10, '2025-12-01 09:08:03.222715', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'a2433ade-7a34-48ad-a98f-76b47c957d65'),
('e31a2d92-8837-4963-9141-7ed648eaf946', b'1', b'1', 'SIMULATION', '2026-01-29 11:26:47.073360', '2026-01-29 11:22:42.868922', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":1.0,\"maxScore\":2.0,\"percentage\":50.0,\"correctCount\":1,\"totalCount\":2},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":2.0,\"percentage\":50.0,\"correctCount\":1,\"totalCount\":2},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":2.0,\"maxScore\":2.0,\"percentage\":100.0,\"correctCount\":2,\"totalCount\":2}}', 10, '2026-01-29 11:26:47.073360', '2026-01-29 11:32:42.867817', NULL, b'1', 60, 10, b'1', b'0', 80, '2026-01-29 11:22:42.867817', 'GRADED', 10, '2026-01-29 11:26:47.079484', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('f8c66660-6b85-4f9f-9869-204ab69c3179', b'1', b'1', 'SIMULATION', '2026-01-29 11:27:01.123523', '2026-01-29 11:22:56.099763', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":1.0,\"maxScore\":1.0,\"percentage\":100.0,\"correctCount\":1,\"totalCount\":1}}', 15, '2026-01-29 11:27:01.123523', '2026-01-29 11:37:56.099298', NULL, b'1', 60, 5, b'1', b'0', 80, '2026-01-29 11:22:56.099298', 'GRADED', 15, '2026-01-29 11:27:01.129637', 2, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('f908d06f-3a8d-42fa-bb7e-6af08a530448', b'1', b'1', 'OFFICIAL', '2026-01-29 13:17:14.467780', '2026-01-29 12:38:20.391923', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":8.0,\"maxScore\":8.0,\"percentage\":100.0,\"correctCount\":8,\"totalCount\":8},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":7.0,\"maxScore\":7.0,\"percentage\":100.0,\"correctCount\":7,\"totalCount\":7},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":8.0,\"maxScore\":8.0,\"percentage\":100.0,\"correctCount\":8,\"totalCount\":8},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":8.0,\"maxScore\":8.0,\"percentage\":100.0,\"correctCount\":8,\"totalCount\":8},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":7.0,\"maxScore\":8.0,\"percentage\":87.5,\"correctCount\":7,\"totalCount\":8}}', 60, '2026-01-29 13:17:14.467780', '2026-01-29 13:38:20.391491', NULL, b'1', 60, 40, b'1', b'0', 97.43589743589743, '2026-01-29 12:38:20.391491', 'GRADED', 60, '2026-01-29 13:17:14.477152', 2, '92468670-d26c-44c7-8b90-1754f167a8f9', '85c04523-b855-452b-9114-6a17aefbeb8a', '0139d742-463a-49de-94b1-cd4c20ad4833', '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('fcee5bc4-0633-418e-a231-018a1fb77fad', b'1', b'1', 'SIMULATION', '2025-12-01 09:13:31.078137', '2025-12-01 09:06:46.376334', '{\"Domínio 3: Sensibilização para a Entrega e Benefícios\":{\"domainName\":\"Domínio 3: Sensibilização para a Entrega e Benefícios\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 1: Fundamentos do Framework GPMOi™\":{\"domainName\":\"Domínio 1: Fundamentos do Framework GPMOi™\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 2: Noções básicas de governação e alinhamento\":{\"domainName\":\"Domínio 2: Noções básicas de governação e alinhamento\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 5: Inovação e Preparação para o Futuro Introdução\":{\"domainName\":\"Domínio 5: Inovação e Preparação para o Futuro Introdução\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1},\"Domínio 4: Sensibilização sobre Pessoas e Cultura\":{\"domainName\":\"Domínio 4: Sensibilização sobre Pessoas e Cultura\",\"score\":0.0,\"maxScore\":1.0,\"percentage\":0.0,\"correctCount\":0,\"totalCount\":1}}', 10, '2025-12-01 09:13:31.078137', '2025-12-01 09:16:46.376057', NULL, b'0', 60, 5, b'1', b'0', 0, '2025-12-01 09:06:46.376057', 'GRADED', 10, '2025-12-01 09:14:21.865982', 3, NULL, '85c04523-b855-452b-9114-6a17aefbeb8a', NULL, '420fdd88-2b75-40ce-9dd6-8da9bad79fb8');

-- --------------------------------------------------------

--
-- Estrutura para tabela `attempt_questions`
--

CREATE TABLE `attempt_questions` (
  `id` varchar(255) NOT NULL,
  `answered` bit(1) NOT NULL,
  `correct` bit(1) DEFAULT NULL,
  `display_order` int(11) NOT NULL,
  `flagged` bit(1) NOT NULL,
  `time_spent` int(11) DEFAULT NULL,
  `attempt_id` varchar(255) NOT NULL,
  `question_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `attempt_questions`
--

INSERT INTO `attempt_questions` (`id`, `answered`, `correct`, `display_order`, `flagged`, `time_spent`, `attempt_id`, `question_id`) VALUES
('001b13cc-ddee-4620-81af-2a3127f8c595', b'1', b'1', 38, b'0', 39, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '1a2ee37c-1f24-466a-b59a-7970a2d56d3f'),
('016e2a9a-c0f4-43ed-b485-19629dadff9f', b'1', b'1', 7, b'0', 53, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '920d60e9-297e-4131-acba-0b211c16634d'),
('0275b846-f705-40c6-b70a-3b5bba1366fa', b'1', b'0', 4, b'0', 34, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('02c04f10-3de2-4f0c-9535-8c48cca219a1', b'1', b'0', 4, b'0', 25, 'af085684-492b-4f85-9738-4ad2ba0b0586', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('034e0f66-5330-484f-91bc-ba64e611e973', b'1', b'1', 11, b'0', 42, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('03501f18-b52b-4967-b8d0-0ea516e88c9e', b'1', b'1', 3, b'0', 112, '61c509d4-1a50-480d-b87c-a2584b01387d', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('0350bb68-2799-429b-b956-418f96c6e04b', b'1', b'1', 40, b'0', 62, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('03c322c4-1840-49a6-8be1-cfb7fc3883a2', b'1', b'1', 3, b'0', 54, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('04bb9341-9759-4a36-bcdb-76db26cf4d2f', b'1', b'1', 3, b'0', 33, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '8bf3fc5c-ee88-4e2b-aabd-c442b0e81437'),
('04ef450a-8271-40cf-a3cf-9eefe15d154a', b'1', b'0', 29, b'0', 95, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('055bbf2f-c9b8-4ccd-8825-de840a964fc2', b'1', b'1', 4, b'0', 12, '589e68aa-25bc-44a9-8e33-ca8f90a526a4', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('05dcde75-9e8c-481e-b2ce-d52cc1d213be', b'1', b'1', 17, b'0', 75, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('061307e8-8d87-48f0-a392-653b6c1c8088', b'1', b'0', 10, b'0', 50, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('06ac481c-035e-4573-b38e-9838233d2989', b'0', b'0', 4, b'0', NULL, '374a4669-e9c9-4253-bdbc-ad11456eb39b', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('070f9ad9-70c3-4a4e-b66b-cc2e6795ef7d', b'1', b'0', 35, b'0', 67, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('072f0d76-3e8d-4123-a34e-822be1387f9a', b'0', b'0', 9, b'0', NULL, '4acfca51-e726-47e8-9a1f-a4c898abfb52', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('07718459-afd7-48f0-87b9-000505bd2bd4', b'1', b'1', 2, b'0', 39, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('07820e91-7a25-4c45-9743-ccadb398460c', b'1', b'1', 38, b'0', 20, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '83ea719a-fafc-4899-8e76-d0c168575a82'),
('087caf1f-80cd-41e7-9821-0e1ebbba9022', b'1', b'1', 36, b'0', 32, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('0933966f-af4e-4d96-b21d-b5c05fb5318b', b'1', b'0', 29, b'0', 48, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('0a07c3a9-36ce-4ef8-86f4-011213acaf9b', b'1', b'1', 7, b'0', 16, 'e31a2d92-8837-4963-9141-7ed648eaf946', '8d960f6f-acb4-43c0-89aa-7e2ec8be0c52'),
('0a61f325-3e0b-44e4-94d1-625e0dfe6ce9', b'1', b'1', 13, b'0', 21, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('0a75a029-eff5-486b-a45e-68d27b4cfa89', b'0', b'0', 5, b'0', NULL, '374a4669-e9c9-4253-bdbc-ad11456eb39b', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('0ac952b2-b298-467a-b812-bfd184b05ef0', b'1', b'1', 32, b'0', 50, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '920d60e9-297e-4131-acba-0b211c16634d'),
('0afe8ea9-1d04-45b5-afc3-09fa6ec80cc8', b'0', b'0', 7, b'0', NULL, '818fc942-1f2a-4322-b823-0cdcb6cb322e', 'ba06689e-20f9-48f9-834c-21f4da657e76'),
('0b691579-4cc2-4a5b-9389-7873ae54cf61', b'1', b'1', 21, b'0', 108, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('0c665362-a679-4b6b-bbcf-f106bc91a33d', b'1', b'0', 32, b'0', 46, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('0c917aa1-247b-4fb7-bf9e-76421762749e', b'1', b'1', 5, b'0', 96, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '920d60e9-297e-4131-acba-0b211c16634d'),
('0cd789a8-895d-46c1-a905-8061a2d33cae', b'1', b'1', 8, b'0', 64, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('0cde9edf-f7e5-4c48-bc93-27096eb664bb', b'1', b'1', 17, b'0', 31, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '0666facb-fea3-4940-a973-bcc54ada0647'),
('0d4f61ee-b320-4426-83e0-b9ae12d8a9c7', b'1', b'1', 39, b'0', 41, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '5524f43e-5224-4bdd-b5da-1a03797d94d6'),
('0d8a8d10-0dc7-44ee-9fca-1f99bd1fa495', b'1', b'1', 14, b'0', 166, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('0d947196-8813-4c0c-b5c5-7a8ad156aba8', b'1', b'1', 13, b'0', 78, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '580a1a41-fc48-4978-899b-4958e023f856'),
('0e124702-c077-4e36-a292-dd61bee4563b', b'1', b'1', 3, b'0', 10, '34d560a6-6c92-476b-a92c-9f9b80e55ad5', '0666facb-fea3-4940-a973-bcc54ada0647'),
('0e69cf90-926b-4258-835a-948b266fceaf', b'1', b'1', 36, b'0', 36, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('0e861e92-c5ae-47c7-b063-900a81f4735f', b'1', b'0', 27, b'0', 98, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('0ed77989-20db-46f1-83d4-cbe7ca265510', b'1', b'1', 6, b'0', 57, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('0eddf7bb-e119-47fd-9de7-6a1b20129442', b'0', b'0', 2, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('10141d24-8ed9-4083-b8f4-7ffdb392d731', b'1', b'1', 23, b'0', 11, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('102d6980-37b8-4af9-ad78-06bd4517ba7a', b'1', b'1', 9, b'0', 74, '43b992c4-175b-4fb3-92aa-019ca6902704', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('10362a21-5fd3-4359-ace3-6886e4c64adb', b'1', b'1', 3, b'0', 53, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('11df9d5d-773a-4311-bc86-04b9acfefd2a', b'1', b'1', 15, b'0', 46, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('1233784d-089c-424e-b1b0-d776b7170062', b'1', b'1', 2, b'0', 52, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '45189219-4dc9-4672-a135-18d014382b3f'),
('133af22d-8c66-475a-998f-fa9ded2a2fa1', b'1', b'0', 30, b'0', 95, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('137bed65-2456-44a7-be8d-7214730d7d52', b'1', b'1', 37, b'0', 21, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('13a9d0a8-8ceb-4a90-ab7d-92f243b25cf2', b'1', b'0', 25, b'0', 171, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('13fe7250-9b07-4a0c-8c6d-c09ac6729716', b'1', b'1', 2, b'0', 34, '9a16d3de-773a-4396-85da-50fbac9f8188', '920d60e9-297e-4131-acba-0b211c16634d'),
('1427bd7e-1b57-44bc-ab8f-5ed5ab38e356', b'1', b'1', 34, b'0', 18, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '88822f99-73ca-477a-a726-30f2d05a1d3b'),
('153b97e3-5d81-4e99-895b-9e1e49ef4ae6', b'1', b'0', 35, b'0', 49, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('157e5ec0-3b90-497d-847b-0d65937e7fae', b'1', b'1', 31, b'0', 49, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('187c9435-e1c5-4b68-9dc6-f9bc66afa6f2', b'1', b'1', 15, b'0', 34, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('19589835-3e9d-444f-b3b1-c069efcdcaec', b'1', b'1', 5, b'0', 25, '9a16d3de-773a-4396-85da-50fbac9f8188', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('196e4e46-05e8-4558-8033-f2f676f58b76', b'1', b'1', 8, b'0', 60, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('1a86083c-5a3a-455b-a533-724c548fcb14', b'1', b'1', 40, b'0', 131, '38bf5453-629e-40d8-987e-fa7540d2e64a', '5524f43e-5224-4bdd-b5da-1a03797d94d6'),
('1a90ac8f-b0c7-4cae-89b0-d615940eadcd', b'1', b'1', 18, b'0', 21, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('1a99c73b-9701-4c7e-bcfd-532fab2946f4', b'1', b'1', 1, b'0', 14, '8c3f5295-1c35-438c-b94a-cb20efab1858', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('1b0e59db-bb7d-4fee-a120-82fc43eb3d59', b'1', b'1', 24, b'0', 88, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('1c0f00ab-b2eb-4c1c-9bfc-a41ace14d961', b'1', b'1', 3, b'0', 32, '43b992c4-175b-4fb3-92aa-019ca6902704', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('1c782f00-374c-446f-90f1-266835339dbf', b'1', b'1', 11, b'0', 96, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('1d0059e2-01e5-4760-9801-e0889eb364ac', b'1', b'1', 27, b'0', 38, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '3c55be4e-75ba-4c1b-82b0-853c9519b673'),
('1d0aa482-a52a-4b45-bc52-08d5389dbbed', b'1', b'1', 11, b'0', 30, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('1d15573c-4cec-4e71-bed1-ed2860dcf372', b'1', b'1', 3, b'0', 21, 'cac250ca-c436-46cb-b49a-c97d2297ded2', '0666facb-fea3-4940-a973-bcc54ada0647'),
('1de150ed-5dbd-43da-999e-2ba55063090d', b'1', b'0', 36, b'0', 65, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('1e26fbe0-40d9-464a-8144-6954fa056333', b'1', b'0', 16, b'0', 21, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('1e5ca610-77f2-4609-98b6-9fc7ebc90eb5', b'1', b'1', 12, b'0', 40, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('1e8ca6fd-a96a-4af5-90bf-2270cc173eea', b'1', b'1', 26, b'0', 74, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('1f2a13fe-24ac-444c-8769-a04dd070ae49', b'1', b'1', 12, b'0', 32, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('1f3b5276-6d07-4613-adf6-d345efcd1b03', b'1', b'1', 25, b'0', 104, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('1f416e26-f371-4116-9b4f-986c98113566', b'1', b'1', 5, b'0', 32, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('1fcd792a-dd73-4af2-9d2b-130c01711399', b'1', b'1', 40, b'0', 54, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'b53b240a-4cd5-48a2-b0e9-03733a91a401'),
('1fdb589a-4b5c-469f-92a7-a777ae44358a', b'1', b'1', 36, b'0', 13, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('1ffc3081-e870-4df3-9742-da1c42bda3c1', b'1', b'1', 20, b'0', 22, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('200b87fa-42b6-46fe-afa1-90647dc50072', b'1', b'1', 1, b'0', 33, '014e867b-c1f2-4c1e-939d-99809f34c33e', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('2079c8cc-401e-4452-830e-85f74888b716', b'1', b'1', 1, b'0', 30, '565a44a7-9b82-4210-9569-4dcc8cd7d220', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('2083752f-003a-48c9-b039-db01f87546df', b'1', b'1', 26, b'0', 111, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('20955220-0544-4f23-a740-59d59df0b492', b'1', b'1', 1, b'0', 57, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('2216728d-27ae-4eff-aea2-c0e2bc07c2c9', b'1', b'1', 3, b'0', 11, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('2284dbac-fcff-41fb-ad3a-37a9aa20d3ab', b'1', b'1', 9, b'0', 19, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('228a43f0-b607-4b32-8d47-312b7279cc3d', b'1', b'1', 29, b'0', 44, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('22c29da9-3cbc-48d8-a58d-a8f83429128d', b'1', b'1', 32, b'0', 26, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('231fb081-e563-4d56-9ca9-b84fd65f8efe', b'1', b'1', 35, b'0', 27, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '88822f99-73ca-477a-a726-30f2d05a1d3b'),
('23211c9e-65a8-4b6c-bec5-55f2b22bf6a7', b'1', b'1', 23, b'0', 23, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('237c2917-9b0c-45a8-b210-3bd1d121d234', b'1', b'1', 19, b'0', 75, '38bf5453-629e-40d8-987e-fa7540d2e64a', '580a1a41-fc48-4978-899b-4958e023f856'),
('23cf73e0-be6f-4941-be49-a04a9fed7fb0', b'0', b'0', 5, b'0', 0, 'fcee5bc4-0633-418e-a231-018a1fb77fad', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('24c26afe-7ef9-4bcd-818a-35d35ec48da0', b'0', b'0', 3, b'0', 0, 'fcee5bc4-0633-418e-a231-018a1fb77fad', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('24e3c82c-7bd3-4c89-aa0f-b840aa3d7fea', b'1', b'1', 3, b'0', 39, '89ab3c64-3cc3-47aa-9bb4-75e4a741a36c', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('2689fbb3-a796-4fef-bfe2-ba6625509ea8', b'1', b'1', 20, b'0', 12, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('2703e039-6436-44c5-b543-a9d016e33b85', b'1', b'1', 4, b'0', 16, '0b6ccbae-5159-4360-8372-9d50cc267856', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('2774b9b4-0c4e-465d-a363-35e764b3c1ba', b'1', b'1', 28, b'0', 33, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'a357a043-6668-4da0-a4cc-406be5331cda'),
('28971c5c-ba77-4586-9a49-160f7a902ac3', b'1', b'1', 32, b'0', 219, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('289cb478-9eee-491d-80e9-f424b4d36497', b'1', b'1', 3, b'0', 65, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'c5847815-83c9-4eb2-9f8f-43e730a1811f'),
('28a6b798-e09f-43a5-91ca-7e48a8ce98ba', b'1', b'1', 6, b'0', 37, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('28def78c-7135-4221-aade-df4aa6820f37', b'1', b'1', 10, b'0', 35, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('294f2d5e-30ee-468a-bed6-013e9f94e3de', b'1', b'1', 22, b'0', 40, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('297e88d9-13de-4029-b633-7090c6de533b', b'1', b'1', 1, b'0', 9, 'd70334ef-973d-40ee-81df-ca23047b219a', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('2996f2a7-d407-498d-99ca-897c99783a7d', b'1', b'1', 10, b'0', 24, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('29c7e14f-1ebc-4e6e-b579-9170eedfc682', b'1', b'0', 5, b'0', 134, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('29c8a4e0-5bea-47b7-a8e8-7a302875bec1', b'1', b'1', 10, b'0', 0, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('29ec81f8-6f7b-4cac-8d87-060e0821cdfb', b'1', b'0', 39, b'0', 15, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('2ab1bf0b-6141-4844-967c-967b42bad92f', b'0', b'0', 1, b'0', NULL, '68f26281-ddfb-491c-ac50-3ee70fdccbee', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('2ab2210a-9123-4846-b092-85b346a53d5c', b'1', b'0', 9, b'0', 18, 'e31a2d92-8837-4963-9141-7ed648eaf946', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('2b2e03ae-3970-424f-b35e-92e95bc6053a', b'1', b'1', 21, b'0', 194, '38bf5453-629e-40d8-987e-fa7540d2e64a', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('2b86d523-15df-4228-a4cb-6aff946aaa4d', b'1', b'0', 7, b'0', 80, '38bf5453-629e-40d8-987e-fa7540d2e64a', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('2e21e3ff-071c-45cf-963a-8fb125a9bc8a', b'1', b'1', 26, b'0', 33, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('2eba381a-d6a0-4925-b268-e6b7a5133e16', b'1', b'1', 23, b'0', 163, '38bf5453-629e-40d8-987e-fa7540d2e64a', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('2f196c86-a3a0-479d-afe5-c47d5e6cad41', b'1', b'1', 20, b'0', 12, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('2f85092c-fe4a-4ac6-b3e4-eba3d8d3a18f', b'1', b'1', 5, b'0', 15, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('2fadac04-0b3f-4e83-868b-0228f9504026', b'1', b'1', 2, b'0', 30, '61c509d4-1a50-480d-b87c-a2584b01387d', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('2fe146d6-8bde-440d-a3f2-2e5182c7f1a0', b'1', b'1', 11, b'0', 14, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('30369828-7a3f-4a91-9097-749778da292e', b'1', b'1', 1, b'0', 127, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('30c0e062-b8a1-45b7-97da-a0b0883da0b6', b'1', b'1', 40, b'0', 95, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'a9a9ef9f-a737-4aee-bcbf-f735881cbd67'),
('317edcf6-028e-4bde-bcab-bc9e22a1fd6d', b'1', b'0', 7, b'0', 69, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('31dca9cd-96f0-4ab6-ae44-965b2ebe6ac2', b'1', b'1', 31, b'0', 59, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '920d60e9-297e-4131-acba-0b211c16634d'),
('31e02b1b-3440-48c3-85d2-f64e4d6986b8', b'1', b'1', 20, b'0', 18, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('3200a96c-c69f-4e94-b14a-c8ee757b907e', b'1', b'1', 2, b'0', 27, '1f4a3be4-ab9d-40a7-808f-a068c47780fe', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('32322958-92dc-4120-9836-d590d1b4b4cb', b'1', b'1', 6, b'0', 26, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '920d60e9-297e-4131-acba-0b211c16634d'),
('325de2c9-2c5c-41c6-94ee-7950c14963f3', b'0', b'0', 3, b'0', 42, 'f8c66660-6b85-4f9f-9869-204ab69c3179', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('33251853-2793-4fc6-adc0-943713747275', b'1', b'1', 5, b'0', 0, 'c923e106-8d01-4ec1-bef3-227e4ec179db', '920d60e9-297e-4131-acba-0b211c16634d'),
('33b05d00-d2b9-413f-a182-8b05f962b468', b'0', b'0', 2, b'0', NULL, '818fc942-1f2a-4322-b823-0cdcb6cb322e', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('34148628-e540-413c-93d0-873490292a53', b'1', b'1', 2, b'0', 58, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('34a779ee-140a-461f-b340-246ce4ea7ab1', b'1', b'0', 2, b'0', 42, '6ea1d885-4a59-4c7f-be3a-e2a3d46d8a49', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('34b62c66-245b-4630-810f-03fdd2bbff23', b'0', b'0', 6, b'0', NULL, '4acfca51-e726-47e8-9a1f-a4c898abfb52', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('35ae2953-c636-4c77-96bd-3cc3792eb4ba', b'1', b'1', 4, b'0', 16, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('37257690-5d2a-4450-a409-74fb5e166249', b'1', b'1', 29, b'0', 17, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('3737cd52-04e5-42b8-b04c-5e27e17e132b', b'1', b'1', 1, b'0', 66, 'f8c66660-6b85-4f9f-9869-204ab69c3179', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('37c9c43d-246d-4c8c-b951-5a5893148ea1', b'1', b'1', 1, b'0', 26, '34d560a6-6c92-476b-a92c-9f9b80e55ad5', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('37fbb0c0-b818-428a-bbb0-9ba2f48e1647', b'1', b'1', 20, b'0', 49, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('3817526d-07bc-45c4-b495-3daf4c9ccde2', b'1', b'1', 31, b'0', 35, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '8bf3fc5c-ee88-4e2b-aabd-c442b0e81437'),
('38195bb1-b6fb-49bc-90c7-5e04a21783e9', b'1', b'1', 30, b'0', 24, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('39693032-e923-4529-b30e-936aca76732a', b'1', b'1', 27, b'0', 41, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('3a51803b-e9f1-4710-80f8-d866dfd66410', b'0', b'0', 5, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('3a7945b8-a4dd-4d9e-8edb-5d52c78aef2d', b'1', b'1', 1, b'0', 39, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('3aaa6399-a3ef-4daf-a564-0a6304e7f052', b'1', b'1', 22, b'0', 20, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('3c31ace0-1e6d-4b89-a1ce-2fda89dc4143', b'1', b'1', 18, b'0', 30, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('3c6d6dd3-6a76-4018-b33f-ff4bca7cd8f3', b'1', b'1', 16, b'0', 107, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('3ca39d4a-b08f-455c-850f-43f5e1abd098', b'1', b'1', 4, b'0', 21, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('3ce22b4b-2a17-475b-9f7c-f01bfaa695d6', b'1', b'1', 7, b'0', 29, '43b992c4-175b-4fb3-92aa-019ca6902704', '275d1d2b-ee66-4b21-b45c-79f00ef1db88'),
('3d601a95-1306-486a-a051-ca87ce717f40', b'1', b'1', 37, b'0', 15, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '8d960f6f-acb4-43c0-89aa-7e2ec8be0c52'),
('3f34f7b1-c066-4dc3-bb86-528128adcfda', b'1', b'1', 2, b'0', 23, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '7481b1ec-e880-4b27-afdc-4bc0d0837920'),
('3fba7fbd-05c8-4c4a-9650-c7fd089a2dff', b'1', b'1', 22, b'0', 33, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('40387c73-aa7e-47fc-bbf5-62e67591a344', b'1', b'0', 30, b'0', 57, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'a659cf74-74fb-4853-89d7-0f8b28f510fa'),
('4098ba61-9f33-42ff-b740-b12f1be98ae4', b'1', b'1', 1, b'0', 42, '61c509d4-1a50-480d-b87c-a2584b01387d', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('40b084cf-6dad-4b98-b93e-0843f54a679e', b'1', b'0', 24, b'0', 39, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('40dc55a4-e00f-4f20-a457-b460ff1e6bf6', b'1', b'1', 1, b'0', 25, 'cac250ca-c436-46cb-b49a-c97d2297ded2', '3c55be4e-75ba-4c1b-82b0-853c9519b673'),
('4124820f-7f31-4d59-bfa7-17923417abb4', b'1', b'1', 5, b'0', 66, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('41734430-5145-4413-8e37-a6996433da98', b'1', b'1', 34, b'0', 44, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('421cdd27-19ae-48e9-8e51-77ab4728aeae', b'1', b'0', 30, b'0', 12, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('43a4230f-1903-4c9a-92ad-548cbe5434f4', b'1', b'1', 37, b'0', 7, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('43cf10d8-7cf4-40d9-a8d1-b1738154ac7c', b'1', b'1', 24, b'0', 87, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('43e181ba-88fa-4d2e-ab58-6781ee74286d', b'1', b'1', 2, b'0', 14, 'cac250ca-c436-46cb-b49a-c97d2297ded2', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('443d07f4-1eea-48fa-a11a-dd267e367b83', b'1', b'1', 6, b'0', 21, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('44b0d7a7-2b0e-4b87-bbd8-47a87afa17a7', b'1', b'1', 1, b'0', 38, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('4508040d-7b30-4ecf-b371-a0b65486869d', b'1', b'0', 6, b'0', 65, '0b6ccbae-5159-4360-8372-9d50cc267856', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('451efd99-df23-4fe5-b7fe-7a050e6fcc7c', b'1', b'1', 2, b'0', 32, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('4572b81d-bbe4-4acd-a877-e6312f37887a', b'1', b'1', 3, b'0', 28, '182f49d1-9676-4bd3-a108-58eb6074f693', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('45778ac1-bbdb-4428-8dd8-796497af7270', b'1', b'1', 7, b'0', 9, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', '275d1d2b-ee66-4b21-b45c-79f00ef1db88'),
('4628f5ea-88d7-44f0-aa84-663ac4a71564', b'1', b'0', 4, b'0', 19, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('467ab5b7-e1c4-4b96-8cef-60736ba4d7e7', b'1', b'1', 1, b'0', 35, '43b992c4-175b-4fb3-92aa-019ca6902704', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('47d25087-3292-40c3-a0d8-aa451bb2accd', b'1', b'1', 21, b'0', 270, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('47f9862f-2b1d-4411-9d00-fc35cb61a090', b'1', b'1', 4, b'0', 161, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'f711584f-80a2-48b1-b045-3fe02e2325a1'),
('4854c43d-cb3c-4461-b6ca-34c87ed75dd3', b'0', b'0', 4, b'0', 0, '66bf78be-ff0a-4da6-bd96-f1ebc7596889', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('48ae7f83-29c1-48b7-b425-009f92ea59e1', b'1', b'1', 7, b'0', 20, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', 'e57575cf-f563-4930-ac0b-68e14f4c6d3e'),
('491c02b0-8cf8-4b11-95ae-3540d3992e4a', b'1', b'1', 30, b'0', 35, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('49541205-d0ee-4572-afb7-220cc3ad4789', b'0', b'0', 8, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('4a2112b6-9007-493f-952a-c822ebe29b4e', b'1', b'1', 5, b'0', 0, '1f4a3be4-ab9d-40a7-808f-a068c47780fe', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('4a9e0036-15b4-42b2-8d56-189283fc5b07', b'1', b'1', 35, b'0', 127, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('4b73674d-0e6b-4f7d-8efd-d83245882fa7', b'1', b'0', 38, b'0', 36, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '50127fef-b8c7-4f54-bc3c-2a860a7eaf13'),
('4ba2c09c-d144-409c-92d1-77d842fc59b4', b'1', b'1', 23, b'0', 8, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('4beba320-b0ef-4275-bdfb-f97bcbb5f61e', b'1', b'1', 31, b'0', 39, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('4c712321-07c1-4c36-bfa5-54d5685c00ca', b'1', b'1', 11, b'0', 44, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('4c949820-3375-452b-825f-e4a63cf143e2', b'1', b'0', 15, b'0', 54, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('4ce80ba5-7340-4c3e-9edb-f7e75dffe862', b'1', b'0', 3, b'0', 0, '4acfca51-e726-47e8-9a1f-a4c898abfb52', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('4cf885a8-ebc6-4057-9fbc-8e95c3f78322', b'1', b'1', 9, b'0', 57, '9a16d3de-773a-4396-85da-50fbac9f8188', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('4d45750a-a7be-418c-9068-7541e319eb13', b'1', b'1', 14, b'0', 74, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('4d5413ec-0474-405f-aed1-3d7d6df46e3a', b'1', b'1', 8, b'0', 43, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('4e5c7956-fbd3-4d39-8e91-0fe0344c8f19', b'1', b'1', 2, b'0', 27, '34d560a6-6c92-476b-a92c-9f9b80e55ad5', '920d60e9-297e-4131-acba-0b211c16634d'),
('4e71f450-3442-4e5a-a07a-68223d523bed', b'0', b'0', 2, b'0', 0, 'fcee5bc4-0633-418e-a231-018a1fb77fad', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('4ee44e24-be0b-42be-bf13-86b61fa9ea78', b'1', b'1', 22, b'0', 151, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('4f6bd5d5-478b-4495-822e-bc9480cb9f5a', b'1', b'1', 35, b'0', 12, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('4f9dc00b-0749-4a82-ba05-8acf1d60ad11', b'0', b'0', 3, b'0', NULL, '374a4669-e9c9-4253-bdbc-ad11456eb39b', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('501a8138-8bd6-4924-a542-e992e7eb54d7', b'1', b'0', 2, b'0', 46, 'af085684-492b-4f85-9738-4ad2ba0b0586', '580a1a41-fc48-4978-899b-4958e023f856'),
('503f1616-bfa0-4189-a0eb-af7bea290ca4', b'1', b'1', 3, b'0', 11, '8c3f5295-1c35-438c-b94a-cb20efab1858', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('50422693-5ab2-4116-bc00-8c31f102d9d9', b'1', b'1', 13, b'0', 54, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('506554da-036d-46bd-a336-3db95aec3a9c', b'1', b'0', 3, b'0', 11, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('509c705d-fb6a-4128-a5dc-73b62bc2df23', b'1', b'1', 25, b'0', 99, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('50dca683-adba-4e14-af9a-bcf5febb0540', b'1', b'1', 5, b'0', 56, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('51f16f3c-0959-43ae-b469-a8539dd032b6', b'0', b'0', 3, b'0', NULL, '818fc942-1f2a-4322-b823-0cdcb6cb322e', '580a1a41-fc48-4978-899b-4958e023f856'),
('52438dcb-cd99-4a5d-9f70-db624b12527a', b'1', b'0', 24, b'0', 30, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('528a3432-e7b1-4056-b9fe-90aabd978421', b'1', b'1', 5, b'0', 0, '014e867b-c1f2-4c1e-939d-99809f34c33e', '920d60e9-297e-4131-acba-0b211c16634d'),
('53c0183a-de82-46c8-b6b2-18e886815120', b'1', b'1', 21, b'0', 178, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('5478af86-e38a-4c9e-947f-9c6276f33ad3', b'1', b'0', 8, b'0', 30, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', 'a659cf74-74fb-4853-89d7-0f8b28f510fa'),
('5507a44b-14c3-42ea-b9d8-9cde79faa9de', b'1', b'0', 2, b'0', 33, '460dc931-f203-432a-a275-54d3420a46f0', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('55f10b82-4da0-491a-a509-bac716c40aff', b'1', b'1', 12, b'0', 22, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('56e40091-1c0e-4c86-a777-302054a3edd7', b'1', b'0', 2, b'0', 25, '182f49d1-9676-4bd3-a108-58eb6074f693', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('57155752-3ec5-414c-b69f-15b687aa5a0c', b'0', b'0', 5, b'0', NULL, '68f26281-ddfb-491c-ac50-3ee70fdccbee', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('577d7483-d4a8-47bb-a53b-1a57cf876fca', b'1', b'1', 1, b'0', 47, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', '83ea719a-fafc-4899-8e76-d0c168575a82'),
('57da33cc-e43f-4054-a45b-55bf2544a919', b'1', b'1', 10, b'0', 42, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '0666facb-fea3-4940-a973-bcc54ada0647'),
('5819521c-d3d6-4806-a6bd-c627dda92722', b'1', b'1', 35, b'0', 42, '38bf5453-629e-40d8-987e-fa7540d2e64a', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('58515262-0348-4347-a828-767c91fd6e33', b'1', b'1', 5, b'0', 0, 'f8c66660-6b85-4f9f-9869-204ab69c3179', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('5858b9cf-38e7-46df-be8e-2292393dad2b', b'1', b'1', 39, b'0', 11, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '8d960f6f-acb4-43c0-89aa-7e2ec8be0c52'),
('585b6fdb-12a0-4173-8dce-da19eeed7565', b'1', b'1', 10, b'0', 0, '9a16d3de-773a-4396-85da-50fbac9f8188', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('5938bb50-976b-4fbc-a0d9-67a86736c8e3', b'1', b'1', 19, b'0', 96, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('596c6e51-66a4-4616-a61a-3d524337ed97', b'1', b'1', 5, b'0', 0, '589e68aa-25bc-44a9-8e33-ca8f90a526a4', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('59790da5-ddba-4ed0-abd5-9443058bb10c', b'0', b'0', 3, b'0', 0, '98a952fa-f7ed-4285-965c-211a259c00fa', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('59a874ee-2cea-467c-9507-b01b586d9b23', b'1', b'1', 14, b'0', 56, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('5a8fb5a1-ebdf-41bf-b6d2-172f943a648f', b'0', b'0', 3, b'0', 0, '66bf78be-ff0a-4da6-bd96-f1ebc7596889', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('5ababe2f-abc1-45c9-91ab-af28bbd9ce26', b'1', b'1', 28, b'0', 25, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('5b2ae6a4-f83d-4725-9afc-466d77f48e26', b'0', b'0', 7, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', 'd5c647d1-7e80-4fd0-96e7-8d9b33015dff'),
('5b37c4a7-51df-41f8-9e42-a647c242ed72', b'1', b'1', 22, b'0', 32, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('5c471d34-1635-42f7-80dd-0504ce70ef08', b'1', b'1', 8, b'0', 60, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('5d579a59-b116-4084-8c52-887bac321d3b', b'1', b'1', 28, b'0', 19, '38bf5453-629e-40d8-987e-fa7540d2e64a', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('5dfa3f3e-15bb-4026-bf3a-99f971f35150', b'1', b'1', 7, b'0', 53, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('5dff3e91-138d-4994-bf3d-50364b47f471', b'1', b'0', 4, b'0', 130, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('5e49b288-7496-4aa1-9eb8-c4ffeab11fb8', b'0', b'0', 10, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('5eb8e7ad-8dd9-4272-b16b-0db92255d2d5', b'1', b'1', 15, b'0', 125, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '0666facb-fea3-4940-a973-bcc54ada0647'),
('5f50a761-d060-4ac7-9131-4151c44414a5', b'1', b'1', 33, b'0', 62, '38bf5453-629e-40d8-987e-fa7540d2e64a', '920d60e9-297e-4131-acba-0b211c16634d'),
('6043a549-3ea9-430d-9c40-13df80eadf55', b'1', b'1', 28, b'0', 29, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'a357a043-6668-4da0-a4cc-406be5331cda'),
('60b2b8a2-0433-4f79-8fbf-8d78f2f408b9', b'0', b'0', 4, b'0', NULL, '68f26281-ddfb-491c-ac50-3ee70fdccbee', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('60c58a1d-e681-4c8b-b756-19200d57f8b3', b'1', b'1', 1, b'0', 23, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', '5e2ee033-18ef-49aa-b2ff-e3ae725d9ded'),
('60f7dfe3-a656-4e7c-909f-8a9f0873ea33', b'1', b'1', 5, b'0', 84, '34d560a6-6c92-476b-a92c-9f9b80e55ad5', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('6189603d-2050-4948-9677-00a8f164a24b', b'1', b'0', 9, b'0', 67, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('618c40c7-8a6b-4d41-a57e-bb225794c075', b'1', b'1', 30, b'0', 106, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('62768e8b-6fbc-48fe-9853-d4a6ef2506f9', b'1', b'1', 7, b'0', 74, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('6278e408-b329-4603-b364-01710b5a96e9', b'1', b'0', 29, b'0', 59, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('628fd40c-c0ed-47fc-9826-b37f9b3ba21b', b'1', b'1', 38, b'0', 9, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('6323e96d-985f-40ee-b942-68404cb1aac2', b'1', b'1', 4, b'0', 12, '8c3f5295-1c35-438c-b94a-cb20efab1858', 'c5847815-83c9-4eb2-9f8f-43e730a1811f'),
('64918c5c-b86e-4778-a859-62686c4bc206', b'1', b'1', 2, b'0', 108, '014e867b-c1f2-4c1e-939d-99809f34c33e', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('64b7cb8a-33f9-47f5-bfc9-65ca527ada9a', b'1', b'1', 4, b'0', 29, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('65116519-56c5-4300-8c50-f523e9b2cd64', b'1', b'1', 34, b'0', 16, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('651453a2-0599-4fb6-8c2f-df322f845cea', b'1', b'1', 27, b'0', 64, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'c5847815-83c9-4eb2-9f8f-43e730a1811f'),
('65c5c87d-c3b5-4f37-a451-5164a3cdb1fc', b'1', b'1', 19, b'0', 9, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('65d9baa1-b27e-48ce-b7d4-81fc6ef4cad5', b'1', b'1', 4, b'0', 17, '182f49d1-9676-4bd3-a108-58eb6074f693', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('66446e3f-2278-474e-a9b7-c59692144e5b', b'1', b'0', 1, b'0', 14, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('664876ba-6bf6-49c6-bd02-15105884078f', b'1', b'0', 16, b'0', 42, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('665370dc-d89c-4a9f-832e-ccb58ad54cf6', b'1', b'1', 34, b'0', 78, '38bf5453-629e-40d8-987e-fa7540d2e64a', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('665977da-64f4-4eb3-bf50-4cfb8c870566', b'0', b'0', 1, b'0', NULL, '4acfca51-e726-47e8-9a1f-a4c898abfb52', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('66aa04e2-0a51-4bd3-a910-d67ea5c823d8', b'1', b'1', 17, b'0', 21, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('66bbf349-1571-4039-ba51-fb77260f53fc', b'1', b'1', 22, b'0', 21, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('67b001d6-66ca-4678-a043-8309b014bfb3', b'0', b'0', 4, b'0', 0, '4acfca51-e726-47e8-9a1f-a4c898abfb52', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('67ec820d-0e8f-46ef-a7b7-b79be42e6368', b'1', b'1', 27, b'0', 53, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('68515d22-8c21-4383-9665-d57726e0b69c', b'1', b'1', 1, b'0', 47, '182f49d1-9676-4bd3-a108-58eb6074f693', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('6856b88f-be5d-4ddb-ae24-ea6fdd2badaa', b'1', b'1', 28, b'0', 22, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '8bf3fc5c-ee88-4e2b-aabd-c442b0e81437'),
('686824f7-bac5-4d45-8cf9-9c3aa97385a8', b'1', b'1', 27, b'0', 71, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('68bd0f8b-ba32-4dc7-a437-75551fdbe08d', b'1', b'1', 29, b'0', 26, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('6906319e-4c4c-4778-a54f-233746ae247d', b'1', b'1', 24, b'0', 106, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('69779446-fe49-4123-bd51-30f3fcca0c56', b'1', b'1', 17, b'0', 7, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '0666facb-fea3-4940-a973-bcc54ada0647'),
('6978280b-288a-4222-8e62-8ea071433932', b'1', b'1', 26, b'0', 10, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('69c1b63d-b12b-4247-afb5-f2d835f893cf', b'1', b'1', 4, b'0', 107, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('69d91681-3af8-4c39-867d-7691a93e019e', b'1', b'1', 14, b'0', 99, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('6a55c04b-c6af-4f1a-a129-afb8a625d0fa', b'1', b'0', 17, b'0', 72, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('6a92a795-f168-4328-99bb-714055c1f6d6', b'1', b'1', 3, b'0', 28, '9a16d3de-773a-4396-85da-50fbac9f8188', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('6a9d1aca-c8e7-4be4-84d2-fe8adce64572', b'1', b'1', 26, b'0', 83, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('6c4564a5-4f5d-4f74-8701-8e91f645301d', b'1', b'1', 9, b'0', 15, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('6d96276f-61fa-4306-aa58-d7033fe15ecb', b'1', b'0', 19, b'0', 114, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('6e3dd8b4-fb8e-4098-93f8-844bf4ae44da', b'1', b'1', 22, b'0', 40, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('6ebc666c-20e3-4346-971d-6792fd14a96b', b'1', b'1', 30, b'0', 95, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('6ed62315-132c-4671-946f-29e17dba4dc6', b'1', b'0', 18, b'0', 52, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('6f1a5b39-3053-4872-8601-b79f4785b321', b'1', b'0', 33, b'0', 24, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('708baa05-f16c-4e6d-a7ac-df7428a82bc5', b'1', b'1', 15, b'0', 34, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('70b2c967-ad9e-4da5-a0cc-a38e81eb6cfb', b'0', b'0', 1, b'0', 0, '66bf78be-ff0a-4da6-bd96-f1ebc7596889', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('7195ea4f-aa5f-4539-a55d-3f7b934d306a', b'1', b'1', 25, b'0', 30, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('71a4ba3b-4ee7-4988-84d4-b1185491b81b', b'1', b'1', 23, b'0', 71, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('71bf3186-78ea-4983-bce2-02cf9d320e9a', b'1', b'1', 34, b'0', 58, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('71da51a2-7464-460e-9908-d5f65aaaca49', b'1', b'1', 1, b'0', 76, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('72ad48be-ff12-419a-ae8a-a43a14158c73', b'1', b'1', 32, b'0', 142, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('73236896-e1f5-4ab3-91eb-0e1487062299', b'1', b'1', 10, b'0', 22, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('734ead27-bd55-4893-bb66-aa08604bbbfc', b'1', b'1', 8, b'0', 19, 'e31a2d92-8837-4963-9141-7ed648eaf946', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('738719b9-5380-4cbb-b057-d16358908edd', b'1', b'1', 31, b'0', 55, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('740ba52c-be1a-47c1-b130-3fccf3729229', b'1', b'1', 32, b'0', 100, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('747c918e-ec4a-4c8e-9983-8691b87a3c05', b'1', b'1', 8, b'0', 59, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('74930e33-3d7b-4954-b734-c713a4a7deb5', b'1', b'1', 38, b'0', 17, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('74c2aaf5-4269-45fe-a681-447e7846740d', b'1', b'1', 26, b'0', 43, '38bf5453-629e-40d8-987e-fa7540d2e64a', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('74d40884-9d31-45a8-b572-37756536a0b7', b'1', b'0', 3, b'0', 48, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'f711584f-80a2-48b1-b045-3fe02e2325a1'),
('750e97aa-7314-48ec-aaaa-d87c132095ff', b'1', b'1', 33, b'0', 62, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('7576009e-ed13-4913-a6ba-3689088049b4', b'1', b'1', 12, b'0', 10, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('7668504c-a150-4c42-8f72-a0d8f294d03f', b'1', b'1', 7, b'0', 36, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('766f12eb-5c04-41b0-af72-0bf28fe23205', b'1', b'1', 4, b'0', 40, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('76ddd6d6-81fb-4074-8eef-1ba45a81b79d', b'1', b'1', 19, b'0', 43, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('77a66de7-8fec-4ae6-a81e-f830d62b84ae', b'1', b'1', 17, b'0', 21, '38bf5453-629e-40d8-987e-fa7540d2e64a', '0666facb-fea3-4940-a973-bcc54ada0647'),
('77ab4698-78be-4225-aeab-dba54f1e582b', b'1', b'1', 7, b'0', 68, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('78d7b774-b271-4281-9524-e830138a7bf1', b'1', b'1', 3, b'0', 10, 'af085684-492b-4f85-9738-4ad2ba0b0586', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('79003b8e-18c3-4bf1-942c-de3ca1609b52', b'1', b'1', 2, b'0', 74, 'f8c66660-6b85-4f9f-9869-204ab69c3179', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('799cd3eb-9fe8-4b92-a833-cbd10ef71260', b'1', b'1', 40, b'0', 152, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('7a2c336c-e5a2-4632-8a94-d9a4be1c9f6a', b'1', b'1', 11, b'0', 71, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('7a691cb8-2509-4ac4-9f21-523728c31772', b'1', b'1', 7, b'0', 12, '0b6ccbae-5159-4360-8372-9d50cc267856', '8d960f6f-acb4-43c0-89aa-7e2ec8be0c52'),
('7a865520-7282-4353-b8fd-d397738e4ede', b'1', b'1', 2, b'0', 35, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('7aefa8df-fef0-4c1b-ba20-8069c7405c44', b'1', b'1', 3, b'0', 44, '460dc931-f203-432a-a275-54d3420a46f0', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('7b440066-d46f-4a7e-afc8-c12b40f00149', b'1', b'1', 2, b'0', 41, 'e31a2d92-8837-4963-9141-7ed648eaf946', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('7ba6cf68-f7e8-4b2c-a21a-a74b1705fe7a', b'1', b'1', 40, b'0', 130, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '5524f43e-5224-4bdd-b5da-1a03797d94d6'),
('7c21ada4-b231-4533-b290-2aafe56425bc', b'1', b'1', 9, b'0', 40, '0b6ccbae-5159-4360-8372-9d50cc267856', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('7c85f77b-21dc-438d-bb2c-82d293cf77d7', b'1', b'1', 1, b'0', 42, '9a16d3de-773a-4396-85da-50fbac9f8188', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('7cc98dac-08c9-4b52-8a77-2c9b831171c8', b'1', b'1', 32, b'0', 109, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('7d0262df-89e9-4d27-9a9f-06d5b584f808', b'1', b'0', 4, b'0', 14, 'e31a2d92-8837-4963-9141-7ed648eaf946', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('7da5b833-2f68-45c5-aa7a-2c6f11cd006a', b'1', b'0', 20, b'0', 62, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('7dedc331-4867-4be9-9236-fedb63d9c74a', b'1', b'0', 5, b'0', 14, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('7e32e8bd-9539-4519-adb8-2681ab2840e0', b'1', b'1', 25, b'0', 39, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('7e3aaa5f-94b5-4dc0-80c1-0e5a07cbd6cb', b'1', b'0', 33, b'0', 64, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('7e3c47d3-9dc3-45eb-936f-5c11212c9c58', b'1', b'1', 34, b'0', 20, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('7e61be2b-2c64-4a30-af67-72bd7d13a8ff', b'1', b'1', 7, b'0', 25, '9a16d3de-773a-4396-85da-50fbac9f8188', '1a2ee37c-1f24-466a-b59a-7970a2d56d3f'),
('7e9d9be9-bbcf-4b0d-b7bd-317e2a60bcee', b'1', b'1', 39, b'0', 19, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'ba06689e-20f9-48f9-834c-21f4da657e76'),
('7f0120f8-19e9-46fe-bcc5-b2d807a7d986', b'1', b'1', 1, b'0', 31, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('7f440633-d40f-495f-8cad-d85aa0fb10ea', b'1', b'1', 5, b'0', 13, 'e31a2d92-8837-4963-9141-7ed648eaf946', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('7fd88e0c-c428-48d2-94c5-026306b3cb9e', b'1', b'1', 13, b'0', 41, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '0666facb-fea3-4940-a973-bcc54ada0647'),
('80d58fa6-576e-4976-af33-bb22d7222278', b'1', b'0', 12, b'0', 46, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('8141d70a-f043-4142-b8f1-b0b4ab0c4cb5', b'0', b'0', 2, b'0', 0, '4acfca51-e726-47e8-9a1f-a4c898abfb52', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('816c381f-f86c-4ff9-b7ec-9ecd815c4f8a', b'1', b'1', 1, b'0', 15, 'c923e106-8d01-4ec1-bef3-227e4ec179db', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('8262c4e5-88f0-406b-b2c3-5c64acf8e667', b'1', b'1', 18, b'0', 33, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('827d008a-c7e1-4560-aadf-ef2b0168738c', b'1', b'1', 1, b'0', 17, '589e68aa-25bc-44a9-8e33-ca8f90a526a4', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('83d4df30-da59-4b7b-b9f1-64d70e24df6e', b'1', b'0', 16, b'0', 178, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('83e47b2b-fd66-46de-a840-77d48258c428', b'1', b'1', 6, b'0', 18, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '920d60e9-297e-4131-acba-0b211c16634d'),
('840b673a-7523-4786-bd56-3dc81975d03d', b'1', b'1', 24, b'0', 37, '38bf5453-629e-40d8-987e-fa7540d2e64a', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('84e02411-f1ce-4866-8a96-f3d67684bd96', b'1', b'1', 35, b'0', 51, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('85f6d2a4-40c6-4580-aa66-1cb8362675d1', b'1', b'1', 36, b'0', 28, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('86032d5a-bd6c-4928-ab39-aef1faf01a5c', b'1', b'1', 9, b'0', 24, '38bf5453-629e-40d8-987e-fa7540d2e64a', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('86cd871d-0201-441e-942f-9f3e5d06c9ee', b'1', b'1', 21, b'0', 78, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('86f1bb51-f10a-4c63-ab18-2913b58a3505', b'1', b'1', 8, b'0', 34, '43b992c4-175b-4fb3-92aa-019ca6902704', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('87240bb2-fbda-46c6-88f6-22573e095c0e', b'0', b'0', 6, b'0', NULL, '818fc942-1f2a-4322-b823-0cdcb6cb322e', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('872b6b8c-4159-4fca-8108-a83aeba4e7ac', b'1', b'1', 9, b'0', 27, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('8747314a-c019-43cc-859e-6aabb435e360', b'1', b'1', 4, b'0', 14, 'f8c66660-6b85-4f9f-9869-204ab69c3179', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('874d6680-0854-40e1-9503-d0324938969d', b'1', b'1', 1, b'0', 23, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('8774e8a0-1e1e-4fc7-ab16-598a445d5881', b'1', b'0', 16, b'0', 62, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('87e4720a-e01a-4f44-a0fb-bf5214b79449', b'1', b'1', 14, b'0', 64, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('888df446-6ccb-4d9b-b445-5d876d010d1d', b'1', b'1', 16, b'0', 75, '38bf5453-629e-40d8-987e-fa7540d2e64a', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('88c67348-421c-470b-8d02-d52c167a10b9', b'1', b'1', 18, b'0', 9, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('8922f261-7d06-4df0-940c-24f40caa917b', b'1', b'1', 3, b'0', 19, 'd70334ef-973d-40ee-81df-ca23047b219a', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('8a08b18f-5d65-45d0-89d3-6e78903b223a', b'1', b'1', 23, b'0', 64, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('8a642089-6f59-4602-9c37-e8ea14939196', b'1', b'1', 6, b'0', 27, '9a16d3de-773a-4396-85da-50fbac9f8188', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('8a93c574-299f-471e-a864-33511b2ab3ea', b'1', b'1', 15, b'0', 134, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('8b23bed7-827b-43e7-b699-69d4d5824d48', b'1', b'1', 24, b'0', 82, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('8d14f3a6-cb1d-4759-8f2a-9ed86bfd8bd2', b'1', b'1', 2, b'0', 165, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('8d349461-06fb-4f4c-8216-7db7a1daa1ff', b'1', b'1', 37, b'0', 21, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'a9a9ef9f-a737-4aee-bcbf-f735881cbd67'),
('8d5f55cc-b953-4b84-a806-06be0c72bd0b', b'0', b'0', 4, b'0', NULL, '98a952fa-f7ed-4285-965c-211a259c00fa', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('8e4b58dc-3ebd-424e-b3cc-42f49957110c', b'1', b'0', 28, b'0', 80, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('8ef4d8c9-2547-4319-834e-23b212ab1684', b'1', b'1', 10, b'0', 0, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('8fd3fe4e-0159-41e9-95c5-0f23b2eba05f', b'1', b'1', 5, b'0', 0, '89ab3c64-3cc3-47aa-9bb4-75e4a741a36c', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('900147a4-d0e0-41f3-ba73-1b4caff0db15', b'0', b'0', 8, b'0', NULL, '4acfca51-e726-47e8-9a1f-a4c898abfb52', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('901a9a1d-18a3-469c-8c1e-eb376d75d702', b'1', b'1', 8, b'0', 21, '9a16d3de-773a-4396-85da-50fbac9f8188', '8bf3fc5c-ee88-4e2b-aabd-c442b0e81437'),
('90d6686b-3736-454e-95fe-06669e2c6c1e', b'1', b'1', 29, b'0', 13, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'f711584f-80a2-48b1-b045-3fe02e2325a1'),
('910a1ea9-d327-4f44-9b0b-9ae0523e2c0b', b'1', b'1', 24, b'0', 46, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('910b91df-b3a9-45b2-96e3-28350d25fcef', b'1', b'1', 26, b'0', 66, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('925ac1f3-fc17-4762-a43d-c3975cd5ea9a', b'1', b'1', 6, b'0', 31, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('927157c6-b687-414c-a571-80fc5551acb8', b'1', b'1', 19, b'0', 62, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '17b93c13-2611-4a81-a3d7-17a699eedcd9');
INSERT INTO `attempt_questions` (`id`, `answered`, `correct`, `display_order`, `flagged`, `time_spent`, `attempt_id`, `question_id`) VALUES
('929455c1-a0d9-44d0-9d86-4feae22c3480', b'1', b'1', 2, b'0', 29, '43b992c4-175b-4fb3-92aa-019ca6902704', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('92cc3ab7-b9e8-4fe6-a3da-36f7e31edf86', b'1', b'1', 2, b'0', 28, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'c5847815-83c9-4eb2-9f8f-43e730a1811f'),
('9393f42c-0d9a-492a-ad88-4216fe5f5b76', b'1', b'0', 3, b'0', 88, '014e867b-c1f2-4c1e-939d-99809f34c33e', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('9437cb1c-9b80-4559-aba7-a98f389ee47b', b'1', b'1', 13, b'0', 84, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('9452465f-3ccb-4487-b064-1637a9327cf1', b'1', b'1', 1, b'0', 38, 'e31a2d92-8837-4963-9141-7ed648eaf946', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('950cc2ae-1d1e-4517-b422-480c2236199c', b'0', b'0', 4, b'0', 0, 'fcee5bc4-0633-418e-a231-018a1fb77fad', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('953ae859-6179-4ed3-aa41-fad7e28e2e07', b'0', b'0', 1, b'0', 0, '374a4669-e9c9-4253-bdbc-ad11456eb39b', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('957c090e-0543-4663-86f7-21d436751fbb', b'1', b'1', 4, b'0', 40, '460dc931-f203-432a-a275-54d3420a46f0', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('9615c86c-9c87-4cf2-bb01-9bf6a707becb', b'1', b'1', 14, b'0', 47, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('9624dfae-7ccd-45f5-913f-6d19b97ee70b', b'1', b'1', 25, b'0', 52, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('9667b239-876d-492b-bdf3-8e927ec2e688', b'1', b'1', 1, b'0', 59, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '519bef57-6f85-42b0-bced-9b18b3cddb0a'),
('96b709cf-8863-4755-b377-d34f96e49ed3', b'1', b'1', 14, b'0', 33, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('97011331-ec90-44dc-ba51-dbc4c3e6c8eb', b'1', b'1', 3, b'0', 11, '589e68aa-25bc-44a9-8e33-ca8f90a526a4', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('97c7d13d-dabe-4f61-b90e-e7c6c78e57b7', b'1', b'1', 8, b'0', 26, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('9871b416-2679-4584-913c-2457ef0b6f60', b'1', b'1', 18, b'0', 84, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('98737861-ce0d-4f99-8231-9417e038ff99', b'0', b'0', 2, b'0', NULL, '374a4669-e9c9-4253-bdbc-ad11456eb39b', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('98eba649-06a4-4028-98a1-f2215ac64417', b'1', b'1', 4, b'0', 106, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('997ecae7-8fd8-47eb-86b1-06df9f5d4d77', b'1', b'1', 8, b'0', 148, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('9a521700-148e-4288-b559-3c61c337fe5e', b'1', b'1', 10, b'0', 42, '38bf5453-629e-40d8-987e-fa7540d2e64a', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('9ad4dde5-e96c-48a4-9f2d-c2f47ef75c4d', b'1', b'1', 6, b'0', 25, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('9b30a32a-4d3e-4172-91b7-e44880bf5872', b'0', b'0', 9, b'0', NULL, '818fc942-1f2a-4322-b823-0cdcb6cb322e', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('9b41e043-eb47-4e8a-83a2-46ba77f17760', b'1', b'0', 3, b'0', 82, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('9ce9682b-3e18-4656-a21c-db62a5f1d0ce', b'1', b'1', 25, b'0', 23, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('9dd1fa43-b1a0-48a8-b6bf-58035d313cc5', b'1', b'1', 25, b'0', 16, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('a038f1fb-f834-4a86-ad9b-31f41975351c', b'1', b'0', 5, b'0', 0, '8c3f5295-1c35-438c-b94a-cb20efab1858', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('a06bb0ff-1b73-4f30-a2bf-0d72381885d9', b'1', b'1', 12, b'0', 72, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('a092324e-aaf6-48ae-bfce-4a8402b02d45', b'1', b'1', 31, b'0', 46, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('a15cd382-88d0-43b6-9a8c-9b79f656da4b', b'0', b'0', 3, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('a1c75752-4ab1-49fc-b81c-d7910400dc92', b'1', b'1', 11, b'0', 20, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('a265b302-2cf6-490e-a97d-d9a8d050a241', b'1', b'1', 18, b'0', 88, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('a29131da-da78-4e35-841c-7ddeb22938de', b'1', b'1', 3, b'0', 10, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('a31da9f6-9185-4eb2-a07a-9573bc6e102b', b'1', b'1', 5, b'0', 279, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('a384205e-6f66-4d49-80ed-d888a960cef2', b'1', b'0', 2, b'0', 24, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('a3903e95-313d-431b-bb41-421b00ddc194', b'1', b'1', 35, b'0', 174, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('a3d4380f-ff4b-4431-9797-b160a6dad522', b'1', b'1', 11, b'0', 8, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '0666facb-fea3-4940-a973-bcc54ada0647'),
('a44d9838-952a-4d8b-8401-704a50c3c1f2', b'1', b'1', 12, b'0', 26, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('a46171b1-5892-422b-a2ed-1e7453bac259', b'1', b'0', 30, b'0', 37, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('a49a0e1e-cae7-4dfb-a34d-9b4d14aee267', b'1', b'1', 1, b'0', 28, '460dc931-f203-432a-a275-54d3420a46f0', '7481b1ec-e880-4b27-afdc-4bc0d0837920'),
('a4a61592-4b1b-44af-8553-9eb5fde6bff2', b'1', b'0', 31, b'0', 84, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('a4f1294b-8225-472b-bb42-7a47b7e734db', b'1', b'1', 31, b'0', 57, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '519bef57-6f85-42b0-bced-9b18b3cddb0a'),
('a4f61224-e0db-473c-9e94-c98fa36f9e6c', b'1', b'1', 36, b'0', 28, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('a51a6904-205b-4775-8e39-2314c4596588', b'1', b'1', 6, b'0', 54, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('a55aeee7-de3e-4e6d-8221-f4d1a0b588b6', b'1', b'1', 5, b'0', 26, '43b992c4-175b-4fb3-92aa-019ca6902704', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('a597e199-adcb-4393-94db-4740166fdfd5', b'1', b'1', 26, b'0', 39, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('a65b8b85-b37f-449f-9105-0ee6fdb31a93', b'1', b'1', 13, b'0', 49, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('a66f6edc-ab93-4036-88ce-b89e633d5b0c', b'1', b'1', 27, b'0', 39, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('a6b7acb3-bcd5-4ced-adf1-85709a188e12', b'1', b'1', 3, b'0', 33, 'c923e106-8d01-4ec1-bef3-227e4ec179db', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('a6f84fdf-55a3-47e8-b41c-d2c0dfee7cc6', b'1', b'1', 5, b'0', 27, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('a73885a3-a78a-47af-84fc-65c3d9104715', b'1', b'1', 16, b'0', 21, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('a7a17c69-ce89-451a-97b2-770e6836ffb8', b'1', b'1', 10, b'0', 31, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('a7d91aa8-8215-4738-9ce0-2d9dd8dd6612', b'1', b'0', 10, b'0', 0, '43b992c4-175b-4fb3-92aa-019ca6902704', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('a866c499-4f26-4ea7-beda-f49c8650bd58', b'1', b'1', 9, b'0', 65, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('a91ea193-1f02-420b-829c-61a9e908cbbc', b'1', b'1', 8, b'0', 19, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('a927f45d-6c8d-4a35-bb9b-e084d1ed98cf', b'1', b'1', 27, b'0', 127, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('a98117cf-eab1-43dc-9297-339b779f5b1e', b'1', b'1', 35, b'0', 35, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('a9d5c0ac-47f0-4efd-a138-920a8c599244', b'1', b'1', 5, b'0', 38, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('aa60d4eb-3d79-49f6-8461-e2f327b6c424', b'1', b'0', 14, b'0', 147, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('aa890fed-5ef3-4ccc-b59f-b4a151c6e2a5', b'1', b'1', 37, b'0', 71, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('aab24c49-097f-4e75-b05f-988699e01c1d', b'1', b'0', 5, b'0', 60, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('ab1253fc-742f-496c-8a32-6ea3d373cc6f', b'1', b'1', 1, b'0', 140, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '5e2ee033-18ef-49aa-b2ff-e3ae725d9ded'),
('ab4aa1dc-5727-4904-9168-5c6dd227d328', b'1', b'1', 38, b'0', 27, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '2bd39828-5c7f-46b0-b399-101bcc8890e8'),
('ab5dab52-88a2-438b-b79a-9f7fc321753c', b'1', b'1', 33, b'0', 47, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('ab8f7d91-fa09-468a-85a1-43b3baa51944', b'1', b'1', 8, b'0', 16, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('ac3e4e8c-83fa-4534-a448-353cf5c9fedd', b'1', b'0', 4, b'0', 15, '6ea1d885-4a59-4c7f-be3a-e2a3d46d8a49', '50127fef-b8c7-4f54-bc3c-2a860a7eaf13'),
('ac47bb25-da1f-4b25-a798-c53df5f667e4', b'1', b'0', 4, b'0', 47, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('ac5d30e9-2127-480b-8d50-a30597269d54', b'1', b'1', 26, b'0', 36, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '7481b1ec-e880-4b27-afdc-4bc0d0837920'),
('accade4c-9a49-4b72-95ad-8af19adc90c3', b'1', b'1', 3, b'0', 37, '6ea1d885-4a59-4c7f-be3a-e2a3d46d8a49', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('ad11feba-b4d1-4562-8df7-1341e0b51951', b'1', b'1', 10, b'0', 64, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('ad488838-b70f-4242-9a75-9692039916c1', b'1', b'1', 3, b'0', 26, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'f711584f-80a2-48b1-b045-3fe02e2325a1'),
('ae207346-c12b-4a4c-b874-335e0e695143', b'1', b'1', 20, b'0', 15, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('ae52cfc2-ac65-4af1-a7d4-e6db429ab69f', b'1', b'0', 30, b'0', 80, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('ae624ba9-5603-4b95-a082-455491c3961b', b'1', b'1', 32, b'0', 110, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('ae7b519c-9ec5-4283-9ea6-e9ed15bab489', b'1', b'1', 40, b'0', 136, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '5524f43e-5224-4bdd-b5da-1a03797d94d6'),
('aecab89b-e1d8-4e8a-acbc-c97018f7d7f3', b'1', b'1', 3, b'0', 40, '1f4a3be4-ab9d-40a7-808f-a068c47780fe', '580a1a41-fc48-4978-899b-4958e023f856'),
('af2871ca-f365-4f1d-b80f-a09081839ad8', b'1', b'0', 31, b'0', 66, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('af2aa157-0aae-4f31-905f-0bf3d5577d7d', b'1', b'1', 30, b'0', 102, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('af9fca32-8a6c-42c6-8e11-495819907304', b'1', b'1', 40, b'0', 101, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '45189219-4dc9-4672-a135-18d014382b3f'),
('b03b8679-f11b-47ad-933d-04c7b894246f', b'1', b'0', 4, b'0', 84, '61c509d4-1a50-480d-b87c-a2584b01387d', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('b06b674d-e309-421d-89b1-8f40e7d4fdc8', b'1', b'1', 9, b'0', 56, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('b0e2c951-2fad-47e6-8710-17cb892524a9', b'1', b'1', 39, b'0', 24, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '8bf3fc5c-ee88-4e2b-aabd-c442b0e81437'),
('b11d04b7-6b45-4853-90ab-ea0810530ecc', b'1', b'1', 10, b'0', 11, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('b1680bd0-96a4-4aa6-887a-d6c52bbcbf39', b'1', b'1', 15, b'0', 28, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('b17b6729-24f7-487f-968f-3446d69486a1', b'1', b'1', 13, b'0', 19, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('b18be586-dce0-4263-a791-e10422ec5453', b'1', b'1', 4, b'0', 50, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('b25289ee-e620-4530-9f2a-4960f2063618', b'1', b'0', 21, b'0', 30, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('b26c8519-dc7c-4787-b0ce-089110402961', b'1', b'1', 6, b'0', 28, 'e31a2d92-8837-4963-9141-7ed648eaf946', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('b27ba3d1-9903-4635-9b22-b7039df8c43b', b'1', b'0', 4, b'0', 56, '014e867b-c1f2-4c1e-939d-99809f34c33e', '5e2ee033-18ef-49aa-b2ff-e3ae725d9ded'),
('b3308806-5171-433c-bd13-2d94a4f6fff8', b'1', b'1', 21, b'0', 56, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('b33711fe-6134-4f9e-8271-6704bfa0ba14', b'1', b'1', 36, b'0', 13, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('b35df3d9-124f-46f3-9981-29e4b9201eff', b'1', b'1', 34, b'0', 116, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('b37d7542-bdd0-463b-ae6f-a5cfd5adf749', b'1', b'1', 36, b'0', 61, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('b3d823d3-a753-4190-ae59-3bd7f8d6fc03', b'1', b'1', 17, b'0', 26, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('b3e093d8-7828-44a8-bc59-afcdbe2222b4', b'0', b'0', 4, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('b41e4333-7cb4-4a5f-aed5-553ad4d04bca', b'0', b'0', 1, b'0', 0, '818fc942-1f2a-4322-b823-0cdcb6cb322e', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('b46ce48c-c70e-404f-96d3-26a05ebf456d', b'0', b'0', 2, b'0', NULL, '68f26281-ddfb-491c-ac50-3ee70fdccbee', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('b48880be-859a-453d-ba2d-afac670fabcb', b'1', b'1', 5, b'0', 0, 'cac250ca-c436-46cb-b49a-c97d2297ded2', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('b4efff5d-b3d8-49d2-acdd-0163e84a7c6f', b'1', b'1', 1, b'0', 29, '0b6ccbae-5159-4360-8372-9d50cc267856', '5e2ee033-18ef-49aa-b2ff-e3ae725d9ded'),
('b5ec39fe-dd4f-49ce-bd43-989aba803377', b'1', b'1', 1, b'0', 93, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('b6473612-36c2-472d-bd46-8fb142caa8d0', b'1', b'0', 6, b'0', 24, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('b69d6d6f-1bf7-47e0-8526-e8a849de8cf0', b'1', b'1', 5, b'0', 0, 'd70334ef-973d-40ee-81df-ca23047b219a', '920d60e9-297e-4131-acba-0b211c16634d'),
('b7b1ebc3-9cd8-4534-8a53-10d51f867c4d', b'1', b'1', 16, b'0', 23, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('b7f2b296-c124-4466-a438-a3d98e3e4792', b'1', b'1', 2, b'0', 29, '89ab3c64-3cc3-47aa-9bb4-75e4a741a36c', '920d60e9-297e-4131-acba-0b211c16634d'),
('b86c3b22-6bb3-4f45-80b3-68aa8cd45825', b'1', b'1', 2, b'0', 78, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '519bef57-6f85-42b0-bced-9b18b3cddb0a'),
('b87b92ae-48c7-4ca7-8475-0399972d7ab9', b'1', b'0', 2, b'0', 0, '98a952fa-f7ed-4285-965c-211a259c00fa', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('b8e5100f-8c63-4df1-923c-6f0279a025f5', b'0', b'0', 1, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('b968e7e4-7cc3-408a-b32a-aae6f9e06aa6', b'1', b'1', 12, b'0', 44, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('b9b899ba-a5d4-4fe7-8775-639888bc3f40', b'1', b'1', 2, b'0', 61, '565a44a7-9b82-4210-9569-4dcc8cd7d220', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('ba800cd0-1b76-486d-a10c-1314d29ca735', b'1', b'1', 15, b'0', 45, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('ba9048eb-be66-4c87-8e44-488354124119', b'1', b'0', 18, b'0', 81, '38bf5453-629e-40d8-987e-fa7540d2e64a', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('ba90ac14-e499-4e84-b385-fa81ce4b67d4', b'1', b'1', 17, b'0', 38, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('bb10049b-83ce-4080-9f20-3b53eb4385e8', b'1', b'1', 4, b'0', 47, '43b992c4-175b-4fb3-92aa-019ca6902704', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('bbf15ba3-aa81-46b5-86ad-391d7c45549c', b'1', b'1', 6, b'0', 40, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '920d60e9-297e-4131-acba-0b211c16634d'),
('bc2f247a-cb31-465b-8ec8-f8ae32256272', b'1', b'1', 7, b'0', 26, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('bc332b36-67eb-44fc-9b84-682b3c613dbc', b'1', b'1', 19, b'0', 14, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('bd5dff47-62fd-4f91-90ef-ea04f7d63c2d', b'1', b'1', 36, b'0', 51, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('bdc0a42b-68de-451c-bfde-8d1805b423e1', b'1', b'1', 27, b'0', 34, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('bde6f409-a894-469d-b3b2-95ab2586ba91', b'1', b'0', 36, b'0', 45, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('be1d2183-2b50-41aa-8102-01628ee32023', b'1', b'1', 2, b'0', 60, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('bf3a74d1-678c-4f64-9e0f-1f6de40506cd', b'1', b'1', 28, b'0', 41, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '3c55be4e-75ba-4c1b-82b0-853c9519b673'),
('bf48aebc-d9f4-41e5-8a44-7cc3ed52d78f', b'1', b'1', 34, b'0', 104, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('bf5eb118-df02-4b7b-942e-7774f2b62741', b'1', b'1', 32, b'0', 103, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '920d60e9-297e-4131-acba-0b211c16634d'),
('bfa1f210-818d-4faf-a917-f81e731c619d', b'1', b'0', 16, b'0', 25, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('bfe38e43-bd62-41bb-a7a7-1f246f46c62d', b'1', b'1', 19, b'0', 113, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('c0360ceb-20ef-4985-bb51-d307f4102548', b'1', b'0', 10, b'0', 0, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('c0539992-5ab5-4292-a44f-c9a5c8371cd9', b'1', b'1', 21, b'0', 76, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('c05d97e0-7134-4e1d-8dce-2ed5d36e9075', b'1', b'1', 28, b'0', 59, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('c0990bca-bdb9-4522-a698-f5493b5d287b', b'1', b'1', 2, b'0', 39, '589e68aa-25bc-44a9-8e33-ca8f90a526a4', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('c1253146-f9c7-4af7-bd27-ec6435e40766', b'1', b'1', 9, b'0', 30, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('c1853d8f-a506-461a-93ca-ba8bb9542198', b'1', b'1', 4, b'0', 8, '1f4a3be4-ab9d-40a7-808f-a068c47780fe', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('c19da560-cc03-4bae-ab85-fe45ba692a9f', b'1', b'1', 10, b'0', 163, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('c223d060-eed0-49c4-9553-4936ca0cddb4', b'1', b'1', 8, b'0', 27, '0b6ccbae-5159-4360-8372-9d50cc267856', 'a659cf74-74fb-4853-89d7-0f8b28f510fa'),
('c2a9ceba-e7bb-49aa-b9e3-b70c0eaddc43', b'1', b'1', 2, b'0', 35, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', 'a357a043-6668-4da0-a4cc-406be5331cda'),
('c3034813-74dd-47a4-83d9-b916de4e97f0', b'0', b'0', 4, b'0', NULL, '818fc942-1f2a-4322-b823-0cdcb6cb322e', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('c37216cb-d6b0-4249-b51e-7afbb304111f', b'1', b'1', 9, b'0', 154, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('c3b1c560-2da6-4fb3-bff2-c81d365b8af2', b'1', b'0', 3, b'0', 56, '565a44a7-9b82-4210-9569-4dcc8cd7d220', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('c3b4a86a-3634-4eab-a7bc-8da3d37034f2', b'1', b'1', 1, b'0', 17, '1f4a3be4-ab9d-40a7-808f-a068c47780fe', 'c5847815-83c9-4eb2-9f8f-43e730a1811f'),
('c3bc7687-4cb2-4eed-87f3-eae830e851cf', b'1', b'1', 9, b'0', 31, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('c3fb7fb1-e20d-404b-ad34-41a7ff3fac03', b'1', b'1', 31, b'0', 94, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'a357a043-6668-4da0-a4cc-406be5331cda'),
('c4051b58-876f-49ac-9bbd-ad92e01f5788', b'1', b'1', 33, b'0', 54, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('c4c0bc62-804c-4d18-b922-10eab19b2312', b'1', b'0', 11, b'0', 29, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('c537482d-0886-44c3-ae82-a41667da1515', b'0', b'0', 1, b'0', NULL, 'fcee5bc4-0633-418e-a231-018a1fb77fad', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('c634284b-0514-47a0-9b63-1fd51843c3da', b'1', b'1', 12, b'0', 56, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('c7de20b0-a542-4e25-ad60-eb6467a589c4', b'1', b'0', 13, b'0', 77, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '580a1a41-fc48-4978-899b-4958e023f856'),
('c7eda025-6a11-4071-a76d-a4c119c8b5cb', b'1', b'1', 33, b'0', 68, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('c8ed510d-4448-48a2-9341-c8ffbed7be11', b'1', b'1', 3, b'0', 14, '24e08d6b-38b6-40c0-ba20-e29b8242fc15', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('c9caf201-8a3f-4d2c-8972-3cd021b32800', b'1', b'1', 1, b'0', 25, '89ab3c64-3cc3-47aa-9bb4-75e4a741a36c', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('ca3c8f13-c783-4836-9c1a-2ed0d0497f8c', b'1', b'1', 2, b'0', 12, 'c923e106-8d01-4ec1-bef3-227e4ec179db', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('ca84c2e8-3ed0-4993-8cd4-96d49caa02da', b'1', b'1', 7, b'0', 24, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('cb04b59f-8f86-4b81-b3aa-6bc454cee3b8', b'1', b'1', 24, b'0', 61, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('cb41cb57-c64b-4959-8166-81b4f168cb50', b'1', b'1', 23, b'0', 24, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('cb648957-ca7a-429e-868d-0658ef66302a', b'1', b'0', 40, b'0', 484, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '5524f43e-5224-4bdd-b5da-1a03797d94d6'),
('cc2d724e-23f5-41b1-a999-7af5f8788ced', b'1', b'1', 38, b'0', 14, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '275d1d2b-ee66-4b21-b45c-79f00ef1db88'),
('ccb44ef0-7a34-4607-99e8-c495cffb3398', b'1', b'1', 32, b'0', 78, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('ccb76bdb-249d-46c5-a054-ae005506fc30', b'1', b'1', 37, b'0', 66, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('cd699c90-6ef3-4773-8762-0db3fc4fad95', b'1', b'1', 27, b'0', 53, '38bf5453-629e-40d8-987e-fa7540d2e64a', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('cdcf92d7-dcc3-42fd-aaf6-eb584860c14b', b'1', b'1', 39, b'0', 124, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('ce047dae-1a55-4de3-8b75-ae0d6c4970bb', b'1', b'1', 23, b'0', 53, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('ceba68da-7e96-45af-adb6-a206817357f2', b'1', b'0', 15, b'0', 103, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('ced225a4-40a8-4e32-a59b-ef957f57e3ec', b'1', b'1', 1, b'0', 70, '38bf5453-629e-40d8-987e-fa7540d2e64a', '519bef57-6f85-42b0-bced-9b18b3cddb0a'),
('cef59cab-bd27-4c12-aa2d-1831e99653ba', b'1', b'1', 25, b'0', 74, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('cfb16575-6539-4216-9259-7c828bb68bbd', b'1', b'1', 12, b'0', 34, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('cfbe1cf3-20aa-40e0-b992-9421015d7699', b'1', b'1', 10, b'0', 51, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('d15e6ff0-7efd-4091-93a4-96e01c2d91f2', b'1', b'1', 24, b'0', 54, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('d2994620-1e23-4810-8429-d140141ae18b', b'0', b'0', 6, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('d29cb654-3839-44ca-bb90-49c3edb9f53f', b'1', b'1', 19, b'0', 35, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('d2e76df9-df2b-4ce3-9276-9116041c249c', b'1', b'1', 35, b'0', 18, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('d3381b80-61df-4036-84a0-3d22939458b3', b'1', b'1', 20, b'0', 87, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('d358e8f8-f707-42dc-abac-020c91de66c7', b'1', b'1', 14, b'0', 97, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '580a1a41-fc48-4978-899b-4958e023f856'),
('d3b87c9f-0681-44e7-9c23-95aba8f029a7', b'1', b'1', 5, b'0', 22, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('d3c3f4fe-e9e5-4d6b-8ebb-3038951c392b', b'1', b'1', 4, b'0', 28, 'd70334ef-973d-40ee-81df-ca23047b219a', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('d4209285-a454-4bbc-b237-ff8c0116da30', b'1', b'1', 15, b'0', 41, '38bf5453-629e-40d8-987e-fa7540d2e64a', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('d42d5b81-a1fc-4bb6-9c26-74deca28c014', b'1', b'1', 20, b'0', 90, '38bf5453-629e-40d8-987e-fa7540d2e64a', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('d4573f36-e1aa-4821-b001-3c14eb67b092', b'1', b'1', 26, b'0', 54, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('d463d093-9c97-4ce5-95b2-1abf88720698', b'1', b'1', 28, b'0', 42, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('d52656af-c14a-453e-a367-ccd32bc50ce1', b'1', b'0', 29, b'0', 110, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('d60e4022-c446-4ec8-8e54-1118b8329bc3', b'1', b'1', 22, b'0', 14, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('d681c307-fca5-4038-a981-4cdef4f307b8', b'1', b'1', 17, b'0', 87, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('d77e34a5-41cb-40e4-b31f-b98ba6bcd216', b'1', b'1', 38, b'0', 118, '38bf5453-629e-40d8-987e-fa7540d2e64a', '83ea719a-fafc-4899-8e76-d0c168575a82'),
('d7b633e0-5fe7-472d-b5b4-afa0d1008b5f', b'1', b'0', 8, b'0', 48, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('d8141d69-d159-4c4e-9920-cf04c94e658f', b'1', b'1', 23, b'0', 74, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('d83d6cde-33d7-4a2f-b679-55447c83072a', b'1', b'1', 6, b'0', 19, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '88822f99-73ca-477a-a726-30f2d05a1d3b'),
('d8de48cd-3a17-4766-8ed5-31ee3a75746d', b'1', b'1', 22, b'0', 162, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('d8f5e647-4c32-4ba4-a584-5e2ae02223da', b'1', b'1', 4, b'0', 41, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('d983fc0f-5447-4125-9ca3-49992c12b82e', b'1', b'1', 15, b'0', 41, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('da28aad9-dd53-40ce-b68a-b21728585ee0', b'1', b'1', 5, b'0', 0, '61c509d4-1a50-480d-b87c-a2584b01387d', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('da44b742-0134-4898-a5f2-2e645f53bbf7', b'1', b'1', 29, b'0', 43, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('da6c3494-5507-4b1a-b341-6d0aebd5a8c2', b'1', b'1', 34, b'0', 12, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('da7870d7-5fc0-460b-b9e3-cd39d34ef80e', b'1', b'1', 6, b'0', 42, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('da7f40c4-4861-40d6-a5c8-870ef2168a19', b'1', b'1', 2, b'0', 45, '0b6ccbae-5159-4360-8372-9d50cc267856', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('daa40a82-370f-4d36-a4ca-51284098e3c9', b'1', b'1', 8, b'0', 140, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('daae590e-05a1-4751-a541-c289d570cf0e', b'0', b'0', 3, b'0', NULL, '68f26281-ddfb-491c-ac50-3ee70fdccbee', '580a1a41-fc48-4978-899b-4958e023f856'),
('db8f8fca-1d83-490c-a16a-a9c6c47907ae', b'1', b'1', 4, b'0', 41, 'c923e106-8d01-4ec1-bef3-227e4ec179db', '7481b1ec-e880-4b27-afdc-4bc0d0837920'),
('dc281658-8305-49b0-acc4-849af38cfea6', b'1', b'1', 25, b'0', 20, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('dc92fa71-24ab-4e24-8e9c-8f28f034ab23', b'1', b'1', 33, b'0', 16, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('dd9ac13a-35eb-4c9e-ad4c-6624e8afaa10', b'1', b'1', 23, b'0', 107, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('ddc9fed3-0a36-41bf-a578-cea8833bbbef', b'1', b'1', 6, b'0', 10, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('dde7c752-5088-46b8-89e9-c7474b0cf560', b'1', b'1', 14, b'0', 57, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '0666facb-fea3-4940-a973-bcc54ada0647'),
('ddf87ff1-b755-4c90-8984-256f2989d565', b'1', b'1', 38, b'0', 70, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('de117aef-cb1c-4094-b382-808edc648345', b'1', b'1', 13, b'0', 89, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('de2d25c3-dcf5-4bca-ab30-ed59e3edc66c', b'1', b'1', 5, b'0', 13, '0b6ccbae-5159-4360-8372-9d50cc267856', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('de874fce-5458-42bf-9a3f-cef8525ebedf', b'1', b'1', 8, b'0', 12, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('df55a665-c0c7-4791-ae07-4727353e5127', b'1', b'1', 6, b'0', 42, '43b992c4-175b-4fb3-92aa-019ca6902704', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('df941b7a-ba94-4d79-914f-a02ebef73615', b'1', b'1', 4, b'0', 14, '34d560a6-6c92-476b-a92c-9f9b80e55ad5', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('df99edb4-27c9-40cf-890f-7acb7219c804', b'1', b'1', 12, b'0', 16, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('e04fce8f-7df9-40b0-89d8-6482fc6e3dde', b'1', b'1', 16, b'0', 94, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('e07caa7d-6af5-45f5-9da5-650b2e78d544', b'1', b'0', 9, b'0', 18, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('e0f299ae-1497-41f8-a024-46f9ae982e69', b'1', b'1', 38, b'0', 49, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '83ea719a-fafc-4899-8e76-d0c168575a82'),
('e1386887-5858-4498-85e1-61f15a09850e', b'1', b'1', 7, b'0', 85, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('e14ad71d-0fd1-43c0-874d-fae1501ac8e9', b'0', b'0', 5, b'0', NULL, '4acfca51-e726-47e8-9a1f-a4c898abfb52', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('e27560fb-92e7-4638-ba4a-7820533e5796', b'1', b'1', 39, b'0', 35, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'e982f65e-e626-4926-b71f-f93ef0af61ec'),
('e2787cb2-b8cf-4ee8-a0e6-e46ce69dc611', b'1', b'0', 5, b'0', 0, '565a44a7-9b82-4210-9569-4dcc8cd7d220', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('e2b91bee-ea35-4dcc-8035-6debe791dab6', b'1', b'1', 32, b'0', 55, '38bf5453-629e-40d8-987e-fa7540d2e64a', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('e343a6f8-7763-4330-8644-2c5f45a7cc40', b'1', b'1', 25, b'0', 22, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('e43aa5d1-b89a-4c61-b68b-036334d59d48', b'1', b'1', 3, b'0', 10, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('e47d0288-21b6-4d57-ab69-48c1dfce5f19', b'1', b'1', 37, b'0', 27, '38bf5453-629e-40d8-987e-fa7540d2e64a', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('e4bf5f9e-3650-4636-af8c-2d1739f4dd36', b'1', b'1', 4, b'0', 13, '89ab3c64-3cc3-47aa-9bb4-75e4a741a36c', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('e4c30cdd-b5f2-4d5b-a24d-e8e55d76ec89', b'1', b'1', 22, b'0', 96, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('e4c9a93e-2fe6-4cae-b338-d4d7bb69ddc7', b'1', b'1', 7, b'0', 56, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '88822f99-73ca-477a-a726-30f2d05a1d3b'),
('e531d078-283b-41c4-a1df-f260a161e6c5', b'1', b'1', 4, b'0', 16, 'cac250ca-c436-46cb-b49a-c97d2297ded2', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('e56f0dda-0087-4a84-bb38-514ee20590f8', b'1', b'1', 4, b'0', 29, '9a16d3de-773a-4396-85da-50fbac9f8188', '0666facb-fea3-4940-a973-bcc54ada0647'),
('e570c806-093d-4cd9-bd0a-fcf1cf77d303', b'1', b'1', 29, b'0', 46, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '920d60e9-297e-4131-acba-0b211c16634d'),
('e57e2f6e-8959-421c-80ea-777419f57757', b'1', b'1', 13, b'0', 279, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('e5eddf8f-29c2-4927-94cd-9edc1ccfbfd6', b'1', b'1', 36, b'0', 14, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('e68428f8-d89f-4bb4-99f0-fb2b86a62bec', b'1', b'1', 20, b'0', 131, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('e6cf63e9-c966-4d00-81e1-4de66c4b5a4a', b'1', b'1', 2, b'0', 34, '8c3f5295-1c35-438c-b94a-cb20efab1858', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('e6e76565-0a84-42f5-acff-ee9a8af8af5b', b'1', b'1', 5, b'0', 0, 'af085684-492b-4f85-9738-4ad2ba0b0586', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('e7657e0f-c35e-4065-8c89-c1782cfe2095', b'1', b'0', 3, b'0', 28, '0b6ccbae-5159-4360-8372-9d50cc267856', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('e7a2c190-394e-44d9-ac14-ce635d5ad7aa', b'0', b'0', 1, b'0', NULL, '98a952fa-f7ed-4285-965c-211a259c00fa', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('e7a66923-2b45-4a12-a6fd-7dd15322eef1', b'1', b'1', 33, b'0', 53, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('e7c5da97-ce83-4c50-9f7d-c57189a9cfa5', b'1', b'1', 28, b'0', 83, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('e7f8832d-3193-4d04-9272-ab1573092045', b'1', b'1', 17, b'0', 45, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('e80c9218-0df7-4efc-b3be-616b74a9b94b', b'0', b'0', 7, b'0', NULL, '4acfca51-e726-47e8-9a1f-a4c898abfb52', '83ea719a-fafc-4899-8e76-d0c168575a82'),
('e880a940-438e-43ee-ba49-342a24bf48b9', b'1', b'1', 3, b'0', 34, 'e31a2d92-8837-4963-9141-7ed648eaf946', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('e8a54d2a-80eb-4aab-b5fd-6fc98808c06a', b'1', b'1', 23, b'0', 53, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('e8ad31e3-32c6-4386-921d-bc8e31ecc1c4', b'0', b'0', 10, b'0', NULL, '4acfca51-e726-47e8-9a1f-a4c898abfb52', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('e93defea-b1fe-41ad-9af0-b4ba87ea23d9', b'1', b'1', 22, b'0', 71, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('e964d0d8-5188-4720-a319-9cb83e185b74', b'1', b'1', 30, b'0', 36, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('e98414f4-097a-4db8-a962-983412cd7e95', b'1', b'1', 10, b'0', 0, '0b6ccbae-5159-4360-8372-9d50cc267856', '88822f99-73ca-477a-a726-30f2d05a1d3b'),
('e9e31c00-f424-4918-bfd7-d633e7208bcc', b'1', b'1', 31, b'0', 83, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('ea26cdcd-abae-46ab-b3d3-8421934c7360', b'1', b'1', 18, b'0', 197, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('ea92bb38-edb2-4ac8-8518-b47532c417cc', b'1', b'1', 34, b'0', 102, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('eb3362ee-5c9a-4718-8a5a-132f0fc598ff', b'1', b'1', 5, b'0', 53, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('eb9f7f36-3bed-4a17-b089-d6ee9a668b64', b'0', b'0', 5, b'0', 0, '66bf78be-ff0a-4da6-bd96-f1ebc7596889', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('ebde0c51-ef1b-46b2-9cb1-6f75967fa488', b'1', b'1', 21, b'0', 97, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('ebf5e35d-a42b-4500-94d4-20c94e9e6dbe', b'1', b'1', 3, b'0', 226, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'a659cf74-74fb-4853-89d7-0f8b28f510fa'),
('ec264abc-ad1e-48b8-9442-72be6b5b523f', b'1', b'1', 34, b'0', 36, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '920d60e9-297e-4131-acba-0b211c16634d'),
('ec2cd4f2-1d80-47fe-a91a-2b3dccf950ef', b'1', b'1', 19, b'0', 25, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('ed01dc3b-d2e6-4363-9fa8-395778043e47', b'1', b'1', 29, b'0', 115, '38bf5453-629e-40d8-987e-fa7540d2e64a', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('edda659e-d449-45de-8b1d-ad8a28ee388f', b'0', b'0', 8, b'0', NULL, '818fc942-1f2a-4322-b823-0cdcb6cb322e', 'a659cf74-74fb-4853-89d7-0f8b28f510fa'),
('ee5b1161-02cc-4dd4-8b31-3cbb56b5408f', b'1', b'1', 14, b'0', 97, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('ee9a8e93-1eda-4cf2-94e5-ee8de2954fbf', b'1', b'1', 38, b'0', 47, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'ba06689e-20f9-48f9-834c-21f4da657e76'),
('eee2db0a-61bb-4286-a42f-20012e6d7951', b'1', b'1', 2, b'0', 27, 'c6843fab-002b-4ce6-9e29-8ecb1637fc8a', '920d60e9-297e-4131-acba-0b211c16634d'),
('ef3eb1a7-04ed-4126-8d4d-3db182042c01', b'1', b'1', 40, b'0', 24, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '519bef57-6f85-42b0-bced-9b18b3cddb0a'),
('ef8f2acc-46a1-48fc-9aa3-537e04e3c80d', b'1', b'1', 19, b'0', 18, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('efa77b01-3f11-458e-9c81-90d49e3adb49', b'0', b'0', 9, b'0', NULL, 'b072337c-d185-4948-8821-7bf477e4b789', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('efc679a3-e9b1-42a9-b971-ed1f14ae0c77', b'1', b'1', 21, b'0', 17, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('effd0942-0e19-4c99-9e17-18e877883203', b'1', b'0', 20, b'0', 51, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('f0b8fa03-8131-43a7-a4d4-cb42957b7640', b'0', b'0', 5, b'0', NULL, '818fc942-1f2a-4322-b823-0cdcb6cb322e', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('f0c6bab2-19f2-4bc0-b32b-d2b09a69674a', b'1', b'1', 24, b'0', 138, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('f1374b93-4fd9-46d1-992c-6d545c73879c', b'1', b'1', 2, b'0', 10, 'd70334ef-973d-40ee-81df-ca23047b219a', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('f15a4882-b919-42a0-9844-c0deb508677f', b'1', b'1', 37, b'0', 40, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('f15bfa9c-09b5-4b9d-88b0-5b3ac8b31828', b'1', b'1', 6, b'0', 21, 'c4bcfde1-0f64-432b-a1a2-3aea537aba8a', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('f1c50bc1-5885-4317-a639-109714f7e708', b'1', b'1', 9, b'0', 74, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('f2166d0e-6906-4271-9408-c16dce2ac54f', b'1', b'1', 2, b'0', 15, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('f2188069-9376-46d6-af5e-02f137192f5b', b'1', b'1', 28, b'0', 41, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('f22f2b14-c88a-403e-b66f-8255cf2aade2', b'1', b'1', 5, b'0', 0, '6ea1d885-4a59-4c7f-be3a-e2a3d46d8a49', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('f2429455-ebe0-424e-b3bc-96eb0c027735', b'1', b'0', 39, b'0', 16, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('f2d962f0-e38b-4244-86ab-150a40d74b4f', b'1', b'1', 1, b'0', 12, 'af085684-492b-4f85-9738-4ad2ba0b0586', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('f49e1f2f-68c0-49ad-813f-2c85282a20dd', b'1', b'1', 4, b'0', 232, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'a357a043-6668-4da0-a4cc-406be5331cda'),
('f4d4592e-35c8-4c82-a89d-6b418f569218', b'1', b'0', 8, b'0', 40, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('f4eb3b42-930d-4611-a630-b32e65b650c6', b'1', b'1', 16, b'0', 36, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('f529b91e-9974-406b-b9d1-85ac43749b43', b'1', b'1', 10, b'0', 0, 'e31a2d92-8837-4963-9141-7ed648eaf946', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('f5e25f79-0491-4297-8c70-b17ef9312867', b'1', b'1', 11, b'0', 30, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('f5f6045b-c461-421d-8494-71d4a00b4f9d', b'0', b'0', 10, b'0', NULL, '818fc942-1f2a-4322-b823-0cdcb6cb322e', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('f5faef2e-b5c2-4706-9d47-2dea519cd83a', b'1', b'1', 37, b'0', 20, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('f6c620cb-a2f5-40bf-acdf-69f8bb0950da', b'1', b'1', 9, b'0', 13, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('f735565d-7192-41d3-be9e-42c142948f7c', b'1', b'1', 26, b'0', 88, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('f7412e9c-d2ae-4325-ac5a-445706c70a50', b'1', b'1', 1, b'0', 17, '6ea1d885-4a59-4c7f-be3a-e2a3d46d8a49', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('f7ccbbfb-2208-4e2d-b34b-55f3dffc5b0e', b'1', b'1', 39, b'0', 85, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'e57575cf-f563-4930-ac0b-68e14f4c6d3e'),
('f835d785-672f-4c6f-858f-72cdc11351af', b'1', b'1', 17, b'0', 50, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('f8bc3b93-e74a-47b0-9a04-e222365885e2', b'1', b'1', 7, b'0', 30, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('f8ec6038-af79-44c3-b91e-4e9b060b41f7', b'1', b'1', 5, b'0', 0, '460dc931-f203-432a-a275-54d3420a46f0', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('f924f7bb-2860-4771-99d3-818da336003a', b'1', b'1', 21, b'0', 32, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('f9e21712-3634-475e-beb7-fb47b6339a07', b'0', b'0', 5, b'0', NULL, '98a952fa-f7ed-4285-965c-211a259c00fa', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('f9eef4ef-21df-4256-963c-3c7a7d8b5b96', b'1', b'1', 9, b'0', 24, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('fa19d1f4-108c-402f-a949-444be415e595', b'1', b'1', 11, b'0', 13, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('fa58f9db-abb1-4f8a-ace9-b967b9026852', b'1', b'1', 27, b'0', 67, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '5e2ee033-18ef-49aa-b2ff-e3ae725d9ded'),
('fb1c0439-03e8-4ed0-8fe5-ef99d0f35229', b'1', b'1', 35, b'0', 17, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('fbacc190-fe74-49cf-85c4-8776e11f1060', b'1', b'1', 39, b'0', 126, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'a9a9ef9f-a737-4aee-bcbf-f735881cbd67'),
('fbc0007c-f79d-4ac0-8ee1-e61a1e411810', b'0', b'0', 2, b'0', 0, '66bf78be-ff0a-4da6-bd96-f1ebc7596889', '920d60e9-297e-4131-acba-0b211c16634d'),
('fbe4ba8c-fd61-4740-9407-b8234ff91e25', b'1', b'1', 13, b'0', 70, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('fc1ec969-e68a-4f1a-8fab-4731202bda3f', b'1', b'1', 33, b'0', 63, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('fc631979-cbd9-4958-a0b9-97382a89a35a', b'1', b'1', 33, b'0', 15, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('fcaec978-d09a-42c7-b1c8-db7ddfe7fc40', b'1', b'0', 5, b'0', 78, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('fcbaf5bf-5aee-4cd1-85ba-959b6aefc255', b'1', b'0', 3, b'0', 200, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '50127fef-b8c7-4f54-bc3c-2a860a7eaf13'),
('fd5630b5-b289-4e72-bd7a-5c6df0f16cf4', b'1', b'0', 37, b'0', 11, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('fd5c210b-9700-4d6a-a437-9c6c6c8b28fc', b'1', b'1', 18, b'0', 61, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '580a1a41-fc48-4978-899b-4958e023f856'),
('fd601f41-ee93-4430-b11d-e2af2c12fbfc', b'1', b'1', 4, b'0', 76, '565a44a7-9b82-4210-9569-4dcc8cd7d220', '7481b1ec-e880-4b27-afdc-4bc0d0837920'),
('fdb28436-234e-486f-99eb-51e8eac87981', b'1', b'1', 18, b'0', 15, '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('fdcab342-2e76-4cfd-a517-e51374fe7c97', b'1', b'1', 5, b'0', 0, '182f49d1-9676-4bd3-a108-58eb6074f693', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('fe48b909-d114-470a-8378-047ebf73631a', b'1', b'1', 37, b'0', 60, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '8d960f6f-acb4-43c0-89aa-7e2ec8be0c52'),
('ffcca3a5-68d5-4b1a-b779-a5e64fd4b39c', b'1', b'1', 39, b'0', 108, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '7a04bfbd-4944-4184-a543-aa4ff5431e0b');

-- --------------------------------------------------------

--
-- Estrutura para tabela `attempt_question_answers`
--

CREATE TABLE `attempt_question_answers` (
  `attempt_question_id` varchar(255) NOT NULL,
  `option_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `attempt_question_answers`
--

INSERT INTO `attempt_question_answers` (`attempt_question_id`, `option_id`) VALUES
('001b13cc-ddee-4620-81af-2a3127f8c595', 'c3512a15-776a-401a-935b-bdc1348e818d'),
('016e2a9a-c0f4-43ed-b485-19629dadff9f', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('0275b846-f705-40c6-b70a-3b5bba1366fa', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('02c04f10-3de2-4f0c-9535-8c48cca219a1', '2cb307e8-27e7-4ac5-89dd-65f50aa7d967'),
('034e0f66-5330-484f-91bc-ba64e611e973', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('03501f18-b52b-4967-b8d0-0ea516e88c9e', 'bc40c6b7-d156-47e6-b5ab-85a5fa274554'),
('0350bb68-2799-429b-b956-418f96c6e04b', '189040c3-11b6-4ebd-9321-c88fd671c328'),
('03c322c4-1840-49a6-8be1-cfb7fc3883a2', 'd8e02117-18b7-4aea-9ef5-3465b9b9e660'),
('04bb9341-9759-4a36-bcdb-76db26cf4d2f', 'fac1b7a3-f7a0-4970-aa20-6fe5583f5281'),
('04ef450a-8271-40cf-a3cf-9eefe15d154a', 'de9bffb7-408a-43bf-902b-ca6833183dda'),
('055bbf2f-c9b8-4ccd-8825-de840a964fc2', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('05dcde75-9e8c-481e-b2ce-d52cc1d213be', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('061307e8-8d87-48f0-a392-653b6c1c8088', '16a5d5f1-19b6-47c1-af59-9d81ae8ee91d'),
('061307e8-8d87-48f0-a392-653b6c1c8088', 'd5c86b80-1b4e-4d90-ab07-91eedbb534b9'),
('070f9ad9-70c3-4a4e-b66b-cc2e6795ef7d', 'e340eb1c-c154-47e3-a5db-748a8e125258'),
('07718459-afd7-48f0-87b9-000505bd2bd4', '2f23bf56-5f25-43f7-be38-cf1d2b2bd534'),
('07820e91-7a25-4c45-9743-ccadb398460c', 'b0112ba3-f085-4bef-a27d-76d189bc729f'),
('087caf1f-80cd-41e7-9821-0e1ebbba9022', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('0933966f-af4e-4d96-b21d-b5c05fb5318b', '0b8e8dde-ff0f-4e43-b490-85d9cda33825'),
('0a07c3a9-36ce-4ef8-86f4-011213acaf9b', '7713f712-2018-4b61-a69f-d1773d363085'),
('0a61f325-3e0b-44e4-94d1-625e0dfe6ce9', '90842311-aa0b-437e-845a-3c7fea052568'),
('0ac952b2-b298-467a-b812-bfd184b05ef0', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('0b691579-4cc2-4a5b-9389-7873ae54cf61', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('0c665362-a679-4b6b-bbcf-f106bc91a33d', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('0c917aa1-247b-4fb7-bf9e-76421762749e', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('0cd789a8-895d-46c1-a905-8061a2d33cae', '6a568743-2f5d-4721-93c0-826d4182609e'),
('0cde9edf-f7e5-4c48-bc93-27096eb664bb', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('0d4f61ee-b320-4426-83e0-b9ae12d8a9c7', '2720d783-1917-411b-bcc8-b064adbdecc7'),
('0d8a8d10-0dc7-44ee-9fca-1f99bd1fa495', '310623e7-92e2-4745-a261-4d00dfc64015'),
('0d947196-8813-4c0c-b5c5-7a8ad156aba8', '666fe799-2e9e-4dca-8cf0-b912bbce8954'),
('0d947196-8813-4c0c-b5c5-7a8ad156aba8', 'c921c5eb-acf6-4fbd-b1e7-5ab9dfa29dc5'),
('0e124702-c077-4e36-a292-dd61bee4563b', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('0e69cf90-926b-4258-835a-948b266fceaf', '91920183-58a2-4e60-8115-142f4dca5d16'),
('0e861e92-c5ae-47c7-b063-900a81f4735f', '5a43c833-9c02-429d-832c-d80f049d65fe'),
('0ed77989-20db-46f1-83d4-cbe7ca265510', '8ffaf09e-bb2a-4b71-9d14-f800c32d7ec4'),
('0ed77989-20db-46f1-83d4-cbe7ca265510', '9750c7ae-c0d8-4cf8-a289-994a17a4a7a1'),
('10141d24-8ed9-4083-b8f4-7ffdb392d731', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('102d6980-37b8-4af9-ad78-06bd4517ba7a', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('10362a21-5fd3-4359-ace3-6886e4c64adb', 'ec53c19a-e0ac-4629-8082-9215ea86577b'),
('11df9d5d-773a-4311-bc86-04b9acfefd2a', '05e46b88-15f0-4b56-88aa-8549e24438ef'),
('1233784d-089c-424e-b1b0-d776b7170062', 'd4444256-7576-4744-8c70-f0cae835550e'),
('133af22d-8c66-475a-998f-fa9ded2a2fa1', 'de9bffb7-408a-43bf-902b-ca6833183dda'),
('137bed65-2456-44a7-be8d-7214730d7d52', '01bf6370-6174-4a07-9c6f-bd7c67c86ffd'),
('13a9d0a8-8ceb-4a90-ab7d-92f243b25cf2', 'c9a77b2d-40b6-4e2a-9d49-fa1539ca3873'),
('13fe7250-9b07-4a0c-8c6d-c09ac6729716', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('1427bd7e-1b57-44bc-ab8f-5ed5ab38e356', '18165119-a38a-4832-b92c-41c49e5343e6'),
('153b97e3-5d81-4e99-895b-9e1e49ef4ae6', 'e340eb1c-c154-47e3-a5db-748a8e125258'),
('157e5ec0-3b90-497d-847b-0d65937e7fae', '2f23bf56-5f25-43f7-be38-cf1d2b2bd534'),
('187c9435-e1c5-4b68-9dc6-f9bc66afa6f2', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('19589835-3e9d-444f-b3b1-c069efcdcaec', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('196e4e46-05e8-4558-8033-f2f676f58b76', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('1a86083c-5a3a-455b-a533-724c548fcb14', '2720d783-1917-411b-bcc8-b064adbdecc7'),
('1a90ac8f-b0c7-4cae-89b0-d615940eadcd', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('1a99c73b-9701-4c7e-bcfd-532fab2946f4', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('1b0e59db-bb7d-4fee-a120-82fc43eb3d59', '920aab65-65bd-45f7-8757-cf5d04961654'),
('1c0f00ab-b2eb-4c1c-9bfc-a41ace14d961', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('1c782f00-374c-446f-90f1-266835339dbf', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('1d0059e2-01e5-4760-9801-e0889eb364ac', '8e309c9b-be6a-4826-8e6e-92222f1341aa'),
('1d0aa482-a52a-4b45-bc52-08d5389dbbed', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('1d15573c-4cec-4e71-bed1-ed2860dcf372', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('1de150ed-5dbd-43da-999e-2ba55063090d', '163c5389-ee4c-4a33-b5b4-bd39497801f5'),
('1de150ed-5dbd-43da-999e-2ba55063090d', '8ffaf09e-bb2a-4b71-9d14-f800c32d7ec4'),
('1e26fbe0-40d9-464a-8144-6954fa056333', 'b7b3a44a-b378-4c0b-9ffe-64bfdb314ac5'),
('1e26fbe0-40d9-464a-8144-6954fa056333', 'd5c86b80-1b4e-4d90-ab07-91eedbb534b9'),
('1e5ca610-77f2-4609-98b6-9fc7ebc90eb5', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('1e8ca6fd-a96a-4af5-90bf-2270cc173eea', '920aab65-65bd-45f7-8757-cf5d04961654'),
('1f2a13fe-24ac-444c-8769-a04dd070ae49', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('1f3b5276-6d07-4613-adf6-d345efcd1b03', '3e067eb0-d1d0-4d08-bb4a-97d366d621e0'),
('1f416e26-f371-4116-9b4f-986c98113566', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('1fcd792a-dd73-4af2-9d2b-130c01711399', 'd195bd06-62cf-47cd-a977-5a4fa64b234e'),
('1fdb589a-4b5c-469f-92a7-a777ae44358a', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('1ffc3081-e870-4df3-9742-da1c42bda3c1', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('200b87fa-42b6-46fe-afa1-90647dc50072', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('2079c8cc-401e-4452-830e-85f74888b716', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('2083752f-003a-48c9-b039-db01f87546df', '304c3a2d-aa88-448c-b2c3-3c3e98302cfc'),
('20955220-0544-4f23-a740-59d59df0b492', 'fa1da5df-0e7c-471c-86e2-2bbe4b3b6a2e'),
('2216728d-27ae-4eff-aea2-c0e2bc07c2c9', 'ae5e0ee2-e13d-43bd-b94b-eed509332a93'),
('2284dbac-fcff-41fb-ad3a-37a9aa20d3ab', '6a568743-2f5d-4721-93c0-826d4182609e'),
('228a43f0-b607-4b32-8d47-312b7279cc3d', '6a568743-2f5d-4721-93c0-826d4182609e'),
('22c29da9-3cbc-48d8-a58d-a8f83429128d', '6a568743-2f5d-4721-93c0-826d4182609e'),
('231fb081-e563-4d56-9ca9-b84fd65f8efe', '18165119-a38a-4832-b92c-41c49e5343e6'),
('23211c9e-65a8-4b6c-bec5-55f2b22bf6a7', '2128f27d-3561-474c-9c00-a38881ce90d1'),
('237c2917-9b0c-45a8-b210-3bd1d121d234', '666fe799-2e9e-4dca-8cf0-b912bbce8954'),
('237c2917-9b0c-45a8-b210-3bd1d121d234', 'c921c5eb-acf6-4fbd-b1e7-5ab9dfa29dc5'),
('24e3c82c-7bd3-4c89-aa0f-b840aa3d7fea', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('2689fbb3-a796-4fef-bfe2-ba6625509ea8', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('2703e039-6436-44c5-b543-a9d016e33b85', 'ac22b22e-6568-4943-84b1-41a2545ec7ff'),
('2774b9b4-0c4e-465d-a363-35e764b3c1ba', 'c85e8672-9709-41ec-871d-b196973dd91d'),
('28971c5c-ba77-4586-9a49-160f7a902ac3', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('289cb478-9eee-491d-80e9-f424b4d36497', '53dbb6dc-2c76-4b52-b114-20b766b7dbd9'),
('289cb478-9eee-491d-80e9-f424b4d36497', 'bbe28cc1-4817-499c-8cd2-f03c1f8eceba'),
('28a6b798-e09f-43a5-91ca-7e48a8ce98ba', '91920183-58a2-4e60-8115-142f4dca5d16'),
('28def78c-7135-4221-aade-df4aa6820f37', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('294f2d5e-30ee-468a-bed6-013e9f94e3de', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('297e88d9-13de-4029-b633-7090c6de533b', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('2996f2a7-d407-498d-99ca-897c99783a7d', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('29c7e14f-1ebc-4e6e-b579-9170eedfc682', '163c5389-ee4c-4a33-b5b4-bd39497801f5'),
('29c7e14f-1ebc-4e6e-b579-9170eedfc682', '32d50195-0568-44b0-98a6-fc0d9c3c3bb8'),
('29c8a4e0-5bea-47b7-a8e8-7a302875bec1', '8ffaf09e-bb2a-4b71-9d14-f800c32d7ec4'),
('29c8a4e0-5bea-47b7-a8e8-7a302875bec1', '9750c7ae-c0d8-4cf8-a289-994a17a4a7a1'),
('29ec81f8-6f7b-4cac-8d87-060e0821cdfb', '2cb307e8-27e7-4ac5-89dd-65f50aa7d967'),
('2ab2210a-9123-4846-b092-85b346a53d5c', '749c136f-2dbd-4450-9e10-323a85a5515f'),
('2b2e03ae-3970-424f-b35e-92e95bc6053a', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('2b86d523-15df-4228-a4cb-6aff946aaa4d', '32d50195-0568-44b0-98a6-fc0d9c3c3bb8'),
('2b86d523-15df-4228-a4cb-6aff946aaa4d', '8ffaf09e-bb2a-4b71-9d14-f800c32d7ec4'),
('2e21e3ff-071c-45cf-963a-8fb125a9bc8a', '920aab65-65bd-45f7-8757-cf5d04961654'),
('2eba381a-d6a0-4925-b268-e6b7a5133e16', 'ce389348-2d47-48cb-bbad-d06c629295a0'),
('2f196c86-a3a0-479d-afe5-c47d5e6cad41', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('2f85092c-fe4a-4ac6-b3e4-eba3d8d3a18f', 'ac22b22e-6568-4943-84b1-41a2545ec7ff'),
('2fadac04-0b3f-4e83-868b-0228f9504026', 'd215dda3-1c14-412e-a909-3ed6d3783f1d'),
('2fe146d6-8bde-440d-a3f2-2e5182c7f1a0', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('30369828-7a3f-4a91-9097-749778da292e', 'fa1da5df-0e7c-471c-86e2-2bbe4b3b6a2e'),
('30c0e062-b8a1-45b7-97da-a0b0883da0b6', '558aaa22-c7ca-4884-bb5b-adfbdda5c51f'),
('317edcf6-028e-4bde-bcab-bc9e22a1fd6d', 'f3727174-d737-4e80-ab09-e59e3a76d07c'),
('31dca9cd-96f0-4ab6-ae44-965b2ebe6ac2', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('31e02b1b-3440-48c3-85d2-f64e4d6986b8', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('3200a96c-c69f-4e94-b14a-c8ee757b907e', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('32322958-92dc-4120-9836-d590d1b4b4cb', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('33251853-2793-4fc6-adc0-943713747275', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('34148628-e540-413c-93d0-873490292a53', '83da41c7-21ee-4e05-8bfc-a3ec2000f79a'),
('34a779ee-140a-461f-b340-246ce4ea7ab1', '315c38a4-541e-4c13-8317-bd72fa8ff672'),
('35ae2953-c636-4c77-96bd-3cc3792eb4ba', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('37257690-5d2a-4450-a409-74fb5e166249', 'fa1da5df-0e7c-471c-86e2-2bbe4b3b6a2e'),
('3737cd52-04e5-42b8-b04c-5e27e17e132b', '5ce9dcb5-77c8-460b-9cda-0b3656307581'),
('37c9c43d-246d-4c8c-b951-5a5893148ea1', '4e194ca7-b2f5-4c48-ade6-9ee0861fecfb'),
('37fbb0c0-b818-428a-bbb0-9ba2f48e1647', 'd215dda3-1c14-412e-a909-3ed6d3783f1d'),
('3817526d-07bc-45c4-b495-3daf4c9ccde2', 'fac1b7a3-f7a0-4970-aa20-6fe5583f5281'),
('38195bb1-b6fb-49bc-90c7-5e04a21783e9', '2f23bf56-5f25-43f7-be38-cf1d2b2bd534'),
('39693032-e923-4529-b30e-936aca76732a', '5ce9dcb5-77c8-460b-9cda-0b3656307581'),
('3a7945b8-a4dd-4d9e-8edb-5d52c78aef2d', '2b376e22-ab7d-4ea7-8e60-d7aadcd4b1a1'),
('3a7945b8-a4dd-4d9e-8edb-5d52c78aef2d', '401051e5-c7d8-467b-97f3-b62907b41b7f'),
('3aaa6399-a3ef-4daf-a564-0a6304e7f052', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('3c31ace0-1e6d-4b89-a1ce-2fda89dc4143', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('3c6d6dd3-6a76-4018-b33f-ff4bca7cd8f3', '310623e7-92e2-4745-a261-4d00dfc64015'),
('3ca39d4a-b08f-455c-850f-43f5e1abd098', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('3ce22b4b-2a17-475b-9f7c-f01bfaa695d6', '5b739865-78d4-401c-b444-f478b4abf98c'),
('3d601a95-1306-486a-a051-ca87ce717f40', '7713f712-2018-4b61-a69f-d1773d363085'),
('3f34f7b1-c066-4dc3-bb86-528128adcfda', '97cfeca7-091c-484d-a0a5-9bb354225442'),
('3fba7fbd-05c8-4c4a-9650-c7fd089a2dff', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('40387c73-aa7e-47fc-bbf5-62e67591a344', 'ce545cf5-5ca9-4498-be22-4e7d77273084'),
('4098ba61-9f33-42ff-b740-b12f1be98ae4', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('40b084cf-6dad-4b98-b93e-0843f54a679e', '08f56545-f64a-4acb-8da6-ca77532f8bb7'),
('40dc55a4-e00f-4f20-a457-b460ff1e6bf6', '8e309c9b-be6a-4826-8e6e-92222f1341aa'),
('4124820f-7f31-4d59-bfa7-17923417abb4', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('41734430-5145-4413-8e37-a6996433da98', '91920183-58a2-4e60-8115-142f4dca5d16'),
('421cdd27-19ae-48e9-8e51-77ab4728aeae', '0b8e8dde-ff0f-4e43-b490-85d9cda33825'),
('43a4230f-1903-4c9a-92ad-548cbe5434f4', 'ae5e0ee2-e13d-43bd-b94b-eed509332a93'),
('43cf10d8-7cf4-40d9-a8d1-b1738154ac7c', '5c8af1cb-d278-4036-bac5-344870dccfda'),
('43e181ba-88fa-4d2e-ab58-6781ee74286d', '5a96472a-c700-403a-946a-892f62af1cde'),
('443d07f4-1eea-48fa-a11a-dd267e367b83', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('44b0d7a7-2b0e-4b87-bbd8-47a87afa17a7', '189040c3-11b6-4ebd-9321-c88fd671c328'),
('4508040d-7b30-4ecf-b371-a0b65486869d', '5a43c833-9c02-429d-832c-d80f049d65fe'),
('451efd99-df23-4fe5-b7fe-7a050e6fcc7c', '6a568743-2f5d-4721-93c0-826d4182609e'),
('4572b81d-bbe4-4acd-a877-e6312f37887a', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('45778ac1-bbdb-4428-8dd8-796497af7270', '5b739865-78d4-401c-b444-f478b4abf98c'),
('4628f5ea-88d7-44f0-aa84-663ac4a71564', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('467ab5b7-e1c4-4b96-8cef-60736ba4d7e7', '2b376e22-ab7d-4ea7-8e60-d7aadcd4b1a1'),
('467ab5b7-e1c4-4b96-8cef-60736ba4d7e7', '401051e5-c7d8-467b-97f3-b62907b41b7f'),
('47d25087-3292-40c3-a0d8-aa451bb2accd', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('47f9862f-2b1d-4411-9d00-fc35cb61a090', '34bab1d3-4935-4e55-9f23-1bb7d6b7f939'),
('47f9862f-2b1d-4411-9d00-fc35cb61a090', '6c47093b-6154-439a-9a10-687f93504c56'),
('48ae7f83-29c1-48b7-b425-009f92ea59e1', 'a8d79258-ef67-4e35-a979-771edcaa1337'),
('491c02b0-8cf8-4b11-95ae-3540d3992e4a', 'd8e02117-18b7-4aea-9ef5-3465b9b9e660'),
('4a2112b6-9007-493f-952a-c822ebe29b4e', '5c8af1cb-d278-4036-bac5-344870dccfda'),
('4a9e0036-15b4-42b2-8d56-189283fc5b07', '046ee2a2-c19d-4c54-802e-81fd81323c5d'),
('4b73674d-0e6b-4f7d-8efd-d83245882fa7', 'c4b51e95-69c4-4e29-8c8b-cf5f32b04c7d'),
('4ba2c09c-d144-409c-92d1-77d842fc59b4', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('4beba320-b0ef-4275-bdfb-f97bcbb5f61e', '6a568743-2f5d-4721-93c0-826d4182609e'),
('4c712321-07c1-4c36-bfa5-54d5685c00ca', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('4c949820-3375-452b-825f-e4a63cf143e2', 'a7ff55f5-5a4a-44c0-8a60-626bbb8e320f'),
('4ce80ba5-7340-4c3e-9edb-f7e75dffe862', 'a52a9e5c-ba25-4422-936f-f8877b47afbe'),
('4ce80ba5-7340-4c3e-9edb-f7e75dffe862', 'b7b3a44a-b378-4c0b-9ffe-64bfdb314ac5'),
('4ce80ba5-7340-4c3e-9edb-f7e75dffe862', 'd5c86b80-1b4e-4d90-ab07-91eedbb534b9'),
('4cf885a8-ebc6-4057-9fbc-8e95c3f78322', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('4d45750a-a7be-418c-9068-7541e319eb13', '1d917b29-dba8-43ff-b4bc-e2f29c0cd705'),
('4d5413ec-0474-405f-aed1-3d7d6df46e3a', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('4e5c7956-fbd3-4d39-8e91-0fe0344c8f19', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('4ee44e24-be0b-42be-bf13-86b61fa9ea78', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('4f6bd5d5-478b-4495-822e-bc9480cb9f5a', '27e1910a-6438-479e-82fe-0f7df4339363'),
('501a8138-8bd6-4924-a542-e992e7eb54d7', 'c921c5eb-acf6-4fbd-b1e7-5ab9dfa29dc5'),
('503f1616-bfa0-4189-a0eb-af7bea290ca4', '2128f27d-3561-474c-9c00-a38881ce90d1'),
('50422693-5ab2-4116-bc00-8c31f102d9d9', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('506554da-036d-46bd-a336-3db95aec3a9c', '16a5d5f1-19b6-47c1-af59-9d81ae8ee91d'),
('509c705d-fb6a-4128-a5dc-73b62bc2df23', '3e067eb0-d1d0-4d08-bb4a-97d366d621e0'),
('50dca683-adba-4e14-af9a-bcf5febb0540', '8ffaf09e-bb2a-4b71-9d14-f800c32d7ec4'),
('50dca683-adba-4e14-af9a-bcf5febb0540', '9750c7ae-c0d8-4cf8-a289-994a17a4a7a1'),
('52438dcb-cd99-4a5d-9f70-db624b12527a', 'f927520d-620f-4650-9fe6-7743e9c6dd01'),
('528a3432-e7b1-4056-b9fe-90aabd978421', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('53c0183a-de82-46c8-b6b2-18e886815120', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('5478af86-e38a-4c9e-947f-9c6276f33ad3', 'ce545cf5-5ca9-4498-be22-4e7d77273084'),
('5507a44b-14c3-42ea-b9d8-9cde79faa9de', '84522644-3183-433b-bde7-e7697d973e3d'),
('55f10b82-4da0-491a-a509-bac716c40aff', 'ac22b22e-6568-4943-84b1-41a2545ec7ff'),
('56e40091-1c0e-4c86-a777-302054a3edd7', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('577d7483-d4a8-47bb-a53b-1a57cf876fca', 'b0112ba3-f085-4bef-a27d-76d189bc729f'),
('57da33cc-e43f-4054-a45b-55bf2544a919', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('5819521c-d3d6-4806-a6bd-c627dda92722', '27e1910a-6438-479e-82fe-0f7df4339363'),
('58515262-0348-4347-a828-767c91fd6e33', '5c8af1cb-d278-4036-bac5-344870dccfda'),
('5858b9cf-38e7-46df-be8e-2292393dad2b', '7713f712-2018-4b61-a69f-d1773d363085'),
('585b6fdb-12a0-4173-8dce-da19eeed7565', '91920183-58a2-4e60-8115-142f4dca5d16'),
('5938bb50-976b-4fbc-a0d9-67a86736c8e3', '05e46b88-15f0-4b56-88aa-8549e24438ef'),
('596c6e51-66a4-4616-a61a-3d524337ed97', '3e067eb0-d1d0-4d08-bb4a-97d366d621e0'),
('59a874ee-2cea-467c-9507-b01b586d9b23', '1d917b29-dba8-43ff-b4bc-e2f29c0cd705'),
('5ababe2f-abc1-45c9-91ab-af28bbd9ce26', 'ae5e0ee2-e13d-43bd-b94b-eed509332a93'),
('5b37c4a7-51df-41f8-9e42-a647c242ed72', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('5c471d34-1635-42f7-80dd-0504ce70ef08', '21719c4e-1804-497f-bdce-4c14041849ee'),
('5d579a59-b116-4084-8c52-887bac321d3b', 'ec53c19a-e0ac-4629-8082-9215ea86577b'),
('5dfa3f3e-15bb-4026-bf3a-99f971f35150', '6a568743-2f5d-4721-93c0-826d4182609e'),
('5dff3e91-138d-4994-bf3d-50364b47f471', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('5eb8e7ad-8dd9-4272-b16b-0db92255d2d5', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('5f50a761-d060-4ac7-9131-4151c44414a5', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('6043a549-3ea9-430d-9c40-13df80eadf55', 'c85e8672-9709-41ec-871d-b196973dd91d'),
('60c58a1d-e681-4c8b-b756-19200d57f8b3', '787192c6-6633-4fbc-9c78-6ed49726161a'),
('60f7dfe3-a656-4e7c-909f-8a9f0873ea33', '3e067eb0-d1d0-4d08-bb4a-97d366d621e0'),
('6189603d-2050-4948-9677-00a8f164a24b', '749c136f-2dbd-4450-9e10-323a85a5515f'),
('618c40c7-8a6b-4d41-a57e-bb225794c075', 'd7d293d2-4cfe-4d61-8d0b-3935959a2515'),
('62768e8b-6fbc-48fe-9853-d4a6ef2506f9', '91920183-58a2-4e60-8115-142f4dca5d16'),
('6278e408-b329-4603-b364-01710b5a96e9', '0b8e8dde-ff0f-4e43-b490-85d9cda33825'),
('628fd40c-c0ed-47fc-9826-b37f9b3ba21b', '83da41c7-21ee-4e05-8bfc-a3ec2000f79a'),
('6323e96d-985f-40ee-b942-68404cb1aac2', '53dbb6dc-2c76-4b52-b114-20b766b7dbd9'),
('6323e96d-985f-40ee-b942-68404cb1aac2', 'bbe28cc1-4817-499c-8cd2-f03c1f8eceba'),
('64918c5c-b86e-4778-a859-62686c4bc206', '05e46b88-15f0-4b56-88aa-8549e24438ef'),
('64b7cb8a-33f9-47f5-bfc9-65ca527ada9a', 'd8e02117-18b7-4aea-9ef5-3465b9b9e660'),
('65116519-56c5-4300-8c50-f523e9b2cd64', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('651453a2-0599-4fb6-8c2f-df322f845cea', '53dbb6dc-2c76-4b52-b114-20b766b7dbd9'),
('651453a2-0599-4fb6-8c2f-df322f845cea', 'bbe28cc1-4817-499c-8cd2-f03c1f8eceba'),
('65c5c87d-c3b5-4f37-a451-5164a3cdb1fc', '27e1910a-6438-479e-82fe-0f7df4339363'),
('65d9baa1-b27e-48ce-b7d4-81fc6ef4cad5', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('66446e3f-2278-474e-a9b7-c59692144e5b', '0b8e8dde-ff0f-4e43-b490-85d9cda33825'),
('664876ba-6bf6-49c6-bd02-15105884078f', 'a52a9e5c-ba25-4422-936f-f8877b47afbe'),
('664876ba-6bf6-49c6-bd02-15105884078f', 'd5c86b80-1b4e-4d90-ab07-91eedbb534b9'),
('665370dc-d89c-4a9f-832e-ccb58ad54cf6', '84522644-3183-433b-bde7-e7697d973e3d'),
('665370dc-d89c-4a9f-832e-ccb58ad54cf6', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('66aa04e2-0a51-4bd3-a910-d67ea5c823d8', 'ac22b22e-6568-4943-84b1-41a2545ec7ff'),
('66bbf349-1571-4039-ba51-fb77260f53fc', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('67ec820d-0e8f-46ef-a7b7-b79be42e6368', '920aab65-65bd-45f7-8757-cf5d04961654'),
('68515d22-8c21-4383-9665-d57726e0b69c', '5ce9dcb5-77c8-460b-9cda-0b3656307581'),
('6856b88f-be5d-4ddb-ae24-ea6fdd2badaa', 'fac1b7a3-f7a0-4970-aa20-6fe5583f5281'),
('686824f7-bac5-4d45-8cf9-9c3aa97385a8', '4e194ca7-b2f5-4c48-ade6-9ee0861fecfb'),
('68bd0f8b-ba32-4dc7-a437-75551fdbe08d', '2f23bf56-5f25-43f7-be38-cf1d2b2bd534'),
('6906319e-4c4c-4778-a54f-233746ae247d', 'ce389348-2d47-48cb-bbad-d06c629295a0'),
('69779446-fe49-4123-bd51-30f3fcca0c56', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('6978280b-288a-4222-8e62-8ea071433932', 'ec53c19a-e0ac-4629-8082-9215ea86577b'),
('69c1b63d-b12b-4247-afb5-f2d835f893cf', 'd7d293d2-4cfe-4d61-8d0b-3935959a2515'),
('69d91681-3af8-4c39-867d-7691a93e019e', '310623e7-92e2-4745-a261-4d00dfc64015'),
('6a55c04b-c6af-4f1a-a129-afb8a625d0fa', '6aba2f99-e237-4300-a5df-5378633aa49a'),
('6a92a795-f168-4328-99bb-714055c1f6d6', 'd60209c9-9600-4b05-b20a-300756c810a4'),
('6a9d1aca-c8e7-4be4-84d2-fe8adce64572', '01bf6370-6174-4a07-9c6f-bd7c67c86ffd'),
('6c4564a5-4f5d-4f74-8701-8e91f645301d', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('6d96276f-61fa-4306-aa58-d7033fe15ecb', '6aba2f99-e237-4300-a5df-5378633aa49a'),
('6e3dd8b4-fb8e-4098-93f8-844bf4ae44da', 'bc40c6b7-d156-47e6-b5ab-85a5fa274554'),
('6ebc666c-20e3-4346-971d-6792fd14a96b', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('6ed62315-132c-4671-946f-29e17dba4dc6', '92eaf6c6-dc7b-47d3-8964-1db439f5d0ac'),
('6f1a5b39-3053-4872-8601-b79f4785b321', '163c5389-ee4c-4a33-b5b4-bd39497801f5'),
('6f1a5b39-3053-4872-8601-b79f4785b321', '32d50195-0568-44b0-98a6-fc0d9c3c3bb8'),
('708baa05-f16c-4e6d-a7ac-df7428a82bc5', '1d917b29-dba8-43ff-b4bc-e2f29c0cd705'),
('7195ea4f-aa5f-4539-a55d-3f7b934d306a', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('71a4ba3b-4ee7-4988-84d4-b1185491b81b', '08f56545-f64a-4acb-8da6-ca77532f8bb7'),
('71a4ba3b-4ee7-4988-84d4-b1185491b81b', '5a43c833-9c02-429d-832c-d80f049d65fe'),
('71bf3186-78ea-4983-bce2-02cf9d320e9a', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('71da51a2-7464-460e-9908-d5f65aaaca49', '189040c3-11b6-4ebd-9321-c88fd671c328'),
('72ad48be-ff12-419a-ae8a-a43a14158c73', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('73236896-e1f5-4ab3-91eb-0e1487062299', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('734ead27-bd55-4893-bb66-aa08604bbbfc', 'd8e02117-18b7-4aea-9ef5-3465b9b9e660'),
('738719b9-5380-4cbb-b057-d16358908edd', '21719c4e-1804-497f-bdce-4c14041849ee'),
('740ba52c-be1a-47c1-b130-3fccf3729229', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('747c918e-ec4a-4c8e-9983-8691b87a3c05', '08f56545-f64a-4acb-8da6-ca77532f8bb7'),
('747c918e-ec4a-4c8e-9983-8691b87a3c05', '5a43c833-9c02-429d-832c-d80f049d65fe'),
('74930e33-3d7b-4954-b734-c713a4a7deb5', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('74c2aaf5-4269-45fe-a681-447e7846740d', '83da41c7-21ee-4e05-8bfc-a3ec2000f79a'),
('74d40884-9d31-45a8-b572-37756536a0b7', '6c47093b-6154-439a-9a10-687f93504c56'),
('750e97aa-7314-48ec-aaaa-d87c132095ff', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('7576009e-ed13-4913-a6ba-3689088049b4', 'd215dda3-1c14-412e-a909-3ed6d3783f1d'),
('7668504c-a150-4c42-8f72-a0d8f294d03f', '21719c4e-1804-497f-bdce-4c14041849ee'),
('766f12eb-5c04-41b0-af72-0bf28fe23205', '84522644-3183-433b-bde7-e7697d973e3d'),
('766f12eb-5c04-41b0-af72-0bf28fe23205', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('76ddd6d6-81fb-4074-8eef-1ba45a81b79d', '27e1910a-6438-479e-82fe-0f7df4339363'),
('77a66de7-8fec-4ae6-a81e-f830d62b84ae', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('77ab4698-78be-4225-aeab-dba54f1e582b', '8ffaf09e-bb2a-4b71-9d14-f800c32d7ec4'),
('77ab4698-78be-4225-aeab-dba54f1e582b', '9750c7ae-c0d8-4cf8-a289-994a17a4a7a1'),
('78d7b774-b271-4281-9524-e830138a7bf1', '920aab65-65bd-45f7-8757-cf5d04961654'),
('79003b8e-18c3-4bf1-942c-de3ca1609b52', '21719c4e-1804-497f-bdce-4c14041849ee'),
('799cd3eb-9fe8-4b92-a833-cbd10ef71260', '304c3a2d-aa88-448c-b2c3-3c3e98302cfc'),
('7a2c336c-e5a2-4632-8a94-d9a4be1c9f6a', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('7a691cb8-2509-4ac4-9f21-523728c31772', '7713f712-2018-4b61-a69f-d1773d363085'),
('7a865520-7282-4353-b8fd-d397738e4ede', 'd7d293d2-4cfe-4d61-8d0b-3935959a2515'),
('7aefa8df-fef0-4c1b-ba20-8069c7405c44', '310623e7-92e2-4745-a261-4d00dfc64015'),
('7b440066-d46f-4a7e-afc8-c12b40f00149', '21719c4e-1804-497f-bdce-4c14041849ee'),
('7ba6cf68-f7e8-4b2c-a21a-a74b1705fe7a', '2720d783-1917-411b-bcc8-b064adbdecc7'),
('7c21ada4-b231-4533-b290-2aafe56425bc', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('7c85f77b-21dc-438d-bb2c-82d293cf77d7', '01bf6370-6174-4a07-9c6f-bd7c67c86ffd'),
('7cc98dac-08c9-4b52-8a77-2c9b831171c8', '21719c4e-1804-497f-bdce-4c14041849ee'),
('7d0262df-89e9-4d27-9a9f-06d5b584f808', '16a5d5f1-19b6-47c1-af59-9d81ae8ee91d'),
('7d0262df-89e9-4d27-9a9f-06d5b584f808', 'd5c86b80-1b4e-4d90-ab07-91eedbb534b9'),
('7da5b833-2f68-45c5-aa7a-2c6f11cd006a', '54134827-3115-4f5c-8be3-648793f0a0ca'),
('7dedc331-4867-4be9-9236-fedb63d9c74a', '01a748a4-edff-4ee2-9362-329ae0b187de'),
('7e32e8bd-9539-4519-adb8-2681ab2840e0', '2128f27d-3561-474c-9c00-a38881ce90d1'),
('7e3aaa5f-94b5-4dc0-80c1-0e5a07cbd6cb', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('7e3c47d3-9dc3-45eb-936f-5c11212c9c58', '304f3b45-5bab-43f2-b5ed-2884f2838959'),
('7e61be2b-2c64-4a30-af67-72bd7d13a8ff', 'c3512a15-776a-401a-935b-bdc1348e818d'),
('7e9d9be9-bbcf-4b0d-b7bd-317e2a60bcee', '6389b2ff-e916-42f3-9445-ba2069fc58c0'),
('7f0120f8-19e9-46fe-bcc5-b2d807a7d986', 'ec53c19a-e0ac-4629-8082-9215ea86577b'),
('7f440633-d40f-495f-8cad-d85aa0fb10ea', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('7fd88e0c-c428-48d2-94c5-026306b3cb9e', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('80d58fa6-576e-4976-af33-bb22d7222278', 'a52a9e5c-ba25-4422-936f-f8877b47afbe'),
('80d58fa6-576e-4976-af33-bb22d7222278', 'd5c86b80-1b4e-4d90-ab07-91eedbb534b9'),
('816c381f-f86c-4ff9-b7ec-9ecd815c4f8a', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('8262c4e5-88f0-406b-b2c3-5c64acf8e667', '27e1910a-6438-479e-82fe-0f7df4339363'),
('827d008a-c7e1-4560-aadf-ef2b0168738c', '189040c3-11b6-4ebd-9321-c88fd671c328'),
('83d4df30-da59-4b7b-b9f1-64d70e24df6e', 'a7ff55f5-5a4a-44c0-8a60-626bbb8e320f'),
('83e47b2b-fd66-46de-a840-77d48258c428', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('840b673a-7523-4786-bd56-3dc81975d03d', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('84e02411-f1ce-4866-8a96-f3d67684bd96', '27e1910a-6438-479e-82fe-0f7df4339363'),
('85f6d2a4-40c6-4580-aa66-1cb8362675d1', '304f3b45-5bab-43f2-b5ed-2884f2838959'),
('86032d5a-bd6c-4928-ab39-aef1faf01a5c', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('86cd871d-0201-441e-942f-9f3e5d06c9ee', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('86f1bb51-f10a-4c63-ab18-2913b58a3505', 'd8e02117-18b7-4aea-9ef5-3465b9b9e660'),
('872b6b8c-4159-4fca-8108-a83aeba4e7ac', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('8747314a-c019-43cc-859e-6aabb435e360', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('874d6680-0854-40e1-9503-d0324938969d', '5ce9dcb5-77c8-460b-9cda-0b3656307581'),
('8774e8a0-1e1e-4fc7-ab16-598a445d5881', 'c79f8d71-27e1-4903-b3f1-6cd76988704d'),
('87e4720a-e01a-4f44-a0fb-bf5214b79449', 'd60209c9-9600-4b05-b20a-300756c810a4'),
('888df446-6ccb-4d9b-b445-5d876d010d1d', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('88c67348-421c-470b-8d02-d52c167a10b9', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('8922f261-7d06-4df0-940c-24f40caa917b', 'ce389348-2d47-48cb-bbad-d06c629295a0'),
('8a08b18f-5d65-45d0-89d3-6e78903b223a', '5c8af1cb-d278-4036-bac5-344870dccfda'),
('8a642089-6f59-4602-9c37-e8ea14939196', 'ce389348-2d47-48cb-bbad-d06c629295a0'),
('8a93c574-299f-471e-a864-33511b2ab3ea', '5d391c63-f745-43c9-a862-6720e687047b'),
('8b23bed7-827b-43e7-b699-69d4d5824d48', '5c8af1cb-d278-4036-bac5-344870dccfda'),
('8d14f3a6-cb1d-4759-8f2a-9ed86bfd8bd2', 'fa1da5df-0e7c-471c-86e2-2bbe4b3b6a2e'),
('8d349461-06fb-4f4c-8216-7db7a1daa1ff', '558aaa22-c7ca-4884-bb5b-adfbdda5c51f'),
('8e4b58dc-3ebd-424e-b3cc-42f49957110c', '2cb307e8-27e7-4ac5-89dd-65f50aa7d967'),
('8ef4d8c9-2547-4319-834e-23b212ab1684', '91920183-58a2-4e60-8115-142f4dca5d16'),
('8fd3fe4e-0159-41e9-95c5-0f23b2eba05f', 'ce389348-2d47-48cb-bbad-d06c629295a0'),
('901a9a1d-18a3-469c-8c1e-eb376d75d702', 'fac1b7a3-f7a0-4970-aa20-6fe5583f5281'),
('90d6686b-3736-454e-95fe-06669e2c6c1e', '34bab1d3-4935-4e55-9f23-1bb7d6b7f939'),
('90d6686b-3736-454e-95fe-06669e2c6c1e', '6c47093b-6154-439a-9a10-687f93504c56'),
('910a1ea9-d327-4f44-9b0b-9ae0523e2c0b', '5c8af1cb-d278-4036-bac5-344870dccfda'),
('910b91df-b3a9-45b2-96e3-28350d25fcef', '920aab65-65bd-45f7-8757-cf5d04961654'),
('925ac1f3-fc17-4762-a43d-c3975cd5ea9a', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('927157c6-b687-414c-a571-80fc5551acb8', '310623e7-92e2-4745-a261-4d00dfc64015'),
('929455c1-a0d9-44d0-9d86-4feae22c3480', '6a568743-2f5d-4721-93c0-826d4182609e'),
('92cc3ab7-b9e8-4fe6-a3da-36f7e31edf86', '53dbb6dc-2c76-4b52-b114-20b766b7dbd9'),
('92cc3ab7-b9e8-4fe6-a3da-36f7e31edf86', 'bbe28cc1-4817-499c-8cd2-f03c1f8eceba'),
('9393f42c-0d9a-492a-ad88-4216fe5f5b76', '8760bab6-f818-4e5e-9de4-2e40eb3aac67'),
('9437cb1c-9b80-4559-aba7-a98f389ee47b', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('9452465f-3ccb-4487-b064-1637a9327cf1', '5ce9dcb5-77c8-460b-9cda-0b3656307581'),
('957c090e-0543-4663-86f7-21d436751fbb', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('9615c86c-9c87-4cf2-bb01-9bf6a707becb', '5d391c63-f745-43c9-a862-6720e687047b'),
('9624dfae-7ccd-45f5-913f-6d19b97ee70b', '3e067eb0-d1d0-4d08-bb4a-97d366d621e0'),
('9667b239-876d-492b-bdf3-8e927ec2e688', '5e181ab7-c89f-4d5a-9c4c-77ba89528f2b'),
('96b709cf-8863-4755-b377-d34f96e49ed3', '1d917b29-dba8-43ff-b4bc-e2f29c0cd705'),
('97011331-ec90-44dc-ba51-dbc4c3e6c8eb', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('97c7d13d-dabe-4f61-b90e-e7c6c78e57b7', '304f3b45-5bab-43f2-b5ed-2884f2838959'),
('9871b416-2679-4584-913c-2457ef0b6f60', '90842311-aa0b-437e-845a-3c7fea052568'),
('98eba649-06a4-4028-98a1-f2215ac64417', '2f23bf56-5f25-43f7-be38-cf1d2b2bd534'),
('997ecae7-8fd8-47eb-86b1-06df9f5d4d77', '21719c4e-1804-497f-bdce-4c14041849ee'),
('9a521700-148e-4288-b559-3c61c337fe5e', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('9ad4dde5-e96c-48a4-9f2d-c2f47ef75c4d', '91920183-58a2-4e60-8115-142f4dca5d16'),
('9b41e043-eb47-4e8a-83a2-46ba77f17760', '0b8e8dde-ff0f-4e43-b490-85d9cda33825'),
('9ce9682b-3e18-4656-a21c-db62a5f1d0ce', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('9dd1fa43-b1a0-48a8-b6bf-58035d313cc5', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('a038f1fb-f834-4a86-ad9b-31f41975351c', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('a06bb0ff-1b73-4f30-a2bf-0d72381885d9', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('a092324e-aaf6-48ae-bfce-4a8402b02d45', 'd7d293d2-4cfe-4d61-8d0b-3935959a2515'),
('a1c75752-4ab1-49fc-b81c-d7910400dc92', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('a265b302-2cf6-490e-a97d-d9a8d050a241', '90842311-aa0b-437e-845a-3c7fea052568'),
('a29131da-da78-4e35-841c-7ddeb22938de', '304f3b45-5bab-43f2-b5ed-2884f2838959'),
('a31da9f6-9185-4eb2-a07a-9573bc6e102b', '304f3b45-5bab-43f2-b5ed-2884f2838959'),
('a384205e-6f66-4d49-80ed-d888a960cef2', '0b8e8dde-ff0f-4e43-b490-85d9cda33825'),
('a3903e95-313d-431b-bb41-421b00ddc194', '27e1910a-6438-479e-82fe-0f7df4339363'),
('a3d4380f-ff4b-4431-9797-b160a6dad522', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('a44d9838-952a-4d8b-8401-704a50c3c1f2', 'd215dda3-1c14-412e-a909-3ed6d3783f1d'),
('a46171b1-5892-422b-a2ed-1e7453bac259', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('a49a0e1e-cae7-4dfb-a34d-9b4d14aee267', '97cfeca7-091c-484d-a0a5-9bb354225442'),
('a4a61592-4b1b-44af-8553-9eb5fde6bff2', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('a4f1294b-8225-472b-bb42-7a47b7e734db', '5e181ab7-c89f-4d5a-9c4c-77ba89528f2b'),
('a4f61224-e0db-473c-9e94-c98fa36f9e6c', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('a51a6904-205b-4775-8e39-2314c4596588', '6a568743-2f5d-4721-93c0-826d4182609e'),
('a55aeee7-de3e-4e6d-8221-f4d1a0b588b6', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('a597e199-adcb-4393-94db-4740166fdfd5', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('a65b8b85-b37f-449f-9105-0ee6fdb31a93', '5d391c63-f745-43c9-a862-6720e687047b'),
('a66f6edc-ab93-4036-88ce-b89e633d5b0c', 'bc40c6b7-d156-47e6-b5ab-85a5fa274554'),
('a6b7acb3-bcd5-4ced-adf1-85709a188e12', 'ce389348-2d47-48cb-bbad-d06c629295a0'),
('a6f84fdf-55a3-47e8-b41c-d2c0dfee7cc6', '046ee2a2-c19d-4c54-802e-81fd81323c5d'),
('a73885a3-a78a-47af-84fc-65c3d9104715', 'ac22b22e-6568-4943-84b1-41a2545ec7ff'),
('a7a17c69-ce89-451a-97b2-770e6836ffb8', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('a7d91aa8-8215-4738-9ce0-2d9dd8dd6612', '163c5389-ee4c-4a33-b5b4-bd39497801f5'),
('a7d91aa8-8215-4738-9ce0-2d9dd8dd6612', '32d50195-0568-44b0-98a6-fc0d9c3c3bb8'),
('a866c499-4f26-4ea7-beda-f49c8650bd58', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('a91ea193-1f02-420b-829c-61a9e908cbbc', 'fa1da5df-0e7c-471c-86e2-2bbe4b3b6a2e'),
('a927f45d-6c8d-4a35-bb9b-e084d1ed98cf', '304c3a2d-aa88-448c-b2c3-3c3e98302cfc'),
('a98117cf-eab1-43dc-9297-339b779f5b1e', '8ffaf09e-bb2a-4b71-9d14-f800c32d7ec4'),
('a98117cf-eab1-43dc-9297-339b779f5b1e', '9750c7ae-c0d8-4cf8-a289-994a17a4a7a1'),
('a9d5c0ac-47f0-4efd-a138-920a8c599244', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('aa60d4eb-3d79-49f6-8461-e2f327b6c424', '2ac9dc7d-7934-44a4-90af-8c97c898bb19'),
('aa890fed-5ef3-4ccc-b59f-b4a151c6e2a5', '5ce9dcb5-77c8-460b-9cda-0b3656307581'),
('aab24c49-097f-4e75-b05f-988699e01c1d', '06ce9219-d6d9-43c2-b52a-1a8ff34efc36'),
('ab1253fc-742f-496c-8a32-6ea3d373cc6f', '787192c6-6633-4fbc-9c78-6ed49726161a'),
('ab4aa1dc-5727-4904-9168-5c6dd227d328', '29f8774c-6afb-4c19-959c-4eea69abb650'),
('ab4aa1dc-5727-4904-9168-5c6dd227d328', 'bba153df-6ac3-4abd-bd01-d7b2e29f2e10'),
('ab5dab52-88a2-438b-b79a-9f7fc321753c', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('ab8f7d91-fa09-468a-85a1-43b3baa51944', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('ac3e4e8c-83fa-4534-a448-353cf5c9fedd', '99b1ae8b-073a-4e4b-8c55-5d9b0e7670fc'),
('ac47bb25-da1f-4b25-a798-c53df5f667e4', 'a7ff55f5-5a4a-44c0-8a60-626bbb8e320f'),
('ac5d30e9-2127-480b-8d50-a30597269d54', '97cfeca7-091c-484d-a0a5-9bb354225442'),
('accade4c-9a49-4b72-95ad-8af19adc90c3', '304c3a2d-aa88-448c-b2c3-3c3e98302cfc'),
('ad11feba-b4d1-4562-8df7-1341e0b51951', '5d391c63-f745-43c9-a862-6720e687047b'),
('ad488838-b70f-4242-9a75-9692039916c1', '34bab1d3-4935-4e55-9f23-1bb7d6b7f939'),
('ad488838-b70f-4242-9a75-9692039916c1', '6c47093b-6154-439a-9a10-687f93504c56'),
('ae207346-c12b-4a4c-b874-335e0e695143', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('ae52cfc2-ac65-4af1-a7d4-e6db429ab69f', 'de9bffb7-408a-43bf-902b-ca6833183dda'),
('ae624ba9-5603-4b95-a082-455491c3961b', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('ae7b519c-9ec5-4283-9ea6-e9ed15bab489', '2720d783-1917-411b-bcc8-b064adbdecc7'),
('aecab89b-e1d8-4e8a-acbc-c97018f7d7f3', '666fe799-2e9e-4dca-8cf0-b912bbce8954'),
('aecab89b-e1d8-4e8a-acbc-c97018f7d7f3', 'c921c5eb-acf6-4fbd-b1e7-5ab9dfa29dc5'),
('af2871ca-f365-4f1d-b80f-a09081839ad8', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('af2aa157-0aae-4f31-905f-0bf3d5577d7d', '84522644-3183-433b-bde7-e7697d973e3d'),
('af2aa157-0aae-4f31-905f-0bf3d5577d7d', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('af9fca32-8a6c-42c6-8e11-495819907304', 'd4444256-7576-4744-8c70-f0cae835550e'),
('b03b8679-f11b-47ad-933d-04c7b894246f', 'e712d0d9-1871-42ad-a7ea-de4753ce3250'),
('b06b674d-e309-421d-89b1-8f40e7d4fdc8', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('b0e2c951-2fad-47e6-8710-17cb892524a9', 'fac1b7a3-f7a0-4970-aa20-6fe5583f5281'),
('b11d04b7-6b45-4853-90ab-ea0810530ecc', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('b1680bd0-96a4-4aa6-887a-d6c52bbcbf39', '90842311-aa0b-437e-845a-3c7fea052568'),
('b17b6729-24f7-487f-968f-3446d69486a1', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('b18be586-dce0-4263-a791-e10422ec5453', '5a96472a-c700-403a-946a-892f62af1cde'),
('b25289ee-e620-4530-9f2a-4960f2063618', 'c6997e3b-1f66-4e53-b691-86cda4c6f8b7'),
('b26c8519-dc7c-4787-b0ce-089110402961', '3e067eb0-d1d0-4d08-bb4a-97d366d621e0'),
('b27ba3d1-9903-4635-9b22-b7039df8c43b', '3feaf31f-227d-4c6d-8c3c-d4a0556c8602'),
('b3308806-5171-433c-bd13-2d94a4f6fff8', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('b33711fe-6134-4f9e-8271-6704bfa0ba14', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('b35df3d9-124f-46f3-9981-29e4b9201eff', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('b37d7542-bdd0-463b-ae6f-a5cfd5adf749', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('b3d823d3-a753-4190-ae59-3bd7f8d6fc03', '90842311-aa0b-437e-845a-3c7fea052568'),
('b48880be-859a-453d-ba2d-afac670fabcb', '2128f27d-3561-474c-9c00-a38881ce90d1'),
('b4efff5d-b3d8-49d2-acdd-0163e84a7c6f', '787192c6-6633-4fbc-9c78-6ed49726161a'),
('b5ec39fe-dd4f-49ce-bd43-989aba803377', 'fa1da5df-0e7c-471c-86e2-2bbe4b3b6a2e'),
('b6473612-36c2-472d-bd46-8fb142caa8d0', '8fc8d658-8e6c-4a74-8617-958cf4d9a3f5'),
('b69d6d6f-1bf7-47e0-8526-e8a849de8cf0', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('b7b1ebc3-9cd8-4534-8a53-10d51f867c4d', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('b7f2b296-c124-4466-a438-a3d98e3e4792', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('b86c3b22-6bb3-4f45-80b3-68aa8cd45825', '5e181ab7-c89f-4d5a-9c4c-77ba89528f2b'),
('b87b92ae-48c7-4ca7-8475-0399972d7ab9', '84522644-3183-433b-bde7-e7697d973e3d'),
('b968e7e4-7cc3-408a-b32a-aae6f9e06aa6', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('b9b899ba-a5d4-4fe7-8775-639888bc3f40', '5d391c63-f745-43c9-a862-6720e687047b'),
('ba800cd0-1b76-486d-a10c-1314d29ca735', 'eb177e76-6e48-47c0-8597-b7964306bc1c'),
('ba9048eb-be66-4c87-8e44-488354124119', '817050cc-6854-4d13-a835-d7eb8e99c7da'),
('ba90ac14-e499-4e84-b385-fa81ce4b67d4', '05e46b88-15f0-4b56-88aa-8549e24438ef'),
('bb10049b-83ce-4080-9f20-3b53eb4385e8', '5d391c63-f745-43c9-a862-6720e687047b'),
('bbf15ba3-aa81-46b5-86ad-391d7c45549c', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('bc2f247a-cb31-465b-8ec8-f8ae32256272', '046ee2a2-c19d-4c54-802e-81fd81323c5d'),
('bc332b36-67eb-44fc-9b84-682b3c613dbc', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('bd5dff47-62fd-4f91-90ef-ea04f7d63c2d', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('bdc0a42b-68de-451c-bfde-8d1805b423e1', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('bde6f409-a894-469d-b3b2-95ab2586ba91', '06ce9219-d6d9-43c2-b52a-1a8ff34efc36'),
('be1d2183-2b50-41aa-8102-01628ee32023', '2b376e22-ab7d-4ea7-8e60-d7aadcd4b1a1'),
('be1d2183-2b50-41aa-8102-01628ee32023', '401051e5-c7d8-467b-97f3-b62907b41b7f'),
('bf3a74d1-678c-4f64-9e0f-1f6de40506cd', '8e309c9b-be6a-4826-8e6e-92222f1341aa'),
('bf48aebc-d9f4-41e5-8a44-7cc3ed52d78f', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('bf5eb118-df02-4b7b-942e-7774f2b62741', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('bfa1f210-818d-4faf-a917-f81e731c619d', 'e8d0d710-3dd8-4b79-b6eb-db61b5fcbd21'),
('bfe38e43-bd62-41bb-a7a7-1f246f46c62d', 'd60209c9-9600-4b05-b20a-300756c810a4'),
('c0360ceb-20ef-4985-bb51-d307f4102548', 'a67da08c-d981-4459-8eb8-f6bd5bae89a4'),
('c0539992-5ab5-4292-a44f-c9a5c8371cd9', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('c05d97e0-7134-4e1d-8dce-2ed5d36e9075', '2b376e22-ab7d-4ea7-8e60-d7aadcd4b1a1'),
('c05d97e0-7134-4e1d-8dce-2ed5d36e9075', '401051e5-c7d8-467b-97f3-b62907b41b7f'),
('c0990bca-bdb9-4522-a698-f5493b5d287b', '5a96472a-c700-403a-946a-892f62af1cde'),
('c1253146-f9c7-4af7-bd27-ec6435e40766', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('c1853d8f-a506-461a-93ca-ba8bb9542198', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('c19da560-cc03-4bae-ab85-fe45ba692a9f', '310623e7-92e2-4745-a261-4d00dfc64015'),
('c223d060-eed0-49c4-9553-4936ca0cddb4', '8196876b-eb72-4005-b402-44a06747243c'),
('c223d060-eed0-49c4-9553-4936ca0cddb4', 'ce545cf5-5ca9-4498-be22-4e7d77273084'),
('c2a9ceba-e7bb-49aa-b9e3-b70c0eaddc43', 'c85e8672-9709-41ec-871d-b196973dd91d'),
('c37216cb-d6b0-4249-b51e-7afbb304111f', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('c3b1c560-2da6-4fb3-bff2-c81d365b8af2', '9d24ca06-f797-4e64-a4a3-d22105732d3c'),
('c3b4a86a-3634-4eab-a7bc-8da3d37034f2', '53dbb6dc-2c76-4b52-b114-20b766b7dbd9'),
('c3b4a86a-3634-4eab-a7bc-8da3d37034f2', 'bbe28cc1-4817-499c-8cd2-f03c1f8eceba'),
('c3bc7687-4cb2-4eed-87f3-eae830e851cf', '5a96472a-c700-403a-946a-892f62af1cde'),
('c3fb7fb1-e20d-404b-ad34-41a7ff3fac03', 'c85e8672-9709-41ec-871d-b196973dd91d'),
('c4051b58-876f-49ac-9bbd-ad92e01f5788', '6a568743-2f5d-4721-93c0-826d4182609e'),
('c4c0bc62-804c-4d18-b922-10eab19b2312', '315c38a4-541e-4c13-8317-bd72fa8ff672'),
('c634284b-0514-47a0-9b63-1fd51843c3da', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('c7de20b0-a542-4e25-ad60-eb6467a589c4', '666fe799-2e9e-4dca-8cf0-b912bbce8954'),
('c7eda025-6a11-4071-a76d-a4c119c8b5cb', '84522644-3183-433b-bde7-e7697d973e3d'),
('c7eda025-6a11-4071-a76d-a4c119c8b5cb', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('c8ed510d-4448-48a2-9341-c8ffbed7be11', 'd215dda3-1c14-412e-a909-3ed6d3783f1d'),
('c9caf201-8a3f-4d2c-8972-3cd021b32800', '4e194ca7-b2f5-4c48-ade6-9ee0861fecfb'),
('ca3c8f13-c783-4836-9c1a-2ed0d0497f8c', '05e46b88-15f0-4b56-88aa-8549e24438ef'),
('ca84c2e8-3ed0-4993-8cd4-96d49caa02da', '6a568743-2f5d-4721-93c0-826d4182609e'),
('cb04b59f-8f86-4b81-b3aa-6bc454cee3b8', '3e067eb0-d1d0-4d08-bb4a-97d366d621e0'),
('cb41cb57-c64b-4959-8166-81b4f168cb50', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('cb648957-ca7a-429e-868d-0658ef66302a', 'a35bb21c-d8a1-4d5a-81d5-59cc2242b5d5'),
('cc2d724e-23f5-41b1-a999-7af5f8788ced', '5b739865-78d4-401c-b444-f478b4abf98c'),
('ccb44ef0-7a34-4607-99e8-c495cffb3398', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('ccb76bdb-249d-46c5-a054-ae005506fc30', '2b376e22-ab7d-4ea7-8e60-d7aadcd4b1a1'),
('ccb76bdb-249d-46c5-a054-ae005506fc30', '401051e5-c7d8-467b-97f3-b62907b41b7f'),
('cd699c90-6ef3-4773-8762-0db3fc4fad95', '01bf6370-6174-4a07-9c6f-bd7c67c86ffd'),
('cdcf92d7-dcc3-42fd-aaf6-eb584860c14b', '5ce9dcb5-77c8-460b-9cda-0b3656307581'),
('ce047dae-1a55-4de3-8b75-ae0d6c4970bb', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('ceba68da-7e96-45af-adb6-a206817357f2', '39e70da1-a322-477d-9229-ec3055a71f04'),
('ced225a4-40a8-4e32-a59b-ef957f57e3ec', '5e181ab7-c89f-4d5a-9c4c-77ba89528f2b'),
('cef59cab-bd27-4c12-aa2d-1831e99653ba', '304c3a2d-aa88-448c-b2c3-3c3e98302cfc'),
('cfb16575-6539-4216-9259-7c828bb68bbd', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('cfbe1cf3-20aa-40e0-b992-9421015d7699', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('d15e6ff0-7efd-4091-93a4-96e01c2d91f2', 'bc40c6b7-d156-47e6-b5ab-85a5fa274554'),
('d29cb654-3839-44ca-bb90-49c3edb9f53f', '310623e7-92e2-4745-a261-4d00dfc64015'),
('d2e76df9-df2b-4ce3-9276-9116041c249c', '91920183-58a2-4e60-8115-142f4dca5d16'),
('d3381b80-61df-4036-84a0-3d22939458b3', '5d391c63-f745-43c9-a862-6720e687047b'),
('d358e8f8-f707-42dc-abac-020c91de66c7', '666fe799-2e9e-4dca-8cf0-b912bbce8954'),
('d358e8f8-f707-42dc-abac-020c91de66c7', 'c921c5eb-acf6-4fbd-b1e7-5ab9dfa29dc5'),
('d3b87c9f-0681-44e7-9c23-95aba8f029a7', '91920183-58a2-4e60-8115-142f4dca5d16'),
('d3c3f4fe-e9e5-4d6b-8ebb-3038951c392b', '01bf6370-6174-4a07-9c6f-bd7c67c86ffd'),
('d4209285-a454-4bbc-b237-ff8c0116da30', 'ac22b22e-6568-4943-84b1-41a2545ec7ff'),
('d42d5b81-a1fc-4bb6-9c26-74deca28c014', '5d391c63-f745-43c9-a862-6720e687047b'),
('d4573f36-e1aa-4821-b001-3c14eb67b092', '4e194ca7-b2f5-4c48-ade6-9ee0861fecfb'),
('d463d093-9c97-4ce5-95b2-1abf88720698', '2b376e22-ab7d-4ea7-8e60-d7aadcd4b1a1'),
('d463d093-9c97-4ce5-95b2-1abf88720698', '401051e5-c7d8-467b-97f3-b62907b41b7f'),
('d52656af-c14a-453e-a367-ccd32bc50ce1', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('d60e4022-c446-4ec8-8e54-1118b8329bc3', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('d681c307-fca5-4038-a981-4cdef4f307b8', 'd215dda3-1c14-412e-a909-3ed6d3783f1d'),
('d77e34a5-41cb-40e4-b31f-b98ba6bcd216', 'b0112ba3-f085-4bef-a27d-76d189bc729f'),
('d7b633e0-5fe7-472d-b5b4-afa0d1008b5f', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('d8141d69-d159-4c4e-9920-cf04c94e658f', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('d83d6cde-33d7-4a2f-b679-55447c83072a', '18165119-a38a-4832-b92c-41c49e5343e6'),
('d8de48cd-3a17-4766-8ed5-31ee3a75746d', '304c3a2d-aa88-448c-b2c3-3c3e98302cfc'),
('d8f5e647-4c32-4ba4-a584-5e2ae02223da', '2f23bf56-5f25-43f7-be38-cf1d2b2bd534'),
('d983fc0f-5447-4125-9ca3-49992c12b82e', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('da28aad9-dd53-40ce-b68a-b21728585ee0', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('da44b742-0134-4898-a5f2-2e645f53bbf7', '6a568743-2f5d-4721-93c0-826d4182609e'),
('da6c3494-5507-4b1a-b341-6d0aebd5a8c2', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('da7870d7-5fc0-460b-b9e3-cd39d34ef80e', '91920183-58a2-4e60-8115-142f4dca5d16'),
('da7f40c4-4861-40d6-a5c8-870ef2168a19', '84522644-3183-433b-bde7-e7697d973e3d'),
('da7f40c4-4861-40d6-a5c8-870ef2168a19', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('daa40a82-370f-4d36-a4ca-51284098e3c9', '84522644-3183-433b-bde7-e7697d973e3d'),
('daa40a82-370f-4d36-a4ca-51284098e3c9', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('db8f8fca-1d83-490c-a16a-a9c6c47907ae', '97cfeca7-091c-484d-a0a5-9bb354225442'),
('dc281658-8305-49b0-acc4-849af38cfea6', '2128f27d-3561-474c-9c00-a38881ce90d1'),
('dc92fa71-24ab-4e24-8e9c-8f28f034ab23', '046ee2a2-c19d-4c54-802e-81fd81323c5d'),
('dd9ac13a-35eb-4c9e-ad4c-6624e8afaa10', '304c3a2d-aa88-448c-b2c3-3c3e98302cfc'),
('ddc9fed3-0a36-41bf-a578-cea8833bbbef', '909b40ce-0586-433f-bfc3-14142b14c8c8'),
('dde7c752-5088-46b8-89e9-c7474b0cf560', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('ddf87ff1-b755-4c90-8984-256f2989d565', '83da41c7-21ee-4e05-8bfc-a3ec2000f79a'),
('de117aef-cb1c-4094-b382-808edc648345', 'd60209c9-9600-4b05-b20a-300756c810a4'),
('de2d25c3-dcf5-4bca-ab30-ed59e3edc66c', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('de874fce-5458-42bf-9a3f-cef8525ebedf', '046ee2a2-c19d-4c54-802e-81fd81323c5d'),
('df55a665-c0c7-4791-ae07-4727353e5127', '304c3a2d-aa88-448c-b2c3-3c3e98302cfc'),
('df941b7a-ba94-4d79-914f-a02ebef73615', '209c35ce-7a7d-42d2-9264-b4514120828f'),
('df99edb4-27c9-40cf-890f-7acb7219c804', 'ac22b22e-6568-4943-84b1-41a2545ec7ff'),
('e04fce8f-7df9-40b0-89d8-6482fc6e3dde', '5d391c63-f745-43c9-a862-6720e687047b'),
('e07caa7d-6af5-45f5-9da5-650b2e78d544', '401051e5-c7d8-467b-97f3-b62907b41b7f'),
('e0f299ae-1497-41f8-a024-46f9ae982e69', 'b0112ba3-f085-4bef-a27d-76d189bc729f'),
('e1386887-5858-4498-85e1-61f15a09850e', '21719c4e-1804-497f-bdce-4c14041849ee'),
('e27560fb-92e7-4638-ba4a-7820533e5796', 'e1a95338-7f75-47e1-a8f8-e28ef18a9e71'),
('e2787cb2-b8cf-4ee8-a0e6-e46ce69dc611', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('e2b91bee-ea35-4dcc-8035-6debe791dab6', '6a568743-2f5d-4721-93c0-826d4182609e'),
('e343a6f8-7763-4330-8644-2c5f45a7cc40', '2128f27d-3561-474c-9c00-a38881ce90d1'),
('e43aa5d1-b89a-4c61-b68b-036334d59d48', '189040c3-11b6-4ebd-9321-c88fd671c328'),
('e47d0288-21b6-4d57-ab69-48c1dfce5f19', 'ae5e0ee2-e13d-43bd-b94b-eed509332a93'),
('e4bf5f9e-3650-4636-af8c-2d1739f4dd36', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('e4c30cdd-b5f2-4d5b-a24d-e8e55d76ec89', '2128f27d-3561-474c-9c00-a38881ce90d1'),
('e4c9a93e-2fe6-4cae-b338-d4d7bb69ddc7', '18165119-a38a-4832-b92c-41c49e5343e6'),
('e531d078-283b-41c4-a1df-f260a161e6c5', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('e56f0dda-0087-4a84-bb38-514ee20590f8', '0065ffbe-db6f-4000-9cc0-ab8592e4dcc5'),
('e570c806-093d-4cd9-bd0a-fcf1cf77d303', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('e57e2f6e-8959-421c-80ea-777419f57757', '310623e7-92e2-4745-a261-4d00dfc64015'),
('e5eddf8f-29c2-4927-94cd-9edc1ccfbfd6', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('e68428f8-d89f-4bb4-99f0-fb2b86a62bec', '1d917b29-dba8-43ff-b4bc-e2f29c0cd705'),
('e6cf63e9-c966-4d00-81e1-4de66c4b5a4a', 'ac22b22e-6568-4943-84b1-41a2545ec7ff'),
('e6e76565-0a84-42f5-acff-ee9a8af8af5b', '6a568743-2f5d-4721-93c0-826d4182609e'),
('e7657e0f-c35e-4065-8c89-c1782cfe2095', '16a5d5f1-19b6-47c1-af59-9d81ae8ee91d'),
('e7657e0f-c35e-4065-8c89-c1782cfe2095', 'd5c86b80-1b4e-4d90-ab07-91eedbb534b9'),
('e7a66923-2b45-4a12-a6fd-7dd15322eef1', '84522644-3183-433b-bde7-e7697d973e3d'),
('e7a66923-2b45-4a12-a6fd-7dd15322eef1', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('e7c5da97-ce83-4c50-9f7d-c57189a9cfa5', 'd8e02117-18b7-4aea-9ef5-3465b9b9e660'),
('e7f8832d-3193-4d04-9272-ab1573092045', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('e880a940-438e-43ee-ba49-342a24bf48b9', '90842311-aa0b-437e-845a-3c7fea052568'),
('e8a54d2a-80eb-4aab-b5fd-6fc98808c06a', '920aab65-65bd-45f7-8757-cf5d04961654'),
('e93defea-b1fe-41ad-9af0-b4ba87ea23d9', '920aab65-65bd-45f7-8757-cf5d04961654'),
('e964d0d8-5188-4720-a319-9cb83e185b74', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('e98414f4-097a-4db8-a962-983412cd7e95', '18165119-a38a-4832-b92c-41c49e5343e6'),
('e9e31c00-f424-4918-bfd7-d633e7208bcc', '84522644-3183-433b-bde7-e7697d973e3d'),
('e9e31c00-f424-4918-bfd7-d633e7208bcc', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('ea26cdcd-abae-46ab-b3d3-8421934c7360', '05e46b88-15f0-4b56-88aa-8549e24438ef'),
('ea92bb38-edb2-4ac8-8518-b47532c417cc', '21719c4e-1804-497f-bdce-4c14041849ee'),
('eb3362ee-5c9a-4718-8a5a-132f0fc598ff', '84522644-3183-433b-bde7-e7697d973e3d'),
('eb3362ee-5c9a-4718-8a5a-132f0fc598ff', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('ebde0c51-ef1b-46b2-9cb1-6f75967fa488', '81d1c9ca-069f-4b21-a6a2-7a293e24923a'),
('ebf5e35d-a42b-4500-94d4-20c94e9e6dbe', '8196876b-eb72-4005-b402-44a06747243c'),
('ebf5e35d-a42b-4500-94d4-20c94e9e6dbe', 'ce545cf5-5ca9-4498-be22-4e7d77273084'),
('ec264abc-ad1e-48b8-9442-72be6b5b523f', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('ec2cd4f2-1d80-47fe-a91a-2b3dccf950ef', '27e1910a-6438-479e-82fe-0f7df4339363'),
('ed01dc3b-d2e6-4363-9fa8-395778043e47', '6c3bedc3-fc78-403f-b0ec-45accf5b3786'),
('ee5b1161-02cc-4dd4-8b31-3cbb56b5408f', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('ee9a8e93-1eda-4cf2-94e5-ee8de2954fbf', '6389b2ff-e916-42f3-9445-ba2069fc58c0'),
('eee2db0a-61bb-4286-a42f-20012e6d7951', 'dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b'),
('ef3eb1a7-04ed-4126-8d4d-3db182042c01', '5e181ab7-c89f-4d5a-9c4c-77ba89528f2b'),
('ef8f2acc-46a1-48fc-9aa3-537e04e3c80d', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('efc679a3-e9b1-42a9-b971-ed1f14ae0c77', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('effd0942-0e19-4c99-9e17-18e877883203', '137dca61-f0fa-4b3b-8b60-b1b385fbc3bc'),
('f0c6bab2-19f2-4bc0-b32b-d2b09a69674a', '304c3a2d-aa88-448c-b2c3-3c3e98302cfc'),
('f1374b93-4fd9-46d1-992c-6d545c73879c', '12476de8-3fe4-4c33-90b5-8488462386c3'),
('f15a4882-b919-42a0-9844-c0deb508677f', '4e194ca7-b2f5-4c48-ade6-9ee0861fecfb'),
('f15bfa9c-09b5-4b9d-88b0-5b3ac8b31828', '90842311-aa0b-437e-845a-3c7fea052568'),
('f1c50bc1-5885-4317-a639-109714f7e708', '21719c4e-1804-497f-bdce-4c14041849ee'),
('f2166d0e-6906-4271-9408-c16dce2ac54f', 'ec53c19a-e0ac-4629-8082-9215ea86577b'),
('f2188069-9376-46d6-af5e-02f137192f5b', 'fa1da5df-0e7c-471c-86e2-2bbe4b3b6a2e'),
('f22f2b14-c88a-403e-b66f-8255cf2aade2', '6a568743-2f5d-4721-93c0-826d4182609e'),
('f2429455-ebe0-424e-b3bc-96eb0c027735', 'a52a9e5c-ba25-4422-936f-f8877b47afbe'),
('f2429455-ebe0-424e-b3bc-96eb0c027735', 'd5c86b80-1b4e-4d90-ab07-91eedbb534b9'),
('f2d962f0-e38b-4244-86ab-150a40d74b4f', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('f49e1f2f-68c0-49ad-813f-2c85282a20dd', 'c85e8672-9709-41ec-871d-b196973dd91d'),
('f4d4592e-35c8-4c82-a89d-6b418f569218', '0a0d2ccc-025c-4b2c-876e-a9c86a7ed628'),
('f4eb3b42-930d-4611-a630-b32e65b650c6', '90842311-aa0b-437e-845a-3c7fea052568'),
('f529b91e-9974-406b-b9d1-85ac43749b43', '046ee2a2-c19d-4c54-802e-81fd81323c5d'),
('f5e25f79-0491-4297-8c70-b17ef9312867', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('f5faef2e-b5c2-4706-9d47-2dea519cd83a', 'ae5e0ee2-e13d-43bd-b94b-eed509332a93'),
('f6c620cb-a2f5-40bf-acdf-69f8bb0950da', '30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee'),
('f735565d-7192-41d3-be9e-42c142948f7c', '01bf6370-6174-4a07-9c6f-bd7c67c86ffd'),
('f7412e9c-d2ae-4325-ac5a-445706c70a50', 'c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c'),
('f7ccbbfb-2208-4e2d-b34b-55f3dffc5b0e', 'a8d79258-ef67-4e35-a979-771edcaa1337'),
('f835d785-672f-4c6f-858f-72cdc11351af', '310623e7-92e2-4745-a261-4d00dfc64015'),
('f8bc3b93-e74a-47b0-9a04-e222365885e2', 'e3fcb608-8b93-48e4-85a5-c30226c8dab7'),
('f8ec6038-af79-44c3-b91e-4e9b060b41f7', '920aab65-65bd-45f7-8757-cf5d04961654');
INSERT INTO `attempt_question_answers` (`attempt_question_id`, `option_id`) VALUES
('f924f7bb-2860-4771-99d3-818da336003a', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('f9eef4ef-21df-4256-963c-3c7a7d8b5b96', '12d591a7-69e2-41f0-9e4b-b4d17a6e1c79'),
('fa19d1f4-108c-402f-a949-444be415e595', 'd215dda3-1c14-412e-a909-3ed6d3783f1d'),
('fa58f9db-abb1-4f8a-ace9-b967b9026852', '787192c6-6633-4fbc-9c78-6ed49726161a'),
('fb1c0439-03e8-4ed0-8fe5-ef99d0f35229', '8ffaf09e-bb2a-4b71-9d14-f800c32d7ec4'),
('fb1c0439-03e8-4ed0-8fe5-ef99d0f35229', '9750c7ae-c0d8-4cf8-a289-994a17a4a7a1'),
('fbacc190-fe74-49cf-85c4-8776e11f1060', '558aaa22-c7ca-4884-bb5b-adfbdda5c51f'),
('fbe4ba8c-fd61-4740-9407-b8234ff91e25', '90842311-aa0b-437e-845a-3c7fea052568'),
('fc1ec969-e68a-4f1a-8fab-4731202bda3f', '84522644-3183-433b-bde7-e7697d973e3d'),
('fc1ec969-e68a-4f1a-8fab-4731202bda3f', 'f4fbe73b-23fa-4e67-8452-aa3736f77417'),
('fc631979-cbd9-4958-a0b9-97382a89a35a', '046ee2a2-c19d-4c54-802e-81fd81323c5d'),
('fcaec978-d09a-42c7-b1c8-db7ddfe7fc40', 'a86dfbd5-6878-4a3b-9237-a055b20d835c'),
('fcbaf5bf-5aee-4cd1-85ba-959b6aefc255', '99b1ae8b-073a-4e4b-8c55-5d9b0e7670fc'),
('fd5630b5-b289-4e72-bd7a-5c6df0f16cf4', '01278bbb-e020-40c7-8945-3bf1aa5a4224'),
('fd5c210b-9700-4d6a-a437-9c6c6c8b28fc', '666fe799-2e9e-4dca-8cf0-b912bbce8954'),
('fd5c210b-9700-4d6a-a437-9c6c6c8b28fc', 'c921c5eb-acf6-4fbd-b1e7-5ab9dfa29dc5'),
('fd601f41-ee93-4430-b11d-e2af2c12fbfc', '97cfeca7-091c-484d-a0a5-9bb354225442'),
('fdb28436-234e-486f-99eb-51e8eac87981', 'd13d6271-4582-40d0-8061-3d35da6bf656'),
('fdcab342-2e76-4cfd-a517-e51374fe7c97', 'bc40c6b7-d156-47e6-b5ab-85a5fa274554'),
('fe48b909-d114-470a-8378-047ebf73631a', '7713f712-2018-4b61-a69f-d1773d363085'),
('ffcca3a5-68d5-4b1a-b779-a5e64fd4b39c', 'ce389348-2d47-48cb-bbad-d06c629295a0');

-- --------------------------------------------------------

--
-- Estrutura para tabela `attempt_telemetry_events`
--

CREATE TABLE `attempt_telemetry_events` (
  `id` varchar(255) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `created_by` varchar(100) DEFAULT NULL,
  `event_type` varchar(100) NOT NULL,
  `message` varchar(500) DEFAULT NULL,
  `payload` text DEFAULT NULL,
  `severity` enum('ALERT','CRITICAL','INFO','NOTICE','TRACE','WARNING') NOT NULL,
  `event_stage` varchar(100) DEFAULT NULL,
  `suspicious` bit(1) NOT NULL,
  `attempt_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `attempt_telemetry_events`
--

INSERT INTO `attempt_telemetry_events` (`id`, `created_at`, `created_by`, `event_type`, `message`, `payload`, `severity`, `event_stage`, `suspicious`, `attempt_id`) VALUES
('0031476e-ab0e-4373-a0d8-44db79155bd8', '2026-01-29 14:20:03.627567', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('004bfcf8-0166-4617-a57a-53f8145d85f4', '2026-01-29 13:07:36.326265', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('00a050ef-821b-45ec-8d40-921f0b14d4a8', '2026-01-29 12:50:21.305425', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":1,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('0130505f-d293-4a25-8598-a10d46004e83', '2025-12-01 09:18:42.353183', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":1,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('016296e6-8f79-46ed-bcc3-ac051929a18b', '2025-12-01 09:58:38.255518', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'focus.blur', 'Exam window lost focus to another app or tab', '{\"focusLostCount\":1,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('01bff1b4-498d-495a-a70c-ef0ddca1fc03', '2026-01-29 12:54:37.313595', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":10,\"rtt\":250,\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('02085b26-9059-4994-81f5-496a87b3a8c9', '2025-12-01 09:21:46.242408', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('02ab3e6f-09be-466e-8511-48e6ecb3c8ef', '2025-12-01 09:29:45.907006', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('02cdd947-2658-408e-bd00-ef757e332ab0', '2026-01-29 14:03:54.819057', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('02f8afd4-abe1-427b-b560-711702eae88b', '2026-01-29 13:24:56.253138', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":10,\"rtt\":250,\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('030b6c04-6b75-4fc5-b194-de71f85b8397', '2025-12-01 09:18:06.234097', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":0,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('031b4898-61a9-4504-a5a2-7a9ab3033386', '2026-01-29 12:57:26.824724', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.restored', 'Exam window focus restored', '{\"focusLostCount\":4,\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('032d0380-d56b-431e-9e63-7e9fe87b2e3f', '2026-01-29 12:54:38.394765', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'exam.focus_warning.displayed', 'Candidate warned about exam window losing focus', '{\"reason\":\"focus\",\"focusLostCount\":3,\"triggeredBy\":\"blur\",\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'WARNING', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('032d120a-4af2-4c32-8731-1908e010e005', '2026-01-29 13:14:26.274144', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('03325ad1-a1be-47e7-bbdc-12e43ea42c12', '2026-01-29 14:02:03.605954', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('03614575-79ec-430d-a0a3-4b3fc661f3b8', '2025-12-01 10:07:19.595522', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('03a43dc8-7a38-43f4-98ce-a8201b7b7e05', '2025-12-01 10:09:01.331667', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":37,\"selectedOptionCount\":0,\"answerProgressRatio\":90}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('04063331-ea85-465f-a74f-c95d927ae7e3', '2026-02-03 09:02:19.355979', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":1,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('0423ad7c-8f04-4b64-ba91-c9eebe67af7d', '2025-12-01 10:06:46.327319', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.5,\"rtt\":300,\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'NOTICE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('044b85f6-6e0a-43ca-8c77-78f9d67652aa', '2025-12-01 10:06:06.223113', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('0451158c-805a-4f75-8100-0cbba2ffb5d8', '2025-12-01 09:25:21.485079', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('053e0b31-b1bd-4ef1-924d-473f41eee0fc', '2025-12-01 09:56:07.850657', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'exam.focus_warning.displayed', 'Candidate warned about exam window losing focus', '{\"reason\":\"focus\",\"focusLostCount\":1,\"triggeredBy\":\"blur\",\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":87.5}', 'WARNING', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('05fb43be-bc8e-45a5-8d96-c698e901890d', '2025-12-01 09:41:12.395620', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('06031175-7ed1-441f-960a-b8512ee8dcfc', '2025-12-01 09:17:16.232668', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('060380ce-72e3-4cf0-bd2d-421d95c0158c', '2025-12-01 09:57:27.111314', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":37,\"selectedOptionCount\":0,\"answerProgressRatio\":90}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('061d0f2e-6eda-4df0-bf3b-d3b09b6407a0', '2025-12-01 10:11:52.166907', NULL, 'attempt.graded.passed', 'Attempt graded with 87.5% (required 60.0%)', NULL, 'INFO', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('06684812-48a3-4333-a763-9b4a77b26f7b', '2026-01-29 14:08:24.844811', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('06ee532d-7c66-42a4-ba87-f3b736fbb871', '2026-01-29 13:04:41.253828', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":9,\"selectedOptionCount\":1,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('070c935e-9712-4fb0-85a5-0f7d9a65b63e', '2025-12-01 09:58:38.938678', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'focus.restored', 'Exam window focus restored', '{\"focusLostCount\":1,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('0748928e-6a3c-4e6e-ae71-ec71cfc53db9', '2025-12-01 09:39:48.506361', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('076cfb5c-3ebb-4f72-8de3-f9a0dc8d0b25', '2025-12-01 09:48:51.240374', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('07ac7f92-ed25-458a-b33d-7769d8b7a72f', '2025-12-01 09:17:45.883809', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('07c4d888-7c72-4a77-b145-9c05881adda1', '2025-12-01 09:46:27.400706', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('08b15164-ce44-4fba-8688-36de37a6bfe2', '2025-12-01 09:16:51.678514', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":10,\"rtt\":0,\"questionDisplayOrder\":6,\"selectedOptionCount\":1,\"answerProgressRatio\":15}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('09271bf9-8c5f-4f98-bd12-723b6a45c805', '2025-12-01 10:02:00.893899', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('0941d477-b603-47dc-8c5a-351a58964b73', '2025-12-01 09:26:06.478563', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('09dd5bb8-e356-4595-9a99-0f5008328e78', '2026-02-03 08:54:04.433068', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('0a667d13-a2ef-4e3d-a16e-1f1c9bbb879a', '2025-12-01 10:06:46.327182', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('0a6e8777-f00b-44c5-ac82-232cb2c4fc90', '2026-01-29 13:59:04.829201', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('0b1c4367-ce44-4832-bf70-ce3c4883e04b', '2025-12-01 09:47:16.296957', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('0b25906f-0cfe-483a-ac59-af98ccdaf4be', '2026-01-29 13:18:23.432981', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('0bc36c0d-8f8e-4cdd-b614-a466f63ea1e8', '2025-12-01 09:40:33.504451', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('0c534963-501c-4a0a-9f9c-84ba14982a94', '2025-12-01 09:36:01.270767', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('0c6d875e-967d-4cf3-983e-53bf7d2445e6', '2025-12-01 09:50:16.295109', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('0d41264c-fbf9-43ed-a2c4-c82cf11eed6d', '2026-02-03 09:08:19.419309', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('0d840c64-2602-4f1b-b9d1-8e1043108e6f', '2026-01-29 13:44:30.010897', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('0db3cf8e-e73a-4864-9419-465a16933560', '2025-12-01 09:17:06.447428', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('0e29c5d2-2190-4116-ab6b-47b3df413ac7', '2026-01-29 13:12:06.318463', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('0e5b76d2-657c-4138-83a8-eb010453baab', '2026-01-29 12:57:26.933436', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.lost.threshold', 'Window lost focus 5 times', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'ALERT', NULL, b'1', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('0eacf6b2-3d38-4c74-aa79-29cbb5aa4418', '2025-12-01 09:15:51.230205', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('0edaa459-6a4d-407e-8977-4f8e5ce3cb3b', '2025-12-01 09:33:42.383318', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('0f0db3d3-94d4-4215-a1af-056d3c799f2a', '2026-01-29 13:35:34.062124', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":250,\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('0f155159-45aa-4ece-807b-36606da19e42', '2026-01-29 13:56:32.058633', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('0f30b4d8-3d57-4b9e-87e3-e56738839ae1', '2025-12-01 09:35:18.491730', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('0f65fd0d-65f3-4bd8-b3c2-79568548ca3f', '2026-01-29 12:42:09.202180', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":6,\"selectedOptionCount\":0,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('0f77ff52-8a7d-48bf-93ec-a627562b6ffa', '2025-12-01 09:20:19.271903', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('0f7ac9bf-2736-43b5-bb27-41aa517997cd', '2025-12-01 09:59:28.141106', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('0f96a0e1-0b86-469f-8658-772a8dca5214', '2026-01-29 12:59:26.257897', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('0f992027-c2d9-44eb-825c-981b17629f54', '2025-12-01 09:41:21.229719', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('0fd4f1da-1da0-4138-b48c-1beebcaf9501', '2026-01-29 12:39:51.302200', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('0fe99577-aab0-4c89-896a-d627d6ac450b', '2025-12-01 09:26:06.478270', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.45,\"rtt\":300,\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('10977d1e-1b40-49ec-ac05-72ee609fb95a', '2026-01-29 14:11:03.605018', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":8,\"rtt\":250,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('10a27f2d-300a-411e-817d-fad794d623ec', '2025-12-01 09:54:30.891086', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('10a96586-9b74-4746-a173-37cacdeec217', '2025-12-01 09:26:45.870911', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('10c832ff-3121-4950-ab43-db00768214d2', '2025-12-01 09:14:57.378460', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":0,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('11a5c0e3-8264-4fad-8bf9-53d2f60d2742', '2025-12-01 09:23:16.245088', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('11ab2852-99ac-429a-915f-1b9e29b88e2e', '2025-12-01 09:27:53.539476', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('11b71a5a-65a8-4de1-b10c-44b15c5310db', '2026-01-29 13:28:39.830341', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('11babd52-0400-4da5-b213-9acae9663dc5', '2026-02-03 09:01:34.324567', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('122a2074-d88d-46e1-9f34-27348ae44acd', '2025-12-01 09:28:36.241095', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('125b76eb-bb81-4b9f-8ec2-ea9b8cdf6473', '2025-12-01 10:03:21.375173', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('126e956e-f06e-468a-afd8-682562568752', '2026-02-03 09:09:04.522907', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('137cb008-f600-407b-9bb2-08393e1815ec', '2025-12-01 09:16:30.392258', NULL, 'attempt.started', 'Candidate alexandre.panzo.manuel@hotmail.com started the attempt', NULL, 'INFO', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('13e8d486-1e38-49cb-9130-d33299e5cb7a', '2025-12-01 10:02:51.196094', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('143df3ce-0f0c-4de4-ba65-b9e42e38bcf4', '2026-02-03 09:13:24.375193', NULL, 'attempt.submitted', 'Attempt submitted by candidate gabrielmonnerat10@gmail.com', NULL, 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('144ec190-49eb-4a59-b267-613051669239', '2026-01-29 13:18:56.312574', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('14987677-1667-49ab-ba11-99b6408cd2ab', '2026-02-03 09:00:04.894780', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('14aa9afd-4088-4b07-b73f-391cba654e9a', '2025-12-01 09:50:45.902044', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('14b85e9e-3c33-481e-9fd4-815c93ce2284', '2026-01-29 13:09:11.272863', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":1,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('14fbef31-dfd9-43ab-851d-3aae2d796d0c', '2026-02-03 08:54:04.433068', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('15148a71-b31c-4b3a-aaa4-4600ee724851', '2025-12-01 09:24:01.252252', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('15731cba-f0b6-4715-8d60-030de691e2c5', '2026-02-03 09:12:04.518473', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":92.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('15735cb4-b023-47e8-8e62-3a8b92f51738', '2025-12-01 09:26:45.429589', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":31,\"selectedOptionCount\":1,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('15741b0e-4155-4838-a404-cf74cedcc4cd', '2025-12-01 09:45:30.887698', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('157d4661-9cf2-4f68-b957-c09af11f9da4', '2025-12-01 09:34:15.880835', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('15bceeba-182e-4ee1-a4ea-42f8d100c388', '2026-01-29 13:49:39.799063', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":1,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('15e6cf7d-04c2-4b59-8357-f3bb8023b0e0', '2025-12-01 09:17:57.162259', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('168e2aa3-dfa4-495b-a7ef-85c6634ffbb3', '2025-12-01 09:25:27.379332', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":1,\"answerProgressRatio\":20}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('173bf01c-aaf0-4ca2-8dd5-4444ed851d8d', '2025-12-01 09:17:57.356057', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('176905a3-ef17-428e-8a19-50bbefa76ac1', '2025-12-01 09:51:01.314144', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('18563838-5ed9-4ee3-b8b4-ee1882f5e800', '2025-12-01 09:39:03.500276', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":2,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('18664873-380d-44a4-99fe-77d715a7a3bd', '2026-01-29 12:54:36.958114', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.restored', 'Exam window focus restored', '{\"focusLostCount\":2,\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('18fb3ea8-27fb-44a2-9ae0-2dbb7b819807', '2025-12-01 09:32:16.261731', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":9,\"selectedOptionCount\":0,\"answerProgressRatio\":20}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('1902542c-97b3-4cb1-b9a7-56a87088f6a7', '2026-01-29 13:58:39.833021', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('191335f3-736d-4662-97cd-b2368afbe98c', '2026-01-29 13:48:09.785077', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('1918fcf2-39cc-4111-b214-d2580883c9bd', '2025-12-01 09:45:46.959738', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('1997a02d-b774-4c22-90a7-4e57df8b54d5', '2025-12-01 09:30:51.241347', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('1a0cf96e-4f48-4c9d-86fa-b832f82773f0', '2026-01-29 14:19:18.611884', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":38,\"selectedOptionCount\":0,\"answerProgressRatio\":92.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('1a15528a-2e38-4408-8030-ff8bf689274c', '2025-12-01 09:15:36.441366', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":1,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('1a80c5bf-2dc5-43de-b255-8109aa4e98c6', '2025-12-01 09:21:06.227722', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('1adaf1db-c75a-42b8-9d70-4f641a693f22', '2026-01-29 13:49:05.383140', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('1b25e875-5a4b-4a3f-9078-9e5f232a3bb0', '2025-12-01 09:52:32.508652', NULL, 'attempt.graded.passed', 'Attempt graded with 90.0% (required 60.0%)', NULL, 'INFO', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('1b44165d-3d6e-4cde-84e0-f54d5eddd7fa', '2025-12-01 10:00:46.314427', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('1b7a3c79-c447-4bcd-aef0-cc21d2fbbe78', '2025-12-01 09:30:46.259075', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('1b7b8fcc-fb93-4326-9db1-1463b42ff9d2', '2026-01-29 13:25:39.816431', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('1c33403c-547d-41c2-ada8-b15e5a5e32a5', '2025-12-01 09:22:36.226898', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('1c8f5cac-c185-4459-8dd1-cb44ebdc18b8', '2025-12-01 09:21:30.878682', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":6,\"selectedOptionCount\":0,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('1cf369f3-4bc0-4921-b302-88711ebecf3a', '2025-12-01 09:33:06.229938', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('1d1fb32f-491a-4c08-a1b7-af8e3edffb01', '2026-01-29 14:04:01.080086', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('1d381518-6d14-4376-b6b4-f3ea6553a6d8', '2025-12-01 09:55:15.895805', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":1,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('1d3b3ba2-dbe0-47a2-9617-0e06535bdaa5', '2025-12-01 09:25:27.819581', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":0.8,\"rtt\":550,\"questionDisplayOrder\":8,\"selectedOptionCount\":1,\"answerProgressRatio\":20}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('1d4a1060-95d6-4cb5-8fb7-c311d75bc819', '2025-12-01 09:20:51.475782', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('1d6228f1-1a49-4c20-82f9-54f0dc9da125', '2025-12-01 09:38:21.240321', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":1,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('1d8d8f43-bd5e-4038-aaa1-951acc75efdd', '2025-12-01 09:17:12.358375', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('1dd37636-d5be-4e7e-8927-16efb66156de', '2025-12-01 09:23:57.361224', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('1dea3797-8fb5-4d5a-b104-c687aa84a94a', '2026-01-29 12:57:26.815535', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.visible', 'Exam tab visible again', '{\"focusLostCount\":4,\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('1e474726-7043-4f78-a842-c18499d74583', '2026-01-29 14:04:39.796093', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('1e95205a-782d-416f-ad55-3c8d8abba4c3', '2025-12-01 09:39:06.250474', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('1ec95a59-0883-4065-aa1a-e6560f4fd9e4', '2025-12-01 09:28:25.507043', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('1f2188b7-ddcf-4d12-a125-a970006cbc27', '2026-01-29 13:21:56.251681', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":1,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('1f43afdd-28f8-4812-a4ff-863480622e64', '2025-12-01 09:35:23.600609', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":500,\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('1f926e27-4598-4d1a-9b1b-5501e6c23260', '2025-12-01 09:52:04.936398', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":550,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('1fe4af67-b4d3-4feb-8a88-7f16ebc2872d', '2026-01-29 14:17:03.610322', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('1ff4e4ad-71a3-487d-b4d2-9d6e1f87712d', '2025-12-01 09:37:25.410689', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":0.8,\"rtt\":200,\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('20075281-777f-4f57-98b9-4c05ebd042a1', '2025-12-01 09:28:27.370691', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('203dab1d-1a1d-490c-ac6e-2a726ad93f0d', '2026-01-29 13:49:05.374538', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('2056e126-d508-45da-99e6-787b033e3dc5', '2025-12-01 09:15:42.359088', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":1,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('20777027-663b-462c-927b-a33b1f51c5bf', '2025-12-01 09:30:15.067269', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('20c64367-bda6-4918-8b8b-0ea3e65b5b1e', '2026-01-29 13:47:24.804413', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":1,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('21014613-f06d-4944-b666-92a2f0e87ea4', '2026-01-29 12:57:31.553037', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.hidden', 'Exam tab hidden or running in background', '{\"visibilityState\":\"hidden\",\"focusLostCount\":6,\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'WARNING', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('21518b2e-6986-4ab9-8acc-ae600fea1a95', '2026-01-29 12:54:38.394502', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.restored', 'Exam window focus restored', '{\"focusLostCount\":3,\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('2161df4a-e289-4b19-86b9-1e1d12838874', '2026-01-29 13:09:51.309750', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('21d8d24c-1885-4225-a3e3-e3d7d18114bc', '2026-01-29 12:54:33.055006', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.lost.once', 'Candidate window lost focus', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('221346da-4244-4c31-b8d4-e42eabdf0f61', '2025-12-01 09:49:11.266238', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":450,\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('22858886-f494-4670-8642-42c8962b437a', '2026-01-29 13:25:41.307030', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('22a21d80-be8d-4170-9fed-c0bffe368bf8', '2026-01-29 14:05:24.833614', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('233ec232-181a-46da-87de-ce7604a060b8', '2025-12-01 09:16:51.682031', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":10,\"rtt\":0,\"questionDisplayOrder\":6,\"selectedOptionCount\":1,\"answerProgressRatio\":15}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('239fec01-9be3-489b-a86d-82c629156d92', '2026-01-29 14:03:33.615446', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('23bb8143-2b5a-4f7c-827b-d923b0407e01', '2025-12-01 10:06:46.325719', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.5,\"rtt\":300,\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'NOTICE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('242462d2-88e3-4ae8-8223-d9fea7334c22', '2025-12-01 09:47:00.892794', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('244667af-0ea7-4a62-9f71-d9b1f09dacfe', '2026-02-03 09:07:26.496281', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":28,\"selectedOptionCount\":1,\"answerProgressRatio\":67.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('24a4078a-bca5-4861-bd74-21478924a1b1', '2025-12-01 09:30:48.483741', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":0,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('24e94d9a-8784-43b9-84a7-b2aaff0e15e6', '2026-02-03 09:11:19.349020', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":37,\"selectedOptionCount\":0,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('25b99c65-71d4-464f-8cc3-2a64dfcde242', '2026-01-29 13:56:48.610070', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('25da3c48-39a0-467e-942f-a0b4dcb4f959', '2026-01-29 12:40:26.560110', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'focus.visible', 'Exam tab visible again', '{\"focusLostCount\":2,\"questionDisplayOrder\":3,\"selectedOptionCount\":1,\"answerProgressRatio\":7.5}', 'NOTICE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('2644b167-e342-497f-b225-e90c1963030a', '2026-01-29 13:45:40.798243', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('2668b4ea-e760-4a40-95c2-f6927ead11b1', '2025-12-01 09:36:03.497020', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('2701857b-06e8-4a93-a31e-c8406ce3bed8', '2025-12-01 09:43:31.291996', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('27305273-8ade-437b-9c4b-6f61e3dfb32e', '2026-01-29 12:54:11.234292', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('27bc1bb4-7388-487c-94d2-8c605a490106', '2026-01-29 14:03:55.913513', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":350,\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('27e6340e-b8d4-4ace-9fa4-650d84bd7274', '2025-12-01 09:54:42.410986', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":0,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('2813728d-41db-4e27-aa63-96fe4a3c77ea', '2025-12-01 09:12:42.355971', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('28177276-2e5f-4736-b065-0a79a4ae8a34', '2025-12-01 10:01:15.891174', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('291d3fa1-da24-4c6a-8a97-89780d80608c', '2025-12-01 10:07:15.899039', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('298a75e4-86ee-4965-bee6-018e9c269830', '2025-12-01 09:33:01.259441', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":9,\"selectedOptionCount\":0,\"answerProgressRatio\":20}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2');
INSERT INTO `attempt_telemetry_events` (`id`, `created_at`, `created_by`, `event_type`, `message`, `payload`, `severity`, `event_stage`, `suspicious`, `attempt_id`) VALUES
('29c89b9a-faf5-4de6-894d-9cbd39e05f1c', '2025-12-01 10:08:08.718964', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('2a838b77-d069-4b08-bfd2-0a2a9967e320', '2026-01-29 12:54:33.053826', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.blur', 'Exam window lost focus to another app or tab', '{\"focusLostCount\":1,\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('2aa42da4-b4d0-4db5-ab5c-9a4faa780eaf', '2025-12-01 09:57:06.224568', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":0,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('2ab872ef-ee90-4bfb-be6f-fe76a1e18a5b', '2026-01-29 13:08:21.317881', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('2af739f1-24db-4b40-96e4-565750c39108', '2026-01-29 14:18:33.602851', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":36,\"selectedOptionCount\":0,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('2b09e226-6b4c-4f2c-b9a2-e20bf7d8ebef', '2025-12-01 09:23:06.484930', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('2b313478-4d96-429c-8da0-0e463e5c737e', '2025-12-01 10:05:21.224904', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('2b62a861-61c6-4cc6-abd0-41bab72afe4d', '2026-02-03 09:05:30.152821', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('2b754e40-c9f4-4d51-af20-0272ce1d72da', '2026-01-29 13:15:11.237119', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":1,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('2b9f2868-23d2-4c5b-989f-41e4a3bade94', '2025-12-01 09:36:42.392330', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('2c08fc66-5e58-405f-940f-d93f515f5c31', '2025-12-01 09:28:15.876578', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('2c410a07-f42a-4088-a7da-85db94dc83eb', '2026-01-29 13:05:21.316697', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('2c994980-2b86-49da-8ac5-dbb587c2a34a', '2026-01-29 12:57:26.933414', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.blur', 'Exam window lost focus to another app or tab', '{\"focusLostCount\":5,\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('2cc5617d-879c-43ba-b84f-7f76f03ae4db', '2026-01-29 13:30:54.803015', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('2de0d065-075a-4108-8cbd-5beb2664f164', '2025-12-01 09:33:36.477282', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('2de70209-a8c6-4e03-b70b-b99746d5be24', '2025-12-01 09:19:21.474592', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.45,\"rtt\":350,\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('2e4ac338-e025-4f64-a6a6-bf6a4fd2b76b', '2025-12-01 09:32:19.240463', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('2eb57e2e-ceea-45bb-b2d7-8041eadb34fa', '2025-12-01 09:15:49.293931', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('2ec7d4d9-be51-4f1c-9185-b9f04df1bb80', '2026-01-29 14:11:03.604080', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":8,\"rtt\":250,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('2eca3a2f-a713-4148-920c-cc798e59378f', '2026-01-29 13:12:12.073711', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'exam.focus_warning.displayed', 'Candidate warned about exam window losing focus', '{\"reason\":\"focus\",\"focusLostCount\":7,\"triggeredBy\":\"blur\",\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":52.5}', 'WARNING', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('2f32a584-ab23-41ef-a6eb-0d50cf84aeeb', '2026-01-29 13:00:51.327164', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":38,\"selectedOptionCount\":1,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('2f655721-63c1-4249-a5a7-a4f188806c0a', '2026-02-03 09:09:49.346524', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('2f96b233-66dd-45a4-bd29-698b5a946fff', '2025-12-01 09:23:00.864331', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('3050d390-fd61-4a88-833b-b41e44b4cf69', '2026-01-29 13:55:39.811217', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('308a68fb-d50f-42b9-a22d-5c05adb9b0ff', '2026-02-03 08:56:19.419073', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('308aad4a-c499-4340-97bd-45968e911417', '2026-02-03 09:05:30.151449', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('30bff29b-0af7-48a1-879b-5a1e3b8d15f4', '2025-12-01 09:49:21.301412', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('30c4d113-7e96-496e-be1c-03b0ae335fb3', '2025-12-01 09:43:36.228526', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('31a3efeb-42a6-4b11-a1b9-c90eeeaacfdc', '2025-12-01 09:57:46.312387', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('31d53cf9-f67b-4df8-9157-08262a280998', '2026-02-03 09:06:04.378833', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('3223d404-8f78-429d-b61b-d14ae755e74b', '2025-12-01 09:18:51.229708', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('32b2f09b-5680-4b7f-b505-3a2344c4e9fc', '2025-12-01 10:01:27.835923', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":550,\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('33257fdb-7b6f-43aa-bd88-cbb8e4e1fc4f', '2025-12-01 09:36:06.272526', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('3443da8a-4dcc-4fce-a35d-e822ffd129b1', '2025-12-01 09:41:45.897886', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('34ad1afc-576e-4d91-9dbe-3efa5c0f9066', '2025-12-01 09:51:51.233981', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('34ec23ac-15e4-4ce8-99dd-6bedd7798eab', '2026-01-29 13:09:06.353698', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('34fdca2b-1718-4c63-8e04-4ecd03ddcd51', '2026-01-29 13:08:26.257676', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('353341f1-7282-4408-85c1-e7cef83a54a8', '2025-12-01 09:44:12.396130', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('358459e1-b17c-4797-8fdf-6aa20a78d827', '2026-01-29 13:36:54.778816', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":9,\"selectedOptionCount\":1,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('36a76c61-9035-4f21-84ba-3e457a101692', '2025-12-01 09:55:27.404714', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('36afc63a-06e3-4b54-a2ba-1ae11a50cc15', '2025-12-01 09:29:57.380915', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('36d4a2db-2b1f-40ae-a419-97c04d827f66', '2025-12-01 09:38:12.391955', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('3724ea3e-79d2-43ce-9513-c5800fe47ae0', '2026-01-29 12:54:34.217447', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.restored', 'Exam window focus restored', '{\"focusLostCount\":1,\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('3760becf-162a-40b0-914c-54fda61a11e9', '2025-12-01 09:32:57.383069', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('376bcd6b-8a07-4832-b733-d9b5c7025334', '2025-12-01 09:39:42.392850', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('37f1bdf9-92b8-47ff-9ff7-fea7d32f6e6e', '2026-01-29 14:14:03.638210', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('38946a42-4709-411a-848b-b6ad414288b2', '2025-12-01 09:29:12.373815', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('3953797d-8f1f-47ed-a2d8-0180282f9081', '2026-02-03 09:04:34.385247', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('39a552f3-1bbd-43b8-80b2-ef87a057481a', '2025-12-01 10:08:00.899968', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('39df1749-be3f-41ae-9cef-b5a6a4f4503e', '2026-01-29 14:09:54.854293', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('3a1a22e6-0bf8-4693-847f-b412faa743e8', '2026-01-29 14:06:09.802230', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('3a54a045-a53a-4a24-ac1c-0f80042b509a', '2025-12-01 09:34:36.230508', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('3a5986f2-3c74-4f94-af94-28dbcec6baff', '2025-12-01 09:36:46.267286', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('3ade5919-f3b9-46a0-af9d-37fedc75929d', '2026-01-29 13:05:26.300189', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":2,\"answerProgressRatio\":25}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('3b46cdeb-27ac-4f12-a51b-68db49b12225', '2025-12-01 09:22:21.455486', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.45,\"rtt\":300,\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('3b5390f1-4734-402e-92de-d6f3b737ee85', '2026-01-29 12:40:26.555849', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'exam.focus_warning.displayed', 'Candidate warned about exam window losing focus', '{\"reason\":\"focus\",\"focusLostCount\":2,\"triggeredBy\":\"hidden\",\"questionDisplayOrder\":3,\"selectedOptionCount\":1,\"answerProgressRatio\":7.5}', 'WARNING', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('3b67e5f3-731b-42a5-982d-26d35e448da0', '2026-01-29 13:00:11.234823', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('3c1ab7e0-e460-4535-b655-da17c9d2d51f', '2026-02-03 08:57:37.285460', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('3c3f585f-907f-4a02-8b10-0831c9ede9d3', '2025-12-01 09:50:12.410949', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":1,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('3c657b1e-9e74-4b3d-ac86-de22632fba99', '2025-12-01 09:57:30.890228', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":38,\"selectedOptionCount\":0,\"answerProgressRatio\":92.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('3c676e54-d629-49c1-a709-084915843fce', '2025-12-01 09:25:31.256957', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('3cd5f31f-2a80-4481-91dd-dd521f3c23f9', '2025-12-01 10:08:27.739514', NULL, 'attempt.graded.passed', 'Attempt graded with 90.0% (required 60.0%)', NULL, 'INFO', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('3cecd4e5-8de1-49e1-9fcc-9e3800801f4a', '2025-12-01 09:57:51.238395', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":1,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('3d1efc4e-b5c8-44b3-bcad-c6e03479508a', '2026-01-29 12:55:36.306938', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('3d29da34-aa1a-4e1d-b347-8c4d1219894a', '2025-12-01 10:04:36.232815', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('3ed71288-4820-4698-95df-58f2d479751c', '2026-01-29 12:56:21.324924', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('3f71e83b-c905-4a29-899e-443dd2f0469c', '2025-12-01 09:18:46.241247', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":1,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('3f8b4b47-1107-4eaa-83d3-6ea22b2cb1ec', '2025-12-01 09:17:00.882004', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('3f926b40-1f57-4b59-9edc-9c62916340dc', '2026-01-29 13:46:01.253517', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('3fcdcb73-ec97-46c2-90b8-73b3d96bc4de', '2026-01-29 13:01:41.314770', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":6,\"selectedOptionCount\":0,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('40542775-b640-46d9-8bff-da367bdeb03b', '2025-12-01 09:16:31.238392', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('40b0e4d8-f329-471e-8474-0fa0c89ad330', '2026-01-29 12:58:41.255812', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('40ef1d9c-84cb-4f2b-b7cd-f34931c378bb', '2026-01-29 14:11:41.528426', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":8,\"rtt\":250,\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('4142bd6f-da8c-4712-89b8-dd0f42969d6a', '2025-12-01 10:08:21.224884', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":2,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('41ae63e3-3ce0-4daa-9871-6427ee7db132', '2025-12-01 09:54:46.305849', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('41af2239-e240-49ba-8ef0-b050ee22faf2', '2026-02-03 09:03:44.863073', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('41d04548-c37e-4436-bc99-8b2024843cb4', '2025-12-01 09:44:16.286722', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('41fd94f5-e19e-4e77-ba6b-924ab44648c6', '2026-01-29 14:06:54.837048', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":1,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('425f63e8-626f-4ce7-9897-15a114250e62', '2025-12-01 09:30:36.500619', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('42a7d87c-a7b6-4baf-8961-5028f3cf4317', '2025-12-01 10:05:45.885295', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('42c9e400-d65f-408a-8a06-ed789e7ab858', '2025-12-01 09:47:18.532457', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('42e761bd-587c-4b74-bd9d-54ef48d1e9a0', '2026-01-29 14:10:39.828299', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('42f0d236-d0b1-4b43-964a-cf57edc123e0', '2025-12-01 09:29:00.874254', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('4346b0ab-6ce1-4dcf-ba92-272eb0f2297f', '2025-12-01 09:42:46.292448', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('43b10b22-6caf-4201-a571-90e4fa01b982', '2026-01-29 13:34:39.787303', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('43bc7358-17df-4e02-9393-912d415c6c8a', '2025-12-01 09:37:33.497441', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":2,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('43f33927-e06e-4370-b149-98a5867f1562', '2026-01-29 12:57:11.258769', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('43f8fd0d-5f23-4c4a-a173-fdb5d5520749', '2025-12-01 09:47:21.230803', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('440818d6-ae57-4541-a0fd-385c23dbfeb1', '2026-01-29 12:49:36.297965', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('44682d92-b021-41bb-aef8-ce54b07b24e5', '2025-12-01 10:03:01.655845', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('44d7949e-4ee1-4890-9b14-07bfc4c1a75c', '2025-12-01 09:33:51.229395', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('454c991c-3a96-46e4-be7d-b5cf2abb5058', '2026-01-29 14:05:03.630392', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":1,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('45970327-fb00-421a-9a18-d311968eb65a', '2025-12-01 09:25:27.819581', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":550,\"questionDisplayOrder\":8,\"selectedOptionCount\":1,\"answerProgressRatio\":20}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('45c3efe6-c572-4c99-a055-69a3d8636765', '2025-12-01 09:35:30.713230', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":150,\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('46ced798-3efb-42bf-a7f6-13842848efb4', '2026-01-29 12:40:26.550057', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'focus.restored', 'Exam window focus restored', '{\"focusLostCount\":2,\"questionDisplayOrder\":3,\"selectedOptionCount\":1,\"answerProgressRatio\":7.5}', 'NOTICE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('4713c0ed-144c-49cc-9a01-2dd13c830997', '2026-01-29 13:16:41.252986', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('47bc8673-0c2f-4cb6-beda-91b540943a86', '2025-12-01 10:08:27.678705', NULL, 'attempt.submitted', 'Attempt submitted by candidate adilson.moniz@inapem.gov.ao', NULL, 'NOTICE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('4842cb71-52aa-4023-9f97-5d4af0e2d750', '2025-12-01 09:12:36.470002', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('48624c7c-ec88-4a26-8cd5-6bdae9a979b7', '2026-01-29 12:59:21.309163', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":36,\"selectedOptionCount\":0,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('48887e6a-6314-437e-b510-bc32c712c17f', '2025-12-01 09:51:06.226625', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('48e23f61-e655-4935-bb80-868d28ccca4a', '2025-12-01 09:26:34.699219', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('4944a291-f163-4608-b356-b14f95702736', '2025-12-01 09:40:36.243726', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('494b66d9-0af4-485f-bd23-a3b1661e3395', '2026-01-29 13:38:24.773538', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('497af8a3-09f7-4487-a1a1-65259cee0d49', '2025-12-01 10:00:39.167721', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('49d224f6-a4b2-4d2b-bc0e-72a13874c1e1', '2025-12-01 09:27:06.244919', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('49e6b63d-b885-4a5a-89f7-be83b5d55b79', '2025-12-01 09:47:12.401440', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('4adc2a97-b471-49cb-b45b-b55b1199b89a', '2025-12-01 09:27:03.472590', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('4af2bea8-26b8-4895-bc72-8aed3df09474', '2025-12-01 09:33:30.880031', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('4b5b1e58-54b1-49b0-a862-4e7d2b701bb3', '2026-01-29 13:03:11.265725', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":1,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('4b6996f6-67ad-4e1f-a9a0-5f8245865a86', '2026-01-29 14:11:24.870614', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":36,\"selectedOptionCount\":2,\"answerProgressRatio\":90}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('4b723692-2ed6-459a-9812-2594d71d470d', '2026-01-29 12:56:26.298513', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":2,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('4b726ed0-d1bc-4641-8a61-639679c397a9', '2025-12-01 09:14:51.471046', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('4b8ca2b3-a3bc-4225-ba7c-e1d9e6848698', '2026-01-29 13:06:51.317596', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('4b95801d-6be2-41aa-b5e0-d8b1ba373e31', '2026-01-29 13:11:21.322248', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('4baca8ce-08f7-41ba-83ef-71b91936ff06', '2026-01-29 13:25:37.516439', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('4bd2da60-8809-4a48-928e-5f30c521df95', '2026-01-29 12:57:44.700497', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.restored', 'Exam window focus restored', '{\"focusLostCount\":6,\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('4beb37ea-5a7f-4599-9b25-3a922a485ff0', '2026-01-29 13:26:26.251303', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('4ca0495a-21b5-4339-a49a-7e34e1966044', '2025-12-01 09:34:27.593893', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('4cbc74b1-8da4-40ff-bd3b-809b9184831c', '2025-12-01 09:22:21.455470', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.45,\"rtt\":300,\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('4d87feee-af1c-4975-a43f-aca52de7c620', '2025-12-01 09:20:51.476187', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('4db78141-cf59-4092-91a3-622a27928dff', '2026-01-29 13:55:31.453851', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":250,\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('4e3952c7-4a8c-43c7-8e6a-6daa500924d0', '2025-12-01 09:26:56.261033', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.45,\"rtt\":300,\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('4e55db52-b1bf-47a4-bfdf-6f74a9c8d64a', '2025-12-01 09:59:28.149611', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('4e8ce172-ad5c-4de4-87e2-6f1bfbbdb0c7', '2025-12-01 09:37:31.275457', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('4f085c66-1b68-4276-86f8-ffd1df5ccd9b', '2025-12-01 09:53:45.890283', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('4f0fc36b-8bcc-4465-bc8a-f3f782f8e429', '2025-12-01 09:49:15.888920', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('4fed38e1-253e-44e7-9591-e637b3d82259', '2025-12-01 09:30:22.999769', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":32,\"selectedOptionCount\":1,\"answerProgressRatio\":80}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('5008f541-5673-4302-a9e4-8d5d91629e0a', '2025-12-01 09:20:45.871881', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('51176eb9-70fe-4935-a65e-426043d9e304', '2026-02-03 09:03:21.121450', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('51481e46-fce3-4d4c-a8a2-94706f81d431', '2025-12-01 10:07:31.324144', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('515bb460-5827-45e0-a5bc-62a7ff9787c8', '2025-12-01 09:22:36.101734', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('5217af4e-ff8b-4454-ba85-e1617b1c7c32', '2026-01-29 13:09:56.253218', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":1,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('52487efa-078c-40e4-a5e1-9ee422963be4', '2025-12-01 09:16:31.237643', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('52823e6d-ce49-44b1-830c-6fed253a4b59', '2026-01-29 14:03:09.795086', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('533f05d3-a708-41a6-8f7f-7425962e8056', '2025-12-01 09:27:19.572394', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":0.8,\"rtt\":250,\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('53595d4a-6bdb-4895-b564-64134a02b51b', '2025-12-01 09:30:01.276143', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":1,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('5387b616-8c1b-4ff1-8f5f-fc66ddb7077d', '2026-01-29 14:14:24.882882', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('53a2aad4-12cd-4129-9eb3-1705cf09b728', '2026-01-29 13:33:09.787500', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('545e7ac3-4e6d-4911-a54d-999199d69afc', '2025-12-01 09:15:19.373523', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":250,\"questionDisplayOrder\":2,\"selectedOptionCount\":1,\"answerProgressRatio\":5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('54a0426a-329b-476b-ac70-38bb3a199b0d', '2025-12-01 09:35:21.239443', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('54c46489-acbf-490d-9855-ceb573ac2376', '2026-01-29 14:21:25.662305', NULL, 'attempt.graded.passed', 'Attempt graded with 80.0% (required 60.0%)', NULL, 'INFO', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('54cbf6ae-c89a-4589-9a7b-53b2579f41d5', '2025-12-01 09:32:51.459407', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('5500d032-db14-4e51-9724-0a9e078752f3', '2025-12-01 09:59:12.418432', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":38,\"selectedOptionCount\":0,\"answerProgressRatio\":92.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('55250017-e2b9-41bf-9206-23129f0e7b58', '2026-01-29 13:43:39.836369', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('556ea554-ef4d-4a4d-af51-b7accba10775', '2025-12-01 09:18:36.447156', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('559a2067-0374-4bc5-9d69-55114f1683e9', '2025-12-01 09:33:24.827564', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":350,\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('5631da4e-9578-43c1-96e1-bb1d6482aabf', '2025-12-01 09:37:27.077004', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('568bc8d4-2600-4369-aac0-9babeb83ff6d', '2025-12-01 10:05:44.784861', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":150,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('56c1f00e-368c-4884-8e3b-e59debced087', '2025-12-01 09:35:51.485145', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('570150d7-247f-43f2-a7d1-ae6b0d7c99f2', '2025-12-01 09:26:56.261033', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.45,\"rtt\":300,\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('5796a7fa-12a5-4fb3-a303-6980e5c85489', '2025-12-01 09:46:09.102875', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('58055105-fd33-4759-a38a-485340aa3a50', '2025-12-01 09:36:06.142548', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('582fb9ff-5a9e-4238-8646-9bec137e1d3b', '2025-12-01 09:56:21.225083', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('58360b4a-2fd7-4c2d-8b2a-3ff741f1177f', '2025-12-01 09:38:06.469406', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":37,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('58432d93-6649-4ec8-92c9-ff971c71bacf', '2026-01-29 14:12:09.860207', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":36,\"selectedOptionCount\":2,\"answerProgressRatio\":90}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed');
INSERT INTO `attempt_telemetry_events` (`id`, `created_at`, `created_by`, `event_type`, `message`, `payload`, `severity`, `event_stage`, `suspicious`, `attempt_id`) VALUES
('58873f67-f4f7-491e-9be0-e070f8df4bc3', '2025-12-01 09:25:28.376006', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":450,\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":57.5}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('58f6ac39-78fd-48f3-b27c-a5a46708a8c1', '2025-12-01 09:24:49.233794', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('58fcd09a-ba14-4f22-ae76-b36fbbd7c1c0', '2025-12-01 09:43:33.514677', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('595acdb0-0472-4f33-a678-e3845393d0d6', '2026-02-03 09:04:45.535444', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('599e6f07-08f4-420c-9b90-72c4001ea61b', '2025-12-01 10:08:11.913176', NULL, 'attempt.graded.passed', 'Attempt graded with 75.0% (required 60.0%)', NULL, 'INFO', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('5a4ca26e-8656-421e-8d8c-e0aa2576c27a', '2026-01-29 14:01:39.857684', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('5a50c2ef-96d7-4052-8e43-3404fe405866', '2025-12-01 09:45:01.308687', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('5a5dcf9b-af8b-44c4-b167-39381462eab1', '2026-01-29 13:55:31.453683', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":250,\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('5a73a551-a6e7-487f-a9ce-248685fecba6', '2026-01-29 14:16:52.364870', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('5a8d2f0c-3610-4356-a5ad-377b32afdec1', '2025-12-01 09:49:33.529636', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('5abebdcf-79ec-4ca0-9f03-a48a6cb96a01', '2026-02-03 08:58:34.353246', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('5acb4216-2f91-46d6-b8d5-d22bb38887aa', '2026-02-03 09:02:54.913738', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('5b20753c-fcd4-449a-86f9-757e1931c98a', '2026-01-29 13:17:26.257437', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('5b30894c-d695-4548-bda5-713b0fe694a5', '2026-01-29 13:45:40.799580', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('5b8c1eb5-6402-42cb-856c-e7dc5a52dc7e', '2025-12-01 10:04:15.900290', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('5c5b219c-ca05-41bc-8da8-51ea0364b953', '2026-01-29 13:54:54.802348', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":1,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('5c63bd1e-6b4b-447b-9bbc-0eb049bed493', '2025-12-01 09:18:49.946009', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('5c853036-25bc-47c4-b0ab-7f8af73859e7', '2026-01-29 13:46:01.154378', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('5cef1371-5ec3-448e-a798-1d001b7de9e8', '2026-01-29 13:24:09.731929', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.3,\"rtt\":400,\"questionDisplayOrder\":37,\"selectedOptionCount\":1,\"answerProgressRatio\":92.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('5d4e5f61-22ff-490e-87c8-f489fbe170e7', '2025-12-01 09:31:14.896048', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('5dcdba3b-4395-4a55-9155-94ab7d003fd2', '2026-01-29 13:35:24.841822', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('5dcf073e-11a4-46d9-9a30-10996a083305', '2026-02-03 08:55:34.774644', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('5e36d4bf-32c7-4f8f-957f-f3b2b7d534c8', '2025-12-01 10:07:38.355234', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('5e590e74-d88e-46fa-8f6e-9b8eb023dbcf', '2025-12-01 09:21:42.360603', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":2,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('5e72b959-cc9c-4f28-b674-8a88e431c472', '2025-12-01 09:35:06.484769', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('5ff7f58a-1fa4-48ce-89d9-e8051a1b687c', '2025-12-01 09:14:06.463979', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":0,\"answerProgressRatio\":25}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('60943694-76de-41eb-acbb-36a4dd96bb34', '2026-01-29 13:20:26.311980', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('60999d33-dadd-4001-bfba-072370fab984', '2026-02-03 09:04:45.764598', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('60ffe443-90ba-4364-9bc0-9818d19a34f2', '2025-12-01 09:48:03.522959', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":2,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('610386cd-a28c-4a91-91a8-3a316d58055e', '2026-01-29 14:05:02.398109', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('615bfa8d-08f9-470b-b2bf-4d8ddfe02ff2', '2025-12-01 10:03:06.238071', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('6195a691-33fa-49fa-9cf6-0fee2162cbfe', '2026-01-29 14:06:33.627914', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":1,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('61beff3f-9c6f-4f8a-834e-58568b2514bb', '2025-12-01 09:42:42.404756', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('61d42c64-4122-4e50-ba49-3788a1f3dcff', '2025-12-01 10:03:30.902703', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('61fe8c12-a852-44d8-8886-5bd309dfd48c', '2025-12-01 09:41:18.503988', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('6213cfdd-762a-4091-ac3d-2791672cc3ef', '2025-12-01 09:24:42.368879', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('62ef6a18-5bc0-4c92-819d-3e377d65fe8d', '2025-12-01 09:38:50.489726', NULL, 'attempt.graded.passed', 'Attempt graded with 90.0% (required 60.0%)', NULL, 'INFO', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('6375313c-63a6-4e93-851b-8b64ba7e6986', '2025-12-01 10:05:00.899435', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('6377dca4-c943-4889-b722-36fec40520a1', '2026-01-29 13:04:36.315622', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('63e6d89b-1c04-43d2-b02f-f64954001541', '2026-01-29 13:45:00.337777', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('640952a5-16e1-4000-bf89-57e489b824be', '2025-12-01 09:27:30.885499', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":2,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('6462613d-c1a8-43b8-816a-583de375a8db', '2025-12-01 09:32:12.375628', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('6465c176-742d-480b-958e-814aba8b1cc7', '2026-01-29 12:46:36.367465', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":1,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('649664a8-9d3d-4ab5-aaae-83ab3d1f54a9', '2025-12-01 09:49:07.961661', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('64b329db-7b50-466c-b426-914d5eca50f8', '2026-01-29 14:17:29.496487', NULL, 'attempt.submitted', 'Attempt submitted by candidate felixjulio242@gmail.com', NULL, 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('64c732dc-7161-42ea-8d14-1a212f8eccc0', '2025-12-01 09:59:07.908254', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('64f258cb-c99b-4c1d-ae1e-d5b006195f18', '2026-01-29 14:15:54.794455', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('655f13cf-8feb-4d4d-a705-58f3c1712fd7', '2025-12-01 10:03:01.325718', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('658e28d2-62b7-4c1e-9c64-79b8de816d04', '2026-01-29 13:11:13.241559', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('65b94637-5a94-4a30-a164-ee42ac40eb20', '2026-02-03 09:02:20.589605', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":17,\"selectedOptionCount\":1,\"answerProgressRatio\":42.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('65d720c9-f18a-4190-b926-6f680139a22b', '2026-01-29 12:54:36.958752', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'exam.focus_warning.displayed', 'Candidate warned about exam window losing focus', '{\"reason\":\"focus\",\"focusLostCount\":2,\"triggeredBy\":\"blur\",\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'WARNING', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('6658cb93-35b8-4ddc-9649-b7f9476aaaa9', '2026-02-03 09:03:44.863073', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('66bb7aee-5418-4ae6-9c7f-272a64b9cd10', '2025-12-01 09:14:13.382696', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":0,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('66daf1e2-3e0a-40db-963e-0ac985da03d7', '2025-12-01 09:51:48.550931', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":500,\"questionDisplayOrder\":37,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('672231c3-e287-4152-b459-36060faa1bba', '2025-12-01 09:13:21.473356', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('6786c6ce-6224-438d-ac5b-f41c197f95d3', '2025-12-01 09:42:30.881393', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('678f0d48-4bc5-4ccd-a19b-bb9a29387e44', '2025-12-01 10:11:16.358355', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('67b2d1c2-7510-4321-a9b9-a02ffee4acd4', '2026-01-29 14:02:24.799929', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('68092634-abe3-47c2-83b1-e3def33394c5', '2026-01-29 12:49:43.892724', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('68c6f988-fa75-40a6-8da3-116aa638ceec', '2025-12-01 09:31:22.833919', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":600,\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('68d5759f-b888-45bf-bd40-37a9769509bb', '2026-01-29 13:57:34.340886', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":0,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('69a28997-f4fe-48a6-8c95-dd45e6e6599e', '2025-12-01 10:02:51.193262', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('69b211ba-df9a-4037-8d24-6d0bbaeaad26', '2025-12-01 09:50:57.404883', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('69d5568a-99be-46e4-9752-3ad09f2b40ef', '2026-01-29 13:39:07.486719', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('6a502b5a-86f7-4da4-821e-a806516a694a', '2025-12-01 09:32:45.868953', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('6aef3a26-b895-4f07-8fc8-79cd35af534f', '2026-01-29 13:58:18.617440', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('6af5c218-7e1c-484e-93fc-c7555958765a', '2025-12-01 09:44:00.902692', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('6c5fc30a-d977-4867-8901-61eb65d1b8d9', '2026-02-03 09:02:20.589605', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":17,\"selectedOptionCount\":1,\"answerProgressRatio\":42.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('6c6f6b88-1d02-4085-99df-54827246c987', '2026-01-29 14:21:25.607304', NULL, 'attempt.submitted', 'Attempt submitted by candidate lucianalfred60@gmail.com', NULL, 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('6c8651ae-3a66-4332-bf03-c6f8df52cc52', '2025-12-01 10:03:21.382874', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('6cf443ca-01b9-4a22-8269-6b5a105cb576', '2025-12-01 09:41:57.395250', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('6de337db-77de-4275-a736-77f27d48c65e', '2026-01-29 13:39:28.050914', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('6e4d9395-5f71-4dfa-bdef-b42871a9db8e', '2025-12-01 09:38:50.354835', NULL, 'attempt.submitted', 'Attempt submitted by candidate ricardo.silva@inapem.gov.ao', NULL, 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('6e70291d-c1b6-4e58-bb64-ab1407b9ec88', '2025-12-01 09:27:48.472090', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('6e78e833-6fa2-4d51-b040-53363bfc6ee0', '2026-01-29 12:40:36.301716', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('6e8a1e7e-9064-426a-aa18-918282add333', '2026-01-29 13:53:24.858630', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('6e990566-25d3-4eff-9cbc-bf34d75f0092', '2025-12-01 10:00:51.230846', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('6ea47dd8-8e93-4695-a637-c8b2b53182ca', '2025-12-01 09:35:00.888138', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('6ede6f35-6b4a-4fb8-8a5c-c0e785281a41', '2026-01-29 14:05:48.630909', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":1,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('6f22bb2f-411d-46b9-9401-781aced5316e', '2026-01-29 13:54:09.934920', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":1,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('6f77aff3-3ab3-4219-9d32-4f8217811c84', '2026-01-29 13:18:11.254810', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('6fdde201-e054-44f3-95bc-9b46f34b98bd', '2026-01-29 13:22:41.251783', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('7006515e-d2c5-4e68-8dd0-5e84594534f6', '2025-12-01 09:53:12.414202', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('70780507-f1e6-4373-82ec-b280d947038f', '2026-01-29 14:04:32.498748', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('70bc1208-264f-42f2-98a8-8bf0fea6f1a1', '2025-12-01 10:02:16.318766', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('717935e5-9ebd-44d7-adf5-df1887068f2e', '2026-02-03 09:00:00.847513', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('71b764f3-23bb-424d-988f-982f84d170ed', '2025-12-01 10:01:31.321025', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('71f7cf58-9813-4e58-8959-5f07ab033d5c', '2026-01-29 12:55:25.521595', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('72a2b1bf-9bfe-4127-9ef5-84f0b9d5bb97', '2025-12-01 09:51:37.458245', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('72feea7c-0ead-4795-9a7a-c02022fcb459', '2025-12-01 10:02:57.434624', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('7319e623-a410-41f8-b8f0-8039c21ea5e0', '2025-12-01 09:20:12.356895', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('73fbd959-646a-4153-8c9f-3ae89aa8d4b0', '2026-02-03 09:06:49.318778', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('747ed99b-91bd-44f6-aab3-f19694a58b41', '2026-01-29 14:02:48.624957', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('74c176de-a752-46ae-9f62-306f106201ca', '2025-12-01 10:07:07.935247', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('74ced85f-b303-42d5-b3f8-db8e0b0ee0c4', '2026-01-29 14:01:28.086753', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('74d7acb5-a85d-49c8-b7e4-005da85987e9', '2026-01-29 14:17:48.605147', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('7522ca5d-464b-4de9-b11d-7a2a4fbc42df', '2026-02-03 09:03:57.997018', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('752741d2-5b0b-4cc3-92f3-e7d8b6a1bf79', '2026-01-29 13:48:54.937998', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('75556a77-7476-43b5-8405-eee572dfb11a', '2026-01-29 14:12:54.797017', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":37,\"selectedOptionCount\":0,\"answerProgressRatio\":90}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('75e0500e-2b5e-4ab7-811e-07302fe94439', '2025-12-01 09:59:57.412108', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":38,\"selectedOptionCount\":0,\"answerProgressRatio\":92.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('76516efc-7b74-4dc3-ada9-591a18403c55', '2026-01-29 13:37:39.787085', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('7692b0cd-52ec-422c-9eac-9e1f46d7815e', '2025-12-01 09:52:27.415703', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('76b17ea0-6b6d-41e0-a31d-53df81d57e63', '2026-01-29 13:32:24.810269', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":6,\"selectedOptionCount\":0,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('76c28c36-31c0-4606-8895-9d836932d6a6', '2025-12-01 09:50:56.093977', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":34,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('76d6cf50-f8da-4ba4-9f14-cb23138d5a15', '2026-01-29 13:39:54.790132', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":0,\"answerProgressRatio\":25}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('76dbdd14-9822-4d22-846f-6d3ac87a53de', '2026-01-29 13:44:30.010897', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('76eadc88-ddc4-4726-b420-fd06a6ef2b6a', '2026-01-29 13:51:54.850204', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('771cecc5-3312-44d2-9057-90c692190bae', '2025-12-01 09:51:42.409026', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('775f0607-e69e-4f06-bb2e-9fb5b3d74374', '2026-01-29 14:21:02.158808', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('7772a00e-d19d-42ba-8c25-9a9922729c80', '2025-12-01 09:56:57.405172', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('7788a6eb-37f4-4c38-b5f4-91795b50a095', '2025-12-01 09:16:56.178387', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":3.9,\"rtt\":200,\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('77cc14c9-252f-45de-bf59-0cbdb58eb35a', '2026-01-29 12:54:11.233806', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('77d9a817-710b-4f65-9dba-c9d12589c4b2', '2025-12-01 09:56:16.306711', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('780fffc0-327a-4d9c-a10d-88ca27319a7d', '2025-12-01 09:36:36.481031', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('7815484a-60c7-4ef9-99ef-296607cdf0e8', '2025-12-01 09:30:03.499018', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('7821d97a-80b4-4f34-8c9c-0b3d32d3118f', '2026-01-29 12:38:20.407229', NULL, 'attempt.started', 'Candidate ebenezervilola@gmail.com started the attempt', NULL, 'INFO', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('78620a3b-07da-4381-9b46-6a5366a30373', '2025-12-01 09:30:06.233641', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('78d7284c-1b29-443d-89b9-42d7238e3c2a', '2025-12-01 09:40:15.544570', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('79425bcb-2ecb-42d7-8e1c-f850b79fbe85', '2026-01-29 13:13:41.253158', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('7990344e-636d-4bf1-966f-0ecd2d036f6c', '2026-01-29 13:56:01.827684', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":250,\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('79bf5984-f5ac-4405-8511-83bb1d3c1a51', '2025-12-01 09:27:10.302505', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":13,\"selectedOptionCount\":2,\"answerProgressRatio\":32.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('79ce4707-99f9-474b-804b-103c57916386', '2025-12-01 09:40:27.393788', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('7a532ba4-e3b0-497a-8918-759b1b2d7d8b', '2026-01-29 12:40:19.601940', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'focus.hidden', 'Exam tab hidden or running in background', '{\"visibilityState\":\"hidden\",\"focusLostCount\":2,\"questionDisplayOrder\":3,\"selectedOptionCount\":1,\"answerProgressRatio\":7.5}', 'WARNING', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('7a5fda9c-e9f2-4caa-a094-af4758e44e20', '2025-12-01 09:24:51.256841', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('7a9130d3-7d0d-4057-9b70-eb8e7b5e6d42', '2025-12-01 10:06:30.892698', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('7ab32130-e390-4149-80bc-88f14d4d2a16', '2026-01-29 12:38:21.327034', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('7ab94d74-96ad-4a6d-ab5a-23c77e8bdd88', '2025-12-01 09:52:36.227736', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('7b02e84d-19dd-41d9-8180-e815daf5f2d2', '2025-12-01 09:19:27.351887', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('7b513a58-cc96-4cef-a383-763dd036a724', '2026-01-29 14:14:48.621842', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('7b8e789d-0659-4f36-be17-1e2f078caa2b', '2025-12-01 09:39:47.011678', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('7bb1e0a4-df8b-4fed-b917-b1b4544bfa77', '2025-12-01 09:13:33.443764', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('7c3b62ee-f5ff-468c-a99a-1e4c5a662107', '2025-12-01 09:18:30.874725', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":0,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('7c41f1f3-c922-44be-93ac-a47161fd55b6', '2025-12-01 09:39:30.887481', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('7cc7263e-712b-4f21-9b7c-4b8857a88447', '2026-01-29 13:44:09.345937', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":14,\"selectedOptionCount\":2,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('7cfe3938-e940-48eb-a7a2-d51c07b3c086', '2025-12-01 09:26:45.429156', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":31,\"selectedOptionCount\":1,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('7db3f720-9eb5-4f8c-b1a6-867ada0d8412', '2026-01-29 13:26:24.778755', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":0,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('7dc4bc27-fb2e-4333-a365-780431a1e540', '2025-12-01 09:57:16.913868', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":37,\"selectedOptionCount\":0,\"answerProgressRatio\":90}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('7dcde0fa-5fa9-457f-9025-495801854ede', '2025-12-01 09:48:48.523780', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('7e300bd0-5aad-487e-86a1-719c6ed8fcfd', '2025-12-01 09:17:00.882004', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('7e3b5be2-e3da-4405-a152-756a264d8cc7', '2025-12-01 09:48:46.299490', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('7e923da1-32a4-4591-8c6e-274fe86f66cc', '2026-01-29 13:11:26.256004', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('7f21a07d-5b89-449b-9fa0-fb81b7dff294', '2025-12-01 09:26:16.257032', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('7f2b89e3-16c9-44ef-b5b9-608ada34ba5d', '2025-12-01 09:21:01.238694', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('7f8f94c8-7512-4a8e-bbb6-f466f18b2d49', '2026-01-29 12:51:09.052430', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('8001534e-2398-4086-a13f-1eba8115dd09', '2025-12-01 09:16:21.472878', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":1,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('80645ef9-a2bb-4ff6-b4c5-49aabd729a14', '2026-02-03 09:08:40.914751', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":31,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('80ba9d7a-6886-4721-8b87-23f172157b99', '2026-01-29 13:59:04.829837', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('812cd457-dafc-4bbf-b62d-8149bdfbf062', '2026-01-29 12:48:51.291899', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('8151cfd8-4d66-4c89-b5ac-af4f8e2e7091', '2026-01-29 14:01:28.119328', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('81598a91-17a3-4914-b067-2f91fe880014', '2026-01-29 13:02:21.311765', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('8179e392-9755-4ec4-94a5-873c8eb21529', '2025-12-01 09:37:06.917614', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('81a5ac8b-ad69-47ef-9047-7cf4577f5511', '2026-02-03 08:58:55.858052', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('81e63b0a-a972-4c1e-b89d-58850e9f9ae5', '2026-01-29 14:07:18.607558', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('823ccfc3-9ddb-42a6-bc5a-04edf68e9153', '2025-12-01 09:51:28.829698', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":0.8,\"rtt\":250,\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a');
INSERT INTO `attempt_telemetry_events` (`id`, `created_at`, `created_by`, `event_type`, `message`, `payload`, `severity`, `event_stage`, `suspicious`, `attempt_id`) VALUES
('8272bc6b-e6a3-49ef-a619-a2a8550f0cf6', '2025-12-01 09:22:21.455551', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('828061bf-d0d6-4c5b-b2bc-9cc5cd8419d0', '2025-12-01 09:36:51.244675', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('8350e6c0-684a-4838-a5ce-c7cb62180a1e', '2026-01-29 13:05:18.333541', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('83a85913-1608-45b6-92c0-4e1d58dee872', '2025-12-01 09:25:21.485080', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('83d43d92-694e-4d6c-a3b9-a830c135ee19', '2026-01-29 13:45:54.794380', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('841f8805-ff50-4c2c-94c6-1bd88815f640', '2026-02-03 08:57:49.346195', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('8440632d-a219-4cd6-b321-75b5caccae38', '2026-01-29 13:02:26.235585', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('84448e6f-7161-4a15-9753-0a6b6b04f05d', '2025-12-01 09:55:36.226726', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('84896fed-292d-43ca-a9b4-5c3e04409d49', '2025-12-01 09:44:45.889114', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('84f2ffff-95ae-4a56-a48e-da73704349f4', '2026-02-03 09:07:26.495602', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":28,\"selectedOptionCount\":1,\"answerProgressRatio\":67.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('852e70b7-e0e4-4aa0-b12b-babd5e2f9466', '2025-12-01 09:25:38.905767', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('858296ae-03ac-4d22-b3fb-96e5af79fdc7', '2026-02-03 09:12:49.408087', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('86330a4e-3797-42da-a580-1caa2c84de8e', '2026-01-29 12:45:06.327067', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":9,\"selectedOptionCount\":1,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('863b6634-a222-4b32-a18f-40cd0780090f', '2025-12-01 09:19:21.474591', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.45,\"rtt\":350,\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('863fe714-5e2f-4cef-a8aa-ffa006928a14', '2025-12-01 09:55:56.115817', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('866e4f2d-47f7-48b9-8d35-e58c1ec15268', '2025-12-01 09:34:33.490411', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('8672c5d3-35ff-4a57-af64-21f62c443971', '2025-12-01 10:00:42.437466', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('869dbcfa-36f2-4354-a953-96d0a24cf82b', '2026-01-29 14:11:48.607878', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('86b0bcc0-943e-4e63-924d-7a0ccbf6fe63', '2025-12-01 10:00:01.320064', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('86e8a6af-6a5f-42bb-96a6-3107b99306c8', '2025-12-01 09:19:31.247176', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('875a262e-a5bc-4c53-86ad-cad3f2cbe1fe', '2026-02-03 09:00:11.879372', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.6,\"rtt\":150,\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('875bd24a-a178-4fe5-8449-bb91ceca4dc6', '2025-12-01 09:47:57.401443', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('877d1de0-6ccc-4daf-a651-d13964486c48', '2026-02-03 09:03:34.400804', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":22,\"selectedOptionCount\":1,\"answerProgressRatio\":55}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('87c44177-9398-4b97-9851-cac90679a504', '2025-12-01 09:19:22.380247', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":500,\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('87ce6cfe-cdda-40aa-94d1-3cf7158975ee', '2025-12-01 10:02:45.913180', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('87f4b234-d508-41b3-a509-4a0a9a9ae86e', '2026-01-29 13:46:39.789405', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('88cbc131-936d-44d0-9b29-1ef02794e7c3', '2025-12-01 09:26:13.079499', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('88ee6403-244d-43d3-ab7a-812f05b9131b', '2025-12-01 09:59:16.330050', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('89a9a8bf-8676-4c48-92e9-ded37ff0c73c', '2026-01-29 12:54:56.237794', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('89fa7e4c-b8a0-4001-9fd2-e9e6dba160c0', '2026-02-03 09:02:54.913291', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('8a36d12b-6f88-467e-b5f1-4b6442f651a7', '2026-01-29 13:56:24.805666', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('8a78dd9d-f632-4180-8d20-e9fd3408e0bf', '2026-02-03 09:03:34.400804', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":22,\"selectedOptionCount\":1,\"answerProgressRatio\":55}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('8a8276d7-ae78-4377-936f-22ae6a896b8d', '2026-01-29 13:06:56.313668', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('8afcfc95-e6bf-49dc-aa1e-3bacbf2d99a2', '2026-01-29 12:54:06.317685', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('8b007fc4-f329-4555-90dc-832bb80ebcd4', '2025-12-01 09:46:15.897659', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('8b1ab7d6-1bdd-4f11-b591-0dcd37a2fa0d', '2025-12-01 09:27:36.458624', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":0,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('8b63c71c-4ed9-42f8-a29a-179be42288bf', '2026-02-03 09:05:19.676132', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('8b886434-0d51-4f7b-b75a-86234c25a79b', '2026-01-29 14:07:39.809226', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":0,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('8bc46818-7f72-421b-b3d6-3ebfd08aeae6', '2026-01-29 13:14:21.320796', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('8bd0d1c7-9243-4092-bc73-796d77f5b225', '2025-12-01 09:25:52.489180', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":350,\"questionDisplayOrder\":24,\"selectedOptionCount\":1,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('8be7673d-9ccd-4ac5-b8c3-0467da4f27cf', '2026-01-29 14:00:54.800104', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":1,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('8bf0f173-c5bc-4dc3-b0ab-b10e29b31503', '2026-02-03 09:05:19.675847', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('8c1ee407-1777-43de-bbc4-fb859b3d93bb', '2025-12-01 09:38:07.214450', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('8c3baf04-e780-4dfc-a142-3a628f33fd96', '2026-01-29 13:03:51.329130', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":2,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('8cce9eea-bfcd-49d9-b529-3fbb30aa2c99', '2025-12-01 10:03:19.073055', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":200,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('8d563c95-aae8-4a3c-868a-4145f63c5f4f', '2025-12-01 09:11:05.692668', NULL, 'attempt.started', 'Candidate ricardo.silva@inapem.gov.ao started the attempt', NULL, 'INFO', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('8d834fe3-29d2-49f2-b42a-b53d5e8a8da5', '2025-12-01 09:44:18.513271', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('8e2b50c4-1df7-41d2-a560-9cc78328ec85', '2026-01-29 12:55:41.253010', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":0,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('8e4292d6-ff1d-4958-affa-5aa527f7cd8d', '2025-12-01 09:48:47.714085', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":500,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('8e5bbf3c-d886-4923-a9a9-e7c6caea6fd3', '2025-12-01 09:43:27.395544', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('8f50aa8d-d156-4fff-851a-7ec861fff58b', '2025-12-01 09:36:34.124079', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('8f90f69a-1a8f-440c-bc6f-9075a4bcbed5', '2025-12-01 09:45:42.400559', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('8fb59912-a6e3-4556-be84-a876b88efdf1', '2025-12-01 09:34:21.494728', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":2,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('8fb93db5-120e-41c2-8c34-43821cc5f9b1', '2026-01-29 14:04:18.632827', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('8fe299a8-f830-42cb-a902-d2bd042cf8be', '2026-01-29 12:48:06.331620', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('90a81d7e-5cd3-4efe-a0b9-9403e2a94524', '2025-12-01 09:26:21.228565', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('90cd0a54-68f7-4438-a28f-f99503ca132c', '2026-01-29 13:44:24.785005', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":2,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('90d0a64d-6041-4d0b-84ff-ed6cdf266bd4', '2026-01-29 13:44:09.337707', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":14,\"selectedOptionCount\":2,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('90eb1c28-09ff-42eb-8515-89e0296663db', '2025-12-01 09:35:45.879841', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('911d3446-c7ac-40e2-be9b-ba3acc52b852', '2026-01-29 13:25:38.874202', NULL, 'attempt.started', 'Candidate felixjulio242@gmail.com started the attempt', NULL, 'INFO', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('9126c208-7297-4eb7-8891-6a5885248fe1', '2025-12-01 10:11:17.536432', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('917ed3a0-3153-4ef3-a0bc-ea8d73bb6981', '2025-12-01 09:37:06.917617', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('920c1583-6335-45df-9d26-4a18e469d22e', '2025-12-01 09:25:36.239526', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('9250533b-24f9-4a09-ac86-e4ccbd2f6367', '2025-12-01 10:03:33.448976', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('92813178-3684-47bd-9c09-0c0e5c5576e2', '2026-02-03 09:03:21.109996', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('92880376-7700-4bb8-a391-13183c41e534', '2026-01-29 14:03:03.928838', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('929ee1eb-eba8-41c0-80c3-d561e4cb53bf', '2026-01-29 13:39:07.465769', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('9345c34c-374d-4b1a-9fde-e579271c803e', '2025-12-01 09:15:50.501108', NULL, 'attempt.started', 'Candidate adilson.moniz@inapem.gov.ao started the attempt', NULL, 'INFO', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('9436c973-223a-41b5-a6d2-167166545ac0', '2025-12-01 09:50:00.891640', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('94d29295-f542-4ef2-8aff-3b366d03b217', '2025-12-01 09:20:21.228066', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('94fcbbce-80d5-4e4a-9d4e-4e16f345b8ba', '2025-12-01 09:21:48.994566', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('95162fa1-e6bb-4f62-b4cb-3847c1224b64', '2025-12-01 09:24:36.475544', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('95214693-156a-492f-b157-8da97595ee36', '2026-01-29 12:58:36.320696', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":1,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('95d11715-d1eb-451a-8d55-7ed09456c348', '2025-12-01 09:45:06.224273', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('95d14e34-0f04-4c29-ab2a-20c3e70d2828', '2025-12-01 09:16:56.178449', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.online', 'Browser connection restored', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('969734d4-97b5-47f6-b9e9-75532a3336cb', '2025-12-01 09:12:42.355980', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('97977849-8469-4381-9e7a-9d86e78163a7', '2026-01-29 13:29:24.790977', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":1,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('97987123-25cf-48fe-b60d-79e1a1ba1182', '2026-01-29 13:54:00.879307', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":24,\"selectedOptionCount\":1,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('97fa06d9-3dd5-43cf-9767-9b40bb0390df', '2025-12-01 09:32:26.152051', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('9852db3d-cf6c-42ec-b8a3-0876d5914d3e', '2025-12-01 09:39:01.266818', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('98cb4435-a24f-4ec4-aa91-280513b03a16', '2025-12-01 09:37:36.233058', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('9904eabb-1b0e-4aba-a83a-4124e71570be', '2026-01-29 12:52:36.320789', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('99fd13a3-ffa2-4884-8986-ea044a7f1eb2', '2025-12-01 09:52:32.417080', NULL, 'attempt.submitted', 'Attempt submitted by candidate lidiaica76@gmail.com', NULL, 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('9a421f08-f4a3-4557-ad73-85b089f01f4c', '2025-12-01 09:40:31.271250', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('9b4e23f7-5762-4969-ac53-d25be87e9871', '2025-12-01 09:53:21.231943', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('9b5074b3-20f2-404f-a8c1-80fd5d7364c1', '2026-01-29 13:24:11.248501', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":38,\"selectedOptionCount\":0,\"answerProgressRatio\":92.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('9c0bb52c-5fd2-41d4-be7c-4826f8693bcf', '2026-01-29 12:44:21.313632', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":2,\"answerProgressRatio\":20}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('9c37580a-7a58-4f32-80b4-eefae7bfb035', '2025-12-01 10:11:52.097666', NULL, 'attempt.submitted', 'Attempt submitted by candidate alexandre.panzo.manuel@hotmail.com', NULL, 'NOTICE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('9ce8733c-2f37-4e87-a6a9-88ae226b7415', '2025-12-01 09:56:06.138787', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":87.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('9cea99c4-2677-4ec4-872a-81f8ebacdf3f', '2025-12-01 09:29:28.746905', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":500,\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('9ceca4f2-5ef7-4056-b9a7-87b650ad4426', '2026-01-29 13:52:39.789855', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('9dfc2d9f-3699-472f-95db-cfa2a641bcf3', '2025-12-01 09:26:51.473871', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('9e367dae-afff-424e-a480-b8eeafeb21df', '2025-12-01 09:36:06.140975', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('9e3d3df6-9c43-4074-8820-6a02531a7a4c', '2026-01-29 13:45:00.343005', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('9e409f0e-9a4e-4b15-8429-6c44c88dd3f5', '2025-12-01 09:59:38.168958', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('9fb36732-6cc4-40ea-ba99-6d645b41e4ed', '2025-12-01 09:42:48.560289', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('9fd21663-a8f8-48a8-8b08-e1f204e5fa78', '2025-12-01 09:54:51.228340', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('9fe538ce-dac4-4651-9073-60238ad729a8', '2026-02-03 09:13:24.445014', NULL, 'attempt.graded.passed', 'Attempt graded with 85.0% (required 60.0%)', NULL, 'INFO', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('a03df5e7-8c80-4b55-a86b-32ae28b03c49', '2025-12-01 09:29:16.267792', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('a06fe490-89f9-497a-9eae-f71823c98c58', '2025-12-01 09:35:12.389842', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('a07083c8-2040-4b34-93f1-6eb0ba08af65', '2025-12-01 09:13:31.873047', NULL, 'attempt.started', 'Candidate lidiaica76@gmail.com started the attempt', NULL, 'INFO', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('a08dfaf8-ffd7-4d02-88fe-4f6547fe8fb0', '2025-12-01 09:13:33.443731', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('a0a65271-01ba-40dd-b949-7cd0fb65ff71', '2025-12-01 09:48:30.883495', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":2,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('a1189677-ca6c-46cc-ab14-79521afa2e03', '2026-01-29 12:40:17.376531', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'focus.lost.once', 'Candidate window lost focus', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":1,\"answerProgressRatio\":7.5}', 'NOTICE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('a1227cef-5905-4820-8c3a-6d3bd40accab', '2026-01-29 13:45:09.775800', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('a139d459-6ba8-464e-83a8-4e043116c1ab', '2026-01-29 12:54:09.891048', NULL, 'attempt.started', 'Candidate edvaldocruzpires@gmail.com started the attempt', NULL, 'INFO', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('a1954f71-d1bc-4edb-af2a-e521eaa2ab08', '2026-01-29 12:54:37.253123', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.blur', 'Exam window lost focus to another app or tab', '{\"focusLostCount\":3,\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('a1cdc518-f946-4cbe-a815-d06a758b6955', '2026-01-29 13:24:56.253150', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":10,\"rtt\":250,\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('a28a011e-cc4f-4dff-b09f-3b49745820e1', '2025-12-01 09:40:15.877938', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('a2f4a1dc-0ce2-4e45-872d-a8dd352fa876', '2025-12-01 09:31:31.264932', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":9,\"selectedOptionCount\":0,\"answerProgressRatio\":20}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('a3049943-c884-4fc1-aa50-9f72ff57c999', '2026-01-29 12:40:17.376870', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'focus.blur', 'Exam window lost focus to another app or tab', '{\"focusLostCount\":1,\"questionDisplayOrder\":3,\"selectedOptionCount\":1,\"answerProgressRatio\":7.5}', 'NOTICE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('a31699d5-1f5a-428c-a334-ca871b98f561', '2025-12-01 09:23:06.893464', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":8,\"selectedOptionCount\":1,\"answerProgressRatio\":20}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('a33ba0c8-144b-4b56-8ab0-bdf225354d26', '2026-01-29 13:31:39.883878', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":1,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('a3908bb7-4ff8-4bba-99f1-ef4a23f60aa1', '2025-12-01 09:42:03.503307', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('a3bec4d6-06f5-427c-8fb2-f6324adc066b', '2025-12-01 09:19:30.148348', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('a4645f0d-b020-4ba7-986f-58f792d69c5e', '2025-12-01 09:11:51.458607', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('a4b984a4-21c9-4b25-80fe-5c5dee98791d', '2025-12-01 10:02:12.436128', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('a4be0bc7-d0a2-41b4-8451-0e0fc488f541', '2025-12-01 09:26:06.478597', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.45,\"rtt\":300,\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('a4e4cf5b-8995-4fbb-acdb-430c15fdc3c6', '2026-01-29 12:57:06.323487', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('a51d4860-9549-4a1d-a8e7-9999e986a080', '2025-12-01 09:42:33.059508', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.5,\"rtt\":500,\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'NOTICE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('a5aa28b4-db0f-4d94-8c0a-165823ff6c90', '2026-01-29 13:55:41.579347', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('a615966c-8571-4844-8ebf-6ddb9c28ae20', '2026-02-03 08:57:04.356562', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('a6161ef1-1252-4372-bddc-b5fd3878d640', '2025-12-01 10:07:36.228275', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('a69106d4-9bff-404f-9e3f-a4b605ef2ae7', '2025-12-01 09:27:46.252462', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('a6b7719c-f5e0-4835-a05b-1134d5eb3bc3', '2026-01-29 13:03:56.254887', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('a6cff9cf-d2dc-4d0d-96d0-b463af2b234f', '2026-02-03 09:03:49.344951', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('a796115d-8fd8-423b-b14e-d6507cc3ebbe', '2026-01-29 13:00:06.306396', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":37,\"selectedOptionCount\":0,\"answerProgressRatio\":90}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('a7c54311-8acc-4af9-a78a-8df0baec543d', '2026-01-29 13:17:14.562950', NULL, 'attempt.graded.passed', 'Attempt graded with 97.4% (required 60.0%)', NULL, 'INFO', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('a8ab64de-e719-4696-b543-80d2767bf94d', '2026-01-29 13:12:51.312326', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('a8d75a66-97fc-4cfe-b2f3-b62dd3de9e4b', '2026-02-03 09:12:30.804935', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":500,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('a9334c72-7c1c-4d52-9452-ba5602184aaf', '2026-01-29 14:02:31.332382', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('a96e5a23-ce91-4d75-b1c9-6d45bdd0a04c', '2025-12-01 09:21:51.229452', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":2,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('a978ec66-da46-46fd-98ca-4c7e29a69fc2', '2026-01-29 13:10:36.325175', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('a9abf028-1235-41c6-b456-c820f4b580e4', '2025-12-01 09:37:25.405955', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":200,\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('aa057d96-4ba1-435f-929a-e494298611f0', '2026-01-29 12:57:56.254444', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('aa3ea27d-a70a-4fe9-8b38-d4ff91ba8a81', '2026-01-29 14:03:33.618837', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":550,\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('aa43cc25-4bf3-4e11-924d-d3c47a20c203', '2026-01-29 14:13:39.872854', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":38,\"selectedOptionCount\":0,\"answerProgressRatio\":92.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('ab16210c-af47-45a0-9969-ce4cb7e77fc4', '2025-12-01 09:33:46.260261', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('ab718df8-9060-408c-8125-7974176e534e', '2025-12-01 09:22:34.219379', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('abcc676a-ccb6-46cd-9d04-54e20437ce9c', '2025-12-01 09:21:23.608508', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":200,\"questionDisplayOrder\":6,\"selectedOptionCount\":0,\"answerProgressRatio\":12.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('abcfbd68-655c-49d7-bee6-def56f34af54', '2026-01-29 13:12:11.238245', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('ac228b48-5e60-42d1-8fc9-2294e67a3bd1', '2026-01-29 13:42:54.793860', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('ac3c45d8-56eb-4ad4-8d5d-829ce2d521dc', '2025-12-01 09:56:45.909360', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":36,\"selectedOptionCount\":0,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('ac540df0-a52b-43c0-af26-5cba6cd2f4bf', '2026-01-29 13:59:48.605641', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('ad2c8b91-941b-47e9-9488-805ceb47d035', '2026-01-29 14:14:20.978042', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('ad2fa25d-fe6a-47b9-aa0c-af04c6a93c5a', '2025-12-01 09:18:36.447502', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('ad7627a1-c5ba-4422-8654-e785343cb129', '2025-12-01 09:23:51.487844', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('add14dbd-9b0f-4963-ba45-839001727a8a', '2025-12-01 09:27:42.371288', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('ae9339c7-1660-482b-934c-edfa89fe348f', '2025-12-01 10:00:30.885960', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('ae9b3530-ca6f-4bbd-8a30-4e56f68a3547', '2026-01-29 13:56:01.827654', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":250,\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('aebebb2d-dade-4018-aec1-7a03c8d60733', '2025-12-01 10:02:21.227987', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":38,\"selectedOptionCount\":0,\"answerProgressRatio\":92.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('afa9158b-6012-437a-9854-31cf10c1fda0', '2025-12-01 09:54:06.240723', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('b00798a8-9391-4e75-b0e4-67303dcec890', '2025-12-01 09:46:33.524369', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('b037cbd7-5351-40ef-848b-42a564a44a31', '2025-12-01 09:26:12.385229', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('b0443796-3a6d-43b6-83ea-593c57169040', '2026-01-29 13:27:22.781833', NULL, 'attempt.submitted', 'Attempt submitted by candidate edvaldocruzpires@gmail.com', NULL, 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('b05eb47c-e469-4794-9f30-62e0fe98279a', '2026-01-29 14:08:42.493526', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf');
INSERT INTO `attempt_telemetry_events` (`id`, `created_at`, `created_by`, `event_type`, `message`, `payload`, `severity`, `event_stage`, `suspicious`, `attempt_id`) VALUES
('b0647933-4e7f-488c-83b8-6a85ae9290bb', '2025-12-01 09:27:01.253680', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('b0a16a49-8aca-4406-91b3-3a57c514bc43', '2025-12-01 09:31:15.878857', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('b1109bfb-b6bb-418a-856d-7c2854036613', '2026-01-29 13:54:00.880181', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":24,\"selectedOptionCount\":1,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('b1264379-04db-45a3-ba99-015ea3341c58', '2025-12-01 09:20:51.475782', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('b12bccc2-5caf-42d9-b149-39859c29c966', '2025-12-01 09:19:36.235384', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('b1670a30-3e2f-4dca-950b-ea1cf33e9ad2', '2026-01-29 13:15:56.252368', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('b18a02cf-d514-48c6-af51-a3be69bb0b52', '2026-02-03 09:03:57.997016', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('b1a9945c-6747-425d-933b-d40db74fd786', '2025-12-01 09:19:15.866399', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('b1b205a2-c17c-4e3c-86ef-d2d610c8af09', '2026-01-29 13:51:09.802711', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('b1f5d15b-5e4c-4913-93bc-ce75ff5ee178', '2025-12-01 09:20:00.861845', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('b2524d38-5dfd-46c7-a16a-dd2511abc0b6', '2025-12-01 09:33:06.897949', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('b280b50c-e8a5-42c3-a497-acc5914e11c4', '2025-12-01 09:53:57.427683', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('b29b1303-c4a0-414a-901f-64216c16119a', '2025-12-01 09:57:01.317826', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('b2d1491a-1d35-4e87-8f09-8eb5403269bd', '2026-01-29 12:57:51.380568', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":0,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('b2f55392-fa5b-4241-92bd-799b9e699069', '2026-01-29 13:23:26.250402', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('b32a9def-6ea8-4c99-a788-4ec31f4e17af', '2026-01-29 12:54:37.253170', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.lost.threshold', 'Window lost focus 3 times', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'WARNING', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('b3345a45-aca7-4cfd-be65-30d1e01b484a', '2025-12-01 10:05:14.161963', NULL, 'attempt.graded.passed', 'Attempt graded with 90.0% (required 60.0%)', NULL, 'INFO', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('b37b249e-9945-45ea-a7c1-53baf9a2bf26', '2026-02-03 09:04:21.032271', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":24,\"selectedOptionCount\":1,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('b3db7f8c-4f1b-419d-b85d-7198910bf0a4', '2025-12-01 10:05:12.442523', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('b3dcf78c-bcde-40a6-aed6-3673b92e5c0d', '2025-12-01 09:49:27.657719', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":0.8,\"rtt\":500,\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('b4224bb5-fe8c-4ff9-a658-1298b96ca140', '2025-12-01 09:32:06.756356', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":12,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('b4e1ea4b-67d8-484b-aeae-21553dba341e', '2025-12-01 10:05:22.838171', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('b52fcd85-53ab-4ecc-be82-2196d46788c2', '2025-12-01 09:46:31.294634', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":0,\"answerProgressRatio\":40}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('b54e640b-958f-4350-b356-25109c3384e2', '2025-12-01 09:34:31.260424', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":0,\"answerProgressRatio\":25}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('b55ea3bc-cbcd-4b0f-bd5a-3ce43bf4d294', '2025-12-01 09:33:48.487956', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('b580317b-58d4-4905-ace4-f19427a4d783', '2026-01-29 13:25:39.812663', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('b5f26323-5b12-41d1-875e-89faaf6a1064', '2025-12-01 09:45:48.524625', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('b62cbe2e-5861-4175-92ca-5e5f4035ce90', '2026-01-29 13:15:06.316921', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('b652f47e-941c-4d4e-9c29-6c82127d8619', '2026-01-29 14:03:33.619567', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":550,\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('b66e1fb3-c161-4879-9042-898dbd8de49a', '2026-01-29 13:12:12.073695', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.restored', 'Exam window focus restored', '{\"focusLostCount\":7,\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":52.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('b67389e1-9b2e-44b3-a8ac-d7c60daa5f5d', '2026-01-29 13:03:06.331614', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('b6a90620-a426-485a-b6b9-b7a6528b81a5', '2025-12-01 09:54:01.322858', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('b6dc1383-e487-4d35-a20f-748e546d6220', '2025-12-01 09:29:06.487650', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":36,\"selectedOptionCount\":1,\"answerProgressRatio\":90}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('b705f701-c367-4199-98b3-4d3330d50247', '2026-01-29 14:11:03.598555', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('b71ae485-94fd-4ef2-8b69-2bf32e631737', '2025-12-01 09:12:41.150756', NULL, 'attempt.started', 'Candidate gisela.moreira@inapem.gov.ao started the attempt', NULL, 'INFO', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('b7264638-a948-4aa3-91fd-43d139fd88ee', '2026-02-03 08:57:58.259458', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('b75f6feb-0588-46ef-a12e-ac3a096ac3c4', '2025-12-01 09:38:00.875135', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('b7662055-7d83-41a0-a041-6154a3fbd5a8', '2025-12-01 09:31:27.374412', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('b77148a8-2663-4654-8709-2e07fd3ad923', '2025-12-01 09:17:18.450037', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":1,\"answerProgressRatio\":20}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('b78fc910-b92f-4035-aae4-6a9d1e89ff95', '2025-12-01 09:25:28.376008', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":450,\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":57.5}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('b7b027c1-06aa-4eaf-be23-6a1d669f11e1', '2025-12-01 09:21:03.867243', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":18,\"selectedOptionCount\":1,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('b7d995d4-aafc-4024-958d-f7b33929190b', '2026-01-29 14:13:18.624110', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('b7dbd70c-e824-421d-84d1-b1693f4ea573', '2025-12-01 09:31:21.488545', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":6,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('b7eb5e44-6c35-42ee-9290-0c953269f575', '2026-01-29 12:57:26.825060', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'exam.focus_warning.displayed', 'Candidate warned about exam window losing focus', '{\"reason\":\"focus\",\"focusLostCount\":4,\"triggeredBy\":\"hidden\",\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'WARNING', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('b852c05f-6bdc-4f21-8c1f-62b7d92abb36', '2026-01-29 13:40:40.293677', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":0,\"answerProgressRatio\":25}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('b85ad04b-244b-45d0-a1ea-22d8364cdcc3', '2026-01-29 14:17:29.579909', NULL, 'attempt.graded.passed', 'Attempt graded with 77.5% (required 60.0%)', NULL, 'INFO', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('b91787d2-2349-448b-a63c-882ff28470d6', '2025-12-01 09:37:27.381531', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('b99286bb-1bc7-4e6c-b888-43a0462cef5d', '2025-12-01 09:23:45.875464', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":9,\"selectedOptionCount\":0,\"answerProgressRatio\":20}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('b9a9a4fa-afe4-4f72-bda0-82a3397dfcc8', '2025-12-01 09:22:27.361709', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":1,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('b9df1bda-d4c6-4213-969a-7c2b0a414113', '2025-12-01 09:42:06.772493', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('b9fb66be-9345-4bd0-bc3e-3e0f05dcaa55', '2025-12-01 09:34:50.023659', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('ba097f10-615c-46d5-967d-8a893e9ca410', '2025-12-01 09:24:30.879759', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":0,\"answerProgressRatio\":25}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('ba2e30d8-6566-4979-a407-5f017a12cd6b', '2025-12-01 09:48:06.234894', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('ba41c718-b2af-4906-bf74-b259884dae34', '2026-01-29 13:12:56.253251', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('ba519564-0677-4681-8f7a-3c0941fdcffd', '2025-12-01 10:03:51.224312', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('ba9984dd-2b11-4e8e-a6ff-e315d2fe1b58', '2025-12-01 09:32:21.231910', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('baa8069b-be78-4315-a66f-0060377738b5', '2026-01-29 13:07:41.272253', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('badafd99-8dbc-4279-a53c-9c5915db6dee', '2026-02-03 08:59:19.409382', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('bafd690d-1095-4db3-a858-f7bb640d8838', '2025-12-01 09:48:10.174202', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":28,\"selectedOptionCount\":2,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('bb145d96-c8a0-4678-b99c-5eb78d4304f6', '2025-12-01 10:01:27.835922', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":0.8,\"rtt\":550,\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('bb1c3191-4b62-4254-8cdd-852d8e92aa46', '2025-12-01 09:26:57.376533', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":0,\"answerProgressRatio\":25}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('bb5ba08d-8ef4-4f19-bffb-20e1edb429b7', '2026-01-29 12:42:51.311104', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('bb611348-bdb0-440f-a8af-5de8d2994385', '2025-12-01 10:09:46.335952', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":37,\"selectedOptionCount\":1,\"answerProgressRatio\":92.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('bc15d650-1546-4edc-9277-6ae85328a211', '2025-12-01 09:16:36.231088', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('bc1ce926-dd51-46ad-9bb7-73d53b46a523', '2025-12-01 10:03:19.073052', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":0.8,\"rtt\":200,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('bc258854-91c9-402a-a7ed-21b4f879a4bf', '2025-12-01 09:26:00.872982', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('bc706328-5694-4391-b209-f1f5e00874ca', '2025-12-01 09:34:27.393179', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('bccacd3c-292a-45bd-afe1-6badf0b92927', '2025-12-01 09:32:00.880628', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('bd39b52c-90cb-49fb-a1e6-2244fd38a538', '2026-01-29 14:15:33.610294', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('bd77a196-506e-4071-a22b-c56bc4e5fa42', '2026-01-29 13:24:09.735992', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.3,\"rtt\":400,\"questionDisplayOrder\":37,\"selectedOptionCount\":1,\"answerProgressRatio\":92.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('bd83578d-36b6-4b25-8b4d-8d66ae690b10', '2026-01-29 13:39:28.071596', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('bd9b3766-a073-4230-b5ab-7d8b324a0d4e', '2025-12-01 10:05:14.082672', NULL, 'attempt.submitted', 'Attempt submitted by candidate gisela.moreira@inapem.gov.ao', NULL, 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('be926732-2d2b-44b8-9316-f104bfb77f51', '2025-12-01 09:51:48.543305', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":37,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('bedc5227-68ee-45fc-9b5f-af310f754afc', '2025-12-01 10:10:15.083559', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.5,\"rtt\":400,\"questionDisplayOrder\":39,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('bf0edffa-0495-4ad0-acb6-972c4928ef26', '2025-12-01 09:31:36.238607', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('bf347be6-29a3-4aff-88d1-e844bba8756b', '2025-12-01 09:19:21.474591', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('bf5dceac-8687-445a-a959-31bb0ac85b27', '2026-01-29 14:08:48.604665', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('bf670b68-29e9-4c58-8a2f-cd5036fab2de', '2025-12-01 09:45:51.227401', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('bfe195b6-3adf-4beb-a94f-3d93b19ce902', '2025-12-01 09:15:03.438736', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('c01d0d72-78cb-4f53-822b-44d7629fe5a1', '2025-12-01 09:52:31.300428', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('c04aff2b-c3b3-459b-80a9-ff3be7a585ae', '2025-12-01 09:48:01.290172', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('c05c2a66-0229-4bc4-9761-c8bfb2c3a0ed', '2025-12-01 09:35:30.713230', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":150,\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('c0a4bade-7870-45c6-be7f-1a56e89a986f', '2026-01-29 13:35:34.069306', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":5.35,\"rtt\":250,\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('c0f38349-783d-4c4d-b843-3ea0f8b2da17', '2025-12-01 09:21:23.608513', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":0.8,\"rtt\":200,\"questionDisplayOrder\":6,\"selectedOptionCount\":0,\"answerProgressRatio\":12.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('c12a7fb3-9d9c-49c8-9ad8-f33cdeb0647f', '2026-01-29 12:47:21.304527', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('c1b525b7-0fed-4bdc-8b9d-8c434161ab10', '2026-01-29 12:57:31.580678', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.visible', 'Exam tab visible again', '{\"focusLostCount\":6,\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('c1ecce3f-9bd0-4f56-bf8f-123d41f27f61', '2026-01-29 13:56:47.742896', NULL, 'attempt.started', 'Candidate lucianalfred60@gmail.com started the attempt', NULL, 'INFO', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('c230e482-f68d-4749-9bc8-98eba2f0fd74', '2025-12-01 09:25:15.884128', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('c24d925f-a572-4b29-be84-623dc7ef39e8', '2026-01-29 13:19:41.252356', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('c25bfb7d-2b13-4857-8e1b-604a96b49e9c', '2025-12-01 10:01:36.225255', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('c2aa300b-559d-4912-b548-75b604a8fced', '2025-12-01 09:35:32.072827', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('c380bbcc-1951-4ac0-b00b-59da15d638d2', '2026-01-29 13:13:36.311592', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('c3e22fe5-62df-4c94-b828-88a1f867b64e', '2025-12-01 10:03:42.426990', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('c41a17f5-b3b4-498c-b97f-b484c022fa72', '2026-01-29 13:55:41.563322', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('c4b2f665-d2eb-4582-b78a-97a09b734920', '2025-12-01 09:32:06.502121', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":12,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('c5249507-1a03-49a5-863a-15cc55c52d80', '2025-12-01 09:22:31.241848', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('c5954788-98e3-4407-8bd9-dcf7867cbd4d', '2025-12-01 09:28:31.264006', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":6,\"selectedOptionCount\":0,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('c5ef0616-7132-4617-9a6c-9606c7fb9639', '2026-01-29 12:45:51.347332', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":1,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('c61f2986-1129-4931-a620-2f47706a0068', '2026-01-29 12:39:06.312375', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('c6445a24-3682-454d-9a2f-bf0edbadaf3d', '2025-12-01 09:59:21.225735', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('c650b1bd-67bc-42f1-a9fe-381a6ddda5e6', '2026-01-29 13:06:06.348488', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":2,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('c65cfa62-c02c-480b-af5e-2d9928fc11c0', '2025-12-01 09:20:57.362728', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('c67873b8-7d7a-4912-a7b9-7eb3097323c4', '2025-12-01 09:39:45.081392', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('c7133e98-c33c-429c-acb4-93cc25b81862', '2026-01-29 14:00:33.602125', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('c730b2be-385e-494e-8513-da6c59a3a8a3', '2025-12-01 10:06:51.224379', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('c76dab24-def5-4c1b-9624-ae0fb5819c01', '2025-12-01 10:06:01.326029', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('c7976c98-1692-444d-8c5a-5486fe6a849c', '2026-01-29 13:01:36.309228', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('c825e565-3205-46c2-a290-eb86e0b3dfd5', '2025-12-01 09:11:06.511169', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('c8735984-0510-48fa-8916-8ff25b59f06e', '2025-12-01 09:24:18.833370', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('c88bc2ec-e803-406b-a316-ab8ab2b15bbe', '2025-12-01 09:22:15.865852', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('c92ce36b-7e8c-42a7-9645-ce49955bc350', '2026-01-29 12:43:36.336051', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('c92de377-a25c-472a-b690-d4adb922b522', '2026-02-03 09:13:18.838518', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.progress.milestone', 'Reached 100% progress', '{\"milestone\":1,\"answered\":40,\"total\":40,\"questionDisplayOrder\":26,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'INFO', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('c9727a03-9bba-4c04-9b43-d9c652b1ccf9', '2025-12-01 09:35:16.261967', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":0,\"answerProgressRatio\":25}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('c9ef3b59-05c3-4854-b598-67b6f6913900', '2025-12-01 09:25:33.478130', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('cae8c515-d9d6-4e4b-9663-5cc42ae04f41', '2026-01-29 14:00:09.842806', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('cb153240-d10f-4f07-8ba4-2b136e38857b', '2026-01-29 12:57:26.473048', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.hidden', 'Exam tab hidden or running in background', '{\"visibilityState\":\"hidden\",\"focusLostCount\":4,\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'WARNING', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('cbda7ca9-e3d8-427e-877e-4a4c23a15710', '2026-02-03 09:00:00.847513', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('cccc8ea2-b043-4325-98e1-f951e4bf3d79', '2025-12-01 10:05:44.785425', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":150,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('cce33a69-73e2-41f0-b217-6d07e7365e73', '2025-12-01 09:57:42.417395', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":36,\"selectedOptionCount\":0,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('ce3dec49-76ee-442e-9882-bc3395d7e0ca', '2025-12-01 09:47:45.891354', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('ce7c8681-8d49-40bf-944f-d54ee5f7c6b8', '2026-01-29 13:50:24.841653', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('cee3481c-fe0f-42c5-bbd4-8d2da581ab07', '2026-01-29 14:11:30.769364', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":26,\"selectedOptionCount\":1,\"answerProgressRatio\":65}', 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('cf06ea72-9057-4046-a73f-93b962b07df0', '2025-12-01 09:17:21.236242', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('cf1eb408-7f97-404c-a9f3-f88cace81891', '2025-12-01 09:49:27.662217', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":500,\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('cf644b13-7de9-413c-9bb1-1e38d50d9837', '2025-12-01 09:48:42.406251', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('cf64bd4a-5ef6-400d-99fc-a37cf73d5554', '2026-02-03 09:07:34.345372', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('cf8e2388-de70-4619-b91d-7e516a5752de', '2026-01-29 13:56:32.058712', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('cf932508-5ecd-466e-9f23-ba5ea10d707b', '2026-01-29 14:10:18.609823', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('cfe7db80-da4d-41ea-9a15-0a7ace8fe2a6', '2025-12-01 09:25:21.485081', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('cfeea139-a8f2-44cb-bb20-d98c8c19decd', '2025-12-01 09:14:19.187525', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('cffe6e79-d16a-42e5-9f9a-d0ddb361b095', '2025-12-01 09:28:33.472206', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('d0614904-83dc-458c-8316-35b3f0ceff43', '2025-12-01 09:56:12.408281', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('d11d440a-96cb-4af7-a3d8-ba7e8826bc78', '2025-12-01 09:21:36.470944', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('d1486796-4ad3-4280-aa37-c50e0174f8e4', '2026-01-29 13:00:56.256882', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('d1523237-69f0-47ba-b7c4-544747127336', '2025-12-01 09:19:59.269566', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.45,\"rtt\":500,\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('d27d2b36-a7ea-480d-85cc-3fbb5eff1b05', '2025-12-01 09:39:51.229588', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('d2d87ff2-5595-4b6b-a16a-938df91f5ae5', '2026-01-29 14:09:34.213776', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('d2f75c92-9f36-4b14-a905-530e80673729', '2026-01-29 12:38:21.327065', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('d3168baa-dc67-4fab-9024-730c774a7ea3', '2025-12-01 09:49:27.404805', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":29,\"selectedOptionCount\":0,\"answerProgressRatio\":70}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('d36cb8f1-9b75-4dcd-8397-5a933c6cfe12', '2026-01-29 14:16:18.611426', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('d399b063-a827-469c-87f0-1febf1f7685d', '2026-01-29 13:27:11.251274', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('d3b2ead7-0bd0-4cf1-afc1-1b32e28ba7a5', '2026-02-03 09:10:34.329836', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('d3c3970f-5cad-406b-a91f-1028f57e49df', '2026-01-29 13:49:54.627131', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('d3e290c8-eeeb-4dfc-b247-50264f411af5', '2025-12-01 09:33:03.503831', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":36,\"selectedOptionCount\":0,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('d4300276-90b7-46fd-b6d8-90546712d46e', '2025-12-01 09:58:38.255150', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'focus.lost.once', 'Candidate window lost focus', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('d4976f0a-d1d6-46cd-afbd-dc282c6c9bf2', '2026-01-29 14:15:09.841130', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('d56f963e-4aed-40f3-9487-4e91209a0079', '2025-12-01 09:53:16.308767', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('d5cfd71c-ebeb-4a1a-82d3-2c13aea42a60', '2025-12-01 09:56:05.845282', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'focus.blur', 'Exam window lost focus to another app or tab', '{\"focusLostCount\":1,\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":87.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('d6ba4e5c-abee-40f5-943d-883cf0622fcc', '2025-12-01 09:50:21.235224', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('d6baea0f-a1d2-41a0-bac7-c0e7947104ed', '2025-12-01 09:35:57.382689', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('d6edb7ad-c2c4-452d-83a5-3e75325610cd', '2025-12-01 09:42:01.995277', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('d6f79849-e0df-49d3-ab94-4b0315528329', '2025-12-01 09:44:57.396304', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('d6ff873e-f01a-4e8a-93ec-fceab8e34707', '2025-12-01 09:20:16.239879', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":0,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('d768ac66-be61-4d8c-bf3a-92317efbd452', '2026-01-29 13:57:54.800903', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('d78944cd-2b89-4c0f-a95d-266433c9b637', '2025-12-01 09:53:00.895350', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":0,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729');
INSERT INTO `attempt_telemetry_events` (`id`, `created_at`, `created_by`, `event_type`, `message`, `payload`, `severity`, `event_stage`, `suspicious`, `attempt_id`) VALUES
('d7beff1d-c52b-4ee6-b246-a702cd84c29a', '2026-01-29 13:39:44.314664', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('d88798bb-a6ef-4986-ac7a-e377c0ac65ee', '2025-12-01 09:58:15.890092', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('d936fb43-9541-4fa9-9c75-fa03e0b812bf', '2025-12-01 09:52:15.899913', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('d9dac219-c383-49e5-b235-13deba00e85c', '2026-01-29 13:59:24.800566', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":26,\"selectedOptionCount\":1,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('da046e57-d6df-4b19-bdea-1c6193165860', '2025-12-01 09:17:51.439752', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":17,\"selectedOptionCount\":1,\"answerProgressRatio\":42.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('da55b3e7-3665-43bb-a2de-78837b7ebc8c', '2025-12-01 09:50:38.710637', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('da857593-dd81-408c-8248-9e1f80cf8ce3', '2025-12-01 09:11:06.511186', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('dafd437c-afd8-45d1-8875-3ed051a74284', '2026-01-29 14:00:37.096032', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('db19a063-0f48-4038-abcb-fe5110c15288', '2025-12-01 10:10:15.083559', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.5,\"rtt\":400,\"questionDisplayOrder\":39,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('db502ffd-ca81-4594-8fdd-e8b0126fa70b', '2025-12-01 09:43:15.877212', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('dc6ff630-864d-4931-ad46-e3e77abd45ec', '2026-01-29 14:00:37.096022', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":28,\"selectedOptionCount\":0,\"answerProgressRatio\":67.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('dd0a40dc-ec49-48f5-ba32-1702e436db16', '2025-12-01 09:36:30.885704', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('dd0e2723-8696-4561-8e2a-8add48de3291', '2026-01-29 14:11:41.528445', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":8,\"rtt\":250,\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('dd2538eb-86e1-42be-80e4-3e8a8cba684d', '2026-01-29 13:36:09.802894', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":9,\"selectedOptionCount\":0,\"answerProgressRatio\":20}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('dd2d3a54-99fd-4251-a750-cbe05bc21611', '2025-12-01 09:38:18.529493', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":2,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('ddb05145-4e6a-4c81-a5ff-4a36831c9212', '2026-01-29 13:06:11.252484', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('de3fb28a-a951-42da-87f6-4b62a0be1c05', '2025-12-01 10:00:06.243836', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('de466e56-1dbc-4a27-a974-5d7bead98153', '2025-12-01 09:41:00.877563', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":22,\"selectedOptionCount\":0,\"answerProgressRatio\":52.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('de4ced81-c42a-4785-8980-fa7c537f8904', '2025-12-01 09:16:34.351993', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":2,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('df55ea01-eaef-4771-9376-cf46730557d5', '2025-12-01 09:24:06.233435', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('e0109b0d-3190-4f7b-b985-c5e9f392a68c', '2026-01-29 14:17:24.813185', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('e036df8b-02cf-49e7-ad8c-759be79bcbd1', '2026-01-29 13:42:09.826734', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":2,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('e072ff33-4386-443e-b22b-867a5d2ce484', '2025-12-01 09:29:51.479101', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('e08423e0-c26b-45df-b1fc-20504dcc1603', '2026-01-29 13:30:09.762716', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":2,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('e0aa6a9d-1708-4d48-86a6-a3cb95a8cf25', '2026-01-29 14:16:39.793266', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('e0b45aac-2d69-41bb-a447-eeb594627177', '2026-01-29 14:04:32.498932', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.35,\"rtt\":200,\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('e0db4a7a-0592-4289-b3af-ceee744c25d1', '2026-01-29 12:53:21.321535', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":1,\"answerProgressRatio\":67.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('e0f0613d-d8a6-4a09-affc-55adcb3f9d54', '2025-12-01 10:10:31.334472', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('e12188d9-1df7-4b9c-936b-0158afc3eca7', '2026-01-29 13:15:51.323326', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('e193ee68-cb15-4197-abaf-5d3f1acdfdd1', '2025-12-01 09:51:30.893799', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":0,\"answerProgressRatio\":75}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('e270c4a2-de32-4c4e-8285-247798e21a2e', '2025-12-01 09:38:45.892621', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('e2884235-1dd5-4e9d-b19b-b9a7bd3381f9', '2025-12-01 09:27:19.572080', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":250,\"questionDisplayOrder\":12,\"selectedOptionCount\":0,\"answerProgressRatio\":27.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('e3122441-4445-4b2b-9418-66eae6853784', '2026-01-29 14:04:01.080087', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('e32143f8-639b-43d2-be8f-c894fec54926', '2026-01-29 14:01:18.632254', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":9,\"selectedOptionCount\":0,\"answerProgressRatio\":20}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('e32dd1df-22a9-4fa8-9bee-ac92aecbf132', '2025-12-01 09:30:30.874578', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('e395ee1b-11a9-40cd-8e20-fbce78786ace', '2025-12-01 09:31:33.893453', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('e3b1fcab-8863-40d9-a349-1d067f1c6a01', '2025-12-01 09:15:51.230688', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.entered', 'Candidate entered the exam session', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('e4036073-c20d-4b46-a038-e9fdce364cec', '2025-12-01 09:30:42.373483', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('e4724899-d6e8-478a-a54a-c401fe6b1983', '2026-01-29 14:09:09.848902', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('e4c4f800-801f-449f-bd1d-c28bf1f31881', '2025-12-01 09:56:07.850658', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'focus.restored', 'Exam window focus restored', '{\"focusLostCount\":1,\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":87.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('e4de3e2a-39e3-4b87-b025-6daf8a5eddfa', '2025-12-01 10:04:31.328791', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('e5486f20-3bb7-40d7-90c0-81a64196688e', '2025-12-01 09:12:20.587840', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.45,\"rtt\":300,\"questionDisplayOrder\":4,\"selectedOptionCount\":1,\"answerProgressRatio\":10}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('e5814f60-2958-4499-95e0-212b6fcce9ad', '2025-12-01 09:24:46.248844', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('e59c5e0b-bee2-4214-bfdc-a205bbf861c1', '2025-12-01 09:56:05.845242', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'focus.lost.once', 'Candidate window lost focus', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":87.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('e5cfc933-5ba7-469a-9a33-f878c16e1dc1', '2025-12-01 09:59:45.896582', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('e5cfcf84-405c-46ba-a3d6-2652f812fc21', '2025-12-01 09:20:06.446845', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('e69b6827-94d8-434b-b96e-07330dd68439', '2025-12-01 09:58:07.297238', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('e6dd5e16-b3b1-4863-b050-a1247d999162', '2025-12-01 09:13:27.349727', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('e6e9484d-23d1-478f-9bd5-abb8ac2bebe2', '2025-12-01 09:36:48.508632', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":4,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('e6eb470d-bdd9-4d91-97df-4d5574dd8df6', '2026-01-29 13:59:03.613667', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":1,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('e75f9811-440a-4f7c-94da-b9acf44be61b', '2025-12-01 10:01:27.424899', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('e77661b8-222a-4fdc-868d-edc712682346', '2026-01-29 13:41:24.786925', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":1,\"answerProgressRatio\":27.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('e77eba26-ef71-43f7-8ca0-d2f23808f045', '2025-12-01 09:28:21.472604', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('e77f82d8-a127-4616-970d-054e1fa7e324', '2025-12-01 09:18:03.459879', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":11,\"selectedOptionCount\":0,\"answerProgressRatio\":25}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('e7a1d926-ec29-4c2b-ac46-91f741b2688a', '2025-12-01 09:55:31.306652', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":1,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('e7ece569-a15e-4e3d-88e4-c13b88620c91', '2026-01-29 13:16:36.320979', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":37,\"selectedOptionCount\":1,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('e86769e3-44d1-471d-92fc-10f9b87fd5ec', '2025-12-01 09:49:36.230857', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('e89bde4f-10c8-4f8a-9708-22a77c96b6e1', '2025-12-01 09:46:36.229639', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":24,\"selectedOptionCount\":0,\"answerProgressRatio\":57.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('e8f2da61-22b8-43e0-94cb-ef863dfc33c8', '2025-12-01 09:20:53.136066', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('e98888e1-8841-4548-a845-32d97dca314e', '2025-12-01 09:16:59.791150', NULL, 'attempt.started', 'Candidate emanuel.ambrosio@inapem.gov.ao started the attempt', NULL, 'INFO', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('ea1db290-bd58-44d6-a606-0bcc80638238', '2025-12-01 09:16:56.178815', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":3.9,\"rtt\":200,\"questionDisplayOrder\":7,\"selectedOptionCount\":0,\"answerProgressRatio\":15}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('ea59d4d0-170a-45e1-a2e8-789695950b15', '2025-12-01 09:29:18.486626', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":31,\"selectedOptionCount\":1,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('eaac7513-b0c0-45d0-9a6b-1d2d854a5c38', '2026-02-03 08:54:03.139497', NULL, 'attempt.started', 'Candidate gabrielmonnerat10@gmail.com started the attempt', NULL, 'INFO', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('eaba82f8-6b17-4c52-8ec8-531fd2268ffb', '2026-01-29 13:56:48.611856', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.session.ready', 'Exam player ready', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', 'INFO', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('eae286de-eea1-4c0d-a4a0-f1e7da7ed18b', '2026-01-29 14:11:30.759335', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":26,\"selectedOptionCount\":1,\"answerProgressRatio\":65}', 'NOTICE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('eb584063-f2c8-4d8e-aac2-80ff7e2a42d3', '2025-12-01 09:51:13.127367', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.progress.milestone', 'Reached 50% progress', '{\"milestone\":0.5,\"answered\":20,\"total\":40,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'INFO', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('eb73e69d-cd81-4a1a-97fc-5ce36bfc34d7', '2026-01-29 13:24:56.253138', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('ebc8b8db-b553-40c1-a099-8b03230e4c5a', '2025-12-01 09:16:51.678284', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.offline', 'Browser went offline', '{\"questionDisplayOrder\":6,\"selectedOptionCount\":1,\"answerProgressRatio\":15}', 'WARNING', NULL, b'1', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('ec44dfb5-603b-48cd-a2a4-50394aa56539', '2025-12-01 09:37:15.896405', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":1,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('ec634a0e-7136-4b23-af7c-9a1e5f848f41', '2025-12-01 10:05:16.318571', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":1,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('ec8e2cc6-d86a-4a38-bdc5-e78148a84797', '2026-01-29 13:12:09.854095', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.blur', 'Exam window lost focus to another app or tab', '{\"focusLostCount\":7,\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":52.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('ec90e1a1-0876-412a-87d2-9d88d6a582a5', '2025-12-01 09:41:16.278616', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('ed35c200-a62f-4746-a249-999d136a8f40', '2026-02-03 09:02:54.913291', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":5.6,\"rtt\":250,\"questionDisplayOrder\":20,\"selectedOptionCount\":1,\"answerProgressRatio\":50}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('ed448004-7f0f-4753-9bbe-3b1c413816d9', '2025-12-01 09:58:31.317156', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('ed499d8f-aa3a-4cd4-82a2-461d09cccaf5', '2025-12-01 09:58:38.938631', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'exam.focus_warning.displayed', 'Candidate warned about exam window losing focus', '{\"reason\":\"focus\",\"focusLostCount\":1,\"triggeredBy\":\"blur\",\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'WARNING', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('ed4f5c25-07ca-497c-bcbb-401f36de3591', '2025-12-01 10:08:16.326862', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":36,\"selectedOptionCount\":0,\"answerProgressRatio\":87.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('ed5d5921-7d72-4d3b-9033-f82bca95b056', '2025-12-01 09:51:28.830100', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":0.8,\"rtt\":250,\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('ed7ee9cd-bc37-48b6-84c6-9779a3261145', '2026-01-29 12:54:34.974876', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'focus.blur', 'Exam window lost focus to another app or tab', '{\"focusLostCount\":2,\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'NOTICE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('edb11f0d-7362-4b9f-8fa7-3aed0fb6cced', '2025-12-01 09:53:57.405093', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('edf2334c-f18b-467f-8cc8-9ba73b469d34', '2025-12-01 10:04:27.426670', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('ee395c36-e932-4e23-8cb6-eb9724088622', '2025-12-01 09:59:00.898904', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":39,\"selectedOptionCount\":0,\"answerProgressRatio\":95}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('ee43f42e-9ec0-43c9-9de4-ae05a2381c79', '2025-12-01 10:00:18.391495', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('ee91b6b4-a1e1-40e2-8af2-d80a3d5b1e3a', '2026-01-29 13:27:22.846827', NULL, 'attempt.graded.passed', 'Attempt graded with 85.0% (required 60.0%)', NULL, 'INFO', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('eedd650e-43ec-4b35-9505-8e15d3a763fd', '2025-12-01 09:23:19.135083', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('f00ba34d-6ad5-45ef-af88-bb2258227c0e', '2025-12-01 09:13:59.794909', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('f039f0a4-a230-4cfc-9e2f-7b8bac041179', '2025-12-01 09:44:21.233644', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":23,\"selectedOptionCount\":0,\"answerProgressRatio\":55}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('f04dff55-7fef-4d16-bb5b-e3e59a0f7fd6', '2025-12-01 09:27:30.388899', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":28,\"selectedOptionCount\":1,\"answerProgressRatio\":70}', 'NOTICE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('f052902e-52ac-43db-a26a-c31d6365550c', '2025-12-01 09:49:31.310792', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('f0b606c0-788b-409c-8a1f-07169256b02c', '2025-12-01 10:08:11.865086', NULL, 'attempt.submitted', 'Attempt submitted by candidate emanuel.ambrosio@inapem.gov.ao', NULL, 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('f0fccc0b-0168-4ab1-b89d-aa90a472670c', '2026-01-29 13:27:10.542342', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('f125bd09-c748-48cb-9ac0-f07208306645', '2026-01-29 13:39:09.807655', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":10,\"selectedOptionCount\":0,\"answerProgressRatio\":22.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('f128279a-ae24-4c9b-bba7-ab6cf8553eae', '2026-02-03 09:05:19.675865', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":26,\"selectedOptionCount\":0,\"answerProgressRatio\":62.5}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('f16a123b-4fb2-43fe-8a63-6f29f6261e7a', '2025-12-01 10:03:52.088262', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('f193446c-cf4b-4d6e-a207-3f7d605e424a', '2025-12-01 09:51:56.630621', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.progress.milestone', 'Reached 75% progress', '{\"milestone\":0.75,\"answered\":30,\"total\":40,\"questionDisplayOrder\":30,\"selectedOptionCount\":1,\"answerProgressRatio\":75}', 'INFO', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('f1b704ed-d472-4b1f-a0d1-6bee77ea3821', '2026-01-29 13:17:14.469768', NULL, 'attempt.submitted', 'Attempt submitted by candidate ebenezervilola@gmail.com', NULL, 'NOTICE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('f1f54969-465f-4120-8073-bae374216a07', '2026-02-03 09:03:04.421761', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('f2639acd-d981-4ed6-8877-972055569a31', '2025-12-01 09:18:36.446809', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":8.85,\"rtt\":250,\"questionDisplayOrder\":18,\"selectedOptionCount\":0,\"answerProgressRatio\":42.5}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('f27861f6-4b56-4e17-83a0-adc6055dc01a', '2025-12-01 09:37:27.079294', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.35,\"rtt\":400,\"questionDisplayOrder\":20,\"selectedOptionCount\":0,\"answerProgressRatio\":47.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('f296b21b-3bcc-4c30-82e2-275fbebf49de', '2026-01-29 13:33:54.842176', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('f2a3637a-513d-483d-9002-284f9059c177', '2025-12-01 10:07:07.927387', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('f2ada011-e5f7-4594-a3c3-288f20d5db5e', '2025-12-01 09:24:03.868941', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('f2c520a3-75a1-4bee-97c7-53b12daef101', '2025-12-01 09:26:18.469327', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":0,\"answerProgressRatio\":60}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('f32e060a-ad37-44b3-a82f-d6e3ecdb0ba8', '2025-12-01 09:19:34.261277', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('f378d050-0c10-41a1-9c6d-dbb1a4a69598', '2026-01-29 12:45:19.427168', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('f388a98d-bedf-4676-96b9-5012250f65b0', '2025-12-01 09:21:13.890852', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('f3ff2c87-bf0e-4642-ad74-6feeaf463c9c', '2025-12-01 09:56:00.891155', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":35,\"selectedOptionCount\":0,\"answerProgressRatio\":85}', 'TRACE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('f44cd2d9-2d45-4da2-9953-7c43abc8b87c', '2026-01-29 14:05:02.398109', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'network.change', 'Network quality changed', '{\"effectiveType\":\"3g\",\"downlink\":1.25,\"rtt\":250,\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'NOTICE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('f44f6be7-0619-42f3-862f-d2b0ff198927', '2025-12-01 10:03:46.322890', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":0,\"answerProgressRatio\":77.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('f4623fe4-2583-4d55-ad17-226cf1b36ec4', '2026-01-29 14:12:33.620375', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":27,\"selectedOptionCount\":0,\"answerProgressRatio\":65}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('f51f0adf-4425-4709-baf5-1df35e3351df', '2025-12-01 09:37:21.490712', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":2,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('f5774c21-6caa-46a6-9de3-2077aba1bd47', '2025-12-01 09:58:36.224395', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":0,\"answerProgressRatio\":82.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('f5ae25dd-4751-4b2c-a772-4d9c7489873f', '2026-01-29 12:54:34.217388', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'exam.focus_warning.displayed', 'Candidate warned about exam window losing focus', '{\"reason\":\"focus\",\"focusLostCount\":1,\"triggeredBy\":\"blur\",\"questionDisplayOrder\":1,\"selectedOptionCount\":1,\"answerProgressRatio\":2.5}', 'WARNING', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('f5c8b09a-93c0-4554-8601-92d985c36cdf', '2026-01-29 14:08:03.612297', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('f5d8d4ea-9892-432f-bcf8-62b5dd954a82', '2025-12-01 09:51:46.306720', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('f5e63c55-9836-4c52-a6c0-80b359e8a672', '2025-12-01 09:24:10.520818', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'attempt.progress.milestone', 'Reached 25% progress', '{\"milestone\":0.25,\"answered\":10,\"total\":40,\"questionDisplayOrder\":10,\"selectedOptionCount\":1,\"answerProgressRatio\":25}', 'INFO', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('f6737b78-dd01-4798-84f9-4d8eb5149aef', '2025-12-01 09:16:27.370733', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('f6c2224f-7229-4061-b262-709ac3a5b6d0', '2025-12-01 09:38:57.384959', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('f6dabb51-f0af-45a5-a37c-7b7042b9c6f4', '2026-01-29 12:57:31.580666', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'exam.focus_warning.displayed', 'Candidate warned about exam window losing focus', '{\"reason\":\"focus\",\"focusLostCount\":6,\"triggeredBy\":\"hidden\",\"questionDisplayOrder\":3,\"selectedOptionCount\":0,\"answerProgressRatio\":5}', 'WARNING', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('f6dd2fcc-825b-49a0-a908-aa624a8ac682', '2026-02-03 08:54:49.402162', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":0,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('f6e65813-9a95-469c-868e-99f50e064f52', '2025-12-01 09:12:20.587842', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.45,\"rtt\":300,\"questionDisplayOrder\":4,\"selectedOptionCount\":1,\"answerProgressRatio\":10}', 'NOTICE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('f7260c56-94e5-40fb-a258-cc954d80faa1', '2026-02-03 09:00:49.333198', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":15,\"selectedOptionCount\":0,\"answerProgressRatio\":35}', 'TRACE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('f735de10-26f3-496e-8806-8d96a9c3abec', '2026-01-29 13:57:09.821902', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('f7858227-ffb6-43c1-a7b1-8b26e0bf78b0', '2025-12-01 09:18:01.238692', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":2,\"selectedOptionCount\":0,\"answerProgressRatio\":2.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('f78facae-98f8-4183-91f9-5185b80cb407', '2025-12-01 09:31:22.833918', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":0.8,\"rtt\":600,\"questionDisplayOrder\":16,\"selectedOptionCount\":0,\"answerProgressRatio\":37.5}', 'NOTICE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('f7f93f91-81d9-4032-ac98-860942b160f6', '2025-12-01 09:51:03.531547', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":34,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('f82c943b-92e3-4a77-b406-980ebef5a6fd', '2025-12-01 09:45:03.519769', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('f8ed29ba-ddaa-47f1-a4c3-1e8cb76fcc00', '2025-12-01 09:38:16.275527', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":14,\"selectedOptionCount\":0,\"answerProgressRatio\":32.5}', 'TRACE', NULL, b'0', '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2'),
('f9205afe-8c33-473c-b6be-ffe976dac6b5', '2026-01-29 12:54:51.304106', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":30,\"selectedOptionCount\":0,\"answerProgressRatio\":72.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('f9a75bb7-0e74-46be-a8a9-8a7bbbb5993f', '2026-01-29 12:41:21.332479', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":5,\"selectedOptionCount\":0,\"answerProgressRatio\":10}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448'),
('fac1f519-5226-40d5-a5cc-568102bd77e1', '2026-01-29 13:21:11.252747', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":32,\"selectedOptionCount\":1,\"answerProgressRatio\":80}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('fad3bbc3-eba6-4526-a7e3-8c97e696eabb', '2026-01-29 14:20:48.630947', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'TRACE', NULL, b'0', 'b58fe0f3-8b09-4ba8-b03f-49953a033abf'),
('fb0b925e-ba8c-4e28-a650-fd4abbd54cf8', '2025-12-01 09:50:18.695657', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":33,\"selectedOptionCount\":2,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776'),
('fb70b793-da38-4bc5-9c8a-4428e966812a', '2026-01-29 13:27:54.788673', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":3,\"selectedOptionCount\":2,\"answerProgressRatio\":7.5}', 'TRACE', NULL, b'0', '21505ce5-e9ce-4336-9eee-5b92ec2710ed'),
('fbbbce5f-c5be-4d50-9ac4-575da0d0b5de', '2025-12-01 09:23:12.363454', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":6,\"selectedOptionCount\":0,\"answerProgressRatio\":12.5}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('fc90ab9f-3df8-43f9-abdf-68e54219c8e4', '2025-12-01 09:58:27.417905', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":37,\"selectedOptionCount\":0,\"answerProgressRatio\":90}', 'TRACE', NULL, b'0', '38bf5453-629e-40d8-987e-fa7540d2e64a'),
('fc99e936-9847-4cc2-9f0e-4671c1b7d0e5', '2025-12-01 09:42:51.226932', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":21,\"selectedOptionCount\":0,\"answerProgressRatio\":50}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('fcba3505-5418-4f54-830a-eeac4991b8ab', '2026-02-03 09:04:21.032272', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":24,\"selectedOptionCount\":1,\"answerProgressRatio\":60}', 'NOTICE', NULL, b'0', 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e'),
('fd0e2e90-3d0a-42a6-8623-80a0072e290c', '2025-12-01 09:59:38.181782', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":250,\"questionDisplayOrder\":40,\"selectedOptionCount\":0,\"answerProgressRatio\":97.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('fe5d153c-5507-4c10-8a1a-3487e7bff887', '2026-01-29 13:10:41.252858', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":19,\"selectedOptionCount\":0,\"answerProgressRatio\":45}', 'TRACE', NULL, b'0', '50bc96cd-df6c-4958-bd12-f26801ddaed6'),
('fe78fb35-91d4-4938-8a0d-af4f994f8b27', '2025-12-01 09:23:21.224340', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":8,\"selectedOptionCount\":0,\"answerProgressRatio\":17.5}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('feb026fc-3a4e-422d-a812-f0dfa9ec8f37', '2025-12-01 09:32:06.502121', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":12,\"selectedOptionCount\":1,\"answerProgressRatio\":100}', 'TRACE', NULL, b'0', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93'),
('fef056c0-3b92-4a13-8952-0bc72e8db974', '2025-12-01 09:56:26.295696', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'network.change', 'Network quality changed', '{\"effectiveType\":\"4g\",\"downlink\":1.35,\"rtt\":300,\"questionDisplayOrder\":35,\"selectedOptionCount\":1,\"answerProgressRatio\":87.5}', 'NOTICE', NULL, b'0', '18e46b1d-73c1-4f92-b33a-7754c7fff729'),
('ff3f55c9-38f5-41bf-a350-274f9f39ce87', '2025-12-01 09:29:21.237310', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":13,\"selectedOptionCount\":0,\"answerProgressRatio\":30}', 'TRACE', NULL, b'0', '2f37ca61-cdcd-4cdd-b494-3d8825e24827'),
('ffb456fc-45bf-472e-89c7-bf7fe395eae1', '2026-01-29 12:51:51.340498', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'attempt.heartbeat', 'Periodic progress heartbeat', '{\"questionDisplayOrder\":25,\"selectedOptionCount\":1,\"answerProgressRatio\":62.5}', 'TRACE', NULL, b'0', 'f908d06f-3a8d-42fa-bb7e-6af08a530448');

-- --------------------------------------------------------

--
-- Estrutura para tabela `attempt_telemetry_snapshots`
--

CREATE TABLE `attempt_telemetry_snapshots` (
  `attempt_id` varchar(36) NOT NULL,
  `active_question_ref` varchar(64) DEFAULT NULL,
  `answered_count` int(11) DEFAULT NULL,
  `attempt_type` varchar(32) DEFAULT NULL,
  `certification_code` varchar(50) DEFAULT NULL,
  `certification_id` varchar(36) DEFAULT NULL,
  `certification_title` varchar(180) DEFAULT NULL,
  `client_fingerprint` varchar(500) DEFAULT NULL,
  `completed_at` datetime(6) DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `duration_seconds` int(11) DEFAULT NULL,
  `expires_at` datetime(6) DEFAULT NULL,
  `flagged_count` int(11) DEFAULT NULL,
  `focus_lost_count` int(11) DEFAULT NULL,
  `last_event_at` datetime(6) DEFAULT NULL,
  `last_event_message` varchar(500) DEFAULT NULL,
  `last_event_severity` varchar(32) DEFAULT NULL,
  `last_event_type` varchar(100) DEFAULT NULL,
  `last_ip` varchar(100) DEFAULT NULL,
  `multiple_tab_count` int(11) DEFAULT NULL,
  `network_quality` varchar(40) DEFAULT NULL,
  `passed` bit(1) DEFAULT NULL,
  `passing_score` double DEFAULT NULL,
  `progress_percent` double DEFAULT NULL,
  `question_count` int(11) DEFAULT NULL,
  `remaining_seconds` int(11) DEFAULT NULL,
  `score` double DEFAULT NULL,
  `started_at` datetime(6) DEFAULT NULL,
  `status` varchar(32) NOT NULL,
  `submitted_at` datetime(6) DEFAULT NULL,
  `suspicious_count` int(11) DEFAULT NULL,
  `suspicious_notes` varchar(1000) DEFAULT NULL,
  `updated_at` datetime(6) NOT NULL,
  `user_email` varchar(180) DEFAULT NULL,
  `user_id` varchar(36) NOT NULL,
  `user_name` varchar(180) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `attempt_telemetry_snapshots`
--

INSERT INTO `attempt_telemetry_snapshots` (`attempt_id`, `active_question_ref`, `answered_count`, `attempt_type`, `certification_code`, `certification_id`, `certification_title`, `client_fingerprint`, `completed_at`, `created_at`, `duration_seconds`, `expires_at`, `flagged_count`, `focus_lost_count`, `last_event_at`, `last_event_message`, `last_event_severity`, `last_event_type`, `last_ip`, `multiple_tab_count`, `network_quality`, `passed`, `passing_score`, `progress_percent`, `question_count`, `remaining_seconds`, `score`, `started_at`, `status`, `submitted_at`, `suspicious_count`, `suspicious_notes`, `updated_at`, `user_email`, `user_id`, `user_name`) VALUES
('18e46b1d-73c1-4f92-b33a-7754c7fff729', 'cb648957-ca7a-429e-868d-0658ef66302a', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2025-12-01 10:08:11.863528', '2025-12-01 09:16:59.792443', 3072, '2025-12-01 10:16:59.788700', 0, 2, '2025-12-01 10:08:11.913176', 'Attempt graded with 75.0% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '3G 1.4Mbps', b'1', 60, 100, 40, 0, 75, '2025-12-01 09:16:59.788700', 'GRADED', '2025-12-01 10:08:11.863528', 0, NULL, '2025-12-01 10:08:11.913176', 'emanuel.ambrosio@inapem.gov.ao', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'Emanuel Aldires Francisco Ambrósio'),
('1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'f15a4882-b919-42a0-9844-c0deb508677f', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2025-12-01 09:38:50.348224', '2025-12-01 09:11:05.696075', 1664, '2025-12-01 10:11:05.677485', 0, 0, '2025-12-01 09:38:50.489726', 'Attempt graded with 90.0% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '4G 8.8Mbps', b'1', 60, 100, 40, 0, 90, '2025-12-01 09:11:05.677485', 'GRADED', '2025-12-01 09:38:50.348224', 0, NULL, '2025-12-01 09:38:50.489726', 'ricardo.silva@inapem.gov.ao', 'a2433ade-7a34-48ad-a98f-76b47c957d65', 'Ricardo da Silva'),
('21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'af9fca32-8a6c-42c6-8e11-495819907304', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2026-01-29 14:17:29.491259', '2026-01-29 13:25:38.875322', 3110, '2026-01-29 14:25:38.867354', 0, 0, '2026-01-29 14:17:29.579909', 'Attempt graded with 77.5% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '3G 1.3Mbps', b'1', 60, 100, 40, 0, 77.5, '2026-01-29 13:25:38.867354', 'GRADED', '2026-01-29 14:17:29.491259', 0, NULL, '2026-01-29 14:17:29.579909', 'felixjulio242@gmail.com', '06be9887-b114-46d9-81c5-e5f9bf79dc50', 'Júlio Correia Félix'),
('2f37ca61-cdcd-4cdd-b494-3d8825e24827', '47f9862f-2b1d-4411-9d00-fc35cb61a090', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2025-12-01 10:08:27.676197', '2025-12-01 09:15:50.502687', 3157, '2025-12-01 10:15:50.496163', 0, 0, '2025-12-01 10:08:27.739514', 'Attempt graded with 90.0% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '4G 0.1Mbps', b'1', 60, 100, 40, 0, 90, '2025-12-01 09:15:50.496163', 'GRADED', '2025-12-01 10:08:27.676197', 0, NULL, '2025-12-01 10:08:27.739514', 'adilson.moniz@inapem.gov.ao', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', 'Adilson Capitango Viegas Moniz'),
('38bf5453-629e-40d8-987e-fa7540d2e64a', '1a86083c-5a3a-455b-a533-724c548fcb14', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2025-12-01 10:05:14.074278', '2025-12-01 09:12:41.153654', 3152, '2025-12-01 10:12:41.145989', 0, 0, '2025-12-01 10:05:14.161963', 'Attempt graded with 90.0% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '4G 0.8Mbps', b'1', 60, 100, 40, 0, 90, '2025-12-01 09:12:41.145989', 'GRADED', '2025-12-01 10:05:14.074278', 0, NULL, '2025-12-01 10:05:14.161963', 'gisela.moreira@inapem.gov.ao', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', 'Gisela Lukanda Fastudo de Castro Moreira'),
('50bc96cd-df6c-4958-bd12-f26801ddaed6', 'ae7b519c-9ec5-4283-9ea6-e9ed15bab489', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2026-01-29 13:27:22.779138', '2026-01-29 12:54:09.892609', 1992, '2026-01-29 13:54:09.880484', 0, 8, '2026-01-29 13:27:22.846827', 'Attempt graded with 85.0% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '4G 10.0Mbps', b'1', 60, 100, 40, 0, 85, '2026-01-29 12:54:09.880484', 'GRADED', '2026-01-29 13:27:22.779138', 0, NULL, '2026-01-29 13:27:22.846827', 'edvaldocruzpires@gmail.com', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'Edvaldo A. Cruz Pires'),
('6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '30c0e062-b8a1-45b7-97da-a0b0883da0b6', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2025-12-01 10:11:52.092102', '2025-12-01 09:16:30.393496', 3321, '2025-12-01 10:16:30.388764', 0, 1, '2025-12-01 10:11:52.166907', 'Attempt graded with 87.5% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '3G 1.5Mbps', b'1', 60, 100, 40, 0, 87.5, '2025-12-01 09:16:30.388764', 'GRADED', '2025-12-01 10:11:52.092102', 0, NULL, '2025-12-01 10:11:52.166907', 'alexandre.panzo.manuel@hotmail.com', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', 'Alexandre Afonso Panzo Manuel'),
('a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '7ba6cf68-f7e8-4b2c-a21a-a74b1705fe7a', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2025-12-01 09:52:32.414035', '2025-12-01 09:13:31.874166', 2340, '2025-12-01 10:13:31.870121', 0, 0, '2025-12-01 09:52:32.508652', 'Attempt graded with 90.0% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '3G 1.4Mbps', b'1', 60, 100, 40, 0, 90, '2025-12-01 09:13:31.870121', 'GRADED', '2025-12-01 09:52:32.414035', 0, NULL, '2025-12-01 09:52:32.508652', 'lidiaica76@gmail.com', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', 'Lídia dos Prazeres Bequengue Dias Cadete Ica'),
('b58fe0f3-8b09-4ba8-b03f-49953a033abf', '1fcd792a-dd73-4af2-9d2b-130c01711399', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2026-01-29 14:21:25.603941', '2026-01-29 13:56:47.744564', 1477, '2026-01-29 14:56:47.736458', 0, 0, '2026-01-29 14:21:25.662305', 'Attempt graded with 80.0% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '4G 8.0Mbps', b'1', 60, 100, 40, 0, 80, '2026-01-29 13:56:47.736458', 'GRADED', '2026-01-29 14:21:25.603941', 0, NULL, '2026-01-29 14:21:25.662305', 'lucianalfred60@gmail.com', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', 'Luciano Cambing Alfredo'),
('c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '2083752f-003a-48c9-b039-db01f87546df', 40, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"resumed\":false,\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2026-02-03 09:13:24.373049', '2026-02-03 08:54:03.141883', 1161, '2026-02-03 09:54:03.132976', 0, 0, '2026-02-03 09:13:24.445014', 'Attempt graded with 85.0% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '3G 1.4Mbps', b'1', 60, 100, 40, 0, 85, '2026-02-03 08:54:03.132976', 'GRADED', '2026-02-03 09:13:24.373049', 0, NULL, '2026-02-03 09:13:24.445014', 'gabrielmonnerat10@gmail.com', '56d52abf-8247-4799-b6b6-106dcb83d35f', 'Gabriel Bernardes Monnerat'),
('f908d06f-3a8d-42fa-bb7e-6af08a530448', 'aa890fed-5ef3-4ccc-b59f-b4a151c6e2a5', 39, 'OFFICIAL', 'CI-PMO', '85c04523-b855-452b-9114-6a17aefbeb8a', 'Certified Initiated in PMO', '{\"questionDisplayOrder\":1,\"selectedOptionCount\":0,\"answerProgressRatio\":0}', '2026-01-29 13:17:14.467780', '2026-01-29 12:38:20.412783', 2334, '2026-01-29 13:38:20.391491', 0, 2, '2026-01-29 13:17:14.562950', 'Attempt graded with 97.4% (required 60.0%)', 'INFO', 'attempt.graded.passed', '10.0.0.2', 0, '4G 10.0Mbps', b'1', 60, 97.5, 40, 0, 97.43589743589743, '2026-01-29 12:38:20.391491', 'GRADED', '2026-01-29 13:17:14.467780', 0, NULL, '2026-01-29 13:17:14.562950', 'ebenezervilola@gmail.com', '6b488e7c-941c-4d00-bbfc-0899064e837e', 'Ebenézer Vilola Cangondo');

-- --------------------------------------------------------

--
-- Estrutura para tabela `authors`
--

CREATE TABLE `authors` (
  `id` varchar(255) NOT NULL,
  `avatar` varchar(500) DEFAULT NULL,
  `bio` text DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `name` varchar(200) NOT NULL,
  `role` varchar(300) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `certificates`
--

CREATE TABLE `certificates` (
  `id` varchar(255) NOT NULL,
  `asset_version` bigint(20) DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `expire_date` date NOT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  `issue_date` date NOT NULL,
  `issued_by` varchar(64) DEFAULT NULL,
  `metadata` varchar(2000) DEFAULT NULL,
  `pdf_path` varchar(255) DEFAULT NULL,
  `pdf_url` varchar(255) DEFAULT NULL,
  `preview_path` varchar(255) DEFAULT NULL,
  `revocation_reason` varchar(500) DEFAULT NULL,
  `revoked_at` datetime(6) DEFAULT NULL,
  `revoked_by` varchar(64) DEFAULT NULL,
  `serial_number` varchar(50) NOT NULL,
  `status` enum('ACTIVE','EXPIRED','REVOKED','SUSPENDED') NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `verification_code` varchar(50) NOT NULL,
  `version` bigint(20) DEFAULT NULL,
  `attempt_id` varchar(255) DEFAULT NULL,
  `certification_id` varchar(255) NOT NULL,
  `template_id` varchar(255) DEFAULT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `certificates`
--

INSERT INTO `certificates` (`id`, `asset_version`, `created_at`, `expire_date`, `image_url`, `issue_date`, `issued_by`, `metadata`, `pdf_path`, `pdf_url`, `preview_path`, `revocation_reason`, `revoked_at`, `revoked_by`, `serial_number`, `status`, `updated_at`, `verification_code`, `version`, `attempt_id`, `certification_id`, `template_id`, `user_id`) VALUES
('0856e080-a1ea-4100-b2fb-f2a0276dbf65', 1, '2026-01-29 14:21:25.657416', '2029-01-29', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/0856e080-a1ea-4100-b2fb-f2a0276dbf65/CI-PMO-2026-BC6D5A04-d44b01fb-1882-45e8-811f-04d430f11172.png', '2026-01-29', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/0856e080-a1ea-4100-b2fb-f2a0276dbf65/CI-PMO-2026-BC6D5A04-d44b01fb-1882-45e8-811f-04d430f11172.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/0856e080-a1ea-4100-b2fb-f2a0276dbf65/CI-PMO-2026-BC6D5A04-d44b01fb-1882-45e8-811f-04d430f11172.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/0856e080-a1ea-4100-b2fb-f2a0276dbf65/CI-PMO-2026-BC6D5A04-d44b01fb-1882-45e8-811f-04d430f11172.png', NULL, NULL, NULL, 'CI-PMO-2026-BC6D5A04', 'ACTIVE', '2026-01-29 14:21:31.445461', '9290DBFBFD7F', 1, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('0ca06605-728a-4e5a-b665-b27c69af57e4', 1, '2025-12-01 09:52:32.496817', '2028-12-01', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/0ca06605-728a-4e5a-b665-b27c69af57e4/CI-PMO-2025-197B1774-94dc9e9e-4d7f-4131-aa89-261d0383cf19.png', '2025-12-01', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/0ca06605-728a-4e5a-b665-b27c69af57e4/CI-PMO-2025-197B1774-94dc9e9e-4d7f-4131-aa89-261d0383cf19.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/0ca06605-728a-4e5a-b665-b27c69af57e4/CI-PMO-2025-197B1774-94dc9e9e-4d7f-4131-aa89-261d0383cf19.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/0ca06605-728a-4e5a-b665-b27c69af57e4/CI-PMO-2025-197B1774-94dc9e9e-4d7f-4131-aa89-261d0383cf19.png', NULL, NULL, NULL, 'CI-PMO-2025-197B1774', 'ACTIVE', '2025-12-01 09:52:38.984190', '9809FE2B17FE', 1, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', 'a8c35c26-3c42-4fff-8342-4f9516676fbf'),
('243aa313-91fa-44c1-bef3-a92c32d90cdb', 2, '2025-11-16 20:47:29.573411', '2028-11-16', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/243aa313-91fa-44c1-bef3-a92c32d90cdb/CI-PMO-2025-3017F357-a4f8503a-0be8-4238-842d-d5c815dcfc73.png', '2025-11-16', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/243aa313-91fa-44c1-bef3-a92c32d90cdb/CI-PMO-2025-3017F357-a4f8503a-0be8-4238-842d-d5c815dcfc73.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/243aa313-91fa-44c1-bef3-a92c32d90cdb/CI-PMO-2025-3017F357-a4f8503a-0be8-4238-842d-d5c815dcfc73.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/243aa313-91fa-44c1-bef3-a92c32d90cdb/CI-PMO-2025-3017F357-a4f8503a-0be8-4238-842d-d5c815dcfc73.png', NULL, NULL, NULL, 'CI-PMO-2025-3017F357', 'ACTIVE', '2025-11-18 08:51:28.405808', 'F5E0253FDB9B', 2, 'fca85377-56c2-40b0-a61c-010ab4d02943', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('29ee6ca9-d45a-4087-9426-4689fcffa701', 1, '2025-12-01 10:11:52.159796', '2028-12-01', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/29ee6ca9-d45a-4087-9426-4689fcffa701/CI-PMO-2025-9F6859B5-9dc42d38-1138-4ad5-a5c0-f61f5c1c5b54.png', '2025-12-01', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/29ee6ca9-d45a-4087-9426-4689fcffa701/CI-PMO-2025-9F6859B5-9dc42d38-1138-4ad5-a5c0-f61f5c1c5b54.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/29ee6ca9-d45a-4087-9426-4689fcffa701/CI-PMO-2025-9F6859B5-9dc42d38-1138-4ad5-a5c0-f61f5c1c5b54.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/29ee6ca9-d45a-4087-9426-4689fcffa701/CI-PMO-2025-9F6859B5-9dc42d38-1138-4ad5-a5c0-f61f5c1c5b54.png', NULL, NULL, NULL, 'CI-PMO-2025-9F6859B5', 'ACTIVE', '2025-12-01 10:11:58.429923', '8822F7430939', 1, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('454867a4-6314-4d2a-ac2c-ddda2bc45c61', 1, '2025-12-01 10:08:11.909916', '2028-12-01', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/454867a4-6314-4d2a-ac2c-ddda2bc45c61/CI-PMO-2025-E457799D-fbd7d6fa-9690-4214-94a3-91ab425d9997.png', '2025-12-01', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/454867a4-6314-4d2a-ac2c-ddda2bc45c61/CI-PMO-2025-E457799D-fbd7d6fa-9690-4214-94a3-91ab425d9997.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/454867a4-6314-4d2a-ac2c-ddda2bc45c61/CI-PMO-2025-E457799D-fbd7d6fa-9690-4214-94a3-91ab425d9997.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/454867a4-6314-4d2a-ac2c-ddda2bc45c61/CI-PMO-2025-E457799D-fbd7d6fa-9690-4214-94a3-91ab425d9997.png', NULL, NULL, NULL, 'CI-PMO-2025-E457799D', 'ACTIVE', '2025-12-01 10:08:17.583834', 'B846C6B2D16C', 1, '18e46b1d-73c1-4f92-b33a-7754c7fff729', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('713846c7-7bf6-410e-bd7c-e9b700ca529e', 1, '2026-01-29 14:17:29.574128', '2029-01-29', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/713846c7-7bf6-410e-bd7c-e9b700ca529e/CI-PMO-2026-50C3DC6A-67ee96b0-f468-4e42-9bd4-fbb834629017.png', '2026-01-29', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/713846c7-7bf6-410e-bd7c-e9b700ca529e/CI-PMO-2026-50C3DC6A-67ee96b0-f468-4e42-9bd4-fbb834629017.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/713846c7-7bf6-410e-bd7c-e9b700ca529e/CI-PMO-2026-50C3DC6A-67ee96b0-f468-4e42-9bd4-fbb834629017.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/713846c7-7bf6-410e-bd7c-e9b700ca529e/CI-PMO-2026-50C3DC6A-67ee96b0-f468-4e42-9bd4-fbb834629017.png', NULL, NULL, NULL, 'CI-PMO-2026-50C3DC6A', 'ACTIVE', '2026-01-29 14:17:35.350082', 'FE686C0D24F8', 1, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('8fad388b-6c14-456b-8e7c-eceeef9682a8', 1, '2026-01-29 13:17:14.550817', '2029-01-29', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/8fad388b-6c14-456b-8e7c-eceeef9682a8/CI-PMO-2026-2CC8DDFF-68611d31-fc3c-442a-b6f2-c5412ba4665d.png', '2026-01-29', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/8fad388b-6c14-456b-8e7c-eceeef9682a8/CI-PMO-2026-2CC8DDFF-68611d31-fc3c-442a-b6f2-c5412ba4665d.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/8fad388b-6c14-456b-8e7c-eceeef9682a8/CI-PMO-2026-2CC8DDFF-68611d31-fc3c-442a-b6f2-c5412ba4665d.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/8fad388b-6c14-456b-8e7c-eceeef9682a8/CI-PMO-2026-2CC8DDFF-68611d31-fc3c-442a-b6f2-c5412ba4665d.png', NULL, NULL, NULL, 'CI-PMO-2026-2CC8DDFF', 'ACTIVE', '2026-01-29 13:17:24.060399', 'FF761928FE16', 1, 'f908d06f-3a8d-42fa-bb7e-6af08a530448', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('91a80de7-80ff-4b5d-b212-6f5b8c567d7c', 1, '2025-12-01 10:08:27.736257', '2028-12-01', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/91a80de7-80ff-4b5d-b212-6f5b8c567d7c/CI-PMO-2025-27F09586-48c3c536-383a-4a1c-8d35-05c83133afe6.png', '2025-12-01', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/91a80de7-80ff-4b5d-b212-6f5b8c567d7c/CI-PMO-2025-27F09586-48c3c536-383a-4a1c-8d35-05c83133afe6.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/91a80de7-80ff-4b5d-b212-6f5b8c567d7c/CI-PMO-2025-27F09586-48c3c536-383a-4a1c-8d35-05c83133afe6.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/91a80de7-80ff-4b5d-b212-6f5b8c567d7c/CI-PMO-2025-27F09586-48c3c536-383a-4a1c-8d35-05c83133afe6.png', NULL, NULL, NULL, 'CI-PMO-2025-27F09586', 'ACTIVE', '2025-12-01 10:08:34.057175', 'EA1E5A550AF7', 1, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('b7d7ff2a-8fa7-4c78-8bda-d2785a278d1c', 1, '2026-01-29 13:27:22.842397', '2029-01-29', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/b7d7ff2a-8fa7-4c78-8bda-d2785a278d1c/CI-PMO-2026-DE457505-61dc4a64-d1e8-48af-a1a4-702fb7ba839e.png', '2026-01-29', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/b7d7ff2a-8fa7-4c78-8bda-d2785a278d1c/CI-PMO-2026-DE457505-61dc4a64-d1e8-48af-a1a4-702fb7ba839e.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/b7d7ff2a-8fa7-4c78-8bda-d2785a278d1c/CI-PMO-2026-DE457505-61dc4a64-d1e8-48af-a1a4-702fb7ba839e.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/b7d7ff2a-8fa7-4c78-8bda-d2785a278d1c/CI-PMO-2026-DE457505-61dc4a64-d1e8-48af-a1a4-702fb7ba839e.png', NULL, NULL, NULL, 'CI-PMO-2026-DE457505', 'ACTIVE', '2026-01-29 13:27:28.598092', 'BE3C4A1C9295', 1, '50bc96cd-df6c-4958-bd12-f26801ddaed6', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('de9f09ad-2e85-416b-a5ae-e9a9584dba95', 2, '2026-02-03 09:13:24.438923', '2029-02-03', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/de9f09ad-2e85-416b-a5ae-e9a9584dba95/CI-PMO-2026-9C23FA56-3f0a02f7-db56-455a-b214-0eff286f467f.png', '2026-02-03', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/de9f09ad-2e85-416b-a5ae-e9a9584dba95/CI-PMO-2026-9C23FA56-3f0a02f7-db56-455a-b214-0eff286f467f.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/de9f09ad-2e85-416b-a5ae-e9a9584dba95/CI-PMO-2026-9C23FA56-3f0a02f7-db56-455a-b214-0eff286f467f.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/de9f09ad-2e85-416b-a5ae-e9a9584dba95/CI-PMO-2026-9C23FA56-3f0a02f7-db56-455a-b214-0eff286f467f.png', NULL, NULL, NULL, 'CI-PMO-2026-9C23FA56', 'ACTIVE', '2026-02-03 18:47:03.027945', '2084F974004A', 2, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('e6cc41fe-ae75-4cad-a082-f3f14566ba1b', 1, '2025-12-01 10:05:14.154665', '2028-12-01', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/e6cc41fe-ae75-4cad-a082-f3f14566ba1b/CI-PMO-2025-43D15861-c5942a38-68f3-4b81-8a59-c0296b40e82f.png', '2025-12-01', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/e6cc41fe-ae75-4cad-a082-f3f14566ba1b/CI-PMO-2025-43D15861-c5942a38-68f3-4b81-8a59-c0296b40e82f.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/e6cc41fe-ae75-4cad-a082-f3f14566ba1b/CI-PMO-2025-43D15861-c5942a38-68f3-4b81-8a59-c0296b40e82f.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/e6cc41fe-ae75-4cad-a082-f3f14566ba1b/CI-PMO-2025-43D15861-c5942a38-68f3-4b81-8a59-c0296b40e82f.png', NULL, NULL, NULL, 'CI-PMO-2025-43D15861', 'ACTIVE', '2025-12-01 10:05:20.449783', '89ED525D5939', 1, '38bf5453-629e-40d8-987e-fa7540d2e64a', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2'),
('fac474d2-167a-4bd8-9d05-4bfc82e19505', 1, '2025-12-01 09:38:50.475787', '2028-12-01', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/fac474d2-167a-4bd8-9d05-4bfc82e19505/CI-PMO-2025-849DFA91-9476bf64-dc59-4340-862c-8d3fbf9485fb.png', '2025-12-01', NULL, NULL, 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/fac474d2-167a-4bd8-9d05-4bfc82e19505/CI-PMO-2025-849DFA91-9476bf64-dc59-4340-862c-8d3fbf9485fb.pdf', 'https://api.gpmoi.org/api/uploads/storage/certificates/85c04523-b855-452b-9114-6a17aefbeb8a/fac474d2-167a-4bd8-9d05-4bfc82e19505/CI-PMO-2025-849DFA91-9476bf64-dc59-4340-862c-8d3fbf9485fb.pdf', 'certificates/85c04523-b855-452b-9114-6a17aefbeb8a/fac474d2-167a-4bd8-9d05-4bfc82e19505/CI-PMO-2025-849DFA91-9476bf64-dc59-4340-862c-8d3fbf9485fb.png', NULL, NULL, NULL, 'CI-PMO-2025-849DFA91', 'ACTIVE', '2025-12-01 09:38:57.137605', '14300B5309D9', 1, '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', '85c04523-b855-452b-9114-6a17aefbeb8a', '6538e17d-de06-4cfd-869d-8a56bb6be47e', 'a2433ade-7a34-48ad-a98f-76b47c957d65');

-- --------------------------------------------------------

--
-- Estrutura para tabela `certificate_templates`
--

CREATE TABLE `certificate_templates` (
  `id` varchar(255) NOT NULL,
  `active` bit(1) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` varchar(500) DEFAULT NULL,
  `name` varchar(100) NOT NULL,
  `original_filename` varchar(255) DEFAULT NULL,
  `pptx_path` varchar(255) DEFAULT NULL,
  `preview_path` varchar(255) DEFAULT NULL,
  `template_version` bigint(20) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL,
  `certification_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `certificate_templates`
--

INSERT INTO `certificate_templates` (`id`, `active`, `created_at`, `description`, `name`, `original_filename`, `pptx_path`, `preview_path`, `template_version`, `updated_at`, `version`, `certification_id`) VALUES
('6538e17d-de06-4cfd-869d-8a56bb6be47e', b'1', '2025-11-15 17:16:53.445846', 'Official Template for CI-PMO Certificates', 'Official CI-PMO Template', 'GPMOi - Certificate.pptx', 'templates/85c04523-b855-452b-9114-6a17aefbeb8a/GPMOi---Certificate-24271031-0d96-45f5-8a18-ed88763daaa9.pptx', 'template-previews/85c04523-b855-452b-9114-6a17aefbeb8a/GPMOi---Certificate-0436288a-20d8-415f-afc1-f2e09eaeeaf7.png', 1, '2026-02-03 18:44:04.186091', 2, '85c04523-b855-452b-9114-6a17aefbeb8a');

-- --------------------------------------------------------

--
-- Estrutura para tabela `certifications`
--

CREATE TABLE `certifications` (
  `id` varchar(255) NOT NULL,
  `active` bit(1) NOT NULL,
  `banner_url` varchar(255) DEFAULT NULL,
  `code` varchar(20) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` text DEFAULT NULL,
  `exam_only_price` decimal(10,2) DEFAULT NULL,
  `exam_with_training_price` decimal(10,2) DEFAULT NULL,
  `featured` bit(1) NOT NULL,
  `launch_date` date DEFAULT NULL,
  `level` enum('ADVANCED','BASIC','EXPERT','INTERMEDIATE') NOT NULL,
  `passing_score` decimal(5,2) NOT NULL,
  `prerequisites` text DEFAULT NULL,
  `publicly_visible` bit(1) NOT NULL,
  `retirement_date` date DEFAULT NULL,
  `short_description` text DEFAULT NULL,
  `thumbnail_url` varchar(255) DEFAULT NULL,
  `title` varchar(100) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `validity_years` int(11) NOT NULL,
  `version` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `certifications`
--

INSERT INTO `certifications` (`id`, `active`, `banner_url`, `code`, `created_at`, `description`, `exam_only_price`, `exam_with_training_price`, `featured`, `launch_date`, `level`, `passing_score`, `prerequisites`, `publicly_visible`, `retirement_date`, `short_description`, `thumbnail_url`, `title`, `updated_at`, `validity_years`, `version`) VALUES
('13d14368-c18d-4b84-bd4f-68dc105bb61c', b'1', NULL, 'GPMOI-CI', '2025-11-17 11:15:39.636392', 'GPMOi Instructors are more than trainers; they are ambassadors of the GPMOi Framework™. Their role is to:\n•	Deliver certification training aligned with official curriculum and blueprints.\n•	Facilitate learning using adult learning methods and cultural adaptability.\n•	Ensure exam readiness while preserving exam security and integrity.\n•	Model ethical and professional conduct as outlined in the Instructor Code of Ethics.', 500.00, 1999.00, b'1', '2025-11-17', 'EXPERT', 75.00, '•	Hold at least one Leading Certification (CI-PMO™, QP-PMO™, or EP-PMO™).\n•	Demonstrate a minimum of 3 years’ professional experience in project management, governance, or PMO-related functions.\n•	Provide evidence of training or facilitation experience (corporate training, academic lecturing, or similar).\n•	Commit to uphold the Instructor Code of Ethics.\nPreferred (but not mandatory):\n•	Multiple GPMOi certifications (e.g., CI-PMO™ + CR-PMO™).\n•	Experience in cross-cultural or international training delivery.', b'1', NULL, 'Understand the standards, expectations, and obligations of representing GPMOi in training delivery worldwide.', NULL, 'GPMOi Certified Instructor', '2025-11-17 11:16:14.498095', 3, 1),
('55b43ee7-8f5b-4f53-998b-20634feb6dcb', b'1', NULL, 'QP-PMO', '2025-11-17 10:55:37.874507', 'The QP-PMO is the practitioner-level certification that validates the ability to apply the GPMO Framework™ in practice. It equips professionals with the skills to design, operate, and improve PMOs that balance governance, delivery, value realization, and cultural adaptability.', 350.00, 850.00, b'1', '2025-11-17', 'ADVANCED', 70.00, '•	PMO managers and senior analysts.\n•	Project/program managers transitioning into PMO roles.\n•	Consultants and advisors involved in governance and delivery integration.\n•	Professionals seeking recognition as practitioners of PMO excellence.', b'1', NULL, '•	Apply governance and alignment principles to support strategy execution.\n•	Integrate multiple delivery approaches (predictive, agile, hybrid).\n•	Establish and manage benefits realization frameworks.\n•	Develop culturally intelligent stakeholder engagement strategies.\n•	Design and interpret PMO dashboards and performance metrics.', NULL, 'Qualified Professional in PMO', '2025-11-17 10:55:37.874508', 3, 0),
('6ef3a6f6-7120-46e6-909d-cb99f8a7cc3d', b'1', NULL, 'EP-PMO', '2025-11-17 11:07:23.790672', 'The EP-PMO is the executive-level certification that validates the ability to lead enterprise PMOs and embed them into organizational strategy. It positions senior professionals as trusted advisors, capable of balancing governance, innovation, and transformation in complex environments.', 450.00, 1050.00, b'1', '2025-11-17', 'EXPERT', 70.00, '•	Senior executives and enterprise PMO leaders.\n•	Directors responsible for portfolio management or corporate governance.\n•	Senior consultants advising on PMO transformation.\n•	Experienced QP-PMO professionals seeking executive recognition.', b'1', NULL, '•	Design and oversee enterprise-level governance structures.\n•	Align PMO functions directly with corporate and strategic objectives.\n•	Lead large-scale cultural and organizational change initiatives.\n•	Integrate digital transformation, ESG, and AI into PMO practices.\n•	Demonstrate executive leadership and strategic communication skills.', NULL, 'Executive/Elite Professional in PMO', '2025-11-17 11:07:23.790673', 3, 0),
('85c04523-b855-452b-9114-6a17aefbeb8a', b'1', NULL, 'CI-PMO', '2025-11-11 18:17:49.021286', 'The CI-PMO provides foundational knowledge of the GPMOi Framework™, equipping participants with practical skills to contribute effectively to PMO functions. It is the ideal starting point for those beginning a career in PMOs or seeking to understand how PMOs enable governance, delivery, and value.', 250.00, 550.00, b'1', '2025-11-03', 'BASIC', 60.00, '•	Entry-level PMO professionals.\n•	Junior project managers, analysts, or coordinators.\n•	Professionals from related fields seeking PMO knowledge.', b'1', NULL, '•	Understand the philosophy and structure of the GPMOi Framework™.\n•	Learn the fundamentals of governance, delivery, and benefits awareness.\n•	Recognize the importance of cultural adaptability and stakeholder engagement.\n•	Gain familiarity with key PMO tools such as charters, dashboards, and benefits registers.', NULL, 'Certified Initiated in PMO', '2025-12-07 22:16:21.260658', 3, 8),
('a2e8ef1d-427b-48ee-b85d-3a31b29a0ba1', b'1', NULL, 'AI-PMO', '2025-11-17 10:48:16.897289', 'The AI-PMO certification validates the ability to integrate artificial intelligence, digital tools, and predictive analytics into PMO practices. As organizations embrace digital transformation, PMOs must evolve to remain relevant, enabling data-driven decisions, automation, and future-ready governance.', 250.00, 750.00, b'1', '2025-11-17', 'ADVANCED', 60.00, '•	PMO professionals seeking to upskill in digital transformation.\n•	Data-driven project/program managers.\n•	Consultants advising organizations on AI-enabled governance.\n•	Leaders embedding AI in portfolio decision-making.', b'1', NULL, '•	Understand the role of AI and digital tools in modern PMOs.\n•	Apply AI-driven dashboards, reporting, and forecasting for portfolios.\n•	Balance automation with governance and accountability.\n•	Leverage predictive analytics for risk and benefits management.\n•	Ensure ethical and responsible use of AI within governance frameworks.', NULL, 'PMO in the Age of Artificial Intelligence', '2025-11-17 11:00:59.594755', 3, 1),
('aaa82aee-db58-4fad-8cd7-2d80dc71a8ff', b'1', NULL, 'CR-PMO', '2025-11-17 10:53:00.235819', 'The CR-PMO certification validates the ability to design PMOs that are not only culturally sensitive but also culturally rooted. Around the world, families, tribes, regions, and communities have traditional ways of managing projects — through rituals, councils, seasonal planning, or family hierarchies. This certification equips professionals to recognize, respect, and integrate those practices into modern PMOs, ensuring effectiveness and legitimacy in local contexts.', 200.00, 700.00, b'1', '2025-11-17', 'ADVANCED', 70.00, '•	PMO professionals in multicultural, tribal, or regional contexts.\n•	Consultants advising organizations that operate in culturally diverse regions.\n•	Leaders of PMOs in family-owned businesses or traditional community structures.\n•	Development professionals in NGOs or intergovernmental projects.', b'1', NULL, '•	Identify indigenous and cultural project management practices (e.g., ritual approvals, elder councils, family leadership).\n•	Adapt PMO governance models to align with regional authority structures and cultural decision-making processes.\n•	Apply culturally informed conflict management, using negotiation and resolution methods traditional to the community.\n•	Recognize how rituals, ceremonies, and symbolic actions shape trust, legitimacy, and project acceptance.\n•	Design PMOs that blend global scalability with regional authenticity.', NULL, 'Culturally/Regional PMO', '2025-11-17 10:53:00.235820', 3, 0),
('caf4dfe7-7578-4fad-bd34-be23a067fcdf', b'1', NULL, 'PS-PMO', '2025-11-17 10:58:23.912829', 'The PS-PMO certification validates the ability to establish and operate PMOs within the public sector, where accountability, transparency, and citizen-focused outcomes are paramount. Unlike corporate settings, public PMOs must navigate regulatory frameworks, political oversight, and multi-stakeholder environments while ensuring effective delivery of public programs.', 225.00, 825.00, b'1', '2025-11-17', 'EXPERT', 70.00, '•	Government officials and ministry staff.\n•	PMO professionals in state-owned enterprises or NGOs.\n•	Consultants advising on public program governance.\n•	Professionals seeking to specialize in public accountability.', b'1', NULL, '•	Understand the unique challenges of PMOs in ministries, agencies, and government programs.\n•	Apply governance structures suited to public accountability and regulatory compliance.\n•	Integrate benefits realization into citizen- and society-oriented outcomes.\n•	Adapt delivery practices to public procurement rules and bureaucratic environments.\n•	Uphold transparency, ethics, and fairness in decision-making.', NULL, 'Public Sector PMO', '2025-11-17 10:58:23.912829', 3, 0),
('df8b69bd-5b58-43ad-bddd-cea70ccc5260', b'1', NULL, 'CPMO-A', '2025-11-17 10:38:40.995670', 'The CPMO-A certification validates the skills required to plan, conduct, and report PMO audits. Auditors play a critical role in ensuring governance integrity, value delivery, and cultural alignment within PMOs. This certification equips professionals with globally recognized assurance practices tailored to the GPMO Framework™.', 275.00, 875.00, b'1', '2025-11-17', 'EXPERT', 70.00, '•	Internal auditors reviewing PMO functions.\n•	External consultants conducting governance assurance.\n•	Compliance officers and risk managers.\n•	PMO professionals transitioning into audit or oversight roles.', b'1', NULL, '•	Understand the role and scope of PMO audits.\n•	Apply evidence-based auditing techniques to evaluate governance, delivery, value, culture, and innovation.\n•	Conduct audits that are impartial, systematic, and aligned with organizational strategy.\n•	Report findings clearly, recommending corrective and preventive actions (CAPA).\n•	Ensure follow-up and continuous improvement through maturity assessments.', NULL, 'Certified PMO Auditor', '2025-11-17 10:59:06.529821', 3, 4);

-- --------------------------------------------------------

--
-- Estrutura para tabela `certification_domains`
--

CREATE TABLE `certification_domains` (
  `certification_id` varchar(255) NOT NULL,
  `description` varchar(500) DEFAULT NULL,
  `name` varchar(100) NOT NULL,
  `weight_percentage` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `certification_domains`
--

INSERT INTO `certification_domains` (`certification_id`, `description`, `name`, `weight_percentage`) VALUES
('aaa82aee-db58-4fad-8cd7-2d80dc71a8ff', NULL, 'Domain 4: Delivery & Benefits via Cultural Calendars & Rituals', 20),
('aaa82aee-db58-4fad-8cd7-2d80dc71a8ff', NULL, 'Domain 1: Cultural Traditions in Project & PMO Structures', 25),
('aaa82aee-db58-4fad-8cd7-2d80dc71a8ff', NULL, 'Domain 5: Ethics & Inclusivity in Cultural Contexts', 15),
('aaa82aee-db58-4fad-8cd7-2d80dc71a8ff', NULL, 'Domain 2: Governance through Cultural Authority', 20),
('aaa82aee-db58-4fad-8cd7-2d80dc71a8ff', NULL, 'Domain 3: Conflict Resolution & Consensus', 20),
('55b43ee7-8f5b-4f53-998b-20634feb6dcb', NULL, 'Domain 3: Value & Benefits Realization', 20),
('55b43ee7-8f5b-4f53-998b-20634feb6dcb', NULL, 'Domain 1: Governance & Alignment', 25),
('55b43ee7-8f5b-4f53-998b-20634feb6dcb', NULL, 'Domain 5: Innovation & Future-readiness', 15),
('55b43ee7-8f5b-4f53-998b-20634feb6dcb', NULL, 'Domain 2: Delivery & Agility', 25),
('55b43ee7-8f5b-4f53-998b-20634feb6dcb', NULL, 'Domain 4: People & Culture', 15),
('caf4dfe7-7578-4fad-bd34-be23a067fcdf', NULL, 'Domain 4: Benefits Realization & Citizen Value', 20),
('caf4dfe7-7578-4fad-bd34-be23a067fcdf', NULL, 'Domain 2: Regulatory Compliance & Transparency', 20),
('caf4dfe7-7578-4fad-bd34-be23a067fcdf', NULL, 'Domain 5: Ethics & Behaviour in the Public Sector', 15),
('caf4dfe7-7578-4fad-bd34-be23a067fcdf', NULL, 'Domain 3: Delivery in Public Programs', 20),
('caf4dfe7-7578-4fad-bd34-be23a067fcdf', NULL, 'Domain 1: Public Sector Governance & Accountability', 25),
('df8b69bd-5b58-43ad-bddd-cea70ccc5260', NULL, 'Domain 5: Maturity Assessment & Continuous Improvement', 15),
('df8b69bd-5b58-43ad-bddd-cea70ccc5260', NULL, 'Domain 1: Audit Principles & Ethics', 20),
('df8b69bd-5b58-43ad-bddd-cea70ccc5260', NULL, 'Domain 4: Reporting & CAPA', 20),
('df8b69bd-5b58-43ad-bddd-cea70ccc5260', NULL, 'Domain 2: Audit Planning & Preparation', 20),
('df8b69bd-5b58-43ad-bddd-cea70ccc5260', NULL, 'Domain 3: Audit Execution & Evidence Collection', 25),
('a2e8ef1d-427b-48ee-b85d-3a31b29a0ba1', NULL, 'Domain 3: Predictive Analytics & Risk Management', 20),
('a2e8ef1d-427b-48ee-b85d-3a31b29a0ba1', NULL, 'Domain 2: AI in Governance & Reporting', 20),
('a2e8ef1d-427b-48ee-b85d-3a31b29a0ba1', NULL, 'Domain 4: Automation & Benefits Realization', 20),
('a2e8ef1d-427b-48ee-b85d-3a31b29a0ba1', NULL, 'Domain 5: Ethics & Responsible AI Use', 15),
('a2e8ef1d-427b-48ee-b85d-3a31b29a0ba1', NULL, 'Domain 1: AI Fundamentals for PMOs', 25),
('6ef3a6f6-7120-46e6-909d-cb99f8a7cc3d', NULL, 'Domain 3: Value Realization & Organizational Benefits', 20),
('6ef3a6f6-7120-46e6-909d-cb99f8a7cc3d', NULL, 'Domain 1: Governance & Enterprise Alignment', 30),
('6ef3a6f6-7120-46e6-909d-cb99f8a7cc3d', NULL, 'Domain 2: Strategic Delivery & Portfolio Leadership', 25),
('6ef3a6f6-7120-46e6-909d-cb99f8a7cc3d', NULL, 'Domain 4: Leading Culture & Transformation', 15),
('6ef3a6f6-7120-46e6-909d-cb99f8a7cc3d', NULL, 'Domain 5: Innovation, ESG & Future-readiness', 10),
('13d14368-c18d-4b84-bd4f-68dc105bb61c', NULL, '2. Certification Curriculum Knowledge', 20),
('13d14368-c18d-4b84-bd4f-68dc105bb61c', NULL, '5. Exam Administration & Integrity', 15),
('13d14368-c18d-4b84-bd4f-68dc105bb61c', NULL, '1. GPMO Framework Mastery', 30),
('13d14368-c18d-4b84-bd4f-68dc105bb61c', NULL, '3. Training Methodology', 20),
('13d14368-c18d-4b84-bd4f-68dc105bb61c', NULL, '4. Ethics & Compliance', 15),
('85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'Domain 1: GPMO Framework™ Fundamentals', 20),
('85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'Domain 5: Innovation & Future-readiness Introduction', 20),
('85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'Domain 3: Delivery & Benefits Awareness', 20),
('85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'Domain 2: Governance & Alignment Basics', 20),
('85c04523-b855-452b-9114-6a17aefbeb8a', NULL, 'Domain 4: People & Culture Awareness', 20);

-- --------------------------------------------------------

--
-- Estrutura para tabela `elearning_courses`
--

CREATE TABLE `elearning_courses` (
  `id` varchar(255) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` text DEFAULT NULL,
  `estimated_minutes` int(11) DEFAULT NULL,
  `published_at` datetime(6) DEFAULT NULL,
  `is_sequential` bit(1) NOT NULL,
  `status` enum('ARCHIVED','DRAFT','PUBLISHED') NOT NULL,
  `title` varchar(200) NOT NULL,
  `total_lessons` int(11) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL,
  `certification_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `elearning_course_progress`
--

CREATE TABLE `elearning_course_progress` (
  `id` varchar(255) NOT NULL,
  `is_completed` bit(1) NOT NULL,
  `completed_at` datetime(6) DEFAULT NULL,
  `completed_lessons` int(11) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `last_accessed_at` datetime(6) DEFAULT NULL,
  `progress_percent` int(11) NOT NULL,
  `total_lessons` int(11) NOT NULL,
  `total_time_spent_seconds` bigint(20) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `course_id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `elearning_lessons`
--

CREATE TABLE `elearning_lessons` (
  `id` varchar(255) NOT NULL,
  `content_url` varchar(2000) DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` text DEFAULT NULL,
  `display_order` int(11) NOT NULL,
  `duration_seconds` int(11) DEFAULT NULL,
  `estimated_minutes` int(11) DEFAULT NULL,
  `lesson_type` enum('DOCUMENT','IMAGE','VIDEO') NOT NULL,
  `is_required` bit(1) NOT NULL,
  `thumbnail_url` varchar(2000) DEFAULT NULL,
  `title` varchar(200) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `module_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `elearning_lesson_note`
--

CREATE TABLE `elearning_lesson_note` (
  `id` varchar(255) NOT NULL,
  `content` varchar(4000) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `deleted` bit(1) NOT NULL,
  `deleted_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `lesson_id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `elearning_lesson_progress`
--

CREATE TABLE `elearning_lesson_progress` (
  `id` varchar(255) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `first_viewed_at` datetime(6) DEFAULT NULL,
  `last_viewed_at` datetime(6) DEFAULT NULL,
  `progress_percent` int(11) DEFAULT NULL,
  `status` enum('COMPLETED','IN_PROGRESS','NOT_STARTED') NOT NULL,
  `time_spent_seconds` bigint(20) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `viewed_or_completed_at` datetime(6) DEFAULT NULL,
  `course_progress_id` varchar(255) DEFAULT NULL,
  `lesson_id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `elearning_modules`
--

CREATE TABLE `elearning_modules` (
  `id` varchar(255) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` text DEFAULT NULL,
  `display_order` int(11) NOT NULL,
  `estimated_minutes` int(11) DEFAULT NULL,
  `title` varchar(200) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `course_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `email_verification_tokens`
--

CREATE TABLE `email_verification_tokens` (
  `id` varchar(255) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `expires_at` datetime(6) NOT NULL,
  `token` varchar(255) NOT NULL,
  `used` bit(1) NOT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `exam_assignments`
--

CREATE TABLE `exam_assignments` (
  `id` varchar(255) NOT NULL,
  `application_code` varchar(20) DEFAULT NULL,
  `application_type` enum('EXAM_ONLY','EXAM_WITH_TRAINING') NOT NULL,
  `approved_at` datetime(6) DEFAULT NULL,
  `approved_by` varchar(255) DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `created_by` varchar(255) DEFAULT NULL,
  `expire_date` datetime(6) DEFAULT NULL,
  `last_notification_sent` datetime(6) DEFAULT NULL,
  `notes` text DEFAULT NULL,
  `paid_amount` decimal(10,2) DEFAULT NULL,
  `payment_date` date DEFAULT NULL,
  `payment_method` enum('BANK_TRANSFER','CREDIT_CARD','FREE','PAYPAL') DEFAULT NULL,
  `payment_reference` varchar(255) DEFAULT NULL,
  `payment_status` enum('CONFIRMED','FAILED','NOT_REQUIRED','PAID','PENDING','REFUNDED','WAIVED') NOT NULL,
  `price` decimal(10,2) DEFAULT NULL,
  `rejection_reason` text DEFAULT NULL,
  `status` enum('APPROVED','ASSIGNED','AWAITING_PAYMENT','CANCELLED','COMPLETED','EXPIRED','IN_PROGRESS','PAYMENT_CONFIRMED','PENDING_APPROVAL','REJECTED') NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL,
  `certification_id` varchar(255) NOT NULL,
  `session_id` varchar(255) DEFAULT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `exam_assignments`
--

INSERT INTO `exam_assignments` (`id`, `application_code`, `application_type`, `approved_at`, `approved_by`, `created_at`, `created_by`, `expire_date`, `last_notification_sent`, `notes`, `paid_amount`, `payment_date`, `payment_method`, `payment_reference`, `payment_status`, `price`, `rejection_reason`, `status`, `updated_at`, `version`, `certification_id`, `session_id`, `user_id`) VALUES
('02c11e45-12e9-43d0-90a8-6d89ea9ed36f', 'APP-2026-000010', 'EXAM_WITH_TRAINING', '2026-01-28 11:19:43.285451', '3d108c12-e04d-404e-967c-48612687b73a', '2026-01-28 09:58:04.007174', '56d52abf-8247-4799-b6b6-106dcb83d35f', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2026-02-03', NULL, NULL, 'CONFIRMED', 550.00, NULL, 'COMPLETED', '2026-02-03 09:13:24.448957', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', '11164a40-fa52-4fb0-a8e1-288f446ab30c', '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('045465e2-1dfe-4649-ac8a-c543b53bdc44', 'APP-2025-000005', 'EXAM_WITH_TRAINING', '2025-11-27 19:17:38.694387', '3d108c12-e04d-404e-967c-48612687b73a', '2025-11-26 11:35:48.736357', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2025-11-27', NULL, NULL, 'CONFIRMED', 550.00, NULL, 'COMPLETED', '2025-12-01 10:08:27.742835', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', 'bca872e7-628e-4346-94fa-f72a62fc1333', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('08ddd3e5-8057-4053-a175-89965a36ff1b', 'APP-2025-000008', 'EXAM_WITH_TRAINING', '2025-11-27 19:16:46.922177', '3d108c12-e04d-404e-967c-48612687b73a', '2025-11-27 12:38:45.860222', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2025-11-27', NULL, NULL, 'CONFIRMED', 550.00, NULL, 'COMPLETED', '2025-12-01 10:08:11.917291', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', '1c4e5d3c-1b50-4300-b9db-0eb638ac0d80', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('25460fbc-7ce7-4a69-9797-a80726360b70', 'APP-2026-000011', 'EXAM_ONLY', '2026-01-29 11:25:38.060030', '3d108c12-e04d-404e-967c-48612687b73a', '2026-01-29 11:21:50.023105', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2026-01-29', NULL, NULL, 'CONFIRMED', 250.00, NULL, 'COMPLETED', '2026-01-29 13:27:22.850932', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', '6ead9d9b-7c40-4565-a9d5-429c0c7ba7b9', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('5fc2402f-a484-41e3-8271-d8efb307aaf7', 'APP-2026-000012', 'EXAM_WITH_TRAINING', '2026-01-29 11:27:35.798506', '3d108c12-e04d-404e-967c-48612687b73a', '2026-01-29 11:22:16.911352', '06be9887-b114-46d9-81c5-e5f9bf79dc50', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2026-01-29', NULL, NULL, 'CONFIRMED', 550.00, NULL, 'COMPLETED', '2026-01-29 14:17:29.585031', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', 'c3b8aa76-94c6-428e-ae1d-4ee62d078cd7', '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('6b8a5ced-9582-4e3a-bcbf-343ec351f3ba', 'APP-2025-000007', 'EXAM_WITH_TRAINING', '2025-11-26 12:16:13.156754', '3d108c12-e04d-404e-967c-48612687b73a', '2025-11-26 11:41:36.354926', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2025-11-27', NULL, NULL, 'CONFIRMED', 550.00, NULL, 'COMPLETED', '2025-12-01 10:11:52.171422', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', '67da7898-1396-4f7a-9483-71ddf9f689c3', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('6ce432da-8e11-4415-a0ad-e451777ffec4', 'APP-2026-000014', 'EXAM_ONLY', '2026-01-29 11:52:18.561760', '3d108c12-e04d-404e-967c-48612687b73a', '2026-01-29 11:26:35.875249', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5', NULL, NULL, 'APPROVED\nACCESS_GRANTED\nSESSION_CANCELLED: 2026-01-29T13:42:38.369167980Z - Cancelled by admin', NULL, '2026-01-29', NULL, NULL, 'CONFIRMED', 250.00, NULL, 'COMPLETED', '2026-01-29 14:21:25.665679', 7, '85c04523-b855-452b-9114-6a17aefbeb8a', '62187fd8-0aa5-4865-a2ab-9a021d97a00b', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('91ae78ad-ac1e-4416-a882-e0f5ad185d42', 'APP-2025-000006', 'EXAM_WITH_TRAINING', '2025-11-27 19:17:25.242579', '3d108c12-e04d-404e-967c-48612687b73a', '2025-11-26 11:37:42.488874', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2025-11-27', NULL, NULL, 'CONFIRMED', 550.00, NULL, 'COMPLETED', '2025-12-01 10:05:14.168145', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', '93a11bcc-5f72-4e96-b246-4131a3425ac4', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2'),
('92468670-d26c-44c7-8b90-1754f167a8f9', 'APP-2026-000013', 'EXAM_ONLY', '2026-01-29 11:25:59.107199', '3d108c12-e04d-404e-967c-48612687b73a', '2026-01-29 11:22:23.148957', '6b488e7c-941c-4d00-bbfc-0899064e837e', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2026-01-29', NULL, NULL, 'CONFIRMED', 250.00, NULL, 'COMPLETED', '2026-01-29 13:17:14.566885', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', '0139d742-463a-49de-94b1-cd4c20ad4833', '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('a8a2ec24-edfe-42aa-8749-7cf37a4bdbbd', 'APP-2025-000009', 'EXAM_WITH_TRAINING', '2025-12-01 09:01:33.391073', '3d108c12-e04d-404e-967c-48612687b73a', '2025-12-01 09:01:01.730581', 'a2433ade-7a34-48ad-a98f-76b47c957d65', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2025-12-01', NULL, NULL, 'CONFIRMED', 550.00, NULL, 'COMPLETED', '2025-12-01 09:38:50.497962', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', '1f7374c1-88ae-41cb-8872-da569d171040', 'a2433ade-7a34-48ad-a98f-76b47c957d65'),
('d9e26266-3c4c-40b3-9f3b-511ec7378931', 'APP-2025-000002', 'EXAM_ONLY', '2025-11-15 19:14:45.904076', '3d108c12-e04d-404e-967c-48612687b73a', '2025-11-15 19:12:50.810405', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a', NULL, NULL, 'APPROVED\nACCESS_GRANTED\nAUTO_EXPIRED: Sessão 50bad4eb-ff61-4ed3-9b2a-0f36ca745464 expirou em 2025-11-16T20:14:51.752179299Z.', NULL, '2025-11-15', NULL, NULL, 'CONFIRMED', 250.00, NULL, 'COMPLETED', '2025-11-16 20:47:29.592816', 7, '85c04523-b855-452b-9114-6a17aefbeb8a', 'ffac118a-dc97-4916-90e4-015cdb776fe0', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('ed288d18-eb36-4b1b-a98b-db254d9f2afc', 'APP-2025-000001', 'EXAM_ONLY', '2025-11-15 17:14:56.745495', '3d108c12-e04d-404e-967c-48612687b73a', '2025-11-15 17:13:40.046025', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb', NULL, NULL, 'APPROVED\nACCESS_GRANTED\nATTEMPTS_EXHAUSTED: Tentativa 38b684a9-d424-4c2a-b2c1-2fdff97b00d2 reprovada em 2025-11-15T17:28:49.896808319.', NULL, '2025-11-15', NULL, NULL, 'CONFIRMED', 250.00, NULL, 'COMPLETED', '2025-11-15 17:28:49.915513', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', '2e300722-6319-45c8-86fb-5c3eedcfef94', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('efd7b9e2-fcdb-4d04-b578-bec78bc8ba85', 'APP-2025-000003', 'EXAM_ONLY', '2025-11-15 20:38:00.821653', '3d108c12-e04d-404e-967c-48612687b73a', '2025-11-15 20:37:21.209657', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb', NULL, NULL, 'APPROVED\nACCESS_GRANTED\nATTEMPTS_EXHAUSTED: Tentativa bd2c2985-7a6c-4d43-b170-a8e482d91ebb reprovada em 2025-11-15T20:41:14.340668063.', NULL, '2025-11-15', NULL, NULL, 'CONFIRMED', 250.00, NULL, 'COMPLETED', '2025-11-15 20:41:14.354087', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', 'bc733851-2c60-4903-988e-a3e955972f53', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('f43eda8e-42b6-4c38-bbd1-ac40973c8a6f', 'APP-2025-000004', 'EXAM_WITH_TRAINING', '2025-11-26 12:13:20.867468', '3d108c12-e04d-404e-967c-48612687b73a', '2025-11-26 11:34:59.313771', 'a8c35c26-3c42-4fff-8342-4f9516676fbf', NULL, NULL, 'APPROVED\nACCESS_GRANTED', NULL, '2025-11-27', NULL, NULL, 'CONFIRMED', 550.00, NULL, 'COMPLETED', '2025-12-01 09:52:32.514175', 5, '85c04523-b855-452b-9114-6a17aefbeb8a', '039c4f6e-1e83-430e-9010-0c0650259c7d', 'a8c35c26-3c42-4fff-8342-4f9516676fbf');

-- --------------------------------------------------------

--
-- Estrutura para tabela `exam_sessions`
--

CREATE TABLE `exam_sessions` (
  `id` varchar(255) NOT NULL,
  `cancellation_reason` varchar(255) DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` varchar(1000) DEFAULT NULL,
  `duration_minutes` int(11) DEFAULT NULL,
  `max_capacity` int(11) DEFAULT NULL,
  `name` varchar(100) NOT NULL,
  `on_demand` bit(1) NOT NULL,
  `price` decimal(38,2) DEFAULT NULL,
  `scheduled_date` datetime(6) DEFAULT NULL,
  `start_window_minutes` int(11) DEFAULT NULL,
  `status` enum('CANCELLED','COMPLETED','EXPIRED','IN_PROGRESS','SCHEDULED') NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL,
  `certification_id` varchar(255) NOT NULL,
  `template_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `exam_sessions`
--

INSERT INTO `exam_sessions` (`id`, `cancellation_reason`, `created_at`, `description`, `duration_minutes`, `max_capacity`, `name`, `on_demand`, `price`, `scheduled_date`, `start_window_minutes`, `status`, `updated_at`, `version`, `certification_id`, `template_id`) VALUES
('0139d742-463a-49de-94b1-cd4c20ad4833', NULL, '2026-01-29 12:37:12.712816', 'Sessão individual agendada para 2026-01-29T12:38Z', 60, 1, 'Exame CI-PMO - Ebenézer Vilola Cangondo', b'0', NULL, '2026-01-29 12:38:00.000000', 30, 'COMPLETED', '2026-01-29 13:17:14.566928', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('039c4f6e-1e83-430e-9010-0c0650259c7d', NULL, '2025-12-01 09:13:16.077833', 'Sessão individual agendada para 2025-12-01T09:18Z', 60, 1, 'Exame CI-PMO - Lídia dos Prazeres Bequengue Dias Cadete Ica', b'0', NULL, '2025-12-01 09:18:00.000000', 30, 'COMPLETED', '2025-12-01 09:52:32.514220', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('11164a40-fa52-4fb0-a8e1-288f446ab30c', NULL, '2026-02-03 08:53:38.704915', 'Sessão individual agendada para 2026-02-03T08:54Z', 60, 1, 'Exame CI-PMO - Gabriel Bernardes Monnerat', b'0', NULL, '2026-02-03 08:54:00.000000', 30, 'COMPLETED', '2026-02-03 09:13:24.448992', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('1c4e5d3c-1b50-4300-b9db-0eb638ac0d80', NULL, '2025-12-01 09:16:28.897536', 'Sessão individual agendada para 2025-12-01T09:18Z', 60, 1, 'Exame CI-PMO - Emanuel Aldires Francisco Ambrósio', b'0', NULL, '2025-12-01 09:18:00.000000', 30, 'COMPLETED', '2025-12-01 10:08:11.917340', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('1f7374c1-88ae-41cb-8872-da569d171040', NULL, '2025-12-01 09:08:53.164192', 'Sessão individual agendada para 2025-12-01T09:12Z', 60, 1, 'Exame CI-PMO - Ricardo da Silva', b'0', NULL, '2025-12-01 09:12:00.000000', 30, 'COMPLETED', '2025-12-01 09:38:50.498063', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('2e300722-6319-45c8-86fb-5c3eedcfef94', 'Sessão encerrada após tentativa reprovada em 2025-11-15T17:28:49.896808319.', '2025-11-15 17:23:39.211408', 'Sessão individual agendada para 2025-11-15T17:25Z', 60, 1, 'Exame CI-PMO - Mauro Paulo Mateus', b'0', NULL, '2025-11-15 17:25:00.000000', 30, 'COMPLETED', '2025-11-15 17:28:49.915571', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('50bad4eb-ff61-4ed3-9b2a-0f36ca745464', 'Sessão expirada - candidato não iniciou o exame dentro do prazo', '2025-11-15 19:41:04.017279', 'Sessão individual agendada para 2025-11-16T19:40Z', 60, 1, 'Exame CI-PMO - Manuel do Rosário Isaac Cadete', b'0', NULL, '2025-11-16 19:40:00.000000', 30, 'EXPIRED', '2025-11-16 20:14:51.764541', 1, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('62187fd8-0aa5-4865-a2ab-9a021d97a00b', NULL, '2026-01-29 13:45:28.842343', 'Sessão individual agendada para 2026-01-29T13:46Z', 60, 1, 'Exame CI-PMO - Luciano Cambing Alfredo', b'0', NULL, '2026-01-29 13:46:00.000000', 30, 'COMPLETED', '2026-01-29 14:21:25.665706', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('67da7898-1396-4f7a-9483-71ddf9f689c3', NULL, '2025-12-01 09:15:24.782624', 'Sessão individual agendada para 2025-12-01T09:18Z', 60, 1, 'Exame CI-PMO - Alexandre Afonso Panzo Manuel', b'0', NULL, '2025-12-01 09:18:00.000000', 30, 'COMPLETED', '2025-12-01 10:11:52.171461', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('6ead9d9b-7c40-4565-a9d5-429c0c7ba7b9', NULL, '2026-01-29 12:39:51.036993', 'Sessão individual agendada para 2026-01-29T12:55Z', 60, 1, 'Exame CI-PMO - Edvaldo A. Cruz Pires', b'0', NULL, '2026-01-29 12:55:00.000000', 30, 'COMPLETED', '2026-01-29 13:27:22.850976', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('93a11bcc-5f72-4e96-b246-4131a3425ac4', NULL, '2025-12-01 09:12:16.552516', 'Sessão individual agendada para 2025-12-01T09:15Z', 60, 1, 'Exame CI-PMO - Gisela Lukanda Fastudo de Castro Moreira', b'0', NULL, '2025-12-01 09:15:00.000000', 30, 'COMPLETED', '2025-12-01 10:05:14.168213', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('bc733851-2c60-4903-988e-a3e955972f53', 'Sessão encerrada após tentativa reprovada em 2025-11-15T20:41:14.340668063.', '2025-11-15 20:39:56.659747', 'Sessão individual agendada para 2025-11-15T20:45Z', 60, 1, 'Exame CI-PMO - Mauro Paulo Mateus', b'0', NULL, '2025-11-15 20:45:00.000000', 30, 'COMPLETED', '2025-11-15 20:41:14.354179', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('bca872e7-628e-4346-94fa-f72a62fc1333', NULL, '2025-12-01 09:15:28.462597', 'Sessão individual agendada para 2025-12-01T09:20Z', 60, 1, 'Exame CI-PMO - Adilson Capitango Viegas Moniz', b'0', NULL, '2025-12-01 09:20:00.000000', 30, 'COMPLETED', '2025-12-01 10:08:27.742867', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('c3b8aa76-94c6-428e-ae1d-4ee62d078cd7', NULL, '2026-01-29 13:23:45.846742', 'Sessão individual agendada para 2026-01-29T13:26Z', 60, 1, 'Exame CI-PMO - Júlio Correia Félix', b'0', NULL, '2026-01-29 13:26:00.000000', 30, 'COMPLETED', '2026-01-29 14:17:29.585066', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('f0cc738c-841c-4d40-be08-5416bdbe1568', 'Cancelled by admin', '2026-01-29 12:39:40.620488', 'Sessão individual agendada para 2026-02-05T12:40Z', 60, 1, 'Exame CI-PMO - Luciano Cambing Alfredo', b'0', NULL, '2026-01-29 14:40:00.666000', 30, 'CANCELLED', '2026-01-29 13:42:38.370310', 1, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf'),
('ffac118a-dc97-4916-90e4-015cdb776fe0', NULL, '2025-11-16 20:45:42.689412', 'Sessão individual agendada para 2025-11-16T20:46Z', 60, 1, 'Exame CI-PMO - Manuel do Rosário Isaac Cadete', b'0', NULL, '2025-11-16 20:46:00.000000', 30, 'COMPLETED', '2025-11-16 20:47:29.592921', 2, '85c04523-b855-452b-9114-6a17aefbeb8a', '6761541d-aac7-4250-8ed8-994ea73c0cdf');

-- --------------------------------------------------------

--
-- Estrutura para tabela `exam_templates`
--

CREATE TABLE `exam_templates` (
  `id` varchar(255) NOT NULL,
  `active` bit(1) NOT NULL,
  `allow_flagging` bit(1) NOT NULL,
  `allow_review` bit(1) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `description` varchar(1000) DEFAULT NULL,
  `duration_minutes` int(11) NOT NULL,
  `max_attempts` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `randomize_options` bit(1) NOT NULL,
  `randomize_questions` bit(1) NOT NULL,
  `total_questions` int(11) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL,
  `version_number` varchar(255) NOT NULL,
  `certification_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `exam_templates`
--

INSERT INTO `exam_templates` (`id`, `active`, `allow_flagging`, `allow_review`, `created_at`, `description`, `duration_minutes`, `max_attempts`, `name`, `randomize_options`, `randomize_questions`, `total_questions`, `updated_at`, `version`, `version_number`, `certification_id`) VALUES
('6761541d-aac7-4250-8ed8-994ea73c0cdf', b'1', b'1', b'1', '2025-11-11 19:04:12.245615', '', 60, 2, 'CI-PMO', b'1', b'0', 40, '2025-12-01 09:05:44.197222', 3, '1', '85c04523-b855-452b-9114-6a17aefbeb8a');

-- --------------------------------------------------------

--
-- Estrutura para tabela `filter_presets`
--

CREATE TABLE `filter_presets` (
  `id` varchar(255) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `description` varchar(500) DEFAULT NULL,
  `filter_params` text DEFAULT NULL,
  `is_default` bit(1) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `insights`
--

CREATE TABLE `insights` (
  `id` varchar(255) NOT NULL,
  `category` enum('AI_INNOVATION','BENEFITS_REALIZATION','CULTURAL_ADAPTABILITY','ESG','GOVERNANCE','LEADERSHIP','PUBLIC_SECTOR','TRANSFORMATION') NOT NULL,
  `content` text NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `download_url` varchar(500) DEFAULT NULL,
  `excerpt` varchar(500) NOT NULL,
  `is_featured` bit(1) NOT NULL,
  `featured_image` varchar(500) DEFAULT NULL,
  `interviewee_company` varchar(200) DEFAULT NULL,
  `interviewee_name` varchar(200) DEFAULT NULL,
  `interviewee_role` varchar(200) DEFAULT NULL,
  `metrics` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL CHECK (json_valid(`metrics`)),
  `published_at` datetime(6) DEFAULT NULL,
  `read_time_minutes` int(11) NOT NULL,
  `slug` varchar(300) NOT NULL,
  `status` enum('ARCHIVED','DRAFT','PUBLISHED') NOT NULL,
  `title` varchar(200) NOT NULL,
  `type` enum('ARTICLE','CASE_STUDY','INTERVIEW','REPORT','WHITEPAPER') NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL,
  `author_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `insight_tags`
--

CREATE TABLE `insight_tags` (
  `id` varchar(255) NOT NULL,
  `tag` varchar(100) NOT NULL,
  `insight_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `newsletter_subscriptions`
--

CREATE TABLE `newsletter_subscriptions` (
  `id` varchar(255) NOT NULL,
  `is_active` bit(1) NOT NULL,
  `email` varchar(320) NOT NULL,
  `subscribed_at` datetime(6) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `newsletter_subscriptions`
--

INSERT INTO `newsletter_subscriptions` (`id`, `is_active`, `email`, `subscribed_at`) VALUES
('56e33f76-bf76-4745-ad43-71b5bc354245', b'1', 'maurocristovao1998@gmail.com', '2026-02-10 07:47:31.082700');

-- --------------------------------------------------------

--
-- Estrutura para tabela `notifications`
--

CREATE TABLE `notifications` (
  `id` varchar(255) NOT NULL,
  `action_text` varchar(100) DEFAULT NULL,
  `action_url` varchar(500) DEFAULT NULL,
  `content` varchar(2000) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `metadata` varchar(2000) DEFAULT NULL,
  `notification_type` enum('APPLICATION_STATUS','CERTIFICATE_EXPIRING','CERTIFICATE_ISSUED','DANGER','EXAM_CANCELLED','EXAM_REMINDER','EXAM_RESULT','EXAM_SCHEDULED','INFO','MATERIAL_ADDED','PAYMENT_PENDING','PAYMENT_RECEIVED','SUCCESS','WARNING') NOT NULL,
  `is_read` bit(1) NOT NULL,
  `read_at` datetime(6) DEFAULT NULL,
  `reference_id` varchar(50) DEFAULT NULL,
  `reference_type` varchar(50) DEFAULT NULL,
  `title` varchar(200) NOT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `notifications`
--

INSERT INTO `notifications` (`id`, `action_text`, `action_url`, `content`, `created_at`, `metadata`, `notification_type`, `is_read`, `read_at`, `reference_id`, `reference_type`, `title`, `user_id`) VALUES
('050c375e-07d6-4f39-8641-7b3e1b5c454d', 'View result', '/app/exams/38bf5453-629e-40d8-987e-fa7540d2e64a/result', 'You scored 90.0% and earned the Certified Initiated in PMO certification.', '2025-12-01 10:05:14.165911', NULL, 'EXAM_RESULT', b'0', NULL, '38bf5453-629e-40d8-987e-fa7540d2e64a', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2'),
('06249cbb-6947-4686-b53a-5f0097c32604', 'Review Application', '/admin/applications/6ce432da-8e11-4415-a0ad-e451777ffec4', 'Candidate Luciano Cambing Alfredo submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Exam Only. Application code: APP-2026-000014. Please review and decide whether to approve or reject.', '2026-01-29 11:26:35.878710', NULL, 'APPLICATION_STATUS', b'1', '2026-01-29 11:27:32.026720', '6ce432da-8e11-4415-a0ad-e451777ffec4', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('077c6db6-0747-411c-87e5-f0dc87fffa4a', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2026-000014 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2026-01-29 11:52:18.567711', NULL, 'APPLICATION_STATUS', b'1', '2026-01-29 13:27:31.135976', '6ce432da-8e11-4415-a0ad-e451777ffec4', 'APPLICATION', 'Application approved! 🎉', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('084c36c9-de32-4478-9b74-3c9661ea621a', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000006 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-11-27 19:17:25.247164', NULL, 'APPLICATION_STATUS', b'0', NULL, '91ae78ad-ac1e-4416-a882-e0f5ad185d42', 'APPLICATION', 'Application approved! 🎉', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2'),
('09e5d552-39be-47a4-91e3-c1772780ae9f', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000007 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-11-26 12:16:13.160974', NULL, 'APPLICATION_STATUS', b'0', NULL, '6b8a5ced-9582-4e3a-bcbf-343ec351f3ba', 'APPLICATION', 'Application approved! 🎉', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('0ae980b2-e607-40f8-9905-7b7da8136b6a', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2025-11-16 20:47:29.581845', NULL, 'CERTIFICATE_ISSUED', b'1', '2026-01-24 13:02:31.015856', '243aa313-91fa-44c1-bef3-a92c32d90cdb', 'CERTIFICATE', 'Certificate Issued', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('0c291a44-1b36-4ae6-9a13-ba422767b1da', 'View result', '/app/exams/50bc96cd-df6c-4958-bd12-f26801ddaed6/result', 'You scored 85.0% and earned the Certified Initiated in PMO certification.', '2026-01-29 13:27:22.849439', NULL, 'EXAM_RESULT', b'1', '2026-01-29 13:28:42.992370', '50bc96cd-df6c-4958-bd12-f26801ddaed6', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('0d54ccb7-c08d-463e-8786-1d2e8997ed69', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-12-01T09:18Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000004. Good luck!', '2025-12-01 09:13:16.080682', NULL, 'EXAM_REMINDER', b'0', NULL, '039c4f6e-1e83-430e-9010-0c0650259c7d', 'EXAM', 'Exam Scheduled Successfully! 📅', 'a8c35c26-3c42-4fff-8342-4f9516676fbf'),
('1034261f-02c6-49eb-a5ca-59386eee72ce', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2026-01-29 14:21:25.659610', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '0856e080-a1ea-4100-b2fb-f2a0276dbf65', 'CERTIFICATE', 'Certificate Issued', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('128e0873-1f9b-4994-a3b4-a1b433b9676d', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000002 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-11-15 19:14:45.908090', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 19:39:56.456231', 'd9e26266-3c4c-40b3-9f3b-511ec7378931', 'APPLICATION', 'Application approved! 🎉', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('16932823-92f7-4485-b6f9-0a3cdaf5f753', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2025-12-01 09:38:50.487121', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, 'fac474d2-167a-4bd8-9d05-4bfc82e19505', 'CERTIFICATE', 'Certificate Issued', 'a2433ade-7a34-48ad-a98f-76b47c957d65'),
('194aff0a-9b17-4858-80a5-00c8c9e51de0', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000009 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-12-01 09:01:33.394057', NULL, 'APPLICATION_STATUS', b'0', NULL, 'a8a2ec24-edfe-42aa-8749-7cf37a4bdbbd', 'APPLICATION', 'Application approved! 🎉', 'a2433ade-7a34-48ad-a98f-76b47c957d65'),
('1b2622b6-a02e-414b-97c0-fcc4e8a9f9f8', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2026-000013 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2026-01-29 11:25:59.110799', NULL, 'APPLICATION_STATUS', b'1', '2026-01-29 11:28:19.450842', '92468670-d26c-44c7-8b90-1754f167a8f9', 'APPLICATION', 'Application approved! 🎉', '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('1eefbfc7-2d96-4881-a3f7-c7cf5e13d353', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000002 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-11-15 14:58:51.139864', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 15:01:45.820043', 'ce000488-ab5c-476d-bc07-8ec2b7098352', 'APPLICATION', 'Application approved! 🎉', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('2348d374-37da-476a-b3f3-807bd3a798e0', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-12-01T09:12Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000009. Good luck!', '2025-12-01 09:08:53.168168', NULL, 'EXAM_REMINDER', b'0', NULL, '1f7374c1-88ae-41cb-8872-da569d171040', 'EXAM', 'Exam Scheduled Successfully! 📅', 'a2433ade-7a34-48ad-a98f-76b47c957d65'),
('2769f7a0-953f-4d51-8e02-2772a13308e7', 'View result', '/app/exams/38b684a9-d424-4c2a-b2c1-2fdff97b00d2/result', 'Your exam result is available. Keep preparing and try again!', '2025-11-15 17:28:49.914392', NULL, 'EXAM_RESULT', b'1', '2025-11-15 17:30:41.551539', '38b684a9-d424-4c2a-b2c1-2fdff97b00d2', 'ATTEMPT', 'Exam result available: Certified Initiated in PMO', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('28424bf2-19b9-4c55-b4f5-1322e9bb35a2', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2026-000011 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2026-01-29 11:25:38.062586', NULL, 'APPLICATION_STATUS', b'1', '2026-01-29 12:00:35.157519', '25460fbc-7ce7-4a69-9797-a80726360b70', 'APPLICATION', 'Application approved! 🎉', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('28d9f868-89cc-4e1f-9e91-25440a2ddecf', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-11-16T19:40Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000002. Good luck!', '2025-11-15 19:41:04.023117', NULL, 'EXAM_REMINDER', b'1', '2026-01-24 13:02:31.015856', '50bad4eb-ff61-4ed3-9b2a-0f36ca745464', 'EXAM', 'Exam Scheduled Successfully! 📅', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('30f7a9b5-0162-4e45-a0cf-5fe6cae81a1d', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now schedule your certification exam when you are ready. Application code: APP-2025-000003.', '2025-11-15 20:38:04.669465', NULL, 'CERTIFICATE_ISSUED', b'1', '2025-11-15 20:38:52.811740', 'efd7b9e2-fcdb-4d04-b578-bec78bc8ba85', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('3552e4b7-2b57-49d8-ae26-7bce4562ea2c', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000003 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-11-15 20:38:00.826086', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 20:38:38.463569', 'efd7b9e2-fcdb-4d04-b578-bec78bc8ba85', 'APPLICATION', 'Application approved! 🎉', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('356dd261-4c50-4bc3-bdcf-4370d1680bed', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2026-02-03 09:13:24.442495', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, 'de9f09ad-2e85-416b-a5ae-e9a9584dba95', 'CERTIFICATE', 'Certificate Issued', '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('381d2729-1690-4b7f-8f12-751a2cd008a1', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now schedule your certification exam when you are ready. Application code: APP-2026-000014.', '2026-01-29 12:36:37.835952', NULL, 'CERTIFICATE_ISSUED', b'1', '2026-01-29 13:27:34.319751', '6ce432da-8e11-4415-a0ad-e451777ffec4', 'APPLICATION', 'Access Granted - Certification Available! 🎉', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('3ace1486-52ae-48c4-8a42-ace487bae856', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2025-12-01 09:52:32.504839', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '0ca06605-728a-4e5a-b665-b27c69af57e4', 'CERTIFICATE', 'Certificate Issued', 'a8c35c26-3c42-4fff-8342-4f9516676fbf'),
('3b7faa44-abfd-436b-a9a4-e8767e8fcc94', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now schedule your certification exam when you are ready. Application code: APP-2026-000013.', '2026-01-29 12:36:13.833169', NULL, 'CERTIFICATE_ISSUED', b'1', '2026-01-29 13:26:27.491866', '92468670-d26c-44c7-8b90-1754f167a8f9', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('3bd4c4c2-a7ac-46bb-99d5-d664a15ca373', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-11-16T20:46Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000002. Good luck!', '2025-11-16 20:45:42.694035', NULL, 'EXAM_REMINDER', b'1', '2026-01-24 13:02:31.015856', 'ffac118a-dc97-4916-90e4-015cdb776fe0', 'EXAM', 'Exam Scheduled Successfully! 📅', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('41be279b-0403-47bb-b5c9-2088957f7353', 'Review Application', '/admin/applications/6b8a5ced-9582-4e3a-bcbf-343ec351f3ba', 'Candidate Alexandre Afonso Panzo Manuel submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Course + Exam. Application code: APP-2025-000007. Please review and decide whether to approve or reject.', '2025-11-26 11:41:36.360362', NULL, 'APPLICATION_STATUS', b'1', '2025-11-26 12:16:07.740802', '6b8a5ced-9582-4e3a-bcbf-343ec351f3ba', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('445ecef4-1fe3-4365-884a-f068d755e73c', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now access the full e-learning course (modules, videos, quizzes) and schedule your certification exam when you are ready. Application code: APP-2025-000005.', '2025-11-27 19:18:39.758644', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '045465e2-1dfe-4649-ac8a-c543b53bdc44', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('452cdfd3-f4d7-4e87-9d2f-dc29f31d2aad', 'Review Application', '/admin/applications/efd7b9e2-fcdb-4d04-b578-bec78bc8ba85', 'Candidate Mauro Paulo Mateus submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Exam Only. Application code: APP-2025-000003. Please review and decide whether to approve or reject.', '2025-11-15 20:37:21.214688', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 20:37:51.561552', 'efd7b9e2-fcdb-4d04-b578-bec78bc8ba85', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('4b5adbdc-ffb8-4e42-b570-189cff3d792b', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2026-01-29 13:17:14.559482', NULL, 'CERTIFICATE_ISSUED', b'1', '2026-01-29 13:24:19.590844', '8fad388b-6c14-456b-8e7c-eceeef9682a8', 'CERTIFICATE', 'Certificate Issued', '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('4b7e1f28-90cc-41d2-95fe-c876a717036e', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2026-02-03T08:54Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2026-000010. Good luck!', '2026-02-03 08:53:38.708359', NULL, 'EXAM_REMINDER', b'0', NULL, '11164a40-fa52-4fb0-a8e1-288f446ab30c', 'EXAM', 'Exam Scheduled Successfully! 📅', '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('52b63b13-65d2-4a76-b3ce-0c08669b8dd9', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now access the full e-learning course (modules, videos, quizzes) and schedule your certification exam when you are ready. Application code: APP-2026-000010.', '2026-02-03 08:52:20.685622', NULL, 'CERTIFICATE_ISSUED', b'1', '2026-02-03 08:52:41.360367', '02c11e45-12e9-43d0-90a8-6d89ea9ed36f', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('54082b3c-573d-406d-8d92-003b34cf48d9', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2026-01-29T13:26Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2026-000012. Good luck!', '2026-01-29 13:23:45.848952', NULL, 'EXAM_REMINDER', b'0', NULL, 'c3b8aa76-94c6-428e-ae1d-4ee62d078cd7', 'EXAM', 'Exam Scheduled Successfully! 📅', '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('5938f164-202f-490f-8580-e859a89a1469', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now schedule your certification exam when you are ready. Application code: APP-2025-000002.', '2025-11-15 14:58:56.599965', NULL, 'CERTIFICATE_ISSUED', b'1', '2025-11-15 15:01:51.726464', 'ce000488-ab5c-476d-bc07-8ec2b7098352', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('5a2a3a8c-75c2-49a3-b1a2-c3092ff6f4b7', 'Review Application', '/admin/applications/91ae78ad-ac1e-4416-a882-e0f5ad185d42', 'Candidate Gisela Lukanda Fastudo de Castro Moreira submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Course + Exam. Application code: APP-2025-000006. Please review and decide whether to approve or reject.', '2025-11-26 11:37:42.493354', NULL, 'APPLICATION_STATUS', b'1', '2025-11-26 12:13:43.987020', '91ae78ad-ac1e-4416-a882-e0f5ad185d42', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('6057e741-a3fe-4e62-a42a-f5c46c878424', 'View My Applications', '/app/my-applications', 'Congratulations! Your application APP-2025-000001 for certification  has been approved. We will send payment instructions by email shortly. ', '2025-11-11 20:01:00.231305', NULL, 'APPLICATION_STATUS', b'1', '2025-11-11 20:01:55.547066', '379efeae-f268-43d3-ad91-526acc533a87', 'APPLICATION', 'Application Approved! 🎉', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('61188702-8ce4-4bbb-970b-6ec012bed88f', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now access the full e-learning course (modules, videos, quizzes) and schedule your certification exam when you are ready. Application code: APP-2025-000009.', '2025-12-01 09:01:37.388440', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, 'a8a2ec24-edfe-42aa-8749-7cf37a4bdbbd', 'APPLICATION', 'Access Granted - Certification Available! 🎉', 'a2433ade-7a34-48ad-a98f-76b47c957d65'),
('6210f771-322b-4fb9-8439-7dfe68a56b3c', 'View Application', '/admin/partners/applications/2f118400-9d96-458b-9ed6-0b09f21c92c8', 'A new partner application was submitted via the public form.\n\nLegal organization name: Alias dolore voluptas incididunt\nTrading name: Unde id est aliquid ipsum\nCountry of registration: Angola\nYear established: 9474\nOrganization type: Training Provider\nWebsite: https://www.wysimoqy.org.au\nHeadquarters address: Quos excepteur enim consequatur pariatur Eveniet nobis consequatur\nGeneral email: wenysywan@mailinator.com\nPhone number: +1 (595) 714-7503\nPrimary contact name: Qui odit tenetur laborum sint qu\nPrimary contact title: Quasi ipsa culpa veniam e\nPrimary contact phone: +1 (274) 521-2256\nPrimary contact email: cajagol@mailinator.com\nPartnership category: Academic Partner\nPartner benefits of interest: Certification Discounts, Participation In Benchmarking Surveys, Access To Maturity Assessment Tools\nPartnership rationale: Quia similique elit incididunt aut omnis itaque est fugit commodi dolore est qui et dolorem officia\nAuthorized representative name: Rerum voluptatem numquam incididunt\nAuthorized representative title: Enim corrupti sunt pariatur Rerum\nTerms acknowledged: Yes\nSubmitted at: 2025-11-14 09:26:31 UTC\n\nSign in to the admin portal to review and assign the application.', '2025-11-14 09:26:31.099209', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 06:21:02.941967', '2f118400-9d96-458b-9ed6-0b09f21c92c8', 'PARTNER_APPLICATION', 'New Partner Application - Alias dolore voluptas incididunt', '3d108c12-e04d-404e-967c-48612687b73a'),
('693a6bc6-c428-49a0-9819-08d69fd07d87', 'Review Application', '/admin/applications/ed288d18-eb36-4b1b-a98b-db254d9f2afc', 'Candidate Mauro Paulo Mateus submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Exam Only. Application code: APP-2025-000001. Please review and decide whether to approve or reject.', '2025-11-15 17:13:40.069855', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 17:14:51.953189', 'ed288d18-eb36-4b1b-a98b-db254d9f2afc', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('69e60e97-0d86-4ed2-8668-9a5ea14bacba', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now schedule your certification exam when you are ready. Application code: APP-2026-000011.', '2026-01-29 12:36:51.877107', NULL, 'CERTIFICATE_ISSUED', b'1', '2026-01-29 18:13:51.353219', '25460fbc-7ce7-4a69-9797-a80726360b70', 'APPLICATION', 'Access Granted - Certification Available! 🎉', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('6c65f7e6-5b47-480f-96ca-a2cefca72723', 'Review Application', '/admin/applications/92468670-d26c-44c7-8b90-1754f167a8f9', 'Candidate Ebenézer Vilola Cangondo submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Exam Only. Application code: APP-2026-000013. Please review and decide whether to approve or reject.', '2026-01-29 11:22:23.152410', NULL, 'APPLICATION_STATUS', b'1', '2026-01-29 11:25:54.838174', '92468670-d26c-44c7-8b90-1754f167a8f9', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('6da1c263-e405-417d-b4c5-ce161b853823', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2026-01-29T13:46Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2026-000014. Good luck!', '2026-01-29 13:45:28.844762', NULL, 'EXAM_REMINDER', b'1', '2026-01-29 13:46:16.299723', '62187fd8-0aa5-4865-a2ab-9a021d97a00b', 'EXAM', 'Exam Scheduled Successfully! 📅', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('6eba3c64-5539-4bb3-bea3-755bff04c099', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-11-15T20:45Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000003. Good luck!', '2025-11-15 20:39:56.663920', NULL, 'EXAM_REMINDER', b'1', '2025-11-15 20:44:43.217785', 'bc733851-2c60-4903-988e-a3e955972f53', 'EXAM', 'Exam Scheduled Successfully! 📅', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('70e3186c-9923-4add-9731-5daa6e7cb91f', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2025-12-01 10:08:11.912254', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '454867a4-6314-4d2a-ac2c-ddda2bc45c61', 'CERTIFICATE', 'Certificate Issued', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('73872aa5-c1ae-48d0-90ab-f0511aa766c4', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-11-11T21:04. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000001. Good luck!', '2025-11-11 20:03:30.424868', NULL, 'EXAM_REMINDER', b'1', '2025-11-11 20:08:32.233655', '84f7c0d4-93ef-440f-9ea2-8a08e48605e6', 'EXAM', 'Exam Scheduled Successfully! 📅', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('74396e95-5934-4bca-bc4d-1eff84ea21c2', 'View result', '/app/exams/f908d06f-3a8d-42fa-bb7e-6af08a530448/result', 'You scored 97.4% and earned the Certified Initiated in PMO certification.', '2026-01-29 13:17:14.565620', NULL, 'EXAM_RESULT', b'1', '2026-01-29 13:26:43.347582', 'f908d06f-3a8d-42fa-bb7e-6af08a530448', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('75771245-9126-453e-b5dc-4f80139cdc72', 'View result', '/app/exams/fca85377-56c2-40b0-a61c-010ab4d02943/result', 'You scored 87.5% and earned the Certified Initiated in PMO certification.', '2025-11-16 20:47:29.591629', NULL, 'EXAM_RESULT', b'1', '2026-01-24 13:02:31.015856', 'fca85377-56c2-40b0-a61c-010ab4d02943', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('7f770ed7-0452-480e-8e9a-b9fff66abcae', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now schedule your certification exam when you are ready. Application code: APP-2025-000001.', '2025-11-11 20:01:15.379964', NULL, 'CERTIFICATE_ISSUED', b'1', '2025-11-11 20:18:27.402476', '379efeae-f268-43d3-ad91-526acc533a87', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('7f82139c-4937-491e-87e9-6bddce2aaaab', 'Review Application', '/admin/applications/f43eda8e-42b6-4c38-bbd1-ac40973c8a6f', 'Candidate Lídia dos Prazeres Bequengue Dias Cadete Ica submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Course + Exam. Application code: APP-2025-000004. Please review and decide whether to approve or reject.', '2025-11-26 11:34:59.329841', NULL, 'APPLICATION_STATUS', b'1', '2025-11-26 12:13:16.072522', 'f43eda8e-42b6-4c38-bbd1-ac40973c8a6f', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('82d8aa00-c647-4111-9fe8-0e34b0082593', 'View result', '/app/exams/c7ca1092-9c03-4d8a-98ca-e42cdf54b71e/result', 'You scored 85.0% and earned the Certified Initiated in PMO certification.', '2026-02-03 09:13:24.447790', NULL, 'EXAM_RESULT', b'0', NULL, 'c7ca1092-9c03-4d8a-98ca-e42cdf54b71e', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('8302d6da-e00b-472e-be2e-6448ed6f5158', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000008 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-11-27 19:16:46.929342', NULL, 'APPLICATION_STATUS', b'0', NULL, '08ddd3e5-8057-4053-a175-89965a36ff1b', 'APPLICATION', 'Application approved! 🎉', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('8369f20f-abab-4380-9d58-d6ce6bbebb26', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2026-000010 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2026-01-28 11:19:43.289617', NULL, 'APPLICATION_STATUS', b'0', NULL, '02c11e45-12e9-43d0-90a8-6d89ea9ed36f', 'APPLICATION', 'Application approved! 🎉', '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('87c4d99b-b2c3-4da0-9d84-7ee1b14373bf', 'View result', '/app/exams/21505ce5-e9ce-4336-9eee-5b92ec2710ed/result', 'You scored 77.5% and earned the Certified Initiated in PMO certification.', '2026-01-29 14:17:29.583778', NULL, 'EXAM_RESULT', b'0', NULL, '21505ce5-e9ce-4336-9eee-5b92ec2710ed', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('8c19c21c-45dd-4b18-93d0-f34019b5e287', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2026-01-29T12:55Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2026-000011. Good luck!', '2026-01-29 12:39:51.039443', NULL, 'EXAM_REMINDER', b'1', '2026-01-29 18:14:37.013910', '6ead9d9b-7c40-4565-a9d5-429c0c7ba7b9', 'EXAM', 'Exam Scheduled Successfully! 📅', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('8e0ba395-0040-41ce-83e4-9065a2196642', 'Review Application', '/admin/applications/08ddd3e5-8057-4053-a175-89965a36ff1b', 'Candidate Emanuel Aldires Francisco Ambrósio submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Course + Exam. Application code: APP-2025-000008. Please review and decide whether to approve or reject.', '2025-11-27 12:38:45.864355', NULL, 'APPLICATION_STATUS', b'1', '2025-11-27 19:27:28.236898', '08ddd3e5-8057-4053-a175-89965a36ff1b', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('900fab6e-e424-4da3-b5a0-84340829e2fc', 'View Applications', '/admin/applications', 'Candidate Manuel do Rosário Isaac Cadete submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Exam Only. Application code: APP-2025-000001. Please review and decide whether to approve or reject.', '2025-11-11 20:00:10.076772', NULL, 'APPLICATION_STATUS', b'1', '2025-11-11 20:00:36.603262', '379efeae-f268-43d3-ad91-526acc533a87', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('9039685d-6bbf-4e95-91a7-a9f372aaea27', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now access the full e-learning course (modules, videos, quizzes) and schedule your certification exam when you are ready. Application code: APP-2025-000008.', '2025-11-27 19:17:57.666010', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '08ddd3e5-8057-4053-a175-89965a36ff1b', 'APPLICATION', 'Access Granted - Certification Available! 🎉', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('91fe8d9e-137f-48aa-b1f0-1742ee4fb815', 'View result', '/app/exams/18e46b1d-73c1-4f92-b33a-7754c7fff729/result', 'You scored 75.0% and earned the Certified Initiated in PMO certification.', '2025-12-01 10:08:11.915999', NULL, 'EXAM_RESULT', b'0', NULL, '18e46b1d-73c1-4f92-b33a-7754c7fff729', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('93f9a756-0225-4f97-9470-f88139c4da64', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-12-01T09:18Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000007. Good luck!', '2025-12-01 09:15:24.784847', NULL, 'EXAM_REMINDER', b'0', NULL, '67da7898-1396-4f7a-9483-71ddf9f689c3', 'EXAM', 'Exam Scheduled Successfully! 📅', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('942432d0-8ee0-4d6c-850b-693f947a308a', 'View result', '/app/exams/1e12da0e-4a2f-4f99-8e3c-e16280bbaf93/result', 'You scored 90.0% and earned the Certified Initiated in PMO certification.', '2025-12-01 09:38:50.494616', NULL, 'EXAM_RESULT', b'1', '2025-12-01 09:40:30.836270', '1e12da0e-4a2f-4f99-8e3c-e16280bbaf93', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', 'a2433ade-7a34-48ad-a98f-76b47c957d65'),
('946db61b-7451-4543-a4a1-c9f992199298', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now schedule your certification exam when you are ready. Application code: APP-2025-000002.', '2025-11-15 19:15:05.130724', NULL, 'CERTIFICATE_ISSUED', b'1', '2025-11-15 19:15:26.827096', 'd9e26266-3c4c-40b3-9f3b-511ec7378931', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('964ad6be-a6fa-4bc8-b226-40e219fb7891', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now access the full e-learning course (modules, videos, quizzes) and schedule your certification exam when you are ready. Application code: APP-2026-000012.', '2026-01-29 12:36:43.651162', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '5fc2402f-a484-41e3-8271-d8efb307aaf7', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('96e86ba7-f8c0-4653-b808-00533cbc06ff', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now access the full e-learning course (modules, videos, quizzes) and schedule your certification exam when you are ready. Application code: APP-2025-000006.', '2025-11-27 19:18:26.696528', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '91ae78ad-ac1e-4416-a882-e0f5ad185d42', 'APPLICATION', 'Access Granted - Certification Available! 🎉', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2'),
('972963a1-1565-41ce-be88-a455a6f5435e', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now access the full e-learning course (modules, videos, quizzes) and schedule your certification exam when you are ready. Application code: APP-2025-000004.', '2025-11-27 19:18:51.502087', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, 'f43eda8e-42b6-4c38-bbd1-ac40973c8a6f', 'APPLICATION', 'Access Granted - Certification Available! 🎉', 'a8c35c26-3c42-4fff-8342-4f9516676fbf'),
('98b7e7a2-593d-4bba-879e-6d729ef9dae0', 'Review Application', '/admin/applications/02c11e45-12e9-43d0-90a8-6d89ea9ed36f', 'Candidate Gabriel Bernardes Monnerat submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Course + Exam. Application code: APP-2026-000010. Please review and decide whether to approve or reject.', '2026-01-28 09:58:04.018580', NULL, 'APPLICATION_STATUS', b'1', '2026-01-28 11:19:21.718134', '02c11e45-12e9-43d0-90a8-6d89ea9ed36f', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('9d63bbc3-9ecf-471f-ae07-34aa7fee2266', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2026-01-29 14:17:29.577716', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '713846c7-7bf6-410e-bd7c-e9b700ca529e', 'CERTIFICATE', 'Certificate Issued', '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('9da54f32-e685-495f-a43f-f949c97c890e', 'View result', '/app/exams/2f37ca61-cdcd-4cdd-b494-3d8825e24827/result', 'You scored 90.0% and earned the Certified Initiated in PMO certification.', '2025-12-01 10:08:27.741978', NULL, 'EXAM_RESULT', b'0', NULL, '2f37ca61-cdcd-4cdd-b494-3d8825e24827', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('a2dd3909-cdd0-4a81-a775-4e77262e30dc', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2026-000012 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2026-01-29 11:27:35.800310', NULL, 'APPLICATION_STATUS', b'1', '2026-01-29 11:29:50.679665', '5fc2402f-a484-41e3-8271-d8efb307aaf7', 'APPLICATION', 'Application approved! 🎉', '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('a44909e8-8fa0-4c84-8e11-97d6e10d4902', 'Review Application', '/admin/applications/a8a2ec24-edfe-42aa-8749-7cf37a4bdbbd', 'Candidate Ricardo da Silva submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Course + Exam. Application code: APP-2025-000009. Please review and decide whether to approve or reject.', '2025-12-01 09:01:01.737113', NULL, 'APPLICATION_STATUS', b'1', '2025-12-01 09:01:22.179971', 'a8a2ec24-edfe-42aa-8749-7cf37a4bdbbd', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('a46f30a7-4849-4139-b716-7030bf2651e8', NULL, NULL, 'You have exhausted 1 attempt(s) for the Certified Initiated in PMO certification exam. Submit a new application to restart the process.', '2025-11-15 20:41:14.345973', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 20:44:39.888187', '85c04523-b855-452b-9114-6a17aefbeb8a', 'CERTIFICATION', 'Attempts exhausted - Certified Initiated in PMO', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('a6aeb985-b70b-4bb1-a479-e81186c4224d', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000001 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-11-15 17:14:56.751845', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 17:18:27.651831', 'ed288d18-eb36-4b1b-a98b-db254d9f2afc', 'APPLICATION', 'Application approved! 🎉', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('aa8cfac8-3aed-4211-8141-2a2f7e72c534', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2026-01-29T12:38Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2026-000013. Good luck!', '2026-01-29 12:37:12.716725', NULL, 'EXAM_REMINDER', b'1', '2026-01-29 13:26:37.202899', '0139d742-463a-49de-94b1-cd4c20ad4833', 'EXAM', 'Exam Scheduled Successfully! 📅', '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('adaea2c0-91cf-4e03-a20d-658dcdbd1436', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-12-01T09:18Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000008. Good luck!', '2025-12-01 09:16:28.898956', NULL, 'EXAM_REMINDER', b'0', NULL, '1c4e5d3c-1b50-4300-b9db-0eb638ac0d80', 'EXAM', 'Exam Scheduled Successfully! 📅', 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('b4ed4bcc-8efc-496c-a607-d2a44cd13ac5', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now access the full e-learning course (modules, videos, quizzes) and schedule your certification exam when you are ready. Application code: APP-2025-000007.', '2025-11-27 19:18:11.776694', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '6b8a5ced-9582-4e3a-bcbf-343ec351f3ba', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('b5bc1bec-300b-4fa5-b138-ddea6e91c504', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2025-12-01 10:08:27.738122', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '91a80de7-80ff-4b5d-b212-6f5b8c567d7c', 'CERTIFICATE', 'Certificate Issued', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('ba820c0b-45fc-4333-95b8-9bb29cb3893e', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-12-01T09:20Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000005. Good luck!', '2025-12-01 09:15:28.464315', NULL, 'EXAM_REMINDER', b'0', NULL, 'bca872e7-628e-4346-94fa-f72a62fc1333', 'EXAM', 'Exam Scheduled Successfully! 📅', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('bacc891e-ef17-41d3-8b4e-3958374b8db7', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000005 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-11-27 19:17:38.698999', NULL, 'APPLICATION_STATUS', b'0', NULL, '045465e2-1dfe-4649-ac8a-c543b53bdc44', 'APPLICATION', 'Application approved! 🎉', '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('bb2da3ef-51fd-475b-9e9e-445c44959460', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-12-01T09:15Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000006. Good luck!', '2025-12-01 09:12:16.556620', NULL, 'EXAM_REMINDER', b'0', NULL, '93a11bcc-5f72-4e96-b246-4131a3425ac4', 'EXAM', 'Exam Scheduled Successfully! 📅', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2'),
('bc39076a-85dd-45a3-8c4a-438db85b9169', 'Review Application', '/admin/applications/5fc2402f-a484-41e3-8271-d8efb307aaf7', 'Candidate Júlio Correia Félix submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Course + Exam. Application code: APP-2026-000012. Please review and decide whether to approve or reject.', '2026-01-29 11:22:16.916031', NULL, 'APPLICATION_STATUS', b'1', '2026-01-29 11:25:46.891155', '5fc2402f-a484-41e3-8271-d8efb307aaf7', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('bc4aa8d4-3862-435d-9f4b-0e60363a3d42', 'View result', '/app/exams/a11bea7f-6c96-4c8b-9aeb-856bc82f0776/result', 'You scored 90.0% and earned the Certified Initiated in PMO certification.', '2025-12-01 09:52:32.512050', NULL, 'EXAM_RESULT', b'0', NULL, 'a11bea7f-6c96-4c8b-9aeb-856bc82f0776', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', 'a8c35c26-3c42-4fff-8342-4f9516676fbf'),
('bed45f11-b5e4-4683-843e-8395df659843', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-11-15T17:25Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000001. Good luck!', '2025-11-15 17:23:39.216987', NULL, 'EXAM_REMINDER', b'1', '2025-11-15 17:27:25.433110', '2e300722-6319-45c8-86fb-5c3eedcfef94', 'EXAM', 'Exam Scheduled Successfully! 📅', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('c14cc4e3-2252-4a79-89fc-b3a7ded3291a', 'Review Application', '/admin/applications/25460fbc-7ce7-4a69-9797-a80726360b70', 'Candidate Edvaldo A. Cruz Pires submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Exam Only. Application code: APP-2026-000011. Please review and decide whether to approve or reject.', '2026-01-29 11:21:50.028421', NULL, 'APPLICATION_STATUS', b'1', '2026-01-29 11:26:06.940349', '25460fbc-7ce7-4a69-9797-a80726360b70', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('c17b3309-690f-4324-a3f1-6c0112f74ad7', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2026-01-29 13:27:22.845238', NULL, 'CERTIFICATE_ISSUED', b'1', '2026-01-29 13:52:20.921628', 'b7d7ff2a-8fa7-4c78-8bda-d2785a278d1c', 'CERTIFICATE', 'Certificate Issued', 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('cbcee55c-e15d-4bbb-b67a-f45814ab2dff', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2025-11-15T00:20. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2025-000001. Good luck!', '2025-11-14 23:19:29.571096', NULL, 'EXAM_REMINDER', b'1', '2025-11-15 19:40:31.662987', '5db5010f-b420-4012-b0f1-86235ad36ab2', 'EXAM', 'Exam Scheduled Successfully! 📅', '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('cc2a62f6-75c4-4693-b71b-8475a3dd0501', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2025-12-01 10:05:14.159025', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, 'e6cc41fe-ae75-4cad-a082-f3f14566ba1b', 'CERTIFICATE', 'Certificate Issued', 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2'),
('cecf829d-d3e2-4bd7-a5a5-da7b052c3f6b', 'View My Exams', '/app/exams', 'Your CI-PMO certification exam is scheduled for 2026-02-05T12:40Z. Duration: 60 minutes. You may access the exam up to 30 minutes before the scheduled start time. Application code: APP-2026-000014. Good luck!', '2026-01-29 12:39:40.623327', NULL, 'EXAM_REMINDER', b'1', '2026-01-29 13:27:36.791685', 'f0cc738c-841c-4d40-be08-5416bdbe1568', 'EXAM', 'Exam Scheduled Successfully! 📅', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('d077d8c2-5db1-4496-b5b2-209851d15742', 'View result', '/app/exams/bd2c2985-7a6c-4d43-b170-a8e482d91ebb/result', 'Your exam result is available. Keep preparing and try again!', '2025-11-15 20:41:14.352869', NULL, 'EXAM_RESULT', b'1', '2025-11-15 20:41:34.725141', 'bd2c2985-7a6c-4d43-b170-a8e482d91ebb', 'ATTEMPT', 'Exam result available: Certified Initiated in PMO', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('d53ef34b-9372-4caf-9056-e3ef34671081', 'View result', '/app/exams/6113d4d1-4e24-4400-a6e5-e99b9af6bcf2/result', 'You scored 87.5% and earned the Certified Initiated in PMO certification.', '2025-12-01 10:11:52.170077', NULL, 'EXAM_RESULT', b'0', NULL, '6113d4d1-4e24-4400-a6e5-e99b9af6bcf2', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('d8d26bee-73ab-459a-8d56-a03b69d9a0d1', NULL, NULL, 'You have exhausted 1 attempt(s) for the Certified Initiated in PMO certification exam. Submit a new application to restart the process.', '2025-11-15 17:28:49.907160', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 17:30:50.201181', '85c04523-b855-452b-9114-6a17aefbeb8a', 'CERTIFICATION', 'Attempts exhausted - Certified Initiated in PMO', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('d945e88b-74df-43b6-9032-6b0d86e804cc', 'Open My Applications', '/app/my-applications', 'Your payment was confirmed and access to the Certified Initiated in PMO certification journey is now available! You can now schedule your certification exam when you are ready. Application code: APP-2025-000001.', '2025-11-15 17:15:01.748406', NULL, 'CERTIFICATE_ISSUED', b'1', '2025-11-15 17:18:31.345468', 'ed288d18-eb36-4b1b-a98b-db254d9f2afc', 'APPLICATION', 'Access Granted - Certification Available! 🎉', '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('dfdacd1a-138f-45ec-b4e3-844aa537f2b6', 'Review Application', '/admin/applications/ce000488-ab5c-476d-bc07-8ec2b7098352', 'Candidate Mauro Paulo Mateus submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Exam Only. Application code: APP-2025-000002. Please review and decide whether to approve or reject.', '2025-11-15 14:58:06.057049', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 14:58:45.034021', 'ce000488-ab5c-476d-bc07-8ec2b7098352', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('e0b89a69-6569-4a00-8b53-845b715a8d29', 'Review Application', '/admin/applications/d9e26266-3c4c-40b3-9f3b-511ec7378931', 'Candidate Manuel do Rosário Isaac Cadete submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Exam Only. Application code: APP-2025-000002. Please review and decide whether to approve or reject.', '2025-11-15 19:12:50.817087', NULL, 'APPLICATION_STATUS', b'1', '2025-11-15 19:14:39.255657', 'd9e26266-3c4c-40b3-9f3b-511ec7378931', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a'),
('e3ded24f-9b6a-4a02-8861-d59d4dc33045', 'View result', '/app/exams/b58fe0f3-8b09-4ba8-b03f-49953a033abf/result', 'You scored 80.0% and earned the Certified Initiated in PMO certification.', '2026-01-29 14:21:25.664791', NULL, 'EXAM_RESULT', b'0', NULL, 'b58fe0f3-8b09-4ba8-b03f-49953a033abf', 'ATTEMPT', 'Congratulations! You passed the Certified Initiated in PMO exam', 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('e7c45170-7225-4abd-b832-94188e7bc556', 'View my applications', '/app/my-applications', 'Great news! Your application APP-2025-000004 for certification  has been approved. Payment instructions will arrive by email shortly. ', '2025-11-26 12:13:20.873995', NULL, 'APPLICATION_STATUS', b'0', NULL, 'f43eda8e-42b6-4c38-bbd1-ac40973c8a6f', 'APPLICATION', 'Application approved! 🎉', 'a8c35c26-3c42-4fff-8342-4f9516676fbf'),
('e8b8df45-1e6e-41a5-86ea-b68e46001107', 'View Certificate', '/app/certificates', 'Your certificate for Certified Initiated in PMO has been issued successfully!', '2025-12-01 10:11:52.163533', NULL, 'CERTIFICATE_ISSUED', b'0', NULL, '29ee6ca9-d45a-4087-9426-4689fcffa701', 'CERTIFICATE', 'Certificate Issued', '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('eee3fc0c-2134-4c27-8f89-f857bf924286', 'Review Application', '/admin/applications/045465e2-1dfe-4649-ac8a-c543b53bdc44', 'Candidate Adilson Capitango Viegas Moniz submitted an application for certification Certified Initiated in PMO (CI-PMO). Type: Course + Exam. Application code: APP-2025-000005. Please review and decide whether to approve or reject.', '2025-11-26 11:35:48.743134', NULL, 'APPLICATION_STATUS', b'1', '2025-11-26 12:13:24.654499', '045465e2-1dfe-4649-ac8a-c543b53bdc44', 'APPLICATION', 'New Certification Application Received', '3d108c12-e04d-404e-967c-48612687b73a');

-- --------------------------------------------------------

--
-- Estrutura para tabela `partner_applications`
--

CREATE TABLE `partner_applications` (
  `id` varchar(255) NOT NULL,
  `acknowledged_terms` bit(1) NOT NULL,
  `authorized_representative_name` varchar(150) NOT NULL,
  `authorized_representative_title` varchar(120) NOT NULL,
  `registration_country` varchar(120) NOT NULL,
  `general_email` varchar(180) DEFAULT NULL,
  `hq_address` varchar(500) DEFAULT NULL,
  `legal_name` varchar(200) NOT NULL,
  `organization_type` enum('CORPORATE_ENTERPRISE','GOVERNMENT_AGENCY','TRAINING_PROVIDER','UNIVERSITY_ACADEMIC_INSTITUTION') NOT NULL,
  `partnership_category` enum('ACADEMIC_PARTNER','ACCREDITED_TRAINING_AND_EXAM_PARTNER','CORPORATE_PARTNER','GOVERNMENT_PARTNER') NOT NULL,
  `partnership_rationale` tinytext NOT NULL,
  `phone_number` varchar(60) DEFAULT NULL,
  `primary_contact_email` varchar(180) NOT NULL,
  `primary_contact_name` varchar(150) NOT NULL,
  `primary_contact_phone` varchar(60) DEFAULT NULL,
  `primary_contact_title` varchar(120) DEFAULT NULL,
  `submitted_at` datetime(6) NOT NULL,
  `trading_name` varchar(200) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `website` varchar(255) DEFAULT NULL,
  `year_established` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `partner_applications`
--

INSERT INTO `partner_applications` (`id`, `acknowledged_terms`, `authorized_representative_name`, `authorized_representative_title`, `registration_country`, `general_email`, `hq_address`, `legal_name`, `organization_type`, `partnership_category`, `partnership_rationale`, `phone_number`, `primary_contact_email`, `primary_contact_name`, `primary_contact_phone`, `primary_contact_title`, `submitted_at`, `trading_name`, `updated_at`, `website`, `year_established`) VALUES
('2f118400-9d96-458b-9ed6-0b09f21c92c8', b'1', 'Rerum voluptatem numquam incididunt', 'Enim corrupti sunt pariatur Rerum', 'Angola', 'wenysywan@mailinator.com', 'Quos excepteur enim consequatur pariatur Eveniet nobis consequatur', 'Alias dolore voluptas incididunt', 'TRAINING_PROVIDER', 'ACADEMIC_PARTNER', 'Quia similique elit incididunt aut omnis itaque est fugit commodi dolore est qui et dolorem officia', '+1 (595) 714-7503', 'cajagol@mailinator.com', 'Qui odit tenetur laborum sint qu', '+1 (274) 521-2256', 'Quasi ipsa culpa veniam e', '2025-11-14 09:26:31.079592', 'Unde id est aliquid ipsum', '2025-11-14 09:26:31.079592', 'https://www.wysimoqy.org.au', 9474);

-- --------------------------------------------------------

--
-- Estrutura para tabela `partner_application_benefits`
--

CREATE TABLE `partner_application_benefits` (
  `application_id` varchar(255) NOT NULL,
  `benefit` enum('ACCESS_TO_MATURITY_ASSESSMENT_TOOLS','CERTIFICATION_DISCOUNTS','JOINT_EVENTS_WEBINARS_CONFERENCES','JOINT_RESEARCH_PUBLICATIONS','PARTICIPATION_IN_BENCHMARKING_SURVEYS') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `partner_application_benefits`
--

INSERT INTO `partner_application_benefits` (`application_id`, `benefit`) VALUES
('2f118400-9d96-458b-9ed6-0b09f21c92c8', 'ACCESS_TO_MATURITY_ASSESSMENT_TOOLS'),
('2f118400-9d96-458b-9ed6-0b09f21c92c8', 'CERTIFICATION_DISCOUNTS'),
('2f118400-9d96-458b-9ed6-0b09f21c92c8', 'PARTICIPATION_IN_BENCHMARKING_SURVEYS');

-- --------------------------------------------------------

--
-- Estrutura para tabela `password_reset_tokens`
--

CREATE TABLE `password_reset_tokens` (
  `id` varchar(255) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `expires_at` datetime(6) NOT NULL,
  `token` varchar(255) NOT NULL,
  `used` bit(1) NOT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `payments`
--

CREATE TABLE `payments` (
  `id` varchar(255) NOT NULL,
  `amount` decimal(10,2) NOT NULL,
  `completed_at` datetime(6) DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `currency` varchar(3) NOT NULL,
  `external_id` varchar(100) DEFAULT NULL,
  `metadata` varchar(2000) DEFAULT NULL,
  `payment_type` enum('BANK_TRANSFER','BOLETO','CREDIT_CARD','DEBIT_CARD','OTHER','PAYPAL','PIX','STRIPE') NOT NULL,
  `receipt_number` varchar(50) DEFAULT NULL,
  `receipt_url` varchar(500) DEFAULT NULL,
  `reference_id` varchar(50) NOT NULL,
  `reference_type` varchar(50) NOT NULL,
  `session_id` varchar(100) DEFAULT NULL,
  `status` enum('CANCELED','COMPLETED','FAILED','PENDING','PROCESSING','REFUNDED') NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `questions`
--

CREATE TABLE `questions` (
  `id` varchar(255) NOT NULL,
  `active` bit(1) NOT NULL,
  `content` varchar(5000) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `difficulty` enum('EASY','EXPERT','HARD','MEDIUM') NOT NULL,
  `domain` varchar(100) NOT NULL,
  `explanation` varchar(5000) DEFAULT NULL,
  `question_type` enum('MULTIPLE_CHOICE','SINGLE_CHOICE','TRUE_FALSE') NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL,
  `certification_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `questions`
--

INSERT INTO `questions` (`id`, `active`, `content`, `created_at`, `difficulty`, `domain`, `explanation`, `question_type`, `updated_at`, `version`, `certification_id`) VALUES
('02de7bc8-1fa3-4f8a-9a2d-db376aaafda1', b'1', 'Um PMO preparado para o futuro integra:', '2025-11-30 20:45:02.525897', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-12-01 06:39:12.495383', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('0666facb-fea3-4940-a973-bcc54ada0647', b'1', 'A principal diferença entre resultados e benefícios é que:', '2025-11-30 20:23:04.514538', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:06:46.369748', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('0a4c4c3a-c139-481b-8ed5-20388123bb75', b'1', 'Qual ferramenta de governança vincula diretamente os projetos à estratégia organizacional?', '2025-11-30 20:20:19.100314', 'EASY', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 22:56:32.858783', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('0dcae25e-de0a-4d08-90a4-0c5b67df1b3e', b'1', '(Resposta múltipla) Quais DUAS ferramentas são mais relevantes para monitorar benefícios?', '2025-11-30 20:36:43.308758', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'MULTIPLE_CHOICE', '2025-11-30 22:59:48.110280', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('1410448b-07f1-4638-b1ac-46c5533cc755', b'1', 'Uma organização implementa um processo formal para garantir que os benefícios esperados de cada projeto sejam claramente definidos, acompanhados ao longo do ciclo de vida e comparados com o valor efetivamente obtido após a entrega. Esse processo recebe o nome de Gestão da Realização de Benefícios e envolve principalmente:', '2025-11-30 21:19:23.192401', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:01:48.167861', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('147ef730-d25b-4b51-af79-3e5d229c0ecd', b'1', 'Em contextos ágeis, o PMO deve:', '2025-11-30 20:23:32.685242', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:14:44.128697', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('17090bb5-2ef0-43ca-ad1e-3150da9b661e', b'1', 'Qual ferramenta ajuda a visualizar a divisão do trabalho para entrega?', '2025-11-30 20:32:31.251731', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:20:06.111923', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('17b93c13-2611-4a81-a3d7-17a699eedcd9', b'1', 'Um projeto de construção de um novo hospital concluiu a fase de implementação. Foram entregues edifícios, sistemas de TI, equipamentos e materiais clínicos conforme o plano. Antes de avaliar o valor gerado, o PMO precisa diferenciar claramente o que são \'resultados\' do projeto. Nesse contexto, os resultados são definidos como:', '2025-11-30 21:16:53.451126', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:19:23.749839', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('17bbf5e8-3838-4c2a-9439-96aadb90fae0', b'1', 'Excluir grupos marginalizados das decisões do projeto viola:', '2025-11-30 20:40:04.967211', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-11-30 22:45:06.169802', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('1a2ee37c-1f24-466a-b59a-7970a2d56d3f', b'1', 'A expressão “PMO como um facilitador estratégico” significa:', '2025-11-30 20:08:14.866604', 'EASY', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 22:51:08.250043', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('1da98368-6930-4d1f-b7ba-6a7ca5709794', b'1', 'Uma grande empresa está a preparar um relatório integrado para investidores internacionais. O PMO é encarregado de consolidar:\n- indicadores de impacto ambiental (emissões, consumo de água, resíduos),\n- indicadores sociais (segurança e saúde no trabalho, diversidade, relação com comunidades),\n- e indicadores de governança (composição do conselho, ética, compliance, transparência na decisão de investimentos).\n\nDurante a reunião, o CFO comenta:\n“Tudo isto faz parte da agenda de ESG que os nossos investidores estão a exigir, e o PMO precisa de garantir que os projetos reflitam esses compromissos.”\n\nNo contexto das práticas de PMO, o foco de ESG está CORRETAMENTE descrito em:', '2025-11-30 20:51:21.594428', 'HARD', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-12-01 06:48:07.281205', 2, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('208d6b75-a87e-482f-89e5-c8622d920b7c', b'1', 'Num grande programa de transformação digital, diferentes equipas utilizam métodos preditivos, ágeis e híbridos. A alta direção quer garantir que, independentemente do método utilizado, haja supervisão adequada, alinhamento às prioridades e suporte à resolução de impedimentos. O papel principal do PMO na entrega é:', '2025-11-30 21:18:52.538770', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:16:23.107019', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('21494674-daea-4b4d-b915-b7e7a4e82d93', b'1', 'Qual risco surge quando os PMOs adotam IA sem testar viés?', '2025-11-30 20:52:16.497157', 'EASY', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-12-01 06:42:52.351871', 2, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('271f3fdf-d52b-43f5-9dd0-9bede84d5bfa', b'1', 'Num programa de transformação organizacional, o PMO propõe introduzir novas formas de trabalho, novas ferramentas digitais e novos modelos de governança, sempre adaptando essas inovações às características culturais locais. Essa visão de mudança é melhor descrita como inovação em PMOs, entendida como:', '2025-11-30 21:50:41.737164', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-11-30 23:17:55.200295', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('275d1d2b-ee66-4b21-b45c-79f00ef1db88', b'1', 'Descreva o público-alvo da certificação CI-PMO.', '2025-11-30 19:57:44.902859', 'EASY', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 22:51:36.235797', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('2bd39828-5c7f-46b0-b399-101bcc8890e8', b'1', '(Resposta múltipla) Quais DOIS pilares pertencem ao Framework GPMOi?', '2025-11-30 20:09:12.501283', 'EASY', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'MULTIPLE_CHOICE', '2025-11-30 22:50:14.646081', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('35c98570-b6ca-41cc-ab1b-5f7c409161ca', b'1', 'Orientação de valor significa:', '2025-11-30 20:34:32.654177', 'EASY', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-12-01 09:04:05.411987', 2, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('3c55be4e-75ba-4c1b-82b0-853c9519b673', b'1', 'Um PMO implementa painéis baseados em IA para prever atrasos, riscos e tendências de benefícios. A diretoria, no entanto, exige que os critérios e dados utilizados sejam compreensíveis, auditáveis e livres de viés injustificado. Ao adotar esses painéis, o PMO deve garantir que:', '2025-11-30 21:43:25.005353', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-12-01 06:38:53.664429', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('4299a1a1-1662-4795-8380-3fbe2f0ac30f', b'1', 'Durante uma reunião com o CEO, o diretor de PMO precisa explicar por que o PMO é essencial numa organização que passa por transformação estratégica. Ao descrever o valor atual de um PMO moderno, ele afirma que o PMO:', '2025-11-30 21:02:49.992211', 'MEDIUM', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 23:13:19.889967', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('45189219-4dc9-4672-a135-18d014382b3f', b'1', 'Respeitar os calendários culturais significa:', '2025-11-30 20:38:08.508065', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-11-30 23:22:47.261928', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('48c5a0a6-069c-4511-bd64-cd07592de3c9', b'1', 'Durante uma crise num programa estratégico, ninguém sabe claramente quem tem autoridade para decidir a suspensão temporária de projetos. Alguns pensam que é o gestor de projeto, outros acham que é o diretor executivo. O PMO percebe que falta um artefato que descreva níveis de autoridade, caminhos de escalonamento e responsabilidades decisórias. A ferramenta que esclarece quem decide o quê e em qual nível de escalonamento é a:', '2025-11-30 21:12:43.372758', 'MEDIUM', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 23:11:19.447889', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('50127fef-b8c7-4f54-bc3c-2a860a7eaf13', b'1', 'Após testar novas práticas de inovação em alguns projetos-piloto, o PMO deseja expandir essas abordagens para outros programas e portfólios, garantindo coerência e governança durante a expansão. Dentro do Ciclo GPMO, a fase que enfatiza a escalabilidade da inovação em todos os portfólios é:', '2025-11-30 21:42:31.690538', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-11-30 23:10:10.234759', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('519bef57-6f85-42b0-bced-9b18b3cddb0a', b'1', 'Ao introduzir um programa de desenvolvimento regional, o PMO decide incluir anciãos e líderes tradicionais na estrutura de governança, garantindo que suas vozes sejam ouvidas nas principais decisões. Essa prática reforça o reconhecimento das estruturas culturais existentes. A integração dos anciãos da comunidade na governança do PMO representa:', '2025-11-30 21:35:51.967281', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-11-30 23:08:50.687952', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('5524f43e-5224-4bdd-b5da-1a03797d94d6', b'1', 'O conselho de administração reclama que recebe relatórios fragmentados e pouco claros, sem uma visão consolidada do desempenho do portfólio. O PMO decide, então, criar mecanismos visuais e regulares para apresentação de dados, priorizações e decisões, de forma a fortalecer a transparência nas tomadas de decisão. A prática de governança que garante essa transparência é:', '2025-11-30 21:14:25.915270', 'HARD', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-12-01 06:31:08.529362', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('580a1a41-fc48-4978-899b-4958e023f856', b'1', 'Num workshop sobre métodos de entrega, o PMO apresenta diferentes abordagens reconhecidas em boas práticas de gestão de projetos e portfólios. Para estimular a escolha adequada ao contexto, o facilitador destaca duas abordagens formais que combinam práticas estruturadas e adaptativas. As DUAS abordagens de entrega reconhecidas em PMOs são:', '2025-11-30 21:16:28.248389', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'MULTIPLE_CHOICE', '2025-11-30 23:18:13.975606', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('58c03d54-1388-4b8c-9219-fa154f7707d1', b'1', '(Resposta múltipla) Quais são os DOIS tipos de governança reconhecidos na prática do PMO?', '2025-11-30 20:22:11.019328', 'EASY', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'MULTIPLE_CHOICE', '2025-11-30 22:50:44.768950', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('5e2ee033-18ef-49aa-b2ff-e3ae725d9ded', b'1', 'Para responder à crescente carga de informação, um PMO decide introduzir automação em vários processos. O objetivo principal é liberar tempo dos profissionais para análises estratégicas e interação com stakeholders, reduzindo o esforço operacional repetitivo. A automação em PMOs deve melhorar principalmente:', '2025-11-30 21:38:42.097362', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-12-01 06:35:11.534071', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('5f4de645-54d0-488e-b3ed-47a098b935ad', b'1', 'Um PMO que inclui os mais velhos na tomada de decisões demonstra:', '2025-11-30 20:39:36.476232', 'EASY', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-12-01 06:32:55.540797', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('64fb7049-13d0-4b9e-b9a0-996a0c8e1796', b'1', 'A automação em PMOs deve ser aplicada principalmente a:', '2025-11-30 20:49:17.519471', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-11-30 23:04:03.831898', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('661eeccc-6ba3-4ffd-be04-2c26a9fd4841', b'1', 'Ana trabalha há um ano num escritório de projetos e quer crescer na carreira apoiando PMOs. Ela procura uma certificação que a ajude a construir uma base sólida em governança, estruturação e entrega de PMO antes de assumir funções mais avançadas. Nesse contexto, a certificação CI-PMO prepara profissionais para:', '2025-11-30 21:02:13.124412', 'MEDIUM', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 23:07:02.055590', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('6cc1f45a-e5a5-4014-840c-823f93ce7d0e', b'1', 'A governança de entrega ágil difere da governança de entrega preditiva porque:', '2025-11-30 20:35:21.531382', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:06:03.221670', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('6cfa0698-bfb1-424d-9af7-464081e33d63', b'1', 'Ao revisar a governança de um portfólio estratégico, o PMO precisa garantir que as decisões de alto impacto sejam apoiadas por estruturas formais, com papéis claros. Em particular, a organização precisa de um grupo que patrocine a direção estratégica e de um outro que tome decisões sobre prioridades, riscos e recursos. As DUAS funções essenciais de governança dentro dos PMOs que cumprem esses papéis são:', '2025-11-30 21:11:12.589525', 'MEDIUM', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'MULTIPLE_CHOICE', '2025-11-30 23:09:15.344169', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('71dfce07-e750-48d4-8c76-376ceca5dc27', b'1', 'A governança em PMOs existe para garantir:', '2025-11-30 20:09:53.520281', 'MEDIUM', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 23:06:27.705790', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('71f02770-e30e-4cd6-a51c-25cee0c7f686', b'1', 'Uma empresa do setor financeiro enfrenta disrupções tecnológicas constantes, pressões regulatórias relacionadas a sustentabilidade e mudanças rápidas nas expectativas dos clientes. O PMO é desafiado a manter a entrega de valor mesmo em meio a crises e mudanças. Um PMO preparado para o futuro garante que:', '2025-11-30 21:38:16.617322', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-11-30 23:03:05.394619', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('7481b1ec-e880-4b27-afdc-4bc0d0837920', b'1', 'Uma organização ignora sistematicamente impactos ambientais e sociais nos seus projetos, priorizando apenas prazos e custos. Com o tempo, enfrenta protestos públicos, perda de clientes e questionamentos de reguladores. Ao ignorar o ESG na entrega do PMO, surge o risco de:', '2025-11-30 21:47:08.776588', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-11-30 23:02:08.944984', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('79b70f77-72a9-447a-b273-3ad343d7ad37', b'1', 'Qual fase do Ciclo GPMO garante resiliência e melhoria contínua?', '2025-11-30 20:49:56.804387', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-11-30 22:42:27.474757', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('7a04bfbd-4944-4184-a543-aa4ff5431e0b', b'1', 'Uma empresa de grande porte possui um PMO responsável apenas pelos projetos de TI, enquanto outros setores, como Marketing e Operações, têm estruturas próprias. Esse PMO atua dentro de uma área específica do negócio e não tem mandato sobre toda a organização. Nesse cenário, esse PMO é melhor descrito como um PMO:', '2025-11-30 21:13:19.603860', 'MEDIUM', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 23:12:27.407189', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('7c01121d-b95a-47ea-9040-6b29ee99b563', b'1', 'Ao desenhar um roadmap de maturidade para os próximos cinco anos, o PMO define ações que garantam adaptação a crises, aprendizado contínuo e alinhamento com sustentabilidade e ESG. As DUAS práticas que sustentam um PMO preparado para o futuro são:', '2025-11-30 21:36:56.730750', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'MULTIPLE_CHOICE', '2025-11-30 23:07:55.543644', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549', b'1', 'Após a entrega do hospital, a comunidade começa a sentir melhorias no acesso à saúde, redução de filas e maior qualidade no atendimento. O governo percebe que esses efeitos positivos estão alinhados às metas nacionais de bem-estar social. Quando o PMO descreve esses efeitos como \'benefícios\', está se referindo a:', '2025-11-30 21:17:33.054817', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:09:49.571526', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('83ea719a-fafc-4899-8e76-d0c168575a82', b'1', 'Um PMO atua em vários países, com culturas, línguas e histórias de exclusão diferentes. A liderança exige que todas as práticas do PMO sejam desenhadas de forma a incluir grupos historicamente marginalizados, respeitar tradições locais e garantir decisões justas para todos. O princípio profissional que orienta essa adaptação com justiça e inclusão é:', '2025-11-30 21:06:53.135086', 'EASY', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-12-01 06:37:08.725848', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('85fc36f3-8f45-483c-8461-080b6e79927b', b'1', 'Durante uma revisão com o CFO, o PMO é questionado sobre onde está formalizado quem é responsável por capturar, atualizar e reportar os benefícios esperados de cada projeto ao longo do tempo. O artefato que organiza essas informações de forma estruturada, garantindo responsabilização pela entrega do valor esperado, é o:', '2025-11-30 21:20:43.873383', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:14:25.172653', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('88822f99-73ca-477a-a726-30f2d05a1d3b', b'1', 'Os caminhos de escalonamento na governança garantem:', '2025-11-30 20:19:45.331118', 'EASY', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 22:55:57.666640', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('8bf3fc5c-ee88-4e2b-aabd-c442b0e81437', b'1', 'Em organizações familiares, a resolução de conflitos frequentemente requer:', '2025-11-30 20:39:05.903016', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-11-30 23:15:19.833960', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('8d960f6f-acb4-43c0-89aa-7e2ec8be0c52', b'1', 'Qual princípio de comportamento profissional garante o respeito à diversidade cultural nas práticas de PMO?', '2025-11-30 20:06:05.328946', 'EASY', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 22:57:31.916729', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('920d60e9-297e-4131-acba-0b211c16634d', b'1', 'Uma organização multinacional, com operações em diferentes culturas e tradições, precisa de um framework de PMO que funcione tanto em países altamente regulados quanto em contextos mais informais. Ao comparar opções, o conselho pergunta qual diferencial torna o GPMO Framework™ especialmente adequado para esse cenário. O diferencial exclusivo do GPMO é:', '2025-11-30 21:04:18.808449', 'MEDIUM', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 23:01:27.258263', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('9551f23f-5fc4-4ef8-bdcb-417b11102f9b', b'1', 'Qual estilo de engajamento das partes interessadas é mais apropriado em culturas de tradição oral?', '2025-11-30 20:40:37.071293', 'EASY', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-12-01 06:37:33.666547', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('98d34473-26d2-41fb-b6ff-8404e6556252', b'1', 'Ao elaborar um Código de Conduta para profissionais certificados pelo GPMOi, a equipa precisa selecionar princípios de comportamento profissional que promovam ética, responsabilidade e visão de futuro. Analisando a lista de princípios, identificam-se dois que fazem parte explícita dos Princípios de Comportamento Profissional do GPMOi. Esses dois princípios são:', '2025-11-30 21:08:02.312557', 'MEDIUM', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'MULTIPLE_CHOICE', '2025-11-30 23:08:13.545140', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('a357a043-6668-4da0-a4cc-406be5331cda', b'1', 'Em determinado país, colheitas, festivais religiosos e épocas de migração influenciam diretamente a disponibilidade de comunidades e autoridades locais. Um PMO que ignora esses períodos marca reuniões críticas em datas culturalmente inadequadas, gerando ausência de decisores e atrasos. Os calendários sazonais afetam os PMOs porque:', '2025-11-30 21:24:04.335090', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-11-30 23:15:02.262702', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23', b'1', 'Um PMO que utiliza painéis de IA deve garantir:', '2025-11-30 20:50:34.768649', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-12-01 06:57:32.867251', 2, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('a659cf74-74fb-4853-89d7-0f8b28f510fa', b'1', 'Um PMO ignora deliberadamente as tradições locais, não escuta líderes comunitários e insiste em impor práticas globais sem adaptação cultural. Com o tempo, as comunidades desconfiam dos projetos e alguns grupos boicotam as iniciativas. Os DOIS riscos que ocorrem quando a cultura é ignorada nas práticas de PMO são:', '2025-11-30 21:22:19.543381', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'MULTIPLE_CHOICE', '2025-12-01 06:38:29.592811', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('a9842987-f52e-4921-9094-4eebf670ac53', b'1', 'Durante a formação de um comitê de governança de projetos, uma empresa exclui sistematicamente mulheres e minorias de qualquer posição decisória, mesmo tendo profissionais qualificados disponíveis. Além de gerar insatisfação interna e risco reputacional, essa prática viola diretamente o princípio:', '2025-11-30 21:26:26.516554', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-11-30 23:10:40.581691', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('a9a9ef9f-a737-4aee-bcbf-f735881cbd67', b'1', 'Numa auditoria interna, vários gestores classificam o PMO como \'burocrático\'. Eles reclamam de controles excessivos, formulários que não agregam valor e reuniões em que nada é decidido. Após a análise, conclui-se que a principal crítica é que o PMO:', '2025-11-30 21:07:24.962888', 'HARD', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-12-01 06:30:08.677947', 2, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('abca00d5-fca5-43f1-b3b5-1f1fe1532f70', b'1', 'Se um projeto gerou resultados, mas as partes interessadas não observaram melhorias, qual área falhou?', '2025-11-30 20:33:20.358489', 'EASY', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-12-01 06:33:34.973936', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('b1d842bc-f1a6-47a8-9f67-0cfbb75a812b', b'1', 'Numa reunião com investidores, o PMO precisa demonstrar que os projetos da organização consideram impactos ambientais, relações com a sociedade e estruturas de governança responsáveis. Ao explicar como esses elementos são integrados, o PMO está a falar de práticas de ESG, que garantem que:', '2025-11-30 21:44:10.744500', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-11-30 23:24:02.148392', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('b37fed84-73e2-48b5-acb9-decfa1e4798e', b'1', 'Um PMO Diretivo difere de outros tipos de PMO porque:', '2025-11-30 20:11:37.864375', 'EASY', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-12-01 06:37:57.193315', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('b53b240a-4cd5-48a2-b0e9-03733a91a401', b'1', 'Numa empresa situada em cultura fortemente individualista, os colaboradores valorizam autonomia, responsabilidade pessoal e reconhecimento individual pelos resultados. Ao desenhar o plano de engajamento de stakeholders, o PMO leva isso em conta. Em culturas individualistas, o engajamento das partes interessadas frequentemente enfatiza:', '2025-11-30 21:24:37.581956', 'HARD', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-12-01 09:03:42.186715', 3, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('ba06689e-20f9-48f9-834c-21f4da657e76', b'1', 'O Framework GPMOi é composto por:', '2025-11-30 20:05:26.235311', 'EASY', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 22:55:21.821091', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('bf3799b9-a459-4f8c-88ea-f06dfb745599', b'1', 'Um Registro de Benefícios é usado para:', '2025-11-30 20:24:10.079407', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:12:48.701942', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('c5847815-83c9-4eb2-9f8f-43e730a1811f', b'1', '(Resposta múltipla) Quais DUAS práticas sustentam um PMO preparado para o futuro?', '2025-11-30 20:43:09.049801', 'MEDIUM', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'MULTIPLE_CHOICE', '2025-11-30 23:00:24.230735', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('c7c20a61-79e7-49a2-a270-b56271cf3d7a', b'1', 'Um projeto de infraestrutura é implementado numa comunidade em que a identidade coletiva é mais importante do que o indivíduo. Quando surgem conflitos sobre o uso de terras, o PMO percebe que impor decisões unilaterais aumenta a tensão. Em culturas coletivistas, a resolução de conflitos depende principalmente de:', '2025-11-30 21:25:09.286420', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-11-30 23:14:03.036244', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('c7c653a8-4d9a-4af7-93da-342dcc1d6bff', b'1', 'O mapeamento de stakeholders vai além da influência e do interesse, incluindo:', '2025-11-30 20:37:41.963994', 'EASY', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-12-01 06:34:22.292062', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('d0484a45-1cfa-46c0-a5fd-e6d8be6dae7f', b'1', 'O principal papel de um PMO em organizações modernas é:', '2025-11-30 19:59:38.531392', 'EASY', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 22:55:42.285867', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('d3a4fb92-e87c-419b-92a8-736b83362824', b'1', 'Na hierarquia organizacional, um PMO Corporativo (EPMO) opera em:', '2025-11-30 20:16:38.463446', 'MEDIUM', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 23:15:56.337903', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('d4d2e09b-3851-4484-9a88-f03eccf42323', b'1', 'Uma estrutura de governança deve equilibrar:', '2025-11-30 20:18:26.196381', 'EASY', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 22:49:26.812329', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('d526d321-3570-4838-a376-1dc4aa0161df', b'1', 'Uma empresa decidiu criar um novo PMO e já concluiu a fase inicial de entendimento do contexto, das partes interessadas e da cultura organizacional. Agora, a equipa do PMO está a desenhar a estrutura formal, definindo funções, governança, fluxos de decisão e ferramentas a serem usadas. No Ciclo GPMO, essa etapa corresponde à fase em que se deve:', '2025-11-30 21:06:12.623775', 'MEDIUM', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 23:11:49.348880', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('d5c647d1-7e80-4fd0-96e7-8d9b33015dff', b'1', 'No Ciclo GPMO, a fase de Varredura/Analise concentra-se em:', '2025-11-30 20:06:52.784040', 'EASY', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 22:54:59.707553', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('d94707de-03b1-4d50-bd84-d50a431d8187', b'1', 'Uma organização está a expandir as suas operações para uma nova região com forte identidade cultural e estruturas tradicionais de autoridade. Antes de lançar projetos, o PMO decide mapear quem influencia decisões, quais grupos podem apoiar ou bloquear iniciativas e como expectativas culturais podem afetar o sucesso. Os mapas de stakeholders são essenciais porque:', '2025-11-30 21:22:52.486068', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-11-30 23:02:35.059623', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('dbd5841f-3236-4881-8879-ec8fbc635615', b'1', 'Uma empresa de tecnologia opera num mercado altamente volátil, em que as necessidades dos clientes mudam rapidamente. O PMO precisa escolher um método de entrega que permita ajustar escopo e prioridades de forma frequente, em resposta a novas informações e mudanças de contexto. O método de entrega mais flexível para ambientes incertos é:', '2025-11-30 21:18:18.032241', 'MEDIUM', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-11-30 23:12:08.254138', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('df6cfbfa-587a-4507-b8e1-8f729cfd5fc8', b'1', 'Qual abordagem é mais apropriada para a resolução de conflitos em culturas coletivistas?', '2025-11-30 20:38:40.829212', 'EASY', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-12-01 06:35:34.149461', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('dfb76f4f-00a8-411c-aeab-9af4a2c9f036', b'1', 'Qual documento de governança estabelece a legitimidade e o escopo do PMO?', '2025-11-30 20:14:50.551919', 'EASY', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 22:56:15.204671', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('e57575cf-f563-4930-ac0b-68e14f4c6d3e', b'1', 'Qual princípio de comportamento profissional garante a confiabilidade das informações e a credibilidade das decisões?', '2025-11-30 20:07:42.723014', 'EASY', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-11-30 22:56:49.557265', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('e6ed47fe-d014-4e8c-af87-f9d4fb69f007', b'1', 'Numa região em que grande parte da tradição é transmitida por histórias, contos e diálogo informal, o PMO percebe que relatórios escritos extensos não são suficientes para ganhar apoio. Em culturas de tradição oral, uma forma de comunicação que pode ser mais eficaz é:', '2025-11-30 21:35:00.663103', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'SINGLE_CHOICE', '2025-11-30 23:23:19.854003', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('e8da5925-4c3a-4c09-8890-cad0e4e2c26b', b'1', 'Numa revisão de portfólio, a diretoria percebe que um dos PMOs atua apenas fornecendo templates e orientações, enquanto outro PMO verifica o cumprimento de padrões, aprova planos e pode bloquear projetos que não atendam aos critérios estabelecidos. Este segundo PMO é classificado como \'PMO de Controle\' porque:', '2025-11-30 21:11:52.222107', 'MEDIUM', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 23:25:47.527307', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('e982f65e-e626-4926-b71f-f93ef0af61ec', b'1', 'Um projeto de implementação de um novo sistema de TI é entregue dentro do prazo e do orçamento, com todas as funcionalidades previstas. No entanto, meses depois, a maioria dos funcionários continua a utilizar planilhas antigas e evita o novo sistema. Apesar dos resultados, os benefícios não foram percebidos nem capturados. Essa situação reflete principalmente falhas em:', '2025-11-30 21:21:40.455460', 'HARD', 'Domínio 3: Sensibilização para a Entrega e Benefícios', NULL, 'SINGLE_CHOICE', '2025-12-01 09:04:36.902075', 2, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6', b'1', 'Um consultor de PMO comete um erro de avaliação num relatório crítico, que impacta decisões executivas. Em vez de esconder o erro, ele comunica o problema, assume a responsabilidade e corrige os dados de forma transparente. Essa atitude está diretamente alinhada com o princípio profissional que enfatiza a responsabilização por decisões e resultados, conhecido como:', '2025-11-30 21:04:48.598881', 'MEDIUM', 'Domínio 1: Fundamentos do Framework GPMOi™', NULL, 'SINGLE_CHOICE', '2025-12-01 06:36:09.623889', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('f0dda351-f7e4-4400-bee0-65a274b1eac0', b'1', 'Inovação em PMOs significa:', '2025-11-30 20:52:47.125033', 'EASY', 'Domínio 5: Inovação e Preparação para o Futuro Introdução', NULL, 'SINGLE_CHOICE', '2025-12-01 09:05:03.288072', 2, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('f711584f-80a2-48b1-b045-3fe02e2325a1', b'1', '(Resposta múltipla) Quais são os DOIS riscos de ignorar a cultura nas práticas de PMO?', '2025-11-30 20:41:45.749058', 'MEDIUM', 'Domínio 4: Sensibilização sobre Pessoas e Cultura', NULL, 'MULTIPLE_CHOICE', '2025-11-30 23:00:36.796559', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('f77d7f74-ea1f-43a4-bf6f-d5f092343978', b'1', 'Uma organização possui dezenas de projetos e programas em andamento, mas a alta liderança não consegue enxergar claramente de que forma cada iniciativa contribui para os objetivos estratégicos. O PMO precisa de uma ferramenta que mostre o vínculo direto entre portfólios, programas, projetos e metas organizacionais. A ferramenta mais adequada é a:', '2025-11-30 21:14:51.424465', 'MEDIUM', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 23:00:53.094198', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('f9da488e-64b8-4f39-8321-bab2b9f7c416', b'1', 'Um PMO recém-criado numa organização multicultural começa a definir suas regras, processos e fluxos de decisão. O diretor percebe que, se aplicar apenas normas rígidas sem considerar tradições locais, haverá resistência. Ele decide então combinar políticas formais com rituais, papéis e costumes respeitados pela organização. A governança em um PMO é mais eficaz quando:', '2025-11-30 21:10:31.725199', 'MEDIUM', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-11-30 23:21:34.726045', 1, '85c04523-b855-452b-9114-6a17aefbeb8a'),
('fde9a9f3-7c36-455c-b41a-ce1cbc319b78', b'1', 'Um grupo de executivos decide criar um PMO para apoiar a execução de um novo plano estratégico. No entanto, não existe nenhum documento formal que defina claramente o propósito, a autoridade, o escopo e o alinhamento desse PMO com a estratégia organizacional. Para resolver isso, o PMO precisa criar um documento essencial, conhecido como:', '2025-11-30 21:13:57.205594', 'MEDIUM', 'Domínio 2: Noções básicas de governação e alinhamento', NULL, 'SINGLE_CHOICE', '2025-12-01 06:36:36.777186', 1, '85c04523-b855-452b-9114-6a17aefbeb8a');

-- --------------------------------------------------------

--
-- Estrutura para tabela `question_options`
--

CREATE TABLE `question_options` (
  `id` varchar(255) NOT NULL,
  `correct` bit(1) NOT NULL,
  `display_order` int(11) DEFAULT NULL,
  `explanation` varchar(1000) DEFAULT NULL,
  `text` varchar(2000) NOT NULL,
  `question_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `question_options`
--

INSERT INTO `question_options` (`id`, `correct`, `display_order`, `explanation`, `text`, `question_id`) VALUES
('0065ffbe-db6f-4000-9cc0-ab8592e4dcc5', b'1', 1, NULL, 'Resultados são entregas; benefícios são valor realizado', '0666facb-fea3-4940-a973-bcc54ada0647'),
('01278bbb-e020-40c7-8945-3bf1aa5a4224', b'0', 3, NULL, 'Estrutura', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('01a748a4-edff-4ee2-9362-329ae0b187de', b'0', 0, NULL, 'Relatórios detalhados apenas', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('01bf6370-6174-4a07-9c6f-bd7c67c86ffd', b'1', 0, NULL, 'Adapte-se a disrupções enquanto entrega valor', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('03903562-f809-40c5-aa91-72d025a6feae', b'0', 3, NULL, 'Relatar apenas métricas financeiras', '45189219-4dc9-4672-a135-18d014382b3f'),
('046ee2a2-c19d-4c54-802e-81fd81323c5d', b'1', 2, NULL, 'Gerencia diretamente projetos e programas', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('04c5bee4-e715-4b3c-aec2-f59793ed3f22', b'0', 0, NULL, 'Resultados equivalem a benefícios em todas as situações', '0666facb-fea3-4940-a973-bcc54ada0647'),
('04dc82ea-85db-4fb0-b1fb-1938dda25d1d', b'0', 2, NULL, 'Relatórios mais rápidos', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('04ead625-5fa7-41e6-8d4e-ea180d3483b0', b'0', 2, NULL, 'Registro de Benefícios', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('05e46b88-15f0-4b56-88aa-8549e24438ef', b'1', 3, NULL, 'Cadastro de Benefícios', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('0639d9a2-7dea-4e7d-b5df-08d140ea53d3', b'0', 2, NULL, 'Ignorar o engajamento das partes interessadas', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('0647a52c-a3a0-4b28-9cda-0f2eaa1ea0f5', b'0', 3, NULL, 'Autoridade decisória dos executivos', '5e2ee033-18ef-49aa-b2ff-e3ae725d9ded'),
('06ce9219-d6d9-43c2-b52a-1a8ff34efc36', b'0', 1, NULL, 'Concentra-se apenas em modelos', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('08f56545-f64a-4acb-8da6-ca77532f8bb7', b'1', 2, NULL, 'Patrocinador Executivo', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('09762601-36bc-4a66-b82b-21dce51513f4', b'0', 3, NULL, 'Procurement Rules', '2df03a97-1199-4f82-b0f5-173dee3b5666'),
('0a0d2ccc-025c-4b2c-876e-a9c86a7ed628', b'0', 0, NULL, 'Registro de Benefícios', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('0aee85b4-7796-4f61-aeea-6e262ae72c50', b'0', 2, NULL, 'Mapa de Stakeholders', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('0b3a074a-40c9-45fa-b62d-fc9327d9c87b', b'0', 2, NULL, 'Exclusão de stakeholders', '5e2ee033-18ef-49aa-b2ff-e3ae725d9ded'),
('0b8e8dde-ff0f-4e43-b490-85d9cda33825', b'0', 3, NULL, 'Respeito às Pessoas e à Cultura', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('0e0b88ea-aa82-4b16-9c39-e68a8b6568cc', b'0', 0, NULL, 'Somente patrocinadores executivos', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('0f2dccc5-58a1-482b-855d-5b993127d4b6', b'0', 3, NULL, 'Confidencialidade', '83ea719a-fafc-4899-8e76-d0c168575a82'),
('0fb03b64-fddf-47d4-96a1-a74b34363953', b'0', 3, NULL, 'Evitação do engajamento das partes interessadas', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('0fca637f-a2b8-4b56-b192-70411554bf83', b'0', 1, NULL, 'Eliminating governance', '4e9dba63-3d92-4dec-b5fa-c30024e789c2'),
('10dbd505-7ca7-47ba-b582-a495a4153bcb', b'0', 3, NULL, 'Tradição sem adaptação', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('12476de8-3fe4-4c33-90b5-8488462386c3', b'1', 0, NULL, 'Registrar o valor planejado e realizado', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('1286b307-6fbc-47b6-9a00-7100ca20f1f7', b'0', 2, NULL, 'Encerrar projetos com lições aprendidas', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('12d591a7-69e2-41f0-9e4b-b4d17a6e1c79', b'1', 0, NULL, 'Consenso e harmonia', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('137dca61-f0fa-4b3b-8b60-b1b385fbc3bc', b'0', 3, NULL, 'Preditivo', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('1449925a-2bd3-4b3f-9979-1fca4efb314b', b'1', 1, NULL, 'Realização de Benefícios', 'abca00d5-fca5-43f1-b3b5-1f1fe1532f70'),
('15173eb3-33a3-4e9b-8e61-02cc2c1218bb', b'0', 0, NULL, 'Resultados de caixa preta sem supervisão', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('15396a38-636b-4cd0-9a33-1b79820e2b5b', b'0', 0, NULL, 'Escala de entrega em todos os portfólios', 'd5c647d1-7e80-4fd0-96e7-8d9b33015dff'),
('163c5389-ee4c-4a33-b5b4-bd39497801f5', b'0', 1, NULL, 'Governança terceirizada', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('169cb624-94a0-40da-8515-3e41193e9c44', b'0', 3, NULL, 'Orientação exclusivamente para o lucro', '8d960f6f-acb4-43c0-89aa-7e2ec8be0c52'),
('16a5d5f1-19b6-47c1-af59-9d81ae8ee91d', b'1', 1, NULL, 'Estrutura Analítica de Riscos', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('16fbbb46-c4ab-4686-9ddd-06db926480bb', b'0', 1, NULL, 'Gerencia o engajamento global das partes interessadas', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('17c7760a-6b2b-4282-bef2-debcd883c895', b'0', 0, NULL, 'Opera sem autoridade', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('180fddfd-68be-443c-acaa-af94e1b1ee67', b'0', 3, NULL, 'Registro de Benefícios', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('18165119-a38a-4832-b92c-41c49e5343e6', b'1', 1, NULL, 'Os problemas são resolvidos no nível certo de autoridade', '88822f99-73ca-477a-a726-30f2d05a1d3b'),
('1827e5b6-53dd-4e98-a24c-da4038517224', b'0', 3, NULL, 'PMOs function as independent units outside organizations', '030cb748-0d49-49c3-a9f6-7bdd7cbf4470'),
('189040c3-11b6-4ebd-9321-c88fd671c328', b'1', 3, NULL, 'Explicabilidade e transparência dos insights', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('1c5f3e31-1fdb-4985-9071-6026a43e0fcb', b'0', 1, NULL, 'Auditores especializados em conformidade', '275d1d2b-ee66-4b21-b45c-79f00ef1db88'),
('1c798128-cee1-40c9-8645-0ebcd525a19e', b'0', 0, NULL, 'Relatório de Auditoria', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('1d917b29-dba8-43ff-b4bc-e2f29c0cd705', b'1', 1, NULL, 'Ágil', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('1d9246d3-fe9f-43ae-9133-2dfa9ebd1768', b'0', 3, NULL, 'Substituem o alinhamento estratégico', 'a357a043-6668-4da0-a4cc-406be5331cda'),
('1daf897c-fb4e-4799-a1f3-1fc9d83f16e2', b'0', 0, NULL, 'Exclusão de partes interessadas da comunidade', '920d60e9-297e-4131-acba-0b211c16634d'),
('209c35ce-7a7d-42d2-9264-b4514120828f', b'1', 1, NULL, 'Expectativas culturais e estruturas de autoridade', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('2128f27d-3561-474c-9c00-a38881ce90d1', b'1', 2, NULL, 'Escopo organizacional em todos os portfólios', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('21719c4e-1804-497f-bdce-4c14041849ee', b'1', 0, NULL, 'Criar governança, funções e ferramentas', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('23567799-3dfc-465b-8b3c-58ebd13f0712', b'0', 0, NULL, 'Comportamento profissional', 'e982f65e-e626-4926-b71f-f93ef0af61ec'),
('23801623-34d0-4dfb-a1f6-8ee9652e5546', b'0', 1, NULL, 'Foca na obtenção de benefícios', 'a9a9ef9f-a737-4aee-bcbf-f735881cbd67'),
('23af9485-28a1-4ceb-a015-0c3094895e38', b'0', 1, NULL, 'Realização de benefícios', 'd5c647d1-7e80-4fd0-96e7-8d9b33015dff'),
('23bededc-dbc4-4ef6-a40b-083cea02b1fd', b'0', 0, NULL, 'Prevenção de Riscos', '2bd39828-5c7f-46b0-b399-101bcc8890e8'),
('2573e185-a1a0-47af-b980-d37679a19b29', b'0', 0, NULL, 'Realização mais rápida de benefícios', 'f711584f-80a2-48b1-b045-3fe02e2325a1'),
('25ef6dcc-5201-4c03-a65a-f70ab269edb0', b'0', 1, NULL, 'Closing out projects', '76d4f0a5-03ef-4be4-bd25-0a3e484ad0cf'),
('26343f4e-0e39-41bd-916b-a69dcce51131', b'0', 3, NULL, 'Profit orientation only', '4e9dba63-3d92-4dec-b5fa-c30024e789c2'),
('26f063f7-ca7d-4e83-85c9-aece8dbbbc71', b'0', 1, NULL, 'Regulamentações regionais sem relevância global', 'ba06689e-20f9-48f9-834c-21f4da657e76'),
('2720d783-1917-411b-bcc8-b064adbdecc7', b'1', 2, NULL, 'Painéis e relatórios de tomada de decisão', '5524f43e-5224-4bdd-b5da-1a03797d94d6'),
('27e1910a-6438-479e-82fe-0f7df4339363', b'1', 3, NULL, 'Perda de justiça e inclusão', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('29097abe-120e-486a-aa8a-276fe75d48a5', b'0', 0, NULL, 'PMOs are focused only on administration', '030cb748-0d49-49c3-a9f6-7bdd7cbf4470'),
('29f8774c-6afb-4c19-959c-4eea69abb650', b'1', 1, NULL, 'Pessoas e Cultura', '2bd39828-5c7f-46b0-b399-101bcc8890e8'),
('2a824e25-3346-49fe-84f4-7650dd6adecc', b'0', 3, NULL, 'Somente projetos da comunidade local', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('2ac9dc7d-7934-44a4-90af-8c97c898bb19', b'0', 0, NULL, 'Relatar apenas os resultados', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('2b14d88c-21c0-4595-994f-69a8c37cca8f', b'0', 1, NULL, 'Execução da entrega', 'e982f65e-e626-4926-b71f-f93ef0af61ec'),
('2b340f02-80dc-46fb-96d2-f95564b8e149', b'1', 1, NULL, 'PMOs create value by linking strategy with outcomes', '030cb748-0d49-49c3-a9f6-7bdd7cbf4470'),
('2b376e22-ab7d-4ea7-8e60-d7aadcd4b1a1', b'1', 1, NULL, 'Melhoria contínua', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('2c49d4c6-2be3-47a3-9eb9-e478d4beb956', b'0', 3, NULL, 'Evitação de conflitos', 'b53b240a-4cd5-48a2-b0e9-03733a91a401'),
('2cb307e8-27e7-4ac5-89dd-65f50aa7d967', b'0', 1, NULL, 'Tomada de decisões executivas', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('2d2081b0-94e2-496a-8fd9-ae647da847b5', b'0', 2, NULL, 'Ten knowledge areas and dozens of processes', 'e0c3ac35-170c-44e5-904c-bced722b0e23'),
('2dafa965-0fbd-4106-8e46-0764378c72a8', b'0', 3, NULL, 'Evasão e atrasos', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('2e7227c6-ae28-42a8-8880-1e4028e5d83d', b'0', 3, NULL, 'Specialize only in compliance audits', 'b87d1b42-c2c8-4ea1-937e-849a5a3ae49e'),
('2ec3f0dd-0c4f-4754-8a5e-a3fbc83a976a', b'0', 0, NULL, 'Os PMOs funcionam como unidades independentes fora das organizações', '1a2ee37c-1f24-466a-b59a-7970a2d56d3f'),
('2ec9c1c3-2d70-4195-8b54-c3a5f5328a35', b'1', 3, NULL, 'Garantir que os objetivos estratégicos estejam conectados à execução', 'd0484a45-1cfa-46c0-a5fd-e6d8be6dae7f'),
('2f23bf56-5f25-43f7-be38-cf1d2b2bd534', b'1', 2, NULL, 'Harmonia e consenso comunitários', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('2f733d59-12a0-47b3-aece-375d6b6da212', b'0', 3, NULL, 'Oferece transparência e legitimidade', 'a9a9ef9f-a737-4aee-bcbf-f735881cbd67'),
('304c3a2d-aa88-448c-b2c3-3c3e98302cfc', b'1', 0, NULL, 'Ele define a autoridade, o propósito e o alinhamento do PMO', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('304f3b45-5bab-43f2-b5ed-2884f2838959', b'1', 3, NULL, 'Matriz de Alinhamento Estratégico', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('30dbb3b9-35d4-4c4c-b16b-4cc3c8aa31ee', b'1', 3, NULL, 'Respeito pela autoridade cultural', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('310623e7-92e2-4745-a261-4d00dfc64015', b'1', 0, NULL, 'Resultados tangíveis criados por um projeto', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('311e6bfa-75c3-4b2f-9415-7726f69b9623', b'0', 2, NULL, 'A sustentabilidade é opcional', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('3139b0db-555d-4bb4-b901-885c61696567', b'0', 1, NULL, 'Substituir completamente as equipes do projeto', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('315c38a4-541e-4c13-8317-bd72fa8ff672', b'0', 3, NULL, 'Acompanhar a utilização de recursos', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('3243f60f-0f3c-4e5d-a580-2cc4cdc53fb7', b'0', 2, NULL, 'Redução do envolvimento das partes interessadas', '8d960f6f-acb4-43c0-89aa-7e2ec8be0c52'),
('3286b3ee-6475-43ac-93fd-6f02c315b6d2', b'0', 0, NULL, 'Evitação de mudanças', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('32d50195-0568-44b0-98a6-fc0d9c3c3bb8', b'0', 2, NULL, 'Consultoria informal', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('33525db2-ad84-488f-a1dc-3f3109511d89', b'0', 1, NULL, 'Velocidade de entrega', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('3361c644-1113-46e3-baa4-bbcba301c8bc', b'0', 3, NULL, 'Fornece apenas serviços de consultoria', 'b37fed84-73e2-48b5-acb9-decfa1e4798e'),
('34bab1d3-4935-4e55-9f23-1bb7d6b7f939', b'1', 2, NULL, 'Perda de legitimidade', 'f711584f-80a2-48b1-b045-3fe02e2325a1'),
('35526b03-79b4-4483-bc8f-a3fd76587b75', b'0', 2, NULL, 'Ele monitora os benefícios realizados', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('35c6b815-301e-4710-9083-60d26db39cb8', b'0', 2, NULL, 'Não requer ferramentas', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('36fa4929-225d-48fe-9b67-ca6d16771fb1', b'0', 3, NULL, 'Lucro acima das pessoas', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('38033525-1ca2-42b5-82f6-da36515ba05c', b'0', 3, NULL, 'Confiança mais forte', 'f711584f-80a2-48b1-b045-3fe02e2325a1'),
('385c4641-8a80-4054-91ab-5c5630485df0', b'0', 2, NULL, 'Opera apenas em ministérios governamentais', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('38a0eb09-f43c-4845-bf70-985b2362924d', b'0', 1, NULL, 'Os PMOs se concentram apenas na administração', '1a2ee37c-1f24-466a-b59a-7970a2d56d3f'),
('39e70da1-a322-477d-9229-ec3055a71f04', b'0', 2, NULL, 'Híbrido', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('3cec9781-e148-40db-a609-377fcbec33b5', b'0', 2, NULL, 'Somente gerentes de TI', '275d1d2b-ee66-4b21-b45c-79f00ef1db88'),
('3d8f9190-2116-44de-9857-f9ba73890606', b'0', 2, NULL, 'Substituir executivos seniores', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('3e067eb0-d1d0-4d08-bb4a-97d366d621e0', b'1', 2, NULL, 'Garante a conformidade com os padrões', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('3e38eb88-47e2-4eaa-b9ed-8e9913606aa1', b'0', 3, NULL, 'Eliminar estruturas de governança', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('3ed90d10-279b-4ca0-a3de-15df9e19beb2', b'0', 1, NULL, 'Profit maximization', 'ef5ece2c-b8fd-4e7b-808d-fa3622ccbc65'),
('3ee14e8a-e65e-40b3-b0e8-3f54daea416d', b'0', 1, NULL, 'Os custos são sempre reduzidos', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('3f724eb5-4f8c-401b-92a8-9ae2ed2e53e2', b'0', 3, NULL, 'Aumento da inovação', '7481b1ec-e880-4b27-afdc-4bc0d0837920'),
('3fc70785-0a65-43f0-86ad-a2be9743229b', b'0', 1, NULL, 'Contratos formais sem consulta', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('3fde1e93-8a2e-42b6-a9f0-ce1d75c1ab42', b'0', 3, NULL, 'Benefits realization', '76d4f0a5-03ef-4be4-bd25-0a3e484ad0cf'),
('3feaf31f-227d-4c6d-8c3c-d4a0556c8602', b'0', 1, NULL, 'Calendários culturais', '5e2ee033-18ef-49aa-b2ff-e3ae725d9ded'),
('3ff1d4df-b2c4-4742-8fde-4f7428fc13a1', b'0', 2, NULL, 'Priorizar apenas a redução de custos', '35c98570-b6ca-41cc-ab1b-5f7c409161ca'),
('401051e5-c7d8-467b-97f3-b62907b41b7f', b'1', 2, NULL, 'Incorporação de resiliência e ESG', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('414bae95-f926-4797-982c-7a0e2810dd6e', b'0', 2, NULL, 'Entregar tarefas operacionais exclusivamente', 'd0484a45-1cfa-46c0-a5fd-e6d8be6dae7f'),
('422226cb-08d2-4df0-a3a0-49a56737a687', b'0', 2, NULL, 'Apoia o engajamento das partes interessadas', 'a9a9ef9f-a737-4aee-bcbf-f735881cbd67'),
('4337079f-19d7-4e45-91f8-6c463a9411a3', b'0', 2, NULL, 'Exclusão de tradições', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('4654dfef-fc61-4f2e-b8dc-921850791d9a', b'0', 1, NULL, 'Exclusão de membros da família', '8bf3fc5c-ee88-4e2b-aabd-c442b0e81437'),
('47c8922c-d6f8-4321-98f2-f4c1de4d0c21', b'0', 0, NULL, 'Reducing stakeholder involvement', '4e9dba63-3d92-4dec-b5fa-c30024e789c2'),
('49c68ad0-4e77-4bb0-878e-142002c0cdb8', b'0', 3, NULL, 'Substituir o ágil por frameworks preditivos', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('4bbbcf5b-d537-4579-a1cc-3b8624f37ac8', b'1', 2, NULL, 'People & Culture', '2df03a97-1199-4f82-b0f5-173dee3b5666'),
('4d26e424-af35-476d-96cd-63a9bed49e19', b'0', 0, NULL, 'Fraqueza na governança', '519bef57-6f85-42b0-bced-9b18b3cddb0a'),
('4d609b24-9772-43f3-a9f1-7739bcb9f325', b'0', 3, NULL, 'Governança', 'abca00d5-fca5-43f1-b3b5-1f1fe1532f70'),
('4e194ca7-b2f5-4c48-ade6-9ee0861fecfb', b'1', 0, NULL, 'Os projetos respeitam as dimensões ambiental, social e de governança', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('4f6c85b7-b7a3-494e-a10f-fe079b719abc', b'0', 3, NULL, 'Os benefícios são apenas financeiros', 'b1d842bc-f1a6-47a8-9f67-0cfbb75a812b'),
('4f87e801-34da-401b-9841-92aa296e0a0d', b'0', 3, NULL, 'Regras de Aquisição', '2bd39828-5c7f-46b0-b399-101bcc8890e8'),
('50283683-8312-4772-9a2e-8e150d18c114', b'0', 1, NULL, 'Gerencia diretamente todos os projetos', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('50718dd9-7bd8-417b-9c7c-ae793f6019ff', b'1', 0, NULL, 'Stakeholder, context, and cultural analysis', '76d4f0a5-03ef-4be4-bd25-0a3e484ad0cf'),
('507a4d80-3ff7-43a5-be9c-b083cb836f0f', b'0', 0, NULL, 'Focus only on reporting metrics', 'd2bc9a13-0d1a-4d24-a012-a5a4c1bd3894'),
('50a451b3-7185-4c9a-9956-3f0985559a56', b'0', 2, NULL, 'Confidencialidade', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('519a5c54-d8ef-48ff-ba0e-604024ef3d7a', b'0', 3, NULL, 'Maximização do lucro', 'e57575cf-f563-4930-ac0b-68e14f4c6d3e'),
('52157b47-b29a-4f2a-9837-0574189c1e99', b'0', 2, NULL, 'Substituir estatutos de governança', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('53c772c4-5985-421f-bc1a-57ee6eb4c19f', b'0', 3, NULL, 'Os PMOs entregam apenas relatórios de curto prazo', '1a2ee37c-1f24-466a-b59a-7970a2d56d3f'),
('53dbb6dc-2c76-4b52-b114-20b766b7dbd9', b'1', 1, NULL, 'Incorporação de sustentabilidade e ESG', 'c5847815-83c9-4eb2-9f8f-43e730a1811f'),
('54134827-3115-4f5c-8be3-648793f0a0ca', b'0', 1, NULL, 'Mapa de Stakeholders', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('546f0d76-6add-4941-849a-4989329cc680', b'0', 1, NULL, 'Inovação', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('558aaa22-c7ca-4884-bb5b-adfbdda5c51f', b'1', 0, NULL, 'Cria controle excessivo sem valor visível', 'a9a9ef9f-a737-4aee-bcbf-f735881cbd67'),
('559a7f57-a4cb-4f4d-868a-ff79f5029739', b'0', 2, NULL, 'Confidentiality only', 'ef5ece2c-b8fd-4e7b-808d-fa3622ccbc65'),
('57854de2-c1b7-42be-8cce-146aaf0c0881', b'0', 1, NULL, 'Concentram-se apenas nos executivos', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('58c99f37-b194-4814-8d66-65046c5b4fa5', b'0', 3, NULL, 'Registro de Aquisições', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('58d4d93a-d243-41fb-b274-ceff61fc54e1', b'0', 1, NULL, 'Concentrar-se apenas em princípios de Governança, deixando ambiente e sociedade para relatórios de sustentabilidade.', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('58f5edca-98c2-445e-9e0d-c0fc3a15a147', b'0', 2, NULL, 'Entregáveis produzidos por tarefas', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('5a078ce7-5f6c-4088-bce2-777a20e4049c', b'0', 0, NULL, 'Arbitragem internacional', '8bf3fc5c-ee88-4e2b-aabd-c442b0e81437'),
('5a43c833-9c02-429d-832c-d80f049d65fe', b'1', 0, NULL, 'Comitê Diretor', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('5a96472a-c700-403a-946a-892f62af1cde', b'1', 0, NULL, 'Prestação de contas e responsabilidade', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('5b0ea84e-e1ae-4964-9790-481e0d68f361', b'0', 0, NULL, 'Somente executivos seniores', '275d1d2b-ee66-4b21-b45c-79f00ef1db88'),
('5b739865-78d4-401c-b444-f478b4abf98c', b'1', 3, NULL, 'Profissionais em início de carreira em PMO', '275d1d2b-ee66-4b21-b45c-79f00ef1db88'),
('5c8af1cb-d278-4036-bac5-344870dccfda', b'1', 1, NULL, 'Matriz de Alinhamento Estratégico', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('5ce9dcb5-77c8-460b-9cda-0b3656307581', b'1', 2, NULL, 'Adoção de novas práticas e ferramentas, alinhadas à cultura', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('5ced83f9-fb24-46fb-ad8e-d6af5f68e502', b'0', 1, NULL, 'Entregar resultados rapidamente, independentemente dos resultados', '35c98570-b6ca-41cc-ab1b-5f7c409161ca'),
('5d391c63-f745-43c9-a862-6720e687047b', b'1', 2, NULL, 'Identificar, monitorar e mensurar benefícios', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('5e181ab7-c89f-4d5a-9c4c-77ba89528f2b', b'1', 2, NULL, 'Legitimidade e respeito cultural', '519bef57-6f85-42b0-bced-9b18b3cddb0a'),
('5e616997-7963-464a-97c3-1a567f40f682', b'0', 1, NULL, 'Ignorar tradições por eficiência', '45189219-4dc9-4672-a135-18d014382b3f'),
('5fa651e3-bd6d-4e1a-8bdd-bc601753c654', b'0', 1, NULL, 'Resultados medidos pela cultura', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('610d0c5c-3ee9-48e7-bdcb-9e8cb81a286c', b'0', 3, NULL, 'Regional regulations without global relevance', 'e0c3ac35-170c-44e5-904c-bced722b0e23'),
('618eca09-979a-416b-b09d-1308e1217136', b'0', 3, NULL, 'Caminho de Escalonamento', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('620b33df-a598-4e18-b102-77d40d9fbf5f', b'0', 2, NULL, 'Encerramento de projetos', 'd5c647d1-7e80-4fd0-96e7-8d9b33015dff'),
('6389b2ff-e916-42f3-9445-ba2069fc58c0', b'1', 2, NULL, 'Cinco pilares e um ciclo adaptável a diferentes contextos', 'ba06689e-20f9-48f9-834c-21f4da657e76'),
('6397e2ca-3eb9-444f-9d71-018c820352af', b'0', 3, NULL, 'Substituem as cartas de governança', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('639d224e-c569-46b8-9dd0-fdcef8245ca9', b'0', 0, NULL, 'Concentra-se apenas em relatórios', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('639fb190-3cc7-42ab-8f79-01d46612db17', b'0', 0, NULL, 'Apenas modelos de entrega preditiva', 'ba06689e-20f9-48f9-834c-21f4da657e76'),
('6415955c-72a7-4ced-ade0-1de7ba40f4e5', b'0', 1, NULL, 'Registro de Riscos', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('6485ff7f-3739-4c04-b1f9-d7b97eb09f4c', b'0', 1, NULL, 'Atribuir tarefas diárias do projeto', 'bf3799b9-a459-4f8c-88ea-f06dfb745599'),
('65fba25e-912a-4305-856f-1616b9c441f1', b'0', 2, NULL, 'Os relatórios são atrasados', '3c55be4e-75ba-4c1b-82b0-853c9519b673'),
('666fe799-2e9e-4dca-8cf0-b912bbce8954', b'1', 1, NULL, 'Híbrida', '580a1a41-fc48-4978-899b-4958e023f856'),
('6704c302-186d-4917-8728-f76168a8b7df', b'0', 2, NULL, 'Conscientização de Riscos', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('68f6b4e0-3827-4c3e-81f9-5da87c6594a2', b'0', 2, NULL, 'Prioridades estratégicas', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('693ee9d0-43cd-40a8-85aa-1881c3d4ef24', b'0', 0, NULL, 'Cascata', 'dbd5841f-3236-4881-8879-ec8fbc635615'),
('69ed45e8-6c6b-472c-b62a-51bdac275d9c', b'0', 0, NULL, 'Rapidez acima da governança', 'e57575cf-f563-4930-ac0b-68e14f4c6d3e'),
('6a568743-2f5d-4721-93c0-826d4182609e', b'1', 1, NULL, 'PMOs são facilitadores de estratégia que conectam a visão à execução', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('6aba2f99-e237-4300-a5df-5378633aa49a', b'0', 0, NULL, 'Evita totalmente a supervisão', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('6b1853d5-77ba-4ee7-88f1-f21d6f77f71f', b'0', 1, NULL, 'Exclusão de normas culturais', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('6b81eeda-1e18-4ba1-9e2f-4386610a4afe', b'0', 3, NULL, 'PMOs são unidades independentes sem autoridade', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('6c3bedc3-fc78-403f-b0ec-45accf5b3786', b'1', 3, NULL, 'Construir uma base em governança e entrega de PMO', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('6c47093b-6154-439a-9a10-687f93504c56', b'1', 1, NULL, 'Rejeição das partes interessadas', 'f711584f-80a2-48b1-b045-3fe02e2325a1'),
('6c8231cd-40ad-4966-b97f-4235808eb35b', b'1', 3, NULL, 'Sempre focar nos benefícios de longo prazo em detrimento dos resultados de curto prazo', '35c98570-b6ca-41cc-ab1b-5f7c409161ca'),
('6cd1c30e-ec7f-418d-8f4d-e33b3517dd96', b'0', 3, NULL, 'Arbitragem legal apenas', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('6db84f82-77bc-4db5-b064-1eb677151314', b'0', 3, NULL, 'Ignorância da inclusão', '7c01121d-b95a-47ea-9040-6b29ee99b563'),
('6dc870d1-7c94-4310-bec1-bee160cb52cf', b'0', 0, NULL, 'Velocidade de entrega', '83ea719a-fafc-4899-8e76-d0c168575a82'),
('6df24b76-39f9-4247-a2fc-91bf76be3d53', b'0', 3, NULL, 'Acompanhar apenas os benefícios realizados', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('703cbb6a-5243-4ac2-942a-72bcd40793ed', b'0', 2, NULL, 'Negociação baseada na competição', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('70739f36-df17-4289-b684-e7f8c3e513be', b'0', 0, NULL, 'Eliminação da supervisão', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('71d1b5d1-a8f7-49ff-8414-179d93f21e77', b'0', 3, NULL, 'Listas de verificação para governança', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('7393865d-dcba-487d-a250-59327fafe443', b'0', 0, NULL, 'Documentam os resultados', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('73a41411-b39e-49aa-a522-a1cba2fd4a03', b'0', 0, NULL, 'Cerimônias rituais de aprovação', 'b53b240a-4cd5-48a2-b0e9-03733a91a401'),
('749c136f-2dbd-4450-9e10-323a85a5515f', b'0', 3, NULL, 'Garantir que os projetos tenham Expansão, Sinergia e Crescimento de receitas acima de qualquer outra consideração.', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('765bc6da-8b75-490c-9281-3b23689d3d51', b'0', 0, NULL, 'Evitação da inovação', 'c5847815-83c9-4eb2-9f8f-43e730a1811f'),
('7713f712-2018-4b61-a69f-d1773d363085', b'1', 1, NULL, 'Respeito às Pessoas e à Cultura', '8d960f6f-acb4-43c0-89aa-7e2ec8be0c52'),
('776928ab-e1c7-48d8-822c-0cd89ee54478', b'0', 1, NULL, 'Rapidez acima da governança', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('787192c6-6633-4fbc-9c78-6ed49726161a', b'1', 0, NULL, 'Eficiência em relatórios e monitoramento', '5e2ee033-18ef-49aa-b2ff-e3ae725d9ded'),
('78e0d16c-9362-4d42-9594-4ab34bf4c9a9', b'0', 2, NULL, 'Padronize sem contexto', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('79023f14-a2ed-438e-94cd-e670423f9020', b'0', 2, NULL, 'Focar exclusivamente em resultados financeiros', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('79d966c2-122d-4de0-ae7b-4e11e8a7502e', b'0', 0, NULL, 'PMOs são limitados a tarefas de relatórios', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('7a41748e-0c49-4926-855e-04710c7b3ce9', b'0', 2, NULL, 'PMOs são uma sobrecarga administrativa', '4299a1a1-1662-4795-8380-3fbe2f0ac30f'),
('7af958cf-cf6a-4ef4-bf7a-17d7b631dcfa', b'0', 2, NULL, 'Scaling delivery across portfolios', '76d4f0a5-03ef-4be4-bd25-0a3e484ad0cf'),
('7afd34cf-020c-43fd-b518-9b65bbf860cc', b'0', 2, NULL, 'Prioriza a velocidade em detrimento da integridade', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('8035cce4-64d6-4b60-ae36-42c5bdbbf72e', b'0', 3, NULL, 'Somente ritual', '580a1a41-fc48-4978-899b-4958e023f856'),
('817050cc-6854-4d13-a835-d7eb8e99c7da', b'0', 3, NULL, 'Valor realizado para as partes interessadas', '17b93c13-2611-4a81-a3d7-17a699eedcd9'),
('8196876b-eb72-4005-b402-44a06747243c', b'1', 1, NULL, 'Perda de legitimidade', 'a659cf74-74fb-4853-89d7-0f8b28f510fa'),
('81d1c9ca-069f-4b21-a6a2-7a293e24923a', b'1', 2, NULL, 'Integrar de forma sistemática aspectos Ambientais, Sociais e de Governança na seleção, priorização e monitorização dos projetos.', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('833c7600-c75b-4ba3-bbb8-b3ce64fcae02', b'0', 1, NULL, 'Os dados são ocultados para maior eficiência', '3c55be4e-75ba-4c1b-82b0-853c9519b673'),
('8340ff58-fae8-460c-85b1-927a256e0d7e', b'0', 3, NULL, 'Substituição da governança por experimentos', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('83da41c7-21ee-4e05-8bfc-a3ec2000f79a', b'1', 2, NULL, 'Relatórios e painéis de rotina', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('84522644-3183-433b-bde7-e7697d973e3d', b'1', 2, NULL, 'Integridade', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('846414fd-20c7-4722-ad4f-887ad3bb2749', b'0', 3, NULL, 'Speed above governance', 'ef5ece2c-b8fd-4e7b-808d-fa3622ccbc65'),
('8538f3aa-434e-4638-92bb-e66aed89ac19', b'0', 3, NULL, 'Ignorância da governança', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('871e7934-b592-489c-965c-e4fbde12725d', b'1', 0, NULL, 'Alinhamento Estratégico', '17bbf5e8-3838-4c2a-9439-96aadb90fae0'),
('8760bab6-f818-4e5e-9de4-2e40eb3aac67', b'0', 0, NULL, 'Supervisiona todo o portfólio da empresa', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('8b8acdcd-c7df-49d8-ab3c-8b44e037f4ce', b'0', 0, NULL, 'Risk Avoidance', '2df03a97-1199-4f82-b0f5-173dee3b5666'),
('8d42d859-6d01-47c6-9a4f-20c9e564c2a5', b'0', 2, NULL, 'Estrutura de governança', 'e982f65e-e626-4926-b71f-f93ef0af61ec'),
('8e309c9b-be6a-4826-8e6e-92222f1341aa', b'1', 0, NULL, 'Os resultados são transparentes e explicáveis', '3c55be4e-75ba-4c1b-82b0-853c9519b673'),
('8e3caca8-22c2-4dd4-aa33-fd9c200be831', b'0', 0, NULL, 'Estrutura', '50127fef-b8c7-4f54-bc3c-2a860a7eaf13'),
('8ea637c8-3484-4432-a07d-5f4a1f4684c0', b'0', 3, NULL, 'Os executivos são ignorados', '88822f99-73ca-477a-a726-30f2d05a1d3b'),
('8efec6c6-0a7e-41cc-ac82-32f8775331a9', b'0', 1, NULL, 'Diretor de Compras', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('8fc8d658-8e6c-4a74-8617-958cf4d9a3f5', b'0', 0, NULL, 'Evita estruturas de governança', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('8ffaf09e-bb2a-4b71-9d14-f800c32d7ec4', b'1', 3, NULL, 'Controle', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('90364373-9711-4851-9894-2d09f838243d', b'0', 0, NULL, 'A tomada de decisões informais domina', '88822f99-73ca-477a-a726-30f2d05a1d3b'),
('90842311-aa0b-437e-845a-3c7fea052568', b'1', 0, NULL, 'Resultados que geram valor alinhado à estratégia', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('909b40ce-0586-433f-bfc3-14142b14c8c8', b'1', 1, NULL, 'Responsabilidade clara, autoridade decisória e transparência', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('9158710b-f5f4-42c7-9d8b-53a0c302a917', b'0', 2, NULL, 'Resultados sempre implicam sucesso', '0666facb-fea3-4940-a973-bcc54ada0647'),
('91920183-58a2-4e60-8115-142f4dca5d16', b'1', 0, NULL, 'Estruturas formais com legitimidade cultural', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('920aab65-65bd-45f7-8757-cf5d04961654', b'1', 3, NULL, 'Equilibra regras formais com legitimidade cultural', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('92eaf6c6-dc7b-47d3-8964-1db439f5d0ac', b'0', 1, NULL, 'Maior transparência', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('95862da1-4e18-4a5e-ad47-af461a0de974', b'1', 0, NULL, 'Transparency & Integrity', 'ef5ece2c-b8fd-4e7b-808d-fa3622ccbc65'),
('95d7566b-aed6-4bfd-adfc-d8bd9de7c7b6', b'0', 2, NULL, 'Lições Aprendidas', '0a4c4c3a-c139-481b-8ed5-20388123bb75'),
('960764fb-cb16-4564-bda4-592150357409', b'0', 2, NULL, 'Ignorar disputas', '8bf3fc5c-ee88-4e2b-aabd-c442b0e81437'),
('9750c7ae-c0d8-4cf8-a289-994a17a4a7a1', b'1', 0, NULL, 'Suporte', '58c03d54-1388-4b8c-9219-fa154f7707d1'),
('97cfeca7-091c-484d-a0a5-9bb354225442', b'1', 1, NULL, 'Reação negativa das partes interessadas e danos à reputação', '7481b1ec-e880-4b27-afdc-4bc0d0837920'),
('99b1ae8b-073a-4e4b-8c55-5d9b0e7670fc', b'0', 2, NULL, 'Sustentação', '50127fef-b8c7-4f54-bc3c-2a860a7eaf13'),
('9b6613e8-a2ef-4971-b462-6cbd33418622', b'1', 2, NULL, 'Ensure strategic objectives are connected to execution', 'd2bc9a13-0d1a-4d24-a012-a5a4c1bd3894'),
('9bc49ff4-5190-4a53-b7f6-6611db9858c9', b'0', 2, NULL, 'Informal/Ad-hoc', '580a1a41-fc48-4978-899b-4958e023f856'),
('9be640af-e1ae-4664-bcf2-87cc1ccb62a7', b'0', 3, NULL, 'Evite a inovação para manter o controle', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('9bec5ec1-e76a-428e-8474-68dff5455ff2', b'0', 1, NULL, 'Especializar-se apenas em auditorias de conformidade', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('9d24ca06-f797-4e64-a4a3-d22105732d3c', b'0', 0, NULL, 'Plano de Engajamento das Partes Interessadas', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('9e52364f-25b0-4ba5-bf95-031b9215c97d', b'0', 2, NULL, 'Tarefas técnicas', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('9e9de98d-bfeb-4b15-82a0-1b68c932373e', b'0', 3, NULL, 'Excluir as partes interessadas das discussões sobre valor', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('9ecb3c60-45e2-42d6-8d45-e1699b1cff0b', b'0', 1, NULL, 'Ignore a sustentabilidade', '71f02770-e30e-4cd6-a51c-25cee0c7f686'),
('9ee7bf5f-ce58-4c62-9a6a-8a2c94458dbb', b'0', 3, NULL, 'Inovação', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('a06a0ef6-67c6-47c9-b1ab-b52db021d492', b'0', 0, NULL, 'Relatórios escritos apenas', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('a10fd508-7605-44c3-968c-a7d85675c456', b'0', 1, NULL, 'Mapa de Partes Interessadas', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('a14a7c1c-5ed0-4701-aaa8-bd66f30bada0', b'0', 2, NULL, 'Melhoram as auditorias financeiras', 'a357a043-6668-4da0-a4cc-406be5331cda'),
('a35bb21c-d8a1-4d5a-81d5-59cc2242b5d5', b'0', 0, NULL, 'Ignorar diferenças culturais', '5524f43e-5224-4bdd-b5da-1a03797d94d6'),
('a52a9e5c-ba25-4422-936f-f8877b47afbe', b'1', 0, NULL, 'Matrizes de Valor', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('a6418376-d34a-4000-a2b2-50ba51a54f7e', b'0', 0, NULL, 'Registro de Riscos', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('a67da08c-d981-4459-8eb8-f6bd5bae89a4', b'0', 0, NULL, 'Liderar portfólios corporativos globais', '661eeccc-6ba3-4ffd-be04-2c26a9fd4841'),
('a73a1c02-863e-4d8c-9fff-1509894cda09', b'0', 1, NULL, 'Eliminar proprietários de benefícios', '5524f43e-5224-4bdd-b5da-1a03797d94d6'),
('a7ff55f5-5a4a-44c0-8a60-626bbb8e320f', b'0', 2, NULL, 'Termo de Abertura do PMO', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('a86dfbd5-6878-4a3b-9237-a055b20d835c', b'0', 2, NULL, 'Integridade', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('a89c3ed4-7fa6-4903-9335-a0f88875b174', b'0', 1, NULL, 'Modelos globais sem adaptação', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('a8d79258-ef67-4e35-a979-771edcaa1337', b'1', 2, NULL, 'Transparência e Integridade', 'e57575cf-f563-4930-ac0b-68e14f4c6d3e'),
('a9132d89-d462-4a20-ab94-d8835353421b', b'0', 1, NULL, 'Evitar governança', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('a94ac088-b5dd-428b-bcea-8ffc6c6080af', b'0', 1, NULL, 'Exclusivamente equipes de TI', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('a9c2329b-baae-48b0-824c-8a5b306029e0', b'0', 1, NULL, 'Evita o engajamento das partes interessadas', 'f9da488e-64b8-4f39-8321-bab2b9f7c416'),
('ac22b22e-6568-4943-84b1-41a2545ec7ff', b'1', 1, NULL, 'Permite flexibilidade, mantendo a responsabilidade', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('ad688ef6-0e8d-4b94-9a32-9980c3489810', b'0', 0, NULL, 'Escala', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('ae5e0ee2-e13d-43bd-b94b-eed509332a93', b'1', 2, NULL, 'Sustentar', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('afc80486-147f-4766-a48b-3320f04e9077', b'0', 1, NULL, 'Consenso coletivo', 'b53b240a-4cd5-48a2-b0e9-03733a91a401'),
('b0112ba3-f085-4bef-a27d-76d189bc729f', b'1', 2, NULL, 'Respeito às Pessoas e à Cultura', '83ea719a-fafc-4899-8e76-d0c168575a82'),
('b16c9d6e-420f-4509-813b-5886aad7b54b', b'0', 0, NULL, 'Eliminar rituais dos projetos', '45189219-4dc9-4672-a135-18d014382b3f'),
('b2e65c2a-a94e-41ff-a943-794cb83aebff', b'1', 1, NULL, 'Escala', '50127fef-b8c7-4f54-bc3c-2a860a7eaf13'),
('b32c2897-9c2a-493d-8f71-1bafde7b2a2b', b'0', 0, NULL, 'Remoção de registros de benefícios', '64fb7049-13d0-4b9e-b9a0-996a0c8e1796'),
('b4d66882-f5cc-4783-aab0-a9a9754ce0eb', b'0', 1, NULL, 'Ele documenta as entregas do projeto', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('b5dd7c60-9f10-43df-988d-6b0c888b2c0c', b'0', 2, NULL, 'Os PMOs evitam responsabilidades', '88822f99-73ca-477a-a726-30f2d05a1d3b'),
('b7b3a44a-b378-4c0b-9ffe-64bfdb314ac5', b'0', 3, NULL, 'Termo de Abertura do PMO', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('b7cf1abb-2b4b-41ee-97f0-d1b13192d80d', b'0', 1, NULL, 'Eliminam os riscos do projeto', 'a357a043-6668-4da0-a4cc-406be5331cda'),
('b7ff01b7-6787-463c-a704-2fc26b4bbdad', b'0', 2, NULL, 'Silêncio na comunicação', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('b842aa12-dfe0-4704-80a8-58e3ff9517a1', b'0', 3, NULL, 'Velocidade com exclusão de partes interessadas', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('b883e3ed-d53a-4e7f-9564-e1cda07b5753', b'0', 0, NULL, 'Ignorar as expectativas culturais de valor', '35c98570-b6ca-41cc-ab1b-5f7c409161ca'),
('ba31660c-fb30-4b5d-b8aa-9a4250ca942d', b'0', 3, NULL, 'Falta de escalabilidade', '920d60e9-297e-4131-acba-0b211c16634d'),
('bba153df-6ac3-4abd-bd01-d7b2e29f2e10', b'1', 2, NULL, 'Governança e Alinhamento', '2bd39828-5c7f-46b0-b399-101bcc8890e8'),
('bbe28cc1-4817-499c-8cd2-f03c1f8eceba', b'1', 2, NULL, 'Melhoria contínua', 'c5847815-83c9-4eb2-9f8f-43e730a1811f'),
('bc40c6b7-d156-47e6-b5ab-85a5fa274554', b'1', 1, NULL, 'Estrutura de Governança', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('bc84c09d-2409-4e46-a371-65881c44c4bf', b'0', 3, NULL, 'Ignora a percepção de benefícios', '6cc1f45a-e5a5-4014-840c-823f93ce7d0e'),
('bdc00859-00b2-4b3b-bd97-9e9637eae8f8', b'0', 1, NULL, 'Concentrar-se apenas em métricas de relatórios', 'd0484a45-1cfa-46c0-a5fd-e6d8be6dae7f'),
('be233943-bc70-44ec-9a82-d8f5ef68217f', b'0', 2, NULL, 'Foco exclusivo na entrega preditiva', '920d60e9-297e-4131-acba-0b211c16634d'),
('c02f5ca5-4d87-41c0-ae8f-5590a957c3df', b'0', 1, NULL, 'Padronização', '83ea719a-fafc-4899-8e76-d0c168575a82'),
('c0ee8b1d-e8cd-494a-ba62-8e9c6a45f35c', b'1', 3, NULL, 'Narrativa e diálogo', '9551f23f-5fc4-4ef8-bdcb-417b11102f9b'),
('c2d72820-132c-4dc7-b9b9-10c49b40aaba', b'0', 2, NULL, 'Proibir métodos iterativos', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('c3512a15-776a-401a-935b-bdc1348e818d', b'1', 2, NULL, 'Os PMOs criam valor ao vincular a estratégia aos resultados', '1a2ee37c-1f24-466a-b59a-7970a2d56d3f'),
('c4157a58-958b-4779-91a9-8b917367a21d', b'0', 3, NULL, 'Deliver operational tasks exclusively', 'd2bc9a13-0d1a-4d24-a012-a5a4c1bd3894'),
('c4b51e95-69c4-4e29-8c8b-cf5f32b04c7d', b'0', 3, NULL, 'Varredura/Analise', '50127fef-b8c7-4f54-bc3c-2a860a7eaf13'),
('c6997e3b-1f66-4e53-b691-86cda4c6f8b7', b'0', 3, NULL, 'Estruturas de governança', 'c7c653a8-4d9a-4af7-93da-342dcc1d6bff'),
('c7448a34-efe3-4d31-8bc6-83462c55be3e', b'0', 0, NULL, 'Foco apenas em métricas financeiras', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('c79f8d71-27e1-4903-b3f1-6cd76988704d', b'0', 0, NULL, 'Estrutura de Governança', '85fc36f3-8f45-483c-8461-080b6e79927b'),
('c85e8672-9709-41ec-871d-b196973dd91d', b'1', 0, NULL, 'Determinam a disponibilidade das partes interessadas e o timing cultural', 'a357a043-6668-4da0-a4cc-406be5331cda'),
('c89565d8-8b45-4ec4-8ca6-aa0569cace77', b'0', 1, NULL, 'Evitação do engajamento das partes interessadas', '271f3fdf-d52b-43f5-9dd0-9bede84d5bfa'),
('c8f4f69b-3db8-483b-aae2-9e3f9ef06b14', b'0', 0, NULL, 'Maior transparência', 'a659cf74-74fb-4853-89d7-0f8b28f510fa'),
('c921c5eb-acf6-4fbd-b1e7-5ab9dfa29dc5', b'1', 0, NULL, 'Ágil', '580a1a41-fc48-4978-899b-4958e023f856'),
('c9a77b2d-40b6-4e2a-9d49-fa1539ca3873', b'0', 2, NULL, 'Estrutura Analítica do Projeto', 'f77d7f74-ea1f-43a4-bf6f-d5f092343978'),
('ca694774-c9e2-4d5a-ad76-61ef64ff7b93', b'0', 3, NULL, 'Exclusão de processos formais', '519bef57-6f85-42b0-bced-9b18b3cddb0a'),
('cad708e6-4dff-4ffc-ae91-08fc6030bf77', b'0', 3, NULL, 'Ignorar executivos', '5524f43e-5224-4bdd-b5da-1a03797d94d6'),
('ccffadcb-47cf-44b2-bc4e-69212b691cee', b'0', 3, NULL, 'Ignorância da diversidade cultural', 'c5847815-83c9-4eb2-9f8f-43e730a1811f'),
('cd922f6f-88f4-4ea6-95ab-558f0c926248', b'0', 0, NULL, 'Arbitragem legalista apenas', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('cdbb0f08-3701-4c44-8396-a1648b3582ee', b'0', 2, NULL, 'Entrega mais rápida', '7481b1ec-e880-4b27-afdc-4bc0d0837920'),
('ce389348-2d47-48cb-bbad-d06c629295a0', b'1', 3, NULL, 'Concentra-se em uma única unidade de negócios ou função', '7a04bfbd-4944-4184-a543-aa4ff5431e0b'),
('ce545cf5-5ca9-4498-be22-4e7d77273084', b'1', 3, NULL, 'Resistência e desengajamento', 'a659cf74-74fb-4853-89d7-0f8b28f510fa'),
('d0001207-b593-453f-9223-3057408a8698', b'0', 1, NULL, 'Silêncio', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('d13d6271-4582-40d0-8061-3d35da6bf656', b'1', 0, NULL, 'Aplicar novas práticas e ferramentas, respeitando a cultura', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('d195bd06-62cf-47cd-a977-5a4fa64b234e', b'1', 2, NULL, 'Responsabilidade e independência pessoal', 'b53b240a-4cd5-48a2-b0e9-03733a91a401'),
('d215dda3-1c14-412e-a909-3ed6d3783f1d', b'1', 1, NULL, 'Adaptar a governança para dar suporte à entrega ágil', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('d4444256-7576-4744-8c70-f0cae835550e', b'1', 2, NULL, 'Evitar marcos durante festivais ou temporadas sagradas', '45189219-4dc9-4672-a135-18d014382b3f'),
('d4acc07c-d400-4c96-b64c-d4530dded1d1', b'0', 1, NULL, 'Replace executive boards', 'd2bc9a13-0d1a-4d24-a012-a5a4c1bd3894'),
('d5c86b80-1b4e-4d90-ab07-91eedbb534b9', b'1', 2, NULL, 'Registro de Benefícios', '0dcae25e-de0a-4d08-90a4-0c5b67df1b3e'),
('d5e3086a-4a8d-422a-bd10-7f9bfbdda5d4', b'0', 1, NULL, 'Confiar apenas em modelos preditivos', 'f0dda351-f7e4-4400-bee0-65a274b1eac0'),
('d60209c9-9600-4b05-b20a-300756c810a4', b'1', 1, NULL, 'Estrutura Analítica do Trabalho (EAP)', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('d7d293d2-4cfe-4d61-8d0b-3935959a2515', b'1', 2, NULL, 'Identificam influências, interesses e expectativas culturais', 'd94707de-03b1-4d50-bd84-d50a431d8187'),
('d8e02117-18b7-4aea-9ef5-3465b9b9e660', b'1', 0, NULL, 'Respeito às Pessoas e à Cultura', 'a9842987-f52e-4921-9094-4eebf670ac53'),
('da9ec9d9-a3f5-4f07-85b9-ee626816f057', b'0', 1, NULL, 'Competição e escalada', 'c7c20a61-79e7-49a2-a270-b56271cf3d7a'),
('db1d0385-d7e9-461f-86d8-acce6de08ae8', b'0', 0, NULL, 'Substituir diretorias executivas', 'd0484a45-1cfa-46c0-a5fd-e6d8be6dae7f'),
('db9789b0-35d3-4422-b83c-fc9d6f212969', b'0', 0, NULL, 'Fraqueza na governança', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('dc4ce1a2-925a-427a-b4ae-8c75392f9ba6', b'0', 1, NULL, 'Only predictive delivery models', 'e0c3ac35-170c-44e5-904c-bced722b0e23'),
('dcd0c85a-1653-4e48-8fc6-6dc15b0365d2', b'0', 1, NULL, 'Ignorar disputas', 'df6cfbfa-587a-4507-b8e1-8f729cfd5fc8'),
('dcde619e-5441-4a5e-b95e-96eb212adfdf', b'1', 2, NULL, 'Respect for People & Culture', '4e9dba63-3d92-4dec-b5fa-c30024e789c2'),
('dd84cfa6-0e07-4751-8a65-ce5c0c4ab17b', b'1', 1, NULL, 'Adaptabilidade à cultura, tradição e contexto', '920d60e9-297e-4131-acba-0b211c16634d'),
('ddd5d3d7-6b89-4f2d-9a03-5b17db923bb8', b'0', 1, NULL, 'Registrar riscos e problemas', '1410448b-07f1-4638-b1ac-46c5533cc755'),
('de42c5bb-f60a-4396-b7c3-8b95c300b99f', b'1', 0, NULL, 'Five pillars and a cycle adaptable across contexts', 'e0c3ac35-170c-44e5-904c-bced722b0e23'),
('de9bffb7-408a-43bf-902b-ca6833183dda', b'0', 1, NULL, 'Escalar a entrega em múltiplos programas', 'd526d321-3570-4838-a376-1dc4aa0161df'),
('df800537-412e-452f-8f31-00e390f96af0', b'0', 3, NULL, 'Auditor Geral', '6cfa0698-bfb1-424d-9af7-464081e33d63'),
('dfb2e134-b58a-41e3-9a21-ddcc95b8b9ac', b'0', 2, NULL, 'Ignorar tradições em prol da eficiência', '71dfce07-e750-48d4-8c76-376ceca5dc27'),
('e03ca2a5-0856-4d31-9fe7-9d62d9d659c0', b'0', 1, NULL, 'Confidencialidade exclusiva', 'e57575cf-f563-4930-ac0b-68e14f4c6d3e'),
('e1908a78-e99a-4218-bb5e-7ccfafddf047', b'0', 1, NULL, 'Varredura', '79b70f77-72a9-447a-b273-3ad343d7ad37'),
('e1a95338-7f75-47e1-a8f8-e28ef18a9e71', b'1', 3, NULL, 'Realização e adoção de benefícios', 'e982f65e-e626-4926-b71f-f93ef0af61ec'),
('e2efd025-315f-4328-8bae-df505e512cc8', b'0', 0, NULL, 'Relatórios aprimorados', '7481b1ec-e880-4b27-afdc-4bc0d0837920'),
('e340eb1c-c154-47e3-a5db-748a8e125258', b'0', 0, NULL, 'Adaptabilidade cultural', '21494674-daea-4b4d-b915-b7e7a4e82d93'),
('e37d49c2-07cf-467d-8408-fb128a5ab1ad', b'0', 1, NULL, 'Falta de responsabilização', '5f4de645-54d0-488e-b3ed-47a098b935ad'),
('e37dad3d-df86-4918-871e-458cf1afa0e4', b'0', 1, NULL, 'Relatórios gerados mensalmente', '7e1ddfbd-7daf-4b7a-acf6-ad60d90ab549'),
('e3fcb608-8b93-48e4-85a5-c30226c8dab7', b'1', 2, NULL, 'Estatuto/Termo de Abertura do PMO', 'dfb76f4f-00a8-411c-aeab-9af4a2c9f036'),
('e51fb9bb-1b75-4316-b0cf-6e22292d8426', b'0', 1, NULL, 'Evasão à autoridade', '519bef57-6f85-42b0-bced-9b18b3cddb0a'),
('e648fb14-095d-4cc6-9b65-059c5209bf1e', b'0', 0, NULL, 'Nível departamental', 'd3a4fb92-e87c-419b-92a8-736b83362824'),
('e712d0d9-1871-42ad-a7ea-de4753ce3250', b'0', 2, NULL, 'Somente resultados mais rápidos', 'a3e3b57e-ac7a-42fd-b034-d7e25f6f9b23'),
('e8d0d710-3dd8-4b79-b6eb-db61b5fcbd21', b'0', 0, NULL, 'Termo de Abertura do PMO', '17090bb5-2ef0-43ca-ad1e-3150da9b661e'),
('e911c76a-6913-4082-bc5c-c96e6cd11847', b'0', 3, NULL, 'Ele fornece calendários culturais', 'fde9a9f3-7c36-455c-b41a-ce1cbc319b78'),
('e91d5f55-e5c0-4857-8f9b-f9cc81453ab9', b'0', 0, NULL, 'Inovação', 'abca00d5-fca5-43f1-b3b5-1f1fe1532f70'),
('e97623ed-72b5-4274-8b28-aa53d050e33d', b'0', 3, NULL, 'Mapa de Stakeholders', '48c5a0a6-069c-4511-bd64-cd07592de3c9'),
('ea1db957-c654-451b-8c21-56752d4dd774', b'0', 0, NULL, 'Concentrar-se apenas em relatórios de custos', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('ea9078f2-b5b2-44bb-bf83-0451d49029d4', b'0', 2, NULL, 'Benefícios sem autoridade', 'd4d2e09b-3851-4484-9a88-f03eccf42323'),
('eb177e76-6e48-47c0-8597-b7964306bc1c', b'1', 3, NULL, 'Fornecer supervisão enquanto se adapta ao método de entrega', '208d6b75-a87e-482f-89e5-c8622d920b7c'),
('eb239b8a-b0b2-487a-b890-2095bf8ca7f4', b'0', 1, NULL, 'Replace senior executives', 'b87d1b42-c2c8-4ea1-937e-849a5a3ae49e'),
('ec53c19a-e0ac-4629-8082-9215ea86577b', b'1', 2, NULL, 'IA, ESG e resiliência', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('ed4beb4a-143b-4737-95b9-9d98cc9af101', b'1', 1, NULL, 'Governance & Alignment', '2df03a97-1199-4f82-b0f5-173dee3b5666'),
('edaee53b-8019-4dd9-a38b-34dabd13cc28', b'0', 3, NULL, 'Benefícios focam apenas em resultados financeiros', '0666facb-fea3-4940-a973-bcc54ada0647'),
('ee060a8f-7ace-4efe-b572-464b3d356ee8', b'0', 3, NULL, 'A governança é ignorada', '3c55be4e-75ba-4c1b-82b0-853c9519b673'),
('ee62e828-2f71-48a8-bdb7-e37b60427cb5', b'1', 3, NULL, 'Análise de stakeholders, contexto e cultura', 'd5c647d1-7e80-4fd0-96e7-8d9b33015dff'),
('ee7ee284-d1cb-475f-b8a5-38d15fa869ce', b'1', 0, NULL, 'Build a foundation in PMO governance and delivery', 'b87d1b42-c2c8-4ea1-937e-849a5a3ae49e'),
('eea11631-869f-4953-ad64-9e060d86e1bb', b'0', 0, NULL, 'Somente conformidade', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('eedc6e5e-bedc-4c9d-b8cb-b34a6ced4a59', b'0', 0, NULL, 'Concentrar-se apenas em relatórios', '147ef730-d25b-4b51-af79-3e5d229c0ecd'),
('f0029df0-8402-44a9-a77b-1440571a882c', b'0', 2, NULL, 'PMOs deliver short-term reports only', '030cb748-0d49-49c3-a9f6-7bdd7cbf4470'),
('f3727174-d737-4e80-ab09-e59e3a76d07c', b'0', 0, NULL, 'Otimizar Eficiência, Sinergias e Ganhos financeiros em todos os projetos do portfólio.', '1da98368-6930-4d1f-b7ba-6a7ca5709794'),
('f4fbe73b-23fa-4e67-8452-aa3736f77417', b'1', 0, NULL, 'Inovação e Preparação para o Futuro', '98d34473-26d2-41fb-b6ff-8404e6556252'),
('f5d9313b-07bc-49f3-b4dc-d18bf0c7130d', b'0', 0, NULL, 'Eliminação da governança', '8d960f6f-acb4-43c0-89aa-7e2ec8be0c52'),
('f70b43c4-5cfb-4d90-8f2f-81c5442fb0f4', b'0', 2, NULL, 'Execução da Entrega', 'abca00d5-fca5-43f1-b3b5-1f1fe1532f70'),
('f7cabf80-a689-4f93-91b7-a9b74991fe2a', b'0', 2, NULL, 'Contratos formais exclusivamente', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('f927520d-620f-4650-9fe6-7743e9c6dd01', b'0', 3, NULL, 'Fornece apenas conselhos e modelos', 'e8da5925-4c3a-4c09-8890-cad0e4e2c26b'),
('f9dd6082-a74d-4ad8-8e94-0aaa50bf3b58', b'0', 1, NULL, 'Entrega preditiva rígida', '02de7bc8-1fa3-4f8a-9a2d-db376aaafda1'),
('fa032a32-1c22-4f30-aa0e-e3402a229a5f', b'0', 2, NULL, 'Lead global corporate portfolios', 'b87d1b42-c2c8-4ea1-937e-849a5a3ae49e'),
('fa1da5df-0e7c-471c-86e2-2bbe4b3b6a2e', b'1', 3, NULL, 'Narrativa e diálogo', 'e6ed47fe-d014-4e8c-af87-f9d4fb69f007'),
('fac1b7a3-f7a0-4970-aa20-6fe5583f5281', b'1', 3, NULL, 'Mediação de anciãos ou conselhos familiares', '8bf3fc5c-ee88-4e2b-aabd-c442b0e81437'),
('fda4174d-10f6-42af-87a6-8e112623b038', b'0', 2, NULL, 'Aprovação mais rápida do projeto', 'a659cf74-74fb-4853-89d7-0f8b28f510fa'),
('ff4bf478-e5da-40ec-a8ee-8b7000a0f4ca', b'0', 3, NULL, 'Maximização do lucro', 'ec80aa83-e0ff-4013-b5a0-7ab5e1d950e6'),
('ff4d4ec6-f0e7-4232-af01-2cb1366cf4f7', b'0', 3, NULL, 'Dez áreas de conhecimento e dezenas de processos', 'ba06689e-20f9-48f9-834c-21f4da657e76');

-- --------------------------------------------------------

--
-- Estrutura para tabela `question_tags`
--

CREATE TABLE `question_tags` (
  `question_id` varchar(255) NOT NULL,
  `tags` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `refresh_tokens`
--

CREATE TABLE `refresh_tokens` (
  `id` varchar(255) NOT NULL,
  `expires_at` datetime(6) NOT NULL,
  `revoked` bit(1) NOT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `refresh_tokens`
--

INSERT INTO `refresh_tokens` (`id`, `expires_at`, `revoked`, `user_id`) VALUES
('627d6997-09fe-48f2-8256-758f9902638d', '2026-02-28 20:13:35.692341', b'0', '3d108c12-e04d-404e-967c-48612687b73a'),
('9e3fe5ab-82bb-4cdf-9aff-10569712a1d3', '2026-02-28 19:18:31.874054', b'0', '3d108c12-e04d-404e-967c-48612687b73a'),
('fd628bc6-5357-4fdf-85f1-56d6b5afede5', '2026-02-27 20:57:34.338124', b'0', '3d108c12-e04d-404e-967c-48612687b73a');

-- --------------------------------------------------------

--
-- Estrutura para tabela `reports`
--

CREATE TABLE `reports` (
  `id` varchar(255) NOT NULL,
  `completed_at` datetime(6) DEFAULT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `download_url` varchar(255) DEFAULT NULL,
  `filter_params` text DEFAULT NULL,
  `format` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `report_type` varchar(255) DEFAULT NULL,
  `schedule` varchar(255) DEFAULT NULL,
  `schedule_recurring` bit(1) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `template_difficulty_distribution`
--

CREATE TABLE `template_difficulty_distribution` (
  `template_id` varchar(255) NOT NULL,
  `question_count` int(11) DEFAULT NULL,
  `difficulty` enum('EASY','EXPERT','HARD','MEDIUM') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `template_difficulty_distribution`
--

INSERT INTO `template_difficulty_distribution` (`template_id`, `question_count`, `difficulty`) VALUES
('6761541d-aac7-4250-8ed8-994ea73c0cdf', 10, 'EASY'),
('6761541d-aac7-4250-8ed8-994ea73c0cdf', 3, 'HARD'),
('6761541d-aac7-4250-8ed8-994ea73c0cdf', 27, 'MEDIUM');

-- --------------------------------------------------------

--
-- Estrutura para tabela `template_domain_distribution`
--

CREATE TABLE `template_domain_distribution` (
  `template_id` varchar(255) NOT NULL,
  `question_count` int(11) DEFAULT NULL,
  `domain_name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `template_domain_distribution`
--

INSERT INTO `template_domain_distribution` (`template_id`, `question_count`, `domain_name`) VALUES
('6761541d-aac7-4250-8ed8-994ea73c0cdf', 8, 'Domínio 1: Fundamentos do Framework GPMOi™'),
('6761541d-aac7-4250-8ed8-994ea73c0cdf', 8, 'Domínio 2: Noções básicas de governação e alinhamento'),
('6761541d-aac7-4250-8ed8-994ea73c0cdf', 8, 'Domínio 3: Sensibilização para a Entrega e Benefícios'),
('6761541d-aac7-4250-8ed8-994ea73c0cdf', 8, 'Domínio 4: Sensibilização sobre Pessoas e Cultura'),
('6761541d-aac7-4250-8ed8-994ea73c0cdf', 8, 'Domínio 5: Inovação e Preparação para o Futuro Introdução');

-- --------------------------------------------------------

--
-- Estrutura para tabela `users`
--

CREATE TABLE `users` (
  `id` varchar(255) NOT NULL,
  `avatar_url` varchar(255) DEFAULT NULL,
  `created_at` datetime(6) NOT NULL,
  `deleted` bit(1) NOT NULL,
  `deleted_at` datetime(6) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `email_verified` bit(1) NOT NULL,
  `locale` varchar(10) DEFAULT NULL,
  `locked` bit(1) NOT NULL,
  `name` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('ADMIN','USER') NOT NULL,
  `timezone` varchar(50) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `version` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `users`
--

INSERT INTO `users` (`id`, `avatar_url`, `created_at`, `deleted`, `deleted_at`, `email`, `email_verified`, `locale`, `locked`, `name`, `password`, `role`, `timezone`, `updated_at`, `version`) VALUES
('00512a0a-e385-448a-b3ba-666baba7ae4f', NULL, '2025-11-26 11:27:16.444120', b'1', '2025-11-26 13:49:23.751581', 'emanuel.ambrosio@inapme.gov.ao', b'0', 'en', b'0', 'Emanuel Aldires Francisco Ambrósio', '$2a$10$HPMDcxXL3HpnUBaertEgnud7ahRLn1oB/PbsAiZO2IsTBo2PJaZVG', 'USER', 'UTC', '2025-11-26 11:36:32.584626', 3),
('06be9887-b114-46d9-81c5-e5f9bf79dc50', 'https://api.gpmoi.org/api/uploads/avatars/06be9887-b114-46d9-81c5-e5f9bf79dc50_e35e3e25-5cfb-4bea-92cf-c294249ffe1a.jpg', '2026-01-24 13:02:37.311577', b'0', NULL, 'felixjulio242@gmail.com', b'1', 'en', b'0', 'Júlio Correia Félix', '$2a$10$.lfwGOG1Z73pMg4WgdegCeJjNYl5xTza.XAJhu8SfbnOSc5F8EAlC', 'USER', 'UTC', '2026-01-26 10:41:26.278795', 2),
('0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f', NULL, '2025-11-04 11:20:52.956066', b'0', NULL, 'alexandre.panzo.manuel@hotmail.com', b'1', 'en', b'0', 'Alexandre Afonso Panzo Manuel', '$2a$10$3r6g2VYZpkRnGifcV81GluFumBtsaiyApup3vc2I8PCeBK/vGvlhe', 'USER', 'UTC', '2025-11-26 11:33:59.362235', 2),
('39089247-4b8e-4dcc-9fda-d8479d86770f', NULL, '2026-01-22 06:37:39.791129', b'0', NULL, 'longmalongma@foxmail.com', b'1', 'en', b'0', 'Long Ma', '$2a$10$6Y.8wbouXzZI6pPYLq0Z1OMLpKv0GxVo4nknFcjvnykRmxQ6bTioe', 'USER', 'UTC', '2026-01-22 06:38:01.163811', 1),
('39cbcffb-72b5-43e2-8094-a07828063817', NULL, '2025-11-03 07:01:20.303815', b'0', NULL, 'deivdantonio@hotmail.com', b'0', 'en', b'0', 'David Amândio Carlos António', '$2a$10$v/xHSsIFMqsA4UXN50dU3uY8vEnGc9rBb9VA.t00Mha38crElYyx2', 'USER', 'UTC', '2025-11-03 07:01:20.303815', 0),
('3d108c12-e04d-404e-967c-48612687b73a', NULL, '2025-10-17 05:48:32.577371', b'0', NULL, 'admin@gpmoi.org', b'1', 'en', b'0', 'Admin', '$2a$10$8Z2eXh/Gm2Nvw6zp1mo/YuauiLO2bXjMJrX0mAM8EowTh5wzyuhwa', 'ADMIN', 'UTC', '2025-10-17 05:48:32.577376', 0),
('3de63177-a788-4f84-8509-d8f11e68618d', 'https://api.gpmoi.org/api/uploads/avatars/3de63177-a788-4f84-8509-d8f11e68618d_e9e7d588-dde3-446c-8898-9b5945f267e3.jpeg', '2026-01-12 09:37:58.495702', b'0', NULL, 'adi980827@gmail.com', b'1', 'en', b'0', 'Adianet Hechavarría Pavón', '$2a$10$k8Piz0TSztBhlLzMT9G2v.yqwiA8yz5ALMBoLnf50CyOpclE6AhHS', 'USER', 'UTC', '2026-01-12 09:41:09.451625', 2),
('420fdd88-2b75-40ce-9dd6-8da9bad79fb8', NULL, '2025-11-04 21:03:52.321867', b'0', NULL, 'adilson.moniz@inapem.gov.ao', b'1', 'en', b'0', 'Adilson Capitango Viegas Moniz', '$2a$10$uUSZBX1J3X5rVbuIKTpHBuAq0fc1eP6eR9/zemUAloWxXaxa/qux6', 'USER', 'UTC', '2025-11-04 21:05:12.721750', 1),
('46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a', 'https://api.gpmoi.org/api/uploads/avatars/46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a_98998ac4-783e-4eb1-9d0e-93367ec329a2.png', '2025-10-17 22:06:15.806013', b'0', NULL, 'isaacadete@hotmail.com', b'1', 'en', b'0', 'Manuel do Rosário Isaac Cadete', '$2a$10$5JXKttHm0wkluoFAos7uQej1Vf2GmOGVfIXViMTBy4h6qkEH1Yycq', 'USER', 'UTC', '2025-10-17 22:13:57.226049', 2),
('56d52abf-8247-4799-b6b6-106dcb83d35f', NULL, '2026-01-28 09:49:30.170295', b'0', NULL, 'gabrielmonnerat10@gmail.com', b'1', 'en', b'0', 'Gabriel Bernardes Monnerat', '$2a$10$swYN6tW8ZI.DAFgF6E7le.ceGvhoXqSGkGFKKVYsV6k2mkpKVTYI6', 'USER', 'UTC', '2026-01-28 09:49:47.431095', 1),
('62050ac6-50b8-4ca4-a150-a817251a576f', NULL, '2025-11-03 04:36:19.879574', b'0', NULL, 'segundowilson3@gmail.com', b'0', 'en', b'0', 'Wilson Segundo', '$2a$10$Y9vDZM11121XzRqiPKkj.eRbyJU6vq0nC0wY1VQTmWqQ/OdyzHZsS', 'USER', 'UTC', '2025-11-03 04:36:19.879575', 0),
('6b488e7c-941c-4d00-bbfc-0899064e837e', 'https://api.gpmoi.org/api/uploads/avatars/6b488e7c-941c-4d00-bbfc-0899064e837e_6522ac26-c856-4aeb-b2e5-57b095326b74.png', '2026-01-24 12:56:15.654410', b'0', NULL, 'ebenezervilola@gmail.com', b'1', 'en', b'0', 'Ebenézer Vilola Cangondo', '$2a$10$mjpYifErXGEM9pdx1ND9u.5EtRX05IgPAUjLuIrEBA93Nt8BDBTgS', 'USER', 'UTC', '2026-01-24 13:07:01.550550', 2),
('6d3bf02b-fb0c-4842-8e8a-3b53bc08c553', 'https://api.gpmoi.org/api/uploads/avatars/6d3bf02b-fb0c-4842-8e8a-3b53bc08c553_f589708f-31f3-43ad-819f-05c61d1af960.jpeg', '2025-12-01 19:35:21.778980', b'0', NULL, 'vladimiromacedo18@angolaonline.net', b'1', 'en', b'0', 'Vladimiro Macedo Francisco', '$2a$10$gXmOT9BrYSFEgoCayP2XQOTHg1bdy9DFDU07wm2cQVWs0kDXufmeG', 'USER', 'UTC', '2025-12-01 19:38:55.396316', 2),
('70a21c6c-71c2-4350-93c3-3efce9ef6aeb', 'https://api.gpmoi.org/api/uploads/avatars/70a21c6c-71c2-4350-93c3-3efce9ef6aeb_972410ca-817b-4772-8c1f-e442df08ef36.jpg', '2025-11-09 17:35:20.641871', b'0', NULL, 'maurocristovao1998@gmail.com', b'1', 'en', b'0', 'Mauro Paulo Mateus', '$2a$10$AxUO06WjbjIE0lWpvCFzbekl15ZIewFhYsMpCMADf5ocZuP63Odme', 'USER', 'UTC', '2025-11-09 17:39:42.712336', 2),
('74589403-3cd0-4545-9ebb-15c9b8868e99', NULL, '2025-12-05 16:16:11.027132', b'0', NULL, 'samuel.polizzi@nationalgrid.com', b'1', 'en', b'0', 'Samuel Polizzi', '$2a$10$fOmM3xNtCMfvgIj7Z06tcO.JntVNMj/nWDLV3qvhvgIofRMR7SQ7a', 'USER', 'UTC', '2025-12-05 16:16:31.732774', 1),
('8dec8b83-776b-43a3-970d-ae223d140b90', 'https://api.gpmoi.org/api/uploads/avatars/8dec8b83-776b-43a3-970d-ae223d140b90_a1ca41ea-7aa7-48c7-82fd-089e23bb0ee5.jpg', '2025-11-03 02:04:12.828223', b'0', NULL, 'desideriosaraiva94@gmail.com', b'1', 'en', b'0', 'Desidério João Saraiva', '$2a$10$qvJJaQkPiqT5EznOIiAmxelWAokIHFQnipbu.Kn6Q9vsBchZKrv1K', 'USER', 'UTC', '2025-11-03 02:15:18.787961', 2),
('8ee9db07-34fb-4328-be40-246c2d949caa', 'https://api.gpmoi.org/api/uploads/avatars/8ee9db07-34fb-4328-be40-246c2d949caa_cb66b166-6e46-4ac1-be79-01e724018343.jpeg', '2025-11-03 08:27:35.724880', b'0', NULL, 'adilson.mateus@hotmail.com', b'1', 'en', b'0', 'Adilson Pedro Mateus', '$2a$10$X7CcpdfXmJC3GkqGyxQlguJ/zqEy7qKvENmUnKuSVF/PmjejGZAbG', 'USER', 'UTC', '2025-11-03 09:12:25.539644', 2),
('a2433ade-7a34-48ad-a98f-76b47c957d65', NULL, '2025-11-26 11:33:30.335167', b'0', NULL, 'ricardo.silva@inapem.gov.ao', b'1', 'en', b'0', 'Ricardo da Silva', '$2a$10$o5xjceNEQwxpQFEOGeLqxubq93R6Ow0T3naTNzJQzHsG0DlkZHJgy', 'USER', 'UTC', '2025-11-26 11:34:04.317543', 1),
('a8c35c26-3c42-4fff-8342-4f9516676fbf', 'https://api.gpmoi.org/api/uploads/avatars/a8c35c26-3c42-4fff-8342-4f9516676fbf_a825a625-2c10-472a-b713-913be21e2f64.jpg', '2025-11-18 08:51:15.806109', b'0', NULL, 'lidiaica76@gmail.com', b'1', 'en', b'0', 'Lídia dos Prazeres Bequengue Dias Cadete Ica', '$2a$10$RojgtmdfcEQdKqCFB40HgOHUCw3XeQkds3lt7HetdbkIde5asblvy', 'USER', 'UTC', '2025-11-18 09:15:51.799846', 2),
('b7a97315-7fbe-469c-b3ba-7a8be0d76a67', NULL, '2025-11-03 12:39:24.454271', b'0', NULL, 'sergiomartins922392762@gmail.com', b'0', 'en', b'0', 'Sérgio Francisco André Martins', '$2a$10$wnbbSR7At2KMYTRmPNed9OSGBVNV21xxTiBBu9Czqx.ZHfSZdWHH2', 'USER', 'UTC', '2025-11-03 12:39:24.454272', 0),
('b9c04ae5-847a-499d-80d8-3faaef0eef00', 'https://api.gpmoi.org/api/uploads/avatars/b9c04ae5-847a-499d-80d8-3faaef0eef00_f7995490-c1e0-4d73-9b7c-e05c95ce99bf.jpeg', '2025-11-02 22:55:02.799745', b'0', NULL, 'augustodagraca92@gmail.com', b'1', 'en', b'0', 'Augusto da Graça', '$2a$10$.zJZnLyCCAy3u4jwgamxx.JaffvRFpyd0tqCHl4TJu8PYYJrVGc.C', 'USER', 'UTC', '2025-11-02 23:01:10.563550', 2),
('b9c59ff5-e20e-44ca-845a-2c6348e3d2d9', 'https://api.gpmoi.org/api/uploads/avatars/b9c59ff5-e20e-44ca-845a-2c6348e3d2d9_16e3d73f-9d55-48c5-a470-09b83e300edd.png', '2025-11-29 19:21:19.703347', b'0', NULL, 'edvaldocruzpires@gmail.com', b'1', 'en', b'0', 'Edvaldo A. Cruz Pires', '$2a$10$2taD6xJBvZS6rV3OxMBT9uLaAiUQ.W7uxb77nTF6hhQh8FyiFgdPK', 'USER', 'UTC', '2026-01-29 11:10:51.490475', 3),
('c1859aca-ebaf-4811-81ac-9cf1b42c7211', 'https://api.gpmoi.org/api/uploads/avatars/c1859aca-ebaf-4811-81ac-9cf1b42c7211_ec690412-b542-4d53-9fa8-2dbd9be022b9.jpg', '2025-11-26 13:12:40.610057', b'0', NULL, 'emanuel.ambrosio@inapem.gov.ao', b'1', 'en', b'0', 'Emanuel Aldires Francisco Ambrósio', '$2a$10$1nQ4IYvaDvQ/PY76HPj.ruHqYG5eQQMCtfs90dOQ3J0AmX3iDRUQe', 'USER', 'UTC', '2025-11-26 13:19:09.898832', 2),
('c1dfbf86-02d9-40d1-9bb2-823d12b139d5', NULL, '2026-01-24 13:01:18.493603', b'0', NULL, 'lucianalfred60@gmail.com', b'1', 'en', b'0', 'Luciano Cambing Alfredo', '$2a$10$OVLexWfeoaHOHeNQqctqie7yYwQ1ymsIki7pXwv4lZMQpf/XOveHq', 'USER', 'UTC', '2026-01-24 13:01:55.426836', 1),
('cedfb3cd-d2bf-4513-8295-f45d6efbb357', NULL, '2026-02-20 21:05:13.073243', b'0', NULL, 'okandze7@gmail.com', b'1', 'en', b'0', 'Okandzé', '$2a$10$6xczTlWvFf8VYicYtv0tauG9MrImVWgA51pfB9UrPWlMGEh.7Oln.', 'USER', 'UTC', '2026-02-20 21:06:18.074661', 1),
('d4a84d2a-e253-4f40-a62c-4a14b9a64ed2', NULL, '2025-11-17 09:02:17.323400', b'0', NULL, 'gisela.moreira@inapem.gov.ao', b'1', 'en', b'0', 'Gisela Lukanda Fastudo de Castro Moreira', '$2a$10$nxxWh88KZJ2xDPmsTQDkdetThaFIte7U0pX0xZezYA55RdrawpedC', 'USER', 'UTC', '2025-11-17 09:02:54.405635', 1),
('f20de5de-b419-4afe-9487-cc3231a66de2', 'https://api.gpmoi.org/api/uploads/avatars/f20de5de-b419-4afe-9487-cc3231a66de2_6834f141-9b8d-468d-9984-2e6dbd6371df.jpg', '2025-11-03 05:04:11.298658', b'0', NULL, 'aldinomanuel11@gmail.com', b'1', 'en', b'0', 'Aldino Domingos Manuel', '$2a$10$jJjtrZoPpPGC22IFksBbvOgewByg4SCbOxhfPUD.6kXUScUMiorbW', 'USER', 'UTC', '2025-11-03 05:06:22.871308', 3);

-- --------------------------------------------------------

--
-- Estrutura para tabela `user_activity_logs`
--

CREATE TABLE `user_activity_logs` (
  `id` varchar(255) NOT NULL,
  `activity_type` enum('ACCOUNT_LOCKED','ACCOUNT_UNLOCKED','ADMIN_ACTION','CERTIFICATE_VIEW','CPD_ACTIVITY_CREATED','CPD_ACTIVITY_DELETED','CPD_ACTIVITY_REVIEWED','CPD_ACTIVITY_UPDATED','CPD_CYCLE_COMPLETED','CPD_CYCLE_CREATED','CPD_CYCLE_EXPIRED','EMAIL_VERIFICATION','EXAM_START','EXAM_SUBMIT','LOGIN','LOGOUT','PASSWORD_CHANGE','PASSWORD_RESET_COMPLETE','PASSWORD_RESET_REQUEST','PAYMENT','PROFILE_UPDATE') NOT NULL,
  `description` varchar(255) NOT NULL,
  `details` varchar(500) DEFAULT NULL,
  `ip_address` varchar(255) NOT NULL,
  `timestamp` datetime(6) NOT NULL,
  `user_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `user_profiles`
--

CREATE TABLE `user_profiles` (
  `id` varchar(255) NOT NULL,
  `address` varchar(255) DEFAULT NULL,
  `areas_of_interest` varchar(255) DEFAULT NULL,
  `city` varchar(255) DEFAULT NULL,
  `country` varchar(255) DEFAULT NULL,
  `current_company` varchar(255) DEFAULT NULL,
  `current_job_title` varchar(255) DEFAULT NULL,
  `currentpmorole` varchar(255) DEFAULT NULL,
  `date_of_birth` date DEFAULT NULL,
  `education` varchar(2000) DEFAULT NULL,
  `industry` varchar(255) DEFAULT NULL,
  `last_updated` datetime(6) DEFAULT NULL,
  `linkedin` varchar(255) DEFAULT NULL,
  `motivation_for_certification` varchar(255) DEFAULT NULL,
  `personal_website` varchar(255) DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `pmo_experience` varchar(2000) DEFAULT NULL,
  `postal_code` varchar(255) DEFAULT NULL,
  `profile_completed` bit(1) DEFAULT NULL,
  `state` varchar(255) DEFAULT NULL,
  `target_certifications` varchar(255) DEFAULT NULL,
  `years_of_experience` int(11) DEFAULT NULL,
  `user_id` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `user_profiles`
--

INSERT INTO `user_profiles` (`id`, `address`, `areas_of_interest`, `city`, `country`, `current_company`, `current_job_title`, `currentpmorole`, `date_of_birth`, `education`, `industry`, `last_updated`, `linkedin`, `motivation_for_certification`, `personal_website`, `phone`, `pmo_experience`, `postal_code`, `profile_completed`, `state`, `target_certifications`, `years_of_experience`, `user_id`) VALUES
('08369659-9d25-4d8e-8073-b9c2266fbbbf', 'Angola, Luanda, Viana Estalagem', '', 'Luanda', 'AO', 'Nova Select', 'Software Developer', 'Aspiring', '1998-05-29', 'Ensino Médio de Informática', 'Technology', '2025-11-09 17:41:47.587357', 'https://www.linkedin.com/in/mauro-mateus-4a29ba238/', '', '', '+244951017869', 'No Experience', '', b'1', '', 'Multiple', 6, '70a21c6c-71c2-4350-93c3-3efce9ef6aeb'),
('111c0e27-61ef-44ac-a6a9-5054e6435525', 'NIcolau Gomes Spencer Maculusso', 'Gestão de Projectos e infra Estruturas de IT', 'Luanda', 'AO', 'Yinson', 'I.T Coordinator', 'Aspiring', '1982-11-12', 'Licenciatura', 'Other', '2026-01-24 18:24:36.210563', 'https://www.linkedin.com/in/edvaldo-p-04153a69/', 'A certificação CI-PMO representa uma oportunidade estratégica para aprofundar meus conhecimentos em governança, gestão de portfólio, programas e projetos, fortalecendo minha atuação em ambientes organizacionais orientados a resultados. ', 'www.eacp.net', '+2449242622697', '0-1 years', '244', b'1', 'Luanda', 'CI-PMO', 11, 'b9c59ff5-e20e-44ca-845a-2c6348e3d2d9'),
('20ec5ef1-020d-4710-b052-7ee36e0047d5', 'Centralidade do Kilamba, Quarteirão Y17, Apt 54', 'Configuração de PMO ', 'KILAMBA', 'AO', 'SINIMAR - COMERCIO GERAL , (SU), LDA', 'Tecnico do Departamento de Estudos e Estatísticas ', 'Other', '1991-01-01', 'Licenciatura em Relações Internacionais', 'Other', '2025-11-17 08:57:08.573827', '', 'Aperfeiçoamento em matérias em PMO ', 'adilsonmoniz2008@hotmail.com ', '+244924057387', '7-10 years', '', b'1', 'LUANDA', 'CPMO-A', 11, '420fdd88-2b75-40ce-9dd6-8da9bad79fb8'),
('349f8955-624f-434b-ae05-51312476d2d2', '308 Road, Licang District, Qingdao, Shandong, China', '', 'Qingdao', 'CN', 'KraftHeinz', 'Production Manager', 'Project Manager', '1988-04-04', 'Master Degree', '', '2026-01-22 06:39:52.560740', 'https://www.linkedin.com/in/larry-ma-8b5819108/', '', '', '+8615192635739', '4-6 years', '266114', b'1', 'Shandong', 'Multiple', 11, '39089247-4b8e-4dcc-9fda-d8479d86770f'),
('53bf1261-ab0d-4d51-8ee6-6ffa798afb57', 'Kilamba', '', 'Luanda', 'AO', 'ISPTEC', 'Gerente de Projectos', 'Project Manager', '2000-10-23', 'Licenciado', 'Other', '2026-01-29 05:21:12.347133', 'www.linkedin.com/in/júlio-félix00', '', '', '+244 925275569', '0-1 years', '000', b'1', 'LUANDA', 'CI-PMO', 1, '06be9887-b114-46d9-81c5-e5f9bf79dc50'),
('5bc0bda3-6e97-42d0-a313-1c4252bfb3a8', '', 'Managment', 'Luanda', 'AO', 'Kima Kietu ', 'Director ', 'PMO Director', '1992-03-17', 'Master', 'Other', '2025-11-02 23:12:00.766877', 'https://www.linkedin.com/in/augusto-da-gra%C3%A7a-30a65416a?utm_source=share&utm_campaign=share_via&utm_content=profile&utm_medium=ios_app', 'I want learn more about ', '', '+224925265030', 'No Experience', '', b'1', 'Luanda', 'CI-PMO', 3, 'b9c04ae5-847a-499d-80d8-3faaef0eef00'),
('69550169-7559-4d50-a55c-ab5a2e1d2b31', 'av jardins de santa monica', '', 'rio de janeiro', 'BR', 'no current company', 'Student', '', '2005-08-01', '', 'Finance', '2026-01-28 09:53:59.359130', 'linkedin.com/in/gabriel-monnerat-a6884937b', 'boost and increase my knowledge as well as being more qualified to operate in the market ', '', '', 'No Experience', '22793095', b'1', 'rio de janeiro', 'CI-PMO', 1, '56d52abf-8247-4799-b6b6-106dcb83d35f'),
('6d64caa4-9d5c-4cb9-99c6-b54154b2b307', '', '', 'Luanda', 'AO', 'INAPEM', 'Consultora Financeira', 'Aspiring', '1993-08-22', 'Licenciada em Gestão Financeira', 'Other', '2025-11-26 11:34:28.158344', '', '', 'lidia.cadete@inapem.gov.ao', '+244934191619', 'No Experience', '000', b'1', 'Luanda', 'QP-PMO', 1, 'a8c35c26-3c42-4fff-8342-4f9516676fbf'),
('7c9538e4-6818-4f63-9e4d-53c3f144a852', '', '', 'Luanda', 'AO', 'ENAPP', 'Chefe de Departamento de Inovação e Assistência Técnica ', '', '1990-04-11', 'Licenciatura ', 'Other', '2025-11-03 05:09:01.177823', '', '', '', '+244924077929', '', '', b'1', 'Luanda', 'QP-PMO', 6, 'f20de5de-b419-4afe-9487-cc3231a66de2'),
('808dd8ac-a445-4e9a-a82a-6efe73a1e88a', 'Rua Beto Carneiro', '', 'Luanda', 'AO', 'INAPEM', 'Técnico', 'Aspiring', '1986-03-22', 'Técnico Superior de Segunda Classe', 'Other', '2025-11-28 12:17:26.397895', '', '', '', '+244924008066', 'No Experience', '', b'1', 'Luanda', 'EP-PMO', 1, 'c1859aca-ebaf-4811-81ac-9cf1b42c7211'),
('8a0ffa36-5ae6-4b98-ae6e-0f89863af317', 'Sétima rua das 500 casas', 'Todas as áreas ', 'Viana', 'AO', 'Escola de condução MRC ', 'Director Técnico ', 'Other', '1994-06-22', '4° de Direito ', 'Education', '2025-11-03 02:14:30.293287', '', '', '', '+244929444840', 'No Experience', '', b'1', 'Luanda', 'CI-PMO', 6, '8dec8b83-776b-43a3-970d-ae223d140b90'),
('8ceca1c7-9a66-4708-8185-559771cba452', 'Esplana Gamepa', 'Portefolio Management, System Management, Web Development ', 'Luanda', 'AO', 'AMOGJ - Angolan Mineral, Oil & Gas J', 'System Administrator ', 'Project Manager', '2001-03-09', 'Senior Technical ', 'Technology', '2025-12-01 19:43:12.372533', 'https://linkedin.com/in/vladimiroaf', '', 'www.angolaonline.net', '+244930853431', '2-3 years', '00000', b'1', 'Luanda', 'QP-PMO', 6, '6d3bf02b-fb0c-4842-8e8a-3b53bc08c553'),
('9248b8e4-86a3-41bb-b17e-dbf37ffe727d', 'Bairro Alvalade, Rua Kateculo Mengo, nº 66 r/c', '', 'Luanda', 'AO', 'OP-ILUNGI PRESTAÇÃO DE SERVIÇOS (SU) LDA', 'General Manager', 'PMO Analyst', '1989-09-29', 'Msc in Applied Science', 'Consulting', '2025-11-26 11:24:39.531828', 'https://www.linkedin.com/in/isaaccadete/', '', '', '+244935793270', '4-6 years', '00011', b'1', 'Luanda', 'Multiple', 6, '46e0c09b-c0ed-41fe-95c3-3d6f5f87c22a'),
('9d3163f6-d81f-4adf-b348-b59166d6ae77', 'luanda', 'Gestao de Projetos', 'luanda', 'AO', 'Ilungi', 'Desenvolvedor Backend Juniot', 'Aspiring', '2001-11-11', 'Licenciatura', 'Consulting', '2026-01-29 11:25:04.926721', 'https://www.linkedin.com/in/lucian-alfred-7babbb216?utm_source=share&utm_campaign=share_via&utm_content=profile&utm_medium=ios_app', 'Ser Gestor', 'https://www.linkedin.com/in/lucian-alfred-7babbb216?utm_source=share&utm_campaign=share_via&utm_content=profile&utm_medium=ios_app', '+244 954191309', 'No Experience', '+244', b'1', 'luanda', 'CI-PMO', 1, 'c1dfbf86-02d9-40d1-9bb2-823d12b139d5'),
('bc8eef65-20af-4948-865c-689ada3d414a', 'Luanda', '', 'Luanda', 'AO', 'INAPEM', 'Aspirante em PMO', 'Aspiring', '1986-06-30', '', 'Other', '2025-11-26 11:41:05.800135', '', '', '', '+244943940674', '0-1 years', '', b'1', '', 'CI-PMO', 1, '0cceba75-e2cd-4f75-8a72-ff96bd3cbc2f'),
('c64b1a8c-cfe4-4c05-9f05-4c58007f1e2a', 'Rua 28 de Agosto ', '', 'Luanda ', 'AO', 'Op ILUNGI ', 'Front-end Development ', '', '2006-04-12', '', 'Technology', '2026-01-24 13:03:25.034566', '', '', '', '+244938229459', '', '', b'1', 'Luanda ', 'Multiple', 1, '6b488e7c-941c-4d00-bbfc-0899064e837e'),
('c7046b5d-5908-4dff-bf26-19fe0c0bc47a', 'CALLE SANZ RASO', '', 'Madrid', 'ES', 'PLENUM INGENIEROS', 'GESTOR DE PROYECTOS', 'Project Manager', '1998-08-27', 'GRADO EN INGENIERIA INDUSTRIAL', 'Technology', '2026-01-12 09:40:54.548493', '', '', '', '+34672549995', '4-6 years', '28038', b'1', 'Madrid', 'AI-PMO', 3, '3de63177-a788-4f84-8509-d8f11e68618d'),
('e45a30ee-d7d5-4650-abd6-aa88d557384b', '', '', 'Luanda', 'AO', 'INAPEM', 'Executive Administrator', 'Aspiring', '1988-10-11', '', 'Government', '2025-12-01 08:58:10.318360', 'https://www.linkedin.com/in/ricardo-da-silva-946216217/', '', '', '+244922702528', '7-10 years', '', b'1', 'Luanda', 'CI-PMO', 6, 'a2433ade-7a34-48ad-a98f-76b47c957d65'),
('ff9829f8-5614-4cf4-a506-42cbdf7b9e4b', 'Ingombotas-Luanda', 'CI-PMO e QP-PMO', 'Luanda', 'AO', 'Norafrica Engeneer SA.', 'Construction project manager', 'Project Manager', '1993-12-05', 'civil engineering', 'Construction', '2025-11-03 09:31:16.800309', 'https://www.linkedin.com/in/adilson-mateus-oea-343b0b125?utm_source=share&utm_campaign=share_via&utm_content=profile&utm_medium=android_app', 'Com esta certificação e qualificação abrirá novas oportunidades na minha carreira, impulsionando o meu crescimento profissional e me permitindo liderar projetos com sucesso.', 'https://www.linkedin.com/in/adilson-mateus-oea-343b0b125?utm_source=share&utm_campaign=share_via&utm_content=profile&utm_medium=android_app', '+244925359670', '4-6 years', '004', b'1', 'Luanda', 'CI-PMO', 6, '8ee9db07-34fb-4328-be40-246c2d949caa'),
('ffc8f2f5-e024-42f7-8b38-0fc0c9d58985', 'Centralidade do Kilamba, Quarteirão H, Ed  14', 'Governança', 'KILAMBA', 'AO', 'INAPEM', 'Chefe de Secção do Departamento de Apoio Empresarial de Luanda de  ', 'PMO Analyst', '1978-05-02', 'Licenciatura em Economia', 'Government', '2025-11-17 09:14:09.627649', '', 'Experiência acrescida', 'gisela.moreira@inapem.gov.ao', '+244 937452428', '2-3 years', '', b'1', 'LUANDA', 'EP-PMO', 11, 'd4a84d2a-e253-4f40-a62c-4a14b9a64ed2');

--
-- Índices para tabelas despejadas
--

--
-- Índices de tabela `attempts`
--
ALTER TABLE `attempts`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_attempt_user` (`user_id`),
  ADD KEY `idx_attempt_certification` (`certification_id`),
  ADD KEY `idx_attempt_assignment` (`assignment_id`),
  ADD KEY `idx_attempt_status` (`status`),
  ADD KEY `idx_attempt_type` (`attempt_type`),
  ADD KEY `idx_attempt_start_time` (`start_time`),
  ADD KEY `idx_attempt_end_time` (`end_time`),
  ADD KEY `FKiei5q8a161djgyw86hqwqs5bx` (`exam_session_id`);

--
-- Índices de tabela `attempt_questions`
--
ALTER TABLE `attempt_questions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_attempt_question_attempt` (`attempt_id`),
  ADD KEY `idx_attempt_question_question` (`question_id`),
  ADD KEY `idx_attempt_question_order` (`display_order`),
  ADD KEY `idx_attempt_question_answered` (`answered`),
  ADD KEY `idx_attempt_question_flagged` (`flagged`);

--
-- Índices de tabela `attempt_question_answers`
--
ALTER TABLE `attempt_question_answers`
  ADD PRIMARY KEY (`attempt_question_id`,`option_id`),
  ADD KEY `FKq08fj2xpjqku9bbf233xdei2v` (`option_id`);

--
-- Índices de tabela `attempt_telemetry_events`
--
ALTER TABLE `attempt_telemetry_events`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_attempt_telemetry_attempt` (`attempt_id`),
  ADD KEY `idx_attempt_telemetry_type` (`event_type`),
  ADD KEY `idx_attempt_telemetry_created` (`created_at`);

--
-- Índices de tabela `attempt_telemetry_snapshots`
--
ALTER TABLE `attempt_telemetry_snapshots`
  ADD PRIMARY KEY (`attempt_id`);

--
-- Índices de tabela `authors`
--
ALTER TABLE `authors`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_author_name` (`name`);

--
-- Índices de tabela `certificates`
--
ALTER TABLE `certificates`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `idx_certificate_serial` (`serial_number`),
  ADD UNIQUE KEY `idx_certificate_verification_code` (`verification_code`),
  ADD KEY `idx_certificate_user` (`user_id`),
  ADD KEY `idx_certificate_certification` (`certification_id`),
  ADD KEY `idx_certificate_attempt` (`attempt_id`),
  ADD KEY `idx_certificate_issue_date` (`issue_date`),
  ADD KEY `idx_certificate_expire_date` (`expire_date`),
  ADD KEY `idx_certificate_status` (`status`),
  ADD KEY `FK1qd9d9utbnnhhqff0e01nmgwl` (`template_id`);

--
-- Índices de tabela `certificate_templates`
--
ALTER TABLE `certificate_templates`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_template_certification` (`certification_id`),
  ADD KEY `idx_template_active` (`active`);

--
-- Índices de tabela `certifications`
--
ALTER TABLE `certifications`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `idx_cert_code` (`code`),
  ADD KEY `idx_cert_title` (`title`),
  ADD KEY `idx_cert_level` (`level`),
  ADD KEY `idx_cert_active` (`active`),
  ADD KEY `idx_cert_featured` (`featured`);

--
-- Índices de tabela `certification_domains`
--
ALTER TABLE `certification_domains`
  ADD KEY `FK9gxlsimry6ivanf152i53x280` (`certification_id`);

--
-- Índices de tabela `elearning_courses`
--
ALTER TABLE `elearning_courses`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_el_course_certification` (`certification_id`),
  ADD KEY `idx_el_course_status` (`status`);

--
-- Índices de tabela `elearning_course_progress`
--
ALTER TABLE `elearning_course_progress`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `idx_el_course_progress_unique` (`user_id`,`course_id`),
  ADD KEY `idx_el_course_progress_user` (`user_id`),
  ADD KEY `idx_el_course_progress_course` (`course_id`);

--
-- Índices de tabela `elearning_lessons`
--
ALTER TABLE `elearning_lessons`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_el_lesson_module` (`module_id`),
  ADD KEY `idx_el_lesson_type` (`lesson_type`);

--
-- Índices de tabela `elearning_lesson_note`
--
ALTER TABLE `elearning_lesson_note`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_el_lesson_note_user` (`user_id`),
  ADD KEY `idx_el_lesson_note_lesson` (`lesson_id`);

--
-- Índices de tabela `elearning_lesson_progress`
--
ALTER TABLE `elearning_lesson_progress`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `idx_el_lesson_progress_unique` (`user_id`,`lesson_id`),
  ADD KEY `idx_el_lesson_progress_user` (`user_id`),
  ADD KEY `idx_el_lesson_progress_lesson` (`lesson_id`),
  ADD KEY `FKj5g17l5pxs49h9y72eje977gc` (`course_progress_id`);

--
-- Índices de tabela `elearning_modules`
--
ALTER TABLE `elearning_modules`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_el_module_course` (`course_id`);

--
-- Índices de tabela `email_verification_tokens`
--
ALTER TABLE `email_verification_tokens`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `idx_email_verification_token` (`token`),
  ADD KEY `idx_email_verification_user` (`user_id`),
  ADD KEY `idx_email_verification_expires` (`expires_at`),
  ADD KEY `idx_email_verification_used` (`used`),
  ADD KEY `idx_email_verification_cleanup` (`expires_at`,`used`);

--
-- Índices de tabela `exam_assignments`
--
ALTER TABLE `exam_assignments`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK3cit9iwdg8v2csirxnhk54fqq` (`application_code`),
  ADD KEY `idx_assignment_user` (`user_id`),
  ADD KEY `idx_assignment_session` (`session_id`),
  ADD KEY `idx_assignment_certification` (`certification_id`),
  ADD KEY `idx_assignment_status` (`status`),
  ADD KEY `idx_assignment_application_type` (`application_type`),
  ADD KEY `idx_assignment_payment_status` (`payment_status`),
  ADD KEY `idx_assignment_expire_date` (`expire_date`);

--
-- Índices de tabela `exam_sessions`
--
ALTER TABLE `exam_sessions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_session_certification` (`certification_id`),
  ADD KEY `idx_session_template` (`template_id`),
  ADD KEY `idx_session_status` (`status`),
  ADD KEY `idx_session_scheduled_date` (`scheduled_date`),
  ADD KEY `idx_session_on_demand` (`on_demand`);

--
-- Índices de tabela `exam_templates`
--
ALTER TABLE `exam_templates`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_template_certification` (`certification_id`),
  ADD KEY `idx_template_active` (`active`),
  ADD KEY `idx_template_version` (`version_number`);

--
-- Índices de tabela `filter_presets`
--
ALTER TABLE `filter_presets`
  ADD PRIMARY KEY (`id`);

--
-- Índices de tabela `insights`
--
ALTER TABLE `insights`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `idx_insight_slug` (`slug`),
  ADD KEY `idx_insight_type` (`type`),
  ADD KEY `idx_insight_category` (`category`),
  ADD KEY `idx_insight_status` (`status`),
  ADD KEY `idx_insight_published_at` (`published_at`),
  ADD KEY `idx_insight_is_featured` (`is_featured`),
  ADD KEY `idx_insight_author` (`author_id`);

--
-- Índices de tabela `insight_tags`
--
ALTER TABLE `insight_tags`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_insight_tag_tag` (`tag`),
  ADD KEY `idx_insight_tag_insight` (`insight_id`);

--
-- Índices de tabela `newsletter_subscriptions`
--
ALTER TABLE `newsletter_subscriptions`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `idx_newsletter_email` (`email`);

--
-- Índices de tabela `notifications`
--
ALTER TABLE `notifications`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_notification_user` (`user_id`),
  ADD KEY `idx_notification_type` (`notification_type`),
  ADD KEY `idx_notification_read` (`is_read`),
  ADD KEY `idx_notification_created_at` (`created_at`);

--
-- Índices de tabela `partner_applications`
--
ALTER TABLE `partner_applications`
  ADD PRIMARY KEY (`id`);

--
-- Índices de tabela `partner_application_benefits`
--
ALTER TABLE `partner_application_benefits`
  ADD PRIMARY KEY (`application_id`,`benefit`);

--
-- Índices de tabela `password_reset_tokens`
--
ALTER TABLE `password_reset_tokens`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `idx_password_reset_token` (`token`),
  ADD KEY `idx_password_reset_user` (`user_id`),
  ADD KEY `idx_password_reset_expires` (`expires_at`),
  ADD KEY `idx_password_reset_used` (`used`),
  ADD KEY `idx_password_reset_cleanup` (`expires_at`,`used`);

--
-- Índices de tabela `payments`
--
ALTER TABLE `payments`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_payment_user` (`user_id`),
  ADD KEY `idx_payment_status` (`status`),
  ADD KEY `idx_payment_type` (`payment_type`),
  ADD KEY `idx_payment_reference_type` (`reference_type`),
  ADD KEY `idx_payment_reference_id` (`reference_id`),
  ADD KEY `idx_payment_external_id` (`external_id`),
  ADD KEY `idx_payment_created_at` (`created_at`);

--
-- Índices de tabela `questions`
--
ALTER TABLE `questions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_question_certification` (`certification_id`),
  ADD KEY `idx_question_domain` (`domain`),
  ADD KEY `idx_question_difficulty` (`difficulty`),
  ADD KEY `idx_question_active` (`active`),
  ADD KEY `idx_question_type` (`question_type`);

--
-- Índices de tabela `question_options`
--
ALTER TABLE `question_options`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKsb9v00wdrgc9qojtjkv7e1gkp` (`question_id`);

--
-- Índices de tabela `question_tags`
--
ALTER TABLE `question_tags`
  ADD KEY `FKee6kn1hbh2ka2qj64bv30esbw` (`question_id`);

--
-- Índices de tabela `refresh_tokens`
--
ALTER TABLE `refresh_tokens`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_refresh_token_user` (`user_id`),
  ADD KEY `idx_refresh_token_expires` (`expires_at`),
  ADD KEY `idx_refresh_token_revoked` (`revoked`),
  ADD KEY `idx_refresh_token_cleanup` (`expires_at`,`revoked`);

--
-- Índices de tabela `reports`
--
ALTER TABLE `reports`
  ADD PRIMARY KEY (`id`);

--
-- Índices de tabela `template_difficulty_distribution`
--
ALTER TABLE `template_difficulty_distribution`
  ADD PRIMARY KEY (`template_id`,`difficulty`);

--
-- Índices de tabela `template_domain_distribution`
--
ALTER TABLE `template_domain_distribution`
  ADD PRIMARY KEY (`template_id`,`domain_name`);

--
-- Índices de tabela `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `idx_user_email` (`email`),
  ADD KEY `idx_user_role` (`role`),
  ADD KEY `idx_user_email_verified` (`email_verified`),
  ADD KEY `idx_user_locked` (`locked`),
  ADD KEY `idx_user_created_at` (`created_at`);

--
-- Índices de tabela `user_activity_logs`
--
ALTER TABLE `user_activity_logs`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_activity_user` (`user_id`),
  ADD KEY `idx_activity_type` (`activity_type`),
  ADD KEY `idx_activity_timestamp` (`timestamp`);

--
-- Índices de tabela `user_profiles`
--
ALTER TABLE `user_profiles`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKe5h89rk3ijvdmaiig4srogdc6` (`user_id`);

--
-- Restrições para tabelas despejadas
--

--
-- Restrições para tabelas `attempts`
--
ALTER TABLE `attempts`
  ADD CONSTRAINT `FK1ij60dgckjahf2mmjgihk6ddl` FOREIGN KEY (`assignment_id`) REFERENCES `exam_assignments` (`id`),
  ADD CONSTRAINT `FK9ajal069gdogf73v6rl1ic0bc` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `FKiei5q8a161djgyw86hqwqs5bx` FOREIGN KEY (`exam_session_id`) REFERENCES `exam_sessions` (`id`),
  ADD CONSTRAINT `FKte73tag12pmoiot2ja1lnrcto` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`id`);

--
-- Restrições para tabelas `attempt_questions`
--
ALTER TABLE `attempt_questions`
  ADD CONSTRAINT `FK1rfdj8x8i6k85bqldau9g43u8` FOREIGN KEY (`question_id`) REFERENCES `questions` (`id`),
  ADD CONSTRAINT `FKhr8g0ylg85bgcykh456kvbxst` FOREIGN KEY (`attempt_id`) REFERENCES `attempts` (`id`);

--
-- Restrições para tabelas `attempt_question_answers`
--
ALTER TABLE `attempt_question_answers`
  ADD CONSTRAINT `FK6qy4bb1ypwai2k7qojohqb7p4` FOREIGN KEY (`attempt_question_id`) REFERENCES `attempt_questions` (`id`),
  ADD CONSTRAINT `FKq08fj2xpjqku9bbf233xdei2v` FOREIGN KEY (`option_id`) REFERENCES `question_options` (`id`);

--
-- Restrições para tabelas `attempt_telemetry_events`
--
ALTER TABLE `attempt_telemetry_events`
  ADD CONSTRAINT `FK4d0usolpfpljcih0vofoebho4` FOREIGN KEY (`attempt_id`) REFERENCES `attempts` (`id`);

--
-- Restrições para tabelas `certificates`
--
ALTER TABLE `certificates`
  ADD CONSTRAINT `FK1qd9d9utbnnhhqff0e01nmgwl` FOREIGN KEY (`template_id`) REFERENCES `certificate_templates` (`id`),
  ADD CONSTRAINT `FKd3f6enpb3p3xovee9klklf05r` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `FKnp3cglpbou57842ec34jctkws` FOREIGN KEY (`attempt_id`) REFERENCES `attempts` (`id`),
  ADD CONSTRAINT `FKo53i8vxfto3cxbcmhd3cvftr` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`id`);

--
-- Restrições para tabelas `certificate_templates`
--
ALTER TABLE `certificate_templates`
  ADD CONSTRAINT `FKgpv85wa5rw7qfspp9ad4l2bnc` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`id`);

--
-- Restrições para tabelas `certification_domains`
--
ALTER TABLE `certification_domains`
  ADD CONSTRAINT `FK9gxlsimry6ivanf152i53x280` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`id`);

--
-- Restrições para tabelas `elearning_courses`
--
ALTER TABLE `elearning_courses`
  ADD CONSTRAINT `FK59qg6n4luukiuo10benavm6o2` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`id`);

--
-- Restrições para tabelas `elearning_course_progress`
--
ALTER TABLE `elearning_course_progress`
  ADD CONSTRAINT `FK9sa49rq82v62farwlvr43xcm9` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `FKst8qi8htvppi2wnofmjtibf4d` FOREIGN KEY (`course_id`) REFERENCES `elearning_courses` (`id`);

--
-- Restrições para tabelas `elearning_lessons`
--
ALTER TABLE `elearning_lessons`
  ADD CONSTRAINT `FKrco480bdtjc68bfd73xbstwbq` FOREIGN KEY (`module_id`) REFERENCES `elearning_modules` (`id`);

--
-- Restrições para tabelas `elearning_lesson_note`
--
ALTER TABLE `elearning_lesson_note`
  ADD CONSTRAINT `FKeq11i1w6cvtvqgia9phic4dxr` FOREIGN KEY (`lesson_id`) REFERENCES `elearning_lessons` (`id`),
  ADD CONSTRAINT `FKr9vklnlu765mugr9v4cnugtta` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Restrições para tabelas `elearning_lesson_progress`
--
ALTER TABLE `elearning_lesson_progress`
  ADD CONSTRAINT `FKao8gdll1s33inpuhnquaghj3b` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `FKitcv8fyg65uioqn52jq3ebc5v` FOREIGN KEY (`lesson_id`) REFERENCES `elearning_lessons` (`id`),
  ADD CONSTRAINT `FKj5g17l5pxs49h9y72eje977gc` FOREIGN KEY (`course_progress_id`) REFERENCES `elearning_course_progress` (`id`);

--
-- Restrições para tabelas `elearning_modules`
--
ALTER TABLE `elearning_modules`
  ADD CONSTRAINT `FK3iyu6vha5soyjhk5pqq1kme2c` FOREIGN KEY (`course_id`) REFERENCES `elearning_courses` (`id`);

--
-- Restrições para tabelas `email_verification_tokens`
--
ALTER TABLE `email_verification_tokens`
  ADD CONSTRAINT `FKi1c4mmamlb8keqt74k4lrtwhc` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Restrições para tabelas `exam_assignments`
--
ALTER TABLE `exam_assignments`
  ADD CONSTRAINT `FK4q8mwf0hmj4ceefyi7jcxjiec` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `FKji543v04f7c7r2bq4u2vhssxg` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`id`),
  ADD CONSTRAINT `FKs7f1ahodeonfwady29sifng2d` FOREIGN KEY (`session_id`) REFERENCES `exam_sessions` (`id`);

--
-- Restrições para tabelas `exam_sessions`
--
ALTER TABLE `exam_sessions`
  ADD CONSTRAINT `FK75ndmlh4fy0kr53iec72aesfs` FOREIGN KEY (`template_id`) REFERENCES `exam_templates` (`id`),
  ADD CONSTRAINT `FKn0d75pxto3txvlwrw1s6w5q0u` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`id`);

--
-- Restrições para tabelas `exam_templates`
--
ALTER TABLE `exam_templates`
  ADD CONSTRAINT `FKqrrkjmpf42h7knp5nrp5kvgu3` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`id`);

--
-- Restrições para tabelas `insights`
--
ALTER TABLE `insights`
  ADD CONSTRAINT `FK7tf43ep6ufb1ehjyppt4xfols` FOREIGN KEY (`author_id`) REFERENCES `authors` (`id`);

--
-- Restrições para tabelas `insight_tags`
--
ALTER TABLE `insight_tags`
  ADD CONSTRAINT `FKi3gq3iswf3jbo7in5r6biedhy` FOREIGN KEY (`insight_id`) REFERENCES `insights` (`id`);

--
-- Restrições para tabelas `notifications`
--
ALTER TABLE `notifications`
  ADD CONSTRAINT `FK9y21adhxn0ayjhfocscqox7bh` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Restrições para tabelas `partner_application_benefits`
--
ALTER TABLE `partner_application_benefits`
  ADD CONSTRAINT `FKigi68j8kifpafjc6p44bghros` FOREIGN KEY (`application_id`) REFERENCES `partner_applications` (`id`);

--
-- Restrições para tabelas `password_reset_tokens`
--
ALTER TABLE `password_reset_tokens`
  ADD CONSTRAINT `FKk3ndxg5xp6v7wd4gjyusp15gq` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Restrições para tabelas `payments`
--
ALTER TABLE `payments`
  ADD CONSTRAINT `FKj94hgy9v5fw1munb90tar2eje` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Restrições para tabelas `questions`
--
ALTER TABLE `questions`
  ADD CONSTRAINT `FK4cghd3b9fcj6qb6jgn9jetffi` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`id`);

--
-- Restrições para tabelas `question_options`
--
ALTER TABLE `question_options`
  ADD CONSTRAINT `FKsb9v00wdrgc9qojtjkv7e1gkp` FOREIGN KEY (`question_id`) REFERENCES `questions` (`id`);

--
-- Restrições para tabelas `question_tags`
--
ALTER TABLE `question_tags`
  ADD CONSTRAINT `FKee6kn1hbh2ka2qj64bv30esbw` FOREIGN KEY (`question_id`) REFERENCES `questions` (`id`);

--
-- Restrições para tabelas `refresh_tokens`
--
ALTER TABLE `refresh_tokens`
  ADD CONSTRAINT `FK1lih5y2npsf8u5o3vhdb9y0os` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Restrições para tabelas `template_difficulty_distribution`
--
ALTER TABLE `template_difficulty_distribution`
  ADD CONSTRAINT `FK39m31wvxfc07u0k6jyyxvcbxg` FOREIGN KEY (`template_id`) REFERENCES `exam_templates` (`id`);

--
-- Restrições para tabelas `template_domain_distribution`
--
ALTER TABLE `template_domain_distribution`
  ADD CONSTRAINT `FKemcabltonuboiwbtth4r7ofq9` FOREIGN KEY (`template_id`) REFERENCES `exam_templates` (`id`);

--
-- Restrições para tabelas `user_activity_logs`
--
ALTER TABLE `user_activity_logs`
  ADD CONSTRAINT `FKci4pq8q71xm6breqdpko42wrd` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Restrições para tabelas `user_profiles`
--
ALTER TABLE `user_profiles`
  ADD CONSTRAINT `FKjcad5nfve11khsnpwj1mv8frj` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
