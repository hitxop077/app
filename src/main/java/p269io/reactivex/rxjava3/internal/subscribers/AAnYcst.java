package p269io.reactivex.rxjava3.internal.subscribers;

import Qa.GU39Hcg;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ju.RFQ3AA8;
import p269io.reactivex.rxjava3.internal.util.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AAnYcst extends AtomicInteger implements GU39Hcg, RFQ3AA8 {
    private static final long serialVersionUID = -4945028590049415624L;
    volatile boolean done;
    final ju.AAnYcst downstream;
    final p269io.reactivex.rxjava3.internal.util.AAnYcst error = new p269io.reactivex.rxjava3.internal.util.AAnYcst();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<RFQ3AA8> upstream = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public AAnYcst(ju.AAnYcst aAnYcst) {
        this.downstream = aAnYcst;
    }

    @Override // ju.RFQ3AA8
    public void cancel() {
        if (this.done) {
            return;
        }
        Ya.AAnYcst.cancel(this.upstream);
    }

    @Override // ju.AAnYcst
    public void onComplete() {
        this.done = true;
        XbU7b.eszJ2B0a(this.downstream, this, this.error);
    }

    @Override // ju.AAnYcst
    public void onError(Throwable th2) {
        this.done = true;
        XbU7b.aXYSYCVY(this.downstream, th2, this, this.error);
    }

    @Override // ju.AAnYcst
    public void onNext(Object obj) {
        XbU7b.eLbhX59K(this.downstream, obj, this, this.error);
    }

    @Override // ju.AAnYcst
    public void onSubscribe(RFQ3AA8 rfq3aa8) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            Ya.AAnYcst.deferredSetOnce(this.upstream, this.requested, rfq3aa8);
        } else {
            rfq3aa8.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // ju.RFQ3AA8
    public void request(long j10) {
        if (j10 > 0) {
            Ya.AAnYcst.deferredRequest(this.upstream, this.requested, j10);
            return;
        }
        cancel();
        onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j10));
    }
}
