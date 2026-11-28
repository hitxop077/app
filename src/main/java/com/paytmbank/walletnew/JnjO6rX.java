package com.paytmbank.walletnew;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import easypay.manager.Constants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JnjO6rX extends MYv3LMK implements WalletIJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    private Object f2551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("requestGuid")
    private Object f2552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("orderId")
    private Object f2553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("status")
    private String f2554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f2555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    private MY3jR f2557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("metadata")
    private Object f2558h;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("custId")
        @Expose
        private String f2559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("txnId")
        @Expose
        private String f2560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("statusOfLatestTxn")
        @Expose
        private String f2561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("statusMsg")
        @Expose
        private String f2562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("timestamp")
        @Expose
        private String f2563e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("statusOfSubscription")
        @Expose
        private String f2564f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("cardId")
        @Expose
        private String f2565g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @SerializedName("subscriptionAmount")
        @Expose
        private String f2566h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @SerializedName("topUpAmount")
        private String f2567i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @SerializedName("subscriptionMessage")
        private String f2568j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @SerializedName("subscriptionUpdateTime")
        private String f2569k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @SerializedName("bankLogo")
        private String f2570l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @SerializedName(SDKConstants.KEY_PAYMODE)
        private String f2571m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @SerializedName("accNo")
        private String f2572n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @SerializedName(Constants.EVENTS_BANK_NAME)
        private String f2573o;

        public String a() {
            return this.f2564f;
        }
    }

    public MY3jR a() {
        return this.f2557g;
    }

    public String b() {
        return this.f2556f;
    }
}
