package Cb;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AjKBk implements Ab.XbU7b {
    public final Ab.N1vNRFSd aXYSYCVY;
    public final String eszJ2B0a;

    public AjKBk(String serialName, Ab.N1vNRFSd kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.eszJ2B0a = serialName;
        this.aXYSYCVY = kind;
    }

    private final Void eszJ2B0a() {
        throw new IllegalStateException("Primitive descriptor " + oZ7qYn() + " does not have elements");
    }

    @Override // Ab.XbU7b
    public List dUI84(int i10) {
        eszJ2B0a();
        throw new KotlinNothingValueException();
    }

    @Override // Ab.XbU7b
    public int eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        eszJ2B0a();
        throw new KotlinNothingValueException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AjKBk)) {
            return false;
        }
        AjKBk ajKBk = (AjKBk) obj;
        return Intrinsics.areEqual(oZ7qYn(), ajKBk.oZ7qYn()) && Intrinsics.areEqual(getKind(), ajKBk.getKind());
    }

    public int hashCode() {
        return oZ7qYn().hashCode() + (getKind().hashCode() * 31);
    }

    @Override // Ab.XbU7b
    public int ivfTYNl() {
        return 0;
    }

    @Override // Ab.XbU7b
    public String oZ7qYn() {
        return this.eszJ2B0a;
    }

    @Override // Ab.XbU7b
    public String osx7Pl0E(int i10) {
        eszJ2B0a();
        throw new KotlinNothingValueException();
    }

    @Override // Ab.XbU7b
    public boolean rjljd6i(int i10) {
        eszJ2B0a();
        throw new KotlinNothingValueException();
    }

    public String toString() {
        return "PrimitiveDescriptor(" + oZ7qYn() + ')';
    }

    @Override // Ab.XbU7b
    public Ab.XbU7b zDWsfFRp(int i10) {
        eszJ2B0a();
        throw new KotlinNothingValueException();
    }

    @Override // Ab.XbU7b
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public Ab.N1vNRFSd getKind() {
        return this.aXYSYCVY;
    }
}
