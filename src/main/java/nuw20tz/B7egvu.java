package nuw20tz;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.location.Location;
import android.net.Uri;
import android.os.Looper;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.PxxW8Q1;
import androidx.camera.core.impl.SiyNFU;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.io.File;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class B7egvu extends Sk4GIh {
    public int bsO5Vo;
    public o6e1e5.Lx1jI c1pvtY;
    public EzDLb.AAnYcst eImdmIyv;
    public l0cqwz.ZnYtB8l eTQUrp;
    public final androidx.camera.core.impl.IGmZk.MY3jR jAM6dcNA;
    public l0cqwz.AliKj1I mK94T;
    public final int n84TFkA9;
    public EzDLb.RFQ3AA8 nyeBEo;
    public final AtomicReference oyaOvpOs;
    public final int rtsRj;
    public Rational sMxPLer;
    public final l0cqwz.PGzD6265 wtGiK9b;
    public static final RFQ3AA8 jdF33N = new RFQ3AA8();
    public static final fshvj5bu.AAnYcst gA0EO = new fshvj5bu.AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ncz6mJ.AAnYcst, androidx.camera.core.impl.PI2oT3rO.MY3jR {
        public final androidx.camera.core.impl.B7jyquGm eszJ2B0a;

        public AAnYcst() {
            this(androidx.camera.core.impl.B7jyquGm.zlPyDfl());
        }

        public static AAnYcst oZ7qYn(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
            return new AAnYcst(androidx.camera.core.impl.B7jyquGm.oFBLnx7(d4KLUvX));
        }

        @Override // nuw20tz.I1KGSb0S
        public androidx.camera.core.impl.MkXy0K3 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
        public AAnYcst eszJ2B0a(int i10) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.uYRSwDm, Integer.valueOf(i10));
            return this;
        }

        public B7egvu dUI84() {
            Integer num = (Integer) aXYSYCVY().zDWsfFRp(androidx.camera.core.impl.IvVqPzQ.hOK23P5, null);
            if (num != null) {
                aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, num);
            } else if (B7egvu.oG3PNj(aXYSYCVY())) {
                aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 32);
            } else if (B7egvu.gGesuy64(aXYSYCVY())) {
                aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 32);
                aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.qLLw0g, 256);
            } else if (B7egvu.jwHWK(aXYSYCVY())) {
                aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 4101);
                aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.q1ORKN, AfGFIA.eLbhX59K);
            } else {
                aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 256);
            }
            androidx.camera.core.impl.IvVqPzQ ivVqPzQIvfTYNl = ivfTYNl();
            androidx.camera.core.impl.PI2oT3rO.aNB31q(ivVqPzQIvfTYNl);
            B7egvu b7egvu = new B7egvu(ivVqPzQIvfTYNl);
            Size size = (Size) aXYSYCVY().zDWsfFRp(androidx.camera.core.impl.PI2oT3rO.rJCQt16, null);
            if (size != null) {
                b7egvu.bJd1xA(new Rational(size.getWidth(), size.getHeight()));
            }
            wodoxfe.HicDZW.oZ7qYn((Executor) aXYSYCVY().zDWsfFRp(o6e1e5.HicDZW.myMyVU, dqrdahh.MY3jR.eLbhX59K()), "The IO executor can't be null");
            androidx.camera.core.impl.MkXy0K3 mkXy0K3AXYSYCVY = aXYSYCVY();
            androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = androidx.camera.core.impl.IvVqPzQ.m7KrVcu;
            if (mkXy0K3AXYSYCVY.ivfTYNl(mY3jR)) {
                Integer num2 = (Integer) aXYSYCVY().eszJ2B0a(mY3jR);
                if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
                }
                if (num2.intValue() == 3 && aXYSYCVY().zDWsfFRp(androidx.camera.core.impl.IvVqPzQ.akPTh9t, null) == null) {
                    throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
                }
            }
            return b7egvu;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
        public AAnYcst zDWsfFRp(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.uTIfLNK0, Integer.valueOf(i10));
            return this;
        }

        public AAnYcst mTWLV(PxxW8Q1 pxxW8Q1) {
            aXYSYCVY().f4bPf(Ncz6mJ.f4bPf, pxxW8Q1);
            return this;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
        public AAnYcst eLbhX59K(Size size) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.rJCQt16, size);
            return this;
        }

        public AAnYcst oyaOvpOs(String str) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.sgXstV, str);
            return this;
        }

        public AAnYcst q1ORKN(AfGFIA afGFIA) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.q1ORKN, afGFIA);
            return this;
        }

        public AAnYcst qLLw0g(CkUmZ9.AAnYcst aAnYcst) {
            aXYSYCVY().f4bPf(Ncz6mJ.z3luKc, aAnYcst);
            return this;
        }

        public AAnYcst rJCQt16(int i10) {
            aXYSYCVY().f4bPf(Ncz6mJ.eTQUrp, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.Ncz6mJ.AAnYcst
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.IvVqPzQ ivfTYNl() {
            return new androidx.camera.core.impl.IvVqPzQ(androidx.camera.core.impl.OTtpwH.baBvqf(this.eszJ2B0a));
        }

        public AAnYcst rtsRj(Class cls) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.ydGaB1bU, cls);
            if (aXYSYCVY().zDWsfFRp(o6e1e5.Gyx10a.sgXstV, null) == null) {
                oyaOvpOs(cls.getCanonicalName() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + UUID.randomUUID());
            }
            return this;
        }

        public AAnYcst uTIfLNK0(Executor executor) {
            aXYSYCVY().f4bPf(o6e1e5.HicDZW.myMyVU, executor);
            return this;
        }

        public AAnYcst uYRSwDm(int i10) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.IvVqPzQ.yiLiUsMh, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public AAnYcst osx7Pl0E(v2muo1.RFQ3AA8 rfq3aa8) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.n84TFkA9, rfq3aa8);
            return this;
        }

        public AAnYcst zPJpxWz(int i10) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.IvVqPzQ.sVizei, Integer.valueOf(i10));
            return this;
        }

        public AAnYcst(androidx.camera.core.impl.B7jyquGm b7jyquGm) {
            this.eszJ2B0a = b7jyquGm;
            Class cls = (Class) b7jyquGm.zDWsfFRp(o6e1e5.Gyx10a.ydGaB1bU, null);
            if (cls == null || cls.equals(B7egvu.class)) {
                qLLw0g(CkUmZ9.AAnYcst.IMAGE_CAPTURE);
                rtsRj(B7egvu.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class GU39Hcg {
        public final ContentResolver aXYSYCVY;
        public final Uri eLbhX59K;
        public final File eszJ2B0a;
        public final OutputStream ivfTYNl;
        public final N1vNRFSd osx7Pl0E;
        public final ContentValues zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public ContentResolver aXYSYCVY;
            public Uri eLbhX59K;
            public File eszJ2B0a;
            public OutputStream ivfTYNl;
            public N1vNRFSd osx7Pl0E;
            public ContentValues zDWsfFRp;

            public MY3jR(File file) {
                this.eszJ2B0a = file;
            }

            public GU39Hcg eszJ2B0a() {
                return new GU39Hcg(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
            }
        }

        public GU39Hcg(File file, ContentResolver contentResolver, Uri uri, ContentValues contentValues, OutputStream outputStream, N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = file;
            this.aXYSYCVY = contentResolver;
            this.eLbhX59K = uri;
            this.zDWsfFRp = contentValues;
            this.ivfTYNl = outputStream;
            this.osx7Pl0E = n1vNRFSd == null ? new N1vNRFSd() : n1vNRFSd;
        }

        public ContentValues aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public File eLbhX59K() {
            return this.eszJ2B0a;
        }

        public ContentResolver eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public OutputStream ivfTYNl() {
            return this.ivfTYNl;
        }

        public Uri osx7Pl0E() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "OutputFileOptions{mFile=" + this.eszJ2B0a + ", mContentResolver=" + this.aXYSYCVY + ", mSaveCollection=" + this.eLbhX59K + ", mContentValues=" + this.zDWsfFRp + ", mOutputStream=" + this.ivfTYNl + ", mMetadata=" + this.osx7Pl0E + "}";
        }

        public N1vNRFSd zDWsfFRp() {
            return this.osx7Pl0E;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class HicDZW {
        public final int aXYSYCVY;
        public final Uri eszJ2B0a;

        public HicDZW(Uri uri, int i10) {
            this.eszJ2B0a = uri;
            this.aXYSYCVY = i10;
        }

        public Uri eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface JQAVH {
        void clear();

        void eszJ2B0a(long j10, Lx1jI lx1jI);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class LNd998w implements Db8eU7XV {
        public final AXWzg4r eszJ2B0a;

        public LNd998w(AXWzg4r aXWzg4r) {
            this.eszJ2B0a = aXWzg4r;
        }

        public final boolean aXYSYCVY() {
            AXWzg4r aXWzg4r = this.eszJ2B0a;
            if (!(aXWzg4r instanceof androidx.camera.core.impl.UjGBKKw)) {
                return false;
            }
            androidx.camera.core.impl.UjGBKKw ujGBKKw = (androidx.camera.core.impl.UjGBKKw) aXWzg4r;
            if (ujGBKKw.n84TFkA9().contains(3)) {
                return ujGBKKw.zDWsfFRp().contains(32);
            }
            return false;
        }

        public final boolean eLbhX59K() {
            AXWzg4r aXWzg4r = this.eszJ2B0a;
            if (aXWzg4r instanceof androidx.camera.core.impl.UjGBKKw) {
                return ((androidx.camera.core.impl.UjGBKKw) aXWzg4r).zDWsfFRp().contains(4101);
            }
            return false;
        }

        public final Set eszJ2B0a() {
            AXWzg4r aXWzg4r = this.eszJ2B0a;
            HashSet hashSet = null;
            if (!(aXWzg4r instanceof androidx.camera.core.impl.LNd998w)) {
                return null;
            }
            androidx.camera.core.impl.D4KLUvX d4KLUvXEszJ2B0a = ((androidx.camera.core.impl.LNd998w) aXWzg4r).wtGiK9b().zPJpxWz().eszJ2B0a(CkUmZ9.AAnYcst.IMAGE_CAPTURE, 1);
            if (d4KLUvXEszJ2B0a != null) {
                androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = androidx.camera.core.impl.PI2oT3rO.oyaOvpOs;
                if (d4KLUvXEszJ2B0a.ivfTYNl(mY3jR)) {
                    hashSet = new HashSet();
                    hashSet.add(0);
                    Iterator it2 = ((List) d4KLUvXEszJ2B0a.eszJ2B0a(mY3jR)).iterator();
                    while (it2.hasNext()) {
                        if (((Integer) ((Pair) it2.next()).first).intValue() == 4101) {
                            hashSet.add(1);
                            break;
                        }
                    }
                }
            }
            return hashSet;
        }

        @Override // nuw20tz.Db8eU7XV
        public Set zDWsfFRp() {
            Set setEszJ2B0a = eszJ2B0a();
            if (setEszJ2B0a != null) {
                return setEszJ2B0a;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(0);
            if (eLbhX59K()) {
                hashSet.add(1);
            }
            if (aXYSYCVY()) {
                hashSet.add(2);
                hashSet.add(3);
            }
            return hashSet;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface Lx1jI {
        void onCompleted();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements l0cqwz.PGzD6265 {
        public MY3jR() {
        }

        @Override // l0cqwz.PGzD6265
        public void aXYSYCVY() {
            B7egvu.this.rxiMtKDl();
        }

        @Override // l0cqwz.PGzD6265
        public kh5243.N1vNRFSd eLbhX59K(List list) {
            return B7egvu.this.tV9jQB5(list);
        }

        @Override // l0cqwz.PGzD6265
        public void eszJ2B0a() {
            B7egvu.this.o2Yc6s8();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class N1vNRFSd {
        public boolean aXYSYCVY = false;
        public boolean eLbhX59K;
        public boolean eszJ2B0a;
        public Location zDWsfFRp;

        public boolean aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public Location eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public void ivfTYNl(boolean z10) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = true;
        }

        public String toString() {
            return "Metadata{mIsReversedHorizontal=" + this.eszJ2B0a + ", mIsReversedVertical=" + this.eLbhX59K + ", mLocation=" + this.zDWsfFRp + "}";
        }

        public boolean zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final v2muo1.RFQ3AA8 aXYSYCVY;
        public static final androidx.camera.core.impl.IvVqPzQ eLbhX59K;
        public static final PxxW8Q1 eszJ2B0a;
        public static final AfGFIA zDWsfFRp;

        static {
            PxxW8Q1 pxxW8Q1 = PxxW8Q1.STILL_CAPTURE;
            eszJ2B0a = pxxW8Q1;
            v2muo1.RFQ3AA8 rfq3aa8EszJ2B0a = new v2muo1.RFQ3AA8.MY3jR().zDWsfFRp(v2muo1.MY3jR.eLbhX59K).osx7Pl0E(v2muo1.LNd998w.eLbhX59K).eszJ2B0a();
            aXYSYCVY = rfq3aa8EszJ2B0a;
            AfGFIA afGFIA = AfGFIA.zDWsfFRp;
            zDWsfFRp = afGFIA;
            eLbhX59K = new AAnYcst().rJCQt16(4).mTWLV(pxxW8Q1).zDWsfFRp(0).osx7Pl0E(rfq3aa8EszJ2B0a).uYRSwDm(0).q1ORKN(afGFIA).ivfTYNl();
        }

        public androidx.camera.core.impl.IvVqPzQ eszJ2B0a() {
            return eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class XbU7b {
    }

    public B7egvu(androidx.camera.core.impl.IvVqPzQ ivVqPzQ) {
        super(ivVqPzQ);
        this.jAM6dcNA = new androidx.camera.core.impl.IGmZk.MY3jR() { // from class: nuw20tz.DrXCNOo9
            @Override // androidx.camera.core.impl.IGmZk.MY3jR
            public final void eszJ2B0a(androidx.camera.core.impl.IGmZk iGmZk) {
                B7egvu.oFBLnx7(iGmZk);
            }
        };
        this.oyaOvpOs = new AtomicReference(null);
        this.bsO5Vo = -1;
        this.sMxPLer = null;
        this.wtGiK9b = new MY3jR();
        androidx.camera.core.impl.IvVqPzQ ivVqPzQ2 = (androidx.camera.core.impl.IvVqPzQ) q1ORKN();
        if (ivVqPzQ2.ivfTYNl(androidx.camera.core.impl.IvVqPzQ.sVizei)) {
            this.rtsRj = ivVqPzQ2.pXVfQS();
        } else {
            this.rtsRj = 1;
        }
        this.n84TFkA9 = ivVqPzQ2.zlPyDfl(0);
        this.c1pvtY = o6e1e5.Lx1jI.dUI84(ivVqPzQ2.cn2fu());
    }

    public static Db8eU7XV cNOKsX(AXWzg4r aXWzg4r) {
        return new LNd998w(aXWzg4r);
    }

    public static boolean gGesuy64(androidx.camera.core.impl.MkXy0K3 mkXy0K3) {
        return Objects.equals(mkXy0K3.zDWsfFRp(androidx.camera.core.impl.IvVqPzQ.yiLiUsMh, null), 3);
    }

    public static /* synthetic */ Void gbFHS2(List list) {
        return null;
    }

    public static boolean jwHWK(androidx.camera.core.impl.MkXy0K3 mkXy0K3) {
        return Objects.equals(mkXy0K3.zDWsfFRp(androidx.camera.core.impl.IvVqPzQ.yiLiUsMh, null), 1);
    }

    public static /* synthetic */ void oFBLnx7(androidx.camera.core.impl.IGmZk iGmZk) {
        try {
            androidx.camera.core.LNd998w lNd998wZDWsfFRp = iGmZk.zDWsfFRp();
            try {
                Objects.toString(lNd998wZDWsfFRp);
                if (lNd998wZDWsfFRp != null) {
                    lNd998wZDWsfFRp.close();
                }
            } catch (Throwable th2) {
                if (lNd998wZDWsfFRp != null) {
                    try {
                        lNd998wZDWsfFRp.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IllegalStateException unused) {
        }
    }

    public static boolean oG3PNj(androidx.camera.core.impl.MkXy0K3 mkXy0K3) {
        return Objects.equals(mkXy0K3.zDWsfFRp(androidx.camera.core.impl.IvVqPzQ.yiLiUsMh, null), 2);
    }

    private void rCZ0V() {
        pGHyP(false);
    }

    public static boolean rE2D9ww(List list, int i10) {
        if (list == null) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (((Integer) ((Pair) it2.next()).first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void zlPyDfl(B7egvu b7egvu, EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq5) {
        if (b7egvu.rjljd6i() == null) {
            return;
        }
        b7egvu.eTQUrp.eszJ2B0a();
        b7egvu.pGHyP(true);
        EzDLb.AAnYcst aAnYcstZgyCN88q = b7egvu.zgyCN88q(b7egvu.qLLw0g(), (androidx.camera.core.impl.IvVqPzQ) b7egvu.q1ORKN(), (GAJbYy) wodoxfe.HicDZW.dUI84(b7egvu.dUI84()));
        b7egvu.eImdmIyv = aAnYcstZgyCN88q;
        b7egvu.dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{aAnYcstZgyCN88q.mTWLV()}));
        b7egvu.myMyVU();
        b7egvu.eTQUrp.aXYSYCVY();
    }

    public int aB0u11() {
        return ((Integer) wodoxfe.HicDZW.dUI84((Integer) q1ORKN().zDWsfFRp(androidx.camera.core.impl.IvVqPzQ.yiLiUsMh, 0))).intValue();
    }

    @Override // nuw20tz.Sk4GIh
    public void aNB31q() {
        wodoxfe.HicDZW.oZ7qYn(rjljd6i(), "Attached camera cannot be null");
        if (pIeOLUO0() == 3 && asrpyB() != 0) {
            throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    public final int asrpyB() {
        androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
        if (qChIE25gRjljd6i != null) {
            return qChIE25gRjljd6i.aXYSYCVY().eszJ2B0a();
        }
        return -1;
    }

    public boolean ax4dV(androidx.camera.core.impl.MkXy0K3 mkXy0K3) {
        boolean z10;
        Boolean bool = Boolean.TRUE;
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = androidx.camera.core.impl.IvVqPzQ.jNLC3lHE;
        Boolean bool2 = Boolean.FALSE;
        boolean z11 = false;
        if (bool.equals(mkXy0K3.zDWsfFRp(mY3jR, bool2))) {
            if (pfHToxF()) {
                BcXKTU.q1ORKN("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z10 = false;
            } else {
                z10 = true;
            }
            Integer num = (Integer) mkXy0K3.zDWsfFRp(androidx.camera.core.impl.IvVqPzQ.hOK23P5, null);
            if (num == null || num.intValue() == 256) {
                z11 = z10;
            } else {
                BcXKTU.q1ORKN("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z11) {
                BcXKTU.q1ORKN("ImageCapture", "Unable to support software JPEG. Disabling.");
                mkXy0K3.f4bPf(mY3jR, bool2);
            }
        }
        return z11;
    }

    public void bJd1xA(Rational rational) {
        this.sMxPLer = rational;
    }

    public final void cSo0B(Executor executor, XbU7b xbU7b, W7Cnq5 w7Cnq5) {
        TPlO3 tPlO3 = new TPlO3(4, "Not bound to a valid Camera [" + this + "]", null);
        if (w7Cnq5 == null) {
            throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
        }
        w7Cnq5.ivfTYNl(tPlO3);
    }

    public final void cn2fu() {
        this.c1pvtY.osx7Pl0E();
        l0cqwz.ZnYtB8l znYtB8l = this.eTQUrp;
        if (znYtB8l != null) {
            znYtB8l.eLbhX59K();
        }
    }

    public final void elpzZmY() {
        synchronized (this.oyaOvpOs) {
            try {
                if (this.oyaOvpOs.get() != null) {
                    return;
                }
                zPJpxWz().zPJpxWz(pIeOLUO0());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // nuw20tz.Sk4GIh
    public void fIz14cTt() {
        BcXKTU.eszJ2B0a("ImageCapture", "onCameraControlReady");
        elpzZmY();
        pwNLHN6();
    }

    @Override // nuw20tz.Sk4GIh
    public void gOqrBax() {
        cn2fu();
        rCZ0V();
        h50zL1N(null);
    }

    public final void h50zL1N(JQAVH jqavh) {
        zPJpxWz().q1ORKN(jqavh);
    }

    public final void hFmLjv(Executor executor, XbU7b xbU7b, W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
        irvr1b.LksRT6.aXYSYCVY();
        if (pIeOLUO0() == 3 && this.c1pvtY.oZ7qYn() == null) {
            throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
        }
        androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
        if (qChIE25gRjljd6i == null || !z3luKc()) {
            cSo0B(executor, xbU7b, w7Cnq5);
            return;
        }
        boolean z10 = q1ORKN().wZvYQ() != 0;
        if (z10 && gU39Hcg2 == null) {
            throw new IllegalArgumentException("Simultaneous capture RAW and JPEG needs two output file options");
        }
        if (!z10 && gU39Hcg2 != null) {
            throw new IllegalArgumentException("Non simultaneous capture cannot have two output file options");
        }
        l0cqwz.ZnYtB8l znYtB8l = this.eTQUrp;
        Objects.requireNonNull(znYtB8l);
        znYtB8l.dUI84(l0cqwz.FtRxP0tp.bsO5Vo(executor, xbU7b, w7Cnq5, gU39Hcg, gU39Hcg2, pv6OM(), eImdmIyv(), oyaOvpOs(qChIE25gRjljd6i), u4hrVG5i(), k1RnCK1W(), z10, this.eImdmIyv.rtsRj()));
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy hOK23P5(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
        this.eImdmIyv.dUI84(d4KLUvX);
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.eImdmIyv.mTWLV()}));
        return dUI84().rjljd6i().zDWsfFRp(d4KLUvX).eszJ2B0a();
    }

    public final l0cqwz.RNKsLmd iQPti(int i10, Size size) {
        sgCXktTD();
        return null;
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ.AAnYcst jdF33N(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
        return AAnYcst.oZ7qYn(d4KLUvX);
    }

    public int k1RnCK1W() {
        return this.rtsRj;
    }

    public int nZaGFW() {
        return wtGiK9b();
    }

    @Override // nuw20tz.Sk4GIh
    public Set nyeBEo() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    public void o2Yc6s8() {
        synchronized (this.oyaOvpOs) {
            try {
                if (this.oyaOvpOs.get() != null) {
                    return;
                }
                this.oyaOvpOs.set(Integer.valueOf(pIeOLUO0()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void oZuW0(int i10) {
        BcXKTU.eszJ2B0a("ImageCapture", "setFlashMode: flashMode = " + i10);
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                throw new IllegalArgumentException("Invalid flash mode: " + i10);
            }
            if (this.c1pvtY.oZ7qYn() == null) {
                throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
            }
            if (rjljd6i() != null && asrpyB() != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
            }
        }
        synchronized (this.oyaOvpOs) {
            this.bsO5Vo = i10;
            elpzZmY();
        }
    }

    public final void pGHyP(boolean z10) {
        l0cqwz.ZnYtB8l znYtB8l;
        irvr1b.LksRT6.aXYSYCVY();
        EzDLb.RFQ3AA8 rfq3aa8 = this.nyeBEo;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
            this.nyeBEo = null;
        }
        l0cqwz.AliKj1I aliKj1I = this.mK94T;
        if (aliKj1I != null) {
            aliKj1I.eszJ2B0a();
            this.mK94T = null;
        }
        if (!z10 && (znYtB8l = this.eTQUrp) != null) {
            znYtB8l.eLbhX59K();
            this.eTQUrp = null;
        }
        zPJpxWz().eszJ2B0a();
    }

    public int pIeOLUO0() {
        int iBaBvqf;
        synchronized (this.oyaOvpOs) {
            iBaBvqf = this.bsO5Vo;
            if (iBaBvqf == -1) {
                iBaBvqf = ((androidx.camera.core.impl.IvVqPzQ) q1ORKN()).baBvqf(2);
            }
        }
        return iBaBvqf;
    }

    public final boolean pfHToxF() {
        if (rjljd6i() == null) {
            return false;
        }
        rjljd6i().q1ORKN().ceTXybVl(null);
        return false;
    }

    public final Rect pv6OM() {
        Rect rectGA0EO = gA0EO();
        Size sizeOZ7qYn = oZ7qYn();
        Objects.requireNonNull(sizeOZ7qYn);
        if (rectGA0EO != null) {
            return rectGA0EO;
        }
        if (!jo3h9.AAnYcst.oZ7qYn(this.sMxPLer)) {
            return new Rect(0, 0, sizeOZ7qYn.getWidth(), sizeOZ7qYn.getHeight());
        }
        androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
        Objects.requireNonNull(qChIE25gRjljd6i);
        int iOyaOvpOs = oyaOvpOs(qChIE25gRjljd6i);
        Rational rational = new Rational(this.sMxPLer.getDenominator(), this.sMxPLer.getNumerator());
        if (!irvr1b.RkdvoZ.rjljd6i(iOyaOvpOs)) {
            rational = this.sMxPLer;
        }
        Rect rectEszJ2B0a = jo3h9.AAnYcst.eszJ2B0a(sizeOZ7qYn, rational);
        Objects.requireNonNull(rectEszJ2B0a);
        return rectEszJ2B0a;
    }

    public final void pwNLHN6() {
        h50zL1N(this.c1pvtY);
    }

    public boolean r5PETn() {
        return ((Boolean) q1ORKN().zDWsfFRp(androidx.camera.core.impl.IvVqPzQ.htsFy, Boolean.FALSE)).booleanValue();
    }

    public void rD35B(JQAVH jqavh) {
        this.c1pvtY = o6e1e5.Lx1jI.dUI84(jqavh);
        pwNLHN6();
    }

    @Override // nuw20tz.Sk4GIh
    public void rrOpSI() {
        cn2fu();
    }

    public void rxiMtKDl() {
        synchronized (this.oyaOvpOs) {
            try {
                Integer num = (Integer) this.oyaOvpOs.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != pIeOLUO0()) {
                    elpzZmY();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ sVizei(androidx.camera.core.impl.UjGBKKw ujGBKKw, Ncz6mJ.AAnYcst aAnYcst) {
        yRhi0ouT(aAnYcst);
        if (ujGBKKw.rtsRj().eszJ2B0a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            androidx.camera.core.impl.MkXy0K3 mkXy0K3AXYSYCVY = aAnYcst.aXYSYCVY();
            androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = androidx.camera.core.impl.IvVqPzQ.jNLC3lHE;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(mkXy0K3AXYSYCVY.zDWsfFRp(mY3jR, bool2))) {
                BcXKTU.q1ORKN("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                BcXKTU.ivfTYNl("ImageCapture", "Requesting software JPEG due to device quirk.");
                aAnYcst.aXYSYCVY().f4bPf(mY3jR, bool2);
            }
        }
        boolean zAx4dV = ax4dV(aAnYcst.aXYSYCVY());
        Integer num = (Integer) aAnYcst.aXYSYCVY().zDWsfFRp(androidx.camera.core.impl.IvVqPzQ.hOK23P5, null);
        if (num != null) {
            wodoxfe.HicDZW.aXYSYCVY(!pfHToxF() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, Integer.valueOf(zAx4dV ? 35 : num.intValue()));
        } else if (oG3PNj(aAnYcst.aXYSYCVY())) {
            aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 32);
        } else if (gGesuy64(aAnYcst.aXYSYCVY())) {
            aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 32);
            aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.qLLw0g, 256);
        } else if (jwHWK(aAnYcst.aXYSYCVY())) {
            aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 4101);
            aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.q1ORKN, AfGFIA.eLbhX59K);
        } else if (zAx4dV) {
            aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 35);
        } else {
            List list = (List) aAnYcst.aXYSYCVY().zDWsfFRp(androidx.camera.core.impl.PI2oT3rO.oyaOvpOs, null);
            if (list == null || rE2D9ww(list, 256)) {
                aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 256);
            } else if (rE2D9ww(list, 35)) {
                aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 35);
            }
        }
        return aAnYcst.ivfTYNl();
    }

    public final SiyNFU sgCXktTD() {
        rjljd6i().q1ORKN().ceTXybVl(null);
        return null;
    }

    public void sxIF4R1(final GU39Hcg gU39Hcg, final Executor executor, final W7Cnq5 w7Cnq5) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: nuw20tz.ZnYtB8l
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.sxIF4R1(gU39Hcg, executor, w7Cnq5);
                }
            });
        } else {
            hFmLjv(executor, null, w7Cnq5, gU39Hcg, null);
        }
    }

    public kh5243.N1vNRFSd tV9jQB5(List list) {
        irvr1b.LksRT6.aXYSYCVY();
        return z4yzqcs.SFMiYa.c1pvtY(zPJpxWz().ivfTYNl(list, this.rtsRj, this.n84TFkA9), new cep38wc.MY3jR() { // from class: nuw20tz.VX4rr
            @Override // cep38wc.MY3jR
            public final Object apply(Object obj) {
                return B7egvu.gbFHS2((List) obj);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
    }

    public String toString() {
        return "ImageCapture:" + jAM6dcNA();
    }

    public final int u4hrVG5i() {
        androidx.camera.core.impl.IvVqPzQ ivVqPzQ = (androidx.camera.core.impl.IvVqPzQ) q1ORKN();
        if (ivVqPzQ.ivfTYNl(androidx.camera.core.impl.IvVqPzQ.wZvYQ)) {
            return ivVqPzQ.supclA();
        }
        int i10 = this.rtsRj;
        if (i10 == 0) {
            return 100;
        }
        if (i10 == 1 || i10 == 2) {
            return 95;
        }
        throw new IllegalStateException("CaptureMode " + this.rtsRj + " is invalid");
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ uTIfLNK0(boolean z10, CkUmZ9 ckUmZ9) {
        RFQ3AA8 rfq3aa8 = jdF33N;
        androidx.camera.core.impl.D4KLUvX d4KLUvXEszJ2B0a = ckUmZ9.eszJ2B0a(rfq3aa8.eszJ2B0a().jNLC3lHE(), k1RnCK1W());
        if (z10) {
            d4KLUvXEszJ2B0a = androidx.camera.core.impl.D4KLUvX.kOOHmYh(d4KLUvXEszJ2B0a, rfq3aa8.eszJ2B0a());
        }
        if (d4KLUvXEszJ2B0a == null) {
            return null;
        }
        return jdF33N(d4KLUvXEszJ2B0a).ivfTYNl();
    }

    public void xAepMXB(int i10) {
        int iNZaGFW = nZaGFW();
        if (!akPTh9t(i10) || this.sMxPLer == null) {
            return;
        }
        this.sMxPLer = jo3h9.AAnYcst.osx7Pl0E(Math.abs(irvr1b.RFQ3AA8.aXYSYCVY(i10) - irvr1b.RFQ3AA8.aXYSYCVY(iNZaGFW)), this.sMxPLer);
    }

    public final void yRhi0ouT(Ncz6mJ.AAnYcst aAnYcst) {
        Set<j0ovot.AAnYcst> setYxejkub = yxejkub();
        if (setYxejkub != null) {
            int iOsx7Pl0E = 0;
            for (j0ovot.AAnYcst aAnYcst2 : setYxejkub) {
                if (aAnYcst2 instanceof fvzau.LNd998w) {
                    iOsx7Pl0E = ((fvzau.LNd998w) aAnYcst2).osx7Pl0E();
                }
            }
            aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IvVqPzQ.yiLiUsMh, Integer.valueOf(iOsx7Pl0E));
        }
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy yiLiUsMh(GAJbYy gAJbYy, GAJbYy gAJbYy2) {
        BcXKTU.eszJ2B0a("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + gAJbYy + ", secondaryStreamSpec " + gAJbYy2);
        EzDLb.AAnYcst aAnYcstZgyCN88q = zgyCN88q(qLLw0g(), (androidx.camera.core.impl.IvVqPzQ) q1ORKN(), gAJbYy);
        this.eImdmIyv = aAnYcstZgyCN88q;
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{aAnYcstZgyCN88q.mTWLV()}));
        d3penA();
        return gAJbYy;
    }

    public final EzDLb.AAnYcst zgyCN88q(String str, androidx.camera.core.impl.IvVqPzQ ivVqPzQ, GAJbYy gAJbYy) {
        irvr1b.LksRT6.aXYSYCVY();
        String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, gAJbYy);
        Size sizeOsx7Pl0E = gAJbYy.osx7Pl0E();
        androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
        Objects.requireNonNull(qChIE25gRjljd6i);
        boolean z10 = !qChIE25gRjljd6i.jAM6dcNA();
        if (this.mK94T != null) {
            wodoxfe.HicDZW.rjljd6i(z10);
            this.mK94T.eszJ2B0a();
        }
        Set setZDWsfFRp = cNOKsX(rjljd6i().aXYSYCVY()).zDWsfFRp();
        wodoxfe.HicDZW.aXYSYCVY(setZDWsfFRp.contains(Integer.valueOf(aB0u11())), "The specified output format (" + aB0u11() + ") is not supported by current configuration. Supported output formats: " + setZDWsfFRp);
        CameraCharacteristics cameraCharacteristics = null;
        l0cqwz.RNKsLmd rNKsLmdIQPti = r5PETn() ? iQPti(ivVqPzQ.getInputFormat(), sizeOsx7Pl0E) : null;
        if (rjljd6i() != null) {
            try {
                Object objJAM6dcNA = rjljd6i().osx7Pl0E().jAM6dcNA();
                if (objJAM6dcNA instanceof CameraCharacteristics) {
                    cameraCharacteristics = (CameraCharacteristics) objJAM6dcNA;
                }
            } catch (Exception unused) {
            }
        }
        uYRSwDm();
        this.mK94T = new l0cqwz.AliKj1I(ivVqPzQ, sizeOsx7Pl0E, cameraCharacteristics, null, z10, rNKsLmdIQPti);
        if (this.eTQUrp == null) {
            this.eTQUrp = q1ORKN().yxejkub().eszJ2B0a(this.wtGiK9b);
        }
        this.eTQUrp.zDWsfFRp(this.mK94T);
        EzDLb.AAnYcst aAnYcstOsx7Pl0E = this.mK94T.osx7Pl0E(gAJbYy.osx7Pl0E());
        aAnYcstOsx7Pl0E.eTQUrp(gAJbYy.dUI84());
        if (k1RnCK1W() == 2 && !gAJbYy.oZ7qYn()) {
            zPJpxWz().aXYSYCVY(aAnYcstOsx7Pl0E);
        }
        if (gAJbYy.zDWsfFRp() != null) {
            aAnYcstOsx7Pl0E.dUI84(gAJbYy.zDWsfFRp());
        }
        EzDLb.RFQ3AA8 rfq3aa8 = this.nyeBEo;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
        }
        EzDLb.RFQ3AA8 rfq3aa9 = new EzDLb.RFQ3AA8(new EzDLb.LNd998w() { // from class: nuw20tz.AL02fFI
            @Override // androidx.camera.core.impl.EzDLb.LNd998w
            public final void eszJ2B0a(EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq5) {
                B7egvu.zlPyDfl(this.eszJ2B0a, ezDLb, w7Cnq5);
            }
        });
        this.nyeBEo = rfq3aa9;
        aAnYcstOsx7Pl0E.n84TFkA9(rfq3aa9);
        return aAnYcstOsx7Pl0E;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface W7Cnq5 {
        void ivfTYNl(TPlO3 tPlO3);

        void zDWsfFRp(HicDZW hicDZW);

        default void aXYSYCVY() {
        }

        default void eLbhX59K(Bitmap bitmap) {
        }

        default void eszJ2B0a(int i10) {
        }
    }
}
