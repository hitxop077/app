package Ua;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends AtomicReference implements Ra.RFQ3AA8 {
    private static final long serialVersionUID = 5718521705281392066L;

    public MY3jR(Ta.RFQ3AA8 rfq3aa8) {
        super(rfq3aa8);
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        if (get() != null) {
            android.support.v4.media.MY3jR.eszJ2B0a(getAndSet(null));
        }
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return get() == null;
    }
}
