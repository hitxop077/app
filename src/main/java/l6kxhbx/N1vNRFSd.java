package l6kxhbx;

import android.os.Looper;
import android.util.AndroidRuntimeException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends AAnYcst {
    public XbU7b eTQUrp;
    public float nyeBEo;
    public boolean wtGiK9b;

    public N1vNRFSd(LNd998w lNd998w) {
        super(lNd998w);
        this.eTQUrp = null;
        this.nyeBEo = Float.MAX_VALUE;
        this.wtGiK9b = false;
    }

    public final void bsO5Vo() {
        XbU7b xbU7b = this.eTQUrp;
        if (xbU7b == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dEszJ2B0a = xbU7b.eszJ2B0a();
        if (dEszJ2B0a > this.dUI84) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dEszJ2B0a < this.oZ7qYn) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    public void c1pvtY() {
        if (!oyaOvpOs()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.osx7Pl0E) {
            this.wtGiK9b = true;
        }
    }

    @Override // l6kxhbx.AAnYcst
    public boolean jAM6dcNA(long j10) {
        if (this.wtGiK9b) {
            float f10 = this.nyeBEo;
            if (f10 != Float.MAX_VALUE) {
                this.eTQUrp.ivfTYNl(f10);
                this.nyeBEo = Float.MAX_VALUE;
            }
            this.aXYSYCVY = this.eTQUrp.eszJ2B0a();
            this.eszJ2B0a = 0.0f;
            this.wtGiK9b = false;
            return true;
        }
        if (this.nyeBEo != Float.MAX_VALUE) {
            this.eTQUrp.eszJ2B0a();
            long j11 = j10 / 2;
            AAnYcst.VI3TfJlk vI3TfJlkOZ7qYn = this.eTQUrp.oZ7qYn(this.aXYSYCVY, this.eszJ2B0a, j11);
            this.eTQUrp.ivfTYNl(this.nyeBEo);
            this.nyeBEo = Float.MAX_VALUE;
            AAnYcst.VI3TfJlk vI3TfJlkOZ7qYn2 = this.eTQUrp.oZ7qYn(vI3TfJlkOZ7qYn.eszJ2B0a, vI3TfJlkOZ7qYn.aXYSYCVY, j11);
            this.aXYSYCVY = vI3TfJlkOZ7qYn2.eszJ2B0a;
            this.eszJ2B0a = vI3TfJlkOZ7qYn2.aXYSYCVY;
        } else {
            AAnYcst.VI3TfJlk vI3TfJlkOZ7qYn3 = this.eTQUrp.oZ7qYn(this.aXYSYCVY, this.eszJ2B0a, j10);
            this.aXYSYCVY = vI3TfJlkOZ7qYn3.eszJ2B0a;
            this.eszJ2B0a = vI3TfJlkOZ7qYn3.aXYSYCVY;
        }
        float fMax = Math.max(this.aXYSYCVY, this.oZ7qYn);
        this.aXYSYCVY = fMax;
        float fMin = Math.min(fMax, this.dUI84);
        this.aXYSYCVY = fMin;
        if (!n84TFkA9(fMin, this.eszJ2B0a)) {
            return false;
        }
        this.aXYSYCVY = this.eTQUrp.eszJ2B0a();
        this.eszJ2B0a = 0.0f;
        return true;
    }

    @Override // l6kxhbx.AAnYcst
    public void mTWLV() {
        bsO5Vo();
        this.eTQUrp.dUI84(osx7Pl0E());
        super.mTWLV();
    }

    public boolean n84TFkA9(float f10, float f11) {
        return this.eTQUrp.eLbhX59K(f10, f11);
    }

    public boolean oyaOvpOs() {
        return this.eTQUrp.aXYSYCVY > 0.0d;
    }

    public void rtsRj(float f10) {
        if (dUI84()) {
            this.nyeBEo = f10;
            return;
        }
        if (this.eTQUrp == null) {
            this.eTQUrp = new XbU7b(f10);
        }
        this.eTQUrp.ivfTYNl(f10);
        mTWLV();
    }

    public N1vNRFSd sMxPLer(XbU7b xbU7b) {
        this.eTQUrp = xbU7b;
        return this;
    }

    public N1vNRFSd(Object obj, RFQ3AA8 rfq3aa8) {
        super(obj, rfq3aa8);
        this.eTQUrp = null;
        this.nyeBEo = Float.MAX_VALUE;
        this.wtGiK9b = false;
    }

    @Override // l6kxhbx.AAnYcst
    public void yxejkub(float f10) {
    }
}
