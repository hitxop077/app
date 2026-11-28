package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.io.Serializable;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.ResultInfo;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class TenuresBody implements Serializable {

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

    @SerializedName("planDetails")
    @Expose
    private List<PlanDetail> planDetails;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    @Expose
    private ResultInfo resultInfo;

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

    public List<PlanDetail> getPlanDetails() {
        return this.planDetails;
    }

    public ResultInfo getResultInfo() {
        return this.resultInfo;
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

    public void setPlanDetails(List<PlanDetail> list) {
        this.planDetails = list;
    }

    public void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }
}
