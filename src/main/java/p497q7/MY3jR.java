package p497q7;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final String aXYSYCVY;
    public static final CJRCommonNetworkCall.VerticalId eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final int ivfTYNl;
    public static Integer zDWsfFRp;

    /* JADX INFO: renamed from: q7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public enum EnumC2203MY3jR {
        UNKNOWN_SOURCE(0),
        PLAY_STORE(1),
        SAMSUNG(2),
        OPPO(3),
        VIVO(4),
        XIAOMI(5),
        HUAWEI(6);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int store;

        EnumC2203MY3jR(int i10) {
            this.store = i10;
        }

        public static EnumEntries<EnumC2203MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final int getStore() {
            return this.store;
        }

        /* synthetic */ EnumC2203MY3jR(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i10);
        }
    }

    static {
        String simpleName = MY3jR.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        aXYSYCVY = simpleName;
        eLbhX59K = CJRCommonNetworkCall.VerticalId.HOME;
        ivfTYNl = 8;
    }

    public final int aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = zDWsfFRp;
        if (num != null) {
            return num.intValue();
        }
        int iZDWsfFRp = zDWsfFRp(eLbhX59K(context));
        zDWsfFRp = Integer.valueOf(iZDWsfFRp);
        return iZDWsfFRp;
    }

    public final String eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (Build.VERSION.SDK_INT < 30) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                return installerPackageName == null ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : installerPackageName;
            }
            InstallSourceInfo installSourceInfo = context.getPackageManager().getInstallSourceInfo(context.getPackageName());
            Intrinsics.checkNotNullExpressionValue(installSourceInfo, "getInstallSourceInfo(...)");
            String installingPackageName = installSourceInfo.getInstallingPackageName();
            return installingPackageName == null ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : installingPackageName;
        } catch (Throwable th2) {
            th2.getMessage();
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
    }

    public final long eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).firstInstallTime;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1L;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int zDWsfFRp(String str) {
        switch (str.hashCode()) {
            case -1637701853:
                if (str.equals("com.huawei.appmarket")) {
                    return EnumC2203MY3jR.HUAWEI.getStore();
                }
                break;
            case -1225090538:
                if (str.equals("com.sec.android.app.samsungapps")) {
                    return EnumC2203MY3jR.SAMSUNG.getStore();
                }
                break;
            case -1186720938:
                if (str.equals("com.heytap.market")) {
                    return EnumC2203MY3jR.OPPO.getStore();
                }
                break;
            case -1046965711:
                if (str.equals(SFConstants.COM_ANDROID_VENDING)) {
                    return EnumC2203MY3jR.PLAY_STORE.getStore();
                }
                break;
            case 421787184:
                if (str.equals("com.xiaomi.mipicks")) {
                    return EnumC2203MY3jR.XIAOMI.getStore();
                }
                break;
            case 1757178037:
                if (str.equals("com.vivo.appstore")) {
                    return EnumC2203MY3jR.VIVO.getStore();
                }
                break;
        }
        return EnumC2203MY3jR.UNKNOWN_SOURCE.getStore();
    }
}
