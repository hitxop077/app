package Ra;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd extends AtomicReference implements RFQ3AA8 {
    private static final long serialVersionUID = 6537757548749041217L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(Object obj) {
        super(obj);
        Objects.requireNonNull(obj, "value is null");
    }

    @Override // Ra.RFQ3AA8
    public final void dispose() {
        Object andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        onDisposed(andSet);
    }

    @Override // Ra.RFQ3AA8
    public final boolean isDisposed() {
        return get() == null;
    }

    public abstract void onDisposed(Object obj);
}
