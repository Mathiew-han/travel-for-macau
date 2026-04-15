/*
 Navicat Premium Dump Script

 Source Server         : demo1
 Source Server Type    : MongoDB
 Source Server Version : 40430 (4.4.30)
 Source Host           : localhost:27017
 Source Schema         : macau_travel

 Target Server Type    : MongoDB
 Target Server Version : 40430 (4.4.30)
 File Encoding         : 65001

 Date: 08/02/2026 13:42:50
*/


// ----------------------------
// Collection structure for attractions
// ----------------------------
db.getCollection("attractions").drop();
db.createCollection("attractions");
db.getCollection("attractions").createIndex({
    name: Int32("1")
}, {
    name: "name"
});

// ----------------------------
// Documents of attractions
// ----------------------------
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80110"),
    name: "澳门历史城区",
    nameEn: "Historic Centre of Macau",
    description: "澳门历史城区是中国现存的最古老的西式建筑遗产，是东西方建筑艺术的综合体现。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.55,
    latitude: 22.1987,
    popularity: Int32("95"),
    image: "/api/images/macau_historic_centre_1.jpg",
    images: "/api/images/macau_historic_centre_1.jpg",
    category: "历史文化",
    tags: "世界遗产,历史,文化",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: true,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80111"),
    name: "大三巴牌坊",
    nameEn: "Ruins of St. Paul's",
    description: "大三巴牌坊是澳门的地标性建筑，原为圣保禄教堂前壁，于1835年大火后仅存前壁。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.54086,
    latitude: 22.19746,
    popularity: Int32("98"),
    image: "/api/images/ruins_of_st_pauls_1.jpg",
    images: "/api/images/ruins_of_st_pauls_1.jpg",
    category: "历史遗迹",
    tags: "历史,世界遗产,地标,户外",
    indoor: false,
    openingHours: "09:00-18:00（17:30后停止入场）",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "未注明",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: true,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-02-05T09:10:03.404Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80112"),
    name: "澳门塔",
    nameEn: "Macau Tower",
    description: "澳门塔高338米，是世界第十高的独立塔，可俯瞰澳门全景，还能体验刺激的高空弹跳。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.5456,
    latitude: 22.1902,
    popularity: Int32("92"),
    image: "/api/images/macau_tower_1.jpg",
    images: "/api/images/macau_tower_1.jpg",
    category: "观光娱乐",
    tags: "地标,观景,刺激",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: true,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80113"),
    name: "威尼斯人度假村",
    nameEn: "The Venetian",
    description: "威尼斯人度假村是亚洲最大的度假村之一，拥有豪华酒店、购物中心、赌场和运河景观。",
    district: "路氹城",
    address: "路氹城区域",
    longitude: 113.5674,
    latitude: 22.1443,
    popularity: Int32("97"),
    image: "/api/images/the_venetian_macau_1.jpg",
    images: "/api/images/the_venetian_macau_1.jpg",
    category: "休闲购物",
    tags: "购物,娱乐,美食",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: true,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80114"),
    name: "妈阁庙",
    nameEn: "A-Ma Temple",
    description: "妈阁庙是澳门最古老的庙宇，供奉着妈祖，是澳门信仰文化的重要象征。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.53127,
    latitude: 22.18607,
    popularity: Int32("88"),
    image: "/api/images/ama_temple_1.jpg",
    images: "/api/images/ama_temple_1.jpg",
    category: "宗教文化",
    tags: "宗教,历史,世界遗产,户外",
    indoor: false,
    openingHours: "07:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "未注明",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-02-05T09:10:03.404Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80115"),
    name: "渔人码头",
    nameEn: "Macau Fisherman's Wharf",
    description: "渔人码头是澳门著名旅游景点，融合了古罗马斗兽场、唐城等主题景区。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.5602,
    latitude: 22.1985,
    popularity: Int32("85"),
    image: "/api/images/fishermans_wharf_1.jpg",
    images: "/api/images/fishermans_wharf_1.jpg",
    category: "观光娱乐",
    tags: "摄影,休闲,美食",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80116"),
    name: "葡京赌场",
    nameEn: "Lisboa Casino",
    description: "澳门最著名的赌场之一，建筑独特，是澳门的标志性建筑。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.543,
    latitude: 22.195,
    popularity: Int32("91"),
    image: "/api/images/lisboa_casino_1.jpg",
    images: "/api/images/lisboa_casino_1.jpg",
    category: "休闲娱乐",
    tags: "赌场,娱乐,建筑",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80117"),
    name: "黑沙海滩",
    nameEn: "Hac Sa Beach",
    description: "澳门唯一的天然海滩，沙质细腻呈黑色，是游客必去的度假胜地。",
    district: "路环",
    address: "路环区域",
    longitude: 113.585,
    latitude: 22.12,
    popularity: Int32("82"),
    image: "/api/images/hac_sa_beach_1.jpg",
    images: "/api/images/hac_sa_beach_1.jpg",
    category: "休闲度假",
    tags: "海滩,度假,摄影",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80118"),
    name: "龙环葡韵",
    nameEn: "Taipa Houses-Museum",
    description: "澳门最具代表性的葡式建筑群，现为博物馆，展示澳门的历史文化。",
    district: "路氹城",
    address: "路氹城区域",
    longitude: 113.572,
    latitude: 22.152,
    popularity: Int32("80"),
    image: "/api/images/taipa_houses_1.jpg",
    images: "/api/images/taipa_houses_1.jpg",
    category: "历史文化",
    tags: "建筑,博物馆,文化",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d80119"),
    name: "永利皇宫",
    nameEn: "Wynn Macau",
    description: "澳门最豪华的度假村之一，拥有世界级的酒店、购物和娱乐设施。",
    district: "路氹城",
    address: "路氹城区域",
    longitude: 113.569,
    latitude: 22.148,
    popularity: Int32("94"),
    image: "/api/images/wynn_macau_1.jpg",
    images: "/api/images/wynn_macau_1.jpg",
    category: "休闲购物",
    tags: "购物,娱乐,美食",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: true,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d8011a"),
    name: "圣老楞佐教堂",
    nameEn: "Church of St. Lawrence",
    description: "澳门最古老的教堂之一，建于16世纪，是澳门宗教建筑的瑰宝。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.538,
    latitude: 22.192,
    popularity: Int32("75"),
    image: "/api/images/church_of_st_lawrence_1.jpg",
    images: "/api/images/church_of_st_lawrence_1.jpg",
    category: "历史文化",
    tags: "教堂,宗教,建筑",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d8011b"),
    name: "澳门科学馆",
    nameEn: "Macau Science Centre",
    description: "澳门最大的科学馆，拥有多个展厅和互动展品，适合全家游览。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.548,
    latitude: 22.185,
    popularity: Int32("78"),
    image: "/api/images/macau_science_centre_1.jpg",
    images: "/api/images/macau_science_centre_1.jpg",
    category: "教育娱乐",
    tags: "科学,教育,娱乐",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d8011c"),
    name: "澳门美术馆",
    nameEn: "Macau Museum of Art",
    description: "澳门最重要的艺术机构，展示中国和国际艺术作品。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.542,
    latitude: 22.188,
    popularity: Int32("72"),
    image: "/api/images/macau_museum_of_art_1.jpg",
    images: "/api/images/macau_museum_of_art_1.jpg",
    category: "文化艺术",
    tags: "艺术,美术,文化",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d8011d"),
    name: "路氹城",
    nameEn: "Cotai Strip",
    description: "澳门最新的发展区域，汇集了众多豪华酒店、购物中心和娱乐设施。",
    district: "路氹城",
    address: "路氹城区域",
    longitude: 113.57,
    latitude: 22.145,
    popularity: Int32("91"),
    image: "/api/images/cotai_strip_1.jpg",
    images: "/api/images/cotai_strip_1.jpg",
    category: "休闲购物",
    tags: "购物,娱乐,美食",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: true,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d8011e"),
    name: "澳门博物馆",
    nameEn: "Macao Museum",
    description: "澳门最重要的博物馆，展示澳门的历史、文化和自然资源。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.54215,
    latitude: 22.19715,
    popularity: Int32("79"),
    image: "/api/images/macau_museum_1.jpg",
    images: "/api/images/macau_museum_1.jpg",
    category: "博物馆",
    tags: "历史,文化,室内",
    indoor: true,
    openingHours: "10:00-18:00（17:30后停止入场，周一闭馆）",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "未注明",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-02-05T09:10:03.404Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("697a1147d7a4ea4c37d8011f"),
    name: "观音堂",
    nameEn: "Kun Iam Temple",
    description: "澳门最古老的庙宇之一，供奉观音菩萨，是澳门信仰文化的重要象征。",
    district: "澳门半岛",
    address: "澳门半岛区域",
    longitude: 113.536,
    latitude: 22.194,
    popularity: Int32("76"),
    image: "/api/images/kun_iam_temple_1.jpg",
    images: "/api/images/kun_iam_temple_1.jpg",
    category: "历史文化",
    tags: "宗教,历史,文化",
    indoor: false,
    openingHours: "09:00-18:00",
    openingRemarks: "建议游览时间：2-3小时",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,轮椅通道",
    contactPhone: "+853 2833 3000",
    website: "https://www.macautourism.gov.mo/",
    recommended: false,
    createTime: ISODate("2026-01-28T13:38:15.285Z"),
    updateTime: ISODate("2026-01-28T13:38:15.285Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.AttractionDocument"
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("69845e6bf01eaeb5ccdd5d66"),
    name: "议事亭前地",
    admissionFee: "未注明",
    category: "广场",
    createTime: ISODate("2026-02-05T09:10:03.404Z"),
    district: "澳门半岛",
    image: "/api/images/1920px-Macau_-_Senado_Square.jpg",
    images: "/api/images/1920px-Macau_-_Senado_Square.jpg",
    indoor: false,
    isDeleted: false,
    latitude: 22.19384,
    longitude: 113.54,
    nameEn: "Senado Square",
    openingHours: "24小时开放",
    popularity: 0,
    tags: "历史,世界遗产,地标,户外",
    updateTime: ISODate("2026-02-05T09:10:03.404Z")
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("69845e6bf01eaeb5ccdd5d69"),
    name: "东望洋炮台",
    admissionFee: "未注明",
    category: "历史遗迹",
    createTime: ISODate("2026-02-05T09:10:03.404Z"),
    district: "澳门半岛",
    image: "/api/images/Guia_Fortress_Lighthouse.jpg",
    images: "/api/images/Guia_Fortress_Lighthouse.jpg",
    indoor: false,
    isDeleted: false,
    latitude: 22.19653,
    longitude: 113.5497,
    nameEn: "Guia Fortress",
    openingHours: "09:00-18:00（17:30后停止入场）",
    popularity: 0,
    tags: "历史,世界遗产,观景,户外",
    updateTime: ISODate("2026-02-05T09:10:03.404Z")
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("69845e6bf01eaeb5ccdd5d6b"),
    name: "大炮台",
    admissionFee: "未注明",
    category: "历史遗迹",
    createTime: ISODate("2026-02-05T09:10:03.404Z"),
    district: "澳门半岛",
    image: "/api/images/1920px-Mount_Fortress_Signage_2C_Macau__285235022290_29.jpg",
    images: "/api/images/1920px-Mount_Fortress_Signage_2C_Macau__285235022290_29.jpg",
    indoor: false,
    isDeleted: false,
    latitude: 22.19703,
    longitude: 113.54237,
    nameEn: "Mount Fortress",
    openingHours: "07:00-19:00",
    popularity: 0,
    tags: "历史,世界遗产,观景,户外",
    updateTime: ISODate("2026-02-05T09:10:03.404Z")
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("69845e6bf01eaeb5ccdd5d6e"),
    name: "澳门大赛车博物馆",
    address: "Rua Luís Gonzaga Gomes 431, Macau",
    admissionFee: "成人票 MOP 40(居民)/80(非居民)，优惠票 MOP 20(居民)/40(非居民)，部分人群免费",
    category: "博物馆",
    createTime: ISODate("2026-02-05T09:10:03.404Z"),
    district: "澳门半岛",
    image: "/api/images/1920px-Macao_Grand_Prix_Museum_20-07-2023.jpg",
    images: "/api/images/1920px-Macao_Grand_Prix_Museum_20-07-2023.jpg",
    indoor: true,
    isDeleted: false,
    latitude: 22.1945556,
    longitude: 113.5530028,
    nameEn: "Macao Grand Prix Museum",
    openingHours: "10:00-18:00（17:30后停止入场，周二闭馆）",
    popularity: 0,
    tags: "赛车,博物馆,室内,收费",
    updateTime: ISODate("2026-02-05T09:10:03.404Z")
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("69845e6bf01eaeb5ccdd5d70"),
    name: "澳门艺术博物馆",
    address: "Avenida Xian Xing Hai, Macau",
    admissionFee: "免费",
    category: "博物馆",
    createTime: ISODate("2026-02-05T09:10:03.404Z"),
    district: "澳门半岛",
    image: "/api/images/1920px-Macao_Museum_of_Art_01.JPG",
    images: "/api/images/1920px-Macao_Museum_of_Art_01.JPG",
    indoor: true,
    isDeleted: false,
    latitude: 22.1889028,
    longitude: 113.5546944,
    nameEn: "Macao Museum of Art",
    openingHours: "10:00-19:00（18:30后停止入场，周一闭馆）",
    popularity: 0,
    tags: "艺术,博物馆,室内,免费",
    updateTime: ISODate("2026-02-05T09:10:03.404Z")
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("69845e6bf01eaeb5ccdd5d72"),
    name: "澳门回归贺礼陈列馆",
    address: "Avenida Xian Xing Hai, Macau",
    admissionFee: "免费",
    category: "博物馆",
    createTime: ISODate("2026-02-05T09:10:03.404Z"),
    district: "澳门半岛",
    image: "/api/images/1920px-Handover_Gifts_Museum_of_Macao_01.JPG",
    images: "/api/images/1920px-Handover_Gifts_Museum_of_Macao_01.JPG",
    indoor: true,
    isDeleted: false,
    latitude: 22.18996,
    longitude: 113.55412,
    nameEn: "Handover Gifts Museum of Macao",
    openingHours: "10:00-19:00（18:30后停止入场，周一闭馆）",
    popularity: 0,
    tags: "历史,文化,室内,免费",
    updateTime: ISODate("2026-02-05T09:10:03.404Z")
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("69845e6bf01eaeb5ccdd5d74"),
    name: "龙环葡韵住宅式博物馆",
    address: "Avenida Carlos da Maia, Taipa, Macau",
    admissionFee: "免费",
    category: "博物馆",
    createTime: ISODate("2026-02-05T09:10:03.404Z"),
    district: "氹仔",
    image: "/api/images/1920px-Taipa_Houses_Museum__E5_87_BC_E4_BB_94_E4_BD_8F_E5_AE_85_E5_BC_8F_E5_8D_9A_E7_89_A9_E9_A4_A8_-_panoramio__284_29.jpg",
    images: "/api/images/1920px-Taipa_Houses_Museum__E5_87_BC_E4_BB_94_E4_BD_8F_E5_AE_85_E5_BC_8F_E5_8D_9A_E7_89_A9_E9_A4_A8_-_panoramio__284_29.jpg",
    indoor: true,
    isDeleted: false,
    latitude: 22.15394,
    longitude: 113.55973,
    nameEn: "Taipa Houses-Museum",
    openingHours: "10:00-18:00（17:30后停止入场，周一闭馆）",
    popularity: 0,
    tags: "建筑,历史,博物馆,室内,免费",
    updateTime: ISODate("2026-02-05T09:10:03.404Z")
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("69845e6bf01eaeb5ccdd5d76"),
    name: "圣多明我教堂",
    admissionFee: "未注明",
    category: "宗教建筑",
    createTime: ISODate("2026-02-05T09:10:03.404Z"),
    district: "澳门半岛",
    image: "/api/images/1920px-St._Dominic_27s_Church_2C_Macau__28Ank_lunar_29_02.jpg",
    images: "/api/images/1920px-St._Dominic_27s_Church_2C_Macau__28Ank_lunar_29_02.jpg",
    indoor: true,
    isDeleted: false,
    latitude: 22.19484,
    longitude: 113.54038,
    nameEn: "St. Dominic's Church",
    openingHours: "10:00-18:00",
    popularity: 0,
    tags: "宗教,历史,世界遗产,室内",
    updateTime: ISODate("2026-02-05T09:10:03.404Z")
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("6987574c345bdaaaf571da4b"),
    name: "玫瑰堂",
    nameEn: "St. Dominic's Church",
    description: "澳门历史城区世界遗产之一，始建于1587年，巴洛克风格天主教堂，因供奉玫瑰圣母而得名。教堂外观为淡黄色，内部装饰华丽，有精美的祭坛、壁画及彩绘玻璃。现为澳门博物馆一部分，设有圣物宝库，展示宗教艺术品。游览建议：参加教堂弥撒体验宗教文化，与议事亭前地、大三巴牌坊串联参观。",
    district: "澳门半岛",
    address: "澳门半岛板樟堂前地",
    longitude: 113.54775,
    latitude: 22.19692,
    popularity: Int32("88"),
    image: "/api/images/historic_centre_1.jpg",
    images: "/api/images/historic_centre_1.jpg",
    category: "历史文化",
    tags: "世界遗产,宗教,教堂,博物馆,历史,免费,室内",
    indoor: true,
    openingHours: "10:00-18:00（周一至周六），14:00-18:00（周日）",
    openingRemarks: "弥撒时间：周六18:00，周日10:00、11:30（粤语），16:00（英语）",
    admissionFee: "免费",
    facilities: "洗手间,无障碍通道,纪念品商店,讲解服务",
    contactPhone: "+853 2837 8104",
    website: "https://www.macaumuseum.gov.mo/zh/exhibitions/churches/st-dominics-church/",
    recommended: true,
    userId: null,
    createTime: ISODate("2026-02-07T23:16:28.784Z"),
    updateTime: ISODate("2026-02-07T23:16:28.784Z"),
    isDeleted: false
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("6987574c345bdaaaf571da4c"),
    name: "澳门威尼斯人度假村酒店",
    nameEn: "The Venetian Macao Resort Hotel",
    description: "路氹城大型综合度假村，以意大利威尼斯为主题，拥有人造运河、贡多拉船、圣马可广场等复刻景观。内设大型赌场、购物中心、会议中心及多家餐厅，提供一站式娱乐体验。游览建议：乘坐贡多拉船游览运河，欣赏街头表演，购物可前往大运河购物中心，适合家庭与情侣度假。",
    district: "路氹城",
    address: "路氹连贯公路",
    longitude: 113.5778,
    latitude: 22.14685,
    popularity: Int32("95"),
    image: "/api/images/the_venetian_macau_1.jpg",
    images: "/api/images/the_venetian_macau_1.jpg",
    category: "休闲度假",
    tags: "度假村,酒店,购物,娱乐,亲子,情侣约会,室内+户外",
    indoor: false,
    openingHours: "全天开放",
    openingRemarks: "赌场仅对21岁以上游客开放，贡多拉船营业时间10:00-22:00",
    admissionFee: "免费入场，部分设施收费",
    facilities: "酒店,赌场,购物中心,餐厅,游泳池,SPA,会议中心,停车场",
    contactPhone: "+853 2882 8888",
    website: "https://www.venetianmacao.com/",
    recommended: true,
    userId: null,
    createTime: ISODate("2026-02-07T23:16:28.8Z"),
    updateTime: ISODate("2026-02-07T23:16:28.8Z"),
    isDeleted: false
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("6987574c345bdaaaf571da4d"),
    name: "官也街",
    nameEn: "Cotai Strip",
    description: "氹仔著名美食与手信街，长约115米，汇集多家澳门特色小吃店与手信店，如莫义记榴莲雪糕、安德鲁饼店、钜记手信等。街道建筑充满葡式风情，色彩鲜艳，是澳门网红打卡地。游览建议：空腹前往品尝多种美食，购买手信可比较多家价格，周边有龙环葡韵住宅式博物馆、氹仔旧城区等景点。",
    district: "氹仔",
    address: "氹仔官也街",
    longitude: 113.5683,
    latitude: 22.15635,
    popularity: Int32("90"),
    image: "/api/images/cotai_strip_1.jpg",
    images: "/api/images/cotai_strip_1.jpg",
    category: "休闲购物",
    tags: "美食,购物,手信,网红打卡,本地人推荐,免费,户外",
    indoor: false,
    openingHours: "全天开放",
    openingRemarks: "商铺营业时间一般为10:00-21:00，部分小吃店营业至深夜",
    admissionFee: "免费",
    facilities: "洗手间,长椅,无障碍通道,免费Wi-Fi",
    contactPhone: "+853 2882 7169",
    website: "https://www.macaotourism.gov.mo/zh/attractions/cotai-strip/",
    recommended: true,
    userId: null,
    createTime: ISODate("2026-02-07T23:16:28.8Z"),
    updateTime: ISODate("2026-02-07T23:16:28.8Z"),
    isDeleted: false
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("6987574c345bdaaaf571da4e"),
    name: "东望洋灯塔",
    nameEn: "Guia Lighthouse",
    description: "澳门历史城区世界遗产之一，中国沿海第一座现代灯塔，始建于1865年，位于东望洋山山顶。灯塔高15米，白色圆柱形建筑，至今仍在运作。周边有东望洋炮台、圣母雪地殿教堂等景点。游览建议：登顶灯塔俯瞰澳门全景，参观炮台了解澳门军事历史，教堂内有精美的壁画值得一看。",
    district: "澳门半岛",
    address: "澳门半岛东望洋山山顶",
    longitude: 113.5602,
    latitude: 22.2068,
    popularity: Int32("80"),
    image: "/api/images/historic_centre_1.jpg",
    images: "/api/images/historic_centre_1.jpg",
    category: "历史文化",
    tags: "世界遗产,历史,建筑,观景台,免费,户外",
    indoor: false,
    openingHours: "10:00-17:00（周六、周日及公众假期），周一至周五不开放",
    openingRemarks: "灯塔内部仅在特定开放日允许参观，需提前查询文化局公告",
    admissionFee: "免费",
    facilities: "洗手间,长椅,观景台,无障碍通道",
    contactPhone: "+853 2835 5444",
    website: "https://www.culturalheritage.mo/zh/monuments/guia-fortress-lighthouse-and-church/",
    recommended: true,
    userId: null,
    createTime: ISODate("2026-02-07T23:16:28.801Z"),
    updateTime: ISODate("2026-02-07T23:16:28.801Z"),
    isDeleted: false
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("6987574c345bdaaaf571da4f"),
    name: "新濠影汇8字摩天轮",
    nameEn: "The Parisian Macao Eiffel Tower",
    description: "全球首个『8』字形摩天轮，高悬于新濠影汇两栋大楼之间，高130米，设计源自好莱坞电影场景。每个吊舱可容纳10人，提供360度全景视野，可欣赏路氹城及澳门全景。游览建议：夜晚乘坐欣赏城市灯光，与巴黎人铁塔形成对比，适合情侣约会与摄影爱好者。",
    district: "路氹城",
    address: "路氹连贯公路新濠影汇",
    longitude: 113.5752,
    latitude: 22.1418,
    popularity: Int32("90"),
    image: "/api/images/macau_tower_1.jpg",
    images: "/api/images/macau_tower_1.jpg",
    category: "观光娱乐",
    tags: "地标,摩天轮,夜景,拍照,情侣约会,高端,户外",
    indoor: false,
    openingHours: "12:00-22:00",
    openingRemarks: "最后入场时间为21:30，遇恶劣天气可能关闭",
    admissionFee: "成人MOP 100，儿童MOP 70，老人MOP 70",
    facilities: "吊舱,观景台,纪念品商店,洗手间,停车场",
    contactPhone: "+853 8865 6688",
    website: "https://www.studiocity-macau.com/zh/attractions/the-bubble/",
    recommended: true,
    userId: null,
    createTime: ISODate("2026-02-07T23:16:28.802Z"),
    updateTime: ISODate("2026-02-07T23:16:28.802Z"),
    isDeleted: false
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("6987574c345bdaaaf571da50"),
    name: "郑家大屋",
    nameEn: "Mandarin's House",
    description: "澳门历史城区世界遗产之一，清代著名思想家郑观应故居，中式传统建筑融合西方元素，占地约4000平方米，由多个庭院组成。建筑保存完好，展示清代澳门富商生活场景，现作为文化场所举办展览与活动。游览建议：参加导览服务了解建筑历史与郑观应生平，周边有亚婆井前地、圣老楞佐教堂等景点。",
    district: "澳门半岛",
    address: "澳门半岛龙头左巷10号",
    longitude: 113.5435,
    latitude: 22.1928,
    popularity: Int32("75"),
    image: "/api/images/historic_centre_1.jpg",
    images: "/api/images/historic_centre_1.jpg",
    category: "历史文化",
    tags: "世界遗产,历史,建筑,文化,免费,户外+室内",
    indoor: false,
    openingHours: "10:00-18:00（周二至周日），周一闭馆",
    openingRemarks: "17:30后停止入场，公众假期开放，免费导览服务时间为11:00、15:00",
    admissionFee: "免费",
    facilities: "游客中心,洗手间,无障碍通道,纪念品商店,展览区",
    contactPhone: "+853 2835 5444",
    website: "https://www.culturalheritage.mo/zh/monuments/mandarins-house/",
    recommended: true,
    userId: null,
    createTime: ISODate("2026-02-07T23:16:28.802Z"),
    updateTime: ISODate("2026-02-07T23:16:28.802Z"),
    isDeleted: false
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("6987574c345bdaaaf571da51"),
    name: "路环安德鲁饼店",
    nameEn: "Lord Stow's Bakery",
    description: "澳门葡式蛋挞发源地，1989年由英国人安德鲁创办，位于路环市区。蛋挞外皮酥脆，内馅嫩滑，是澳门必尝美食。饼店保留传统制作工艺，环境简约，提供堂食与外卖服务。游览建议：搭配咖啡品尝蛋挞，购买新鲜出炉产品，周边有圣方济各堂、路环图书馆等景点，适合慢游体验。",
    district: "路环",
    address: "路环计单奴街8号",
    longitude: 113.5708,
    latitude: 22.1325,
    popularity: Int32("85"),
    image: "/api/images/lord_stows_bakery_1.jpg",
    images: "/api/images/lord_stows_bakery_1.jpg",
    category: "美食餐饮",
    tags: "美食,蛋挞,手信,本地人推荐,经济,室内+户外",
    indoor: false,
    openingHours: "08:00-19:00",
    openingRemarks: "蛋挞新鲜出炉时间一般为10:00、14:00、16:00，建议提前前往",
    admissionFee: "蛋挞MOP 12/个，其他产品价格不等",
    facilities: "堂食区,外卖服务,洗手间,停车场",
    contactPhone: "+853 2888 2534",
    website: "https://www.lordstows.com/",
    recommended: true,
    userId: null,
    createTime: ISODate("2026-02-07T23:16:28.802Z"),
    updateTime: ISODate("2026-02-07T23:16:28.802Z"),
    isDeleted: false
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("6987574c345bdaaaf571da52"),
    name: "路环圣方济各堂",
    nameEn: "St. Francis Xavier's Church",
    description: "路环标志性建筑，建于1928年，巴洛克风格教堂，外观为白色，内部装饰简洁优雅。教堂与周润发电影《赌神》结尾场景相关，成为影迷打卡地。周边有安德鲁饼店、路环图书馆等景点，环境宁静，适合慢游。游览建议：参观教堂内部，欣赏建筑细节，漫步路环市区，体验澳门宁静一面。",
    district: "路环",
    address: "路环计单奴街",
    longitude: 113.5705,
    latitude: 22.1322,
    popularity: Int32("70"),
    image: "/api/images/historic_centre_1.jpg",
    images: "/api/images/historic_centre_1.jpg",
    category: "历史文化",
    tags: "宗教,教堂,历史,电影取景地,免费,户外+室内",
    indoor: false,
    openingHours: "09:00-17:00",
    openingRemarks: "弥撒时间：周日10:00（粤语），16:00（英语）",
    admissionFee: "免费",
    facilities: "洗手间,无障碍通道,讲解服务",
    contactPhone: "+853 2888 2271",
    website: "https://www.catholic.org.mo/parish/st-francis-xavier/",
    recommended: true,
    userId: null,
    createTime: ISODate("2026-02-07T23:16:28.803Z"),
    updateTime: ISODate("2026-02-07T23:16:28.803Z"),
    isDeleted: false
} ]);
db.getCollection("attractions").insert([ {
    _id: ObjectId("6987574c345bdaaaf571da53"),
    name: "氹仔嘉模教堂",
    nameEn: "Taipa Village Church",
    description: "氹仔历史建筑，建于1885年，哥特式风格教堂，外观为白色，内部装饰简洁。教堂位于嘉模公园内，周边环境优美，是氹仔重要宗教场所。游览建议：参观教堂后漫步嘉模公园，欣赏园林景观，周边有官也街、龙环葡韵等景点，适合串联游览。",
    district: "氹仔",
    address: "氹仔嘉模前地",
    longitude: 113.5665,
    latitude: 22.1538,
    popularity: Int32("70"),
    image: "/api/images/historic_centre_1.jpg",
    images: "/api/images/historic_centre_1.jpg",
    category: "历史文化",
    tags: "宗教,教堂,历史,建筑,免费,户外+室内",
    indoor: false,
    openingHours: "10:00-17:00（周二至周日），周一闭馆",
    openingRemarks: "弥撒时间：周日10:00（粤语），16:00（英语）",
    admissionFee: "免费",
    facilities: "洗手间,无障碍通道,讲解服务,花园",
    contactPhone: "+853 2882 7169",
    website: "https://www.catholic.org.mo/parish/taipa-village/",
    recommended: true,
    userId: null,
    createTime: ISODate("2026-02-07T23:16:28.803Z"),
    updateTime: ISODate("2026-02-07T23:16:28.803Z"),
    isDeleted: false
} ]);

