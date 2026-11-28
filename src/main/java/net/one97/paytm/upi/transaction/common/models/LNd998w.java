package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class LNd998w extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("file")
    private String file;

    @SerializedName("issue_id")
    private Integer issueId;

    @SerializedName("key")
    private String key;

    @SerializedName("value")
    private String value;

    public String getFile() {
        return this.file;
    }

    public Integer getIssueId() {
        return this.issueId;
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public void setFile(String str) {
        this.file = str;
    }

    public void setIssueId(Integer num) {
        this.issueId = num;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
