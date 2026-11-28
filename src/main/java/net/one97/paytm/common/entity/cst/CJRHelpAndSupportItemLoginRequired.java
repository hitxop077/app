package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHelpAndSupportItemLoginRequired implements IJRDataModel {

    @SerializedName("file")
    String file;

    @SerializedName("issue_id")
    int issueId;

    @SerializedName("key")
    String key;

    @SerializedName("serialVersionUID")
    private final Long serialVersionUID = 1L;

    @SerializedName("value")
    String value;

    public String getFile() {
        return this.file;
    }

    public int getIssueId() {
        return this.issueId;
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public boolean isLoginRequired() {
        try {
            String str = this.value;
            return str != null && Integer.parseInt(str) == 1;
        } catch (Exception unused) {
        }
    }

    public void setFile(String str) {
        this.file = str;
    }

    public void setIssueId(int i10) {
        this.issueId = i10;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
