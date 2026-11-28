package Cb;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H8UuVVi extends KpPYc30 {
    public final Ab.VVpVRy uTIfLNK0;
    public final Lazy uYRSwDm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H8UuVVi(final String name, final int i10) {
        super(name, null, i10, 2, null);
        Intrinsics.checkNotNullParameter(name, "name");
        this.uTIfLNK0 = Ab.VVpVRy.AAnYcst.eszJ2B0a;
        this.uYRSwDm = LazyKt.lazy(new Function0() { // from class: Cb.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H8UuVVi.eImdmIyv(i10, name, this);
            }
        });
    }

    public static final Ab.XbU7b[] eImdmIyv(int i10, String str, H8UuVVi h8UuVVi) {
        Ab.XbU7b[] xbU7bArr = new Ab.XbU7b[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            xbU7bArr[i11] = Ab.Bv3FS.oZ7qYn(str + '.' + h8UuVVi.osx7Pl0E(i11), Ab.SFMiYa.LNd998w.eszJ2B0a, new Ab.XbU7b[0], null, 8, null);
        }
        return xbU7bArr;
    }

    @Override // Cb.KpPYc30
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Ab.XbU7b)) {
            return false;
        }
        Ab.XbU7b xbU7b = (Ab.XbU7b) obj;
        return xbU7b.getKind() == Ab.VVpVRy.AAnYcst.eszJ2B0a && Intrinsics.areEqual(oZ7qYn(), xbU7b.oZ7qYn()) && Intrinsics.areEqual(TPlO3.eszJ2B0a(this), TPlO3.eszJ2B0a(xbU7b));
    }

    @Override // Cb.KpPYc30, Ab.XbU7b
    public Ab.VVpVRy getKind() {
        return this.uTIfLNK0;
    }

    @Override // Cb.KpPYc30
    public int hashCode() {
        int iHashCode = oZ7qYn().hashCode();
        int iHashCode2 = 1;
        for (String str : Ab.HicDZW.aXYSYCVY(this)) {
            int i10 = iHashCode2 * 31;
            iHashCode2 = i10 + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final Ab.XbU7b[] mK94T() {
        return (Ab.XbU7b[]) this.uYRSwDm.getValue();
    }

    @Override // Cb.KpPYc30
    public String toString() {
        return CollectionsKt.joinToString$default(Ab.HicDZW.aXYSYCVY(this), ", ", oZ7qYn() + '(', ")", 0, null, null, 56, null);
    }

    @Override // Cb.KpPYc30, Ab.XbU7b
    public Ab.XbU7b zDWsfFRp(int i10) {
        return mK94T()[i10];
    }
}
