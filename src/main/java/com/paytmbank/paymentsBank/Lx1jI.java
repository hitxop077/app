package com.paytmbank.paymentsBank;

import G8.CpUzy;
import G8.EfnyevO;
import G8.FtRxP0tp;
import G8.ItX6BnZf;
import G8.OhhnIqrf;
import G8.PGzD6265;
import G8.PNhZ1c;
import G8.ZIAa4n;
import android.app.Application;
import android.telephony.TelephonyManager;
import android.webkit.URLUtil;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.bankCommon.utils.PasscodeEncryption;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Lx1jI implements EfnyevO {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static volatile Lx1jI eLbhX59K;
    public final Application eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements OhhnIqrf {
        public final /* synthetic */ Continuation eszJ2B0a;

        public AAnYcst(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // G8.OhhnIqrf
        public void a(PBNetworkDataModel pBNetworkDataModel) {
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.ValidateTokenApiResponse");
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a((PGzD6265) pBNetworkDataModel)));
        }

        @Override // G8.OhhnIqrf
        public void eszJ2B0a(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkCustomError, "null cannot be cast to non-null type java.lang.Exception");
            continuation.resumeWith(Result.m429constructorimpl(mY3jR.aXYSYCVY(pBNetworkCustomError)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements OhhnIqrf {
        public final /* synthetic */ Continuation eszJ2B0a;

        public LNd998w(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // G8.OhhnIqrf
        public void a(PBNetworkDataModel pBNetworkDataModel) {
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.ValidateTokenApiResponse");
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a((PGzD6265) pBNetworkDataModel)));
        }

        @Override // G8.OhhnIqrf
        public void eszJ2B0a(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (ItX6BnZf.eszJ2B0a.osx7Pl0E() && pBNetworkDataModel != null && (pBNetworkDataModel instanceof PGzD6265)) {
                PNhZ1c pNhZ1c = PNhZ1c.eszJ2B0a;
                Intrinsics.checkNotNull(pBNetworkCustomError, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
                if (pNhZ1c.oZ7qYn(pBNetworkCustomError)) {
                    pBNetworkCustomError.setStatusCode(1917);
                }
            }
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkCustomError, "null cannot be cast to non-null type java.lang.Exception");
            continuation.resumeWith(Result.m429constructorimpl(mY3jR.aXYSYCVY(pBNetworkCustomError)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lx1jI eszJ2B0a(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            if (Lx1jI.eLbhX59K == null) {
                synchronized (Lx1jI.class) {
                    try {
                        if (Lx1jI.eLbhX59K == null) {
                            Lx1jI.eLbhX59K = new Lx1jI(application, null);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Lx1jI lx1jI = Lx1jI.eLbhX59K;
            Intrinsics.checkNotNull(lx1jI);
            return lx1jI;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements OhhnIqrf {
        public final /* synthetic */ Continuation eszJ2B0a;

        public N1vNRFSd(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // G8.OhhnIqrf
        public void a(PBNetworkDataModel pBNetworkDataModel) {
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.ValidateTokenApiResponse");
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a((PGzD6265) pBNetworkDataModel)));
        }

        @Override // G8.OhhnIqrf
        public void eszJ2B0a(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkCustomError, "null cannot be cast to non-null type java.lang.Exception");
            continuation.resumeWith(Result.m429constructorimpl(mY3jR.aXYSYCVY(pBNetworkCustomError)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements OhhnIqrf {
        public final /* synthetic */ Continuation eszJ2B0a;

        public RFQ3AA8(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // G8.OhhnIqrf
        public void a(PBNetworkDataModel pBNetworkDataModel) {
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.ValidateTokenApiResponse");
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a((PGzD6265) pBNetworkDataModel)));
        }

        @Override // G8.OhhnIqrf
        public void eszJ2B0a(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkCustomError, "null cannot be cast to non-null type java.lang.Exception");
            continuation.resumeWith(Result.m429constructorimpl(mY3jR.aXYSYCVY(pBNetworkCustomError)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements OhhnIqrf {
        public final /* synthetic */ Continuation eszJ2B0a;

        public XbU7b(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // G8.OhhnIqrf
        public void a(PBNetworkDataModel pBNetworkDataModel) {
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.ValidateTokenApiResponse");
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a((PGzD6265) pBNetworkDataModel)));
        }

        @Override // G8.OhhnIqrf
        public void eszJ2B0a(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (ItX6BnZf.eszJ2B0a.osx7Pl0E() && pBNetworkDataModel != null && (pBNetworkDataModel instanceof PGzD6265)) {
                PNhZ1c pNhZ1c = PNhZ1c.eszJ2B0a;
                Intrinsics.checkNotNull(pBNetworkCustomError, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
                if (pNhZ1c.oZ7qYn(pBNetworkCustomError)) {
                    pBNetworkCustomError.setStatusCode(1917);
                }
            }
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Intrinsics.checkNotNull(pBNetworkCustomError, "null cannot be cast to non-null type java.lang.Exception");
            continuation.resumeWith(Result.m429constructorimpl(mY3jR.aXYSYCVY(pBNetworkCustomError)));
        }
    }

    public /* synthetic */ Lx1jI(Application application, DefaultConstructorMarker defaultConstructorMarker) {
        this(application);
    }

    @Override // G8.EfnyevO
    public void a(String bankScopeToken) {
        Intrinsics.checkNotNullParameter(bankScopeToken, "bankScopeToken");
    }

    @Override // G8.EfnyevO
    public Object aXYSYCVY(String str, String str2, String str3, Continuation continuation) throws JSONException {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        String strDUI84 = ZIAa4n.uTIfLNK0().dUI84();
        Intrinsics.checkNotNullExpressionValue(strDUI84, "getBankscopeClientId(...)");
        rjljd6i(PBUtils.getJWTAuthToken$paymentsbank_consumerAppRelease$default(PBUtils.INSTANCE, strDUI84, null, 2, null), strDUI84, null, str, str2, str3, true, safeContinuation);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // G8.EfnyevO
    public Object eLbhX59K(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, JSONObject jSONObject, Boolean bool, Continuation continuation) throws JSONException {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        HashMap map = new HashMap();
        String bankPasscodeRsakeyVersionUpdated = PasscodeEncryption.INSTANCE.getBankPasscodeRsakeyVersionUpdated();
        p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a);
        Object systemService = this.eszJ2B0a.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        map.put("x-device-identifier", p497q7.Lx1jI.baBvqf(this.eszJ2B0a, (TelephonyManager) systemService));
        map.put("Authorization", str5);
        map.put("Client-Id", str3);
        map.put("Platform", "ANDROID");
        map.put("Grant-Type", Intrinsics.areEqual(bool, Boxing.boxBoolean(true)) ? "log_id_token" : p497q7.SFMiYa.ALIAS_GRANT_TYPE_MAPMYINDIA);
        if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
            map.put(PaymentBankConstants.CUSTOMER_ID, p497q7.Lx1jI.mdZSo(this.eszJ2B0a));
            map.put(PaymentBankConstants.LOG_ID_TOKEN, str4);
        } else {
            map.put("User-Token", str4);
        }
        map.put(PaymentBankConstants.VALIDATE_PASSCODE_HEADER_KEY, bankPasscodeRsakeyVersionUpdated);
        map.put("Content-Type", "application/json");
        map.put("client", "ANDROID");
        map.put("channel", PNhZ1c.eszJ2B0a.mTWLV());
        String strOsx7Pl0E = ZIAa4n.uTIfLNK0().osx7Pl0E();
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            strOsx7Pl0E = StringsKt.equals(PaymentsBankHelper.getImplListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true) ? "https://oauth-ite.paytmbank.com/bank-oauth/ext/v1/client/token" : "https://oauth.paytmbank.com/bank-oauth/ext/v1/client/token";
        }
        HashMap map2 = new HashMap();
        map2.put("flowType", str7 == null ? "" : str7);
        if (str8 != null && str8.length() != 0) {
            map2.put("contextId", str8);
        }
        Map mapZDWsfFRp = p497q7.Bv3FS.zDWsfFRp(this.eszJ2B0a, false);
        com.paytmbank.bankCommon.utils.MY3jR mY3jR = com.paytmbank.bankCommon.utils.MY3jR.eszJ2B0a;
        Intrinsics.checkNotNull(mapZDWsfFRp);
        mY3jR.osx7Pl0E(mapZDWsfFRp, this.eszJ2B0a);
        JSONObject jSONObject2 = new JSONObject(mapZDWsfFRp);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("login_secret", str);
        jSONObject3.put("login_secret_type", "passcode");
        jSONObject3.put("scopes", str6);
        jSONObject3.put("device_info", jSONObject2);
        if (StringsKt.equals$default(str6, "login", false, 2, null)) {
            jSONObject3.put("is_single_used_token", false);
        } else {
            jSONObject3.put("is_single_used_token", z10);
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            jSONObject3.put("contextMetaData", jSONObject);
        }
        new HashMap().put("screen_name", str2);
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilderAppendSimSubscriptionId = new CpUzy().setContext(this.eszJ2B0a).setVerticalId(PBCommonNetworkCall.VerticalId.PB_CASA).setUserFacing(PBCommonNetworkCall.UserFacing.USER_FACING).setUrl(strOsx7Pl0E).setRetryCount(0).setType(PBCommonNetworkCall.MethodType.POST).setRequestHeaders(map).setRequestBody(jSONObject3.toString()).setModel(new PGzD6265()).setScreenName(str2).setRequestQueryParamsMap(map2).appendSimSubscriptionId(true);
        PBUtils.INSTANCE.sendCustomHawkeyeEvent(this.eszJ2B0a, "BankTabActivity", p497q7.SFMiYa.OAUTH_LOGOUT, "", "Inside validateBankPassCodeAndGetBankScopeTokenForTwoFa , headers : " + map + " , requestBody : " + jSONObject3);
        ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
        Intrinsics.checkNotNull(pBCommonNetworkCallBuilderAppendSimSubscriptionId, "null cannot be cast to non-null type com.paytmbank.paymentsBank.pbwrapper.BankCJRCommonNetworkCallBuilder");
        PBCommonNetworkCall pBCommonNetworkCallBuild = itX6BnZf.eszJ2B0a((CpUzy) pBCommonNetworkCallBuilderAppendSimSubscriptionId, new XbU7b(safeContinuation)).build();
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // G8.EfnyevO
    public Object eszJ2B0a(String str, Continuation continuation) throws JSONException {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilderZPJpxWz = zPJpxWz(str, null);
        ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
        Intrinsics.checkNotNull(pBCommonNetworkCallBuilderZPJpxWz, "null cannot be cast to non-null type com.paytmbank.paymentsBank.pbwrapper.BankCJRCommonNetworkCallBuilder");
        PBCommonNetworkCall pBCommonNetworkCallBuild = itX6BnZf.eszJ2B0a((CpUzy) pBCommonNetworkCallBuilderZPJpxWz, new AAnYcst(safeContinuation)).build();
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        } else {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m429constructorimpl(U080F.zDWsfFRp.aXYSYCVY(new Throwable("No Network Error"))));
        }
        PBUtils.INSTANCE.sendCustomHawkeyeEvent(this.eszJ2B0a, "BankTabActivity", p497q7.SFMiYa.OAUTH_LOGOUT, "", "Inside logout");
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // G8.EfnyevO
    public Object ivfTYNl(String str, String str2, Continuation continuation) throws JSONException {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilderZPJpxWz = zPJpxWz(str, str2);
        ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
        Intrinsics.checkNotNull(pBCommonNetworkCallBuilderZPJpxWz, "null cannot be cast to non-null type com.paytmbank.paymentsBank.pbwrapper.BankCJRCommonNetworkCallBuilder");
        PBCommonNetworkCall pBCommonNetworkCallBuild = itX6BnZf.eszJ2B0a((CpUzy) pBCommonNetworkCallBuilderZPJpxWz, new RFQ3AA8(safeContinuation)).build();
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        } else {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m429constructorimpl(U080F.zDWsfFRp.aXYSYCVY(new Throwable("No Network Error"))));
        }
        PBUtils.INSTANCE.sendCustomHawkeyeEvent(this.eszJ2B0a, "BankTabActivity", p497q7.SFMiYa.OAUTH_LOGOUT, "", "Inside logout token store flow , old token: " + str2);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // G8.EfnyevO
    public Object osx7Pl0E(String str, String str2, Continuation continuation) throws JSONException {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        String bankPasscodeRsakeyVersionUpdated = PasscodeEncryption.INSTANCE.getBankPasscodeRsakeyVersionUpdated();
        String strDUI84 = ZIAa4n.uTIfLNK0().dUI84();
        Intrinsics.checkNotNullExpressionValue(strDUI84, "getBankscopeClientId(...)");
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        PBUtils pBUtils = PBUtils.INSTANCE;
        String jWTAuthToken$paymentsbank_consumerAppRelease$default = PBUtils.getJWTAuthToken$paymentsbank_consumerAppRelease$default(pBUtils, strDUI84, null, 2, null);
        HashMap map = new HashMap();
        Object systemService = this.eszJ2B0a.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        map.put("x-device-identifier", p497q7.Lx1jI.baBvqf(this.eszJ2B0a, (TelephonyManager) systemService));
        map.put("Authorization", jWTAuthToken$paymentsbank_consumerAppRelease$default);
        map.put("Client-Id", strDUI84);
        map.put("Platform", "ANDROID");
        map.put("Grant-Type", p497q7.SFMiYa.ALIAS_GRANT_TYPE_MAPMYINDIA);
        map.put("User-Token", strZDWsfFRp);
        map.put(PaymentBankConstants.VALIDATE_PASSCODE_HEADER_KEY, bankPasscodeRsakeyVersionUpdated);
        map.put("Content-Type", "application/json");
        map.put("client", "ANDROID");
        map.put("channel", PNhZ1c.eszJ2B0a.mTWLV());
        String strOsx7Pl0E = ZIAa4n.uTIfLNK0().osx7Pl0E();
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            strOsx7Pl0E = StringsKt.equals(PaymentsBankHelper.getImplListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true) ? "https://oauth-ite.paytmbank.com/bank-oauth/ext/v1/client/token" : "https://oauth.paytmbank.com/bank-oauth/ext/v1/client/token";
        }
        Map mapZDWsfFRp = p497q7.Bv3FS.zDWsfFRp(this.eszJ2B0a, false);
        com.paytmbank.bankCommon.utils.MY3jR mY3jR = com.paytmbank.bankCommon.utils.MY3jR.eszJ2B0a;
        Intrinsics.checkNotNull(mapZDWsfFRp);
        mY3jR.osx7Pl0E(mapZDWsfFRp, this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject(mapZDWsfFRp);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("login_secret", str);
        jSONObject2.put("login_secret_type", "passcode");
        jSONObject2.put("scopes", "login");
        jSONObject2.put("device_info", jSONObject);
        new HashMap().put("screen_name", str2);
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilderAppendSimSubscriptionId = new CpUzy().setContext(this.eszJ2B0a).setVerticalId(PBCommonNetworkCall.VerticalId.PB_CASA).setUserFacing(PBCommonNetworkCall.UserFacing.USER_FACING).setUrl(strOsx7Pl0E).setRetryCount(0).setType(PBCommonNetworkCall.MethodType.POST).setRequestHeaders(map).setRequestBody(jSONObject2.toString()).setModel(new PGzD6265()).setScreenName(str2).appendSimSubscriptionId(true);
        pBUtils.sendCustomHawkeyeEvent(this.eszJ2B0a, "BankTabActivity", "validate bank passcode", "", "Inside validateBankPassCodeAndGetBankScopeToken , headers : " + map + " , requestBody : " + jSONObject2);
        ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
        Intrinsics.checkNotNull(pBCommonNetworkCallBuilderAppendSimSubscriptionId, "null cannot be cast to non-null type com.paytmbank.paymentsBank.pbwrapper.BankCJRCommonNetworkCallBuilder");
        PBCommonNetworkCall pBCommonNetworkCallBuild = itX6BnZf.eszJ2B0a((CpUzy) pBCommonNetworkCallBuilderAppendSimSubscriptionId, new N1vNRFSd(safeContinuation)).build();
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // G8.EfnyevO
    public Object zDWsfFRp(String str, String str2, VerifyPasscodeM verifyPasscodeM, Continuation continuation) throws JSONException {
        String strDUI84;
        String jWTAuthToken$paymentsbank_consumerAppRelease$default;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        if (verifyPasscodeM.getShouldUseNewClientAndSecret()) {
            strDUI84 = verifyPasscodeM.getClientId();
            Intrinsics.checkNotNull(strDUI84);
        } else {
            strDUI84 = ZIAa4n.uTIfLNK0().dUI84();
            Intrinsics.checkNotNull(strDUI84);
        }
        String str3 = strDUI84;
        if (verifyPasscodeM.getShouldUseNewClientAndSecret()) {
            PBUtils pBUtils = PBUtils.INSTANCE;
            String clientSecret = verifyPasscodeM.getClientSecret();
            Intrinsics.checkNotNull(clientSecret);
            jWTAuthToken$paymentsbank_consumerAppRelease$default = pBUtils.getJWTAuthToken$paymentsbank_consumerAppRelease(str3, clientSecret);
        } else {
            jWTAuthToken$paymentsbank_consumerAppRelease$default = PBUtils.getJWTAuthToken$paymentsbank_consumerAppRelease$default(PBUtils.INSTANCE, str3, null, 2, null);
        }
        rjljd6i(jWTAuthToken$paymentsbank_consumerAppRelease$default, str3, verifyPasscodeM.getFlowType(), str, str2, verifyPasscodeM.getBankScopeValue(), verifyPasscodeM.getIsSingleUseToken(), safeContinuation);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final PBCommonNetworkCallBuilder zPJpxWz(String str, String str2) throws JSONException {
        String strDUI84 = ZIAa4n.uTIfLNK0().dUI84();
        Intrinsics.checkNotNullExpressionValue(strDUI84, "getBankscopeClientId(...)");
        PBUtils pBUtils = PBUtils.INSTANCE;
        String jWTAuthToken$paymentsbank_consumerAppRelease$default = PBUtils.getJWTAuthToken$paymentsbank_consumerAppRelease$default(pBUtils, strDUI84, null, 2, null);
        HashMap map = new HashMap();
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        BankTokenManager bankTokenManager = BankTokenManager.INSTANCE;
        PBCommonNetworkCall.VerticalId verticalId = PBCommonNetworkCall.VerticalId.PB_CASA;
        String token = bankTokenManager.getToken(verticalId);
        Object systemService = this.eszJ2B0a.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        map.put("x-device-identifier", p497q7.Lx1jI.baBvqf(this.eszJ2B0a, (TelephonyManager) systemService));
        map.put("Authorization", jWTAuthToken$paymentsbank_consumerAppRelease$default);
        map.put("Client-Id", strDUI84);
        map.put("Platform", "ANDROID");
        map.put("Authorization-Type", "jwt_token");
        map.put("Scopes", "login");
        map.put("User-Token", strZDWsfFRp);
        map.put("access-token", token);
        map.put("Content-Type", "application/json");
        map.put("client", "ANDROID");
        map.put("channel", PNhZ1c.eszJ2B0a.mTWLV());
        String strOsx7Pl0E = ZIAa4n.uTIfLNK0().osx7Pl0E();
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            strOsx7Pl0E = StringsKt.equals(PaymentsBankHelper.getImplListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true) ? "https://oauth-ite.paytmbank.com/bank-oauth/ext/v1/client/token" : "https://oauth.paytmbank.com/bank-oauth/ext/v1/client/token";
        }
        Map mapZDWsfFRp = p497q7.Bv3FS.zDWsfFRp(this.eszJ2B0a, false);
        com.paytmbank.bankCommon.utils.MY3jR mY3jR = com.paytmbank.bankCommon.utils.MY3jR.eszJ2B0a;
        Intrinsics.checkNotNull(mapZDWsfFRp);
        mY3jR.osx7Pl0E(mapZDWsfFRp, this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject(mapZDWsfFRp);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("scopes", "login");
        jSONObject2.put("device_info", jSONObject);
        new HashMap();
        pBUtils.sendCustomHawkeyeEvent(this.eszJ2B0a, "BankTabActivity", p497q7.SFMiYa.OAUTH_LOGOUT, "", "Inside getLogoutNetWorkBuilder , headers : " + map + " , requestBody : " + jSONObject2);
        return new CpUzy().setContext(this.eszJ2B0a).setVerticalId(verticalId).setUserFacing(PBCommonNetworkCall.UserFacing.USER_FACING).setUrl(strOsx7Pl0E).setRetryCount(0).setType(PBCommonNetworkCall.MethodType.DELETE).setRequestHeaders(map).setRequestBody(jSONObject2.toString()).setModel(new PGzD6265()).setScreenName(str).appendSimSubscriptionId(true);
    }

    public Lx1jI(Application application) {
        this.eszJ2B0a = application;
    }

    @Override // G8.EfnyevO
    public void a(String bankScopeToken, String bankRefreshToken) {
        Intrinsics.checkNotNullParameter(bankScopeToken, "bankScopeToken");
        Intrinsics.checkNotNullParameter(bankRefreshToken, "bankRefreshToken");
    }

    public final void rjljd6i(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, Continuation continuation) throws JSONException {
        HashMap map = new HashMap();
        String bankPasscodeRsakeyVersionUpdated = PasscodeEncryption.INSTANCE.getBankPasscodeRsakeyVersionUpdated();
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a);
        Object systemService = this.eszJ2B0a.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        map.put("x-device-identifier", p497q7.Lx1jI.baBvqf(this.eszJ2B0a, (TelephonyManager) systemService));
        map.put("Authorization", str);
        map.put(pJAFbdR.Fucqod, str2);
        map.put("Platform", "ANDROID");
        map.put("Grant-Type", p497q7.SFMiYa.ALIAS_GRANT_TYPE_MAPMYINDIA);
        map.put("User-Token", strZDWsfFRp);
        map.put(PaymentBankConstants.VALIDATE_PASSCODE_HEADER_KEY, bankPasscodeRsakeyVersionUpdated);
        map.put("Content-Type", "application/json");
        map.put("client", "ANDROID");
        map.put("channel", PNhZ1c.eszJ2B0a.mTWLV());
        String strOsx7Pl0E = ZIAa4n.uTIfLNK0().osx7Pl0E();
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            strOsx7Pl0E = StringsKt.equals(PaymentsBankHelper.getImplListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true) ? "https://oauth-ite.paytmbank.com/bank-oauth/ext/v1/client/token" : "https://oauth.paytmbank.com/bank-oauth/ext/v1/client/token";
        }
        if (str3 != null && str3.length() != 0) {
            strOsx7Pl0E = strOsx7Pl0E + "?flowType=" + str3;
        }
        Map mapZDWsfFRp = p497q7.Bv3FS.zDWsfFRp(this.eszJ2B0a, false);
        com.paytmbank.bankCommon.utils.MY3jR mY3jR = com.paytmbank.bankCommon.utils.MY3jR.eszJ2B0a;
        Intrinsics.checkNotNull(mapZDWsfFRp);
        mY3jR.osx7Pl0E(mapZDWsfFRp, this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject(mapZDWsfFRp);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("login_secret", str4);
        jSONObject2.put("login_secret_type", "passcode");
        if (str6 == null) {
            str6 = FtRxP0tp.BANK_TRANSACTION.b();
        }
        jSONObject2.put("scopes", str6);
        jSONObject2.put("device_info", jSONObject);
        jSONObject2.put("is_single_used_token", z10);
        new HashMap().put("screen_name", str5);
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilderAppendSimSubscriptionId = new CpUzy().setContext(this.eszJ2B0a).setVerticalId(PBCommonNetworkCall.VerticalId.PB_CASA).setUserFacing(PBCommonNetworkCall.UserFacing.USER_FACING).setUrl(strOsx7Pl0E).setRetryCount(0).setType(PBCommonNetworkCall.MethodType.POST).setRequestHeaders(map).setRequestBody(jSONObject2.toString()).setModel(new PGzD6265()).setScreenName(str5).appendSimSubscriptionId(true);
        PBUtils.INSTANCE.sendCustomHawkeyeEvent(this.eszJ2B0a, "BankTabActivity", "perform API Call for validateBankPassCodeAndGetSingleUseBankScopeToken,validateBankPassCodeAndGetSingleUseBankScopeToken", "", "Inside performAPICall , headers : " + map + " , requestBody : " + jSONObject2);
        ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
        Intrinsics.checkNotNull(pBCommonNetworkCallBuilderAppendSimSubscriptionId, "null cannot be cast to non-null type com.paytmbank.paymentsBank.pbwrapper.BankCJRCommonNetworkCallBuilder");
        PBCommonNetworkCall pBCommonNetworkCallBuild = itX6BnZf.eszJ2B0a((CpUzy) pBCommonNetworkCallBuilderAppendSimSubscriptionId, new LNd998w(continuation)).build();
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }
}
