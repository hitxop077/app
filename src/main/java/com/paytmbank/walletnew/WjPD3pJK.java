package com.paytmbank.walletnew;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class WjPD3pJK extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    @Expose
    private Object f3258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("requestGuid")
    @Expose
    private Object f3259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("orderId")
    @Expose
    private Object f3260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("status")
    @Expose
    private Object f3261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusCode")
    @Expose
    private String f3262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    @Expose
    private String f3263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    @Expose
    private MY3jR f3264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("metadata")
    @Expose
    private Object f3265h;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("currentbalance")
        @Expose
        private String f3266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("walletRbiType")
        @Expose
        private String f3267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("trustFactor")
        @Expose
        private String f3268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("walletOperationType")
        @Expose
        private String f3269d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("isLimitApplicable")
        @Expose
        private Boolean f3270e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("limitMessage")
        @Expose
        private Object f3271f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("allowedBalance")
        @Expose
        private Object f3272g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @SerializedName("addMoneyDestination")
        @Expose
        private String f3273h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @SerializedName("response")
        @Expose
        private Object f3274i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @SerializedName("message")
        @Expose
        private String f3275j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @SerializedName("label")
        @Expose
        private String f3276k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @SerializedName("deepLink")
        @Expose
        private String f3277l;

        public String a() {
            return this.f3277l;
        }

        public Boolean b() {
            return this.f3270e;
        }

        public String c() {
            return this.f3276k;
        }

        public Object d() {
            return this.f3271f;
        }

        public String e() {
            return this.f3275j;
        }
    }

    public MY3jR a() {
        return this.f3264g;
    }
}
