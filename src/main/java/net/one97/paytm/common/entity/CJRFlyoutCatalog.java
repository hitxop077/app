package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.shopping.CJRCatalog;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CJRFlyoutCatalog extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("items")
    private CJRCatalog mFlyoutCatalog;

    public CJRCatalog getFlyoutCatalog() {
        return this.mFlyoutCatalog;
    }
}
