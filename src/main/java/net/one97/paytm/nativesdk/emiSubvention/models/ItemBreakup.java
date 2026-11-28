package net.one97.paytm.nativesdk.emiSubvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ItemBreakup extends BaseDataModel {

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
