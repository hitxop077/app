package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRIRCTCRedirect implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("mirctcuserid")
    private String mirctcuserid;

    @SerializedName("url")
    private String murl;

    @SerializedName("wsReturnUrl")
    private String mwsReturnUrl;

    @SerializedName("wsTxnId")
    private String mwsTxnId;

    @SerializedName("url_matching_text")
    private String urlMatchingText;

    public String getMurl() {
        return this.murl;
    }

    public String getMwsReturnUrl() {
        return this.mwsReturnUrl;
    }

    public String getMwsTxnId() {
        return this.mwsTxnId;
    }

    public String getUrlMatchingText() {
        return this.urlMatchingText;
    }
}
