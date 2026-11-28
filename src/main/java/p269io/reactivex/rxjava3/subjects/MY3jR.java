package p269io.reactivex.rxjava3.subjects;

import Qa.VI3TfJlk;
import Ra.RFQ3AA8;
import androidx.camera.view.H8UuVVi;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p269io.reactivex.rxjava3.internal.util.N1vNRFSd;
import p269io.reactivex.rxjava3.internal.util.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends LNd998w {
    public final AtomicReference fdmP9GD;
    public final ReadWriteLock gmzPK;
    public final AtomicReference njNibPNp;
    public final AtomicReference vo5p9AUA;
    public long vskcqLTQ;
    public final Lock xINpNt2d;
    public final Lock zYD7SXW6;
    public static final C1455MY3jR[] pz7TsV = new C1455MY3jR[0];
    public static final C1455MY3jR[] dNE3s = new C1455MY3jR[0];

    /* JADX INFO: renamed from: io.reactivex.rxjava3.subjects.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1455MY3jR implements RFQ3AA8, p269io.reactivex.rxjava3.internal.util.MY3jR.InterfaceC1454MY3jR {
        public boolean fdmP9GD;
        public boolean gmzPK;
        public final VI3TfJlk njNibPNp;
        public long pz7TsV;
        public final MY3jR vo5p9AUA;
        public volatile boolean vskcqLTQ;
        public p269io.reactivex.rxjava3.internal.util.MY3jR xINpNt2d;
        public boolean zYD7SXW6;

        public C1455MY3jR(VI3TfJlk vI3TfJlk, MY3jR mY3jR) {
            this.njNibPNp = vI3TfJlk;
            this.vo5p9AUA = mY3jR;
        }

        public void aXYSYCVY() {
            if (this.vskcqLTQ) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.vskcqLTQ) {
                        return;
                    }
                    if (this.gmzPK) {
                        return;
                    }
                    MY3jR mY3jR = this.vo5p9AUA;
                    Lock lock = mY3jR.zYD7SXW6;
                    lock.lock();
                    this.pz7TsV = mY3jR.vskcqLTQ;
                    Object obj = mY3jR.njNibPNp.get();
                    lock.unlock();
                    this.zYD7SXW6 = obj != null;
                    this.gmzPK = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    eLbhX59K();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            if (this.vskcqLTQ) {
                return;
            }
            this.vskcqLTQ = true;
            this.vo5p9AUA.c1pvtY(this);
        }

        public void eLbhX59K() {
            p269io.reactivex.rxjava3.internal.util.MY3jR mY3jR;
            while (!this.vskcqLTQ) {
                synchronized (this) {
                    try {
                        mY3jR = this.xINpNt2d;
                        if (mY3jR == null) {
                            this.zYD7SXW6 = false;
                            return;
                        }
                        this.xINpNt2d = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                mY3jR.eLbhX59K(this);
            }
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.vskcqLTQ;
        }

        @Override // p269io.reactivex.rxjava3.internal.util.MY3jR.InterfaceC1454MY3jR, Ta.W7Cnq5
        public boolean test(Object obj) {
            return this.vskcqLTQ || W7Cnq5.accept(obj, this.njNibPNp);
        }

        public void zDWsfFRp(Object obj, long j10) {
            if (this.vskcqLTQ) {
                return;
            }
            if (!this.fdmP9GD) {
                synchronized (this) {
                    try {
                        if (this.vskcqLTQ) {
                            return;
                        }
                        if (this.pz7TsV == j10) {
                            return;
                        }
                        if (this.zYD7SXW6) {
                            p269io.reactivex.rxjava3.internal.util.MY3jR mY3jR = this.xINpNt2d;
                            if (mY3jR == null) {
                                mY3jR = new p269io.reactivex.rxjava3.internal.util.MY3jR(4);
                                this.xINpNt2d = mY3jR;
                            }
                            mY3jR.aXYSYCVY(obj);
                            return;
                        }
                        this.gmzPK = true;
                        this.fdmP9GD = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            test(obj);
        }
    }

    public MY3jR(Object obj) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.gmzPK = reentrantReadWriteLock;
        this.zYD7SXW6 = reentrantReadWriteLock.readLock();
        this.xINpNt2d = reentrantReadWriteLock.writeLock();
        this.vo5p9AUA = new AtomicReference(pz7TsV);
        this.njNibPNp = new AtomicReference(obj);
        this.fdmP9GD = new AtomicReference();
    }

    public static MY3jR sMxPLer() {
        return new MY3jR(null);
    }

    public boolean bsO5Vo(C1455MY3jR c1455MY3jR) {
        C1455MY3jR[] c1455MY3jRArr;
        C1455MY3jR[] c1455MY3jRArr2;
        do {
            c1455MY3jRArr = (C1455MY3jR[]) this.vo5p9AUA.get();
            if (c1455MY3jRArr == dNE3s) {
                return false;
            }
            int length = c1455MY3jRArr.length;
            c1455MY3jRArr2 = new C1455MY3jR[length + 1];
            System.arraycopy(c1455MY3jRArr, 0, c1455MY3jRArr2, 0, length);
            c1455MY3jRArr2[length] = c1455MY3jR;
        } while (!H8UuVVi.eszJ2B0a(this.vo5p9AUA, c1455MY3jRArr, c1455MY3jRArr2));
        return true;
    }

    public void c1pvtY(C1455MY3jR c1455MY3jR) {
        C1455MY3jR[] c1455MY3jRArr;
        C1455MY3jR[] c1455MY3jRArr2;
        do {
            c1455MY3jRArr = (C1455MY3jR[]) this.vo5p9AUA.get();
            int length = c1455MY3jRArr.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (c1455MY3jRArr[i10] == c1455MY3jR) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                c1455MY3jRArr2 = pz7TsV;
            } else {
                C1455MY3jR[] c1455MY3jRArr3 = new C1455MY3jR[length - 1];
                System.arraycopy(c1455MY3jRArr, 0, c1455MY3jRArr3, 0, i10);
                System.arraycopy(c1455MY3jRArr, i10 + 1, c1455MY3jRArr3, i10, (length - i10) - 1);
                c1455MY3jRArr2 = c1455MY3jRArr3;
            }
        } while (!H8UuVVi.eszJ2B0a(this.vo5p9AUA, c1455MY3jRArr, c1455MY3jRArr2));
    }

    public void eImdmIyv(Object obj) {
        this.xINpNt2d.lock();
        this.vskcqLTQ++;
        this.njNibPNp.lazySet(obj);
        this.xINpNt2d.unlock();
    }

    public C1455MY3jR[] mK94T(Object obj) {
        eImdmIyv(obj);
        return (C1455MY3jR[]) this.vo5p9AUA.getAndSet(dNE3s);
    }

    @Override // Qa.VI3TfJlk
    public void onComplete() {
        if (H8UuVVi.eszJ2B0a(this.fdmP9GD, null, N1vNRFSd.eszJ2B0a)) {
            Object objComplete = W7Cnq5.complete();
            for (C1455MY3jR c1455MY3jR : mK94T(objComplete)) {
                c1455MY3jR.zDWsfFRp(objComplete, this.vskcqLTQ);
            }
        }
    }

    @Override // Qa.VI3TfJlk
    public void onError(Throwable th2) {
        N1vNRFSd.eLbhX59K(th2, "onError called with a null Throwable.");
        if (!H8UuVVi.eszJ2B0a(this.fdmP9GD, null, th2)) {
            Za.MY3jR.mTWLV(th2);
            return;
        }
        Object objError = W7Cnq5.error(th2);
        for (C1455MY3jR c1455MY3jR : mK94T(objError)) {
            c1455MY3jR.zDWsfFRp(objError, this.vskcqLTQ);
        }
    }

    @Override // Qa.VI3TfJlk
    public void onNext(Object obj) {
        N1vNRFSd.eLbhX59K(obj, "onNext called with a null value.");
        if (this.fdmP9GD.get() != null) {
            return;
        }
        Object next = W7Cnq5.next(obj);
        eImdmIyv(next);
        for (C1455MY3jR c1455MY3jR : (C1455MY3jR[]) this.vo5p9AUA.get()) {
            c1455MY3jR.zDWsfFRp(next, this.vskcqLTQ);
        }
    }

    @Override // Qa.VI3TfJlk
    public void onSubscribe(RFQ3AA8 rfq3aa8) {
        if (this.fdmP9GD.get() != null) {
            rfq3aa8.dispose();
        }
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        C1455MY3jR c1455MY3jR = new C1455MY3jR(vI3TfJlk, this);
        vI3TfJlk.onSubscribe(c1455MY3jR);
        if (bsO5Vo(c1455MY3jR)) {
            if (c1455MY3jR.vskcqLTQ) {
                c1pvtY(c1455MY3jR);
                return;
            } else {
                c1455MY3jR.aXYSYCVY();
                return;
            }
        }
        Throwable th2 = (Throwable) this.fdmP9GD.get();
        if (th2 == N1vNRFSd.eszJ2B0a) {
            vI3TfJlk.onComplete();
        } else {
            vI3TfJlk.onError(th2);
        }
    }
}
