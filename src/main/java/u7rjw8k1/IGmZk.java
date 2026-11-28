package u7rjw8k1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IGmZk extends W7Cnq5 {
    public IGmZk() {
        super(true);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "List<String>";
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public List q1ORKN(List list) {
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(AjKBk.eLbhX59K(AjKBk.eszJ2B0a, (String) it2.next(), null, 2, null));
        }
        return arrayList;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public List dUI84(String value, List list) {
        List listPlus;
        Intrinsics.checkNotNullParameter(value, "value");
        return (list == null || (listPlus = CollectionsKt.plus((Collection) list, (Iterable) q1ORKN(value))) == null) ? q1ORKN(value) : listPlus;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public void oZ7qYn(Bundle bundle, String key, List list) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(bundle);
        if (list != null) {
            sw8h7mi.Lx1jI.rJCQt16(bundleEszJ2B0a, key, (String[]) list.toArray(new String[0]));
        } else {
            sw8h7mi.Lx1jI.qLLw0g(bundleEszJ2B0a, key);
        }
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public boolean zPJpxWz(List list, List list2) {
        return ArraysKt.contentDeepEquals(list != null ? (String[]) list.toArray(new String[0]) : null, list2 != null ? (String[]) list2.toArray(new String[0]) : null);
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public List qLLw0g() {
        return CollectionsKt.emptyList();
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public List eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
        if (!sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, key) || sw8h7mi.RFQ3AA8.sMxPLer(bundleEszJ2B0a, key)) {
            return null;
        }
        return ArraysKt.toList(sw8h7mi.RFQ3AA8.rtsRj(bundleEszJ2B0a, key));
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public List q1ORKN(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return CollectionsKt.listOf(value);
    }
}
