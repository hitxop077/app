package V4;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZnYtB8l implements RNKsLmd {
    public static final boolean eLbhX59K(UjGBKKw ujGBKKw, ZnYtB8l znYtB8l, Ref.BooleanRef booleanRef, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        if (StringsKt.contains$default((CharSequence) line, (CharSequence) "rwxp", false, 2, (Object) null)) {
            List<String> listSplit = new Regex("\\s+").split(StringsKt.trim((CharSequence) line).toString(), 6);
            if (Intrinsics.areEqual((String) CollectionsKt.getOrNull(listSplit, 1), "rwxp")) {
                String string = StringsKt.trim((CharSequence) (5 < listSplit.size() ? listSplit.get(5) : "")).toString();
                if (string.length() == 0 || StringsKt.startsWith$default(string, "memfd:", false, 2, (Object) null)) {
                    znYtB8l.getClass();
                    ujGBKKw.zDWsfFRp("MemoryTamperMaps", "Executable anonymous/memfd region", StringsKt.take(StringsKt.trim((CharSequence) line).toString(), 120));
                    booleanRef.element = true;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "MemoryTamperMaps";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, final UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        if (UjGBKKw.eszJ2B0a() < 26) {
            return Boxing.boxBoolean(false);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        UjGBKKw.ivfTYNl("/proc/self/maps", new Function1() { // from class: V4.VX4rr
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ZnYtB8l.eLbhX59K(ujGBKKw, this, booleanRef, (String) obj));
            }
        });
        return Boxing.boxBoolean(booleanRef.element);
    }
}
