package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryFulfillment implements IJRDataModel {

    @SerializedName(SFMiYa.ORDER_FF_RESPONSE)
    private CJROrderSummaryFulfillmentResponse fulfillment_response;

    public CJROrderSummaryFulfillmentResponse getFulfillment_response() {
        return this.fulfillment_response;
    }

    public void setFulfillment_response(CJROrderSummaryFulfillmentResponse cJROrderSummaryFulfillmentResponse) {
        this.fulfillment_response = cJROrderSummaryFulfillmentResponse;
    }
}
