package p335ks;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.PublicKey;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p272ir.MY3jR;
import p457os.LNd998w;
import p696wr.AAnYcst;
import p696wr.H8UuVVi;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements PublicKey {
    private final byte[] digest;
    private final AAnYcst digestAlg;
    private final H8UuVVi location;

    public N1vNRFSd(p272ir.N1vNRFSd n1vNRFSd) {
        this(n1vNRFSd.qLLw0g(), n1vNRFSd.zDWsfFRp(), n1vNRFSd.ivfTYNl());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "ExternalKey";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new O0DWnU(new AAnYcst(MY3jR.i8UtiT), new p272ir.N1vNRFSd(this.location, this.digestAlg, this.digest)).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode composite key: " + e10.getMessage());
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public N1vNRFSd(PublicKey publicKey, H8UuVVi h8UuVVi, MessageDigest messageDigest) {
        this(h8UuVVi, LNd998w.eszJ2B0a(messageDigest.getAlgorithm()), messageDigest.digest(publicKey.getEncoded()));
    }

    public N1vNRFSd(H8UuVVi h8UuVVi, AAnYcst aAnYcst, byte[] bArr) {
        this.location = h8UuVVi;
        this.digestAlg = aAnYcst;
        this.digest = wt.MY3jR.oZ7qYn(bArr);
    }
}
