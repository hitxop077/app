package net.one97.storefront.modal.grid;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CJROfferV1 implements Serializable {

    @SerializedName("subtext")
    private String mSubtext;

    @SerializedName("text")
    private String mText;

    @SerializedName("type")
    private String mType;

    public String getmSubtext() {
        return this.mSubtext;
    }

    public String getmText() {
        return this.mText;
    }

    public String getmType() {
        return this.mType;
    }

    public void setmSubtext(String str) {
        this.mSubtext = str;
    }

    public void setmText(String str) {
        this.mText = str;
    }

    public void setmType(String str) {
        this.mType = str;
    }
}
