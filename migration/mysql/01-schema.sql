create table product
(
    product_no   bigint unsigned auto_increment comment '상품번호'
        primary key,
    product_name varchar(100) not null comment '상품명',
    product_thumbnail varchar(255) not null comment '상품이미지',
    product_description TEXT not null comment '상품상세',
    product_price int unsigned not null comment '상품가격',
    product_sale_price int unsigned comment '상품할인가격',
    is_exhibition boolean not null  comment '진열여부',
    is_sell boolean not null  comment '판매여부',
    is_sale boolean not null  comment '할인여부',
    created_at timestamp default current_timestamp not null comment '등록일',
    updated_at timestamp default current_timestamp on update current_timestamp not null comment '수정일'
)
    comment '상품 테이블';

create index product_idx_1 on product(created_at);

create index product_idx_2 on product(updated_at);

create index product_idx_3 on product(is_exhibition, is_sell, is_sale);

create index product_idx_4 on product(product_price);

create index product_idx_5 on product(product_sale_price);

create table coupon
(
    coupon_no   bigint unsigned auto_increment comment '쿠폰번호'
        primary key,
    coupon_name varchar(100) not null comment '쿠폰명',
    coupon_type tinyint unsigned comment '쿠폰타입',
    coupon_begin_date timestamp comment '쿠폰시작일',
    coupon_expired_date timestamp comment '쿠폰만료일',
    is_use boolean default false not null comment '쿠폰사용여부',
    coupon_discount_rate int unsigned comment '쿠폰할인율',
    coupon_discount_price int unsigned comment '쿠폰할인가격',
    coupon_max_discount_price int unsigned comment '쿠폰할인가격',
    created_at timestamp default current_timestamp not null comment '등록일',
    updated_at timestamp default current_timestamp on update current_timestamp not null comment '수정일'
)
    comment '쿠폰 테이블';

create index coupon_idx_1 on coupon(created_at);

create index coupon_idx_2 on coupon(updated_at);

create index coupon_idx_3 on coupon(coupon_begin_date, coupon_expired_date);

create index coupon_idx_4 on coupon(coupon_type);

create index coupon_idx_5 on coupon(is_use);