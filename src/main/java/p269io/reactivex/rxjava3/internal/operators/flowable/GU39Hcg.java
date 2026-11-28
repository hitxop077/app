package p269io.reactivex.rxjava3.internal.operators.flowable;

import Qa.N1vNRFSd;
import Ta.LNd998w;
import java.util.concurrent.atomic.AtomicLong;
import ju.AAnYcst;
import ju.RFQ3AA8;
import kotlin.jvm.internal.LongCompanionObject;
import p269io.reactivex.rxjava3.operators.W7Cnq5;
import p269io.reactivex.rxjava3.operators.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg extends AAnYcst {
    public final Ta.MY3jR fdmP9GD;
    public final int gmzPK;
    public final LNd998w vskcqLTQ;
    public final boolean xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Ya.MY3jR implements Qa.GU39Hcg {
        private static final long serialVersionUID = -2514538129242366402L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        final AAnYcst downstream;
        Throwable error;
        final LNd998w onDropped;
        final Ta.MY3jR onOverflow;
        boolean outputFused;
        final p269io.reactivex.rxjava3.operators.LNd998w queue;
        final AtomicLong requested = new AtomicLong();
        RFQ3AA8 upstream;

        public MY3jR(AAnYcst aAnYcst, int i10, boolean z10, boolean z11, Ta.MY3jR mY3jR, LNd998w lNd998w) {
            this.downstream = aAnYcst;
            this.onOverflow = mY3jR;
            this.delayError = z11;
            this.onDropped = lNd998w;
            this.queue = z10 ? new W7Cnq5(i10) : new XbU7b(i10);
        }

        @Override // Ya.MY3jR, ju.RFQ3AA8
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        public boolean checkTerminated(boolean z10, boolean z11, AAnYcst aAnYcst) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (this.delayError) {
                if (!z11) {
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    aAnYcst.onError(th2);
                } else {
                    aAnYcst.onComplete();
                }
                return true;
            }
            Throwable th3 = this.error;
            if (th3 != null) {
                this.queue.clear();
                aAnYcst.onError(th3);
                return true;
            }
            if (!z11) {
                return false;
            }
            aAnYcst.onComplete();
            return true;
        }

        @Override // Ya.MY3jR, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public void clear() {
            this.queue.clear();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                p269io.reactivex.rxjava3.operators.LNd998w lNd998w = this.queue;
                AAnYcst aAnYcst = this.downstream;
                int iAddAndGet = 1;
                while (!checkTerminated(this.done, lNd998w.isEmpty(), aAnYcst)) {
                    long j10 = this.requested.get();
                    long j11 = 0;
                    while (j11 != j10) {
                        boolean z10 = this.done;
                        Object objPoll = lNd998w.poll();
                        boolean z11 = objPoll == null;
                        if (checkTerminated(z10, z11, aAnYcst)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        aAnYcst.onNext(objPoll);
                        j11++;
                    }
                    if (j11 == j10 && checkTerminated(this.done, lNd998w.isEmpty(), aAnYcst)) {
                        return;
                    }
                    if (j11 != 0 && j10 != LongCompanionObject.MAX_VALUE) {
                        this.requested.addAndGet(-j11);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // Ya.MY3jR, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // ju.AAnYcst
        public void onComplete() {
            this.done = true;
            if (this.outputFused) {
                this.downstream.onComplete();
            } else {
                drain();
            }
        }

        @Override // ju.AAnYcst
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (this.outputFused) {
                this.downstream.onError(th2);
            } else {
                drain();
            }
        }

        @Override // ju.AAnYcst
        public void onNext(Object obj) {
            if (this.queue.offer(obj)) {
                if (this.outputFused) {
                    this.downstream.onNext(null);
                    return;
                } else {
                    drain();
                    return;
                }
            }
            this.upstream.cancel();
            Sa.RFQ3AA8 rfq3aa8 = new Sa.RFQ3AA8("Buffer is full");
            try {
                this.onOverflow.run();
                this.onDropped.accept(obj);
            } catch (Throwable th2) {
                Sa.AAnYcst.aXYSYCVY(th2);
                rfq3aa8.initCause(th2);
            }
            onError(rfq3aa8);
        }

        @Override // ju.AAnYcst
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            if (Ya.AAnYcst.validate(this.upstream, rfq3aa8)) {
                this.upstream = rfq3aa8;
                this.downstream.onSubscribe(this);
                rfq3aa8.request(LongCompanionObject.MAX_VALUE);
            }
        }

        @Override // Ya.MY3jR, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public Object poll() {
            return this.queue.poll();
        }

        @Override // Ya.MY3jR, ju.RFQ3AA8
        public void request(long j10) {
            if (this.outputFused || !Ya.AAnYcst.validate(j10)) {
                return;
            }
            p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eszJ2B0a(this.requested, j10);
            drain();
        }

        @Override // Ya.MY3jR, p269io.reactivex.rxjava3.operators.AAnYcst
        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }
    }

    public GU39Hcg(N1vNRFSd n1vNRFSd, int i10, boolean z10, boolean z11, Ta.MY3jR mY3jR, LNd998w lNd998w) {
        super(n1vNRFSd);
        this.gmzPK = i10;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = z11;
        this.fdmP9GD = mY3jR;
        this.vskcqLTQ = lNd998w;
    }

    @Override // Qa.N1vNRFSd
    public void yxejkub(AAnYcst aAnYcst) {
        this.vo5p9AUA.uYRSwDm(new MY3jR(aAnYcst, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ));
    }
}
