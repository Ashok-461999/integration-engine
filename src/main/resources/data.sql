
INSERT INTO integration_config
(app_name, base_url, users_endpoint, http_method, auth_token, users_array_path)
VALUES
(
  'calendly',
  'https://api.calendly.com',
  '/users',
  'GET',
  'Bearer ${CALENDLY_TOKEN}',
  'collection'
);

INSERT INTO field_mapping (app_name, source_field, target_field) VALUES
('calendly', 'resource.email', 'email'),
('calendly', 'resource.name', 'fullName'),
('calendly', 'resource.uri', 'userId');
