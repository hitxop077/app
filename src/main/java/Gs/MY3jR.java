package Gs;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import org.bouncycastle.openpgp.XbU7b;
import p457os.AAnYcst;
import p457os.RFQ3AA8;
import p754yr.AliKj1I;
import p754yr.GMtmhHQ;
import p754yr.LNd998w;
import p754yr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements Es.MY3jR {
    public final RFQ3AA8 eszJ2B0a;

    public MY3jR() {
        this(new AAnYcst());
    }

    @Override // Es.MY3jR
    public byte[] eszJ2B0a(AliKj1I aliKj1I) throws XbU7b {
        LNd998w lNd998wZDWsfFRp = aliKj1I.zDWsfFRp();
        if (aliKj1I.ivfTYNl() <= 3) {
            GMtmhHQ gMtmhHQ = (GMtmhHQ) lNd998wZDWsfFRp;
            try {
                MessageDigest messageDigestELbhX59K = this.eszJ2B0a.eLbhX59K("MD5");
                byte[] encoded = new XR9Xco(gMtmhHQ.aXYSYCVY()).getEncoded();
                messageDigestELbhX59K.update(encoded, 2, encoded.length - 2);
                byte[] encoded2 = new XR9Xco(gMtmhHQ.eLbhX59K()).getEncoded();
                messageDigestELbhX59K.update(encoded2, 2, encoded2.length - 2);
                return messageDigestELbhX59K.digest();
            } catch (IOException e10) {
                throw new XbU7b("can't encode key components: " + e10.getMessage(), e10);
            } catch (NoSuchAlgorithmException e11) {
                throw new XbU7b("can't find MD5", e11);
            } catch (NoSuchProviderException e12) {
                throw new XbU7b("can't find MD5", e12);
            }
        }
        try {
            byte[] bArrELbhX59K = aliKj1I.eLbhX59K();
            MessageDigest messageDigestELbhX59K2 = this.eszJ2B0a.eLbhX59K("SHA1");
            messageDigestELbhX59K2.update((byte) -103);
            messageDigestELbhX59K2.update((byte) (bArrELbhX59K.length >> 8));
            messageDigestELbhX59K2.update((byte) bArrELbhX59K.length);
            messageDigestELbhX59K2.update(bArrELbhX59K);
            return messageDigestELbhX59K2.digest();
        } catch (IOException e13) {
            throw new XbU7b("can't encode key components: " + e13.getMessage(), e13);
        } catch (NoSuchAlgorithmException e14) {
            throw new XbU7b("can't find SHA1", e14);
        } catch (NoSuchProviderException e15) {
            throw new XbU7b("can't find SHA1", e15);
        }
    }

    public MY3jR(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
    }
}
