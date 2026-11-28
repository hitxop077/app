package nuw20tz;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.GAJbYy;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Wl27nX2 {
    public static final Range rJCQt16 = GAJbYy.eszJ2B0a;
    public final Size aXYSYCVY;
    public final int dUI84;
    public final AfGFIA eLbhX59K;
    public final Object eszJ2B0a = new Object();
    public final androidx.camera.core.impl.QChIE25g ivfTYNl;
    public Executor mTWLV;
    public final kh5243.N1vNRFSd oZ7qYn;
    public final boolean osx7Pl0E;
    public final androidx.concurrent.futures.RFQ3AA8.MY3jR q1ORKN;
    public final androidx.concurrent.futures.RFQ3AA8.MY3jR qLLw0g;
    public final androidx.concurrent.futures.RFQ3AA8.MY3jR rjljd6i;
    public final androidx.camera.core.impl.BcXKTU uTIfLNK0;
    public GU39Hcg uYRSwDm;
    public HicDZW yxejkub;
    public final Range zDWsfFRp;
    public final kh5243.N1vNRFSd zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.camera.core.impl.BcXKTU {
        public AAnYcst(Size size, int i10) {
            super(size, i10);
        }

        @Override // androidx.camera.core.impl.BcXKTU
        public kh5243.N1vNRFSd yxejkub() {
            return Wl27nX2.this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class GU39Hcg {
        public static GU39Hcg dUI84(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
            return new Lx1jI(rect, i10, i11, z10, matrix, z11);
        }

        public abstract int aXYSYCVY();

        public abstract Matrix eLbhX59K();

        public abstract Rect eszJ2B0a();

        public abstract boolean ivfTYNl();

        public abstract boolean osx7Pl0E();

        public abstract int zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface HicDZW {
        void eszJ2B0a(GU39Hcg gU39Hcg);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ Surface aXYSYCVY;
        public final /* synthetic */ wodoxfe.MY3jR eszJ2B0a;

        public LNd998w(wodoxfe.MY3jR mY3jR, Surface surface) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = surface;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.eszJ2B0a.accept(W7Cnq5.eLbhX59K(0, this.aXYSYCVY));
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            wodoxfe.HicDZW.zPJpxWz(th2 instanceof XbU7b, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th2);
            this.eszJ2B0a.accept(W7Cnq5.eLbhX59K(1, this.aXYSYCVY));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ kh5243.N1vNRFSd aXYSYCVY;
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a;

        public MY3jR(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, kh5243.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = n1vNRFSd;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            wodoxfe.HicDZW.rjljd6i(this.eszJ2B0a.eLbhX59K(null));
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            if (th2 instanceof XbU7b) {
                wodoxfe.HicDZW.rjljd6i(this.aXYSYCVY.cancel(false));
            } else {
                wodoxfe.HicDZW.rjljd6i(this.eszJ2B0a.eLbhX59K(null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ kh5243.N1vNRFSd eszJ2B0a;

        public RFQ3AA8(kh5243.N1vNRFSd n1vNRFSd, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, String str) {
            this.eszJ2B0a = n1vNRFSd;
            this.aXYSYCVY = mY3jR;
            this.eLbhX59K = str;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Surface surface) {
            z4yzqcs.SFMiYa.oyaOvpOs(this.eszJ2B0a, this.aXYSYCVY);
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            if (!(th2 instanceof CancellationException)) {
                this.aXYSYCVY.eLbhX59K(null);
                return;
            }
            wodoxfe.HicDZW.rjljd6i(this.aXYSYCVY.osx7Pl0E(new XbU7b(this.eLbhX59K + " cancelled.", th2)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class W7Cnq5 {
        public static W7Cnq5 eLbhX59K(int i10, Surface surface) {
            return new JQAVH(i10, surface);
        }

        public abstract Surface aXYSYCVY();

        public abstract int eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends RuntimeException {
        public XbU7b(String str, Throwable th2) {
            super(str, th2);
        }
    }

    public Wl27nX2(Size size, androidx.camera.core.impl.QChIE25g qChIE25g, boolean z10, AfGFIA afGFIA, int i10, Range range, Runnable runnable) {
        this.aXYSYCVY = size;
        this.ivfTYNl = qChIE25g;
        this.osx7Pl0E = z10;
        wodoxfe.HicDZW.aXYSYCVY(afGFIA.ivfTYNl(), "SurfaceRequest's DynamicRange must always be fully specified.");
        this.eLbhX59K = afGFIA;
        this.dUI84 = i10;
        this.zDWsfFRp = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nuw20tz.FOuNY
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return Wl27nX2.eszJ2B0a(atomicReference, str, mY3jR);
            }
        });
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = (androidx.concurrent.futures.RFQ3AA8.MY3jR) wodoxfe.HicDZW.dUI84((androidx.concurrent.futures.RFQ3AA8.MY3jR) atomicReference.get());
        this.q1ORKN = mY3jR;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a2 = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nuw20tz.C7hy1o
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2) {
                return Wl27nX2.zPJpxWz(atomicReference2, str, mY3jR2);
            }
        });
        this.zPJpxWz = n1vNRFSdEszJ2B0a2;
        z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSdEszJ2B0a2, new MY3jR(mY3jR, n1vNRFSdEszJ2B0a), dqrdahh.MY3jR.eszJ2B0a());
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2 = (androidx.concurrent.futures.RFQ3AA8.MY3jR) wodoxfe.HicDZW.dUI84((androidx.concurrent.futures.RFQ3AA8.MY3jR) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a3 = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nuw20tz.MNBnd
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR3) {
                return Wl27nX2.eLbhX59K(atomicReference3, str, mY3jR3);
            }
        });
        this.oZ7qYn = n1vNRFSdEszJ2B0a3;
        this.rjljd6i = (androidx.concurrent.futures.RFQ3AA8.MY3jR) wodoxfe.HicDZW.dUI84((androidx.concurrent.futures.RFQ3AA8.MY3jR) atomicReference3.get());
        AAnYcst aAnYcst = new AAnYcst(size, 34);
        this.uTIfLNK0 = aAnYcst;
        kh5243.N1vNRFSd n1vNRFSdQLLw0g = aAnYcst.qLLw0g();
        z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSdEszJ2B0a3, new RFQ3AA8(n1vNRFSdQLLw0g, mY3jR2, str), dqrdahh.MY3jR.eszJ2B0a());
        n1vNRFSdQLLw0g.yxejkub(new Runnable() { // from class: nuw20tz.XaeRKn
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.oZ7qYn.cancel(true);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
        this.qLLw0g = rtsRj(dqrdahh.MY3jR.eszJ2B0a(), runnable);
    }

    public static /* synthetic */ Object dUI84(Wl27nX2 wl27nX2, AtomicReference atomicReference, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        wl27nX2.getClass();
        atomicReference.set(mY3jR);
        return "SurfaceRequest-surface-recreation(" + wl27nX2.hashCode() + ")";
    }

    public static /* synthetic */ Object eLbhX59K(AtomicReference atomicReference, String str, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        atomicReference.set(mY3jR);
        return str + "-Surface";
    }

    public static /* synthetic */ Object eszJ2B0a(AtomicReference atomicReference, String str, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        atomicReference.set(mY3jR);
        return str + "-cancellation";
    }

    public static /* synthetic */ Object zPJpxWz(AtomicReference atomicReference, String str, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        atomicReference.set(mY3jR);
        return str + "-status";
    }

    public boolean bsO5Vo() {
        return this.oZ7qYn.isDone();
    }

    public void c1pvtY(Executor executor, final HicDZW hicDZW) {
        final GU39Hcg gU39Hcg;
        synchronized (this.eszJ2B0a) {
            this.yxejkub = hicDZW;
            this.mTWLV = executor;
            gU39Hcg = this.uYRSwDm;
        }
        if (gU39Hcg != null) {
            executor.execute(new Runnable() { // from class: nuw20tz.F2eIDhA8
                @Override // java.lang.Runnable
                public final void run() {
                    hicDZW.eszJ2B0a(gU39Hcg);
                }
            });
        }
    }

    public void eImdmIyv(final GU39Hcg gU39Hcg) {
        final HicDZW hicDZW;
        Executor executor;
        synchronized (this.eszJ2B0a) {
            this.uYRSwDm = gU39Hcg;
            hicDZW = this.yxejkub;
            executor = this.mTWLV;
        }
        if (hicDZW == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: nuw20tz.EfnyevO
            @Override // java.lang.Runnable
            public final void run() {
                hicDZW.eszJ2B0a(gU39Hcg);
            }
        });
    }

    public int jAM6dcNA() {
        return this.dUI84;
    }

    public boolean mK94T() {
        return this.rjljd6i.osx7Pl0E(new androidx.camera.core.impl.BcXKTU.AAnYcst("Surface request will not complete."));
    }

    public Range mTWLV() {
        return this.zDWsfFRp;
    }

    public boolean n84TFkA9() {
        return this.osx7Pl0E;
    }

    public boolean oyaOvpOs() {
        mK94T();
        return this.qLLw0g.eLbhX59K(null);
    }

    public void q1ORKN() {
        synchronized (this.eszJ2B0a) {
            this.yxejkub = null;
            this.mTWLV = null;
        }
    }

    public void qLLw0g(Executor executor, Runnable runnable) {
        this.q1ORKN.eszJ2B0a(runnable, executor);
    }

    public Size rJCQt16() {
        return this.aXYSYCVY;
    }

    public final androidx.concurrent.futures.RFQ3AA8.MY3jR rtsRj(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        z4yzqcs.SFMiYa.zPJpxWz(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nuw20tz.CadWAic
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return Wl27nX2.dUI84(this.eszJ2B0a, atomicReference, mY3jR);
            }
        }), new N1vNRFSd(runnable), executor);
        return (androidx.concurrent.futures.RFQ3AA8.MY3jR) wodoxfe.HicDZW.dUI84((androidx.concurrent.futures.RFQ3AA8.MY3jR) atomicReference.get());
    }

    public void sMxPLer(final Surface surface, Executor executor, final wodoxfe.MY3jR mY3jR) {
        if (!surface.isValid()) {
            executor.execute(new Runnable() { // from class: nuw20tz.MkXy0K3
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.accept(Wl27nX2.W7Cnq5.eLbhX59K(2, surface));
                }
            });
            return;
        }
        if (this.rjljd6i.eLbhX59K(surface) || this.oZ7qYn.isCancelled()) {
            z4yzqcs.SFMiYa.zPJpxWz(this.zPJpxWz, new LNd998w(mY3jR, surface), executor);
            return;
        }
        wodoxfe.HicDZW.rjljd6i(this.oZ7qYn.isDone());
        try {
            this.oZ7qYn.get();
            executor.execute(new Runnable() { // from class: nuw20tz.B7jyquGm
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.accept(Wl27nX2.W7Cnq5.eLbhX59K(3, surface));
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: nuw20tz.IGWlX
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.accept(Wl27nX2.W7Cnq5.eLbhX59K(4, surface));
                }
            });
        }
    }

    public androidx.camera.core.impl.QChIE25g uTIfLNK0() {
        return this.ivfTYNl;
    }

    public androidx.camera.core.impl.BcXKTU uYRSwDm() {
        return this.uTIfLNK0;
    }

    public AfGFIA yxejkub() {
        return this.eLbhX59K;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ Runnable eszJ2B0a;

        public N1vNRFSd(Runnable runnable) {
            this.eszJ2B0a = runnable;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.eszJ2B0a.run();
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
        }
    }
}
