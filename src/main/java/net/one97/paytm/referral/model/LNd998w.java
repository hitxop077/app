package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class LNd998w extends p411nc.MY3jR {

    @SerializedName(p497q7.SFMiYa.EXTRA_REF_DATA)
    RFQ3AA8 campaignInnerReferralData;

    @SerializedName("custom_kv")
    private HashMap<String, String> customKv;

    @SerializedName("generatedUrl")
    String generatedUrl;
    private String heading;
    private String link;
    private int rowType;
    private String shortUrl;

    public RFQ3AA8 getCampaignInnerReferralData() {
        return this.campaignInnerReferralData;
    }

    public HashMap<String, String> getCustomKv() {
        return this.customKv;
    }

    public String getGeneratedUrl() {
        return this.generatedUrl;
    }

    public String getHeading() {
        return this.heading;
    }

    public String getLink() {
        return this.link;
    }

    public int getRowType() {
        return this.rowType;
    }

    public String getShortUrl() {
        return this.shortUrl;
    }

    public void setCampaignInnerReferralData(RFQ3AA8 rfq3aa8) {
        this.campaignInnerReferralData = rfq3aa8;
    }

    public void setCustomKv(HashMap<String, String> map) {
        this.customKv = map;
    }

    public void setGeneratedUrl(String str) {
        this.generatedUrl = str;
    }

    public void setHeading(String str) {
        this.heading = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setRowType(int i10) {
        this.rowType = i10;
    }

    public void setShortUrl(String str) {
        this.shortUrl = str;
    }
}
