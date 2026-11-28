package fe722t;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static String aXYSYCVY(Map map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(TuplesKt.to(StringsKt.trim((CharSequence) entry.getKey()).toString().toLowerCase(Locale.ROOT), StringsKt.trim((CharSequence) entry.getValue()).toString()));
        }
        ArrayList<Pair> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) ((Pair) obj).component1()).length() > 0) {
                arrayList2.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList2) {
            String str = (String) pair.getFirst();
            Object arrayList3 = linkedHashMap.get(str);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(str, arrayList3);
            }
            ((List) arrayList3).add((String) pair.getSecond());
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList4.add(TuplesKt.to((String) entry2.getKey(), CollectionsKt.joinToString$default(CollectionsKt.sorted((List) entry2.getValue()), ",", null, null, 0, null, null, 62, null)));
        }
        return CollectionsKt.joinToString$default(CollectionsKt.sortedWith(arrayList4, new Bv3FS()), "\n", null, null, 0, null, new Function1() { // from class: fe722t.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return HicDZW.eszJ2B0a((Pair) obj2);
            }
        }, 30, null);
    }

    public static final CharSequence eszJ2B0a(Pair pair) {
        return ((String) pair.component1()) + p497q7.SFMiYa.COLON + ((String) pair.component2());
    }
}
