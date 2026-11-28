package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class DUbrP2J extends MYv3LMK implements WalletIJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("requestGuid")
    private Object f2283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("orderId")
    private Object f2284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("status")
    private String f2285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f2286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("response")
    private MY3jR f2288f;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("showBlockerPage")
        private Boolean f2289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(p497q7.SFMiYa.DEEP_LINK_URL)
        private String f2290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("bannerText")
        private String f2291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("cta")
        private String f2292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("ctaButtonText")
        private String f2293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
        private String f2294f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName(Item.KEY_TAG)
        private String f2295g;

        public String a() {
            return this.f2291c;
        }

        public String b() {
            return this.f2292d;
        }

        public String c() {
            return this.f2293e;
        }

        public String d() {
            return this.f2294f;
        }

        public String e() {
            return this.f2295g;
        }
    }

    public MY3jR a() {
        return this.f2288f;
    }
}
