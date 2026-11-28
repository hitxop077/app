package p269io.reactivex.rxjava3.internal.operators.flowable;

import Qa.GU39Hcg;
import Qa.Gyx10a;
import java.util.concurrent.atomic.AtomicLong;
import ju.RFQ3AA8;
import kotlin.jvm.internal.LongCompanionObject;
import p269io.reactivex.rxjava3.operators.N1vNRFSd;
import p269io.reactivex.rxjava3.operators.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 extends p269io.reactivex.rxjava3.internal.operators.flowable.AAnYcst {
    public final Gyx10a gmzPK;
    public final int xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        private static final long serialVersionUID = -4547113800637756442L;
        final ju.AAnYcst downstream;

        public AAnYcst(ju.AAnYcst aAnYcst, Gyx10a.AAnYcst aAnYcst2, boolean z10, int i10) {
            super(aAnYcst2, z10, i10);
            this.downstream = aAnYcst;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.W7Cnq5.MY3jR, ju.AAnYcst
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            if (Ya.AAnYcst.validate(this.upstream, rfq3aa8)) {
                this.upstream = rfq3aa8;
                if (rfq3aa8 instanceof p269io.reactivex.rxjava3.operators.RFQ3AA8) {
                    p269io.reactivex.rxjava3.operators.RFQ3AA8 rfq3aa9 = (p269io.reactivex.rxjava3.operators.RFQ3AA8) rfq3aa8;
                    int iRequestFusion = rfq3aa9.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = rfq3aa9;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = 2;
                        this.queue = rfq3aa9;
                        this.downstream.onSubscribe(this);
                        rfq3aa8.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new XbU7b(this.prefetch);
                this.downstream.onSubscribe(this);
                rfq3aa8.request(this.prefetch);
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.W7Cnq5.MY3jR, Ya.MY3jR, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public Object poll() throws Throwable {
            Object objPoll = this.queue.poll();
            if (objPoll != null && this.sourceMode != 1) {
                long j10 = this.produced + 1;
                if (j10 == this.limit) {
                    this.produced = 0L;
                    this.upstream.request(j10);
                    return objPoll;
                }
                this.produced = j10;
            }
            return objPoll;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.W7Cnq5.MY3jR
        public void runAsync() {
            ju.AAnYcst aAnYcst = this.downstream;
            N1vNRFSd n1vNRFSd = this.queue;
            long j10 = this.produced;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.requested.get();
                while (j10 != jAddAndGet) {
                    boolean z10 = this.done;
                    try {
                        Object objPoll = n1vNRFSd.poll();
                        boolean z11 = objPoll == null;
                        if (checkTerminated(z10, z11, aAnYcst)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        aAnYcst.onNext(objPoll);
                        j10++;
                        if (j10 == this.limit) {
                            if (jAddAndGet != LongCompanionObject.MAX_VALUE) {
                                jAddAndGet = this.requested.addAndGet(-j10);
                            }
                            this.upstream.request(j10);
                            j10 = 0;
                        }
                    } catch (Throwable th2) {
                        Sa.AAnYcst.aXYSYCVY(th2);
                        this.cancelled = true;
                        this.upstream.cancel();
                        n1vNRFSd.clear();
                        aAnYcst.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
                if (j10 == jAddAndGet && checkTerminated(this.done, n1vNRFSd.isEmpty(), aAnYcst)) {
                    return;
                }
                int i10 = get();
                if (iAddAndGet == i10) {
                    this.produced = j10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i10;
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.W7Cnq5.MY3jR
        public void runBackfused() {
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z10 = this.done;
                this.downstream.onNext(null);
                if (z10) {
                    this.cancelled = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.W7Cnq5.MY3jR
        public void runSync() {
            ju.AAnYcst aAnYcst = this.downstream;
            N1vNRFSd n1vNRFSd = this.queue;
            long j10 = this.produced;
            int iAddAndGet = 1;
            do {
                long j11 = this.requested.get();
                while (j10 != j11) {
                    try {
                        Object objPoll = n1vNRFSd.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (objPoll == null) {
                            this.cancelled = true;
                            aAnYcst.onComplete();
                            this.worker.dispose();
                            return;
                        }
                        aAnYcst.onNext(objPoll);
                        j10++;
                    } catch (Throwable th2) {
                        Sa.AAnYcst.aXYSYCVY(th2);
                        this.cancelled = true;
                        this.upstream.cancel();
                        aAnYcst.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (n1vNRFSd.isEmpty()) {
                    this.cancelled = true;
                    aAnYcst.onComplete();
                    this.worker.dispose();
                    return;
                }
                this.produced = j10;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Ya.MY3jR implements GU39Hcg, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int limit;
        boolean outputFused;
        final int prefetch;
        long produced;
        N1vNRFSd queue;
        final AtomicLong requested = new AtomicLong();
        int sourceMode;
        RFQ3AA8 upstream;
        final Gyx10a.AAnYcst worker;

        public MY3jR(Gyx10a.AAnYcst aAnYcst, boolean z10, int i10) {
            this.worker = aAnYcst;
            this.delayError = z10;
            this.prefetch = i10;
            this.limit = i10 - (i10 >> 2);
        }

        @Override // Ya.MY3jR, ju.RFQ3AA8
        public final void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        public final boolean checkTerminated(boolean z10, boolean z11, ju.AAnYcst aAnYcst) {
            if (this.cancelled) {
                clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (this.delayError) {
                if (!z11) {
                    return false;
                }
                this.cancelled = true;
                Throwable th2 = this.error;
                if (th2 != null) {
                    aAnYcst.onError(th2);
                } else {
                    aAnYcst.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            Throwable th3 = this.error;
            if (th3 != null) {
                this.cancelled = true;
                clear();
                aAnYcst.onError(th3);
                this.worker.dispose();
                return true;
            }
            if (!z11) {
                return false;
            }
            this.cancelled = true;
            aAnYcst.onComplete();
            this.worker.dispose();
            return true;
        }

        @Override // Ya.MY3jR, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public final void clear() {
            this.queue.clear();
        }

        @Override // Ya.MY3jR, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public final boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // ju.AAnYcst
        public final void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            trySchedule();
        }

        @Override // ju.AAnYcst
        public final void onError(Throwable th2) {
            if (this.done) {
                Za.MY3jR.mTWLV(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            trySchedule();
        }

        @Override // ju.AAnYcst
        public final void onNext(Object obj) {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 2) {
                trySchedule();
                return;
            }
            if (!this.queue.offer(obj)) {
                this.upstream.cancel();
                this.error = new Sa.XbU7b();
                this.done = true;
            }
            trySchedule();
        }

        public abstract /* synthetic */ void onSubscribe(RFQ3AA8 rfq3aa8);

        @Override // Ya.MY3jR, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public abstract /* synthetic */ Object poll() throws Throwable;

        @Override // Ya.MY3jR, ju.RFQ3AA8
        public final void request(long j10) {
            if (Ya.AAnYcst.validate(j10)) {
                p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eszJ2B0a(this.requested, j10);
                trySchedule();
            }
        }

        @Override // Ya.MY3jR, p269io.reactivex.rxjava3.operators.AAnYcst
        public final int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.outputFused) {
                runBackfused();
            } else if (this.sourceMode == 1) {
                runSync();
            } else {
                runAsync();
            }
        }

        public abstract void runAsync();

        public abstract void runBackfused();

        public abstract void runSync();

        public final void trySchedule() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.worker.eLbhX59K(this);
        }
    }

    public W7Cnq5(Qa.N1vNRFSd n1vNRFSd, Gyx10a gyx10a, boolean z10, int i10) {
        super(n1vNRFSd);
        this.gmzPK = gyx10a;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = i10;
    }

    @Override // Qa.N1vNRFSd
    public void yxejkub(ju.AAnYcst aAnYcst) {
        this.vo5p9AUA.uYRSwDm(new AAnYcst(aAnYcst, this.gmzPK.eLbhX59K(), this.zYD7SXW6, this.xINpNt2d));
    }
}
