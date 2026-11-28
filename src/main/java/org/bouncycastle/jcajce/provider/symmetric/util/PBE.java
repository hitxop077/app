package org.bouncycastle.jcajce.provider.symmetric.util;

import Er.EY5bX;
import Er.Jg4Z0Io9;
import Er.VI3TfJlk;
import Er.XbU7b;
import Or.Db8eU7XV;
import Or.LNd998w;
import Or.VX4rr;
import Tr.MY3jR;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.RNKsLmd;
import org.bouncycastle.crypto.SFMiYa;
import org.bouncycastle.crypto.generators.Gyx10a;
import org.bouncycastle.crypto.generators.NUIvmoc;
import org.bouncycastle.crypto.generators.O5Z56VT6;

/* JADX INFO: loaded from: classes5.dex */
public interface PBE {
    public static final int GOST3411 = 6;
    public static final int MD2 = 5;
    public static final int MD5 = 0;
    public static final int OPENSSL = 3;
    public static final int PKCS12 = 2;
    public static final int PKCS5S1 = 0;
    public static final int PKCS5S1_UTF8 = 4;
    public static final int PKCS5S2 = 1;
    public static final int PKCS5S2_UTF8 = 5;
    public static final int RIPEMD160 = 2;
    public static final int SHA1 = 1;
    public static final int SHA224 = 7;
    public static final int SHA256 = 4;
    public static final int SHA384 = 8;
    public static final int SHA3_224 = 10;
    public static final int SHA3_256 = 11;
    public static final int SHA3_384 = 12;
    public static final int SHA3_512 = 13;
    public static final int SHA512 = 9;
    public static final int SM3 = 14;
    public static final int TIGER = 3;

    public static class Util {
        private static byte[] convertPassword(int i10, PBEKeySpec pBEKeySpec) {
            if (i10 == 2) {
                return RNKsLmd.PKCS12PasswordToBytes(pBEKeySpec.getPassword());
            }
            return (i10 == 5 || i10 == 4) ? RNKsLmd.PKCS5PasswordToUTF8Bytes(pBEKeySpec.getPassword()) : RNKsLmd.PKCS5PasswordToBytes(pBEKeySpec.getPassword());
        }

        private static RNKsLmd makePBEGenerator(int i10, int i11) {
            if (i10 == 0 || i10 == 4) {
                if (i11 == 0) {
                    return new NUIvmoc(MY3jR.eszJ2B0a());
                }
                if (i11 == 1) {
                    return new NUIvmoc(MY3jR.eLbhX59K());
                }
                if (i11 == 5) {
                    return new NUIvmoc(new VI3TfJlk());
                }
                throw new IllegalStateException("PKCS5 scheme 1 only supports MD2, MD5 and SHA1.");
            }
            if (i10 != 1 && i10 != 5) {
                if (i10 != 2) {
                    return new org.bouncycastle.crypto.generators.VI3TfJlk();
                }
                switch (i11) {
                    case 0:
                        return new Gyx10a(MY3jR.aXYSYCVY());
                    case 1:
                        return new Gyx10a(MY3jR.zDWsfFRp());
                    case 2:
                        return new Gyx10a(new Jg4Z0Io9(SFMiYa.PRF));
                    case 3:
                        return new Gyx10a(new Er.RNKsLmd(SFMiYa.PRF));
                    case 4:
                        return new Gyx10a(MY3jR.oZ7qYn());
                    case 5:
                        return new Gyx10a(new VI3TfJlk(SFMiYa.PRF));
                    case 6:
                        return new Gyx10a(new XbU7b(SFMiYa.PRF));
                    case 7:
                        return new Gyx10a(MY3jR.osx7Pl0E());
                    case 8:
                        return new Gyx10a(MY3jR.zPJpxWz());
                    case 9:
                        return new Gyx10a(MY3jR.oyaOvpOs());
                    default:
                        throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                }
            }
            switch (i11) {
                case 0:
                    return new O5Z56VT6(MY3jR.aXYSYCVY());
                case 1:
                    return new O5Z56VT6(MY3jR.zDWsfFRp());
                case 2:
                    return new O5Z56VT6(new Jg4Z0Io9(SFMiYa.PRF));
                case 3:
                    return new O5Z56VT6(new Er.RNKsLmd(SFMiYa.PRF));
                case 4:
                    return new O5Z56VT6(MY3jR.oZ7qYn());
                case 5:
                    return new O5Z56VT6(new VI3TfJlk(SFMiYa.PRF));
                case 6:
                    return new O5Z56VT6(new XbU7b(SFMiYa.PRF));
                case 7:
                    return new O5Z56VT6(MY3jR.osx7Pl0E());
                case 8:
                    return new O5Z56VT6(MY3jR.zPJpxWz());
                case 9:
                    return new O5Z56VT6(MY3jR.oyaOvpOs());
                case 10:
                    return new O5Z56VT6(MY3jR.q1ORKN());
                case 11:
                    return new O5Z56VT6(MY3jR.uYRSwDm());
                case 12:
                    return new O5Z56VT6(MY3jR.mTWLV());
                case 13:
                    return new O5Z56VT6(MY3jR.jAM6dcNA());
                case 14:
                    return new O5Z56VT6(new EY5bX(SFMiYa.PRF));
                default:
                    throw new IllegalStateException("unknown digest scheme for PBE PKCS5S2 encryption.");
            }
        }

