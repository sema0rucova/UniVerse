package com.example.universe.ui.material;

public class MaterialItem {

    private String title;
    private String description;
    private String type; // Örneğin: "ders_notlari", "youtube_linkleri" vb.

    // Constructor
    public MaterialItem(String title, String description, String type) {
        this.title = title;
        this.description = description;
        this.type = type;
    }

    // Getter ve Setter metotları
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
