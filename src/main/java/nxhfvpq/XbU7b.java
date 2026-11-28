package nxhfvpq;

import com.paytm.network.utils.RedirectTrail;
import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b extends SFMiYa {
    public int bYzRfh;
    public WeakReference dSqtT;
    public int e0iijGfH;
    public int eS7gMnr;
    public int fDw2PHn;
    public int fJF5ikJ;
    public int g6RGH0;
    public rygu31.AAnYcst.MY3jR iH2Sq1o7;
    public boolean iQJlO;
    public int iqeJCB;
    public rygu31.AAnYcst.InterfaceC2225AAnYcst ixFdeR;
    public HashSet jAMNa31d;
    public rygu31.AAnYcst jQ1un5PA;
    public boolean k3b39g5;
    public rygu31.N1vNRFSd k85yoboL;
    public RFQ3AA8[] kuaYnerb;
    public boolean leZeY;
    public olb60wb.LNd998w nCkWf;
    public WeakReference owktvLvb;
    public WeakReference pCNha;
    public int pe41HzYS;
    public int pjLCAo;
    public boolean qTUhfZ;
    public boolean r1Qlf;
    public boolean tF6en9aP;
    public WeakReference tLvuDX9;
    public int wzitIAJ8;
    public RFQ3AA8[] xtDvlagA;
    public int yRR2N;
    public boolean yeAakhkZ;

    public XbU7b() {
        this.jQ1un5PA = new rygu31.AAnYcst(this);
        this.k85yoboL = new rygu31.N1vNRFSd(this);
        this.ixFdeR = null;
        this.yeAakhkZ = false;
        this.nCkWf = new olb60wb.LNd998w();
        this.e0iijGfH = 0;
        this.fJF5ikJ = 0;
        this.xtDvlagA = new RFQ3AA8[4];
        this.kuaYnerb = new RFQ3AA8[4];
        this.k3b39g5 = false;
        this.r1Qlf = false;
        this.iQJlO = false;
        this.pe41HzYS = 0;
        this.iqeJCB = 0;
        this.yRR2N = 257;
        this.tF6en9aP = false;
        this.leZeY = false;
        this.qTUhfZ = false;
        this.eS7gMnr = 0;
        this.pCNha = null;
        this.tLvuDX9 = null;
        this.dSqtT = null;
        this.owktvLvb = null;
        this.jAMNa31d = new HashSet();
        this.iH2Sq1o7 = new rygu31.AAnYcst.MY3jR();
    }

    public static boolean lLajV96G(int i10, N1vNRFSd n1vNRFSd, rygu31.AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst, rygu31.AAnYcst.MY3jR mY3jR, int i11) {
        int i12;
        int i13;
        if (interfaceC2225AAnYcst == null) {
            return false;
        }
        if (n1vNRFSd.wZvYQ() == 8 || (n1vNRFSd instanceof GU39Hcg) || (n1vNRFSd instanceof MY3jR)) {
            mY3jR.ivfTYNl = 0;
            mY3jR.osx7Pl0E = 0;
            return false;
        }
        mY3jR.eszJ2B0a = n1vNRFSd.wtGiK9b();
        mY3jR.aXYSYCVY = n1vNRFSd.jNLC3lHE();
        mY3jR.eLbhX59K = n1vNRFSd.akPTh9t();
        mY3jR.zDWsfFRp = n1vNRFSd.mK94T();
        mY3jR.rjljd6i = false;
        mY3jR.zPJpxWz = i11;
        N1vNRFSd.AAnYcst aAnYcst = mY3jR.eszJ2B0a;
        N1vNRFSd.AAnYcst aAnYcst2 = N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
        boolean z10 = aAnYcst == aAnYcst2;
        boolean z11 = mY3jR.aXYSYCVY == aAnYcst2;
        boolean z12 = z10 && n1vNRFSd.baBvqf > 0.0f;
        boolean z13 = z11 && n1vNRFSd.baBvqf > 0.0f;
        if (z10 && n1vNRFSd.pXVfQS(0) && n1vNRFSd.sMxPLer == 0 && !z12) {
            mY3jR.eszJ2B0a = N1vNRFSd.AAnYcst.WRAP_CONTENT;
            if (z11 && n1vNRFSd.c1pvtY == 0) {
                mY3jR.eszJ2B0a = N1vNRFSd.AAnYcst.FIXED;
            }
            z10 = false;
        }
        if (z11 && n1vNRFSd.pXVfQS(1) && n1vNRFSd.c1pvtY == 0 && !z13) {
            mY3jR.aXYSYCVY = N1vNRFSd.AAnYcst.WRAP_CONTENT;
            if (z10 && n1vNRFSd.sMxPLer == 0) {
                mY3jR.aXYSYCVY = N1vNRFSd.AAnYcst.FIXED;
            }
            z11 = false;
        }
        if (n1vNRFSd.pGHyP()) {
            mY3jR.eszJ2B0a = N1vNRFSd.AAnYcst.FIXED;
            z10 = false;
        }
        if (n1vNRFSd.zgyCN88q()) {
            mY3jR.aXYSYCVY = N1vNRFSd.AAnYcst.FIXED;
            z11 = false;
        }
        if (z12) {
            if (n1vNRFSd.eImdmIyv[0] == 4) {
                mY3jR.eszJ2B0a = N1vNRFSd.AAnYcst.FIXED;
            } else if (!z11) {
                N1vNRFSd.AAnYcst aAnYcst3 = mY3jR.aXYSYCVY;
                N1vNRFSd.AAnYcst aAnYcst4 = N1vNRFSd.AAnYcst.FIXED;
                if (aAnYcst3 == aAnYcst4) {
                    i13 = mY3jR.zDWsfFRp;
                } else {
                    mY3jR.eszJ2B0a = N1vNRFSd.AAnYcst.WRAP_CONTENT;
                    interfaceC2225AAnYcst.aXYSYCVY(n1vNRFSd, mY3jR);
                    i13 = mY3jR.osx7Pl0E;
                }
                mY3jR.eszJ2B0a = aAnYcst4;
                mY3jR.eLbhX59K = (int) (n1vNRFSd.c1pvtY() * i13);
            }
        }
        if (z13) {
            if (n1vNRFSd.eImdmIyv[1] == 4) {
                mY3jR.aXYSYCVY = N1vNRFSd.AAnYcst.FIXED;
            } else if (!z10) {
                N1vNRFSd.AAnYcst aAnYcst5 = mY3jR.eszJ2B0a;
                N1vNRFSd.AAnYcst aAnYcst6 = N1vNRFSd.AAnYcst.FIXED;
                if (aAnYcst5 == aAnYcst6) {
                    i12 = mY3jR.eLbhX59K;
                } else {
                    mY3jR.aXYSYCVY = N1vNRFSd.AAnYcst.WRAP_CONTENT;
                    interfaceC2225AAnYcst.aXYSYCVY(n1vNRFSd, mY3jR);
                    i12 = mY3jR.ivfTYNl;
                }
                mY3jR.aXYSYCVY = aAnYcst6;
                if (n1vNRFSd.eImdmIyv() == -1) {
                    mY3jR.zDWsfFRp = (int) (i12 / n1vNRFSd.c1pvtY());
                } else {
                    mY3jR.zDWsfFRp = (int) (n1vNRFSd.c1pvtY() * i12);
                }
            }
        }
        interfaceC2225AAnYcst.aXYSYCVY(n1vNRFSd, mY3jR);
        n1vNRFSd.tF6en9aP(mY3jR.ivfTYNl);
        n1vNRFSd.tV9jQB5(mY3jR.osx7Pl0E);
        n1vNRFSd.xAepMXB(mY3jR.oZ7qYn);
        n1vNRFSd.jwHWK(mY3jR.dUI84);
        mY3jR.zPJpxWz = rygu31.AAnYcst.MY3jR.qLLw0g;
        return mY3jR.rjljd6i;
    }

    public void aaT6EaG(boolean z10) {
        this.yeAakhkZ = z10;
    }

    public olb60wb.LNd998w bbHLTg0() {
        return this.nCkWf;
    }

    @Override // nxhfvpq.SFMiYa, nxhfvpq.N1vNRFSd
    public void cNOKsX() {
        this.nCkWf.gA0EO();
        this.wzitIAJ8 = 0;
        this.bYzRfh = 0;
        this.g6RGH0 = 0;
        this.fDw2PHn = 0;
        this.tF6en9aP = false;
        super.cNOKsX();
    }

    public boolean cS1hSU(olb60wb.LNd998w lNd998w, boolean[] zArr) {
        zArr[2] = false;
        boolean zLRish = lRish(64);
        dSqtT(lNd998w, zLRish);
        int size = this.rxiMtKDl.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.rxiMtKDl.get(i10);
            n1vNRFSd.dSqtT(lNd998w, zLRish);
            if (n1vNRFSd.zlPyDfl()) {
                z10 = true;
            }
        }
        return z10;
    }

    public void dQccS3(int i10) {
        this.yRR2N = i10;
        olb60wb.LNd998w.jAM6dcNA = lRish(ConstantsKt.MINIMUM_BLOCK_SIZE);
    }

    public boolean fxjjp3L() {
        return this.yeAakhkZ;
    }

    public void hOufK() {
        this.jQ1un5PA.ivfTYNl(this);
    }

    public final void hdY4U1I(N1vNRFSd n1vNRFSd) {
        int i10 = this.e0iijGfH + 1;
        RFQ3AA8[] rfq3aa8Arr = this.kuaYnerb;
        if (i10 >= rfq3aa8Arr.length) {
            this.kuaYnerb = (RFQ3AA8[]) Arrays.copyOf(rfq3aa8Arr, rfq3aa8Arr.length * 2);
        }
        this.kuaYnerb[this.e0iijGfH] = new RFQ3AA8(n1vNRFSd, 0, fxjjp3L());
        this.e0iijGfH++;
    }

    public boolean hk3cm(boolean z10, int i10) {
        return this.k85yoboL.oZ7qYn(z10, i10);
    }

    public boolean i8UtiT(boolean z10) {
        return this.k85yoboL.osx7Pl0E(z10);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0206  */
    /* JADX WARN: Code duplicated, block: B:122:0x020f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0218 A[LOOP:5: B:123:0x0216->B:124:0x0218, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x029b  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:151:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:157:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:164:0x031b A[PHI: r13 r19
  0x031b: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:150:0x02d7, B:159:0x0300, B:160:0x0302, B:162:0x0308] A[DONT_GENERATE, DONT_INLINE]
  0x031b: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:150:0x02d7, B:159:0x0300, B:160:0x0302, B:162:0x0308] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x031f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0322  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // nxhfvpq.SFMiYa
    public void jAMNa31d() {
        int i10;
        int i11;
        boolean z10;
        int i12;
        ?? r18;
        char c10;
        ?? VBYu1;
        int i13;
        ?? CS1hSU;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i14;
        ?? r112;
        ?? r15;
        ?? r16;
        N1vNRFSd.AAnYcst aAnYcst;
        N1vNRFSd.AAnYcst aAnYcst2;
        ?? r10;
        N1vNRFSd.AAnYcst aAnYcst3;
        int i15 = 0;
        this.oFBLnx7 = 0;
        this.gbFHS2 = 0;
        this.leZeY = false;
        this.qTUhfZ = false;
        int size = this.rxiMtKDl.size();
        int iMax3 = Math.max(0, akPTh9t());
        int iMax4 = Math.max(0, mK94T());
        N1vNRFSd.AAnYcst[] aAnYcstArr = this.oqgjooY;
        boolean z11 = true;
        N1vNRFSd.AAnYcst aAnYcst4 = aAnYcstArr[1];
        N1vNRFSd.AAnYcst aAnYcst5 = aAnYcstArr[0];
        if (this.pjLCAo == 0 && Lx1jI.aXYSYCVY(this.yRR2N, 1)) {
            rygu31.GU39Hcg.oZ7qYn(this, pYrsb());
            for (int i16 = 0; i16 < size; i16++) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) this.rxiMtKDl.get(i16);
                if (n1vNRFSd.rCZ0V() && !(n1vNRFSd instanceof GU39Hcg) && !(n1vNRFSd instanceof MY3jR) && !(n1vNRFSd instanceof VVpVRy) && !n1vNRFSd.iQPti()) {
                    N1vNRFSd.AAnYcst aAnYcstSMxPLer = n1vNRFSd.sMxPLer(0);
                    N1vNRFSd.AAnYcst aAnYcstSMxPLer2 = n1vNRFSd.sMxPLer(1);
                    N1vNRFSd.AAnYcst aAnYcst6 = N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                    if (aAnYcstSMxPLer != aAnYcst6 || n1vNRFSd.sMxPLer == 1 || aAnYcstSMxPLer2 != aAnYcst6 || n1vNRFSd.c1pvtY == 1) {
                        lLajV96G(0, n1vNRFSd, this.ixFdeR, new rygu31.AAnYcst.MY3jR(), rygu31.AAnYcst.MY3jR.qLLw0g);
                    }
                }
            }
        }
        char c11 = 2;
        if (size <= 2 || !((aAnYcst5 == (aAnYcst3 = N1vNRFSd.AAnYcst.WRAP_CONTENT) || aAnYcst4 == aAnYcst3) && Lx1jI.aXYSYCVY(this.yRR2N, RedirectTrail.MAX_SERIALIZED_LEN) && rygu31.HicDZW.eLbhX59K(this, pYrsb()))) {
            i10 = iMax4;
            i11 = iMax3;
            z10 = false;
        } else {
            if (aAnYcst5 == aAnYcst3) {
                if (iMax3 >= akPTh9t() || iMax3 <= 0) {
                    iMax3 = akPTh9t();
                } else {
                    tF6en9aP(iMax3);
                    this.leZeY = true;
                }
            }
            if (aAnYcst4 == aAnYcst3) {
                if (iMax4 >= mK94T() || iMax4 <= 0) {
                    iMax4 = mK94T();
                } else {
                    tV9jQB5(iMax4);
                    this.qTUhfZ = true;
                }
            }
            i10 = iMax4;
            i11 = iMax3;
            z10 = true;
        }
        boolean z12 = lRish(64) || lRish(128);
        olb60wb.LNd998w lNd998w = this.nCkWf;
        lNd998w.oZ7qYn = false;
        lNd998w.rjljd6i = false;
        if (this.yRR2N != 0 && z12) {
            lNd998w.rjljd6i = true;
        }
        ArrayList arrayList = this.rxiMtKDl;
        N1vNRFSd.AAnYcst aAnYcstWtGiK9b = wtGiK9b();
        N1vNRFSd.AAnYcst aAnYcst7 = N1vNRFSd.AAnYcst.WRAP_CONTENT;
        boolean z13 = aAnYcstWtGiK9b == aAnYcst7 || jNLC3lHE() == aAnYcst7;
        vtWRdB6();
        for (int i17 = 0; i17 < size; i17++) {
            N1vNRFSd n1vNRFSd2 = (N1vNRFSd) this.rxiMtKDl.get(i17);
            if (n1vNRFSd2 instanceof SFMiYa) {
                ((SFMiYa) n1vNRFSd2).jAMNa31d();
            }
        }
        boolean zLRish = lRish(64);
        ?? r17 = z10;
        int i18 = 0;
        ?? r113 = 1;
        while (r113 != 0) {
            int i19 = i18 + 1;
            try {
                this.nCkWf.gA0EO();
                vtWRdB6();
                yxejkub(this.nCkWf);
                int i20 = i15;
                while (i20 < size) {
                    i12 = i15;
                    try {
                        c10 = c11;
                        try {
                            ((N1vNRFSd) this.rxiMtKDl.get(i20)).yxejkub(this.nCkWf);
                            i20++;
                            i15 = i12;
                            c11 = c10;
                        } catch (Exception e10) {
                            e = e10;
                            r18 = z11;
                            VBYu1 = r113;
                            e.printStackTrace();
                            PrintStream printStream = System.out;
                            e.toString();
                            printStream.getClass();
                            if (VBYu1 != 0) {
                                CS1hSU = cS1hSU(this.nCkWf, Lx1jI.eszJ2B0a);
                            } else {
                                dSqtT(this.nCkWf, zLRish);
                                for (i13 = i12; i13 < size; i13++) {
                                    ((N1vNRFSd) this.rxiMtKDl.get(i13)).dSqtT(this.nCkWf, zLRish);
                                }
                                CS1hSU = i12;
                            }
                            if (z13) {
                                r19 = CS1hSU == true ? 1 : 0;
                            } else {
                                r19 = CS1hSU == true ? 1 : 0;
                            }
                            iMax = Math.max(this.yRhi0ouT, akPTh9t());
                            r13 = r17;
                            r110 = r19;
                            if (iMax > akPTh9t()) {
                                tF6en9aP(iMax);
                                this.oqgjooY[i12] = N1vNRFSd.AAnYcst.FIXED;
                                ?? r114 = r18;
                                r110 = r114 == true ? 1 : 0;
                                r13 = r114;
                            }
                            iMax2 = Math.max(this.iQPti, mK94T());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > mK94T()) {
                                tV9jQB5(iMax2);
                                this.oqgjooY[r18] = N1vNRFSd.AAnYcst.FIXED;
                                ?? r115 = r18;
                                r111 = r115 == true ? 1 : 0;
                                r14 = r115;
                            }
                            if (r14 == 0) {
                                aAnYcst = this.oqgjooY[i12];
                                aAnYcst2 = N1vNRFSd.AAnYcst.WRAP_CONTENT;
                                if (aAnYcst == aAnYcst2) {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.oqgjooY[r10] == aAnYcst2) {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                i14 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i19 > i14) {
                                r16 = i12;
                            } else {
                                r16 = r112;
                            }
                            i18 = i19;
                            i15 = i12;
                            c11 = c10;
                            z11 = true;
                            r17 = r15;
                            r113 = r16;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        c10 = c11;
                    }
                }
                i12 = i15;
                c10 = c11;
                VBYu1 = vBYu1(this.nCkWf);
                WeakReference weakReference = this.pCNha;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z11;
                } else {
                    boolean z14 = z11;
                    try {
                        pRC4y((LNd998w) this.pCNha.get(), this.nCkWf.rJCQt16(this.m7KrVcu));
                        this.pCNha = null;
                        r18 = z14;
                    } catch (Exception e12) {
                        e = e12;
                        VBYu1 = VBYu1;
                        r18 = z14;
                        e.printStackTrace();
                        PrintStream printStream2 = System.out;
                        e.toString();
                        printStream2.getClass();
                    }
                }
                WeakReference weakReference2 = this.dSqtT;
                if (weakReference2 != null && weakReference2.get() != null) {
                    mdZSo((LNd998w) this.dSqtT.get(), this.nCkWf.rJCQt16(this.hOK23P5));
                    this.dSqtT = null;
                }
                WeakReference weakReference3 = this.tLvuDX9;
                if (weakReference3 != null && weakReference3.get() != null) {
                    pRC4y((LNd998w) this.tLvuDX9.get(), this.nCkWf.rJCQt16(this.sVizei));
                    this.tLvuDX9 = null;
                }
                WeakReference weakReference4 = this.owktvLvb;
                if (weakReference4 != null && weakReference4.get() != null) {
                    mdZSo((LNd998w) this.owktvLvb.get(), this.nCkWf.rJCQt16(this.rrOpSI));
                    this.owktvLvb = null;
                }
                if (VBYu1 != 0) {
                    this.nCkWf.eTQUrp();
                }
            } catch (Exception e13) {
                e = e13;
                i12 = i15;
                r18 = z11;
                c10 = c11;
                VBYu1 = r113;
            }
            if (VBYu1 != 0) {
                CS1hSU = cS1hSU(this.nCkWf, Lx1jI.eszJ2B0a);
            } else {
                dSqtT(this.nCkWf, zLRish);
                while (i13 < size) {
                    ((N1vNRFSd) this.rxiMtKDl.get(i13)).dSqtT(this.nCkWf, zLRish);
                }
                CS1hSU = i12;
            }
            if (z13 || i19 >= 8 || !Lx1jI.eszJ2B0a[c10]) {
                r19 = CS1hSU == true ? 1 : 0;
            } else {
                int i21 = i12;
                int iMax5 = i21;
                int iMax6 = iMax5;
                ?? r11 = CS1hSU;
                while (i21 < size) {
                    N1vNRFSd n1vNRFSd3 = (N1vNRFSd) this.rxiMtKDl.get(i21);
                    iMax5 = Math.max(iMax5, n1vNRFSd3.oFBLnx7 + n1vNRFSd3.akPTh9t());
                    iMax6 = Math.max(iMax6, n1vNRFSd3.gbFHS2 + n1vNRFSd3.mK94T());
                    i21++;
                    r11 = r11 == true ? 1 : 0;
                }
                ?? r116 = r11;
                int iMax7 = Math.max(this.yRhi0ouT, iMax5);
                int iMax8 = Math.max(this.iQPti, iMax6);
                N1vNRFSd.AAnYcst aAnYcst8 = N1vNRFSd.AAnYcst.WRAP_CONTENT;
                r17 = r17;
                r19 = r116;
                if (aAnYcst5 == aAnYcst8) {
                    r17 = r17;
                    r19 = r116;
                    if (akPTh9t() < iMax7) {
                        tF6en9aP(iMax7);
                        this.oqgjooY[i12] = aAnYcst8;
                        ?? r117 = r18;
                        r19 = r117 == true ? 1 : 0;
                        r17 = r117;
                    }
                }
                if (aAnYcst4 == aAnYcst8 && mK94T() < iMax8) {
                    tV9jQB5(iMax8);
                    this.oqgjooY[r18] = aAnYcst8;
                    r17 = r18;
                    r19 = r17 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.yRhi0ouT, akPTh9t());
            r13 = r17;
            r110 = r19;
            if (iMax > akPTh9t()) {
                tF6en9aP(iMax);
                this.oqgjooY[i12] = N1vNRFSd.AAnYcst.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.iQPti, mK94T());
            r14 = r13;
            r111 = r110;
            if (iMax2 > mK94T()) {
                tV9jQB5(iMax2);
                this.oqgjooY[r18] = N1vNRFSd.AAnYcst.FIXED;
                ?? r119 = r18;
                r111 = r119 == true ? 1 : 0;
                r14 = r119;
            }
            if (r14 == 0) {
                aAnYcst = this.oqgjooY[i12];
                aAnYcst2 = N1vNRFSd.AAnYcst.WRAP_CONTENT;
                if (aAnYcst == aAnYcst2 || i11 <= 0 || akPTh9t() <= i11) {
                    r10 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r12 = r18;
                    this.leZeY = r12;
                    this.oqgjooY[i12] = N1vNRFSd.AAnYcst.FIXED;
                    tF6en9aP(i11);
                    boolean z15 = r12 == true ? 1 : 0;
                    r111 = z15 ? 1 : 0;
                    r10 = r12;
                    r14 = z15;
                }
                if (this.oqgjooY[r10] == aAnYcst2 || i10 <= 0 || mK94T() <= i10) {
                    i14 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.qTUhfZ = r10;
                    this.oqgjooY[r10] = N1vNRFSd.AAnYcst.FIXED;
                    tV9jQB5(i10);
                    i14 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                i14 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i19 > i14) {
                r16 = i12;
            } else {
                r16 = r112;
            }
            i18 = i19;
            i15 = i12;
            c11 = c10;
            z11 = true;
            r17 = r15;
            r113 = r16;
        }
        int i22 = i15;
        this.rxiMtKDl = arrayList;
        if (r17 != 0) {
            N1vNRFSd.AAnYcst[] aAnYcstArr2 = this.oqgjooY;
            aAnYcstArr2[i22] = aAnYcst5;
            aAnYcstArr2[1] = aAnYcst4;
        }
        pv6OM(this.nCkWf.sMxPLer());
    }

    public void kHUok5hr() {
        this.k85yoboL.qLLw0g();
    }

    public void ksKCnVS(N1vNRFSd n1vNRFSd, int i10) {
        if (i10 == 0) {
            hdY4U1I(n1vNRFSd);
        } else if (i10 == 1) {
            n40GqHTQ(n1vNRFSd);
        }
    }

    public long lAA5v0F(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.wzitIAJ8 = i17;
        this.g6RGH0 = i18;
        return this.jQ1un5PA.zDWsfFRp(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    public boolean lRish(int i10) {
        return (this.yRR2N & i10) == i10;
    }

    @Override // nxhfvpq.N1vNRFSd
    public void m7KrVcu(StringBuilder sb2) {
        sb2.append(this.yxejkub + ":{\n");
        sb2.append("  actualWidth:" + this.dhljW);
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.pXVfQS);
        sb2.append("\n");
        Iterator it2 = owktvLvb().iterator();
        while (it2.hasNext()) {
            ((N1vNRFSd) it2.next()).m7KrVcu(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }

    public void mO2eijT() {
        this.k85yoboL.zPJpxWz();
    }

    public final void mdZSo(LNd998w lNd998w, olb60wb.HicDZW hicDZW) {
        this.nCkWf.oZ7qYn(hicDZW, this.nCkWf.rJCQt16(lNd998w), 0, 5);
    }

    public final void n40GqHTQ(N1vNRFSd n1vNRFSd) {
        int i10 = this.fJF5ikJ + 1;
        RFQ3AA8[] rfq3aa8Arr = this.xtDvlagA;
        if (i10 >= rfq3aa8Arr.length) {
            this.xtDvlagA = (RFQ3AA8[]) Arrays.copyOf(rfq3aa8Arr, rfq3aa8Arr.length * 2);
        }
        this.xtDvlagA[this.fJF5ikJ] = new RFQ3AA8(n1vNRFSd, 1, fxjjp3L());
        this.fJF5ikJ++;
    }

    public void p5ixf7A(olb60wb.N1vNRFSd n1vNRFSd) {
        this.nCkWf.bsO5Vo(n1vNRFSd);
    }

    public final void pRC4y(LNd998w lNd998w, olb60wb.HicDZW hicDZW) {
        this.nCkWf.oZ7qYn(this.nCkWf.rJCQt16(lNd998w), hicDZW, 0, 5);
    }

    public rygu31.AAnYcst.InterfaceC2225AAnYcst pYrsb() {
        return this.ixFdeR;
    }

    public void q621agW(LNd998w lNd998w) {
        WeakReference weakReference = this.owktvLvb;
        if (weakReference == null || weakReference.get() == null || lNd998w.ivfTYNl() > ((LNd998w) this.owktvLvb.get()).ivfTYNl()) {
            this.owktvLvb = new WeakReference(lNd998w);
        }
    }

    public void rGuJugJ(int i10) {
        this.pjLCAo = i10;
    }

    public void rOicYIrx(rygu31.AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst) {
        this.ixFdeR = interfaceC2225AAnYcst;
        this.k85yoboL.uYRSwDm(interfaceC2225AAnYcst);
    }

    public int t6NhO2() {
        return this.yRR2N;
    }

    @Override // nxhfvpq.N1vNRFSd
    public void tLvuDX9(boolean z10, boolean z11) {
        super.tLvuDX9(z10, z11);
        int size = this.rxiMtKDl.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((N1vNRFSd) this.rxiMtKDl.get(i10)).tLvuDX9(z10, z11);
        }
    }

    public void ueK9oLv(LNd998w lNd998w) {
        WeakReference weakReference = this.dSqtT;
        if (weakReference == null || weakReference.get() == null || lNd998w.ivfTYNl() > ((LNd998w) this.dSqtT.get()).ivfTYNl()) {
            this.dSqtT = new WeakReference(lNd998w);
        }
    }

    public boolean vBYu1(olb60wb.LNd998w lNd998w) {
        XbU7b xbU7b;
        olb60wb.LNd998w lNd998w2;
        boolean zLRish = lRish(64);
        dUI84(lNd998w, zLRish);
        int size = this.rxiMtKDl.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.rxiMtKDl.get(i10);
            n1vNRFSd.pjLCAo(0, false);
            n1vNRFSd.pjLCAo(1, false);
            if (n1vNRFSd instanceof MY3jR) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                N1vNRFSd n1vNRFSd2 = (N1vNRFSd) this.rxiMtKDl.get(i11);
                if (n1vNRFSd2 instanceof MY3jR) {
                    ((MY3jR) n1vNRFSd2).q621agW();
                }
            }
        }
        this.jAMNa31d.clear();
        for (int i12 = 0; i12 < size; i12++) {
            N1vNRFSd n1vNRFSd3 = (N1vNRFSd) this.rxiMtKDl.get(i12);
            if (n1vNRFSd3.osx7Pl0E()) {
                if (n1vNRFSd3 instanceof VVpVRy) {
                    this.jAMNa31d.add(n1vNRFSd3);
                } else {
                    n1vNRFSd3.dUI84(lNd998w, zLRish);
                }
            }
        }
        while (this.jAMNa31d.size() > 0) {
            int size2 = this.jAMNa31d.size();
            Iterator it2 = this.jAMNa31d.iterator();
            while (it2.hasNext()) {
                VVpVRy vVpVRy = (VVpVRy) ((N1vNRFSd) it2.next());
                if (vVpVRy.ksKCnVS(this.jAMNa31d)) {
                    vVpVRy.dUI84(lNd998w, zLRish);
                    this.jAMNa31d.remove(vVpVRy);
                    break;
                }
            }
            if (size2 == this.jAMNa31d.size()) {
                Iterator it3 = this.jAMNa31d.iterator();
                while (it3.hasNext()) {
                    ((N1vNRFSd) it3.next()).dUI84(lNd998w, zLRish);
                }
                this.jAMNa31d.clear();
            }
        }
        if (olb60wb.LNd998w.jAM6dcNA) {
            HashSet<N1vNRFSd> hashSet = new HashSet();
            for (int i13 = 0; i13 < size; i13++) {
                N1vNRFSd n1vNRFSd4 = (N1vNRFSd) this.rxiMtKDl.get(i13);
                if (!n1vNRFSd4.osx7Pl0E()) {
                    hashSet.add(n1vNRFSd4);
                }
            }
            xbU7b = this;
            lNd998w2 = lNd998w;
            xbU7b.ivfTYNl(this, lNd998w2, hashSet, wtGiK9b() == N1vNRFSd.AAnYcst.WRAP_CONTENT ? 0 : 1, false);
            for (N1vNRFSd n1vNRFSd5 : hashSet) {
                Lx1jI.eszJ2B0a(this, lNd998w2, n1vNRFSd5);
                n1vNRFSd5.dUI84(lNd998w2, zLRish);
            }
        } else {
            xbU7b = this;
            lNd998w2 = lNd998w;
            for (int i14 = 0; i14 < size; i14++) {
                N1vNRFSd n1vNRFSd6 = (N1vNRFSd) xbU7b.rxiMtKDl.get(i14);
                if (n1vNRFSd6 instanceof XbU7b) {
                    N1vNRFSd.AAnYcst[] aAnYcstArr = n1vNRFSd6.oqgjooY;
                    N1vNRFSd.AAnYcst aAnYcst = aAnYcstArr[0];
                    N1vNRFSd.AAnYcst aAnYcst2 = aAnYcstArr[1];
                    N1vNRFSd.AAnYcst aAnYcst3 = N1vNRFSd.AAnYcst.WRAP_CONTENT;
                    if (aAnYcst == aAnYcst3) {
                        n1vNRFSd6.rxiMtKDl(N1vNRFSd.AAnYcst.FIXED);
                    }
                    if (aAnYcst2 == aAnYcst3) {
                        n1vNRFSd6.iQJlO(N1vNRFSd.AAnYcst.FIXED);
                    }
                    n1vNRFSd6.dUI84(lNd998w2, zLRish);
                    if (aAnYcst == aAnYcst3) {
                        n1vNRFSd6.rxiMtKDl(aAnYcst);
                    }
                    if (aAnYcst2 == aAnYcst3) {
                        n1vNRFSd6.iQJlO(aAnYcst2);
                    }
                } else {
                    Lx1jI.eszJ2B0a(this, lNd998w2, n1vNRFSd6);
                    if (!n1vNRFSd6.osx7Pl0E()) {
                        n1vNRFSd6.dUI84(lNd998w2, zLRish);
                    }
                }
            }
        }
        if (xbU7b.e0iijGfH > 0) {
            AAnYcst.aXYSYCVY(this, lNd998w2, null, 0);
        }
        if (xbU7b.fJF5ikJ > 0) {
            AAnYcst.aXYSYCVY(this, lNd998w2, null, 1);
        }
        return true;
    }

    public void vY04b(LNd998w lNd998w) {
        WeakReference weakReference = this.pCNha;
        if (weakReference == null || weakReference.get() == null || lNd998w.ivfTYNl() > ((LNd998w) this.pCNha.get()).ivfTYNl()) {
            this.pCNha = new WeakReference(lNd998w);
        }
    }

    public boolean vZ7b2(boolean z10) {
        return this.k85yoboL.dUI84(z10);
    }

    public final void vtWRdB6() {
        this.e0iijGfH = 0;
        this.fJF5ikJ = 0;
    }

    public void wsnPLH(LNd998w lNd998w) {
        WeakReference weakReference = this.tLvuDX9;
        if (weakReference == null || weakReference.get() == null || lNd998w.ivfTYNl() > ((LNd998w) this.tLvuDX9.get()).ivfTYNl()) {
            this.tLvuDX9 = new WeakReference(lNd998w);
        }
    }

    public boolean xaBTL6e() {
        return this.leZeY;
    }

    public boolean zY0gbzI() {
        return this.qTUhfZ;
    }

    public boolean znIff() {
        return false;
    }

    public XbU7b(int i10, int i11) {
        super(i10, i11);
        this.jQ1un5PA = new rygu31.AAnYcst(this);
        this.k85yoboL = new rygu31.N1vNRFSd(this);
        this.ixFdeR = null;
        this.yeAakhkZ = false;
        this.nCkWf = new olb60wb.LNd998w();
        this.e0iijGfH = 0;
        this.fJF5ikJ = 0;
        this.xtDvlagA = new RFQ3AA8[4];
        this.kuaYnerb = new RFQ3AA8[4];
        this.k3b39g5 = false;
        this.r1Qlf = false;
        this.iQJlO = false;
        this.pe41HzYS = 0;
        this.iqeJCB = 0;
        this.yRR2N = 257;
        this.tF6en9aP = false;
        this.leZeY = false;
        this.qTUhfZ = false;
        this.eS7gMnr = 0;
        this.pCNha = null;
        this.tLvuDX9 = null;
        this.dSqtT = null;
        this.owktvLvb = null;
        this.jAMNa31d = new HashSet();
        this.iH2Sq1o7 = new rygu31.AAnYcst.MY3jR();
    }
}
