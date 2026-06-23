-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 16, 2026 at 01:40 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `gym_management`
--

-- --------------------------------------------------------

--
-- Table structure for table `attendance`
--

CREATE TABLE `attendance` (
  `AttendanceID` int(11) NOT NULL,
  `MemberID` int(11) NOT NULL,
  `Date` date NOT NULL,
  `Status` varchar(10) NOT NULL DEFAULT 'Present'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `attendance`
--

INSERT INTO `attendance` (`AttendanceID`, `MemberID`, `Date`, `Status`) VALUES
(1, 5, '2025-01-06', 'Present'),
(2, 5, '2025-01-07', 'Absent'),
(3, 5, '2025-01-08', 'Present'),
(4, 6, '2025-01-09', 'Present'),
(5, 6, '2025-01-10', 'Absent'),
(6, 2, '2025-01-06', 'Present'),
(7, 2, '2025-01-07', 'Absent'),
(8, 2, '2025-01-08', 'Present'),
(9, 7, '2025-01-06', 'Present'),
(10, 3, '2025-01-07', 'Present'),
(11, 3, '2025-01-08', 'Absent'),
(12, 7, '2025-01-06', 'Absent'),
(13, 7, '2025-01-07', 'Present'),
(14, 6, '2025-01-08', 'Present');

-- --------------------------------------------------------

--
-- Table structure for table `members`
--

CREATE TABLE `members` (
  `MemberID` int(11) NOT NULL,
  `Name` varchar(100) DEFAULT NULL,
  `Age` int(11) DEFAULT NULL,
  `Contact` varchar(15) DEFAULT NULL,
  `MembershipType` varchar(50) DEFAULT NULL,
  `FeeStatus` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `members`
--

INSERT INTO `members` (`MemberID`, `Name`, `Age`, `Contact`, `MembershipType`, `FeeStatus`) VALUES
(5, 'ali', 25, '03001234567', 'Monthly', 'Paid'),
(6, 'mehreen', 21, '0336784993', 'Monthly', 'Paid'),
(7, 'faryal', 23, '0345778992', 'Yearly', 'Paid'),
(8, 'sara', 28, '0383638937', 'Quarterly', 'Paid');

-- --------------------------------------------------------

--
-- Table structure for table `payments`
--

CREATE TABLE `payments` (
  `PaymentID` int(11) NOT NULL,
  `MemberID` int(11) DEFAULT NULL,
  `Amount` double DEFAULT NULL,
  `Date` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `payments`
--

INSERT INTO `payments` (`PaymentID`, `MemberID`, `Amount`, `Date`) VALUES
(1, 4, 10000, '2026-05-12'),
(2, 3, 20000, '2026-04-06'),
(3, 3, 5000, '2026-05-20'),
(4, 5, 20000, '2026-03-01'),
(5, 7, 15000, '2026-03-01'),
(6, 7, 90000, '2026-03-01'),
(7, 8, 50000, '2026-03-01'),
(8, 5, 30000, '2026-11-23'),
(9, 5, 10000, '2025-06-16');

-- --------------------------------------------------------

--
-- Table structure for table `trainers`
--

CREATE TABLE `trainers` (
  `TrainerID` int(11) NOT NULL,
  `Name` varchar(100) DEFAULT NULL,
  `Schedule` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `trainers`
--

INSERT INTO `trainers` (`TrainerID`, `Name`, `Schedule`) VALUES
(1, 'mehreen', 'mon -wed 4 -6'),
(2, 'sara', 'mon-fri 6-9'),
(3, 'ahmed', 'wed-sun 7-10');

-- --------------------------------------------------------

--
-- Table structure for table `workoutplans`
--

CREATE TABLE `workoutplans` (
  `PlanID` int(11) NOT NULL,
  `TrainerID` int(11) DEFAULT NULL,
  `MemberID` int(11) DEFAULT NULL,
  `Exercises` text DEFAULT NULL,
  `Duration` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `workoutplans`
--

INSERT INTO `workoutplans` (`PlanID`, `TrainerID`, `MemberID`, `Exercises`, `Duration`) VALUES
(4, 1, 5, 'deadlift', '5-10min'),
(5, 3, 7, 'squats', '15-20min'),
(6, 2, 6, 'legs', '20-30min');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `attendance`
--
ALTER TABLE `attendance`
  ADD PRIMARY KEY (`AttendanceID`);

--
-- Indexes for table `members`
--
ALTER TABLE `members`
  ADD PRIMARY KEY (`MemberID`);

--
-- Indexes for table `payments`
--
ALTER TABLE `payments`
  ADD PRIMARY KEY (`PaymentID`);

--
-- Indexes for table `trainers`
--
ALTER TABLE `trainers`
  ADD PRIMARY KEY (`TrainerID`);

--
-- Indexes for table `workoutplans`
--
ALTER TABLE `workoutplans`
  ADD PRIMARY KEY (`PlanID`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `attendance`
--
ALTER TABLE `attendance`
  MODIFY `AttendanceID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT for table `members`
--
ALTER TABLE `members`
  MODIFY `MemberID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `payments`
--
ALTER TABLE `payments`
  MODIFY `PaymentID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `trainers`
--
ALTER TABLE `trainers`
  MODIFY `TrainerID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `workoutplans`
--
ALTER TABLE `workoutplans`
  MODIFY `PlanID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
