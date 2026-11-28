package p499qa;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ItX6BnZf {
    public static final char aXYSYCVY(char c10) {
        if ('A' > c10 || c10 >= '[') {
            return (c10 < 0 || c10 >= 128) ? Character.toLowerCase(c10) : c10;
        }
        return (char) (c10 + ' ');
    }

    public static final String eLbhX59K(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            char cCharAt = str.charAt(i10);
            if (aXYSYCVY(cCharAt) != cCharAt) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append((CharSequence) str, 0, i10);
        int lastIndex = StringsKt.getLastIndex(str);
        if (i10 <= lastIndex) {
            while (true) {
                sb2.append(aXYSYCVY(str.charAt(i10)));
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return sb2.toString();
    }

    public static final Lx1jI eszJ2B0a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Lx1jI(str);
    }
}
