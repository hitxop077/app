package V4;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XR9Xco implements RNKsLmd {
    public static final List eszJ2B0a = CollectionsKt.listOf((Object[]) new String[]{"libzygisk", "zygisk"});

    public static final boolean eLbhX59K(UjGBKKw ujGBKKw, Ref.BooleanRef booleanRef, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        List list = eszJ2B0a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (StringsKt.contains((CharSequence) line, (CharSequence) it2.next(), true)) {
                ujGBKKw.zDWsfFRp("ZygiskNextMaps", "Zygisk library in process maps", StringsKt.take(StringsKt.trim((CharSequence) line).toString(), 120));
                booleanRef.element = true;
                return true;
            }
        }
        return false;
    }

    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "ZygiskNextMaps";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, final UjGBKKw ujGBKKw) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Function1 function1 = new Function1() { // from class: V4.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(XR9Xco.eLbhX59K(ujGBKKw, booleanRef, (String) obj));
            }
        };
        ujGBKKw.getClass();
        UjGBKKw.ivfTYNl("/proc/self/maps", function1);
        if (booleanRef.element) {
            return Boxing.boxBoolean(true);
        }
        String strUTIfLNK0 = UjGBKKw.uTIfLNK0("persist.sys.pihooks");
        if (strUTIfLNK0.length() > 0) {
            ujGBKKw.zDWsfFRp("PifInjection", "persist.sys.pihooks set", strUTIfLNK0);
            return Boxing.boxBoolean(true);
        }
        if (!UjGBKKw.osx7Pl0E("/data/adb/modules/playintegrityfix/PIF.json")) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("PifInjection", "PIF.json present", "/data/adb/modules/playintegrityfix/PIF.json");
        return Boxing.boxBoolean(true);
    }
}
