package u7rjw8k1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends W7Cnq5 {
    public LNd998w() {
        super(true);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "boolean[]";
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public List q1ORKN(boolean[] zArr) {
        List<Boolean> list;
        if (zArr == null || (list = ArraysKt.toList(zArr)) == null) {
            return CollectionsKt.emptyList();
        }
        List<Boolean> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(String.valueOf(((Boolean) it2.next()).booleanValue()));
        }
        return arrayList;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public boolean[] dUI84(String value, boolean[] zArr) {
        boolean[] zArrPlus;
        Intrinsics.checkNotNullParameter(value, "value");
        return (zArr == null || (zArrPlus = ArraysKt.plus(zArr, q1ORKN(value))) == null) ? q1ORKN(value) : zArrPlus;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public void oZ7qYn(Bundle bundle, String key, boolean[] zArr) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(bundle);
        if (zArr != null) {
            sw8h7mi.Lx1jI.zDWsfFRp(bundleEszJ2B0a, key, zArr);
        } else {
            sw8h7mi.Lx1jI.qLLw0g(bundleEszJ2B0a, key);
        }
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public boolean zPJpxWz(boolean[] zArr, boolean[] zArr2) {
        return ArraysKt.contentDeepEquals(zArr != null ? ArraysKt.toTypedArray(zArr) : null, zArr2 != null ? ArraysKt.toTypedArray(zArr2) : null);
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public boolean[] qLLw0g() {
        return new boolean[0];
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public boolean[] eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
        if (!sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, key) || sw8h7mi.RFQ3AA8.sMxPLer(bundleEszJ2B0a, key)) {
            return null;
        }
        return sw8h7mi.RFQ3AA8.osx7Pl0E(bundleEszJ2B0a, key);
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public boolean[] q1ORKN(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new boolean[]{((Boolean) ROakya.uYRSwDm.q1ORKN(value)).booleanValue()};
    }
}
