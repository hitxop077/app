package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAttribute implements IJRDataModel {

    @SerializedName(SFMiYa.FILTER_BY_COLOR)
    private String color;

    @SerializedName(SFMiYa.FILTER_BY_SIZE)
    private String mSize;

    public String getColor() {
        return this.color;
    }

    public String getSize() {
        return this.mSize;
    }
}
