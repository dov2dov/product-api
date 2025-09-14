INSERT INTO product (product_name, product_thumbnail, product_description, product_price, product_sale_price, is_exhibition, is_sell, is_sale) VALUES
('MacBook Pro 14인치', 'https://example.com/macbook.jpg', 'Apple M3 Pro 칩이 탑재된 MacBook Pro 14인치 모델입니다.', 2690000, 2490000, true, true, true),
('iPhone 15 Pro', 'https://example.com/iphone15.jpg', '티타늄 소재의 프리미엄 스마트폰입니다.', 1550000, null, true, true, false),
('AirPods Pro 2세대', 'https://example.com/airpods.jpg', '액티브 노이즈 캔슬링 기능이 있는 무선 이어폰입니다.', 359000, 299000, true, true, true),
('iPad Air 5세대', 'https://example.com/ipad.jpg', 'M1 칩이 탑재된 iPad Air 모델입니다.', 899000, null, true, true, false),
('Apple Watch Series 9', 'https://example.com/watch.jpg', '건강 모니터링 기능이 강화된 스마트워치입니다.', 599000, 549000, true, true, true),
('Magic Keyboard', 'https://example.com/keyboard.jpg', 'iPad Pro용 Magic Keyboard입니다.', 429000, null, true, true, false),
('Studio Display', 'https://example.com/display.jpg', '27인치 5K Retina 디스플레이입니다.', 2190000, null, true, false, false),
('Mac Studio', 'https://example.com/studio.jpg', 'M2 Max 칩이 탑재된 데스크톱 컴퓨터입니다.', 2690000, 2490000, true, true, true),
('HomePod mini', 'https://example.com/homepod.jpg', '컴팩트한 스마트 스피커입니다.', 129000, 99000, true, true, true),
('Apple TV 4K', 'https://example.com/appletv.jpg', '4K HDR 지원 스트리밍 디바이스입니다.', 199000, null, false, true, false);

INSERT INTO coupon (coupon_name, coupon_type, coupon_begin_date, coupon_expired_date, is_use, coupon_discount_rate, coupon_discount_price, coupon_max_discount_price) VALUES
('신규회원 10% 할인', 1, '2025-01-01 00:00:00', '2025-12-31 23:59:59', true, 10, null, 100000),
('5만원 할인 쿠폰', 2, '2025-01-01 00:00:00', '2025-06-30 23:59:59', true, null, 50000, null),
('VIP 15% 할인', 1, '2025-03-01 00:00:00', '2025-09-30 23:59:59', true, 15, null, 200000),
('첫구매 3만원 할인', 2, '2025-01-01 00:00:00', '2025-12-31 23:59:59', true, null, 30000, null),
('여름 특가 20% 할인', 1, '2025-06-01 00:00:00', '2025-08-31 23:59:59', true, 20, null, 150000);