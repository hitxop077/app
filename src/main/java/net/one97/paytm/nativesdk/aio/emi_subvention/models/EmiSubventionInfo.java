package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import net.one97.paytm.nativesdk.common.model.EmiAmount;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiSubventionInfo implements Serializable {

    @SerializedName("finalTransactionAmount")
    @Expose
    private EmiAmount finalTransactionAmount;

    @SerializedName(EMIConstants.EMI_ITEM_OFFER_DETAILS)
    @Expose
    private Object itemOfferDetails;

    @SerializedName("subventionPlanId")
    @Expose
    private String subventionPlanId;

    public EmiSubventionInfo(String str, EmiAmount emiAmount, Object obj) {
        this.subventionPlanId = str;
        this.finalTransactionAmount = emiAmount;
        this.itemOfferDetails = obj;
    }

    public EmiAmount getFinalTransactionAmount() {
        return this.finalTransactionAmount;
    }

    public Object getItemOfferDetails() {
        return this.itemOfferDetails;
    }

    public String getSubventionPlanId() {
        return this.subventionPlanId;
    }

    public void setFinalTransactionAmount(EmiAmount emiAmount) {
        this.finalTransactionAmount = emiAmount;
    }

    public void setItemOfferDetails(Object obj) {
        this.itemOfferDetails = obj;
    }

    public void setSubventionPlanId(String str) {
        this.subventionPlanId = str;
    }
}
