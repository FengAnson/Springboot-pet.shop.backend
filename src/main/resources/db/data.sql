INSERT INTO `psw_user` (user_id, username, password, sex, age, phone, Avatar, email, role_id)
VALUES ('1', 'zhangsan', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 100, 'test_1', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img01.png', 'zhangsan@outlook.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('2', 'lisi', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '女', 200, 'test_2', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img02.png', 'lisi@qq.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('3', 'wangwu', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 300, 'test_3', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img03.png', 'wangwu@qq.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('4', 'fanfei', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '女', 400, 'test_4', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img04.png', 'fanfei@gmail.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('5', 'test', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 20, 'test_5', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img05.png', 'null@gmail.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('6', 'songyifan', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 18, '18867102143', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img06.jpg', 'sanwenyukaochi@gmail.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('7', 'dongqinfei', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 19, '18757949251', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img07.jpg', 'dqf287373@163.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('8', 'chenjiongda', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 20, '17369643357', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img08.jpg', '1759552959@qq.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('9', 'huyuheng', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 21, '18368282853', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img09.jpg', '3077640736@qq.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('10', 'fengyinan', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 22, '15068167610', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img10.jpg', 'fengyinan@qq.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('11', 'pengyanjing', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 23, '19518554698', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img11.jpg', 'pengyanjing@qq.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('12', 'tongyuting', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 24, '13735629254', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img12.jpg', 'tongyuting@qq.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER')),
       ('13', 'wujunwei', '$2a$10$Qx/.5N3GcAYQA3m13lgLJu5ogh1lk/E38kAOl8dggAbj3PVL7l13O', '男', 20, '13175932851', 'https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img13.jpg', 'wujunwei@qq.com', (SELECT role_id FROM `psw_role` WHERE role = 'ROLE_USER'));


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


INSERT INTO `psw_pet` (pet_id, pet_name, description, image, type_id, color, sex, weight, birth_date, sale_status,stream_url)
VALUES
    ('1', '斗牛犬', '英国斗牛犬，肌肉发达，性格温顺，适合家庭饲养。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img01.jpg', 2, '黑白', '雌性', 23, 1726694400000, 1,'http://192.168.224.17/'), -- 2024-09-19
    ('2', '短毛猫', '英国短毛猫，性格安静，独立，毛发短而浓密。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img02.jpg', 1, '蓝色', '雄性', 5, 1727731200000, 1,''), -- 2024-09-30
    ('3', '棉尾兔', '棉尾兔，体型小巧，性格温顺，适合作为宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img03.jpg', 4, '白色', '雌性', 1, 1728595200000, 1,''), -- 2024-10-10
    ('4', '虎皮鹦鹉', '虎皮鹦鹉，聪明活泼，善于模仿声音，适合作为宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img04.jpg', 3, '黄色', '雄性', 0.1, 1729459200000, 1,''), -- 2024-10-21
    ('5', '埃及猫', '埃及猫，优雅高贵，性格独立，毛发光滑。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img05.jpg', 1, '黄棕色', '雌性', 5, 1728595200000, 0,''), -- 2024-10-10
    ('6', '牧羊犬', '德国牧羊犬，聪明忠诚，适应性强，适合作为工作犬或宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img06.jpg', 2, '黑棕', '雄性', 30, 1730323200000, 0,''), -- 2024-11-01
    ('7', '比格犬', '比格犬，活泼好动，嗅觉灵敏，适合作为宠物或工作犬。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img07.jpg', 2, '三色', '雌性', 15, 1731187200000, 0,''), -- 2024-11-11
    ('8', '哈士奇', '西伯利亚哈士奇，精力充沛，性格友好，适合作为宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img08.png', 2, '灰白', '雄性', 25, 1732051200000, 0,''), -- 2024-11-21
    ('9', '布偶猫', '布偶猫，温顺安静，毛发柔软，适合作为家庭宠物。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img09.png', 1, '蓝白', '雌性', 6, 1732915200000, 0,''), -- 2024-12-01
    ('10', '孔雀鱼', '孔雀鱼，色彩艳丽，体型小巧，性情温和，适合水族爱好者饲养。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img10.png', 5, '彩虹色', '雄性', 0.02, 1733779200000, 0,''), -- 2024-12-11
    ('11', '玉米蛇', '玉米蛇，无毒，性格温顺，体色多变，是爬宠爱好者的理想选择。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img11.png', 6, '橙红', '雌性', 0.5, 1734643200000, 0,''), -- 2024-12-21
    ('12', '独角仙', '独角仙，体型强壮，角状突出，活泼好动，适合昆虫爱好者收藏。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img12.png', 7, '黑色', '雄性', 0.05, 1735507200000, 0,''), -- 2024-12-31
    ('13', '罗博罗夫斯基仓鼠', '罗博罗夫斯基仓鼠，体型迷你，动作敏捷，性格活泼，适合小型宠物爱好者。', 'https://psw.sanwenyukaochi.cloudns.org/PetsImage/pet_img13.png', 8, '棕灰', '雌性', 0.03, 1736371200000, 0,''); -- 2025-01-10

INSERT INTO `psw_good` (good_id, good_name, price, stock, description, image)
VALUES
    ('1', '猫粮', '23.00', 30, '优质猫粮，富含多种营养成分，适合各年龄段猫咪食用。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img01.png'),
    ('2', '狗粮', '12.00', 17, '营养均衡的狗粮，含有丰富蛋白质和维生素，有助于狗狗健康成长。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img02.png'),
    ('3', '宠物箱', '10.00', 100, '便携式宠物箱，透气性好，适合宠物出行或短暂寄养使用。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img03.png'),
    ('4', '宠物窝', '150.00', 10, '柔软舒适的宠物窝，采用优质材料制作，给宠物提供温暖的休息空间。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img04.png'),
    ('5', '初级猫砂', '10.00', 30, '经济实惠的猫砂，具有良好的吸水性和除臭效果，适合日常使用。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img05.png'),
    ('6', '中级猫砂', '100.00', 3, '高效凝结猫砂，除臭效果佳，适合有较高洁净需求的家庭使用。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img05.png'),
    ('7', '高级猫砂', '110.00', 3, '顶级无尘猫砂，天然环保，极强的吸附力，确保宠物卫生健康。', 'https://psw.sanwenyukaochi.cloudns.org/GoodsImage/good_img05.png');


INSERT INTO `psw_notice` (notice_id, notice_title, notice_content, created_at, create_by)
VALUES
    (1, '系统功能升级通知','为提升宠物家长体验，我们将于3月15日凌晨1:00-3:00进行系统升级。本次升级将新增宠物健康档案云端同步功能，支持与合作宠物医院（如萌爪宠物医疗中心）数据直连。升级期间订单查询功能暂不可用，建议提前下载电子免疫证明等重要文件。升级后首次登录可领取价值50元的宠物体检抵扣券。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin')),
    (2, '春季宠物健康季活动','即日起至4月30日，凡购买宠物主粮满399元，即可免费获得专业宠物医生在线问诊服务（价值80元）。活动期间预约合作宠物医院绝育手术，可额外获赠豪华宠物护理套装（含宠物指甲剪、离子梳、耳部清洁液）。特别提醒：春季是宠物皮肤病高发期，建议定期使用平台新上线的AI皮肤检测功能进行健康筛查。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin')),
    (3, '宠物医疗紧急通道上线','我们已与全市32家24小时宠物急诊医院建立绿色通道，在"紧急求助"板块可一键呼叫最近宠物医院（需提前完成宠物基础信息登记）。现开通会员专属服务：黄金会员可享3次/年免费紧急接送服务，铂金会员额外增加住院期间每日远程视频探视功能。请及时更新宠物疫苗信息以开通服务权限。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin')),
    (4, '宠物食品临期特卖专场','本周特惠：有效期在3个月内的进口宠物食品3折起售（均通过质检安全认证）。包含：渴望六种鱼猫粮（原价580现174）、ZIWI巅峰风干粮（原价398现119）。购买临期商品可叠加使用"宠物健康积分"，每100积分可抵扣10元。特别说明：所有临期商品支持扫码查验海关溯源信息，并赠送宠物喂食量智能计算器使用权限。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin')),
    (5, '宠物身份芯片植入服务','4月1日起，平台联合认证宠物医院推出电子身份证办理服务：① 专业兽医植入ISO标准芯片（原价300元，平台补贴后仅99元）② 获得全国通用的宠物电子身份证 ③ 开通走失找回保险服务（最高赔付5000元寻宠费用）。现在预约还可免费获得年度疫苗提醒服务和宠物定位项圈租赁优惠。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin')),
    (6, '宠物寄养服务标准升级','根据新制定的《萌宠寄养服务规范》，所有合作寄养机构必须满足：① 每日3次环境消毒记录 ② 配备持证宠物营养师 ③ 24小时监控开放 ④ 每日两次遛狗视频反馈。即日起预订五一假期寄养服务可享早鸟价8折优惠，并使用"云监工"功能实时查看爱宠状态。春节寄养老用户额外赠送宠物SPA体验券。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin')),
    (7, '宠物智能用品上新','最新接入智能生态产品：① PetWant自动喂食器（支持处方粮分装和用药提醒）② Furbo宠物相机（带紧急吠叫警报功能）③ 小佩智能冷暖窝（手机控温+用电安全监测）。新品首周购买享免息分期（3/6/12期可选），老用户以旧换新最高抵300元。所有智能设备数据将同步至宠物健康档案。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin')),
    (8, '宠物保险重要更新','2024年度"爱宠无忧"保险计划升级：① 基础版新增3次免费洁牙服务 ② 尊享版包含恶性肿瘤专项保障 ③ 所有保单用户可享合作医院挂号优先通道。特别提示：4月30日前为宠物投保可参与"健康打卡"活动，连续30天上传喂养记录即可获赠驱虫药套装。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin')),
    (9, '宠物领养审核流程优化','新上线的智能领养审核系统：① AI面试功能自动评估领养人条件 ② 区块链存证领养协议 ③ 领养后3个月定期回访提醒。通过平台成功领养的用户可获赠：首年免费宠物医保（涵盖传染病治疗）、宠物训练视频课程、以及价值200元的新手大礼包（含食盆、牵引绳、宠物湿巾等）。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin')),
    (10, '宠物主题线下体验店开幕','旗舰店地址：XX路888号萌宠天地，特色服务包含：① 宠物行为矫正训练区 ② AR虚拟换装试衣间 ③ 鲜食厨房体验区 ④ 紧急医疗处置室。开业期间（5.1-5.7）每日前50名顾客可带宠物免费享受：基础体检、皮毛护理、爪部修剪服务。店内智能购物车支持宠物身份识别自动推荐商品。',1732915200000, (SELECT user_id FROM `psw_user` where username = 'admin'));

INSERT INTO `psw_comment` (comment_id, pet_id, user_id, comment, created_at)
VALUES
    ('1', 1, 6, '这只狗狗非常活泼，喜欢和大家互动！', 1732915200000),
    ('2', 1, 8, '我家也养了一只，超级聪明！', 1732915200000),
    ('3', 2, 9, '这只猫咪看起来很优雅，喜欢安静的地方。', 1732915200000),
    ('4', 2, 1, '猫咪非常粘人，很适合家庭养。', 1732915200000),
    ('5', 1, 2, '这只狗狗的毛很漂亮，真是太可爱了！', 1732915200000),
    ('6', 3, 3, '这只兔子真的很温顺，喜欢被摸！', 1732915200000),
    ('7', 3, 7, '兔子的耳朵超级长，好可爱！', 1732915200000),
    ('8', 3, 5, '兔子的毛很软，非常适合小孩子陪伴。', 1732915200000),
    ('9', 3, 6, '这只兔子虽然有点害羞，但非常友善。', 1732915200000);


INSERT INTO `psw_forum` (forum_id, forum_title, forum_content, create_by, forum_image, created_at)
VALUES
    ('1', '狗狗耳朵卡棉花', '狗狗耳朵卡棉花太深了以至于自己实在拿不出来，带到宠物医院是王医生帮狗狗拿出来的，因为狗狗太抗拒打了点麻醉，完成后王医生还耐心讲解怎么科学养狗，问了之前有什么不正常的情况，判断出我家狗狗胃不太好，建议少吃肉！总体来说很不错，医院环境很好，助理小哥也很温柔负责！', 1, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img01.jpg', 1732915200000),
    ('2', '买狗经历', '真的可以说是这家店的忠实粉丝了，狗狗在这儿买，非常健康，现在三岁了，这三年一直在这里做的美容服务，驱虫和疫苗也都是在这里做的。 有一次吃坏了，半夜急诊，医生也非常有耐心。总之在这边就是非常安心', 2, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img02.jpg', 1732915200000),
    ('3', '狗狗得了皮肤病怎么办', '口服欣宠克，一月一次。面积小的蠕形螨感染可以吃驱虫药。面积大的蠕形螨感染，除了欣宠克杀虫，还要配合使用速诺等抗生素去处理皮肤溃烂带来的细菌感染，或用诗华多可素/康泰乐洗浴治疗细菌感染。', 3, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img03.jpg', 1732915200000),
    ('4', '宠物营养补充', '宠物的营养非常重要，尤其是小型犬，经常有缺乏某些营养的情况。建议主人们给宠物搭配一些高质量的营养补充剂，尤其是Omega-3和维生素E，可以有效促进宠物的健康。', 4, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img04.jpg', 1732915200000),
    ('5', '如何挑选健康宠物', '挑选健康的宠物非常重要，首先需要注意的是宠物的眼睛要清亮，毛发是否顺滑且没有脱落，耳朵要干净，没有异味。可以请店主提供宠物的健康证明以及疫苗接种记录。', 5, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img05.jpg', 1732915200000),
    ('6', '如何判断宠物是否有过敏症状', '宠物过敏症状可能包括皮肤瘙痒、掉毛、频繁打喷嚏等。尤其是季节交替时，宠物可能更容易出现过敏反应。如果发现宠物表现出这些症状，建议带它去兽医那里做过敏源测试，以便得到准确的诊断。', 6, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img06.jpg', 1732915200000),
    ('7', '如何训练宠物听从指令', '训练宠物听从指令首先要有耐心和正确的训练方法。使用积极强化训练法，比如奖励宠物做对动作，逐渐让它形成条件反射。常见的基本指令如“坐下”，“来”等，可以通过反复练习和奖励建立良好的行为习惯。', 7, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img07.jpg', 1732915200000),
    ('8', '如何选择宠物食品', '为宠物选择食品时，最好选择高质量的品牌，特别是成分清晰、无添加的天然食品。每种宠物的饮食需求不同，要根据其年龄、体型和健康状况选择合适的食物。宠物的饮食中应含有足够的蛋白质、维生素和矿物质。', 8, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img08.jpg', 1732915200000),
    ('9', '宠物日常护理小贴士', '宠物日常护理包括保持清洁、定期洗澡、修剪指甲、刷牙等。除了这些，定期检查宠物的耳朵、眼睛和皮肤是否有异常，也是非常重要的。这样可以预防宠物健康问题的发生。', 9, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img09.jpg', 1732915200000),
    ('10', '如何缓解宠物的分离焦虑', '宠物的分离焦虑常表现为不停叫、破坏家具等行为。为缓解这一问题，主人可以通过逐渐延长离开宠物的时间、提供安全感和玩具等方式，帮助宠物适应主人外出的情况。', 10, 'https://psw.sanwenyukaochi.cloudns.org/ForumsImage/forum_img10.jpg', 1732915200000);

INSERT INTO psw_pet_order (pet_order_id, user_id, pet_id, created_at, shipping_status)
VALUES
    (1,1,1,1732915200000,0),
    (2,2,2,1732915200000,0),
    (3,3,3,1732915200000,0),
    (4,4,4,1732915200000,0);

INSERT INTO `psw_good_order` (good_order_id, user_id, good_id, created_at, total_price, count, shipping_status)
VALUES
    (1, 1, 7, 1732915200000, '30.00', 3, 0),
    (2, 2, 6, 1732915200000, '24.00', 2, 0),
    (3, 3, 5, 1732915200000, '30.00', 3, 0),
    (4, 4, 4, 1732915200000, '24.00', 2, 0),
    (5, 1, 3, 1732915200000, '30.00', 3, 0),
    (6, 5, 3, 1732915200000, '24.00', 2, 0),
    (7, 1, 3, 1732915200000, '30.00', 3, 0),
    (8, 6, 2, 1732915200000, '24.00', 2, 0),
    (9, 1, 3, 1732915200000, '30.00', 3, 0);

# INSERT INTO psw_health_record (health_record_id, pet_id, records)
# VALUES (1,1,'[{"timestamp": 1713283200000,"temperature": 38.1,"status": "healthy"},{"timestamp": 1713369600000,"temperature": 39.0,"status": "fever"}]');
