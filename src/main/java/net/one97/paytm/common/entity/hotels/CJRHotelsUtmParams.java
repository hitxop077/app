package net.one97.paytm.common.entity.hotels;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHotelsUtmParams implements IJRDataModel {

    @SerializedName("mPushUtmSource")
    private String mPushUtmSource;

    @SerializedName("mUtmCampaign")
    private String mUtmCampaign;

    @SerializedName("mUtmContent")
    private String mUtmContent;

    @SerializedName("mUtmMedium")
    private String mUtmMedium;

    @SerializedName("mUtmTerm")
    private String mUtmTerm;

    public CJRHotelsUtmParams() {
    }

    public String getUtmCampaign() {
        return this.mUtmCampaign;
    }

    public String getUtmContent() {
        return this.mUtmContent;
    }

    public String getUtmMedium() {
        return this.mUtmMedium;
    }

    public String getUtmSource() {
        return this.mPushUtmSource;
    }

    public String getUtmTerm() {
        return this.mUtmTerm;
    }

    public void setPushUtmSource(String str) {
        this.mPushUtmSource = str;
    }

    public void setUtmCampaign(String str) {
        this.mUtmCampaign = str;
    }

    public void setUtmContent(String str) {
        this.mUtmContent = str;
    }

    public void setUtmMedium(String str) {
        this.mUtmMedium = str;
    }

    public void setUtmTerm(String str) {
        this.mUtmTerm = str;
    }

    public CJRHotelsUtmParams(CJRHotelsUtmParams cJRHotelsUtmParams) {
        if (cJRHotelsUtmParams != null) {
            this.mPushUtmSource = cJRHotelsUtmParams.getUtmSource();
            this.mUtmCampaign = cJRHotelsUtmParams.getUtmCampaign();
            this.mUtmContent = cJRHotelsUtmParams.getUtmContent();
            this.mUtmMedium = cJRHotelsUtmParams.getUtmMedium();
            this.mUtmTerm = cJRHotelsUtmParams.getUtmTerm();
        }
    }
}
