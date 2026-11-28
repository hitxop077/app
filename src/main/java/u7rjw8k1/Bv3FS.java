package u7rjw8k1;

import Jq.nWf.npHpAFFKC;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS extends W7Cnq5 {
    public Bv3FS() {
        super(true);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "integer[]";
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public List q1ORKN(int[] iArr) {
        List<Integer> list;
        if (iArr == null || (list = ArraysKt.toList(iArr)) == null) {
            return CollectionsKt.emptyList();
        }
        List<Integer> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(String.valueOf(((Number) it2.next()).intValue()));
        }
        return arrayList;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public int[] dUI84(String value, int[] iArr) {
        int[] iArrPlus;
        Intrinsics.checkNotNullParameter(value, "value");
        return (iArr == null || (iArrPlus = ArraysKt.plus(iArr, q1ORKN(value))) == null) ? q1ORKN(value) : iArrPlus;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public boolean zPJpxWz(int[] iArr, int[] iArr2) {
        return ArraysKt.contentDeepEquals(iArr != null ? ArraysKt.toTypedArray(iArr) : null, iArr2 != null ? ArraysKt.toTypedArray(iArr2) : null);
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public int[] qLLw0g() {
        return new int[0];
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public int[] eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
        if (!sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, key) || sw8h7mi.RFQ3AA8.sMxPLer(bundleEszJ2B0a, key)) {
            return null;
        }
        return sw8h7mi.RFQ3AA8.qLLw0g(bundleEszJ2B0a, key);
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public int[] q1ORKN(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new int[]{((Number) ROakya.zDWsfFRp.q1ORKN(value)).intValue()};
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public void oZ7qYn(Bundle bundle, String key, int[] iArr) {
        Intrinsics.checkNotNullParameter(bundle, npHpAFFKC.pakPloca);
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(bundle);
        if (iArr != null) {
            sw8h7mi.Lx1jI.oZ7qYn(bundleEszJ2B0a, key, iArr);
        } else {
            sw8h7mi.Lx1jI.qLLw0g(bundleEszJ2B0a, key);
        }
    }
}
