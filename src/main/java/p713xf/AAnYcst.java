package p713xf;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final int eszJ2B0a = 0;

    public final boolean aXYSYCVY(GU39Hcg gU39Hcg) {
        return RFQ3AA8.eszJ2B0a.contains(gU39Hcg);
    }

    public final boolean eLbhX59K(String str) {
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null || string.length() == 0) {
            return false;
        }
        return !StringsKt.equals(string, "0000", true);
    }

    public final HicDZW eszJ2B0a(GU39Hcg flowType, String str, String str2, String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return (aXYSYCVY(flowType) || eLbhX59K(str) || ivfTYNl(str2) || zDWsfFRp(str3) || z10) ? HicDZW.P2M : HicDZW.P2P;
    }

    public final boolean ivfTYNl(String str) {
        String strOsx7Pl0E = osx7Pl0E(str);
        if (strOsx7Pl0E == null) {
            return false;
        }
        return RFQ3AA8.aXYSYCVY.contains(strOsx7Pl0E);
    }

    public final String osx7Pl0E(String str) {
        String string;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            String upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (upperCase != null && upperCase.length() > 0) {
                return upperCase;
            }
        }
        return null;
    }

    public final boolean zDWsfFRp(String str) {
        String strOsx7Pl0E = osx7Pl0E(str);
        if (strOsx7Pl0E == null) {
            return false;
        }
        return RFQ3AA8.eLbhX59K.contains(strOsx7Pl0E);
    }
}
