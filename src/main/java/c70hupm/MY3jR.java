package c70hupm;

import nxhfvpq.JQAVH;
import vdb0zgj.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR extends vdb0zgj.RFQ3AA8 {
    public int ajI4U;
    public N1vNRFSd.AAnYcst e13FQ6;
    public nxhfvpq.MY3jR yRhi0ouT;

    /* JADX INFO: renamed from: c70hupm.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class C0783MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N1vNRFSd.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[N1vNRFSd.AAnYcst.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[N1vNRFSd.AAnYcst.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[N1vNRFSd.AAnYcst.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[N1vNRFSd.AAnYcst.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[N1vNRFSd.AAnYcst.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[N1vNRFSd.AAnYcst.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public MY3jR(N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd, N1vNRFSd.RFQ3AA8.BARRIER);
    }

    @Override // vdb0zgj.RFQ3AA8
    public JQAVH aNB31q() {
        if (this.yRhi0ouT == null) {
            this.yRhi0ouT = new nxhfvpq.MY3jR();
        }
        return this.yRhi0ouT;
    }

    @Override // vdb0zgj.RFQ3AA8, vdb0zgj.MY3jR, vdb0zgj.LNd998w, c70hupm.AAnYcst
    public void apply() {
        aNB31q();
        int i10 = C0783MY3jR.eszJ2B0a[this.e13FQ6.ordinal()];
        int i11 = 3;
        if (i10 == 3 || i10 == 4) {
            i11 = 1;
        } else if (i10 == 5) {
            i11 = 2;
        } else if (i10 != 6) {
            i11 = 0;
        }
        this.yRhi0ouT.mdZSo(i11);
        this.yRhi0ouT.pRC4y(this.ajI4U);
    }

    @Override // vdb0zgj.MY3jR
    public vdb0zgj.MY3jR bsO5Vo(int i10) {
        this.ajI4U = i10;
        return this;
    }

    public void fIz14cTt(N1vNRFSd.AAnYcst aAnYcst) {
        this.e13FQ6 = aAnYcst;
    }

    @Override // vdb0zgj.MY3jR
    public vdb0zgj.MY3jR sMxPLer(Object obj) {
        bsO5Vo(this.supclA.zDWsfFRp(obj));
        return this;
    }
}
