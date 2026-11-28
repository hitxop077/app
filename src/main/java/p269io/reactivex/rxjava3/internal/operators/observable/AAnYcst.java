package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.Bv3FS;
import Qa.SFMiYa;
import Qa.VI3TfJlk;
import Qa.VVpVRy;
import Ra.RFQ3AA8;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p269io.reactivex.rxjava3.internal.util.N1vNRFSd;
import p269io.reactivex.rxjava3.operators.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends Bv3FS {
    public final SFMiYa njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicReference implements VVpVRy, RFQ3AA8 {
        private static final long serialVersionUID = -3434801548987643227L;
        final VI3TfJlk observer;

        public MY3jR(VI3TfJlk vI3TfJlk) {
            this.observer = vI3TfJlk;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            Ua.AAnYcst.dispose(this);
        }

        @Override // Qa.VVpVRy
        public boolean isDisposed() {
            return Ua.AAnYcst.isDisposed((RFQ3AA8) get());
        }

        @Override // Qa.LNd998w
        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            try {
                this.observer.onComplete();
            } finally {
                dispose();
            }
        }

        @Override // Qa.LNd998w
        public void onError(Throwable th2) {
            if (tryOnError(th2)) {
                return;
            }
            Za.MY3jR.mTWLV(th2);
        }

        @Override // Qa.LNd998w
        public void onNext(Object obj) {
            if (obj == null) {
                onError(N1vNRFSd.aXYSYCVY("onNext called with a null value."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.observer.onNext(obj);
            }
        }

        public VVpVRy serialize() {
            return new C1449AAnYcst(this);
        }

        @Override // Qa.VVpVRy
        public void setCancellable(Ta.RFQ3AA8 rfq3aa8) {
            setDisposable(new Ua.MY3jR(rfq3aa8));
        }

        @Override // Qa.VVpVRy
        public void setDisposable(RFQ3AA8 rfq3aa8) {
            Ua.AAnYcst.set(this, rfq3aa8);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", MY3jR.class.getSimpleName(), super.toString());
        }

        public boolean tryOnError(Throwable th2) {
            if (th2 == null) {
                th2 = N1vNRFSd.aXYSYCVY("onError called with a null Throwable.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.observer.onError(th2);
                return true;
            } finally {
                dispose();
            }
        }
    }

    public AAnYcst(SFMiYa sFMiYa) {
        this.njNibPNp = sFMiYa;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        MY3jR mY3jR = new MY3jR(vI3TfJlk);
        vI3TfJlk.onSubscribe(mY3jR);
        try {
            this.njNibPNp.eszJ2B0a(mY3jR);
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            mY3jR.onError(th2);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1449AAnYcst extends AtomicInteger implements VVpVRy {
        private static final long serialVersionUID = 4883307006032401862L;
        volatile boolean done;
        final VVpVRy emitter;
        final p269io.reactivex.rxjava3.internal.util.AAnYcst errors = new p269io.reactivex.rxjava3.internal.util.AAnYcst();
        final W7Cnq5 queue = new W7Cnq5(16);

        public C1449AAnYcst(VVpVRy vVpVRy) {
            this.emitter = vVpVRy;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            VVpVRy vVpVRy = this.emitter;
            W7Cnq5 w7Cnq5 = this.queue;
            p269io.reactivex.rxjava3.internal.util.AAnYcst aAnYcst = this.errors;
            int iAddAndGet = 1;
            while (!vVpVRy.isDisposed()) {
                if (aAnYcst.get() != null) {
                    w7Cnq5.clear();
                    aAnYcst.tryTerminateConsumer(vVpVRy);
                    return;
                }
                boolean z10 = this.done;
                Object objPoll = w7Cnq5.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    vVpVRy.onComplete();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    vVpVRy.onNext(objPoll);
                }
            }
            w7Cnq5.clear();
        }

        @Override // Qa.VVpVRy
        public boolean isDisposed() {
            return this.emitter.isDisposed();
        }

        @Override // Qa.LNd998w
        public void onComplete() {
            if (this.done || this.emitter.isDisposed()) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // Qa.LNd998w
        public void onError(Throwable th2) {
            if (tryOnError(th2)) {
                return;
            }
            Za.MY3jR.mTWLV(th2);
        }

        @Override // Qa.LNd998w
        public void onNext(Object obj) {
            if (this.done || this.emitter.isDisposed()) {
                return;
            }
            if (obj == null) {
                onError(N1vNRFSd.aXYSYCVY("onNext called with a null value."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.emitter.onNext(obj);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                W7Cnq5 w7Cnq5 = this.queue;
                synchronized (w7Cnq5) {
                    w7Cnq5.offer(obj);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        @Override // Qa.VVpVRy
        public void setCancellable(Ta.RFQ3AA8 rfq3aa8) {
            this.emitter.setCancellable(rfq3aa8);
        }

        @Override // Qa.VVpVRy
        public void setDisposable(RFQ3AA8 rfq3aa8) {
            this.emitter.setDisposable(rfq3aa8);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.emitter.toString();
        }

        public boolean tryOnError(Throwable th2) {
            if (!this.done && !this.emitter.isDisposed()) {
                if (th2 == null) {
                    th2 = N1vNRFSd.aXYSYCVY("onError called with a null Throwable.");
                }
                if (this.errors.tryAddThrowable(th2)) {
                    this.done = true;
                    drain();
                    return true;
                }
            }
            return false;
        }

        public VVpVRy serialize() {
            return this;
        }
    }
}
