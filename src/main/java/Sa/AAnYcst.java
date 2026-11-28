package Sa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static void aXYSYCVY(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    public static RuntimeException eszJ2B0a(Throwable th2) {
        throw p269io.reactivex.rxjava3.internal.util.N1vNRFSd.osx7Pl0E(th2);
    }
}
