package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class SwmaT extends MYv3LMK implements WalletIJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    private Object f3017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("requestGuid")
    private Object f3018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("orderId")
    private Object f3019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("status")
    private String f3020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f3021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f3022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    private MY3jR f3023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("metadata")
    private Object f3024h;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName(p497q7.SFMiYa.SUBSCRIPTION_ID)
        private String f3025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("transactionToken")
        private String f3026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("orderId")
        private String f3027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("mid")
        private String f3028d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("callbackUrl")
        private String f3029e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("txnAmount")
        private C1287MY3jR f3030f;

        /* JADX INFO: renamed from: com.paytmbank.walletnew.SwmaT$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1287MY3jR extends MYv3LMK {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("value")
            private String f3031a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName(PayUtility.CURRENCY)
            private String f3032b;

            public String a() {
                return this.f3031a;
            }
        }

        public String a() {
            return this.f3028d;
        }

        public String b() {
            return this.f3027c;
        }

        public String c() {
            return this.f3025a;
        }

        public String d() {
            return this.f3026b;
        }

        public C1287MY3jR e() {
            return this.f3030f;
        }
    }

    public MY3jR a() {
        return this.f3023g;
    }

    public String b() {
        return this.f3022f;
    }

    public String getStatusCode() {
        return this.f3021e;
    }
}
