package Ua;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends AtomicReference implements Ra.RFQ3AA8 {
    private static final long serialVersionUID = -754898800686245608L;

    public N1vNRFSd() {
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        AAnYcst.dispose(this);
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return AAnYcst.isDisposed((Ra.RFQ3AA8) get());
    }

    public boolean replace(Ra.RFQ3AA8 rfq3aa8) {
        return AAnYcst.replace(this, rfq3aa8);
    }

    public boolean update(Ra.RFQ3AA8 rfq3aa8) {
        return AAnYcst.set(this, rfq3aa8);
    }

    public N1vNRFSd(Ra.RFQ3AA8 rfq3aa8) {
        lazySet(rfq3aa8);
    }
}
