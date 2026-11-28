package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.nativesdk.common.model.Head;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiValidatePlan;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ValidateTenureResponse extends IJRPaytmDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    @Expose
    private EmiValidatePlan emiValidatePlan;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    @Expose
    private Head head;

    public EmiValidatePlan getEmiValidatePlan() {
        return this.emiValidatePlan;
    }

    public Head getHead() {
        return this.head;
    }

    public void setEmiValidatePlan(EmiValidatePlan emiValidatePlan) {
        this.emiValidatePlan = emiValidatePlan;
    }

    public void setHead(Head head) {
        this.head = head;
    }
}
