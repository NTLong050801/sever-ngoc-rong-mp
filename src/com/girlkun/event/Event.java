package com.girlkun.event;

/**
 *
 * @author DVũ HYến
 */
public class Event {
    private int id; // Nếu có trường id tự tăng
    public String name;
    public String description;
    public String listItem;
    public int Reward_1;
    public int Reward_2;
    public int npcId;
   
    public Event() {}

public Event(int id, String name, String description, String listItem,int Reward,int Reward1, int npcId) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.listItem = listItem;
    this.Reward_1 = Reward;
    this.Reward_2 = Reward1;
    this.npcId = npcId;
}

    // Getters và Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getReward_1() { return Reward_1; }
    public void setReward_1(int Reward1) { this.Reward_1 = Reward_1; }
    
    public int getReward_2() { return Reward_2; }
    public void setReward_2(int Reward2) { this.Reward_2 = Reward_2; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getListItem() { return listItem; }
    public void setListItem(String listItem) { this.listItem = listItem; }

    public int getNpcId() { return npcId; }
    public void setNpcId(int npcId) { this.npcId = npcId; }
    //list sự kiện 
    public static boolean isEvent_Noel = false;
    public static boolean isEvent_Mabu = false;
    public static boolean isEvent_NHS = false;
    public static boolean isEvent_NgayHe = false;
    public static boolean isEvent_TrungThu = true;
    public static boolean isEvent_Halloween = false;
    public static boolean isEvent_WorldCup2022 = false;
    public static boolean isEvent_TetNguyenDan = false;
    public static boolean isEvent_Girl = false;
    public static boolean isEvent_HungVuong = false;
    public static boolean isEvent_HE2023 = false;
    public static boolean isEvent_DIET_SAU_BO_2023 = false;
    public static boolean isEvent_VIP = false;
    public static boolean isEvent_VULAN2023 = false;
    public static boolean isNoEventActive() {
    return !(
        Event.isEvent_Noel ||
        Event.isEvent_Mabu ||
        Event.isEvent_NHS ||
        Event.isEvent_NgayHe ||
        Event.isEvent_TrungThu ||
        Event.isEvent_Halloween ||
        Event.isEvent_WorldCup2022 ||
        Event.isEvent_TetNguyenDan ||
        Event.isEvent_Girl ||
        Event.isEvent_HungVuong ||
        Event.isEvent_HE2023 ||
        Event.isEvent_DIET_SAU_BO_2023 ||
        Event.isEvent_VIP ||
        Event.isEvent_VULAN2023
    );
}
}