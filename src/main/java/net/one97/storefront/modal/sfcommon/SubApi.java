package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SubApi implements Serializable {

    @SerializedName("name")
    private String mName;

    @SerializedName("version")
    private Long mVersion;

    public String getName() {
        return this.mName;
    }

    public Long getVersion() {
        return this.mVersion;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setVersion(Long l10) {
        this.mVersion = l10;
    }
}
