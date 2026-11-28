package net.one97.paytm.pluginupi.common.utils;

import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class BgOcqi {
    public static final BgOcqi eszJ2B0a = new BgOcqi();

    public static final CharSequence zDWsfFRp(Pair it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getFirst() + p497q7.SFMiYa.EQUAL_TO + it2.getSecond();
    }

    public final void aXYSYCVY(String tag, String message, Throwable th2, Pair... pairs) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        String strELbhX59K = eLbhX59K(message, pairs);
        if (th2 != null) {
            O0DWnU.eLbhX59K(tag, strELbhX59K, th2);
        } else {
            O0DWnU.aXYSYCVY(tag, strELbhX59K);
        }
    }

    public final String eLbhX59K(String str, Pair[] pairArr) {
        if (pairArr.length == 0) {
            return str;
        }
        return str + " | " + ArraysKt.joinToString$default(pairArr, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: net.one97.paytm.pluginupi.common.utils.CWlPQz9u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BgOcqi.zDWsfFRp((Pair) obj);
            }
        }, 30, (Object) null);
    }
}
