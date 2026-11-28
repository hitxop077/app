package com.paytmbank.walletnew;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class J40qTdSw extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f2517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("referenceNumber")
    private String f2518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("data")
    private MY3jR f2519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("askOTP")
    private String f2520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private AAnYcst f2521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("responseCode")
    private String f2522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("message")
    private String f2523h;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends IJRPaytmDataModel implements IJRDataModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("errorCode")
        private String f2524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("errorMsg")
        private String f2525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("subError")
        private RFQ3AA8 f2526c;

        public String a() {
            return this.f2524a;
        }

        public String b() {
            return this.f2525b;
        }

        public RFQ3AA8 c() {
            return this.f2526c;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends PBNetworkDataModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("beneficiaryId")
        private String f2527a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends PBNetworkDataModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("code")
        private String f2528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("message")
        private String f2529b;

        public String a() {
            return this.f2528a;
        }
    }

    public void a(String str) {
        this.f2520e = str;
    }

    public String b() {
        return this.f2523h;
    }

    public String c() {
        return this.f2518c;
    }

    public String d() {
        return this.f2517b;
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String str, Gson gson) {
        J40qTdSw j40qTdSw = (J40qTdSw) gson.fromJson(str, (Class) getClass());
        j40qTdSw.a(getNetworkResponse().headers.get("is_otp_auth_required"));
        return j40qTdSw;
    }

    public AAnYcst a() {
        return this.f2521f;
    }
}
