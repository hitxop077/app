package net.one97.paytm.nativesdk.emiSubvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiOffers extends BaseDataModel {

    @SerializedName(SFMiYa.EMI_PLAN_ID)
    @Expose
    private ItemBreakup plan;

    public ItemBreakup getPlan() {
        return this.plan;
    }

    public void setPlan(ItemBreakup itemBreakup) {
        this.plan = itemBreakup;
    }
}
