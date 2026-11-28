package bdf11f7;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public final LNd998w eLbhX59K;
    public j87p84j.RFQ3AA8 ivfTYNl;
    public final List eszJ2B0a = new ArrayList(1);
    public boolean aXYSYCVY = false;
    public float zDWsfFRp = 0.0f;
    public Object osx7Pl0E = null;
    public float dUI84 = -1.0f;
    public float oZ7qYn = -1.0f;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void osx7Pl0E();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        float aXYSYCVY();

        boolean eLbhX59K(float f10);

        j87p84j.MY3jR eszJ2B0a();

        boolean isEmpty();

        float ivfTYNl();

        boolean zDWsfFRp(float f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements LNd998w {
        public final List eszJ2B0a;
        public j87p84j.MY3jR eLbhX59K = null;
        public float zDWsfFRp = -1.0f;
        public j87p84j.MY3jR aXYSYCVY = osx7Pl0E(0.0f);

        public N1vNRFSd(List list) {
            this.eszJ2B0a = list;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public float aXYSYCVY() {
            return ((j87p84j.MY3jR) this.eszJ2B0a.get(0)).osx7Pl0E();
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public boolean eLbhX59K(float f10) {
            j87p84j.MY3jR mY3jR = this.eLbhX59K;
            j87p84j.MY3jR mY3jR2 = this.aXYSYCVY;
            if (mY3jR == mY3jR2 && this.zDWsfFRp == f10) {
                return true;
            }
            this.eLbhX59K = mY3jR2;
            this.zDWsfFRp = f10;
            return false;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public j87p84j.MY3jR eszJ2B0a() {
            return this.aXYSYCVY;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public boolean isEmpty() {
            return false;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public float ivfTYNl() {
            List list = this.eszJ2B0a;
            return ((j87p84j.MY3jR) list.get(list.size() - 1)).eLbhX59K();
        }

        public final j87p84j.MY3jR osx7Pl0E(float f10) {
            List list = this.eszJ2B0a;
            j87p84j.MY3jR mY3jR = (j87p84j.MY3jR) list.get(list.size() - 1);
            if (f10 >= mY3jR.osx7Pl0E()) {
                return mY3jR;
            }
            for (int size = this.eszJ2B0a.size() - 2; size >= 1; size--) {
                j87p84j.MY3jR mY3jR2 = (j87p84j.MY3jR) this.eszJ2B0a.get(size);
                if (this.aXYSYCVY != mY3jR2 && mY3jR2.eszJ2B0a(f10)) {
                    return mY3jR2;
                }
            }
            return (j87p84j.MY3jR) this.eszJ2B0a.get(0);
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public boolean zDWsfFRp(float f10) {
            if (this.aXYSYCVY.eszJ2B0a(f10)) {
                return !this.aXYSYCVY.rjljd6i();
            }
            this.aXYSYCVY = osx7Pl0E(f10);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class RFQ3AA8 implements LNd998w {
        public RFQ3AA8() {
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public float aXYSYCVY() {
            return 0.0f;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public boolean eLbhX59K(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public j87p84j.MY3jR eszJ2B0a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public boolean isEmpty() {
            return true;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public float ivfTYNl() {
            return 1.0f;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public boolean zDWsfFRp(float f10) {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements LNd998w {
        public float aXYSYCVY = -1.0f;
        public final j87p84j.MY3jR eszJ2B0a;

        public XbU7b(List list) {
            this.eszJ2B0a = (j87p84j.MY3jR) list.get(0);
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public float aXYSYCVY() {
            return this.eszJ2B0a.osx7Pl0E();
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public boolean eLbhX59K(float f10) {
            if (this.aXYSYCVY == f10) {
                return true;
            }
            this.aXYSYCVY = f10;
            return false;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public j87p84j.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public boolean isEmpty() {
            return false;
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public float ivfTYNl() {
            return this.eszJ2B0a.eLbhX59K();
        }

        @Override // bdf11f7.MY3jR.LNd998w
        public boolean zDWsfFRp(float f10) {
            return !this.eszJ2B0a.rjljd6i();
        }
    }

    public MY3jR(List list) {
        this.eLbhX59K = mTWLV(list);
    }

    public static LNd998w mTWLV(List list) {
        if (list.isEmpty()) {
            return new RFQ3AA8();
        }
        return list.size() == 1 ? new XbU7b(list) : new N1vNRFSd(list);
    }

    public j87p84j.MY3jR aXYSYCVY() {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        j87p84j.MY3jR mY3jREszJ2B0a = this.eLbhX59K.eszJ2B0a();
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return mY3jREszJ2B0a;
    }

    public final float dUI84() {
        if (this.dUI84 == -1.0f) {
            this.dUI84 = this.eLbhX59K.aXYSYCVY();
        }
        return this.dUI84;
    }

    public float eLbhX59K() {
        if (this.oZ7qYn == -1.0f) {
            this.oZ7qYn = this.eLbhX59K.ivfTYNl();
        }
        return this.oZ7qYn;
    }

    public void eszJ2B0a(AAnYcst aAnYcst) {
        this.eszJ2B0a.add(aAnYcst);
    }

    public float ivfTYNl() {
        if (this.aXYSYCVY) {
            return 0.0f;
        }
        j87p84j.MY3jR mY3jRAXYSYCVY = aXYSYCVY();
        if (mY3jRAXYSYCVY.rjljd6i()) {
            return 0.0f;
        }
        return (this.zDWsfFRp - mY3jRAXYSYCVY.osx7Pl0E()) / (mY3jRAXYSYCVY.eLbhX59K() - mY3jRAXYSYCVY.osx7Pl0E());
    }

    public Object oZ7qYn() {
        float fIvfTYNl = ivfTYNl();
        if (this.ivfTYNl == null && this.eLbhX59K.eLbhX59K(fIvfTYNl)) {
            return this.osx7Pl0E;
        }
        j87p84j.MY3jR mY3jRAXYSYCVY = aXYSYCVY();
        Interpolator interpolator = mY3jRAXYSYCVY.ivfTYNl;
        Object objRjljd6i = (interpolator == null || mY3jRAXYSYCVY.osx7Pl0E == null) ? rjljd6i(mY3jRAXYSYCVY, zDWsfFRp()) : zPJpxWz(mY3jRAXYSYCVY, fIvfTYNl, interpolator.getInterpolation(fIvfTYNl), mY3jRAXYSYCVY.osx7Pl0E.getInterpolation(fIvfTYNl));
        this.osx7Pl0E = objRjljd6i;
        return objRjljd6i;
    }

    public float osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public void q1ORKN() {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i10 = 0; i10 < this.eszJ2B0a.size(); i10++) {
            ((AAnYcst) this.eszJ2B0a.get(i10)).osx7Pl0E();
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseKeyframeAnimation#notifyListeners");
        }
    }

    public boolean qLLw0g() {
        return this.ivfTYNl != null;
    }

    public abstract Object rjljd6i(j87p84j.MY3jR mY3jR, float f10);

    public void uTIfLNK0() {
        this.aXYSYCVY = true;
    }

    public void uYRSwDm(float f10) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("BaseKeyframeAnimation#setProgress");
        }
        if (this.eLbhX59K.isEmpty()) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f10 < dUI84()) {
            f10 = dUI84();
        } else if (f10 > eLbhX59K()) {
            f10 = eLbhX59K();
        }
        if (f10 == this.zDWsfFRp) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.zDWsfFRp = f10;
            if (this.eLbhX59K.zDWsfFRp(f10)) {
                q1ORKN();
            }
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    public void yxejkub(j87p84j.RFQ3AA8 rfq3aa8) {
        j87p84j.RFQ3AA8 rfq3aa9 = this.ivfTYNl;
        if (rfq3aa9 != null) {
            rfq3aa9.eLbhX59K(null);
        }
        this.ivfTYNl = rfq3aa8;
        if (rfq3aa8 != null) {
            rfq3aa8.eLbhX59K(this);
        }
    }

    public float zDWsfFRp() {
        Interpolator interpolator;
        j87p84j.MY3jR mY3jRAXYSYCVY = aXYSYCVY();
        if (mY3jRAXYSYCVY == null || mY3jRAXYSYCVY.rjljd6i() || (interpolator = mY3jRAXYSYCVY.zDWsfFRp) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(ivfTYNl());
    }

    public Object zPJpxWz(j87p84j.MY3jR mY3jR, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }
}
