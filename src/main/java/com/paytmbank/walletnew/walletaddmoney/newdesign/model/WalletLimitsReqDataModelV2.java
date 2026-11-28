package com.paytmbank.walletnew.walletaddmoney.newdesign.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.MYv3LMK;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class WalletLimitsReqDataModelV2 extends PBNetworkDataModel {

    @SerializedName("operationType")
    @Expose
    private String operationType;

    @SerializedName("platformName")
    @Expose
    private String platformName;

    @SerializedName("request")
    @Expose
    private String request;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName(CJRWWalletKYCDetailsKeys.SSO_ID)
        @Expose
        private String f3752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("targetPhoneNo")
        @Expose
        private String f3753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("targetCustId")
        @Expose
        private Object f3754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("mid")
        @Expose
        private Object f3755d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("walletOperationType")
        @Expose
        private String f3756e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("amount")
        @Expose
        private Double f3757f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("addMoneyDestination")
        @Expose
        private String f3758g;

        public void a(String str) {
            this.f3758g = str;
        }

        public void b(String str) {
            this.f3756e = str;
        }

        public void a(Double d10) {
            this.f3757f = d10;
        }
    }

    public String getOperationType() {
        return this.operationType;
    }

    public String getPlatformName() {
        return this.platformName;
    }

    public String getRequest() {
        return this.request;
    }

    public void setOperationType(String str) {
        this.operationType = str;
    }

    public void setPlatformName(String str) {
        this.platformName = str;
    }

    public void setRequest(String str) {
        this.request = str;
    }
}
