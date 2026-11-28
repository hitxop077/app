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
public final class U080F extends W7Cnq5 {
    public U080F() {
        super(true);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "long[]";
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public List q1ORKN(long[] jArr) {
        List<Long> list;
        if (jArr == null || (list = ArraysKt.toList(jArr)) == null) {
            return CollectionsKt.emptyList();
        }
        List<Long> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(String.valueOf(((Number) it2.next()).longValue()));
        }
        return arrayList;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public long[] dUI84(String value, long[] jArr) {
        long[] jArrPlus;
        Intrinsics.checkNotNullParameter(value, "value");
        return (jArr == null || (jArrPlus = ArraysKt.plus(jArr, q1ORKN(value))) == null) ? q1ORKN(value) : jArrPlus;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public void oZ7qYn(Bundle bundle, String key, long[] jArr) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(bundle);
        if (jArr != null) {
            sw8h7mi.Lx1jI.zPJpxWz(bundleEszJ2B0a, key, jArr);
        } else {
            sw8h7mi.Lx1jI.qLLw0g(bundleEszJ2B0a, key);
        }
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public boolean zPJpxWz(long[] jArr, long[] jArr2) {
        return ArraysKt.contentDeepEquals(jArr != null ? ArraysKt.toTypedArray(jArr) : null, jArr2 != null ? ArraysKt.toTypedArray(jArr2) : null);
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public long[] qLLw0g() {
        return new long[0];
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public long[] eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
        if (!sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, key) || sw8h7mi.RFQ3AA8.sMxPLer(bundleEszJ2B0a, key)) {
            return null;
        }
        return sw8h7mi.RFQ3AA8.uTIfLNK0(bundleEszJ2B0a, key);
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public long[] q1ORKN(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new long[]{((Number) ROakya.oZ7qYn.q1ORKN(value)).longValue()};
    }
}
