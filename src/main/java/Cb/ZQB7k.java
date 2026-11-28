package Cb;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZQB7k implements Ab.XbU7b {
    public static final ZQB7k eszJ2B0a = new ZQB7k();
    public static final Ab.VVpVRy aXYSYCVY = Ab.SFMiYa.LNd998w.eszJ2B0a;
    public static final String eLbhX59K = "kotlin.Nothing";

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
        return this == obj;
    }

    public final Void eszJ2B0a() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // Ab.XbU7b
    public Ab.VVpVRy getKind() {
        return aXYSYCVY;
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
        return eLbhX59K;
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
        return "NothingSerialDescriptor";
    }

    @Override // Ab.XbU7b
    public Ab.XbU7b zDWsfFRp(int i10) {
        eszJ2B0a();
        throw new KotlinNothingValueException();
    }
}
