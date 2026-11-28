package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.Gyx10a;
import Qa.U080F;
import Qa.VI3TfJlk;
import Ra.RFQ3AA8;
import p269io.reactivex.rxjava3.internal.observers.AAnYcst;
import p269io.reactivex.rxjava3.internal.schedulers.VVpVRy;
import p269io.reactivex.rxjava3.operators.N1vNRFSd;
import p269io.reactivex.rxjava3.operators.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW extends p269io.reactivex.rxjava3.internal.operators.observable.MY3jR {
    public final boolean gmzPK;
    public final Gyx10a vo5p9AUA;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst implements VI3TfJlk, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        final int bufferSize;
        final boolean delayError;
        volatile boolean disposed;
        volatile boolean done;
        final VI3TfJlk downstream;
        Throwable error;
        boolean outputFused;
        N1vNRFSd queue;
        int sourceMode;
        RFQ3AA8 upstream;
        final Gyx10a.AAnYcst worker;

        public MY3jR(VI3TfJlk vI3TfJlk, Gyx10a.AAnYcst aAnYcst, boolean z10, int i10) {
            this.downstream = vI3TfJlk;
            this.worker = aAnYcst;
            this.delayError = z10;
            this.bufferSize = i10;
        }

        public boolean checkTerminated(boolean z10, boolean z11, VI3TfJlk vI3TfJlk) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th2 = this.error;
            if (this.delayError) {
                if (!z11) {
                    return false;
                }
                this.disposed = true;
                if (th2 != null) {
                    vI3TfJlk.onError(th2);
                } else {
                    vI3TfJlk.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            if (th2 != null) {
                this.disposed = true;
                this.queue.clear();
                vI3TfJlk.onError(th2);
                this.worker.dispose();
                return true;
            }
            if (!z11) {
                return false;
            }
            this.disposed = true;
            vI3TfJlk.onComplete();
            this.worker.dispose();
            return true;
        }

        @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public void clear() {
            this.queue.clear();
        }

        @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, Ra.RFQ3AA8
        public void dispose() {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        public void drainFused() {
            int iAddAndGet = 1;
            while (!this.disposed) {
                boolean z10 = this.done;
                Throwable th2 = this.error;
                if (!this.delayError && z10 && th2 != null) {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if (z10) {
                    this.disposed = true;
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        this.downstream.onError(th3);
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

        public void drainNormal() {
            N1vNRFSd n1vNRFSd = this.queue;
            VI3TfJlk vI3TfJlk = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminated(this.done, n1vNRFSd.isEmpty(), vI3TfJlk)) {
                while (true) {
                    boolean z10 = this.done;
                    try {
                        Object objPoll = n1vNRFSd.poll();
                        boolean z11 = objPoll == null;
                        if (checkTerminated(z10, z11, vI3TfJlk)) {
                            return;
                        }
                        if (z11) {
                            break;
                        } else {
                            vI3TfJlk.onNext(objPoll);
                        }
                    } catch (Throwable th2) {
                        Sa.AAnYcst.aXYSYCVY(th2);
                        this.disposed = true;
                        this.upstream.dispose();
                        n1vNRFSd.clear();
                        vI3TfJlk.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            schedule();
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable th2) {
            if (this.done) {
                Za.MY3jR.mTWLV(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            schedule();
        }

        @Override // Qa.VI3TfJlk
        public void onNext(Object obj) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 2) {
                this.queue.offer(obj);
            }
            schedule();
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            if (Ua.AAnYcst.validate(this.upstream, rfq3aa8)) {
                this.upstream = rfq3aa8;
                if (rfq3aa8 instanceof p269io.reactivex.rxjava3.operators.MY3jR) {
                    p269io.reactivex.rxjava3.operators.MY3jR mY3jR = (p269io.reactivex.rxjava3.operators.MY3jR) rfq3aa8;
                    int iRequestFusion = mY3jR.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = mY3jR;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        schedule();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = mY3jR;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new W7Cnq5(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, p269io.reactivex.rxjava3.operators.N1vNRFSd
        public Object poll() throws Throwable {
            return this.queue.poll();
        }

        @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, p269io.reactivex.rxjava3.operators.AAnYcst
        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        public void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.eLbhX59K(this);
            }
        }
    }

    public HicDZW(U080F u080f, Gyx10a gyx10a, boolean z10, int i10) {
        super(u080f);
        this.vo5p9AUA = gyx10a;
        this.gmzPK = z10;
        this.zYD7SXW6 = i10;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        Gyx10a gyx10a = this.vo5p9AUA;
        if (gyx10a instanceof VVpVRy) {
            this.njNibPNp.eszJ2B0a(vI3TfJlk);
        } else {
            this.njNibPNp.eszJ2B0a(new MY3jR(vI3TfJlk, gyx10a.eLbhX59K(), this.gmzPK, this.zYD7SXW6));
        }
    }
}
