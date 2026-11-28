package com.paytmbank.walletnew.utilitycommon;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBNetworkVolley;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.BvwwgA;
import com.paytmbank.walletnew.FOuNY;
import com.paytmbank.walletnew.GNtmR;
import com.paytmbank.walletnew.J40qTdSw;
import com.paytmbank.walletnew.Jg4Z0Io9;
import com.paytmbank.walletnew.Ln4GY;
import com.paytmbank.walletnew.LuF0Mbnr;
import com.paytmbank.walletnew.M5kWDf;
import com.paytmbank.walletnew.NTSBUX;
import com.paytmbank.walletnew.PxxW8Q1;
import com.paytmbank.walletnew.SSStvurU;
import com.paytmbank.walletnew.SSyfW;
import com.paytmbank.walletnew.TeLT1;
import com.paytmbank.walletnew.TfJvu4q;
import com.paytmbank.walletnew.VaiTyLF;
import com.paytmbank.walletnew.Y5srJb1;
import com.paytmbank.walletnew.YcfoFJkg;
import com.paytmbank.walletnew.Z0yLVK6G;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.RiskAnalysis.RiskExtendedInfo;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class i {
    public static final i eszJ2B0a = new i();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public MY3jR(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(null);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onSuccess(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00030\u0001¨\u0006\u0004"}, d2 = {"com/paytmbank/walletnew/utilitycommon/i$a", "Lcom/google/gson/reflect/TypeToken;", "Lnet/one97/paytm/common/entity/RiskAnalysis/RiskExtendedInfo;", "Lcom/paytmbank/walletnew/walletlibalias/WalletRiskExtendedInfo;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends TypeToken<RiskExtendedInfo> {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00030\u0001¨\u0006\u0004"}, d2 = {"com/paytmbank/walletnew/utilitycommon/i$c", "Lcom/google/gson/reflect/TypeToken;", "Lnet/one97/paytm/common/entity/RiskAnalysis/RiskExtendedInfo;", "Lcom/paytmbank/walletnew/walletlibalias/WalletRiskExtendedInfo;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends TypeToken<RiskExtendedInfo> {
    }

    public final void aXYSYCVY(Activity activity, SendMoneyToBankDataSource.IJRPaytmBankDataCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strZDWsfFRp = VVpVRy.zDWsfFRp(activity);
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getSSOToken(...)");
        if (TextUtils.isEmpty(strZDWsfFRp)) {
            return;
        }
        P2bListenerProvider.INSTANCE.getP2bInteractionListener().fetchWalletSSOToken(strZDWsfFRp, activity, new MY3jR(callback));
    }

    public final void bsO5Vo(Context mActivity, String str, String str2, String str3, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        String strRjljd6i;
        String str4;
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM("walletResendOtp");
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            Z0yLVK6G.eszJ2B0a(str3, "invalid url");
            return;
        }
        String strAXYSYCVY = Lx1jI.aXYSYCVY(mActivity, stringfromGTM);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("state", str);
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", str2);
            jSONObject.put("channel", "MP-ANDROID");
            try {
                str4 = mActivity.getPackageManager().getPackageInfo(mActivity.getPackageName(), 0).versionName;
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
                str4 = null;
            }
            if (str4 != null) {
                jSONObject.put("version", str4);
            }
        } catch (JSONException e11) {
            if (Lx1jI.jAM6dcNA) {
                e11.printStackTrace();
            }
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(mActivity).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new Y5srJb1()).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str3);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void c1pvtY(Context context, String str, String str2, String str3, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        String strRjljd6i;
        if (context == null) {
            return;
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String validateBeneficiaryUrl = companion.getP2bInteractionListener().getValidateBeneficiaryUrl();
        if (URLUtil.isValidUrl(validateBeneficiaryUrl)) {
            String str4 = Lx1jI.aXYSYCVY(context, validateBeneficiaryUrl) + SSyfW.eszJ2B0a.eLbhX59K();
            HashMap map = new HashMap();
            String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
            if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
                return;
            }
            map.put("session_token", strRjljd6i);
            map.put("Content-Type", "application/json");
            map.put("reference_number", str2);
            map.put("otp", str);
            PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody("").setRequestHeaders(map).setUrl(str4).setModel(new J40qTdSw()).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str3);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public final void eImdmIyv(Context mActivity, String str, String str2, String str3, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        String strRjljd6i;
        String str4;
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM("validate_otp_trans_Limit", "");
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            Z0yLVK6G.eszJ2B0a(str3, "invalid url");
            return;
        }
        String strAXYSYCVY = Lx1jI.aXYSYCVY(mActivity, stringfromGTM);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("state", str);
            jSONObject2.put("otp", str2);
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("channel", "MP-ANDROID");
            try {
                str4 = mActivity.getPackageManager().getPackageInfo(mActivity.getPackageName(), 0).versionName;
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
                str4 = null;
            }
            if (str4 != null) {
                jSONObject.put("version", str4);
            }
        } catch (JSONException e11) {
            if (Lx1jI.jAM6dcNA) {
                e11.printStackTrace();
            }
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(mActivity).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new M5kWDf()).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str3);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void eLbhX59K(Context context, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str) {
        StringBuilder sb2;
        String strRjljd6i;
        if (context == null) {
            return;
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String beneficiaryURL = companion.getP2bInteractionListener().getBeneficiaryURL();
        if (URLUtil.isValidUrl(beneficiaryURL)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(context, beneficiaryURL);
            Intrinsics.checkNotNull(strAXYSYCVY);
            if (StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "?", false, 2, (Object) null)) {
                sb2 = new StringBuilder();
                sb2.append(strAXYSYCVY);
                sb2.append("&");
            } else {
                sb2 = new StringBuilder();
                sb2.append(strAXYSYCVY);
                sb2.append("?");
            }
            String string = sb2.toString();
            String str2 = string + "source_name=wallet&type=otherBank" + SSyfW.eszJ2B0a.eLbhX59K();
            HashMap map = new HashMap();
            String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
            if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
                return;
            }
            map.put("session_token", strRjljd6i);
            PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.GET).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestHeaders(map).setUrl(str2).setModel(new Jg4Z0Io9()).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public final String eszJ2B0a() {
        return StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true) ? P2bListenerProvider.INSTANCE.getP2bInteractionListener().getBeneficiaryListStagingURL() : P2bListenerProvider.INSTANCE.getP2bInteractionListener().getBeneficiaryListProdURL();
    }

    public final void ivfTYNl(Context mContext, String str, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM("update_transactions_Limit", "");
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            Z0yLVK6G.eszJ2B0a(str, "invalid url");
            return;
        }
        companion.getP2bInteractionListener().getSSOToken(mContext.getApplicationContext());
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Accept-Encoding", "gzip");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject5.put("monthPeriodLimit", new JSONObject());
            jSONObject5.put("dayPeriodLimit", new JSONObject());
            jSONObject4.put("periodLimits", jSONObject5);
            jSONObject4.put("status", 1);
            jSONObject3.put("WALLET_TO_BANK_TRANSFER_LIMIT", jSONObject4);
            jSONObject2.put(Constants.EASY_PAY_CONFIG_BANK_LIST_KEY, jSONObject3);
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", AddMoneyConstants.OPERATION_TYPE);
            jSONObject.put("channel", "MP-ANDROID");
        } catch (JSONException unused) {
        }
        new HashMap().put("screen_name", mContext.getClass().getSimpleName());
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(mContext).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(stringfromGTM).setModel(new YcfoFJkg()).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void mTWLV(Context context, BeneficiaryEntity beneficiaryEntity, boolean z10, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str) {
        String strRjljd6i;
        BeneficiaryEntity.InstrumentPreferences instrumentPreferences;
        BeneficiaryEntity.OtherBank otherBank;
        ArrayList<BeneficiaryEntity.OtherBankAccount> arrayList;
        BeneficiaryEntity.OtherBankAccount otherBankAccount;
        BeneficiaryEntity.OtherBankAccountDetail otherBankAccountDetail;
        BeneficiaryEntity.InstrumentPreferences instrumentPreferences2;
        BeneficiaryEntity.OtherBank otherBank2;
        ArrayList<BeneficiaryEntity.OtherBankAccount> arrayList2;
        BeneficiaryEntity.OtherBankAccount otherBankAccount2;
        if (context == null) {
            return;
        }
        if (z10) {
            if (beneficiaryEntity != null && (instrumentPreferences2 = beneficiaryEntity.instrumentPreferences) != null && (otherBank2 = instrumentPreferences2.otherBank) != null && (arrayList2 = otherBank2.accounts) != null && (otherBankAccount2 = arrayList2.get(0)) != null) {
                otherBankAccount2.self = z10;
            }
            if (!TextUtils.isEmpty(Lx1jI.jQ1un5PA(context)) && beneficiaryEntity != null && (instrumentPreferences = beneficiaryEntity.instrumentPreferences) != null && (otherBank = instrumentPreferences.otherBank) != null && (arrayList = otherBank.accounts) != null && (otherBankAccount = arrayList.get(0)) != null && (otherBankAccountDetail = otherBankAccount.accountDetail) != null) {
                otherBankAccountDetail.beneficiaryPhone = "91" + Lx1jI.jQ1un5PA(context);
            }
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String editBeneficiaryUrl = companion.getP2bInteractionListener().getEditBeneficiaryUrl();
        if (URLUtil.isValidUrl(editBeneficiaryUrl)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(context, editBeneficiaryUrl);
            HashMap map = new HashMap();
            String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
            if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
                return;
            }
            map.put("session_token", strRjljd6i);
            map.put("Content-Type", "application/json");
            JSONArray jSONArray = new JSONArray();
            String json = new Gson().toJson(beneficiaryEntity);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            try {
                jSONArray.put(new JSONObject(json));
            } catch (JSONException unused) {
            }
            PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONArray.toString()).setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new J40qTdSw()).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public final void n84TFkA9(Context context, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str) {
        String stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM("getBeneficiaryListV2", eszJ2B0a());
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            Z0yLVK6G.eszJ2B0a(str, "invalid url");
            return;
        }
        String strAXYSYCVY = Lx1jI.aXYSYCVY(context, stringfromGTM);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("ssotoken", VVpVRy.zDWsfFRp(context));
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put("KYC_BENEFICIARY");
            jSONArray.put("RECENT_PAYMENT");
            jSONArray.put("SELF_ACCOUNT");
            jSONObject2.put("type", "P2B");
            jSONObject2.put("beneficiaryType", jSONArray);
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
        } catch (JSONException e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new BvwwgA()).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void oZ7qYn(Context context, String str, String str2, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        String stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM("notify_bank_status", "");
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            Z0yLVK6G.eszJ2B0a(str2, "invalid url");
            return;
        }
        String strAXYSYCVY = Lx1jI.aXYSYCVY(context, stringfromGTM);
        HashMap map = new HashMap();
        map.put("channel-token", VVpVRy.zDWsfFRp(context));
        map.put("seq-no", str);
        map.put("channel", "channel");
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.GET).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody("").setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new FOuNY()).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str2);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void osx7Pl0E(Context context, String str, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str2) {
        String searchUserTransactionHistoryUrl;
        String strRjljd6i;
        if (context == null) {
            return;
        }
        String string = "";
        if (AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().isStaging()) {
            searchUserTransactionHistoryUrl = "https://wallet-staging.paytmbank.com/service/wrapper/searchUserTransactionHistory";
        } else {
            searchUserTransactionHistoryUrl = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getSearchUserTransactionHistoryUrl();
            if (searchUserTransactionHistoryUrl == null) {
                searchUserTransactionHistoryUrl = "";
            }
        }
        if (URLUtil.isValidUrl(searchUserTransactionHistoryUrl)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(context, searchUserTransactionHistoryUrl);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            String bankSSOToken = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getBankSSOToken();
            if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
                return;
            }
            map.put("ssotoken", strRjljd6i);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("startLimit", 0);
                jSONObject.put("lastLimit", 1);
                jSONObject.put("id", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("alipay", false);
                jSONObject2.put("request", jSONObject);
                string = jSONObject2.toString();
            } catch (JSONException unused) {
            }
            PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(string).setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new VaiTyLF()).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str2);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public final void oyaOvpOs(Context mActivity, String str, String str2, String str3, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        String strRjljd6i;
        String str4;
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM("walletResendOtp", AddMoneyGTMConstants.P2B_RESEND_OTP);
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            Z0yLVK6G.eszJ2B0a(str3, "invalid url");
            return;
        }
        String str5 = Lx1jI.aXYSYCVY(mActivity, stringfromGTM) + SSyfW.eszJ2B0a.eLbhX59K();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("state", str);
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", str2);
            jSONObject.put("channel", "MP-ANDROID");
            try {
                str4 = mActivity.getPackageManager().getPackageInfo(mActivity.getPackageName(), 0).versionName;
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
                str4 = null;
            }
            if (str4 != null) {
                jSONObject.put("version", str4);
            }
        } catch (JSONException e11) {
            if (Lx1jI.jAM6dcNA) {
                e11.printStackTrace();
            }
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(mActivity).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-P2BHelperBase").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(str5).setModel(new Y5srJb1()).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str3);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void q1ORKN(Context mActivity, String str, String str2, String str3, String str4, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        String strRjljd6i;
        String str5;
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        String stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM("walletValidateTransaction", AddMoneyGTMConstants.P2B_VALIDATE_TRANSACTION_URL);
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            Z0yLVK6G.eszJ2B0a(str4, "invalid url");
            return;
        }
        String str6 = Lx1jI.aXYSYCVY(mActivity, stringfromGTM) + SSyfW.eszJ2B0a.eLbhX59K();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        if (RiskInformationController.aXYSYCVY().ivfTYNl() != null && RiskInformationController.aXYSYCVY().dUI84()) {
            RiskInformationController.aXYSYCVY().ivfTYNl().setOtpReadFlag(true);
            map.put("risk_extended_info", new Gson().toJson(RiskInformationController.aXYSYCVY().ivfTYNl(), new c().getType()));
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("state", str);
            jSONObject2.put("otp", str2);
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", str3);
            jSONObject.put("channel", "MP-ANDROID");
            try {
                str5 = mActivity.getPackageManager().getPackageInfo(mActivity.getPackageName(), 0).versionName;
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
                str5 = null;
            }
            if (str5 != null) {
                jSONObject.put("version", str5);
            }
        } catch (JSONException e11) {
            if (Lx1jI.jAM6dcNA) {
                e11.printStackTrace();
            }
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(mActivity).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-P2BHelperBase").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(str6).setModel(new M5kWDf()).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str4);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void qLLw0g(Context context, String str, String str2, String str3, String str4) {
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        companion.getP2bInteractionListener().sendGTMEvents(context, str2, str3, str4, SendMoneyToBankActivity.INSTANCE.getSource(), null, str, companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
    }

    public final void rJCQt16(Context context, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str) {
        String strRjljd6i;
        try {
            P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
            String checkUserBalanceServiceUrl = companion.getP2bInteractionListener().getCheckUserBalanceServiceUrl();
            if (checkUserBalanceServiceUrl != null && URLUtil.isValidUrl(checkUserBalanceServiceUrl)) {
                String str2 = Lx1jI.aXYSYCVY(context, checkUserBalanceServiceUrl) + SSyfW.eszJ2B0a.eLbhX59K();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("request", new JSONObject().put("isDetailInfo", "YES").put("is2faDetailsRequired", companion.getP2bInteractionListener().getStringfromGTM("p2b_is2faDetailsRequired", "YES")).put("txnType", "P2B"));
                HashMap map = new HashMap();
                String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
                if (bankSSOToken != null && (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                    map.put("ssotoken", strRjljd6i);
                    map.put("Accept-Encoding", "gzip");
                    map.put("Content-Type", "application/json");
                    PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setVolleyCacheKey(AddMoneyConstants.CJRCASHWALLET_KEY).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(str2).setModel(new NTSBUX()).setRetryCount(0).build();
                    Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                    pBCommonNetworkCallBuild.setTag(str);
                    pBCommonNetworkCallBuild.performNetworkRequest();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void rjljd6i(Context mActivity, String str, String str2, String str3, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        String strRjljd6i;
        String str4;
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM("check_p2b_transaction_status", AddMoneyGTMConstants.P2B_CHECK_TRANSACTION_STATUS);
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            Z0yLVK6G.eszJ2B0a(str3, "invalid url");
            return;
        }
        String str5 = Lx1jI.aXYSYCVY(mActivity, stringfromGTM) + SSyfW.eszJ2B0a.eLbhX59K();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("requestType", SFMiYa.INTENT_EXTRA_WALLET_TXN_ID);
            jSONObject2.put("txnType", "p2b");
            jSONObject2.put("txnId", str);
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("channel", "MP-ANDROID");
            jSONObject.put("operationType", "CHECK_TXN_STATUS");
            try {
                str4 = mActivity.getPackageManager().getPackageInfo(mActivity.getPackageName(), 0).versionName;
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
                str4 = null;
            }
            if (str4 != null) {
                jSONObject.put("version", str4);
            }
        } catch (JSONException e11) {
            if (Lx1jI.jAM6dcNA) {
                e11.printStackTrace();
            }
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(mActivity).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(str5).setModel(new LuF0Mbnr()).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str3);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void rtsRj(Context context, String mOrderID, String str, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        Intrinsics.checkNotNullParameter(mOrderID, "mOrderID");
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.GET).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-P2BHelperBase").setUrl(Lx1jI.ivfTYNl(context, P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM("orderdetail") + mOrderID) + SFMiYa.ORDER_HISTORY_URL).setModel(new PBOrderSummary()).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void sMxPLer(Context context, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str) {
        if (context == null) {
            return;
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String beneficiaryListUrl = companion.getP2bInteractionListener().getBeneficiaryListUrl();
        if (URLUtil.isValidUrl(beneficiaryListUrl)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(context, beneficiaryListUrl);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("ssotoken", companion.getP2bInteractionListener().getSSOToken(context));
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("type", "PAYER_TO_BANK_TRANSFER");
                jSONObject.put("request", jSONObject2);
                jSONObject.put("operationType", "BENEFICIARY_LIST");
                jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
                jSONObject.put("platformName", "PayTM");
                jSONObject.put("channel", "MP-ANDROID");
                String strANB31q = Lx1jI.aNB31q(context);
                Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
                jSONObject.put("version", strANB31q);
            } catch (JSONException unused) {
            }
            PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new TfJvu4q()).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public final void uTIfLNK0(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, TeLT1 teLT1, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        String transferToBankUrl = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getTransferToBankUrl();
        if (URLUtil.isValidUrl(transferToBankUrl)) {
            String str12 = Lx1jI.aXYSYCVY(context, transferToBankUrl) + SSyfW.eszJ2B0a.eLbhX59K();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String strANB31q = Lx1jI.aNB31q(context);
            Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
            try {
                jSONObject2.put("nickName", str);
                jSONObject2.put("senderName", str2);
                jSONObject2.put(Constants.EVENTS_BANK_NAME, str3);
                jSONObject2.put("ifscCode", str4);
                jSONObject2.put("bankAccountNo", str5);
                jSONObject2.put("contactNo", str6);
                jSONObject2.put("amount", str7);
                jSONObject2.put("currencyCode", "INR");
                jSONObject2.put("comment", str8);
                if (!TextUtils.isEmpty(str10)) {
                    jSONObject2.put("netCommission", str10);
                }
                if (teLT1 != null) {
                    jSONObject2.put("twoFaRequired", teLT1.oZ7qYn());
                    if (!TextUtils.isEmpty(teLT1.eszJ2B0a())) {
                        jSONObject2.put("addMoneyTxnId", teLT1.eszJ2B0a());
                    }
                }
                jSONObject.put("request", jSONObject2);
                jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
                jSONObject.put("platformName", "PayTM");
                jSONObject.put("operationType", "P2B_TRANSFER");
                jSONObject.put("channel", "MP-ANDROID");
                jSONObject.put("version", strANB31q);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("ssotoken", str9);
            if (RiskInformationController.aXYSYCVY().ivfTYNl() != null) {
                try {
                    String json = new Gson().toJson(RiskInformationController.aXYSYCVY().ivfTYNl(), new a().getType());
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    map.put("risk_extended_info", json);
                } catch (Exception unused) {
                }
            }
            if (teLT1 != null && !TextUtils.isEmpty(teLT1.zDWsfFRp())) {
                map.put(SDKConstants.PASSCODE_TOKEN, teLT1.zDWsfFRp());
            }
            PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName(AddMoneyConstants.BANK_WALLET + context.getClass().getSimpleName()).setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(str12).setModel(new Ln4GY()).setRetryCount(0).appendSimSubscriptionId(true).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str11);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public final void uYRSwDm(Context context, String accountNumber, String ifsc, String accountHolderName, String bankName, boolean z10, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(accountHolderName, "accountHolderName");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        if (context == null) {
            return;
        }
        BeneficiaryEntity beneficiaryEntity = new BeneficiaryEntity();
        BeneficiaryEntity.InstrumentPreferences instrumentPreferences = new BeneficiaryEntity.InstrumentPreferences();
        BeneficiaryEntity.OtherBank otherBank = new BeneficiaryEntity.OtherBank();
        ArrayList<BeneficiaryEntity.OtherBankAccount> arrayList = new ArrayList<>();
        BeneficiaryEntity.OtherBankAccount otherBankAccount = new BeneficiaryEntity.OtherBankAccount();
        BeneficiaryEntity.Source source = new BeneficiaryEntity.Source();
        source.upi = "disabled";
        source.wallet = SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON;
        source.oba = "disabled";
        BeneficiaryEntity.OtherBankAccountDetail otherBankAccountDetail = new BeneficiaryEntity.OtherBankAccountDetail();
        otherBankAccountDetail.accountNumber = accountNumber;
        otherBankAccountDetail.accountHolderName = accountHolderName;
        otherBankAccountDetail.ifscCode = ifsc;
        otherBankAccountDetail.bankName = bankName;
        otherBankAccount.source = source;
        if (z10) {
            otherBankAccount.self = z10;
            if (!TextUtils.isEmpty(Lx1jI.jQ1un5PA(context))) {
                otherBankAccountDetail.beneficiaryPhone = "91" + Lx1jI.jQ1un5PA(context);
            }
        }
        otherBankAccount.accountDetail = otherBankAccountDetail;
        arrayList.add(otherBankAccount);
        instrumentPreferences.otherBank = otherBank;
        otherBank.accounts = arrayList;
        beneficiaryEntity.instrumentPreferences = instrumentPreferences;
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String addBeneficiaryUrl = companion.getP2bInteractionListener().getAddBeneficiaryUrl();
        if (URLUtil.isValidUrl(addBeneficiaryUrl)) {
            String str2 = Lx1jI.aXYSYCVY(context, addBeneficiaryUrl) + SSyfW.eszJ2B0a.eLbhX59K();
            HashMap map = new HashMap();
            String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
            if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
                return;
            }
            map.put("session_token", strRjljd6i);
            map.put("Content-Type", "application/json");
            JSONArray jSONArray = new JSONArray();
            String json = new Gson().toJson(beneficiaryEntity);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            try {
                jSONArray.put(new JSONObject(json));
            } catch (JSONException unused) {
            }
            PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONArray.toString()).setRequestHeaders(map).setUrl(str2).setModel(new J40qTdSw()).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public final void yxejkub(Context context, Map map, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        if (z10) {
            return;
        }
        try {
            P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
            String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet");
            String lowerCase = "VERTICAL_NAME".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Intrinsics.checkNotNull(stringfromGTM, "null cannot be cast to non-null type java.lang.Object");
            map.put(lowerCase, stringfromGTM);
            companion.getP2bInteractionListener().sendCustomEventWithMap(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR, map, context.getApplicationContext());
        } catch (Exception unused) {
        }
    }

    public final void zDWsfFRp(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        PBNetworkVolley.getRequestQueue(context).cancelAll(str);
    }

    public final void zPJpxWz(Context context, String str, String str2, String str3, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str4, boolean z10) {
        String strRjljd6i;
        if (context == null) {
            return;
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.P2b_STATUS_V2, AddMoneyGTMConstants.P2B_COMMISION_API);
        if (URLUtil.isValidUrl(stringfromGTM)) {
            String str5 = Lx1jI.aXYSYCVY(context, stringfromGTM) + SSyfW.eszJ2B0a.eLbhX59K();
            HashMap map = new HashMap();
            String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
            if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
                return;
            }
            map.put("ssotoken", strRjljd6i);
            map.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("txnType", z10 ? "CC_PAYER_TO_BANK_TRANSFER" : "PAYER_TO_BANK_TRANSFER");
                JSONObject jSONObject3 = new JSONObject();
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject3.put("accountNumber", str3);
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject3.put("ifscCode", str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject3.put("txnAmount", str2);
                }
                jSONObject2.put("additionalParams", jSONObject3);
                jSONObject.put("request", jSONObject2);
                jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
                jSONObject.put("platformName", "PayTM");
                jSONObject.put("operationType", "P2B_TRANSFER");
                jSONObject.put("channel", "MP-ANDROID");
                Object objANB31q = Lx1jI.aNB31q(context);
                Intrinsics.checkNotNullExpressionValue(objANB31q, "getAppVersionName(...)");
                jSONObject.put("version", objANB31q);
            } catch (JSONException unused) {
            }
            PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(str5).setModel(new PxxW8Q1()).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str4);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public final void dUI84(Context mContext, String str, String str2, double d10, double d11, String str3, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        String strRjljd6i;
        String str4 = LwAUqfUpxBRxY.ApEexSDueGfI;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String p2PLimitStatusUrl = companion.getP2bInteractionListener().getP2PLimitStatusUrl();
        if (!URLUtil.isValidUrl(p2PLimitStatusUrl)) {
            Z0yLVK6G.eszJ2B0a(str3, "invalid url");
            return;
        }
        String str5 = Lx1jI.aXYSYCVY(mContext, p2PLimitStatusUrl) + SSyfW.eszJ2B0a.eLbhX59K();
        companion.getP2bInteractionListener().getSSOToken(mContext.getApplicationContext());
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(str4);
            jSONArray.put(d11);
            if (d10 > 0.0d) {
                jSONArray2.put("ADD_MONEY_P2B");
                jSONArray.put(d10);
            }
            jSONObject2.put("walletOperationTypeList", jSONArray2);
            jSONObject2.put("walletOperationTypeBasedAmountList", jSONArray);
            jSONObject2.put("walletOperationtype", str4);
            jSONObject2.put("destAccNo", str);
            jSONObject2.put("destIfsc", str2);
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", AddMoneyConstants.OPERATION_TYPE);
            jSONObject.put("channel", "MP-ANDROID");
        } catch (JSONException unused) {
        }
        new HashMap().put("screen_name", mContext.getClass().getSimpleName());
        PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(mContext).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(str5).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setModel(new SSStvurU()).setRetryCount(0).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str3);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void jAM6dcNA(Context context, String str, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str2) {
        String strRjljd6i;
        if (Lx1jI.eGN7m5(context)) {
            P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
            String bankUrl = companion.getP2bInteractionListener().getBankUrl();
            if (URLUtil.isValidUrl(bankUrl)) {
                String str3 = Lx1jI.aXYSYCVY(context, bankUrl) + SSyfW.eszJ2B0a.eLbhX59K();
                HashMap map = new HashMap();
                String bankSSOToken = companion.getP2bInteractionListener().getBankSSOToken();
                if (bankSSOToken != null && (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                    map.put("ssotoken", strRjljd6i);
                    map.put("Content-Type", "application/json");
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ifscCode", str);
                        jSONObject.put(gVZkz.awOwV, jSONObject2);
                        jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
                        jSONObject.put("platformName", "PayTM");
                        jSONObject.put("operationType", "P2B_TRANSFER");
                        jSONObject.put("channel", "MP-ANDROID");
                        String strANB31q = Lx1jI.aNB31q(context);
                        Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
                        jSONObject.put("version", strANB31q);
                    } catch (Exception unused) {
                    }
                    PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestBody(jSONObject.toString()).setRequestHeaders(map).setUrl(str3).setModel(new TfJvu4q()).setRetryCount(0).build();
                    Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                    pBCommonNetworkCallBuild.setTag(str2);
                    pBCommonNetworkCallBuild.performNetworkRequest();
                }
            }
        }
    }
}
