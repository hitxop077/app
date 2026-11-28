package org.npci.upi.security.pinactivitycomponent;

import java.security.PublicKey;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class OfflineNativeDefenderService {
    private static String alias;
    private static OfflineNativeDefenderService offlineNativeDefenderService;

    private OfflineNativeDefenderService() {
    }

    public static synchronized OfflineNativeDefenderService getInstance() {
        try {
            if (offlineNativeDefenderService == null) {
                offlineNativeDefenderService = new OfflineNativeDefenderService();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return offlineNativeDefenderService;
    }

    public static native void nEnableUPILITEX();

    private static native byte[] nOfflineSignWithKey(String str, String str2, boolean z10);

    private static native boolean nOfflineVerifyEcSignature(String str, String str2, PublicKey publicKey);

    public boolean enableProtector() {
        o000Oo0.OooO0O0("Enabling Offline Protector");
        if (!Oooo000.OooO0o0()) {
            o000Oo0.OooO0O0("Offline Protector Enabling Failed");
            return false;
        }
        nEnableUPILITEX();
        o000Oo0.OooO0O0("Offline Protector Enabled Successfully");
        return true;
    }

    public byte[] signWithKey(String str, String str2, boolean z10) {
        return nOfflineSignWithKey(str, str2, z10);
    }

    public boolean verifyEcSignature(String str, String str2, PublicKey publicKey) {
        return nOfflineVerifyEcSignature(str, str2, publicKey);
    }

    private OfflineNativeDefenderService(String str) {
        alias = str;
    }

    public static synchronized OfflineNativeDefenderService getInstance(String str) {
        try {
            if (offlineNativeDefenderService == null || !str.equals(alias)) {
                offlineNativeDefenderService = new OfflineNativeDefenderService(str);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return offlineNativeDefenderService;
    }
}
