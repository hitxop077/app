package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPromoValidateResponseModel extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("cart")
    private CJRPrevalidateInputModel cart;

    @SerializedName("status")
    private CJRAmParkPromoStatus status;

    public CJRPrevalidateInputModel getCart() {
        return this.cart;
    }

    public CJRAmParkPromoStatus getStatus() {
        return this.status;
    }
}
