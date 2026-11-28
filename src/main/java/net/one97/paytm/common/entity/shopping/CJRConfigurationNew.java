package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRConfigurationNew implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("caption")
    private String mCaption;

    @SerializedName(SFMiYa.UTILITY_KEY_PRODUCTS)
    private ArrayList<CJRDetailProduct> mProductList;

    public String getCaption() {
        return this.mCaption;
    }

    public ArrayList<CJRDetailProduct> getProductList() {
        return this.mProductList;
    }
}
