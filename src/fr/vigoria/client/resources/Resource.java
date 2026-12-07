package fr.vigoria.client.resources;

import java.util.Map;

import com.google.common.collect.Maps;

import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundList;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ResourceLocation;

@Getter
public enum Resource {

    LOGO("logo", ResourceType.GUIS),
    FAVICON("favicon", ResourceType.GUIS),
    MAIN_BACKGROUND("background_main", ResourceType.GUIS),
    BUTTON("button", ResourceType.GUIS),
    BUTTON_GIANT("button_giant", ResourceType.GUIS),
    EMPTY("empty", ResourceType.GUIS),

    //Main menu
    BACKGROUND_MAIN("background_main", ResourceType.GUIS),
    BUTTON_SOLO("button_solo", ResourceType.GUIS),
    BUTTON_SOLO_HOVER("button_solo_hover", ResourceType.GUIS),
    BUTTON_JOIN("button_join", ResourceType.GUIS),
    BUTTON_JOIN_HOVER("button_join_hover", ResourceType.GUIS),
    BUTTON_SETTINGS("button_settings", ResourceType.GUIS),
    BUTTON_SETTINGS_HOVER("button_settings_hover", ResourceType.GUIS),
    BUTTON_QUIT("button_quit", ResourceType.GUIS),
    BUTTON_QUIT_HOVER("button_quit_hover", ResourceType.GUIS),
    BUTTON_ACCEPT("button_accept", ResourceType.GUIS),
    BUTTON_ACCEPT_HOVER("button_accept_hover", ResourceType.GUIS),

    // Random Teleport
    BACKGROUND_RANDOMTELEPORT("background_randomteleport", ResourceType.GUIS),
    BUTTON_RANDOMTELEPORT("button_randomteleport", ResourceType.GUIS),
    BUTTON_RANDOMTELEPORT_HOVER("button_randomteleport_hover", ResourceType.GUIS),
    
    // Sickles
    BACKGROUND_SICKLE("background_sickles", ResourceType.GUIS),
    SICKLE_SLOT("sickle_slot", ResourceType.GUIS),
    SICKLE_DROP("sickle_drop", ResourceType.GUIS),
    SICKLE_DROP_HOVER("sickle_drop_hover", ResourceType.GUIS),
    SICKLE_FORTUNE("sickle_fortune", ResourceType.GUIS),
    SICKLE_FORTUNE_HOVER("sickle_fortune_hover", ResourceType.GUIS),
    SICKLE_RAY("sickle_ray", ResourceType.GUIS),
    SICKLE_RAY_HOVER("sickle_ray_hover", ResourceType.GUIS),
    SICKLE_UNBREAKING("sickle_unbreaking", ResourceType.GUIS),
    SICKLE_UNBREAKING_HOVER("sickle_unbreaking_hover", ResourceType.GUIS),
    
    // Settings
    BACKGROUND_OPTIONS("background_options", ResourceType.GUIS),
    BUTTON_MOVE_ELEMENTS("button_move_elements", ResourceType.GUIS),
    BUTTON_MOVE_ELEMENTS_HOVER("button_move_elements_hover", ResourceType.GUIS),
    OPTION_STAND("option_stand", ResourceType.GUIS),
    BUTTON_YES("button_yes", ResourceType.GUIS),
    BUTTON_NO("button_no", ResourceType.GUIS),
    
    // Spawners
    BACKGROUND_SPAWNERS("background_spawners", ResourceType.GUIS),
    BACKGROUND_SPAWNERS_EMPTY("background_spawners_empty", ResourceType.GUIS),
    UPGRADE_ICON("upgrade_icon", ResourceType.GUIS),
    NOT_UPGRADE_ICON("not_upgrade_icon", ResourceType.GUIS),
    BUTTON_WEBSITE("button_website", ResourceType.GUIS),
    BUTTON_WEBSITE_HOVER("button_website_hover", ResourceType.GUIS),
    SPAWNER_STAND("spawner_stand", ResourceType.GUIS),
    SPAWNER_STAND_HOVER("spawner_stand_hover", ResourceType.GUIS),
    
