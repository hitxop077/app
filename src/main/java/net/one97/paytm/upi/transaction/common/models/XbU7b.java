package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class XbU7b extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("api_url_android")
    private LNd998w apiUrl;

    @SerializedName("community")
    private LNd998w community;

    @SerializedName("deeplink")
    private RFQ3AA8 deeplink;

    @SerializedName("ivr")
    private LNd998w ivr;

    @SerializedName("our_suggestion")
    private LNd998w ourSuggestion;

    @SerializedName("api_url_android_recentorders_homepage")
    private LNd998w recentOrderUrl;

    @SerializedName("toggle_display")
    private RFQ3AA8 toggleDisplay;

    public LNd998w getApiUrl() {
        return this.apiUrl;
    }

    public LNd998w getCommunity() {
        return this.community;
    }

    public RFQ3AA8 getDeeplink() {
        return this.deeplink;
    }

    public LNd998w getIvr() {
        return this.ivr;
    }

    public LNd998w getOurSuggestion() {
        return this.ourSuggestion;
    }

    public LNd998w getRecentOrderUrl() {
        return this.recentOrderUrl;
    }

    public RFQ3AA8 getToggleDisplay() {
        return this.toggleDisplay;
    }

    public void setApiUrl(LNd998w lNd998w) {
        this.apiUrl = lNd998w;
    }

    public void setCommunity(LNd998w lNd998w) {
        this.community = lNd998w;
    }

    public void setDeeplink(RFQ3AA8 rfq3aa8) {
        this.deeplink = rfq3aa8;
    }

    public void setIvr(LNd998w lNd998w) {
        this.ivr = lNd998w;
    }

    public void setOurSuggestion(LNd998w lNd998w) {
        this.ourSuggestion = lNd998w;
    }

    public void setRecentOrderUrl(LNd998w lNd998w) {
        this.recentOrderUrl = lNd998w;
    }

    public void setToggleDisplay(RFQ3AA8 rfq3aa8) {
        this.toggleDisplay = rfq3aa8;
    }
}
