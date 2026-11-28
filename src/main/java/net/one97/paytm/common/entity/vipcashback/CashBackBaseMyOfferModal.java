package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import p411nc.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CashBackBaseMyOfferModal extends AAnYcst {

    @SerializedName("data")
    private VIPCashBackOffer data;

    public VIPCashBackOffer getData() {
        return this.data;
    }

    public void setData(VIPCashBackOffer vIPCashBackOffer) {
        this.data = vIPCashBackOffer;
    }
}
