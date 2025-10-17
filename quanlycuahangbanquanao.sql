-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Máy chủ: 127.0.0.1
-- Thời gian đã tạo: Th10 21, 2024 lúc 05:23 PM
-- Phiên bản máy phục vụ: 10.4.32-MariaDB
-- Phiên bản PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Cơ sở dữ liệu: `quanlycuahangbanquanao`
--

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `ctphieunhap`
--

CREATE TABLE `ctphieunhap` (
  `maphieunhap` int(11) NOT NULL,
  `masp` int(11) NOT NULL DEFAULT 0,
  `soluong` int(11) NOT NULL DEFAULT 0,
  `dongia` int(11) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `ctphieunhap`
--

INSERT INTO `ctphieunhap` (`maphieunhap`, `masp`, `soluong`, `dongia`) VALUES
(1, 1, 20, 2500000),
(1, 5, 25, 1700000),
(1, 12, 40, 1800000),
(2, 2, 40, 2600000),
(2, 3, 15, 1200000),
(2, 4, 32, 3400000),
(3, 6, 23, 1700000),
(3, 7, 15, 2100000),
(3, 8, 30, 2100000),
(3, 10, 20, 1600000),
(3, 11, 20, 1800000),
(4, 9, 12, 3500000),
(4, 13, 20, 4700000),
(4, 14, 35, 2300000),
(4, 15, 30, 3600000),
(4, 16, 15, 3600000);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `ctphieuxuat`
--

CREATE TABLE `ctphieuxuat` (
  `maphieuxuat` int(11) NOT NULL,
  `masp` int(11) NOT NULL DEFAULT 0,
  `soluong` int(11) NOT NULL DEFAULT 0,
  `dongia` int(11) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `ctphieuxuat`
--

INSERT INTO `ctphieuxuat` (`maphieuxuat`, `masp`, `soluong`, `dongia`) VALUES
(1, 5, 2, 2100000),
(1, 12, 1, 1900000),
(2, 5, 1, 2100000),
(3, 6, 2, 2000000),
(3, 12, 1, 1900000),
(4, 5, 2, 2100000);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `gopynoibo`
--

CREATE TABLE `gopynoibo` (
  `magopy` int(11) NOT NULL,
  `tieude` varchar(255) NOT NULL,
  `noidung` text NOT NULL,
  `nguoigui` int(11) NOT NULL,
  `ngaygui` date NOT NULL DEFAULT current_timestamp(),
  `trangthai` int(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `khachhang`
--

CREATE TABLE `khachhang` (
  `makh` int(11) NOT NULL,
  `tenkhachhang` varchar(255) NOT NULL,
  `diachi` varchar(255) NOT NULL,
  `sdt` varchar(255) NOT NULL,
  `trangthai` int(11) NOT NULL DEFAULT 1,
  `ngaythamgia` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `khachhang`
--

INSERT INTO `khachhang` (`makh`, `tenkhachhang`, `diachi`, `sdt`, `trangthai`, `ngaythamgia`) VALUES
(1, 'Nguyễn Văn A', 'Gia Đức, Ân Đức, Hoài Ân, Bình Định', '0387913a98', 1, '2024-03-19 09:52:29'),
(2, 'Trần Nhất Nhất', '205 Trần Hưng Đạo, Phường 10, Quận 5, Thành phố Hồ Chí Minh', '0123456789', 1, '2024-03-19 09:52:29'),
(3, 'Hoàng Gia Bo', 'Khoa Trường, Hoài Ân, Bình Định', '0987654321', 1, '2024-03-19 09:52:29'),
(4, 'Hồ Minh Hưng', 'Khoa Trường, Hoài Ân, Bình Định', '0867987456', 1, '2024-03-19 09:52:29'),
(5, 'Nguyễn Thị Minh Anh', '123 Phố Huế, Quận Hai Bà Trưng, Hà Nội', '0935123456', 1, '2024-03-23 17:59:57'),
(6, 'Trần Đức Minh', '789 Đường Lê Hồng Phong, Thành phố Đà Nẵng', '0983456789', 1, '2024-03-23 18:08:12'),
(7, 'Lê Hải Yến', '456 Tôn Thất Thuyết, Quận 4, Thành phố Hồ Chí Minh', '0977234567', 1, '2024-03-23 18:08:47'),
(8, 'Phạm Thanh Hằng', '102 Lê Duẩn, Thành phố Hải Phòng', '0965876543', 1, '2024-03-23 18:12:59'),
(9, 'Hoàng Đức Anh', '321 Lý Thường Kiệt, Thành phố Cần Thơ', '0946789012', 1, '2024-03-23 18:13:47'),
(10, 'Ngô Thanh Tùng', '987 Trần Hưng Đạo, Quận 1, Thành phố Hồ Chí Minh', '0912345678', 1, '2024-03-23 18:14:12'),
(11, 'Võ Thị Kim Ngân', '555 Nguyễn Văn Linh, Quận Nam Từ Liêm, Hà Nội', '0916789123', 1, '2024-03-23 18:15:11'),
(12, 'Đỗ Văn Tú', '777 Hùng Vương, Thành phố Huế', '0982345678', 1, '2024-03-23 18:15:56'),
(13, 'Lý Thanh Trúc', '888 Nguyễn Thái Học, Quận Ba Đình, Hà Nội', '0982123456', 1, '2024-03-23 18:16:22'),
(14, 'Bùi Văn Hoàng', '222 Đường 2/4, Thành phố Nha Trang', '0933789012', 1, '2024-03-23 18:16:53'),
(15, 'Lê Văn Thành', '23 Đường 3 Tháng 2, Quận 10, TP. Hồ Chí Minh', '0933456789', 1, '2024-03-23 18:17:46'),
(16, 'Nguyễn Thị Lan Anh', '456 Lê Lợi, Quận 1, TP. Hà Nội', '0965123456', 1, '2024-03-23 18:18:10'),
(17, 'Phạm Thị Mai', '234 Lê Hồng Phong, Quận 5, TP. Hồ Chí Minh', '0946789012', 1, '2024-03-23 18:18:34'),
(18, 'Hoàng Văn Nam', ' 567 Phố Huế, Quận Hai Bà Trưng, Hà Nội', '0912345678', 1, '2024-03-23 18:19:16'),
(19, 'Bạch Tiêu', 'TP Hồ Chí Minh', '0999999999', 1, '2024-11-02 13:44:06');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `khuvuckho`
--

CREATE TABLE `khuvuckho` (
  `makhuvuc` int(11) NOT NULL,
  `tenkhuvuc` varchar(255) NOT NULL,
  `ghichu` varchar(255) NOT NULL,
  `trangthai` int(11) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `khuvuckho`
--

INSERT INTO `khuvuckho` (`makhuvuc`, `tenkhuvuc`, `ghichu`, `trangthai`) VALUES
(1, 'Khu vực A', 'Quận 3\r\n', 1),
(2, 'Khu vực B', 'Quận 4\r\n', 1),
(3, 'Khu vực C', 'Quận 2\r\n', 1),
(4, 'Khu vực D', 'Quận 1', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `loai`
--

CREATE TABLE `loai` (
  `maloai` int(11) NOT NULL,
  `tenloai` varchar(255) NOT NULL,
  `trangthai` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `loai`
--

INSERT INTO `loai` (`maloai`, `tenloai`, `trangthai`) VALUES
(1, 'Áo sơ mi', 1),
(2, 'Áo khoác', 1),
(3, 'Áo dài', 1),
(4, 'Đầm dự tiệc', 1),
(5, 'Thể thao', 1),
(6, 'Áo thun', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `nhacungcap`
--

CREATE TABLE `nhacungcap` (
  `manhacungcap` int(11) NOT NULL,
  `tennhacungcap` varchar(255) NOT NULL,
  `diachi` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `sdt` varchar(255) NOT NULL,
  `trangthai` int(11) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `nhacungcap`
--

INSERT INTO `nhacungcap` (`manhacungcap`, `tennhacungcap`, `diachi`, `email`, `sdt`, `trangthai`) VALUES
(1, 'LVMH', ' Phòng 6.5, Tầng6, Tòa Nhà E. Town 2, 364 Cộng Hòa, P. 13, Q. Tân Bình, Tp. Hồ Chí Minh', 'lienhe@gmail.com', '0283510010', 1),
(2, 'Kering', 'Số 79 đường số 6, Hưng Phước 4, Phú Mỹ Hưng, quận 7, TPHCM', 'contact@paviet.vn', '0900947764', 1),
(3, 'Công Ty Adidas', '8/38 Đinh Bô Lĩnh, P.24, Q. Bình Thạnh, Tp. Hồ Chí Minh', 'contact@baola.vn', '02835119060', 1),
(4, 'Inditex', 'Phòng 703, Tầng7, Tòa Nhà Metropolitan, 235 Đồng Khởi, P. Bến Nghé, Q. 1, Tp. Hồ Chí Minh (TPHCM)', 'chau.nguyen@nokia.com', '0283823689', 1),
(5, 'Fast Retailing', '261 Lê Lợi, P. Lê Lợi, Q. Ngô Quyền, Tp. Hải Phòng', 'info@mihome.vn', '0365888866', 1),
(6, 'Nike, Inc.', 'Tòa nhà tài chính Bitexco, 2 Hải Triều, Bến Nghé, Quận 1, Thành phố Hồ Chí Minh', 'contact@gmail.vn', '0988788456', 1),
(7, 'H&M Group', '27 Đ. Nguyễn Trung Trực, Phường Bến Thành, Quận 1, Thành phố Hồ Chí Minh', 'giayvn@oppo.vn', '0456345234', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `nhanvien`
--

CREATE TABLE `nhanvien` (
  `manv` int(11) NOT NULL,
  `hoten` varchar(255) NOT NULL,
  `gioitinh` int(11) NOT NULL,
  `ngaysinh` date NOT NULL,
  `sdt` varchar(50) NOT NULL,
  `email` varchar(255) NOT NULL,
  `trangthai` int(11) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `nhanvien`
--

INSERT INTO `nhanvien` (`manv`, `hoten`, `gioitinh`, `ngaysinh`, `sdt`, `email`, `trangthai`) VALUES
(1, 'Lê Thị Hồng Nhung', 0, '2004-03-16', '0338641606', 'nhung@gmail.com', 1),
(2, 'Lê Khánh Hoàng', 1, '2004-04-17', '0932831928', 'hoang@gmail.com', 1),
(3, 'Lê Công Duy', 1, '2004-03-20', '0932831928', 'duy@gmail.com', 1),
(4, 'Dương Minh Trí', 1, '2004-04-17', '0932831928', 'tri@gmail.com', 1),
(5, 'Hồng Bỉnh Thái', 1, '2004-03-16', '0338641606', 'thai@gmail.com', 1),
(6, 'Phạm Quốc Bảo', 1, '2004-09-20', '0987567342', 'bao@gmal.com', 0),
(7, 'Trần Bá Tiên', 1, '2000-01-01', '0999999999', 'tien@gmail.com', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `nhomquyen`
--

CREATE TABLE `nhomquyen` (
  `manhomquyen` int(11) NOT NULL,
  `tennhomquyen` varchar(255) NOT NULL,
  `trangthai` tinyint(2) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `nhomquyen`
--

INSERT INTO `nhomquyen` (`manhomquyen`, `tennhomquyen`, `trangthai`) VALUES
(1, 'Admin', 1),
(2, 'Quản lý doanh nghiệp', 1),
(3, 'Nhân viên bán hàng', 1),
(4, 'Quản lý kho', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `phieunhap`
--

CREATE TABLE `phieunhap` (
  `maphieunhap` int(11) NOT NULL,
  `thoigian` datetime DEFAULT current_timestamp(),
  `manhacungcap` int(11) NOT NULL,
  `manv` int(11) NOT NULL,
  `tongtien` bigint(20) NOT NULL DEFAULT 0,
  `trangthai` int(11) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `phieunhap`
--

INSERT INTO `phieunhap` (`maphieunhap`, `thoigian`, `manhacungcap`, `manv`, `tongtien`, `trangthai`) VALUES
(1, '2024-09-19 22:42:22', 4, 1, 164500000, 1),
(2, '2024-09-21 16:45:15', 5, 4, 230800000, 1),
(3, '2024-09-21 16:46:05', 2, 4, 201600000, 1),
(4, '2024-09-21 16:46:45', 5, 4, 378500000, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `phieuxuat`
--

CREATE TABLE `phieuxuat` (
  `maphieuxuat` int(11) NOT NULL,
  `thoigian` datetime NOT NULL DEFAULT current_timestamp(),
  `tongtien` bigint(20) DEFAULT NULL,
  `manv` int(11) DEFAULT NULL,
  `makh` int(11) DEFAULT NULL,
  `trangthai` int(11) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `phieuxuat`
--

INSERT INTO `phieuxuat` (`maphieuxuat`, `thoigian`, `tongtien`, `manv`, `makh`, `trangthai`) VALUES
(1, '2024-09-19 22:43:25', 6100000, 1, 17, 1),
(2, '2024-09-20 15:08:09', 2100000, 2, 7, 1),
(3, '2024-09-21 16:48:38', 5900000, 3, 6, 1),
(4, '2024-10-09 15:02:08', 4200000, 2, 1, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `sanpham`
--

CREATE TABLE `sanpham` (
  `masp` int(11) NOT NULL,
  `tensp` varchar(255) DEFAULT NULL,
  `size` varchar(3) NOT NULL,
  `hinhanh` varchar(255) DEFAULT NULL,
  `xuatxu` int(11) DEFAULT NULL,
  `loai` int(11) DEFAULT NULL,
  `thuonghieu` int(11) DEFAULT NULL,
  `khuvuckho` int(11) DEFAULT NULL,
  `soluongton` int(11) DEFAULT 0,
  `trangthai` tinyint(1) DEFAULT 1,
  `gianhap` bigint(100) NOT NULL,
  `giaxuat` bigint(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `sanpham`
--

INSERT INTO `sanpham` (`masp`, `tensp`, `size`, `hinhanh`, `xuatxu`, `loai`, `thuonghieu`, `khuvuckho`, `soluongton`, `trangthai`, `gianhap`, `giaxuat`) VALUES
(1, 'Áo khoác chần bông nữ', 'L', 'Screenshot 2024-09-19 221641_892.png', 3, 2, 2, 1, 20, 1, 2500000, 3000000),
(2, 'Áo khoác parka', 'XL', 'Screenshot 2024-09-19 221853_982.png', 3, 2, 5, 2, 40, 1, 2600000, 3100000),
(3, 'Áo blazer và quần tây', 'XL', 'do-cong-so-1_640.jpeg', 2, 2, 6, 3, 15, 1, 1200000, 1500000),
(4, 'Áo Hoodie Designed for Training', 'XXL', 'Screenshot 2024-09-19 222013_567.png', 3, 2, 1, 4, 32, 1, 3400000, 4000000),
(5, 'Áo Thun Cổ Tròn Minimal Branding Train Essentials AEROREADY', 'XL', 'Screenshot 2024-09-19 222228_851.png', 2, 6, 1, 1, 20, 1, 1700000, 2100000),
(6, 'Đồ Bộ Nam Yody Cắt Lazer Thoáng Khí', 'XL', 'Screenshot 2024-09-19 221423_34.png', 4, 5, 5, 2, 21, 1, 1700000, 2000000),
(7, 'Áo ba lỗ nữ Aero Singlet Running Tank', 'XL', 'Screenshot 2024-09-19 222427_951.png', 3, 6, 2, 4, 15, 1, 2100000, 2400000),
(8, 'Áo ba lỗ nữ Aero Singlet Running Tank', 'L', 'Screenshot 2024-09-19 222427_776.png', 3, 6, 2, 3, 30, 1, 2100000, 2400000),
(9, 'Miracle Air Áo Khoác', 'XS', 'Screenshot 2024-09-19 222729_79.png', 2, 2, 3, 2, 12, 1, 3500000, 3800000),
(10, 'Áo dài truyền thống', 'XL', 'Screenshot 2024-09-19 222858_86.png', 2, 3, 5, 2, 20, 1, 1600000, 1800000),
(11, 'Áo dài truyền thống', 'XXL', 'Screenshot 2024-09-19 222858_671.png', 2, 3, 5, 1, 20, 1, 1800000, 2200000),
(12, 'Sơ mi tay dài, Dáng sơ vin ', 'M', '', 2, 1, 3, 2, 38, 1, 1800000, 1900000),
(13, 'Đầm trễ vai', 'XL', 'Screenshot 2024-09-19 223034_470.png', 3, 4, 5, 4, 20, 1, 4700000, 5000000),
(14, 'Đầm tay ngắn, Dáng thắt eo', 'M', 'Screenshot 2024-09-19 223119_276.png', 2, 4, 5, 3, 35, 1, 2300000, 2500000),
(15, 'Sơ mi tay dài, Dáng sơ vin ', 'S', 'Screenshot 2024-09-19 223658_73.png', 2, 1, 5, 2, 30, 1, 3600000, 4320000),
(16, 'Sơ mi tay dài, Dáng sơ vin', 'M', 'Screenshot 2024-09-19 223658_319.png', 2, 1, 5, 2, 15, 1, 3600000, 4320000);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `taikhoan`
--

CREATE TABLE `taikhoan` (
  `manv` int(11) NOT NULL,
  `matkhau` varchar(255) NOT NULL,
  `manhomquyen` int(11) NOT NULL,
  `tendangnhap` varchar(50) NOT NULL DEFAULT '',
  `trangthai` int(11) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `taikhoan`
--

INSERT INTO `taikhoan` (`manv`, `matkhau`, `manhomquyen`, `tendangnhap`, `trangthai`) VALUES
(1, '123123', 1, 'admin1', 1),
(2, '123123', 2, 'qlydng', 1),
(3, '123123', 3, 'nvnban', 1),
(4, '123123', 4, 'qlykho', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `thuonghieu`
--

CREATE TABLE `thuonghieu` (
  `mathuonghieu` int(11) NOT NULL,
  `tenthuonghieu` varchar(255) NOT NULL,
  `trangthai` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `thuonghieu`
--

INSERT INTO `thuonghieu` (`mathuonghieu`, `tenthuonghieu`, `trangthai`) VALUES
(1, 'Adidas', 1),
(2, 'The North Face', 1),
(3, 'H&M', 1),
(5, 'Uniqlo', 1),
(6, 'Versace', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `vaitro`
--

CREATE TABLE `vaitro` (
  `mavaitro` int(11) NOT NULL,
  `tenvaitro` varchar(50) NOT NULL,
  `trangthai` tinyint(2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `vaitro`
--

INSERT INTO `vaitro` (`mavaitro`, `tenvaitro`, `trangthai`) VALUES
(1, 'Nhà cung cấp', 1),
(2, 'Phiếu nhập', 1),
(3, 'Khách hàng', 1),
(4, 'Phiếu xuất', 1),
(5, 'Sản phẩm', 1),
(6, 'Thương hiệu sản phẩm', 1),
(7, 'Loại sản phẩm', 1),
(8, 'Xuất xứ sản phẩm', 1),
(9, 'Khu vực kho sản phẩm', 1),
(10, 'Nhân viên', 1),
(11, 'Tài khoản', 1),
(12, 'Thống kê', 1),
(13, 'Góp ý', 1),
(14, 'Ghi nhận góp ý', 1),
(15, 'Phân quyền', 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `vaitroquyen`
--

CREATE TABLE `vaitroquyen` (
  `manhomquyen` int(11) NOT NULL,
  `mavaitro` int(11) NOT NULL,
  `ketnoi` tinyint(2) NOT NULL DEFAULT 1,
  `them` tinyint(2) NOT NULL DEFAULT 1,
  `sua` tinyint(2) NOT NULL DEFAULT 1,
  `xoa` tinyint(2) NOT NULL DEFAULT 1,
  `chitiet` tinyint(2) NOT NULL DEFAULT 1,
  `trangthai` tinyint(2) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `vaitroquyen`
--

INSERT INTO `vaitroquyen` (`manhomquyen`, `mavaitro`, `ketnoi`, `them`, `sua`, `xoa`, `chitiet`, `trangthai`) VALUES
(1, 1, 0, 0, 0, 0, 0, 1),
(1, 2, 0, 0, 0, 0, 0, 1),
(1, 3, 0, 0, 0, 0, 0, 1),
(1, 4, 0, 0, 0, 0, 0, 1),
(1, 5, 0, 0, 0, 0, 0, 1),
(1, 6, 0, 0, 0, 0, 0, 1),
(1, 7, 0, 0, 0, 0, 0, 1),
(1, 8, 0, 0, 0, 0, 0, 1),
(1, 9, 0, 0, 0, 0, 0, 1),
(1, 10, 1, 1, 1, 1, 1, 1),
(1, 11, 1, 1, 1, 1, 1, 1),
(1, 12, 0, 0, 0, 0, 0, 1),
(1, 13, 0, 0, 0, 0, 0, 1),
(1, 14, 0, 0, 0, 0, 0, 1),
(1, 15, 1, 1, 1, 1, 1, 1),
(2, 1, 1, 1, 1, 1, 1, 1),
(2, 2, 1, 1, 1, 1, 1, 1),
(2, 3, 1, 1, 1, 1, 1, 1),
(2, 4, 1, 1, 1, 1, 1, 1),
(2, 5, 1, 1, 1, 1, 1, 1),
(2, 6, 1, 1, 1, 1, 1, 1),
(2, 7, 1, 1, 1, 1, 1, 1),
(2, 8, 1, 1, 1, 1, 1, 1),
(2, 9, 1, 1, 1, 1, 1, 1),
(2, 10, 1, 1, 1, 1, 1, 1),
(2, 11, 1, 1, 1, 1, 1, 1),
(2, 12, 1, 1, 1, 1, 1, 1),
(2, 13, 0, 0, 0, 0, 0, 1),
(2, 14, 1, 0, 1, 0, 0, 1),
(2, 15, 1, 1, 1, 1, 1, 1),
(3, 1, 0, 0, 0, 0, 0, 1),
(3, 2, 0, 0, 0, 0, 0, 1),
(3, 3, 1, 1, 1, 1, 1, 1),
(3, 4, 1, 1, 1, 1, 1, 1),
(3, 5, 0, 0, 0, 0, 0, 1),
(3, 6, 1, 0, 0, 0, 1, 1),
(3, 7, 1, 0, 0, 0, 1, 1),
(3, 8, 1, 0, 0, 0, 1, 1),
(3, 9, 0, 0, 0, 0, 0, 1),
(3, 10, 0, 0, 0, 0, 0, 1),
(3, 11, 0, 0, 0, 0, 0, 1),
(3, 12, 0, 0, 0, 0, 0, 1),
(3, 13, 1, 1, 0, 0, 0, 1),
(3, 14, 0, 0, 0, 0, 0, 1),
(3, 15, 0, 0, 0, 0, 0, 1),
(4, 1, 1, 1, 1, 1, 1, 1),
(4, 2, 1, 1, 1, 1, 1, 1),
(4, 3, 0, 0, 0, 0, 0, 1),
(4, 4, 0, 0, 0, 0, 0, 1),
(4, 5, 1, 1, 1, 1, 1, 1),
(4, 6, 1, 1, 1, 1, 1, 1),
(4, 7, 1, 1, 1, 1, 1, 1),
(4, 8, 1, 1, 1, 1, 1, 1),
(4, 9, 1, 1, 1, 1, 1, 1),
(4, 10, 0, 0, 0, 0, 0, 1),
(4, 11, 0, 0, 0, 0, 0, 1),
(4, 12, 1, 1, 1, 1, 1, 1),
(4, 13, 1, 1, 0, 0, 0, 1),
(4, 14, 0, 0, 0, 0, 0, 1),
(4, 15, 0, 0, 0, 0, 0, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `xuatxu`
--

CREATE TABLE `xuatxu` (
  `maxuatxu` int(11) NOT NULL,
  `tenxuatxu` varchar(50) NOT NULL,
  `trangthai` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `xuatxu`
--

INSERT INTO `xuatxu` (`maxuatxu`, `tenxuatxu`, `trangthai`) VALUES
(1, 'Trung Quốc', 1),
(2, 'Hàn', 1),
(3, 'Mỹ', 1),
(4, 'Pháp', 1);

--
-- Chỉ mục cho các bảng đã đổ
--

--
-- Chỉ mục cho bảng `ctphieunhap`
--
ALTER TABLE `ctphieunhap`
  ADD PRIMARY KEY (`maphieunhap`,`masp`) USING BTREE,
  ADD KEY `FK_sanpham_ctphieunhap` (`masp`);

--
-- Chỉ mục cho bảng `ctphieuxuat`
--
ALTER TABLE `ctphieuxuat`
  ADD PRIMARY KEY (`maphieuxuat`,`masp`) USING BTREE,
  ADD KEY `FK_sanpham_ctphieuxuat` (`masp`);

--
-- Chỉ mục cho bảng `gopynoibo`
--
ALTER TABLE `gopynoibo`
  ADD PRIMARY KEY (`magopy`),
  ADD KEY `FK_nhanvien_gopynoibo` (`nguoigui`);

--
-- Chỉ mục cho bảng `khachhang`
--
ALTER TABLE `khachhang`
  ADD PRIMARY KEY (`makh`);

--
-- Chỉ mục cho bảng `khuvuckho`
--
ALTER TABLE `khuvuckho`
  ADD PRIMARY KEY (`makhuvuc`);

--
-- Chỉ mục cho bảng `loai`
--
ALTER TABLE `loai`
  ADD PRIMARY KEY (`maloai`);

--
-- Chỉ mục cho bảng `nhacungcap`
--
ALTER TABLE `nhacungcap`
  ADD PRIMARY KEY (`manhacungcap`);

--
-- Chỉ mục cho bảng `nhanvien`
--
ALTER TABLE `nhanvien`
  ADD PRIMARY KEY (`manv`);

--
-- Chỉ mục cho bảng `nhomquyen`
--
ALTER TABLE `nhomquyen`
  ADD PRIMARY KEY (`manhomquyen`);

--
-- Chỉ mục cho bảng `phieunhap`
--
ALTER TABLE `phieunhap`
  ADD PRIMARY KEY (`maphieunhap`),
  ADD KEY `FK_ncc_phieunhap` (`manhacungcap`),
  ADD KEY `FK_nv_phieunhap` (`manv`);

--
-- Chỉ mục cho bảng `phieuxuat`
--
ALTER TABLE `phieuxuat`
  ADD PRIMARY KEY (`maphieuxuat`),
  ADD KEY `FK_nv_phieuxuat` (`manv`),
  ADD KEY `FK_kh_phieuxuat` (`makh`);

--
-- Chỉ mục cho bảng `sanpham`
--
ALTER TABLE `sanpham`
  ADD PRIMARY KEY (`masp`),
  ADD KEY `FK_xuatxu_sanpham` (`xuatxu`),
  ADD KEY `FK_thuonghieu_sanpham` (`thuonghieu`),
  ADD KEY `FK_loai_sanpham` (`loai`),
  ADD KEY `FK_kho_sanpham` (`khuvuckho`);

--
-- Chỉ mục cho bảng `taikhoan`
--
ALTER TABLE `taikhoan`
  ADD PRIMARY KEY (`manv`),
  ADD UNIQUE KEY `tendangnhap` (`tendangnhap`),
  ADD KEY `FK_taikhoan_nhomquyen` (`manhomquyen`);

--
-- Chỉ mục cho bảng `thuonghieu`
--
ALTER TABLE `thuonghieu`
  ADD PRIMARY KEY (`mathuonghieu`);

--
-- Chỉ mục cho bảng `vaitro`
--
ALTER TABLE `vaitro`
  ADD PRIMARY KEY (`mavaitro`);

--
-- Chỉ mục cho bảng `vaitroquyen`
--
ALTER TABLE `vaitroquyen`
  ADD PRIMARY KEY (`manhomquyen`,`mavaitro`),
  ADD KEY `FK_vaitro_mavaitro` (`mavaitro`);

--
-- Chỉ mục cho bảng `xuatxu`
--
ALTER TABLE `xuatxu`
  ADD PRIMARY KEY (`maxuatxu`);

--
-- AUTO_INCREMENT cho các bảng đã đổ
--

--
-- AUTO_INCREMENT cho bảng `ctphieunhap`
--
ALTER TABLE `ctphieunhap`
  MODIFY `maphieunhap` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT cho bảng `ctphieuxuat`
--
ALTER TABLE `ctphieuxuat`
  MODIFY `maphieuxuat` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT cho bảng `gopynoibo`
--
ALTER TABLE `gopynoibo`
  MODIFY `magopy` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT cho bảng `khachhang`
--
ALTER TABLE `khachhang`
  MODIFY `makh` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=48;

--
-- AUTO_INCREMENT cho bảng `khuvuckho`
--
ALTER TABLE `khuvuckho`
  MODIFY `makhuvuc` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT cho bảng `loai`
--
ALTER TABLE `loai`
  MODIFY `maloai` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT cho bảng `nhacungcap`
--
ALTER TABLE `nhacungcap`
  MODIFY `manhacungcap` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT cho bảng `nhanvien`
--
ALTER TABLE `nhanvien`
  MODIFY `manv` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT cho bảng `nhomquyen`
--
ALTER TABLE `nhomquyen`
  MODIFY `manhomquyen` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;

--
-- AUTO_INCREMENT cho bảng `phieunhap`
--
ALTER TABLE `phieunhap`
  MODIFY `maphieunhap` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT cho bảng `phieuxuat`
--
ALTER TABLE `phieuxuat`
  MODIFY `maphieuxuat` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT cho bảng `sanpham`
--
ALTER TABLE `sanpham`
  MODIFY `masp` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;

--
-- AUTO_INCREMENT cho bảng `taikhoan`
--
ALTER TABLE `taikhoan`
  MODIFY `manv` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT cho bảng `thuonghieu`
--
ALTER TABLE `thuonghieu`
  MODIFY `mathuonghieu` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT cho bảng `vaitro`
--
ALTER TABLE `vaitro`
  MODIFY `mavaitro` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT cho bảng `xuatxu`
--
ALTER TABLE `xuatxu`
  MODIFY `maxuatxu` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Các ràng buộc cho các bảng đã đổ
--

--
-- Các ràng buộc cho bảng `ctphieunhap`
--
ALTER TABLE `ctphieunhap`
  ADD CONSTRAINT `FK_phieunhap_ctphieunhap` FOREIGN KEY (`maphieunhap`) REFERENCES `phieunhap` (`maphieunhap`),
  ADD CONSTRAINT `FK_sanpham_ctphieunhap` FOREIGN KEY (`masp`) REFERENCES `sanpham` (`masp`);

--
-- Các ràng buộc cho bảng `ctphieuxuat`
--
ALTER TABLE `ctphieuxuat`
  ADD CONSTRAINT `FK_phieuxuat_ctphieuxuat` FOREIGN KEY (`maphieuxuat`) REFERENCES `phieuxuat` (`maphieuxuat`),
  ADD CONSTRAINT `FK_sanpham_ctphieuxuat` FOREIGN KEY (`masp`) REFERENCES `sanpham` (`masp`);

--
-- Các ràng buộc cho bảng `gopynoibo`
--
ALTER TABLE `gopynoibo`
  ADD CONSTRAINT `FK_nhanvien_gopynoibo` FOREIGN KEY (`nguoigui`) REFERENCES `nhanvien` (`manv`);

--
-- Các ràng buộc cho bảng `phieunhap`
--
ALTER TABLE `phieunhap`
  ADD CONSTRAINT `FK_ncc_phieunhap` FOREIGN KEY (`manhacungcap`) REFERENCES `nhacungcap` (`manhacungcap`),
  ADD CONSTRAINT `FK_nv_phieunhap` FOREIGN KEY (`manv`) REFERENCES `nhanvien` (`manv`);

--
-- Các ràng buộc cho bảng `phieuxuat`
--
ALTER TABLE `phieuxuat`
  ADD CONSTRAINT `FK_kh_phieuxuat` FOREIGN KEY (`makh`) REFERENCES `khachhang` (`makh`),
  ADD CONSTRAINT `FK_nv_phieuxuat` FOREIGN KEY (`manv`) REFERENCES `nhanvien` (`manv`);

--
-- Các ràng buộc cho bảng `sanpham`
--
ALTER TABLE `sanpham`
  ADD CONSTRAINT `FK_kho_sanpham` FOREIGN KEY (`khuvuckho`) REFERENCES `khuvuckho` (`makhuvuc`),
  ADD CONSTRAINT `FK_loai_sanpham` FOREIGN KEY (`loai`) REFERENCES `loai` (`maloai`),
  ADD CONSTRAINT `FK_thuonghieu_sanpham` FOREIGN KEY (`thuonghieu`) REFERENCES `thuonghieu` (`mathuonghieu`),
  ADD CONSTRAINT `FK_xuatxu_sanpham` FOREIGN KEY (`xuatxu`) REFERENCES `xuatxu` (`maxuatxu`);

--
-- Các ràng buộc cho bảng `taikhoan`
--
ALTER TABLE `taikhoan`
  ADD CONSTRAINT `FK_taikhoan_nhanvien` FOREIGN KEY (`manv`) REFERENCES `nhanvien` (`manv`),
  ADD CONSTRAINT `FK_taikhoan_nhomquyen` FOREIGN KEY (`manhomquyen`) REFERENCES `nhomquyen` (`manhomquyen`);

--
-- Các ràng buộc cho bảng `vaitroquyen`
--
ALTER TABLE `vaitroquyen`
  ADD CONSTRAINT `FK_manhomquyen_nhomquyen` FOREIGN KEY (`manhomquyen`) REFERENCES `nhomquyen` (`manhomquyen`),
  ADD CONSTRAINT `FK_vaitro_mavaitro` FOREIGN KEY (`mavaitro`) REFERENCES `vaitro` (`mavaitro`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
