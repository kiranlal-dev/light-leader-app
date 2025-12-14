INSERT INTO LEADER_PROFILE (name, bio, role, area_of_work, theme_config, created_at) VALUES
('Kiran Lal', 'Seasoned public servant and leader focusing on community development and policy reform. Known for having an inclusive leadership style.', 'Political Leader', 'Community Development', '{"primaryColor":"#004d99","font":"Inter"}', CURRENT_TIMESTAMP);

INSERT INTO AWARD (leader_id, title, category, award_date, description) VALUES
(1, 'Community Excellence Award', 'Public Service', '2020-11-15', 'Awarded for outstanding service to community development.'),
(1, 'Innovator Award', 'Policy', '2021-06-27', 'Recognized for innovative policy programs.');

INSERT INTO SCHEME (leader_id, title, status, kpis, start_date, end_date, description, cover_image_url) VALUES
(1, 'Rural Empowerment Program', 'ACTIVE', '{"beneficiaries":2000,"goal":"improve livelihoods"}', '2021-01-01', '2023-12-31', 'A program focused on skill development and micro-grants.', NULL),
(1, 'Education Outreach', 'PLANNED', '{"schools":100}', '2024-04-01', '2026-04-01', 'Plan to upgrade school infrastructure and digital learning.', NULL);

INSERT INTO FOLLOWER (leader_id, user_id, locale, notification_prefs, joined_at) VALUES
(1, 'user-1@example.com', 'en-US', '{"newsletter":true}', CURRENT_TIMESTAMP),
(1, 'user-2@example.com', 'en-IN', '{"newsletter":false}', CURRENT_TIMESTAMP);

INSERT INTO MESSAGE (leader_id, user_id, content, status, created_at) VALUES
(1, 'user-1@example.com', 'Thank you for your service!', 'APPROVED', CURRENT_TIMESTAMP),
(1, 'user-3@example.com', 'Can you address local infrastructure?', 'PENDING', CURRENT_TIMESTAMP);

