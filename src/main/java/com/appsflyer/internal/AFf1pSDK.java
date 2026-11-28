package com.appsflyer.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.ResponseNetwork;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1pSDK extends AFf1uSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventParameterName = 1760829264;
    private static int AFInAppEventType = 2059786070;
    private static byte[] AFKeystoreWrapper = {-102, 97, -125, 124, 108};
    private static short[] AFLogger = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f745d = 0;
    private static int registerClient = -1524191679;
    private static int unregisterClient = 1;
    private final AFc1pSDK copydefault;
    private final AFg1rSDK equals;
    private final String hashCode;
    private final AFc1gSDK toString;

    public AFf1pSDK(String str, AFc1bSDK aFc1bSDK) {
        super(new AFg1uSDK(), aFc1bSDK, str);
        this.copydefault = aFc1bSDK.getCurrencyIso4217Code();
        this.toString = aFc1bSDK.registerClient();
        this.hashCode = str;
        this.equals = aFc1bSDK.component4();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00be  */
    private static void a(int i10, byte b10, short s10, int i11, int i12, Object[] objArr) {
        boolean z10;
        AFk1kSDK aFk1kSDK = new AFk1kSDK();
        StringBuilder sb2 = new StringBuilder();
        int i13 = i11 + ((int) (((long) AFInAppEventParameterName) ^ 6918351348135370604L));
        int i14 = i13 == -1 ? 1 : 0;
        if (i14 != 0) {
            $11 = ($10 + 45) % 128;
            byte[] bArr = AFKeystoreWrapper;
            if (bArr != null) {
                int length = bArr.length;
                byte[] bArr2 = new byte[length];
                for (int i15 = 0; i15 < length; i15++) {
                    $10 = ($11 + 35) % 128;
                    bArr2[i15] = (byte) (((long) bArr[i15]) ^ 6918351348135370604L);
                }
                bArr = bArr2;
            }
            i13 = bArr != null ? (byte) (((byte) (((long) AFKeystoreWrapper[((int) (((long) registerClient) ^ 6918351348135370604L)) + i10]) ^ 6918351348135370604L)) + ((int) (((long) AFInAppEventParameterName) ^ 6918351348135370604L))) : (short) (((short) (((long) AFLogger[((int) (((long) registerClient) ^ 6918351348135370604L)) + i10]) ^ 6918351348135370604L)) + ((int) (((long) AFInAppEventParameterName) ^ 6918351348135370604L)));
        }
        if (i13 > 0) {
            aFk1kSDK.getCurrencyIso4217Code = ((i10 + i13) - 2) + ((int) (((long) registerClient) ^ 6918351348135370604L)) + i14;
            char c10 = (char) (i12 + ((int) (((long) AFInAppEventType) ^ 6918351348135370604L)));
            aFk1kSDK.getRevenue = c10;
            sb2.append(c10);
            aFk1kSDK.getMediationNetwork = aFk1kSDK.getRevenue;
            byte[] bArr3 = AFKeystoreWrapper;
            if (bArr3 != null) {
                int length2 = bArr3.length;
                byte[] bArr4 = new byte[length2];
                $11 = ($10 + 117) % 128;
                for (int i16 = 0; i16 < length2; i16++) {
                    bArr4[i16] = (byte) (((long) bArr3[i16]) ^ 6918351348135370604L);
                }
                bArr3 = bArr4;
            }
            if (bArr3 != null) {
                int i17 = $10 + 25;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            aFk1kSDK.AFAdRevenueData = 1;
            while (aFk1kSDK.AFAdRevenueData < i13) {
                if (z10) {
                    byte[] bArr5 = AFKeystoreWrapper;
                    int i18 = aFk1kSDK.getCurrencyIso4217Code;
                    aFk1kSDK.getCurrencyIso4217Code = i18 - 1;
                    aFk1kSDK.getRevenue = (char) (aFk1kSDK.getMediationNetwork + (((byte) (((byte) (((long) bArr5[i18]) ^ 6918351348135370604L)) + s10)) ^ b10));
                } else {
                    short[] sArr = AFLogger;
                    int i19 = aFk1kSDK.getCurrencyIso4217Code;
                    aFk1kSDK.getCurrencyIso4217Code = i19 - 1;
                    aFk1kSDK.getRevenue = (char) (aFk1kSDK.getMediationNetwork + (((short) (((short) (((long) sArr[i19]) ^ 6918351348135370604L)) + s10)) ^ b10));
                }
                sb2.append(aFk1kSDK.getRevenue);
                aFk1kSDK.getMediationNetwork = aFk1kSDK.getRevenue;
                aFk1kSDK.AFAdRevenueData++;
            }
        }
        objArr[0] = sb2.toString();
    }

    private void equals() {
        unregisterClient = (f745d + 41) % 128;
        ((AFf1uSDK) this).areAllFieldsValid.getCurrencyIso4217Code("sentRegisterRequestToAF", true);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        unregisterClient = (f745d + 9) % 128;
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i10, int i11, int i12) {
        int i13 = ~i11;
        int i14 = (i10 * 319) + (i11 * (-317)) + (((~((~i10) | i12)) | i13) * (-318));
        int i15 = ~(i13 | i12);
        int i16 = ~i12;
        return (i14 + ((i15 | (~((i16 | i10) | i11))) * 318)) + (((~((i10 | i11) | i12)) | (~((i13 | i16) | i10))) * 318) != 1 ? getMonetizationNetwork(objArr) : getMediationNetwork(objArr);
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFf1pSDK aFf1pSDK = (AFf1pSDK) objArr[0];
        PackageManager packageManager = (PackageManager) objArr[1];
        ApplicationInfo applicationInfo = aFf1pSDK.copydefault.n_().applicationInfo;
        if (applicationInfo == null) {
            int i10 = unregisterClient + 103;
            f745d = i10 % 128;
            if (i10 % 2 == 0) {
                return "";
            }
            throw null;
        }
        String string = packageManager.getApplicationLabel(applicationInfo).toString();
        int i11 = f745d + 73;
        unregisterClient = i11 % 128;
        if (i11 % 2 != 0) {
            return string;
        }
        throw null;
    }

    private String s_(PackageManager packageManager) {
        return (String) getMediationNetwork(new Object[]{this, packageManager}, -182789500, 182789500, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void AFAdRevenueData(AFh1jSDK aFh1jSDK) {
        int i10 = unregisterClient + 29;
        f745d = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void areAllFieldsValid(AFh1jSDK aFh1jSDK) {
        int i10 = unregisterClient + 23;
        f745d = i10 % 128;
        if (i10 % 2 != 0) {
            this.copydefault.component4();
            throw null;
        }
        String strComponent4 = this.copydefault.component4();
        if (strComponent4 != null) {
            aFh1jSDK.getMonetizationNetwork("advertiserId", strComponent4);
            unregisterClient = (f745d + 35) % 128;
        }
    }

    @Override // com.appsflyer.internal.AFf1uSDK, com.appsflyer.internal.AFe1eSDK
    public final boolean copydefault() {
        return ((Boolean) getMediationNetwork(new Object[]{this}, 222839034, -222839033, System.identityHashCode(this))).booleanValue();
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void getCurrencyIso4217Code(AFh1jSDK aFh1jSDK) {
        f745d = (unregisterClient + 53) % 128;
    }

    @Override // com.appsflyer.internal.AFe1eSDK, com.appsflyer.internal.AFe1lSDK
    public final void getRevenue() {
        f745d = (unregisterClient + 55) % 128;
        super.getRevenue();
        ResponseNetwork responseNetwork = ((AFe1eSDK) this).component3;
        if (responseNetwork != null && responseNetwork.isSuccessful()) {
            equals();
        }
        unregisterClient = (f745d + 49) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0100  */
    /* JADX WARN: Code duplicated, block: B:28:0x010f  */
    /* JADX WARN: Code duplicated, block: B:31:0x016c  */
    /* JADX WARN: Code duplicated, block: B:33:0x017a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0181  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (r11.getRevenue() != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        r13.getMonetizationNetwork("app_version_code", java.lang.Integer.toString(r12.copydefault.n_().versionCode));
        r13.getMonetizationNetwork("app_version_name", r12.copydefault.n_().versionName);
        r13.getMonetizationNetwork("app_name", (java.lang.String) getMediationNetwork(new java.lang.Object[]{r12, r2.getPackageManager()}, -182789500, 182789500, java.lang.System.identityHashCode(r12)));
        r13.getMonetizationNetwork("installDate", com.appsflyer.internal.AFa1uSDK.getMediationNetwork(new java.text.SimpleDateFormat("yyyy-MM-dd_HHmmssZ", java.util.Locale.US), r12.copydefault.n_().firstInstallTime));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008d, code lost:
    
        com.appsflyer.AFLogger.afErrorLog("Exception while collecting application version info.", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0185, code lost:
    
        com.appsflyer.AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0191, code lost:
    
        throw new java.lang.IllegalStateException("CustomerUserId not set, register is not sent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0199, code lost:
    
        throw new java.lang.IllegalStateException("Context is not provided, can't send register request");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r0 != null) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        r11 = r2;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if (r0 != null) goto L6;
     */
    @Override // com.appsflyer.internal.AFf1uSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void getMediationNetwork(com.appsflyer.internal.AFh1jSDK r13) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1pSDK.getMediationNetwork(com.appsflyer.internal.AFh1jSDK):void");
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void getMonetizationNetwork(AFh1jSDK aFh1jSDK) {
        unregisterClient = (f745d + 103) % 128;
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void getRevenue(AFh1jSDK aFh1jSDK) {
        int i10 = unregisterClient + 7;
        f745d = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        int i10 = (f745d + 35) % 128;
        unregisterClient = i10;
        int i11 = i10 + 69;
        f745d = i11 % 128;
        if (i11 % 2 == 0) {
            return Boolean.FALSE;
        }
        int i12 = 75 / 0;
        return Boolean.FALSE;
    }
}
