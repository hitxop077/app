package p470pb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ECK8f extends RkdvoZ {
    public final boolean dUI84;
    public final I1KGSb0S osx7Pl0E;

    public /* synthetic */ ECK8f(I1KGSb0S i1KGSb0S, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i1KGSb0S, (i10 & 2) != 0 ? false : z10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ECK8f)) {
            return false;
        }
        ECK8f eCK8f = (ECK8f) obj;
        return this.osx7Pl0E == eCK8f.osx7Pl0E && this.dUI84 == eCK8f.dUI84;
    }

    public int hashCode() {
        return (this.osx7Pl0E.hashCode() * 31) + Boolean.hashCode(this.dUI84);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECK8f(I1KGSb0S padding, boolean z10) {
        super(HicDZW.eszJ2B0a.zDWsfFRp(), Integer.valueOf(padding != I1KGSb0S.ZERO ? 1 : 4), null, padding == I1KGSb0S.SPACE ? 4 : null, 4);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.osx7Pl0E = padding;
        this.dUI84 = z10;
    }
}