    // Occurrence
    BACKGROUND_OCCURRENCE("background_occurrence", ResourceType.GUIS),
    MONDAY_OCCURRENCE("monday_occurrence", ResourceType.GUIS),
    TUESDAY_OCCURRENCE("tuesday_occurrence", ResourceType.GUIS),
    WEDNESDAY_OCCURRENCE("wednesday_occurrence", ResourceType.GUIS),
    THURSDAY_OCCURRENCE("thursday_occurrence", ResourceType.GUIS),
    FRIDAY_OCCURRENCE("friday_occurrence", ResourceType.GUIS),
    SATURDAY_OCCURRENCE("saturday_occurrence", ResourceType.GUIS),
    SUNDAY_OCCURRENCE("sunday_occurrence", ResourceType.GUIS),
    
    //Selection
    BACKGROUND_SELECTION("background_selection", ResourceType.GUIS),
    BUTTON_FACTION("button_faction", ResourceType.GUIS),
    BUTTON_FACTION_HOVER("button_faction_hover", ResourceType.GUIS),
    BUTTON_MINING("button_mining", ResourceType.GUIS),
    BUTTON_MINING_HOVER("button_mining_hover", ResourceType.GUIS),

    //Global
    BUTTON_CLOSE("button_close", ResourceType.GUIS),
    BUTTON_CLOSE_HOVER("button_close_hover", ResourceType.GUIS),
    BUTTON_LEFT("button_left", ResourceType.GUIS),
    BUTTON_LEFT_HOVER("button_left_hover", ResourceType.GUIS),
    BUTTON_RIGHT("button_right", ResourceType.GUIS),
    BUTTON_RIGHT_HOVER("button_right_hover", ResourceType.GUIS),
    BACKGROUND_CRATE("background_crate", ResourceType.GUIS),
    CRATE_REWARD("crate_reward", ResourceType.GUIS),
    BACKGROUND_REWARDS("background_rewards", ResourceType.GUIS),
    REWARDS_LOCKED_OVERLAY("rewards_locked_overlay", ResourceType.GUIS),
    REWARDS_UNLOCKED_OVERLAY("rewards_unlocked_overlay", ResourceType.GUIS),
    REWARDS_NEXT_OVERLAY("rewards_next_overlay", ResourceType.GUIS),

    //Escape
    BACKGROUND_ESCAPE("background_escape", ResourceType.GUIS),
    BUTTON_ESCAPE_QUIT("button_escape_quit", ResourceType.GUIS),
    BUTTON_ESCAPE_QUIT_HOVER("button_escape_quit_hover", ResourceType.GUIS),
    BUTTON_ESCAPE_OPTIONS("button_escape_options", ResourceType.GUIS),
    BUTTON_ESCAPE_OPTIONS_HOVER("button_escape_options_hover", ResourceType.GUIS),
    BUTTON_ESCAPE_VIGORIA_OPTIONS("button_escape_vigoria_options", ResourceType.GUIS),
    BUTTON_ESCAPE_VIGORIA_OPTIONS_HOVER("button_escape_vigoria_options_hover", ResourceType.GUIS),
    BUTTON_ESCAPE_INFORMATIONS("button_escape_informations", ResourceType.GUIS),
    BUTTON_ESCAPE_INFORMATIONS_HOVER("button_escape_informations_hover", ResourceType.GUIS),

    //Jackpot
    BACKGROUND_JACKPOT("background_jackpot", ResourceType.GUIS),

    // Tab Information
    BACKGROUND_INFORMATIONS("background_information", ResourceType.GUIS),
    BACKGROUND_INFORMATIONS_OTHER("background_information_other", ResourceType.GUIS),
    
    //Rps
    BACKGROUND_RPS_MATCHS("background_rps_matchs", ResourceType.GUIS),
    BACKGROUND_RPS("background_rps", ResourceType.GUIS),
    BUTTON_RPS_SCISSORS("button_rps_scissors", ResourceType.GUIS),
    BUTTON_RPS_SCISSORS_HOVER("button_rps_scissors_hover", ResourceType.GUIS),
    BUTTON_RPS_PAPER("button_rps_paper", ResourceType.GUIS),
    BUTTON_RPS_PAPER_HOVER("button_rps_paper_hover", ResourceType.GUIS),
    BUTTON_RPS_ROCK("button_rps_rock", ResourceType.GUIS),
    BUTTON_RPS_ROCK_HOVER("button_rps_rock_hover", ResourceType.GUIS),
    RPS_MATCH_STAND("rps_match_stand", ResourceType.GUIS),

