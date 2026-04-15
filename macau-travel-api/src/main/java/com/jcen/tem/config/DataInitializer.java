package com.jcen.tem.config;

import cn.hutool.crypto.digest.DigestUtil;
import com.jcen.tem.document.AttractionDocument;
import com.jcen.tem.document.FavoriteDocument;
import com.jcen.tem.document.UserDocument;
import com.jcen.tem.repository.AttractionRepository;
import com.jcen.tem.repository.FavoriteRepository;
import com.jcen.tem.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;

@Slf4j
@Component
public class DataInitializer implements CommandLineRunner {

    @Resource
    private UserRepository userRepository;

    @Resource
    private AttractionRepository attractionRepository;

    @Resource
    private FavoriteRepository favoriteRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("开始初始化数据...");

        initializeUsers();
        initializeAttractions();
        initializeFavorites();

        log.info("数据初始化完成！");
    }

    private void initializeUsers() {
        if (userRepository.count() > 0) {
            log.info("用户数据已存在，跳过初始化");
            return;
        }

        UserDocument admin = new UserDocument();
        admin.setUsername("admin");
        admin.setPassword(DigestUtil.md5Hex("admin"));
        admin.setNickname("管理员");
        admin.setEmail("admin@macau.com");
        admin.setRole("admin");
        admin.setCreateTime(new Date());
        admin.setUpdateTime(new Date());
        userRepository.save(admin);

        UserDocument testUser = new UserDocument();
        testUser.setUsername("testuser");
        testUser.setPassword(DigestUtil.md5Hex("123456"));
        testUser.setNickname("测试用户");
        testUser.setEmail("test@macau.com");
        testUser.setRole("user");
        testUser.setCreateTime(new Date());
        testUser.setUpdateTime(new Date());
        userRepository.save(testUser);

        log.info("用户数据初始化完成");
    }

    private void initializeAttractions() {
        if (attractionRepository.count() > 0) {
            log.info("景点数据已存在，跳过初始化");
            return;
        }

        AttractionDocument attraction1 = createAttraction("澳门历史城区", "Historic Centre of Macau",
                "澳门历史城区是中国现存的最古老的西式建筑遗产，是东西方建筑艺术的综合体现。",
                "澳门半岛", 113.5500, 22.1987, 95, "历史文化", "世界遗产,历史,文化", "macau_historic_centre_1.jpg");

        AttractionDocument attraction2 = createAttraction("大三巴牌坊", "Ruins of St. Paul's",
                "大三巴牌坊是澳门的地标性建筑，原为圣保禄教堂前壁，于1835年大火后仅存前壁。",
                "澳门半岛", 113.5527, 22.1994, 98, "历史文化", "地标,建筑,摄影", "ruins_of_st_pauls_1.jpg");

        AttractionDocument attraction3 = createAttraction("澳门塔", "Macau Tower",
                "澳门塔高338米，是世界第十高的独立塔，可俯瞰澳门全景，还能体验刺激的高空弹跳。",
                "澳门半岛", 113.5456, 22.1902, 92, "观光娱乐", "地标,观景,刺激", "macau_tower_1.jpg");

        AttractionDocument attraction4 = createAttraction("威尼斯人度假村", "The Venetian",
                "威尼斯人度假村是亚洲最大的度假村之一，拥有豪华酒店、购物中心、赌场和运河景观。",
                "路氹城", 113.5674, 22.1443, 96, "休闲购物", "购物,娱乐,美食", "the_venetian_macau_1.jpg");

        AttractionDocument attraction5 = createAttraction("妈阁庙", "A-Ma Temple",
                "妈阁庙是澳门最古老的庙宇，供奉着妈祖，是澳门信仰文化的重要象征。",
                "澳门半岛", 113.5401, 22.1876, 88, "历史文化", "宗教,历史,文化", "ama_temple_1.jpg");

        AttractionDocument attraction6 = createAttraction("渔人码头", "Macau Fisherman's Wharf",
                "渔人码头是澳门著名旅游景点，融合了古罗马斗兽场、唐城等主题景区。",
                "澳门半岛", 113.5602, 22.1985, 85, "观光娱乐", "摄影,休闲,美食", "fishermans_wharf_1.jpg");

        AttractionDocument attraction7 = createAttraction("葡京赌场", "Lisboa Casino",
                "澳门最著名的赌场之一，建筑独特，是澳门的标志性建筑。",
                "澳门半岛", 113.5430, 22.1950, 90, "休闲娱乐", "赌场,娱乐,建筑", "lisboa_casino_1.jpg");

        AttractionDocument attraction8 = createAttraction("黑沙海滩", "Hac Sa Beach",
                "澳门唯一的天然海滩，沙质细腻呈黑色，是游客必去的度假胜地。",
                "路环", 113.5850, 22.1200, 82, "休闲度假", "海滩,度假,摄影", "hac_sa_beach_1.jpg");

        AttractionDocument attraction9 = createAttraction("龙环葡韵", "Taipa Houses-Museum",
                "澳门最具代表性的葡式建筑群，现为博物馆，展示澳门的历史文化。",
                "路氹城", 113.5720, 22.1520, 80, "历史文化", "建筑,博物馆,文化", "taipa_houses_1.jpg");

        AttractionDocument attraction10 = createAttraction("永利皇宫", "Wynn Macau",
                "澳门最豪华的度假村之一，拥有世界级的酒店、购物和娱乐设施。",
                "路氹城", 113.5690, 22.1480, 94, "休闲购物", "购物,娱乐,美食", "wynn_macau_1.jpg");

        AttractionDocument attraction11 = createAttraction("圣老楞佐教堂", "Church of St. Lawrence",
                "澳门最古老的教堂之一，建于16世纪，是澳门宗教建筑的瑰宝。",
                "澳门半岛", 113.5380, 22.1920, 75, "历史文化", "教堂,宗教,建筑", "church_of_st_lawrence_1.jpg");

        AttractionDocument attraction12 = createAttraction("澳门科学馆", "Macau Science Centre",
                "澳门最大的科学馆，拥有多个展厅和互动展品，适合全家游览。",
                "澳门半岛", 113.5480, 22.1850, 78, "教育娱乐", "科学,教育,娱乐", "macau_science_centre_1.jpg");

        AttractionDocument attraction13 = createAttraction("澳门美术馆", "Macau Museum of Art",
                "澳门最重要的艺术机构，展示中国和国际艺术作品。",
                "澳门半岛", 113.5420, 22.1880, 72, "文化艺术", "艺术,美术,文化", "macau_museum_of_art_1.jpg");

        AttractionDocument attraction14 = createAttraction("路氹城", "Cotai Strip",
                "澳门最新的发展区域，汇集了众多豪华酒店、购物中心和娱乐设施。",
                "路氹城", 113.5700, 22.1450, 91, "休闲购物", "购物,娱乐,美食", "cotai_strip_1.jpg");

        AttractionDocument attraction15 = createAttraction("澳门博物馆", "Macau Museum",
                "澳门最重要的博物馆，展示澳门的历史、文化和自然资源。",
                "澳门半岛", 113.5410, 22.1900, 79, "历史文化", "博物馆,历史,文化", "macau_museum_1.jpg");

        AttractionDocument attraction16 = createAttraction("观音堂", "Kun Iam Temple",
                "澳门最古老的庙宇之一，供奉观音菩萨，是澳门信仰文化的重要象征。",
                "澳门半岛", 113.5360, 22.1940, 76, "历史文化", "宗教,历史,文化", "kun_iam_temple_1.jpg");

        attractionRepository.save(attraction1);
        attractionRepository.save(attraction2);
        attractionRepository.save(attraction3);
        attractionRepository.save(attraction4);
        attractionRepository.save(attraction5);
        attractionRepository.save(attraction6);
        attractionRepository.save(attraction7);
        attractionRepository.save(attraction8);
        attractionRepository.save(attraction9);
        attractionRepository.save(attraction10);
        attractionRepository.save(attraction11);
        attractionRepository.save(attraction12);
        attractionRepository.save(attraction13);
        attractionRepository.save(attraction14);
        attractionRepository.save(attraction15);
        attractionRepository.save(attraction16);

        log.info("景点数据初始化完成");
    }

    private AttractionDocument createAttraction(String name, String nameEn, String description,
                                            String district, double longitude, double latitude, int popularity,
                                            String category, String tags, String imageName) {
        AttractionDocument attraction = new AttractionDocument();
        attraction.setName(name);
        attraction.setNameEn(nameEn);
        attraction.setDescription(description);
        attraction.setDistrict(district);
        attraction.setAddress(district + "区域");
        attraction.setLongitude(longitude);
        attraction.setLatitude(latitude);
        attraction.setPopularity(popularity);
        // 返回完整的图片路径（包含 /api 前缀）
        attraction.setImage("/api/images/" + imageName);
        attraction.setImages("/api/images/" + imageName);
        attraction.setCategory(category);
        attraction.setTags(tags);
        attraction.setIndoor(false);
        attraction.setOpeningHours("09:00-18:00");
        attraction.setOpeningRemarks("建议游览时间：2-3小时");
        attraction.setAdmissionFee("免费");
        attraction.setFacilities("游客中心,洗手间,轮椅通道");
        attraction.setContactPhone("+853 2833 3000");
        attraction.setWebsite("https://www.macautourism.gov.mo/");
        attraction.setRecommended(popularity > 90);
        attraction.setCreateTime(new Date());
        attraction.setUpdateTime(new Date());
        attraction.setIsDeleted(false);
        return attraction;
    }

    private void initializeFavorites() {
        if (favoriteRepository.count() > 0) {
            log.info("收藏数据已存在，跳过初始化");
            return;
        }

        UserDocument testUser = userRepository.findByUsername("testuser");
        if (testUser != null) {
            AttractionDocument attraction = attractionRepository.findByName("大三巴牌坊");
            if (attraction != null) {
                FavoriteDocument favorite = new FavoriteDocument();
                favorite.setUserId(testUser.getId());
                favorite.setAttractionId(attraction.getId());
                favorite.setAttractionName(attraction.getName());
                favorite.setVisitStatus("未游览");
                favorite.setCreateTime(new Date());
                favoriteRepository.save(favorite);
            }
        }

        log.info("收藏数据初始化完成");
    }
}
