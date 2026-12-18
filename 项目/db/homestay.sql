-- ============================================================
-- ET 民宿预约系统 数据库初始化脚本
-- 数据库：homestay   字符集：utf8mb4
-- ============================================================
DROP DATABASE IF EXISTS homestay;
CREATE DATABASE homestay DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE homestay;

-- ------------------------------------------------------------
-- 1. 民宿信息表
-- ------------------------------------------------------------
CREATE TABLE homestay (
    id          INT           NOT NULL AUTO_INCREMENT COMMENT '主键',
    name        VARCHAR(120)  NOT NULL COMMENT '民宿名称',
    area        VARCHAR(120)  DEFAULT NULL COMMENT '地标/商圈',
    address     VARCHAR(255)  DEFAULT NULL COMMENT '详细地址',
    star_level  INT           DEFAULT 5 COMMENT '星级',
    score       DECIMAL(2, 1) DEFAULT 5.0 COMMENT '点评评分',
    tag         VARCHAR(255)  DEFAULT NULL COMMENT '标签，逗号分隔',
    pic         VARCHAR(500)  DEFAULT NULL COMMENT '封面图片',
    rooms       INT           DEFAULT 0 COMMENT '民宿总房量',
    introduce   TEXT COMMENT '民宿简介',
    PRIMARY KEY (id)
) COMMENT '民宿信息表';

-- ------------------------------------------------------------
-- 2. 房型表
-- ------------------------------------------------------------
CREATE TABLE room_type (
    id             INT           NOT NULL AUTO_INCREMENT COMMENT '主键',
    hid            INT           NOT NULL COMMENT '所属民宿id',
    name           VARCHAR(60)   NOT NULL COMMENT '房型名称',
    bed            VARCHAR(60)   DEFAULT NULL COMMENT '床型信息',
    people         INT           DEFAULT 2 COMMENT '可住人数',
    smoke          TINYINT       DEFAULT 0 COMMENT '是否可吸烟 0-禁烟 1-可吸烟',
    rooms          INT           DEFAULT 0 COMMENT '该房型房量',
    present_price  DECIMAL(10, 2) DEFAULT NULL COMMENT '现价',
    original_price DECIMAL(10, 2) DEFAULT NULL COMMENT '原价',
    breakfast      TINYINT       DEFAULT 0 COMMENT '是否含早餐 0-不含 1-含双早',
    pic            VARCHAR(500)  DEFAULT NULL COMMENT '房型图片',
    PRIMARY KEY (id),
    KEY idx_hid (hid)
) COMMENT '房型表';

-- ------------------------------------------------------------
-- 3. 民宿订单表
-- ------------------------------------------------------------
CREATE TABLE homestay_order (
    id            INT      NOT NULL AUTO_INCREMENT COMMENT '主键',
    hid           INT      NOT NULL COMMENT '民宿id',
    rtid          INT      DEFAULT NULL COMMENT '房型id',
    user_id       INT      DEFAULT NULL COMMENT '下单用户id',
    rooms         INT      DEFAULT 1 COMMENT '入住房间数',
    check_in_time DATE     NOT NULL COMMENT '入住日期',
    status        TINYINT  DEFAULT 0 COMMENT '0-已支付 1-已入住 2-已完成 3-已取消',
    create_time   DATETIME DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_hid_date (hid, check_in_time)
) COMMENT '民宿订单表';

-- ------------------------------------------------------------
-- 4. 用户表
-- ------------------------------------------------------------
CREATE TABLE h_user (
    id       INT          NOT NULL AUTO_INCREMENT,
    username VARCHAR(50)  NOT NULL COMMENT '用户名',
    password VARCHAR(100) DEFAULT NULL COMMENT '密码',
    nickname VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
    email    VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    phone    VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    gender   TINYINT      DEFAULT 1 COMMENT '1-男 2-女',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) COMMENT '用户表';

