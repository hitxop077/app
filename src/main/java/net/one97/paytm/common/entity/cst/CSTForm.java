package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CSTForm implements IJRDataModel {

    @SerializedName("display_text")
    private String display_text;

    @SerializedName("file")
    private String file;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private int f3893id;

    @SerializedName("issue_id")
    private int issue_id;

    @SerializedName("key")
    private String key;

    @SerializedName("value")
    private String value;

    public String getDisplay_text() {
        return this.display_text;
    }

    public String getFile() {
        return this.file;
    }

    public int getId() {
        return this.f3893id;
    }

    public int getIssue_id() {
        return this.issue_id;
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public void setDisplay_text(String str) {
        this.display_text = str;
    }

    public void setFile(String str) {
        this.file = str;
    }

    public void setId(int i10) {
        this.f3893id = i10;
    }

    public void setIssue_id(int i10) {
        this.issue_id = i10;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
