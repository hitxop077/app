package com.paytmbank.walletnew.utilitycommon;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.DAtbxK2;
import com.paytmbank.walletnew.KDQvsU;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletlanding.model.CJRUserDetailsResponse;
import com.paytmbank.walletnew.walletlanding.model.FetchUserDetailsIntent;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import com.paytmbank.walletnew.walletlanding.model.WalletCommonErrorRes;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0007J\n\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0007J\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002J.\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002J$\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002J&\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0007J&\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u0012H\u0002J&\u0010!\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\"\u001a\u00020\u001cH\u0007R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/CJRFetchUserDetailsManager;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "userDetailsResponse", "Lcom/paytmbank/walletnew/walletlanding/model/CJRUserDetailsResponse;", "fetchUserDetailsFromCacheRaw", "fetchUserDetailsFromCache", "getCachedUserDetailsResponse", HawkEyeUtils.FUNCTION_NAME, HawkEyeUtils.LINE_NUMBER, "deleteCachedUserDetails", "", "currentUserId", "cachedUserId", "sendSilentHawkEyeIfCurrentUserIdIsEmpty", "fetchUserDetailsAndCache", Item.KEY_TAG, "Lcom/paytmbank/walletnew/walletlanding/model/FetchUserDetailsIntent;", "listener", "Lcom/paytmbank/walletnew/utilitycommon/CJRFetchUserDetailsManager$FetchUserDetailsListener;", "isFromExternal", "", "fetchUserDetailsAndReCache", "context", "Landroid/content/Context;", "clearCachedUserDetails", "callFetchUserDetailsAPI", "isDynamicBannerFeatureEnabled", "FetchUserDetailsListener", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRFetchUserDetailsManager {
    public static final CJRFetchUserDetailsManager INSTANCE = new CJRFetchUserDetailsManager();
    private static final String TAG = CJRFetchUserDetailsManager.class.getSimpleName();
    private static CJRUserDetailsResponse userDetailsResponse;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements KDQvsU {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ FetchUserDetailsListener eszJ2B0a;

        /* JADX INFO: renamed from: com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1299AAnYcst {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 {
        }

        public AAnYcst(FetchUserDetailsListener fetchUserDetailsListener, Context context) {
            this.eszJ2B0a = fetchUserDetailsListener;
            this.aXYSYCVY = context;
        }

        @Override // com.paytmbank.walletnew.KDQvsU
        public void onError(WalletCommonErrorRes walletCommonErrorRes) {
            String name;
            PBNetworkResponse networkResponse;
            String tag = CJRFetchUserDetailsManager.INSTANCE.getTAG();
            new MY3jR();
            Method enclosingMethod = MY3jR.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(tag, name, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null, SDKConstants.API_ERROR, HawkEyeFlowType.KYC_CACHE.getType(), String.valueOf((walletCommonErrorRes == null || (networkResponse = walletCommonErrorRes.getNetworkResponse()) == null) ? null : Integer.valueOf(networkResponse.statusCode))), "callFetchUserDetailsAPI onError() method error: " + (walletCommonErrorRes != null ? walletCommonErrorRes.getMessage() : null), walletCommonErrorRes != null ? walletCommonErrorRes.getUrl() : null);
            FetchUserDetailsListener fetchUserDetailsListener = this.eszJ2B0a;
            if (fetchUserDetailsListener != null) {
                fetchUserDetailsListener.onError(walletCommonErrorRes);
            }
        }

        @Override // com.paytmbank.walletnew.KDQvsU
        public void onSuccess(CJRUserDetailsResponse cJRUserDetailsResponse) {
            String userState;
            String name;
            String name2;
            if (cJRUserDetailsResponse != null) {
                CJRUserDetailsResponse.Response response = cJRUserDetailsResponse.getResponse();
                if (response == null || (userState = response.getUserState()) == null) {
                    userState = "";
                }
                if (userState.length() == 0) {
                    FetchUserDetailsListener fetchUserDetailsListener = this.eszJ2B0a;
                    if (fetchUserDetailsListener != null) {
                        fetchUserDetailsListener.onSuccess(null);
                    }
                    String tag = CJRFetchUserDetailsManager.INSTANCE.getTAG();
                    new C1299AAnYcst();
                    Method enclosingMethod = C1299AAnYcst.class.getEnclosingMethod();
                    String str = (enclosingMethod == null || (name2 = enclosingMethod.getName()) == null) ? "" : name2;
                    StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
                    HawkEyeFlowName hawkEyeFlowName = new HawkEyeFlowName(tag, str, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null, tqdchUKWAvwgVj.lRcKzAFiWnNtf, HawkEyeFlowType.KYC_CACHE.getType(), HawkEyeErrorCode.VALUE_MISSING.getErrorCode());
                    CJRUserDetailsResponse.Response response2 = cJRUserDetailsResponse.getResponse();
                    String userState2 = response2 != null ? response2.getUserState() : null;
                    HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, hawkEyeFlowName, "callFetchUserDetailsAPI onSuccess, but not caching because userState: " + userState2 + " is EMPTY, statusCode: " + cJRUserDetailsResponse.getStatusCode(), "");
                    return;
                }
                CJRFetchUserDetailsManager.userDetailsResponse = cJRUserDetailsResponse;
                try {
                    AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
                    aZpXlk8.zPJpxWz(this.aXYSYCVY, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_CACHE_RESPONSE, cJRUserDetailsResponse.getResponseRaw(), true);
                    Context context = this.aXYSYCVY;
                    aZpXlk8.zPJpxWz(context, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_CACHE_CUSTOMER_ID, Lx1jI.mdZSo(context), true);
                    aZpXlk8.rjljd6i(this.aXYSYCVY, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_LAST_CACHE_TIMESTAMP, System.currentTimeMillis(), true);
                } catch (Exception e10) {
                    String tag2 = CJRFetchUserDetailsManager.INSTANCE.getTAG();
                    new RFQ3AA8();
                    Method enclosingMethod2 = RFQ3AA8.class.getEnclosingMethod();
                    if (enclosingMethod2 == null || (name = enclosingMethod2.getName()) == null) {
                        name = "";
                    }
                    StackTraceElement stackTraceElement2 = new Throwable().getStackTrace()[0];
                    HawkEyeFlowName hawkEyeFlowName2 = new HawkEyeFlowName(tag2, name, stackTraceElement2 != null ? Integer.valueOf(stackTraceElement2.getLineNumber()).toString() : null, SDKConstants.API_ERROR, HawkEyeFlowType.KYC_CACHE.getType(), HawkEyeErrorCode.PARSING_FAILED.getErrorCode());
                    e10.printStackTrace();
                    HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, hawkEyeFlowName2, "callFetchUserDetailsAPI onSuccess JSON Parsing to String error: " + Unit.INSTANCE, "");
                }
                FetchUserDetailsListener fetchUserDetailsListener2 = this.eszJ2B0a;
                if (fetchUserDetailsListener2 != null) {
                    fetchUserDetailsListener2.onSuccess(cJRUserDetailsResponse);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/CJRFetchUserDetailsManager$FetchUserDetailsListener;", "", "onSuccess", "", "response", "Lcom/paytmbank/walletnew/walletlanding/model/CJRUserDetailsResponse;", "onError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytmbank/walletnew/walletlanding/model/WalletCommonErrorRes;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface FetchUserDetailsListener {
        void onError(WalletCommonErrorRes error);

        void onSuccess(CJRUserDetailsResponse response);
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
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[FetchUserDetailsIntent.values().length];
            try {
                iArr[FetchUserDetailsIntent.APP_LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FetchUserDetailsIntent.LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FetchUserDetailsIntent.LOGOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FetchUserDetailsIntent.DATA_MISMATCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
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
    public static final class W7Cnq5 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/paytmbank/walletnew/utilitycommon/CJRFetchUserDetailsManager$k", "Lcom/google/gson/reflect/TypeToken;", "Lcom/paytmbank/walletnew/walletlanding/model/CJRUserDetailsResponse;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k extends TypeToken<CJRUserDetailsResponse> {
    }

    private CJRFetchUserDetailsManager() {
    }

    private final void callFetchUserDetailsAPI(Context context, FetchUserDetailsListener listener, boolean isFromExternal) {
        DAtbxK2 dAtbxK2 = DAtbxK2.eszJ2B0a;
        AAnYcst aAnYcst = new AAnYcst(listener, context);
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        dAtbxK2.eszJ2B0a(aAnYcst, TAG2, isFromExternal);
    }

    public static /* synthetic */ void callFetchUserDetailsAPI$default(CJRFetchUserDetailsManager cJRFetchUserDetailsManager, Context context, FetchUserDetailsListener fetchUserDetailsListener, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            fetchUserDetailsListener = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        cJRFetchUserDetailsManager.callFetchUserDetailsAPI(context, fetchUserDetailsListener, z10);
    }

    private final void clearCachedUserDetails() {
        userDetailsResponse = null;
        Context applicationContext = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext();
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        aZpXlk8.zPJpxWz(applicationContext, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_CACHE_RESPONSE, "", true);
        aZpXlk8.zPJpxWz(applicationContext, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_CACHE_CUSTOMER_ID, "", true);
        aZpXlk8.rjljd6i(applicationContext, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_LAST_CACHE_TIMESTAMP, 0L, true);
    }

    private final void deleteCachedUserDetails(String currentUserId, String cachedUserId, String functionName, String lineNumber) {
        userDetailsResponse = null;
        Context applicationContext = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext();
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        aZpXlk8.ivfTYNl(applicationContext, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_CACHE_RESPONSE, true);
        aZpXlk8.ivfTYNl(applicationContext, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_CACHE_CUSTOMER_ID, true);
        aZpXlk8.ivfTYNl(applicationContext, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_LAST_CACHE_TIMESTAMP, true);
        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(TAG, functionName == null ? "" : functionName, lineNumber, "LOCAL_ERROR", HawkEyeFlowType.KYC_CACHE.getType(), null, 32, null), "Customer Id's mismatched while fetching data from cache cachedUserId: " + cachedUserId + " & currentUserId: " + currentUserId, "");
    }

    @JvmStatic
    public static final void fetchUserDetailsAndCache(FetchUserDetailsIntent tag, FetchUserDetailsListener listener, boolean isFromExternal) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Context applicationContext = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext();
        if ((!TextUtils.isEmpty(Lx1jI.mdZSo(applicationContext)) || tag == FetchUserDetailsIntent.LOGOUT) && isDynamicBannerFeatureEnabled()) {
            int i10 = MY3jR.eszJ2B0a[tag.ordinal()];
            if (i10 == 1) {
                INSTANCE.fetchUserDetailsAndReCache(applicationContext, listener, isFromExternal);
                return;
            }
            if (i10 == 2) {
                INSTANCE.fetchUserDetailsAndReCache(applicationContext, listener, isFromExternal);
            } else if (i10 == 3) {
                INSTANCE.clearCachedUserDetails();
            } else {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                fetchUserDetailsAndReCache$default(INSTANCE, applicationContext, listener, false, 4, null);
            }
        }
    }

    public static /* synthetic */ void fetchUserDetailsAndCache$default(FetchUserDetailsIntent fetchUserDetailsIntent, FetchUserDetailsListener fetchUserDetailsListener, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            fetchUserDetailsListener = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        fetchUserDetailsAndCache(fetchUserDetailsIntent, fetchUserDetailsListener, z10);
    }

    private final synchronized void fetchUserDetailsAndReCache(Context context, FetchUserDetailsListener listener, boolean isFromExternal) {
        if (System.currentTimeMillis() - AZpXlk8.eszJ2B0a.eLbhX59K(context, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_LAST_CACHE_TIMESTAMP, -1L, true) > AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_FETCH_USER_DETAILS_NEXT_CALL_TIME_GAP, 2) * 60000) {
            clearCachedUserDetails();
            callFetchUserDetailsAPI(context, listener, isFromExternal);
        }
    }

    public static /* synthetic */ void fetchUserDetailsAndReCache$default(CJRFetchUserDetailsManager cJRFetchUserDetailsManager, Context context, FetchUserDetailsListener fetchUserDetailsListener, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            fetchUserDetailsListener = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        cJRFetchUserDetailsManager.fetchUserDetailsAndReCache(context, fetchUserDetailsListener, z10);
    }

    @JvmStatic
    public static final CJRUserDetailsResponse fetchUserDetailsFromCache() {
        String name;
        Context applicationContext = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext();
        String strMdZSo = Lx1jI.mdZSo(applicationContext);
        if (strMdZSo == null) {
            strMdZSo = "";
        }
        String strZDWsfFRp = AZpXlk8.eszJ2B0a.zDWsfFRp(applicationContext, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_CACHE_CUSTOMER_ID, "", true);
        if (strMdZSo.length() <= 0 || !Intrinsics.areEqual(strMdZSo, strZDWsfFRp)) {
            CJRFetchUserDetailsManager cJRFetchUserDetailsManager = INSTANCE;
            new N1vNRFSd();
            Method enclosingMethod = N1vNRFSd.class.getEnclosingMethod();
            String name2 = enclosingMethod != null ? enclosingMethod.getName() : null;
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            cJRFetchUserDetailsManager.deleteCachedUserDetails(strMdZSo, strZDWsfFRp, name2, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null);
        } else {
            CJRUserDetailsResponse cJRUserDetailsResponse = userDetailsResponse;
            if (cJRUserDetailsResponse != null) {
                return cJRUserDetailsResponse;
            }
            CJRFetchUserDetailsManager cJRFetchUserDetailsManager2 = INSTANCE;
            new LNd998w();
            Method enclosingMethod2 = LNd998w.class.getEnclosingMethod();
            String name3 = enclosingMethod2 != null ? enclosingMethod2.getName() : null;
            StackTraceElement stackTraceElement2 = new Throwable().getStackTrace()[0];
            CJRUserDetailsResponse cachedUserDetailsResponse = cJRFetchUserDetailsManager2.getCachedUserDetailsResponse(name3, stackTraceElement2 != null ? Integer.valueOf(stackTraceElement2.getLineNumber()).toString() : null);
            if (cachedUserDetailsResponse != null) {
                return cachedUserDetailsResponse;
            }
            String str = TAG;
            new RFQ3AA8();
            Method enclosingMethod3 = RFQ3AA8.class.getEnclosingMethod();
            String str2 = (enclosingMethod3 == null || (name = enclosingMethod3.getName()) == null) ? "" : name;
            StackTraceElement stackTraceElement3 = new Throwable().getStackTrace()[0];
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, str2, stackTraceElement3 != null ? Integer.valueOf(stackTraceElement3.getLineNumber()).toString() : null, "LOCAL_ERROR", HawkEyeFlowType.KYC_CACHE.getType(), HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode()), "Response null or empty from cache", "");
        }
        CJRFetchUserDetailsManager cJRFetchUserDetailsManager3 = INSTANCE;
        new XbU7b();
        Method enclosingMethod4 = XbU7b.class.getEnclosingMethod();
        String name4 = enclosingMethod4 != null ? enclosingMethod4.getName() : null;
        StackTraceElement stackTraceElement4 = new Throwable().getStackTrace()[0];
        cJRFetchUserDetailsManager3.sendSilentHawkEyeIfCurrentUserIdIsEmpty(strMdZSo, name4, stackTraceElement4 != null ? Integer.valueOf(stackTraceElement4.getLineNumber()).toString() : null);
        return null;
    }

    @JvmStatic
    public static final Object fetchUserDetailsFromCacheRaw() {
        String name;
        HashMap<String, Object> rawResponseMap;
        Context applicationContext = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext();
        String strMdZSo = Lx1jI.mdZSo(applicationContext);
        if (strMdZSo == null) {
            strMdZSo = "";
        }
        String strZDWsfFRp = AZpXlk8.eszJ2B0a.zDWsfFRp(applicationContext, CJRWalletConstants.AM_FETCH_USER_DETAILS_API_CACHE_CUSTOMER_ID, "", true);
        if (strMdZSo.length() <= 0 || !Intrinsics.areEqual(strMdZSo, strZDWsfFRp)) {
            CJRFetchUserDetailsManager cJRFetchUserDetailsManager = INSTANCE;
            new HicDZW();
            Method enclosingMethod = HicDZW.class.getEnclosingMethod();
            String name2 = enclosingMethod != null ? enclosingMethod.getName() : null;
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            cJRFetchUserDetailsManager.deleteCachedUserDetails(strMdZSo, strZDWsfFRp, name2, stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()).toString() : null);
        } else {
            CJRUserDetailsResponse cJRUserDetailsResponse = userDetailsResponse;
            if (cJRUserDetailsResponse != null) {
                return cJRUserDetailsResponse.getRawResponseMap();
            }
            CJRFetchUserDetailsManager cJRFetchUserDetailsManager2 = INSTANCE;
            new GU39Hcg();
            Method enclosingMethod2 = GU39Hcg.class.getEnclosingMethod();
            String name3 = enclosingMethod2 != null ? enclosingMethod2.getName() : null;
            StackTraceElement stackTraceElement2 = new Throwable().getStackTrace()[0];
            CJRUserDetailsResponse cachedUserDetailsResponse = cJRFetchUserDetailsManager2.getCachedUserDetailsResponse(name3, stackTraceElement2 != null ? Integer.valueOf(stackTraceElement2.getLineNumber()).toString() : null);
            if (cachedUserDetailsResponse != null && (rawResponseMap = cachedUserDetailsResponse.getRawResponseMap()) != null) {
                return rawResponseMap;
            }
            String str = TAG;
            new W7Cnq5();
            Method enclosingMethod3 = W7Cnq5.class.getEnclosingMethod();
            String str2 = (enclosingMethod3 == null || (name = enclosingMethod3.getName()) == null) ? "" : name;
            StackTraceElement stackTraceElement3 = new Throwable().getStackTrace()[0];
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, str2, stackTraceElement3 != null ? Integer.valueOf(stackTraceElement3.getLineNumber()).toString() : null, "LOCAL_ERROR", HawkEyeFlowType.KYC_CACHE.getType(), HawkEyeErrorCode.CACHE_DATA_MISSING.getErrorCode()), "Raw response null or empty from cache", "");
        }
        CJRFetchUserDetailsManager cJRFetchUserDetailsManager3 = INSTANCE;
        new JQAVH();
        Method enclosingMethod4 = JQAVH.class.getEnclosingMethod();
        String name4 = enclosingMethod4 != null ? enclosingMethod4.getName() : null;
        StackTraceElement stackTraceElement4 = new Throwable().getStackTrace()[0];
        cJRFetchUserDetailsManager3.sendSilentHawkEyeIfCurrentUserIdIsEmpty(strMdZSo, name4, stackTraceElement4 != null ? Integer.valueOf(stackTraceElement4.getLineNumber()).toString() : null);
        return null;
    }

    private final CJRUserDetailsResponse getCachedUserDetailsResponse(String functionName, String lineNumber) {
        String strZDWsfFRp = AZpXlk8.eszJ2B0a.zDWsfFRp(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext(), CJRWalletConstants.AM_FETCH_USER_DETAILS_API_CACHE_RESPONSE, "", true);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        if (strZDWsfFRp.length() == 0) {
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(TAG, functionName == null ? "" : functionName, lineNumber, "LOG_DATA", "WALLET_LANDING", "NO_KYC_CACHE"), "Cached response coming null, while fetching from saved storage", "");
            return null;
        }
        try {
            CJRUserDetailsResponse cJRUserDetailsResponse = (CJRUserDetailsResponse) new Gson().fromJson(strZDWsfFRp, new k().getType());
            userDetailsResponse = cJRUserDetailsResponse;
            if (cJRUserDetailsResponse != null) {
                cJRUserDetailsResponse.setRawResponseMap(strZDWsfFRp);
            }
            return userDetailsResponse;
        } catch (Exception e10) {
            String str = TAG;
            if (functionName == null) {
                functionName = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, functionName, lineNumber, "LOCAL_ERROR", HawkEyeFlowType.KYC_CACHE.getType(), HawkEyeErrorCode.PARSING_FAILED.getErrorCode()), "Parsing error from cache: " + e10.getMessage(), "");
            return null;
        }
    }

    @JvmStatic
    public static final boolean isDynamicBannerFeatureEnabled() {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String strANB31q = Lx1jI.aNB31q(companion.getAddMoneyListener().getApplicationContext());
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        Intrinsics.checkNotNull(strANB31q);
        String stringfromGTM = addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.AM_IS_DYNAMIC_BANNER_FEATURE_ENABLED_VERSION, strANB31q);
        return stringfromGTM.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }

    private final void sendSilentHawkEyeIfCurrentUserIdIsEmpty(String currentUserId, String functionName, String lineNumber) {
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext();
        if (currentUserId.length() == 0) {
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(TAG, functionName == null ? "" : functionName, lineNumber, "LOCAL_ERROR", HawkEyeFlowType.KYC_CACHE.getType(), null, 32, null), "Current Customer Id's is Empty", "");
        }
    }

    public final String getTAG() {
        return TAG;
    }
}
