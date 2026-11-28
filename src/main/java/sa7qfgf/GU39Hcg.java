package sa7qfgf;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.io.ConstantsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg {
    public static boolean dUI84 = true;
    public ZKBAd eszJ2B0a = null;
    public String aXYSYCVY = "";
    public String eLbhX59K = "";
    public float zDWsfFRp = 96.0f;
    public sa7qfgf.AAnYcst.NUIvmoc ivfTYNl = new sa7qfgf.AAnYcst.NUIvmoc();
    public Map osx7Pl0E = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AL02fFI extends Qq2TyU2J {
        @Override // sa7qfgf.GU39Hcg.Qq2TyU2J, sa7qfgf.GU39Hcg.RNKsLmd
        public void eszJ2B0a(UvR31Td uvR31Td) throws sa7qfgf.Lx1jI {
            if (uvR31Td instanceof ZQB7k) {
                this.rjljd6i.add(uvR31Td);
                return;
            }
            throw new sa7qfgf.Lx1jI("Text content elements cannot contain " + uvR31Td + " elements.");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface AXWzg4r {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AfGFIA extends I1KGSb0S implements EY5bX {
        public Set rjljd6i = null;
        public String zPJpxWz = null;
        public Set qLLw0g = null;
        public Set q1ORKN = null;
        public Set uTIfLNK0 = null;

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public String aXYSYCVY() {
            return this.zPJpxWz;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public Set dUI84() {
            return this.qLLw0g;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void eLbhX59K(Set set) {
            this.uTIfLNK0 = set;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void ivfTYNl(Set set) {
            this.qLLw0g = set;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void oZ7qYn(Set set) {
            this.rjljd6i = set;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public Set osx7Pl0E() {
            return this.q1ORKN;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void qLLw0g(String str) {
            this.zPJpxWz = str;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public Set rjljd6i() {
            return this.rjljd6i;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public Set uTIfLNK0() {
            return this.uTIfLNK0;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void zPJpxWz(Set set) {
            this.q1ORKN = set;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class B7egvu extends UvR31Td implements ZQB7k {
        public String eLbhX59K;
        public DrXCNOo9 zDWsfFRp;

        public B7egvu(String str) {
            this.eLbhX59K = str;
        }

        public String toString() {
            return "TextChild: '" + this.eLbhX59K + "'";
        }

        @Override // sa7qfgf.GU39Hcg.ZQB7k
        public DrXCNOo9 zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class BgOcqi extends VVpVRy {
        @Override // sa7qfgf.GU39Hcg.VVpVRy, sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "switch";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class Bv3FS extends AfGFIA implements SFMiYa {
        public Matrix uYRSwDm;

        @Override // sa7qfgf.GU39Hcg.SFMiYa
        public void q1ORKN(Matrix matrix) {
            this.uYRSwDm = matrix;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class CWlPQz9u extends QLaNltKD {
        public AAnYcst mTWLV;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Db8eU7XV {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface DrXCNOo9 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class ECK8f extends ZnYtB8l implements ZQB7k {
        public DrXCNOo9 rtsRj;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "tspan";
        }

        public void yxejkub(DrXCNOo9 drXCNOo9) {
            this.rtsRj = drXCNOo9;
        }

        @Override // sa7qfgf.GU39Hcg.ZQB7k
        public DrXCNOo9 zDWsfFRp() {
            return this.rtsRj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface EY5bX {
        String aXYSYCVY();

        Set dUI84();

        void eLbhX59K(Set set);

        void ivfTYNl(Set set);

        void oZ7qYn(Set set);

        Set osx7Pl0E();

        void qLLw0g(String str);

        Set rjljd6i();

        Set uTIfLNK0();

        void zPJpxWz(Set set);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class FsJiNjAN extends CWlPQz9u implements AXWzg4r {
        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "symbol";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GMtmhHQ implements Cloneable {
        public RFQ3AA8 aunfN;
        public Float bBHqyf;
        public String c7YX1WU9;
        public List cOkM2;
        public VI3TfJlk ca3iT;
        public LNd998w dNE3s;
        public Boolean egwiL;
        public Float fdmP9GD;
        public O0DWnU gWHlGdCk;
        public MY3jR gmzPK;
        public Boolean gzG2nSGx;
        public O0DWnU hPPIn;
        public Float i2VlO;
        public O0DWnU iAc5tE;
        public Boolean jac3rpKK;
        public Float jjhZYMmG;
        public EnumC2233GU39Hcg kEFka3;
        public N1vNRFSd kTQyJgB;
        public AAnYcst lw3QOa;
        public String lxTJQA;
        public Float mmRtg;
        public XbU7b nhkrxQ;
        public long njNibPNp = 0;
        public RFQ3AA8 pz7TsV;
        public W7Cnq5 qLTwSRg;
        public String rNBr2J6;
        public VI3TfJlk sRtu3PUY;
        public Float tEbMphw;
        public MY3jR tsE7SX;
        public String unpHX;
        public O0DWnU vo5p9AUA;
        public VI3TfJlk vskcqLTQ;
        public String vzUOf;
        public HicDZW xDFeab8G;
        public O0DWnU xINpNt2d;
        public XbU7b xnFvJEz;
        public Integer ytgMq;
        public Float zYD7SXW6;
        public VI3TfJlk[] zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public enum AAnYcst {
            Normal,
            Italic,
            Oblique
        }

        /* JADX INFO: renamed from: sa7qfgf.GU39Hcg$GMtmhHQ$GU39Hcg, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public enum EnumC2233GU39Hcg {
            LTR,
            RTL
        }

        /* JADX INFO: compiled from: Obfuscated */
        public enum HicDZW {
            None,
            NonScalingStroke
        }

        /* JADX INFO: compiled from: Obfuscated */
        public enum LNd998w {
            Miter,
            Round,
            Bevel
        }

        /* JADX INFO: compiled from: Obfuscated */
        public enum MY3jR {
            NonZero,
            EvenOdd
        }

        /* JADX INFO: compiled from: Obfuscated */
        public enum N1vNRFSd {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        /* JADX INFO: compiled from: Obfuscated */
        public enum RFQ3AA8 {
            Butt,
            Round,
            Square
        }

        /* JADX INFO: compiled from: Obfuscated */
        public enum W7Cnq5 {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        /* JADX INFO: compiled from: Obfuscated */
        public enum XbU7b {
            Start,
            Middle,
            End
        }

        public static GMtmhHQ eszJ2B0a() {
            GMtmhHQ gMtmhHQ = new GMtmhHQ();
            gMtmhHQ.njNibPNp = -1L;
            XbU7b xbU7b = XbU7b.vo5p9AUA;
            gMtmhHQ.vo5p9AUA = xbU7b;
            MY3jR mY3jR = MY3jR.NonZero;
            gMtmhHQ.gmzPK = mY3jR;
            Float fValueOf = Float.valueOf(1.0f);
            gMtmhHQ.zYD7SXW6 = fValueOf;
            gMtmhHQ.xINpNt2d = null;
            gMtmhHQ.fdmP9GD = fValueOf;
            gMtmhHQ.vskcqLTQ = new VI3TfJlk(1.0f);
            gMtmhHQ.pz7TsV = RFQ3AA8.Butt;
            gMtmhHQ.dNE3s = LNd998w.Miter;
            gMtmhHQ.i2VlO = Float.valueOf(4.0f);
            gMtmhHQ.zigsCJW = null;
            gMtmhHQ.ca3iT = new VI3TfJlk(0.0f);
            gMtmhHQ.bBHqyf = fValueOf;
            gMtmhHQ.xnFvJEz = xbU7b;
            gMtmhHQ.cOkM2 = null;
            gMtmhHQ.sRtu3PUY = new VI3TfJlk(12.0f, Db8eU7XV.pt);
            gMtmhHQ.ytgMq = 400;
            gMtmhHQ.lw3QOa = AAnYcst.Normal;
            gMtmhHQ.qLTwSRg = W7Cnq5.None;
            gMtmhHQ.kEFka3 = EnumC2233GU39Hcg.LTR;
            gMtmhHQ.nhkrxQ = XbU7b.Start;
            Boolean bool = Boolean.TRUE;
            gMtmhHQ.gzG2nSGx = bool;
            gMtmhHQ.aunfN = null;
            gMtmhHQ.lxTJQA = null;
            gMtmhHQ.c7YX1WU9 = null;
            gMtmhHQ.unpHX = null;
            gMtmhHQ.jac3rpKK = bool;
            gMtmhHQ.egwiL = bool;
            gMtmhHQ.hPPIn = xbU7b;
            gMtmhHQ.tEbMphw = fValueOf;
            gMtmhHQ.vzUOf = null;
            gMtmhHQ.tsE7SX = mY3jR;
            gMtmhHQ.rNBr2J6 = null;
            gMtmhHQ.gWHlGdCk = null;
            gMtmhHQ.mmRtg = fValueOf;
            gMtmhHQ.iAc5tE = null;
            gMtmhHQ.jjhZYMmG = fValueOf;
            gMtmhHQ.xDFeab8G = HicDZW.None;
            gMtmhHQ.kTQyJgB = N1vNRFSd.auto;
            return gMtmhHQ;
        }

        public void aXYSYCVY(boolean z10) {
            Boolean bool = Boolean.TRUE;
            this.jac3rpKK = bool;
            if (!z10) {
                bool = Boolean.FALSE;
            }
            this.gzG2nSGx = bool;
            this.aunfN = null;
            this.vzUOf = null;
            this.bBHqyf = Float.valueOf(1.0f);
            this.hPPIn = XbU7b.vo5p9AUA;
            this.tEbMphw = Float.valueOf(1.0f);
            this.rNBr2J6 = null;
            this.gWHlGdCk = null;
            this.mmRtg = Float.valueOf(1.0f);
            this.iAc5tE = null;
            this.jjhZYMmG = Float.valueOf(1.0f);
            this.xDFeab8G = HicDZW.None;
        }

        public Object clone() {
            GMtmhHQ gMtmhHQ = (GMtmhHQ) super.clone();
            VI3TfJlk[] vI3TfJlkArr = this.zigsCJW;
            if (vI3TfJlkArr != null) {
                gMtmhHQ.zigsCJW = (VI3TfJlk[]) vI3TfJlkArr.clone();
            }
            return gMtmhHQ;
        }
    }

    /* JADX INFO: renamed from: sa7qfgf.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2234GU39Hcg extends VVpVRy implements AXWzg4r {
        @Override // sa7qfgf.GU39Hcg.VVpVRy, sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "defs";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Gyx10a extends Bv3FS {
        public VI3TfJlk jAM6dcNA;
        public VI3TfJlk mTWLV;
        public VI3TfJlk rJCQt16;
        public VI3TfJlk yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "line";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface H8UuVVi {
        void aXYSYCVY(float f10, float f11);

        void close();

        void eLbhX59K(float f10, float f11, float f12, float f13, float f14, float f15);

        void eszJ2B0a(float f10, float f11);

        void ivfTYNl(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14);

        void zDWsfFRp(float f10, float f11, float f12, float f13);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends Bv3FS {
        public VI3TfJlk jAM6dcNA;
        public VI3TfJlk mTWLV;
        public VI3TfJlk rJCQt16;
        public VI3TfJlk yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "ellipse";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class I1KGSb0S extends UjGBKKw {
        public AAnYcst oZ7qYn = null;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class IMpOqqn extends RkdvoZ {
        @Override // sa7qfgf.GU39Hcg.RkdvoZ, sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "polygon";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class JQAVH extends UjGBKKw implements RNKsLmd {
        public List oZ7qYn = new ArrayList();
        public String q1ORKN;
        public Lx1jI qLLw0g;
        public Boolean rjljd6i;
        public Matrix zPJpxWz;

        @Override // sa7qfgf.GU39Hcg.RNKsLmd
        public void eszJ2B0a(UvR31Td uvR31Td) throws sa7qfgf.Lx1jI {
            if (uvR31Td instanceof ItX6BnZf) {
                this.oZ7qYn.add(uvR31Td);
                return;
            }
            throw new sa7qfgf.Lx1jI("Gradient elements cannot contain " + uvR31Td + " elements.");
        }

        @Override // sa7qfgf.GU39Hcg.RNKsLmd
        public List getChildren() {
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Jg4Z0Io9 extends Bv3FS {
        public Float mTWLV;
        public XR9Xco yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "path";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JmXmcSi extends O0DWnU {
        public String njNibPNp;
        public O0DWnU vo5p9AUA;

        public JmXmcSi(String str, O0DWnU o0DWnU) {
            this.njNibPNp = str;
            this.vo5p9AUA = o0DWnU;
        }

        public String toString() {
            return this.njNibPNp + " " + this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Kuh1mAB7 extends AL02fFI implements ZQB7k {
        public DrXCNOo9 mTWLV;
        public String yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "tref";
        }

        public void yxejkub(DrXCNOo9 drXCNOo9) {
            this.mTWLV = drXCNOo9;
        }

        @Override // sa7qfgf.GU39Hcg.ZQB7k
        public DrXCNOo9 zDWsfFRp() {
            return this.mTWLV;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends Bv3FS {
        public VI3TfJlk mTWLV;
        public VI3TfJlk rJCQt16;
        public VI3TfJlk yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return p497q7.SFMiYa.KEY_CIRCLE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LksRT6 extends CWlPQz9u implements AXWzg4r {
        public VI3TfJlk bsO5Vo;
        public String c1pvtY;
        public Boolean jAM6dcNA;
        public VI3TfJlk n84TFkA9;
        public VI3TfJlk oyaOvpOs;
        public Boolean rJCQt16;
        public Matrix rtsRj;
        public VI3TfJlk sMxPLer;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "pattern";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Lx1jI {
        pad,
        reflect,
        repeat
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Db8eU7XV.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Db8eU7XV.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Db8eU7XV.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Db8eU7XV.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Db8eU7XV.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[Db8eU7XV.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[Db8eU7XV.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[Db8eU7XV.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[Db8eU7XV.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[Db8eU7XV.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends VVpVRy implements AXWzg4r {
        public Boolean mTWLV;

        @Override // sa7qfgf.GU39Hcg.VVpVRy, sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "clipPath";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class NUIvmoc extends CWlPQz9u implements AXWzg4r {
        public Float bsO5Vo;
        public VI3TfJlk jAM6dcNA;
        public VI3TfJlk n84TFkA9;
        public VI3TfJlk oyaOvpOs;
        public boolean rJCQt16;
        public VI3TfJlk rtsRj;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "marker";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class O0DWnU implements Cloneable {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class O5Z56VT6 extends Qq2TyU2J implements AXWzg4r {
        public VI3TfJlk jAM6dcNA;
        public Boolean mTWLV;
        public VI3TfJlk oyaOvpOs;
        public VI3TfJlk rJCQt16;
        public VI3TfJlk rtsRj;
        public Boolean yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "mask";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class PGzD6265 extends Bv3FS {
        public VI3TfJlk jAM6dcNA;
        public VI3TfJlk mTWLV;
        public VI3TfJlk oyaOvpOs;
        public VI3TfJlk rJCQt16;
        public VI3TfJlk rtsRj;
        public VI3TfJlk yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "rect";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Q5YIo extends CWlPQz9u implements AXWzg4r {
        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return SFConstants.VIEW;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class QChIE25g extends JQAVH {
        public VI3TfJlk mTWLV;
        public VI3TfJlk uTIfLNK0;
        public VI3TfJlk uYRSwDm;
        public VI3TfJlk yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "linearGradient";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class QLaNltKD extends Qq2TyU2J {
        public sa7qfgf.N1vNRFSd yxejkub = null;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class Qq2TyU2J extends I1KGSb0S implements RNKsLmd, EY5bX {
        public List rjljd6i = new ArrayList();
        public Set zPJpxWz = null;
        public String qLLw0g = null;
        public Set q1ORKN = null;
        public Set uTIfLNK0 = null;
        public Set uYRSwDm = null;

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public String aXYSYCVY() {
            return this.qLLw0g;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public Set dUI84() {
            return null;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void eLbhX59K(Set set) {
            this.uYRSwDm = set;
        }

        public void eszJ2B0a(UvR31Td uvR31Td) {
            this.rjljd6i.add(uvR31Td);
        }

        @Override // sa7qfgf.GU39Hcg.RNKsLmd
        public List getChildren() {
            return this.rjljd6i;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void ivfTYNl(Set set) {
            this.q1ORKN = set;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void oZ7qYn(Set set) {
            this.zPJpxWz = set;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public Set osx7Pl0E() {
            return this.uTIfLNK0;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void qLLw0g(String str) {
            this.qLLw0g = str;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public Set rjljd6i() {
            return this.zPJpxWz;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public Set uTIfLNK0() {
            return this.uYRSwDm;
        }

        @Override // sa7qfgf.GU39Hcg.EY5bX
        public void zPJpxWz(Set set) {
            this.uTIfLNK0 = set;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public VI3TfJlk aXYSYCVY;
        public VI3TfJlk eLbhX59K;
        public VI3TfJlk eszJ2B0a;
        public VI3TfJlk zDWsfFRp;

        public RFQ3AA8(VI3TfJlk vI3TfJlk, VI3TfJlk vI3TfJlk2, VI3TfJlk vI3TfJlk3, VI3TfJlk vI3TfJlk4) {
            this.eszJ2B0a = vI3TfJlk;
            this.aXYSYCVY = vI3TfJlk2;
            this.eLbhX59K = vI3TfJlk3;
            this.zDWsfFRp = vI3TfJlk4;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RNKsLmd {
        void eszJ2B0a(UvR31Td uvR31Td);

        List getChildren();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RkdvoZ extends Bv3FS {
        public float[] yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "polyline";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface SFMiYa {
        void q1ORKN(Matrix matrix);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class TPlO3 extends VVpVRy {
        public VI3TfJlk jAM6dcNA;
        public String mTWLV;
        public VI3TfJlk oyaOvpOs;
        public VI3TfJlk rJCQt16;
        public VI3TfJlk rtsRj;

        @Override // sa7qfgf.GU39Hcg.VVpVRy, sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "use";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class U080F extends QLaNltKD implements SFMiYa {
        public VI3TfJlk jAM6dcNA;
        public String mTWLV;
        public Matrix n84TFkA9;
        public VI3TfJlk oyaOvpOs;
        public VI3TfJlk rJCQt16;
        public VI3TfJlk rtsRj;

        @Override // sa7qfgf.GU39Hcg.SFMiYa
        public void q1ORKN(Matrix matrix) {
            this.n84TFkA9 = matrix;
        }

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "image";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class UjGBKKw extends UvR31Td {
        public String eLbhX59K = null;
        public Boolean zDWsfFRp = null;
        public GMtmhHQ ivfTYNl = null;
        public GMtmhHQ osx7Pl0E = null;
        public List dUI84 = null;

        public String toString() {
            return uYRSwDm();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class UvR31Td {
        public RNKsLmd aXYSYCVY;
        public GU39Hcg eszJ2B0a;

        public abstract String uYRSwDm();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy extends Qq2TyU2J implements SFMiYa {
        public Matrix yxejkub;

        @Override // sa7qfgf.GU39Hcg.SFMiYa
        public void q1ORKN(Matrix matrix) {
            this.yxejkub = matrix;
        }

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "group";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VX4rr extends AL02fFI implements ZQB7k {
        public VI3TfJlk mTWLV;
        public DrXCNOo9 rJCQt16;
        public String yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "textPath";
        }

        public void yxejkub(DrXCNOo9 drXCNOo9) {
            this.rJCQt16 = drXCNOo9;
        }

        @Override // sa7qfgf.GU39Hcg.ZQB7k
        public DrXCNOo9 zDWsfFRp() {
            return this.rJCQt16;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends O0DWnU {
        public static W7Cnq5 njNibPNp = new W7Cnq5();

        public static W7Cnq5 eszJ2B0a() {
            return njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XR9Xco implements H8UuVVi {
        public int aXYSYCVY = 0;
        public int zDWsfFRp = 0;
        public byte[] eszJ2B0a = new byte[8];
        public float[] eLbhX59K = new float[16];

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void aXYSYCVY(float f10, float f11) {
            osx7Pl0E((byte) 1);
            dUI84(2);
            float[] fArr = this.eLbhX59K;
            int i10 = this.zDWsfFRp;
            int i11 = i10 + 1;
            this.zDWsfFRp = i11;
            fArr[i10] = f10;
            this.zDWsfFRp = i10 + 2;
            fArr[i11] = f11;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void close() {
            osx7Pl0E((byte) 8);
        }

        public final void dUI84(int i10) {
            float[] fArr = this.eLbhX59K;
            if (fArr.length < this.zDWsfFRp + i10) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.eLbhX59K = fArr2;
            }
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void eLbhX59K(float f10, float f11, float f12, float f13, float f14, float f15) {
            osx7Pl0E((byte) 2);
            dUI84(6);
            float[] fArr = this.eLbhX59K;
            int i10 = this.zDWsfFRp;
            int i11 = i10 + 1;
            this.zDWsfFRp = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.zDWsfFRp = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.zDWsfFRp = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.zDWsfFRp = i14;
            fArr[i13] = f13;
            int i15 = i10 + 5;
            this.zDWsfFRp = i15;
            fArr[i14] = f14;
            this.zDWsfFRp = i10 + 6;
            fArr[i15] = f15;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void eszJ2B0a(float f10, float f11) {
            osx7Pl0E((byte) 0);
            dUI84(2);
            float[] fArr = this.eLbhX59K;
            int i10 = this.zDWsfFRp;
            int i11 = i10 + 1;
            this.zDWsfFRp = i11;
            fArr[i10] = f10;
            this.zDWsfFRp = i10 + 2;
            fArr[i11] = f11;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void ivfTYNl(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            osx7Pl0E((byte) ((z10 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
            dUI84(5);
            float[] fArr = this.eLbhX59K;
            int i10 = this.zDWsfFRp;
            int i11 = i10 + 1;
            this.zDWsfFRp = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.zDWsfFRp = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.zDWsfFRp = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.zDWsfFRp = i14;
            fArr[i13] = f13;
            this.zDWsfFRp = i10 + 5;
            fArr[i14] = f14;
        }

        public void oZ7qYn(H8UuVVi h8UuVVi) {
            int i10 = 0;
            for (int i11 = 0; i11 < this.aXYSYCVY; i11++) {
                byte b10 = this.eszJ2B0a[i11];
                if (b10 == 0) {
                    float[] fArr = this.eLbhX59K;
                    int i12 = i10 + 1;
                    float f10 = fArr[i10];
                    i10 += 2;
                    h8UuVVi.eszJ2B0a(f10, fArr[i12]);
                } else if (b10 == 1) {
                    float[] fArr2 = this.eLbhX59K;
                    int i13 = i10 + 1;
                    float f11 = fArr2[i10];
                    i10 += 2;
                    h8UuVVi.aXYSYCVY(f11, fArr2[i13]);
                } else if (b10 == 2) {
                    float[] fArr3 = this.eLbhX59K;
                    h8UuVVi.eLbhX59K(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3], fArr3[i10 + 4], fArr3[i10 + 5]);
                    i10 += 6;
                } else if (b10 == 3) {
                    float[] fArr4 = this.eLbhX59K;
                    float f12 = fArr4[i10];
                    float f13 = fArr4[i10 + 1];
                    int i14 = i10 + 3;
                    float f14 = fArr4[i10 + 2];
                    i10 += 4;
                    h8UuVVi.zDWsfFRp(f12, f13, f14, fArr4[i14]);
                } else if (b10 != 8) {
                    boolean z10 = (b10 & 2) != 0;
                    boolean z11 = (b10 & 1) != 0;
                    float[] fArr5 = this.eLbhX59K;
                    h8UuVVi.ivfTYNl(fArr5[i10], fArr5[i10 + 1], fArr5[i10 + 2], z10, z11, fArr5[i10 + 3], fArr5[i10 + 4]);
                    i10 += 5;
                } else {
                    h8UuVVi.close();
                }
            }
        }

        public final void osx7Pl0E(byte b10) {
            int i10 = this.aXYSYCVY;
            byte[] bArr = this.eszJ2B0a;
            if (i10 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.eszJ2B0a = bArr2;
            }
            byte[] bArr3 = this.eszJ2B0a;
            int i11 = this.aXYSYCVY;
            this.aXYSYCVY = i11 + 1;
            bArr3[i11] = b10;
        }

        public boolean rjljd6i() {
            return this.aXYSYCVY == 0;
        }

        @Override // sa7qfgf.GU39Hcg.H8UuVVi
        public void zDWsfFRp(float f10, float f11, float f12, float f13) {
            osx7Pl0E((byte) 3);
            dUI84(4);
            float[] fArr = this.eLbhX59K;
            int i10 = this.zDWsfFRp;
            int i11 = i10 + 1;
            this.zDWsfFRp = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.zDWsfFRp = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.zDWsfFRp = i13;
            fArr[i12] = f12;
            this.zDWsfFRp = i10 + 4;
            fArr[i13] = f13;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends O0DWnU {
        public int njNibPNp;
        public static final XbU7b vo5p9AUA = new XbU7b(p497q7.SFMiYa.QR_KEY_BLACK);
        public static final XbU7b gmzPK = new XbU7b(0);

        public XbU7b(int i10) {
            this.njNibPNp = i10;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.njNibPNp));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class YcaGN extends JQAVH {
        public VI3TfJlk mTWLV;
        public VI3TfJlk rJCQt16;
        public VI3TfJlk uTIfLNK0;
        public VI3TfJlk uYRSwDm;
        public VI3TfJlk yxejkub;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "radialGradient";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class ZKBAd extends CWlPQz9u {
        public VI3TfJlk jAM6dcNA;
        public String n84TFkA9;
        public VI3TfJlk oyaOvpOs;
        public VI3TfJlk rJCQt16;
        public VI3TfJlk rtsRj;

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "svg";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface ZQB7k {
        DrXCNOo9 zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class ZTkvew3 extends ZnYtB8l implements DrXCNOo9, SFMiYa {
        public Matrix rtsRj;

        @Override // sa7qfgf.GU39Hcg.SFMiYa
        public void q1ORKN(Matrix matrix) {
            this.rtsRj = matrix;
        }

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "text";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class ZnYtB8l extends AL02fFI {
        public List jAM6dcNA;
        public List mTWLV;
        public List rJCQt16;
        public List yxejkub;
    }

    public static GU39Hcg q1ORKN(InputStream inputStream) {
        return new sa7qfgf.Bv3FS().mK94T(inputStream, dUI84);
    }

    public static sa7qfgf.JQAVH qLLw0g() {
        return null;
    }

    public static GU39Hcg uTIfLNK0(Context context, int i10) {
        return uYRSwDm(context.getResources(), i10);
    }

    public static GU39Hcg uYRSwDm(Resources resources, int i10) {
        sa7qfgf.Bv3FS bv3FS = new sa7qfgf.Bv3FS();
        InputStream inputStreamOpenRawResource = resources.openRawResource(i10);
        try {
            return bv3FS.mK94T(inputStreamOpenRawResource, dUI84);
        } finally {
            try {
                inputStreamOpenRawResource.close();
            } catch (IOException unused) {
            }
        }
    }

    public static GU39Hcg yxejkub(String str) {
        return new sa7qfgf.Bv3FS().mK94T(new ByteArrayInputStream(str.getBytes()), dUI84);
    }

    public void aXYSYCVY() {
        this.ivfTYNl.ivfTYNl(sa7qfgf.AAnYcst.JmXmcSi.RenderOptions);
    }

    public void bsO5Vo(String str) {
        this.eLbhX59K = str;
    }

    public void c1pvtY(float f10, float f11, float f12, float f13) {
        ZKBAd zKBAd = this.eszJ2B0a;
        if (zKBAd == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        zKBAd.mTWLV = new AAnYcst(f10, f11, f12, f13);
    }

    public RectF dUI84() {
        ZKBAd zKBAd = this.eszJ2B0a;
        if (zKBAd == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        AAnYcst aAnYcst = zKBAd.mTWLV;
        if (aAnYcst == null) {
            return null;
        }
        return aAnYcst.zDWsfFRp();
    }

    public void eImdmIyv(String str) {
        ZKBAd zKBAd = this.eszJ2B0a;
        if (zKBAd == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        zKBAd.rtsRj = sa7qfgf.Bv3FS.yRhi0ouT(str);
    }

    public final String eLbhX59K(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", "").replace("\\A", "\n");
    }

    public void eTQUrp(String str) {
        this.aXYSYCVY = str;
    }

    public void eszJ2B0a(sa7qfgf.AAnYcst.NUIvmoc nUIvmoc) {
        this.ivfTYNl.aXYSYCVY(nUIvmoc);
    }

    public final AAnYcst ivfTYNl(float f10) {
        Db8eU7XV db8eU7XV;
        Db8eU7XV db8eU7XV2;
        Db8eU7XV db8eU7XV3;
        Db8eU7XV db8eU7XV4;
        float fAXYSYCVY;
        Db8eU7XV db8eU7XV5;
        ZKBAd zKBAd = this.eszJ2B0a;
        VI3TfJlk vI3TfJlk = zKBAd.rtsRj;
        VI3TfJlk vI3TfJlk2 = zKBAd.oyaOvpOs;
        if (vI3TfJlk == null || vI3TfJlk.rjljd6i() || (db8eU7XV = vI3TfJlk.vo5p9AUA) == (db8eU7XV2 = Db8eU7XV.percent) || db8eU7XV == (db8eU7XV3 = Db8eU7XV.em) || db8eU7XV == (db8eU7XV4 = Db8eU7XV.ex)) {
            return new AAnYcst(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fAXYSYCVY2 = vI3TfJlk.aXYSYCVY(f10);
        if (vI3TfJlk2 == null) {
            AAnYcst aAnYcst = this.eszJ2B0a.mTWLV;
            fAXYSYCVY = aAnYcst != null ? (aAnYcst.zDWsfFRp * fAXYSYCVY2) / aAnYcst.eLbhX59K : fAXYSYCVY2;
        } else {
            if (vI3TfJlk2.rjljd6i() || (db8eU7XV5 = vI3TfJlk2.vo5p9AUA) == db8eU7XV2 || db8eU7XV5 == db8eU7XV3 || db8eU7XV5 == db8eU7XV4) {
                return new AAnYcst(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fAXYSYCVY = vI3TfJlk2.aXYSYCVY(f10);
        }
        return new AAnYcst(0.0f, 0.0f, fAXYSYCVY2, fAXYSYCVY);
    }

    public void jAM6dcNA(Canvas canvas, sa7qfgf.W7Cnq5 w7Cnq5) {
        if (w7Cnq5 == null) {
            w7Cnq5 = new sa7qfgf.W7Cnq5();
        }
        if (!w7Cnq5.dUI84()) {
            w7Cnq5.oZ7qYn(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new sa7qfgf.HicDZW(canvas, this.zDWsfFRp).jwHWK(this, w7Cnq5);
    }

    public void mK94T(ZKBAd zKBAd) {
        this.eszJ2B0a = zKBAd;
    }

    public ZKBAd mTWLV() {
        return this.eszJ2B0a;
    }

    public UvR31Td n84TFkA9(String str) {
        if (str == null) {
            return null;
        }
        String strELbhX59K = eLbhX59K(str);
        if (strELbhX59K.length() <= 1 || !strELbhX59K.startsWith("#")) {
            return null;
        }
        return rjljd6i(strELbhX59K.substring(1));
    }

    public float oZ7qYn() {
        if (this.eszJ2B0a != null) {
            return ivfTYNl(this.zDWsfFRp).eLbhX59K;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public float osx7Pl0E() {
        if (this.eszJ2B0a != null) {
            return ivfTYNl(this.zDWsfFRp).zDWsfFRp;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public Picture oyaOvpOs(sa7qfgf.W7Cnq5 w7Cnq5) {
        VI3TfJlk vI3TfJlk;
        AAnYcst aAnYcst = (w7Cnq5 == null || !w7Cnq5.osx7Pl0E()) ? this.eszJ2B0a.mTWLV : w7Cnq5.zDWsfFRp;
        if (w7Cnq5 != null && w7Cnq5.dUI84()) {
            return rtsRj((int) Math.ceil(w7Cnq5.osx7Pl0E.aXYSYCVY()), (int) Math.ceil(w7Cnq5.osx7Pl0E.eLbhX59K()), w7Cnq5);
        }
        ZKBAd zKBAd = this.eszJ2B0a;
        VI3TfJlk vI3TfJlk2 = zKBAd.rtsRj;
        if (vI3TfJlk2 != null) {
            Db8eU7XV db8eU7XV = vI3TfJlk2.vo5p9AUA;
            Db8eU7XV db8eU7XV2 = Db8eU7XV.percent;
            if (db8eU7XV != db8eU7XV2 && (vI3TfJlk = zKBAd.oyaOvpOs) != null && vI3TfJlk.vo5p9AUA != db8eU7XV2) {
                return rtsRj((int) Math.ceil(vI3TfJlk2.aXYSYCVY(this.zDWsfFRp)), (int) Math.ceil(this.eszJ2B0a.oyaOvpOs.aXYSYCVY(this.zDWsfFRp)), w7Cnq5);
            }
        }
        if (vI3TfJlk2 != null && aAnYcst != null) {
            float fAXYSYCVY = vI3TfJlk2.aXYSYCVY(this.zDWsfFRp);
            return rtsRj((int) Math.ceil(fAXYSYCVY), (int) Math.ceil((aAnYcst.zDWsfFRp * fAXYSYCVY) / aAnYcst.eLbhX59K), w7Cnq5);
        }
        VI3TfJlk vI3TfJlk3 = zKBAd.oyaOvpOs;
        if (vI3TfJlk3 == null || aAnYcst == null) {
            return rtsRj(ConstantsKt.MINIMUM_BLOCK_SIZE, ConstantsKt.MINIMUM_BLOCK_SIZE, w7Cnq5);
        }
        float fAXYSYCVY2 = vI3TfJlk3.aXYSYCVY(this.zDWsfFRp);
        return rtsRj((int) Math.ceil((aAnYcst.eLbhX59K * fAXYSYCVY2) / aAnYcst.zDWsfFRp), (int) Math.ceil(fAXYSYCVY2), w7Cnq5);
    }

    public boolean rJCQt16() {
        return !this.ivfTYNl.zDWsfFRp();
    }

    public UjGBKKw rjljd6i(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.eszJ2B0a.eLbhX59K)) {
            return this.eszJ2B0a;
        }
        if (this.osx7Pl0E.containsKey(str)) {
            return (UjGBKKw) this.osx7Pl0E.get(str);
        }
        UjGBKKw ujGBKKwZPJpxWz = zPJpxWz(this.eszJ2B0a, str);
        this.osx7Pl0E.put(str, ujGBKKwZPJpxWz);
        return ujGBKKwZPJpxWz;
    }

    public Picture rtsRj(int i10, int i11, sa7qfgf.W7Cnq5 w7Cnq5) {
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i10, i11);
        if (w7Cnq5 == null || w7Cnq5.osx7Pl0E == null) {
            w7Cnq5 = w7Cnq5 == null ? new sa7qfgf.W7Cnq5() : new sa7qfgf.W7Cnq5(w7Cnq5);
            w7Cnq5.oZ7qYn(0.0f, 0.0f, i10, i11);
        }
        new sa7qfgf.HicDZW(canvasBeginRecording, this.zDWsfFRp).jwHWK(this, w7Cnq5);
        picture.endRecording();
        return picture;
    }

    public void sMxPLer(String str) {
        ZKBAd zKBAd = this.eszJ2B0a;
        if (zKBAd == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        zKBAd.oyaOvpOs = sa7qfgf.Bv3FS.yRhi0ouT(str);
    }

    public List zDWsfFRp() {
        return this.ivfTYNl.eLbhX59K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final UjGBKKw zPJpxWz(RNKsLmd rNKsLmd, String str) {
        UjGBKKw ujGBKKwZPJpxWz;
        UjGBKKw ujGBKKw = (UjGBKKw) rNKsLmd;
        if (str.equals(ujGBKKw.eLbhX59K)) {
            return ujGBKKw;
        }
        for (Object obj : rNKsLmd.getChildren()) {
            if (obj instanceof UjGBKKw) {
                UjGBKKw ujGBKKw2 = (UjGBKKw) obj;
                if (str.equals(ujGBKKw2.eLbhX59K)) {
                    return ujGBKKw2;
                }
                if ((obj instanceof RNKsLmd) && (ujGBKKwZPJpxWz = zPJpxWz((RNKsLmd) obj, str)) != null) {
                    return ujGBKKwZPJpxWz;
                }
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VI3TfJlk implements Cloneable {
        public float njNibPNp;
        public Db8eU7XV vo5p9AUA;

        public VI3TfJlk(float f10, Db8eU7XV db8eU7XV) {
            this.njNibPNp = f10;
            this.vo5p9AUA = db8eU7XV;
        }

        public float aXYSYCVY(float f10) {
            int i10 = MY3jR.eszJ2B0a[this.vo5p9AUA.ordinal()];
            if (i10 == 1) {
                return this.njNibPNp;
            }
            switch (i10) {
                case 4:
                    return this.njNibPNp * f10;
                case 5:
                    return (this.njNibPNp * f10) / 2.54f;
                case 6:
                    return (this.njNibPNp * f10) / 25.4f;
                case 7:
                    return (this.njNibPNp * f10) / 72.0f;
                case 8:
                    return (this.njNibPNp * f10) / 6.0f;
                default:
                    return this.njNibPNp;
            }
        }

        public float eLbhX59K(sa7qfgf.HicDZW hicDZW) {
            if (this.vo5p9AUA != Db8eU7XV.percent) {
                return ivfTYNl(hicDZW);
            }
            AAnYcst aAnYcstRrOpSI = hicDZW.rrOpSI();
            if (aAnYcstRrOpSI == null) {
                return this.njNibPNp;
            }
            float f10 = aAnYcstRrOpSI.eLbhX59K;
            float f11 = aAnYcstRrOpSI.zDWsfFRp;
            if (f10 == f11) {
                return (this.njNibPNp * f10) / 100.0f;
            }
            return (this.njNibPNp * ((float) (Math.sqrt((f10 * f10) + (f11 * f11)) / 1.414213562373095d))) / 100.0f;
        }

        public float eszJ2B0a() {
            return this.njNibPNp;
        }

        public float ivfTYNl(sa7qfgf.HicDZW hicDZW) {
            switch (MY3jR.eszJ2B0a[this.vo5p9AUA.ordinal()]) {
                case 1:
                    return this.njNibPNp;
                case 2:
                    return this.njNibPNp * hicDZW.sVizei();
                case 3:
                    return this.njNibPNp * hicDZW.m7KrVcu();
                case 4:
                    return this.njNibPNp * hicDZW.hOK23P5();
                case 5:
                    return (this.njNibPNp * hicDZW.hOK23P5()) / 2.54f;
                case 6:
                    return (this.njNibPNp * hicDZW.hOK23P5()) / 25.4f;
                case 7:
                    return (this.njNibPNp * hicDZW.hOK23P5()) / 72.0f;
                case 8:
                    return (this.njNibPNp * hicDZW.hOK23P5()) / 6.0f;
                case 9:
                    AAnYcst aAnYcstRrOpSI = hicDZW.rrOpSI();
                    return aAnYcstRrOpSI == null ? this.njNibPNp : (this.njNibPNp * aAnYcstRrOpSI.eLbhX59K) / 100.0f;
                default:
                    return this.njNibPNp;
            }
        }

        public boolean oZ7qYn() {
            return this.njNibPNp < 0.0f;
        }

        public float osx7Pl0E(sa7qfgf.HicDZW hicDZW) {
            if (this.vo5p9AUA != Db8eU7XV.percent) {
                return ivfTYNl(hicDZW);
            }
            AAnYcst aAnYcstRrOpSI = hicDZW.rrOpSI();
            return aAnYcstRrOpSI == null ? this.njNibPNp : (this.njNibPNp * aAnYcstRrOpSI.zDWsfFRp) / 100.0f;
        }

        public boolean rjljd6i() {
            return this.njNibPNp == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.njNibPNp) + this.vo5p9AUA;
        }

        public float zDWsfFRp(sa7qfgf.HicDZW hicDZW, float f10) {
            return this.vo5p9AUA == Db8eU7XV.percent ? (this.njNibPNp * f10) / 100.0f : ivfTYNl(hicDZW);
        }

        public VI3TfJlk(float f10) {
            this.njNibPNp = f10;
            this.vo5p9AUA = Db8eU7XV.px;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public float aXYSYCVY;
        public float eLbhX59K;
        public float eszJ2B0a;
        public float zDWsfFRp;

        public AAnYcst(float f10, float f11, float f12, float f13) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = f12;
            this.zDWsfFRp = f13;
        }

        public static AAnYcst eszJ2B0a(float f10, float f11, float f12, float f13) {
            return new AAnYcst(f10, f11, f12 - f10, f13 - f11);
        }

        public float aXYSYCVY() {
            return this.eszJ2B0a + this.eLbhX59K;
        }

        public float eLbhX59K() {
            return this.aXYSYCVY + this.zDWsfFRp;
        }

        public void ivfTYNl(AAnYcst aAnYcst) {
            float f10 = aAnYcst.eszJ2B0a;
            if (f10 < this.eszJ2B0a) {
                this.eszJ2B0a = f10;
            }
            float f11 = aAnYcst.aXYSYCVY;
            if (f11 < this.aXYSYCVY) {
                this.aXYSYCVY = f11;
            }
            if (aAnYcst.aXYSYCVY() > aXYSYCVY()) {
                this.eLbhX59K = aAnYcst.aXYSYCVY() - this.eszJ2B0a;
            }
            if (aAnYcst.eLbhX59K() > eLbhX59K()) {
                this.zDWsfFRp = aAnYcst.eLbhX59K() - this.aXYSYCVY;
            }
        }

        public String toString() {
            return "[" + this.eszJ2B0a + " " + this.aXYSYCVY + " " + this.eLbhX59K + " " + this.zDWsfFRp + "]";
        }

        public RectF zDWsfFRp() {
            return new RectF(this.eszJ2B0a, this.aXYSYCVY, aXYSYCVY(), eLbhX59K());
        }

        public AAnYcst(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst.eszJ2B0a;
            this.aXYSYCVY = aAnYcst.aXYSYCVY;
            this.eLbhX59K = aAnYcst.eLbhX59K;
            this.zDWsfFRp = aAnYcst.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AliKj1I extends UjGBKKw implements RNKsLmd {
        @Override // sa7qfgf.GU39Hcg.RNKsLmd
        public List getChildren() {
            return Collections.EMPTY_LIST;
        }

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "solidColor";
        }

        @Override // sa7qfgf.GU39Hcg.RNKsLmd
        public void eszJ2B0a(UvR31Td uvR31Td) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class ItX6BnZf extends UjGBKKw implements RNKsLmd {
        public Float oZ7qYn;

        @Override // sa7qfgf.GU39Hcg.RNKsLmd
        public List getChildren() {
            return Collections.EMPTY_LIST;
        }

        @Override // sa7qfgf.GU39Hcg.UvR31Td
        public String uYRSwDm() {
            return "stop";
        }

        @Override // sa7qfgf.GU39Hcg.RNKsLmd
        public void eszJ2B0a(UvR31Td uvR31Td) {
        }
    }
}
