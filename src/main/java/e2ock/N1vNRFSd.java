package e2ock;

import ce98vs.Bv3FS;
import ce98vs.GU39Hcg;
import ce98vs.VVpVRy;
import ce98vs.W7Cnq5;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import kotlin.jvm.internal.LongCompanionObject;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd implements GU39Hcg {
    public final ArrayDeque aXYSYCVY;
    public final PriorityQueue eLbhX59K;
    public final ArrayDeque eszJ2B0a = new ArrayDeque();
    public long ivfTYNl;
    public long osx7Pl0E;
    public AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Bv3FS implements Comparable {
        public long i2VlO;

        public AAnYcst() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
        public int compareTo(AAnYcst aAnYcst) {
            if (yxejkub() != aAnYcst.yxejkub()) {
                return yxejkub() ? 1 : -1;
            }
            long j10 = this.xINpNt2d - aAnYcst.xINpNt2d;
            if (j10 == 0) {
                j10 = this.i2VlO - aAnYcst.i2VlO;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends VVpVRy {
        public btej7.GU39Hcg.MY3jR fdmP9GD;

        public RFQ3AA8(btej7.GU39Hcg.MY3jR mY3jR) {
            this.fdmP9GD = mY3jR;
        }

        @Override // btej7.GU39Hcg
        public final void rtsRj() {
            this.fdmP9GD.eszJ2B0a(this);
        }
    }

    public N1vNRFSd() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.eszJ2B0a.add(new AAnYcst());
        }
        this.aXYSYCVY = new ArrayDeque();
        for (int i11 = 0; i11 < 2; i11++) {
            this.aXYSYCVY.add(new RFQ3AA8(new btej7.GU39Hcg.MY3jR() { // from class: e2ock.LNd998w
                @Override // btej7.GU39Hcg.MY3jR
                public final void eszJ2B0a(btej7.GU39Hcg gU39Hcg) {
                    this.eszJ2B0a.uYRSwDm((N1vNRFSd.RFQ3AA8) gU39Hcg);
                }
            }));
        }
        this.eLbhX59K = new PriorityQueue();
    }

    @Override // ce98vs.GU39Hcg
    public void aXYSYCVY(long j10) {
        this.ivfTYNl = j10;
    }

    @Override // btej7.LNd998w
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public Bv3FS eszJ2B0a() {
        t3jmd7k.MY3jR.osx7Pl0E(this.zDWsfFRp == null);
        if (this.eszJ2B0a.isEmpty()) {
            return null;
        }
        AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.pollFirst();
        this.zDWsfFRp = aAnYcst;
        return aAnYcst;
    }

    @Override // btej7.LNd998w
    public void flush() {
        this.osx7Pl0E = 0L;
        this.ivfTYNl = 0L;
        while (!this.eLbhX59K.isEmpty()) {
            uTIfLNK0((AAnYcst) YcaGN.zPJpxWz((AAnYcst) this.eLbhX59K.poll()));
        }
        AAnYcst aAnYcst = this.zDWsfFRp;
        if (aAnYcst != null) {
            uTIfLNK0(aAnYcst);
            this.zDWsfFRp = null;
        }
    }

    public abstract W7Cnq5 ivfTYNl();

    @Override // btej7.LNd998w
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public VVpVRy eLbhX59K() {
        if (this.aXYSYCVY.isEmpty()) {
            return null;
        }
        while (!this.eLbhX59K.isEmpty() && ((AAnYcst) YcaGN.zPJpxWz((AAnYcst) this.eLbhX59K.peek())).xINpNt2d <= this.ivfTYNl) {
            AAnYcst aAnYcst = (AAnYcst) YcaGN.zPJpxWz((AAnYcst) this.eLbhX59K.poll());
            if (aAnYcst.yxejkub()) {
                VVpVRy vVpVRy = (VVpVRy) YcaGN.zPJpxWz((VVpVRy) this.aXYSYCVY.pollFirst());
                vVpVRy.rjljd6i(4);
                uTIfLNK0(aAnYcst);
                return vVpVRy;
            }
            osx7Pl0E(aAnYcst);
            if (qLLw0g()) {
                W7Cnq5 w7Cnq5IvfTYNl = ivfTYNl();
                VVpVRy vVpVRy2 = (VVpVRy) YcaGN.zPJpxWz((VVpVRy) this.aXYSYCVY.pollFirst());
                vVpVRy2.oyaOvpOs(aAnYcst.xINpNt2d, w7Cnq5IvfTYNl, LongCompanionObject.MAX_VALUE);
                uTIfLNK0(aAnYcst);
                return vVpVRy2;
            }
            uTIfLNK0(aAnYcst);
        }
        return null;
    }

    public abstract void osx7Pl0E(Bv3FS bv3FS);

    @Override // btej7.LNd998w
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void zDWsfFRp(Bv3FS bv3FS) {
        t3jmd7k.MY3jR.eszJ2B0a(bv3FS == this.zDWsfFRp);
        AAnYcst aAnYcst = (AAnYcst) bv3FS;
        if (aAnYcst.uYRSwDm()) {
            uTIfLNK0(aAnYcst);
        } else {
            long j10 = this.osx7Pl0E;
            this.osx7Pl0E = 1 + j10;
            aAnYcst.i2VlO = j10;
            this.eLbhX59K.add(aAnYcst);
        }
        this.zDWsfFRp = null;
    }

    public abstract boolean qLLw0g();

    public final VVpVRy rjljd6i() {
        return (VVpVRy) this.aXYSYCVY.pollFirst();
    }

    public final void uTIfLNK0(AAnYcst aAnYcst) {
        aAnYcst.zPJpxWz();
        this.eszJ2B0a.add(aAnYcst);
    }

    public void uYRSwDm(VVpVRy vVpVRy) {
        vVpVRy.zPJpxWz();
        this.aXYSYCVY.add(vVpVRy);
    }

    public final long zPJpxWz() {
        return this.ivfTYNl;
    }

    @Override // btej7.LNd998w
    public void release() {
    }
}
