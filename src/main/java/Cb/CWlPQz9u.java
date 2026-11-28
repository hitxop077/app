package Cb;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CWlPQz9u implements Ab.XbU7b {
    public final Ab.XbU7b aXYSYCVY;
    public final Ab.XbU7b eLbhX59K;
    public final String eszJ2B0a;
    public final int zDWsfFRp;

    public /* synthetic */ CWlPQz9u(String str, Ab.XbU7b xbU7b, Ab.XbU7b xbU7b2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, xbU7b, xbU7b2);
    }

    @Override // Ab.XbU7b
    public List dUI84(int i10) {
        if (i10 >= 0) {
            return CollectionsKt.emptyList();
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + oZ7qYn() + " expects only non-negative indices").toString());
    }

    @Override // Ab.XbU7b
    public int eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer intOrNull = StringsKt.toIntOrNull(name);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid map index");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CWlPQz9u)) {
            return false;
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
        return Intrinsics.areEqual(oZ7qYn(), cWlPQz9u.oZ7qYn()) && Intrinsics.areEqual(this.aXYSYCVY, cWlPQz9u.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, cWlPQz9u.eLbhX59K);
    }

    @Override // Ab.XbU7b
    public Ab.VVpVRy getKind() {
        return Ab.SFMiYa.RFQ3AA8.eszJ2B0a;
    }

    public int hashCode() {
        return (((oZ7qYn().hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    @Override // Ab.XbU7b
    public int ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // Ab.XbU7b
    public String oZ7qYn() {
        return this.eszJ2B0a;
    }

    @Override // Ab.XbU7b
    public String osx7Pl0E(int i10) {
        return String.valueOf(i10);
    }

    @Override // Ab.XbU7b
    public boolean rjljd6i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + oZ7qYn() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return oZ7qYn() + '(' + this.aXYSYCVY + ", " + this.eLbhX59K + ')';
    }

    @Override // Ab.XbU7b
    public Ab.XbU7b zDWsfFRp(int i10) {
        if (i10 >= 0) {
            int i11 = i10 % 2;
            if (i11 == 0) {
                return this.aXYSYCVY;
            }
            if (i11 == 1) {
                return this.eLbhX59K;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + oZ7qYn() + " expects only non-negative indices").toString());
    }

    public CWlPQz9u(String str, Ab.XbU7b xbU7b, Ab.XbU7b xbU7b2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = xbU7b2;
        this.zDWsfFRp = 2;
    }
}
