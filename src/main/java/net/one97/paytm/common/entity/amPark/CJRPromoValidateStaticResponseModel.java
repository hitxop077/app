package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPromoValidateStaticResponseModel extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("cart")
    private CJRPrevalidateStaticInputModel cart;

    @SerializedName("status")
    private CJRAmParkPromoStatus status;

    public CJRPrevalidateStaticInputModel getCart() {
        return this.cart;
    }

    public CJRAmParkPromoStatus getStatus() {
        return this.status;
    }
}
