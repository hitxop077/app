package com.paytmbank.commontools.appmanager;

import Y7.ECK8f;
import Y7.QChIE25g;
import Y7.RNKsLmd;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import com.paytmbank.commontools.utils.BankModulesInitChecksResponse;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\u001d\u0010 \u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/paytmbank/commontools/appmanager/BankAppManager;", "", "<init>", "()V", "", "key", "", "checkForFallbackScenario", "(Ljava/lang/String;)Z", "default", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getBoolean", "(Ljava/lang/String;Z)Z", "", "getInteger", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;J)J", "Lcom/paytmbank/commontools/utils/BankModulesInitChecksResponse;", "response", "", "checkAndRefreshData$commontools_release", "(Lcom/paytmbank/commontools/utils/BankModulesInitChecksResponse;)V", "checkAndRefreshData", "logOutClear", "LY7/ECK8f;", "rawInstance$delegate", "Lkotlin/Lazy;", "getRawInstance", "()LY7/ECK8f;", "rawInstance", "Companion", "MY3jR", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankAppManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "BankAppManager";
    private static final Lazy<BankAppManager> bankAppManagerInstance$delegate = LazyKt.lazy(new Function0() { // from class: Z7.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BankAppManager.bankAppManagerInstance_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: rawInstance$delegate, reason: from kotlin metadata */
    private final Lazy rawInstance = LazyKt.lazy(new Function0() { // from class: Z7.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BankAppManager.rawInstance_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: com.paytmbank.commontools.appmanager.BankAppManager$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BankAppManager aXYSYCVY() {
            return eszJ2B0a();
        }

        public final BankAppManager eszJ2B0a() {
            return (BankAppManager) BankAppManager.bankAppManagerInstance$delegate.getValue();
        }

        public Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BankAppManager bankAppManagerInstance_delegate$lambda$1() {
        return new BankAppManager();
    }

    private final boolean checkForFallbackScenario(String key) {
        String stringFromGTM;
        BankAppManagerDataProvider bankAppManagerDataProvider;
        if (!Intrinsics.areEqual(key, "bankAppManagerAvoidKeyList") && MY3jR.eszJ2B0a().contains(key)) {
            return false;
        }
        RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
        if (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null || (stringFromGTM = bankAppManagerDataProvider.getStringFromGTM("bankAppManagerFeatureStatus", "FEATURE_FALLBACK")) == null) {
            stringFromGTM = "FEATURE_FALLBACK";
        }
        PBLogs pBLogs = PBLogs.INSTANCE;
        String str = TAG;
        RNKsLmd rNKsLmd2 = RNKsLmd.aXYSYCVY;
        pBLogs.d(str, "checkForFallbackScenario for key: " + key + " & status: " + stringFromGTM + " :: BankAppManagerDataProvider = " + ((rNKsLmd2 != null ? rNKsLmd2.eszJ2B0a : null) == null));
        int iHashCode = stringFromGTM.hashCode();
        if (iHashCode == -1867328756) {
            stringFromGTM.equals("FEATURE_ENABLE");
            return true;
        }
        if (iHashCode != -87551445) {
            if (iHashCode == 1228285535 && stringFromGTM.equals("FEATURE_DISABLE")) {
                return false;
            }
        } else if (stringFromGTM.equals("FEATURE_FALLBACK")) {
            ECK8f rawInstance = getRawInstance();
            if (rawInstance != null) {
                return rawInstance.q1ORKN(key);
            }
            return false;
        }
        return true;
    }

    public static /* synthetic */ boolean getBoolean$default(BankAppManager bankAppManager, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return bankAppManager.getBoolean(str, z10);
    }

    @JvmStatic
    public static final BankAppManager getInstance() {
        return INSTANCE.aXYSYCVY();
    }

    public static /* synthetic */ int getInteger$default(BankAppManager bankAppManager, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        return bankAppManager.getInteger(str, i10);
    }

    public static /* synthetic */ long getLong$default(BankAppManager bankAppManager, String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return bankAppManager.getLong(str, j10);
    }

    private final ECK8f getRawInstance() {
        return (ECK8f) this.rawInstance.getValue();
    }

    public static /* synthetic */ String getString$default(BankAppManager bankAppManager, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        return bankAppManager.getString(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ECK8f rawInstance_delegate$lambda$0() {
        PBLogs.INSTANCE.d(TAG, "BankAppManager rawInstance init");
        return (ECK8f) ECK8f.zDWsfFRp.getValue();
    }

    public final void checkAndRefreshData$commontools_release(BankModulesInitChecksResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ECK8f rawInstance = getRawInstance();
        if (rawInstance != null) {
            rawInstance.oZ7qYn(response);
        }
    }

    public final boolean getBoolean(String key, boolean z10) {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Intrinsics.checkNotNullParameter(key, "key");
        if (checkForFallbackScenario(key)) {
            ECK8f rawInstance = getRawInstance();
            if (rawInstance != null) {
                return rawInstance.zPJpxWz(key, z10);
            }
        } else {
            RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
            if (rNKsLmd != null && (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) != null) {
                return bankAppManagerDataProvider.getBooleanFromGTM(key, z10);
            }
        }
        return z10;
    }

    public final int getInteger(String key, int i10) {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Intrinsics.checkNotNullParameter(key, "key");
        if (checkForFallbackScenario(key)) {
            ECK8f rawInstance = getRawInstance();
            if (rawInstance != null) {
                return rawInstance.eszJ2B0a(key, i10);
            }
        } else {
            RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
            if (rNKsLmd != null && (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) != null) {
                return bankAppManagerDataProvider.getIntFromGTM(key, i10);
            }
        }
        return i10;
    }

    public final long getLong(String key, long j10) {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Intrinsics.checkNotNullParameter(key, "key");
        if (checkForFallbackScenario(key)) {
            ECK8f rawInstance = getRawInstance();
            if (rawInstance != null) {
                return rawInstance.aXYSYCVY(key, j10);
            }
        } else {
            RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
            if (rNKsLmd != null && (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) != null) {
                return bankAppManagerDataProvider.getLongFromGTM(key, j10);
            }
        }
        return j10;
    }

    public final String getString(String key, String str) {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        String stringFromGTM;
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        if (checkForFallbackScenario(key)) {
            ECK8f rawInstance = getRawInstance();
            if (rawInstance != null && (strELbhX59K = rawInstance.eLbhX59K(key, str)) != null) {
                return strELbhX59K;
            }
        } else {
            RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
            if (rNKsLmd != null && (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) != null && (stringFromGTM = bankAppManagerDataProvider.getStringFromGTM(key, str)) != null) {
                return stringFromGTM;
            }
        }
        return str;
    }

    public final void logOutClear() {
        QChIE25g.eszJ2B0a("Clearing local pref data on logout", null, null, null, null, 62);
        BankSharedPrefUtil.INSTANCE.clearSharedPref$commontools_release();
    }
}