-- ============================================================
-- 初始化数据
-- ============================================================
INSERT INTO homestay (id, name, area, address, star_level, score, tag, pic, rooms, introduce) VALUES
(1, '九如山阅木山居', '南部山区·九如山', '济南市历城区西营镇九如山瀑布群风景区', 5, 4.9, '山景,森林,亲子,含双早', '/images/hs1.jpg', 12,
 '阅木山居坐落于九如山瀑布群风景区半山腰，推窗即见层叠山峦与原始林海。民宿由十二栋独立木构院落组成，采用原木与夯土工艺，配备地暖、观景浴缸与私汤。清晨可听鸟鸣，夜晚可数繁星，是家庭出游与朋友聚会的理想之选。'),
(2, '芙蓉街泉水人家客栈', '历下区·芙蓉街', '济南市历下区芙蓉街 127 号', 4, 4.8, '泉城,老城,四合院,近地铁', '/images/hs2.jpg', 9,
 '客栈位于百年老街芙蓉街深处，院中一眼活泉四季不涸，青砖灰瓦、木质回廊尽显泉城老院子的温度。步行五分钟可达趵突泉、宽厚里，出门即是把子肉与油旋的烟火气，是体验济南老城生活的最佳落脚点。'),
(3, '雪野湖云水间度假民宿', '莱芜区·雪野湖', '济南市莱芜区雪野湖旅游度假区环湖路 8 号', 5, 4.9, '湖景,度假,团建,无边泳池', '/images/hs3.jpg', 15,
 '民宿临雪野湖而建，拥有 270 度环湖视野与无边泳池，提供皮划艇、环湖骑行与户外烧烤。所有客房均为落地窗设计，湖面晨雾与落日余晖尽收眼底，同时配备会议室与多功能厅，适合公司团建与家庭度假。'),
(4, '红叶谷森林木屋', '仲宫镇·红叶谷', '济南市历城区仲宫镇红叶谷生态文化旅游区', 4, 4.7, '木屋,森林,情侣,篝火', '/images/hs4.jpg', 8,
 '八栋芬兰式尖顶木屋散落在红叶谷的松林之间，秋季层林尽染。每栋木屋自带露台与壁炉，夜晚可在营地生起篝火，听山风与松涛。适合情侣度假、朋友小聚与摄影爱好者。'),
(5, '大明湖荷香小院', '历下区·大明湖', '济南市历下区明湖路 271 号', 5, 4.8, '湖景,汉服,庭院,下午茶', '/images/hs5.jpg', 10,
 '小院与大明湖仅一墙之隔，夏日荷香满院。院内提供汉服体验、围炉煮茶与手作香囊活动，客房以荷花、清照、稼轩为主题，将泉城文化与住宿体验自然融合。'),
(6, '灵岩寺禅意山房', '长清区·灵岩寺', '济南市长清区万德街道灵岩寺景区内', 4, 4.6, '禅修,茶室,静心,素食', '/images/hs6.jpg', 6,
 '山房隐于灵岩寺后山，晨钟暮鼓相伴。提供禅修课程、抄经、茶道与全素斋饭，客房布置简素，以原木、棉麻与自然光构成安静的空间，适合短暂逃离城市喧嚣、寻求内心平静的旅人。'),
(7, '八大关海语别墅', '市南区·八大关', '青岛市市南区太平角一路 12 号', 5, 4.9, '海景,别墅,欧式,近浴场', '/images/hs7.jpg', 14,
 '德式老别墅改造的海景民宿，红瓦绿树、碧海蓝天在露台上一览无余。步行三分钟即达第二海水浴场，客房保留原有木楼梯与壁炉，搭配现代卫浴与智能家居，兼顾历史质感与居住舒适。'),
(8, '泰山云顶石屋', '泰山区·红门', '泰安市泰山区红门路 66 号', 4, 4.7, '山景,登山,观日出,农家菜', '/images/hs8.jpg', 8,
 '石屋位于泰山红门登山口附近，是夜爬泰山看日出的绝佳补给站。院落由当地石材垒砌，冬暖夏凉，老板娘亲手做的泰山豆腐与炒鸡远近闻名，登山前后都可在此安心休整。');

