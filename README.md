# Phiên Bản Các Môi Trường

Tài liệu này mô tả các phiên bản của các công nghệ và công cụ được sử dụng trong dự án.

## Backend - Spring Boot

| Công nghệ | Phiên bản | Mô tả |
|-----------|----------|-------|
| **Java** | 11+ | Ngôn ngữ lập trình |
| **Spring Boot** | 2.x / 3.x | Framework web |
| **Spring Data JPA** | - | ORM framework |
| **Maven** | 3.6+ | Build tool |
| **MySQL** | 5.7+ / 8.0+ | Database |

## Frontend - React

| Công nghệ | Phiên bản | Mô tả |
|-----------|----------|-------|
| **Node.js** | 14+ / 16+ | Runtime environment |
| **npm** | 6.0+ / 7.0+ | Package manager |
| **React** | 16.x / 17.x / 18.x | UI library |
| **jQuery** | 1.11.1 | DOM manipulation (legacy) |

## Công Cụ Phát Triển

| Công cụ | Phiên bản | Mô tả |
|---------|----------|-------|
| **Git** | 2.25+ | Version control |
| **VS Code** | Latest | Code editor (tuỳ chọn) |
| **IntelliJ IDEA** | 2020+ | IDE cho Java (tuỳ chọn) |

## Yêu Cầu Hệ Thống

### Yêu Cầu Tối Thiểu
- **RAM**: 4GB
- **Disk Space**: 2GB
- **OS**: Windows 10+, macOS 10.14+, Ubuntu 18.04+

### Yêu Cầu Khuyến Nghị
- **RAM**: 8GB+
- **Disk Space**: 5GB+
- **Processor**: Multi-core processor

## Cài Đặt Môi Trường

### 1. Backend (Spring Boot)

```bash
# Cài đặt Java
# macOS:
brew install openjdk@11

# Ubuntu:
sudo apt-get install openjdk-11-jdk

# Kiểm tra phiên bản
java -version
```

### 2. Frontend (React)

```bash
# Cài đặt Node.js (bao gồm npm)
# macOS:
brew install node

# Ubuntu:
sudo apt-get install nodejs npm

# Kiểm tra phiên bản
node -v
npm -v

# Cài đặt dependencies
cd UI_Web_News
npm install
```

### 3. Database

```bash
# macOS:
brew install mysql

# Ubuntu:
sudo apt-get install mysql-server

# Khởi động MySQL service
mysql.server start

# Import database
mysql -u root -p < dbNews.sql
```

## Biến Môi Trường

### Backend (application.properties)
```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/database_name
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

# Server
server.port=8080
```

### Frontend (.env)
```
REACT_APP_API_URL=http://localhost:8080/api
```

## Kiểm Tra Phiên Bản Hiện Tại

```bash
# Backend
cd WebsiteDocTinTuc
mvn --version

# Frontend
cd UI_Web_News
npm list react
npm list jquery
```

## Ghi Chú Quan Trọng

- Dự án sử dụng cả jQuery cũ và React hiện đại, cân nhắc migrate hoàn toàn sang React
- Đảm bảo MySQL đang chạy trước khi khởi động Spring Boot
- Cập nhật dependencies thường xuyên để đảm bảo bảo mật