    //CoinFlip
    BACKGROUND_COINFLIP_MATCHS("background_coinflip_matchs", ResourceType.GUIS),
    BACKGROUND_COINFLIP("background_coinflip", ResourceType.GUIS),
    COINFLIP_FACE_HEAD("coinflip_face_head", ResourceType.GUIS),
    COINFLIP_FACE_TAIL("coinflip_face_tail", ResourceType.GUIS),

    //DogFight
    BACKGROUND_DOGFIGHT("background_dogfight", ResourceType.GUIS),
    BUTTON_DOGFIGHT_BET("button_dogfight_bet", ResourceType.GUIS),
    BUTTON_DOGFIGHT_BET_HOVER("button_dogfight_bet_hover", ResourceType.GUIS),

    //Casino
    BACKGROUND_CASINO("background_casino", ResourceType.GUIS),
    BUTTON_CASINO_RPS("button_casino_rps", ResourceType.GUIS),
    BUTTON_CASINO_RPS_HOVER("button_casino_rps_hover", ResourceType.GUIS),
    BUTTON_CASINO_COINFLIP("button_casino_coinflip", ResourceType.GUIS),
    BUTTON_CASINO_COINFLIP_HOVER("button_casino_coinflip_hover", ResourceType.GUIS),
    BUTTON_CASINO_JACKPOT("button_casino_jackpot", ResourceType.GUIS),
    BUTTON_CASINO_JACKPOT_HOVER("button_casino_jackpot_hover", ResourceType.GUIS),
    BUTTON_CASINO_DOGFIGHT("button_casino_dogfight", ResourceType.GUIS),
    BUTTON_CASINO_DOGFIGHT_HOVER("button_casino_dogfight_hover", ResourceType.GUIS),

    //Auction
    BACKGROUND_AUCTION("background_auction", ResourceType.GUIS),
    BACKGROUND_AUCTION_SELL("background_auction_sell", ResourceType.GUIS),
    BACKGROUND_AUCTION_BUY("background_auction_buy", ResourceType.GUIS),
    BUTTON_AUCTION_SELL("button_auction_sell", ResourceType.GUIS),
    BUTTON_AUCTION_SELL_HOVER("button_auction_sell_hover", ResourceType.GUIS),
    BUTTON_AUCTION_BUY("button_auction_buy", ResourceType.GUIS),
    BUTTON_AUCTION_BUY_HOVER("button_auction_buy_hover", ResourceType.GUIS),
    BUTTON_AUCTION_RECOVER("button_auction_recover", ResourceType.GUIS),
    BUTTON_AUCTION_RECOVER_HOVER("button_auction_recover_hover", ResourceType.GUIS),
    BUTTON_AUCTION_REFRESH("button_auction_refresh", ResourceType.GUIS),
    BUTTON_AUCTION_MY_ITEMS("button_auction_my_items", ResourceType.GUIS),
    BUTTON_AUCTION_MY_ITEMS_HOVER("button_auction_my_items_hover", ResourceType.GUIS),
    BUTTON_AUCTION_EXPIRED_ITEMS("button_auction_expired_items", ResourceType.GUIS),
    BUTTON_AUCTION_EXPIRED_ITEMS_HOVER("button_auction_expired_items_hover", ResourceType.GUIS),
    AUCTION_ITEM_STAND("auction_item_stand", ResourceType.GUIS),

    //Shop
    BACKGROUND_SHOP("background_shop", ResourceType.GUIS),
    BACKGROUND_SHOP_DETAILS("background_shop_details", ResourceType.GUIS),
    BACKGROUND_SHOP_CATEGORIES("background_shop_categories", ResourceType.GUIS),
    BUTTON_SHOP_SELL("button_shop_sell", ResourceType.GUIS),
    BUTTON_SHOP_SELL_HOVER("button_shop_sell_hover", ResourceType.GUIS),
    BUTTON_SHOP_SELL_ALL("button_shop_sell_all", ResourceType.GUIS),
    BUTTON_SHOP_SELL_ALL_HOVER("button_shop_sell_all_hover", ResourceType.GUIS),
    BUTTON_SHOP_BUY("button_shop_buy", ResourceType.GUIS),
    BUTTON_SHOP_BUY_HOVER("button_shop_buy_hover", ResourceType.GUIS),
    SHOP_CATEGORY_STAND("shop_category_stand", ResourceType.GUIS),
    SHOP_ITEM_STAND("shop_item_stand", ResourceType.GUIS),

