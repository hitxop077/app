package com.paytmbank.walletnew.utilitycommon;

import com.paytmbank.walletnew.Latkr;
import com.paytmbank.walletnew.walletlanding.model.CJRUserDetailsResponse;
import com.paytmbank.walletnew.walletlanding.model.FetchUserDetailsIntent;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import com.paytmbank.walletnew.walletlanding.model.WalletCommonErrorRes;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0007J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J0\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0002¨\u0006\u001a"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/CJRWalletKYCManager;", "", "<init>", "()V", "getCachedKYCRawDetails", "getCachedKYCDetails", "Lcom/paytmbank/walletnew/utilitycommon/CJRWWalletKYCDetails;", "getKYCRawDetails", "", "listener", "Lcom/paytmbank/walletnew/utilitycommon/CJRWalletKYCDetailsListener;", "getKYCDetails", "getCachedKYCStatus", "Lcom/paytmbank/walletnew/utilitycommon/CJRWWalletKYCStatus;", "getCachedWalletRbiState", "", "getCachedWalletSsoId", "shouldShowWalletInstrument", "", SDKConstants.PUSH_FROM_INTENT, "Lcom/paytmbank/walletnew/utilitycommon/MTIntent;", "logHawkEyeEvent", HawkEyeUtils.FUNCTION_NAME, HawkEyeUtils.LINE_NUMBER, "errorCode", "errorMessage", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRWalletKYCManager {
    public static final CJRWalletKYCManager INSTANCE = new CJRWalletKYCManager();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements CJRFetchUserDetailsManager.FetchUserDetailsListener {
        public final /* synthetic */ CJRWalletKYCDetailsListener eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 {
        }

        public Bv3FS(CJRWalletKYCDetailsListener cJRWalletKYCDetailsListener) {
            this.eszJ2B0a = cJRWalletKYCDetailsListener;
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onError(WalletCommonErrorRes walletCommonErrorRes) {
            this.eszJ2B0a.onRawResult("");
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onSuccess(CJRUserDetailsResponse cJRUserDetailsResponse) {
            String responseRaw;
            String name;
            HashMap mapEszJ2B0a = null;
            if (cJRUserDetailsResponse == null || (responseRaw = cJRUserDetailsResponse.getResponseRaw()) == null) {
                CJRWalletKYCManager cJRWalletKYCManager = CJRWalletKYCManager.INSTANCE;
                new RFQ3AA8();
                Method enclosingMethod = RFQ3AA8.class.getEnclosingMethod();
                String name2 = enclosingMethod != null ? enclosingMethod.getName() : null;
                StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
                cJRWalletKYCManager.logHawkEyeEvent(name2, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null, HawkEyeErrorCode.VALUE_MISSING.getErrorCode(), "Getting raw response = null of kyc api on getKYCRawDetails() method");
            } else {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(responseRaw).optJSONObject("response");
                    if (jSONObjectOptJSONObject != null) {
                        mapEszJ2B0a = Latkr.eszJ2B0a(jSONObjectOptJSONObject);
                    } else {
                        CJRWalletKYCManager cJRWalletKYCManager2 = CJRWalletKYCManager.INSTANCE;
                        new MY3jR();
                        Method enclosingMethod2 = MY3jR.class.getEnclosingMethod();
                        String name3 = enclosingMethod2 != null ? enclosingMethod2.getName() : null;
                        StackTraceElement stackTraceElement2 = new Throwable().getStackTrace()[0];
                        cJRWalletKYCManager2.logHawkEyeEvent(name3, stackTraceElement2 != null ? Integer.valueOf(stackTraceElement2.getLineNumber()).toString() : null, HawkEyeErrorCode.VALUE_MISSING.getErrorCode(), "Getting raw response.response = null of kyc api on getKYCRawDetails() method");
                    }
                } catch (Exception e10) {
                    AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext();
                    String tag = CJRFetchUserDetailsManager.INSTANCE.getTAG();
                    new AAnYcst();
                    Method enclosingMethod3 = AAnYcst.class.getEnclosingMethod();
                    String str = (enclosingMethod3 == null || (name = enclosingMethod3.getName()) == null) ? "" : name;
                    StackTraceElement stackTraceElement3 = new Throwable().getStackTrace()[0];
                    HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(tag, str, stackTraceElement3 != null ? Integer.valueOf(stackTraceElement3.getLineNumber()).toString() : null, "LOCAL_ERROR", "KYC_CACHE", HawkEyeErrorCode.PARSING_FAILED.getErrorCode()), "Parsing error getKYCRawDetails from API: " + e10.getMessage(), "");
                }
            }
            this.eszJ2B0a.onRawResult(mapEszJ2B0a != null ? mapEszJ2B0a : "");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements CJRFetchUserDetailsManager.FetchUserDetailsListener {
        public final /* synthetic */ CJRWalletKYCDetailsListener eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        public Lx1jI(CJRWalletKYCDetailsListener cJRWalletKYCDetailsListener) {
            this.eszJ2B0a = cJRWalletKYCDetailsListener;
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onError(WalletCommonErrorRes walletCommonErrorRes) {
            this.eszJ2B0a.onResult(null);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onSuccess(CJRUserDetailsResponse cJRUserDetailsResponse) {
            CJRUserDetailsResponse.Response response;
            CJRWWalletKYCDetails cJRWWalletKYCDetails = null;
            if (cJRUserDetailsResponse == null || (response = cJRUserDetailsResponse.getResponse()) == null) {
                CJRWalletKYCManager cJRWalletKYCManager = CJRWalletKYCManager.INSTANCE;
                new MY3jR();
                Method enclosingMethod = MY3jR.class.getEnclosingMethod();
                String name = enclosingMethod != null ? enclosingMethod.getName() : null;
                StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
                cJRWalletKYCManager.logHawkEyeEvent(name, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null, HawkEyeErrorCode.VALUE_MISSING.getErrorCode(), "Getting raw response = null of kyc api on getKYCDetails() method");
            } else {
                String userState = response.getUserState();
                cJRWWalletKYCDetails = new CJRWWalletKYCDetails(userState != null ? Boolean.valueOf(userState.equals("ACTIVE")) : null, response.getFreezeCode(), response.getFreezeStatus(), response.getKycStatus());
            }
            this.eszJ2B0a.onResult(cJRWWalletKYCDetails);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MTIntent.values().length];
            try {
                iArr[MTIntent.P2B.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MTIntent.P2M.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MTIntent.P2P.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
    }

    private CJRWalletKYCManager() {
    }

    @JvmStatic
    public static final CJRWWalletKYCDetails getCachedKYCDetails() {
        CJRUserDetailsResponse cJRUserDetailsResponseFetchUserDetailsFromCache = CJRFetchUserDetailsManager.fetchUserDetailsFromCache();
        if (cJRUserDetailsResponseFetchUserDetailsFromCache != null) {
            CJRUserDetailsResponse.Response response = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse();
            if (response != null) {
                String userState = response.getUserState();
                return new CJRWWalletKYCDetails(userState != null ? Boolean.valueOf(userState.equals("ACTIVE")) : null, response.getFreezeCode(), response.getFreezeStatus(), response.getKycStatus());
            }
            CJRWalletKYCManager cJRWalletKYCManager = INSTANCE;
            new AAnYcst();
            Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
            String name = enclosingMethod != null ? enclosingMethod.getName() : null;
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            cJRWalletKYCManager.logHawkEyeEvent(name, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null, HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode(), "Getting response.response = null of kyc cache on getCachedKYCDetails() method");
        } else {
            CJRWalletKYCManager cJRWalletKYCManager2 = INSTANCE;
            new RFQ3AA8();
            Method enclosingMethod2 = RFQ3AA8.class.getEnclosingMethod();
            String name2 = enclosingMethod2 != null ? enclosingMethod2.getName() : null;
            StackTraceElement stackTraceElement2 = new Throwable().getStackTrace()[0];
            cJRWalletKYCManager2.logHawkEyeEvent(name2, stackTraceElement2 != null ? Integer.valueOf(stackTraceElement2.getLineNumber()).toString() : null, HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode(), "Getting response = null of kyc cache on getCachedKYCDetails() method");
        }
        return null;
    }

    @JvmStatic
    public static final Object getCachedKYCRawDetails() {
        Object objFetchUserDetailsFromCacheRaw = CJRFetchUserDetailsManager.fetchUserDetailsFromCacheRaw();
        if (objFetchUserDetailsFromCacheRaw == null) {
            CJRWalletKYCManager cJRWalletKYCManager = INSTANCE;
            new LNd998w();
            Method enclosingMethod = LNd998w.class.getEnclosingMethod();
            String name = enclosingMethod != null ? enclosingMethod.getName() : null;
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            cJRWalletKYCManager.logHawkEyeEvent(name, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null, HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode(), "Getting response = null of kyc cache on getCachedKYCRawDetails() method");
        }
        return objFetchUserDetailsFromCacheRaw;
    }

    @JvmStatic
    public static final CJRWWalletKYCStatus getCachedKYCStatus() {
        String kycStatus;
        CJRUserDetailsResponse cJRUserDetailsResponseFetchUserDetailsFromCache = CJRFetchUserDetailsManager.fetchUserDetailsFromCache();
        if (cJRUserDetailsResponseFetchUserDetailsFromCache != null) {
            CJRUserDetailsResponse.Response response = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse();
            if (response == null || (kycStatus = response.getKycStatus()) == null) {
                CJRWalletKYCManager cJRWalletKYCManager = INSTANCE;
                new N1vNRFSd();
                Method enclosingMethod = N1vNRFSd.class.getEnclosingMethod();
                String name = enclosingMethod != null ? enclosingMethod.getName() : null;
                StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
                cJRWalletKYCManager.logHawkEyeEvent(name, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null, HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode(), "Getting kycStatus = null of cache kyc on getCachedKYCStatus() method");
            } else {
                AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
                if (Latkr.zDWsfFRp(Latkr.aXYSYCVY(companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_FULL_KYC_ELIGIBLE_STATE_LIST, AddMoneyConstants.AM_WALLET_FULL_KYC_ELIGIBLE_STATE_LIST)), kycStatus)) {
                    return CJRWWalletKYCStatus.FULL_KYC;
                }
                if (Latkr.zDWsfFRp(Latkr.aXYSYCVY(companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_MIN_KYC_ELIGIBLE_STATE_LIST, AddMoneyConstants.AM_WALLET_MIN_KYC_ELIGIBLE_STATE_LIST)), kycStatus)) {
                    return CJRWWalletKYCStatus.MIN_KYC;
                }
                if (Latkr.zDWsfFRp(Latkr.aXYSYCVY(companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_NO_KYC_ELIGIBLE_STATE_LIST, AddMoneyConstants.AM_WALLET_NO_KYC_ELIGIBLE_STATE_LIST)), kycStatus)) {
                    return CJRWWalletKYCStatus.NO_KYC;
                }
            }
        } else {
            CJRWalletKYCManager cJRWalletKYCManager2 = INSTANCE;
            new XbU7b();
            Method enclosingMethod2 = XbU7b.class.getEnclosingMethod();
            String name2 = enclosingMethod2 != null ? enclosingMethod2.getName() : null;
            StackTraceElement stackTraceElement2 = new Throwable().getStackTrace()[0];
            cJRWalletKYCManager2.logHawkEyeEvent(name2, stackTraceElement2 != null ? Integer.valueOf(stackTraceElement2.getLineNumber()).toString() : null, HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode(), "Getting response = null of cache kyc on getCachedKYCStatus() method");
        }
        return null;
    }

    @JvmStatic
    public static final String getCachedWalletRbiState() {
        CJRUserDetailsResponse cJRUserDetailsResponseFetchUserDetailsFromCache = CJRFetchUserDetailsManager.fetchUserDetailsFromCache();
        if (cJRUserDetailsResponseFetchUserDetailsFromCache != null) {
            CJRUserDetailsResponse.Response response = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse();
            if (response != null) {
                return response.getKycStatus();
            }
            CJRWalletKYCManager cJRWalletKYCManager = INSTANCE;
            new W7Cnq5();
            Method enclosingMethod = W7Cnq5.class.getEnclosingMethod();
            String name = enclosingMethod != null ? enclosingMethod.getName() : null;
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            cJRWalletKYCManager.logHawkEyeEvent(name, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null, HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode(), "Getting response.response = null of cache kyc on getCachedWalletRbiState() method");
        } else {
            CJRWalletKYCManager cJRWalletKYCManager2 = INSTANCE;
            new GU39Hcg();
            Method enclosingMethod2 = GU39Hcg.class.getEnclosingMethod();
            String name2 = enclosingMethod2 != null ? enclosingMethod2.getName() : null;
            StackTraceElement stackTraceElement2 = new Throwable().getStackTrace()[0];
            cJRWalletKYCManager2.logHawkEyeEvent(name2, stackTraceElement2 != null ? Integer.valueOf(stackTraceElement2.getLineNumber()).toString() : null, HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode(), "Getting response = null of cache kyc on getCachedWalletRbiState() method");
        }
        return null;
    }

    @JvmStatic
    public static final String getCachedWalletSsoId() {
        CJRUserDetailsResponse cJRUserDetailsResponseFetchUserDetailsFromCache = CJRFetchUserDetailsManager.fetchUserDetailsFromCache();
        if (cJRUserDetailsResponseFetchUserDetailsFromCache != null) {
            CJRUserDetailsResponse.Response response = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse();
            if (response != null) {
                return response.getSsoId();
            }
            CJRWalletKYCManager cJRWalletKYCManager = INSTANCE;
            new HicDZW();
            Method enclosingMethod = HicDZW.class.getEnclosingMethod();
            String name = enclosingMethod != null ? enclosingMethod.getName() : null;
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            cJRWalletKYCManager.logHawkEyeEvent(name, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null, HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode(), "Getting response.response = null of cache ssoId on getCachedSsoId() method");
        } else {
            CJRWalletKYCManager cJRWalletKYCManager2 = INSTANCE;
            new JQAVH();
            Method enclosingMethod2 = JQAVH.class.getEnclosingMethod();
            String name2 = enclosingMethod2 != null ? enclosingMethod2.getName() : null;
            StackTraceElement stackTraceElement2 = new Throwable().getStackTrace()[0];
            cJRWalletKYCManager2.logHawkEyeEvent(name2, stackTraceElement2 != null ? Integer.valueOf(stackTraceElement2.getLineNumber()).toString() : null, HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode(), "Getting response = null of cache kyc on getCachedWalletRbiState() method");
        }
        return null;
    }

    @JvmStatic
    public static final void getKYCDetails(CJRWalletKYCDetailsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CJRFetchUserDetailsManager.fetchUserDetailsAndCache$default(FetchUserDetailsIntent.DATA_MISMATCH, new Lx1jI(listener), false, 4, null);
    }

    @JvmStatic
    public static final void getKYCRawDetails(CJRWalletKYCDetailsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_WALLET_LOG_PRIORITY_P3_ENABLED, true)) {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FUNCTION_NAME, "getKYCRawDetails");
            map.put("flowType", "getUserInfoBridgeCall");
            HawkEyeUtils.sendSilentHawkEyeEvent("getUserInfoBridgeCall", (HashMap<String, String>) map, "", "/call-received-on-getKYCRawDetails");
        }
        CJRFetchUserDetailsManager.fetchUserDetailsAndCache$default(FetchUserDetailsIntent.DATA_MISMATCH, new Bv3FS(listener), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logHawkEyeEvent(String functionName, String lineNumber, String errorCode, String errorMessage) {
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext();
        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(CJRWalletKYCManager.class.getSimpleName(), functionName, lineNumber, "LOCAL_ERROR", "KYC_CACHE", errorCode), errorMessage, "");
    }

    @JvmStatic
    public static final boolean shouldShowWalletInstrument(MTIntent intent) {
        String name;
        Intrinsics.checkNotNullParameter(intent, "intent");
        CJRUserDetailsResponse cJRUserDetailsResponseFetchUserDetailsFromCache = CJRFetchUserDetailsManager.fetchUserDetailsFromCache();
        if (cJRUserDetailsResponseFetchUserDetailsFromCache == null) {
            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext();
            String tag = CJRFetchUserDetailsManager.INSTANCE.getTAG();
            new VVpVRy();
            Method enclosingMethod = VVpVRy.class.getEnclosingMethod();
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SHOW_WALLET_KYC_INSTRUMENT_CACHE, new HawkEyeFlowName(tag, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "KYC_CACHE", "NO_KYC_CACHE"), "No KYC cache is available", "");
            return false;
        }
        int i10 = MY3jR.eszJ2B0a[intent.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        Latkr latkr = Latkr.eszJ2B0a;
        CJRUserDetailsResponse.Response response = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse();
        return latkr.eLbhX59K(response != null ? response.getShowWalletOfflineP2M() : null);
    }
}
