package Ra;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends N1vNRFSd {
    private static final long serialVersionUID = -8219729196779211169L;

    public MY3jR(Ta.MY3jR mY3jR) {
        super(mY3jR);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "ActionDisposable(disposed=" + isDisposed() + ", " + get() + ")";
    }

    @Override // Ra.N1vNRFSd
    public void onDisposed(Ta.MY3jR mY3jR) {
        try {
            mY3jR.run();
        } catch (Throwable th2) {
            throw p269io.reactivex.rxjava3.internal.util.N1vNRFSd.osx7Pl0E(th2);
        }
    }
}
