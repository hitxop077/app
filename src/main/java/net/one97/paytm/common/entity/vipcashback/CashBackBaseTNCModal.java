package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import p411nc.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CashBackBaseTNCModal extends AAnYcst {

    @SerializedName("data")
    private CashBackTnCModal data;

    public CashBackTnCModal getData() {
        return this.data;
    }

    public void setData(CashBackTnCModal cashBackTnCModal) {
        this.data = cashBackTnCModal;
    }
}
