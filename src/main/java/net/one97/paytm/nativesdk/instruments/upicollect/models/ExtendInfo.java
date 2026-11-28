package net.one97.paytm.nativesdk.instruments.upicollect.models;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ExtendInfo extends BaseDataModel {

    @SerializedName("additionalInfo")
    private String additionInfo;

    @SerializedName("comments")
    private String comments;

    @SerializedName("mercUnqRef")
    private String mercUnqRef;

    @SerializedName("payerCmid")
    private String payerCmid;

    @SerializedName("payerPSPApp")
    private String payerPSPApp;

    @SerializedName("planId")
    private String planId;

    @SerializedName("sdkType")
    private String sdkType;

    @SerializedName("udf1")
    private String udf1;

    @SerializedName("udf2")
    private String udf2;

    @SerializedName("udf3")
    private String udf3;

    @SerializedName(PayUtility.USE_FD_PAYMODE)
    private Boolean useInvestmentAsFundingSource;

    public String getAdditionInfo() {
        return this.additionInfo;
    }

    public String getComments() {
        return this.comments;
    }

    public String getMercUnqRef() {
        return this.mercUnqRef;
    }

    public String getPayerCmid() {
        return this.payerCmid;
    }

    public String getPayerPSPApp() {
        return this.payerPSPApp;
    }

    public String getPlanId() {
        return this.planId;
    }

    public String getSdkType() {
        return this.sdkType;
    }

    public String getUdf1() {
        return this.udf1;
    }

    public String getUdf2() {
        return this.udf2;
    }

    public String getUdf3() {
        return this.udf3;
    }

    public Boolean getUseInvestmentAsFundingSource() {
        return this.useInvestmentAsFundingSource;
    }

    public void setAdditionInfo(String str) {
        this.additionInfo = str;
    }

    public void setComments(String str) {
        this.comments = str;
    }

    public void setMercUnqRef(String str) {
        this.mercUnqRef = str;
    }

    public void setPayerCmid(String str) {
        this.payerCmid = str;
    }

    public void setPayerPSPApp(String str) {
        this.payerPSPApp = str;
    }

    public void setPlanId(String str) {
        this.planId = str;
    }

    public void setSdkType(String str) {
        this.sdkType = str;
    }

    public void setUdf1(String str) {
        this.udf1 = str;
    }

    public void setUdf2(String str) {
        this.udf2 = str;
    }

    public void setUdf3(String str) {
        this.udf3 = str;
    }

    public void setUseInvestmentAsFundingSource(Boolean bool) {
        this.useInvestmentAsFundingSource = bool;
    }
}
