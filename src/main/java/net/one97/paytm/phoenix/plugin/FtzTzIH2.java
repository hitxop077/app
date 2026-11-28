package net.one97.paytm.phoenix.plugin;

import Mj.UpiMultiPspProfileResponse;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.bankCommon.utils.PasscodeEncryption;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Collection;
import java.util.Objects;
import java.util.Observable;
import java.util.Observer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.onboarding.profile.view.UpiStartMpinActivity;
import net.one97.storefront.utils.ViewHolderFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FtzTzIH2 extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Activity eLbhX59K;
        public final /* synthetic */ Fi.RFQ3AA8 zDWsfFRp;

        public AAnYcst(H5Event h5Event, Activity activity, Fi.RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = activity;
            this.zDWsfFRp = rfq3aa8;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) throws JSONException {
            if (FtzTzIH2.this.d3penA(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp)) {
                return;
            }
            PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
            H5Event h5Event = this.aXYSYCVY;
            Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
            String string = this.eLbhX59K.getString(R.string.jr_h5_SomethingWentWrong);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(companion, h5Event, aAnYcst, string, this.zDWsfFRp, null, null, 48, null);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) throws JSONException {
            String alertMessage;
            if (FtzTzIH2.this.d3penA(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp)) {
                return;
            }
            H5Event h5Event = this.aXYSYCVY;
            Activity activity = this.eLbhX59K;
            Fi.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
            PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
            Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
            if (n1vNRFSd == null || (alertMessage = n1vNRFSd.getMessage()) == null) {
                alertMessage = n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null;
                if (alertMessage == null) {
                    alertMessage = activity.getString(R.string.jr_h5_SomethingWentWrong);
                    Intrinsics.checkNotNullExpressionValue(alertMessage, "getString(...)");
                }
            }
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(companion, h5Event, aAnYcst, alertMessage, rfq3aa8, null, null, 48, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $profileData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$profileData = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FtzTzIH2.this.new RFQ3AA8(this.$profileData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FtzTzIH2.this.f4bPf(this.$profileData);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public FtzTzIH2() {
        super("paytmUpiUserCurrentState", "paytmUpiAddBank", "paytmUpiSetMpin", "paytmFetchprofiledata", "paytmUpiOpenMpin", "paytmUpiSmartIntent", "paytmUpdateUPIProfile", "paytmUpiMapperPortDetails", "paytmUpiActivateMapper");
    }

    public static final Unit eTQUrp(final FtzTzIH2 ftzTzIH2, final H5Event h5Event, Activity activity, p023ak.MY3jR it2) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Observable observableOZ7qYn2;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!it2.qLLw0g()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "profileDeactivated: true");
            ftzTzIH2.sendError(h5Event, jSONObject);
        } else if (Zj.LNd998w.dUI84(Zj.LNd998w.eszJ2B0a, CJRCommonNetworkCall.VerticalId.TPAP_UPI, (String) it2.dUI84().get(0), null, null, 12, null)) {
            JSONObject params = h5Event.getParams();
            String str = "";
            String str2 = (params == null || (strOptString4 = params.optString(p524r4.HicDZW.KEY_ACC_REF_ID)) == null) ? "" : strOptString4;
            String str3 = (params == null || (strOptString3 = params.optString("txnId")) == null) ? "" : strOptString3;
            String str4 = (params == null || (strOptString2 = params.optString("screenName")) == null) ? "" : strOptString2;
            if (params != null && (strOptString = params.optString("flowName")) != null) {
                str = strOptString;
            }
            if (str.length() == 0) {
                str = "upi_open_mpin_bridge";
            }
            String str5 = str;
            if (str2.length() <= 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", false);
                jSONObject2.put(AddMoneyConstants.THIRD_PARTY_ERROR, "accRefId is Empty");
                ftzTzIH2.sendError(h5Event, jSONObject2);
                return Unit.INSTANCE;
            }
            ftzTzIH2.ceTXybVl(activity, str2, str3, str4, str5);
            Pi.MY3jR archServiceProviderImpl = ftzTzIH2.getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl.oZ7qYn()) != null && (observableOZ7qYn2 = aAnYcstOZ7qYn2.oZ7qYn()) != null) {
                observableOZ7qYn2.deleteObservers();
            }
            Pi.MY3jR archServiceProviderImpl2 = ftzTzIH2.getArchServiceProviderImpl();
            if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) != null && (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) != null) {
                observableOZ7qYn.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.PI2oT3rO
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) throws JSONException {
                        FtzTzIH2.nyeBEo(this.eszJ2B0a, h5Event, observable, obj);
                    }
                });
            }
        } else {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("success", false);
            jSONObject3.put(AddMoneyConstants.THIRD_PARTY_ERROR, "deviceBinded: false");
            ftzTzIH2.sendError(h5Event, jSONObject3);
        }
        return Unit.INSTANCE;
    }

    public static final Unit egsKh(H5Event h5Event, Activity activity, Fi.RFQ3AA8 rfq3aa8, FtzTzIH2 ftzTzIH2, p023ak.MY3jR it2) throws JSONException {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2.qLLw0g() || it2.rjljd6i()) {
            JSONObject params = h5Event.getParams();
            ftzTzIH2.eImdmIyv(h5Event, activity, rfq3aa8, params != null ? params.optBoolean("refreshRequired") : false);
        } else {
            it2.qLLw0g();
            PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
            Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
            String string = activity.getString(R.string.jr_h5_SomethingWentWrong);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(companion, h5Event, aAnYcst, string, rfq3aa8, null, null, 48, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit fk0tr(final FtzTzIH2 ftzTzIH2, final H5Event h5Event, Activity activity, p023ak.MY3jR it2) throws JSONException {
        String strOptString;
        Context baseContext;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Observable observableOZ7qYn2;
        String strOptString2;
        String strOptString3;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2.qLLw0g()) {
            JSONObject params = h5Event.getParams();
            String str = "";
            if (params == null || (strOptString = params.optString(p524r4.HicDZW.KEY_ACC_REF_ID)) == null) {
                strOptString = "";
            }
            String str2 = (params == null || (strOptString3 = params.optString("screenName")) == null) ? "" : strOptString3;
            if (params != null && (strOptString2 = params.optString("flowName")) != null) {
                str = strOptString2;
            }
            if (str.length() == 0) {
                str = "reset_pin_bridge";
            }
            String str3 = str;
            if (strOptString.length() > 0 && (baseContext = activity.getBaseContext()) != null) {
                net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst(str2, str3, "", "", null, null, 48, null);
                Intent intentELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().eLbhX59K(baseContext);
                if (intentELbhX59K != null) {
                    intentELbhX59K.putExtra("extra_screenName", aAnYcst.zDWsfFRp());
                    intentELbhX59K.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, aAnYcst.eszJ2B0a());
                    intentELbhX59K.putExtra("selected_acc_ref_id", strOptString);
                }
                activity.startActivityForResult(intentELbhX59K, 7703);
                Pi.MY3jR archServiceProviderImpl = ftzTzIH2.getArchServiceProviderImpl();
                if (archServiceProviderImpl != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl.oZ7qYn()) != null && (observableOZ7qYn2 = aAnYcstOZ7qYn2.oZ7qYn()) != null) {
                    observableOZ7qYn2.deleteObservers();
                }
                Pi.MY3jR archServiceProviderImpl2 = ftzTzIH2.getArchServiceProviderImpl();
                if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) != null && (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) != null) {
                    observableOZ7qYn.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.IGmZk
                        @Override // java.util.Observer
                        public final void update(Observable observable, Object obj) throws JSONException {
                            FtzTzIH2.z3luKc(this.eszJ2B0a, h5Event, observable, obj);
                        }
                    });
                }
            }
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mpinChanged", false);
            ftzTzIH2.sendError(h5Event, jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static final void jdF33N(FtzTzIH2 ftzTzIH2, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        if (obj instanceof Boolean) {
            Objects.toString(obj);
            ftzTzIH2.addDataInResult("newBankAccountAdded", obj);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ftzTzIH2, h5Event, null, false, 6, null);
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("newBankAccountAdded", false);
            ftzTzIH2.sendError(h5Event, jSONObject);
        }
    }

    public static final Unit mK94T(FtzTzIH2 ftzTzIH2, H5Event h5Event, net.one97.paytm.pluginupi.common.utils.GMtmhHQ upiPluginEither) throws JSONException {
        Intrinsics.checkNotNullParameter(upiPluginEither, "upiPluginEither");
        if (upiPluginEither.eszJ2B0a()) {
            p023ak.MY3jR mY3jR = (p023ak.MY3jR) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) upiPluginEither).eLbhX59K();
            ftzTzIH2.addDataInResult("isUpiUser", Boolean.valueOf(mY3jR.qLLw0g()));
            ftzTzIH2.addDataInResult(SDKConstants.KEY_BANK_ACCOUNT_ADDED, Boolean.valueOf(mY3jR.eszJ2B0a()));
            ftzTzIH2.addDataInResult("mpinSet", Boolean.valueOf(mY3jR.ivfTYNl()));
            ftzTzIH2.addDataInResult("liteOnboardEligible", Boolean.valueOf(mY3jR.zDWsfFRp()));
            ftzTzIH2.addDataInResult("onboardedPsp", new JSONArray((Collection) mY3jR.osx7Pl0E()));
            ftzTzIH2.addDataInResult("prefferedPspList", new JSONArray((Collection) mY3jR.dUI84()));
            ftzTzIH2.addDataInResult("creditBlocked", Boolean.valueOf(mY3jR.eLbhX59K()));
            ftzTzIH2.addDataInResult("upiProfileStatus", mY3jR.zPJpxWz());
            ftzTzIH2.addDataInResult("upiCircleVpaExists", Boolean.valueOf(mY3jR.rjljd6i()));
            ftzTzIH2.addDataInResult("upiCirclePrefferedPspNameList", new JSONArray((Collection) mY3jR.aXYSYCVY()));
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ftzTzIH2, h5Event, null, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static final void nyeBEo(FtzTzIH2 ftzTzIH2, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        if (!(obj instanceof Intent)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "arg is not intent");
            ftzTzIH2.sendError(h5Event, jSONObject);
            return;
        }
        Intent intent = (Intent) obj;
        String stringExtra = intent.getStringExtra("mpin");
        Object stringExtra2 = intent.getStringExtra("txnId");
        String stringExtra3 = intent.getStringExtra("passcode");
        String stringExtra4 = intent.getStringExtra(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (stringExtra != null && stringExtra.length() != 0) {
            ftzTzIH2.addDataInResult("success", Boolean.TRUE);
            ftzTzIH2.addDataInResult("mpin", stringExtra);
            if (stringExtra2 != null) {
                ftzTzIH2.addDataInResult("txnId", stringExtra2);
            }
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ftzTzIH2, h5Event, null, false, 6, null);
            return;
        }
        if (stringExtra3 != null && stringExtra3.length() != 0) {
            Object encryptedString = PasscodeEncryption.INSTANCE.getEncryptedString(stringExtra3);
            ftzTzIH2.addDataInResult("success", Boolean.TRUE);
            ftzTzIH2.addDataInResult("mpin", encryptedString);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ftzTzIH2, h5Event, null, false, 6, null);
            return;
        }
        if (stringExtra4 == null || stringExtra4.length() == 0) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put(AddMoneyConstants.THIRD_PARTY_ERROR, "setResult has no data");
            ftzTzIH2.sendError(h5Event, jSONObject2);
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("success", false);
        jSONObject3.put(AddMoneyConstants.THIRD_PARTY_ERROR, stringExtra4);
        ftzTzIH2.sendError(h5Event, jSONObject3);
    }

    public static final Unit wtGiK9b(H5Event h5Event, Activity activity, Fi.RFQ3AA8 rfq3aa8, FtzTzIH2 ftzTzIH2, p023ak.MY3jR it2) throws JSONException {
        String strOptString;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2.qLLw0g()) {
            JSONObject params = h5Event.getParams();
            if (params != null) {
                params.optString("flowname");
            }
            if (params == null || (strOptString = params.optString("profileData")) == null) {
                strOptString = "";
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, ftzTzIH2.new RFQ3AA8(strOptString, null), 3, null);
            ftzTzIH2.myMyVU(h5Event, activity, strOptString);
        } else {
            it2.qLLw0g();
            PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
            Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
            String string = activity.getString(R.string.jr_h5_SomethingWentWrong);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(companion, h5Event, aAnYcst, string, rfq3aa8, null, null, 48, null);
        }
        return Unit.INSTANCE;
    }

    public static final void z3luKc(FtzTzIH2 ftzTzIH2, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        if (obj instanceof Boolean) {
            Objects.toString(obj);
            ftzTzIH2.addDataInResult("mpinChanged", obj);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ftzTzIH2, h5Event, null, false, 6, null);
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mpinChanged", false);
            ftzTzIH2.sendError(h5Event, jSONObject);
        }
    }

    public final void ceTXybVl(Activity activity, String str, String str2, String str3, String str4) {
        Intent intent = new Intent(activity, (Class<?>) UpiStartMpinActivity.class);
        intent.putExtra(p524r4.HicDZW.KEY_ACC_REF_ID, str);
        intent.putExtra("txnId", str2);
        intent.putExtra("extra_screenName", str3);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str4);
        activity.startActivityForResult(intent, 7704);
    }

    public final boolean d3penA(H5Event h5Event, Activity activity, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        JSONObject jSONObject = null;
        try {
            Context applicationContext = activity.getApplicationContext();
            C6.AAnYcst aAnYcstAXYSYCVY = applicationContext != null ? net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a.aXYSYCVY(applicationContext) : null;
            if (aAnYcstAXYSYCVY == null) {
                return false;
            }
            String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo("upi_plugin_profile_info_raw", "", true);
            jSONObject = strBsO5Vo != null ? new JSONObject(strBsO5Vo) : null;
            if (jSONObject == null) {
                return false;
            }
            jSONObject.toString();
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(h5Event, jSONObject, rfq3aa8);
            return true;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            if (jSONObject == null) {
                return false;
            }
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(h5Event, jSONObject, rfq3aa8);
            return true;
        }
    }

    public final void eImdmIyv(H5Event h5Event, Activity activity, Fi.RFQ3AA8 rfq3aa8, boolean z10) {
        if (z10) {
            net.one97.paytm.pluginupi.common.utils.ZTkvew3.zlPyDfl(activity);
        }
        net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a.zDWsfFRp(activity, new AAnYcst(h5Event, activity, rfq3aa8));
    }

    public final void f4bPf(String str) {
        try {
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) new Gson().fromJson(str, UpiMultiPspProfileResponse.class);
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            Intrinsics.checkNotNull(upiMultiPspProfileResponse);
            upiUtilsKT.oG3PNj(upiMultiPspProfileResponse);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            Objects.toString(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event event, final Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String bridgeName;
        final FtzTzIH2 ftzTzIH2;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Observable observableOZ7qYn2;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        final Activity activity = event.getActivity();
        if (activity != null && (bridgeName = event.getBridgeName()) != null) {
            switch (bridgeName.hashCode()) {
                case -1652521872:
                    if (bridgeName.equals("paytmUpiUserCurrentState")) {
                        JSONObject params = event.getParams();
                        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.eszJ2B0a(activity, null, params != null ? params.optBoolean("refreshRequired") : false, new Function1() { // from class: net.one97.paytm.phoenix.plugin.HUwff
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FtzTzIH2.mK94T(this.njNibPNp, event, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                            }
                        });
                    }
                    break;
                case -1019483336:
                    ftzTzIH2 = this;
                    if (bridgeName.equals("paytmUpiSmartIntent")) {
                        Vj.MY3jR.rjljd6i(activity, Vj.MY3jR.aXYSYCVY(activity, null)).dUI84();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("success", true);
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ftzTzIH2, event, jSONObject, false, 4, null);
                    }
                    break;
                case -929303270:
                    ftzTzIH2 = this;
                    if (bridgeName.equals("paytmFetchprofiledata")) {
                        if (p497q7.Lx1jI.ywA25jds(activity)) {
                            Wn.VVpVRy.eLbhX59K(Wn.VVpVRy.eszJ2B0a, activity, null, new Function1() { // from class: net.one97.paytm.phoenix.plugin.CpUzy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return FtzTzIH2.egsKh(event, activity, bridgeContext, ftzTzIH2, (p023ak.MY3jR) obj);
                                }
                            }, 2, null);
                        } else {
                            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, event, Fi.AAnYcst.UNKNOWN_ERROR, "User Not LoggedIn", bridgeContext, null, null, 48, null);
                        }
                    }
                    break;
                case -575642913:
                    ftzTzIH2 = this;
                    if (bridgeName.equals("paytmUpiOpenMpin")) {
                        Wn.VVpVRy.eLbhX59K(Wn.VVpVRy.eszJ2B0a, activity, null, new Function1() { // from class: net.one97.paytm.phoenix.plugin.IvVqPzQ
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FtzTzIH2.eTQUrp(this.njNibPNp, event, activity, (p023ak.MY3jR) obj);
                            }
                        }, 2, null);
                    }
                    break;
                case -234255235:
                    ftzTzIH2 = this;
                    if (bridgeName.equals("paytmUpiSetMpin")) {
                        Wn.VVpVRy.eLbhX59K(Wn.VVpVRy.eszJ2B0a, activity, null, new Function1() { // from class: net.one97.paytm.phoenix.plugin.ANa7XE
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FtzTzIH2.fk0tr(this.njNibPNp, event, activity, (p023ak.MY3jR) obj);
                            }
                        }, 2, null);
                    }
                    break;
                case 926800240:
                    if (bridgeName.equals("paytmUpiAddBank")) {
                        JSONObject params2 = event.getParams();
                        String str = "";
                        String str2 = (params2 == null || (strOptString6 = params2.optString("screenName")) == null) ? "" : strOptString6;
                        JSONObject params3 = event.getParams();
                        if (params3 == null || (strOptString = params3.optString("flowName")) == null) {
                            strOptString = "";
                        }
                        if (strOptString.length() == 0) {
                            strOptString = "upi_add_bank_bridge";
                        }
                        String str3 = strOptString;
                        JSONObject params4 = event.getParams();
                        String str4 = (params4 == null || (strOptString5 = params4.optString("source")) == null) ? "" : strOptString5;
                        if (params4 == null || (strOptString2 = params4.optString(ViewHolderFactory.TYPE_TEXT_HEADER)) == null) {
                            strOptString2 = "";
                        }
                        if (strOptString2.length() > 0) {
                            strOptString2 = "net.one97.paytm:string/" + strOptString2;
                        }
                        String str5 = strOptString2;
                        if (params4 == null || (strOptString3 = params4.optString("subHeading")) == null) {
                            strOptString3 = "";
                        }
                        if (strOptString3.length() > 0) {
                            strOptString3 = "net.one97.paytm:string/" + strOptString3;
                        }
                        String str6 = strOptString3;
                        if (params4 != null && (strOptString4 = params4.optString("pspName")) != null) {
                            str = strOptString4;
                        }
                        sgXstV(activity, str, activity, new net.one97.paytm.pluginupi.AAnYcst(str2, str3, "", str4, null, null, 48, null), str5, str6);
                        ftzTzIH2 = this;
                        Pi.MY3jR archServiceProviderImpl = ftzTzIH2.getArchServiceProviderImpl();
                        if (archServiceProviderImpl != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl.oZ7qYn()) != null && (observableOZ7qYn2 = aAnYcstOZ7qYn2.oZ7qYn()) != null) {
                            observableOZ7qYn2.deleteObservers();
                        }
                        Pi.MY3jR archServiceProviderImpl2 = ftzTzIH2.getArchServiceProviderImpl();
                        if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) != null && (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) != null) {
                            observableOZ7qYn.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.LzHtV
                                @Override // java.util.Observer
                                public final void update(Observable observable, Object obj) throws JSONException {
                                    FtzTzIH2.jdF33N(this.eszJ2B0a, event, observable, obj);
                                }
                            });
                        }
                    }
                    break;
                case 1399117189:
                    if (bridgeName.equals("paytmUpdateUPIProfile")) {
                        if (!p497q7.Lx1jI.ywA25jds(activity)) {
                            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, event, Fi.AAnYcst.UNKNOWN_ERROR, "User Not LoggedIn", bridgeContext, null, null, 48, null);
                        } else {
                            Wn.VVpVRy.eLbhX59K(Wn.VVpVRy.eszJ2B0a, activity, null, new Function1() { // from class: net.one97.paytm.phoenix.plugin.IDClkQ0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return FtzTzIH2.wtGiK9b(event, activity, bridgeContext, this, (p023ak.MY3jR) obj);
                                }
                            }, 2, null);
                        }
                    }
                    break;
            }
        }
        return true;
    }

    public final void myMyVU(H5Event h5Event, Activity activity, String str) throws JSONException {
        Exception exc;
        C6.AAnYcst aAnYcstAXYSYCVY;
        try {
            Context applicationContext = activity.getApplicationContext();
            if (applicationContext != null) {
                try {
                    aAnYcstAXYSYCVY = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a.aXYSYCVY(applicationContext);
                } catch (Exception e10) {
                    exc = e10;
                }
            } else {
                aAnYcstAXYSYCVY = null;
            }
            try {
                if (aAnYcstAXYSYCVY == null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("Success", false);
                    sendError(h5Event, jSONObject);
                    return;
                } else {
                    aAnYcstAXYSYCVY.wtGiK9b("upi_plugin_profile_info", str, false);
                    aAnYcstAXYSYCVY.wtGiK9b("upi_plugin_profile_info_raw", str, true);
                    addDataInResult("Success", Boolean.TRUE);
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                    return;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Exception e12) {
            e = e12;
        }
        exc = e;
        net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(exc);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("Success", false);
        sendError(h5Event, jSONObject2);
    }

    public final void sgXstV(Activity activity, String str, Activity activity2, net.one97.paytm.pluginupi.AAnYcst aAnYcst, String str2, String str3) {
        Intent intent = new Intent(activity2, (Class<?>) UpiPluginBankLAPActivity.class);
        intent.putExtra("upi_plugin_extra_preferred_psp", str);
        intent.putExtra("upi_bank_linking_source", aAnYcst != null ? aAnYcst.ivfTYNl() : null);
        intent.putExtra("lapPageTitle", str2);
        intent.putExtra("lapPageSubTitle", str3);
        intent.putExtra("extra_screenName", aAnYcst != null ? aAnYcst.zDWsfFRp() : null);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, aAnYcst != null ? aAnYcst.eszJ2B0a() : null);
        activity.startActivityForResult(intent, 7702);
    }
}
