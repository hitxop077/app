package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LangEntity implements IJRDataModel {

    @SerializedName("key")
    private String key;

    @SerializedName("message")
    private String value;

    public LangEntity() {
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public LangEntity(String str, String str2) {
        this.key = str;
        this.value = str2;
    }
}
