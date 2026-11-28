package p457os;

import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertificateFactory;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;

/* JADX INFO: loaded from: classes5.dex */
public interface RFQ3AA8 {
    AlgorithmParameters aXYSYCVY(String str);

    Signature createSignature(String str);

    SecureRandom dUI84(String str);

    MessageDigest eLbhX59K(String str);

    Cipher eszJ2B0a(String str);

    SecretKeyFactory ivfTYNl(String str);

    Mac oZ7qYn(String str);

    KeyFactory osx7Pl0E(String str);

    CertificateFactory zDWsfFRp(String str);
}