    SHOP_CATEGORY_BLOCKS("shop_category_blocks", ResourceType.GUIS),
    SHOP_CATEGORY_BLOCKS_HOVER("shop_category_blocks_hover", ResourceType.GUIS),
    SHOP_CATEGORY_POTIONS("shop_category_potions", ResourceType.GUIS),
    SHOP_CATEGORY_POTIONS_HOVER("shop_category_potions_hover", ResourceType.GUIS),
    SHOP_CATEGORY_FARMING("shop_category_farming", ResourceType.GUIS),
    SHOP_CATEGORY_FARMING_HOVER("shop_category_farming_hover", ResourceType.GUIS),
    SHOP_CATEGORY_LOOTS("shop_category_loots", ResourceType.GUIS),
    SHOP_CATEGORY_LOOTS_HOVER("shop_category_loots_hover", ResourceType.GUIS),
    SHOP_CATEGORY_ORES("shop_category_ores", ResourceType.GUIS),
    SHOP_CATEGORY_ORES_HOVER("shop_category_ores_hover", ResourceType.GUIS),
    SHOP_CATEGORY_OTHERS("shop_category_others", ResourceType.GUIS),
    SHOP_CATEGORY_OTHERS_HOVER("shop_category_others_hover", ResourceType.GUIS),

    //Trade
    BACKGROUND_TRADE("background_trade", ResourceType.GUIS),
    BACKGROUND_TRADE_EDIT("background_trade_edit", ResourceType.GUIS),
    BUTTON_TRADE_ACCEPT("button_trade_accept", ResourceType.GUIS),
    BUTTON_TRADE_ACCEPT_HOVER("button_trade_accept_hover", ResourceType.GUIS),
    BUTTON_TRADE_CANCEL("button_trade_cancel", ResourceType.GUIS),
    BUTTON_TRADE_CANCEL_HOVER("button_trade_cancel_hover", ResourceType.GUIS),
    BUTTON_EDIT("button_edit", ResourceType.GUIS),
    TRADE_EXCHANGES("trade_exchanges", ResourceType.GUIS),

    //Authentification
    BACKGROUND_LOGIN("background_login", ResourceType.GUIS),
    BACKGROUND_REGISTER("background_register", ResourceType.GUIS),
    BUTTON_LOGIN("button_login", ResourceType.GUIS),
    BUTTON_LOGIN_HOVER("button_login_hover", ResourceType.GUIS),
    BUTTON_REGISTER("button_register", ResourceType.GUIS),
    BUTTON_REGISTER_HOVER("button_register_hover", ResourceType.GUIS),
    BUTTON_FORGOT("button_forgot", ResourceType.GUIS),

    //Duels
    BACKGROUND_DUELS("background_duels", ResourceType.GUIS),
    BACKGROUND_DUEL_SHOW("background_duel_show", ResourceType.GUIS),
    BUTTON_DUEL_ACCEPT("button_duel_accept", ResourceType.GUIS),
    BUTTON_DUEL_ACCEPT_HOVER("button_duel_accept_hover", ResourceType.GUIS),
    BUTTON_DUEL_CANCEL("button_duel_cancel", ResourceType.GUIS),
    BUTTON_DUEL_CANCEL_HOVER("button_duel_cancel_hover", ResourceType.GUIS),
    DUEL_STAND("duel_stand", ResourceType.GUIS),
    LEFT_DUEL("left_duel", ResourceType.GUIS),
    RIGHT_DUEL("right_duel", ResourceType.GUIS),
    PVP_DUEL("pvp_duel", ResourceType.GUIS),

    //Ranking
    BACKGROUND_RANKING("background_ranking", ResourceType.GUIS),
    RANKING_RANK_CHAMPION("ranking_rank_champion", ResourceType.GUIS),
    RANKING_RANK_DIAMOND("ranking_rank_diamond", ResourceType.GUIS),
    RANKING_RANK_GOLD("ranking_rank_gold", ResourceType.GUIS),
    RANKING_RANK_IRON("ranking_rank_iron", ResourceType.GUIS),
    RANKING_RANK_BRONZE("ranking_rank_bronze", ResourceType.GUIS),
    RANKING_RANK_DEFAULT("ranking_rank_default", ResourceType.GUIS),
    RANKING_RANK_SLOT("ranking_rank_slot", ResourceType.GUIS),
    BUTTON_RANKING_SEARCH("button_ranking_search", ResourceType.GUIS),
    BUTTON_RANKING_SEARCH_HOVER("button_ranking_search_hover", ResourceType.GUIS),
    BUTTON_RANKING_CANCEL("button_ranking_cancel", ResourceType.GUIS),
    BUTTON_RANKING_CANCEL_HOVER("button_ranking_cancel_hover", ResourceType.GUIS),
    BUTTON_FARM("button_farm", ResourceType.GUIS),
    BUTTON_FARM_HOVER("button_farm_hover", ResourceType.GUIS),
    BUTTON_PVP("button_pvp", ResourceType.GUIS),
    BUTTON_PVP_HOVER("button_pvp_hover", ResourceType.GUIS),

