-- Inserting Users

-- Inserting Cards for User 1 (johndoe)
INSERT INTO Card (ATTACK, DEFENCE, ENERGY, HP, ID, PRICE, USER_ID, AFFINITY, DESCRIPTION, FAMILY, IMG_URL, NAME, SMALL_IMG_URL) VALUES
                                                                                                                                    (100, 50, 75, 200, 1, 500, 0, 'Fire', 'A powerful fire card.', 'Dragon', 'http://example.com/img1.jpg', 'Fire Dragon', 'http://example.com/small_img1.jpg'),
                                                                                                                                    (90, 60, 80, 180, 2, 450, 0, 'Water', 'A swift water card.', 'Serpent', 'http://example.com/img2.jpg', 'Water Serpent', 'http://example.com/small_img2.jpg'),
                                                                                                                                    (85, 65, 70, 190, 3, 470, 0, 'Earth', 'A sturdy earth card.', 'Golem', 'http://example.com/img3.jpg', 'Earth Golem', 'http://example.com/small_img3.jpg'),
                                                                                                                                    (110, 40, 90, 210, 4, 520, 0, 'Air', 'A nimble air card.', 'Eagle', 'http://example.com/img4.jpg', 'Air Eagle', 'http://example.com/small_img4.jpg'),
                                                                                                                                    (95, 55, 85, 205, 5, 510, 0, 'Fire', 'A fierce fire card.', 'Phoenix', 'http://example.com/img5.jpg', 'Fire Phoenix', 'http://example.com/small_img5.jpg'),
                                                                                                                                    (105, 45, 65, 195, 6, 480, 0, 'Water', 'A powerful water card.', 'Shark', 'http://example.com/img6.jpg', 'Water Shark', 'http://example.com/small_img6.jpg'),
                                                                                                                                    (88, 68, 78, 202, 7, 495, 0, 'Earth', 'A solid earth card.', 'Titan', 'http://example.com/img7.jpg', 'Earth Titan', 'http://example.com/small_img7.jpg'),
                                                                                                                                    (115, 35, 88, 215, 8, 530, 0, 'Air', 'A swift air card.', 'Hawk', 'http://example.com/img8.jpg', 'Air Hawk', 'http://example.com/small_img8.jpg'),
                                                                                                                                    (93, 57, 83, 200, 9, 505, 0, 'Fire', 'A flaming fire card.', 'Dragonet', 'http://example.com/img9.jpg', 'Fire Dragonet', 'http://example.com/small_img9.jpg'),
                                                                                                                                    (97, 53, 77, 198, 10, 490, 0, 'Water', 'A fierce water card.', 'Whale', 'http://example.com/img10.jpg', 'Water Whale', 'http://example.com/small_img10.jpg');

-- Inserting Cards for User 2 (janedoe)
INSERT INTO Card (ATTACK, DEFENCE, ENERGY, HP, ID, PRICE, USER_ID, AFFINITY, DESCRIPTION, FAMILY, IMG_URL, NAME, SMALL_IMG_URL) VALUES
                                                                                                                                    (101, 49, 76, 201, 11, 501, 2, 'Fire', 'A blazing fire card.', 'Salamander', 'http://example.com/img11.jpg', 'Fire Salamander', 'http://example.com/small_img11.jpg'),
                                                                                                                                    (91, 61, 81, 181, 12, 451, 2, 'Water', 'A calm water card.', 'Nymph', 'http://example.com/img12.jpg', 'Water Nymph', 'http://example.com/small_img12.jpg'),
                                                                                                                                    (86, 66, 71, 191, 13, 471, 2, 'Earth', 'A strong earth card.', 'Giant', 'http://example.com/img13.jpg', 'Earth Giant', 'http://example.com/small_img13.jpg'),
                                                                                                                                    (111, 39, 91, 211, 14, 521, 2, 'Air', 'A quick air card.', 'Falcon', 'http://example.com/img14.jpg', 'Air Falcon', 'http://example.com/small_img14.jpg'),
                                                                                                                                    (96, 56, 86, 206, 15, 511, 2, 'Fire', 'A fiery fire card.', 'Dragonfly', 'http://example.com/img15.jpg', 'Fire Dragonfly', 'http://example.com/small_img15.jpg'),
                                                                                                                                    (106, 44, 66, 196, 16, 481, 2, 'Water', 'A strong water card.', 'Dolphin', 'http://example.com/img16.jpg', 'Water Dolphin', 'http://example.com/small_img16.jpg'),
                                                                                                                                    (89, 69, 79, 203, 17, 496, 2, 'Earth', 'A mighty earth card.', 'Mountain', 'http://example.com/img17.jpg', 'Earth Mountain', 'http://example.com/small_img17.jpg'),
                                                                                                                                    (116, 34, 89, 216, 18, 531, 2, 'Air', 'A soaring air card.', 'Albatross', 'http://example.com/img18.jpg', 'Air Albatross', 'http://example.com/small_img18.jpg'),
                                                                                                                                    (94, 58, 84, 201, 19, 506, 2, 'Fire', 'A scorching fire card.', 'Inferno', 'http://example.com/img19.jpg', 'Fire Inferno', 'http://example.com/small_img19.jpg'),
                                                                                                                                    (98, 52, 78, 199, 20, 491, 2, 'Water', 'A serene water card.', 'Kraken', 'http://example.com/img20.jpg', 'Water Kraken', 'http://example.com/small_img20.jpg');

