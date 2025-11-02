-- ユーザーテーブル作成
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'ID', -- ID (自動生成される一意の識別子)
    name VARCHAR(100) NOT NULL COMMENT 'ユーザー名', -- ユーザー名
    email VARCHAR(255) NOT NULL UNIQUE COMMENT 'メールアドレス', -- メールアドレス
    password VARCHAR(255) NOT NULL COMMENT 'パスワード', -- パスワード
    role VARCHAR(100) NOT NULL COMMENT 'ユーザーの役割' -- ユーザーの役割
) COMMENT='ユーザーテーブル';

-- 投稿テーブル作成
CREATE TABLE posts (
    id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'ID', -- ID (自動生成される一意の識別子)
    title VARCHAR(200) NOT NULL COMMENT '投稿タイトル', -- 投稿タイトル
    content TEXT NOT NULL COMMENT '投稿内容', -- 投稿内容
    user_id INT NOT NULL COMMENT '投稿者のユーザーID', -- 投稿者のユーザーID
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '作成日時', -- 作成日時
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新日時', -- 更新日時
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) COMMENT='投稿テーブル';
