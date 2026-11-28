package p436o6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final void aXYSYCVY(List list, Map map) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10) instanceof Map) {
                list.set(i10, eszJ2B0a((Map) list.get(i10), map));
            } else if (list.get(i10) instanceof List) {
                Object obj = list.get(i10);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
                aXYSYCVY(TypeIntrinsics.asMutableList(obj), map);
            } else if ((list.get(i10) instanceof String) && i10 % 2 == 0) {
                Object obj2 = list.get(i10);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                if (StringsKt.contains((CharSequence) obj2, (CharSequence) "dimension", true)) {
                    Object obj3 = list.get(i10);
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    list.set(i10, eLbhX59K((String) obj3, map));
                }
            }
        }
    }

    public final String eLbhX59K(String str, Map map) {
        Iterator it2 = new ArrayList(map.keySet()).iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str2 = (String) next;
            if (StringsKt.equals(str2, str, true)) {
                return map.get(str2) != null ? StringsKt.trim((CharSequence) MapsKt.getValue(map, str2)).toString() : str;
            }
        }
        return str;
    }

    public final Map eszJ2B0a(Map map, Map customDimension) {
        boolean z10;
        Intrinsics.checkNotNullParameter(customDimension, "customDimension");
        if (map == null) {
            return map;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            boolean z11 = true;
            if (StringsKt.contains((CharSequence) str, (CharSequence) "dimension", true)) {
                map2.put(eLbhX59K(str, customDimension), map.get(str));
                z10 = true;
            } else {
                z10 = false;
            }
            Object obj = map.get(str);
            if (obj == null) {
                z11 = z10;
            } else if (obj instanceof Map) {
                map2.put(eLbhX59K(str, customDimension), eszJ2B0a((Map) obj, customDimension));
            } else {
                if (obj instanceof List) {
                    aXYSYCVY(TypeIntrinsics.asMutableList(obj), customDimension);
                }
                z11 = z10;
            }
            if (!z11) {
                map2.put(str, map.get(str));
            }
        }
        return map2;
    }
}
