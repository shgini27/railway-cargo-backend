INSERT INTO users(id, user_id, activation_code, active, email, encrypted_password, first_name, last_name, created_at, updated_at, deleted_at) VALUES
  (1, '31a273b6-12e9-4d26-b9f7-5ce930b244a1', '', TRUE, 'admin@railway.com', '$2y$10$yS2K0/4VAwMIxzh5tc5umuhZO2oP7eDWbZXjprHUEq404FMqhY5pW', 'Admin', 'Track', '2020-11-12 12:06:53', '2020-11-12 12:06:53', NULL),
  (2, '75l981g5-86t5-5d98-n4k0-0ik820b896o9', '', TRUE, 'user@railway.com', '$2y$10$Ap/CwDGS7aVbk9/ashY6Ge/0p46Oig87Cn9QVTeA/50SMMUVtOelO', 'User', 'Track', '2020-11-12 12:06:53', '2020-11-12 12:06:53', NULL);

INSERT INTO user_role(user_id, roles) VALUES
  (1, 'ROLE_ADMIN'),
  (2, 'ROLE_USER');