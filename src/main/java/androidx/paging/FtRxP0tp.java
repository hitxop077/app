package androidx.paging;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FtRxP0tp {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final FtRxP0tp osx7Pl0E = new FtRxP0tp(0, CollectionsKt.emptyList());
    public final List aXYSYCVY;
    public final int eLbhX59K;
    public final int[] eszJ2B0a;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FtRxP0tp eszJ2B0a() {
            return FtRxP0tp.osx7Pl0E;
        }

        public MY3jR() {
        }
    }

    public FtRxP0tp(int[] originalPageOffsets, List data, int i10, List list) {
        Intrinsics.checkNotNullParameter(originalPageOffsets, "originalPageOffsets");
        Intrinsics.checkNotNullParameter(data, "data");
        this.eszJ2B0a = originalPageOffsets;
        this.aXYSYCVY = data;
        this.eLbhX59K = i10;
        this.zDWsfFRp = list;
        if (originalPageOffsets.length == 0) {
            throw new IllegalArgumentException("originalPageOffsets cannot be empty when constructing TransformablePage");
        }
        if (list == null || list.size() == data.size()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("If originalIndices (size = ");
        Intrinsics.checkNotNull(list);
        sb2.append(list.size());
        sb2.append(") is provided, it must be same length as data (size = ");
        sb2.append(data.size());
        sb2.append(')');
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    public final List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final List eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(FtRxP0tp.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.paging.TransformablePage<*>");
        FtRxP0tp ftRxP0tp = (FtRxP0tp) obj;
        return Arrays.equals(this.eszJ2B0a, ftRxP0tp.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, ftRxP0tp.aXYSYCVY) && this.eLbhX59K == ftRxP0tp.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, ftRxP0tp.zDWsfFRp);
    }

    public int hashCode() {
        int iHashCode = ((((Arrays.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K) * 31;
        List list = this.zDWsfFRp;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final int[] ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final ROakya.MY3jR osx7Pl0E(int i10, int i11, int i12, int i13, int i14) {
        IntRange indices;
        int i15 = this.eLbhX59K;
        List list = this.zDWsfFRp;
        if (list != null && (indices = CollectionsKt.getIndices(list)) != null && indices.contains(i10)) {
            i10 = ((Number) this.zDWsfFRp.get(i10)).intValue();
        }
        return new ROakya.MY3jR(i15, i10, i11, i12, i13, i14);
    }

    public String toString() {
        return "TransformablePage(originalPageOffsets=" + Arrays.toString(this.eszJ2B0a) + ", data=" + this.aXYSYCVY + ", hintOriginalPageOffset=" + this.eLbhX59K + ", hintOriginalIndices=" + this.zDWsfFRp + ')';
    }

    public final int zDWsfFRp() {
        return this.eLbhX59K;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FtRxP0tp(int i10, List data) {
        this(new int[]{i10}, data, i10, null);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
