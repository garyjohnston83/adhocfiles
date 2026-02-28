-- Plan Progress schema

CREATE TABLE business_area (
    id          UUID         NOT NULL,
    name        VARCHAR(255) NOT NULL,
    created_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_business_area PRIMARY KEY (id),
    CONSTRAINT uq_business_area_name UNIQUE (name)
);

CREATE TABLE epic (
    id               UUID         NOT NULL,
    business_area_id UUID         NOT NULL,
    name             VARCHAR(255) NOT NULL,
    due_date         DATE,
    requirements_url VARCHAR(1000),
    created_at       TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_epic PRIMARY KEY (id),
    CONSTRAINT fk_epic_business_area FOREIGN KEY (business_area_id) REFERENCES business_area (id)
);

CREATE INDEX idx_epic_business_area ON epic (business_area_id);

CREATE TABLE work_item (
    id         UUID         NOT NULL,
    epic_id    UUID         NOT NULL,
    name       VARCHAR(255) NOT NULL,
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_work_item PRIMARY KEY (id),
    CONSTRAINT fk_work_item_epic FOREIGN KEY (epic_id) REFERENCES epic (id)
);

CREATE INDEX idx_work_item_epic ON work_item (epic_id);

CREATE TABLE work_item_progress (
    id            UUID        NOT NULL,
    work_item_id  UUID        NOT NULL,
    dimension_key VARCHAR(50) NOT NULL,
    status        VARCHAR(20),
    done_count    INTEGER,
    total_count   INTEGER,
    link_url      VARCHAR(1000),
    CONSTRAINT pk_work_item_progress PRIMARY KEY (id),
    CONSTRAINT fk_wip_work_item FOREIGN KEY (work_item_id) REFERENCES work_item (id),
    CONSTRAINT uq_wip_dim UNIQUE (work_item_id, dimension_key)
);

CREATE INDEX idx_wip_work_item ON work_item_progress (work_item_id);