-- Inserting Cards for User 3 (alicesmith)
INSERT INTO Card (ATTACK, DEFENCE, ENERGY, HP, ID, PRICE, USER_ID, AFFINITY, DESCRIPTION, FAMILY, IMG_URL, NAME, SMALL_IMG_URL) VALUES
(102, 48, 74, 202, 21, 502, 3, 'Fire', 'A burning fire card.', 'Ember', 'http://example.com/img21.jpg', 'Fire Ember', 'http://example.com/small_img21.jpg'),
(92, 62, 82, 182, 22, 452, 3, 'Water', 'A cool water card.', 'Mermaid', 'http://example.com/img22.jpg', 'Water Mermaid', 'http://example.com/small_img22.jpg'),
(87, 67, 72, 192, 23, 472, 3, 'Earth', 'A tough earth card.', 'Colossus', 'http://example.com/img23.jpg', 'Earth Colossus', 'http://example.com/small_img23.jpg'),
(112, 38, 92, 212, 24, 522, 3, 'Air', 'A swift air card.', 'Owl', 'http://example.com/img24.jpg', 'Air Owl', 'http://example.com/small_img24.jpg'),
(97, 57, 87, 207, 25, 512, 3, 'Fire', 'A fierce fire card.', 'Blaze', 'http://example.com/img25.jpg', 'Fire Blaze', 'http://example.com/small_img25.jpg'),
(107, 43, 67, 197, 26, 482, 3, 'Water', 'A flowing water card.', 'Wave', 'http://example.com/img26.jpg', 'Water Wave', 'http://example.com/small_img26.jpg'),
(90, 70, 80, 204, 27, 497, 3, 'Earth', 'A sturdy earth card.', 'Rock', 'http://example.com/img27.jpg', 'Earth Rock', 'http://example.com/small_img27.jpg'),
(117, 33, 90, 217, 28, 532, 3, 'Air', 'A gliding air card.', 'Wind', 'http://example.com/img28.jpg', 'Air Wind', 'http://example.com/small_img28.jpg'),
(95, 59, 85, 202, 29, 507, 3, 'Fire', 'A hot fire card.', 'Flame', 'http://example.com/img29.jpg', 'Fire Flame', 'http://example.com/small_img29.jpg'),
(99, 51, 79, 200, 30, 492, 3, 'Water', 'A calm water card.', 'River', 'http://example.com/img30.jpg', 'Water River', 'http://example.com/small_img30.jpg');

-- Inserting Cards and associating them with users
-- Assuming user_id 1 is for 'johndoe' and user_id 2 is for 'janedoe'
-- Inserting into USERS_CARD_LIST
-- Assuming user_id 1 has cards with ids 1-10, user_id 2 has cards with ids 11-20, and user_id 3 has cards with ids 21-30
