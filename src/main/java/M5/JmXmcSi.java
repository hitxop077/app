package M5;

import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JmXmcSi {
    public static final String aXYSYCVY(Map map, A5.MY3jR key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = (String) map.get(key);
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public static final String eLbhX59K(Map map, A5.RFQ3AA8 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = (String) map.get(key);
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public static String eszJ2B0a(final Map details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return (String) SequencesKt.firstOrNull(SequencesKt.mapNotNull(ArraysKt.asSequence(A5.MY3jR.values()), new Function1() { // from class: M5.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JmXmcSi.aXYSYCVY(details, (A5.MY3jR) obj);
            }
        }));
    }

    public static String zDWsfFRp(final Map details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return (String) SequencesKt.firstOrNull(SequencesKt.mapNotNull(ArraysKt.asSequence(A5.RFQ3AA8.values()), new Function1() { // from class: M5.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JmXmcSi.eLbhX59K(details, (A5.RFQ3AA8) obj);
            }
        }));
    }
}
