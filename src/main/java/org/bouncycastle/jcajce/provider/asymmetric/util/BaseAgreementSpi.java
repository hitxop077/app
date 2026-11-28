package org.bouncycastle.jcajce.provider.asymmetric.util;

import Or.AL02fFI;
import Or.ECK8f;
import Or.LNd998w;
import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.io.ConstantsKt;
import org.bouncycastle.crypto.H8UuVVi;
import org.bouncycastle.crypto.XR9Xco;
import p181fs.RFQ3AA8;
import p211gr.JmXmcSi;
import p243hs.MY3jR;
import p427nr.AAnYcst;
import p428ns.W7Cnq5;
import p486pr.SFMiYa;
import wt.AXWzg4r;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseAgreementSpi extends KeyAgreementSpi {
    private static final Map<String, JmXmcSi> defaultOids;
    private static final Hashtable des;
    private static final Map<String, Integer> keySizes;
    private static final Map<String, String> nameTable;
    private static final Hashtable oids;
    private W7Cnq5 hybridSpec;
    protected final String kaAlgorithm;
    protected final XR9Xco kdf;
    protected byte[] ukmParameters;
    protected byte[] ukmParametersSalt;

    static {
        HashMap map = new HashMap();
        defaultOids = map;
        HashMap map2 = new HashMap();
        keySizes = map2;
        HashMap map3 = new HashMap();
        nameTable = map3;
        Hashtable hashtable = new Hashtable();
        oids = hashtable;
        Hashtable hashtable2 = new Hashtable();
        des = hashtable2;
        Integer numIvfTYNl = HicDZW.ivfTYNl(64);
        Integer numIvfTYNl2 = HicDZW.ivfTYNl(128);
        Integer numIvfTYNl3 = HicDZW.ivfTYNl(192);
        Integer numIvfTYNl4 = HicDZW.ivfTYNl(256);
        map2.put("DES", numIvfTYNl);
        map2.put("DESEDE", numIvfTYNl3);
        map2.put("BLOWFISH", numIvfTYNl2);
        map2.put(Constants.ALGTHM_TYPE_AES, numIvfTYNl4);
        map2.put(AAnYcst.c1pvtY.d3penA(), numIvfTYNl2);
        map2.put(AAnYcst.z3luKc.d3penA(), numIvfTYNl3);
        map2.put(AAnYcst.fIz14cTt.d3penA(), numIvfTYNl4);
        map2.put(AAnYcst.eImdmIyv.d3penA(), numIvfTYNl2);
        map2.put(AAnYcst.egsKh.d3penA(), numIvfTYNl3);
        JmXmcSi jmXmcSi = AAnYcst.sVizei;
        map2.put(jmXmcSi.d3penA(), numIvfTYNl4);
        map2.put(AAnYcst.eTQUrp.d3penA(), numIvfTYNl2);
        map2.put(AAnYcst.d3penA.d3penA(), numIvfTYNl3);
        map2.put(AAnYcst.rrOpSI.d3penA(), numIvfTYNl4);
        map2.put(AAnYcst.mK94T.d3penA(), numIvfTYNl2);
        map2.put(AAnYcst.ceTXybVl.d3penA(), numIvfTYNl3);
        map2.put(AAnYcst.m7KrVcu.d3penA(), numIvfTYNl4);
        JmXmcSi jmXmcSi2 = AAnYcst.nyeBEo;
        map2.put(jmXmcSi2.d3penA(), numIvfTYNl2);
        map2.put(AAnYcst.f4bPf.d3penA(), numIvfTYNl3);
        map2.put(AAnYcst.hOK23P5.d3penA(), numIvfTYNl4);
        JmXmcSi jmXmcSi3 = AAnYcst.jdF33N;
        map2.put(jmXmcSi3.d3penA(), numIvfTYNl2);
        map2.put(AAnYcst.sgXstV.d3penA(), numIvfTYNl3);
        map2.put(AAnYcst.gOqrBax.d3penA(), numIvfTYNl4);
        map2.put(AAnYcst.wtGiK9b.d3penA(), numIvfTYNl2);
        map2.put(AAnYcst.myMyVU.d3penA(), numIvfTYNl3);
        map2.put(AAnYcst.yiLiUsMh.d3penA(), numIvfTYNl4);
        JmXmcSi jmXmcSi4 = MY3jR.zDWsfFRp;
        map2.put(jmXmcSi4.d3penA(), numIvfTYNl2);
        JmXmcSi jmXmcSi5 = MY3jR.ivfTYNl;
        map2.put(jmXmcSi5.d3penA(), numIvfTYNl3);
        JmXmcSi jmXmcSi6 = MY3jR.osx7Pl0E;
        map2.put(jmXmcSi6.d3penA(), numIvfTYNl4);
        JmXmcSi jmXmcSi7 = p151es.MY3jR.zDWsfFRp;
        map2.put(jmXmcSi7.d3penA(), numIvfTYNl2);
        JmXmcSi jmXmcSi8 = SFMiYa.r1Qlf;
        map2.put(jmXmcSi8.d3penA(), numIvfTYNl3);
        JmXmcSi jmXmcSi9 = SFMiYa.oFBLnx7;
        map2.put(jmXmcSi9.d3penA(), numIvfTYNl3);
        JmXmcSi jmXmcSi10 = p273is.AAnYcst.ivfTYNl;
        map2.put(jmXmcSi10.d3penA(), numIvfTYNl);
        JmXmcSi jmXmcSi11 = p334kr.MY3jR.osx7Pl0E;
        map2.put(jmXmcSi11.d3penA(), numIvfTYNl4);
        map2.put(p334kr.MY3jR.zDWsfFRp.d3penA(), numIvfTYNl4);
        map2.put(p334kr.MY3jR.ivfTYNl.d3penA(), numIvfTYNl4);
        JmXmcSi jmXmcSi12 = SFMiYa.yRhi0ouT;
        map2.put(jmXmcSi12.d3penA(), HicDZW.ivfTYNl(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED));
        JmXmcSi jmXmcSi13 = SFMiYa.rCZ0V;
        map2.put(jmXmcSi13.d3penA(), numIvfTYNl4);
        JmXmcSi jmXmcSi14 = SFMiYa.pGHyP;
        map2.put(jmXmcSi14.d3penA(), HicDZW.ivfTYNl(384));
        JmXmcSi jmXmcSi15 = SFMiYa.zgyCN88q;
        map2.put(jmXmcSi15.d3penA(), HicDZW.ivfTYNl(ConstantsKt.MINIMUM_BLOCK_SIZE));
        map.put("DESEDE", jmXmcSi9);
        map.put(Constants.ALGTHM_TYPE_AES, jmXmcSi);
        JmXmcSi jmXmcSi16 = MY3jR.eLbhX59K;
        map.put("CAMELLIA", jmXmcSi16);
        JmXmcSi jmXmcSi17 = p151es.MY3jR.eszJ2B0a;
        map.put("SEED", jmXmcSi17);
        map.put("DES", jmXmcSi10);
        map3.put(RFQ3AA8.n84TFkA9.d3penA(), "CAST5");
        map3.put(RFQ3AA8.sMxPLer.d3penA(), "IDEA");
        map3.put(RFQ3AA8.mK94T.d3penA(), "Blowfish");
        map3.put(RFQ3AA8.eTQUrp.d3penA(), "Blowfish");
        map3.put(RFQ3AA8.nyeBEo.d3penA(), "Blowfish");
        map3.put(RFQ3AA8.wtGiK9b.d3penA(), "Blowfish");
        map3.put(p273is.AAnYcst.zDWsfFRp.d3penA(), "DES");
        map3.put(jmXmcSi10.d3penA(), "DES");
        map3.put(p273is.AAnYcst.dUI84.d3penA(), "DES");
        map3.put(p273is.AAnYcst.osx7Pl0E.d3penA(), "DES");
        map3.put(p273is.AAnYcst.oZ7qYn.d3penA(), "DESede");
        map3.put(jmXmcSi9.d3penA(), "DESede");
        map3.put(jmXmcSi8.d3penA(), "DESede");
        map3.put(SFMiYa.iQJlO.d3penA(), "RC2");
        map3.put(jmXmcSi12.d3penA(), "HmacSHA1");
        map3.put(SFMiYa.iQPti.d3penA(), "HmacSHA224");
        map3.put(jmXmcSi13.d3penA(), "HmacSHA256");
        map3.put(jmXmcSi14.d3penA(), "HmacSHA384");
        map3.put(jmXmcSi15.d3penA(), "HmacSHA512");
        map3.put(MY3jR.eszJ2B0a.d3penA(), "Camellia");
        map3.put(MY3jR.aXYSYCVY.d3penA(), "Camellia");
        map3.put(jmXmcSi16.d3penA(), "Camellia");
        map3.put(jmXmcSi4.d3penA(), "Camellia");
        map3.put(jmXmcSi5.d3penA(), "Camellia");
        map3.put(jmXmcSi6.d3penA(), "Camellia");
        map3.put(jmXmcSi7.d3penA(), "SEED");
        map3.put(jmXmcSi17.d3penA(), "SEED");
        map3.put(p151es.MY3jR.aXYSYCVY.d3penA(), "SEED");
        map3.put(jmXmcSi11.d3penA(), "GOST28147");
        map3.put(jmXmcSi2.d3penA(), Constants.ALGTHM_TYPE_AES);
        map3.put(jmXmcSi3.d3penA(), Constants.ALGTHM_TYPE_AES);
        map3.put(jmXmcSi3.d3penA(), Constants.ALGTHM_TYPE_AES);
        hashtable.put("DESEDE", jmXmcSi9);
        hashtable.put(Constants.ALGTHM_TYPE_AES, jmXmcSi);
        hashtable.put("DES", jmXmcSi10);
        hashtable2.put("DES", "DES");
        hashtable2.put("DESEDE", "DES");
        hashtable2.put(jmXmcSi10.d3penA(), "DES");
        hashtable2.put(jmXmcSi9.d3penA(), "DES");
        hashtable2.put(jmXmcSi8.d3penA(), "DES");
    }

    public BaseAgreementSpi(String str, XR9Xco xR9Xco) {
        this.kaAlgorithm = str;
        this.kdf = xR9Xco;
    }

    private byte[] calcSecret() {
        return doCalcSecret();
    }

    public static String getAlgorithm(String str) {
        if (str.indexOf(91) > 0) {
            return str.substring(0, str.indexOf(91));
        }
        if (str.startsWith(AAnYcst.sMxPLer.d3penA())) {
            return Constants.ALGTHM_TYPE_AES;
        }
        if (str.startsWith(Zr.MY3jR.rjljd6i.d3penA())) {
            return "Serpent";
        }
        String str2 = nameTable.get(AXWzg4r.q1ORKN(str));
        return str2 != null ? str2 : str;
    }

    public static int getKeySize(String str) {
        if (str.indexOf(91) > 0) {
            return Integer.parseInt(str.substring(str.indexOf(91) + 1, str.indexOf(93)));
        }
        String strQ1ORKN = AXWzg4r.q1ORKN(str);
        Map<String, Integer> map = keySizes;
        if (map.containsKey(strQ1ORKN)) {
            return map.get(strQ1ORKN).intValue();
        }
        return -1;
    }

    private byte[] getSharedSecretBytes(byte[] bArr, String str, int i10) throws NoSuchAlgorithmException {
        H8UuVVi aL02fFI;
        XR9Xco xR9Xco = this.kdf;
        if (xR9Xco == null) {
            if (i10 <= 0) {
                return bArr;
            }
            int i11 = i10 / 8;
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, i11);
            wt.MY3jR.dUI84(bArr);
            return bArr2;
        }
        if (i10 < 0) {
            throw new NoSuchAlgorithmException("unknown algorithm encountered: " + str);
        }
        int i12 = i10 / 8;
        byte[] bArr3 = new byte[i12];
        if (!(xR9Xco instanceof Cr.RFQ3AA8)) {
            if (xR9Xco instanceof org.bouncycastle.crypto.generators.SFMiYa) {
                xR9Xco.init(new ECK8f(bArr, this.ukmParametersSalt, this.ukmParameters));
            } else {
                aL02fFI = new AL02fFI(bArr, this.ukmParameters);
            }
            this.kdf.generateBytes(bArr3, 0, i12);
            wt.MY3jR.dUI84(bArr);
            return bArr3;
        }
        if (str == null) {
            throw new NoSuchAlgorithmException("algorithm OID is null");
        }
        try {
            aL02fFI = new Cr.AAnYcst(new JmXmcSi(str), i10, bArr, this.ukmParameters);
        } catch (IllegalArgumentException unused) {
            throw new NoSuchAlgorithmException("no OID for algorithm: " + str);
        }
        this.kdf.init(aL02fFI);
        this.kdf.generateBytes(bArr3, 0, i12);
        wt.MY3jR.dUI84(bArr);
        return bArr3;
    }

    public static byte[] trimZeroes(byte[] bArr) {
        if (bArr[0] != 0) {
            return bArr;
        }
        int i10 = 0;
        while (i10 < bArr.length && bArr[i10] == 0) {
            i10++;
        }
        int length = bArr.length - i10;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i10, bArr2, 0, length);
        return bArr2;
    }

    public abstract byte[] doCalcSecret();

    public abstract void doInitFromKey(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException;

    @Override // javax.crypto.KeyAgreementSpi
    public int engineGenerateSecret(byte[] bArr, int i10) throws IllegalStateException, ShortBufferException {
        byte[] bArrEngineGenerateSecret = engineGenerateSecret();
        if (bArr.length - i10 >= bArrEngineGenerateSecret.length) {
            System.arraycopy(bArrEngineGenerateSecret, 0, bArr, i10, bArrEngineGenerateSecret.length);
            return bArrEngineGenerateSecret.length;
        }
        throw new ShortBufferException(this.kaAlgorithm + " key agreement: need " + bArrEngineGenerateSecret.length + " bytes");
    }

    @Override // javax.crypto.KeyAgreementSpi
    public void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            doInitFromKey(key, null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new InvalidKeyException(e10.getMessage());
        }
    }

    @Override // javax.crypto.KeyAgreementSpi
    public SecretKey engineGenerateSecret(String str) throws NoSuchAlgorithmException {
        String strQ1ORKN = AXWzg4r.q1ORKN(str);
        Hashtable hashtable = oids;
        String strD3penA = hashtable.containsKey(strQ1ORKN) ? ((JmXmcSi) hashtable.get(strQ1ORKN)).d3penA() : str;
        byte[] sharedSecretBytes = getSharedSecretBytes(calcSecret(), strD3penA, getKeySize(strD3penA));
        String algorithm = getAlgorithm(str);
        if (des.containsKey(algorithm)) {
            LNd998w.osx7Pl0E(sharedSecretBytes);
        }
        return new SecretKeySpec(sharedSecretBytes, algorithm);
    }

    @Override // javax.crypto.KeyAgreementSpi
    public void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        doInitFromKey(key, algorithmParameterSpec, secureRandom);
    }

    @Override // javax.crypto.KeyAgreementSpi
    public byte[] engineGenerateSecret() throws IllegalStateException {
        if (this.kdf == null) {
            return calcSecret();
        }
        byte[] bArrCalcSecret = calcSecret();
        try {
            return getSharedSecretBytes(bArrCalcSecret, null, bArrCalcSecret.length * 8);
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
