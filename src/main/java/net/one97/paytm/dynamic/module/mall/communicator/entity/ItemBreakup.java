package net.one97.paytm.dynamic.module.mall.communicator.entity;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.Gratifications;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ItemBreakup extends IJRPaytmDataModel {

    @SerializedName(EMIConstants.EFFECTIVE_PRICE)
    @Expose
    private Double effectivePrice;

    @SerializedName(ScanNPayPaymentsConstants.EMI)
    @Expose
    private Double emi;

    @SerializedName("gratifications")
    @Expose
    private List<Gratifications> gratifications = null;

    @SerializedName("interest")
    @Expose
    private Integer interest;

    @SerializedName(SDKConstants.OFFER_ID)
    @Expose
    private String offerId;

    @SerializedName("subventionType")
    @Expose
    private String subventionType;

    public Double getEffectivePrice() {
        return this.effectivePrice;
    }

    public Double getEmi() {
        return this.emi;
    }

    public List<Gratifications> getGratifications() {
        return this.gratifications;
    }

    public Integer getInterest() {
        return this.interest;
    }

    public String getOfferId() {
        return this.offerId;
    }

    public String getSubventionType() {
        return this.subventionType;
    }

    public void setEffectivePrice(Double d10) {
        this.effectivePrice = d10;
    }

    public void setEmi(Double d10) {
        this.emi = d10;
    }

    public void setGratifications(List<Gratifications> list) {
        this.gratifications = list;
    }

    public void setInterest(Integer num) {
        this.interest = num;
    }

    public void setOfferId(String str) {
        this.offerId = str;
    }

    public void setSubventionType(String str) {
        this.subventionType = str;
    }
}
