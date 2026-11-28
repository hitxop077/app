package net.one97.paytm.nativesdk.emiSubvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CartItem extends BaseDataModel {

    @SerializedName("emi_offers")
    @Expose
    private EmiOffers emiOffers;

    public EmiOffers getEmiOffers() {
        return this.emiOffers;
    }

    public void setEmiOffers(EmiOffers emiOffers) {
        this.emiOffers = emiOffers;
    }
}
