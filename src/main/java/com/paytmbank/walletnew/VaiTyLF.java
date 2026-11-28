package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBDataModelItem;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRTransaction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class VaiTyLF extends PBDataModelItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("mLastUpdateTime")
    private long f3228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("ledgerTag")
    private String f3229b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f3230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("orderId")
    private String f3231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f3232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f3233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    public ArrayList<CJRTransaction> f3234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("mMetadata")
    private String f3235h;

    public String a() {
        return this.f3229b;
    }

    public String b() {
        return this.f3231d;
    }

    @Override // com.paytmbank.walletnew.coreModel.PBDataModelItem
    public String getName() {
        return null;
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String str, Gson gson) {
        PBNetworkDataModel pBNetworkDataModel = (PBNetworkDataModel) gson.fromJson(str, (Class) getClass());
        if (!TextUtils.isEmpty(a())) {
            ((VaiTyLF) pBNetworkDataModel).a(a());
        }
        return pBNetworkDataModel;
    }

    public void a(String str) {
        this.f3229b = str;
    }
}
