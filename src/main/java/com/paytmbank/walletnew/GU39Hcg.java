package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import net.one97.paytm.common.entity.wallet.CJRIMPSInitiateExtraInfoDataModel;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GU39Hcg extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("message")
    protected String f2358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("status")
    protected String f2359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID)
    protected String f2360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("rrn")
    protected String f2361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("response_code")
    protected int f2362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("resume_id")
    protected int f2363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("target_account")
    protected String f2364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("mw_txn_id")
    protected String f2365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName(TxnTagBottomSheetV3.TRANSACTION_DATE)
    protected String f2366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("amount")
    protected String f2367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("externalTransactionId")
    protected String f2368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName("cst_ifsc")
    protected String f2369l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("extra_info")
    private CJRIMPSInitiateExtraInfoDataModel f2370m;
}
