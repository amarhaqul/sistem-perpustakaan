-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 22 Jun 2026 pada 17.38
-- Versi server: 11.4.5-MariaDB
-- Versi PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `amar_uas`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_anggota`
--

CREATE TABLE `data_anggota` (
  `nis` int(12) NOT NULL,
  `nama` varchar(30) NOT NULL,
  `jenis kelamin` varchar(15) NOT NULL,
  `telpon` varchar(20) NOT NULL,
  `kelas` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `data_anggota`
--

INSERT INTO `data_anggota` (`nis`, `nama`, `jenis kelamin`, `telpon`, `kelas`) VALUES
(112, 'fikry', 'Laki-Laki', '12345345', 'PTI D'),
(182, 'peyok', 'Laki-Laki', '01983927474', 'SI B'),
(213, 'hilmy', 'Laki-Laki', '000000987665', 'TI A'),
(12344, 'yaqin haqul', 'laki-laki', '09182747689', 'X IPA 6'),
(14107, 'amar haqul', 'laki-laki', '023040592944', 'X IPA 6'),
(23402, 'hanap yon', 'Laki-Laki', '23451789543', 'PTI C');

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_buku`
--

CREATE TABLE `data_buku` (
  `Kode_Buku` int(12) NOT NULL,
  `Judul Buku` varchar(30) NOT NULL,
  `Pengarang` varchar(30) NOT NULL,
  `Penerbit` varchar(30) NOT NULL,
  `Tahun_Terbit` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `data_buku`
--

INSERT INTO `data_buku` (`Kode_Buku`, `Judul Buku`, `Pengarang`, `Penerbit`, `Tahun_Terbit`) VALUES
(1004024, 'Cantilk Itu Luka', 'Eka kurniawan', 'JENDELA', '2025-05-09'),
(4001093, 'negeri 5 menara', 'ahmad fuadi', 'GRAMEDIA', '2009-06-09'),
(4002973, 'Harry Potter dan Batu Bertuah', 'jk rowling', 'GRAMEDIA', '1997-06-27');

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_peminjaman`
--

CREATE TABLE `data_peminjaman` (
  `Nim` int(12) NOT NULL,
  `nama` varchar(30) NOT NULL,
  `Kode_Buku` int(12) NOT NULL,
  `Nama_Buku` varchar(30) NOT NULL,
  `Tanggal_Pinjam` date NOT NULL,
  `Tanggal_Kembali` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `data_peminjaman`
--

INSERT INTO `data_peminjaman` (`Nim`, `nama`, `Kode_Buku`, `Nama_Buku`, `Tanggal_Pinjam`, `Tanggal_Kembali`) VALUES
(12344, 'yaqin haqul', 1004024, 'Cantilk Itu Luka', '2025-06-03', '2025-06-20'),
(23402, 'hanap yon', 1003182, 'filosofi teras', '2025-06-02', '2025-06-12');

-- --------------------------------------------------------

--
-- Struktur dari tabel `tblogin`
--

CREATE TABLE `tblogin` (
  `username` varchar(30) NOT NULL,
  `password` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `tblogin`
--

INSERT INTO `tblogin` (`username`, `password`) VALUES
('amar', '123'),
('haqul', '123');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `data_anggota`
--
ALTER TABLE `data_anggota`
  ADD PRIMARY KEY (`nis`);

--
-- Indeks untuk tabel `data_buku`
--
ALTER TABLE `data_buku`
  ADD PRIMARY KEY (`Kode_Buku`);

--
-- Indeks untuk tabel `data_peminjaman`
--
ALTER TABLE `data_peminjaman`
  ADD PRIMARY KEY (`Nim`);

--
-- Indeks untuk tabel `tblogin`
--
ALTER TABLE `tblogin`
  ADD PRIMARY KEY (`username`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
