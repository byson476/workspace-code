INSERT INTO
    category (id, code, name)
VALUES (
        category_seq.nextval,
        '01',
        '소설'
    );

INSERT INTO
    category (id, code, name)
VALUES (
        category_seq.nextval,
        '02',
        '에세이'
    );

INSERT INTO
    category (id, code, name)
VALUES (
        category_seq.nextval,
        '03',
        '요리'
    );

INSERT INTO
    category (id, code, name)
VALUES (
        category_seq.nextval,
        '04',
        '컴퓨터/IT'
    );

INSERT INTO
    category (id, code, name)
VALUES (
        category_seq.nextval,
        '05',
        '여행'
    );

insert into
    provider (id, name)
values (provider_seq.nextval, '문학동네');

insert into
    provider (id, name)
values (provider_seq.nextval, '창비');

insert into
    provider (id, name)
values (provider_seq.nextval, '길벗');

insert into
    provider (id, name)
values (
        provider_seq.nextval,
        '이지스퍼블리싱'
    );

insert into
    provider (id, name)
values (
        provider_seq.nextval,
        '아이티윌출판사'
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        '안녕이라그랬어',
        15120,
        300,
        1,
        1
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        '혼모노노',
        16200,
        500,
        1,
        1
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        '소년이온다',
        13500,
        250,
        1,
        1
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        '우리의낙원에서만나자',
        17550,
        550,
        2,
        2
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        '단 한 번의 삶',
        15120,
        250,
        2,
        2
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        '삐뽀삐뽀 119 이유식',
        17010,
        250,
        3,
        2
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        '뿐이 토핑 이유식',
        26820,
        100,
        3,
        3
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        '자바프로그래밍',
        45000,
        250,
        4,
        3
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        'JPA프로그래밍',
        54000,
        100,
        4,
        4
    );

insert into
    product (
        id,
        name,
        price,
        stock,
        category_id,
        provider_id
    )
values (
        product_seq.nextval,
        'Mybatis프로그래밍',
        34000,
        100,
        4,
        4
    );

insert into
    product_detail (id, description, product_id)
values (
        product_detail_seq.nextval,
        '안녕이라그랬어 책의상세',
        1
    );

insert into
    product_detail (id, description, product_id)
values (
        product_detail_seq.nextval,
        '혼모노노 상세',
        2
    );

insert into
    product_detail (id, description, product_id)
values (
        product_detail_seq.nextval,
        '소년이온다상세',
        3
    );