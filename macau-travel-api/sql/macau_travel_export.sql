
CREATE DATABASE IF NOT EXISTS macau_travel CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE macau_travel;


DROP TABLE IF EXISTS `attractions`;
CREATE TABLE `attractions` (
  `_id` VARCHAR(24) PRIMARY KEY,
  `address` VARCHAR(255) NULL,
  `admissionFee` VARCHAR(255) NULL,
  `category` VARCHAR(255) NULL,
  `contactPhone` VARCHAR(255) NULL,
  `createTime` DATETIME NULL,
  `description` VARCHAR(255) NULL,
  `district` VARCHAR(255) NULL,
  `facilities` VARCHAR(255) NULL,
  `image` VARCHAR(255) NULL,
  `images` VARCHAR(255) NULL,
  `indoor` BOOLEAN NULL,
  `isDeleted` BOOLEAN NULL,
  `latitude` DOUBLE NULL,
  `longitude` DOUBLE NULL,
  `name` VARCHAR(255) NULL,
  `nameEn` VARCHAR(255) NULL,
  `openingHours` VARCHAR(255) NULL,
  `openingRemarks` VARCHAR(255) NULL,
  `popularity` DOUBLE NULL,
  `recommended` BOOLEAN NULL,
  `tags` VARCHAR(255) NULL,
  `updateTime` DATETIME NULL,
  `userId` VARCHAR(255) NULL,
  `website` VARCHAR(255) NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 插入 33 条数据
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80110', '澳门半岛区域', '免费', '历史文化', '+853 2833 3000', '2026-01-28 13:38:15', '澳门历史城区是中国现存的最古老的西式建筑遗产，是东西方建筑艺术的综合体现。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/macau_historic_centre_1.jpg', '/api/images/macau_historic_centre_1.jpg', 0, 0, 22.1987, 113.55, '澳门历史城区', 'Historic Centre of Macau', '09:00-18:00', '建议游览时间：2-3小时', 95, 1, '世界遗产,历史,文化', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80111', '澳门半岛区域', '未注明', '历史遗迹', '+853 2833 3000', '2026-01-28 13:38:15', '大三巴牌坊是澳门的地标性建筑，原为圣保禄教堂前壁，于1835年大火后仅存前壁。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/ruins_of_st_pauls_1.jpg', '/api/images/ruins_of_st_pauls_1.jpg', 0, 0, 22.19746, 113.54086, '大三巴牌坊', 'Ruins of St. Paul''s', '09:00-18:00（17:30后停止入场）', '建议游览时间：2-3小时', 98, 1, '历史,世界遗产,地标,户外', '2026-02-05 09:10:03', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80112', '澳门半岛区域', '免费', '观光娱乐', '+853 2833 3000', '2026-01-28 13:38:15', '澳门塔高338米，是世界第十高的独立塔，可俯瞰澳门全景，还能体验刺激的高空弹跳。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/macau_tower_1.jpg', '/api/images/macau_tower_1.jpg', 0, 0, 22.1902, 113.5456, '澳门塔', 'Macau Tower', '09:00-18:00', '建议游览时间：2-3小时', 92, 1, '地标,观景,刺激', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80113', '路氹城区域', '免费', '休闲购物', '+853 2833 3000', '2026-01-28 13:38:15', '威尼斯人度假村是亚洲最大的度假村之一，拥有豪华酒店、购物中心、赌场和运河景观。', '路氹城', '游客中心,洗手间,轮椅通道', '/api/images/the_venetian_macau_1.jpg', '/api/images/the_venetian_macau_1.jpg', 0, 0, 22.1443, 113.5674, '威尼斯人度假村', 'The Venetian', '09:00-18:00', '建议游览时间：2-3小时', 97, 1, '购物,娱乐,美食', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80114', '澳门半岛区域', '未注明', '宗教文化', '+853 2833 3000', '2026-01-28 13:38:15', '妈阁庙是澳门最古老的庙宇，供奉着妈祖，是澳门信仰文化的重要象征。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/ama_temple_1.jpg', '/api/images/ama_temple_1.jpg', 0, 0, 22.18607, 113.53127, '妈阁庙', 'A-Ma Temple', '07:00-18:00', '建议游览时间：2-3小时', 88, 0, '宗教,历史,世界遗产,户外', '2026-02-05 09:10:03', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80115', '澳门半岛区域', '免费', '观光娱乐', '+853 2833 3000', '2026-01-28 13:38:15', '渔人码头是澳门著名旅游景点，融合了古罗马斗兽场、唐城等主题景区。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/fishermans_wharf_1.jpg', '/api/images/fishermans_wharf_1.jpg', 0, 0, 22.1985, 113.5602, '渔人码头', 'Macau Fisherman''s Wharf', '09:00-18:00', '建议游览时间：2-3小时', 85, 0, '摄影,休闲,美食', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80116', '澳门半岛区域', '免费', '休闲娱乐', '+853 2833 3000', '2026-01-28 13:38:15', '澳门最著名的赌场之一，建筑独特，是澳门的标志性建筑。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/lisboa_casino_1.jpg', '/api/images/lisboa_casino_1.jpg', 0, 0, 22.195, 113.543, '葡京赌场', 'Lisboa Casino', '09:00-18:00', '建议游览时间：2-3小时', 91, 0, '赌场,娱乐,建筑', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80117', '路环区域', '免费', '休闲度假', '+853 2833 3000', '2026-01-28 13:38:15', '澳门唯一的天然海滩，沙质细腻呈黑色，是游客必去的度假胜地。', '路环', '游客中心,洗手间,轮椅通道', '/api/images/hac_sa_beach_1.jpg', '/api/images/hac_sa_beach_1.jpg', 0, 0, 22.12, 113.585, '黑沙海滩', 'Hac Sa Beach', '09:00-18:00', '建议游览时间：2-3小时', 82, 0, '海滩,度假,摄影', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80118', '路氹城区域', '免费', '历史文化', '+853 2833 3000', '2026-01-28 13:38:15', '澳门最具代表性的葡式建筑群，现为博物馆，展示澳门的历史文化。', '路氹城', '游客中心,洗手间,轮椅通道', '/api/images/taipa_houses_1.jpg', '/api/images/taipa_houses_1.jpg', 0, 0, 22.152, 113.572, '龙环葡韵', 'Taipa Houses-Museum', '09:00-18:00', '建议游览时间：2-3小时', 80, 0, '建筑,博物馆,文化', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d80119', '路氹城区域', '免费', '休闲购物', '+853 2833 3000', '2026-01-28 13:38:15', '澳门最豪华的度假村之一，拥有世界级的酒店、购物和娱乐设施。', '路氹城', '游客中心,洗手间,轮椅通道', '/api/images/wynn_macau_1.jpg', '/api/images/wynn_macau_1.jpg', 0, 0, 22.148, 113.569, '永利皇宫', 'Wynn Macau', '09:00-18:00', '建议游览时间：2-3小时', 94, 1, '购物,娱乐,美食', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d8011a', '澳门半岛区域', '免费', '历史文化', '+853 2833 3000', '2026-01-28 13:38:15', '澳门最古老的教堂之一，建于16世纪，是澳门宗教建筑的瑰宝。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/church_of_st_lawrence_1.jpg', '/api/images/church_of_st_lawrence_1.jpg', 0, 0, 22.192, 113.538, '圣老楞佐教堂', 'Church of St. Lawrence', '09:00-18:00', '建议游览时间：2-3小时', 75, 0, '教堂,宗教,建筑', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d8011b', '澳门半岛区域', '免费', '教育娱乐', '+853 2833 3000', '2026-01-28 13:38:15', '澳门最大的科学馆，拥有多个展厅和互动展品，适合全家游览。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/macau_science_centre_1.jpg', '/api/images/macau_science_centre_1.jpg', 0, 0, 22.185, 113.548, '澳门科学馆', 'Macau Science Centre', '09:00-18:00', '建议游览时间：2-3小时', 78, 0, '科学,教育,娱乐', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d8011c', '澳门半岛区域', '免费', '文化艺术', '+853 2833 3000', '2026-01-28 13:38:15', '澳门最重要的艺术机构，展示中国和国际艺术作品。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/macau_museum_of_art_1.jpg', '/api/images/macau_museum_of_art_1.jpg', 0, 0, 22.188, 113.542, '澳门美术馆', 'Macau Museum of Art', '09:00-18:00', '建议游览时间：2-3小时', 72, 0, '艺术,美术,文化', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d8011d', '路氹城区域', '免费', '休闲购物', '+853 2833 3000', '2026-01-28 13:38:15', '澳门最新的发展区域，汇集了众多豪华酒店、购物中心和娱乐设施。', '路氹城', '游客中心,洗手间,轮椅通道', '/api/images/cotai_strip_1.jpg', '/api/images/cotai_strip_1.jpg', 0, 0, 22.145, 113.57, '路氹城', 'Cotai Strip', '09:00-18:00', '建议游览时间：2-3小时', 91, 1, '购物,娱乐,美食', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d8011e', '澳门半岛区域', '未注明', '博物馆', '+853 2833 3000', '2026-01-28 13:38:15', '澳门最重要的博物馆，展示澳门的历史、文化和自然资源。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/macau_museum_1.jpg', '/api/images/macau_museum_1.jpg', 1, 0, 22.19715, 113.54215, '澳门博物馆', 'Macao Museum', '10:00-18:00（17:30后停止入场，周一闭馆）', '建议游览时间：2-3小时', 79, 0, '历史,文化,室内', '2026-02-05 09:10:03', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('697a1147d7a4ea4c37d8011f', '澳门半岛区域', '免费', '历史文化', '+853 2833 3000', '2026-01-28 13:38:15', '澳门最古老的庙宇之一，供奉观音菩萨，是澳门信仰文化的重要象征。', '澳门半岛', '游客中心,洗手间,轮椅通道', '/api/images/kun_iam_temple_1.jpg', '/api/images/kun_iam_temple_1.jpg', 0, 0, 22.194, 113.536, '观音堂', 'Kun Iam Temple', '09:00-18:00', '建议游览时间：2-3小时', 76, 0, '宗教,历史,文化', '2026-01-28 13:38:15', NULL, 'https://www.macautourism.gov.mo/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('69845e6bf01eaeb5ccdd5d66', NULL, '未注明', '广场', NULL, '2026-02-05 09:10:03', NULL, '澳门半岛', NULL, '/api/images/1920px-Macau_-_Senado_Square.jpg', '/api/images/1920px-Macau_-_Senado_Square.jpg', 0, 0, 22.19384, 113.54, '议事亭前地', 'Senado Square', '24小时开放', NULL, 0.0, NULL, '历史,世界遗产,地标,户外', '2026-02-05 09:10:03', NULL, NULL);
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('69845e6bf01eaeb5ccdd5d69', NULL, '未注明', '历史遗迹', NULL, '2026-02-05 09:10:03', NULL, '澳门半岛', NULL, '/api/images/Guia_Fortress_Lighthouse.jpg', '/api/images/Guia_Fortress_Lighthouse.jpg', 0, 0, 22.19653, 113.5497, '东望洋炮台', 'Guia Fortress', '09:00-18:00（17:30后停止入场）', NULL, 0.0, NULL, '历史,世界遗产,观景,户外', '2026-02-05 09:10:03', NULL, NULL);
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('69845e6bf01eaeb5ccdd5d6b', NULL, '未注明', '历史遗迹', NULL, '2026-02-05 09:10:03', NULL, '澳门半岛', NULL, '/api/images/1920px-Mount_Fortress_Signage_2C_Macau__285235022290_29.jpg', '/api/images/1920px-Mount_Fortress_Signage_2C_Macau__285235022290_29.jpg', 0, 0, 22.19703, 113.54237, '大炮台', 'Mount Fortress', '07:00-19:00', NULL, 0.0, NULL, '历史,世界遗产,观景,户外', '2026-02-05 09:10:03', NULL, NULL);
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('69845e6bf01eaeb5ccdd5d6e', 'Rua Luís Gonzaga Gomes 431, Macau', '成人票 MOP 40(居民)/80(非居民)，优惠票 MOP 20(居民)/40(非居民)，部分人群免费', '博物馆', NULL, '2026-02-05 09:10:03', NULL, '澳门半岛', NULL, '/api/images/1920px-Macao_Grand_Prix_Museum_20-07-2023.jpg', '/api/images/1920px-Macao_Grand_Prix_Museum_20-07-2023.jpg', 1, 0, 22.1945556, 113.5530028, '澳门大赛车博物馆', 'Macao Grand Prix Museum', '10:00-18:00（17:30后停止入场，周二闭馆）', NULL, 0.0, NULL, '赛车,博物馆,室内,收费', '2026-02-05 09:10:03', NULL, NULL);
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('69845e6bf01eaeb5ccdd5d70', 'Avenida Xian Xing Hai, Macau', '免费', '博物馆', NULL, '2026-02-05 09:10:03', NULL, '澳门半岛', NULL, '/api/images/1920px-Macao_Museum_of_Art_01.JPG', '/api/images/1920px-Macao_Museum_of_Art_01.JPG', 1, 0, 22.1889028, 113.5546944, '澳门艺术博物馆', 'Macao Museum of Art', '10:00-19:00（18:30后停止入场，周一闭馆）', NULL, 0.0, NULL, '艺术,博物馆,室内,免费', '2026-02-05 09:10:03', NULL, NULL);
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('69845e6bf01eaeb5ccdd5d72', 'Avenida Xian Xing Hai, Macau', '免费', '博物馆', NULL, '2026-02-05 09:10:03', NULL, '澳门半岛', NULL, '/api/images/1920px-Handover_Gifts_Museum_of_Macao_01.JPG', '/api/images/1920px-Handover_Gifts_Museum_of_Macao_01.JPG', 1, 0, 22.18996, 113.55412, '澳门回归贺礼陈列馆', 'Handover Gifts Museum of Macao', '10:00-19:00（18:30后停止入场，周一闭馆）', NULL, 0.0, NULL, '历史,文化,室内,免费', '2026-02-05 09:10:03', NULL, NULL);
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('69845e6bf01eaeb5ccdd5d74', 'Avenida Carlos da Maia, Taipa, Macau', '免费', '博物馆', NULL, '2026-02-05 09:10:03', NULL, '氹仔', NULL, '/api/images/1920px-Taipa_Houses_Museum__E5_87_BC_E4_BB_94_E4_BD_8F_E5_AE_85_E5_BC_8F_E5_8D_9A_E7_89_A9_E9_A4_A8_-_panoramio__284_29.jpg', '/api/images/1920px-Taipa_Houses_Museum__E5_87_BC_E4_BB_94_E4_BD_8F_E5_AE_85_E5_BC_8F_E5_8D_9A_E7_89_A9_E9_A4_A8_-_panoramio__284_29.jpg', 1, 0, 22.15394, 113.55973, '龙环葡韵住宅式博物馆', 'Taipa Houses-Museum', '10:00-18:00（17:30后停止入场，周一闭馆）', NULL, 0.0, NULL, '建筑,历史,博物馆,室内,免费', '2026-02-05 09:10:03', NULL, NULL);
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('69845e6bf01eaeb5ccdd5d76', NULL, '未注明', '宗教建筑', NULL, '2026-02-05 09:10:03', NULL, '澳门半岛', NULL, '/api/images/1920px-St._Dominic_27s_Church_2C_Macau__28Ank_lunar_29_02.jpg', '/api/images/1920px-St._Dominic_27s_Church_2C_Macau__28Ank_lunar_29_02.jpg', 1, 0, 22.19484, 113.54038, '圣多明我教堂', 'St. Dominic''s Church', '10:00-18:00', NULL, 0.0, NULL, '宗教,历史,世界遗产,室内', '2026-02-05 09:10:03', NULL, NULL);
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('6987574c345bdaaaf571da4b', '澳门半岛板樟堂前地', '免费', '历史文化', '+853 2837 8104', '2026-02-07 23:16:28', '澳门历史城区世界遗产之一，始建于1587年，巴洛克风格天主教堂，因供奉玫瑰圣母而得名。教堂外观为淡黄色，内部装饰华丽，有精美的祭坛、壁画及彩绘玻璃。现为澳门博物馆一部分，设有圣物宝库，展示宗教艺术品。游览建议：参加教堂弥撒体验宗教文化，与议事亭前地、大三巴牌坊串联参观。', '澳门半岛', '洗手间,无障碍通道,纪念品商店,讲解服务', '/api/images/historic_centre_1.jpg', '/api/images/historic_centre_1.jpg', 1, 0, 22.19692, 113.54775, '玫瑰堂', 'St. Dominic''s Church', '10:00-18:00（周一至周六），14:00-18:00（周日）', '弥撒时间：周六18:00，周日10:00、11:30（粤语），16:00（英语）', 88, 1, '世界遗产,宗教,教堂,博物馆,历史,免费,室内', '2026-02-07 23:16:28', NULL, 'https://www.macaumuseum.gov.mo/zh/exhibitions/churches/st-dominics-church/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('6987574c345bdaaaf571da4c', '路氹连贯公路', '免费入场，部分设施收费', '休闲度假', '+853 2882 8888', '2026-02-07 23:16:28', '路氹城大型综合度假村，以意大利威尼斯为主题，拥有人造运河、贡多拉船、圣马可广场等复刻景观。内设大型赌场、购物中心、会议中心及多家餐厅，提供一站式娱乐体验。游览建议：乘坐贡多拉船游览运河，欣赏街头表演，购物可前往大运河购物中心，适合家庭与情侣度假。', '路氹城', '酒店,赌场,购物中心,餐厅,游泳池,SPA,会议中心,停车场', '/api/images/the_venetian_macau_1.jpg', '/api/images/the_venetian_macau_1.jpg', 0, 0, 22.14685, 113.5778, '澳门威尼斯人度假村酒店', 'The Venetian Macao Resort Hotel', '全天开放', '赌场仅对21岁以上游客开放，贡多拉船营业时间10:00-22:00', 95, 1, '度假村,酒店,购物,娱乐,亲子,情侣约会,室内+户外', '2026-02-07 23:16:28', NULL, 'https://www.venetianmacao.com/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('6987574c345bdaaaf571da4d', '氹仔官也街', '免费', '休闲购物', '+853 2882 7169', '2026-02-07 23:16:28', '氹仔著名美食与手信街，长约115米，汇集多家澳门特色小吃店与手信店，如莫义记榴莲雪糕、安德鲁饼店、钜记手信等。街道建筑充满葡式风情，色彩鲜艳，是澳门网红打卡地。游览建议：空腹前往品尝多种美食，购买手信可比较多家价格，周边有龙环葡韵住宅式博物馆、氹仔旧城区等景点。', '氹仔', '洗手间,长椅,无障碍通道,免费Wi-Fi', '/api/images/cotai_strip_1.jpg', '/api/images/cotai_strip_1.jpg', 0, 0, 22.15635, 113.5683, '官也街', 'Cotai Strip', '全天开放', '商铺营业时间一般为10:00-21:00，部分小吃店营业至深夜', 90, 1, '美食,购物,手信,网红打卡,本地人推荐,免费,户外', '2026-02-07 23:16:28', NULL, 'https://www.macaotourism.gov.mo/zh/attractions/cotai-strip/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('6987574c345bdaaaf571da4e', '澳门半岛东望洋山山顶', '免费', '历史文化', '+853 2835 5444', '2026-02-07 23:16:28', '澳门历史城区世界遗产之一，中国沿海第一座现代灯塔，始建于1865年，位于东望洋山山顶。灯塔高15米，白色圆柱形建筑，至今仍在运作。周边有东望洋炮台、圣母雪地殿教堂等景点。游览建议：登顶灯塔俯瞰澳门全景，参观炮台了解澳门军事历史，教堂内有精美的壁画值得一看。', '澳门半岛', '洗手间,长椅,观景台,无障碍通道', '/api/images/historic_centre_1.jpg', '/api/images/historic_centre_1.jpg', 0, 0, 22.2068, 113.5602, '东望洋灯塔', 'Guia Lighthouse', '10:00-17:00（周六、周日及公众假期），周一至周五不开放', '灯塔内部仅在特定开放日允许参观，需提前查询文化局公告', 80, 1, '世界遗产,历史,建筑,观景台,免费,户外', '2026-02-07 23:16:28', NULL, 'https://www.culturalheritage.mo/zh/monuments/guia-fortress-lighthouse-and-church/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('6987574c345bdaaaf571da4f', '路氹连贯公路新濠影汇', '成人MOP 100，儿童MOP 70，老人MOP 70', '观光娱乐', '+853 8865 6688', '2026-02-07 23:16:28', '全球首个『8』字形摩天轮，高悬于新濠影汇两栋大楼之间，高130米，设计源自好莱坞电影场景。每个吊舱可容纳10人，提供360度全景视野，可欣赏路氹城及澳门全景。游览建议：夜晚乘坐欣赏城市灯光，与巴黎人铁塔形成对比，适合情侣约会与摄影爱好者。', '路氹城', '吊舱,观景台,纪念品商店,洗手间,停车场', '/api/images/macau_tower_1.jpg', '/api/images/macau_tower_1.jpg', 0, 0, 22.1418, 113.5752, '新濠影汇8字摩天轮', 'The Parisian Macao Eiffel Tower', '12:00-22:00', '最后入场时间为21:30，遇恶劣天气可能关闭', 90, 1, '地标,摩天轮,夜景,拍照,情侣约会,高端,户外', '2026-02-07 23:16:28', NULL, 'https://www.studiocity-macau.com/zh/attractions/the-bubble/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('6987574c345bdaaaf571da50', '澳门半岛龙头左巷10号', '免费', '历史文化', '+853 2835 5444', '2026-02-07 23:16:28', '澳门历史城区世界遗产之一，清代著名思想家郑观应故居，中式传统建筑融合西方元素，占地约4000平方米，由多个庭院组成。建筑保存完好，展示清代澳门富商生活场景，现作为文化场所举办展览与活动。游览建议：参加导览服务了解建筑历史与郑观应生平，周边有亚婆井前地、圣老楞佐教堂等景点。', '澳门半岛', '游客中心,洗手间,无障碍通道,纪念品商店,展览区', '/api/images/historic_centre_1.jpg', '/api/images/historic_centre_1.jpg', 0, 0, 22.1928, 113.5435, '郑家大屋', 'Mandarin''s House', '10:00-18:00（周二至周日），周一闭馆', '17:30后停止入场，公众假期开放，免费导览服务时间为11:00、15:00', 75, 1, '世界遗产,历史,建筑,文化,免费,户外+室内', '2026-02-07 23:16:28', NULL, 'https://www.culturalheritage.mo/zh/monuments/mandarins-house/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('6987574c345bdaaaf571da51', '路环计单奴街8号', '蛋挞MOP 12/个，其他产品价格不等', '美食餐饮', '+853 2888 2534', '2026-02-07 23:16:28', '澳门葡式蛋挞发源地，1989年由英国人安德鲁创办，位于路环市区。蛋挞外皮酥脆，内馅嫩滑，是澳门必尝美食。饼店保留传统制作工艺，环境简约，提供堂食与外卖服务。游览建议：搭配咖啡品尝蛋挞，购买新鲜出炉产品，周边有圣方济各堂、路环图书馆等景点，适合慢游体验。', '路环', '堂食区,外卖服务,洗手间,停车场', '/api/images/lord_stows_bakery_1.jpg', '/api/images/lord_stows_bakery_1.jpg', 0, 0, 22.1325, 113.5708, '路环安德鲁饼店', 'Lord Stow''s Bakery', '08:00-19:00', '蛋挞新鲜出炉时间一般为10:00、14:00、16:00，建议提前前往', 85, 1, '美食,蛋挞,手信,本地人推荐,经济,室内+户外', '2026-02-07 23:16:28', NULL, 'https://www.lordstows.com/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('6987574c345bdaaaf571da52', '路环计单奴街', '免费', '历史文化', '+853 2888 2271', '2026-02-07 23:16:28', '路环标志性建筑，建于1928年，巴洛克风格教堂，外观为白色，内部装饰简洁优雅。教堂与周润发电影《赌神》结尾场景相关，成为影迷打卡地。周边有安德鲁饼店、路环图书馆等景点，环境宁静，适合慢游。游览建议：参观教堂内部，欣赏建筑细节，漫步路环市区，体验澳门宁静一面。', '路环', '洗手间,无障碍通道,讲解服务', '/api/images/historic_centre_1.jpg', '/api/images/historic_centre_1.jpg', 0, 0, 22.1322, 113.5705, '路环圣方济各堂', 'St. Francis Xavier''s Church', '09:00-17:00', '弥撒时间：周日10:00（粤语），16:00（英语）', 70, 1, '宗教,教堂,历史,电影取景地,免费,户外+室内', '2026-02-07 23:16:28', NULL, 'https://www.catholic.org.mo/parish/st-francis-xavier/');
INSERT INTO `attractions` (`_id`, `address`, `admissionFee`, `category`, `contactPhone`, `createTime`, `description`, `district`, `facilities`, `image`, `images`, `indoor`, `isDeleted`, `latitude`, `longitude`, `name`, `nameEn`, `openingHours`, `openingRemarks`, `popularity`, `recommended`, `tags`, `updateTime`, `userId`, `website`) VALUES ('6987574c345bdaaaf571da53', '氹仔嘉模前地', '免费', '历史文化', '+853 2882 7169', '2026-02-07 23:16:28', '氹仔历史建筑，建于1885年，哥特式风格教堂，外观为白色，内部装饰简洁。教堂位于嘉模公园内，周边环境优美，是氹仔重要宗教场所。游览建议：参观教堂后漫步嘉模公园，欣赏园林景观，周边有官也街、龙环葡韵等景点，适合串联游览。', '氹仔', '洗手间,无障碍通道,讲解服务,花园', '/api/images/historic_centre_1.jpg', '/api/images/historic_centre_1.jpg', 0, 0, 22.1538, 113.5665, '氹仔嘉模教堂', 'Taipa Village Church', '10:00-17:00（周二至周日），周一闭馆', '弥撒时间：周日10:00（粤语），16:00（英语）', 70, 1, '宗教,教堂,历史,建筑,免费,户外+室内', '2026-02-07 23:16:28', NULL, 'https://www.catholic.org.mo/parish/taipa-village/');

-- ============================================
-- 表: favorites
-- 文档数量: 7
-- ============================================

DROP TABLE IF EXISTS `favorites`;
CREATE TABLE `favorites` (
  `_id` VARCHAR(24) PRIMARY KEY,
  `attractionId` VARCHAR(255) NULL,
  `attractionName` VARCHAR(255) NULL,
  `createTime` DATETIME NULL,
  `userId` VARCHAR(255) NULL,
  `visitStatus` VARCHAR(255) NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 插入 7 条数据
INSERT INTO `favorites` (`_id`, `attractionId`, `attractionName`, `createTime`, `userId`, `visitStatus`) VALUES ('695d163d64c3c239a32f1d49', '695d163d64c3c239a32f1d44', '大三巴牌坊', '2026-01-06 14:03:41', '695cd65d65e8fe169280f704', '未游览');
INSERT INTO `favorites` (`_id`, `attractionId`, `attractionName`, `createTime`, `userId`, `visitStatus`) VALUES ('697642a8cff77509e4365451', '695d163d64c3c239a32f1d44', '大三巴牌坊', '2026-01-25 16:19:52', '697634fc42b0d22c6d2bee98', '未游览');
INSERT INTO `favorites` (`_id`, `attractionId`, `attractionName`, `createTime`, `userId`, `visitStatus`) VALUES ('6976433c22ddde4422bcc2f3', '695d163d64c3c239a32f1d43', '澳门历史城区', '2026-01-25 16:22:20', '697634fc42b0d22c6d2bee98', '未游览');
INSERT INTO `favorites` (`_id`, `attractionId`, `attractionName`, `createTime`, `userId`, `visitStatus`) VALUES ('697a00adbe49cc146e66e6c3', '695d163d64c3c239a32f1d48', '渔人码头', '2026-01-28 12:27:25', '697634fc42b0d22c6d2bee98', '未游览');
INSERT INTO `favorites` (`_id`, `attractionId`, `attractionName`, `createTime`, `userId`, `visitStatus`) VALUES ('697a05fdcd39e674212dd41c', '695d163d64c3c239a32f1d44', '大三巴牌坊', '2026-01-28 12:50:05', '697a05e0cd39e674212dd41b', '未游览');
INSERT INTO `favorites` (`_id`, `attractionId`, `attractionName`, `createTime`, `userId`, `visitStatus`) VALUES ('697a17eed7a4ea4c37d80121', '697a1147d7a4ea4c37d80111', '大三巴牌坊', '2026-01-28 14:06:38', '697a05e0cd39e674212dd41b', '未游览');
INSERT INTO `favorites` (`_id`, `attractionId`, `attractionName`, `createTime`, `userId`, `visitStatus`) VALUES ('698367d2fe014d4b9d4cdc0e', '697a1147d7a4ea4c37d80113', '威尼斯人度假村', '2026-02-04 15:37:54', '697a05e0cd39e674212dd41b', '未游览');

-- ============================================
-- 表: other
-- 文档数量: 9
-- ============================================

DROP TABLE IF EXISTS `other`;
CREATE TABLE `other` (
  `_id` VARCHAR(24) PRIMARY KEY,
  `attractionId` VARCHAR(255) NULL,
  `createTime` DATETIME NULL,
  `userId` VARCHAR(255) NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 插入 9 条数据
INSERT INTO `other` (`_id`, `attractionId`, `createTime`, `userId`) VALUES ('6976241e4c079e42a45aaae7', '695d163d64c3c239a32f1d43', '2026-01-25 14:09:34', '6976241e4c079e42a45aaae6');
INSERT INTO `other` (`_id`, `attractionId`, `createTime`, `userId`) VALUES ('6976241e4c079e42a45aaae8', '695d163d64c3c239a32f1d44', '2026-01-25 14:09:34', '6976241e4c079e42a45aaae6');
INSERT INTO `other` (`_id`, `attractionId`, `createTime`, `userId`) VALUES ('6976241e4c079e42a45aaae9', '695d163d64c3c239a32f1d45', '2026-01-25 14:09:34', '6976241e4c079e42a45aaae6');
INSERT INTO `other` (`_id`, `attractionId`, `createTime`, `userId`) VALUES ('69764315527be91168a5f1b1', '695d163d64c3c239a32f1d43', '2026-01-25 16:21:41', '69764315527be91168a5f1b0');
INSERT INTO `other` (`_id`, `attractionId`, `createTime`, `userId`) VALUES ('69764315527be91168a5f1b2', '695d163d64c3c239a32f1d44', '2026-01-25 16:21:41', '69764315527be91168a5f1b0');
INSERT INTO `other` (`_id`, `attractionId`, `createTime`, `userId`) VALUES ('69764315527be91168a5f1b3', '695d163d64c3c239a32f1d45', '2026-01-25 16:21:41', '69764315527be91168a5f1b0');
INSERT INTO `other` (`_id`, `attractionId`, `createTime`, `userId`) VALUES ('6984a9276293245e039e6c6e', '697a1147d7a4ea4c37d80110', '2026-02-05 14:28:55', '6984a9276293245e039e6c6d');
INSERT INTO `other` (`_id`, `attractionId`, `createTime`, `userId`) VALUES ('6984a9276293245e039e6c6f', '697a1147d7a4ea4c37d80111', '2026-02-05 14:28:55', '6984a9276293245e039e6c6d');
INSERT INTO `other` (`_id`, `attractionId`, `createTime`, `userId`) VALUES ('6984a9276293245e039e6c70', '697a1147d7a4ea4c37d80112', '2026-02-05 14:28:55', '6984a9276293245e039e6c6d');

-- ============================================
-- 表: routes
-- 文档数量: 14
-- ============================================

DROP TABLE IF EXISTS `routes`;
CREATE TABLE `routes` (
  `_id` VARCHAR(24) PRIMARY KEY,
  `attractionIds` JSON NULL,
  `createTime` DATETIME NULL,
  `description` VARCHAR(255) NULL,
  `distance` DOUBLE NULL,
  `duration` BIGINT NULL,
  `isDeleted` BOOLEAN NULL,
  `isPublic` BOOLEAN NULL,
  `name` VARCHAR(255) NULL,
  `shareCount` INT NULL,
  `strategy` VARCHAR(255) NULL,
  `transportMode` VARCHAR(255) NULL,
  `updateTime` DATETIME NULL,
  `userId` VARCHAR(255) NULL,
  `viewCount` INT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 插入 14 条数据
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836aaefe014d4b9d4cdc0f', '["697a1147d7a4ea4c37d80113"]', '2026-02-04 15:50:06', '1个景点，步行路线', 0.0, 0, 0, 0, '威尼斯人度假村路线', 0, 'fastest', 'walking', '2026-02-04 15:50:06', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836ab1fe014d4b9d4cdc10', '["697a1147d7a4ea4c37d80113"]', '2026-02-04 15:50:09', '1个景点，步行路线', 0.0, 0, 0, 0, '威尼斯人度假村路线', 0, 'fastest', 'walking', '2026-02-04 15:50:09', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836ab5fe014d4b9d4cdc11', '["697a1147d7a4ea4c37d80113"]', '2026-02-04 15:50:13', '1个景点，步行路线', 0.0, 0, 0, 0, '威尼斯人度假村路线', 0, 'fastest', 'walking', '2026-02-04 15:50:13', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836ae7fe014d4b9d4cdc12', '["697a1147d7a4ea4c37d80113"]', '2026-02-04 15:51:03', '1个景点，步行路线', 0.0, 0, 0, 0, '威尼斯人度假村路线', 0, 'fastest', 'walking', '2026-02-04 15:51:03', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836badfe014d4b9d4cdc13', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:21', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:21', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836baefe014d4b9d4cdc14', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:22', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:22', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836baffe014d4b9d4cdc15', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:23', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:23', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836baffe014d4b9d4cdc16', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:23', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:23', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836bb6fe014d4b9d4cdc17', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:30', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:30', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836bc2fe014d4b9d4cdc18', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:42', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:42', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836bc2fe014d4b9d4cdc19', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:42', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:42', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836bc2fe014d4b9d4cdc1a', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:42', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:42', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836bc2fe014d4b9d4cdc1b', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:42', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:42', '697a05e0cd39e674212dd41b', 0);
INSERT INTO `routes` (`_id`, `attractionIds`, `createTime`, `description`, `distance`, `duration`, `isDeleted`, `isPublic`, `name`, `shareCount`, `strategy`, `transportMode`, `updateTime`, `userId`, `viewCount`) VALUES ('69836bc3fe014d4b9d4cdc1c', '["697a1147d7a4ea4c37d80111"]', '2026-02-04 15:54:43', '1个景点，驾车路线', 0.0, 0, 0, 0, '大三巴牌坊路线', 0, 'fastest', 'driving', '2026-02-04 15:54:43', '697a05e0cd39e674212dd41b', 0);

-- ============================================
-- 表: surveys
-- 文档数量: 2
-- ============================================

DROP TABLE IF EXISTS `surveys`;
CREATE TABLE `surveys` (
  `_id` VARCHAR(24) PRIMARY KEY,
  `answers` JSON NULL,
  `budgetPreference` VARCHAR(255) NULL,
  `interestCategories` JSON NULL,
  `interestTags` JSON NULL,
  `submitTime` DATETIME NULL,
  `surveyId` VARCHAR(255) NULL,
  `updateTime` DATETIME NULL,
  `userId` VARCHAR(255) NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 插入 2 条数据
INSERT INTO `surveys` (`_id`, `answers`, `budgetPreference`, `interestCategories`, `interestTags`, `submitTime`, `surveyId`, `updateTime`, `userId`) VALUES ('69875f2d64e8235d005e17fc', '{"travel_type": ["文化历史", "购物美食"], "budget_preference": "适中消费", "venue_preference": "两者都喜欢", "pace_preference": "适中节奏", "must_have_tags": ["世界遗产", "地道美食"]}', 'medium', '["历史文化", "休闲购物"]', '["历史", "购物", "美食", "世界遗产"]', '2026-02-07 15:50:05', 'interest_survey_v1', '2026-02-07 15:53:42', '697a05e0cd39e674212dd41b');
INSERT INTO `surveys` (`_id`, `answers`, `budgetPreference`, `interestCategories`, `interestTags`, `submitTime`, `surveyId`, `updateTime`, `userId`) VALUES ('698804a37ea1ba2ae0885eb4', '{"travel_type": ["自然风光", "购物美食"], "budget_preference": "视情况而定", "venue_preference": "两者都喜欢", "pace_preference": "适中节奏", "must_have_tags": ["地道美食"]}', 'auto', '["公园", "休闲购物"]', '["自然", "购物", "美食"]', '2026-02-08 03:36:03', 'interest_survey_v1', '2026-02-08 04:22:17', '697634fc42b0d22c6d2bee98');

-- ============================================
-- 表: users
-- 文档数量: 22
-- ============================================

DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
  `_id` VARCHAR(24) PRIMARY KEY,
  `avatar` VARCHAR(255) NULL,
  `budgetPreference` VARCHAR(255) NULL,
  `createTime` DATETIME NULL,
  `email` VARCHAR(255) NULL,
  `interestCategories` JSON NULL,
  `interestTags` JSON NULL,
  `nickname` VARCHAR(255) NULL,
  `password` VARCHAR(255) NULL,
  `phone` VARCHAR(255) NULL,
  `role` VARCHAR(255) NULL,
  `updateTime` DATETIME NULL,
  `username` VARCHAR(255) NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 插入 22 条数据
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('697634fc42b0d22c6d2bee98', NULL, 'auto', '2026-01-25 15:21:32', '13213213', '["公园", "休闲购物"]', '["自然", "购物", "美食"]', '管理员321321', '0192023a7bbd73250516f069df18b500', '12321321', 'admin', '2026-02-08 04:22:17', 'admin');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69764315527be91168a5f1ab', NULL, NULL, '2026-01-25 16:21:41', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1769358101453');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69764315527be91168a5f1ac', NULL, NULL, '2026-01-25 16:21:41', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1769358101584');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69764315527be91168a5f1ad', NULL, NULL, '2026-01-25 16:21:41', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1769358101643');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69764315527be91168a5f1ae', NULL, NULL, '2026-01-25 16:21:41', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1769358101771');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69764315527be91168a5f1af', NULL, NULL, '2026-01-25 16:21:41', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1769358101803');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69764315527be91168a5f1b0', NULL, NULL, '2026-01-25 16:21:41', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1769358101870');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69764315527be91168a5f1b4', NULL, NULL, '2026-01-25 16:21:41', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1769358101951');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69764315527be91168a5f1b5', NULL, NULL, '2026-01-25 16:21:41', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1769358101984');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69764316527be91168a5f1b6', NULL, NULL, '2026-01-25 16:21:42', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1769358102009');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('697a05e0cd39e674212dd41b', '/api/images/avatars/avatar_697a05e0cd39e674212dd41b_1769609791817.png', 'medium', '2026-01-28 12:49:36', '11', '["历史文化", "休闲购物"]', '["历史", "购物", "美食", "世界遗产"]', 'jcen13211', '96e79218965eb72c92a549dd5a330112', '11', 'user', '2026-02-07 15:53:42', 'jcen');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('697a179ed7a4ea4c37d80120', NULL, NULL, '2026-01-28 14:05:18', NULL, NULL, NULL, '测试', '96e79218965eb72c92a549dd5a330112', NULL, 'user', '2026-01-28 14:05:18', 'test01');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('69846af228b544388cb4d1a1', NULL, 'low', '2026-02-05 10:03:30', NULL, '["历史文化", "休闲购物"]', '["博物馆", "美食"]', '验证用户', '16d7a4fca7442dda3ad93c9a726597e4', NULL, 'user', '2026-02-05 10:03:30', 'verify_user');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('6984a9276293245e039e6c68', NULL, NULL, '2026-02-05 14:28:55', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1770301735502');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('6984a9276293245e039e6c69', NULL, NULL, '2026-02-05 14:28:55', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1770301735636');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('6984a9276293245e039e6c6a', NULL, NULL, '2026-02-05 14:28:55', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1770301735707');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('6984a9276293245e039e6c6b', NULL, NULL, '2026-02-05 14:28:55', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1770301735839');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('6984a9276293245e039e6c6c', NULL, NULL, '2026-02-05 14:28:55', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1770301735859');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('6984a9276293245e039e6c6d', NULL, NULL, '2026-02-05 14:28:55', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1770301735900');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('6984a9276293245e039e6c71', NULL, NULL, '2026-02-05 14:28:55', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1770301735998');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('6984a9286293245e039e6c72', NULL, NULL, '2026-02-05 14:28:56', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1770301736025');
INSERT INTO `users` (`_id`, `avatar`, `budgetPreference`, `createTime`, `email`, `interestCategories`, `interestTags`, `nickname`, `password`, `phone`, `role`, `updateTime`, `username`) VALUES ('6984a9286293245e039e6c73', NULL, NULL, '2026-02-05 14:28:56', NULL, NULL, NULL, '测试用户', 'test123', NULL, NULL, NULL, 'test_user_1770301736047');

