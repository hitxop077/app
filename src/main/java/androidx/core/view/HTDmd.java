package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HTDmd {
    public static final HTDmd aXYSYCVY;
    public final U080F eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS extends Lx1jI {
        public static final HTDmd jAM6dcNA = HTDmd.mK94T(WindowInsets.CONSUMED);

        public Bv3FS(HTDmd hTDmd, WindowInsets windowInsets) {
            super(hTDmd, windowInsets);
        }

        @Override // androidx.core.view.HTDmd.GU39Hcg, androidx.core.view.HTDmd.U080F
        public xg1i86h.N1vNRFSd dUI84(int i10) {
            return xg1i86h.N1vNRFSd.ivfTYNl(this.eLbhX59K.getInsets(Gyx10a.eszJ2B0a(i10)));
        }

        @Override // androidx.core.view.HTDmd.GU39Hcg, androidx.core.view.HTDmd.U080F
        public xg1i86h.N1vNRFSd oZ7qYn(int i10) {
            return xg1i86h.N1vNRFSd.ivfTYNl(this.eLbhX59K.getInsetsIgnoringVisibility(Gyx10a.eszJ2B0a(i10)));
        }

        @Override // androidx.core.view.HTDmd.GU39Hcg, androidx.core.view.HTDmd.U080F
        public boolean rJCQt16(int i10) {
            return this.eLbhX59K.isVisible(Gyx10a.eszJ2B0a(i10));
        }

        public Bv3FS(HTDmd hTDmd, Bv3FS bv3FS) {
            super(hTDmd, bv3FS);
        }

        @Override // androidx.core.view.HTDmd.GU39Hcg, androidx.core.view.HTDmd.U080F
        public final void zDWsfFRp(View view) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class Gyx10a {
        public static int eszJ2B0a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH extends HicDZW {
        public JQAVH(HTDmd hTDmd, WindowInsets windowInsets) {
            super(hTDmd, windowInsets);
        }

        @Override // androidx.core.view.HTDmd.GU39Hcg, androidx.core.view.HTDmd.U080F
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JQAVH)) {
                return false;
            }
            JQAVH jqavh = (JQAVH) obj;
            return Objects.equals(this.eLbhX59K, jqavh.eLbhX59K) && Objects.equals(this.dUI84, jqavh.dUI84) && GU39Hcg.wtGiK9b(this.oZ7qYn, jqavh.oZ7qYn);
        }

        @Override // androidx.core.view.HTDmd.U080F
        public HTDmd eszJ2B0a() {
            return HTDmd.mK94T(this.eLbhX59K.consumeDisplayCutout());
        }

        @Override // androidx.core.view.HTDmd.U080F
        public int hashCode() {
            return this.eLbhX59K.hashCode();
        }

        @Override // androidx.core.view.HTDmd.U080F
        public androidx.core.view.NUIvmoc osx7Pl0E() {
            return androidx.core.view.NUIvmoc.osx7Pl0E(this.eLbhX59K.getDisplayCutout());
        }

        public JQAVH(HTDmd hTDmd, JQAVH jqavh) {
            super(hTDmd, jqavh);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends RFQ3AA8 {
        public LNd998w() {
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public void eLbhX59K(int i10, xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eLbhX59K.setInsets(Gyx10a.eszJ2B0a(i10), n1vNRFSd.osx7Pl0E());
        }

        public LNd998w(HTDmd hTDmd) {
            super(hTDmd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends LNd998w {
        public N1vNRFSd() {
        }

        public N1vNRFSd(HTDmd hTDmd) {
            super(hTDmd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc {
        public static int eszJ2B0a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i12 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SFMiYa extends VVpVRy {
        public static final HTDmd rtsRj = HTDmd.mK94T(WindowInsets.CONSUMED);

        public SFMiYa(HTDmd hTDmd, WindowInsets windowInsets) {
            super(hTDmd, windowInsets);
        }

        @Override // androidx.core.view.HTDmd.Bv3FS, androidx.core.view.HTDmd.GU39Hcg, androidx.core.view.HTDmd.U080F
        public xg1i86h.N1vNRFSd dUI84(int i10) {
            return xg1i86h.N1vNRFSd.ivfTYNl(this.eLbhX59K.getInsets(NUIvmoc.eszJ2B0a(i10)));
        }

        @Override // androidx.core.view.HTDmd.Bv3FS, androidx.core.view.HTDmd.GU39Hcg, androidx.core.view.HTDmd.U080F
        public xg1i86h.N1vNRFSd oZ7qYn(int i10) {
            return xg1i86h.N1vNRFSd.ivfTYNl(this.eLbhX59K.getInsetsIgnoringVisibility(NUIvmoc.eszJ2B0a(i10)));
        }

        @Override // androidx.core.view.HTDmd.Bv3FS, androidx.core.view.HTDmd.GU39Hcg, androidx.core.view.HTDmd.U080F
        public boolean rJCQt16(int i10) {
            return this.eLbhX59K.isVisible(NUIvmoc.eszJ2B0a(i10));
        }

        public SFMiYa(HTDmd hTDmd, SFMiYa sFMiYa) {
            super(hTDmd, sFMiYa);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk {
        public static int aXYSYCVY() {
            return 128;
        }

        public static int dUI84() {
            return 1;
        }

        public static int eLbhX59K() {
            return 8;
        }

        public static int eszJ2B0a() {
            return 4;
        }

        public static int ivfTYNl() {
            return 32;
        }

        public static int oZ7qYn() {
            return 519;
        }

        public static int osx7Pl0E() {
            return 2;
        }

        public static int rjljd6i() {
            return 16;
        }

        public static int zDWsfFRp(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            if (i10 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        public static int zPJpxWz() {
            return 64;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy extends Bv3FS {
        public VVpVRy(HTDmd hTDmd, WindowInsets windowInsets) {
            super(hTDmd, windowInsets);
        }

        public VVpVRy(HTDmd hTDmd, VVpVRy vVpVRy) {
            super(hTDmd, vVpVRy);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 {
        public xg1i86h.N1vNRFSd[] aXYSYCVY;
        public final HTDmd eszJ2B0a;

        public W7Cnq5() {
            this(new HTDmd((HTDmd) null));
        }

        public abstract HTDmd aXYSYCVY();

        public abstract void dUI84(xg1i86h.N1vNRFSd n1vNRFSd);

        public void eLbhX59K(int i10, xg1i86h.N1vNRFSd n1vNRFSd) {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new xg1i86h.N1vNRFSd[10];
            }
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.aXYSYCVY[VI3TfJlk.zDWsfFRp(i11)] = n1vNRFSd;
                }
            }
        }

        public final void eszJ2B0a() {
            xg1i86h.N1vNRFSd[] n1vNRFSdArr = this.aXYSYCVY;
            if (n1vNRFSdArr != null) {
                xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = n1vNRFSdArr[VI3TfJlk.zDWsfFRp(1)];
                xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2 = this.aXYSYCVY[VI3TfJlk.zDWsfFRp(2)];
                if (n1vNRFSdOsx7Pl0E2 == null) {
                    n1vNRFSdOsx7Pl0E2 = this.eszJ2B0a.osx7Pl0E(2);
                }
                if (n1vNRFSdOsx7Pl0E == null) {
                    n1vNRFSdOsx7Pl0E = this.eszJ2B0a.osx7Pl0E(1);
                }
                dUI84(xg1i86h.N1vNRFSd.eszJ2B0a(n1vNRFSdOsx7Pl0E, n1vNRFSdOsx7Pl0E2));
                xg1i86h.N1vNRFSd n1vNRFSd = this.aXYSYCVY[VI3TfJlk.zDWsfFRp(16)];
                if (n1vNRFSd != null) {
                    osx7Pl0E(n1vNRFSd);
                }
                xg1i86h.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY[VI3TfJlk.zDWsfFRp(32)];
                if (n1vNRFSd2 != null) {
                    zDWsfFRp(n1vNRFSd2);
                }
                xg1i86h.N1vNRFSd n1vNRFSd3 = this.aXYSYCVY[VI3TfJlk.zDWsfFRp(64)];
                if (n1vNRFSd3 != null) {
                    oZ7qYn(n1vNRFSd3);
                }
            }
        }

        public abstract void ivfTYNl(xg1i86h.N1vNRFSd n1vNRFSd);

        public W7Cnq5(HTDmd hTDmd) {
            this.eszJ2B0a = hTDmd;
        }

        public void oZ7qYn(xg1i86h.N1vNRFSd n1vNRFSd) {
        }

        public void osx7Pl0E(xg1i86h.N1vNRFSd n1vNRFSd) {
        }

        public void zDWsfFRp(xg1i86h.N1vNRFSd n1vNRFSd) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends N1vNRFSd {
        public XbU7b() {
        }

        @Override // androidx.core.view.HTDmd.LNd998w, androidx.core.view.HTDmd.W7Cnq5
        public void eLbhX59K(int i10, xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eLbhX59K.setInsets(NUIvmoc.eszJ2B0a(i10), n1vNRFSd.osx7Pl0E());
        }

        public XbU7b(HTDmd hTDmd) {
            super(hTDmd);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            aXYSYCVY = SFMiYa.rtsRj;
        } else if (i10 >= 30) {
            aXYSYCVY = Bv3FS.jAM6dcNA;
        } else {
            aXYSYCVY = U080F.aXYSYCVY;
        }
    }

    public HTDmd(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            this.eszJ2B0a = new SFMiYa(this, windowInsets);
            return;
        }
        if (i10 >= 31) {
            this.eszJ2B0a = new VVpVRy(this, windowInsets);
            return;
        }
        if (i10 >= 30) {
            this.eszJ2B0a = new Bv3FS(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.eszJ2B0a = new Lx1jI(this, windowInsets);
        } else if (i10 >= 28) {
            this.eszJ2B0a = new JQAVH(this, windowInsets);
        } else {
            this.eszJ2B0a = new HicDZW(this, windowInsets);
        }
    }

    public static HTDmd eTQUrp(WindowInsets windowInsets, View view) {
        HTDmd hTDmd = new HTDmd((WindowInsets) wodoxfe.HicDZW.dUI84(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            hTDmd.bsO5Vo(B7egvu.z3luKc(view));
            hTDmd.zDWsfFRp(view.getRootView());
            hTDmd.c1pvtY(view.getWindowSystemUiVisibility());
        }
        return hTDmd;
    }

    public static HTDmd mK94T(WindowInsets windowInsets) {
        return eTQUrp(windowInsets, null);
    }

    public static xg1i86h.N1vNRFSd mTWLV(xg1i86h.N1vNRFSd n1vNRFSd, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, n1vNRFSd.eszJ2B0a - i10);
        int iMax2 = Math.max(0, n1vNRFSd.aXYSYCVY - i11);
        int iMax3 = Math.max(0, n1vNRFSd.eLbhX59K - i12);
        int iMax4 = Math.max(0, n1vNRFSd.zDWsfFRp - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? n1vNRFSd : xg1i86h.N1vNRFSd.eLbhX59K(iMax, iMax2, iMax3, iMax4);
    }

    public HTDmd aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public void bsO5Vo(HTDmd hTDmd) {
        this.eszJ2B0a.oyaOvpOs(hTDmd);
    }

    public void c1pvtY(int i10) {
        this.eszJ2B0a.bsO5Vo(i10);
    }

    public xg1i86h.N1vNRFSd dUI84(int i10) {
        return this.eszJ2B0a.oZ7qYn(i10);
    }

    public WindowInsets eImdmIyv() {
        U080F u080f = this.eszJ2B0a;
        if (u080f instanceof GU39Hcg) {
            return ((GU39Hcg) u080f).eLbhX59K;
        }
        return null;
    }

    public HTDmd eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HTDmd) {
            return wodoxfe.LNd998w.eszJ2B0a(this.eszJ2B0a, ((HTDmd) obj).eszJ2B0a);
        }
        return false;
    }

    public HTDmd eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public int hashCode() {
        U080F u080f = this.eszJ2B0a;
        if (u080f == null) {
            return 0;
        }
        return u080f.hashCode();
    }

    public androidx.core.view.NUIvmoc ivfTYNl() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    public boolean jAM6dcNA(int i10) {
        return this.eszJ2B0a.rJCQt16(i10);
    }

    public void n84TFkA9(xg1i86h.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a.rtsRj(n1vNRFSd);
    }

    public xg1i86h.N1vNRFSd oZ7qYn() {
        return this.eszJ2B0a.zPJpxWz();
    }

    public xg1i86h.N1vNRFSd osx7Pl0E(int i10) {
        return this.eszJ2B0a.dUI84(i10);
    }

    public void oyaOvpOs(xg1i86h.N1vNRFSd[] n1vNRFSdArr) {
        this.eszJ2B0a.jAM6dcNA(n1vNRFSdArr);
    }

    public int q1ORKN() {
        return this.eszJ2B0a.q1ORKN().eLbhX59K;
    }

    public int qLLw0g() {
        return this.eszJ2B0a.q1ORKN().eszJ2B0a;
    }

    public boolean rJCQt16() {
        return this.eszJ2B0a.yxejkub();
    }

    public xg1i86h.N1vNRFSd rjljd6i() {
        return this.eszJ2B0a.qLLw0g();
    }

    public HTDmd rtsRj(int i10, int i11, int i12, int i13) {
        return new MY3jR(this).zDWsfFRp(xg1i86h.N1vNRFSd.eLbhX59K(i10, i11, i12, i13)).eszJ2B0a();
    }

    public void sMxPLer(xg1i86h.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a.n84TFkA9(n1vNRFSd);
    }

    public int uTIfLNK0() {
        return this.eszJ2B0a.q1ORKN().aXYSYCVY;
    }

    public boolean uYRSwDm() {
        return !this.eszJ2B0a.q1ORKN().equals(xg1i86h.N1vNRFSd.ivfTYNl);
    }

    public HTDmd yxejkub(int i10, int i11, int i12, int i13) {
        return this.eszJ2B0a.uYRSwDm(i10, i11, i12, i13);
    }

    public void zDWsfFRp(View view) {
        this.eszJ2B0a.zDWsfFRp(view);
    }

    public int zPJpxWz() {
        return this.eszJ2B0a.q1ORKN().zDWsfFRp;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst extends W7Cnq5 {
        public static Constructor dUI84 = null;
        public static Field ivfTYNl = null;
        public static boolean oZ7qYn = false;
        public static boolean osx7Pl0E = false;
        public WindowInsets eLbhX59K;
        public xg1i86h.N1vNRFSd zDWsfFRp;

        public AAnYcst() {
            this.eLbhX59K = rjljd6i();
        }

        private static WindowInsets rjljd6i() {
            if (!osx7Pl0E) {
                try {
                    ivfTYNl = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                osx7Pl0E = true;
            }
            Field field = ivfTYNl;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!oZ7qYn) {
                try {
                    dUI84 = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                oZ7qYn = true;
            }
            Constructor constructor = dUI84;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public HTDmd aXYSYCVY() {
            eszJ2B0a();
            HTDmd hTDmdMK94T = HTDmd.mK94T(this.eLbhX59K);
            hTDmdMK94T.oyaOvpOs(this.aXYSYCVY);
            hTDmdMK94T.sMxPLer(this.zDWsfFRp);
            return hTDmdMK94T;
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public void dUI84(xg1i86h.N1vNRFSd n1vNRFSd) {
            WindowInsets windowInsets = this.eLbhX59K;
            if (windowInsets != null) {
                this.eLbhX59K = windowInsets.replaceSystemWindowInsets(n1vNRFSd.eszJ2B0a, n1vNRFSd.aXYSYCVY, n1vNRFSd.eLbhX59K, n1vNRFSd.zDWsfFRp);
            }
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public void ivfTYNl(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.zDWsfFRp = n1vNRFSd;
        }

        public AAnYcst(HTDmd hTDmd) {
            super(hTDmd);
            this.eLbhX59K = hTDmd.eImdmIyv();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends GU39Hcg {
        public xg1i86h.N1vNRFSd uYRSwDm;

        public HicDZW(HTDmd hTDmd, WindowInsets windowInsets) {
            super(hTDmd, windowInsets);
            this.uYRSwDm = null;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public HTDmd aXYSYCVY() {
            return HTDmd.mK94T(this.eLbhX59K.consumeStableInsets());
        }

        @Override // androidx.core.view.HTDmd.U080F
        public HTDmd eLbhX59K() {
            return HTDmd.mK94T(this.eLbhX59K.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.HTDmd.U080F
        public void n84TFkA9(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.uYRSwDm = n1vNRFSd;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public boolean yxejkub() {
            return this.eLbhX59K.isConsumed();
        }

        @Override // androidx.core.view.HTDmd.U080F
        public final xg1i86h.N1vNRFSd zPJpxWz() {
            if (this.uYRSwDm == null) {
                this.uYRSwDm = xg1i86h.N1vNRFSd.eLbhX59K(this.eLbhX59K.getStableInsetLeft(), this.eLbhX59K.getStableInsetTop(), this.eLbhX59K.getStableInsetRight(), this.eLbhX59K.getStableInsetBottom());
            }
            return this.uYRSwDm;
        }

        public HicDZW(HTDmd hTDmd, HicDZW hicDZW) {
            super(hTDmd, hicDZW);
            this.uYRSwDm = null;
            this.uYRSwDm = hicDZW.uYRSwDm;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends W7Cnq5 {
        public final WindowInsets.Builder eLbhX59K;

        public RFQ3AA8() {
            this.eLbhX59K = CadWAic.eszJ2B0a();
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public HTDmd aXYSYCVY() {
            eszJ2B0a();
            HTDmd hTDmdMK94T = HTDmd.mK94T(this.eLbhX59K.build());
            hTDmdMK94T.oyaOvpOs(this.aXYSYCVY);
            return hTDmdMK94T;
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public void dUI84(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eLbhX59K.setSystemWindowInsets(n1vNRFSd.osx7Pl0E());
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public void ivfTYNl(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eLbhX59K.setStableInsets(n1vNRFSd.osx7Pl0E());
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public void oZ7qYn(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eLbhX59K.setTappableElementInsets(n1vNRFSd.osx7Pl0E());
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public void osx7Pl0E(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eLbhX59K.setSystemGestureInsets(n1vNRFSd.osx7Pl0E());
        }

        @Override // androidx.core.view.HTDmd.W7Cnq5
        public void zDWsfFRp(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eLbhX59K.setMandatorySystemGestureInsets(n1vNRFSd.osx7Pl0E());
        }

        public RFQ3AA8(HTDmd hTDmd) {
            WindowInsets.Builder builderEszJ2B0a;
            super(hTDmd);
            WindowInsets windowInsetsEImdmIyv = hTDmd.eImdmIyv();
            if (windowInsetsEImdmIyv != null) {
                builderEszJ2B0a = F2eIDhA8.eszJ2B0a(windowInsetsEImdmIyv);
            } else {
                builderEszJ2B0a = CadWAic.eszJ2B0a();
            }
            this.eLbhX59K = builderEszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg extends U080F {
        public static Field q1ORKN = null;
        public static Class qLLw0g = null;
        public static boolean rjljd6i = false;
        public static Field uTIfLNK0;
        public static Method zPJpxWz;
        public xg1i86h.N1vNRFSd dUI84;
        public final WindowInsets eLbhX59K;
        public xg1i86h.N1vNRFSd ivfTYNl;
        public int oZ7qYn;
        public HTDmd osx7Pl0E;
        public xg1i86h.N1vNRFSd[] zDWsfFRp;

        public GU39Hcg(HTDmd hTDmd, WindowInsets windowInsets) {
            super(hTDmd);
            this.ivfTYNl = null;
            this.eLbhX59K = windowInsets;
        }

        private xg1i86h.N1vNRFSd eImdmIyv() {
            HTDmd hTDmd = this.osx7Pl0E;
            return hTDmd != null ? hTDmd.oZ7qYn() : xg1i86h.N1vNRFSd.ivfTYNl;
        }

        private xg1i86h.N1vNRFSd mK94T(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!rjljd6i) {
                nyeBEo();
            }
            Method method = zPJpxWz;
            if (method != null && qLLw0g != null && q1ORKN != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        return null;
                    }
                    Rect rect = (Rect) q1ORKN.get(uTIfLNK0.get(objInvoke));
                    if (rect != null) {
                        return xg1i86h.N1vNRFSd.zDWsfFRp(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        private static void nyeBEo() {
            try {
                zPJpxWz = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                qLLw0g = cls;
                q1ORKN = cls.getDeclaredField("mVisibleInsets");
                uTIfLNK0 = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                q1ORKN.setAccessible(true);
                uTIfLNK0.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                e10.getMessage();
            }
            rjljd6i = true;
        }

        private xg1i86h.N1vNRFSd sMxPLer(int i10, boolean z10) {
            xg1i86h.N1vNRFSd n1vNRFSdEszJ2B0a = xg1i86h.N1vNRFSd.ivfTYNl;
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    n1vNRFSdEszJ2B0a = xg1i86h.N1vNRFSd.eszJ2B0a(n1vNRFSdEszJ2B0a, c1pvtY(i11, z10));
                }
            }
            return n1vNRFSdEszJ2B0a;
        }

        public static boolean wtGiK9b(int i10, int i11) {
            return (i10 & 6) == (i11 & 6);
        }

        @Override // androidx.core.view.HTDmd.U080F
        public void bsO5Vo(int i10) {
            this.oZ7qYn = i10;
        }

        public xg1i86h.N1vNRFSd c1pvtY(int i10, boolean z10) {
            xg1i86h.N1vNRFSd n1vNRFSdOZ7qYn;
            int i11;
            if (i10 == 1) {
                if (z10) {
                    return xg1i86h.N1vNRFSd.eLbhX59K(0, Math.max(eImdmIyv().aXYSYCVY, q1ORKN().aXYSYCVY), 0, 0);
                }
                return (this.oZ7qYn & 4) != 0 ? xg1i86h.N1vNRFSd.ivfTYNl : xg1i86h.N1vNRFSd.eLbhX59K(0, q1ORKN().aXYSYCVY, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    xg1i86h.N1vNRFSd n1vNRFSdEImdmIyv = eImdmIyv();
                    xg1i86h.N1vNRFSd n1vNRFSdZPJpxWz = zPJpxWz();
                    return xg1i86h.N1vNRFSd.eLbhX59K(Math.max(n1vNRFSdEImdmIyv.eszJ2B0a, n1vNRFSdZPJpxWz.eszJ2B0a), 0, Math.max(n1vNRFSdEImdmIyv.eLbhX59K, n1vNRFSdZPJpxWz.eLbhX59K), Math.max(n1vNRFSdEImdmIyv.zDWsfFRp, n1vNRFSdZPJpxWz.zDWsfFRp));
                }
                if ((this.oZ7qYn & 2) != 0) {
                    return xg1i86h.N1vNRFSd.ivfTYNl;
                }
                xg1i86h.N1vNRFSd n1vNRFSdQ1ORKN = q1ORKN();
                HTDmd hTDmd = this.osx7Pl0E;
                n1vNRFSdOZ7qYn = hTDmd != null ? hTDmd.oZ7qYn() : null;
                int iMin = n1vNRFSdQ1ORKN.zDWsfFRp;
                if (n1vNRFSdOZ7qYn != null) {
                    iMin = Math.min(iMin, n1vNRFSdOZ7qYn.zDWsfFRp);
                }
                return xg1i86h.N1vNRFSd.eLbhX59K(n1vNRFSdQ1ORKN.eszJ2B0a, 0, n1vNRFSdQ1ORKN.eLbhX59K, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return qLLw0g();
                }
                if (i10 == 32) {
                    return rjljd6i();
                }
                if (i10 == 64) {
                    return uTIfLNK0();
                }
                if (i10 != 128) {
                    return xg1i86h.N1vNRFSd.ivfTYNl;
                }
                HTDmd hTDmd2 = this.osx7Pl0E;
                androidx.core.view.NUIvmoc nUIvmocIvfTYNl = hTDmd2 != null ? hTDmd2.ivfTYNl() : osx7Pl0E();
                return nUIvmocIvfTYNl != null ? xg1i86h.N1vNRFSd.eLbhX59K(nUIvmocIvfTYNl.aXYSYCVY(), nUIvmocIvfTYNl.zDWsfFRp(), nUIvmocIvfTYNl.eLbhX59K(), nUIvmocIvfTYNl.eszJ2B0a()) : xg1i86h.N1vNRFSd.ivfTYNl;
            }
            xg1i86h.N1vNRFSd[] n1vNRFSdArr = this.zDWsfFRp;
            n1vNRFSdOZ7qYn = n1vNRFSdArr != null ? n1vNRFSdArr[VI3TfJlk.zDWsfFRp(8)] : null;
            if (n1vNRFSdOZ7qYn != null) {
                return n1vNRFSdOZ7qYn;
            }
            xg1i86h.N1vNRFSd n1vNRFSdQ1ORKN2 = q1ORKN();
            xg1i86h.N1vNRFSd n1vNRFSdEImdmIyv2 = eImdmIyv();
            int i12 = n1vNRFSdQ1ORKN2.zDWsfFRp;
            if (i12 > n1vNRFSdEImdmIyv2.zDWsfFRp) {
                return xg1i86h.N1vNRFSd.eLbhX59K(0, 0, 0, i12);
            }
            xg1i86h.N1vNRFSd n1vNRFSd = this.dUI84;
            return (n1vNRFSd == null || n1vNRFSd.equals(xg1i86h.N1vNRFSd.ivfTYNl) || (i11 = this.dUI84.zDWsfFRp) <= n1vNRFSdEImdmIyv2.zDWsfFRp) ? xg1i86h.N1vNRFSd.ivfTYNl : xg1i86h.N1vNRFSd.eLbhX59K(0, 0, 0, i11);
        }

        @Override // androidx.core.view.HTDmd.U080F
        public xg1i86h.N1vNRFSd dUI84(int i10) {
            return sMxPLer(i10, false);
        }

        public boolean eTQUrp(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !c1pvtY(i10, false).equals(xg1i86h.N1vNRFSd.ivfTYNl);
        }

        @Override // androidx.core.view.HTDmd.U080F
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            return Objects.equals(this.dUI84, gU39Hcg.dUI84) && wtGiK9b(this.oZ7qYn, gU39Hcg.oZ7qYn);
        }

        @Override // androidx.core.view.HTDmd.U080F
        public void ivfTYNl(HTDmd hTDmd) {
            hTDmd.bsO5Vo(this.osx7Pl0E);
            hTDmd.n84TFkA9(this.dUI84);
            hTDmd.c1pvtY(this.oZ7qYn);
        }

        @Override // androidx.core.view.HTDmd.U080F
        public void jAM6dcNA(xg1i86h.N1vNRFSd[] n1vNRFSdArr) {
            this.zDWsfFRp = n1vNRFSdArr;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public boolean mTWLV() {
            return this.eLbhX59K.isRound();
        }

        @Override // androidx.core.view.HTDmd.U080F
        public xg1i86h.N1vNRFSd oZ7qYn(int i10) {
            return sMxPLer(i10, true);
        }

        @Override // androidx.core.view.HTDmd.U080F
        public void oyaOvpOs(HTDmd hTDmd) {
            this.osx7Pl0E = hTDmd;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public final xg1i86h.N1vNRFSd q1ORKN() {
            if (this.ivfTYNl == null) {
                this.ivfTYNl = xg1i86h.N1vNRFSd.eLbhX59K(this.eLbhX59K.getSystemWindowInsetLeft(), this.eLbhX59K.getSystemWindowInsetTop(), this.eLbhX59K.getSystemWindowInsetRight(), this.eLbhX59K.getSystemWindowInsetBottom());
            }
            return this.ivfTYNl;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public boolean rJCQt16(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0 && !eTQUrp(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public void rtsRj(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.dUI84 = n1vNRFSd;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public HTDmd uYRSwDm(int i10, int i11, int i12, int i13) {
            MY3jR mY3jR = new MY3jR(HTDmd.mK94T(this.eLbhX59K));
            mY3jR.zDWsfFRp(HTDmd.mTWLV(q1ORKN(), i10, i11, i12, i13));
            mY3jR.eLbhX59K(HTDmd.mTWLV(zPJpxWz(), i10, i11, i12, i13));
            return mY3jR.eszJ2B0a();
        }

        @Override // androidx.core.view.HTDmd.U080F
        public void zDWsfFRp(View view) {
            xg1i86h.N1vNRFSd n1vNRFSdMK94T = mK94T(view);
            if (n1vNRFSdMK94T == null) {
                n1vNRFSdMK94T = xg1i86h.N1vNRFSd.ivfTYNl;
            }
            rtsRj(n1vNRFSdMK94T);
        }

        public GU39Hcg(HTDmd hTDmd, GU39Hcg gU39Hcg) {
            this(hTDmd, new WindowInsets(gU39Hcg.eLbhX59K));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI extends JQAVH {
        public xg1i86h.N1vNRFSd mTWLV;
        public xg1i86h.N1vNRFSd rJCQt16;
        public xg1i86h.N1vNRFSd yxejkub;

        public Lx1jI(HTDmd hTDmd, WindowInsets windowInsets) {
            super(hTDmd, windowInsets);
            this.yxejkub = null;
            this.mTWLV = null;
            this.rJCQt16 = null;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public xg1i86h.N1vNRFSd qLLw0g() {
            if (this.yxejkub == null) {
                this.yxejkub = xg1i86h.N1vNRFSd.ivfTYNl(this.eLbhX59K.getSystemGestureInsets());
            }
            return this.yxejkub;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public xg1i86h.N1vNRFSd rjljd6i() {
            if (this.mTWLV == null) {
                this.mTWLV = xg1i86h.N1vNRFSd.ivfTYNl(this.eLbhX59K.getMandatorySystemGestureInsets());
            }
            return this.mTWLV;
        }

        @Override // androidx.core.view.HTDmd.U080F
        public xg1i86h.N1vNRFSd uTIfLNK0() {
            if (this.rJCQt16 == null) {
                this.rJCQt16 = xg1i86h.N1vNRFSd.ivfTYNl(this.eLbhX59K.getTappableElementInsets());
            }
            return this.rJCQt16;
        }

        @Override // androidx.core.view.HTDmd.GU39Hcg, androidx.core.view.HTDmd.U080F
        public HTDmd uYRSwDm(int i10, int i11, int i12, int i13) {
            return HTDmd.mK94T(this.eLbhX59K.inset(i10, i11, i12, i13));
        }

        public Lx1jI(HTDmd hTDmd, Lx1jI lx1jI) {
            super(hTDmd, lx1jI);
            this.yxejkub = null;
            this.mTWLV = null;
            this.rJCQt16 = null;
        }

        @Override // androidx.core.view.HTDmd.HicDZW, androidx.core.view.HTDmd.U080F
        public void n84TFkA9(xg1i86h.N1vNRFSd n1vNRFSd) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final W7Cnq5 eszJ2B0a;

        public MY3jR() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.eszJ2B0a = new XbU7b();
                return;
            }
            if (i10 >= 31) {
                this.eszJ2B0a = new N1vNRFSd();
                return;
            }
            if (i10 >= 30) {
                this.eszJ2B0a = new LNd998w();
            } else if (i10 >= 29) {
                this.eszJ2B0a = new RFQ3AA8();
            } else {
                this.eszJ2B0a = new AAnYcst();
            }
        }

        public MY3jR aXYSYCVY(int i10, xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.eLbhX59K(i10, n1vNRFSd);
            return this;
        }

        public MY3jR eLbhX59K(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.ivfTYNl(n1vNRFSd);
            return this;
        }

        public HTDmd eszJ2B0a() {
            return this.eszJ2B0a.aXYSYCVY();
        }

        public MY3jR zDWsfFRp(xg1i86h.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.dUI84(n1vNRFSd);
            return this;
        }

        public MY3jR(HTDmd hTDmd) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.eszJ2B0a = new XbU7b(hTDmd);
                return;
            }
            if (i10 >= 31) {
                this.eszJ2B0a = new N1vNRFSd(hTDmd);
                return;
            }
            if (i10 >= 30) {
                this.eszJ2B0a = new LNd998w(hTDmd);
            } else if (i10 >= 29) {
                this.eszJ2B0a = new RFQ3AA8(hTDmd);
            } else {
                this.eszJ2B0a = new AAnYcst(hTDmd);
            }
        }
    }

    public HTDmd(HTDmd hTDmd) {
        if (hTDmd != null) {
            U080F u080f = hTDmd.eszJ2B0a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34 && (u080f instanceof SFMiYa)) {
                this.eszJ2B0a = new SFMiYa(this, (SFMiYa) u080f);
            } else if (i10 >= 31 && (u080f instanceof VVpVRy)) {
                this.eszJ2B0a = new VVpVRy(this, (VVpVRy) u080f);
            } else if (i10 >= 30 && (u080f instanceof Bv3FS)) {
                this.eszJ2B0a = new Bv3FS(this, (Bv3FS) u080f);
            } else if (i10 >= 29 && (u080f instanceof Lx1jI)) {
                this.eszJ2B0a = new Lx1jI(this, (Lx1jI) u080f);
            } else if (i10 >= 28 && (u080f instanceof JQAVH)) {
                this.eszJ2B0a = new JQAVH(this, (JQAVH) u080f);
            } else if (u080f instanceof HicDZW) {
                this.eszJ2B0a = new HicDZW(this, (HicDZW) u080f);
            } else if (u080f instanceof GU39Hcg) {
                this.eszJ2B0a = new GU39Hcg(this, (GU39Hcg) u080f);
            } else {
                this.eszJ2B0a = new U080F(this);
            }
            u080f.ivfTYNl(this);
            return;
        }
        this.eszJ2B0a = new U080F(this);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class U080F {
        public static final HTDmd aXYSYCVY = new MY3jR().eszJ2B0a().eszJ2B0a().aXYSYCVY().eLbhX59K();
        public final HTDmd eszJ2B0a;

        public U080F(HTDmd hTDmd) {
            this.eszJ2B0a = hTDmd;
        }

        public HTDmd aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public xg1i86h.N1vNRFSd dUI84(int i10) {
            return xg1i86h.N1vNRFSd.ivfTYNl;
        }

        public HTDmd eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof U080F)) {
                return false;
            }
            U080F u080f = (U080F) obj;
            return mTWLV() == u080f.mTWLV() && yxejkub() == u080f.yxejkub() && wodoxfe.LNd998w.eszJ2B0a(q1ORKN(), u080f.q1ORKN()) && wodoxfe.LNd998w.eszJ2B0a(zPJpxWz(), u080f.zPJpxWz()) && wodoxfe.LNd998w.eszJ2B0a(osx7Pl0E(), u080f.osx7Pl0E());
        }

        public HTDmd eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return wodoxfe.LNd998w.aXYSYCVY(Boolean.valueOf(mTWLV()), Boolean.valueOf(yxejkub()), q1ORKN(), zPJpxWz(), osx7Pl0E());
        }

        public boolean mTWLV() {
            return false;
        }

        public xg1i86h.N1vNRFSd oZ7qYn(int i10) {
            if ((i10 & 8) == 0) {
                return xg1i86h.N1vNRFSd.ivfTYNl;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public androidx.core.view.NUIvmoc osx7Pl0E() {
            return null;
        }

        public xg1i86h.N1vNRFSd q1ORKN() {
            return xg1i86h.N1vNRFSd.ivfTYNl;
        }

        public xg1i86h.N1vNRFSd qLLw0g() {
            return q1ORKN();
        }

        public boolean rJCQt16(int i10) {
            return true;
        }

        public xg1i86h.N1vNRFSd rjljd6i() {
            return q1ORKN();
        }

        public xg1i86h.N1vNRFSd uTIfLNK0() {
            return q1ORKN();
        }

        public HTDmd uYRSwDm(int i10, int i11, int i12, int i13) {
            return aXYSYCVY;
        }

        public boolean yxejkub() {
            return false;
        }

        public xg1i86h.N1vNRFSd zPJpxWz() {
            return xg1i86h.N1vNRFSd.ivfTYNl;
        }

        public void bsO5Vo(int i10) {
        }

        public void ivfTYNl(HTDmd hTDmd) {
        }

        public void jAM6dcNA(xg1i86h.N1vNRFSd[] n1vNRFSdArr) {
        }

        public void n84TFkA9(xg1i86h.N1vNRFSd n1vNRFSd) {
        }

        public void oyaOvpOs(HTDmd hTDmd) {
        }

        public void rtsRj(xg1i86h.N1vNRFSd n1vNRFSd) {
        }

        public void zDWsfFRp(View view) {
        }
    }
}
