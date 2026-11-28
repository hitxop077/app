package p269io.netty.channel;

import java.lang.reflect.Constructor;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AL02fFI implements GU39Hcg {
    public final Constructor eszJ2B0a;

    public AL02fFI(Class cls) {
        VVpVRy.eLbhX59K(cls, "clazz");
        try {
            this.eszJ2B0a = cls.getConstructor(null);
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + H8UuVVi.oZ7qYn(cls) + " does not have a public non-arg constructor", e10);
        }
    }

    @Override // p767za.N1vNRFSd
    public N1vNRFSd eszJ2B0a() {
        try {
            return (N1vNRFSd) this.eszJ2B0a.newInstance(null);
        } catch (Throwable th2) {
            throw new W7Cnq5("Unable to create Channel from class " + this.eszJ2B0a.getDeclaringClass(), th2);
        }
    }

    public String toString() {
        return H8UuVVi.oZ7qYn(AL02fFI.class) + '(' + H8UuVVi.oZ7qYn(this.eszJ2B0a.getDeclaringClass()) + ".class)";
    }
}
