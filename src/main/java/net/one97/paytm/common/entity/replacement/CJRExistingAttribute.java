package net.one97.paytm.common.entity.replacement;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRExistingAttribute implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(SFMiYa.FILTER_BY_SIZE)
    private String mSize;

    public String getSize() {
        return this.mSize;
    }
}
