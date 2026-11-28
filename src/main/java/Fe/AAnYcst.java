package Fe;

import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static final CharSequence ivfTYNl(Pair it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getFirst() + SFMiYa.EQUAL_TO + it2.getSecond();
    }

    public final void aXYSYCVY(String tag, String message, Pair... pairs) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        zDWsfFRp(message, pairs);
    }

    public final void dUI84(String tag, String message, Pair... pairs) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        zDWsfFRp(message, pairs);
    }

    public final void eLbhX59K(String tag, String message, Throwable th2, Pair... pairs) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        zDWsfFRp(message, pairs);
    }

    public final void osx7Pl0E(String tag, String message, Pair... pairs) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        zDWsfFRp(message, pairs);
    }

    public final String zDWsfFRp(String str, Pair[] pairArr) {
        if (pairArr.length == 0) {
            return str;
        }
        return str + " | " + ArraysKt.joinToString$default(pairArr, lLImZ.SHknMBkRJBP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: Fe.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AAnYcst.ivfTYNl((Pair) obj);
            }
        }, 30, (Object) null);
    }
}
