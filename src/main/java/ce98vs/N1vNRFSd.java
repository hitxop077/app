package ce98vs;

import com.google.common.collect.UhFXwfhx;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements GU39Hcg {
    public boolean ivfTYNl;
    public int zDWsfFRp;
    public final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public final Bv3FS aXYSYCVY = new Bv3FS();
    public final Deque eLbhX59K = new ArrayDeque();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements W7Cnq5 {
        public final long njNibPNp;
        public final UhFXwfhx vo5p9AUA;

        public AAnYcst(long j10, UhFXwfhx uhFXwfhx) {
            this.njNibPNp = j10;
            this.vo5p9AUA = uhFXwfhx;
        }

        @Override // ce98vs.W7Cnq5
        public int dUI84(long j10) {
            return this.njNibPNp > j10 ? 0 : -1;
        }

        @Override // ce98vs.W7Cnq5
        public long eszJ2B0a(int i10) {
            t3jmd7k.MY3jR.eszJ2B0a(i10 == 0);
            return this.njNibPNp;
        }

        @Override // ce98vs.W7Cnq5
        public List oZ7qYn(long j10) {
            return j10 >= this.njNibPNp ? this.vo5p9AUA : UhFXwfhx.of();
        }

        @Override // ce98vs.W7Cnq5
        public int osx7Pl0E() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends VVpVRy {
        public MY3jR() {
        }

        @Override // btej7.GU39Hcg
        public void rtsRj() {
            N1vNRFSd.this.rjljd6i(this);
        }
    }

    public N1vNRFSd() {
        for (int i10 = 0; i10 < 2; i10++) {
            this.eLbhX59K.addFirst(new MY3jR());
        }
        this.zDWsfFRp = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rjljd6i(VVpVRy vVpVRy) {
        t3jmd7k.MY3jR.osx7Pl0E(this.eLbhX59K.size() < 2);
        t3jmd7k.MY3jR.eszJ2B0a(!this.eLbhX59K.contains(vVpVRy));
        vVpVRy.zPJpxWz();
        this.eLbhX59K.addFirst(vVpVRy);
    }

    @Override // btej7.LNd998w
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public VVpVRy eLbhX59K() {
        t3jmd7k.MY3jR.osx7Pl0E(!this.ivfTYNl);
        if (this.zDWsfFRp != 2 || this.eLbhX59K.isEmpty()) {
            return null;
        }
        VVpVRy vVpVRy = (VVpVRy) this.eLbhX59K.removeFirst();
        if (this.aXYSYCVY.yxejkub()) {
            vVpVRy.rjljd6i(4);
        } else {
            Bv3FS bv3FS = this.aXYSYCVY;
            vVpVRy.oyaOvpOs(this.aXYSYCVY.xINpNt2d, new AAnYcst(bv3FS.xINpNt2d, this.eszJ2B0a.eszJ2B0a(((ByteBuffer) t3jmd7k.MY3jR.ivfTYNl(bv3FS.gmzPK)).array())), 0L);
        }
        this.aXYSYCVY.zPJpxWz();
        this.zDWsfFRp = 0;
        return vVpVRy;
    }

    @Override // btej7.LNd998w
    public void flush() {
        t3jmd7k.MY3jR.osx7Pl0E(!this.ivfTYNl);
        this.aXYSYCVY.zPJpxWz();
        this.zDWsfFRp = 0;
    }

    @Override // btej7.LNd998w
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public void zDWsfFRp(Bv3FS bv3FS) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.ivfTYNl);
        t3jmd7k.MY3jR.osx7Pl0E(this.zDWsfFRp == 1);
        t3jmd7k.MY3jR.eszJ2B0a(this.aXYSYCVY == bv3FS);
        this.zDWsfFRp = 2;
    }

    @Override // btej7.LNd998w
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public Bv3FS eszJ2B0a() {
        t3jmd7k.MY3jR.osx7Pl0E(!this.ivfTYNl);
        if (this.zDWsfFRp != 0) {
            return null;
        }
        this.zDWsfFRp = 1;
        return this.aXYSYCVY;
    }

    @Override // btej7.LNd998w
    public void release() {
        this.ivfTYNl = true;
    }

    @Override // ce98vs.GU39Hcg
    public void aXYSYCVY(long j10) {
    }
}