-- ============================================
-- 表: weather
-- 文档数量: 4
-- ============================================

DROP TABLE IF EXISTS `weather`;
CREATE TABLE `weather` (
  `_id` VARCHAR(24) PRIMARY KEY,
  `city` VARCHAR(255) NULL,
  `createTime` DATETIME NULL,
  `date` VARCHAR(255) NULL,
  `humidity` DOUBLE NULL,
  `temperature` DOUBLE NULL,
  `temperatureUnit` VARCHAR(255) NULL,
  `updateTime` DATETIME NULL,
  `weatherCondition` VARCHAR(255) NULL,
  `windDirection` VARCHAR(255) NULL,
  `windSpeed` DOUBLE NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 插入 4 条数据
INSERT INTO `weather` (`_id`, `city`, `createTime`, `date`, `humidity`, `temperature`, `temperatureUnit`, `updateTime`, `weatherCondition`, `windDirection`, `windSpeed`) VALUES ('695cd5fb65e8fe169280f703', '澳门', '2026-01-06 09:29:31', '2026-01-06', 60.0, 25.0, '°C', '2026-01-06 09:29:31', '晴', '东风', 3.0);
INSERT INTO `weather` (`_id`, `city`, `createTime`, `date`, `humidity`, `temperature`, `temperatureUnit`, `updateTime`, `weatherCondition`, `windDirection`, `windSpeed`) VALUES ('695d31801477c31ac4b121d6', '香港', '2026-01-06 16:00:00', '2026-01-07', 48.0, 11.0, '°C', '2026-01-06 16:00:00', '晴', '无持续风向', 56.0);
INSERT INTO `weather` (`_id`, `city`, `createTime`, `date`, `humidity`, `temperature`, `temperatureUnit`, `updateTime`, `weatherCondition`, `windDirection`, `windSpeed`) VALUES ('695d31801477c31ac4b121d7', '广州', '2026-01-06 16:00:00', '2026-01-07', 54.0, 10.0, '°C', '2026-01-06 16:00:00', '晴', '东风', 34.0);
INSERT INTO `weather` (`_id`, `city`, `createTime`, `date`, `humidity`, `temperature`, `temperatureUnit`, `updateTime`, `weatherCondition`, `windDirection`, `windSpeed`) VALUES ('695d31801477c31ac4b121d8', '深圳', '2026-01-06 16:00:00', '2026-01-07', 53.0, 9.0, '°C', '2026-01-06 16:00:00', '晴', '北风', 45.0);
