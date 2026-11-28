package net.one97.paytm.common.entity.replacement;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRReplacementURLParams implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("data")
    private CJRURLParamsBody mData;

    @SerializedName("method")
    private String mMethod;

    @SerializedName("url")
    private String mUrl;

    public CJRURLParamsBody getData() {
        return this.mData;
    }

    public String getMethod() {
        return this.mMethod;
    }

    public String getUrl() {
        return this.mUrl;
    }
}