    //Fishing Rod Configuration
    BACKGROUND_FISHING_ROD_CONFIGURATION("background_fishing_rod_configuration", ResourceType.GUIS),

    //Jobs
    BACKGROUND_JOBS("background_jobs", ResourceType.GUIS),
    BACKGROUND_JOB_DETAILS("background_job_details", ResourceType.GUIS),
    JOB_WARRIOR("job_warrior", ResourceType.GUIS),
    JOB_WARRIOR_HOVER("job_warrior_hover", ResourceType.GUIS),
    JOB_MINER("job_miner", ResourceType.GUIS),
    JOB_MINER_HOVER("job_miner_hover", ResourceType.GUIS),
    JOB_FARMER("job_farmer", ResourceType.GUIS),
    JOB_FARMER_HOVER("job_farmer_hover", ResourceType.GUIS),
    JOB_FISHER("job_fisher", ResourceType.GUIS),
    JOB_FISHER_HOVER("job_fisher_hover", ResourceType.GUIS),
    JOB_PROGRESS_BAR("job_progress_bar", ResourceType.GUIS),

    JOB_LEVEL_1("job_level_1", ResourceType.GUIS),
    JOB_LEVEL_2("job_level_2", ResourceType.GUIS),
    JOB_LEVEL_3("job_level_3", ResourceType.GUIS),
    JOB_LEVEL_4("job_level_4", ResourceType.GUIS),
    JOB_LEVEL_5("job_level_5", ResourceType.GUIS),
    JOB_LEVEL_6("job_level_6", ResourceType.GUIS),
    JOB_LEVEL_7("job_level_7", ResourceType.GUIS),
    JOB_LEVEL_8("job_level_8", ResourceType.GUIS),
    JOB_LEVEL_9("job_level_9", ResourceType.GUIS),
    JOB_LEVEL_10("job_level_10", ResourceType.GUIS),

    //Battlepass
    BATTLEPASS_GET("battlepass_get", ResourceType.BATTLEPASS),
    BUTTON_NEXT("right-arrow", ResourceType.BATTLEPASS),  
    BUTTON_NEXT_HOVER("btn_next_hover", ResourceType.BATTLEPASS),  
    BUTTON_PREVIOUS("left-arrow", ResourceType.BATTLEPASS),  
    BUTTON_PREVIOUS_HOVER("btn_previous_hover",ResourceType.BATTLEPASS),
    CHECK("check", ResourceType.BATTLEPASS),  
    STARS("star", ResourceType.BATTLEPASS),  
    STARS_OFF("star_off", ResourceType.BATTLEPASS),
    BATTLEPASS_BACKGROUNS("battlepass", ResourceType.BATTLEPASS), 
    CASIER_BACKGROUNS("casier", ResourceType.BATTLEPASS),
    BATTLEPASS_REWARD("battlepass_reward", ResourceType.BATTLEPASS), 
    BATTLEPASS_REWARD100("battlepass_reward100", ResourceType.BATTLEPASS),
    BATTLEPASS_DAILY_FREE("dailyBackgroundfree", ResourceType.BATTLEPASS), 
    BATTLEPASS_DAILY_PREMIUM("dailyBackgroundpremium", ResourceType.BATTLEPASS), 

