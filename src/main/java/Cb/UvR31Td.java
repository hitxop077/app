package Cb;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class UvR31Td implements Ab.XbU7b {
    public final int aXYSYCVY;
    public final Ab.XbU7b eszJ2B0a;

    public /* synthetic */ UvR31Td(Ab.XbU7b xbU7b, DefaultConstructorMarker defaultConstructorMarker) {
        this(xbU7b);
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
        throw new IllegalArgumentException(name + " is not a valid list index");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UvR31Td)) {
            return false;
        }
        UvR31Td uvR31Td = (UvR31Td) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, uvR31Td.eszJ2B0a) && Intrinsics.areEqual(oZ7qYn(), uvR31Td.oZ7qYn());
    }

    @Override // Ab.XbU7b
    public Ab.VVpVRy getKind() {
        return Ab.SFMiYa.AAnYcst.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + oZ7qYn().hashCode();
    }

    @Override // Ab.XbU7b
    public int ivfTYNl() {
        return this.aXYSYCVY;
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
        return oZ7qYn() + '(' + this.eszJ2B0a + ')';
    }

    @Override // Ab.XbU7b
    public Ab.XbU7b zDWsfFRp(int i10) {
        if (i10 >= 0) {
            return this.eszJ2B0a;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + oZ7qYn() + " expects only non-negative indices").toString());
    }

    public UvR31Td(Ab.XbU7b xbU7b) {
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = 1;
    }
}
