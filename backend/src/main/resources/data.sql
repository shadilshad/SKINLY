-- Skin Types
INSERT INTO skin_type (id, name, description) VALUES
(1, 'oily', 'Oily skin produces excess sebum, leading to shine and enlarged pores.'),
(2, 'dry', 'Dry skin lacks moisture, feels tight, and may flake.'),
(3, 'combination', 'Combination skin has both oily and dry areas, typically oily T-zone.'),
(4, 'sensitive', 'Sensitive skin is prone to redness, irritation, and reactions.');

-- Questions
INSERT INTO question (id, question_text, order_index) VALUES
(1, 'How does your skin feel after washing?', 1),
(2, 'How often do you get breakouts?', 2);

-- Answers (each answer maps to a skin type)
INSERT INTO answer (id, question_id, answer_text, skin_type_id) VALUES
(1, 1, 'Tight and dry', 2),
(2, 1, 'Shiny and greasy', 1),
(3, 1, 'Comfortable, not tight', 3),
(4, 1, 'Irritated or red', 4),
(5, 2, 'Rarely', 2),
(6, 2, 'Frequently', 1),
(7, 2, 'Occasionally on T-zone', 3),
(8, 2, 'React to products', 4);

-- Routine Steps (default per skin type)
INSERT INTO routine_step (id, skin_type_id, step_description, time_of_day, step_order) VALUES
-- Oily
(1, 1, 'Cleanse with foaming cleanser', 'MORNING', 1),
(2, 1, 'Apply oil-free moisturizer', 'MORNING', 2),
(3, 1, 'Use SPF 30+ sunscreen', 'MORNING', 3),
(4, 1, 'Double cleanse with oil cleanser', 'EVENING', 1),
(5, 1, 'Apply salicylic acid serum', 'EVENING', 2),
(6, 1, 'Use lightweight night cream', 'EVENING', 3),
-- Dry
(7, 2, 'Cleanse with cream cleanser', 'MORNING', 1),
(8, 2, 'Apply hydrating toner', 'MORNING', 2),
(9, 2, 'Use rich moisturizer with SPF', 'MORNING', 3),
(10, 2, 'Cleanse with gentle milk cleanser', 'EVENING', 1),
(11, 2, 'Apply hyaluronic acid serum', 'EVENING', 2),
(12, 2, 'Use nourishing night cream', 'EVENING', 3),
-- Combination
(13, 3, 'Cleanse with gentle gel cleanser', 'MORNING', 1),
(14, 3, 'Apply balancing toner', 'MORNING', 2),
(15, 3, 'Use lightweight moisturizer with SPF', 'MORNING', 3),
(16, 3, 'Double cleanse', 'EVENING', 1),
(17, 3, 'Apply niacinamide serum', 'EVENING', 2),
(18, 3, 'Use gel-based night cream', 'EVENING', 3),
-- Sensitive
(19, 4, 'Cleanse with soothing micellar water', 'MORNING', 1),
(20, 4, 'Apply calming toner', 'MORNING', 2),
(21, 4, 'Use fragrance-free moisturizer with SPF', 'MORNING', 3),
(22, 4, 'Cleanse with gentle cleanser', 'EVENING', 1),
(23, 4, 'Apply soothing serum (e.g., centella)', 'EVENING', 2),
(24, 4, 'Use barrier-repair night cream', 'EVENING', 3);

-- Products (example)
INSERT INTO product (id, name, category, time_of_day, skin_type_id) VALUES
(1, 'Foaming Cleanser', 'cleanser', 'MORNING', 1),
(2, 'Oil Cleanser', 'cleanser', 'EVENING', 1),
(3, 'Salicylic Acid Serum', 'serum', 'EVENING', 1),
(4, 'Oil-Free Moisturizer', 'moisturizer', 'MORNING', 1),
(5, 'Cream Cleanser', 'cleanser', 'BOTH', 2),
(6, 'Hyaluronic Acid Serum', 'serum', 'EVENING', 2),
(7, 'Rich Moisturizer', 'moisturizer', 'BOTH', 2),
(8, 'Gentle Gel Cleanser', 'cleanser', 'BOTH', 3),
(9, 'Niacinamide Serum', 'serum', 'EVENING', 3),
(10, 'Lightweight Moisturizer', 'moisturizer', 'MORNING', 3),
(11, 'Micellar Water', 'cleanser', 'MORNING', 4),
(12, 'Soothing Serum', 'serum', 'EVENING', 4),
(13, 'Fragrance-Free Moisturizer', 'moisturizer', 'BOTH', 4),
(14, 'SPF 30 Sunscreen', 'sunscreen', 'MORNING', null); -- for all types

-- Diet Tips
INSERT INTO diet_tip (id, skin_type_id, tip) VALUES
(1, 1, 'Eat foods rich in omega-3 (salmon, walnuts)'),
(2, 1, 'Avoid greasy and sugary foods'),
(3, 1, 'Drink plenty of water'),
(4, 2, 'Include healthy fats (avocado, olive oil)'),
(5, 2, 'Stay hydrated'),
(6, 2, 'Eat foods high in vitamin E'),
(7, 3, 'Balance your diet with lean proteins and veggies'),
(8, 3, 'Avoid spicy foods that may trigger breakouts'),
(9, 3, 'Drink green tea for antioxidants'),
(10, 4, 'Avoid common allergens like dairy and gluten'),
(11, 4, 'Eat anti-inflammatory foods (turmeric, ginger)'),
(12, 4, 'Keep a food diary to identify triggers');