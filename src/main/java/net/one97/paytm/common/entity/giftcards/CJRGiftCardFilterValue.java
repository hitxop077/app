package net.one97.paytm.common.entity.giftcards;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRGiftCardFilterValue implements IJRDataModel {

    @SerializedName(RFQ3AA8.GTM_KEY_PDP_OFFER_APPLIED)
    private boolean applied;

    @SerializedName("attributes")
    private String attributes;

    @SerializedName("exist")
    private boolean exist;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3903id;

    @SerializedName("name")
    private String name;

    @SerializedName("product_id")
    private int productId;

    @SerializedName("seourl")
    private String seourl;

    @SerializedName("totalScore")
    private int totalScore;

    @SerializedName("url")
    private String url;

    public String getAttributes() {
        return this.attributes;
    }

    public String getId() {
        return this.f3903id;
    }

    public String getName() {
        return this.name;
    }

    public int getProductId() {
        return this.productId;
    }

    public String getSeourl() {
        return this.seourl;
    }

    public int getTotalScore() {
        return this.totalScore;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isApplied() {
        return this.applied;
    }

    public boolean isExist() {
        return this.exist;
    }

    public void setApplied(boolean z10) {
        this.applied = z10;
    }

    public void setAttributes(String str) {
        this.attributes = str;
    }

    public void setExist(boolean z10) {
        this.exist = z10;
    }

    public void setId(String str) {
        this.f3903id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setProductId(int i10) {
        this.productId = i10;
    }

    public void setSeourl(String str) {
        this.seourl = str;
    }

    public void setTotalScore(int i10) {
        this.totalScore = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
