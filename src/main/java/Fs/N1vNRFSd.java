package Fs;

import java.io.OutputStream;
import org.bouncycastle.crypto.QLaNltKD;
import org.bouncycastle.openpgp.NUIvmoc;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements Es.W7Cnq5 {
    public GU39Hcg eszJ2B0a = new GU39Hcg();

    public class MY3jR implements Es.XbU7b {
        public int aXYSYCVY;
        public int eszJ2B0a;

        /* JADX INFO: renamed from: Fs.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        public class C0049MY3jR implements Es.N1vNRFSd {
            public final /* synthetic */ QLaNltKD aXYSYCVY;
            public final /* synthetic */ NUIvmoc eszJ2B0a;

            public C0049MY3jR(NUIvmoc nUIvmoc, QLaNltKD qLaNltKD) {
                this.eszJ2B0a = nUIvmoc;
                this.aXYSYCVY = qLaNltKD;
            }

            @Override // Es.N1vNRFSd
            public OutputStream eszJ2B0a() {
                return new SFMiYa(this.aXYSYCVY);
            }

            @Override // Es.N1vNRFSd
            public boolean verify(byte[] bArr) {
                return this.aXYSYCVY.eszJ2B0a(bArr);
            }
        }

        public MY3jR(int i10, int i11) {
            this.aXYSYCVY = i10;
            this.eszJ2B0a = i11;
        }

        @Override // Es.XbU7b
        public Es.N1vNRFSd eszJ2B0a(NUIvmoc nUIvmoc) throws org.bouncycastle.openpgp.XbU7b {
            QLaNltKD qLaNltKDZDWsfFRp = Fs.MY3jR.zDWsfFRp(this.aXYSYCVY, this.eszJ2B0a);
            qLaNltKDZDWsfFRp.init(false, N1vNRFSd.this.eszJ2B0a.aXYSYCVY(nUIvmoc));
            return new C0049MY3jR(nUIvmoc, qLaNltKDZDWsfFRp);
        }
    }

    @Override // Es.W7Cnq5
    public Es.XbU7b eszJ2B0a(int i10, int i11) {
        return new MY3jR(i10, i11);
    }
}
