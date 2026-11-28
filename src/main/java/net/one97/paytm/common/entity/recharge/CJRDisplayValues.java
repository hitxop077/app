package net.one97.paytm.common.entity.recharge;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRDisplayValues implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("label")
    private String mLabel;

    @SerializedName("value")
    private String mValue;

    public String getLabel() {
        return this.mLabel;
    }

    public String getValue() {
        return this.mValue;
    }

    public void setmLabel(String str) {
        this.mLabel = str;
    }

    public void setmValue(String str) {
        this.mValue = str;
    }
}
