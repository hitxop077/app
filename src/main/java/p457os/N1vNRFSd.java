package p457os;

import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertificateFactory;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd implements RFQ3AA8 {
    public final Provider eszJ2B0a;

    public N1vNRFSd(Provider provider) {
        this.eszJ2B0a = provider;
    }

    @Override // p457os.RFQ3AA8
    public AlgorithmParameters aXYSYCVY(String str) {
        return AlgorithmParameters.getInstance(str, this.eszJ2B0a);
    }

    @Override // p457os.RFQ3AA8
    public Signature createSignature(String str) {
        return Signature.getInstance(str, this.eszJ2B0a);
    }

    @Override // p457os.RFQ3AA8
    public SecureRandom dUI84(String str) {
        return SecureRandom.getInstance(str, this.eszJ2B0a);
    }

    @Override // p457os.RFQ3AA8
    public MessageDigest eLbhX59K(String str) {
        return MessageDigest.getInstance(str, this.eszJ2B0a);
    }

    @Override // p457os.RFQ3AA8
    public Cipher eszJ2B0a(String str) {
        return Cipher.getInstance(str, this.eszJ2B0a);
    }

    @Override // p457os.RFQ3AA8
    public SecretKeyFactory ivfTYNl(String str) {
        return SecretKeyFactory.getInstance(str, this.eszJ2B0a);
    }

    @Override // p457os.RFQ3AA8
    public Mac oZ7qYn(String str) {
        return Mac.getInstance(str, this.eszJ2B0a);
    }

    @Override // p457os.RFQ3AA8
    public KeyFactory osx7Pl0E(String str) {
        return KeyFactory.getInstance(str, this.eszJ2B0a);
    }

    @Override // p457os.RFQ3AA8
    public CertificateFactory zDWsfFRp(String str) {
        return CertificateFactory.getInstance(str, this.eszJ2B0a);
    }
}
