package Fs;

import Er.NUIvmoc;
import java.io.IOException;
import org.bouncycastle.crypto.LksRT6;
import p754yr.AliKj1I;
import p754yr.GMtmhHQ;
import p754yr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements Es.MY3jR {
    @Override // Es.MY3jR
    public byte[] eszJ2B0a(AliKj1I aliKj1I) throws org.bouncycastle.openpgp.XbU7b {
        LksRT6 nUIvmoc;
        p754yr.LNd998w lNd998wZDWsfFRp = aliKj1I.zDWsfFRp();
        if (aliKj1I.ivfTYNl() <= 3) {
            GMtmhHQ gMtmhHQ = (GMtmhHQ) lNd998wZDWsfFRp;
            try {
                nUIvmoc = new NUIvmoc();
                byte[] encoded = new XR9Xco(gMtmhHQ.aXYSYCVY()).getEncoded();
                nUIvmoc.update(encoded, 2, encoded.length - 2);
                byte[] encoded2 = new XR9Xco(gMtmhHQ.eLbhX59K()).getEncoded();
                nUIvmoc.update(encoded2, 2, encoded2.length - 2);
            } catch (IOException e10) {
                throw new org.bouncycastle.openpgp.XbU7b("can't encode key components: " + e10.getMessage(), e10);
            }
        } else {
            try {
                byte[] bArrELbhX59K = aliKj1I.eLbhX59K();
                Er.LksRT6 lksRT6 = new Er.LksRT6();
                lksRT6.update((byte) -103);
                lksRT6.update((byte) (bArrELbhX59K.length >> 8));
                lksRT6.update((byte) bArrELbhX59K.length);
                lksRT6.update(bArrELbhX59K, 0, bArrELbhX59K.length);
                nUIvmoc = lksRT6;
            } catch (IOException e11) {
                throw new org.bouncycastle.openpgp.XbU7b("can't encode key components: " + e11.getMessage(), e11);
            }
        }
        byte[] bArr = new byte[nUIvmoc.getDigestSize()];
        nUIvmoc.doFinal(bArr, 0);
        return bArr;
    }
}
