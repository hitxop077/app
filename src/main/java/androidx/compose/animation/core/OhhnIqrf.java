package androidx.compose.animation.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class OhhnIqrf {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements O5Z56VT6 {
        public final RNKsLmd eszJ2B0a;

        public AAnYcst(float f10, float f11) {
            this.eszJ2B0a = new RNKsLmd(f10, f11, 0.0f, 4, null);
        }

        @Override // androidx.compose.animation.core.O5Z56VT6
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public RNKsLmd get(int i10) {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements O5Z56VT6 {
        public final List eszJ2B0a;

        public MY3jR(Gyx10a gyx10a, float f10, float f11) {
            IntRange intRangeUntil = RangesKt.until(0, gyx10a.aXYSYCVY());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                arrayList.add(new RNKsLmd(f10, f11, gyx10a.eszJ2B0a(((IntIterator) it2).nextInt())));
            }
            this.eszJ2B0a = arrayList;
        }

        @Override // androidx.compose.animation.core.O5Z56VT6
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public RNKsLmd get(int i10) {
            return (RNKsLmd) this.eszJ2B0a.get(i10);
        }
    }

    public static final long aXYSYCVY(HUwff hUwff, long j10) {
        return RangesKt.coerceIn(j10 - ((long) hUwff.dUI84()), 0L, hUwff.eLbhX59K());
    }

    public static final O5Z56VT6 eLbhX59K(Gyx10a gyx10a, float f10, float f11) {
        return gyx10a != null ? new MY3jR(gyx10a, f10, f11) : new AAnYcst(f10, f11);
    }

    public static final Gyx10a zDWsfFRp(Ctz0A ctz0A, long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return ctz0A.osx7Pl0E(j10 * 1000000, gyx10a, gyx10a2, gyx10a3);
    }
}
