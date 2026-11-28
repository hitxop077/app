package p269io.reactivex.rxjava3.observers;

import Qa.AXWzg4r;
import Ra.RFQ3AA8;
import Ua.AAnYcst;
import java.util.concurrent.atomic.AtomicReference;
import p269io.reactivex.rxjava3.internal.util.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements AXWzg4r, RFQ3AA8 {
    final AtomicReference<RFQ3AA8> upstream = new AtomicReference<>();

    @Override // Ra.RFQ3AA8
    public final void dispose() {
        AAnYcst.dispose(this.upstream);
    }

    @Override // Ra.RFQ3AA8
    public final boolean isDisposed() {
        return this.upstream.get() == AAnYcst.DISPOSED;
    }

    @Override // Qa.AXWzg4r
    public final void onSubscribe(RFQ3AA8 rfq3aa8) {
        if (LNd998w.eLbhX59K(this.upstream, rfq3aa8, getClass())) {
            onStart();
        }
    }

    public void onStart() {
    }
}
