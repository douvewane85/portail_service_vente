-- ════════════════════════════════════════════════════════
-- data.sql — portail-service seed data
-- ════════════════════════════════════════════════════════

-- Rôles
INSERT INTO roles (id, name) VALUES (1, 'ROLE_ADMIN') ON CONFLICT (id) DO NOTHING;
INSERT INTO roles (id, name) VALUES (2, 'ROLE_USER')  ON CONFLICT (id) DO NOTHING;

-- Admin user (password: admin123)
INSERT INTO users (id, username, email, password) VALUES
    (1, 'admin', 'admin@portail.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOnu')
ON CONFLICT (id) DO UPDATE SET password = EXCLUDED.password;

-- Attribution des rôles à l'admin
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1) ON CONFLICT DO NOTHING;
INSERT INTO user_roles (user_id, role_id) VALUES (1, 2) ON CONFLICT DO NOTHING;

-- Applications de test
INSERT INTO applications (id, name, base_url, description) VALUES
    (1, 'Vente App', 'http://localhost:8081', 'Application de gestion des ventes')
ON CONFLICT (id) DO NOTHING;

INSERT INTO applications (id, name, base_url, description) VALUES
    (2, 'Produit App', 'http://localhost:8082', 'Application de gestion des produits')
ON CONFLICT (id) DO NOTHING;

-- Permissions admin sur Vente App
INSERT INTO user_app_permissions (id, user_id, application_id) VALUES (1, 1, 1) ON CONFLICT (id) DO NOTHING;
INSERT INTO user_app_permission_details (permission_id, permission) VALUES (1, 'READ')  ON CONFLICT DO NOTHING;
INSERT INTO user_app_permission_details (permission_id, permission) VALUES (1, 'WRITE') ON CONFLICT DO NOTHING;
INSERT INTO user_app_permission_details (permission_id, permission) VALUES (1, 'DELETE') ON CONFLICT DO NOTHING;

-- Permissions admin sur Produit App
INSERT INTO user_app_permissions (id, user_id, application_id) VALUES (2, 1, 2) ON CONFLICT (id) DO NOTHING;
INSERT INTO user_app_permission_details (permission_id, permission) VALUES (2, 'READ')  ON CONFLICT DO NOTHING;
INSERT INTO user_app_permission_details (permission_id, permission) VALUES (2, 'WRITE') ON CONFLICT DO NOTHING;
INSERT INTO user_app_permission_details (permission_id, permission) VALUES (2, 'DELETE') ON CONFLICT DO NOTHING;

-- Reset sequences
SELECT setval('roles_id_seq', (SELECT MAX(id) FROM roles));
SELECT setval('users_id_seq', (SELECT MAX(id) FROM users));
SELECT setval('applications_id_seq', (SELECT MAX(id) FROM applications));
SELECT setval('user_app_permissions_id_seq', (SELECT MAX(id) FROM user_app_permissions));