INSERT INTO room_type (id, hid, name, bed, people, smoke, rooms, present_price, original_price, breakfast, pic) VALUES
(1, 1, '听雨·山景大床房', '1.8 米大床', 2, 0, 6, 688.00, 899.00, 1, '/images/hs1.jpg'),
(2, 1, '观云·家庭双床房', '1.5 米双床', 4, 0, 4, 988.00, 1299.00, 1, '/images/hs1.jpg'),
(3, 1, '揽星·LOFT 观星套房', '2.0 米大床 + 榻榻米', 6, 1, 2, 1588.00, 1999.00, 1, '/images/hs1.jpg'),
(4, 2, '泉畔·雅致大床房', '1.8 米大床', 2, 0, 5, 458.00, 568.00, 0, '/images/hs2.jpg'),
(5, 2, '庭院·双床家庭房', '1.2 米双床', 4, 0, 3, 628.00, 768.00, 1, '/images/hs2.jpg'),
(6, 2, '老城·阁楼榻榻米房', '1.5 米榻榻米', 3, 1, 1, 398.00, 499.00, 0, '/images/hs2.jpg'),
(7, 3, '湖景·无边泳池大床房', '2.0 米大床', 2, 0, 8, 1088.00, 1388.00, 1, '/images/hs3.jpg'),
(8, 3, '云水·亲子双卧套房', '1.8 米大床 + 1.2 米床', 5, 0, 5, 1688.00, 2088.00, 1, '/images/hs3.jpg'),
(9, 3, '星空·露台帐篷房', '1.8 米圆床', 2, 1, 2, 788.00, 988.00, 0, '/images/hs3.jpg'),
(10, 4, '松语·森林木屋', '1.8 米大床', 2, 1, 5, 568.00, 698.00, 1, '/images/hs4.jpg'),
(11, 4, '红叶·复式木屋', '1.5 米双床', 4, 1, 3, 868.00, 1088.00, 1, '/images/hs4.jpg'),
(12, 5, '清照·湖景大床房', '1.8 米大床', 2, 0, 6, 758.00, 968.00, 1, '/images/hs5.jpg'),
(13, 5, '稼轩·庭院家庭房', '1.5 米双床', 4, 0, 4, 998.00, 1288.00, 1, '/images/hs5.jpg'),
(14, 6, '禅心·素雅单间', '1.5 米大床', 2, 0, 4, 488.00, 588.00, 1, '/images/hs6.jpg'),
(15, 6, '听钟·山景套房', '1.8 米大床', 3, 0, 2, 788.00, 988.00, 1, '/images/hs6.jpg'),
(16, 7, '海语·露台海景房', '1.8 米大床', 2, 0, 8, 1288.00, 1588.00, 1, '/images/hs7.jpg'),
(17, 7, '红瓦·别墅家庭套房', '1.8 米大床 + 1.2 米床', 4, 0, 6, 1888.00, 2288.00, 1, '/images/hs7.jpg'),
(18, 8, '云顶·观日大床房', '1.8 米大床', 2, 0, 5, 398.00, 498.00, 1, '/images/hs8.jpg'),
(19, 8, '石屋·家庭三人间', '1.5 米床 + 1.2 米床', 3, 1, 3, 528.00, 668.00, 1, '/images/hs8.jpg');

-- 订单数据：用于验证「剩余房间数 / 售罄」逻辑
-- 2026-12-19：九如山「揽星·LOFT 观星套房」被订满 2 间 -> 售罄
-- 2026-12-19：芙蓉街「老城·阁楼榻榻米房」被订满 1 间 -> 售罄
-- 2026-12-20：九如山「听雨·山景大床房」被订 4 间，剩余 2 间
INSERT INTO homestay_order (hid, rtid, user_id, rooms, check_in_time, status) VALUES
(1, 3, 1, 2, '2026-12-19', 0),
(2, 6, 1, 1, '2026-12-19', 0),
(1, 1, 1, 4, '2026-12-20', 0),
(1, 3, 1, 1, '2026-12-20', 3),
(3, 7, 1, 3, '2026-12-19', 1),
(4, 10, 1, 2, '2026-12-19', 0),
(7, 16, 1, 5, '2026-12-19', 0);

INSERT INTO h_user (id, username, password, nickname, email, phone, gender) VALUES
(1, '202403013134', '123456', '李文星', '202403013134@qq.com', '13800001314', 1),
(2, 'test', '123456', '测试用户', 'test@qq.com', '13800000000', 2);
