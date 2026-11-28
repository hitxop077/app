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
/* JADX INFO: loaded from: classes.dex */
public final class ZKBAd implements RNKsLmd {
    public static final List eszJ2B0a = CollectionsKt.listOf((Object[]) new String[]{"/data/app", "/system", "/vendor", "/apex"});

    public static final boolean eLbhX59K(UjGBKKw ujGBKKw, ZKBAd zKBAd, Ref.BooleanRef booleanRef, String line) {
        int i10;
        Intrinsics.checkNotNullParameter(line, "line");
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) line).toString(), new String[]{" "}, false, 0, 6, (Object) null);
        int iIndexOf = listSplit$default.indexOf(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
        if (iIndexOf >= 0 && (i10 = iIndexOf + 1) < listSplit$default.size()) {
            String str = (String) listSplit$default.get(i10);
            String str2 = (String) (4 < listSplit$default.size() ? listSplit$default.get(4) : "");
            if (Intrinsics.areEqual(str, "overlay") || Intrinsics.areEqual(str, "overlayfs")) {
                List list = eszJ2B0a;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.startsWith$default(str2, (String) it2.next(), false, 2, (Object) null)) {
                            zKBAd.getClass();
                            ujGBKKw.zDWsfFRp("CloakMount", "Overlay mount on sensitive path", str + p497q7.SFMiYa.COLON + str2);
                            booleanRef.element = true;
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "CloakMount";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, final UjGBKKw ujGBKKw) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Function1 function1 = new Function1() { // from class: V4.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ZKBAd.eLbhX59K(ujGBKKw, this, booleanRef, (String) obj));
            }
        };
        ujGBKKw.getClass();
        UjGBKKw.ivfTYNl("/proc/self/mountinfo", function1);
        return Boxing.boxBoolean(booleanRef.element);
    }
}
