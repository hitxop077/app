package sa7qfgf;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW {
    public static HashSet rjljd6i;
    public float aXYSYCVY;
    public Stack dUI84;
    public sa7qfgf.GU39Hcg eLbhX59K;
    public Canvas eszJ2B0a;
    public Stack ivfTYNl;
    public sa7qfgf.AAnYcst.Gyx10a oZ7qYn = null;
    public Stack osx7Pl0E;
    public GU39Hcg zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements sa7qfgf.GU39Hcg.H8UuVVi {
        public float aXYSYCVY;
        public float eLbhX59K;
        public boolean oZ7qYn;
        public List eszJ2B0a = new ArrayList();
        public RFQ3AA8 zDWsfFRp = null;
        public boolean ivfTYNl = false;
        public boolean osx7Pl0E = true;
        public int dUI84 = -1;

        public AAnYcst(sa7qfgf.GU39Hcg.XR9Xco xR9Xco) {
            if (xR9Xco == null) {
                return;
            }
            xR9Xco.oZ7qYn(this);
            if (this.oZ7qYn) {
                this.zDWsfFRp.aXYSYCVY((RFQ3AA8) this.eszJ2B0a.get(this.dUI84));
                this.eszJ2B0a.set(this.dUI84, this.zDWsfFRp);
                this.oZ7qYn = false;
            }
            RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
            if (rfq3aa8 != null) {
                this.eszJ2B0a.add(rfq3aa8);
            }
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void aXYSYCVY(float f10, float f11) {
            this.zDWsfFRp.eszJ2B0a(f10, f11);
            this.eszJ2B0a.add(this.zDWsfFRp);
            HicDZW hicDZW = HicDZW.this;
            RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
            this.zDWsfFRp = hicDZW.new RFQ3AA8(f10, f11, f10 - rfq3aa8.eszJ2B0a, f11 - rfq3aa8.aXYSYCVY);
            this.oZ7qYn = false;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void close() {
            this.eszJ2B0a.add(this.zDWsfFRp);
            aXYSYCVY(this.aXYSYCVY, this.eLbhX59K);
            this.oZ7qYn = true;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void eLbhX59K(float f10, float f11, float f12, float f13, float f14, float f15) {
            if (this.osx7Pl0E || this.ivfTYNl) {
                this.zDWsfFRp.eszJ2B0a(f10, f11);
                this.eszJ2B0a.add(this.zDWsfFRp);
                this.ivfTYNl = false;
            }
            this.zDWsfFRp = HicDZW.this.new RFQ3AA8(f14, f15, f14 - f12, f15 - f13);
            this.oZ7qYn = false;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void eszJ2B0a(float f10, float f11) {
            if (this.oZ7qYn) {
                this.zDWsfFRp.aXYSYCVY((RFQ3AA8) this.eszJ2B0a.get(this.dUI84));
                this.eszJ2B0a.set(this.dUI84, this.zDWsfFRp);
                this.oZ7qYn = false;
            }
            RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
            if (rfq3aa8 != null) {
                this.eszJ2B0a.add(rfq3aa8);
            }
            this.aXYSYCVY = f10;
            this.eLbhX59K = f11;
            this.zDWsfFRp = HicDZW.this.new RFQ3AA8(f10, f11, 0.0f, 0.0f);
            this.dUI84 = this.eszJ2B0a.size();
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void ivfTYNl(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            this.ivfTYNl = true;
            this.osx7Pl0E = false;
            RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
            HicDZW.oZ7qYn(rfq3aa8.eszJ2B0a, rfq3aa8.aXYSYCVY, f10, f11, f12, z10, z11, f13, f14, this);
            this.osx7Pl0E = true;
            this.oZ7qYn = false;
        }

        public List osx7Pl0E() {
            return this.eszJ2B0a;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void zDWsfFRp(float f10, float f11, float f12, float f13) {
            this.zDWsfFRp.eszJ2B0a(f10, f11);
            this.eszJ2B0a.add(this.zDWsfFRp);
            this.zDWsfFRp = HicDZW.this.new RFQ3AA8(f12, f13, f12 - f10, f13 - f11);
            this.oZ7qYn = false;
        }
    }

    /* JADX INFO: renamed from: sa7qfgf.HicDZW$HicDZW, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2235HicDZW extends JQAVH {
        public float aXYSYCVY;
        public float eLbhX59K;
        public RectF zDWsfFRp;

        public C2235HicDZW(float f10, float f11) {
            super(HicDZW.this, null);
            this.zDWsfFRp = new RectF();
            this.aXYSYCVY = f10;
            this.eLbhX59K = f11;
        }

        @Override // sa7qfgf.HicDZW.JQAVH
        public void aXYSYCVY(String str) {
            if (HicDZW.this.pjLCAo()) {
                Rect rect = new Rect();
                HicDZW.this.zDWsfFRp.zDWsfFRp.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.aXYSYCVY, this.eLbhX59K);
                this.zDWsfFRp.union(rectF);
            }
            this.aXYSYCVY += HicDZW.this.zDWsfFRp.zDWsfFRp.measureText(str);
        }

        @Override // sa7qfgf.HicDZW.JQAVH
        public boolean eszJ2B0a(sa7qfgf.GU39Hcg.AL02fFI aL02fFI) {
            if (!(aL02fFI instanceof sa7qfgf.GU39Hcg.VX4rr)) {
                return true;
            }
            sa7qfgf.GU39Hcg.VX4rr vX4rr = (sa7qfgf.GU39Hcg.VX4rr) aL02fFI;
            sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = aL02fFI.eszJ2B0a.n84TFkA9(vX4rr.yxejkub);
            if (uvR31TdN84TFkA9 == null) {
                HicDZW.fk0tr("TextPath path reference '%s' not found", vX4rr.yxejkub);
                return false;
            }
            sa7qfgf.GU39Hcg.Jg4Z0Io9 jg4Z0Io9 = (sa7qfgf.GU39Hcg.Jg4Z0Io9) uvR31TdN84TFkA9;
            Path pathOsx7Pl0E = HicDZW.this.new LNd998w(jg4Z0Io9.yxejkub).osx7Pl0E();
            Matrix matrix = jg4Z0Io9.uYRSwDm;
            if (matrix != null) {
                pathOsx7Pl0E.transform(matrix);
            }
            RectF rectF = new RectF();
            pathOsx7Pl0E.computeBounds(rectF, true);
            this.zDWsfFRp.union(rectF);
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class JQAVH {
        public JQAVH() {
        }

        public abstract void aXYSYCVY(String str);

        public boolean eszJ2B0a(sa7qfgf.GU39Hcg.AL02fFI aL02fFI) {
            return true;
        }

        public /* synthetic */ JQAVH(HicDZW hicDZW, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements sa7qfgf.GU39Hcg.H8UuVVi {
        public float aXYSYCVY;
        public float eLbhX59K;
        public Path eszJ2B0a = new Path();

        public LNd998w(sa7qfgf.GU39Hcg.XR9Xco xR9Xco) {
            if (xR9Xco == null) {
                return;
            }
            xR9Xco.oZ7qYn(this);
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void aXYSYCVY(float f10, float f11) {
            this.eszJ2B0a.lineTo(f10, f11);
            this.aXYSYCVY = f10;
            this.eLbhX59K = f11;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void close() {
            this.eszJ2B0a.close();
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void eLbhX59K(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.eszJ2B0a.cubicTo(f10, f11, f12, f13, f14, f15);
            this.aXYSYCVY = f14;
            this.eLbhX59K = f15;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void eszJ2B0a(float f10, float f11) {
            this.eszJ2B0a.moveTo(f10, f11);
            this.aXYSYCVY = f10;
            this.eLbhX59K = f11;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void ivfTYNl(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            HicDZW.oZ7qYn(this.aXYSYCVY, this.eLbhX59K, f10, f11, f12, z10, z11, f13, f14, this);
            this.aXYSYCVY = f13;
            this.eLbhX59K = f14;
        }

        public Path osx7Pl0E() {
            return this.eszJ2B0a;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void zDWsfFRp(float f10, float f11, float f12, float f13) {
            this.eszJ2B0a.quadTo(f10, f11, f12, f13);
            this.aXYSYCVY = f12;
            this.eLbhX59K = f13;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[sa7qfgf.GU39Hcg.GMtmhHQ.LNd998w.values().length];
            eLbhX59K = iArr;
            try {
                iArr[sa7qfgf.GU39Hcg.GMtmhHQ.LNd998w.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eLbhX59K[sa7qfgf.GU39Hcg.GMtmhHQ.LNd998w.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eLbhX59K[sa7qfgf.GU39Hcg.GMtmhHQ.LNd998w.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[sa7qfgf.GU39Hcg.GMtmhHQ.RFQ3AA8.values().length];
            aXYSYCVY = iArr2;
            try {
                iArr2[sa7qfgf.GU39Hcg.GMtmhHQ.RFQ3AA8.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                aXYSYCVY[sa7qfgf.GU39Hcg.GMtmhHQ.RFQ3AA8.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                aXYSYCVY[sa7qfgf.GU39Hcg.GMtmhHQ.RFQ3AA8.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[sa7qfgf.N1vNRFSd.MY3jR.values().length];
            eszJ2B0a = iArr3;
            try {
                iArr3[sa7qfgf.N1vNRFSd.MY3jR.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[sa7qfgf.N1vNRFSd.MY3jR.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[sa7qfgf.N1vNRFSd.MY3jR.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[sa7qfgf.N1vNRFSd.MY3jR.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[sa7qfgf.N1vNRFSd.MY3jR.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[sa7qfgf.N1vNRFSd.MY3jR.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                eszJ2B0a[sa7qfgf.N1vNRFSd.MY3jR.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                eszJ2B0a[sa7qfgf.N1vNRFSd.MY3jR.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends XbU7b {
        public Path ivfTYNl;

        public N1vNRFSd(Path path, float f10, float f11) {
            super(f10, f11);
            this.ivfTYNl = path;
        }

        @Override // sa7qfgf.HicDZW.XbU7b, sa7qfgf.HicDZW.JQAVH
        public void aXYSYCVY(String str) {
            String str2;
            if (HicDZW.this.pjLCAo()) {
                if (HicDZW.this.zDWsfFRp.aXYSYCVY) {
                    str2 = str;
                    HicDZW.this.eszJ2B0a.drawTextOnPath(str2, this.ivfTYNl, this.aXYSYCVY, this.eLbhX59K, HicDZW.this.zDWsfFRp.zDWsfFRp);
                } else {
                    str2 = str;
                }
                if (HicDZW.this.zDWsfFRp.eLbhX59K) {
                    HicDZW.this.eszJ2B0a.drawTextOnPath(str2, this.ivfTYNl, this.aXYSYCVY, this.eLbhX59K, HicDZW.this.zDWsfFRp.ivfTYNl);
                }
            } else {
                str2 = str;
            }
            this.aXYSYCVY += HicDZW.this.zDWsfFRp.zDWsfFRp.measureText(str2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 {
        public float aXYSYCVY;
        public float eLbhX59K;
        public float eszJ2B0a;
        public boolean ivfTYNl = false;
        public float zDWsfFRp;

        public RFQ3AA8(float f10, float f11, float f12, float f13) {
            this.eLbhX59K = 0.0f;
            this.zDWsfFRp = 0.0f;
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                this.eLbhX59K = (float) (((double) f12) / dSqrt);
                this.zDWsfFRp = (float) (((double) f13) / dSqrt);
            }
        }

        public void aXYSYCVY(RFQ3AA8 rfq3aa8) {
            float f10 = rfq3aa8.eLbhX59K;
            float f11 = this.eLbhX59K;
            if (f10 == (-f11)) {
                float f12 = rfq3aa8.zDWsfFRp;
                if (f12 == (-this.zDWsfFRp)) {
                    this.ivfTYNl = true;
                    this.eLbhX59K = -f12;
                    this.zDWsfFRp = rfq3aa8.eLbhX59K;
                    return;
                }
            }
            this.eLbhX59K = f11 + f10;
            this.zDWsfFRp += rfq3aa8.zDWsfFRp;
        }

        public void eszJ2B0a(float f10, float f11) {
            float f12 = f10 - this.eszJ2B0a;
            float f13 = f11 - this.aXYSYCVY;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                f12 = (float) (((double) f12) / dSqrt);
                f13 = (float) (((double) f13) / dSqrt);
            }
            float f14 = this.eLbhX59K;
            if (f12 != (-f14) || f13 != (-this.zDWsfFRp)) {
                this.eLbhX59K = f14 + f12;
                this.zDWsfFRp += f13;
            } else {
                this.ivfTYNl = true;
                this.eLbhX59K = -f13;
                this.zDWsfFRp = f12;
            }
        }

        public String toString() {
            return "(" + this.eszJ2B0a + "," + this.aXYSYCVY + " " + this.eLbhX59K + "," + this.zDWsfFRp + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends JQAVH {
        public float aXYSYCVY;
        public float eLbhX59K;
        public Path zDWsfFRp;

        public W7Cnq5(float f10, float f11, Path path) {
            super(HicDZW.this, null);
            this.aXYSYCVY = f10;
            this.eLbhX59K = f11;
            this.zDWsfFRp = path;
        }

        @Override // sa7qfgf.HicDZW.JQAVH
        public void aXYSYCVY(String str) {
            String str2;
            if (HicDZW.this.pjLCAo()) {
                Path path = new Path();
                str2 = str;
                HicDZW.this.zDWsfFRp.zDWsfFRp.getTextPath(str2, 0, str.length(), this.aXYSYCVY, this.eLbhX59K, path);
                this.zDWsfFRp.addPath(path);
            } else {
                str2 = str;
            }
            this.aXYSYCVY += HicDZW.this.zDWsfFRp.zDWsfFRp.measureText(str2);
        }

        @Override // sa7qfgf.HicDZW.JQAVH
        public boolean eszJ2B0a(sa7qfgf.GU39Hcg.AL02fFI aL02fFI) {
            if (!(aL02fFI instanceof sa7qfgf.GU39Hcg.VX4rr)) {
                return true;
            }
            HicDZW.ixFdeR("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends JQAVH {
        public float aXYSYCVY;
        public float eLbhX59K;

        public XbU7b(float f10, float f11) {
            super(HicDZW.this, null);
            this.aXYSYCVY = f10;
            this.eLbhX59K = f11;
        }

        @Override // sa7qfgf.HicDZW.JQAVH
        public void aXYSYCVY(String str) {
            HicDZW.eImdmIyv("TextSequence render", new Object[0]);
            if (HicDZW.this.pjLCAo()) {
                if (HicDZW.this.zDWsfFRp.aXYSYCVY) {
                    HicDZW.this.eszJ2B0a.drawText(str, this.aXYSYCVY, this.eLbhX59K, HicDZW.this.zDWsfFRp.zDWsfFRp);
                }
                if (HicDZW.this.zDWsfFRp.eLbhX59K) {
                    HicDZW.this.eszJ2B0a.drawText(str, this.aXYSYCVY, this.eLbhX59K, HicDZW.this.zDWsfFRp.ivfTYNl);
                }
            }
            this.aXYSYCVY += HicDZW.this.zDWsfFRp.zDWsfFRp.measureText(str);
        }
    }

    public HicDZW(Canvas canvas, float f10) {
        this.eszJ2B0a = canvas;
        this.aXYSYCVY = f10;
    }

    public static double bsO5Vo(double d10) {
        if (d10 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d10 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d10);
    }

    public static int c1pvtY(int i10, float f10) {
        int i11 = 255;
        int iRound = Math.round(((i10 >> 24) & 255) * f10);
        if (iRound < 0) {
            i11 = 0;
        } else if (iRound <= 255) {
            i11 = iRound;
        }
        return (i10 & 16777215) | (i11 << 24);
    }

    public static void fk0tr(String str, Object... objArr) {
        String.format(str, objArr);
    }

    public static void ixFdeR(String str, Object... objArr) {
        String.format(str, objArr);
    }

    public static void oZ7qYn(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11, float f15, float f16, sa7qfgf.GU39Hcg.H8UuVVi h8UuVVi) {
        if (f10 == f15 && f11 == f16) {
            return;
        }
        if (f12 == 0.0f || f13 == 0.0f) {
            h8UuVVi.aXYSYCVY(f15, f16);
            return;
        }
        float fAbs = Math.abs(f12);
        float fAbs2 = Math.abs(f13);
        double radians = Math.toRadians(((double) f14) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d10 = ((double) (f10 - f15)) / 2.0d;
        double d11 = ((double) (f11 - f16)) / 2.0d;
        double d12 = (dCos * d10) + (dSin * d11);
        double d13 = ((-dSin) * d10) + (dCos * d11);
        double d14 = fAbs * fAbs;
        double d15 = fAbs2 * fAbs2;
        double d16 = d12 * d12;
        double d17 = d13 * d13;
        double d18 = (d16 / d14) + (d17 / d15);
        if (d18 > 0.99999d) {
            double dSqrt = Math.sqrt(d18) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d14 = fAbs * fAbs;
            d15 = fAbs2 * fAbs2;
        }
        double d19 = z10 == z11 ? -1.0d : 1.0d;
        double d20 = d14 * d15;
        double d21 = d14 * d17;
        double d22 = d15 * d16;
        double d23 = ((d20 - d21) - d22) / (d21 + d22);
        if (d23 < 0.0d) {
            d23 = 0.0d;
        }
        double dSqrt2 = d19 * Math.sqrt(d23);
        double d24 = fAbs;
        double d25 = fAbs2;
        double d26 = ((d24 * d13) / d25) * dSqrt2;
        double d27 = (-((d25 * d12) / d24)) * dSqrt2;
        double d28 = (((double) (f10 + f15)) / 2.0d) + ((dCos * d26) - (dSin * d27));
        double d29 = (((double) (f11 + f16)) / 2.0d) + (dSin * d26) + (dCos * d27);
        double d30 = (d12 - d26) / d24;
        double d31 = (d13 - d27) / d25;
        double d32 = ((-d12) - d26) / d24;
        double d33 = ((-d13) - d27) / d25;
        double d34 = (d30 * d30) + (d31 * d31);
        double dAcos = (d31 < 0.0d ? -1.0d : 1.0d) * Math.acos(d30 / Math.sqrt(d34));
        double dBsO5Vo = ((d30 * d33) - (d31 * d32) < 0.0d ? -1.0d : 1.0d) * bsO5Vo(((d30 * d32) + (d31 * d33)) / Math.sqrt(d34 * ((d32 * d32) + (d33 * d33))));
        if (!z11 && dBsO5Vo > 0.0d) {
            dBsO5Vo -= 6.283185307179586d;
        } else if (z11 && dBsO5Vo < 0.0d) {
            dBsO5Vo += 6.283185307179586d;
        }
        float[] fArrRjljd6i = rjljd6i(dAcos % 6.283185307179586d, dBsO5Vo % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f14);
        matrix.postTranslate((float) d28, (float) d29);
        matrix.mapPoints(fArrRjljd6i);
        fArrRjljd6i[fArrRjljd6i.length - 2] = f15;
        fArrRjljd6i[fArrRjljd6i.length - 1] = f16;
        for (int i10 = 0; i10 < fArrRjljd6i.length; i10 += 6) {
            h8UuVVi.eLbhX59K(fArrRjljd6i[i10], fArrRjljd6i[i10 + 1], fArrRjljd6i[i10 + 2], fArrRjljd6i[i10 + 3], fArrRjljd6i[i10 + 4], fArrRjljd6i[i10 + 5]);
        }
    }

    public static float[] rjljd6i(double d10, double d11) {
        int iCeil = (int) Math.ceil((Math.abs(d11) * 2.0d) / 3.141592653589793d);
        double d12 = d11 / ((double) iCeil);
        double d13 = d12 / 2.0d;
        double dSin = (Math.sin(d13) * 1.3333333333333333d) / (Math.cos(d13) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i10 = 0;
        int i11 = 0;
        while (i10 < iCeil) {
            double d14 = d10 + (((double) i10) * d12);
            double dCos = Math.cos(d14);
            double dSin2 = Math.sin(d14);
            float[] fArr2 = fArr;
            fArr2[i11] = (float) (dCos - (dSin * dSin2));
            fArr2[i11 + 1] = (float) (dSin2 + (dCos * dSin));
            double d15 = d14 + d12;
            double dCos2 = Math.cos(d15);
            double dSin3 = Math.sin(d15);
            fArr2[i11 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr2[i11 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i12 = i11 + 5;
            fArr2[i11 + 4] = (float) dCos2;
            i11 += 6;
            fArr2[i12] = (float) dSin3;
            i10++;
            fArr = fArr2;
            iCeil = iCeil;
        }
        return fArr;
    }

    public static int sMxPLer(float f10) {
        int i10 = (int) (f10 * 256.0f);
        if (i10 < 0) {
            return 0;
        }
        if (i10 > 255) {
            return 255;
        }
        return i10;
    }

    public final void aB0u11(sa7qfgf.GU39Hcg.ZKBAd zKBAd, sa7qfgf.GU39Hcg.AAnYcst aAnYcst, sa7qfgf.GU39Hcg.AAnYcst aAnYcst2, sa7qfgf.N1vNRFSd n1vNRFSd) {
        eImdmIyv("Svg render", new Object[0]);
        if (aAnYcst.eLbhX59K == 0.0f || aAnYcst.zDWsfFRp == 0.0f) {
            return;
        }
        if (n1vNRFSd == null && (n1vNRFSd = zKBAd.yxejkub) == null) {
            n1vNRFSd = sa7qfgf.N1vNRFSd.ivfTYNl;
        }
        jQ1un5PA(this.zDWsfFRp, zKBAd);
        if (eTQUrp()) {
            GU39Hcg gU39Hcg = this.zDWsfFRp;
            gU39Hcg.osx7Pl0E = aAnYcst;
            if (!gU39Hcg.eszJ2B0a.gzG2nSGx.booleanValue()) {
                sa7qfgf.GU39Hcg.AAnYcst aAnYcst3 = this.zDWsfFRp.osx7Pl0E;
                pwNLHN6(aAnYcst3.eszJ2B0a, aAnYcst3.aXYSYCVY, aAnYcst3.eLbhX59K, aAnYcst3.zDWsfFRp);
            }
            rJCQt16(zKBAd, this.zDWsfFRp.osx7Pl0E);
            if (aAnYcst2 != null) {
                this.eszJ2B0a.concat(yxejkub(this.zDWsfFRp.osx7Pl0E, aAnYcst2, n1vNRFSd));
                this.zDWsfFRp.dUI84 = zKBAd.mTWLV;
            } else {
                Canvas canvas = this.eszJ2B0a;
                sa7qfgf.GU39Hcg.AAnYcst aAnYcst4 = this.zDWsfFRp.osx7Pl0E;
                canvas.translate(aAnYcst4.eszJ2B0a, aAnYcst4.aXYSYCVY);
            }
            boolean zE13FQ6 = e13FQ6();
            k85yoboL();
            gGesuy64(zKBAd, true);
            if (zE13FQ6) {
                supclA(zKBAd);
            }
            elpzZmY(zKBAd);
        }
    }

    public final sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b aNB31q() {
        sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b xbU7b;
        sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ = this.zDWsfFRp.eszJ2B0a;
        if (gMtmhHQ.kEFka3 == sa7qfgf.GU39Hcg.GMtmhHQ.EnumC2233GU39Hcg.LTR || (xbU7b = gMtmhHQ.nhkrxQ) == sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Middle) {
            return gMtmhHQ.nhkrxQ;
        }
        sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b xbU7b2 = sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Start;
        return xbU7b == xbU7b2 ? sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.End : xbU7b2;
    }

    public final RFQ3AA8 ajI4U(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, RFQ3AA8 rfq3aa10) {
        float fJdF33N = jdF33N(rfq3aa9.eLbhX59K, rfq3aa9.zDWsfFRp, rfq3aa9.eszJ2B0a - rfq3aa8.eszJ2B0a, rfq3aa9.aXYSYCVY - rfq3aa8.aXYSYCVY);
        if (fJdF33N == 0.0f) {
            fJdF33N = jdF33N(rfq3aa9.eLbhX59K, rfq3aa9.zDWsfFRp, rfq3aa10.eszJ2B0a - rfq3aa9.eszJ2B0a, rfq3aa10.aXYSYCVY - rfq3aa9.aXYSYCVY);
        }
        if (fJdF33N > 0.0f || (fJdF33N == 0.0f && (rfq3aa9.eLbhX59K > 0.0f || rfq3aa9.zDWsfFRp >= 0.0f))) {
            return rfq3aa9;
        }
        rfq3aa9.eLbhX59K = -rfq3aa9.eLbhX59K;
        rfq3aa9.zDWsfFRp = -rfq3aa9.zDWsfFRp;
        return rfq3aa9;
    }

    public final Path akPTh9t(sa7qfgf.GU39Hcg.Gyx10a gyx10a) {
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = gyx10a.yxejkub;
        float fIvfTYNl = vI3TfJlk == null ? 0.0f : vI3TfJlk.ivfTYNl(this);
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = gyx10a.mTWLV;
        float fOsx7Pl0E = vI3TfJlk2 == null ? 0.0f : vI3TfJlk2.osx7Pl0E(this);
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3 = gyx10a.rJCQt16;
        float fIvfTYNl2 = vI3TfJlk3 == null ? 0.0f : vI3TfJlk3.ivfTYNl(this);
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk4 = gyx10a.jAM6dcNA;
        float fOsx7Pl0E2 = vI3TfJlk4 != null ? vI3TfJlk4.osx7Pl0E(this) : 0.0f;
        if (gyx10a.oZ7qYn == null) {
            gyx10a.oZ7qYn = new sa7qfgf.GU39Hcg.AAnYcst(Math.min(fIvfTYNl, fIvfTYNl2), Math.min(fOsx7Pl0E, fOsx7Pl0E2), Math.abs(fIvfTYNl2 - fIvfTYNl), Math.abs(fOsx7Pl0E2 - fOsx7Pl0E));
        }
        Path path = new Path();
        path.moveTo(fIvfTYNl, fOsx7Pl0E);
        path.lineTo(fIvfTYNl2, fOsx7Pl0E2);
        return path;
    }

    public final void asrpyB(sa7qfgf.GU39Hcg.RkdvoZ rkdvoZ) {
        eImdmIyv("PolyLine render", new Object[0]);
        jQ1un5PA(this.zDWsfFRp, rkdvoZ);
        if (eTQUrp() && pjLCAo()) {
            GU39Hcg gU39Hcg = this.zDWsfFRp;
            if (gU39Hcg.eLbhX59K || gU39Hcg.aXYSYCVY) {
                Matrix matrix = rkdvoZ.uYRSwDm;
                if (matrix != null) {
                    this.eszJ2B0a.concat(matrix);
                }
                if (rkdvoZ.yxejkub.length < 2) {
                    return;
                }
                Path pathOqgjooY = oqgjooY(rkdvoZ);
                elpzZmY(rkdvoZ);
                pathOqgjooY.setFillType(yiLiUsMh());
                jAM6dcNA(rkdvoZ);
                mTWLV(rkdvoZ);
                boolean zE13FQ6 = e13FQ6();
                if (this.zDWsfFRp.aXYSYCVY) {
                    nyeBEo(rkdvoZ, pathOqgjooY);
                }
                if (this.zDWsfFRp.eLbhX59K) {
                    wtGiK9b(pathOqgjooY);
                }
                pfHToxF(rkdvoZ);
                if (zE13FQ6) {
                    supclA(rkdvoZ);
                }
            }
        }
    }

    public final void ax4dV(sa7qfgf.GU39Hcg.Jg4Z0Io9 jg4Z0Io9) {
        eImdmIyv("Path render", new Object[0]);
        if (jg4Z0Io9.yxejkub == null) {
            return;
        }
        jQ1un5PA(this.zDWsfFRp, jg4Z0Io9);
        if (eTQUrp() && pjLCAo()) {
            GU39Hcg gU39Hcg = this.zDWsfFRp;
            if (gU39Hcg.eLbhX59K || gU39Hcg.aXYSYCVY) {
                Matrix matrix = jg4Z0Io9.uYRSwDm;
                if (matrix != null) {
                    this.eszJ2B0a.concat(matrix);
                }
                Path pathOsx7Pl0E = new LNd998w(jg4Z0Io9.yxejkub).osx7Pl0E();
                if (jg4Z0Io9.oZ7qYn == null) {
                    jg4Z0Io9.oZ7qYn = uTIfLNK0(pathOsx7Pl0E);
                }
                elpzZmY(jg4Z0Io9);
                jAM6dcNA(jg4Z0Io9);
                mTWLV(jg4Z0Io9);
                boolean zE13FQ6 = e13FQ6();
                if (this.zDWsfFRp.aXYSYCVY) {
                    pathOsx7Pl0E.setFillType(yiLiUsMh());
                    nyeBEo(jg4Z0Io9, pathOsx7Pl0E);
                }
                if (this.zDWsfFRp.eLbhX59K) {
                    wtGiK9b(pathOsx7Pl0E);
                }
                pfHToxF(jg4Z0Io9);
                if (zE13FQ6) {
                    supclA(jg4Z0Io9);
                }
            }
        }
    }

    public final void bJd1xA(sa7qfgf.GU39Hcg.VX4rr vX4rr) {
        eImdmIyv("TextPath render", new Object[0]);
        jQ1un5PA(this.zDWsfFRp, vX4rr);
        if (eTQUrp() && pjLCAo()) {
            sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = vX4rr.eszJ2B0a.n84TFkA9(vX4rr.yxejkub);
            if (uvR31TdN84TFkA9 == null) {
                fk0tr("TextPath reference '%s' not found", vX4rr.yxejkub);
                return;
            }
            sa7qfgf.GU39Hcg.Jg4Z0Io9 jg4Z0Io9 = (sa7qfgf.GU39Hcg.Jg4Z0Io9) uvR31TdN84TFkA9;
            Path pathOsx7Pl0E = new LNd998w(jg4Z0Io9.yxejkub).osx7Pl0E();
            Matrix matrix = jg4Z0Io9.uYRSwDm;
            if (matrix != null) {
                pathOsx7Pl0E.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathOsx7Pl0E, false);
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = vX4rr.mTWLV;
            float fZDWsfFRp = vI3TfJlk != null ? vI3TfJlk.zDWsfFRp(this, pathMeasure.getLength()) : 0.0f;
            sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b xbU7bANB31q = aNB31q();
            if (xbU7bANB31q != sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Start) {
                float fUYRSwDm = uYRSwDm(vX4rr);
                if (xbU7bANB31q == sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Middle) {
                    fUYRSwDm /= 2.0f;
                }
                fZDWsfFRp -= fUYRSwDm;
            }
            jAM6dcNA((sa7qfgf.GU39Hcg.I1KGSb0S) vX4rr.zDWsfFRp());
            boolean zE13FQ6 = e13FQ6();
            gA0EO(vX4rr, new N1vNRFSd(pathOsx7Pl0E, fZDWsfFRp, 0.0f));
            if (zE13FQ6) {
                supclA(vX4rr);
            }
        }
    }

    public final sa7qfgf.GU39Hcg.AAnYcst baBvqf(sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk, sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2, sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3, sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk4) {
        float fIvfTYNl = vI3TfJlk != null ? vI3TfJlk.ivfTYNl(this) : 0.0f;
        float fOsx7Pl0E = vI3TfJlk2 != null ? vI3TfJlk2.osx7Pl0E(this) : 0.0f;
        sa7qfgf.GU39Hcg.AAnYcst aAnYcstRrOpSI = rrOpSI();
        return new sa7qfgf.GU39Hcg.AAnYcst(fIvfTYNl, fOsx7Pl0E, vI3TfJlk3 != null ? vI3TfJlk3.ivfTYNl(this) : aAnYcstRrOpSI.eLbhX59K, vI3TfJlk4 != null ? vI3TfJlk4.osx7Pl0E(this) : aAnYcstRrOpSI.zDWsfFRp);
    }

    public final boolean bzHsCEa(sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ, long j10) {
        return (gMtmhHQ.njNibPNp & j10) != 0;
    }

    public final void cNOKsX(sa7qfgf.GU39Hcg.ZKBAd zKBAd) {
        aB0u11(zKBAd, baBvqf(zKBAd.rJCQt16, zKBAd.jAM6dcNA, zKBAd.rtsRj, zKBAd.oyaOvpOs), zKBAd.mTWLV, zKBAd.yxejkub);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void cSo0B(sa7qfgf.GU39Hcg.BgOcqi bgOcqi) {
        Set setDUI84;
        String language = Locale.getDefault().getLanguage();
        sa7qfgf.GU39Hcg.qLLw0g();
        for (sa7qfgf.GU39Hcg.UvR31Td uvR31Td : bgOcqi.getChildren()) {
            if (uvR31Td instanceof sa7qfgf.GU39Hcg.EY5bX) {
                sa7qfgf.GU39Hcg.EY5bX eY5bX = (sa7qfgf.GU39Hcg.EY5bX) uvR31Td;
                if (eY5bX.aXYSYCVY() == null && ((setDUI84 = eY5bX.dUI84()) == null || (!setDUI84.isEmpty() && setDUI84.contains(language)))) {
                    Set setRjljd6i = eY5bX.rjljd6i();
                    if (setRjljd6i != null) {
                        if (rjljd6i == null) {
                            gOqrBax();
                        }
                        if (setRjljd6i.isEmpty() || !rjljd6i.containsAll(setRjljd6i)) {
                        }
                    }
                    Set setOsx7Pl0E = eY5bX.osx7Pl0E();
                    if (setOsx7Pl0E != null) {
                        setOsx7Pl0E.isEmpty();
                    } else {
                        Set setUTIfLNK0 = eY5bX.uTIfLNK0();
                        if (setUTIfLNK0 == null) {
                            sgCXktTD(uvR31Td);
                            return;
                        }
                        setUTIfLNK0.isEmpty();
                    }
                }
            }
        }
    }

    public final void ceTXybVl(sa7qfgf.GU39Hcg.QChIE25g qChIE25g, sa7qfgf.GU39Hcg.QChIE25g qChIE25g2) {
        if (qChIE25g.uTIfLNK0 == null) {
            qChIE25g.uTIfLNK0 = qChIE25g2.uTIfLNK0;
        }
        if (qChIE25g.uYRSwDm == null) {
            qChIE25g.uYRSwDm = qChIE25g2.uYRSwDm;
        }
        if (qChIE25g.yxejkub == null) {
            qChIE25g.yxejkub = qChIE25g2.yxejkub;
        }
        if (qChIE25g.mTWLV == null) {
            qChIE25g.mTWLV = qChIE25g2.mTWLV;
        }
    }

    public final void cn2fu(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S, sa7qfgf.GU39Hcg.AAnYcst aAnYcst) {
        if (this.zDWsfFRp.eszJ2B0a.rNBr2J6 != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.eszJ2B0a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.eszJ2B0a.saveLayer(null, paint2, 31);
            sa7qfgf.GU39Hcg.O5Z56VT6 o5z56vt6 = (sa7qfgf.GU39Hcg.O5Z56VT6) this.eLbhX59K.n84TFkA9(this.zDWsfFRp.eszJ2B0a.rNBr2J6);
            o2Yc6s8(o5z56vt6, i1KGSb0S, aAnYcst);
            this.eszJ2B0a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.eszJ2B0a.saveLayer(null, paint3, 31);
            o2Yc6s8(o5z56vt6, i1KGSb0S, aAnYcst);
            this.eszJ2B0a.restore();
            this.eszJ2B0a.restore();
        }
        tV9jQB5();
    }

    public final void d3penA(sa7qfgf.GU39Hcg.YcaGN ycaGN, sa7qfgf.GU39Hcg.YcaGN ycaGN2) {
        if (ycaGN.uTIfLNK0 == null) {
            ycaGN.uTIfLNK0 = ycaGN2.uTIfLNK0;
        }
        if (ycaGN.uYRSwDm == null) {
            ycaGN.uYRSwDm = ycaGN2.uYRSwDm;
        }
        if (ycaGN.yxejkub == null) {
            ycaGN.yxejkub = ycaGN2.yxejkub;
        }
        if (ycaGN.mTWLV == null) {
            ycaGN.mTWLV = ycaGN2.mTWLV;
        }
        if (ycaGN.rJCQt16 == null) {
            ycaGN.rJCQt16 = ycaGN2.rJCQt16;
        }
    }

    public final Path dhljW(sa7qfgf.GU39Hcg.ZTkvew3 zTkvew3) {
        List list = zTkvew3.yxejkub;
        float fOsx7Pl0E = 0.0f;
        float fIvfTYNl = (list == null || list.size() == 0) ? 0.0f : ((sa7qfgf.GU39Hcg.VI3TfJlk) zTkvew3.yxejkub.get(0)).ivfTYNl(this);
        List list2 = zTkvew3.mTWLV;
        float fOsx7Pl0E2 = (list2 == null || list2.size() == 0) ? 0.0f : ((sa7qfgf.GU39Hcg.VI3TfJlk) zTkvew3.mTWLV.get(0)).osx7Pl0E(this);
        List list3 = zTkvew3.rJCQt16;
        float fIvfTYNl2 = (list3 == null || list3.size() == 0) ? 0.0f : ((sa7qfgf.GU39Hcg.VI3TfJlk) zTkvew3.rJCQt16.get(0)).ivfTYNl(this);
        List list4 = zTkvew3.jAM6dcNA;
        if (list4 != null && list4.size() != 0) {
            fOsx7Pl0E = ((sa7qfgf.GU39Hcg.VI3TfJlk) zTkvew3.jAM6dcNA.get(0)).osx7Pl0E(this);
        }
        if (this.zDWsfFRp.eszJ2B0a.nhkrxQ != sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Start) {
            float fUYRSwDm = uYRSwDm(zTkvew3);
            if (this.zDWsfFRp.eszJ2B0a.nhkrxQ == sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Middle) {
                fUYRSwDm /= 2.0f;
            }
            fIvfTYNl -= fUYRSwDm;
        }
        if (zTkvew3.oZ7qYn == null) {
            C2235HicDZW c2235HicDZW = new C2235HicDZW(fIvfTYNl, fOsx7Pl0E2);
            gA0EO(zTkvew3, c2235HicDZW);
            RectF rectF = c2235HicDZW.zDWsfFRp;
            zTkvew3.oZ7qYn = new sa7qfgf.GU39Hcg.AAnYcst(rectF.left, rectF.top, rectF.width(), c2235HicDZW.zDWsfFRp.height());
        }
        Path path = new Path();
        gA0EO(zTkvew3, new W7Cnq5(fIvfTYNl + fIvfTYNl2, fOsx7Pl0E2 + fOsx7Pl0E, path));
        return path;
    }

    public final boolean e13FQ6() {
        sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9;
        if (!oZuW0()) {
            return false;
        }
        this.eszJ2B0a.saveLayerAlpha(null, sMxPLer(this.zDWsfFRp.eszJ2B0a.bBHqyf.floatValue()), 31);
        this.ivfTYNl.push(this.zDWsfFRp);
        GU39Hcg gU39Hcg = new GU39Hcg(this.zDWsfFRp);
        this.zDWsfFRp = gU39Hcg;
        String str = gU39Hcg.eszJ2B0a.rNBr2J6;
        if (str != null && ((uvR31TdN84TFkA9 = this.eLbhX59K.n84TFkA9(str)) == null || !(uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.O5Z56VT6))) {
            fk0tr("Mask reference '%s' not found", this.zDWsfFRp.eszJ2B0a.rNBr2J6);
            this.zDWsfFRp.eszJ2B0a.rNBr2J6 = null;
        }
        return true;
    }

    public final boolean eTQUrp() {
        Boolean bool = this.zDWsfFRp.eszJ2B0a.jac3rpKK;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final void egsKh(sa7qfgf.GU39Hcg.JQAVH jqavh, String str) {
        sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = jqavh.eszJ2B0a.n84TFkA9(str);
        if (uvR31TdN84TFkA9 == null) {
            ixFdeR("Gradient reference '%s' not found", str);
            return;
        }
        if (!(uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.JQAVH)) {
            fk0tr("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (uvR31TdN84TFkA9 == jqavh) {
            fk0tr("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        sa7qfgf.GU39Hcg.JQAVH jqavh2 = (sa7qfgf.GU39Hcg.JQAVH) uvR31TdN84TFkA9;
        if (jqavh.rjljd6i == null) {
            jqavh.rjljd6i = jqavh2.rjljd6i;
        }
        if (jqavh.zPJpxWz == null) {
            jqavh.zPJpxWz = jqavh2.zPJpxWz;
        }
        if (jqavh.qLLw0g == null) {
            jqavh.qLLw0g = jqavh2.qLLw0g;
        }
        if (jqavh.oZ7qYn.isEmpty()) {
            jqavh.oZ7qYn = jqavh2.oZ7qYn;
        }
        try {
            if (jqavh instanceof sa7qfgf.GU39Hcg.QChIE25g) {
                ceTXybVl((sa7qfgf.GU39Hcg.QChIE25g) jqavh, (sa7qfgf.GU39Hcg.QChIE25g) uvR31TdN84TFkA9);
            } else {
                d3penA((sa7qfgf.GU39Hcg.YcaGN) jqavh, (sa7qfgf.GU39Hcg.YcaGN) uvR31TdN84TFkA9);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = jqavh2.q1ORKN;
        if (str2 != null) {
            egsKh(jqavh, str2);
        }
    }

    public final void elpzZmY(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S) {
        if (i1KGSb0S.aXYSYCVY == null || i1KGSb0S.oZ7qYn == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.dUI84.peek()).invert(matrix)) {
            sa7qfgf.GU39Hcg.AAnYcst aAnYcst = i1KGSb0S.oZ7qYn;
            float f10 = aAnYcst.eszJ2B0a;
            float f11 = aAnYcst.aXYSYCVY;
            float fAXYSYCVY = aAnYcst.aXYSYCVY();
            sa7qfgf.GU39Hcg.AAnYcst aAnYcst2 = i1KGSb0S.oZ7qYn;
            float f12 = aAnYcst2.aXYSYCVY;
            float fAXYSYCVY2 = aAnYcst2.aXYSYCVY();
            float fELbhX59K = i1KGSb0S.oZ7qYn.eLbhX59K();
            sa7qfgf.GU39Hcg.AAnYcst aAnYcst3 = i1KGSb0S.oZ7qYn;
            float[] fArr = {f10, f11, fAXYSYCVY, f12, fAXYSYCVY2, fELbhX59K, aAnYcst3.eszJ2B0a, aAnYcst3.eLbhX59K()};
            matrix.preConcat(this.eszJ2B0a.getMatrix());
            matrix.mapPoints(fArr);
            float f13 = fArr[0];
            float f14 = fArr[1];
            RectF rectF = new RectF(f13, f14, f13, f14);
            for (int i10 = 2; i10 <= 6; i10 += 2) {
                float f15 = fArr[i10];
                if (f15 < rectF.left) {
                    rectF.left = f15;
                }
                if (f15 > rectF.right) {
                    rectF.right = f15;
                }
                float f16 = fArr[i10 + 1];
                if (f16 < rectF.top) {
                    rectF.top = f16;
                }
                if (f16 > rectF.bottom) {
                    rectF.bottom = f16;
                }
            }
            sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S2 = (sa7qfgf.GU39Hcg.I1KGSb0S) this.osx7Pl0E.peek();
            sa7qfgf.GU39Hcg.AAnYcst aAnYcst4 = i1KGSb0S2.oZ7qYn;
            if (aAnYcst4 == null) {
                i1KGSb0S2.oZ7qYn = sa7qfgf.GU39Hcg.AAnYcst.eszJ2B0a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                aAnYcst4.ivfTYNl(sa7qfgf.GU39Hcg.AAnYcst.eszJ2B0a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    public final void f4bPf(sa7qfgf.GU39Hcg.LksRT6 lksRT6, String str) {
        sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = lksRT6.eszJ2B0a.n84TFkA9(str);
        if (uvR31TdN84TFkA9 == null) {
            ixFdeR("Pattern reference '%s' not found", str);
            return;
        }
        if (!(uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.LksRT6)) {
            fk0tr("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (uvR31TdN84TFkA9 == lksRT6) {
            fk0tr("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        sa7qfgf.GU39Hcg.LksRT6 lksRT7 = (sa7qfgf.GU39Hcg.LksRT6) uvR31TdN84TFkA9;
        if (lksRT6.rJCQt16 == null) {
            lksRT6.rJCQt16 = lksRT7.rJCQt16;
        }
        if (lksRT6.jAM6dcNA == null) {
            lksRT6.jAM6dcNA = lksRT7.jAM6dcNA;
        }
        if (lksRT6.rtsRj == null) {
            lksRT6.rtsRj = lksRT7.rtsRj;
        }
        if (lksRT6.oyaOvpOs == null) {
            lksRT6.oyaOvpOs = lksRT7.oyaOvpOs;
        }
        if (lksRT6.n84TFkA9 == null) {
            lksRT6.n84TFkA9 = lksRT7.n84TFkA9;
        }
        if (lksRT6.bsO5Vo == null) {
            lksRT6.bsO5Vo = lksRT7.bsO5Vo;
        }
        if (lksRT6.sMxPLer == null) {
            lksRT6.sMxPLer = lksRT7.sMxPLer;
        }
        if (lksRT6.rjljd6i.isEmpty()) {
            lksRT6.rjljd6i = lksRT7.rjljd6i;
        }
        if (lksRT6.mTWLV == null) {
            lksRT6.mTWLV = lksRT7.mTWLV;
        }
        if (lksRT6.yxejkub == null) {
            lksRT6.yxejkub = lksRT7.yxejkub;
        }
        String str2 = lksRT7.c1pvtY;
        if (str2 != null) {
            f4bPf(lksRT6, str2);
        }
    }

    public final Path.FillType fIz14cTt() {
        sa7qfgf.GU39Hcg.GMtmhHQ.MY3jR mY3jR = this.zDWsfFRp.eszJ2B0a.tsE7SX;
        return (mY3jR == null || mY3jR != sa7qfgf.GU39Hcg.GMtmhHQ.MY3jR.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    public final void gA0EO(sa7qfgf.GU39Hcg.AL02fFI aL02fFI, JQAVH jqavh) {
        if (eTQUrp()) {
            Iterator it2 = aL02fFI.rjljd6i.iterator();
            boolean z10 = true;
            while (it2.hasNext()) {
                sa7qfgf.GU39Hcg.UvR31Td uvR31Td = (sa7qfgf.GU39Hcg.UvR31Td) it2.next();
                if (uvR31Td instanceof sa7qfgf.GU39Hcg.B7egvu) {
                    jqavh.aXYSYCVY(hFmLjv(((sa7qfgf.GU39Hcg.B7egvu) uvR31Td).eLbhX59K, z10, !it2.hasNext()));
                } else {
                    qCP0O(uvR31Td, jqavh);
                }
                z10 = false;
            }
        }
    }

    public final void gGesuy64(sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd, boolean z10) {
        if (z10) {
            gbFHS2(rNKsLmd);
        }
        Iterator it2 = rNKsLmd.getChildren().iterator();
        while (it2.hasNext()) {
            sgCXktTD((sa7qfgf.GU39Hcg.UvR31Td) it2.next());
        }
        if (z10) {
            oFBLnx7();
        }
    }

    public final void gbFHS2(sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd) {
        this.osx7Pl0E.push(rNKsLmd);
        this.dUI84.push(this.eszJ2B0a.getMatrix());
    }

    public final void h50zL1N(GU39Hcg gU39Hcg, boolean z10, sa7qfgf.GU39Hcg.O0DWnU o0DWnU) {
        int i10;
        sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ = gU39Hcg.eszJ2B0a;
        float fFloatValue = (z10 ? gMtmhHQ.zYD7SXW6 : gMtmhHQ.fdmP9GD).floatValue();
        if (o0DWnU instanceof sa7qfgf.GU39Hcg.XbU7b) {
            i10 = ((sa7qfgf.GU39Hcg.XbU7b) o0DWnU).njNibPNp;
        } else if (!(o0DWnU instanceof sa7qfgf.GU39Hcg.W7Cnq5)) {
            return;
        } else {
            i10 = gU39Hcg.eszJ2B0a.xnFvJEz.njNibPNp;
        }
        int iC1pvtY = c1pvtY(i10, fFloatValue);
        if (z10) {
            gU39Hcg.zDWsfFRp.setColor(iC1pvtY);
        } else {
            gU39Hcg.ivfTYNl.setColor(iC1pvtY);
        }
    }

    public final String hFmLjv(String str, boolean z10, boolean z11) {
        if (this.zDWsfFRp.oZ7qYn) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z10) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z11) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    public float hOK23P5() {
        return this.aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    public final Path htsFy(sa7qfgf.GU39Hcg.PGzD6265 pGzD6265) {
        float fIvfTYNl;
        float fOsx7Pl0E;
        float fMin;
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk;
        float fIvfTYNl2;
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2;
        float fOsx7Pl0E2;
        float fIvfTYNl3;
        float fOsx7Pl0E3;
        float f10;
        float f11;
        Path path;
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3 = pGzD6265.rtsRj;
        if (vI3TfJlk3 == null && pGzD6265.oyaOvpOs == null) {
            fIvfTYNl = 0.0f;
        } else {
            if (vI3TfJlk3 != null) {
                if (pGzD6265.oyaOvpOs == null) {
                    fIvfTYNl = vI3TfJlk3.ivfTYNl(this);
                } else {
                    fIvfTYNl = vI3TfJlk3.ivfTYNl(this);
                    fOsx7Pl0E = pGzD6265.oyaOvpOs.osx7Pl0E(this);
                }
                fMin = Math.min(fIvfTYNl, pGzD6265.rJCQt16.ivfTYNl(this) / 2.0f);
                float fMin2 = Math.min(fOsx7Pl0E, pGzD6265.jAM6dcNA.osx7Pl0E(this) / 2.0f);
                vI3TfJlk = pGzD6265.yxejkub;
                if (vI3TfJlk != null) {
                    fIvfTYNl2 = vI3TfJlk.ivfTYNl(this);
                } else {
                    fIvfTYNl2 = 0.0f;
                }
                vI3TfJlk2 = pGzD6265.mTWLV;
                if (vI3TfJlk2 != null) {
                    fOsx7Pl0E2 = vI3TfJlk2.osx7Pl0E(this);
                } else {
                    fOsx7Pl0E2 = 0.0f;
                }
                fIvfTYNl3 = pGzD6265.rJCQt16.ivfTYNl(this);
                fOsx7Pl0E3 = pGzD6265.jAM6dcNA.osx7Pl0E(this);
                if (pGzD6265.oZ7qYn == null) {
                    pGzD6265.oZ7qYn = new sa7qfgf.GU39Hcg.AAnYcst(fIvfTYNl2, fOsx7Pl0E2, fIvfTYNl3, fOsx7Pl0E3);
                }
                f10 = fIvfTYNl3 + fIvfTYNl2;
                f11 = fOsx7Pl0E2 + fOsx7Pl0E3;
                path = new Path();
                if (fMin != 0.0f || fMin2 == 0.0f) {
                    path.moveTo(fIvfTYNl2, fOsx7Pl0E2);
                    path.lineTo(f10, fOsx7Pl0E2);
                    path.lineTo(f10, f11);
                    path.lineTo(fIvfTYNl2, f11);
                    path.lineTo(fIvfTYNl2, fOsx7Pl0E2);
                } else {
                    float f12 = fMin * 0.5522848f;
                    float f13 = 0.5522848f * fMin2;
                    float f14 = fOsx7Pl0E2 + fMin2;
                    path.moveTo(fIvfTYNl2, f14);
                    float f15 = f14 - f13;
                    float f16 = fIvfTYNl2 + fMin;
                    float f17 = f16 - f12;
                    path.cubicTo(fIvfTYNl2, f15, f17, fOsx7Pl0E2, f16, fOsx7Pl0E2);
                    float f18 = f10 - fMin;
                    path.lineTo(f18, fOsx7Pl0E2);
                    float f19 = f18 + f12;
                    path.cubicTo(f19, fOsx7Pl0E2, f10, f15, f10, f14);
                    float f20 = f11 - fMin2;
                    path.lineTo(f10, f20);
                    float f21 = f20 + f13;
                    path.cubicTo(f10, f21, f19, f11, f18, f11);
                    path.lineTo(f16, f11);
                    float f22 = fIvfTYNl2;
                    path.cubicTo(f17, f11, f22, f21, fIvfTYNl2, f20);
                    path.lineTo(f22, f14);
                }
                path.close();
                return path;
            }
            fIvfTYNl = pGzD6265.oyaOvpOs.osx7Pl0E(this);
        }
        fOsx7Pl0E = fIvfTYNl;
        fMin = Math.min(fIvfTYNl, pGzD6265.rJCQt16.ivfTYNl(this) / 2.0f);
        float fMin3 = Math.min(fOsx7Pl0E, pGzD6265.jAM6dcNA.osx7Pl0E(this) / 2.0f);
        vI3TfJlk = pGzD6265.yxejkub;
        if (vI3TfJlk != null) {
            fIvfTYNl2 = vI3TfJlk.ivfTYNl(this);
        } else {
            fIvfTYNl2 = 0.0f;
        }
        vI3TfJlk2 = pGzD6265.mTWLV;
        if (vI3TfJlk2 != null) {
            fOsx7Pl0E2 = vI3TfJlk2.osx7Pl0E(this);
        } else {
            fOsx7Pl0E2 = 0.0f;
        }
        fIvfTYNl3 = pGzD6265.rJCQt16.ivfTYNl(this);
        fOsx7Pl0E3 = pGzD6265.jAM6dcNA.osx7Pl0E(this);
        if (pGzD6265.oZ7qYn == null) {
            pGzD6265.oZ7qYn = new sa7qfgf.GU39Hcg.AAnYcst(fIvfTYNl2, fOsx7Pl0E2, fIvfTYNl3, fOsx7Pl0E3);
        }
        f10 = fIvfTYNl3 + fIvfTYNl2;
        f11 = fOsx7Pl0E2 + fOsx7Pl0E3;
        path = new Path();
        if (fMin != 0.0f) {
            path.moveTo(fIvfTYNl2, fOsx7Pl0E2);
            path.lineTo(f10, fOsx7Pl0E2);
            path.lineTo(f10, f11);
            path.lineTo(fIvfTYNl2, f11);
            path.lineTo(fIvfTYNl2, fOsx7Pl0E2);
        } else {
            path.moveTo(fIvfTYNl2, fOsx7Pl0E2);
            path.lineTo(f10, fOsx7Pl0E2);
            path.lineTo(f10, f11);
            path.lineTo(fIvfTYNl2, f11);
            path.lineTo(fIvfTYNl2, fOsx7Pl0E2);
        }
        path.close();
        return path;
    }

    public final void iQPti(sa7qfgf.GU39Hcg.HicDZW hicDZW) {
        eImdmIyv("Ellipse render", new Object[0]);
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = hicDZW.rJCQt16;
        if (vI3TfJlk == null || hicDZW.jAM6dcNA == null || vI3TfJlk.rjljd6i() || hicDZW.jAM6dcNA.rjljd6i()) {
            return;
        }
        jQ1un5PA(this.zDWsfFRp, hicDZW);
        if (eTQUrp() && pjLCAo()) {
            Matrix matrix = hicDZW.uYRSwDm;
            if (matrix != null) {
                this.eszJ2B0a.concat(matrix);
            }
            Path pathWZvYQ = wZvYQ(hicDZW);
            elpzZmY(hicDZW);
            jAM6dcNA(hicDZW);
            mTWLV(hicDZW);
            boolean zE13FQ6 = e13FQ6();
            if (this.zDWsfFRp.aXYSYCVY) {
                nyeBEo(hicDZW, pathWZvYQ);
            }
            if (this.zDWsfFRp.eLbhX59K) {
                wtGiK9b(pathWZvYQ);
            }
            if (zE13FQ6) {
                supclA(hicDZW);
            }
        }
    }

    public final void jAM6dcNA(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S) {
        sa7qfgf.GU39Hcg.O0DWnU o0DWnU = this.zDWsfFRp.eszJ2B0a.vo5p9AUA;
        if (o0DWnU instanceof sa7qfgf.GU39Hcg.JmXmcSi) {
            mK94T(true, i1KGSb0S.oZ7qYn, (sa7qfgf.GU39Hcg.JmXmcSi) o0DWnU);
        }
        sa7qfgf.GU39Hcg.O0DWnU o0DWnU2 = this.zDWsfFRp.eszJ2B0a.xINpNt2d;
        if (o0DWnU2 instanceof sa7qfgf.GU39Hcg.JmXmcSi) {
            mK94T(false, i1KGSb0S.oZ7qYn, (sa7qfgf.GU39Hcg.JmXmcSi) o0DWnU2);
        }
    }

    public final void jNLC3lHE(boolean z10, sa7qfgf.GU39Hcg.AAnYcst aAnYcst, sa7qfgf.GU39Hcg.QChIE25g qChIE25g) {
        float fZDWsfFRp;
        float f10;
        float fZDWsfFRp2;
        float f11;
        String str = qChIE25g.q1ORKN;
        if (str != null) {
            egsKh(qChIE25g, str);
        }
        Boolean bool = qChIE25g.rjljd6i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        GU39Hcg gU39Hcg = this.zDWsfFRp;
        Paint paint = z10 ? gU39Hcg.zDWsfFRp : gU39Hcg.ivfTYNl;
        if (z11) {
            sa7qfgf.GU39Hcg.AAnYcst aAnYcstRrOpSI = rrOpSI();
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = qChIE25g.uTIfLNK0;
            float fIvfTYNl = vI3TfJlk != null ? vI3TfJlk.ivfTYNl(this) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = qChIE25g.uYRSwDm;
            fZDWsfFRp = vI3TfJlk2 != null ? vI3TfJlk2.osx7Pl0E(this) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3 = qChIE25g.yxejkub;
            float fIvfTYNl2 = vI3TfJlk3 != null ? vI3TfJlk3.ivfTYNl(this) : aAnYcstRrOpSI.eLbhX59K;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk4 = qChIE25g.mTWLV;
            f11 = fIvfTYNl2;
            f10 = fIvfTYNl;
            fZDWsfFRp2 = vI3TfJlk4 != null ? vI3TfJlk4.osx7Pl0E(this) : 0.0f;
        } else {
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk5 = qChIE25g.uTIfLNK0;
            float fZDWsfFRp3 = vI3TfJlk5 != null ? vI3TfJlk5.zDWsfFRp(this, 1.0f) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk6 = qChIE25g.uYRSwDm;
            fZDWsfFRp = vI3TfJlk6 != null ? vI3TfJlk6.zDWsfFRp(this, 1.0f) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk7 = qChIE25g.yxejkub;
            float fZDWsfFRp4 = vI3TfJlk7 != null ? vI3TfJlk7.zDWsfFRp(this, 1.0f) : 1.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk8 = qChIE25g.mTWLV;
            f10 = fZDWsfFRp3;
            fZDWsfFRp2 = vI3TfJlk8 != null ? vI3TfJlk8.zDWsfFRp(this, 1.0f) : 0.0f;
            f11 = fZDWsfFRp4;
        }
        float f12 = fZDWsfFRp;
        sxIF4R1();
        this.zDWsfFRp = sgXstV(qChIE25g);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY);
            matrix.preScale(aAnYcst.eLbhX59K, aAnYcst.zDWsfFRp);
        }
        Matrix matrix2 = qChIE25g.zPJpxWz;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = qChIE25g.oZ7qYn.size();
        if (size == 0) {
            tV9jQB5();
            if (z10) {
                this.zDWsfFRp.aXYSYCVY = false;
                return;
            } else {
                this.zDWsfFRp.eLbhX59K = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it2 = qChIE25g.oZ7qYn.iterator();
        float f13 = -1.0f;
        while (it2.hasNext()) {
            sa7qfgf.GU39Hcg.ItX6BnZf itX6BnZf = (sa7qfgf.GU39Hcg.ItX6BnZf) ((sa7qfgf.GU39Hcg.UvR31Td) it2.next());
            Float f14 = itX6BnZf.oZ7qYn;
            float fFloatValue = f14 != null ? f14.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f13) {
                fArr[i10] = fFloatValue;
                f13 = fFloatValue;
            } else {
                fArr[i10] = f13;
            }
            sxIF4R1();
            jQ1un5PA(this.zDWsfFRp, itX6BnZf);
            sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ = this.zDWsfFRp.eszJ2B0a;
            sa7qfgf.GU39Hcg.XbU7b xbU7b = (sa7qfgf.GU39Hcg.XbU7b) gMtmhHQ.hPPIn;
            if (xbU7b == null) {
                xbU7b = sa7qfgf.GU39Hcg.XbU7b.vo5p9AUA;
            }
            iArr[i10] = c1pvtY(xbU7b.njNibPNp, gMtmhHQ.tEbMphw.floatValue());
            i10++;
            tV9jQB5();
        }
        if ((f10 == f11 && f12 == fZDWsfFRp2) || size == 1) {
            tV9jQB5();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        sa7qfgf.GU39Hcg.Lx1jI lx1jI = qChIE25g.qLLw0g;
        if (lx1jI != null) {
            if (lx1jI == sa7qfgf.GU39Hcg.Lx1jI.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (lx1jI == sa7qfgf.GU39Hcg.Lx1jI.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        tV9jQB5();
        LinearGradient linearGradient = new LinearGradient(f10, f12, f11, fZDWsfFRp2, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(sMxPLer(this.zDWsfFRp.eszJ2B0a.zYD7SXW6.floatValue()));
    }

    public final void jQ1un5PA(GU39Hcg gU39Hcg, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
        gU39Hcg.eszJ2B0a.aXYSYCVY(ujGBKKw.aXYSYCVY == null);
        sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ = ujGBKKw.ivfTYNl;
        if (gMtmhHQ != null) {
            rxiMtKDl(gU39Hcg, gMtmhHQ);
        }
        if (this.eLbhX59K.rJCQt16()) {
            for (sa7qfgf.AAnYcst.VI3TfJlk vI3TfJlk : this.eLbhX59K.zDWsfFRp()) {
                if (sa7qfgf.AAnYcst.q1ORKN(this.oZ7qYn, vI3TfJlk.eszJ2B0a, ujGBKKw)) {
                    rxiMtKDl(gU39Hcg, vI3TfJlk.aXYSYCVY);
                }
            }
        }
        sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ2 = ujGBKKw.osx7Pl0E;
        if (gMtmhHQ2 != null) {
            rxiMtKDl(gU39Hcg, gMtmhHQ2);
        }
    }

    public final float jdF33N(float f10, float f11, float f12, float f13) {
        return (f10 * f12) + (f11 * f13);
    }

    public void jwHWK(sa7qfgf.GU39Hcg gU39Hcg, sa7qfgf.W7Cnq5 w7Cnq5) {
        sa7qfgf.GU39Hcg.AAnYcst aAnYcst;
        sa7qfgf.N1vNRFSd n1vNRFSd;
        if (w7Cnq5 == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.eLbhX59K = gU39Hcg;
        sa7qfgf.GU39Hcg.ZKBAd zKBAdMTWLV = gU39Hcg.mTWLV();
        if (zKBAdMTWLV == null) {
            ixFdeR("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (w7Cnq5.ivfTYNl()) {
            sa7qfgf.GU39Hcg.UjGBKKw ujGBKKwRjljd6i = this.eLbhX59K.rjljd6i(w7Cnq5.ivfTYNl);
            if (ujGBKKwRjljd6i == null || !(ujGBKKwRjljd6i instanceof sa7qfgf.GU39Hcg.Q5YIo)) {
                String.format("View element with id \"%s\" not found.", w7Cnq5.ivfTYNl);
                return;
            }
            sa7qfgf.GU39Hcg.Q5YIo q5YIo = (sa7qfgf.GU39Hcg.Q5YIo) ujGBKKwRjljd6i;
            aAnYcst = q5YIo.mTWLV;
            if (aAnYcst == null) {
                String.format("View element with id \"%s\" is missing a viewBox attribute.", w7Cnq5.ivfTYNl);
                return;
            }
            n1vNRFSd = q5YIo.yxejkub;
        } else {
            aAnYcst = w7Cnq5.osx7Pl0E() ? w7Cnq5.zDWsfFRp : zKBAdMTWLV.mTWLV;
            n1vNRFSd = w7Cnq5.eLbhX59K() ? w7Cnq5.aXYSYCVY : zKBAdMTWLV.yxejkub;
        }
        if (w7Cnq5.aXYSYCVY()) {
            gU39Hcg.eszJ2B0a(w7Cnq5.eszJ2B0a);
        }
        if (w7Cnq5.zDWsfFRp()) {
            sa7qfgf.AAnYcst.Gyx10a gyx10a = new sa7qfgf.AAnYcst.Gyx10a();
            this.oZ7qYn = gyx10a;
            gyx10a.eszJ2B0a = gU39Hcg.rjljd6i(w7Cnq5.eLbhX59K);
        }
        rD35B();
        n84TFkA9(zKBAdMTWLV);
        sxIF4R1();
        sa7qfgf.GU39Hcg.AAnYcst aAnYcst2 = new sa7qfgf.GU39Hcg.AAnYcst(w7Cnq5.osx7Pl0E);
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = zKBAdMTWLV.rtsRj;
        if (vI3TfJlk != null) {
            aAnYcst2.eLbhX59K = vI3TfJlk.zDWsfFRp(this, aAnYcst2.eLbhX59K);
        }
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = zKBAdMTWLV.oyaOvpOs;
        if (vI3TfJlk2 != null) {
            aAnYcst2.zDWsfFRp = vI3TfJlk2.zDWsfFRp(this, aAnYcst2.zDWsfFRp);
        }
        aB0u11(zKBAdMTWLV, aAnYcst2, aAnYcst, n1vNRFSd);
        tV9jQB5();
        if (w7Cnq5.aXYSYCVY()) {
            gU39Hcg.aXYSYCVY();
        }
    }

    public final void k1RnCK1W(sa7qfgf.GU39Hcg.IMpOqqn iMpOqqn) {
        eImdmIyv("Polygon render", new Object[0]);
        jQ1un5PA(this.zDWsfFRp, iMpOqqn);
        if (eTQUrp() && pjLCAo()) {
            GU39Hcg gU39Hcg = this.zDWsfFRp;
            if (gU39Hcg.eLbhX59K || gU39Hcg.aXYSYCVY) {
                Matrix matrix = iMpOqqn.uYRSwDm;
                if (matrix != null) {
                    this.eszJ2B0a.concat(matrix);
                }
                if (iMpOqqn.yxejkub.length < 2) {
                    return;
                }
                Path pathOqgjooY = oqgjooY(iMpOqqn);
                elpzZmY(iMpOqqn);
                jAM6dcNA(iMpOqqn);
                mTWLV(iMpOqqn);
                boolean zE13FQ6 = e13FQ6();
                if (this.zDWsfFRp.aXYSYCVY) {
                    nyeBEo(iMpOqqn, pathOqgjooY);
                }
                if (this.zDWsfFRp.eLbhX59K) {
                    wtGiK9b(pathOqgjooY);
                }
                pfHToxF(iMpOqqn);
                if (zE13FQ6) {
                    supclA(iMpOqqn);
                }
            }
        }
    }

    public final void k85yoboL() {
        int iC1pvtY;
        sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ = this.zDWsfFRp.eszJ2B0a;
        sa7qfgf.GU39Hcg.O0DWnU o0DWnU = gMtmhHQ.iAc5tE;
        if (o0DWnU instanceof sa7qfgf.GU39Hcg.XbU7b) {
            iC1pvtY = ((sa7qfgf.GU39Hcg.XbU7b) o0DWnU).njNibPNp;
        } else if (!(o0DWnU instanceof sa7qfgf.GU39Hcg.W7Cnq5)) {
            return;
        } else {
            iC1pvtY = gMtmhHQ.xnFvJEz.njNibPNp;
        }
        Float f10 = gMtmhHQ.jjhZYMmG;
        if (f10 != null) {
            iC1pvtY = c1pvtY(iC1pvtY, f10.floatValue());
        }
        this.eszJ2B0a.drawColor(iC1pvtY);
    }

    public final Path kOOHmYh(sa7qfgf.GU39Hcg.LNd998w lNd998w) {
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = lNd998w.yxejkub;
        float fIvfTYNl = vI3TfJlk != null ? vI3TfJlk.ivfTYNl(this) : 0.0f;
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = lNd998w.mTWLV;
        float fOsx7Pl0E = vI3TfJlk2 != null ? vI3TfJlk2.osx7Pl0E(this) : 0.0f;
        float fELbhX59K = lNd998w.rJCQt16.eLbhX59K(this);
        float f10 = fIvfTYNl - fELbhX59K;
        float f11 = fOsx7Pl0E - fELbhX59K;
        float f12 = fIvfTYNl + fELbhX59K;
        float f13 = fOsx7Pl0E + fELbhX59K;
        if (lNd998w.oZ7qYn == null) {
            float f14 = 2.0f * fELbhX59K;
            lNd998w.oZ7qYn = new sa7qfgf.GU39Hcg.AAnYcst(f10, f11, f14, f14);
        }
        float f15 = fELbhX59K * 0.5522848f;
        Path path = new Path();
        path.moveTo(fIvfTYNl, f11);
        float f16 = fIvfTYNl + f15;
        float f17 = fOsx7Pl0E - f15;
        path.cubicTo(f16, f11, f12, f17, f12, fOsx7Pl0E);
        float f18 = fOsx7Pl0E + f15;
        path.cubicTo(f12, f18, f16, f13, fIvfTYNl, f13);
        float f19 = fIvfTYNl - f15;
        path.cubicTo(f19, f13, f10, f18, f10, fOsx7Pl0E);
        path.cubicTo(f10, f17, f19, f11, fIvfTYNl, f11);
        path.close();
        return path;
    }

    public float m7KrVcu() {
        return this.zDWsfFRp.zDWsfFRp.getTextSize() / 2.0f;
    }

    public final void mK94T(boolean z10, sa7qfgf.GU39Hcg.AAnYcst aAnYcst, sa7qfgf.GU39Hcg.JmXmcSi jmXmcSi) {
        sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = this.eLbhX59K.n84TFkA9(jmXmcSi.njNibPNp);
        if (uvR31TdN84TFkA9 == null) {
            fk0tr("%s reference '%s' not found", z10 ? "Fill" : "Stroke", jmXmcSi.njNibPNp);
            sa7qfgf.GU39Hcg.O0DWnU o0DWnU = jmXmcSi.vo5p9AUA;
            if (o0DWnU != null) {
                h50zL1N(this.zDWsfFRp, z10, o0DWnU);
                return;
            } else if (z10) {
                this.zDWsfFRp.aXYSYCVY = false;
                return;
            } else {
                this.zDWsfFRp.eLbhX59K = false;
                return;
            }
        }
        if (uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.QChIE25g) {
            jNLC3lHE(z10, aAnYcst, (sa7qfgf.GU39Hcg.QChIE25g) uvR31TdN84TFkA9);
        } else if (uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.YcaGN) {
            pXVfQS(z10, aAnYcst, (sa7qfgf.GU39Hcg.YcaGN) uvR31TdN84TFkA9);
        } else if (uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.AliKj1I) {
            xAepMXB(z10, (sa7qfgf.GU39Hcg.AliKj1I) uvR31TdN84TFkA9);
        }
    }

    public final void mTWLV(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S) {
        rJCQt16(i1KGSb0S, i1KGSb0S.oZ7qYn);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0160  */
    public final void myMyVU(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S, Path path, sa7qfgf.GU39Hcg.LksRT6 lksRT6) {
        float fIvfTYNl;
        float fOsx7Pl0E;
        float fOsx7Pl0E2;
        float fIvfTYNl2;
        boolean z10;
        boolean z11;
        Boolean bool = lksRT6.rJCQt16;
        boolean z12 = bool != null && bool.booleanValue();
        String str = lksRT6.c1pvtY;
        if (str != null) {
            f4bPf(lksRT6, str);
        }
        if (z12) {
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = lksRT6.oyaOvpOs;
            fIvfTYNl = vI3TfJlk != null ? vI3TfJlk.ivfTYNl(this) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = lksRT6.n84TFkA9;
            fOsx7Pl0E2 = vI3TfJlk2 != null ? vI3TfJlk2.osx7Pl0E(this) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3 = lksRT6.bsO5Vo;
            fIvfTYNl2 = vI3TfJlk3 != null ? vI3TfJlk3.ivfTYNl(this) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk4 = lksRT6.sMxPLer;
            fOsx7Pl0E = vI3TfJlk4 != null ? vI3TfJlk4.osx7Pl0E(this) : 0.0f;
        } else {
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk5 = lksRT6.oyaOvpOs;
            float fZDWsfFRp = vI3TfJlk5 != null ? vI3TfJlk5.zDWsfFRp(this, 1.0f) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk6 = lksRT6.n84TFkA9;
            float fZDWsfFRp2 = vI3TfJlk6 != null ? vI3TfJlk6.zDWsfFRp(this, 1.0f) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk7 = lksRT6.bsO5Vo;
            float fZDWsfFRp3 = vI3TfJlk7 != null ? vI3TfJlk7.zDWsfFRp(this, 1.0f) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk8 = lksRT6.sMxPLer;
            float fZDWsfFRp4 = vI3TfJlk8 != null ? vI3TfJlk8.zDWsfFRp(this, 1.0f) : 0.0f;
            sa7qfgf.GU39Hcg.AAnYcst aAnYcst = i1KGSb0S.oZ7qYn;
            float f10 = aAnYcst.eszJ2B0a;
            float f11 = aAnYcst.eLbhX59K;
            fIvfTYNl = (fZDWsfFRp * f11) + f10;
            float f12 = aAnYcst.aXYSYCVY;
            float f13 = aAnYcst.zDWsfFRp;
            float f14 = fZDWsfFRp3 * f11;
            fOsx7Pl0E = fZDWsfFRp4 * f13;
            fOsx7Pl0E2 = (fZDWsfFRp2 * f13) + f12;
            fIvfTYNl2 = f14;
        }
        if (fIvfTYNl2 == 0.0f || fOsx7Pl0E == 0.0f) {
            return;
        }
        sa7qfgf.N1vNRFSd n1vNRFSd = lksRT6.yxejkub;
        if (n1vNRFSd == null) {
            n1vNRFSd = sa7qfgf.N1vNRFSd.ivfTYNl;
        }
        sxIF4R1();
        this.eszJ2B0a.clipPath(path);
        GU39Hcg gU39Hcg = new GU39Hcg();
        rxiMtKDl(gU39Hcg, sa7qfgf.GU39Hcg.GMtmhHQ.eszJ2B0a());
        gU39Hcg.eszJ2B0a.gzG2nSGx = Boolean.FALSE;
        this.zDWsfFRp = ydGaB1bU(lksRT6, gU39Hcg);
        sa7qfgf.GU39Hcg.AAnYcst aAnYcst2 = i1KGSb0S.oZ7qYn;
        Matrix matrix = lksRT6.rtsRj;
        if (matrix != null) {
            this.eszJ2B0a.concat(matrix);
            Matrix matrix2 = new Matrix();
            if (lksRT6.rtsRj.invert(matrix2)) {
                sa7qfgf.GU39Hcg.AAnYcst aAnYcst3 = i1KGSb0S.oZ7qYn;
                float f15 = aAnYcst3.eszJ2B0a;
                float f16 = aAnYcst3.aXYSYCVY;
                float fAXYSYCVY = aAnYcst3.aXYSYCVY();
                z10 = false;
                sa7qfgf.GU39Hcg.AAnYcst aAnYcst4 = i1KGSb0S.oZ7qYn;
                z11 = true;
                float f17 = aAnYcst4.aXYSYCVY;
                float fAXYSYCVY2 = aAnYcst4.aXYSYCVY();
                float fELbhX59K = i1KGSb0S.oZ7qYn.eLbhX59K();
                sa7qfgf.GU39Hcg.AAnYcst aAnYcst5 = i1KGSb0S.oZ7qYn;
                float[] fArr = {f15, f16, fAXYSYCVY, f17, fAXYSYCVY2, fELbhX59K, aAnYcst5.eszJ2B0a, aAnYcst5.eLbhX59K()};
                matrix2.mapPoints(fArr);
                float f18 = fArr[0];
                float f19 = fArr[1];
                RectF rectF = new RectF(f18, f19, f18, f19);
                for (int i10 = 2; i10 <= 6; i10 += 2) {
                    float f20 = fArr[i10];
                    if (f20 < rectF.left) {
                        rectF.left = f20;
                    }
                    if (f20 > rectF.right) {
                        rectF.right = f20;
                    }
                    float f21 = fArr[i10 + 1];
                    if (f21 < rectF.top) {
                        rectF.top = f21;
                    }
                    if (f21 > rectF.bottom) {
                        rectF.bottom = f21;
                    }
                }
                float f22 = rectF.left;
                float f23 = rectF.top;
                aAnYcst2 = new sa7qfgf.GU39Hcg.AAnYcst(f22, f23, rectF.right - f22, rectF.bottom - f23);
            } else {
                z10 = false;
                z11 = true;
            }
        } else {
            z10 = false;
            z11 = true;
        }
        float fFloor = fIvfTYNl + (((float) Math.floor((aAnYcst2.eszJ2B0a - fIvfTYNl) / fIvfTYNl2)) * fIvfTYNl2);
        float fAXYSYCVY3 = aAnYcst2.aXYSYCVY();
        float fELbhX59K2 = aAnYcst2.eLbhX59K();
        sa7qfgf.GU39Hcg.AAnYcst aAnYcst6 = new sa7qfgf.GU39Hcg.AAnYcst(0.0f, 0.0f, fIvfTYNl2, fOsx7Pl0E);
        boolean zE13FQ6 = e13FQ6();
        for (float fFloor2 = fOsx7Pl0E2 + (((float) Math.floor((aAnYcst2.aXYSYCVY - fOsx7Pl0E2) / fOsx7Pl0E)) * fOsx7Pl0E); fFloor2 < fELbhX59K2; fFloor2 += fOsx7Pl0E) {
            float f24 = fFloor;
            while (f24 < fAXYSYCVY3) {
                aAnYcst6.eszJ2B0a = f24;
                aAnYcst6.aXYSYCVY = fFloor2;
                sxIF4R1();
                if (!this.zDWsfFRp.eszJ2B0a.gzG2nSGx.booleanValue()) {
                    pwNLHN6(aAnYcst6.eszJ2B0a, aAnYcst6.aXYSYCVY, aAnYcst6.eLbhX59K, aAnYcst6.zDWsfFRp);
                }
                sa7qfgf.GU39Hcg.AAnYcst aAnYcst7 = lksRT6.mTWLV;
                if (aAnYcst7 != null) {
                    this.eszJ2B0a.concat(yxejkub(aAnYcst6, aAnYcst7, n1vNRFSd));
                } else {
                    Boolean bool2 = lksRT6.jAM6dcNA;
                    boolean z13 = (bool2 == null || bool2.booleanValue()) ? z11 : z10;
                    this.eszJ2B0a.translate(f24, fFloor2);
                    if (!z13) {
                        Canvas canvas = this.eszJ2B0a;
                        sa7qfgf.GU39Hcg.AAnYcst aAnYcst8 = i1KGSb0S.oZ7qYn;
                        canvas.scale(aAnYcst8.eLbhX59K, aAnYcst8.zDWsfFRp);
                    }
                }
                Iterator it2 = lksRT6.rjljd6i.iterator();
                while (it2.hasNext()) {
                    sgCXktTD((sa7qfgf.GU39Hcg.UvR31Td) it2.next());
                }
                tV9jQB5();
                f24 += fIvfTYNl2;
                fAXYSYCVY3 = fAXYSYCVY3;
            }
        }
        if (zE13FQ6) {
            supclA(lksRT6);
        }
        tV9jQB5();
    }

    public final void n84TFkA9(sa7qfgf.GU39Hcg.UvR31Td uvR31Td) {
        Boolean bool;
        if ((uvR31Td instanceof sa7qfgf.GU39Hcg.UjGBKKw) && (bool = ((sa7qfgf.GU39Hcg.UjGBKKw) uvR31Td).zDWsfFRp) != null) {
            this.zDWsfFRp.oZ7qYn = bool.booleanValue();
        }
    }

    public final void nZaGFW(sa7qfgf.GU39Hcg.FsJiNjAN fsJiNjAN, sa7qfgf.GU39Hcg.AAnYcst aAnYcst) {
        eImdmIyv("Symbol render", new Object[0]);
        if (aAnYcst.eLbhX59K == 0.0f || aAnYcst.zDWsfFRp == 0.0f) {
            return;
        }
        sa7qfgf.N1vNRFSd n1vNRFSd = fsJiNjAN.yxejkub;
        if (n1vNRFSd == null) {
            n1vNRFSd = sa7qfgf.N1vNRFSd.ivfTYNl;
        }
        jQ1un5PA(this.zDWsfFRp, fsJiNjAN);
        GU39Hcg gU39Hcg = this.zDWsfFRp;
        gU39Hcg.osx7Pl0E = aAnYcst;
        if (!gU39Hcg.eszJ2B0a.gzG2nSGx.booleanValue()) {
            sa7qfgf.GU39Hcg.AAnYcst aAnYcst2 = this.zDWsfFRp.osx7Pl0E;
            pwNLHN6(aAnYcst2.eszJ2B0a, aAnYcst2.aXYSYCVY, aAnYcst2.eLbhX59K, aAnYcst2.zDWsfFRp);
        }
        sa7qfgf.GU39Hcg.AAnYcst aAnYcst3 = fsJiNjAN.mTWLV;
        if (aAnYcst3 != null) {
            this.eszJ2B0a.concat(yxejkub(this.zDWsfFRp.osx7Pl0E, aAnYcst3, n1vNRFSd));
            this.zDWsfFRp.dUI84 = fsJiNjAN.mTWLV;
        } else {
            Canvas canvas = this.eszJ2B0a;
            sa7qfgf.GU39Hcg.AAnYcst aAnYcst4 = this.zDWsfFRp.osx7Pl0E;
            canvas.translate(aAnYcst4.eszJ2B0a, aAnYcst4.aXYSYCVY);
        }
        boolean zE13FQ6 = e13FQ6();
        gGesuy64(fsJiNjAN, true);
        if (zE13FQ6) {
            supclA(fsJiNjAN);
        }
        elpzZmY(fsJiNjAN);
    }

    public final void nyeBEo(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S, Path path) {
        sa7qfgf.GU39Hcg.O0DWnU o0DWnU = this.zDWsfFRp.eszJ2B0a.vo5p9AUA;
        if (o0DWnU instanceof sa7qfgf.GU39Hcg.JmXmcSi) {
            sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = this.eLbhX59K.n84TFkA9(((sa7qfgf.GU39Hcg.JmXmcSi) o0DWnU).njNibPNp);
            if (uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.LksRT6) {
                myMyVU(i1KGSb0S, path, (sa7qfgf.GU39Hcg.LksRT6) uvR31TdN84TFkA9);
                return;
            }
        }
        this.eszJ2B0a.drawPath(path, this.zDWsfFRp.zDWsfFRp);
    }

    public final void o2Yc6s8(sa7qfgf.GU39Hcg.O5Z56VT6 o5z56vt6, sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S, sa7qfgf.GU39Hcg.AAnYcst aAnYcst) {
        float fIvfTYNl;
        float fOsx7Pl0E;
        eImdmIyv("Mask render", new Object[0]);
        Boolean bool = o5z56vt6.yxejkub;
        if (bool == null || !bool.booleanValue()) {
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = o5z56vt6.rtsRj;
            float fZDWsfFRp = vI3TfJlk != null ? vI3TfJlk.zDWsfFRp(this, 1.0f) : 1.2f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = o5z56vt6.oyaOvpOs;
            float fZDWsfFRp2 = vI3TfJlk2 != null ? vI3TfJlk2.zDWsfFRp(this, 1.0f) : 1.2f;
            fIvfTYNl = fZDWsfFRp * aAnYcst.eLbhX59K;
            fOsx7Pl0E = fZDWsfFRp2 * aAnYcst.zDWsfFRp;
        } else {
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3 = o5z56vt6.rtsRj;
            fIvfTYNl = vI3TfJlk3 != null ? vI3TfJlk3.ivfTYNl(this) : aAnYcst.eLbhX59K;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk4 = o5z56vt6.oyaOvpOs;
            fOsx7Pl0E = vI3TfJlk4 != null ? vI3TfJlk4.osx7Pl0E(this) : aAnYcst.zDWsfFRp;
        }
        if (fIvfTYNl == 0.0f || fOsx7Pl0E == 0.0f) {
            return;
        }
        sxIF4R1();
        GU39Hcg gU39HcgSgXstV = sgXstV(o5z56vt6);
        this.zDWsfFRp = gU39HcgSgXstV;
        gU39HcgSgXstV.eszJ2B0a.bBHqyf = Float.valueOf(1.0f);
        boolean zE13FQ6 = e13FQ6();
        this.eszJ2B0a.save();
        Boolean bool2 = o5z56vt6.mTWLV;
        if (bool2 != null && !bool2.booleanValue()) {
            this.eszJ2B0a.translate(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY);
            this.eszJ2B0a.scale(aAnYcst.eLbhX59K, aAnYcst.zDWsfFRp);
        }
        gGesuy64(o5z56vt6, false);
        this.eszJ2B0a.restore();
        if (zE13FQ6) {
            cn2fu(i1KGSb0S, aAnYcst);
        }
        tV9jQB5();
    }

    public final void oFBLnx7() {
        this.osx7Pl0E.pop();
        this.dUI84.pop();
    }

    public final void oG3PNj(sa7qfgf.GU39Hcg.TPlO3 tPlO3) {
        eImdmIyv("Use render", new Object[0]);
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = tPlO3.rtsRj;
        if (vI3TfJlk == null || !vI3TfJlk.rjljd6i()) {
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = tPlO3.oyaOvpOs;
            if (vI3TfJlk2 == null || !vI3TfJlk2.rjljd6i()) {
                jQ1un5PA(this.zDWsfFRp, tPlO3);
                if (eTQUrp()) {
                    sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = tPlO3.eszJ2B0a.n84TFkA9(tPlO3.mTWLV);
                    if (uvR31TdN84TFkA9 == null) {
                        fk0tr("Use reference '%s' not found", tPlO3.mTWLV);
                        return;
                    }
                    Matrix matrix = tPlO3.yxejkub;
                    if (matrix != null) {
                        this.eszJ2B0a.concat(matrix);
                    }
                    sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3 = tPlO3.rJCQt16;
                    float fIvfTYNl = vI3TfJlk3 != null ? vI3TfJlk3.ivfTYNl(this) : 0.0f;
                    sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk4 = tPlO3.jAM6dcNA;
                    this.eszJ2B0a.translate(fIvfTYNl, vI3TfJlk4 != null ? vI3TfJlk4.osx7Pl0E(this) : 0.0f);
                    mTWLV(tPlO3);
                    boolean zE13FQ6 = e13FQ6();
                    gbFHS2(tPlO3);
                    if (uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.ZKBAd) {
                        sa7qfgf.GU39Hcg.AAnYcst aAnYcstBaBvqf = baBvqf(null, null, tPlO3.rtsRj, tPlO3.oyaOvpOs);
                        sxIF4R1();
                        u4hrVG5i((sa7qfgf.GU39Hcg.ZKBAd) uvR31TdN84TFkA9, aAnYcstBaBvqf);
                        tV9jQB5();
                    } else if (uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.FsJiNjAN) {
                        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk5 = tPlO3.rtsRj;
                        if (vI3TfJlk5 == null) {
                            vI3TfJlk5 = new sa7qfgf.GU39Hcg.VI3TfJlk(100.0f, sa7qfgf.GU39Hcg.Db8eU7XV.percent);
                        }
                        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk6 = tPlO3.oyaOvpOs;
                        if (vI3TfJlk6 == null) {
                            vI3TfJlk6 = new sa7qfgf.GU39Hcg.VI3TfJlk(100.0f, sa7qfgf.GU39Hcg.Db8eU7XV.percent);
                        }
                        sa7qfgf.GU39Hcg.AAnYcst aAnYcstBaBvqf2 = baBvqf(null, null, vI3TfJlk5, vI3TfJlk6);
                        sxIF4R1();
                        nZaGFW((sa7qfgf.GU39Hcg.FsJiNjAN) uvR31TdN84TFkA9, aAnYcstBaBvqf2);
                        tV9jQB5();
                    } else {
                        sgCXktTD(uvR31TdN84TFkA9);
                    }
                    oFBLnx7();
                    if (zE13FQ6) {
                        supclA(tPlO3);
                    }
                    elpzZmY(tPlO3);
                }
            }
        }
    }

    public final boolean oZuW0() {
        return this.zDWsfFRp.eszJ2B0a.bBHqyf.floatValue() < 1.0f || this.zDWsfFRp.eszJ2B0a.rNBr2J6 != null;
    }

    public final Path oqgjooY(sa7qfgf.GU39Hcg.RkdvoZ rkdvoZ) {
        Path path = new Path();
        float[] fArr = rkdvoZ.yxejkub;
        path.moveTo(fArr[0], fArr[1]);
        int i10 = 2;
        while (true) {
            float[] fArr2 = rkdvoZ.yxejkub;
            if (i10 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i10], fArr2[i10 + 1]);
            i10 += 2;
        }
        if (rkdvoZ instanceof sa7qfgf.GU39Hcg.IMpOqqn) {
            path.close();
        }
        if (rkdvoZ.oZ7qYn == null) {
            rkdvoZ.oZ7qYn = uTIfLNK0(path);
        }
        return path;
    }

    public final Typeface oyaOvpOs(String str, Integer num, sa7qfgf.GU39Hcg.GMtmhHQ.AAnYcst aAnYcst) {
        int i10;
        boolean z10 = aAnYcst == sa7qfgf.GU39Hcg.GMtmhHQ.AAnYcst.Italic;
        if (num.intValue() > 500) {
            i10 = z10 ? 3 : 1;
        } else {
            i10 = z10 ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i10);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "serif":
                return Typeface.create(Typeface.SERIF, i10);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            default:
                return null;
        }
    }

    public final void pGHyP(sa7qfgf.GU39Hcg.U080F u080f) {
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk;
        String str;
        eImdmIyv("Image render", new Object[0]);
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = u080f.rtsRj;
        if (vI3TfJlk2 == null || vI3TfJlk2.rjljd6i() || (vI3TfJlk = u080f.oyaOvpOs) == null || vI3TfJlk.rjljd6i() || (str = u080f.mTWLV) == null) {
            return;
        }
        sa7qfgf.N1vNRFSd n1vNRFSd = u080f.yxejkub;
        if (n1vNRFSd == null) {
            n1vNRFSd = sa7qfgf.N1vNRFSd.ivfTYNl;
        }
        Bitmap bitmapRtsRj = rtsRj(str);
        if (bitmapRtsRj == null) {
            sa7qfgf.GU39Hcg.qLLw0g();
            return;
        }
        sa7qfgf.GU39Hcg.AAnYcst aAnYcst = new sa7qfgf.GU39Hcg.AAnYcst(0.0f, 0.0f, bitmapRtsRj.getWidth(), bitmapRtsRj.getHeight());
        jQ1un5PA(this.zDWsfFRp, u080f);
        if (eTQUrp() && pjLCAo()) {
            Matrix matrix = u080f.n84TFkA9;
            if (matrix != null) {
                this.eszJ2B0a.concat(matrix);
            }
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3 = u080f.rJCQt16;
            float fIvfTYNl = vI3TfJlk3 != null ? vI3TfJlk3.ivfTYNl(this) : 0.0f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk4 = u080f.jAM6dcNA;
            this.zDWsfFRp.osx7Pl0E = new sa7qfgf.GU39Hcg.AAnYcst(fIvfTYNl, vI3TfJlk4 != null ? vI3TfJlk4.osx7Pl0E(this) : 0.0f, u080f.rtsRj.ivfTYNl(this), u080f.oyaOvpOs.ivfTYNl(this));
            if (!this.zDWsfFRp.eszJ2B0a.gzG2nSGx.booleanValue()) {
                sa7qfgf.GU39Hcg.AAnYcst aAnYcst2 = this.zDWsfFRp.osx7Pl0E;
                pwNLHN6(aAnYcst2.eszJ2B0a, aAnYcst2.aXYSYCVY, aAnYcst2.eLbhX59K, aAnYcst2.zDWsfFRp);
            }
            u080f.oZ7qYn = this.zDWsfFRp.osx7Pl0E;
            elpzZmY(u080f);
            mTWLV(u080f);
            boolean zE13FQ6 = e13FQ6();
            k85yoboL();
            this.eszJ2B0a.save();
            this.eszJ2B0a.concat(yxejkub(this.zDWsfFRp.osx7Pl0E, aAnYcst, n1vNRFSd));
            this.eszJ2B0a.drawBitmap(bitmapRtsRj, 0.0f, 0.0f, new Paint(this.zDWsfFRp.eszJ2B0a.kTQyJgB != sa7qfgf.GU39Hcg.GMtmhHQ.N1vNRFSd.optimizeSpeed ? 2 : 0));
            this.eszJ2B0a.restore();
            if (zE13FQ6) {
                supclA(u080f);
            }
        }
    }

    public final void pIeOLUO0(sa7qfgf.GU39Hcg.PGzD6265 pGzD6265) {
        eImdmIyv("Rect render", new Object[0]);
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = pGzD6265.rJCQt16;
        if (vI3TfJlk == null || pGzD6265.jAM6dcNA == null || vI3TfJlk.rjljd6i() || pGzD6265.jAM6dcNA.rjljd6i()) {
            return;
        }
        jQ1un5PA(this.zDWsfFRp, pGzD6265);
        if (eTQUrp() && pjLCAo()) {
            Matrix matrix = pGzD6265.uYRSwDm;
            if (matrix != null) {
                this.eszJ2B0a.concat(matrix);
            }
            Path pathHtsFy = htsFy(pGzD6265);
            elpzZmY(pGzD6265);
            jAM6dcNA(pGzD6265);
            mTWLV(pGzD6265);
            boolean zE13FQ6 = e13FQ6();
            if (this.zDWsfFRp.aXYSYCVY) {
                nyeBEo(pGzD6265, pathHtsFy);
            }
            if (this.zDWsfFRp.eLbhX59K) {
                wtGiK9b(pathHtsFy);
            }
            if (zE13FQ6) {
                supclA(pGzD6265);
            }
        }
    }

    public final void pXVfQS(boolean z10, sa7qfgf.GU39Hcg.AAnYcst aAnYcst, sa7qfgf.GU39Hcg.YcaGN ycaGN) {
        float f10;
        float fZDWsfFRp;
        float f11;
        String str = ycaGN.q1ORKN;
        if (str != null) {
            egsKh(ycaGN, str);
        }
        Boolean bool = ycaGN.rjljd6i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        GU39Hcg gU39Hcg = this.zDWsfFRp;
        Paint paint = z10 ? gU39Hcg.zDWsfFRp : gU39Hcg.ivfTYNl;
        if (z11) {
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = new sa7qfgf.GU39Hcg.VI3TfJlk(50.0f, sa7qfgf.GU39Hcg.Db8eU7XV.percent);
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = ycaGN.uTIfLNK0;
            float fIvfTYNl = vI3TfJlk2 != null ? vI3TfJlk2.ivfTYNl(this) : vI3TfJlk.ivfTYNl(this);
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3 = ycaGN.uYRSwDm;
            float fOsx7Pl0E = vI3TfJlk3 != null ? vI3TfJlk3.osx7Pl0E(this) : vI3TfJlk.osx7Pl0E(this);
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk4 = ycaGN.yxejkub;
            fZDWsfFRp = vI3TfJlk4 != null ? vI3TfJlk4.eLbhX59K(this) : vI3TfJlk.eLbhX59K(this);
            f10 = fIvfTYNl;
            f11 = fOsx7Pl0E;
        } else {
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk5 = ycaGN.uTIfLNK0;
            float fZDWsfFRp2 = vI3TfJlk5 != null ? vI3TfJlk5.zDWsfFRp(this, 1.0f) : 0.5f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk6 = ycaGN.uYRSwDm;
            float fZDWsfFRp3 = vI3TfJlk6 != null ? vI3TfJlk6.zDWsfFRp(this, 1.0f) : 0.5f;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk7 = ycaGN.yxejkub;
            f10 = fZDWsfFRp2;
            fZDWsfFRp = vI3TfJlk7 != null ? vI3TfJlk7.zDWsfFRp(this, 1.0f) : 0.5f;
            f11 = fZDWsfFRp3;
        }
        sxIF4R1();
        this.zDWsfFRp = sgXstV(ycaGN);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY);
            matrix.preScale(aAnYcst.eLbhX59K, aAnYcst.zDWsfFRp);
        }
        Matrix matrix2 = ycaGN.zPJpxWz;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = ycaGN.oZ7qYn.size();
        if (size == 0) {
            tV9jQB5();
            if (z10) {
                this.zDWsfFRp.aXYSYCVY = false;
                return;
            } else {
                this.zDWsfFRp.eLbhX59K = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it2 = ycaGN.oZ7qYn.iterator();
        float f12 = -1.0f;
        while (it2.hasNext()) {
            sa7qfgf.GU39Hcg.ItX6BnZf itX6BnZf = (sa7qfgf.GU39Hcg.ItX6BnZf) ((sa7qfgf.GU39Hcg.UvR31Td) it2.next());
            Float f13 = itX6BnZf.oZ7qYn;
            float fFloatValue = f13 != null ? f13.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f12) {
                fArr[i10] = fFloatValue;
                f12 = fFloatValue;
            } else {
                fArr[i10] = f12;
            }
            sxIF4R1();
            jQ1un5PA(this.zDWsfFRp, itX6BnZf);
            sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ = this.zDWsfFRp.eszJ2B0a;
            sa7qfgf.GU39Hcg.XbU7b xbU7b = (sa7qfgf.GU39Hcg.XbU7b) gMtmhHQ.hPPIn;
            if (xbU7b == null) {
                xbU7b = sa7qfgf.GU39Hcg.XbU7b.vo5p9AUA;
            }
            iArr[i10] = c1pvtY(xbU7b.njNibPNp, gMtmhHQ.tEbMphw.floatValue());
            i10++;
            tV9jQB5();
        }
        if (fZDWsfFRp == 0.0f || size == 1) {
            tV9jQB5();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        sa7qfgf.GU39Hcg.Lx1jI lx1jI = ycaGN.qLLw0g;
        if (lx1jI != null) {
            if (lx1jI == sa7qfgf.GU39Hcg.Lx1jI.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (lx1jI == sa7qfgf.GU39Hcg.Lx1jI.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        tV9jQB5();
        RadialGradient radialGradient = new RadialGradient(f10, f11, fZDWsfFRp, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(sMxPLer(this.zDWsfFRp.eszJ2B0a.zYD7SXW6.floatValue()));
    }

    public final void pfHToxF(sa7qfgf.GU39Hcg.Bv3FS bv3FS) {
        sa7qfgf.GU39Hcg.NUIvmoc nUIvmoc;
        sa7qfgf.GU39Hcg.NUIvmoc nUIvmoc2;
        sa7qfgf.GU39Hcg.NUIvmoc nUIvmoc3;
        List listQLLw0g;
        int size;
        sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ = this.zDWsfFRp.eszJ2B0a;
        String str = gMtmhHQ.lxTJQA;
        if (str == null && gMtmhHQ.c7YX1WU9 == null && gMtmhHQ.unpHX == null) {
            return;
        }
        if (str == null) {
            nUIvmoc = null;
        } else {
            sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = bv3FS.eszJ2B0a.n84TFkA9(str);
            if (uvR31TdN84TFkA9 != null) {
                nUIvmoc = (sa7qfgf.GU39Hcg.NUIvmoc) uvR31TdN84TFkA9;
            } else {
                fk0tr("Marker reference '%s' not found", this.zDWsfFRp.eszJ2B0a.lxTJQA);
                nUIvmoc = null;
            }
        }
        String str2 = this.zDWsfFRp.eszJ2B0a.c7YX1WU9;
        if (str2 == null) {
            nUIvmoc2 = null;
        } else {
            sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA10 = bv3FS.eszJ2B0a.n84TFkA9(str2);
            if (uvR31TdN84TFkA10 != null) {
                nUIvmoc2 = (sa7qfgf.GU39Hcg.NUIvmoc) uvR31TdN84TFkA10;
            } else {
                fk0tr("Marker reference '%s' not found", this.zDWsfFRp.eszJ2B0a.c7YX1WU9);
                nUIvmoc2 = null;
            }
        }
        String str3 = this.zDWsfFRp.eszJ2B0a.unpHX;
        if (str3 == null) {
            nUIvmoc3 = null;
        } else {
            sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA11 = bv3FS.eszJ2B0a.n84TFkA9(str3);
            if (uvR31TdN84TFkA11 != null) {
                nUIvmoc3 = (sa7qfgf.GU39Hcg.NUIvmoc) uvR31TdN84TFkA11;
            } else {
                fk0tr("Marker reference '%s' not found", this.zDWsfFRp.eszJ2B0a.unpHX);
                nUIvmoc3 = null;
            }
        }
        if (bv3FS instanceof sa7qfgf.GU39Hcg.Jg4Z0Io9) {
            listQLLw0g = new AAnYcst(((sa7qfgf.GU39Hcg.Jg4Z0Io9) bv3FS).yxejkub).osx7Pl0E();
        } else {
            listQLLw0g = bv3FS instanceof sa7qfgf.GU39Hcg.Gyx10a ? qLLw0g((sa7qfgf.GU39Hcg.Gyx10a) bv3FS) : q1ORKN((sa7qfgf.GU39Hcg.RkdvoZ) bv3FS);
        }
        if (listQLLw0g == null || (size = listQLLw0g.size()) == 0) {
            return;
        }
        sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ2 = this.zDWsfFRp.eszJ2B0a;
        gMtmhHQ2.unpHX = null;
        gMtmhHQ2.c7YX1WU9 = null;
        gMtmhHQ2.lxTJQA = null;
        if (nUIvmoc != null) {
            r5PETn(nUIvmoc, (RFQ3AA8) listQLLw0g.get(0));
        }
        if (nUIvmoc2 != null && listQLLw0g.size() > 2) {
            RFQ3AA8 rfq3aa8AjI4U = (RFQ3AA8) listQLLw0g.get(0);
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) listQLLw0g.get(1);
            int i10 = 1;
            while (i10 < size - 1) {
                i10++;
                RFQ3AA8 rfq3aa9 = (RFQ3AA8) listQLLw0g.get(i10);
                rfq3aa8AjI4U = rfq3aa8.ivfTYNl ? ajI4U(rfq3aa8AjI4U, rfq3aa8, rfq3aa9) : rfq3aa8;
                r5PETn(nUIvmoc2, rfq3aa8AjI4U);
                rfq3aa8 = rfq3aa9;
            }
        }
        if (nUIvmoc3 != null) {
            r5PETn(nUIvmoc3, (RFQ3AA8) listQLLw0g.get(size - 1));
        }
    }

    public final boolean pjLCAo() {
        Boolean bool = this.zDWsfFRp.eszJ2B0a.egwiL;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final void pv6OM(sa7qfgf.GU39Hcg.BgOcqi bgOcqi) {
        eImdmIyv("Switch render", new Object[0]);
        jQ1un5PA(this.zDWsfFRp, bgOcqi);
        if (eTQUrp()) {
            Matrix matrix = bgOcqi.yxejkub;
            if (matrix != null) {
                this.eszJ2B0a.concat(matrix);
            }
            mTWLV(bgOcqi);
            boolean zE13FQ6 = e13FQ6();
            cSo0B(bgOcqi);
            if (zE13FQ6) {
                supclA(bgOcqi);
            }
            elpzZmY(bgOcqi);
        }
    }

    public final void pwNLHN6(float f10, float f11, float f12, float f13) {
        float fIvfTYNl = f12 + f10;
        float fOsx7Pl0E = f13 + f11;
        sa7qfgf.GU39Hcg.RFQ3AA8 rfq3aa8 = this.zDWsfFRp.eszJ2B0a.aunfN;
        if (rfq3aa8 != null) {
            f10 += rfq3aa8.zDWsfFRp.ivfTYNl(this);
            f11 += this.zDWsfFRp.eszJ2B0a.aunfN.eszJ2B0a.osx7Pl0E(this);
            fIvfTYNl -= this.zDWsfFRp.eszJ2B0a.aunfN.aXYSYCVY.ivfTYNl(this);
            fOsx7Pl0E -= this.zDWsfFRp.eszJ2B0a.aunfN.eLbhX59K.osx7Pl0E(this);
        }
        this.eszJ2B0a.clipRect(f10, f11, fIvfTYNl, fOsx7Pl0E);
    }

    public final List q1ORKN(sa7qfgf.GU39Hcg.RkdvoZ rkdvoZ) {
        int length = rkdvoZ.yxejkub.length;
        int i10 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = rkdvoZ.yxejkub;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(fArr[0], fArr[1], 0.0f, 0.0f);
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (i10 < length) {
            float[] fArr2 = rkdvoZ.yxejkub;
            float f12 = fArr2[i10];
            float f13 = fArr2[i10 + 1];
            rfq3aa8.eszJ2B0a(f12, f13);
            arrayList.add(rfq3aa8);
            i10 += 2;
            rfq3aa8 = new RFQ3AA8(f12, f13, f12 - rfq3aa8.eszJ2B0a, f13 - rfq3aa8.aXYSYCVY);
            f10 = f12;
            f11 = f13;
        }
        if (!(rkdvoZ instanceof sa7qfgf.GU39Hcg.IMpOqqn)) {
            arrayList.add(rfq3aa8);
            return arrayList;
        }
        float[] fArr3 = rkdvoZ.yxejkub;
        float f14 = fArr3[0];
        if (f10 != f14) {
            float f15 = fArr3[1];
            if (f11 != f15) {
                rfq3aa8.eszJ2B0a(f14, f15);
                arrayList.add(rfq3aa8);
                RFQ3AA8 rfq3aa9 = new RFQ3AA8(f14, f15, f14 - rfq3aa8.eszJ2B0a, f15 - rfq3aa8.aXYSYCVY);
                rfq3aa9.aXYSYCVY((RFQ3AA8) arrayList.get(0));
                arrayList.add(rfq3aa9);
                arrayList.set(0, rfq3aa9);
            }
        }
        return arrayList;
    }

    public final void qCP0O(sa7qfgf.GU39Hcg.UvR31Td uvR31Td, JQAVH jqavh) {
        float f10;
        float fOsx7Pl0E;
        float fIvfTYNl;
        sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b xbU7bANB31q;
        if (jqavh.eszJ2B0a((sa7qfgf.GU39Hcg.AL02fFI) uvR31Td)) {
            if (uvR31Td instanceof sa7qfgf.GU39Hcg.VX4rr) {
                sxIF4R1();
                bJd1xA((sa7qfgf.GU39Hcg.VX4rr) uvR31Td);
                tV9jQB5();
                return;
            }
            if (!(uvR31Td instanceof sa7qfgf.GU39Hcg.ECK8f)) {
                if (uvR31Td instanceof sa7qfgf.GU39Hcg.Kuh1mAB7) {
                    sxIF4R1();
                    sa7qfgf.GU39Hcg.Kuh1mAB7 kuh1mAB7 = (sa7qfgf.GU39Hcg.Kuh1mAB7) uvR31Td;
                    jQ1un5PA(this.zDWsfFRp, kuh1mAB7);
                    if (eTQUrp()) {
                        jAM6dcNA((sa7qfgf.GU39Hcg.I1KGSb0S) kuh1mAB7.zDWsfFRp());
                        sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = uvR31Td.eszJ2B0a.n84TFkA9(kuh1mAB7.yxejkub);
                        if (uvR31TdN84TFkA9 == null || !(uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.AL02fFI)) {
                            fk0tr("Tref reference '%s' not found", kuh1mAB7.yxejkub);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            z3luKc((sa7qfgf.GU39Hcg.AL02fFI) uvR31TdN84TFkA9, sb2);
                            if (sb2.length() > 0) {
                                jqavh.aXYSYCVY(sb2.toString());
                            }
                        }
                    }
                    tV9jQB5();
                    return;
                }
                return;
            }
            eImdmIyv("TSpan render", new Object[0]);
            sxIF4R1();
            sa7qfgf.GU39Hcg.ECK8f eCK8f = (sa7qfgf.GU39Hcg.ECK8f) uvR31Td;
            jQ1un5PA(this.zDWsfFRp, eCK8f);
            if (eTQUrp()) {
                List list = eCK8f.yxejkub;
                boolean z10 = list != null && list.size() > 0;
                boolean z11 = jqavh instanceof XbU7b;
                float fOsx7Pl0E2 = 0.0f;
                if (z11) {
                    float fIvfTYNl2 = !z10 ? ((XbU7b) jqavh).aXYSYCVY : ((sa7qfgf.GU39Hcg.VI3TfJlk) eCK8f.yxejkub.get(0)).ivfTYNl(this);
                    List list2 = eCK8f.mTWLV;
                    fOsx7Pl0E = (list2 == null || list2.size() == 0) ? ((XbU7b) jqavh).eLbhX59K : ((sa7qfgf.GU39Hcg.VI3TfJlk) eCK8f.mTWLV.get(0)).osx7Pl0E(this);
                    List list3 = eCK8f.rJCQt16;
                    fIvfTYNl = (list3 == null || list3.size() == 0) ? 0.0f : ((sa7qfgf.GU39Hcg.VI3TfJlk) eCK8f.rJCQt16.get(0)).ivfTYNl(this);
                    List list4 = eCK8f.jAM6dcNA;
                    if (list4 != null && list4.size() != 0) {
                        fOsx7Pl0E2 = ((sa7qfgf.GU39Hcg.VI3TfJlk) eCK8f.jAM6dcNA.get(0)).osx7Pl0E(this);
                    }
                    f10 = fOsx7Pl0E2;
                    fOsx7Pl0E2 = fIvfTYNl2;
                } else {
                    f10 = 0.0f;
                    fOsx7Pl0E = 0.0f;
                    fIvfTYNl = 0.0f;
                }
                if (z10 && (xbU7bANB31q = aNB31q()) != sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Start) {
                    float fUYRSwDm = uYRSwDm(eCK8f);
                    if (xbU7bANB31q == sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Middle) {
                        fUYRSwDm /= 2.0f;
                    }
                    fOsx7Pl0E2 -= fUYRSwDm;
                }
                jAM6dcNA((sa7qfgf.GU39Hcg.I1KGSb0S) eCK8f.zDWsfFRp());
                if (z11) {
                    XbU7b xbU7b = (XbU7b) jqavh;
                    xbU7b.aXYSYCVY = fOsx7Pl0E2 + fIvfTYNl;
                    xbU7b.eLbhX59K = fOsx7Pl0E + f10;
                }
                boolean zE13FQ6 = e13FQ6();
                gA0EO(eCK8f, jqavh);
                if (zE13FQ6) {
                    supclA(eCK8f);
                }
            }
            tV9jQB5();
        }
    }

    public final List qLLw0g(sa7qfgf.GU39Hcg.Gyx10a gyx10a) {
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = gyx10a.yxejkub;
        float fIvfTYNl = vI3TfJlk != null ? vI3TfJlk.ivfTYNl(this) : 0.0f;
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = gyx10a.mTWLV;
        float fOsx7Pl0E = vI3TfJlk2 != null ? vI3TfJlk2.osx7Pl0E(this) : 0.0f;
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk3 = gyx10a.rJCQt16;
        float fIvfTYNl2 = vI3TfJlk3 != null ? vI3TfJlk3.ivfTYNl(this) : 0.0f;
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk4 = gyx10a.jAM6dcNA;
        float fOsx7Pl0E2 = vI3TfJlk4 != null ? vI3TfJlk4.osx7Pl0E(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f10 = fIvfTYNl2 - fIvfTYNl;
        float f11 = fOsx7Pl0E2 - fOsx7Pl0E;
        arrayList.add(new RFQ3AA8(fIvfTYNl, fOsx7Pl0E, f10, f11));
        arrayList.add(new RFQ3AA8(fIvfTYNl2, fOsx7Pl0E2, f10, f11));
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0101, code lost:
    
        if (r7 != 8) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r5PETn(sa7qfgf.GU39Hcg.NUIvmoc r12, sa7qfgf.HicDZW.RFQ3AA8 r13) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sa7qfgf.HicDZW.r5PETn(sa7qfgf.GU39Hcg$NUIvmoc, sa7qfgf.HicDZW$RFQ3AA8):void");
    }

    public final void rCZ0V(sa7qfgf.GU39Hcg.VVpVRy vVpVRy) {
        eImdmIyv("Group render", new Object[0]);
        jQ1un5PA(this.zDWsfFRp, vVpVRy);
        if (eTQUrp()) {
            Matrix matrix = vVpVRy.yxejkub;
            if (matrix != null) {
                this.eszJ2B0a.concat(matrix);
            }
            mTWLV(vVpVRy);
            boolean zE13FQ6 = e13FQ6();
            gGesuy64(vVpVRy, true);
            if (zE13FQ6) {
                supclA(vVpVRy);
            }
            elpzZmY(vVpVRy);
        }
    }

    public final void rD35B() {
        this.zDWsfFRp = new GU39Hcg();
        this.ivfTYNl = new Stack();
        rxiMtKDl(this.zDWsfFRp, sa7qfgf.GU39Hcg.GMtmhHQ.eszJ2B0a());
        GU39Hcg gU39Hcg = this.zDWsfFRp;
        gU39Hcg.osx7Pl0E = null;
        gU39Hcg.oZ7qYn = false;
        this.ivfTYNl.push(new GU39Hcg(gU39Hcg));
        this.dUI84 = new Stack();
        this.osx7Pl0E = new Stack();
    }

    public final void rE2D9ww(sa7qfgf.GU39Hcg.ZTkvew3 zTkvew3) {
        eImdmIyv("Text render", new Object[0]);
        jQ1un5PA(this.zDWsfFRp, zTkvew3);
        if (eTQUrp()) {
            Matrix matrix = zTkvew3.rtsRj;
            if (matrix != null) {
                this.eszJ2B0a.concat(matrix);
            }
            List list = zTkvew3.yxejkub;
            float fOsx7Pl0E = 0.0f;
            float fIvfTYNl = (list == null || list.size() == 0) ? 0.0f : ((sa7qfgf.GU39Hcg.VI3TfJlk) zTkvew3.yxejkub.get(0)).ivfTYNl(this);
            List list2 = zTkvew3.mTWLV;
            float fOsx7Pl0E2 = (list2 == null || list2.size() == 0) ? 0.0f : ((sa7qfgf.GU39Hcg.VI3TfJlk) zTkvew3.mTWLV.get(0)).osx7Pl0E(this);
            List list3 = zTkvew3.rJCQt16;
            float fIvfTYNl2 = (list3 == null || list3.size() == 0) ? 0.0f : ((sa7qfgf.GU39Hcg.VI3TfJlk) zTkvew3.rJCQt16.get(0)).ivfTYNl(this);
            List list4 = zTkvew3.jAM6dcNA;
            if (list4 != null && list4.size() != 0) {
                fOsx7Pl0E = ((sa7qfgf.GU39Hcg.VI3TfJlk) zTkvew3.jAM6dcNA.get(0)).osx7Pl0E(this);
            }
            sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b xbU7bANB31q = aNB31q();
            if (xbU7bANB31q != sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Start) {
                float fUYRSwDm = uYRSwDm(zTkvew3);
                if (xbU7bANB31q == sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Middle) {
                    fUYRSwDm /= 2.0f;
                }
                fIvfTYNl -= fUYRSwDm;
            }
            if (zTkvew3.oZ7qYn == null) {
                C2235HicDZW c2235HicDZW = new C2235HicDZW(fIvfTYNl, fOsx7Pl0E2);
                gA0EO(zTkvew3, c2235HicDZW);
                RectF rectF = c2235HicDZW.zDWsfFRp;
                zTkvew3.oZ7qYn = new sa7qfgf.GU39Hcg.AAnYcst(rectF.left, rectF.top, rectF.width(), c2235HicDZW.zDWsfFRp.height());
            }
            elpzZmY(zTkvew3);
            jAM6dcNA(zTkvew3);
            mTWLV(zTkvew3);
            boolean zE13FQ6 = e13FQ6();
            gA0EO(zTkvew3, new XbU7b(fIvfTYNl + fIvfTYNl2, fOsx7Pl0E2 + fOsx7Pl0E));
            if (zE13FQ6) {
                supclA(zTkvew3);
            }
        }
    }

    public final void rJCQt16(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S, sa7qfgf.GU39Hcg.AAnYcst aAnYcst) {
        Path pathZPJpxWz;
        if (this.zDWsfFRp.eszJ2B0a.vzUOf == null || (pathZPJpxWz = zPJpxWz(i1KGSb0S, aAnYcst)) == null) {
            return;
        }
        this.eszJ2B0a.clipPath(pathZPJpxWz);
    }

    public sa7qfgf.GU39Hcg.AAnYcst rrOpSI() {
        GU39Hcg gU39Hcg = this.zDWsfFRp;
        sa7qfgf.GU39Hcg.AAnYcst aAnYcst = gU39Hcg.dUI84;
        return aAnYcst != null ? aAnYcst : gU39Hcg.osx7Pl0E;
    }

    public final Bitmap rtsRj(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void rxiMtKDl(GU39Hcg gU39Hcg, sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ) {
        if (bzHsCEa(gMtmhHQ, 4096L)) {
            gU39Hcg.eszJ2B0a.xnFvJEz = gMtmhHQ.xnFvJEz;
        }
        if (bzHsCEa(gMtmhHQ, 2048L)) {
            gU39Hcg.eszJ2B0a.bBHqyf = gMtmhHQ.bBHqyf;
        }
        if (bzHsCEa(gMtmhHQ, 1L)) {
            gU39Hcg.eszJ2B0a.vo5p9AUA = gMtmhHQ.vo5p9AUA;
            sa7qfgf.GU39Hcg.O0DWnU o0DWnU = gMtmhHQ.vo5p9AUA;
            gU39Hcg.aXYSYCVY = (o0DWnU == null || o0DWnU == sa7qfgf.GU39Hcg.XbU7b.gmzPK) ? false : true;
        }
        if (bzHsCEa(gMtmhHQ, 4L)) {
            gU39Hcg.eszJ2B0a.zYD7SXW6 = gMtmhHQ.zYD7SXW6;
        }
        if (bzHsCEa(gMtmhHQ, 6149L)) {
            h50zL1N(gU39Hcg, true, gU39Hcg.eszJ2B0a.vo5p9AUA);
        }
        if (bzHsCEa(gMtmhHQ, 2L)) {
            gU39Hcg.eszJ2B0a.gmzPK = gMtmhHQ.gmzPK;
        }
        if (bzHsCEa(gMtmhHQ, 8L)) {
            gU39Hcg.eszJ2B0a.xINpNt2d = gMtmhHQ.xINpNt2d;
            sa7qfgf.GU39Hcg.O0DWnU o0DWnU2 = gMtmhHQ.xINpNt2d;
            gU39Hcg.eLbhX59K = (o0DWnU2 == null || o0DWnU2 == sa7qfgf.GU39Hcg.XbU7b.gmzPK) ? false : true;
        }
        if (bzHsCEa(gMtmhHQ, 16L)) {
            gU39Hcg.eszJ2B0a.fdmP9GD = gMtmhHQ.fdmP9GD;
        }
        if (bzHsCEa(gMtmhHQ, 6168L)) {
            h50zL1N(gU39Hcg, false, gU39Hcg.eszJ2B0a.xINpNt2d);
        }
        if (bzHsCEa(gMtmhHQ, 34359738368L)) {
            gU39Hcg.eszJ2B0a.xDFeab8G = gMtmhHQ.xDFeab8G;
        }
        if (bzHsCEa(gMtmhHQ, 32L)) {
            sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ2 = gU39Hcg.eszJ2B0a;
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = gMtmhHQ.vskcqLTQ;
            gMtmhHQ2.vskcqLTQ = vI3TfJlk;
            gU39Hcg.ivfTYNl.setStrokeWidth(vI3TfJlk.eLbhX59K(this));
        }
        if (bzHsCEa(gMtmhHQ, 64L)) {
            gU39Hcg.eszJ2B0a.pz7TsV = gMtmhHQ.pz7TsV;
            int i10 = MY3jR.aXYSYCVY[gMtmhHQ.pz7TsV.ordinal()];
            if (i10 == 1) {
                gU39Hcg.ivfTYNl.setStrokeCap(Paint.Cap.BUTT);
            } else if (i10 == 2) {
                gU39Hcg.ivfTYNl.setStrokeCap(Paint.Cap.ROUND);
            } else if (i10 == 3) {
                gU39Hcg.ivfTYNl.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (bzHsCEa(gMtmhHQ, 128L)) {
            gU39Hcg.eszJ2B0a.dNE3s = gMtmhHQ.dNE3s;
            int i11 = MY3jR.eLbhX59K[gMtmhHQ.dNE3s.ordinal()];
            if (i11 == 1) {
                gU39Hcg.ivfTYNl.setStrokeJoin(Paint.Join.MITER);
            } else if (i11 == 2) {
                gU39Hcg.ivfTYNl.setStrokeJoin(Paint.Join.ROUND);
            } else if (i11 == 3) {
                gU39Hcg.ivfTYNl.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (bzHsCEa(gMtmhHQ, 256L)) {
            gU39Hcg.eszJ2B0a.i2VlO = gMtmhHQ.i2VlO;
            gU39Hcg.ivfTYNl.setStrokeMiter(gMtmhHQ.i2VlO.floatValue());
        }
        if (bzHsCEa(gMtmhHQ, 512L)) {
            gU39Hcg.eszJ2B0a.zigsCJW = gMtmhHQ.zigsCJW;
        }
        if (bzHsCEa(gMtmhHQ, 1024L)) {
            gU39Hcg.eszJ2B0a.ca3iT = gMtmhHQ.ca3iT;
        }
        Typeface typefaceOyaOvpOs = null;
        if (bzHsCEa(gMtmhHQ, 1536L)) {
            sa7qfgf.GU39Hcg.VI3TfJlk[] vI3TfJlkArr = gU39Hcg.eszJ2B0a.zigsCJW;
            if (vI3TfJlkArr == null) {
                gU39Hcg.ivfTYNl.setPathEffect(null);
            } else {
                int length = vI3TfJlkArr.length;
                int i12 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i12];
                float f10 = 0.0f;
                for (int i13 = 0; i13 < i12; i13++) {
                    float fELbhX59K = gU39Hcg.eszJ2B0a.zigsCJW[i13 % length].eLbhX59K(this);
                    fArr[i13] = fELbhX59K;
                    f10 += fELbhX59K;
                }
                if (f10 == 0.0f) {
                    gU39Hcg.ivfTYNl.setPathEffect(null);
                } else {
                    float fELbhX59K2 = gU39Hcg.eszJ2B0a.ca3iT.eLbhX59K(this);
                    if (fELbhX59K2 < 0.0f) {
                        fELbhX59K2 = (fELbhX59K2 % f10) + f10;
                    }
                    gU39Hcg.ivfTYNl.setPathEffect(new DashPathEffect(fArr, fELbhX59K2));
                }
            }
        }
        if (bzHsCEa(gMtmhHQ, 16384L)) {
            float fSVizei = sVizei();
            gU39Hcg.eszJ2B0a.sRtu3PUY = gMtmhHQ.sRtu3PUY;
            gU39Hcg.zDWsfFRp.setTextSize(gMtmhHQ.sRtu3PUY.zDWsfFRp(this, fSVizei));
            gU39Hcg.ivfTYNl.setTextSize(gMtmhHQ.sRtu3PUY.zDWsfFRp(this, fSVizei));
        }
        if (bzHsCEa(gMtmhHQ, 8192L)) {
            gU39Hcg.eszJ2B0a.cOkM2 = gMtmhHQ.cOkM2;
        }
        if (bzHsCEa(gMtmhHQ, 32768L)) {
            if (gMtmhHQ.ytgMq.intValue() == -1 && gU39Hcg.eszJ2B0a.ytgMq.intValue() > 100) {
                sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ3 = gU39Hcg.eszJ2B0a;
                gMtmhHQ3.ytgMq = Integer.valueOf(gMtmhHQ3.ytgMq.intValue() - 100);
            } else if (gMtmhHQ.ytgMq.intValue() != 1 || gU39Hcg.eszJ2B0a.ytgMq.intValue() >= 900) {
                gU39Hcg.eszJ2B0a.ytgMq = gMtmhHQ.ytgMq;
            } else {
                sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ4 = gU39Hcg.eszJ2B0a;
                gMtmhHQ4.ytgMq = Integer.valueOf(gMtmhHQ4.ytgMq.intValue() + 100);
            }
        }
        if (bzHsCEa(gMtmhHQ, 65536L)) {
            gU39Hcg.eszJ2B0a.lw3QOa = gMtmhHQ.lw3QOa;
        }
        if (bzHsCEa(gMtmhHQ, 106496L)) {
            if (gU39Hcg.eszJ2B0a.cOkM2 != null && this.eLbhX59K != null) {
                sa7qfgf.GU39Hcg.qLLw0g();
                for (String str : gU39Hcg.eszJ2B0a.cOkM2) {
                    sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ5 = gU39Hcg.eszJ2B0a;
                    typefaceOyaOvpOs = oyaOvpOs(str, gMtmhHQ5.ytgMq, gMtmhHQ5.lw3QOa);
                    if (typefaceOyaOvpOs != null) {
                        break;
                    }
                }
            }
            if (typefaceOyaOvpOs == null) {
                sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ6 = gU39Hcg.eszJ2B0a;
                typefaceOyaOvpOs = oyaOvpOs("serif", gMtmhHQ6.ytgMq, gMtmhHQ6.lw3QOa);
            }
            gU39Hcg.zDWsfFRp.setTypeface(typefaceOyaOvpOs);
            gU39Hcg.ivfTYNl.setTypeface(typefaceOyaOvpOs);
        }
        if (bzHsCEa(gMtmhHQ, 131072L)) {
            gU39Hcg.eszJ2B0a.qLTwSRg = gMtmhHQ.qLTwSRg;
            Paint paint = gU39Hcg.zDWsfFRp;
            sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5 w7Cnq5 = gMtmhHQ.qLTwSRg;
            sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5 w7Cnq6 = sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5.LineThrough;
            paint.setStrikeThruText(w7Cnq5 == w7Cnq6);
            Paint paint2 = gU39Hcg.zDWsfFRp;
            sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5 w7Cnq7 = gMtmhHQ.qLTwSRg;
            sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5 w7Cnq8 = sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5.Underline;
            paint2.setUnderlineText(w7Cnq7 == w7Cnq8);
            gU39Hcg.ivfTYNl.setStrikeThruText(gMtmhHQ.qLTwSRg == w7Cnq6);
            gU39Hcg.ivfTYNl.setUnderlineText(gMtmhHQ.qLTwSRg == w7Cnq8);
        }
        if (bzHsCEa(gMtmhHQ, 68719476736L)) {
            gU39Hcg.eszJ2B0a.kEFka3 = gMtmhHQ.kEFka3;
        }
        if (bzHsCEa(gMtmhHQ, 262144L)) {
            gU39Hcg.eszJ2B0a.nhkrxQ = gMtmhHQ.nhkrxQ;
        }
        if (bzHsCEa(gMtmhHQ, 524288L)) {
            gU39Hcg.eszJ2B0a.gzG2nSGx = gMtmhHQ.gzG2nSGx;
        }
        if (bzHsCEa(gMtmhHQ, 2097152L)) {
            gU39Hcg.eszJ2B0a.lxTJQA = gMtmhHQ.lxTJQA;
        }
        if (bzHsCEa(gMtmhHQ, 4194304L)) {
            gU39Hcg.eszJ2B0a.c7YX1WU9 = gMtmhHQ.c7YX1WU9;
        }
        if (bzHsCEa(gMtmhHQ, 8388608L)) {
            gU39Hcg.eszJ2B0a.unpHX = gMtmhHQ.unpHX;
        }
        if (bzHsCEa(gMtmhHQ, 16777216L)) {
            gU39Hcg.eszJ2B0a.jac3rpKK = gMtmhHQ.jac3rpKK;
        }
        if (bzHsCEa(gMtmhHQ, 33554432L)) {
            gU39Hcg.eszJ2B0a.egwiL = gMtmhHQ.egwiL;
        }
        if (bzHsCEa(gMtmhHQ, 1048576L)) {
            gU39Hcg.eszJ2B0a.aunfN = gMtmhHQ.aunfN;
        }
        if (bzHsCEa(gMtmhHQ, 268435456L)) {
            gU39Hcg.eszJ2B0a.vzUOf = gMtmhHQ.vzUOf;
        }
        if (bzHsCEa(gMtmhHQ, 536870912L)) {
            gU39Hcg.eszJ2B0a.tsE7SX = gMtmhHQ.tsE7SX;
        }
        if (bzHsCEa(gMtmhHQ, 1073741824L)) {
            gU39Hcg.eszJ2B0a.rNBr2J6 = gMtmhHQ.rNBr2J6;
        }
        if (bzHsCEa(gMtmhHQ, 67108864L)) {
            gU39Hcg.eszJ2B0a.hPPIn = gMtmhHQ.hPPIn;
        }
        if (bzHsCEa(gMtmhHQ, 134217728L)) {
            gU39Hcg.eszJ2B0a.tEbMphw = gMtmhHQ.tEbMphw;
        }
        if (bzHsCEa(gMtmhHQ, 8589934592L)) {
            gU39Hcg.eszJ2B0a.iAc5tE = gMtmhHQ.iAc5tE;
        }
        if (bzHsCEa(gMtmhHQ, 17179869184L)) {
            gU39Hcg.eszJ2B0a.jjhZYMmG = gMtmhHQ.jjhZYMmG;
        }
        if (bzHsCEa(gMtmhHQ, 137438953472L)) {
            gU39Hcg.eszJ2B0a.kTQyJgB = gMtmhHQ.kTQyJgB;
        }
    }

    public float sVizei() {
        return this.zDWsfFRp.zDWsfFRp.getTextSize();
    }

    public final void sgCXktTD(sa7qfgf.GU39Hcg.UvR31Td uvR31Td) {
        if (uvR31Td instanceof sa7qfgf.GU39Hcg.AXWzg4r) {
            return;
        }
        sxIF4R1();
        n84TFkA9(uvR31Td);
        if (uvR31Td instanceof sa7qfgf.GU39Hcg.ZKBAd) {
            cNOKsX((sa7qfgf.GU39Hcg.ZKBAd) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.TPlO3) {
            oG3PNj((sa7qfgf.GU39Hcg.TPlO3) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.BgOcqi) {
            pv6OM((sa7qfgf.GU39Hcg.BgOcqi) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.VVpVRy) {
            rCZ0V((sa7qfgf.GU39Hcg.VVpVRy) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.U080F) {
            pGHyP((sa7qfgf.GU39Hcg.U080F) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.Jg4Z0Io9) {
            ax4dV((sa7qfgf.GU39Hcg.Jg4Z0Io9) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.PGzD6265) {
            pIeOLUO0((sa7qfgf.GU39Hcg.PGzD6265) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.LNd998w) {
            yRhi0ouT((sa7qfgf.GU39Hcg.LNd998w) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.HicDZW) {
            iQPti((sa7qfgf.GU39Hcg.HicDZW) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.Gyx10a) {
            zgyCN88q((sa7qfgf.GU39Hcg.Gyx10a) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.IMpOqqn) {
            k1RnCK1W((sa7qfgf.GU39Hcg.IMpOqqn) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.RkdvoZ) {
            asrpyB((sa7qfgf.GU39Hcg.RkdvoZ) uvR31Td);
        } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.ZTkvew3) {
            rE2D9ww((sa7qfgf.GU39Hcg.ZTkvew3) uvR31Td);
        }
        tV9jQB5();
    }

    public final GU39Hcg sgXstV(sa7qfgf.GU39Hcg.UvR31Td uvR31Td) {
        GU39Hcg gU39Hcg = new GU39Hcg();
        rxiMtKDl(gU39Hcg, sa7qfgf.GU39Hcg.GMtmhHQ.eszJ2B0a());
        return ydGaB1bU(uvR31Td, gU39Hcg);
    }

    public final void supclA(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S) {
        cn2fu(i1KGSb0S, i1KGSb0S.oZ7qYn);
    }

    public final void sxIF4R1() {
        this.eszJ2B0a.save();
        this.ivfTYNl.push(this.zDWsfFRp);
        this.zDWsfFRp = new GU39Hcg(this.zDWsfFRp);
    }

    public final void tV9jQB5() {
        this.eszJ2B0a.restore();
        this.zDWsfFRp = (GU39Hcg) this.ivfTYNl.pop();
    }

    public final void u4hrVG5i(sa7qfgf.GU39Hcg.ZKBAd zKBAd, sa7qfgf.GU39Hcg.AAnYcst aAnYcst) {
        aB0u11(zKBAd, aAnYcst, zKBAd.mTWLV, zKBAd.yxejkub);
    }

    public final sa7qfgf.GU39Hcg.AAnYcst uTIfLNK0(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new sa7qfgf.GU39Hcg.AAnYcst(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public final float uYRSwDm(sa7qfgf.GU39Hcg.AL02fFI aL02fFI) {
        Lx1jI lx1jI = new Lx1jI(this, null);
        gA0EO(aL02fFI, lx1jI);
        return lx1jI.aXYSYCVY;
    }

    public final Path wZvYQ(sa7qfgf.GU39Hcg.HicDZW hicDZW) {
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = hicDZW.yxejkub;
        float fIvfTYNl = vI3TfJlk != null ? vI3TfJlk.ivfTYNl(this) : 0.0f;
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk2 = hicDZW.mTWLV;
        float fOsx7Pl0E = vI3TfJlk2 != null ? vI3TfJlk2.osx7Pl0E(this) : 0.0f;
        float fIvfTYNl2 = hicDZW.rJCQt16.ivfTYNl(this);
        float fOsx7Pl0E2 = hicDZW.jAM6dcNA.osx7Pl0E(this);
        float f10 = fIvfTYNl - fIvfTYNl2;
        float f11 = fOsx7Pl0E - fOsx7Pl0E2;
        float f12 = fIvfTYNl + fIvfTYNl2;
        float f13 = fOsx7Pl0E + fOsx7Pl0E2;
        if (hicDZW.oZ7qYn == null) {
            hicDZW.oZ7qYn = new sa7qfgf.GU39Hcg.AAnYcst(f10, f11, fIvfTYNl2 * 2.0f, 2.0f * fOsx7Pl0E2);
        }
        float f14 = fIvfTYNl2 * 0.5522848f;
        float f15 = fOsx7Pl0E2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fIvfTYNl, f11);
        float f16 = fIvfTYNl + f14;
        float f17 = fOsx7Pl0E - f15;
        path.cubicTo(f16, f11, f12, f17, f12, fOsx7Pl0E);
        float f18 = fOsx7Pl0E + f15;
        path.cubicTo(f12, f18, f16, f13, fIvfTYNl, f13);
        float f19 = fIvfTYNl - f14;
        path.cubicTo(f19, f13, f10, f18, f10, fOsx7Pl0E);
        path.cubicTo(f10, f17, f19, f11, fIvfTYNl, f11);
        path.close();
        return path;
    }

    public final void wtGiK9b(Path path) {
        GU39Hcg gU39Hcg = this.zDWsfFRp;
        if (gU39Hcg.eszJ2B0a.xDFeab8G != sa7qfgf.GU39Hcg.GMtmhHQ.HicDZW.NonScalingStroke) {
            this.eszJ2B0a.drawPath(path, gU39Hcg.ivfTYNl);
            return;
        }
        Matrix matrix = this.eszJ2B0a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.eszJ2B0a.setMatrix(new Matrix());
        Shader shader = this.zDWsfFRp.ivfTYNl.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.eszJ2B0a.drawPath(path2, this.zDWsfFRp.ivfTYNl);
        this.eszJ2B0a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public final void xAepMXB(boolean z10, sa7qfgf.GU39Hcg.AliKj1I aliKj1I) {
        if (z10) {
            if (bzHsCEa(aliKj1I.ivfTYNl, 2147483648L)) {
                GU39Hcg gU39Hcg = this.zDWsfFRp;
                sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ = gU39Hcg.eszJ2B0a;
                sa7qfgf.GU39Hcg.O0DWnU o0DWnU = aliKj1I.ivfTYNl.gWHlGdCk;
                gMtmhHQ.vo5p9AUA = o0DWnU;
                gU39Hcg.aXYSYCVY = o0DWnU != null;
            }
            if (bzHsCEa(aliKj1I.ivfTYNl, 4294967296L)) {
                this.zDWsfFRp.eszJ2B0a.zYD7SXW6 = aliKj1I.ivfTYNl.mmRtg;
            }
            if (bzHsCEa(aliKj1I.ivfTYNl, 6442450944L)) {
                GU39Hcg gU39Hcg2 = this.zDWsfFRp;
                h50zL1N(gU39Hcg2, z10, gU39Hcg2.eszJ2B0a.vo5p9AUA);
                return;
            }
            return;
        }
        if (bzHsCEa(aliKj1I.ivfTYNl, 2147483648L)) {
            GU39Hcg gU39Hcg3 = this.zDWsfFRp;
            sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ2 = gU39Hcg3.eszJ2B0a;
            sa7qfgf.GU39Hcg.O0DWnU o0DWnU2 = aliKj1I.ivfTYNl.gWHlGdCk;
            gMtmhHQ2.xINpNt2d = o0DWnU2;
            gU39Hcg3.eLbhX59K = o0DWnU2 != null;
        }
        if (bzHsCEa(aliKj1I.ivfTYNl, 4294967296L)) {
            this.zDWsfFRp.eszJ2B0a.fdmP9GD = aliKj1I.ivfTYNl.mmRtg;
        }
        if (bzHsCEa(aliKj1I.ivfTYNl, 6442450944L)) {
            GU39Hcg gU39Hcg4 = this.zDWsfFRp;
            h50zL1N(gU39Hcg4, z10, gU39Hcg4.eszJ2B0a.xINpNt2d);
        }
    }

    public final void yRhi0ouT(sa7qfgf.GU39Hcg.LNd998w lNd998w) {
        eImdmIyv("Circle render", new Object[0]);
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlk = lNd998w.rJCQt16;
        if (vI3TfJlk == null || vI3TfJlk.rjljd6i()) {
            return;
        }
        jQ1un5PA(this.zDWsfFRp, lNd998w);
        if (eTQUrp() && pjLCAo()) {
            Matrix matrix = lNd998w.uYRSwDm;
            if (matrix != null) {
                this.eszJ2B0a.concat(matrix);
            }
            Path pathKOOHmYh = kOOHmYh(lNd998w);
            elpzZmY(lNd998w);
            jAM6dcNA(lNd998w);
            mTWLV(lNd998w);
            boolean zE13FQ6 = e13FQ6();
            if (this.zDWsfFRp.aXYSYCVY) {
                nyeBEo(lNd998w, pathKOOHmYh);
            }
            if (this.zDWsfFRp.eLbhX59K) {
                wtGiK9b(pathKOOHmYh);
            }
            if (zE13FQ6) {
                supclA(lNd998w);
            }
        }
    }

    public final GU39Hcg ydGaB1bU(sa7qfgf.GU39Hcg.UvR31Td uvR31Td, GU39Hcg gU39Hcg) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (uvR31Td instanceof sa7qfgf.GU39Hcg.UjGBKKw) {
                arrayList.add(0, (sa7qfgf.GU39Hcg.UjGBKKw) uvR31Td);
            }
            Object obj = uvR31Td.aXYSYCVY;
            if (obj == null) {
                break;
            }
            uvR31Td = (sa7qfgf.GU39Hcg.UvR31Td) obj;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            jQ1un5PA(gU39Hcg, (sa7qfgf.GU39Hcg.UjGBKKw) it2.next());
        }
        GU39Hcg gU39Hcg2 = this.zDWsfFRp;
        gU39Hcg.dUI84 = gU39Hcg2.dUI84;
        gU39Hcg.osx7Pl0E = gU39Hcg2.osx7Pl0E;
        return gU39Hcg;
    }

    public final Path.FillType yiLiUsMh() {
        sa7qfgf.GU39Hcg.GMtmhHQ.MY3jR mY3jR = this.zDWsfFRp.eszJ2B0a.gmzPK;
        return (mY3jR == null || mY3jR != sa7qfgf.GU39Hcg.GMtmhHQ.MY3jR.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r12 != 8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Matrix yxejkub(sa7qfgf.GU39Hcg.AAnYcst r10, sa7qfgf.GU39Hcg.AAnYcst r11, sa7qfgf.N1vNRFSd r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L9d
            sa7qfgf.N1vNRFSd$MY3jR r1 = r12.eszJ2B0a()
            if (r1 != 0) goto Lf
            goto L9d
        Lf:
            float r1 = r10.eLbhX59K
            float r2 = r11.eLbhX59K
            float r1 = r1 / r2
            float r2 = r10.zDWsfFRp
            float r3 = r11.zDWsfFRp
            float r2 = r2 / r3
            float r3 = r11.eszJ2B0a
            float r3 = -r3
            float r4 = r11.aXYSYCVY
            float r4 = -r4
            sa7qfgf.N1vNRFSd r5 = sa7qfgf.N1vNRFSd.zDWsfFRp
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L35
            float r11 = r10.eszJ2B0a
            float r10 = r10.aXYSYCVY
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r2)
            r0.preTranslate(r3, r4)
            return r0
        L35:
            sa7qfgf.N1vNRFSd$AAnYcst r5 = r12.aXYSYCVY()
            sa7qfgf.N1vNRFSd$AAnYcst r6 = sa7qfgf.N1vNRFSd.AAnYcst.slice
            if (r5 != r6) goto L42
            float r1 = java.lang.Math.max(r1, r2)
            goto L46
        L42:
            float r1 = java.lang.Math.min(r1, r2)
        L46:
            float r2 = r10.eLbhX59K
            float r2 = r2 / r1
            float r5 = r10.zDWsfFRp
            float r5 = r5 / r1
            int[] r6 = sa7qfgf.HicDZW.MY3jR.eszJ2B0a
            sa7qfgf.N1vNRFSd$MY3jR r7 = r12.eszJ2B0a()
            int r7 = r7.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L63;
                case 2: goto L63;
                case 3: goto L63;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L68
        L5e:
            float r7 = r11.eLbhX59K
            float r7 = r7 - r2
        L61:
            float r3 = r3 - r7
            goto L68
        L63:
            float r7 = r11.eLbhX59K
            float r7 = r7 - r2
            float r7 = r7 / r8
            goto L61
        L68:
            sa7qfgf.N1vNRFSd$MY3jR r12 = r12.eszJ2B0a()
            int r12 = r12.ordinal()
            r12 = r6[r12]
            r2 = 2
            if (r12 == r2) goto L8b
            r2 = 3
            if (r12 == r2) goto L86
            r2 = 5
            if (r12 == r2) goto L8b
            r2 = 6
            if (r12 == r2) goto L86
            r2 = 7
            if (r12 == r2) goto L8b
            r2 = 8
            if (r12 == r2) goto L86
            goto L90
        L86:
            float r11 = r11.zDWsfFRp
            float r11 = r11 - r5
        L89:
            float r4 = r4 - r11
            goto L90
        L8b:
            float r11 = r11.zDWsfFRp
            float r11 = r11 - r5
            float r11 = r11 / r8
            goto L89
        L90:
            float r11 = r10.eszJ2B0a
            float r10 = r10.aXYSYCVY
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r1)
            r0.preTranslate(r3, r4)
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sa7qfgf.HicDZW.yxejkub(sa7qfgf.GU39Hcg$AAnYcst, sa7qfgf.GU39Hcg$AAnYcst, sa7qfgf.N1vNRFSd):android.graphics.Matrix");
    }

    public final void z3luKc(sa7qfgf.GU39Hcg.AL02fFI aL02fFI, StringBuilder sb2) {
        Iterator it2 = aL02fFI.rjljd6i.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            sa7qfgf.GU39Hcg.UvR31Td uvR31Td = (sa7qfgf.GU39Hcg.UvR31Td) it2.next();
            if (uvR31Td instanceof sa7qfgf.GU39Hcg.AL02fFI) {
                z3luKc((sa7qfgf.GU39Hcg.AL02fFI) uvR31Td, sb2);
            } else if (uvR31Td instanceof sa7qfgf.GU39Hcg.B7egvu) {
                sb2.append(hFmLjv(((sa7qfgf.GU39Hcg.B7egvu) uvR31Td).eLbhX59K, z10, !it2.hasNext()));
            }
            z10 = false;
        }
    }

    public final Path zPJpxWz(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S, sa7qfgf.GU39Hcg.AAnYcst aAnYcst) {
        Path pathZlPyDfl;
        sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = i1KGSb0S.eszJ2B0a.n84TFkA9(this.zDWsfFRp.eszJ2B0a.vzUOf);
        if (uvR31TdN84TFkA9 == null) {
            fk0tr("ClipPath reference '%s' not found", this.zDWsfFRp.eszJ2B0a.vzUOf);
            return null;
        }
        sa7qfgf.GU39Hcg.N1vNRFSd n1vNRFSd = (sa7qfgf.GU39Hcg.N1vNRFSd) uvR31TdN84TFkA9;
        this.ivfTYNl.push(this.zDWsfFRp);
        this.zDWsfFRp = sgXstV(n1vNRFSd);
        Boolean bool = n1vNRFSd.mTWLV;
        boolean z10 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z10) {
            matrix.preTranslate(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY);
            matrix.preScale(aAnYcst.eLbhX59K, aAnYcst.zDWsfFRp);
        }
        Matrix matrix2 = n1vNRFSd.yxejkub;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (sa7qfgf.GU39Hcg.UvR31Td uvR31Td : n1vNRFSd.rjljd6i) {
            if ((uvR31Td instanceof sa7qfgf.GU39Hcg.I1KGSb0S) && (pathZlPyDfl = zlPyDfl((sa7qfgf.GU39Hcg.I1KGSb0S) uvR31Td, true)) != null) {
                path.op(pathZlPyDfl, Path.Op.UNION);
            }
        }
        if (this.zDWsfFRp.eszJ2B0a.vzUOf != null) {
            if (n1vNRFSd.oZ7qYn == null) {
                n1vNRFSd.oZ7qYn = uTIfLNK0(path);
            }
            Path pathZPJpxWz = zPJpxWz(n1vNRFSd, n1vNRFSd.oZ7qYn);
            if (pathZPJpxWz != null) {
                path.op(pathZPJpxWz, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.zDWsfFRp = (GU39Hcg) this.ivfTYNl.pop();
        return path;
    }

    public final void zgyCN88q(sa7qfgf.GU39Hcg.Gyx10a gyx10a) {
        eImdmIyv("Line render", new Object[0]);
        jQ1un5PA(this.zDWsfFRp, gyx10a);
        if (eTQUrp() && pjLCAo() && this.zDWsfFRp.eLbhX59K) {
            Matrix matrix = gyx10a.uYRSwDm;
            if (matrix != null) {
                this.eszJ2B0a.concat(matrix);
            }
            Path pathAkPTh9t = akPTh9t(gyx10a);
            elpzZmY(gyx10a);
            jAM6dcNA(gyx10a);
            mTWLV(gyx10a);
            boolean zE13FQ6 = e13FQ6();
            wtGiK9b(pathAkPTh9t);
            pfHToxF(gyx10a);
            if (zE13FQ6) {
                supclA(gyx10a);
            }
        }
    }

    public final Path zlPyDfl(sa7qfgf.GU39Hcg.I1KGSb0S i1KGSb0S, boolean z10) {
        Path pathDhljW;
        Path pathZPJpxWz;
        this.ivfTYNl.push(this.zDWsfFRp);
        GU39Hcg gU39Hcg = new GU39Hcg(this.zDWsfFRp);
        this.zDWsfFRp = gU39Hcg;
        jQ1un5PA(gU39Hcg, i1KGSb0S);
        if (!eTQUrp() || !pjLCAo()) {
            this.zDWsfFRp = (GU39Hcg) this.ivfTYNl.pop();
            return null;
        }
        if (i1KGSb0S instanceof sa7qfgf.GU39Hcg.TPlO3) {
            if (!z10) {
                fk0tr("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            sa7qfgf.GU39Hcg.TPlO3 tPlO3 = (sa7qfgf.GU39Hcg.TPlO3) i1KGSb0S;
            sa7qfgf.GU39Hcg.UvR31Td uvR31TdN84TFkA9 = i1KGSb0S.eszJ2B0a.n84TFkA9(tPlO3.mTWLV);
            if (uvR31TdN84TFkA9 == null) {
                fk0tr("Use reference '%s' not found", tPlO3.mTWLV);
                this.zDWsfFRp = (GU39Hcg) this.ivfTYNl.pop();
                return null;
            }
            if (!(uvR31TdN84TFkA9 instanceof sa7qfgf.GU39Hcg.I1KGSb0S)) {
                this.zDWsfFRp = (GU39Hcg) this.ivfTYNl.pop();
                return null;
            }
            pathDhljW = zlPyDfl((sa7qfgf.GU39Hcg.I1KGSb0S) uvR31TdN84TFkA9, false);
            if (pathDhljW == null) {
                return null;
            }
            if (tPlO3.oZ7qYn == null) {
                tPlO3.oZ7qYn = uTIfLNK0(pathDhljW);
            }
            Matrix matrix = tPlO3.yxejkub;
            if (matrix != null) {
                pathDhljW.transform(matrix);
            }
        } else if (i1KGSb0S instanceof sa7qfgf.GU39Hcg.Bv3FS) {
            sa7qfgf.GU39Hcg.Bv3FS bv3FS = (sa7qfgf.GU39Hcg.Bv3FS) i1KGSb0S;
            if (i1KGSb0S instanceof sa7qfgf.GU39Hcg.Jg4Z0Io9) {
                pathDhljW = new LNd998w(((sa7qfgf.GU39Hcg.Jg4Z0Io9) i1KGSb0S).yxejkub).osx7Pl0E();
                if (i1KGSb0S.oZ7qYn == null) {
                    i1KGSb0S.oZ7qYn = uTIfLNK0(pathDhljW);
                }
            } else if (i1KGSb0S instanceof sa7qfgf.GU39Hcg.PGzD6265) {
                pathDhljW = htsFy((sa7qfgf.GU39Hcg.PGzD6265) i1KGSb0S);
            } else if (i1KGSb0S instanceof sa7qfgf.GU39Hcg.LNd998w) {
                pathDhljW = kOOHmYh((sa7qfgf.GU39Hcg.LNd998w) i1KGSb0S);
            } else if (i1KGSb0S instanceof sa7qfgf.GU39Hcg.HicDZW) {
                pathDhljW = wZvYQ((sa7qfgf.GU39Hcg.HicDZW) i1KGSb0S);
            } else {
                pathDhljW = i1KGSb0S instanceof sa7qfgf.GU39Hcg.RkdvoZ ? oqgjooY((sa7qfgf.GU39Hcg.RkdvoZ) i1KGSb0S) : null;
            }
            if (pathDhljW == null) {
                return null;
            }
            if (bv3FS.oZ7qYn == null) {
                bv3FS.oZ7qYn = uTIfLNK0(pathDhljW);
            }
            Matrix matrix2 = bv3FS.uYRSwDm;
            if (matrix2 != null) {
                pathDhljW.transform(matrix2);
            }
            pathDhljW.setFillType(fIz14cTt());
        } else {
            if (!(i1KGSb0S instanceof sa7qfgf.GU39Hcg.ZTkvew3)) {
                fk0tr("Invalid %s element found in clipPath definition", i1KGSb0S.uYRSwDm());
                return null;
            }
            sa7qfgf.GU39Hcg.ZTkvew3 zTkvew3 = (sa7qfgf.GU39Hcg.ZTkvew3) i1KGSb0S;
            pathDhljW = dhljW(zTkvew3);
            if (pathDhljW == null) {
                return null;
            }
            Matrix matrix3 = zTkvew3.rtsRj;
            if (matrix3 != null) {
                pathDhljW.transform(matrix3);
            }
            pathDhljW.setFillType(fIz14cTt());
        }
        if (this.zDWsfFRp.eszJ2B0a.vzUOf != null && (pathZPJpxWz = zPJpxWz(i1KGSb0S, i1KGSb0S.oZ7qYn)) != null) {
            pathDhljW.op(pathZPJpxWz, Path.Op.INTERSECT);
        }
        this.zDWsfFRp = (GU39Hcg) this.ivfTYNl.pop();
        return pathDhljW;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI extends JQAVH {
        public float aXYSYCVY;

        public Lx1jI() {
            super(HicDZW.this, null);
            this.aXYSYCVY = 0.0f;
        }

        @Override // sa7qfgf.HicDZW.JQAVH
        public void aXYSYCVY(String str) {
            this.aXYSYCVY += HicDZW.this.zDWsfFRp.zDWsfFRp.measureText(str);
        }

        public /* synthetic */ Lx1jI(HicDZW hicDZW, MY3jR mY3jR) {
            this();
        }
    }

    public static synchronized void gOqrBax() {
        HashSet hashSet = new HashSet();
        rjljd6i = hashSet;
        hashSet.add("Structure");
        rjljd6i.add("BasicStructure");
        rjljd6i.add("ConditionalProcessing");
        rjljd6i.add(SFConstants.IMAGE);
        rjljd6i.add("Style");
        rjljd6i.add("ViewportAttribute");
        rjljd6i.add("Shape");
        rjljd6i.add("BasicText");
        rjljd6i.add(cGjUweLtXwkulA.lhsUkLhT);
        rjljd6i.add("BasicPaintAttribute");
        rjljd6i.add("OpacityAttribute");
        rjljd6i.add("BasicGraphicsAttribute");
        rjljd6i.add("Marker");
        rjljd6i.add("Gradient");
        rjljd6i.add("Pattern");
        rjljd6i.add("Clip");
        rjljd6i.add("BasicClip");
        rjljd6i.add("Mask");
        rjljd6i.add("View");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg {
        public boolean aXYSYCVY;
        public sa7qfgf.GU39Hcg.AAnYcst dUI84;
        public boolean eLbhX59K;
        public sa7qfgf.GU39Hcg.GMtmhHQ eszJ2B0a;
        public Paint ivfTYNl;
        public boolean oZ7qYn;
        public sa7qfgf.GU39Hcg.AAnYcst osx7Pl0E;
        public Paint zDWsfFRp;

        public GU39Hcg() {
            Paint paint = new Paint();
            this.zDWsfFRp = paint;
            paint.setFlags(193);
            this.zDWsfFRp.setHinting(0);
            this.zDWsfFRp.setStyle(Paint.Style.FILL);
            Paint paint2 = this.zDWsfFRp;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.ivfTYNl = paint3;
            paint3.setFlags(193);
            this.ivfTYNl.setHinting(0);
            this.ivfTYNl.setStyle(Paint.Style.STROKE);
            this.ivfTYNl.setTypeface(typeface);
            this.eszJ2B0a = sa7qfgf.GU39Hcg.GMtmhHQ.eszJ2B0a();
        }

        public GU39Hcg(GU39Hcg gU39Hcg) {
            this.aXYSYCVY = gU39Hcg.aXYSYCVY;
            this.eLbhX59K = gU39Hcg.eLbhX59K;
            this.zDWsfFRp = new Paint(gU39Hcg.zDWsfFRp);
            this.ivfTYNl = new Paint(gU39Hcg.ivfTYNl);
            sa7qfgf.GU39Hcg.AAnYcst aAnYcst = gU39Hcg.osx7Pl0E;
            if (aAnYcst != null) {
                this.osx7Pl0E = new sa7qfgf.GU39Hcg.AAnYcst(aAnYcst);
            }
            sa7qfgf.GU39Hcg.AAnYcst aAnYcst2 = gU39Hcg.dUI84;
            if (aAnYcst2 != null) {
                this.dUI84 = new sa7qfgf.GU39Hcg.AAnYcst(aAnYcst2);
            }
            this.oZ7qYn = gU39Hcg.oZ7qYn;
            try {
                this.eszJ2B0a = (sa7qfgf.GU39Hcg.GMtmhHQ) gU39Hcg.eszJ2B0a.clone();
            } catch (CloneNotSupportedException unused) {
                this.eszJ2B0a = sa7qfgf.GU39Hcg.GMtmhHQ.eszJ2B0a();
            }
        }
    }

    public static void eImdmIyv(String str, Object... objArr) {
    }
}
