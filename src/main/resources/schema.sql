CREATE TABLE integration_config (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  app_name VARCHAR(50),
  base_url VARCHAR(255),
  users_endpoint VARCHAR(255),
  http_method VARCHAR(10),
  auth_token VARCHAR(500),
  users_array_path VARCHAR(100)
);

CREATE TABLE field_mapping (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  app_name VARCHAR(50),
  source_field VARCHAR(100),
  target_field VARCHAR(100)
);

CREATE TABLE temp_users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  source_system VARCHAR(50),
  user_json CLOB
);
