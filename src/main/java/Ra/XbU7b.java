package Ra;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends N1vNRFSd {
    private static final long serialVersionUID = -8219729196779211169L;

    public XbU7b(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + isDisposed() + ", " + get() + ")";
    }

    @Override // Ra.N1vNRFSd
    public void onDisposed(Runnable runnable) {
        runnable.run();
    }
}
