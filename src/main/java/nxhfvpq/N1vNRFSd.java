package nxhfvpq;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.storefront.utils.SFConstants;
import rygu31.VI3TfJlk;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class N1vNRFSd {
    public static float elpzZmY = 0.5f;
    public int aB0u11;
    public int aNB31q;
    public VI3TfJlk[] aXYSYCVY;
    public int ajI4U;
    public boolean[] akPTh9t;
    public int asrpyB;
    public int ax4dV;
    public boolean bJd1xA;
    public float baBvqf;
    public int bsO5Vo;
    public LNd998w bzHsCEa;
    public int c1pvtY;
    public String cNOKsX;
    public int cSo0B;
    public float ceTXybVl;
    public int cn2fu;
    public int[] d3penA;
    public boolean[] dUI84;
    public int dhljW;
    public int e13FQ6;
    public int[] eImdmIyv;
    public rygu31.RFQ3AA8 eLbhX59K;
    public int eTQUrp;
    public int egsKh;
    public boolean eszJ2B0a;
    public float f4bPf;
    public int fIz14cTt;
    public boolean fk0tr;
    public float gA0EO;
    public boolean gGesuy64;
    public LNd998w gOqrBax;
    public int gbFHS2;
    public N1vNRFSd[] h50zL1N;
    public int hFmLjv;
    public LNd998w hOK23P5;
    public N1vNRFSd htsFy;
    public int iQPti;
    public rygu31.Bv3FS ivfTYNl;
    public boolean jAM6dcNA;
    public LNd998w jNLC3lHE;
    public int jdF33N;
    public boolean jwHWK;
    public boolean k1RnCK1W;
    public LNd998w[] kOOHmYh;
    public LNd998w m7KrVcu;
    public int mK94T;
    public boolean mTWLV;
    public boolean myMyVU;
    public int n84TFkA9;
    public boolean nZaGFW;
    public float nyeBEo;
    public int o2Yc6s8;
    public int oFBLnx7;
    public boolean oG3PNj;
    public boolean oZ7qYn;
    public boolean oZuW0;
    public AAnYcst[] oqgjooY;
    public rygu31.SFMiYa osx7Pl0E;
    public int oyaOvpOs;
    public float pGHyP;
    public String pIeOLUO0;
    public int pXVfQS;
    public boolean pfHToxF;
    public int pv6OM;
    public N1vNRFSd[] pwNLHN6;
    public int q1ORKN;
    public int qCP0O;
    public boolean qLLw0g;
    public boolean r5PETn;
    public float rCZ0V;
    public float[] rD35B;
    public boolean rE2D9ww;
    public boolean rJCQt16;
    public boolean rjljd6i;
    public LNd998w rrOpSI;
    public boolean rtsRj;
    public int sMxPLer;
    public LNd998w sVizei;
    public int sgCXktTD;
    public boolean sgXstV;
    public int supclA;
    public int sxIF4R1;
    public N1vNRFSd tV9jQB5;
    public int u4hrVG5i;
    public int uTIfLNK0;
    public vdb0zgj.XbU7b uYRSwDm;
    public ArrayList wZvYQ;
    public int wtGiK9b;
    public N1vNRFSd xAepMXB;
    public int yRhi0ouT;
    public boolean ydGaB1bU;
    public LNd998w yiLiUsMh;
    public String yxejkub;
    public boolean z3luKc;
    public rygu31.RFQ3AA8 zDWsfFRp;
    public boolean zPJpxWz;
    public Object zgyCN88q;
    public int zlPyDfl;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public enum AAnYcst {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[AAnYcst.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[AAnYcst.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[AAnYcst.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[AAnYcst.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[LNd998w.AAnYcst.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[LNd998w.AAnYcst.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                eszJ2B0a[LNd998w.AAnYcst.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public N1vNRFSd() {
        this.eszJ2B0a = false;
        this.aXYSYCVY = new VI3TfJlk[2];
        this.ivfTYNl = null;
        this.osx7Pl0E = null;
        this.dUI84 = new boolean[]{true, true};
        this.oZ7qYn = false;
        this.rjljd6i = true;
        this.zPJpxWz = false;
        this.qLLw0g = true;
        this.q1ORKN = -1;
        this.uTIfLNK0 = -1;
        this.uYRSwDm = new vdb0zgj.XbU7b(this);
        this.mTWLV = false;
        this.rJCQt16 = false;
        this.jAM6dcNA = false;
        this.rtsRj = false;
        this.oyaOvpOs = -1;
        this.n84TFkA9 = -1;
        this.bsO5Vo = 0;
        this.sMxPLer = 0;
        this.c1pvtY = 0;
        this.eImdmIyv = new int[2];
        this.mK94T = 0;
        this.eTQUrp = 0;
        this.nyeBEo = 1.0f;
        this.wtGiK9b = 0;
        this.jdF33N = 0;
        this.gA0EO = 1.0f;
        this.egsKh = -1;
        this.ceTXybVl = 1.0f;
        this.d3penA = new int[]{IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE};
        this.f4bPf = 0.0f;
        this.myMyVU = false;
        this.ydGaB1bU = false;
        this.aNB31q = 0;
        this.fIz14cTt = 0;
        this.sVizei = new LNd998w(this, LNd998w.AAnYcst.LEFT);
        this.m7KrVcu = new LNd998w(this, LNd998w.AAnYcst.TOP);
        this.rrOpSI = new LNd998w(this, LNd998w.AAnYcst.RIGHT);
        this.hOK23P5 = new LNd998w(this, LNd998w.AAnYcst.BOTTOM);
        this.yiLiUsMh = new LNd998w(this, LNd998w.AAnYcst.BASELINE);
        this.gOqrBax = new LNd998w(this, LNd998w.AAnYcst.CENTER_X);
        this.bzHsCEa = new LNd998w(this, LNd998w.AAnYcst.CENTER_Y);
        LNd998w lNd998w = new LNd998w(this, LNd998w.AAnYcst.CENTER);
        this.jNLC3lHE = lNd998w;
        this.kOOHmYh = new LNd998w[]{this.sVizei, this.rrOpSI, this.m7KrVcu, this.hOK23P5, this.yiLiUsMh, lNd998w};
        this.wZvYQ = new ArrayList();
        this.akPTh9t = new boolean[2];
        AAnYcst aAnYcst = AAnYcst.FIXED;
        this.oqgjooY = new AAnYcst[]{aAnYcst, aAnYcst};
        this.htsFy = null;
        this.dhljW = 0;
        this.pXVfQS = 0;
        this.baBvqf = 0.0f;
        this.zlPyDfl = -1;
        this.oFBLnx7 = 0;
        this.gbFHS2 = 0;
        this.supclA = 0;
        this.cn2fu = 0;
        this.qCP0O = 0;
        this.e13FQ6 = 0;
        this.ajI4U = 0;
        float f10 = elpzZmY;
        this.rCZ0V = f10;
        this.pGHyP = f10;
        this.ax4dV = 0;
        this.asrpyB = 0;
        this.k1RnCK1W = false;
        this.pIeOLUO0 = null;
        this.cNOKsX = null;
        this.pfHToxF = false;
        this.o2Yc6s8 = 0;
        this.cSo0B = 0;
        this.rD35B = new float[]{-1.0f, -1.0f};
        this.pwNLHN6 = new N1vNRFSd[]{null, null};
        this.h50zL1N = new N1vNRFSd[]{null, null};
        this.xAepMXB = null;
        this.tV9jQB5 = null;
        this.sxIF4R1 = -1;
        this.hFmLjv = -1;
        zDWsfFRp();
    }

    public void aB0u11() {
        N1vNRFSd n1vNRFSdYdGaB1bU = ydGaB1bU();
        if (n1vNRFSdYdGaB1bU != null && (n1vNRFSdYdGaB1bU instanceof XbU7b) && ((XbU7b) ydGaB1bU()).znIff()) {
            return;
        }
        int size = this.wZvYQ.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((LNd998w) this.wZvYQ.get(i10)).rJCQt16();
        }
    }

    public N1vNRFSd aNB31q(int i10) {
        LNd998w lNd998w;
        LNd998w lNd998w2;
        if (i10 != 0) {
            if (i10 == 1 && (lNd998w2 = (lNd998w = this.m7KrVcu).osx7Pl0E) != null && lNd998w2.osx7Pl0E == lNd998w) {
                return lNd998w2.zDWsfFRp;
            }
            return null;
        }
        LNd998w lNd998w3 = this.sVizei;
        LNd998w lNd998w4 = lNd998w3.osx7Pl0E;
        if (lNd998w4 == null || lNd998w4.osx7Pl0E != lNd998w3) {
            return null;
        }
        return lNd998w4.zDWsfFRp;
    }

    public boolean ajI4U() {
        return this.sgXstV;
    }

    public int akPTh9t() {
        if (this.asrpyB == 8) {
            return 0;
        }
        return this.dhljW;
    }

    public void asrpyB() {
        this.jAM6dcNA = true;
    }

    public boolean ax4dV() {
        return this.rtsRj;
    }

    public void bJd1xA(int i10, int i11) {
        if (this.mTWLV) {
            return;
        }
        this.sVizei.oyaOvpOs(i10);
        this.rrOpSI.oyaOvpOs(i11);
        this.oFBLnx7 = i10;
        this.dhljW = i11 - i10;
        this.mTWLV = true;
    }

    public void bYzRfh(boolean z10) {
        this.rjljd6i = z10;
    }

    public boolean baBvqf() {
        int size = this.wZvYQ.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((LNd998w) this.wZvYQ.get(i10)).uTIfLNK0()) {
                return true;
            }
        }
        return false;
    }

    public String bsO5Vo() {
        return this.pIeOLUO0;
    }

    public int bzHsCEa() {
        return this.cSo0B;
    }

    public float c1pvtY() {
        return this.baBvqf;
    }

    public void cNOKsX() {
        this.sVizei.rJCQt16();
        this.m7KrVcu.rJCQt16();
        this.rrOpSI.rJCQt16();
        this.hOK23P5.rJCQt16();
        this.yiLiUsMh.rJCQt16();
        this.gOqrBax.rJCQt16();
        this.bzHsCEa.rJCQt16();
        this.jNLC3lHE.rJCQt16();
        this.htsFy = null;
        this.f4bPf = 0.0f;
        this.dhljW = 0;
        this.pXVfQS = 0;
        this.baBvqf = 0.0f;
        this.zlPyDfl = -1;
        this.oFBLnx7 = 0;
        this.gbFHS2 = 0;
        this.qCP0O = 0;
        this.e13FQ6 = 0;
        this.ajI4U = 0;
        this.yRhi0ouT = 0;
        this.iQPti = 0;
        float f10 = elpzZmY;
        this.rCZ0V = f10;
        this.pGHyP = f10;
        AAnYcst[] aAnYcstArr = this.oqgjooY;
        AAnYcst aAnYcst = AAnYcst.FIXED;
        aAnYcstArr[0] = aAnYcst;
        aAnYcstArr[1] = aAnYcst;
        this.zgyCN88q = null;
        this.ax4dV = 0;
        this.asrpyB = 0;
        this.cNOKsX = null;
        this.jwHWK = false;
        this.r5PETn = false;
        this.o2Yc6s8 = 0;
        this.cSo0B = 0;
        this.bJd1xA = false;
        this.oZuW0 = false;
        float[] fArr = this.rD35B;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.oyaOvpOs = -1;
        this.n84TFkA9 = -1;
        int[] iArr = this.d3penA;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.sMxPLer = 0;
        this.c1pvtY = 0;
        this.nyeBEo = 1.0f;
        this.gA0EO = 1.0f;
        this.eTQUrp = IntCompanionObject.MAX_VALUE;
        this.jdF33N = IntCompanionObject.MAX_VALUE;
        this.mK94T = 0;
        this.wtGiK9b = 0;
        this.oZ7qYn = false;
        this.egsKh = -1;
        this.ceTXybVl = 1.0f;
        this.pfHToxF = false;
        boolean[] zArr = this.dUI84;
        zArr[0] = true;
        zArr[1] = true;
        this.ydGaB1bU = false;
        boolean[] zArr2 = this.akPTh9t;
        zArr2[0] = false;
        zArr2[1] = false;
        this.rjljd6i = true;
        int[] iArr2 = this.eImdmIyv;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.q1ORKN = -1;
        this.uTIfLNK0 = -1;
    }

    public void cSo0B(int i10) {
        if (this.myMyVU) {
            int i11 = i10 - this.ajI4U;
            int i12 = this.pXVfQS + i11;
            this.gbFHS2 = i11;
            this.m7KrVcu.oyaOvpOs(i11);
            this.hOK23P5.oyaOvpOs(i12);
            this.yiLiUsMh.oyaOvpOs(i10);
            this.rJCQt16 = true;
        }
    }

    public int ceTXybVl() {
        return this.d3penA[1];
    }

    public boolean cn2fu() {
        return this.jAM6dcNA;
    }

    public int d3penA() {
        return this.d3penA[0];
    }

    public void dSqtT(olb60wb.LNd998w lNd998w, boolean z10) {
        rygu31.SFMiYa sFMiYa;
        rygu31.Bv3FS bv3FS;
        int iEImdmIyv = lNd998w.eImdmIyv(this.sVizei);
        int iEImdmIyv2 = lNd998w.eImdmIyv(this.m7KrVcu);
        int iEImdmIyv3 = lNd998w.eImdmIyv(this.rrOpSI);
        int iEImdmIyv4 = lNd998w.eImdmIyv(this.hOK23P5);
        if (z10 && (bv3FS = this.ivfTYNl) != null) {
            rygu31.XbU7b xbU7b = bv3FS.oZ7qYn;
            if (xbU7b.zPJpxWz) {
                rygu31.XbU7b xbU7b2 = bv3FS.rjljd6i;
                if (xbU7b2.zPJpxWz) {
                    iEImdmIyv = xbU7b.dUI84;
                    iEImdmIyv3 = xbU7b2.dUI84;
                }
            }
        }
        if (z10 && (sFMiYa = this.osx7Pl0E) != null) {
            rygu31.XbU7b xbU7b3 = sFMiYa.oZ7qYn;
            if (xbU7b3.zPJpxWz) {
                rygu31.XbU7b xbU7b4 = sFMiYa.rjljd6i;
                if (xbU7b4.zPJpxWz) {
                    iEImdmIyv2 = xbU7b3.dUI84;
                    iEImdmIyv4 = xbU7b4.dUI84;
                }
            }
        }
        int i10 = iEImdmIyv4 - iEImdmIyv2;
        if (iEImdmIyv3 - iEImdmIyv < 0 || i10 < 0 || iEImdmIyv == Integer.MIN_VALUE || iEImdmIyv == Integer.MAX_VALUE || iEImdmIyv2 == Integer.MIN_VALUE || iEImdmIyv2 == Integer.MAX_VALUE || iEImdmIyv3 == Integer.MIN_VALUE || iEImdmIyv3 == Integer.MAX_VALUE || iEImdmIyv4 == Integer.MIN_VALUE || iEImdmIyv4 == Integer.MAX_VALUE) {
            iEImdmIyv = 0;
            iEImdmIyv4 = 0;
            iEImdmIyv2 = 0;
            iEImdmIyv3 = 0;
        }
        h50zL1N(iEImdmIyv, iEImdmIyv2, iEImdmIyv3, iEImdmIyv4);
    }

    /* JADX WARN: Code duplicated, block: B:185:0x02be  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:203:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:206:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x030b  */
    /* JADX WARN: Code duplicated, block: B:230:0x036a  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:261:0x0449  */
    /* JADX WARN: Code duplicated, block: B:264:0x045b  */
    /* JADX WARN: Code duplicated, block: B:265:0x045d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0460  */
    /* JADX WARN: Code duplicated, block: B:289:0x0499  */
    /* JADX WARN: Code duplicated, block: B:291:0x049f  */
    /* JADX WARN: Code duplicated, block: B:293:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:295:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:298:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:304:0x0537  */
    /* JADX WARN: Code duplicated, block: B:306:0x053e  */
    /* JADX WARN: Code duplicated, block: B:308:0x0545  */
    /* JADX WARN: Code duplicated, block: B:309:0x0554  */
    /* JADX WARN: Code duplicated, block: B:310:0x0557  */
    /* JADX WARN: Code duplicated, block: B:313:0x056f  */
    /* JADX WARN: Multi-variable type inference failed */
    public void dUI84(olb60wb.LNd998w lNd998w, boolean z10) {
        boolean z11;
        boolean z12;
        N1vNRFSd n1vNRFSd;
        N1vNRFSd n1vNRFSd2;
        boolean z13;
        boolean z14;
        int i10;
        olb60wb.HicDZW hicDZW;
        int i11;
        int i12;
        boolean z15;
        int i13;
        boolean z16;
        AAnYcst aAnYcst;
        AAnYcst aAnYcst2;
        boolean z17;
        int i14;
        int i15;
        boolean z18;
        olb60wb.HicDZW hicDZW2;
        olb60wb.HicDZW hicDZW3;
        olb60wb.HicDZW hicDZW4;
        int i16;
        int i17;
        char c10;
        int i18;
        int i19;
        olb60wb.LNd998w lNd998w2;
        LNd998w lNd998w3;
        boolean z19;
        rygu31.SFMiYa sFMiYa;
        rygu31.Bv3FS bv3FS;
        int i20;
        int i21;
        boolean zE13FQ6;
        boolean zYRhi0ouT;
        rygu31.Bv3FS bv3FS2;
        rygu31.SFMiYa sFMiYa2;
        olb60wb.LNd998w lNd998w4 = lNd998w;
        olb60wb.HicDZW hicDZWRJCQt16 = lNd998w4.rJCQt16(this.sVizei);
        olb60wb.HicDZW hicDZWRJCQt17 = lNd998w4.rJCQt16(this.rrOpSI);
        olb60wb.HicDZW hicDZWRJCQt18 = lNd998w4.rJCQt16(this.m7KrVcu);
        olb60wb.HicDZW hicDZWRJCQt19 = lNd998w4.rJCQt16(this.hOK23P5);
        olb60wb.HicDZW hicDZWRJCQt110 = lNd998w4.rJCQt16(this.yiLiUsMh);
        N1vNRFSd n1vNRFSd3 = this.htsFy;
        if (n1vNRFSd3 == null) {
            z11 = false;
            z12 = false;
        } else {
            z12 = n1vNRFSd3 != null && n1vNRFSd3.oqgjooY[0] == AAnYcst.WRAP_CONTENT;
            z11 = n1vNRFSd3 != null && n1vNRFSd3.oqgjooY[1] == AAnYcst.WRAP_CONTENT;
            int i22 = this.bsO5Vo;
            if (i22 == 1) {
                z11 = false;
            } else if (i22 == 2) {
                z12 = false;
            } else if (i22 == 3) {
                z11 = false;
                z12 = false;
            }
        }
        if (this.asrpyB == 8 && !this.k1RnCK1W && !baBvqf()) {
            boolean[] zArr = this.akPTh9t;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z20 = this.mTWLV;
        if (z20 || this.rJCQt16) {
            if (z20) {
                lNd998w4.osx7Pl0E(hicDZWRJCQt16, this.oFBLnx7);
                lNd998w4.osx7Pl0E(hicDZWRJCQt17, this.oFBLnx7 + this.dhljW);
                if (z12 && (n1vNRFSd2 = this.htsFy) != null) {
                    if (this.qLLw0g) {
                        XbU7b xbU7b = (XbU7b) n1vNRFSd2;
                        xbU7b.wsnPLH(this.sVizei);
                        xbU7b.q621agW(this.rrOpSI);
                    } else {
                        lNd998w4.oZ7qYn(lNd998w4.rJCQt16(n1vNRFSd2.rrOpSI), hicDZWRJCQt17, 0, 5);
                    }
                }
            }
            if (this.rJCQt16) {
                lNd998w4.osx7Pl0E(hicDZWRJCQt18, this.gbFHS2);
                lNd998w4.osx7Pl0E(hicDZWRJCQt19, this.gbFHS2 + this.pXVfQS);
                if (this.yiLiUsMh.uTIfLNK0()) {
                    lNd998w4.osx7Pl0E(hicDZWRJCQt110, this.gbFHS2 + this.ajI4U);
                }
                if (z11 && (n1vNRFSd = this.htsFy) != null) {
                    if (this.qLLw0g) {
                        XbU7b xbU7b2 = (XbU7b) n1vNRFSd;
                        xbU7b2.vY04b(this.m7KrVcu);
                        xbU7b2.ueK9oLv(this.hOK23P5);
                    } else {
                        lNd998w4.oZ7qYn(lNd998w4.rJCQt16(n1vNRFSd.hOK23P5), hicDZWRJCQt19, 0, 5);
                    }
                }
            }
            if (this.mTWLV && this.rJCQt16) {
                this.mTWLV = false;
                this.rJCQt16 = false;
                return;
            }
        }
        boolean z21 = olb60wb.LNd998w.jAM6dcNA;
        if (z10 && (bv3FS2 = this.ivfTYNl) != null && (sFMiYa2 = this.osx7Pl0E) != null) {
            rygu31.XbU7b xbU7b3 = bv3FS2.oZ7qYn;
            if (xbU7b3.zPJpxWz && bv3FS2.rjljd6i.zPJpxWz && sFMiYa2.oZ7qYn.zPJpxWz && sFMiYa2.rjljd6i.zPJpxWz) {
                lNd998w4.osx7Pl0E(hicDZWRJCQt16, xbU7b3.dUI84);
                lNd998w4.osx7Pl0E(hicDZWRJCQt17, this.ivfTYNl.rjljd6i.dUI84);
                lNd998w4.osx7Pl0E(hicDZWRJCQt18, this.osx7Pl0E.oZ7qYn.dUI84);
                lNd998w4.osx7Pl0E(hicDZWRJCQt19, this.osx7Pl0E.rjljd6i.dUI84);
                lNd998w4.osx7Pl0E(hicDZWRJCQt110, this.osx7Pl0E.qLLw0g.dUI84);
                if (this.htsFy != null) {
                    if (z12 && this.dUI84[0] && !e13FQ6()) {
                        lNd998w4.oZ7qYn(lNd998w4.rJCQt16(this.htsFy.rrOpSI), hicDZWRJCQt17, 0, 8);
                    }
                    if (z11 && this.dUI84[1] && !yRhi0ouT()) {
                        lNd998w4.oZ7qYn(lNd998w4.rJCQt16(this.htsFy.hOK23P5), hicDZWRJCQt19, 0, 8);
                    }
                }
                this.mTWLV = false;
                this.rJCQt16 = false;
                return;
            }
        }
        if (this.htsFy != null) {
            if (supclA(0)) {
                ((XbU7b) this.htsFy).ksKCnVS(this, 0);
                zE13FQ6 = true;
            } else {
                zE13FQ6 = e13FQ6();
            }
            if (supclA(1)) {
                ((XbU7b) this.htsFy).ksKCnVS(this, 1);
                zYRhi0ouT = true;
            } else {
                zYRhi0ouT = yRhi0ouT();
            }
            if (!zE13FQ6 && z12 && this.asrpyB != 8 && this.sVizei.osx7Pl0E == null && this.rrOpSI.osx7Pl0E == null) {
                lNd998w4.oZ7qYn(lNd998w4.rJCQt16(this.htsFy.rrOpSI), hicDZWRJCQt17, 0, 1);
            }
            if (!zYRhi0ouT && z11 && this.asrpyB != 8 && this.m7KrVcu.osx7Pl0E == null && this.hOK23P5.osx7Pl0E == null && this.yiLiUsMh == null) {
                lNd998w4.oZ7qYn(lNd998w4.rJCQt16(this.htsFy.hOK23P5), hicDZWRJCQt19, 0, 1);
            }
            z13 = zE13FQ6;
            z14 = zYRhi0ouT;
        } else {
            z13 = false;
            z14 = false;
        }
        int i23 = this.dhljW;
        int i24 = this.yRhi0ouT;
        if (i23 >= i24) {
            i24 = i23;
        }
        int i25 = this.pXVfQS;
        int i26 = this.iQPti;
        if (i25 >= i26) {
            i26 = i25;
        }
        AAnYcst[] aAnYcstArr = this.oqgjooY;
        AAnYcst aAnYcst3 = aAnYcstArr[0];
        AAnYcst aAnYcst4 = AAnYcst.MATCH_CONSTRAINT;
        boolean z22 = aAnYcst3 != aAnYcst4;
        AAnYcst aAnYcst5 = aAnYcstArr[1];
        boolean z23 = aAnYcst5 != aAnYcst4;
        int i27 = this.zlPyDfl;
        this.egsKh = i27;
        int i28 = i24;
        float f10 = this.baBvqf;
        this.ceTXybVl = f10;
        int i29 = this.sMxPLer;
        int i30 = this.c1pvtY;
        if (f10 > 0.0f) {
            i10 = i26;
            if (this.asrpyB != 8) {
                i11 = (aAnYcst3 == aAnYcst4 && i29 == 0) ? 3 : i29;
                int i31 = (aAnYcst5 == aAnYcst4 && i30 == 0) ? 3 : i30;
                if (aAnYcst3 == aAnYcst4 && aAnYcst5 == aAnYcst4) {
                    hicDZW = hicDZWRJCQt17;
                    i21 = 3;
                    if (i11 == 3 && i31 == 3) {
                        pCNha(z12, z11, z22, z23);
                    }
                    i12 = i31;
                    z15 = true;
                    int[] iArr = this.eImdmIyv;
                    iArr[0] = i11;
                    iArr[1] = i12;
                    this.oZ7qYn = z15;
                    if (z15) {
                        int i32 = this.egsKh;
                        i13 = -1;
                        boolean z24 = i32 != 0 || i32 == -1;
                        if (z15 || !((i20 = this.egsKh) == 1 || i20 == i13)) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        aAnYcst = this.oqgjooY[0];
                        aAnYcst2 = AAnYcst.WRAP_CONTENT;
                        if (aAnYcst == aAnYcst2 || !(this instanceof XbU7b)) {
                            z17 = false;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            i14 = 0;
                        } else {
                            i14 = i28;
                        }
                        boolean z25 = !this.jNLC3lHE.yxejkub();
                        boolean[] zArr2 = this.akPTh9t;
                        boolean z26 = zArr2[0];
                        boolean z27 = zArr2[1];
                        if (this.oyaOvpOs != 2 || this.mTWLV) {
                            i15 = i11;
                            z18 = z12;
                        } else {
                            if (z10 && (bv3FS = this.ivfTYNl) != null) {
                                rygu31.XbU7b xbU7b4 = bv3FS.oZ7qYn;
                                if (xbU7b4.zPJpxWz && bv3FS.rjljd6i.zPJpxWz) {
                                    if (z10) {
                                        lNd998w4.osx7Pl0E(hicDZWRJCQt16, xbU7b4.dUI84);
                                        olb60wb.HicDZW hicDZW5 = hicDZW;
                                        lNd998w4.osx7Pl0E(hicDZW5, this.ivfTYNl.rjljd6i.dUI84);
                                        if (this.htsFy != null && z12 && this.dUI84[0] && !e13FQ6()) {
                                            lNd998w4.oZ7qYn(lNd998w4.rJCQt16(this.htsFy.rrOpSI), hicDZW5, 0, 8);
                                        }
                                        hicDZW = hicDZW5;
                                    }
                                    i15 = i11;
                                    z18 = z12;
                                }
                            }
                            olb60wb.HicDZW hicDZW6 = hicDZW;
                            N1vNRFSd n1vNRFSd4 = this.htsFy;
                            olb60wb.HicDZW hicDZWRJCQt111 = n1vNRFSd4 != null ? lNd998w4.rJCQt16(n1vNRFSd4.rrOpSI) : null;
                            N1vNRFSd n1vNRFSd5 = this.htsFy;
                            olb60wb.HicDZW hicDZWRJCQt112 = n1vNRFSd5 != null ? lNd998w4.rJCQt16(n1vNRFSd5.sVizei) : null;
                            boolean z28 = this.dUI84[0];
                            AAnYcst[] aAnYcstArr2 = this.oqgjooY;
                            hicDZW = hicDZW6;
                            AAnYcst aAnYcst6 = aAnYcstArr2[0];
                            LNd998w lNd998w5 = this.sVizei;
                            olb60wb.HicDZW hicDZW7 = hicDZWRJCQt112;
                            LNd998w lNd998w6 = this.rrOpSI;
                            z15 = z15;
                            z18 = z12;
                            int i33 = this.oFBLnx7;
                            int i34 = this.yRhi0ouT;
                            int i35 = this.d3penA[0];
                            float f11 = this.rCZ0V;
                            boolean z29 = aAnYcstArr2[1] == aAnYcst4;
                            hicDZWRJCQt16 = hicDZWRJCQt16;
                            boolean z30 = z11;
                            olb60wb.HicDZW hicDZW8 = hicDZWRJCQt111;
                            z11 = z30;
                            i15 = i11;
                            aAnYcst2 = aAnYcst2;
                            lNd998w4 = lNd998w;
                            rjljd6i(lNd998w4, true, z18, z11, z28, hicDZW7, hicDZW8, aAnYcst6, z17, lNd998w5, lNd998w6, i33, i14, i34, i35, f11, z24, z29, z13, z14, z26, i15, i12, this.mK94T, this.eTQUrp, this.nyeBEo, z25);
                        }
                        if (z10 || (sFMiYa = this.osx7Pl0E) == null) {
                            hicDZW2 = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0449: MOVE (r5v10 'hicDZW2' olb60wb.HicDZW) = (r24v0 olb60wb.HicDZW) (LINE:1098) in method: nxhfvpq.N1vNRFSd.dUI84(olb60wb.LNd998w, boolean):void, file: classes2.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 olb60wb.HicDZW
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 1427
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: nxhfvpq.N1vNRFSd.dUI84(olb60wb.LNd998w, boolean):void");
                        }

                        public boolean dhljW() {
                            return this.myMyVU;
                        }

                        public void e0iijGfH(int i10) {
                            if (i10 < 0) {
                                this.yRhi0ouT = 0;
                            } else {
                                this.yRhi0ouT = i10;
                            }
                        }

                        public boolean e13FQ6() {
                            LNd998w lNd998w = this.sVizei;
                            LNd998w lNd998w2 = lNd998w.osx7Pl0E;
                            if (lNd998w2 != null && lNd998w2.osx7Pl0E == lNd998w) {
                                return true;
                            }
                            LNd998w lNd998w3 = this.rrOpSI;
                            LNd998w lNd998w4 = lNd998w3.osx7Pl0E;
                            return lNd998w4 != null && lNd998w4.osx7Pl0E == lNd998w3;
                        }

                        public int eImdmIyv() {
                            return this.zlPyDfl;
                        }

                        public void eS7gMnr(int i10) {
                            this.gbFHS2 = i10;
                        }

                        public float eTQUrp() {
                            return this.rCZ0V;
                        }

                        public int egsKh(int i10) {
                            if (i10 == 0) {
                                return akPTh9t();
                            }
                            if (i10 == 1) {
                                return mK94T();
                            }
                            return 0;
                        }

                        public void elpzZmY(int i10, int i11) {
                            this.oFBLnx7 = i10;
                            int i12 = i11 - i10;
                            this.dhljW = i12;
                            int i13 = this.yRhi0ouT;
                            if (i12 < i13) {
                                this.dhljW = i13;
                            }
                        }

                        public int f4bPf() {
                            return this.iQPti;
                        }

                        public void fDw2PHn(int i10) {
                            if (i10 < 0) {
                                this.iQPti = 0;
                            } else {
                                this.iQPti = i10;
                            }
                        }

                        public int fIz14cTt() {
                            return oqgjooY() + this.dhljW;
                        }

                        public void fJF5ikJ(int i10, int i11) {
                            this.oFBLnx7 = i10;
                            this.gbFHS2 = i11;
                        }

                        public int fk0tr() {
                            return this.fIz14cTt;
                        }

                        public void g6RGH0(int i10) {
                            this.d3penA[0] = i10;
                        }

                        public int gA0EO() {
                            return this.aNB31q;
                        }

                        public void gGesuy64(boolean z10) {
                            this.k1RnCK1W = z10;
                        }

                        public float gOqrBax() {
                            return this.pGHyP;
                        }

                        public void gbFHS2(LNd998w.AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, LNd998w.AAnYcst aAnYcst2, int i10, int i11) {
                            rJCQt16(aAnYcst).aXYSYCVY(n1vNRFSd.rJCQt16(aAnYcst2), i10, i11, true);
                        }

                        public void h50zL1N(int i10, int i11, int i12, int i13) {
                            int i14;
                            int i15;
                            int i16 = i12 - i10;
                            int i17 = i13 - i11;
                            this.oFBLnx7 = i10;
                            this.gbFHS2 = i11;
                            if (this.asrpyB == 8) {
                                this.dhljW = 0;
                                this.pXVfQS = 0;
                                return;
                            }
                            AAnYcst[] aAnYcstArr = this.oqgjooY;
                            AAnYcst aAnYcst = aAnYcstArr[0];
                            AAnYcst aAnYcst2 = AAnYcst.FIXED;
                            if (aAnYcst == aAnYcst2 && i16 < (i15 = this.dhljW)) {
                                i16 = i15;
                            }
                            if (aAnYcstArr[1] == aAnYcst2 && i17 < (i14 = this.pXVfQS)) {
                                i17 = i14;
                            }
                            this.dhljW = i16;
                            this.pXVfQS = i17;
                            int i18 = this.iQPti;
                            if (i17 < i18) {
                                this.pXVfQS = i18;
                            }
                            int i19 = this.yRhi0ouT;
                            if (i16 < i19) {
                                this.dhljW = i19;
                            }
                            int i20 = this.eTQUrp;
                            if (i20 > 0 && aAnYcst == AAnYcst.MATCH_CONSTRAINT) {
                                this.dhljW = Math.min(this.dhljW, i20);
                            }
                            int i21 = this.jdF33N;
                            if (i21 > 0 && this.oqgjooY[1] == AAnYcst.MATCH_CONSTRAINT) {
                                this.pXVfQS = Math.min(this.pXVfQS, i21);
                            }
                            int i22 = this.dhljW;
                            if (i16 != i22) {
                                this.q1ORKN = i22;
                            }
                            int i23 = this.pXVfQS;
                            if (i17 != i23) {
                                this.uTIfLNK0 = i23;
                            }
                        }

                        public void hFmLjv(int i10) {
                            this.o2Yc6s8 = i10;
                        }

                        public final void hOK23P5(StringBuilder sb2, String str, LNd998w lNd998w) {
                            if (lNd998w.osx7Pl0E == null) {
                                return;
                            }
                            sb2.append("    ");
                            sb2.append(str);
                            sb2.append(" : [ '");
                            sb2.append(lNd998w.osx7Pl0E);
                            sb2.append("'");
                            if (lNd998w.oZ7qYn != Integer.MIN_VALUE || lNd998w.dUI84 != 0) {
                                sb2.append(",");
                                sb2.append(lNd998w.dUI84);
                                if (lNd998w.oZ7qYn != Integer.MIN_VALUE) {
                                    sb2.append(",");
                                    sb2.append(lNd998w.oZ7qYn);
                                    sb2.append(",");
                                }
                            }
                            sb2.append(" ] ,\n");
                        }

                        public int htsFy() {
                            N1vNRFSd n1vNRFSd = this.htsFy;
                            return (n1vNRFSd == null || !(n1vNRFSd instanceof XbU7b)) ? this.gbFHS2 : ((XbU7b) n1vNRFSd).g6RGH0 + this.gbFHS2;
                        }

                        public void iQJlO(AAnYcst aAnYcst) {
                            this.oqgjooY[1] = aAnYcst;
                        }

                        public boolean iQPti() {
                            return this.ydGaB1bU;
                        }

                        public void iqeJCB(float f10) {
                            this.rD35B[1] = f10;
                        }

                        public void ivfTYNl(XbU7b xbU7b, olb60wb.LNd998w lNd998w, HashSet hashSet, int i10, boolean z10) {
                            if (z10) {
                                if (!hashSet.contains(this)) {
                                    return;
                                }
                                Lx1jI.eszJ2B0a(xbU7b, lNd998w, this);
                                hashSet.remove(this);
                                dUI84(lNd998w, xbU7b.lRish(64));
                            }
                            if (i10 == 0) {
                                HashSet hashSetZDWsfFRp = this.sVizei.zDWsfFRp();
                                if (hashSetZDWsfFRp != null) {
                                    Iterator it2 = hashSetZDWsfFRp.iterator();
                                    while (it2.hasNext()) {
                                        ((LNd998w) it2.next()).zDWsfFRp.ivfTYNl(xbU7b, lNd998w, hashSet, i10, true);
                                    }
                                }
                                HashSet hashSetZDWsfFRp2 = this.rrOpSI.zDWsfFRp();
                                if (hashSetZDWsfFRp2 != null) {
                                    Iterator it3 = hashSetZDWsfFRp2.iterator();
                                    while (it3.hasNext()) {
                                        ((LNd998w) it3.next()).zDWsfFRp.ivfTYNl(xbU7b, lNd998w, hashSet, i10, true);
                                    }
                                    return;
                                }
                                return;
                            }
                            HashSet hashSetZDWsfFRp3 = this.m7KrVcu.zDWsfFRp();
                            if (hashSetZDWsfFRp3 != null) {
                                Iterator it4 = hashSetZDWsfFRp3.iterator();
                                while (it4.hasNext()) {
                                    ((LNd998w) it4.next()).zDWsfFRp.ivfTYNl(xbU7b, lNd998w, hashSet, i10, true);
                                }
                            }
                            HashSet hashSetZDWsfFRp4 = this.hOK23P5.zDWsfFRp();
                            if (hashSetZDWsfFRp4 != null) {
                                Iterator it5 = hashSetZDWsfFRp4.iterator();
                                while (it5.hasNext()) {
                                    ((LNd998w) it5.next()).zDWsfFRp.ivfTYNl(xbU7b, lNd998w, hashSet, i10, true);
                                }
                            }
                            HashSet hashSetZDWsfFRp5 = this.yiLiUsMh.zDWsfFRp();
                            if (hashSetZDWsfFRp5 != null) {
                                Iterator it6 = hashSetZDWsfFRp5.iterator();
                                while (it6.hasNext()) {
                                    ((LNd998w) it6.next()).zDWsfFRp.ivfTYNl(xbU7b, lNd998w, hashSet, i10, true);
                                }
                            }
                        }

                        public void ixFdeR(boolean z10) {
                            this.sgXstV = z10;
                        }

                        public int jAM6dcNA() {
                            return this.ajI4U;
                        }

                        public AAnYcst jNLC3lHE() {
                            return this.oqgjooY[1];
                        }

                        public void jQ1un5PA(int i10, int i11, int i12, float f10) {
                            this.sMxPLer = i10;
                            this.mK94T = i11;
                            if (i12 == Integer.MAX_VALUE) {
                                i12 = 0;
                            }
                            this.eTQUrp = i12;
                            this.nyeBEo = f10;
                            if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
                                return;
                            }
                            this.sMxPLer = 2;
                        }

                        public int jdF33N() {
                            LNd998w lNd998w = this.sVizei;
                            int i10 = lNd998w != null ? lNd998w.dUI84 : 0;
                            LNd998w lNd998w2 = this.rrOpSI;
                            return lNd998w2 != null ? i10 + lNd998w2.dUI84 : i10;
                        }

                        public void jwHWK(int i10) {
                            this.ajI4U = i10;
                            this.myMyVU = i10 > 0;
                        }

                        public void k1RnCK1W() {
                            this.rtsRj = true;
                        }

                        public void k3b39g5(int i10) {
                            this.cSo0B = i10;
                        }

                        public void k85yoboL(float f10) {
                            this.rD35B[0] = f10;
                        }

                        public int kOOHmYh() {
                            int i10 = this.sVizei != null ? this.m7KrVcu.dUI84 : 0;
                            return this.rrOpSI != null ? i10 + this.hOK23P5.dUI84 : i10;
                        }

                        public void kuaYnerb(float f10) {
                            this.pGHyP = f10;
                        }

                        public void leZeY(int i10) {
                            if (i10 < 0 || i10 > 3) {
                                return;
                            }
                            this.bsO5Vo = i10;
                        }

                        public int mK94T() {
                            if (this.asrpyB == 8) {
                                return 0;
                            }
                            return this.pXVfQS;
                        }

                        public void mTWLV() {
                            if (this.ivfTYNl == null) {
                                this.ivfTYNl = new rygu31.Bv3FS(this);
                            }
                            if (this.osx7Pl0E == null) {
                                this.osx7Pl0E = new rygu31.SFMiYa(this);
                            }
                        }

                        public int myMyVU() {
                            return this.yRhi0ouT;
                        }

                        public Object n84TFkA9() {
                            return this.zgyCN88q;
                        }

                        public void nCkWf(int i10, int i11) {
                            this.aNB31q = i10;
                            this.fIz14cTt = i11;
                            bYzRfh(false);
                        }

                        public final void nZaGFW(StringBuilder sb2, String str, float f10, float f11) {
                            if (f10 == f11) {
                                return;
                            }
                            sb2.append(str);
                            sb2.append(" :   ");
                            sb2.append(f10);
                            sb2.append(",\n");
                        }

                        public int nyeBEo() {
                            return this.o2Yc6s8;
                        }

                        /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
  0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
                        public void o2Yc6s8(String str) {
                            float fAbs;
                            int i10 = 0;
                            if (str == null || str.length() == 0) {
                                this.baBvqf = 0.0f;
                                return;
                            }
                            int length = str.length();
                            int iIndexOf = str.indexOf(44);
                            int i11 = 0;
                            int i12 = -1;
                            if (iIndexOf > 0 && iIndexOf < length - 1) {
                                String strSubstring = str.substring(0, iIndexOf);
                                if (!strSubstring.equalsIgnoreCase("W")) {
                                    i11 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                                }
                                i12 = i11;
                                i11 = iIndexOf + 1;
                            }
                            int iIndexOf2 = str.indexOf(58);
                            try {
                                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                    String strSubstring2 = str.substring(i11);
                                    if (strSubstring2.length() > 0) {
                                        fAbs = Float.parseFloat(strSubstring2);
                                    } else {
                                        fAbs = i10;
                                    }
                                } else {
                                    String strSubstring3 = str.substring(i11, iIndexOf2);
                                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = i10;
                                    } else {
                                        float f10 = Float.parseFloat(strSubstring3);
                                        float f11 = Float.parseFloat(strSubstring4);
                                        if (f10 <= 0.0f || f11 <= 0.0f) {
                                            fAbs = i10;
                                        } else {
                                            fAbs = i12 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                                        }
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                            i10 = (fAbs > i10 ? 1 : (fAbs == i10 ? 0 : -1));
                            if (i10 > 0) {
                                this.baBvqf = fAbs;
                                this.zlPyDfl = i12;
                            }
                        }

                        public boolean oFBLnx7(int i10, int i11) {
                            LNd998w lNd998w;
                            LNd998w lNd998w2;
                            if (i10 == 0) {
                                LNd998w lNd998w3 = this.sVizei.osx7Pl0E;
                                return lNd998w3 != null && lNd998w3.uYRSwDm() && (lNd998w2 = this.rrOpSI.osx7Pl0E) != null && lNd998w2.uYRSwDm() && (this.rrOpSI.osx7Pl0E.ivfTYNl() - this.rrOpSI.osx7Pl0E()) - (this.sVizei.osx7Pl0E.ivfTYNl() + this.sVizei.osx7Pl0E()) >= i11;
                            }
                            LNd998w lNd998w4 = this.m7KrVcu.osx7Pl0E;
                            if (lNd998w4 != null && lNd998w4.uYRSwDm() && (lNd998w = this.hOK23P5.osx7Pl0E) != null && lNd998w.uYRSwDm() && (this.hOK23P5.osx7Pl0E.ivfTYNl() - this.hOK23P5.osx7Pl0E()) - (this.m7KrVcu.osx7Pl0E.ivfTYNl() + this.m7KrVcu.osx7Pl0E()) >= i11) {
                                return true;
                            }
                            return false;
                        }

                        public final void oG3PNj(StringBuilder sb2, String str, float f10, int i10) {
                            if (f10 == 0.0f) {
                                return;
                            }
                            sb2.append(str);
                            sb2.append(" :  [");
                            sb2.append(f10);
                            sb2.append(",");
                            sb2.append(i10);
                            sb2.append("");
                            sb2.append("],\n");
                        }

                        public boolean oZ7qYn() {
                            return this.asrpyB != 8;
                        }

                        public void oZuW0(int i10) {
                            this.sVizei.oyaOvpOs(i10);
                            this.oFBLnx7 = i10;
                        }

                        public int oqgjooY() {
                            N1vNRFSd n1vNRFSd = this.htsFy;
                            return (n1vNRFSd == null || !(n1vNRFSd instanceof XbU7b)) ? this.oFBLnx7 : ((XbU7b) n1vNRFSd).wzitIAJ8 + this.oFBLnx7;
                        }

                        public boolean osx7Pl0E() {
                            return (this instanceof VVpVRy) || (this instanceof GU39Hcg);
                        }

                        public int oyaOvpOs() {
                            return htsFy() + this.pXVfQS;
                        }

                        public void pCNha(boolean z10, boolean z11, boolean z12, boolean z13) {
                            if (this.egsKh == -1) {
                                if (z12 && !z13) {
                                    this.egsKh = 0;
                                } else if (!z12 && z13) {
                                    this.egsKh = 1;
                                    if (this.zlPyDfl == -1) {
                                        this.ceTXybVl = 1.0f / this.ceTXybVl;
                                    }
                                }
                            }
                            if (this.egsKh == 0 && (!this.m7KrVcu.yxejkub() || !this.hOK23P5.yxejkub())) {
                                this.egsKh = 1;
                            } else if (this.egsKh == 1 && (!this.sVizei.yxejkub() || !this.rrOpSI.yxejkub())) {
                                this.egsKh = 0;
                            }
                            if (this.egsKh == -1 && (!this.m7KrVcu.yxejkub() || !this.hOK23P5.yxejkub() || !this.sVizei.yxejkub() || !this.rrOpSI.yxejkub())) {
                                if (this.m7KrVcu.yxejkub() && this.hOK23P5.yxejkub()) {
                                    this.egsKh = 0;
                                } else if (this.sVizei.yxejkub() && this.rrOpSI.yxejkub()) {
                                    this.ceTXybVl = 1.0f / this.ceTXybVl;
                                    this.egsKh = 1;
                                }
                            }
                            if (this.egsKh == -1) {
                                int i10 = this.mK94T;
                                if (i10 > 0 && this.wtGiK9b == 0) {
                                    this.egsKh = 0;
                                } else {
                                    if (i10 != 0 || this.wtGiK9b <= 0) {
                                        return;
                                    }
                                    this.ceTXybVl = 1.0f / this.ceTXybVl;
                                    this.egsKh = 1;
                                }
                            }
                        }

                        public boolean pGHyP() {
                            if (this.mTWLV) {
                                return true;
                            }
                            return this.sVizei.uYRSwDm() && this.rrOpSI.uYRSwDm();
                        }

                        public boolean pIeOLUO0() {
                            AAnYcst[] aAnYcstArr = this.oqgjooY;
                            AAnYcst aAnYcst = aAnYcstArr[0];
                            AAnYcst aAnYcst2 = AAnYcst.MATCH_CONSTRAINT;
                            return aAnYcst == aAnYcst2 && aAnYcstArr[1] == aAnYcst2;
                        }

                        public boolean pXVfQS(int i10) {
                            if (i10 == 0) {
                                return (this.sVizei.osx7Pl0E != null ? 1 : 0) + (this.rrOpSI.osx7Pl0E != null ? 1 : 0) < 2;
                            }
                            return ((this.m7KrVcu.osx7Pl0E != null ? 1 : 0) + (this.hOK23P5.osx7Pl0E != null ? 1 : 0)) + (this.yiLiUsMh.osx7Pl0E != null ? 1 : 0) < 2;
                        }

                        public void pe41HzYS(int i10, int i11, int i12, float f10) {
                            this.c1pvtY = i10;
                            this.wtGiK9b = i11;
                            if (i12 == Integer.MAX_VALUE) {
                                i12 = 0;
                            }
                            this.jdF33N = i12;
                            this.gA0EO = f10;
                            if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
                                return;
                            }
                            this.c1pvtY = 2;
                        }

                        public void pfHToxF(String str) {
                            this.pIeOLUO0 = str;
                        }

                        public void pjLCAo(int i10, boolean z10) {
                            this.akPTh9t[i10] = z10;
                        }

                        public void pv6OM(olb60wb.RFQ3AA8 rfq3aa8) {
                            this.sVizei.rtsRj(rfq3aa8);
                            this.m7KrVcu.rtsRj(rfq3aa8);
                            this.rrOpSI.rtsRj(rfq3aa8);
                            this.hOK23P5.rtsRj(rfq3aa8);
                            this.yiLiUsMh.rtsRj(rfq3aa8);
                            this.jNLC3lHE.rtsRj(rfq3aa8);
                            this.gOqrBax.rtsRj(rfq3aa8);
                            this.bzHsCEa.rtsRj(rfq3aa8);
                        }

                        public void pwNLHN6(int i10, int i11) {
                            if (this.rJCQt16) {
                                return;
                            }
                            this.m7KrVcu.oyaOvpOs(i10);
                            this.hOK23P5.oyaOvpOs(i11);
                            this.gbFHS2 = i10;
                            this.pXVfQS = i11 - i10;
                            if (this.myMyVU) {
                                this.yiLiUsMh.oyaOvpOs(i10 + this.ajI4U);
                            }
                            this.rJCQt16 = true;
                        }

                        public void q1ORKN(LNd998w lNd998w, LNd998w lNd998w2, int i10) {
                            if (lNd998w.oZ7qYn() == this) {
                                qLLw0g(lNd998w.qLLw0g(), lNd998w2.oZ7qYn(), lNd998w2.qLLw0g(), i10);
                            }
                        }

                        public boolean qCP0O(int i10) {
                            return this.akPTh9t[i10];
                        }

                        public void qLLw0g(LNd998w.AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, LNd998w.AAnYcst aAnYcst2, int i10) {
                            LNd998w.AAnYcst aAnYcst3;
                            LNd998w.AAnYcst aAnYcst4;
                            boolean z10;
                            LNd998w.AAnYcst aAnYcst5 = LNd998w.AAnYcst.CENTER;
                            if (aAnYcst == aAnYcst5) {
                                if (aAnYcst2 != aAnYcst5) {
                                    LNd998w.AAnYcst aAnYcst6 = LNd998w.AAnYcst.LEFT;
                                    if (aAnYcst2 == aAnYcst6 || aAnYcst2 == LNd998w.AAnYcst.RIGHT) {
                                        qLLw0g(aAnYcst6, n1vNRFSd, aAnYcst2, 0);
                                        qLLw0g(LNd998w.AAnYcst.RIGHT, n1vNRFSd, aAnYcst2, 0);
                                        rJCQt16(aAnYcst5).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst2), 0);
                                        return;
                                    }
                                    LNd998w.AAnYcst aAnYcst7 = LNd998w.AAnYcst.TOP;
                                    if (aAnYcst2 == aAnYcst7 || aAnYcst2 == LNd998w.AAnYcst.BOTTOM) {
                                        qLLw0g(aAnYcst7, n1vNRFSd, aAnYcst2, 0);
                                        qLLw0g(LNd998w.AAnYcst.BOTTOM, n1vNRFSd, aAnYcst2, 0);
                                        rJCQt16(aAnYcst5).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst2), 0);
                                        return;
                                    }
                                    return;
                                }
                                LNd998w.AAnYcst aAnYcst8 = LNd998w.AAnYcst.LEFT;
                                LNd998w lNd998wRJCQt16 = rJCQt16(aAnYcst8);
                                LNd998w.AAnYcst aAnYcst9 = LNd998w.AAnYcst.RIGHT;
                                LNd998w lNd998wRJCQt17 = rJCQt16(aAnYcst9);
                                LNd998w.AAnYcst aAnYcst10 = LNd998w.AAnYcst.TOP;
                                LNd998w lNd998wRJCQt18 = rJCQt16(aAnYcst10);
                                LNd998w.AAnYcst aAnYcst11 = LNd998w.AAnYcst.BOTTOM;
                                LNd998w lNd998wRJCQt19 = rJCQt16(aAnYcst11);
                                boolean z11 = true;
                                if ((lNd998wRJCQt16 == null || !lNd998wRJCQt16.yxejkub()) && (lNd998wRJCQt17 == null || !lNd998wRJCQt17.yxejkub())) {
                                    qLLw0g(aAnYcst8, n1vNRFSd, aAnYcst8, 0);
                                    qLLw0g(aAnYcst9, n1vNRFSd, aAnYcst9, 0);
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if ((lNd998wRJCQt18 == null || !lNd998wRJCQt18.yxejkub()) && (lNd998wRJCQt19 == null || !lNd998wRJCQt19.yxejkub())) {
                                    qLLw0g(aAnYcst10, n1vNRFSd, aAnYcst10, 0);
                                    qLLw0g(aAnYcst11, n1vNRFSd, aAnYcst11, 0);
                                } else {
                                    z11 = false;
                                }
                                if (z10 && z11) {
                                    rJCQt16(aAnYcst5).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst5), 0);
                                    return;
                                }
                                if (z10) {
                                    LNd998w.AAnYcst aAnYcst12 = LNd998w.AAnYcst.CENTER_X;
                                    rJCQt16(aAnYcst12).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst12), 0);
                                    return;
                                } else {
                                    if (z11) {
                                        LNd998w.AAnYcst aAnYcst13 = LNd998w.AAnYcst.CENTER_Y;
                                        rJCQt16(aAnYcst13).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst13), 0);
                                        return;
                                    }
                                    return;
                                }
                            }
                            LNd998w.AAnYcst aAnYcst14 = LNd998w.AAnYcst.CENTER_X;
                            if (aAnYcst == aAnYcst14 && (aAnYcst2 == (aAnYcst4 = LNd998w.AAnYcst.LEFT) || aAnYcst2 == LNd998w.AAnYcst.RIGHT)) {
                                LNd998w lNd998wRJCQt110 = rJCQt16(aAnYcst4);
                                LNd998w lNd998wRJCQt111 = n1vNRFSd.rJCQt16(aAnYcst2);
                                LNd998w lNd998wRJCQt112 = rJCQt16(LNd998w.AAnYcst.RIGHT);
                                lNd998wRJCQt110.eszJ2B0a(lNd998wRJCQt111, 0);
                                lNd998wRJCQt112.eszJ2B0a(lNd998wRJCQt111, 0);
                                rJCQt16(aAnYcst14).eszJ2B0a(lNd998wRJCQt111, 0);
                                return;
                            }
                            LNd998w.AAnYcst aAnYcst15 = LNd998w.AAnYcst.CENTER_Y;
                            if (aAnYcst == aAnYcst15 && (aAnYcst2 == (aAnYcst3 = LNd998w.AAnYcst.TOP) || aAnYcst2 == LNd998w.AAnYcst.BOTTOM)) {
                                LNd998w lNd998wRJCQt113 = n1vNRFSd.rJCQt16(aAnYcst2);
                                rJCQt16(aAnYcst3).eszJ2B0a(lNd998wRJCQt113, 0);
                                rJCQt16(LNd998w.AAnYcst.BOTTOM).eszJ2B0a(lNd998wRJCQt113, 0);
                                rJCQt16(aAnYcst15).eszJ2B0a(lNd998wRJCQt113, 0);
                                return;
                            }
                            if (aAnYcst == aAnYcst14 && aAnYcst2 == aAnYcst14) {
                                LNd998w.AAnYcst aAnYcst16 = LNd998w.AAnYcst.LEFT;
                                rJCQt16(aAnYcst16).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst16), 0);
                                LNd998w.AAnYcst aAnYcst17 = LNd998w.AAnYcst.RIGHT;
                                rJCQt16(aAnYcst17).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst17), 0);
                                rJCQt16(aAnYcst14).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst2), 0);
                                return;
                            }
                            if (aAnYcst == aAnYcst15 && aAnYcst2 == aAnYcst15) {
                                LNd998w.AAnYcst aAnYcst18 = LNd998w.AAnYcst.TOP;
                                rJCQt16(aAnYcst18).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst18), 0);
                                LNd998w.AAnYcst aAnYcst19 = LNd998w.AAnYcst.BOTTOM;
                                rJCQt16(aAnYcst19).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst19), 0);
                                rJCQt16(aAnYcst15).eszJ2B0a(n1vNRFSd.rJCQt16(aAnYcst2), 0);
                                return;
                            }
                            LNd998w lNd998wRJCQt114 = rJCQt16(aAnYcst);
                            LNd998w lNd998wRJCQt115 = n1vNRFSd.rJCQt16(aAnYcst2);
                            if (lNd998wRJCQt114.mTWLV(lNd998wRJCQt115)) {
                                LNd998w.AAnYcst aAnYcst20 = LNd998w.AAnYcst.BASELINE;
                                if (aAnYcst == aAnYcst20) {
                                    LNd998w lNd998wRJCQt116 = rJCQt16(LNd998w.AAnYcst.TOP);
                                    LNd998w lNd998wRJCQt117 = rJCQt16(LNd998w.AAnYcst.BOTTOM);
                                    if (lNd998wRJCQt116 != null) {
                                        lNd998wRJCQt116.rJCQt16();
                                    }
                                    if (lNd998wRJCQt117 != null) {
                                        lNd998wRJCQt117.rJCQt16();
                                    }
                                } else if (aAnYcst == LNd998w.AAnYcst.TOP || aAnYcst == LNd998w.AAnYcst.BOTTOM) {
                                    LNd998w lNd998wRJCQt118 = rJCQt16(aAnYcst20);
                                    if (lNd998wRJCQt118 != null) {
                                        lNd998wRJCQt118.rJCQt16();
                                    }
                                    LNd998w lNd998wRJCQt119 = rJCQt16(aAnYcst5);
                                    if (lNd998wRJCQt119.zPJpxWz() != lNd998wRJCQt115) {
                                        lNd998wRJCQt119.rJCQt16();
                                    }
                                    LNd998w lNd998wDUI84 = rJCQt16(aAnYcst).dUI84();
                                    LNd998w lNd998wRJCQt120 = rJCQt16(aAnYcst15);
                                    if (lNd998wRJCQt120.yxejkub()) {
                                        lNd998wDUI84.rJCQt16();
                                        lNd998wRJCQt120.rJCQt16();
                                    }
                                } else if (aAnYcst == LNd998w.AAnYcst.LEFT || aAnYcst == LNd998w.AAnYcst.RIGHT) {
                                    LNd998w lNd998wRJCQt121 = rJCQt16(aAnYcst5);
                                    if (lNd998wRJCQt121.zPJpxWz() != lNd998wRJCQt115) {
                                        lNd998wRJCQt121.rJCQt16();
                                    }
                                    LNd998w lNd998wDUI85 = rJCQt16(aAnYcst).dUI84();
                                    LNd998w lNd998wRJCQt122 = rJCQt16(aAnYcst14);
                                    if (lNd998wRJCQt122.yxejkub()) {
                                        lNd998wDUI85.rJCQt16();
                                        lNd998wRJCQt122.rJCQt16();
                                    }
                                }
                                lNd998wRJCQt114.eszJ2B0a(lNd998wRJCQt115, i10);
                            }
                        }

                        public void qTUhfZ(int i10) {
                            this.oFBLnx7 = i10;
                        }

                        public void r1Qlf(int i10, int i11) {
                            this.gbFHS2 = i10;
                            int i12 = i11 - i10;
                            this.pXVfQS = i12;
                            int i13 = this.iQPti;
                            if (i12 < i13) {
                                this.pXVfQS = i13;
                            }
                        }

                        public void r5PETn(Object obj) {
                            this.zgyCN88q = obj;
                        }

                        public boolean rCZ0V() {
                            return this.rjljd6i && this.asrpyB != 8;
                        }

                        public void rD35B(int i10) {
                            this.m7KrVcu.oyaOvpOs(i10);
                            this.gbFHS2 = i10;
                        }

                        public final void rE2D9ww(StringBuilder sb2, String str, int i10, int i11) {
                            if (i10 == i11) {
                                return;
                            }
                            sb2.append(str);
                            sb2.append(" :   ");
                            sb2.append(i10);
                            sb2.append(",\n");
                        }

                        public LNd998w rJCQt16(LNd998w.AAnYcst aAnYcst) {
                            switch (MY3jR.eszJ2B0a[aAnYcst.ordinal()]) {
                                case 1:
                                    return this.sVizei;
                                case 2:
                                    return this.m7KrVcu;
                                case 3:
                                    return this.rrOpSI;
                                case 4:
                                    return this.hOK23P5;
                                case 5:
                                    return this.yiLiUsMh;
                                case 6:
                                    return this.jNLC3lHE;
                                case 7:
                                    return this.gOqrBax;
                                case 8:
                                    return this.bzHsCEa;
                                case 9:
                                    return null;
                                default:
                                    throw new AssertionError(aAnYcst.name());
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:105:0x0184  */
                        /* JADX WARN: Code duplicated, block: B:108:0x01b4  */
                        /* JADX WARN: Code duplicated, block: B:111:0x01bf  */
                        /* JADX WARN: Code duplicated, block: B:113:0x01ce A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:114:0x01d0  */
                        /* JADX WARN: Code duplicated, block: B:115:0x01d7  */
                        /* JADX WARN: Code duplicated, block: B:116:0x01d9 A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:119:0x01e3 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:120:0x01e5 A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:129:0x01fe A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:143:0x022e A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:144:0x0230 A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:282:0x04c2  */
                        /* JADX WARN: Code duplicated, block: B:293:0x04d7  */
                        /* JADX WARN: Code duplicated, block: B:298:0x04e1  */
                        /* JADX WARN: Code duplicated, block: B:300:0x04e5  */
                        /* JADX WARN: Code duplicated, block: B:301:0x04e7  */
                        /* JADX WARN: Code duplicated, block: B:304:0x04ef  */
                        /* JADX WARN: Code duplicated, block: B:312:0x050d A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:313:0x050f  */
                        /* JADX WARN: Code duplicated, block: B:314:0x0514  */
                        /* JADX WARN: Code duplicated, block: B:316:0x0517  */
                        /* JADX WARN: Code duplicated, block: B:325:0x052e  */
                        /* JADX WARN: Code duplicated, block: B:32:0x0084  */
                        /* JADX WARN: Code duplicated, block: B:330:0x053c A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:350:0x0568  */
                        /* JADX WARN: Code duplicated, block: B:352:0x056f A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:35:0x008e  */
                        /* JADX WARN: Code duplicated, block: B:36:0x0092  */
                        /* JADX WARN: Code duplicated, block: B:371:0x05a8  */
                        /* JADX WARN: Code duplicated, block: B:378:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:381:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:38:0x0096  */
                        /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
                        /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:44:0x00a8 A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
                        /* JADX WARN: Code duplicated, block: B:48:0x00bb A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
                        /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
                        /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
                        /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
                        /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
                        /* JADX WARN: Code duplicated, block: B:70:0x0108  */
                        /* JADX WARN: Code duplicated, block: B:71:0x010a  */
                        /* JADX WARN: Code duplicated, block: B:73:0x010d  */
                        /* JADX WARN: Code duplicated, block: B:74:0x010f  */
                        /* JADX WARN: Code duplicated, block: B:81:0x011a  */
                        /* JADX WARN: Code duplicated, block: B:84:0x0124  */
                        /* JADX WARN: Code duplicated, block: B:87:0x0129  */
                        /* JADX WARN: Code duplicated, block: B:90:0x0132 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:91:0x0134  */
                        /* JADX WARN: Code duplicated, block: B:92:0x0138 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:93:0x013a  */
                        /* JADX WARN: Code duplicated, block: B:94:0x0142  */
                        /* JADX WARN: Code duplicated, block: B:96:0x0156  */
                        /* JADX WARN: Code duplicated, block: B:98:0x0159  */
                        public final void rjljd6i(olb60wb.LNd998w lNd998w, boolean z10, boolean z11, boolean z12, boolean z13, olb60wb.HicDZW hicDZW, olb60wb.HicDZW hicDZW2, AAnYcst aAnYcst, boolean z14, LNd998w lNd998w2, LNd998w lNd998w3, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, int i15, int i16, int i17, float f11, boolean z20) {
                            int i18;
                            boolean z21;
                            int i19;
                            int i20;
                            int i21;
                            int iMin;
                            int i22;
                            int i23;
                            int i24;
                            boolean z22;
                            LNd998w.AAnYcst aAnYcstQLLw0g;
                            LNd998w.AAnYcst aAnYcst2;
                            olb60wb.HicDZW hicDZWRJCQt16;
                            olb60wb.HicDZW hicDZWRJCQt17;
                            char c10;
                            char c11;
                            LNd998w lNd998w4;
                            boolean z23;
                            olb60wb.HicDZW hicDZW3;
                            boolean z24;
                            boolean z25;
                            int i25;
                            int i26;
                            boolean z26;
                            boolean z27;
                            N1vNRFSd n1vNRFSd;
                            olb60wb.HicDZW hicDZW4;
                            int i27;
                            boolean z28;
                            N1vNRFSd n1vNRFSd2;
                            N1vNRFSd n1vNRFSd3;
                            N1vNRFSd n1vNRFSd4;
                            int iMin2;
                            int i28;
                            int i29;
                            int iOsx7Pl0E;
                            int i30;
                            int i31;
                            int i32;
                            int i33;
                            int i34;
                            int i35;
                            int i36;
                            N1vNRFSd n1vNRFSd5;
                            int i37;
                            N1vNRFSd n1vNRFSd6;
                            lNd998w = lNd998w;
                            int i38 = i17;
                            olb60wb.HicDZW hicDZWRJCQt18 = lNd998w.rJCQt16(lNd998w2);
                            olb60wb.HicDZW hicDZWRJCQt19 = lNd998w.rJCQt16(lNd998w3);
                            olb60wb.HicDZW hicDZWRJCQt110 = lNd998w.rJCQt16(lNd998w2.zPJpxWz());
                            olb60wb.HicDZW hicDZWRJCQt111 = lNd998w.rJCQt16(lNd998w3.zPJpxWz());
                            olb60wb.LNd998w.c1pvtY();
                            boolean zYxejkub = lNd998w2.yxejkub();
                            boolean zYxejkub2 = lNd998w3.yxejkub();
                            boolean zYxejkub3 = this.jNLC3lHE.yxejkub();
                            int i39 = zYxejkub2 ? (zYxejkub ? 1 : 0) + 1 : zYxejkub ? 1 : 0;
                            if (zYxejkub3) {
                                i39++;
                            }
                            int i40 = z15 ? 3 : i14;
                            int i41 = MY3jR.aXYSYCVY[aAnYcst.ordinal()];
                            if (i41 != 1 && i41 != 2 && i41 != 3 && i41 == 4) {
                                i18 = i40;
                                z21 = i18 != 4;
                                i19 = this.q1ORKN;
                                if (i19 != -1 && z10) {
                                    this.q1ORKN = -1;
                                    i11 = i19;
                                    z21 = false;
                                }
                                i20 = this.uTIfLNK0;
                                if (i20 != -1 || z10) {
                                    i20 = i11;
                                } else {
                                    this.uTIfLNK0 = -1;
                                    z21 = false;
                                }
                                i21 = i20;
                                if (this.asrpyB == 8) {
                                    iMin = 0;
                                    z21 = false;
                                } else {
                                    iMin = i21;
                                }
                                if (!z20) {
                                    if (zYxejkub && !zYxejkub2 && !zYxejkub3) {
                                        lNd998w.osx7Pl0E(hicDZWRJCQt18, i10);
                                    } else if (zYxejkub && !zYxejkub2) {
                                        i22 = 8;
                                        lNd998w.ivfTYNl(hicDZWRJCQt18, hicDZWRJCQt110, lNd998w2.osx7Pl0E(), 8);
                                    }
                                    i22 = 8;
                                } else {
                                    i22 = 8;
                                }
                                if (!z21) {
                                    if (i39 == 2 && !z15 && (i18 == 1 || i18 == 0)) {
                                        int iMax = Math.max(i16, iMin);
                                        if (i38 > 0) {
                                            iMax = Math.min(i38, iMax);
                                        }
                                        lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, iMax, 8);
                                        z22 = false;
                                    } else {
                                        if (i16 == -2) {
                                            i23 = iMin;
                                        } else {
                                            i23 = i16;
                                        }
                                        if (i38 == -2) {
                                            i24 = iMin;
                                        } else {
                                            i24 = i38;
                                        }
                                        if (iMin > 0 && i18 != 1) {
                                            iMin = 0;
                                        }
                                        if (i23 > 0) {
                                            lNd998w.oZ7qYn(hicDZWRJCQt19, hicDZWRJCQt18, i23, 8);
                                            iMin = Math.max(iMin, i23);
                                        }
                                        if (i24 > 0) {
                                            if (z11 || i18 != 1) {
                                                lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt18, i24, 8);
                                            }
                                            iMin = Math.min(iMin, i24);
                                        }
                                        if (i18 == 1) {
                                            if (z11) {
                                                lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 8);
                                            } else if (z17) {
                                                lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 5);
                                                lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 8);
                                            } else {
                                                lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 5);
                                                lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 8);
                                            }
                                            hicDZWRJCQt19 = hicDZWRJCQt19;
                                            z22 = z21;
                                            hicDZWRJCQt111 = hicDZWRJCQt111;
                                            z13 = z13;
                                            i23 = i23;
                                            i38 = i24;
                                            i39 = i39 == true ? 1 : 0;
                                        } else {
                                            if (i18 == 2) {
                                                aAnYcstQLLw0g = lNd998w2.qLLw0g();
                                                aAnYcst2 = LNd998w.AAnYcst.TOP;
                                                if (aAnYcstQLLw0g != aAnYcst2 || lNd998w2.qLLw0g() == LNd998w.AAnYcst.BOTTOM) {
                                                    hicDZWRJCQt16 = lNd998w.rJCQt16(this.htsFy.rJCQt16(aAnYcst2));
                                                    hicDZWRJCQt17 = lNd998w.rJCQt16(this.htsFy.rJCQt16(LNd998w.AAnYcst.BOTTOM));
                                                } else {
                                                    hicDZWRJCQt16 = lNd998w.rJCQt16(this.htsFy.rJCQt16(LNd998w.AAnYcst.LEFT));
                                                    hicDZWRJCQt17 = lNd998w.rJCQt16(this.htsFy.rJCQt16(LNd998w.AAnYcst.RIGHT));
                                                }
                                                olb60wb.HicDZW hicDZW5 = hicDZWRJCQt17;
                                                hicDZWRJCQt19 = hicDZWRJCQt19;
                                                lNd998w.zDWsfFRp(lNd998w.jAM6dcNA().qLLw0g(hicDZWRJCQt19, hicDZWRJCQt18, hicDZW5, hicDZWRJCQt16, f11));
                                                if (z11) {
                                                    z21 = false;
                                                }
                                                z22 = z21;
                                                z13 = z13;
                                            } else {
                                                hicDZWRJCQt19 = hicDZWRJCQt19;
                                                z22 = z21;
                                                z13 = true;
                                            }
                                            i38 = i24;
                                        }
                                    }
                                    if (z20) {
                                        c10 = 1;
                                        c11 = 2;
                                    } else {
                                        if (z17) {
                                            if (zYxejkub && !zYxejkub2 && !zYxejkub3) {
                                                i29 = 5;
                                                z28 = z11;
                                                i37 = i29;
                                            } else if (zYxejkub || zYxejkub2) {
                                                if (zYxejkub && zYxejkub2) {
                                                    lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt111, -lNd998w3.osx7Pl0E(), 8);
                                                    if (z11) {
                                                        if (this.zPJpxWz && hicDZWRJCQt18.vskcqLTQ && (n1vNRFSd5 = this.htsFy) != null) {
                                                            XbU7b xbU7b = (XbU7b) n1vNRFSd5;
                                                            if (z10) {
                                                                xbU7b.wsnPLH(lNd998w2);
                                                            } else {
                                                                xbU7b.vY04b(lNd998w2);
                                                            }
                                                        } else {
                                                            i29 = 5;
                                                            lNd998w.oZ7qYn(hicDZWRJCQt18, hicDZW, 0, 5);
                                                        }
                                                    }
                                                    z28 = z11;
                                                    i37 = i29;
                                                } else {
                                                    if (!zYxejkub && zYxejkub2) {
                                                        N1vNRFSd n1vNRFSd7 = lNd998w2.osx7Pl0E.zDWsfFRp;
                                                        N1vNRFSd n1vNRFSd8 = lNd998w3.osx7Pl0E.zDWsfFRp;
                                                        N1vNRFSd n1vNRFSdYdGaB1bU = ydGaB1bU();
                                                        int i42 = 6;
                                                        if (!z22) {
                                                            z23 = true;
                                                            if (hicDZWRJCQt110.vskcqLTQ && hicDZWRJCQt111.vskcqLTQ) {
                                                                olb60wb.HicDZW hicDZW6 = hicDZWRJCQt111;
                                                                lNd998w.eLbhX59K(hicDZWRJCQt18, hicDZWRJCQt110, lNd998w2.osx7Pl0E(), f10, hicDZW6, hicDZWRJCQt19, lNd998w3.osx7Pl0E(), 8);
                                                                if (z11 && z13) {
                                                                    int iOsx7Pl0E2 = lNd998w3.osx7Pl0E != null ? lNd998w3.osx7Pl0E() : 0;
                                                                    if (hicDZW6 != hicDZW2) {
                                                                        lNd998w.oZ7qYn(hicDZW2, hicDZWRJCQt19, iOsx7Pl0E2, 5);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            olb60wb.HicDZW hicDZW7 = hicDZWRJCQt111;
                                                            hicDZWRJCQt18 = hicDZWRJCQt18;
                                                            hicDZW3 = hicDZW7;
                                                            lNd998w = lNd998w;
                                                            hicDZWRJCQt110 = hicDZWRJCQt110;
                                                            z24 = true;
                                                            z25 = true;
                                                            i42 = 6;
                                                            i25 = 5;
                                                            i26 = 4;
                                                            z26 = false;
                                                        } else if (i18 == 0) {
                                                            if (i38 != 0 || i23 != 0) {
                                                                i35 = 5;
                                                                i36 = 5;
                                                                z25 = true;
                                                                z26 = false;
                                                                z24 = true;
                                                            } else if (hicDZWRJCQt110.vskcqLTQ && hicDZWRJCQt111.vskcqLTQ) {
                                                                lNd998w.ivfTYNl(hicDZWRJCQt18, hicDZWRJCQt110, lNd998w2.osx7Pl0E(), 8);
                                                                lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt111, -lNd998w3.osx7Pl0E(), 8);
                                                                return;
                                                            } else {
                                                                i35 = 8;
                                                                i36 = 8;
                                                                z25 = false;
                                                                z26 = true;
                                                                z24 = false;
                                                            }
                                                            if ((n1vNRFSd7 instanceof nxhfvpq.MY3jR) || (n1vNRFSd8 instanceof nxhfvpq.MY3jR)) {
                                                                hicDZW3 = hicDZWRJCQt111;
                                                                z23 = true;
                                                                i26 = 4;
                                                            } else {
                                                                hicDZW3 = hicDZWRJCQt111;
                                                                i26 = i36;
                                                                z23 = true;
                                                            }
                                                            i25 = i35;
                                                            hicDZWRJCQt110 = hicDZWRJCQt110;
                                                            i42 = 6;
                                                        } else {
                                                            if (i18 == 2) {
                                                                if ((n1vNRFSd7 instanceof nxhfvpq.MY3jR) || (n1vNRFSd8 instanceof nxhfvpq.MY3jR)) {
                                                                    hicDZW3 = hicDZWRJCQt111;
                                                                    z23 = true;
                                                                    i26 = 4;
                                                                } else {
                                                                    hicDZW3 = hicDZWRJCQt111;
                                                                    z23 = true;
                                                                    i26 = 5;
                                                                }
                                                                i25 = 5;
                                                            } else if (i18 == 1) {
                                                                olb60wb.HicDZW hicDZW8 = hicDZWRJCQt111;
                                                                hicDZWRJCQt18 = hicDZWRJCQt18;
                                                                hicDZW3 = hicDZW8;
                                                                hicDZWRJCQt110 = hicDZWRJCQt110;
                                                                i42 = 6;
                                                                z23 = true;
                                                                i26 = 4;
                                                                i25 = 8;
                                                            } else if (i18 != 3) {
                                                                z23 = true;
                                                                olb60wb.HicDZW hicDZW9 = hicDZWRJCQt111;
                                                                hicDZWRJCQt18 = hicDZWRJCQt18;
                                                                hicDZW3 = hicDZW9;
                                                                lNd998w = lNd998w;
                                                                hicDZWRJCQt110 = hicDZWRJCQt110;
                                                                i42 = 6;
                                                                i26 = 4;
                                                                i25 = 5;
                                                                z24 = false;
                                                                z25 = false;
                                                                z26 = false;
                                                            } else if (this.egsKh == -1) {
                                                                if (z18) {
                                                                    olb60wb.HicDZW hicDZW10 = hicDZWRJCQt111;
                                                                    hicDZWRJCQt18 = hicDZWRJCQt18;
                                                                    hicDZW3 = hicDZW10;
                                                                    lNd998w = lNd998w;
                                                                    hicDZWRJCQt110 = hicDZWRJCQt110;
                                                                    z23 = true;
                                                                    i42 = z11 ? 5 : 4;
                                                                } else {
                                                                    olb60wb.HicDZW hicDZW11 = hicDZWRJCQt111;
                                                                    hicDZWRJCQt18 = hicDZWRJCQt18;
                                                                    hicDZW3 = hicDZW11;
                                                                    lNd998w = lNd998w;
                                                                    hicDZWRJCQt110 = hicDZWRJCQt110;
                                                                    z23 = true;
                                                                    i42 = 8;
                                                                }
                                                                i26 = 5;
                                                                i25 = 8;
                                                                z24 = true;
                                                                z25 = true;
                                                                z26 = true;
                                                            } else {
                                                                if (z15) {
                                                                    if (i15 != 2) {
                                                                        z23 = true;
                                                                        if (i15 != 1) {
                                                                            i33 = 8;
                                                                            i34 = 5;
                                                                        }
                                                                        hicDZW3 = hicDZWRJCQt111;
                                                                        i25 = i33;
                                                                        i26 = i34;
                                                                        z24 = z23;
                                                                        z25 = z24;
                                                                        z26 = z25;
                                                                    } else {
                                                                        z23 = true;
                                                                    }
                                                                    i33 = 5;
                                                                    i34 = 4;
                                                                    hicDZW3 = hicDZWRJCQt111;
                                                                    i25 = i33;
                                                                    i26 = i34;
                                                                    z24 = z23;
                                                                    z25 = z24;
                                                                    z26 = z25;
                                                                } else {
                                                                    z23 = true;
                                                                    if (i38 > 0) {
                                                                        hicDZW3 = hicDZWRJCQt111;
                                                                        z24 = true;
                                                                        z25 = true;
                                                                        z26 = true;
                                                                        i26 = 5;
                                                                    } else if (i38 != 0 || i23 != 0) {
                                                                        hicDZW3 = hicDZWRJCQt111;
                                                                        z24 = true;
                                                                        z25 = true;
                                                                        z26 = true;
                                                                        i26 = 4;
                                                                    } else if (z18) {
                                                                        hicDZW3 = hicDZWRJCQt111;
                                                                        i25 = (n1vNRFSd7 == n1vNRFSdYdGaB1bU || n1vNRFSd8 == n1vNRFSdYdGaB1bU) ? 5 : 4;
                                                                        z24 = true;
                                                                        z25 = true;
                                                                        z26 = true;
                                                                        i26 = 4;
                                                                    } else {
                                                                        hicDZW3 = hicDZWRJCQt111;
                                                                        z24 = true;
                                                                        z25 = true;
                                                                        z26 = true;
                                                                        i26 = 8;
                                                                    }
                                                                    i25 = 5;
                                                                }
                                                                lNd998w = lNd998w;
                                                            }
                                                            z24 = true;
                                                            z25 = true;
                                                            z26 = false;
                                                        }
                                                        if (z24 && hicDZWRJCQt110 == hicDZW3 && n1vNRFSd7 != n1vNRFSdYdGaB1bU) {
                                                            z24 = false;
                                                            z27 = false;
                                                        } else {
                                                            z27 = z23;
                                                        }
                                                        if (z25) {
                                                            if (z22 || z16 || z18 || hicDZWRJCQt110 != hicDZW || hicDZW3 != hicDZW2) {
                                                                i32 = i42;
                                                                z28 = z11;
                                                            } else {
                                                                i32 = 8;
                                                                z28 = false;
                                                                i25 = 8;
                                                                z27 = false;
                                                            }
                                                            olb60wb.HicDZW hicDZW12 = hicDZWRJCQt18;
                                                            n1vNRFSd = n1vNRFSdYdGaB1bU;
                                                            i27 = 8;
                                                            olb60wb.HicDZW hicDZW13 = hicDZWRJCQt19;
                                                            lNd998w.eLbhX59K(hicDZW12, hicDZWRJCQt110, lNd998w2.osx7Pl0E(), f10, hicDZW3, hicDZW13, lNd998w3.osx7Pl0E(), i32);
                                                            olb60wb.HicDZW hicDZW14 = hicDZW3;
                                                            hicDZW4 = hicDZW12;
                                                            hicDZWRJCQt111 = hicDZW14;
                                                            hicDZWRJCQt19 = hicDZW13;
                                                        } else {
                                                            hicDZWRJCQt111 = hicDZW3;
                                                            n1vNRFSd = n1vNRFSdYdGaB1bU;
                                                            z23 = z23;
                                                            hicDZW4 = hicDZWRJCQt18;
                                                            i27 = 8;
                                                            z28 = z11;
                                                        }
                                                        if (this.asrpyB == i27 && !lNd998w3.uTIfLNK0()) {
                                                            return;
                                                        }
                                                        if (z24) {
                                                            if (!z28 || hicDZWRJCQt110 == hicDZWRJCQt111 || z22) {
                                                                n1vNRFSd2 = n1vNRFSd7;
                                                                n1vNRFSd3 = n1vNRFSd8;
                                                            } else {
                                                                n1vNRFSd2 = n1vNRFSd7;
                                                                if (n1vNRFSd2 instanceof nxhfvpq.MY3jR) {
                                                                    n1vNRFSd3 = n1vNRFSd8;
                                                                } else {
                                                                    n1vNRFSd3 = n1vNRFSd8;
                                                                    if (n1vNRFSd3 instanceof nxhfvpq.MY3jR) {
                                                                    }
                                                                    lNd998w.oZ7qYn(hicDZW4, hicDZWRJCQt110, lNd998w2.osx7Pl0E(), i31);
                                                                    lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt111, -lNd998w3.osx7Pl0E(), i31);
                                                                    i25 = i31;
                                                                }
                                                                i31 = 6;
                                                                lNd998w.oZ7qYn(hicDZW4, hicDZWRJCQt110, lNd998w2.osx7Pl0E(), i31);
                                                                lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt111, -lNd998w3.osx7Pl0E(), i31);
                                                                i25 = i31;
                                                            }
                                                            i31 = i25;
                                                            lNd998w.oZ7qYn(hicDZW4, hicDZWRJCQt110, lNd998w2.osx7Pl0E(), i31);
                                                            lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt111, -lNd998w3.osx7Pl0E(), i31);
                                                            i25 = i31;
                                                        } else {
                                                            n1vNRFSd2 = n1vNRFSd7;
                                                            n1vNRFSd3 = n1vNRFSd8;
                                                        }
                                                        if (!z28 || !z19 || (n1vNRFSd2 instanceof nxhfvpq.MY3jR) || (n1vNRFSd3 instanceof nxhfvpq.MY3jR)) {
                                                            n1vNRFSd4 = n1vNRFSd;
                                                        } else {
                                                            n1vNRFSd4 = n1vNRFSd;
                                                            if (n1vNRFSd3 != n1vNRFSd4) {
                                                                iMin2 = 6;
                                                                i28 = 6;
                                                            }
                                                            if (z23) {
                                                                if (z26 && (!z18 || z12)) {
                                                                    if (n1vNRFSd2 != n1vNRFSd4 && n1vNRFSd3 != n1vNRFSd4) {
                                                                        i42 = iMin2;
                                                                    }
                                                                    if ((n1vNRFSd2 instanceof GU39Hcg) || (n1vNRFSd3 instanceof GU39Hcg)) {
                                                                        i42 = 5;
                                                                    }
                                                                    if ((n1vNRFSd2 instanceof nxhfvpq.MY3jR) || (n1vNRFSd3 instanceof nxhfvpq.MY3jR)) {
                                                                        i42 = 5;
                                                                    }
                                                                    if (z18) {
                                                                        i30 = 5;
                                                                    } else {
                                                                        i30 = i42;
                                                                    }
                                                                    iMin2 = Math.max(i30, iMin2);
                                                                }
                                                                if (z28) {
                                                                    iMin2 = Math.min(i28, iMin2);
                                                                    if (z15 && !z18 && (n1vNRFSd2 == n1vNRFSd4 || n1vNRFSd3 == n1vNRFSd4)) {
                                                                        iMin2 = 4;
                                                                    }
                                                                }
                                                                lNd998w.ivfTYNl(hicDZW4, hicDZWRJCQt110, lNd998w2.osx7Pl0E(), iMin2);
                                                                lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt111, -lNd998w3.osx7Pl0E(), iMin2);
                                                            }
                                                            if (z28) {
                                                                if (hicDZW == hicDZWRJCQt110) {
                                                                    iOsx7Pl0E = lNd998w2.osx7Pl0E();
                                                                } else {
                                                                    iOsx7Pl0E = 0;
                                                                }
                                                                if (hicDZWRJCQt110 != hicDZW) {
                                                                    lNd998w.oZ7qYn(hicDZW4, hicDZW, iOsx7Pl0E, 5);
                                                                }
                                                            }
                                                            if (z28 || !z22 || i12 != 0 || i23 != 0) {
                                                                i29 = 5;
                                                            } else if (z22 && i18 == 3) {
                                                                lNd998w.oZ7qYn(hicDZWRJCQt19, hicDZW4, 0, 8);
                                                                i29 = 5;
                                                            } else {
                                                                i29 = 5;
                                                                lNd998w.oZ7qYn(hicDZWRJCQt19, hicDZW4, 0, 5);
                                                            }
                                                        }
                                                        iMin2 = i26;
                                                        i28 = i25;
                                                        z23 = z27;
                                                        if (z23) {
                                                            if (z26) {
                                                                if (n1vNRFSd2 != n1vNRFSd4) {
                                                                    i42 = iMin2;
                                                                }
                                                                if (n1vNRFSd2 instanceof GU39Hcg) {
                                                                    i42 = 5;
                                                                } else {
                                                                    i42 = 5;
                                                                }
                                                                if (n1vNRFSd2 instanceof nxhfvpq.MY3jR) {
                                                                    i42 = 5;
                                                                } else {
                                                                    i42 = 5;
                                                                }
                                                                if (z18) {
                                                                    i30 = 5;
                                                                } else {
                                                                    i30 = i42;
                                                                }
                                                                iMin2 = Math.max(i30, iMin2);
                                                            }
                                                            if (z28) {
                                                                iMin2 = Math.min(i28, iMin2);
                                                                if (z15) {
                                                                    iMin2 = 4;
                                                                }
                                                            }
                                                            lNd998w.ivfTYNl(hicDZW4, hicDZWRJCQt110, lNd998w2.osx7Pl0E(), iMin2);
                                                            lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt111, -lNd998w3.osx7Pl0E(), iMin2);
                                                        }
                                                        if (z28) {
                                                            if (hicDZW == hicDZWRJCQt110) {
                                                                iOsx7Pl0E = lNd998w2.osx7Pl0E();
                                                            } else {
                                                                iOsx7Pl0E = 0;
                                                            }
                                                            if (hicDZWRJCQt110 != hicDZW) {
                                                                lNd998w.oZ7qYn(hicDZW4, hicDZW, iOsx7Pl0E, 5);
                                                            }
                                                        }
                                                        if (z28) {
                                                            i29 = 5;
                                                        } else {
                                                            i29 = 5;
                                                        }
                                                    }
                                                    i37 = i29;
                                                }
                                                i29 = 5;
                                                z28 = z11;
                                                i37 = i29;
                                            } else {
                                                i37 = (z11 && (lNd998w2.osx7Pl0E.zDWsfFRp instanceof nxhfvpq.MY3jR)) ? 8 : 5;
                                                z28 = z11;
                                                hicDZW2 = hicDZW2;
                                                hicDZWRJCQt111 = hicDZWRJCQt111;
                                            }
                                            if (z28 || !z13) {
                                                return;
                                            }
                                            int iOsx7Pl0E3 = lNd998w3.osx7Pl0E != null ? lNd998w3.osx7Pl0E() : 0;
                                            if (hicDZWRJCQt111 != hicDZW2) {
                                                if (!this.zPJpxWz || !hicDZWRJCQt19.vskcqLTQ || (n1vNRFSd6 = this.htsFy) == null) {
                                                    lNd998w.oZ7qYn(hicDZW2, hicDZWRJCQt19, iOsx7Pl0E3, i37);
                                                    return;
                                                }
                                                XbU7b xbU7b2 = (XbU7b) n1vNRFSd6;
                                                if (z10) {
                                                    xbU7b2.q621agW(lNd998w3);
                                                    return;
                                                } else {
                                                    xbU7b2.ueK9oLv(lNd998w3);
                                                    return;
                                                }
                                            }
                                            return;
                                        }
                                        c11 = 2;
                                        c10 = 1;
                                    }
                                    if (i39 >= c11 && z11 && z13) {
                                        lNd998w.oZ7qYn(hicDZWRJCQt18, hicDZW, 0, 8);
                                        char c12 = (z10 || this.yiLiUsMh.osx7Pl0E == null) ? c10 : (char) 0;
                                        if (!z10 && (lNd998w4 = this.yiLiUsMh.osx7Pl0E) != null) {
                                            N1vNRFSd n1vNRFSd9 = lNd998w4.zDWsfFRp;
                                            if (n1vNRFSd9.baBvqf != 0.0f) {
                                                AAnYcst[] aAnYcstArr = n1vNRFSd9.oqgjooY;
                                                AAnYcst aAnYcst3 = aAnYcstArr[0];
                                                AAnYcst aAnYcst4 = AAnYcst.MATCH_CONSTRAINT;
                                                if (aAnYcst3 == aAnYcst4 && aAnYcstArr[c10] == aAnYcst4) {
                                                    c12 = c10;
                                                } else {
                                                    c12 = 0;
                                                }
                                            } else {
                                                c12 = 0;
                                            }
                                        }
                                        if (c12 != 0) {
                                            lNd998w.oZ7qYn(hicDZW2, hicDZWRJCQt19, 0, 8);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (z14) {
                                    lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, 0, 3);
                                    if (i12 > 0) {
                                        lNd998w.oZ7qYn(hicDZWRJCQt19, hicDZWRJCQt18, i12, 8);
                                    }
                                    if (i13 < Integer.MAX_VALUE) {
                                        lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt18, i13, 8);
                                    }
                                } else {
                                    lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, iMin, i22);
                                }
                                z22 = z21;
                                i23 = i16;
                                if (z20) {
                                    c10 = 1;
                                    c11 = 2;
                                } else {
                                    if (z17) {
                                        if (zYxejkub) {
                                            if (zYxejkub) {
                                            }
                                            if (zYxejkub) {
                                                if (!zYxejkub) {
                                                }
                                                i29 = 5;
                                                z28 = z11;
                                            } else {
                                                if (!zYxejkub) {
                                                }
                                                i29 = 5;
                                                z28 = z11;
                                            }
                                            i37 = i29;
                                        } else {
                                            if (zYxejkub) {
                                            }
                                            if (zYxejkub) {
                                                if (!zYxejkub) {
                                                }
                                                i29 = 5;
                                                z28 = z11;
                                            } else {
                                                if (!zYxejkub) {
                                                }
                                                i29 = 5;
                                                z28 = z11;
                                            }
                                            i37 = i29;
                                        }
                                        if (z28) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    c11 = 2;
                                    c10 = 1;
                                }
                                if (i39 >= c11) {
                                }
                            }
                            i18 = i40;
                            i19 = this.q1ORKN;
                            if (i19 != -1) {
                                this.q1ORKN = -1;
                                i11 = i19;
                                z21 = false;
                            }
                            i20 = this.uTIfLNK0;
                            if (i20 != -1) {
                                i20 = i11;
                            } else {
                                i20 = i11;
                            }
                            i21 = i20;
                            if (this.asrpyB == 8) {
                                iMin = 0;
                                z21 = false;
                            } else {
                                iMin = i21;
                            }
                            if (!z20) {
                                i22 = 8;
                            } else if (zYxejkub) {
                                if (zYxejkub) {
                                    i22 = 8;
                                } else {
                                    i22 = 8;
                                }
                            } else if (zYxejkub) {
                                i22 = 8;
                            } else {
                                i22 = 8;
                            }
                            if (!z21) {
                                if (i39 == 2) {
                                }
                                if (i16 == -2) {
                                    i23 = iMin;
                                } else {
                                    i23 = i16;
                                }
                                if (i38 == -2) {
                                    i24 = iMin;
                                } else {
                                    i24 = i38;
                                }
                                if (iMin > 0) {
                                    iMin = 0;
                                }
                                if (i23 > 0) {
                                    lNd998w.oZ7qYn(hicDZWRJCQt19, hicDZWRJCQt18, i23, 8);
                                    iMin = Math.max(iMin, i23);
                                }
                                if (i24 > 0) {
                                    if (z11) {
                                        lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt18, i24, 8);
                                    } else {
                                        lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt18, i24, 8);
                                    }
                                    iMin = Math.min(iMin, i24);
                                }
                                if (i18 == 1) {
                                    if (z11) {
                                        lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 8);
                                    } else if (z17) {
                                        lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 5);
                                        lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 8);
                                    } else {
                                        lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 5);
                                        lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt18, iMin, 8);
                                    }
                                    hicDZWRJCQt19 = hicDZWRJCQt19;
                                    z22 = z21;
                                    hicDZWRJCQt111 = hicDZWRJCQt111;
                                    z13 = z13;
                                    i23 = i23;
                                    i38 = i24;
                                    i39 = i39 == true ? 1 : 0;
                                } else {
                                    if (i18 == 2) {
                                        aAnYcstQLLw0g = lNd998w2.qLLw0g();
                                        aAnYcst2 = LNd998w.AAnYcst.TOP;
                                        if (aAnYcstQLLw0g != aAnYcst2) {
                                            hicDZWRJCQt16 = lNd998w.rJCQt16(this.htsFy.rJCQt16(aAnYcst2));
                                            hicDZWRJCQt17 = lNd998w.rJCQt16(this.htsFy.rJCQt16(LNd998w.AAnYcst.BOTTOM));
                                        } else {
                                            hicDZWRJCQt16 = lNd998w.rJCQt16(this.htsFy.rJCQt16(aAnYcst2));
                                            hicDZWRJCQt17 = lNd998w.rJCQt16(this.htsFy.rJCQt16(LNd998w.AAnYcst.BOTTOM));
                                        }
                                        olb60wb.HicDZW hicDZW15 = hicDZWRJCQt17;
                                        hicDZWRJCQt19 = hicDZWRJCQt19;
                                        lNd998w.zDWsfFRp(lNd998w.jAM6dcNA().qLLw0g(hicDZWRJCQt19, hicDZWRJCQt18, hicDZW15, hicDZWRJCQt16, f11));
                                        if (z11) {
                                            z21 = false;
                                        }
                                        z22 = z21;
                                        z13 = z13;
                                    } else {
                                        hicDZWRJCQt19 = hicDZWRJCQt19;
                                        z22 = z21;
                                        z13 = true;
                                    }
                                    i38 = i24;
                                }
                                if (z20) {
                                    c10 = 1;
                                    c11 = 2;
                                } else {
                                    if (z17) {
                                        if (zYxejkub) {
                                            if (zYxejkub) {
                                            }
                                            if (zYxejkub) {
                                                if (!zYxejkub) {
                                                }
                                                i29 = 5;
                                                z28 = z11;
                                            } else {
                                                if (!zYxejkub) {
                                                }
                                                i29 = 5;
                                                z28 = z11;
                                            }
                                            i37 = i29;
                                        } else {
                                            if (zYxejkub) {
                                            }
                                            if (zYxejkub) {
                                                if (!zYxejkub) {
                                                }
                                                i29 = 5;
                                                z28 = z11;
                                            } else {
                                                if (!zYxejkub) {
                                                }
                                                i29 = 5;
                                                z28 = z11;
                                            }
                                            i37 = i29;
                                        }
                                        if (z28) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    c11 = 2;
                                    c10 = 1;
                                }
                                if (i39 >= c11) {
                                }
                            }
                            if (z14) {
                                lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, 0, 3);
                                if (i12 > 0) {
                                    lNd998w.oZ7qYn(hicDZWRJCQt19, hicDZWRJCQt18, i12, 8);
                                }
                                if (i13 < Integer.MAX_VALUE) {
                                    lNd998w.zPJpxWz(hicDZWRJCQt19, hicDZWRJCQt18, i13, 8);
                                }
                            } else {
                                lNd998w.ivfTYNl(hicDZWRJCQt19, hicDZWRJCQt18, iMin, i22);
                            }
                            z22 = z21;
                            i23 = i16;
                            if (z20) {
                                c10 = 1;
                                c11 = 2;
                            } else {
                                if (z17) {
                                    if (zYxejkub) {
                                        if (zYxejkub) {
                                        }
                                        if (zYxejkub) {
                                            if (!zYxejkub) {
                                            }
                                            i29 = 5;
                                            z28 = z11;
                                        } else {
                                            if (!zYxejkub) {
                                            }
                                            i29 = 5;
                                            z28 = z11;
                                        }
                                        i37 = i29;
                                    } else {
                                        if (zYxejkub) {
                                        }
                                        if (zYxejkub) {
                                            if (!zYxejkub) {
                                            }
                                            i29 = 5;
                                            z28 = z11;
                                        } else {
                                            if (!zYxejkub) {
                                            }
                                            i29 = 5;
                                            z28 = z11;
                                        }
                                        i37 = i29;
                                    }
                                    if (z28) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                c11 = 2;
                                c10 = 1;
                            }
                            if (i39 >= c11) {
                            }
                        }

                        public final void rrOpSI(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11) {
                            sb2.append(str);
                            sb2.append(" :  {\n");
                            rE2D9ww(sb2, "      size", i10, 0);
                            rE2D9ww(sb2, "      min", i11, 0);
                            rE2D9ww(sb2, "      max", i12, IntCompanionObject.MAX_VALUE);
                            rE2D9ww(sb2, "      matchMin", i14, 0);
                            rE2D9ww(sb2, "      matchDef", i15, 0);
                            nZaGFW(sb2, "      matchPercent", f10, 1.0f);
                            sb2.append("    },\n");
                        }

                        public float rtsRj(int i10) {
                            if (i10 == 0) {
                                return this.rCZ0V;
                            }
                            if (i10 == 1) {
                                return this.pGHyP;
                            }
                            return -1.0f;
                        }

                        public void rxiMtKDl(AAnYcst aAnYcst) {
                            this.oqgjooY[0] = aAnYcst;
                        }

                        public AAnYcst sMxPLer(int i10) {
                            if (i10 == 0) {
                                return wtGiK9b();
                            }
                            if (i10 == 1) {
                                return jNLC3lHE();
                            }
                            return null;
                        }

                        public VI3TfJlk sVizei(int i10) {
                            if (i10 == 0) {
                                return this.ivfTYNl;
                            }
                            if (i10 == 1) {
                                return this.osx7Pl0E;
                            }
                            return null;
                        }

                        public void sgCXktTD() {
                            this.mTWLV = false;
                            this.rJCQt16 = false;
                            this.jAM6dcNA = false;
                            this.rtsRj = false;
                            int size = this.wZvYQ.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                ((LNd998w) this.wZvYQ.get(i10)).jAM6dcNA();
                            }
                        }

                        public N1vNRFSd sgXstV(int i10) {
                            LNd998w lNd998w;
                            LNd998w lNd998w2;
                            if (i10 != 0) {
                                if (i10 == 1 && (lNd998w2 = (lNd998w = this.hOK23P5).osx7Pl0E) != null && lNd998w2.osx7Pl0E == lNd998w) {
                                    return lNd998w2.zDWsfFRp;
                                }
                                return null;
                            }
                            LNd998w lNd998w3 = this.rrOpSI;
                            LNd998w lNd998w4 = lNd998w3.osx7Pl0E;
                            if (lNd998w4 == null || lNd998w4.osx7Pl0E != lNd998w3) {
                                return null;
                            }
                            return lNd998w4.zDWsfFRp;
                        }

                        public final boolean supclA(int i10) {
                            LNd998w lNd998w;
                            LNd998w lNd998w2;
                            int i11 = i10 * 2;
                            LNd998w[] lNd998wArr = this.kOOHmYh;
                            LNd998w lNd998w3 = lNd998wArr[i11];
                            LNd998w lNd998w4 = lNd998w3.osx7Pl0E;
                            return (lNd998w4 == null || lNd998w4.osx7Pl0E == lNd998w3 || (lNd998w2 = (lNd998w = lNd998wArr[i11 + 1]).osx7Pl0E) == null || lNd998w2.osx7Pl0E != lNd998w) ? false : true;
                        }

                        public void sxIF4R1(float f10) {
                            this.rCZ0V = f10;
                        }

                        public void tF6en9aP(int i10) {
                            this.dhljW = i10;
                            int i11 = this.yRhi0ouT;
                            if (i10 < i11) {
                                this.dhljW = i11;
                            }
                        }

                        public void tLvuDX9(boolean z10, boolean z11) {
                            int i10;
                            int i11;
                            boolean zQLLw0g = z10 & this.ivfTYNl.qLLw0g();
                            boolean zQLLw0g2 = z11 & this.osx7Pl0E.qLLw0g();
                            rygu31.Bv3FS bv3FS = this.ivfTYNl;
                            int i12 = bv3FS.oZ7qYn.dUI84;
                            rygu31.SFMiYa sFMiYa = this.osx7Pl0E;
                            int i13 = sFMiYa.oZ7qYn.dUI84;
                            int i14 = bv3FS.rjljd6i.dUI84;
                            int i15 = sFMiYa.rjljd6i.dUI84;
                            int i16 = i15 - i13;
                            if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
                                i14 = 0;
                                i12 = 0;
                                i15 = 0;
                                i13 = 0;
                            }
                            int i17 = i14 - i12;
                            int i18 = i15 - i13;
                            if (zQLLw0g) {
                                this.oFBLnx7 = i12;
                            }
                            if (zQLLw0g2) {
                                this.gbFHS2 = i13;
                            }
                            if (this.asrpyB == 8) {
                                this.dhljW = 0;
                                this.pXVfQS = 0;
                                return;
                            }
                            if (zQLLw0g) {
                                if (this.oqgjooY[0] == AAnYcst.FIXED && i17 < (i11 = this.dhljW)) {
                                    i17 = i11;
                                }
                                this.dhljW = i17;
                                int i19 = this.yRhi0ouT;
                                if (i17 < i19) {
                                    this.dhljW = i19;
                                }
                            }
                            if (zQLLw0g2) {
                                if (this.oqgjooY[1] == AAnYcst.FIXED && i18 < (i10 = this.pXVfQS)) {
                                    i18 = i10;
                                }
                                this.pXVfQS = i18;
                                int i20 = this.iQPti;
                                if (i18 < i20) {
                                    this.pXVfQS = i20;
                                }
                            }
                        }

                        public void tV9jQB5(int i10) {
                            this.pXVfQS = i10;
                            int i11 = this.iQPti;
                            if (i10 < i11) {
                                this.pXVfQS = i11;
                            }
                        }

                        public String toString() {
                            String str;
                            StringBuilder sb2 = new StringBuilder();
                            String str2 = "";
                            if (this.cNOKsX != null) {
                                str = "type: " + this.cNOKsX + " ";
                            } else {
                                str = "";
                            }
                            sb2.append(str);
                            if (this.pIeOLUO0 != null) {
                                str2 = "id: " + this.pIeOLUO0 + " ";
                            }
                            sb2.append(str2);
                            sb2.append("(");
                            sb2.append(this.oFBLnx7);
                            sb2.append(", ");
                            sb2.append(this.gbFHS2);
                            sb2.append(") - (");
                            sb2.append(this.dhljW);
                            sb2.append(" x ");
                            sb2.append(this.pXVfQS);
                            sb2.append(")");
                            return sb2.toString();
                        }

                        public void u4hrVG5i() {
                            aB0u11();
                            kuaYnerb(elpzZmY);
                            sxIF4R1(elpzZmY);
                        }

                        public void uTIfLNK0(N1vNRFSd n1vNRFSd, float f10, int i10) {
                            LNd998w.AAnYcst aAnYcst = LNd998w.AAnYcst.CENTER;
                            gbFHS2(aAnYcst, n1vNRFSd, aAnYcst, i10, 0);
                            this.f4bPf = f10;
                        }

                        public void uYRSwDm(N1vNRFSd n1vNRFSd, HashMap map) {
                            this.oyaOvpOs = n1vNRFSd.oyaOvpOs;
                            this.n84TFkA9 = n1vNRFSd.n84TFkA9;
                            this.sMxPLer = n1vNRFSd.sMxPLer;
                            this.c1pvtY = n1vNRFSd.c1pvtY;
                            int[] iArr = this.eImdmIyv;
                            int[] iArr2 = n1vNRFSd.eImdmIyv;
                            iArr[0] = iArr2[0];
                            iArr[1] = iArr2[1];
                            this.mK94T = n1vNRFSd.mK94T;
                            this.eTQUrp = n1vNRFSd.eTQUrp;
                            this.wtGiK9b = n1vNRFSd.wtGiK9b;
                            this.jdF33N = n1vNRFSd.jdF33N;
                            this.gA0EO = n1vNRFSd.gA0EO;
                            this.fk0tr = n1vNRFSd.fk0tr;
                            this.z3luKc = n1vNRFSd.z3luKc;
                            this.egsKh = n1vNRFSd.egsKh;
                            this.ceTXybVl = n1vNRFSd.ceTXybVl;
                            int[] iArr3 = n1vNRFSd.d3penA;
                            this.d3penA = Arrays.copyOf(iArr3, iArr3.length);
                            this.f4bPf = n1vNRFSd.f4bPf;
                            this.myMyVU = n1vNRFSd.myMyVU;
                            this.sgXstV = n1vNRFSd.sgXstV;
                            this.sVizei.rJCQt16();
                            this.m7KrVcu.rJCQt16();
                            this.rrOpSI.rJCQt16();
                            this.hOK23P5.rJCQt16();
                            this.yiLiUsMh.rJCQt16();
                            this.gOqrBax.rJCQt16();
                            this.bzHsCEa.rJCQt16();
                            this.jNLC3lHE.rJCQt16();
                            this.oqgjooY = (AAnYcst[]) Arrays.copyOf(this.oqgjooY, 2);
                            this.htsFy = this.htsFy == null ? null : (N1vNRFSd) map.get(n1vNRFSd.htsFy);
                            this.dhljW = n1vNRFSd.dhljW;
                            this.pXVfQS = n1vNRFSd.pXVfQS;
                            this.baBvqf = n1vNRFSd.baBvqf;
                            this.zlPyDfl = n1vNRFSd.zlPyDfl;
                            this.oFBLnx7 = n1vNRFSd.oFBLnx7;
                            this.gbFHS2 = n1vNRFSd.gbFHS2;
                            this.supclA = n1vNRFSd.supclA;
                            this.cn2fu = n1vNRFSd.cn2fu;
                            this.qCP0O = n1vNRFSd.qCP0O;
                            this.e13FQ6 = n1vNRFSd.e13FQ6;
                            this.ajI4U = n1vNRFSd.ajI4U;
                            this.yRhi0ouT = n1vNRFSd.yRhi0ouT;
                            this.iQPti = n1vNRFSd.iQPti;
                            this.rCZ0V = n1vNRFSd.rCZ0V;
                            this.pGHyP = n1vNRFSd.pGHyP;
                            this.zgyCN88q = n1vNRFSd.zgyCN88q;
                            this.ax4dV = n1vNRFSd.ax4dV;
                            this.asrpyB = n1vNRFSd.asrpyB;
                            this.k1RnCK1W = n1vNRFSd.k1RnCK1W;
                            this.pIeOLUO0 = n1vNRFSd.pIeOLUO0;
                            this.cNOKsX = n1vNRFSd.cNOKsX;
                            this.u4hrVG5i = n1vNRFSd.u4hrVG5i;
                            this.aB0u11 = n1vNRFSd.aB0u11;
                            this.sgCXktTD = n1vNRFSd.sgCXktTD;
                            this.pv6OM = n1vNRFSd.pv6OM;
                            this.nZaGFW = n1vNRFSd.nZaGFW;
                            this.rE2D9ww = n1vNRFSd.rE2D9ww;
                            this.oG3PNj = n1vNRFSd.oG3PNj;
                            this.gGesuy64 = n1vNRFSd.gGesuy64;
                            this.jwHWK = n1vNRFSd.jwHWK;
                            this.r5PETn = n1vNRFSd.r5PETn;
                            this.o2Yc6s8 = n1vNRFSd.o2Yc6s8;
                            this.cSo0B = n1vNRFSd.cSo0B;
                            this.bJd1xA = n1vNRFSd.bJd1xA;
                            this.oZuW0 = n1vNRFSd.oZuW0;
                            float[] fArr = this.rD35B;
                            float[] fArr2 = n1vNRFSd.rD35B;
                            fArr[0] = fArr2[0];
                            fArr[1] = fArr2[1];
                            N1vNRFSd[] n1vNRFSdArr = this.pwNLHN6;
                            N1vNRFSd[] n1vNRFSdArr2 = n1vNRFSd.pwNLHN6;
                            n1vNRFSdArr[0] = n1vNRFSdArr2[0];
                            n1vNRFSdArr[1] = n1vNRFSdArr2[1];
                            N1vNRFSd[] n1vNRFSdArr3 = this.h50zL1N;
                            N1vNRFSd[] n1vNRFSdArr4 = n1vNRFSd.h50zL1N;
                            n1vNRFSdArr3[0] = n1vNRFSdArr4[0];
                            n1vNRFSdArr3[1] = n1vNRFSdArr4[1];
                            N1vNRFSd n1vNRFSd2 = n1vNRFSd.xAepMXB;
                            this.xAepMXB = n1vNRFSd2 == null ? null : (N1vNRFSd) map.get(n1vNRFSd2);
                            N1vNRFSd n1vNRFSd3 = n1vNRFSd.tV9jQB5;
                            this.tV9jQB5 = n1vNRFSd3 != null ? (N1vNRFSd) map.get(n1vNRFSd3) : null;
                        }

                        public int wZvYQ() {
                            return this.asrpyB;
                        }

                        public AAnYcst wtGiK9b() {
                            return this.oqgjooY[0];
                        }

                        public void wzitIAJ8(int i10) {
                            this.d3penA[1] = i10;
                        }

                        public void xAepMXB(boolean z10) {
                            this.myMyVU = z10;
                        }

                        public void xtDvlagA(N1vNRFSd n1vNRFSd) {
                            this.htsFy = n1vNRFSd;
                        }

                        public void yRR2N(int i10) {
                            this.asrpyB = i10;
                        }

                        public boolean yRhi0ouT() {
                            LNd998w lNd998w = this.m7KrVcu;
                            LNd998w lNd998w2 = lNd998w.osx7Pl0E;
                            if (lNd998w2 != null && lNd998w2.osx7Pl0E == lNd998w) {
                                return true;
                            }
                            LNd998w lNd998w3 = this.hOK23P5;
                            LNd998w lNd998w4 = lNd998w3.osx7Pl0E;
                            return lNd998w4 != null && lNd998w4.osx7Pl0E == lNd998w3;
                        }

                        public N1vNRFSd ydGaB1bU() {
                            return this.htsFy;
                        }

                        public void yeAakhkZ(boolean z10) {
                            this.ydGaB1bU = z10;
                        }

                        public int yiLiUsMh() {
                            return htsFy();
                        }

                        public void yxejkub(olb60wb.LNd998w lNd998w) {
                            lNd998w.rJCQt16(this.sVizei);
                            lNd998w.rJCQt16(this.m7KrVcu);
                            lNd998w.rJCQt16(this.rrOpSI);
                            lNd998w.rJCQt16(this.hOK23P5);
                            if (this.ajI4U > 0) {
                                lNd998w.rJCQt16(this.yiLiUsMh);
                            }
                        }

                        public int z3luKc() {
                            return oqgjooY();
                        }

                        public final void zDWsfFRp() {
                            this.wZvYQ.add(this.sVizei);
                            this.wZvYQ.add(this.m7KrVcu);
                            this.wZvYQ.add(this.rrOpSI);
                            this.wZvYQ.add(this.hOK23P5);
                            this.wZvYQ.add(this.gOqrBax);
                            this.wZvYQ.add(this.bzHsCEa);
                            this.wZvYQ.add(this.jNLC3lHE);
                            this.wZvYQ.add(this.yiLiUsMh);
                        }

                        public void zPJpxWz(LNd998w.AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, LNd998w.AAnYcst aAnYcst2) {
                            qLLw0g(aAnYcst, n1vNRFSd, aAnYcst2, 0);
                        }

                        public boolean zgyCN88q() {
                            if (this.rJCQt16) {
                                return true;
                            }
                            return this.m7KrVcu.uYRSwDm() && this.hOK23P5.uYRSwDm();
                        }

                        public boolean zlPyDfl() {
                            return (this.q1ORKN == -1 && this.uTIfLNK0 == -1) ? false : true;
                        }

                        public void m7KrVcu(StringBuilder sb2) {
                            sb2.append("  " + this.yxejkub + ":{\n");
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("    actualWidth:");
                            sb3.append(this.dhljW);
                            sb2.append(sb3.toString());
                            sb2.append("\n");
                            sb2.append("    actualHeight:" + this.pXVfQS);
                            sb2.append("\n");
                            sb2.append("    actualLeft:" + this.oFBLnx7);
                            sb2.append("\n");
                            sb2.append("    actualTop:" + this.gbFHS2);
                            sb2.append("\n");
                            hOK23P5(sb2, SFConstants.LEFT, this.sVizei);
                            hOK23P5(sb2, SFConstants.TOP, this.m7KrVcu);
                            hOK23P5(sb2, SFConstants.RIGHT, this.rrOpSI);
                            hOK23P5(sb2, "bottom", this.hOK23P5);
                            hOK23P5(sb2, "baseline", this.yiLiUsMh);
                            hOK23P5(sb2, "centerX", this.gOqrBax);
                            hOK23P5(sb2, "centerY", this.bzHsCEa);
                            rrOpSI(sb2, "    width", this.dhljW, this.yRhi0ouT, this.d3penA[0], this.q1ORKN, this.mK94T, this.sMxPLer, this.nyeBEo, this.rD35B[0]);
                            rrOpSI(sb2, "    height", this.pXVfQS, this.iQPti, this.d3penA[1], this.uTIfLNK0, this.wtGiK9b, this.c1pvtY, this.gA0EO, this.rD35B[1]);
                            oG3PNj(sb2, "    dimensionRatio", this.baBvqf, this.zlPyDfl);
                            nZaGFW(sb2, "    horizontalBias", this.rCZ0V, elpzZmY);
                            nZaGFW(sb2, "    verticalBias", this.pGHyP, elpzZmY);
                            rE2D9ww(sb2, "    horizontalChainStyle", this.o2Yc6s8, 0);
                            rE2D9ww(sb2, "    verticalChainStyle", this.cSo0B, 0);
                            sb2.append(qYkcJkCHDCbfS.NMybzzN);
                        }

                        public N1vNRFSd(int i10, int i11, int i12, int i13) {
                            this.eszJ2B0a = false;
                            this.aXYSYCVY = new VI3TfJlk[2];
                            this.ivfTYNl = null;
                            this.osx7Pl0E = null;
                            this.dUI84 = new boolean[]{true, true};
                            this.oZ7qYn = false;
                            this.rjljd6i = true;
                            this.zPJpxWz = false;
                            this.qLLw0g = true;
                            this.q1ORKN = -1;
                            this.uTIfLNK0 = -1;
                            this.uYRSwDm = new vdb0zgj.XbU7b(this);
                            this.mTWLV = false;
                            this.rJCQt16 = false;
                            this.jAM6dcNA = false;
                            this.rtsRj = false;
                            this.oyaOvpOs = -1;
                            this.n84TFkA9 = -1;
                            this.bsO5Vo = 0;
                            this.sMxPLer = 0;
                            this.c1pvtY = 0;
                            this.eImdmIyv = new int[2];
                            this.mK94T = 0;
                            this.eTQUrp = 0;
                            this.nyeBEo = 1.0f;
                            this.wtGiK9b = 0;
                            this.jdF33N = 0;
                            this.gA0EO = 1.0f;
                            this.egsKh = -1;
                            this.ceTXybVl = 1.0f;
                            this.d3penA = new int[]{IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE};
                            this.f4bPf = 0.0f;
                            this.myMyVU = false;
                            this.ydGaB1bU = false;
                            this.aNB31q = 0;
                            this.fIz14cTt = 0;
                            this.sVizei = new LNd998w(this, LNd998w.AAnYcst.LEFT);
                            this.m7KrVcu = new LNd998w(this, LNd998w.AAnYcst.TOP);
                            this.rrOpSI = new LNd998w(this, LNd998w.AAnYcst.RIGHT);
                            this.hOK23P5 = new LNd998w(this, LNd998w.AAnYcst.BOTTOM);
                            this.yiLiUsMh = new LNd998w(this, LNd998w.AAnYcst.BASELINE);
                            this.gOqrBax = new LNd998w(this, LNd998w.AAnYcst.CENTER_X);
                            this.bzHsCEa = new LNd998w(this, LNd998w.AAnYcst.CENTER_Y);
                            LNd998w lNd998w = new LNd998w(this, LNd998w.AAnYcst.CENTER);
                            this.jNLC3lHE = lNd998w;
                            this.kOOHmYh = new LNd998w[]{this.sVizei, this.rrOpSI, this.m7KrVcu, this.hOK23P5, this.yiLiUsMh, lNd998w};
                            this.wZvYQ = new ArrayList();
                            this.akPTh9t = new boolean[2];
                            AAnYcst aAnYcst = AAnYcst.FIXED;
                            this.oqgjooY = new AAnYcst[]{aAnYcst, aAnYcst};
                            this.htsFy = null;
                            this.baBvqf = 0.0f;
                            this.zlPyDfl = -1;
                            this.supclA = 0;
                            this.cn2fu = 0;
                            this.qCP0O = 0;
                            this.e13FQ6 = 0;
                            this.ajI4U = 0;
                            float f10 = elpzZmY;
                            this.rCZ0V = f10;
                            this.pGHyP = f10;
                            this.ax4dV = 0;
                            this.asrpyB = 0;
                            this.k1RnCK1W = false;
                            this.pIeOLUO0 = null;
                            this.cNOKsX = null;
                            this.pfHToxF = false;
                            this.o2Yc6s8 = 0;
                            this.cSo0B = 0;
                            this.rD35B = new float[]{-1.0f, -1.0f};
                            this.pwNLHN6 = new N1vNRFSd[]{null, null};
                            this.h50zL1N = new N1vNRFSd[]{null, null};
                            this.xAepMXB = null;
                            this.tV9jQB5 = null;
                            this.sxIF4R1 = -1;
                            this.hFmLjv = -1;
                            this.oFBLnx7 = i10;
                            this.gbFHS2 = i11;
                            this.dhljW = i12;
                            this.pXVfQS = i13;
                            zDWsfFRp();
                        }

                        public N1vNRFSd(int i10, int i11) {
                            this(0, 0, i10, i11);
                        }
                    }
