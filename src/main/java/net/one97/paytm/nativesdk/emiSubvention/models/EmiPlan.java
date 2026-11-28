package net.one97.paytm.nativesdk.emiSubvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiPlan extends BaseDataModel {

    @SerializedName(SDKConstants.KEY_BANK_CODE)
    @Expose
    private String bankCode;

    @SerializedName("bankLogoUrl")
    @Expose
    private String bankLogoUrl;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    @Expose
    private String bankName;

    @SerializedName("cardType")
    @Expose
    private String cardType;

    @SerializedName(SFMiYa.KEY_DETAILS)
    @Expose
    private List<PlanDetail> details = null;

    public String getBankCode() {
        return this.bankCode;
    }

    public String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getCardType() {
        return this.cardType;
    }

    public List<PlanDetail> getDetails() {
        return this.details;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setDetails(List<PlanDetail> list) {
        this.details = list;
    }
}
