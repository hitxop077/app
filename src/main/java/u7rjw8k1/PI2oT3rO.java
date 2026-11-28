package u7rjw8k1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PI2oT3rO extends W7Cnq5 {
    public PI2oT3rO() {
        super(true);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "string[]";
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public List q1ORKN(String[] strArr) {
        if (strArr == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(AjKBk.eLbhX59K(AjKBk.eszJ2B0a, str, null, 2, null));
        }
        return arrayList;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public String[] dUI84(String value, String[] strArr) {
        String[] strArr2;
        Intrinsics.checkNotNullParameter(value, "value");
        return (strArr == null || (strArr2 = (String[]) ArraysKt.plus((Object[]) strArr, (Object[]) q1ORKN(value))) == null) ? q1ORKN(value) : strArr2;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public void oZ7qYn(Bundle bundle, String key, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(bundle);
        if (strArr != null) {
            sw8h7mi.Lx1jI.rJCQt16(bundleEszJ2B0a, key, strArr);
        } else {
            sw8h7mi.Lx1jI.qLLw0g(bundleEszJ2B0a, key);
        }
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public boolean zPJpxWz(String[] strArr, String[] strArr2) {
        return ArraysKt.contentDeepEquals(strArr, strArr2);
    }

    @Override // u7rjw8k1.W7Cnq5
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public String[] qLLw0g() {
        return new String[0];
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public String[] eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
        if (!sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, key) || sw8h7mi.RFQ3AA8.sMxPLer(bundleEszJ2B0a, key)) {
            return null;
        }
        return sw8h7mi.RFQ3AA8.rtsRj(bundleEszJ2B0a, key);
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public String[] q1ORKN(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new String[]{value};
    }
}
