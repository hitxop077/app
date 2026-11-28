package Fs;

import Er.IMpOqqn;
import Er.ItX6BnZf;
import Er.Jg4Z0Io9;
import Er.NUIvmoc;
import Er.PGzD6265;
import Er.RNKsLmd;
import Er.RkdvoZ;
import Er.VI3TfJlk;
import Gr.AliKj1I;
import Gr.Db8eU7XV;
import Gr.Gyx10a;
import Gr.JmXmcSi;
import Gr.O0DWnU;
import Gr.QChIE25g;
import org.bouncycastle.crypto.FsJiNjAN;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: Fs.MY3jR$MY3jR, reason: collision with other inner class name */
    public static class C0048MY3jR implements QLaNltKD {
        public final QLaNltKD dUI84;
        public final LksRT6 oZ7qYn;
        public final byte[] rjljd6i;

        public C0048MY3jR(QLaNltKD qLaNltKD, LksRT6 lksRT6) {
            this.dUI84 = qLaNltKD;
            this.oZ7qYn = lksRT6;
            this.rjljd6i = new byte[lksRT6.getDigestSize()];
        }

        @Override // org.bouncycastle.crypto.QLaNltKD
        public byte[] aXYSYCVY() {
            this.oZ7qYn.doFinal(this.rjljd6i, 0);
            QLaNltKD qLaNltKD = this.dUI84;
            byte[] bArr = this.rjljd6i;
            qLaNltKD.update(bArr, 0, bArr.length);
            return this.dUI84.aXYSYCVY();
        }

        @Override // org.bouncycastle.crypto.QLaNltKD
        public boolean eszJ2B0a(byte[] bArr) {
            this.oZ7qYn.doFinal(this.rjljd6i, 0);
            QLaNltKD qLaNltKD = this.dUI84;
            byte[] bArr2 = this.rjljd6i;
            qLaNltKD.update(bArr2, 0, bArr2.length);
            return this.dUI84.eszJ2B0a(bArr);
        }

        @Override // org.bouncycastle.crypto.QLaNltKD
        public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
            this.dUI84.init(z10, jqavh);
            this.oZ7qYn.reset();
        }

        @Override // org.bouncycastle.crypto.QLaNltKD
        public void update(byte b10) {
            this.oZ7qYn.update(b10);
        }

        @Override // org.bouncycastle.crypto.QLaNltKD
        public void update(byte[] bArr, int i10, int i11) {
            this.oZ7qYn.update(bArr, i10, i11);
        }
    }

    public static LksRT6 aXYSYCVY(int i10) throws org.bouncycastle.openpgp.XbU7b {
        switch (i10) {
            case 1:
                return new NUIvmoc();
            case 2:
                return new Er.LksRT6();
            case 3:
                return new Jg4Z0Io9();
            case 4:
            case 7:
            default:
                throw new org.bouncycastle.openpgp.XbU7b("cannot recognise digest");
            case 5:
                return new VI3TfJlk();
            case 6:
                return new RNKsLmd();
            case 8:
                return new IMpOqqn();
            case 9:
                return new PGzD6265();
            case 10:
                return new ItX6BnZf();
            case 11:
                return new RkdvoZ();
        }
    }

    public static org.bouncycastle.crypto.MY3jR eLbhX59K(int i10) throws org.bouncycastle.openpgp.XbU7b {
        if (i10 == 1 || i10 == 2) {
            return new Fr.RFQ3AA8(new O0DWnU());
        }
        switch (i10) {
            case 16:
            case 20:
                return new Fr.RFQ3AA8(new JmXmcSi());
            case 17:
                throw new org.bouncycastle.openpgp.XbU7b("Can't use DSA for encryption.");
            case 18:
                throw new org.bouncycastle.openpgp.XbU7b("Not implemented.");
            case 19:
                throw new org.bouncycastle.openpgp.XbU7b("Can't use ECDSA for encryption.");
            default:
                throw new org.bouncycastle.openpgp.XbU7b("unknown asymmetric algorithm: " + i10);
        }
    }

    public static org.bouncycastle.crypto.N1vNRFSd eszJ2B0a(int i10) throws org.bouncycastle.openpgp.XbU7b {
        switch (i10) {
            case 1:
                return new AliKj1I();
            case 2:
                return new Gyx10a();
            case 3:
                return new Gr.GU39Hcg();
            case 4:
                return new Gr.W7Cnq5();
            case 5:
            default:
                throw new org.bouncycastle.openpgp.XbU7b("cannot recognise cipher");
            case 6:
                return new Gr.VI3TfJlk();
            case 7:
            case 8:
            case 9:
                return new Gr.MY3jR();
            case 10:
                return new Db8eU7XV();
            case 11:
            case 12:
            case 13:
                return new Gr.JQAVH();
        }
    }

    public static FsJiNjAN ivfTYNl(int i10) throws org.bouncycastle.openpgp.XbU7b {
        switch (i10) {
            case 7:
            case 8:
            case 9:
                return new QChIE25g(new Gr.MY3jR());
            case 10:
            default:
                throw new org.bouncycastle.openpgp.XbU7b("unknown wrap algorithm: " + i10);
            case 11:
            case 12:
            case 13:
                return new QChIE25g(new Gr.JQAVH());
        }
    }

    public static QLaNltKD zDWsfFRp(int i10, int i11) throws org.bouncycastle.openpgp.XbU7b {
        if (i10 == 1 || i10 == 3) {
            return new Sr.Gyx10a(aXYSYCVY(i11));
        }
        if (i10 == 17) {
            return new Sr.MY3jR(new Sr.LNd998w(), aXYSYCVY(i11));
        }
        if (i10 == 19) {
            return new Sr.MY3jR(new Sr.XbU7b(), aXYSYCVY(i11));
        }
        if (i10 == 22) {
            return new C0048MY3jR(new Sr.HicDZW(), aXYSYCVY(i11));
        }
        throw new org.bouncycastle.openpgp.XbU7b("cannot recognise keyAlgorithm: " + i10);
    }
}
