# CV System - Lê Trọng Kha

Một hệ thống quản lý CV cá nhân được xây dựng với Spring Boot backend và frontend HTML/CSS/JavaScript.

## 📋 Mô tả dự án

Dự án này bao gồm:
- **Backend**: Spring Boot application với REST API để quản lý thông tin CV
- **Frontend**: Giao diện web hiển thị CV cá nhân
- **Database**: SQLite để lưu trữ dữ liệu

## 🛠️ Công nghệ sử dụng

### Backend
- Java 17+
- Spring Boot
- Spring Data JPA
- SQLite Database
- Maven

### Frontend
- HTML5
- CSS3
- JavaScript
- Responsive Design

## 🚀 Cách chạy dự án

### Yêu cầu hệ thống
- Java 17 hoặc cao hơn
- Maven 3.6+
- Git

### Cài đặt và chạy

1. **Clone repository**
```bash
git clone <repository-url>
cd CV__
```

2. **Chạy Backend**
```bash
cd backend
mvn spring-boot:run
```

3. **Mở Frontend**
```bash
cd frontend
# Mở file index.html trong trình duyệt
```

## 📁 Cấu trúc dự án

```
CV__/
├── backend/                 # Spring Boot backend
│   ├── src/main/java/      # Java source code
│   ├── src/main/resources/ # Configuration files
│   ├── data/              # Database files
│   └── pom.xml            # Maven configuration
├── frontend/              # Frontend files
│   └── index.html         # CV webpage
├── test_cv_system.ps1     # Test script
└── README.md             # This file
```

## 🎯 Tính năng

- ✅ Quản lý thông tin cá nhân
- ✅ Quản lý kinh nghiệm làm việc
- ✅ Quản lý học vấn
- ✅ Quản lý kỹ năng
- ✅ Quản lý thông tin liên hệ
- ✅ API RESTful cho CRUD operations
- ✅ Giao diện responsive

## 📊 Database Schema

Hệ thống sử dụng các entities chính:
- User: Thông tin người dùng
- CV: Thông tin CV chính
- Experience: Kinh nghiệm làm việc
- Education: Học vấn
- Skill: Kỹ năng
- Contact: Thông tin liên hệ

## 🔧 API Endpoints

- `GET /api/cv` - Lấy thông tin CV
- `POST /api/cv` - Tạo CV mới
- `PUT /api/cv/{id}` - Cập nhật CV
- `DELETE /api/cv/{id}` - Xóa CV

## 👨‍💻 Tác giả

**Lê Trọng Kha** - Full Stack Developer

## 📄 License

Dự án này được phát hành dưới MIT License.
