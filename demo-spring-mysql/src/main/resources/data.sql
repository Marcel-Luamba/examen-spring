-- Donnees de demonstration.
-- Grace a INSERT IGNORE + contraintes d'unicite (username, email, name,
-- (title, user_id)), ce script peut etre execute plusieurs fois sans
-- creer de doublons.

INSERT IGNORE INTO users (id, username, email) VALUES
  (1, 'alice', 'alice@example.com'),
  (2, 'bob', 'bob@example.com');

INSERT IGNORE INTO categories (id, name) VALUES
  (1, 'Travail'),
  (2, 'Personnel'),
  (3, 'Courses');

INSERT IGNORE INTO tasks (title, done, user_id, category_id) VALUES
  ('Preparer la presentation client', false, 1, 1),
  ('Reviser le rapport mensuel', true, 1, 1),
  ('Acheter du lait', false, 2, 3),
  ('Faire du sport', false, 2, 2);
