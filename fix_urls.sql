-- 修复 localhost:8080 格式的旧URL
UPDATE goods SET images = REPLACE(images, 'http://localhost:8080', '') WHERE images LIKE '%localhost:8080%';
UPDATE goods SET images = REPLACE(images, 'http://127.0.0.1:8080', '') WHERE images LIKE '%127.0.0.1:8080%';
UPDATE post SET images = REPLACE(images, 'http://localhost:8080', '') WHERE images LIKE '%localhost:8080%';
UPDATE post SET images = REPLACE(images, 'http://127.0.0.1:8080', '') WHERE images LIKE '%127.0.0.1:8080%';
UPDATE study_resource SET images = REPLACE(images, 'http://localhost:8080', '') WHERE images LIKE '%localhost:8080%';
UPDATE orders SET goods_image = REPLACE(goods_image, 'http://localhost:8080', '') WHERE goods_image LIKE '%localhost:8080%';

-- 修复 MinIO URL
UPDATE goods SET images = REPLACE(images, 'http://127.0.0.1:9000/campus-second-hand-trading/', '/api/file/') WHERE images LIKE '%127.0.0.1:9000%';
UPDATE goods SET images = REPLACE(images, 'http://localhost:9000/campus-second-hand-trading/', '/api/file/') WHERE images LIKE '%localhost:9000%';
UPDATE goods SET images = REPLACE(images, 'http://39.104.19.172:9000/campus-second-hand-trading/', '/api/file/') WHERE images LIKE '%39.104.19.172:9000%';
UPDATE post SET images = REPLACE(images, 'http://127.0.0.1:9000/campus-second-hand-trading/', '/api/file/') WHERE images LIKE '%127.0.0.1:9000%';
UPDATE study_resource SET images = REPLACE(images, 'http://127.0.0.1:9000/campus-second-hand-trading/', '/api/file/') WHERE images LIKE '%127.0.0.1:9000%';
UPDATE banner SET image_url = REPLACE(image_url, 'http://127.0.0.1:9000/campus-second-hand-trading/', '/api/file/') WHERE image_url LIKE '%127.0.0.1:9000%';
UPDATE user SET avatar = REPLACE(avatar, 'http://127.0.0.1:9000/campus-second-hand-trading/', '/api/file/') WHERE avatar LIKE '%127.0.0.1:9000%';
UPDATE orders SET goods_image = REPLACE(goods_image, 'http://127.0.0.1:9000/campus-second-hand-trading/', '/api/file/') WHERE goods_image LIKE '%127.0.0.1:9000%';

-- 修复小程序上传的ngrok格式URL（去除ngrok前缀和查询参数）
UPDATE goods SET images = REPLACE(images, 'https://preschool-moving-doorman.ngrok-free.dev', '') WHERE images LIKE '%ngrok%';
UPDATE post SET images = REPLACE(images, 'https://preschool-moving-doorman.ngrok-free.dev', '') WHERE images LIKE '%ngrok%';
UPDATE study_resource SET images = REPLACE(images, 'https://preschool-moving-doorman.ngrok-free.dev', '') WHERE images LIKE '%ngrok%';
UPDATE user SET avatar = REPLACE(avatar, 'https://preschool-moving-doorman.ngrok-free.dev', '') WHERE avatar LIKE '%ngrok%';

-- 去除URL中的ngrok-skip-browser-warning查询参数
UPDATE goods SET images = REPLACE(images, '?ngrok-skip-browser-warning=true', '') WHERE images LIKE '%ngrok-skip-browser-warning%';
UPDATE goods SET images = REPLACE(images, '&ngrok-skip-browser-warning=true', '') WHERE images LIKE '%ngrok-skip-browser-warning%';
UPDATE post SET images = REPLACE(images, '?ngrok-skip-browser-warning=true', '') WHERE images LIKE '%ngrok-skip-browser-warning%';
UPDATE post SET images = REPLACE(images, '&ngrok-skip-browser-warning=true', '') WHERE images LIKE '%ngrok-skip-browser-warning%';
UPDATE study_resource SET images = REPLACE(images, '?ngrok-skip-browser-warning=true', '') WHERE images LIKE '%ngrok-skip-browser-warning%';
UPDATE user SET avatar = REPLACE(avatar, '?ngrok-skip-browser-warning=true', '') WHERE avatar LIKE '%ngrok-skip-browser-warning%';
