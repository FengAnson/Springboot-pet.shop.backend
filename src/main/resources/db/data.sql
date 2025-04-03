INSERT INTO `psw_user` (user_id, username, password, sex, age, phone, avater, email, role_id)
VALUES ('1', 'zhangsan', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 100, 'test_1',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img01.png', 'zhangsan.outlook.com', '1907683631002947584'),
       ('2', 'lisi', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '女', '200', 'test_2',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img02.png', 'lisi@qq.com', '1907683631002947584'),
       ('3', 'wangwu', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '300', 'test_3',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img03.png', 'wangwu@qq.com', '1907683631002947584'),
       ('4', 'fanfei', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '女', '400', 'test_4',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img04.png', 'fanfei@gmail.com', '1907683631002947584'),
       ('5', 'test', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '20', 'test_5',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img05.png', 'null@gmail.com', '1907683631002947584'),
       ('6', 'songyifan', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '18', '18867102143',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img06.jpg', 'sanwenyukaochi@gmail.com', '1907683631002947584'),
       ('7', 'dongqinfei', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '19', '18757949251',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img07.jpg', 'dqf287373@163.com', '1907683631002947584'),
       ('8', 'chenjiongda', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '20', '17369643357',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img08.jpg', '1759552959@qq.com', '1907683631002947584'),
       ('9', 'huyuheng', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '21', '18368282853',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img09.jpg', '3077640736@qq.com', '1907683631002947584'),
       ('10', 'fengyinan', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '22', '15068167610',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img10.jpg', 'fengyinan@qq.com', '1907683631002947584'),
       ('11', 'pengyanjing', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '23', '19518554698',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img11.jpg', 'pengyanjing@qq.com', '1907683631002947584'),
       ('12', 'tongyuting', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '24', '13735629254',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img12.jpg', 'tongyuting@qq.com', '1907683631002947584'),
       ('13', 'wujunwei', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', '20', '13175932851',
        'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img13.jpg', 'wujunwei@qq.com', '1907683631002947584');

INSERT INTO `psw_type` (type_id, type_name, type_feature)
VALUES
    ('1', '猫类', '猫（学名：Felis catus）是哺乳纲食肉目猫科动物，通常被称为家猫或宠物猫，与人类关系密切。猫是一种小型、灵活、警觉的动物，以优雅的动作、敏捷的跳跃能力和对猎物的精准捕捉闻名。'),
    ('2', '犬类', '犬（学名：Canis lupus familiaris），俗称狗，是由狼驯化而来的哺乳纲食肉目犬科动物。作为人类最早驯化的动物之一，狗不仅是忠实的家庭伴侣，还在狩猎、放牧、看护和救援等方面扮演着重要角色。'),
    ('3', '鸟类', '鸟类是脊椎动物中高度进化的一个类群，其特点是具有羽毛、翼和喙。它们遍布全球，适应各种生态环境，从热带雨林到极地冰川，种类繁多，形态各异，包括鸽子、鹦鹉、老鹰、企鹅等。'),
    ('4', '兔类', '兔类是哺乳纲兔形目动物的统称，包括家兔、野兔等。它们以草食为主，具有长长的耳朵、强壮的后腿和快速奔跑的能力。兔类在生态系统中扮演着重要的角色，同时也是人类重要的经济动物。'),
    ('5', '鱼类', '鱼类是脊椎动物中种类最多、分布最广的一个类群，它们生活在水中，通过鳃呼吸，具有鳍和鳞片。鱼类形态多样，包括金鱼、鲤鱼、鲨鱼、鲸鱼等。它们在水域生态系统中扮演着重要的角色，同时也是人类重要的食物来源。'),
    ('6', '蛇类', '蛇类是爬行纲有鳞目蛇亚目动物的统称。它们身体细长，无四肢，通过鳞片在地面上滑行。蛇类具有强大的捕食能力，包括蟒蛇、眼镜蛇、蝮蛇等。它们在生态系统中扮演着重要的角色，同时也是一些文化中的象征。'),
    ('7', '昆虫类', '昆虫类是节肢动物门昆虫纲动物的统称，是地球上种类最多、数量最大的动物类群。它们具有六条腿、翅膀和触角，形态各异，包括蝴蝶、蜜蜂、蚂蚁、甲虫等。昆虫在生态系统中扮演着重要的角色，包括传粉、分解、捕食等。'),
    ('8', '啮齿类', '啮齿类是哺乳纲啮齿目动物的统称，它们具有一对不断生长的门牙，需要通过啃咬来磨损。啮齿类动物种类繁多，包括老鼠、松鼠、兔子、豚鼠等。它们在生态系统中扮演着重要的角色，同时也是一些疾病的传播者。');


INSERT INTO `psw_pet` (pet_id, pet_name, description, image, type_id, color, sex, weight, birth_date, sale_status)
VALUES
    ('1', '斗牛犬', '英国斗牛犬，肌肉发达，性格温顺，适合家庭饲养。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img01.jpg', 2, '黑白', '雌性', 23, 1726694400000, 0), -- 2024-09-19
    ('2', '短毛猫', '英国短毛猫，性格安静，独立，毛发短而浓密。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img02.jpg', 1, '蓝色', '雄性', 5, 1727731200000, 0), -- 2024-09-30
    ('3', '棉尾兔', '棉尾兔，体型小巧，性格温顺，适合作为宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img03.jpg', 4, '白色', '雌性', 1, 1728595200000, 0), -- 2024-10-10
    ('4', '虎皮鹦鹉', '虎皮鹦鹉，聪明活泼，善于模仿声音，适合作为宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img04.jpg', 3, '黄色', '雄性', 0.1, 1729459200000, 0), -- 2024-10-21
    ('5', '埃及猫', '埃及猫，优雅高贵，性格独立，毛发光滑。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img05.jpg', 1, '黄棕色', '雌性', 5, 1728595200000, 0), -- 2024-10-10
    ('6', '牧羊犬', '德国牧羊犬，聪明忠诚，适应性强，适合作为工作犬或宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img06.jpg', 2, '黑棕', '雄性', 30, 1730323200000, 0), -- 2024-11-01
    ('7', '比格犬', '比格犬，活泼好动，嗅觉灵敏，适合作为宠物或工作犬。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img07.jpg', 2, '三色', '雌性', 15, 1731187200000, 0), -- 2024-11-11
    ('8', '哈士奇', '西伯利亚哈士奇，精力充沛，性格友好，适合作为宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img08.png', 2, '灰白', '雄性', 25, 1732051200000, 0), -- 2024-11-21
    ('9', '布偶猫', '布偶猫，温顺安静，毛发柔软，适合作为家庭宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img09.png', 1, '蓝白', '雌性', 6, 1732915200000, 0); -- 2024-12-01

INSERT INTO `psw_good` (good_id, good_name, price, stock, description, image)
VALUES
    ('1', '猫粮', '23.00', 30, '优质猫粮，富含多种营养成分，适合各年龄段猫咪食用。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img01.png'),
    ('2', '狗粮', '12.00', 17, '营养均衡的狗粮，含有丰富蛋白质和维生素，有助于狗狗健康成长。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img02.png'),
    ('3', '宠物箱', '10.00', 100, '便携式宠物箱，透气性好，适合宠物出行或短暂寄养使用。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img03.png'),
    ('4', '宠物窝', '150.00', 10, '柔软舒适的宠物窝，采用优质材料制作，给宠物提供温暖的休息空间。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img04.png'),
    ('5', '初级猫砂', '10.00', 30, '经济实惠的猫砂，具有良好的吸水性和除臭效果，适合日常使用。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img05.png'),
    ('6', '中级猫砂', '100.00', 3, '高效凝结猫砂，除臭效果佳，适合有较高洁净需求的家庭使用。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img05.png'),
    ('7', '高级猫砂', '110.00', 3, '顶级无尘猫砂，天然环保，极强的吸附力，确保宠物卫生健康。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img05.png');

INSERT INTO `psw_notice` (notice_id, title, content, notice_date, user_id)
VALUES
    (1,'系统维护通知', '系统将于今晚12点进行维护，请各位用户提前保存数据，维护时间约为2小时。', 1732915200000,1907683631401406464),
    (2,'促销活动通知', '我们将于3月1日开始举行大促销，折扣高达50%，敬请期待！', 1732915200000,1907683631401406464),
    (3,'假期公告', '春节假期安排：从2月10日至2月17日放假，期间不提供客服支持。', 1732915200000,1907683631401406464),
    (4,'新功能上线', '我们已经上线了全新的评论功能，用户可以在商品下方留言和评分。', 1732915200000,1907683631401406464),
    (5,'客服服务时间调整', '为了提升服务质量，客服服务时间调整为每日9:00至18:00，感谢您的理解。', 1732915200000,1907683631401406464);