    //Emotes
    HEAD("head", ResourceType.EMOTES),
    WOAH("woah", ResourceType.EMOTES),
    INFINITE_DAB("infinite_dab", ResourceType.EMOTES),
    BEST_MATES("best_mates", ResourceType.EMOTES),
    BONELESS("boneless", ResourceType.EMOTES),
    DEFAULT("default", ResourceType.EMOTES),
    ELECTRO_SHUFFLE("electro_shuffle", ResourceType.EMOTES),
    FLOSS("floss", ResourceType.EMOTES),
    FRESH("fresh", ResourceType.EMOTES),
    GANGNAM_STYLE("gangam_style", ResourceType.EMOTES),
    HYPE("hype", ResourceType.EMOTES),
    ORANGE_JUSTICE("orange_juistice", ResourceType.EMOTES),
    SKIBIDI("skibidi", ResourceType.EMOTES),
    SQUAT_KICK("squat_kick", ResourceType.EMOTES),
    FREE_FLOW("free_flow", ResourceType.EMOTES),
    SHIMMER("shimmer", ResourceType.EMOTES),
    GET_FUNKY("get_funky", ResourceType.EMOTES),
    BOY("boy", ResourceType.EMOTES),
    BOW("bow", ResourceType.EMOTES),
    CALCULATED("calculated", ResourceType.EMOTES),
    CHICKEN("chicken", ResourceType.EMOTES),
    CLAPPING("clapping", ResourceType.EMOTES),	
    CLUB("club", ResourceType.EMOTES),
    CONFUSED("confused", ResourceType.EMOTES),
    CRYING("crying", ResourceType.EMOTES),
    DAB("dab", ResourceType.EMOTES),
    FACEPALM("facepalm", ResourceType.EMOTES),
    FIST("fist", ResourceType.EMOTES),
    LAUGHING("laughing", ResourceType.EMOTES),
    NO("no", ResourceType.EMOTES),
    POINTING("pointing", ResourceType.EMOTES),
    POPCORN("popcorn", ResourceType.EMOTES),
    PURE_SALT("pure_salt", ResourceType.EMOTES),
    SALUTE("salute", ResourceType.EMOTES),
    SHRUG("shrug", ResourceType.EMOTES),
    T_POSE("t_pose", ResourceType.EMOTES),
    THINKING("thinking", ResourceType.EMOTES),
    TWERK("twerk", ResourceType.EMOTES),
    WAVE("wave", ResourceType.EMOTES),
    YES("yes", ResourceType.EMOTES),
    BITCHSLAP("bitchslap", ResourceType.EMOTES),
    BONGO_CAT("bongo_cat", ResourceType.EMOTES),
    BREATHTAKING("breathtaking", ResourceType.EMOTES),
    DISGUSTED("disgusted", ResourceType.EMOTES),
    EXHAUSTED("exhausted", ResourceType.EMOTES),
    PUNCH("punch", ResourceType.EMOTES),
    SNEEZE("sneeze", ResourceType.EMOTES),
    THREATENING("threatening", ResourceType.EMOTES),
    NARUTO_RUN("naruto_run", ResourceType.EMOTES),
    KICK("kick", ResourceType.EMOTES),

    MERCHANT("merchant", ResourceType.ENTITIES),
    MAYA("maya", ResourceType.ENTITIES),
    PIRATE("pirate", ResourceType.ENTITIES),
    PIRATE_BOSS("pirate_boss", ResourceType.ENTITIES),
    SCORPION("scorpion", ResourceType.ENTITIES),
    SKELETONDAMN("skeletondamn", ResourceType.ENTITIES),

    BORNITE_CHEST("topaze_chest", ResourceType.BLOCKS),
    SYLVANITE_CHEST("sylvanite_chest", ResourceType.BLOCKS),
    VIGORNITE_CHEST("vigornite_chest", ResourceType.BLOCKS),
    SPAWNER_CHEST("spawner_chest", ResourceType.BLOCKS),
    BACKGROUND_WORK_TABLE("background_worktable", ResourceType.GUIS),
    BACKGROUND_RECIPES("background_recipes", ResourceType.GUIS),
    DECRAFTEUR("decrafteur", ResourceType.BLOCKS),
    FERMENTEUR("fermenteur", ResourceType.BLOCKS),
    UNENCHANTER("unenchanter", ResourceType.BLOCKS),
    WORKTABLE("worktable", ResourceType.BLOCKS),
    ;

    private final String name;
    private final ResourceType type;
    private final ResourceLocation resource;

    Resource(String name, ResourceType type) {
        this.name = name;
        this.type = type;
        this.resource = this.addResource(name, type);
    }

    public ResourceLocation addResource(String name, ResourceType type) {
        return new ResourceLocation(type.getPath() + name + type.getFileExtension());
    }
}
