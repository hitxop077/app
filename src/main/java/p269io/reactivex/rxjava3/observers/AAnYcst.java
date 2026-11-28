package p269io.reactivex.rxjava3.observers;

import Qa.VI3TfJlk;
import Ra.RFQ3AA8;
import p269io.reactivex.rxjava3.internal.util.MY3jR;
import p269io.reactivex.rxjava3.internal.util.N1vNRFSd;
import p269io.reactivex.rxjava3.internal.util.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements VI3TfJlk, RFQ3AA8 {
    public volatile boolean fdmP9GD;
    public RFQ3AA8 gmzPK;
    public final VI3TfJlk njNibPNp;
    public final boolean vo5p9AUA;
    public MY3jR xINpNt2d;
    public boolean zYD7SXW6;

    public AAnYcst(VI3TfJlk vI3TfJlk) {
        this(vI3TfJlk, false);
    }

    public void aXYSYCVY() {
        MY3jR mY3jR;
        do {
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
        } while (!mY3jR.eszJ2B0a(this.njNibPNp));
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        this.fdmP9GD = true;
        this.gmzPK.dispose();
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return this.gmzPK.isDisposed();
    }

    @Override // Qa.VI3TfJlk
    public void onComplete() {
        if (this.fdmP9GD) {
            return;
        }
        synchronized (this) {
            try {
                if (this.fdmP9GD) {
                    return;
                }
                if (!this.zYD7SXW6) {
                    this.fdmP9GD = true;
                    this.zYD7SXW6 = true;
                    this.njNibPNp.onComplete();
                } else {
                    MY3jR mY3jR = this.xINpNt2d;
                    if (mY3jR == null) {
                        mY3jR = new MY3jR(4);
                        this.xINpNt2d = mY3jR;
                    }
                    mY3jR.aXYSYCVY(W7Cnq5.complete());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Qa.VI3TfJlk
    public void onError(Throwable th2) {
        if (this.fdmP9GD) {
            Za.MY3jR.mTWLV(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.fdmP9GD) {
                    if (this.zYD7SXW6) {
                        this.fdmP9GD = true;
                        MY3jR mY3jR = this.xINpNt2d;
                        if (mY3jR == null) {
                            mY3jR = new MY3jR(4);
                            this.xINpNt2d = mY3jR;
                        }
                        Object objError = W7Cnq5.error(th2);
                        if (this.vo5p9AUA) {
                            mY3jR.aXYSYCVY(objError);
                        } else {
                            mY3jR.zDWsfFRp(objError);
                        }
                        return;
                    }
                    this.fdmP9GD = true;
                    this.zYD7SXW6 = true;
                    z10 = false;
                }
                if (z10) {
                    Za.MY3jR.mTWLV(th2);
                } else {
                    this.njNibPNp.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // Qa.VI3TfJlk
    public void onNext(Object obj) {
        if (this.fdmP9GD) {
            return;
        }
        if (obj == null) {
            this.gmzPK.dispose();
            onError(N1vNRFSd.aXYSYCVY("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.fdmP9GD) {
                    return;
                }
                if (!this.zYD7SXW6) {
                    this.zYD7SXW6 = true;
                    this.njNibPNp.onNext(obj);
                    aXYSYCVY();
                } else {
                    MY3jR mY3jR = this.xINpNt2d;
                    if (mY3jR == null) {
                        mY3jR = new MY3jR(4);
                        this.xINpNt2d = mY3jR;
                    }
                    mY3jR.aXYSYCVY(W7Cnq5.next(obj));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Qa.VI3TfJlk
    public void onSubscribe(RFQ3AA8 rfq3aa8) {
        if (Ua.AAnYcst.validate(this.gmzPK, rfq3aa8)) {
            this.gmzPK = rfq3aa8;
            this.njNibPNp.onSubscribe(this);
        }
    }

    public AAnYcst(VI3TfJlk vI3TfJlk, boolean z10) {
        this.njNibPNp = vI3TfJlk;
        this.vo5p9AUA = z10;
    }
}
