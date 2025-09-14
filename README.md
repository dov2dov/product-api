# Product API

Spring Boot와 Kotlin으로 구현된 상품 관리 REST API 프로젝트입니다.

## 🏗️ 프로젝트 구조 (MVC Pattern)

이 프로젝트는 **MVC (Model-View-Controller)** 패턴을 기반으로 구성되어 있습니다:

- **Model**: Entity, DTO 클래스들이 데이터 구조를 정의
- **View**: REST API 응답 (JSON)
- **Controller**: HTTP 요청을 처리하고 응답을 반환

### 📁 디렉토리 구조

```
product-api/
├── src/main/kotlin/org/example/productapi/
│   ├── config/db/                    # 데이터베이스 설정
│   │   └── CommerceDataSourceConfig.kt
│   ├── controller/                   # Controller Layer (MVC의 C)
│   │   ├── CouponController.kt
│   │   └── ProductController.kt
│   ├── dto/                         # Data Transfer Objects
│   │   ├── request/
│   │   │   └── ProductRequest.kt
│   │   └── response/
│   │       ├── CouponResponse.kt
│   │       └── ProductResponse.kt
│   ├── entity/                      # Model Layer (MVC의 M)
│   │   ├── Coupon.kt
│   │   └── Product.kt
│   ├── repository/                  # Data Access Layer
│   │   ├── CouponRepository.kt
│   │   └── ProductRepository.kt
│   ├── service/                     # Business Logic Layer
│   │   ├── CouponService.kt
│   │   └── ProductService.kt
│   └── ProductApiApplication.kt     # Spring Boot Main Class
├── src/main/resources/
│   ├── application.yml              # 애플리케이션 설정
│   └── application.properties
├── migration/mysql/                 # 데이터베이스 마이그레이션
│   ├── 01-schema.sql
│   └── 02-data.sql
├── docker-compose.yml               # Docker Compose 설정
├── build.gradle.kts                 # Gradle 빌드 설정
└── README.md
```

## 🛠️ 기술 스택

- **Language**: Kotlin
- **Framework**: Spring Boot 3.5.5
- **Database**: MySQL 8.0
- **ORM**: Spring Data JPA
- **Build Tool**: Gradle
- **Container**: Docker & Docker Compose
- **API Documentation**: SpringDoc OpenAPI (Swagger)

## 🚀 실행 방법

### 1. 사전 요구사항
- Docker & Docker Compose
- JDK 17 이상

### 2. 데이터베이스 실행
```bash
# MySQL 컨테이너 실행 (백그라운드)
docker-compose up -d

# 로그 확인
docker-compose logs -f mysql
```

### 3. 프로젝트 빌드 및 실행
```bash
# 프로젝트 빌드
./gradlew build

# 애플리케이션 실행
./gradlew bootRun
```

### 4. API 문서 확인
애플리케이션 실행 후 다음 URL에서 API 문서를 확인할 수 있습니다:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

## 📊 데이터베이스 스키마

### Product 테이블
- 상품 정보 관리
- 가격, 할인가격, 진열/판매/할인 여부 등

### Coupon 테이블
- 쿠폰 정보 관리
- 할인율/할인금액 쿠폰 지원
- 최대 할인금액 제한

## 🔧 주요 기능

### Product API
- `GET /api/products` - 상품 목록 조회 (정렬 지원)
- `GET /api/products/{id}` - 상품 상세 조회
- `GET /api/products/{productNo}/coupon/{couponNo}/sale-price` - 쿠폰 적용 가격 계산

### Coupon API
- `GET /api/coupons` - 쿠폰 목록 조회
- `GET /api/coupons/{id}` - 쿠폰 상세 조회

## 🏛️ 아키텍처 설명

### MVC 패턴 적용
1. **Controller**: HTTP 요청을 받아 Service 호출
2. **Service**: 비즈니스 로직 처리
3. **Repository**: 데이터 액세스 담당
4. **Entity**: 데이터베이스 테이블과 매핑
5. **DTO**: 클라이언트와 데이터 교환

### 레이어 구조
```
Controller → Service → Repository → Database
     ↓         ↓          ↓
   DTO ←→ Entity ←→ Entity
```

## 🛑 종료 방법
```bash
# 애플리케이션 종료: Ctrl+C

# Docker 컨테이너 종료
docker-compose down

# 볼륨까지 삭제 (데이터 초기화)
docker-compose down -v
```

## 📝 개발 참고사항

- Entity는 JPA 기본 생성자 요구사항을 위해 `kotlin("plugin.jpa")` 플러그인 사용
- Validation은 `@Pattern` 어노테이션으로 특정 값만 허용
- 쿠폰 할인 계산 시 정수 나눗셈 문제 해결을 위해 `toDouble()` 사용
- Null 안전성을 위한 Elvis 연산자(`?:`) 활용