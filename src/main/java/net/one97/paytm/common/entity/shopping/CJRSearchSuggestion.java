package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSearchSuggestion implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("value")
    private String mValue;

    public CJRSearchSuggestion(String str) {
        this.mValue = str;
    }

    public String getValue() {
        return this.mValue;
    }
}
