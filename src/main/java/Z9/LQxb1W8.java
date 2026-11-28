package Z9;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LQxb1W8 {
    public static final kotlinx.coroutines.QLaNltKD eszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()).plus(new ZT9LCB5(kotlinx.coroutines.QChIE25g.mK94T)));

    public static void aXYSYCVY(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(eszJ2B0a, null, null, new FLPyF60W(rule, null), 3, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static NUIvmoc eszJ2B0a(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (StringsKt.isBlank(raw)) {
            return new NUIvmoc(0, "", "", "", false);
        }
        String str = "";
        String str2 = str;
        String str3 = str2;
        int iIntValue = 0;
        boolean zAreEqual = false;
        for (String str4 : StringsKt.lineSequence(raw)) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str4, '=', 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0) {
                String strSubstring = str4.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = str4.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                switch (strSubstring.hashCode()) {
                    case -232218093:
                        if (strSubstring.equals("matched_paths")) {
                            str2 = strSubstring2;
                        }
                        break;
                    case 97621890:
                        if (strSubstring.equals("found")) {
                            zAreEqual = Intrinsics.areEqual(strSubstring2, "true");
                        }
                        break;
                    case 351608024:
                        if (strSubstring.equals("version")) {
                            str3 = strSubstring2;
                        }
                        break;
                    case 1972790805:
                        if (strSubstring.equals("match_count")) {
                            Integer intOrNull = StringsKt.toIntOrNull(strSubstring2);
                            iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                        }
                        break;
                    case 2070815741:
                        if (strSubstring.equals("matched_sigs")) {
                            str = strSubstring2;
                        }
                        break;
                }
            }
        }
        return new NUIvmoc(iIntValue, str, str2, str3, zAreEqual);
    }
}
