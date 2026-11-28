package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR extends IJRPaytmDataModel {

    @SerializedName("link")
    String link;

    @SerializedName("referralImageUrl")
    String referralImageUrl;

    @SerializedName("short_url")
    String shortUrl;

    public String getLink() {
        return this.link;
    }

    public String getReferralImageUrl() {
        return this.referralImageUrl;
    }

    public String getShortUrl() {
        return this.shortUrl;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setReferralImageUrl(String str) {
        this.referralImageUrl = str;
    }

    public void setShortUrl(String str) {
        this.shortUrl = str;
    }
}
