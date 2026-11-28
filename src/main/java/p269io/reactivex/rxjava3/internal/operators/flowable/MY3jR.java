package p269io.reactivex.rxjava3.internal.operators.flowable;

import Qa.GU39Hcg;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ju.AAnYcst;
import ju.RFQ3AA8;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR extends AtomicInteger implements GU39Hcg, RFQ3AA8 {
    private static final long serialVersionUID = -5050301752721603566L;
    volatile boolean cancelled;
    volatile boolean done;
    final AAnYcst downstream;
    Throwable error;
    RFQ3AA8 upstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<Object> current = new AtomicReference<>();

    public MY3jR(AAnYcst aAnYcst) {
        this.downstream = aAnYcst;
    }

    @Override // ju.RFQ3AA8
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.current.lazySet(null);
        }
    }

    public boolean checkTerminated(boolean z10, boolean z11, AAnYcst aAnYcst, AtomicReference<Object> atomicReference) {
        if (this.cancelled) {
            atomicReference.lazySet(null);
            return true;
        }
        if (!z10) {
            return false;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            atomicReference.lazySet(null);
            aAnYcst.onError(th2);
            return true;
        }
        if (!z11) {
            return false;
        }
        aAnYcst.onComplete();
        return true;
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        AAnYcst aAnYcst = this.downstream;
        AtomicLong atomicLong = this.requested;
        AtomicReference<Object> atomicReference = this.current;
        int iAddAndGet = 1;
        do {
            long j10 = 0;
            while (true) {
                if (j10 == atomicLong.get()) {
                    break;
                }
                boolean z10 = this.done;
                Object andSet = atomicReference.getAndSet(null);
                boolean z11 = andSet == null;
                if (checkTerminated(z10, z11, aAnYcst, atomicReference)) {
                    return;
                }
                if (z11) {
                    break;
                }
                aAnYcst.onNext(andSet);
                j10++;
            }
            if (j10 == atomicLong.get()) {
                if (checkTerminated(this.done, atomicReference.get() == null, aAnYcst, atomicReference)) {
                    return;
                }
            }
            if (j10 != 0) {
                p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eLbhX59K(atomicLong, j10);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // ju.AAnYcst
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // ju.AAnYcst
    public void onError(Throwable th2) {
        this.error = th2;
        this.done = true;
        drain();
    }

    public abstract void onNext(Object obj);

    @Override // ju.AAnYcst
    public void onSubscribe(RFQ3AA8 rfq3aa8) {
        if (Ya.AAnYcst.validate(this.upstream, rfq3aa8)) {
            this.upstream = rfq3aa8;
            this.downstream.onSubscribe(this);
            rfq3aa8.request(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // ju.RFQ3AA8
    public void request(long j10) {
        if (Ya.AAnYcst.validate(j10)) {
            p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eszJ2B0a(this.requested, j10);
            drain();
        }
    }
}
