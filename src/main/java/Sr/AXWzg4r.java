package Sr;

import java.math.BigInteger;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r implements AAnYcst {
    public static final AXWzg4r eszJ2B0a = new AXWzg4r();

    @Override // Sr.AAnYcst
    public byte[] aXYSYCVY(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        ivfTYNl(bigInteger, w7Cnq5, bigInteger2);
        ivfTYNl(bigInteger, w7Cnq5, bigInteger3);
        return new FjjWA4N(w7Cnq5).eLbhX59K(ASN1Encoding.DER);
    }

    public BigInteger eLbhX59K(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2.signum() < 0 || (bigInteger != null && bigInteger2.compareTo(bigInteger) >= 0)) {
            throw new IllegalArgumentException("Value out of range");
        }
        return bigInteger2;
    }

    @Override // Sr.AAnYcst
    public BigInteger[] eszJ2B0a(BigInteger bigInteger, byte[] bArr) {
        AliKj1I aliKj1I = (AliKj1I) RkdvoZ.sMxPLer(bArr);
        if (aliKj1I.size() == 2) {
            BigInteger bigIntegerZDWsfFRp = zDWsfFRp(bigInteger, aliKj1I, 0);
            BigInteger bigIntegerZDWsfFRp2 = zDWsfFRp(bigInteger, aliKj1I, 1);
            if (wt.MY3jR.eLbhX59K(aXYSYCVY(bigInteger, bigIntegerZDWsfFRp, bigIntegerZDWsfFRp2), bArr)) {
                return new BigInteger[]{bigIntegerZDWsfFRp, bigIntegerZDWsfFRp2};
            }
        }
        throw new IllegalArgumentException("Malformed signature");
    }

    public void ivfTYNl(BigInteger bigInteger, p211gr.W7Cnq5 w7Cnq5, BigInteger bigInteger2) {
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(eLbhX59K(bigInteger, bigInteger2)));
    }

    public BigInteger zDWsfFRp(BigInteger bigInteger, AliKj1I aliKj1I, int i10) {
        return eLbhX59K(bigInteger, ((p211gr.VI3TfJlk) aliKj1I.ceTXybVl(i10)).ceTXybVl());
    }
}
