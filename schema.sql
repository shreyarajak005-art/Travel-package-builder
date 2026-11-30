CREATE DATABASE IF NOT EXISTS travel_booking
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE travel_booking;

CREATE TABLE users (
  user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  full_name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password_hash VARCHAR(100) NOT NULL,
  role ENUM('CUSTOMER','ADMIN') NOT NULL DEFAULT 'CUSTOMER',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE travel_packages (
  package_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(160) NOT NULL,
  destination VARCHAR(120) NOT NULL,
  description TEXT NOT NULL,
  duration_days INT NOT NULL,
  price DECIMAL(10,2) NOT NULL,
  image_url VARCHAR(500),
  max_people INT NOT NULL DEFAULT 20,
  available_seats INT NOT NULL DEFAULT 20,
  active BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE package_itinerary (
  itinerary_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  package_id BIGINT NOT NULL,
  day_number INT NOT NULL,
  title VARCHAR(160) NOT NULL,
  description TEXT NOT NULL,
  FOREIGN KEY (package_id) REFERENCES travel_packages(package_id)
    ON DELETE CASCADE
);

CREATE TABLE bookings (
  booking_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  package_id BIGINT NOT NULL,
  booking_date DATE NOT NULL,
  travel_date DATE NOT NULL,
  travelers INT NOT NULL,
  total_amount DECIMAL(10,2) NOT NULL,
  status ENUM('PENDING','CONFIRMED','CANCELLED','COMPLETED')
    NOT NULL DEFAULT 'CONFIRMED',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(user_id),
  FOREIGN KEY (package_id) REFERENCES travel_packages(package_id)
);

CREATE INDEX idx_packages_destination ON travel_packages(destination);
CREATE INDEX idx_bookings_user ON bookings(user_id);
CREATE INDEX idx_bookings_status ON bookings(status);

INSERT INTO travel_packages
(title,destination,description,duration_days,price,image_url,max_people,available_seats)
VALUES
('Goa Beach Escape','Goa','Relax on famous beaches, explore local markets and enjoy a sunset cruise.',4,12999,
'https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?auto=format&fit=crop&w=1200&q=80',20,20),
('Manali Mountain Adventure','Manali','A refreshing Himalayan trip with valleys, cafés, sightseeing and adventure activities.',5,15999,
'https://images.unsplash.com/photo-1626621341517-bbf3d9990a23?auto=format&fit=crop&w=1200&q=80',20,20),
('Kerala Backwater Retreat','Kerala','Discover tranquil backwaters, lush landscapes and authentic Kerala cuisine.',5,18999,
'https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1200&q=80',15,15),
('Rajasthan Heritage Tour','Rajasthan','Experience forts, palaces, colourful markets and traditional culture.',6,22999,
'https://images.unsplash.com/photo-1477587458883-47145ed94245?auto=format&fit=crop&w=1200&q=80',20,20);

INSERT INTO package_itinerary(package_id,day_number,title,description) VALUES
(1,1,'Arrival & Beach Evening','Hotel check-in followed by a relaxed beach evening.'),
(1,2,'North Goa Explorer','Visit beaches, forts and local markets.'),
(1,3,'South Goa & Cruise','Explore South Goa and enjoy a sunset cruise.'),
(1,4,'Departure','Breakfast and departure.'),
(2,1,'Arrival in Manali','Check-in and explore Mall Road.'),
(2,2,'Solang Valley','Mountain views and optional adventure activities.'),
(2,3,'Old Manali','Cafés, local shopping and cultural sightseeing.'),
(2,4,'Rohtang Region','Scenic mountain excursion subject to conditions.'),
(2,5,'Departure','Breakfast and checkout.'),
(3,1,'Arrival','Check-in and leisure time.'),
(3,2,'Alleppey Backwaters','Houseboat and backwater experience.'),
(3,3,'Kumarakom','Nature and village sightseeing.'),
(3,4,'Local Flavours','Cuisine and cultural experiences.'),
(3,5,'Departure','Breakfast and checkout.'),
(4,1,'Jaipur Arrival','City introduction and hotel check-in.'),
(4,2,'Amber Fort','Fort and heritage sightseeing.'),
(4,3,'City Palace','Explore Jaipur heritage landmarks.'),
(4,4,'Jodhpur','Transfer and blue-city sightseeing.'),
(4,5,'Udaipur','Lakeside heritage experience.'),
(4,6,'Departure','Breakfast and departure.');
