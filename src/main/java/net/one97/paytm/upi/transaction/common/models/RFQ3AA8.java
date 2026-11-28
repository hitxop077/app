package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class RFQ3AA8 extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("issue_id")
    private String issue_id;

    @SerializedName("serialVersionUID")
    private final Long serialVersionUID = 1L;

    @SerializedName("value")
    private String value;

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getIssue_id() {
        return this.issue_id;
    }

    public String getValue() {
        return this.value;
    }

    public void setDeeplink(String str) {
        this.deeplink = str;
    }

    public void setIssue_id(String str) {
        this.issue_id = str;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
