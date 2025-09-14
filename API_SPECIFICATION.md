# Product API 명세서

## 📋 개요
- **Base URL**: `http://localhost:8080`
- **API Version**: v0
- **Content-Type**: `application/json`

## 📚 API 엔드포인트

### 🛍️ Product API

#### 1. 상품 목록 조회
```http
GET /products
```

**Parameters:**\
order | 정렬 기준 | `createdAt`, `updatedAt`, `price`, `salePrice`\
order_type | 오름차순, 내림차순 | `ASC`, `DESC`

**Response (200 OK):**
```json
[
  {
    "product_no": 1,
    "product_name": "MacBook Pro 14인치",
    "product_thumbnail": "https://example.com/macbook.jpg",
    "product_price": 2690000,
    "product_sale_price": 2490000,
    "created_at": "2024-01-01T00:00:00",
    "updated_at": "2024-01-01T00:00:00"
  }
]
```

#### 2. 상품 상세 조회
```http
GET /products/{id}
```

**Path Parameters:**\
id | 상품번호

**Response (200 OK):**
```json
{
  "product_no": 1,
  "product_name": "MacBook Pro 14인치",
  "product_thumbnail": "https://example.com/macbook.jpg",
  "product_price": 2690000,
  "product_sale_price": 2490000,
  "created_at": "2024-01-01T00:00:00",
  "updated_at": "2024-01-01T00:00:00"
}
```

#### 3. 쿠폰 할인 가격 계산
```http
GET /products/{id}/couponDiscount
```

**Path Parameters:**\
id | 상품번호

**Query Parameters:**\
couponNo | 쿠폰 번호

**Response (200 OK):**
```json
{
  "discount_price": 2290000,
  "discount_rate": 8
}
```

### 🎫 Coupon API

#### 1. 쿠폰 목록 조회
```http
GET /coupons
```

**Response (200 OK):**
```json
[
  {
    "coupon_no": 1,
    "coupon_name": "신규회원 10% 할인",
    "coupon_type": 1,
    "coupon_begin_date": "2024-01-01T00:00:00",
    "coupon_expired_date": "2024-12-31T23:59:59",
    "coupon_discount_rate": 10,
    "coupon_discount_price": null,
    "coupon_max_discount_price": 100000
  }
]
```

## 📊 데이터 모델

### ProductRequest
```json
{
  "order": "string (createdAt|updatedAt|price|salePrice)",
  "order_type": "string (ASC|DESC)"
}
```

### ProductResponse
```json
{
  "product_no": "integer (int64)",
  "product_name": "string",
  "product_thumbnail": "string",
  "product_price": "integer (int32)",
  "product_sale_price": "integer (int32)",
  "created_at": "string (date-time)",
  "updated_at": "string (date-time)"
}
```

### CouponResponse
```json
{
  "coupon_no": "integer (int64)",
  "coupon_name": "string",
  "coupon_type": "integer (int32)",
  "coupon_begin_date": "string (date-time)",
  "coupon_expired_date": "string (date-time)",
  "coupon_discount_rate": "integer (int32)",
  "coupon_discount_price": "integer (int32)",
  "coupon_max_discount_price": "integer (int32)"
}
```

## 🔍 쿠폰 타입 설명

| Type | Description | Fields |
|------|-------------|--------|
| 1 | 할인율 쿠폰 | `coupon_discount_rate`, `coupon_max_discount_price` |
| 2 | 할인금액 쿠폰 | `coupon_discount_price` |

## 📝 사용 예시

### 상품 목록 조회 (생성일 내림차순)
```bash
curl -X GET "http://localhost:8080/products?order=createdAt&order_type=DESC"
```

### 상품 상세 조회
```bash
curl -X GET "http://localhost:8080/products/1"
```

### 쿠폰 할인 가격 계산
```bash
curl -X GET "http://localhost:8080/products/1/couponDiscount?couponNo=1"
```

### 쿠폰 목록 조회
```bash
curl -X GET "http://localhost:8080/coupons"
```

## ⚠️ 에러 응답

일반적인 HTTP 상태 코드를 사용합니다:
- `200 OK`: 성공
- `400 Bad Request`: 잘못된 요청 파라미터
- `404 Not Found`: 리소스를 찾을 수 없음
- `500 Internal Server Error`: 서버 내부 오류