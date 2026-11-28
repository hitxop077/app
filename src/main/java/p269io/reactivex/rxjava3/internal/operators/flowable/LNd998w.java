package p269io.reactivex.rxjava3.internal.operators.flowable;

import Qa.GU39Hcg;
import Qa.JQAVH;
import Qa.Lx1jI;
import Ta.N1vNRFSd;
import androidx.camera.view.H8UuVVi;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ju.AAnYcst;
import ju.RFQ3AA8;
import kotlin.jvm.internal.LongCompanionObject;
import p269io.reactivex.rxjava3.operators.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends AAnYcst {
    public final N1vNRFSd gmzPK;
    public final int xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicInteger implements GU39Hcg, RFQ3AA8 {
        private static final long serialVersionUID = 8600231336733376951L;
        volatile boolean cancelled;
        final boolean delayErrors;
        final AAnYcst downstream;
        final N1vNRFSd mapper;
        final int maxConcurrency;
        RFQ3AA8 upstream;
        final AtomicLong requested = new AtomicLong();
        final Ra.AAnYcst set = new Ra.AAnYcst();
        final p269io.reactivex.rxjava3.internal.util.AAnYcst errors = new p269io.reactivex.rxjava3.internal.util.AAnYcst();
        final AtomicInteger active = new AtomicInteger(1);
        final AtomicReference<W7Cnq5> queue = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final class C1446MY3jR extends AtomicReference implements JQAVH, Ra.RFQ3AA8 {
            private static final long serialVersionUID = -502562646270949838L;

            public C1446MY3jR() {
            }

            @Override // Ra.RFQ3AA8
            public void dispose() {
                Ua.AAnYcst.dispose(this);
            }

            @Override // Ra.RFQ3AA8
            public boolean isDisposed() {
                return Ua.AAnYcst.isDisposed((Ra.RFQ3AA8) get());
            }

            @Override // Qa.JQAVH
            public void onComplete() {
                MY3jR.this.innerComplete(this);
            }

            @Override // Qa.JQAVH
            public void onError(Throwable th2) {
                MY3jR.this.innerError(this, th2);
            }

            @Override // Qa.JQAVH
            public void onSubscribe(Ra.RFQ3AA8 rfq3aa8) {
                Ua.AAnYcst.setOnce(this, rfq3aa8);
            }

            @Override // Qa.JQAVH
            public void onSuccess(Object obj) {
                MY3jR.this.innerSuccess(this, obj);
            }
        }

        public MY3jR(AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, boolean z10, int i10) {
            this.downstream = aAnYcst;
            this.mapper = n1vNRFSd;
            this.delayErrors = z10;
            this.maxConcurrency = i10;
        }

        public static boolean checkTerminate(boolean z10, W7Cnq5 w7Cnq5) {
            if (z10) {
                return w7Cnq5 == null || w7Cnq5.isEmpty();
            }
            return false;
        }

        @Override // ju.RFQ3AA8
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.set.dispose();
            this.errors.tryTerminateAndReport();
        }

        public void clear() {
            W7Cnq5 w7Cnq5 = this.queue.get();
            if (w7Cnq5 != null) {
                w7Cnq5.clear();
            }
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            AAnYcst aAnYcst = this.downstream;
            AtomicInteger atomicInteger = this.active;
            AtomicReference<W7Cnq5> atomicReference = this.queue;
            int iAddAndGet = 1;
            do {
                long j10 = this.requested.get();
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        break;
                    }
                    if (this.cancelled) {
                        clear();
                        return;
                    }
                    if (!this.delayErrors && ((Throwable) this.errors.get()) != null) {
                        clear();
                        this.errors.tryTerminateConsumer(aAnYcst);
                        return;
                    }
                    boolean z10 = atomicInteger.get() == 0;
                    W7Cnq5 w7Cnq5 = atomicReference.get();
                    Object objPoll = w7Cnq5 != null ? w7Cnq5.poll() : null;
                    boolean z11 = objPoll == null;
                    if (z10 && z11) {
                        this.errors.tryTerminateConsumer(aAnYcst);
                        return;
                    } else {
                        if (z11) {
                            break;
                        }
                        aAnYcst.onNext(objPoll);
                        j11++;
                    }
                }
                if (j11 == j10) {
                    if (this.cancelled) {
                        clear();
                        return;
                    }
                    if (!this.delayErrors && ((Throwable) this.errors.get()) != null) {
                        clear();
                        this.errors.tryTerminateConsumer(aAnYcst);
                        return;
                    }
                    boolean z12 = atomicInteger.get() == 0;
                    W7Cnq5 w7Cnq6 = atomicReference.get();
                    boolean z13 = w7Cnq6 == null || w7Cnq6.isEmpty();
                    if (z12 && z13) {
                        this.errors.tryTerminateConsumer(aAnYcst);
                        return;
                    }
                }
                if (j11 != 0) {
                    p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eLbhX59K(this.requested, j11);
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(j11);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public W7Cnq5 getOrCreateQueue() {
            W7Cnq5 w7Cnq5 = this.queue.get();
            if (w7Cnq5 != null) {
                return w7Cnq5;
            }
            W7Cnq5 w7Cnq6 = new W7Cnq5(Qa.N1vNRFSd.aXYSYCVY());
            return H8UuVVi.eszJ2B0a(this.queue, null, w7Cnq6) ? w7Cnq6 : this.queue.get();
        }

        public void innerComplete(io.reactivex.rxjava3.internal.operators.flowable.LNd998w$MY3jR.MY3jR mY3jR) {
            this.set.eLbhX59K(mY3jR);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    if (checkTerminate(this.active.decrementAndGet() == 0, this.queue.get())) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(1L);
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    drainLoop();
                    return;
                }
            }
            this.active.decrementAndGet();
            if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1L);
            }
            drain();
        }

        public void innerError(io.reactivex.rxjava3.internal.operators.flowable.LNd998w$MY3jR.MY3jR mY3jR, Throwable th2) {
            this.set.eLbhX59K(mY3jR);
            if (this.errors.tryAddThrowableOrReport(th2)) {
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    this.set.dispose();
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(1L);
                }
                this.active.decrementAndGet();
                drain();
            }
        }

        /* JADX WARN: Code duplicated, block: B:28:0x006a  */
        /* JADX WARN: Code duplicated, block: B:34:0x007e A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public void innerSuccess(io.reactivex.rxjava3.internal.operators.flowable.LNd998w$MY3jR.MY3jR mY3jR, Object obj) {
            W7Cnq5 orCreateQueue;
            this.set.eLbhX59K(mY3jR);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z10 = this.active.decrementAndGet() == 0;
                    if (this.requested.get() != 0) {
                        this.downstream.onNext(obj);
                        if (checkTerminate(z10, this.queue.get())) {
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        } else {
                            p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eLbhX59K(this.requested, 1L);
                            if (this.maxConcurrency != Integer.MAX_VALUE) {
                                this.upstream.request(1L);
                            }
                        }
                    } else {
                        W7Cnq5 orCreateQueue2 = getOrCreateQueue();
                        synchronized (orCreateQueue2) {
                            orCreateQueue2.offer(obj);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    orCreateQueue = getOrCreateQueue();
                    synchronized (orCreateQueue) {
                        orCreateQueue.offer(obj);
                    }
                    this.active.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                orCreateQueue = getOrCreateQueue();
                synchronized (orCreateQueue) {
                    orCreateQueue.offer(obj);
                    this.active.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            drainLoop();
        }

        @Override // ju.AAnYcst
        public void onComplete() {
            this.active.decrementAndGet();
            drain();
        }

        @Override // ju.AAnYcst
        public void onError(Throwable th2) {
            this.active.decrementAndGet();
            if (this.errors.tryAddThrowableOrReport(th2)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                drain();
            }
        }

        @Override // ju.AAnYcst
        public void onNext(Object obj) {
            try {
                Object objApply = this.mapper.apply(obj);
                Objects.requireNonNull(objApply, "The mapper returned a null MaybeSource");
                Lx1jI lx1jI = (Lx1jI) objApply;
                this.active.getAndIncrement();
                C1446MY3jR c1446MY3jR = new C1446MY3jR();
                if (this.cancelled || !this.set.zDWsfFRp(c1446MY3jR)) {
                    return;
                }
                lx1jI.eszJ2B0a(c1446MY3jR);
            } catch (Throwable th2) {
                Sa.AAnYcst.aXYSYCVY(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }

        @Override // ju.AAnYcst
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            if (Ya.AAnYcst.validate(this.upstream, rfq3aa8)) {
                this.upstream = rfq3aa8;
                this.downstream.onSubscribe(this);
                int i10 = this.maxConcurrency;
                if (i10 == Integer.MAX_VALUE) {
                    rfq3aa8.request(LongCompanionObject.MAX_VALUE);
                } else {
                    rfq3aa8.request(i10);
                }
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

    public LNd998w(Qa.N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, boolean z10, int i10) {
        super(n1vNRFSd);
        this.gmzPK = n1vNRFSd2;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = i10;
    }

    @Override // Qa.N1vNRFSd
    public void yxejkub(AAnYcst aAnYcst) {
        this.vo5p9AUA.uYRSwDm(new MY3jR(aAnYcst, this.gmzPK, this.zYD7SXW6, this.xINpNt2d));
    }
}
