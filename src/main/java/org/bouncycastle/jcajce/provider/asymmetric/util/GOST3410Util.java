package org.bouncycastle.jcajce.provider.asymmetric.util;

import Or.AAnYcst;
import Or.BgOcqi;
import Or.CWlPQz9u;
import Or.FsJiNjAN;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import p547rs.HicDZW;
import p547rs.JQAVH;
import p577ss.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class GOST3410Util {
    public static AAnYcst generatePrivateKeyParameter(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof HicDZW)) {
            throw new InvalidKeyException("can't identify GOST3410 private key.");
        }
        HicDZW hicDZW = (HicDZW) privateKey;
        SFMiYa sFMiYaEszJ2B0a = hicDZW.getParameters().eszJ2B0a();
        return new BgOcqi(hicDZW.getX(), new CWlPQz9u(sFMiYaEszJ2B0a.aXYSYCVY(), sFMiYaEszJ2B0a.eLbhX59K(), sFMiYaEszJ2B0a.eszJ2B0a()));
    }

    public static AAnYcst generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof JQAVH) {
            JQAVH jqavh = (JQAVH) publicKey;
            SFMiYa sFMiYaEszJ2B0a = jqavh.getParameters().eszJ2B0a();
            return new FsJiNjAN(jqavh.getY(), new CWlPQz9u(sFMiYaEszJ2B0a.aXYSYCVY(), sFMiYaEszJ2B0a.eLbhX59K(), sFMiYaEszJ2B0a.eszJ2B0a()));
        }
        throw new InvalidKeyException("can't identify GOST3410 public key: " + publicKey.getClass().getName());
    }
}
