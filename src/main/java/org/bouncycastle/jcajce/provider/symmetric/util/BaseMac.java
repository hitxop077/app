package org.bouncycastle.jcajce.provider.symmetric.util;

import Jr.W7Cnq5;
import Or.Db8eU7XV;
import Or.IJQvNt;
import Or.VX4rr;
import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.MacSpi;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import kotlin.io.ConstantsKt;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.ZKBAd;
import p335ks.HicDZW;
import p428ns.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class BaseMac extends MacSpi implements PBE {
    private int keySize;
    private ZKBAd macEngine;
    private int pbeHash;
    private int scheme;

    public BaseMac(ZKBAd zKBAd) {
        this.scheme = 2;
        this.pbeHash = 1;
        this.keySize = Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
        this.macEngine = zKBAd;
    }

    private static Hashtable copyMap(Map map) {
        Hashtable hashtable = new Hashtable();
        for (Object obj : map.keySet()) {
            hashtable.put(obj, map.get(obj));
        }
        return hashtable;
    }

    @Override // javax.crypto.MacSpi
    public byte[] engineDoFinal() {
        byte[] bArr = new byte[engineGetMacLength()];
        this.macEngine.doFinal(bArr, 0);
        return bArr;
    }

    @Override // javax.crypto.MacSpi
    public int engineGetMacLength() {
        return this.macEngine.getMacSize();
    }

    @Override // javax.crypto.MacSpi
    public void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        int i10;
        JQAVH jqavhMakePBEMacParameters;
        if (key == null) {
            throw new InvalidKeyException("key is null");
        }
        if (key instanceof HicDZW) {
            try {
                SecretKey secretKey = (SecretKey) key;
                try {
                    PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
                    if ((secretKey instanceof PBEKey) && pBEParameterSpec == null) {
                        PBEKey pBEKey = (PBEKey) secretKey;
                        pBEParameterSpec = new PBEParameterSpec(pBEKey.getSalt(), pBEKey.getIterationCount());
                    }
                    int i11 = 256;
                    if (this.macEngine.getAlgorithmName().startsWith("GOST")) {
                        i10 = 6;
                    } else {
                        ZKBAd zKBAd = this.macEngine;
                        if (!(zKBAd instanceof W7Cnq5) || zKBAd.getAlgorithmName().startsWith("SHA-1")) {
                            i10 = 1;
                        } else if (this.macEngine.getAlgorithmName().startsWith("SHA-224")) {
                            i10 = 7;
                            i11 = 224;
                        } else if (this.macEngine.getAlgorithmName().startsWith("SHA-256")) {
                            i10 = 4;
                        } else if (this.macEngine.getAlgorithmName().startsWith("SHA-384")) {
                            i10 = 8;
                            i11 = 384;
                        } else if (this.macEngine.getAlgorithmName().startsWith("SHA-512")) {
                            i10 = 9;
                            i11 = ConstantsKt.MINIMUM_BLOCK_SIZE;
                        } else {
                            if (!this.macEngine.getAlgorithmName().startsWith("RIPEMD160")) {
                                throw new InvalidAlgorithmParameterException("no PKCS12 mapping for HMAC: " + this.macEngine.getAlgorithmName());
                            }
                            i10 = 2;
                        }
                        i11 = 160;
                    }
                    jqavhMakePBEMacParameters = PBE.Util.makePBEMacParameters(secretKey, 2, i10, i11, pBEParameterSpec);
                } catch (Exception unused) {
                    throw new InvalidAlgorithmParameterException("PKCS12 requires a PBEParameterSpec");
                }
            } catch (Exception unused2) {
                throw new InvalidKeyException("PKCS12 requires a SecretKey/PBEKey");
            }
        } else if (key instanceof BCPBEKey) {
            BCPBEKey bCPBEKey = (BCPBEKey) key;
            if (bCPBEKey.getParam() != null) {
                jqavhMakePBEMacParameters = bCPBEKey.getParam();
            } else {
                if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                }
                jqavhMakePBEMacParameters = PBE.Util.makePBEMacParameters(bCPBEKey, algorithmParameterSpec);
            }
        } else {
            if (algorithmParameterSpec instanceof PBEParameterSpec) {
                throw new InvalidAlgorithmParameterException("inappropriate parameter type: " + algorithmParameterSpec.getClass().getName());
            }
            jqavhMakePBEMacParameters = new VX4rr(key.getEncoded());
        }
        VX4rr vX4rr = jqavhMakePBEMacParameters instanceof Db8eU7XV ? (VX4rr) ((Db8eU7XV) jqavhMakePBEMacParameters).aXYSYCVY() : (VX4rr) jqavhMakePBEMacParameters;
        if (algorithmParameterSpec instanceof MY3jR) {
            MY3jR mY3jR = (MY3jR) algorithmParameterSpec;
            jqavhMakePBEMacParameters = new Or.MY3jR(vX4rr, mY3jR.aXYSYCVY(), mY3jR.eLbhX59K(), mY3jR.eszJ2B0a());
        } else if (algorithmParameterSpec instanceof IvParameterSpec) {
            jqavhMakePBEMacParameters = new Db8eU7XV(vX4rr, ((IvParameterSpec) algorithmParameterSpec).getIV());
        } else if (algorithmParameterSpec instanceof RC2ParameterSpec) {
            RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
            jqavhMakePBEMacParameters = new Db8eU7XV(new IJQvNt(vX4rr.aXYSYCVY(), rC2ParameterSpec.getEffectiveKeyBits()), rC2ParameterSpec.getIV());
        } else if (algorithmParameterSpec == null) {
            jqavhMakePBEMacParameters = new VX4rr(key.getEncoded());
        } else if (GcmSpecUtil.isGcmSpec(algorithmParameterSpec)) {
            jqavhMakePBEMacParameters = GcmSpecUtil.extractAeadParameters(vX4rr, algorithmParameterSpec);
        } else if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
            throw new InvalidAlgorithmParameterException("unknown parameter type: " + algorithmParameterSpec.getClass().getName());
        }
        try {
            this.macEngine.init(jqavhMakePBEMacParameters);
        } catch (Exception e10) {
            throw new InvalidAlgorithmParameterException("cannot initialize MAC: " + e10.getMessage());
        }
    }

    @Override // javax.crypto.MacSpi
    public void engineReset() {
        this.macEngine.reset();
    }

    @Override // javax.crypto.MacSpi
    public void engineUpdate(byte b10) {
        this.macEngine.update(b10);
    }

    public BaseMac(ZKBAd zKBAd, int i10, int i11, int i12) {
        this.macEngine = zKBAd;
        this.scheme = i10;
        this.pbeHash = i11;
        this.keySize = i12;
    }

    @Override // javax.crypto.MacSpi
    public void engineUpdate(byte[] bArr, int i10, int i11) {
        this.macEngine.update(bArr, i10, i11);
    }
}
