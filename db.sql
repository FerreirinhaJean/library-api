CREATE TABLE users
(
    id       uuid         NOT NULL,
    username varchar(120) not null unique,
    password varchar(300) not null,
    email varchar(180) not null unique,
    roles    varchar[],
    CONSTRAINT users_pkey primary key (id)
);


CREATE TABLE authors
(
    id          uuid         NOT NULL,
    birth_date  date         NOT NULL,
    "name"      varchar(120) NOT NULL,
    nationality varchar(80)  NOT NULL,
    created_at  timestamp    not null,
    updated_at  timestamp    not null,
    created_by  uuid         not null,
    updated_by  uuid         not null,
    CONSTRAINT fk_authors_users_created_by FOREIGN KEY (created_by) REFERENCES users (id),
    CONSTRAINT fk_authors_users_updated_by FOREIGN KEY (updated_by) REFERENCES users (id),
    CONSTRAINT authors_pkey PRIMARY KEY (id)
);

CREATE TABLE books
(
    id         uuid           NOT NULL,
    gender     varchar(255)   NOT NULL,
    isbn       varchar(20)    unique NOT NULL,
    price      numeric(18, 2) NOT NULL,
    published  date           NOT NULL,
    title      varchar(120)   NOT NULL,
    author_id  uuid           NOT NULL,
    created_at timestamp      not null,
    updated_at timestamp      not null,
    created_by uuid           not null,
    updated_by uuid           not null,
    CONSTRAINT books_gender_check CHECK (((gender)::text = ANY ((ARRAY['FICTION':: character varying, 'MYSTERY':: character varying, 'ROMANCE':: character varying])::text[])
) ),
	CONSTRAINT fk_authors_author_id FOREIGN KEY (author_id) REFERENCES public.authors(id),
    CONSTRAINT fk_books_users_created_by FOREIGN KEY (created_by) REFERENCES users (id),
    CONSTRAINT fk_books_users_updated_by FOREIGN KEY (updated_by) REFERENCES users (id),
    CONSTRAINT books_pkey PRIMARY KEY (id)
);


