package com.paytmbank.walletnew.utilitycommon;

import com.paytmbank.walletnew.walletlanding.model.FetchUserDetailsIntent;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007J\u0012\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0011\u001a\u00020\u000bH\u0007R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/CJRWalletManager;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "appLaunch", "", "listener", "Lcom/paytmbank/walletnew/utilitycommon/CJRFetchUserDetailsManager$FetchUserDetailsListener;", "isFromExternal", "", "userLogin", "userLogout", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRWalletManager {
    public static final CJRWalletManager INSTANCE = new CJRWalletManager();
    private static final String TAG = CJRWalletManager.class.getSimpleName();

    private CJRWalletManager() {
    }

    public static /* synthetic */ void appLaunch$default(CJRFetchUserDetailsManager.FetchUserDetailsListener fetchUserDetailsListener, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fetchUserDetailsListener = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        appLaunch(fetchUserDetailsListener, z10);
    }

    public static /* synthetic */ void userLogin$default(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        userLogin(z10);
    }

    @JvmStatic
    public static final void userLogout() {
        CJRFetchUserDetailsManager.fetchUserDetailsAndCache$default(FetchUserDetailsIntent.LOGOUT, null, false, 4, null);
    }

    public final String getTAG() {
        return TAG;
    }

    @JvmStatic
    public static final void appLaunch() {
        appLaunch$default(null, false, 3, null);
    }

    @JvmStatic
    public static final void userLogin() {
        userLogin$default(false, 1, null);
    }

    @JvmStatic
    public static final void appLaunch(CJRFetchUserDetailsManager.FetchUserDetailsListener fetchUserDetailsListener) {
        appLaunch$default(fetchUserDetailsListener, false, 2, null);
    }

    @JvmStatic
    public static final void userLogin(boolean isFromExternal) {
    }

    @JvmStatic
    public static final void appLaunch(CJRFetchUserDetailsManager.FetchUserDetailsListener listener, boolean isFromExternal) {
    }
}
