package Cb;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZIAa4n implements Ab.XbU7b, Bv3FS {
    public final String aXYSYCVY;
    public final Set eLbhX59K;
    public final Ab.XbU7b eszJ2B0a;

    public ZIAa4n(Ab.XbU7b original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.eszJ2B0a = original;
        this.aXYSYCVY = original.oZ7qYn() + '?';
        this.eLbhX59K = TPlO3.eszJ2B0a(original);
    }

    @Override // Ab.XbU7b
    public boolean aXYSYCVY() {
        return true;
    }

    @Override // Ab.XbU7b
    public List dUI84(int i10) {
        return this.eszJ2B0a.dUI84(i10);
    }

    @Override // Ab.XbU7b
    public int eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.eszJ2B0a.eLbhX59K(name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZIAa4n) && Intrinsics.areEqual(this.eszJ2B0a, ((ZIAa4n) obj).eszJ2B0a);
    }

    @Override // Cb.Bv3FS
    public Set eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // Ab.XbU7b
    public List getAnnotations() {
        return this.eszJ2B0a.getAnnotations();
    }

    @Override // Ab.XbU7b
    public Ab.VVpVRy getKind() {
        return this.eszJ2B0a.getKind();
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() * 31;
    }

    @Override // Ab.XbU7b
    public boolean isInline() {
        return this.eszJ2B0a.isInline();
    }

    @Override // Ab.XbU7b
    public int ivfTYNl() {
        return this.eszJ2B0a.ivfTYNl();
    }

    @Override // Ab.XbU7b
    public String oZ7qYn() {
        return this.aXYSYCVY;
    }

    @Override // Ab.XbU7b
    public String osx7Pl0E(int i10) {
        return this.eszJ2B0a.osx7Pl0E(i10);
    }

    @Override // Ab.XbU7b
    public boolean rjljd6i(int i10) {
        return this.eszJ2B0a.rjljd6i(i10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.eszJ2B0a);
        sb2.append('?');
        return sb2.toString();
    }

    @Override // Ab.XbU7b
    public Ab.XbU7b zDWsfFRp(int i10) {
        return this.eszJ2B0a.zDWsfFRp(i10);
    }

    public final Ab.XbU7b zPJpxWz() {
        return this.eszJ2B0a;
    }
}
