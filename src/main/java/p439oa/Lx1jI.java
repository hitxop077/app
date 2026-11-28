package p439oa;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Lx1jI {
    public static final int eszJ2B0a(LNd998w text, int i10, int i11) {
        Intrinsics.checkNotNullParameter(text, "text");
        while (i10 < i11) {
            char cCharAt = text.charAt(i10);
            if (!CharsKt.isWhitespace(cCharAt) && cCharAt != '\t') {
                break;
            }
            i10++;
        }
        return i10;
    }
}
