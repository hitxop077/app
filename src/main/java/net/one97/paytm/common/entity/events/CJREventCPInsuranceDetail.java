package net.one97.paytm.common.entity.events;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJREventCPInsuranceDetail implements IJRDataModel {

    @SerializedName("insurance_id")
    private int insuranceId;

    @SerializedName("premium")
    private int premium;

    @SerializedName("price")
    private int price;

    @SerializedName("premium_tax_details")
    private CJREventCPPremiumTaxDetail taxDetail;

    @SerializedName(SFMiYa.KEY_PREPROCESS_TICKET_ID)
    private long ticketId;

    public int getInsuranceId() {
        return this.insuranceId;
    }

    public int getPremium() {
        return this.premium;
    }

    public int getPrice() {
        return this.price;
    }

    public CJREventCPPremiumTaxDetail getTaxDetail() {
        return this.taxDetail;
    }

    public long getTicketId() {
        return this.ticketId;
    }
}
