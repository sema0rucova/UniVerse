package com.example.universe.ui.material;

public class MaterialItem {
    private String title;
    private String link;
    private String imageUrl;
    private String pdfUrl;

    public MaterialItem() {} // Firebase için boş constructor

    public MaterialItem(String title, String link, String imageUrl, String pdfUrl) {
        this.title = title;
        this.link = link;
        this.imageUrl = imageUrl;
        this.pdfUrl = pdfUrl;
    }

    public String getTitle() { return title; }
    public String getLink() { return link; }
    public String getImageUrl() { return imageUrl; }
    public String getPdfUrl() { return pdfUrl; }

    public void setTitle(String title) { this.title = title; }
    public void setLink(String link) { this.link = link; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setPdfUrl(String pdfUrl) { this.pdfUrl = pdfUrl; }
}
