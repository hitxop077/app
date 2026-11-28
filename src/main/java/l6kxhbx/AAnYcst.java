package l6kxhbx;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.B7egvu;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst implements l6kxhbx.MY3jR.AAnYcst {
    public float aXYSYCVY;
    public float dUI84;
    public boolean eLbhX59K;
    public float eszJ2B0a;
    public final l6kxhbx.RFQ3AA8 ivfTYNl;
    public float oZ7qYn;
    public boolean osx7Pl0E;
    public final ArrayList q1ORKN;
    public final ArrayList qLLw0g;
    public long rjljd6i;
    public final Object zDWsfFRp;
    public float zPJpxWz;
    public static final O5Z56VT6 uTIfLNK0 = new W7Cnq5("translationX");
    public static final O5Z56VT6 uYRSwDm = new GU39Hcg("translationY");
    public static final O5Z56VT6 yxejkub = new HicDZW("translationZ");
    public static final O5Z56VT6 mTWLV = new JQAVH("scaleX");
    public static final O5Z56VT6 rJCQt16 = new Lx1jI("scaleY");
    public static final O5Z56VT6 jAM6dcNA = new Bv3FS("rotation");
    public static final O5Z56VT6 rtsRj = new VVpVRy("rotationX");
    public static final O5Z56VT6 oyaOvpOs = new SFMiYa("rotationY");
    public static final O5Z56VT6 n84TFkA9 = new U080F("x");
    public static final O5Z56VT6 bsO5Vo = new MY3jR("y");
    public static final O5Z56VT6 sMxPLer = new C1540AAnYcst("z");
    public static final O5Z56VT6 c1pvtY = new RFQ3AA8("alpha");
    public static final O5Z56VT6 eImdmIyv = new LNd998w("scrollX");
    public static final O5Z56VT6 mK94T = new N1vNRFSd("scrollY");

    /* JADX INFO: renamed from: l6kxhbx.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1540AAnYcst extends O5Z56VT6 {
        public C1540AAnYcst(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return B7egvu.aNB31q(view);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            B7egvu.rD35B(view, f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS extends O5Z56VT6 {
        public Bv3FS(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getRotation();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setRotation(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg extends O5Z56VT6 {
        public GU39Hcg(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getTranslationY();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface Gyx10a {
        void eszJ2B0a(AAnYcst aAnYcst, boolean z10, float f10, float f11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends O5Z56VT6 {
        public HicDZW(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return B7egvu.myMyVU(view);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            B7egvu.bJd1xA(view, f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH extends O5Z56VT6 {
        public JQAVH(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getScaleX();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends O5Z56VT6 {
        public LNd998w(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getScrollX();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI extends O5Z56VT6 {
        public Lx1jI(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getScaleY();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends O5Z56VT6 {
        public MY3jR(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getY();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setY(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends O5Z56VT6 {
        public N1vNRFSd(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getScrollY();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface NUIvmoc {
        void zPJpxWz(AAnYcst aAnYcst, float f10, float f11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class O5Z56VT6 extends l6kxhbx.RFQ3AA8 {
        public /* synthetic */ O5Z56VT6(String str, W7Cnq5 w7Cnq5) {
            this(str);
        }

        public O5Z56VT6(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends O5Z56VT6 {
        public RFQ3AA8(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getAlpha();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SFMiYa extends O5Z56VT6 {
        public SFMiYa(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getRotationY();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class U080F extends O5Z56VT6 {
        public U080F(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getX();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setX(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VI3TfJlk {
        public float aXYSYCVY;
        public float eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy extends O5Z56VT6 {
        public VVpVRy(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getRotationX();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends O5Z56VT6 {
        public W7Cnq5(String str) {
            super(str, null);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(View view) {
            return view.getTranslationX();
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends l6kxhbx.RFQ3AA8 {
        public final /* synthetic */ l6kxhbx.LNd998w aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, l6kxhbx.LNd998w lNd998w) {
            super(str);
            this.aXYSYCVY = lNd998w;
        }

        @Override // l6kxhbx.RFQ3AA8
        public void aXYSYCVY(Object obj, float f10) {
            this.aXYSYCVY.aXYSYCVY(f10);
        }

        @Override // l6kxhbx.RFQ3AA8
        public float eszJ2B0a(Object obj) {
            return this.aXYSYCVY.eszJ2B0a();
        }
    }

    public AAnYcst(l6kxhbx.LNd998w lNd998w) {
        this.eszJ2B0a = 0.0f;
        this.aXYSYCVY = Float.MAX_VALUE;
        this.eLbhX59K = false;
        this.osx7Pl0E = false;
        this.dUI84 = Float.MAX_VALUE;
        this.oZ7qYn = -Float.MAX_VALUE;
        this.rjljd6i = 0L;
        this.qLLw0g = new ArrayList();
        this.q1ORKN = new ArrayList();
        this.zDWsfFRp = null;
        this.ivfTYNl = new XbU7b("FloatValueHolder", lNd998w);
        this.zPJpxWz = 1.0f;
    }

    public static void oZ7qYn(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public AAnYcst aXYSYCVY(Gyx10a gyx10a) {
        if (!this.qLLw0g.contains(gyx10a)) {
            this.qLLw0g.add(gyx10a);
        }
        return this;
    }

    public boolean dUI84() {
        return this.osx7Pl0E;
    }

    public AAnYcst eLbhX59K(NUIvmoc nUIvmoc) {
        if (dUI84()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.q1ORKN.contains(nUIvmoc)) {
            this.q1ORKN.add(nUIvmoc);
        }
        return this;
    }

    @Override // l6kxhbx.MY3jR.AAnYcst
    public boolean eszJ2B0a(long j10) {
        long j11 = this.rjljd6i;
        if (j11 == 0) {
            this.rjljd6i = j10;
            q1ORKN(this.aXYSYCVY);
            return false;
        }
        this.rjljd6i = j10;
        boolean zJAM6dcNA = jAM6dcNA(j10 - j11);
        float fMin = Math.min(this.aXYSYCVY, this.dUI84);
        this.aXYSYCVY = fMin;
        float fMax = Math.max(fMin, this.oZ7qYn);
        this.aXYSYCVY = fMax;
        q1ORKN(fMax);
        if (zJAM6dcNA) {
            zDWsfFRp(false);
        }
        return zJAM6dcNA;
    }

    public final float ivfTYNl() {
        return this.ivfTYNl.eszJ2B0a(this.zDWsfFRp);
    }

    public abstract boolean jAM6dcNA(long j10);

    public void mTWLV() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.osx7Pl0E) {
            return;
        }
        rJCQt16();
    }

    public float osx7Pl0E() {
        return this.zPJpxWz * 0.75f;
    }

    public void q1ORKN(float f10) {
        this.ivfTYNl.aXYSYCVY(this.zDWsfFRp, f10);
        for (int i10 = 0; i10 < this.q1ORKN.size(); i10++) {
            if (this.q1ORKN.get(i10) != null) {
                ((NUIvmoc) this.q1ORKN.get(i10)).zPJpxWz(this, this.aXYSYCVY, this.eszJ2B0a);
            }
        }
        oZ7qYn(this.q1ORKN);
    }

    public AAnYcst qLLw0g(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.zPJpxWz = f10;
        yxejkub(f10 * 0.75f);
        return this;
    }

    public final void rJCQt16() {
        if (this.osx7Pl0E) {
            return;
        }
        this.osx7Pl0E = true;
        if (!this.eLbhX59K) {
            this.aXYSYCVY = ivfTYNl();
        }
        float f10 = this.aXYSYCVY;
        if (f10 > this.dUI84 || f10 < this.oZ7qYn) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        l6kxhbx.MY3jR.zDWsfFRp().eszJ2B0a(this, 0L);
    }

    public AAnYcst rjljd6i(float f10) {
        this.dUI84 = f10;
        return this;
    }

    public AAnYcst uTIfLNK0(float f10) {
        this.aXYSYCVY = f10;
        this.eLbhX59K = true;
        return this;
    }

    public AAnYcst uYRSwDm(float f10) {
        this.eszJ2B0a = f10;
        return this;
    }

    public abstract void yxejkub(float f10);

    public final void zDWsfFRp(boolean z10) {
        this.osx7Pl0E = false;
        l6kxhbx.MY3jR.zDWsfFRp().dUI84(this);
        this.rjljd6i = 0L;
        this.eLbhX59K = false;
        for (int i10 = 0; i10 < this.qLLw0g.size(); i10++) {
            if (this.qLLw0g.get(i10) != null) {
                ((Gyx10a) this.qLLw0g.get(i10)).eszJ2B0a(this, z10, this.aXYSYCVY, this.eszJ2B0a);
            }
        }
        oZ7qYn(this.qLLw0g);
    }

    public AAnYcst zPJpxWz(float f10) {
        this.oZ7qYn = f10;
        return this;
    }

    public AAnYcst(Object obj, l6kxhbx.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = 0.0f;
        this.aXYSYCVY = Float.MAX_VALUE;
        this.eLbhX59K = false;
        this.osx7Pl0E = false;
        this.dUI84 = Float.MAX_VALUE;
        this.oZ7qYn = -Float.MAX_VALUE;
        this.rjljd6i = 0L;
        this.qLLw0g = new ArrayList();
        this.q1ORKN = new ArrayList();
        this.zDWsfFRp = obj;
        this.ivfTYNl = rfq3aa8;
        if (rfq3aa8 != jAM6dcNA && rfq3aa8 != rtsRj && rfq3aa8 != oyaOvpOs) {
            if (rfq3aa8 == c1pvtY) {
                this.zPJpxWz = 0.00390625f;
                return;
            } else if (rfq3aa8 != mTWLV && rfq3aa8 != rJCQt16) {
                this.zPJpxWz = 1.0f;
                return;
            } else {
                this.zPJpxWz = 0.00390625f;
                return;
            }
        }
        this.zPJpxWz = 0.1f;
    }
}