        public static JQAVH makePBEMacParameters(SecretKey secretKey, int i10, int i11, int i12, PBEParameterSpec pBEParameterSpec) {
            RNKsLmd rNKsLmdMakePBEGenerator = makePBEGenerator(i10, i11);
            byte[] encoded = secretKey.getEncoded();
            rNKsLmdMakePBEGenerator.init(secretKey.getEncoded(), pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            JQAVH jqavhGenerateDerivedMacParameters = rNKsLmdMakePBEGenerator.generateDerivedMacParameters(i12);
            for (int i13 = 0; i13 != encoded.length; i13++) {
                encoded[i13] = 0;
            }
            return jqavhGenerateDerivedMacParameters;
        }

        public static JQAVH makePBEParameters(PBEKeySpec pBEKeySpec, int i10, int i11, int i12, int i13) {
            RNKsLmd rNKsLmdMakePBEGenerator = makePBEGenerator(i10, i11);
            byte[] bArrConvertPassword = convertPassword(i10, pBEKeySpec);
            rNKsLmdMakePBEGenerator.init(bArrConvertPassword, pBEKeySpec.getSalt(), pBEKeySpec.getIterationCount());
            JQAVH jqavhGenerateDerivedParameters = i13 != 0 ? rNKsLmdMakePBEGenerator.generateDerivedParameters(i12, i13) : rNKsLmdMakePBEGenerator.generateDerivedParameters(i12);
            for (int i14 = 0; i14 != bArrConvertPassword.length; i14++) {
                bArrConvertPassword[i14] = 0;
            }
            return jqavhGenerateDerivedParameters;
        }

        public static JQAVH makePBEMacParameters(PBEKeySpec pBEKeySpec, int i10, int i11, int i12) {
            RNKsLmd rNKsLmdMakePBEGenerator = makePBEGenerator(i10, i11);
            byte[] bArrConvertPassword = convertPassword(i10, pBEKeySpec);
            rNKsLmdMakePBEGenerator.init(bArrConvertPassword, pBEKeySpec.getSalt(), pBEKeySpec.getIterationCount());
            JQAVH jqavhGenerateDerivedMacParameters = rNKsLmdMakePBEGenerator.generateDerivedMacParameters(i12);
            for (int i13 = 0; i13 != bArrConvertPassword.length; i13++) {
                bArrConvertPassword[i13] = 0;
            }
            return jqavhGenerateDerivedMacParameters;
        }

        public static JQAVH makePBEParameters(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec, String str) {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            RNKsLmd rNKsLmdMakePBEGenerator = makePBEGenerator(bCPBEKey.getType(), bCPBEKey.getDigest());
            byte[] encoded = bCPBEKey.getEncoded();
            if (bCPBEKey.shouldTryWrongPKCS12()) {
                encoded = new byte[2];
            }
            rNKsLmdMakePBEGenerator.init(encoded, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            JQAVH jqavhGenerateDerivedParameters = bCPBEKey.getIvSize() != 0 ? rNKsLmdMakePBEGenerator.generateDerivedParameters(bCPBEKey.getKeySize(), bCPBEKey.getIvSize()) : rNKsLmdMakePBEGenerator.generateDerivedParameters(bCPBEKey.getKeySize());
            if (str.startsWith("DES")) {
                if (jqavhGenerateDerivedParameters instanceof Db8eU7XV) {
                    LNd998w.osx7Pl0E(((VX4rr) ((Db8eU7XV) jqavhGenerateDerivedParameters).aXYSYCVY()).aXYSYCVY());
                    return jqavhGenerateDerivedParameters;
                }
                LNd998w.osx7Pl0E(((VX4rr) jqavhGenerateDerivedParameters).aXYSYCVY());
            }
            return jqavhGenerateDerivedParameters;
        }

        public static JQAVH makePBEMacParameters(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec) {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            RNKsLmd rNKsLmdMakePBEGenerator = makePBEGenerator(bCPBEKey.getType(), bCPBEKey.getDigest());
            rNKsLmdMakePBEGenerator.init(bCPBEKey.getEncoded(), pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            return rNKsLmdMakePBEGenerator.generateDerivedMacParameters(bCPBEKey.getKeySize());
        }

        public static JQAVH makePBEParameters(byte[] bArr, int i10, int i11, int i12, int i13, AlgorithmParameterSpec algorithmParameterSpec, String str) throws InvalidAlgorithmParameterException {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new InvalidAlgorithmParameterException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            RNKsLmd rNKsLmdMakePBEGenerator = makePBEGenerator(i10, i11);
            rNKsLmdMakePBEGenerator.init(bArr, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            JQAVH jqavhGenerateDerivedParameters = i13 != 0 ? rNKsLmdMakePBEGenerator.generateDerivedParameters(i12, i13) : rNKsLmdMakePBEGenerator.generateDerivedParameters(i12);
            if (str.startsWith("DES")) {
                if (jqavhGenerateDerivedParameters instanceof Db8eU7XV) {
                    LNd998w.osx7Pl0E(((VX4rr) ((Db8eU7XV) jqavhGenerateDerivedParameters).aXYSYCVY()).aXYSYCVY());
                    return jqavhGenerateDerivedParameters;
                }
                LNd998w.osx7Pl0E(((VX4rr) jqavhGenerateDerivedParameters).aXYSYCVY());
            }
            return jqavhGenerateDerivedParameters;
        }
    }
}
