package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import Or.AAnYcst;
import Or.QChIE25g;
import Or.UjGBKKw;
import Or.UvR31Td;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import p547rs.N1vNRFSd;
import p547rs.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class ElGamalUtil {
    public static AAnYcst generatePrivateKeyParameter(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) privateKey;
            return new QChIE25g(n1vNRFSd.getX(), new UjGBKKw(n1vNRFSd.getParameters().aXYSYCVY(), n1vNRFSd.getParameters().eszJ2B0a()));
        }
        if (!(privateKey instanceof DHPrivateKey)) {
            throw new InvalidKeyException("can't identify private key for El Gamal.");
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) privateKey;
        return new QChIE25g(dHPrivateKey.getX(), new UjGBKKw(dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG()));
    }

    public static AAnYcst generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof XbU7b) {
            XbU7b xbU7b = (XbU7b) publicKey;
            return new UvR31Td(xbU7b.getY(), new UjGBKKw(xbU7b.getParameters().aXYSYCVY(), xbU7b.getParameters().eszJ2B0a()));
        }
        if (!(publicKey instanceof DHPublicKey)) {
            throw new InvalidKeyException("can't identify public key for El Gamal.");
        }
        DHPublicKey dHPublicKey = (DHPublicKey) publicKey;
        return new UvR31Td(dHPublicKey.getY(), new UjGBKKw(dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG()));
    }
}
