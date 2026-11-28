package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import androidx.lifecycle.AndroidViewModel;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeErrorCode;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.PassbookType;
import com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.walletaddmoney.newdesign.model.VisibilityMetadata;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletlanding.model.AMCashWalletResponse;
import com.paytmbank.walletnew.walletlanding.model.AMSubWallet;
import com.paytmbank.walletnew.walletlanding.model.CJRUserDetailsResponse;
import com.paytmbank.walletnew.walletlanding.model.FetchUserDetailsIntent;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import com.paytmbank.walletnew.walletlanding.model.WalletCommonErrorRes;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class x0 extends AndroidViewModel implements IJRAddMoneyHelperListener, XHtY1tQ {
    public final androidx.lifecycle.AfGFIA aunfN;
    public androidx.lifecycle.AfGFIA b1ifR025;
    public final androidx.lifecycle.AfGFIA bBHqyf;
    public final androidx.lifecycle.AfGFIA c7YX1WU9;
    public final androidx.lifecycle.AfGFIA cOkM2;
    public int cVvgdo;
    public final androidx.databinding.JQAVH cYUiV;
    public final androidx.lifecycle.AfGFIA ca3iT;
    public int cb8NZGY;
    public int d2pAT;
    public String dNE3s;
    public androidx.lifecycle.AfGFIA dUMDR3;
    public androidx.lifecycle.AfGFIA e6J7pX;
    public final androidx.databinding.JQAVH egwiL;
    public androidx.lifecycle.AfGFIA fUgw8K;
    public CJRAddMoneyHelper fdmP9GD;
    public double fhDfH;
    public final androidx.lifecycle.AfGFIA fuOP47Cb;
    public final androidx.lifecycle.AfGFIA gCEutX;
    public final androidx.lifecycle.AfGFIA gWHlGdCk;
    public String gmzPK;
    public final androidx.lifecycle.AfGFIA gzG2nSGx;
    public final androidx.databinding.JQAVH hPPIn;
    public String i2VlO;
    public final androidx.lifecycle.AfGFIA iAc5tE;
    public final androidx.lifecycle.AfGFIA iKLSkMU1;
    public String iSYsk6K;
    public androidx.lifecycle.AfGFIA j22Ow9vN;
    public final androidx.lifecycle.AfGFIA jG3Kcwxd;
    public boolean jLPNJQ;
    public boolean jMJwZ;
    public androidx.databinding.JQAVH jac3rpKK;
    public final androidx.lifecycle.AfGFIA jjhZYMmG;
    public final androidx.lifecycle.AfGFIA kEFka3;
    public final androidx.lifecycle.AfGFIA kTQyJgB;
    public int kZTVc;
    public Ra.AAnYcst lMYBjm1Z;
    public final androidx.databinding.JQAVH lw3QOa;
    public final androidx.lifecycle.AfGFIA lxTJQA;
    public final androidx.lifecycle.AfGFIA mMP995;
    public final androidx.lifecycle.AfGFIA mmRtg;
    public androidx.lifecycle.AfGFIA n9X1Hwmn;
    public final androidx.lifecycle.AfGFIA nhkrxQ;
    public final MF0hzK njNibPNp;
    public androidx.lifecycle.AfGFIA p6iT88D;
    public final androidx.lifecycle.AfGFIA pJRO5;
    public final androidx.lifecycle.AfGFIA pLwVUFgf;
    public final androidx.lifecycle.AfGFIA pl7gz;
    public boolean pz7TsV;
    public final androidx.lifecycle.AfGFIA qIFPdAS;
    public final androidx.lifecycle.AfGFIA qLTwSRg;
    public boolean qOG2riO;
    public final androidx.lifecycle.AfGFIA qfNLGfG;
    public final androidx.lifecycle.AfGFIA rIHX3;
    public final androidx.lifecycle.AfGFIA rNBr2J6;
    public final androidx.lifecycle.AfGFIA rVVCuD;
    public androidx.lifecycle.AfGFIA rpQQ1bZ;
    public final androidx.lifecycle.AfGFIA sRtu3PUY;
    public final androidx.lifecycle.AfGFIA t6vEnjR;
    public final androidx.databinding.JQAVH tEbMphw;
    public final androidx.lifecycle.AfGFIA tsE7SX;
    public androidx.databinding.JQAVH unpHX;
    public final androidx.lifecycle.AfGFIA utI2b6;
    public boolean uvpAZ;
    public final androidx.lifecycle.AfGFIA v5dmPkk;
    public final androidx.databinding.JQAVH v89owQ;
    public boolean v8p4FNN;
    public int vdTItb1;
    public Double vo5p9AUA;
    public boolean vskcqLTQ;
    public final androidx.lifecycle.AfGFIA vuQglJb;
    public final androidx.lifecycle.AfGFIA vzUOf;
    public boolean w8CBmK;
    public final androidx.lifecycle.AfGFIA wF4dOnYr;
    public boolean x1WJE9FH;
    public List x7Pg0Y;
    public final androidx.lifecycle.AfGFIA xDFeab8G;
    public final String xINpNt2d;
    public boolean xKNXp;
    public final androidx.lifecycle.AfGFIA xnFvJEz;
    public final androidx.databinding.JQAVH yTL1Gt;
    public final androidx.lifecycle.AfGFIA ytgMq;
    public String zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements DuP75 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        public GU39Hcg() {
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            String name;
            PBNetworkResponse pBNetworkResponse;
            x0.this.wF4dOnYr.setValue(null);
            String str = x0.this.xINpNt2d;
            new MY3jR();
            Method enclosingMethod = MY3jR.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), SDKConstants.API_ERROR, "WALLET_LANDING", String.valueOf((pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null) ? null : Integer.valueOf(pBNetworkResponse.statusCode))), "fetchWalletFreezeDetails onError() method error msg: " + (pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null), pBNetworkCustomError != null ? pBNetworkCustomError.getUrl() : null);
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof DUbrP2J) {
                x0.this.wF4dOnYr.setValue(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements DuP75 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 {
        }

        public HicDZW() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002d  */
        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            String name;
            PBNetworkResponse pBNetworkResponse;
            int i10;
            if (x0.this.w3z30k()) {
                if ((pBNetworkCustomError != null ? pBNetworkCustomError.networkResponse : null) == null || !((i10 = pBNetworkCustomError.networkResponse.statusCode) == 403 || i10 == 401 || i10 == 410)) {
                    x0.this.ca3iT.setValue(new YHkH3a(pBNetworkCustomError));
                } else {
                    x0.this.rIHX3.setValue(Boolean.TRUE);
                }
            } else {
                x0.this.ca3iT.setValue(new YHkH3a(pBNetworkCustomError));
            }
            androidx.lifecycle.AfGFIA afGFIA = x0.this.xDFeab8G;
            Boolean bool = Boolean.FALSE;
            afGFIA.setValue(bool);
            x0.this.csdTuPIG().postValue(bool);
            try {
                HashMap map = new HashMap();
                map.put(HawkEyeUtils.FILE_NAME, x0.this.xINpNt2d);
                new MY3jR();
                Method enclosingMethod = MY3jR.class.getEnclosingMethod();
                if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                    name = "";
                }
                map.put(HawkEyeUtils.FUNCTION_NAME, name);
                map.put("origin", SDKConstants.API_ERROR);
                map.put("flowType", "WALLET_LANDING");
                map.put("errorCode", HawkEyeErrorCode.API_ERROR.getErrorCode());
                map.put("statusCode", String.valueOf((pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null) ? null : Integer.valueOf(pBNetworkResponse.statusCode)));
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.WALLET_BALANCE, (HashMap<String, String>) map, pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null, pBNetworkCustomError != null ? pBNetworkCustomError.getUrl() : null);
            } catch (Exception e10) {
                String unused = x0.this.xINpNt2d;
                e10.getMessage();
            }
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            double balance;
            String name;
            String name2;
            List<AMSubWallet> subWalletDetailList;
            if (pBNetworkDataModel != null && (pBNetworkDataModel instanceof ZKlYMVf)) {
                ZKlYMVf zKlYMVf = (ZKlYMVf) pBNetworkDataModel;
                AMCashWalletResponse aMCashWalletResponseA = zKlYMVf.a();
                if (aMCashWalletResponseA != null) {
                    CJRWalletUtility.INSTANCE.setPrefMainWalletBalance(x0.this.getApplication(), aMCashWalletResponseA.getMPaytmBankWalletBalance());
                }
                AMCashWalletResponse aMCashWalletResponseA2 = zKlYMVf.a();
                double balance2 = 0.0d;
                if (aMCashWalletResponseA2 == null || (subWalletDetailList = aMCashWalletResponseA2.getSubWalletDetailList()) == null) {
                    balance = 0.0d;
                } else {
                    balance = 0.0d;
                    for (AMSubWallet aMSubWallet : subWalletDetailList) {
                        if (aMSubWallet.getSubWalletType() == PassbookType.GIFT_VOUCHER.getValue()) {
                            balance += aMSubWallet.getBalance();
                        }
                    }
                }
                x0 x0Var = x0.this;
                CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
                cJRWalletUtility.setPrefVoucherBalance(x0Var.getApplication(), balance);
                AMCashWalletResponse aMCashWalletResponseA3 = zKlYMVf.a();
                if (aMCashWalletResponseA3 != null) {
                    x0 x0Var2 = x0.this;
                    R19Com r19ComM8rcW6 = x0Var2.m8rcW6(aMCashWalletResponseA3);
                    Double paytmBalance = cJRWalletUtility.getPaytmBalance(r19ComM8rcW6);
                    double addMoneyAndGvCombineBalance = cJRWalletUtility.getAddMoneyAndGvCombineBalance(r19ComM8rcW6);
                    cJRWalletUtility.setPrefWalletBalance(x0Var2.getApplication(), paytmBalance);
                    cJRWalletUtility.setPrefWalletAndGvBalance(x0Var2.getApplication(), addMoneyAndGvCombineBalance);
                    x0Var2.eeGvX4e(aMCashWalletResponseA3.getMAddableAmount());
                    x0Var2.zqwV0(x0Var2.getApplication(), aMCashWalletResponseA3.getMWalletGrade());
                    x0Var2.xDFeab8G.setValue(Boolean.FALSE);
                }
                try {
                    androidx.lifecycle.AfGFIA afGFIA = x0.this.pLwVUFgf;
                    AMCashWalletResponse aMCashWalletResponseA4 = ((ZKlYMVf) pBNetworkDataModel).a();
                    afGFIA.setValue(aMCashWalletResponseA4 != null ? aMCashWalletResponseA4.getUserWalletFreezeDetails() : null);
                } catch (Exception e10) {
                    String str = x0.this.xINpNt2d;
                    new AAnYcst();
                    Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
                    if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                        name = "";
                    }
                    HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "WalletUserBalance success FreezeDetails catch block message: " + e10.getMessage(), "");
                    e10.printStackTrace();
                }
                try {
                    x0.this.jG3Kcwxd.setValue(x0.this.gUh8W(((ZKlYMVf) pBNetworkDataModel).a().getSubWalletDetailList()));
                    List list = (List) x0.this.jG3Kcwxd.getValue();
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            balance2 += ((AMSubWallet) it2.next()).getBalance();
                        }
                    }
                    x0.this.rVVCuD.setValue(Double.valueOf(balance2));
                } catch (Exception e11) {
                    String str2 = x0.this.xINpNt2d;
                    new RFQ3AA8();
                    Method enclosingMethod2 = RFQ3AA8.class.getEnclosingMethod();
                    if (enclosingMethod2 == null || (name2 = enclosingMethod2.getName()) == null) {
                        name2 = "";
                    }
                    HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str2, name2, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "WalletUserBalance success subWalletList catch block message: " + e11.getMessage(), "");
                    e11.printStackTrace();
                }
                try {
                    x0.this.qfNLGfG.setValue(Long.valueOf(((ZKlYMVf) pBNetworkDataModel).a().getMinKycCashLoadingExpiryDate()));
                } catch (Exception unused) {
                }
                try {
                    x0.this.kTQyJgB.setValue(Boolean.valueOf(((ZKlYMVf) pBNetworkDataModel).a().getMinKycCashLoadingExpired()));
                } catch (Exception unused2) {
                }
                x0.this.csdTuPIG().postValue(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements DuP75 {
        public JQAVH() {
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            x0.this.dalcauvV(pBNetworkCustomError != null ? pBNetworkCustomError.getAlertMessage() : null);
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel == null || !(pBNetworkDataModel instanceof AMUnblockedCard)) {
                return;
            }
            AMUnblockedCard aMUnblockedCard = (AMUnblockedCard) pBNetworkDataModel;
            String errorMessage = aMUnblockedCard.getErrorMessage();
            if (errorMessage == null || errorMessage.length() == 0) {
                x0.this.bJqVw();
            } else {
                x0.this.dalcauvV(aMUnblockedCard.getErrorMessage());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements DuP75 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        public LNd998w() {
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            String name;
            PBNetworkResponse pBNetworkResponse;
            x0.this.pl7gz.setValue(Boolean.FALSE);
            x0.this.ca3iT.setValue(new YHkH3a(pBNetworkCustomError));
            try {
                HashMap map = new HashMap();
                map.put(HawkEyeUtils.FILE_NAME, x0.this.xINpNt2d);
                new MY3jR();
                Method enclosingMethod = MY3jR.class.getEnclosingMethod();
                if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                    name = "";
                }
                map.put(HawkEyeUtils.FUNCTION_NAME, name);
                map.put("origin", SDKConstants.API_ERROR);
                map.put("flowType", "WALLET_LANDING");
                map.put("errorCode", HawkEyeErrorCode.API_ERROR.getErrorCode());
                map.put("statusCode", String.valueOf((pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null) ? null : Integer.valueOf(pBNetworkResponse.statusCode)));
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.CREATE_SUBSCRIPTION_V2, (HashMap<String, String>) map, pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null, pBNetworkCustomError != null ? pBNetworkCustomError.getUrl() : null);
            } catch (Exception e10) {
                String unused = x0.this.xINpNt2d;
                e10.getMessage();
            }
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            x0.this.pl7gz.setValue(Boolean.FALSE);
            if (pBNetworkDataModel == null || !(pBNetworkDataModel instanceof SwmaT)) {
                return;
            }
            x0.this.vuQglJb.setValue(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3759a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f3761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f3762d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f3763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f3764f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String str, boolean z10, String str2, String str3, Continuation continuation) {
            super(2, continuation);
            this.f3761c = str;
            this.f3762d = z10;
            this.f3763e = str2;
            this.f3764f = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return x0.this.new Lx1jI(this.f3761c, this.f3762d, this.f3763e, this.f3764f, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [T, org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r8v1, types: [T, org.json.JSONObject] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            x0 x0Var;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f3759a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context applicationContext = x0.this.getApplication().getApplicationContext();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new JSONObject();
            String str = this.f3761c;
            if (str != null) {
                String str2 = this.f3763e;
                boolean z10 = this.f3762d;
                String str3 = this.f3764f;
                x0 x0Var2 = x0.this;
                ?? jSONObject = new JSONObject(str);
                objectRef.element = jSONObject;
                if (jSONObject.has(Ac.RFQ3AA8.GTM_KEY_PAGE)) {
                    JSONArray jSONArray = ((JSONObject) objectRef.element).getJSONArray(Ac.RFQ3AA8.GTM_KEY_PAGE);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                    JSONArray jSONArray2 = new JSONArray();
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        x0 x0Var3 = x0Var2;
                        JSONObject jSONObject2 = new JSONObject(jSONArray.get(i10).toString());
                        if (jSONObject2.has("visibility_metadata")) {
                            boolean z11 = z10;
                            String str4 = str3;
                            String str5 = str2;
                            z10 = z11;
                            str3 = str4;
                            if (com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.aXYSYCVY((VisibilityMetadata) new Gson().fromJson(jSONObject2.getString("visibility_metadata"), VisibilityMetadata.class), str5, p497q7.Lx1jI.mdZSo(applicationContext), z11, str4)) {
                                Intrinsics.checkNotNull(applicationContext);
                                str2 = str5;
                                x0Var = x0Var3;
                                jSONArray2.put(x0Var.kwniG(jSONObject2, str2, applicationContext, z10, str3));
                            } else {
                                str2 = str5;
                                x0Var = x0Var3;
                                Unit unit = Unit.INSTANCE;
                            }
                        } else {
                            x0Var = x0Var3;
                            Intrinsics.checkNotNull(applicationContext);
                            jSONArray2.put(x0Var.kwniG(jSONObject2, str2, applicationContext, z10, str3));
                        }
                        x0Var2 = x0Var;
                    }
                    ((JSONObject) objectRef.element).remove(Ac.RFQ3AA8.GTM_KEY_PAGE);
                    ((JSONObject) objectRef.element).put(Ac.RFQ3AA8.GTM_KEY_PAGE, jSONArray2);
                }
            }
            androidx.lifecycle.AfGFIA afGFIA = x0.this.mMP995;
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.f3762d);
            String string = ((JSONObject) objectRef.element).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            afGFIA.postValue(new Pair(boolBoxBoolean, StringsKt.replace$default(string, "\\/", "/", false, 4, (Object) null)));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AQgXmd6m.values().length];
            try {
                iArr[AQgXmd6m.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AQgXmd6m.API_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AQgXmd6m.NOT_APPLIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AQgXmd6m.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AQgXmd6m.TEMP_BLOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AQgXmd6m.ISSUED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements DuP75 {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        public N1vNRFSd(boolean z10, String str, String str2) {
            this.vo5p9AUA = z10;
            this.gmzPK = str;
            this.zYD7SXW6 = str2;
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            String name;
            PBNetworkResponse pBNetworkResponse;
            Objects.toString(pBNetworkCustomError);
            x0.this.mMP995.setValue(new Pair(Boolean.valueOf(this.vo5p9AUA), null));
            String str = x0.this.xINpNt2d;
            new MY3jR();
            Method enclosingMethod = MY3jR.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), SDKConstants.API_ERROR, "WALLET_LANDING", String.valueOf((pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null) ? null : Integer.valueOf(pBNetworkResponse.statusCode))), "fetchRemoteWalletLandingJson onError() method error msg: " + (pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null), pBNetworkCustomError != null ? pBNetworkCustomError.getUrl() : null);
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            HcxteB hcxteB;
            String strA;
            if (!(pBNetworkDataModel instanceof HcxteB) || (strA = (hcxteB = (HcxteB) pBNetworkDataModel).a()) == null || strA.length() == 0) {
                x0.this.mMP995.setValue(new Pair(Boolean.valueOf(this.vo5p9AUA), null));
                return;
            }
            if (com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.ivfTYNl(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("walletLandingSFDataSanitizingSupportedVersion_android", "10.58.0"))) {
                x0.this.mpAwBV(hcxteB.a(), this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
                return;
            }
            androidx.lifecycle.AfGFIA afGFIA = x0.this.mMP995;
            Boolean boolValueOf = Boolean.valueOf(this.vo5p9AUA);
            String strA2 = hcxteB.a();
            Intrinsics.checkNotNull(strA2);
            afGFIA.setValue(new Pair(boolValueOf, strA2));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements DuP75 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        public RFQ3AA8() {
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            String name;
            PBNetworkResponse pBNetworkResponse;
            x0.this.pl7gz.setValue(Boolean.FALSE);
            x0.this.ioVdxLDA().setValue(new A7mylo(false, false, null, null, 15, null));
            try {
                HashMap map = new HashMap();
                map.put(HawkEyeUtils.FILE_NAME, x0.this.xINpNt2d);
                new MY3jR();
                Method enclosingMethod = MY3jR.class.getEnclosingMethod();
                if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                    name = "";
                }
                map.put(HawkEyeUtils.FUNCTION_NAME, name);
                map.put("origin", SDKConstants.API_ERROR);
                map.put("flowType", "WALLET_LANDING");
                map.put("errorCode", HawkEyeErrorCode.API_ERROR.getErrorCode());
                map.put("statusCode", String.valueOf((pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null) ? null : Integer.valueOf(pBNetworkResponse.statusCode)));
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.CHECK_WALLET_LIMIT, (HashMap<String, String>) map, pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null, pBNetworkCustomError != null ? pBNetworkCustomError.getUrl() : null);
            } catch (Exception e10) {
                String unused = x0.this.xINpNt2d;
                e10.getMessage();
            }
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0090  */
        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            String strE;
            x0.this.pl7gz.setValue(Boolean.FALSE);
            if (pBNetworkDataModel instanceof WjPD3pJK) {
                A7mylo a7mylo = new A7mylo(false, false, null, null, 15, null);
                WjPD3pJK wjPD3pJK = (WjPD3pJK) pBNetworkDataModel;
                if (wjPD3pJK.a() != null) {
                    WjPD3pJK.MY3jR mY3jRA = wjPD3pJK.a();
                    if ((mY3jRA != null ? mY3jRA.b() : null) == null) {
                        a7mylo.a(false);
                    } else {
                        WjPD3pJK.MY3jR mY3jRA2 = wjPD3pJK.a();
                        Boolean boolB = mY3jRA2 != null ? mY3jRA2.b() : null;
                        Intrinsics.checkNotNull(boolB);
                        if (boolB.booleanValue()) {
                            a7mylo.a(true);
                            WjPD3pJK.MY3jR mY3jRA3 = wjPD3pJK.a();
                            if (mY3jRA3 == null || (strE = mY3jRA3.e()) == null) {
                                strE = "";
                            }
                            a7mylo.a(strE);
                            WjPD3pJK.MY3jR mY3jRA4 = wjPD3pJK.a();
                            Object objD = mY3jRA4 != null ? mY3jRA4.d() : null;
                            String str = objD instanceof String ? (String) objD : null;
                            String str2 = str != null ? str : "";
                            if (StringsKt.equals(str2, CJRWalletConstants.ERROR_CODE_ADD_MONEY_LIMIT_ERROR_1, true) || StringsKt.equals(str2, CJRWalletConstants.ERROR_CODE_ADD_MONEY_LIMIT_ERROR_2, true) || StringsKt.equals(str2, CJRWalletConstants.ERROR_CODE_ADD_MONEY_LIMIT_ERROR_3, true)) {
                                a7mylo.b(true);
                            }
                        } else {
                            a7mylo.a(false);
                        }
                    }
                } else {
                    a7mylo.a(false);
                }
                x0.this.ioVdxLDA().setValue(a7mylo);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3765a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements CJRFetchUserDetailsManager.FetchUserDetailsListener {
            public final /* synthetic */ x0 eszJ2B0a;

            public MY3jR(x0 x0Var) {
                this.eszJ2B0a = x0Var;
            }

            @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
            public void onError(WalletCommonErrorRes walletCommonErrorRes) {
                this.eszJ2B0a.v5dmPkk.postValue(null);
            }

            @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
            public void onSuccess(CJRUserDetailsResponse cJRUserDetailsResponse) {
                CJRUserDetailsResponse.Response response;
                this.eszJ2B0a.v5dmPkk.postValue((cJRUserDetailsResponse == null || (response = cJRUserDetailsResponse.getResponse()) == null) ? null : response.getKycStatus());
            }
        }

        public W7Cnq5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return x0.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f3765a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CJRFetchUserDetailsManager.fetchUserDetailsAndCache(FetchUserDetailsIntent.APP_LAUNCH, new MY3jR(x0.this), false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/paytmbank/walletnew/x0$i", "Lcom/google/gson/reflect/TypeToken;", "", "", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i extends TypeToken<List<? extends String>> {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class j implements DuP75 {

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/paytmbank/walletnew/x0$j$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/paytmbank/walletnew/f;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends TypeToken<List<? extends AMWalletCard>> {
        }

        public j() {
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            Intrinsics.checkNotNull(pBNetworkCustomError);
            pBNetworkCustomError.printStackTrace();
            ArrayList arrayList = new ArrayList();
            AMWalletCard aMWalletCard = new AMWalletCard(null, null, null, null, 15, null);
            AMWalletCardDetails aMWalletCardDetails = new AMWalletCardDetails(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
            aMWalletCardDetails.b(AQgXmd6m.FAILED.toString());
            aMWalletCard.a(aMWalletCardDetails);
            arrayList.add(aMWalletCard);
            x0.this.gCEutX.setValue(arrayList);
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            AMWalletCardDetails vdc;
            if (pBNetworkDataModel == null || !(pBNetworkDataModel instanceof AMWalletCard)) {
                return;
            }
            AMWalletCard aMWalletCard = (AMWalletCard) pBNetworkDataModel;
            if (aMWalletCard.getVdc() != null) {
                Object objFromJson = new Gson().fromJson(aMWalletCard.getListOfCardsResponse(), new a().getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                List list = (List) objFromJson;
                List listAVvcBYIN = x0.this.aVvcBYIN();
                if (listAVvcBYIN != null) {
                    int i10 = 0;
                    for (Object obj : listAVvcBYIN) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str = (String) obj;
                        if (i10 < list.size() && (vdc = ((AMWalletCard) list.get(i10)).getVdc()) != null) {
                            vdc.a(str);
                        }
                        i10 = i11;
                    }
                }
                x0.this.gCEutX.setValue(list);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(MF0hzK addMoneyRepository, Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(addMoneyRepository, "addMoneyRepository");
        Intrinsics.checkNotNullParameter(application, "application");
        this.njNibPNp = addMoneyRepository;
        this.xINpNt2d = x0.class.getSimpleName();
        this.pz7TsV = true;
        this.i2VlO = new String();
        this.zigsCJW = -1;
        this.ca3iT = new androidx.lifecycle.AfGFIA();
        this.bBHqyf = new androidx.lifecycle.AfGFIA();
        this.xnFvJEz = new androidx.lifecycle.AfGFIA();
        this.cOkM2 = new androidx.lifecycle.AfGFIA();
        this.sRtu3PUY = new androidx.lifecycle.AfGFIA();
        this.ytgMq = new androidx.lifecycle.AfGFIA();
        this.lw3QOa = new androidx.databinding.JQAVH();
        this.qLTwSRg = new androidx.lifecycle.AfGFIA();
        this.kEFka3 = new androidx.lifecycle.AfGFIA();
        this.nhkrxQ = new androidx.lifecycle.AfGFIA();
        this.gzG2nSGx = new androidx.lifecycle.AfGFIA();
        Boolean bool = Boolean.FALSE;
        this.aunfN = new androidx.lifecycle.AfGFIA(bool);
        this.lxTJQA = new androidx.lifecycle.AfGFIA(bool);
        this.c7YX1WU9 = new androidx.lifecycle.AfGFIA(bool);
        this.unpHX = new androidx.databinding.JQAVH(bool);
        this.jac3rpKK = new androidx.databinding.JQAVH(bool);
        this.egwiL = new androidx.databinding.JQAVH();
        this.hPPIn = new androidx.databinding.JQAVH("");
        this.tEbMphw = new androidx.databinding.JQAVH();
        this.vzUOf = new androidx.lifecycle.AfGFIA();
        this.tsE7SX = new androidx.lifecycle.AfGFIA();
        this.rNBr2J6 = new androidx.lifecycle.AfGFIA();
        this.gWHlGdCk = new androidx.lifecycle.AfGFIA();
        this.mmRtg = new androidx.lifecycle.AfGFIA();
        this.iAc5tE = new androidx.lifecycle.AfGFIA();
        this.jjhZYMmG = new androidx.lifecycle.AfGFIA();
        this.xDFeab8G = new androidx.lifecycle.AfGFIA();
        this.kTQyJgB = new androidx.lifecycle.AfGFIA();
        this.qfNLGfG = new androidx.lifecycle.AfGFIA();
        this.iKLSkMU1 = new androidx.lifecycle.AfGFIA();
        this.pl7gz = new androidx.lifecycle.AfGFIA();
        this.dUMDR3 = new androidx.lifecycle.AfGFIA();
        this.utI2b6 = new androidx.lifecycle.AfGFIA();
        this.qIFPdAS = new androidx.lifecycle.AfGFIA();
        this.rIHX3 = new androidx.lifecycle.AfGFIA();
        this.rVVCuD = new androidx.lifecycle.AfGFIA();
        this.jG3Kcwxd = new androidx.lifecycle.AfGFIA();
        this.pLwVUFgf = new androidx.lifecycle.AfGFIA();
        this.x7Pg0Y = new ArrayList();
        this.yTL1Gt = new androidx.databinding.JQAVH((Object) 0);
        this.cYUiV = new androidx.databinding.JQAVH();
        this.v89owQ = new androidx.databinding.JQAVH((Object) 8);
        this.pJRO5 = new androidx.lifecycle.AfGFIA(bool);
        this.t6vEnjR = new androidx.lifecycle.AfGFIA(bool);
        this.gCEutX = new androidx.lifecycle.AfGFIA();
        this.fuOP47Cb = new androidx.lifecycle.AfGFIA(new Pair(bool, null));
        this.rpQQ1bZ = new androidx.lifecycle.AfGFIA(bool);
        this.j22Ow9vN = new androidx.lifecycle.AfGFIA(0);
        this.e6J7pX = new androidx.lifecycle.AfGFIA(bool);
        this.n9X1Hwmn = new androidx.lifecycle.AfGFIA(null);
        this.fUgw8K = new androidx.lifecycle.AfGFIA(bool);
        this.vuQglJb = new androidx.lifecycle.AfGFIA();
        this.iSYsk6K = "";
        this.p6iT88D = new androidx.lifecycle.AfGFIA(bool);
        this.wF4dOnYr = new androidx.lifecycle.AfGFIA();
        this.mMP995 = new androidx.lifecycle.AfGFIA();
        this.v5dmPkk = new androidx.lifecycle.AfGFIA();
        this.b1ifR025 = new androidx.lifecycle.AfGFIA();
    }

    public static final void hob1ko(x0 x0Var) {
        x0Var.fuOP47Cb.postValue(new Pair(Boolean.FALSE, null));
    }

    @Override // com.paytmbank.walletnew.XHtY1tQ
    public void a() {
        this.rIHX3.setValue(Boolean.TRUE);
    }

    public final void aJzbOa5L(String minAmount, String topupAmount) {
        Intrinsics.checkNotNullParameter(minAmount, "minAmount");
        Intrinsics.checkNotNullParameter(topupAmount, "topupAmount");
        this.pl7gz.setValue(Boolean.TRUE);
        this.njNibPNp.mTWLV(minAmount, topupAmount, topupAmount, new LNd998w());
    }

    public final List aVvcBYIN() {
        try {
            return (List) new Gson().fromJson(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("amWalletCardImageUrlV2", ""), new i().getType());
        } catch (IllegalStateException e10) {
            e10.getMessage();
            return null;
        } catch (Exception e11) {
            e11.getMessage();
            return null;
        }
    }

    public final androidx.lifecycle.ZKBAd aaT6EaG() {
        return this.rpQQ1bZ;
    }

    public final androidx.databinding.JQAVH adXMZ() {
        return this.tEbMphw;
    }

    public final androidx.databinding.JQAVH ahGz5t() {
        return this.lw3QOa;
    }

    public final int b1ka9() {
        return AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.KEY_GV_MAX_VALUE);
    }

    public final void bJqVw() {
        this.njNibPNp.uYRSwDm(Boolean.TRUE, new j());
    }

    public final androidx.lifecycle.ZKBAd bbHLTg0() {
        return this.rIHX3;
    }

    public final void bx8pGa(String str) {
        MF0hzK mF0hzK = this.njNibPNp;
        if (str == null) {
            str = "";
        }
        mF0hzK.c1pvtY(str, new JQAVH());
    }

    public final String c7h0nDNJ() {
        return this.i2VlO;
    }

    public final void c8t6q(String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.gWHlGdCk.setValue(str);
    }

    public final void cC1u7(boolean z10) {
        this.qOG2riO = z10;
    }

    public final void cD2sVQK() {
        this.xDFeab8G.setValue(Boolean.TRUE);
        this.cYUiV.set(null);
        this.njNibPNp.ivfTYNl(new HicDZW(), "AddMoney");
    }

    public final androidx.lifecycle.ZKBAd cS1hSU() {
        return this.rVVCuD;
    }

    public final void cSLNcU() {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.fdmP9GD;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.onDetachFromFragment();
        }
        Ra.AAnYcst aAnYcst = this.lMYBjm1Z;
        if (aAnYcst != null) {
            aAnYcst.dispose();
        }
        this.fdmP9GD = null;
    }

    public final androidx.lifecycle.AfGFIA csdTuPIG() {
        return this.kEFka3;
    }

    public final androidx.lifecycle.AfGFIA d1Kf5() {
        return this.qLTwSRg;
    }

    public final androidx.lifecycle.ZKBAd dPwO8aR() {
        return this.v5dmPkk;
    }

    public final String dQccS3() {
        return this.iSYsk6K;
    }

    public final void dalcauvV(String str) {
        this.fuOP47Cb.setValue(new Pair(Boolean.TRUE, str));
        new Handler().postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.Mj0Wh
            @Override // java.lang.Runnable
            public final void run() {
                x0.hob1ko(this.njNibPNp);
            }
        }, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
    }

    public final androidx.databinding.JQAVH dqdxF() {
        return this.unpHX;
    }

    public final void e6rmnLZn(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.pl7gz.setValue(Boolean.TRUE);
        this.njNibPNp.rjljd6i(amount, new RFQ3AA8(), this.xINpNt2d);
    }

    public final void eeGvX4e(double d10) {
        this.fhDfH = d10;
    }

    public final void eeLOeo0r(String str) {
        this.zYD7SXW6 = str;
    }

    public final androidx.lifecycle.AfGFIA eexffCIX() {
        return this.jjhZYMmG;
    }

    public final void ewis9(boolean z10) {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.fdmP9GD;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.setProceedCallStarted(z10);
        }
    }

    public final double f65E22u() {
        return this.fhDfH;
    }

    public final Boolean fRUMnd() {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.fdmP9GD;
        if (cJRAddMoneyHelper != null) {
            return Boolean.valueOf(cJRAddMoneyHelper.getProceedCallStarted());
        }
        return null;
    }

    public final androidx.lifecycle.ZKBAd fxjjp3L() {
        return this.bBHqyf;
    }

    public final androidx.lifecycle.AfGFIA gQqCm() {
        return this.iAc5tE;
    }

    public final void gSaZIdj(boolean z10) {
        this.pl7gz.setValue(Boolean.TRUE);
    }

    public final List gUh8W(List list) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null && list.size() > 0) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((AMSubWallet) list.get(i10)).getSubWalletType() != PassbookType.LOYALTY_WALLET.getValue() && ((AMSubWallet) list.get(i10)).getSubWalletType() != PassbookType.LOYALTY_WALLET_TYPE_7.getValue()) {
                    if (linkedHashMap.containsKey(Integer.valueOf(((AMSubWallet) list.get(i10)).getSubWalletType()))) {
                        Integer num = (Integer) linkedHashMap.get(Integer.valueOf(((AMSubWallet) list.get(i10)).getSubWalletType()));
                        if (num != null) {
                            int iIntValue = num.intValue();
                            ((AMSubWallet) arrayList.get(iIntValue)).setBalance(((AMSubWallet) arrayList.get(iIntValue)).getBalance() + ((AMSubWallet) list.get(i10)).getBalance());
                        }
                    } else {
                        linkedHashMap.put(Integer.valueOf(((AMSubWallet) list.get(i10)).getSubWalletType()), Integer.valueOf(arrayList.size()));
                        arrayList.add(list.get(i10));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean gW1Jxr() {
        return this.jLPNJQ;
    }

    public final androidx.databinding.JQAVH hE6Cgm() {
        return this.hPPIn;
    }

    public final void hLnhOuCL(boolean z10) {
        this.vskcqLTQ = z10;
    }

    public final androidx.lifecycle.ZKBAd hOufK() {
        return this.n9X1Hwmn;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void handlePromoClick(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.cOkM2.setValue(str);
    }

    public final androidx.databinding.JQAVH hdY4U1I() {
        return this.egwiL;
    }

    public final androidx.lifecycle.ZKBAd hk3cm() {
        return this.mmRtg;
    }

    public final androidx.lifecycle.ZKBAd hvhb3() {
        return this.pl7gz;
    }

    public final androidx.lifecycle.ZKBAd i79wcYC() {
        return this.gCEutX;
    }

    public final androidx.lifecycle.AfGFIA i8UtiT() {
        return this.b1ifR025;
    }

    public final void iAHTCl() {
        List listSplit$default;
        List listSplit$default2;
        Object value = rOicYIrx().getValue();
        Intrinsics.checkNotNull(value);
        if (((Boolean) value).booleanValue()) {
            this.yTL1Gt.set(0);
            androidx.databinding.JQAVH jqavh = this.cYUiV;
            String str = (String) this.qLTwSRg.getValue();
            String str2 = null;
            String str3 = (str == null || (listSplit$default2 = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(listSplit$default2);
            String str4 = (String) this.qLTwSRg.getValue();
            if (str4 != null && (listSplit$default = StringsKt.split$default((CharSequence) str4, new String[]{"."}, false, 0, 6, (Object) null)) != null) {
                str2 = (String) CollectionsKt.lastOrNull(listSplit$default);
            }
            jqavh.set(j7Fl83(str3, str2));
            this.v89owQ.set(8);
            androidx.lifecycle.AfGFIA afGFIA = this.pJRO5;
            Boolean bool = Boolean.FALSE;
            afGFIA.postValue(bool);
            this.t6vEnjR.setValue(bool);
        }
    }

    public final androidx.lifecycle.AfGFIA ioVdxLDA() {
        return this.rNBr2J6;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void isExtraVerifyCall(boolean z10) {
        this.jMJwZ = z10;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public boolean isFromThirdPartyApp() {
        try {
            androidx.databinding.JQAVH jqavh = this.unpHX;
            Boolean bool = jqavh != null ? (Boolean) jqavh.get() : null;
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public boolean isManualPromoAppmanagerEnabled() {
        return this.pz7TsV;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public boolean isOROffersFlowEnabled() {
        return this.vskcqLTQ;
    }

    public final void iu8f9oI(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.iSYsk6K = value;
    }

    public final SpannableStringBuilder j7Fl83(String str, String str2) {
        Double doubleOrNull;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(0.8f);
        int length2 = spannableStringBuilder.length();
        if (((str2 == null || (doubleOrNull = StringsKt.toDoubleOrNull(str2)) == null) ? 0.0d : doubleOrNull.doubleValue()) > 0.0d) {
            spannableStringBuilder.append((CharSequence) ("." + str2));
        }
        spannableStringBuilder.setSpan(relativeSizeSpan, length2, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public final List jG8vLKI() {
        return this.x7Pg0Y;
    }

    public final void jHZuq(boolean z10) {
        this.jLPNJQ = z10;
    }

    public final androidx.lifecycle.ZKBAd jU0WYe() {
        return this.wF4dOnYr;
    }

    public final androidx.lifecycle.AfGFIA jZtQfzH() {
        return this.c7YX1WU9;
    }

    public final androidx.lifecycle.ZKBAd kD6QDVn() {
        return this.xnFvJEz;
    }

    public final int kHUok5hr() {
        return this.zigsCJW;
    }

    public final Pair kYt7w(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        int iB1ka9 = b1ka9();
        if (TextUtils.isEmpty(amount)) {
            this.iAc5tE.setValue(Unit.INSTANCE);
            return new Pair(Boolean.FALSE, GAConstants.NO_AMOUNT_ENTERED);
        }
        try {
            if (!xh7Miikf(amount)) {
                return new Pair(Boolean.TRUE, null);
            }
            c8t6q(String.valueOf(iB1ka9));
            return new Pair(Boolean.FALSE, GAConstants.EXCEEDED_MAX_LIMIT);
        } catch (Exception unused) {
            this.iAc5tE.setValue(Unit.INSTANCE);
            return new Pair(Boolean.FALSE, GAConstants.NO_AMOUNT_ENTERED);
        }
    }

    public final androidx.lifecycle.ZKBAd kbvYIwF() {
        return this.gWHlGdCk;
    }

    public final JSONObject kwniG(JSONObject jSONObject, String str, Context context, boolean z10, String str2) throws JSONException {
        if (jSONObject != null && jSONObject.has(SFAsyncDataSourceManager.DESTINATION_VIEWS)) {
            JSONArray jSONArray = jSONObject.getJSONArray(SFAsyncDataSourceManager.DESTINATION_VIEWS);
            JSONArray jSONArray2 = new JSONArray();
            if (jSONArray != null) {
                JSONArray jSONArray3 = new JSONArray();
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject2 = new JSONObject(jSONArray.get(i10).toString());
                    if (jSONObject2.has("items")) {
                        JSONArray jSONArray4 = jSONObject2.getJSONArray("items");
                        if (jSONArray4 != null) {
                            int length2 = jSONArray4.length();
                            for (int i11 = 0; i11 < length2; i11++) {
                                JSONObject jSONObject3 = new JSONObject(jSONArray4.get(i11).toString());
                                if (jSONObject3.has("visibility_metadata")) {
                                    if (com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.aXYSYCVY((VisibilityMetadata) new Gson().fromJson(jSONObject3.getString("visibility_metadata"), VisibilityMetadata.class), str, p497q7.Lx1jI.mdZSo(context), z10, str2)) {
                                        jSONArray3.put(jSONArray4.get(i11));
                                    }
                                } else {
                                    jSONArray3.put(jSONArray4.get(i11));
                                }
                            }
                        }
                        jSONObject2.remove("items");
                        jSONObject2.put("items", jSONArray3);
                    }
                    jSONArray2.put(jSONObject2);
                }
            }
            jSONObject.remove(SFAsyncDataSourceManager.DESTINATION_VIEWS);
            jSONObject.put(SFAsyncDataSourceManager.DESTINATION_VIEWS, jSONArray2);
        }
        return jSONObject;
    }

    public final androidx.lifecycle.AfGFIA lAA5v0F() {
        return this.dUMDR3;
    }

    public final androidx.lifecycle.ZKBAd lLajV96G() {
        return this.jG3Kcwxd;
    }

    public final androidx.lifecycle.ZKBAd lOS5q() {
        return this.mMP995;
    }

    public final androidx.databinding.JQAVH lRish() {
        return this.v89owQ;
    }

    public final void lfkSI(List subWalletList) {
        Intrinsics.checkNotNullParameter(subWalletList, "subWalletList");
        this.x7Pg0Y = subWalletList;
    }

    public final R19Com m8rcW6(AMCashWalletResponse aMCashWalletResponse) {
        R19Com r19Com = new R19Com();
        r19Com.b(aMCashWalletResponse.getMAmount());
        Wgo6ZTRg.eszJ2B0a.zDWsfFRp(aMCashWalletResponse.getMPaytmBankWalletBalance(), r19Com);
        r19Com.setNetworkResponse(aMCashWalletResponse.getNetworkResponse());
        r19Com.a(aMCashWalletResponse.getMWalletGrade());
        r19Com.a(aMCashWalletResponse.getMAddableAmount());
        r19Com.c(aMCashWalletResponse.getMOtherSubWalletBalance());
        r19Com.e(aMCashWalletResponse.getMTotalBalance());
        List<AMSubWallet> subWalletDetailList = aMCashWalletResponse.getSubWalletDetailList();
        Intrinsics.checkNotNull(subWalletDetailList, "null cannot be cast to non-null type kotlin.collections.List<net.one97.paytm.common.entity.wallet.CJRSubWallet>");
        r19Com.a(subWalletDetailList);
        r19Com.a(aMCashWalletResponse.getUserWalletFreezeDetails());
        r19Com.setUniqueRequestId(aMCashWalletResponse.getUniqueRequestId());
        return r19Com;
    }

    public final androidx.lifecycle.ZKBAd mO2eijT() {
        return this.vuQglJb;
    }

    public final void mVdmkF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i2VlO = str;
    }

    public final void mVyDwN(boolean z10) {
        this.xKNXp = z10;
    }

    public final void mam7B(boolean z10) {
        this.mmRtg.setValue(Boolean.valueOf(z10));
    }

    public final void mbqfW(String amount, IGmZk iGmZk) {
        Double d10;
        Intrinsics.checkNotNullParameter(amount, "amount");
        if (iGmZk == null || !iGmZk.equals(IGmZk.TO_GIFTVOUCHER)) {
            CJRAddMoneyHelper cJRAddMoneyHelper = this.fdmP9GD;
            if (cJRAddMoneyHelper != null) {
                cJRAddMoneyHelper.setIsForGiftVoucher(false);
            }
        } else {
            CJRAddMoneyHelper cJRAddMoneyHelper2 = this.fdmP9GD;
            if (cJRAddMoneyHelper2 != null) {
                cJRAddMoneyHelper2.setIsForGiftVoucher(true);
            }
        }
        if (iGmZk != null && iGmZk.equals(IGmZk.TO_WALLET)) {
            ewis9(true);
        }
        String str = this.zYD7SXW6;
        if (str != null && str.length() != 0 && (d10 = this.vo5p9AUA) != null) {
            double dDoubleValue = d10.doubleValue();
            CJRAddMoneyHelper cJRAddMoneyHelper3 = this.fdmP9GD;
            if (cJRAddMoneyHelper3 != null) {
                cJRAddMoneyHelper3.setWalletConvFee(dDoubleValue);
            }
        }
        CJRAddMoneyHelper cJRAddMoneyHelper4 = this.fdmP9GD;
        if (cJRAddMoneyHelper4 != null) {
            cJRAddMoneyHelper4.addMoney(amount, this.zYD7SXW6, this.uvpAZ);
        }
        this.pl7gz.setValue(Boolean.TRUE);
    }

    public final androidx.lifecycle.AfGFIA mdZSo() {
        return this.lxTJQA;
    }

    public final void mnnFu(Double d10) {
        this.vo5p9AUA = d10;
    }

    public final void mpAwBV(String str, boolean z10, String str2, String str3) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), kotlinx.coroutines.Q5YIo.eszJ2B0a(), null, new Lx1jI(str, z10, str2, str3, null), 2, null);
    }

    public final void mtvoSHYx(boolean z10, String kycState, String str) {
        Intrinsics.checkNotNullParameter(kycState, "kycState");
        MF0hzK mF0hzK = this.njNibPNp;
        N1vNRFSd n1vNRFSd = new N1vNRFSd(z10, kycState, str);
        String TAG = this.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        mF0hzK.osx7Pl0E(z10, n1vNRFSd, TAG);
    }

    public final void n40GqHTQ() {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.fdmP9GD;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.removePromocode();
        }
        this.zYD7SXW6 = null;
        this.jMJwZ = false;
    }

    public final void nMgzJAb(boolean z10) {
        this.pz7TsV = z10;
    }

    public final String nTsRtF9(AQgXmd6m state) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (MY3jR.eszJ2B0a[state.ordinal()]) {
            case 1:
                return "card_failed";
            case 2:
                return "card_api_failed";
            case 3:
                return "no_card_widget";
            case 4:
                return "card_in_progress";
            case 5:
                return "card_deactivated";
            case 6:
                return "card_loaded";
            default:
                return "";
        }
    }

    public final androidx.lifecycle.ZKBAd nimiGA() {
        return this.e6J7pX;
    }

    public final void nuVNgEgU(boolean z10) {
        this.w8CBmK = z10;
    }

    public final void o8XBpFs(Activity activity) {
        this.lMYBjm1Z = new Ra.AAnYcst();
        if (this.fdmP9GD == null) {
            this.fdmP9GD = new CJRAddMoneyHelper(false);
        }
        CJRAddMoneyHelper cJRAddMoneyHelper = this.fdmP9GD;
        if (cJRAddMoneyHelper != null) {
            androidx.databinding.JQAVH jqavh = this.hPPIn;
            cJRAddMoneyHelper.setSource(jqavh != null ? (String) jqavh.get() : null);
        }
        CJRAddMoneyHelper cJRAddMoneyHelper2 = this.fdmP9GD;
        if (cJRAddMoneyHelper2 != null) {
            cJRAddMoneyHelper2.onAttachToFragment(activity, this, SDKConstants.PPBL_FLOW_TYPE_ADD_MONEY);
        }
        CJRAddMoneyHelper cJRAddMoneyHelper3 = this.fdmP9GD;
        if (cJRAddMoneyHelper3 != null) {
            cJRAddMoneyHelper3.setmAddMoneyH5SessionExpiryListener(this);
        }
        vY04b();
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void onAddMoneyInvalidAmountEntered(String str) {
        this.iAc5tE.setValue(Unit.INSTANCE);
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void onAddMoneyRequestComplete() {
        this.uvpAZ = false;
        androidx.lifecycle.AfGFIA afGFIA = this.pl7gz;
        Boolean bool = Boolean.FALSE;
        afGFIA.setValue(bool);
        this.dUMDR3.setValue(bool);
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void onAddMoneyVerifyResponse(String str) {
        this.bBHqyf.setValue(str);
        this.sRtu3PUY.setValue(this.gmzPK);
    }

    public final androidx.lifecycle.ZKBAd p5ixf7A() {
        return this.kTQyJgB;
    }

    public final androidx.lifecycle.ZKBAd p7HVIC() {
        return this.fuOP47Cb;
    }

    public final void p9kPGd(String str) {
        this.gmzPK = str;
    }

    public final Pair pOWyalWZ(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_PAYTM_CASH_MAX_AMOUNT);
        if (TextUtils.isEmpty(amount)) {
            this.iAc5tE.setValue(Unit.INSTANCE);
            return new Pair(Boolean.FALSE, GAConstants.NO_AMOUNT_ENTERED);
        }
        String strGOqrBax = p497q7.Lx1jI.gOqrBax(amount);
        Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCleanString(...)");
        double d10 = Double.parseDouble(strGOqrBax);
        String strGOqrBax2 = p497q7.Lx1jI.gOqrBax(stringfromGTM);
        Intrinsics.checkNotNullExpressionValue(strGOqrBax2, "getCleanString(...)");
        if (d10 <= Double.parseDouble(strGOqrBax2)) {
            return new Pair(Boolean.TRUE, null);
        }
        c8t6q(stringfromGTM);
        return new Pair(Boolean.FALSE, GAConstants.EXCEEDED_MAX_LIMIT);
    }

    public final Boolean pRC4y() {
        return Boolean.valueOf(this.vskcqLTQ);
    }

    public final boolean pVONR3() {
        return this.qOG2riO;
    }

    public final androidx.lifecycle.ZKBAd pYrsb() {
        return this.qfNLGfG;
    }

    public final androidx.lifecycle.AfGFIA q621agW() {
        return this.p6iT88D;
    }

    public final androidx.lifecycle.ZKBAd qIyFhFZs() {
        return this.xDFeab8G;
    }

    public final androidx.lifecycle.ZKBAd quq9gmL() {
        return this.cOkM2;
    }

    public final void rFPiQv6() {
        Object value = rOicYIrx().getValue();
        Intrinsics.checkNotNull(value);
        if (((Boolean) value).booleanValue()) {
            iAHTCl();
        } else {
            vZ7b2();
        }
    }

    public final androidx.lifecycle.ZKBAd rGuJugJ() {
        return this.j22Ow9vN;
    }

    public final androidx.databinding.JQAVH rJf1uA1G() {
        return this.cYUiV;
    }

    public final androidx.lifecycle.ZKBAd rOicYIrx() {
        return this.t6vEnjR;
    }

    public final void roOlr() {
        um2Aw();
    }

    public final androidx.lifecycle.AfGFIA sTQ00MK() {
        return this.tsE7SX;
    }

    public final androidx.databinding.JQAVH sgsBv() {
        return this.yTL1Gt;
    }

    public final void sjlceay() {
        try {
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            boolean booleanfromGTM = companion.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_THRESHOLD_DYNAMIC_ENABLED, false);
            if (booleanfromGTM) {
                this.vdTItb1 = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_THRESHOLD_PERCENTAGE, 100);
            } else {
                this.j22Ow9vN.setValue(Integer.valueOf(companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_THRESHOLD_AMOUNT, 100)));
            }
            this.x1WJE9FH = booleanfromGTM;
            this.cVvgdo = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_MIN_AMOUNT, 100);
            this.d2pAT = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_MAX_AMOUNT, 5000);
            this.cb8NZGY = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_MIN_THRESHOLD_AMOUNT, 100);
            this.kZTVc = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_MAX_THRESHOLD_AMOUNT, ModuleDescriptor.MODULE_VERSION);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.rpQQ1bZ.setValue(Boolean.TRUE);
    }

    public final androidx.lifecycle.ZKBAd t6NhO2() {
        return this.utI2b6;
    }

    public final boolean tsmgBj0M(String addAmount) {
        Intrinsics.checkNotNullParameter(addAmount, "addAmount");
        if (!Intrinsics.areEqual(this.rpQQ1bZ.getValue(), Boolean.TRUE) || addAmount.length() == 0 || this.cVvgdo > Double.parseDouble(addAmount) || this.d2pAT < Double.parseDouble(addAmount)) {
            return false;
        }
        if (!this.x1WJE9FH) {
            return true;
        }
        int i10 = (int) ((Double.parseDouble(addAmount) / 100.0d) * ((double) this.vdTItb1));
        int i11 = this.cVvgdo;
        if (i10 >= i11 && i10 <= (i11 = this.d2pAT)) {
            int i12 = i10 % 100;
            int i13 = i10 - i12;
            i11 = i12 > 50 ? i13 + 100 : i13;
        }
        this.j22Ow9vN.setValue(Integer.valueOf(i11));
        return true;
    }

    public final void uGNMI(int i10) {
        this.zigsCJW = i10;
    }

    public final androidx.lifecycle.AfGFIA uahdTd() {
        return this.vzUOf;
    }

    public final boolean ueK9oLv() {
        return this.v8p4FNN;
    }

    public final void um2Aw() {
        this.e6J7pX.setValue(Boolean.FALSE);
        this.njNibPNp.bsO5Vo(new XbU7b());
    }

    public final void vOPeUOp(String str) {
        this.zYD7SXW6 = str;
        this.jMJwZ = false;
    }

    public final void vY04b() {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.fdmP9GD;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.setIsFromH5(this.xKNXp);
        }
    }

    public final void vZ7b2() {
        List listSplit$default;
        List listSplit$default2;
        Object value = rOicYIrx().getValue();
        Intrinsics.checkNotNull(value);
        if (((Boolean) value).booleanValue()) {
            return;
        }
        this.yTL1Gt.set(180);
        androidx.databinding.JQAVH jqavh = this.cYUiV;
        String str = (String) this.qLTwSRg.getValue();
        String str2 = null;
        String str3 = (str == null || (listSplit$default2 = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(listSplit$default2);
        String str4 = (String) this.qLTwSRg.getValue();
        if (str4 != null && (listSplit$default = StringsKt.split$default((CharSequence) str4, new String[]{"."}, false, 0, 6, (Object) null)) != null) {
            str2 = (String) CollectionsKt.lastOrNull(listSplit$default);
        }
        jqavh.set(j7Fl83(str3, str2));
        this.v89owQ.set(0);
        androidx.lifecycle.AfGFIA afGFIA = this.pJRO5;
        Boolean bool = Boolean.TRUE;
        afGFIA.postValue(bool);
        this.t6vEnjR.setValue(bool);
    }

    public final CJRAddMoneyHelper vZVj6pRS() {
        return this.fdmP9GD;
    }

    public final androidx.lifecycle.AfGFIA vtWRdB6() {
        return this.pJRO5;
    }

    public final void vvJ24K() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new W7Cnq5(null), 2, null);
    }

    public final boolean w3z30k() {
        return this.xKNXp;
    }

    public final androidx.databinding.JQAVH wAaBOFLE() {
        return this.jac3rpKK;
    }

    public final String wbdsoq() {
        return this.dNE3s;
    }

    public final boolean wsnPLH() {
        return this.w8CBmK;
    }

    public final androidx.lifecycle.AfGFIA x2wCHV() {
        return this.nhkrxQ;
    }

    public final boolean xAtQNfA() {
        return this.njNibPNp.a();
    }

    public final androidx.lifecycle.ZKBAd xaBTL6e() {
        return this.qIFPdAS;
    }

    public final boolean xh7Miikf(String amount) {
        String name;
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            String strGOqrBax = p497q7.Lx1jI.gOqrBax(amount);
            Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCleanString(...)");
            double d10 = Double.parseDouble(strGOqrBax);
            String strGOqrBax2 = p497q7.Lx1jI.gOqrBax(String.valueOf(b1ka9()));
            Intrinsics.checkNotNullExpressionValue(strGOqrBax2, "getCleanString(...)");
            return d10 > Double.parseDouble(strGOqrBax2);
        } catch (Exception e10) {
            this.jjhZYMmG.setValue(Unit.INSTANCE);
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.ADD_MONEY_AMOUNT_KEY, "");
            String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_DEFAULT_AMOUNT, "");
            String str = this.xINpNt2d;
            new AAnYcst();
            Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOG_DATA", "WALLET_LANDING", null, 32, null), "checkGvAmountValidity catch block error msg: " + e10.getMessage() + " & addMoneyExperimentAmount: " + stringfromGTM + " & addMoneyDefaultAmount: " + stringfromGTM2, "");
            return false;
        }
    }

    public final androidx.lifecycle.ZKBAd xtQACAHT() {
        return this.pLwVUFgf;
    }

    public final void ygu2r(String subsId, boolean z10) {
        Intrinsics.checkNotNullParameter(subsId, "subsId");
        this.njNibPNp.eImdmIyv(subsId, z10);
    }

    public final void ytuWpJ(boolean z10) {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.fdmP9GD;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.isProceedButtonClicked = z10;
        }
    }

    public final androidx.lifecycle.AfGFIA z4RQA() {
        return this.aunfN;
    }

    public final androidx.lifecycle.AfGFIA zY0gbzI() {
        return this.gzG2nSGx;
    }

    public final void ziEMq() {
        this.njNibPNp.dUI84(new GU39Hcg(), this.xINpNt2d);
    }

    public final androidx.lifecycle.ZKBAd znIff() {
        return this.ca3iT;
    }

    public final void zqwV0(Context context, String str) {
        if (str != null) {
            CJRWalletUtility.INSTANCE.setWalletGrade(context, str);
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void onAddMoneyRequestStart() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements DuP75 {
        public XbU7b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        
            if (kotlin.collections.ArraysKt.contains(r8, r9) == false) goto L17;
         */
        @Override // com.paytmbank.walletnew.DuP75
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onSuccess(com.paytmbank.networkmodule.model.PBNetworkDataModel r11) {
            /*
                r10 = this;
                r0 = 0
                java.lang.String r1 = ""
                java.lang.String r2 = "PAUSED_BY_USER"
                java.lang.String r3 = "PENDING"
                java.lang.String r4 = "ACTIVE"
                java.lang.String r5 = "SUCCESS"
                r6 = 1
                if (r11 == 0) goto L61
                boolean r7 = r11 instanceof com.paytmbank.walletnew.JnjO6rX
                if (r7 == 0) goto L61
                r7 = r11
                com.paytmbank.walletnew.JnjO6rX r7 = (com.paytmbank.walletnew.JnjO6rX) r7
                com.paytmbank.walletnew.JnjO6rX$MY3jR r8 = r7.a()
                if (r8 == 0) goto L3c
                java.lang.String r8 = r7.b()
                boolean r8 = kotlin.text.StringsKt.equals(r5, r8, r6)
                if (r8 == 0) goto L61
                java.lang.String[] r8 = new java.lang.String[]{r4, r3, r2}
                com.paytmbank.walletnew.JnjO6rX$MY3jR r9 = r7.a()
                if (r9 == 0) goto L35
                java.lang.String r9 = r9.a()
                if (r9 != 0) goto L36
            L35:
                r9 = r1
            L36:
                boolean r8 = kotlin.collections.ArraysKt.contains(r8, r9)
                if (r8 != 0) goto L61
            L3c:
                com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider$Companion r11 = com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider.INSTANCE
                com.paytmbank.walletnew.utilitycommon.IAddMoneyListener r11 = r11.getAddMoneyListener()
                java.lang.String r1 = "amSubscriptionEnabledOnLanding"
                boolean r11 = r11.getBooleanfromGTM(r1, r6)
                com.paytmbank.walletnew.x0 r1 = com.paytmbank.walletnew.x0.this
                if (r11 == 0) goto Laf
                androidx.lifecycle.AfGFIA r11 = com.paytmbank.walletnew.x0.ovlLw(r1)
                com.paytmbank.walletnew.JnjO6rX$MY3jR r2 = r7.a()
                if (r2 == 0) goto L5a
                java.lang.String r0 = r2.a()
            L5a:
                r11.setValue(r0)
                com.paytmbank.walletnew.x0.jcL6PiUV(r1)
                return
            L61:
                if (r11 == 0) goto Laf
                boolean r7 = r11 instanceof com.paytmbank.walletnew.JnjO6rX
                if (r7 == 0) goto Laf
                com.paytmbank.walletnew.JnjO6rX r11 = (com.paytmbank.walletnew.JnjO6rX) r11
                com.paytmbank.walletnew.JnjO6rX$MY3jR r7 = r11.a()
                if (r7 == 0) goto Laf
                java.lang.String r7 = r11.b()
                boolean r5 = kotlin.text.StringsKt.equals(r5, r7, r6)
                if (r5 == 0) goto Laf
                java.lang.String[] r2 = new java.lang.String[]{r4, r3, r2}
                com.paytmbank.walletnew.JnjO6rX$MY3jR r3 = r11.a()
                if (r3 == 0) goto L8b
                java.lang.String r3 = r3.a()
                if (r3 != 0) goto L8a
                goto L8b
            L8a:
                r1 = r3
            L8b:
                boolean r1 = kotlin.collections.ArraysKt.contains(r2, r1)
                if (r1 == 0) goto Laf
                com.paytmbank.walletnew.x0 r1 = com.paytmbank.walletnew.x0.this
                androidx.lifecycle.AfGFIA r1 = com.paytmbank.walletnew.x0.ovlLw(r1)
                com.paytmbank.walletnew.JnjO6rX$MY3jR r11 = r11.a()
                if (r11 == 0) goto La1
                java.lang.String r0 = r11.a()
            La1:
                r1.setValue(r0)
                com.paytmbank.walletnew.x0 r11 = com.paytmbank.walletnew.x0.this
                androidx.lifecycle.AfGFIA r11 = com.paytmbank.walletnew.x0.m9CVKvQy(r11)
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                r11.setValue(r0)
            Laf:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.walletnew.x0.XbU7b.onSuccess(com.paytmbank.networkmodule.model.PBNetworkDataModel):void");
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
        }
    }
}
