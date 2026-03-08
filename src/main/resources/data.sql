-- data.sql - Popular banco com dados iniciais para Auth Service

-- Inserir Permissions
INSERT INTO permissions (id, name)
VALUES
  (gen_random_uuid(), 'PRODUCT_READ'),
  (gen_random_uuid(), 'PRODUCT_WRITE'),
  (gen_random_uuid(), 'ORDER_READ'),
  (gen_random_uuid(), 'ORDER_WRITE')
ON CONFLICT DO NOTHING;

-- Inserir Roles
INSERT INTO roles (id, name)
VALUES
  (gen_random_uuid(), 'ADMIN'),
  (gen_random_uuid(), 'USER')
ON CONFLICT DO NOTHING;

-- Atribuir TODAS as permissões ao ADMIN
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r, permissions p
WHERE r.name = 'ADMIN'
ON CONFLICT DO NOTHING;

-- Atribuir apenas READ ao USER
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r, permissions p
WHERE r.name = 'USER' AND p.name IN ('PRODUCT_READ', 'ORDER_READ')
ON CONFLICT DO NOTHING;
