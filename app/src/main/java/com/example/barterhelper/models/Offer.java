package com.example.barterhelper.models;

public class Offer {
    private int id;
    private String offerTitle;
    private String offerDescription;
    private String wantTitle;
    private String wantDescription;
    private String authorName;
    private String authorContact;

    public Offer() {}

    public Offer(String offerTitle, String offerDescription,
                 String wantTitle, String wantDescription,
                 String authorName, String authorContact) {
        this.offerTitle = offerTitle;
        this.offerDescription = offerDescription;
        this.wantTitle = wantTitle;
        this.wantDescription = wantDescription;
        this.authorName = authorName;
        this.authorContact = authorContact;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getOfferTitle() { return offerTitle; }
    public void setOfferTitle(String offerTitle) { this.offerTitle = offerTitle; }

    public String getOfferDescription() { return offerDescription; }
    public void setOfferDescription(String offerDescription) { this.offerDescription = offerDescription; }

    public String getWantTitle() { return wantTitle; }
    public void setWantTitle(String wantTitle) { this.wantTitle = wantTitle; }

    public String getWantDescription() { return wantDescription; }
    public void setWantDescription(String wantDescription) { this.wantDescription = wantDescription; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public String getAuthorContact() { return authorContact; }
    public void setAuthorContact(String authorContact) { this.authorContact = authorContact; }
}