// ----------------------------
// Collection structure for favorites
// ----------------------------
db.getCollection("favorites").drop();
db.createCollection("favorites");
db.getCollection("favorites").createIndex({
    userId: Int32("1"),
    attractionId: Int32("1")
}, {
    name: "user_attraction_idx",
    unique: true
});
db.getCollection("favorites").createIndex({
    userId: Int32("1")
}, {
    name: "userId"
});
db.getCollection("favorites").createIndex({
    attractionId: Int32("1")
}, {
    name: "attractionId"
});

// ----------------------------
// Documents of favorites
// ----------------------------
db.getCollection("favorites").insert([ {
    _id: ObjectId("695d163d64c3c239a32f1d49"),
    userId: "695cd65d65e8fe169280f704",
    attractionId: "695d163d64c3c239a32f1d44",
    attractionName: "大三巴牌坊",
    createTime: ISODate("2026-01-06T14:03:41.913Z"),
    visitStatus: "未游览",
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("6976241e4c079e42a45aaae7"),
    userId: "6976241e4c079e42a45aaae6",
    attractionId: "695d163d64c3c239a32f1d43",
    createTime: ISODate("2026-01-25T14:09:34.789Z"),
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("6976241e4c079e42a45aaae8"),
    userId: "6976241e4c079e42a45aaae6",
    attractionId: "695d163d64c3c239a32f1d44",
    createTime: ISODate("2026-01-25T14:09:34.799Z"),
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("6976241e4c079e42a45aaae9"),
    userId: "6976241e4c079e42a45aaae6",
    attractionId: "695d163d64c3c239a32f1d45",
    createTime: ISODate("2026-01-25T14:09:34.801Z"),
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("697642a8cff77509e4365451"),
    userId: "697634fc42b0d22c6d2bee98",
    attractionId: "695d163d64c3c239a32f1d44",
    attractionName: "大三巴牌坊",
    createTime: ISODate("2026-01-25T16:19:52.701Z"),
    visitStatus: "未游览",
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("69764315527be91168a5f1b1"),
    userId: "69764315527be91168a5f1b0",
    attractionId: "695d163d64c3c239a32f1d43",
    createTime: ISODate("2026-01-25T16:21:41.89Z"),
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("69764315527be91168a5f1b2"),
    userId: "69764315527be91168a5f1b0",
    attractionId: "695d163d64c3c239a32f1d44",
    createTime: ISODate("2026-01-25T16:21:41.902Z"),
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("69764315527be91168a5f1b3"),
    userId: "69764315527be91168a5f1b0",
    attractionId: "695d163d64c3c239a32f1d45",
    createTime: ISODate("2026-01-25T16:21:41.907Z"),
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("6976433c22ddde4422bcc2f3"),
    userId: "697634fc42b0d22c6d2bee98",
    attractionId: "695d163d64c3c239a32f1d43",
    attractionName: "澳门历史城区",
    createTime: ISODate("2026-01-25T16:22:20.483Z"),
    visitStatus: "未游览",
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("697a00adbe49cc146e66e6c3"),
    userId: "697634fc42b0d22c6d2bee98",
    attractionId: "695d163d64c3c239a32f1d48",
    attractionName: "渔人码头",
    createTime: ISODate("2026-01-28T12:27:25.074Z"),
    visitStatus: "未游览",
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("697a05fdcd39e674212dd41c"),
    userId: "697a05e0cd39e674212dd41b",
    attractionId: "695d163d64c3c239a32f1d44",
    attractionName: "大三巴牌坊",
    createTime: ISODate("2026-01-28T12:50:05.832Z"),
    visitStatus: "未游览",
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("697a17eed7a4ea4c37d80121"),
    userId: "697a05e0cd39e674212dd41b",
    attractionId: "697a1147d7a4ea4c37d80111",
    attractionName: "大三巴牌坊",
    createTime: ISODate("2026-01-28T14:06:38.442Z"),
    visitStatus: "未游览",
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("698367d2fe014d4b9d4cdc0e"),
    userId: "697a05e0cd39e674212dd41b",
    attractionId: "697a1147d7a4ea4c37d80113",
    attractionName: "威尼斯人度假村",
    createTime: ISODate("2026-02-04T15:37:54.333Z"),
    visitStatus: "未游览",
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("6984a9276293245e039e6c6e"),
    userId: "6984a9276293245e039e6c6d",
    attractionId: "697a1147d7a4ea4c37d80110",
    createTime: ISODate("2026-02-05T14:28:55.919Z"),
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("6984a9276293245e039e6c6f"),
    userId: "6984a9276293245e039e6c6d",
    attractionId: "697a1147d7a4ea4c37d80111",
    createTime: ISODate("2026-02-05T14:28:55.94Z"),
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);
db.getCollection("favorites").insert([ {
    _id: ObjectId("6984a9276293245e039e6c70"),
    userId: "6984a9276293245e039e6c6d",
    attractionId: "697a1147d7a4ea4c37d80112",
    createTime: ISODate("2026-02-05T14:28:55.945Z"),
    _class: "com.jcen.tem.document.FavoriteDocument"
} ]);

// ----------------------------
// Collection structure for routes
// ----------------------------
db.getCollection("routes").drop();
db.createCollection("routes");

// ----------------------------
// Documents of routes
// ----------------------------
db.getCollection("routes").insert([ {
    _id: ObjectId("69836aaefe014d4b9d4cdc0f"),
    userId: "697a05e0cd39e674212dd41b",
    name: "威尼斯人度假村路线",
    description: "1个景点，步行路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80113"
    ],
    transportMode: "walking",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:50:06.427Z"),
    updateTime: ISODate("2026-02-04T15:50:06.427Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836ab1fe014d4b9d4cdc10"),
    userId: "697a05e0cd39e674212dd41b",
    name: "威尼斯人度假村路线",
    description: "1个景点，步行路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80113"
    ],
    transportMode: "walking",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:50:09.987Z"),
    updateTime: ISODate("2026-02-04T15:50:09.987Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836ab5fe014d4b9d4cdc11"),
    userId: "697a05e0cd39e674212dd41b",
    name: "威尼斯人度假村路线",
    description: "1个景点，步行路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80113"
    ],
    transportMode: "walking",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:50:13.305Z"),
    updateTime: ISODate("2026-02-04T15:50:13.305Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836ae7fe014d4b9d4cdc12"),
    userId: "697a05e0cd39e674212dd41b",
    name: "威尼斯人度假村路线",
    description: "1个景点，步行路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80113"
    ],
    transportMode: "walking",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:51:03.361Z"),
    updateTime: ISODate("2026-02-04T15:51:03.361Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836badfe014d4b9d4cdc13"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:21.833Z"),
    updateTime: ISODate("2026-02-04T15:54:21.833Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836baefe014d4b9d4cdc14"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:22.696Z"),
    updateTime: ISODate("2026-02-04T15:54:22.696Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836baffe014d4b9d4cdc15"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:23.347Z"),
    updateTime: ISODate("2026-02-04T15:54:23.347Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836baffe014d4b9d4cdc16"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:23.763Z"),
    updateTime: ISODate("2026-02-04T15:54:23.763Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836bb6fe014d4b9d4cdc17"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:30.048Z"),
    updateTime: ISODate("2026-02-04T15:54:30.048Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836bc2fe014d4b9d4cdc18"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:42.149Z"),
    updateTime: ISODate("2026-02-04T15:54:42.149Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836bc2fe014d4b9d4cdc19"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:42.568Z"),
    updateTime: ISODate("2026-02-04T15:54:42.568Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836bc2fe014d4b9d4cdc1a"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:42.78Z"),
    updateTime: ISODate("2026-02-04T15:54:42.78Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836bc2fe014d4b9d4cdc1b"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:42.948Z"),
    updateTime: ISODate("2026-02-04T15:54:42.948Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);
db.getCollection("routes").insert([ {
    _id: ObjectId("69836bc3fe014d4b9d4cdc1c"),
    userId: "697a05e0cd39e674212dd41b",
    name: "大三巴牌坊路线",
    description: "1个景点，驾车路线",
    attractionIds: [
        "697a1147d7a4ea4c37d80111"
    ],
    transportMode: "driving",
    strategy: "fastest",
    distance: 0,
    duration: Long("0"),
    viewCount: Int32("0"),
    shareCount: Int32("0"),
    isPublic: false,
    createTime: ISODate("2026-02-04T15:54:43.111Z"),
    updateTime: ISODate("2026-02-04T15:54:43.111Z"),
    isDeleted: false,
    _class: "com.jcen.tem.document.RouteDocument"
} ]);

// ----------------------------
// Collection structure for surveys
// ----------------------------
db.getCollection("surveys").drop();
db.createCollection("surveys");
db.getCollection("surveys").createIndex({
    userId: Int32("1")
}, {
    name: "userId"
});

// ----------------------------
// Documents of surveys
// ----------------------------
db.getCollection("surveys").insert([ {
    _id: ObjectId("69875f2d64e8235d005e17fc"),
    userId: "697a05e0cd39e674212dd41b",
    surveyId: "interest_survey_v1",
    answers: {
        travel_type: [
            "文化历史",
            "购物美食"
        ],
        budget_preference: "适中消费",
        venue_preference: "两者都喜欢",
        pace_preference: "适中节奏",
        must_have_tags: [
            "世界遗产",
            "地道美食"
        ]
    },
    interestCategories: [
        "历史文化",
        "休闲购物"
    ],
    interestTags: [
        "历史",
        "购物",
        "美食",
        "世界遗产"
    ],
    budgetPreference: "medium",
    submitTime: ISODate("2026-02-07T15:50:05.391Z"),
    updateTime: ISODate("2026-02-07T15:53:42.07Z"),
    _class: "com.jcen.tem.document.SurveyDocument"
} ]);
db.getCollection("surveys").insert([ {
    _id: ObjectId("698804a37ea1ba2ae0885eb4"),
    userId: "697634fc42b0d22c6d2bee98",
    surveyId: "interest_survey_v1",
    answers: {
        travel_type: [
            "自然风光",
            "购物美食"
        ],
        budget_preference: "视情况而定",
        venue_preference: "两者都喜欢",
        pace_preference: "适中节奏",
        must_have_tags: [
            "地道美食"
        ]
    },
    interestCategories: [
        "公园",
        "休闲购物"
    ],
    interestTags: [
        "自然",
        "购物",
        "美食"
    ],
    budgetPreference: "auto",
    submitTime: ISODate("2026-02-08T03:36:03.052Z"),
    updateTime: ISODate("2026-02-08T04:22:17.383Z"),
    _class: "com.jcen.tem.document.SurveyDocument"
} ]);

// ----------------------------
// Collection structure for transportation
// ----------------------------
db.getCollection("transportation").drop();
db.createCollection("transportation");
db.getCollection("transportation").createIndex({
    type: Int32("1")
}, {
    name: "type"
});

// ----------------------------
// Documents of transportation
// ----------------------------

// ----------------------------
// Collection structure for users
// ----------------------------
db.getCollection("users").drop();
db.createCollection("users");
db.getCollection("users").createIndex({
    username: Int32("1")
}, {
    name: "username",
    unique: true
});

// ----------------------------
// Documents of users
// ----------------------------
db.getCollection("users").insert([ {
    _id: ObjectId("697634fc42b0d22c6d2bee98"),
    username: "admin",
    password: "0192023a7bbd73250516f069df18b500",
    nickname: "管理员321321",
    email: "13213213",
    phone: "12321321",
    role: "admin",
    interestCategories: [
        "公园",
        "休闲购物"
    ],
    interestTags: [
        "自然",
        "购物",
        "美食"
    ],
    budgetPreference: "auto",
    createTime: ISODate("2026-01-25T15:21:32.697Z"),
    updateTime: ISODate("2026-02-08T04:22:17.409Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69764315527be91168a5f1ab"),
    username: "test_user_1769358101453",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-01-25T16:21:41.453Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69764315527be91168a5f1ac"),
    username: "test_user_1769358101584",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-01-25T16:21:41.584Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69764315527be91168a5f1ad"),
    username: "test_user_1769358101643",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-01-25T16:21:41.643Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69764315527be91168a5f1ae"),
    username: "test_user_1769358101771",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-01-25T16:21:41.771Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69764315527be91168a5f1af"),
    username: "test_user_1769358101803",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-01-25T16:21:41.803Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69764315527be91168a5f1b0"),
    username: "test_user_1769358101870",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-01-25T16:21:41.87Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69764315527be91168a5f1b4"),
    username: "test_user_1769358101951",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-01-25T16:21:41.951Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69764315527be91168a5f1b5"),
    username: "test_user_1769358101984",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-01-25T16:21:41.984Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69764316527be91168a5f1b6"),
    username: "test_user_1769358102009",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-01-25T16:21:42.009Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("697a05e0cd39e674212dd41b"),
    username: "jcen",
    password: "96e79218965eb72c92a549dd5a330112",
    nickname: "jcen13211",
    avatar: "/api/images/avatars/avatar_697a05e0cd39e674212dd41b_1769609791817.png",
    email: "11",
    phone: "11",
    role: "user",
    interestCategories: [
        "历史文化",
        "休闲购物"
    ],
    interestTags: [
        "历史",
        "购物",
        "美食",
        "世界遗产"
    ],
    budgetPreference: "medium",
    createTime: ISODate("2026-01-28T12:49:36.462Z"),
    updateTime: ISODate("2026-02-07T15:53:42.077Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("697a179ed7a4ea4c37d80120"),
    username: "test01",
    password: "96e79218965eb72c92a549dd5a330112",
    nickname: "测试",
    role: "user",
    createTime: ISODate("2026-01-28T14:05:18.423Z"),
    updateTime: ISODate("2026-01-28T14:05:18.423Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("69846af228b544388cb4d1a1"),
    username: "verify_user",
    password: "16d7a4fca7442dda3ad93c9a726597e4",
    nickname: "验证用户",
    role: "user",
    interestCategories: [
        "历史文化",
        "休闲购物"
    ],
    interestTags: [
        "博物馆",
        "美食"
    ],
    budgetPreference: "low",
    createTime: ISODate("2026-02-05T10:03:30.853Z"),
    updateTime: ISODate("2026-02-05T10:03:30.886Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("6984a9276293245e039e6c68"),
    username: "test_user_1770301735502",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-02-05T14:28:55.502Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("6984a9276293245e039e6c69"),
    username: "test_user_1770301735636",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-02-05T14:28:55.636Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("6984a9276293245e039e6c6a"),
    username: "test_user_1770301735707",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-02-05T14:28:55.707Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("6984a9276293245e039e6c6b"),
    username: "test_user_1770301735839",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-02-05T14:28:55.839Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("6984a9276293245e039e6c6c"),
    username: "test_user_1770301735859",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-02-05T14:28:55.859Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("6984a9276293245e039e6c6d"),
    username: "test_user_1770301735900",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-02-05T14:28:55.9Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("6984a9276293245e039e6c71"),
    username: "test_user_1770301735998",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-02-05T14:28:55.998Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("6984a9286293245e039e6c72"),
    username: "test_user_1770301736025",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-02-05T14:28:56.025Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);
db.getCollection("users").insert([ {
    _id: ObjectId("6984a9286293245e039e6c73"),
    username: "test_user_1770301736047",
    password: "test123",
    nickname: "测试用户",
    createTime: ISODate("2026-02-05T14:28:56.047Z"),
    _class: "com.jcen.tem.document.UserDocument"
} ]);

// ----------------------------
// Collection structure for weather
// ----------------------------
db.getCollection("weather").drop();
db.createCollection("weather");
db.getCollection("weather").createIndex({
    city: Int32("1")
}, {
    name: "city",
    unique: true
});

// ----------------------------
// Documents of weather
// ----------------------------
db.getCollection("weather").insert([ {
    _id: ObjectId("695cd5fb65e8fe169280f703"),
    city: "澳门",
    date: "2026-01-06",
    weatherCondition: "晴",
    temperature: 25,
    temperatureUnit: "°C",
    humidity: 60,
    windDirection: "东风",
    windSpeed: 3,
    updateTime: ISODate("2026-01-06T09:29:31.285Z"),
    createTime: ISODate("2026-01-06T09:29:31.285Z"),
    _class: "com.jcen.tem.document.WeatherDocument"
} ]);
db.getCollection("weather").insert([ {
    _id: ObjectId("695d31801477c31ac4b121d6"),
    city: "香港",
    date: "2026-01-07",
    weatherCondition: "晴",
    temperature: 11,
    temperatureUnit: "°C",
    humidity: 48,
    windDirection: "无持续风向",
    windSpeed: 56,
    updateTime: ISODate("2026-01-06T16:00:00.535Z"),
    createTime: ISODate("2026-01-06T16:00:00.535Z"),
    _class: "com.jcen.tem.document.WeatherDocument"
} ]);
db.getCollection("weather").insert([ {
    _id: ObjectId("695d31801477c31ac4b121d7"),
    city: "广州",
    date: "2026-01-07",
    weatherCondition: "晴",
    temperature: 10,
    temperatureUnit: "°C",
    humidity: 54,
    windDirection: "东风",
    windSpeed: 34,
    updateTime: ISODate("2026-01-06T16:00:00.604Z"),
    createTime: ISODate("2026-01-06T16:00:00.604Z"),
    _class: "com.jcen.tem.document.WeatherDocument"
} ]);
db.getCollection("weather").insert([ {
    _id: ObjectId("695d31801477c31ac4b121d8"),
    city: "深圳",
    date: "2026-01-07",
    weatherCondition: "晴",
    temperature: 9,
    temperatureUnit: "°C",
    humidity: 53,
    windDirection: "北风",
    windSpeed: 45,
    updateTime: ISODate("2026-01-06T16:00:00.672Z"),
    createTime: ISODate("2026-01-06T16:00:00.672Z"),
    _class: "com.jcen.tem.document.WeatherDocument"
} ]);
