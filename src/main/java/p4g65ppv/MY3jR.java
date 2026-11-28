package p4g65ppv;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final int aXYSYCVY;
    public static final int eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final int ivfTYNl;
    public static final int zDWsfFRp;

    /* JADX INFO: renamed from: p4g65ppv.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2158MY3jR {
        public static final C2158MY3jR eszJ2B0a = new C2158MY3jR();

        private C2158MY3jR() {
        }

        public final int eszJ2B0a(int i10) {
            return SdkExtensions.getExtensionVersion(i10);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        aXYSYCVY = i10 >= 30 ? C2158MY3jR.eszJ2B0a.eszJ2B0a(30) : 0;
        eLbhX59K = i10 >= 30 ? C2158MY3jR.eszJ2B0a.eszJ2B0a(31) : 0;
        zDWsfFRp = i10 >= 30 ? C2158MY3jR.eszJ2B0a.eszJ2B0a(33) : 0;
        ivfTYNl = i10 >= 30 ? C2158MY3jR.eszJ2B0a.eszJ2B0a(1000000) : 0;
    }

    private MY3jR() {
    }

    public static final Integer aXYSYCVY(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return Intrinsics.areEqual(upperCase, "BAKLAVA") ? 0 : null;
    }

    @JvmStatic
    public static final boolean eszJ2B0a(String codename, String buildCodename) {
        Intrinsics.checkNotNullParameter(codename, "codename");
        Intrinsics.checkNotNullParameter(buildCodename, "buildCodename");
        if (Intrinsics.areEqual("REL", buildCodename)) {
            return false;
        }
        Integer numAXYSYCVY = aXYSYCVY(buildCodename);
        Integer numAXYSYCVY2 = aXYSYCVY(codename);
        if (numAXYSYCVY != null && numAXYSYCVY2 != null) {
            return numAXYSYCVY.intValue() >= numAXYSYCVY2.intValue();
        }
        if (numAXYSYCVY != null || numAXYSYCVY2 != null) {
            return numAXYSYCVY != null;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String upperCase2 = codename.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    @Deprecated(message = "Android S is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 31`.", replaceWith = @ReplaceWith(expression = "android.os.Build.VERSION.SDK_INT >= 31", imports = {}))
    @JvmStatic
    public static final boolean eLbhX59K() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return true;
        }
        if (i10 < 30) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        Intrinsics.checkNotNullExpressionValue(str, qYkcJkCHDCbfS.rQzC);
        return eszJ2B0a("S", str);
    }
}
