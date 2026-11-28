package Fs;

import Or.TPlO3;
import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.crypto.QLaNltKD;
import org.bouncycastle.openpgp.Gyx10a;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements Es.LNd998w {
    public int eLbhX59K;
    public int ivfTYNl;
    public SecureRandom zDWsfFRp;
    public W7Cnq5 eszJ2B0a = new W7Cnq5();
    public GU39Hcg aXYSYCVY = new GU39Hcg();

    public class MY3jR implements Es.RFQ3AA8 {
        public final /* synthetic */ Gyx10a aXYSYCVY;
        public final /* synthetic */ QLaNltKD eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ Es.Bv3FS zDWsfFRp;

        public MY3jR(int i10, Gyx10a gyx10a, QLaNltKD qLaNltKD, Es.Bv3FS bv3FS) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = gyx10a;
            this.eLbhX59K = qLaNltKD;
            this.zDWsfFRp = bv3FS;
        }

        @Override // Es.RFQ3AA8
        public byte[] aXYSYCVY() {
            return this.zDWsfFRp.aXYSYCVY();
        }

        @Override // Es.RFQ3AA8
        public int eLbhX59K() {
            return LNd998w.this.eLbhX59K;
        }

        @Override // Es.RFQ3AA8
        public OutputStream eszJ2B0a() {
            return new yt.LNd998w(new SFMiYa(this.eLbhX59K), this.zDWsfFRp.eszJ2B0a());
        }

        @Override // Es.RFQ3AA8
        public int getType() {
            return this.eszJ2B0a;
        }

        @Override // Es.RFQ3AA8
        public long ivfTYNl() {
            return this.aXYSYCVY.eszJ2B0a();
        }

        @Override // Es.RFQ3AA8
        public byte[] osx7Pl0E() {
            try {
                return this.eLbhX59K.aXYSYCVY();
            } catch (org.bouncycastle.crypto.Lx1jI unused) {
                throw new IllegalStateException("unable to create signature");
            }
        }

        @Override // Es.RFQ3AA8
        public int zDWsfFRp() {
            return LNd998w.this.ivfTYNl;
        }
    }

    public LNd998w(int i10, int i11) {
        this.ivfTYNl = i10;
        this.eLbhX59K = i11;
    }

    @Override // Es.LNd998w
    public Es.RFQ3AA8 eszJ2B0a(int i10, Gyx10a gyx10a) throws org.bouncycastle.openpgp.XbU7b {
        Es.Bv3FS bv3FS = this.eszJ2B0a.get(this.eLbhX59K);
        QLaNltKD qLaNltKDZDWsfFRp = Fs.MY3jR.zDWsfFRp(this.ivfTYNl, this.eLbhX59K);
        qLaNltKDZDWsfFRp.init(true, this.zDWsfFRp != null ? new TPlO3(this.aXYSYCVY.eszJ2B0a(gyx10a), this.zDWsfFRp) : this.aXYSYCVY.eszJ2B0a(gyx10a));
        return new MY3jR(i10, gyx10a, qLaNltKDZDWsfFRp, bv3FS);
    }
}
