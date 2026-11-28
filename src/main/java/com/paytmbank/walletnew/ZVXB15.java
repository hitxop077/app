package com.paytmbank.walletnew;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZVXB15 extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("request")
    @Expose
    private MY3jR f3395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("platformName")
    @Expose
    private String f3396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("operationType")
    @Expose
    private String f3397c;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName(CJRWWalletKYCDetailsKeys.SSO_ID)
        @Expose
        private String f3398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("targetPhoneNo")
        @Expose
        private String f3399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("targetCustId")
        @Expose
        private Object f3400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("mid")
        @Expose
        private Object f3401d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("walletOperationType")
        @Expose
        private String f3402e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("amount")
        @Expose
        private Double f3403f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("addMoneyDestination")
        @Expose
        private String f3404g;

        public void a(String str) {
            this.f3404g = str;
        }

        public void b(String str) {
            this.f3402e = str;
        }

        public void a(Double d10) {
            this.f3403f = d10;
        }
    }

    public void a(MY3jR mY3jR) {
        this.f3395a = mY3jR;
    }

    public void b(String str) {
        this.f3396b = str;
    }

    public void a(String str) {
        this.f3397c = str;
    }
}
