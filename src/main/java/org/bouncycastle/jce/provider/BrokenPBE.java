package org.bouncycastle.jce.provider;

import Er.Jg4Z0Io9;
import Er.LksRT6;
import Or.Db8eU7XV;
import Or.VX4rr;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.RNKsLmd;
import org.bouncycastle.crypto.generators.Gyx10a;
import org.bouncycastle.crypto.generators.NUIvmoc;
import org.bouncycastle.crypto.generators.O5Z56VT6;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;

/* JADX INFO: loaded from: classes5.dex */
public interface BrokenPBE {
    public static final int MD5 = 0;
    public static final int OLD_PKCS12 = 3;
    public static final int PKCS12 = 2;
    public static final int PKCS5S1 = 0;
    public static final int PKCS5S2 = 1;
    public static final int RIPEMD160 = 2;
    public static final int SHA1 = 1;

    public static class Util {
        private static RNKsLmd makePBEGenerator(int i10, int i11) {
            if (i10 == 0) {
                if (i11 == 0) {
                    return new NUIvmoc(new Er.NUIvmoc());
                }
                if (i11 == 1) {
                    return new NUIvmoc(new LksRT6());
                }
                throw new IllegalStateException("PKCS5 scheme 1 only supports only MD5 and SHA1.");
            }
            if (i10 == 1) {
                return new O5Z56VT6();
            }
            if (i10 == 3) {
                if (i11 == 0) {
                    return new OldPKCS12ParametersGenerator(new Er.NUIvmoc());
                }
                if (i11 == 1) {
                    return new OldPKCS12ParametersGenerator(new LksRT6());
                }
                if (i11 == 2) {
                    return new OldPKCS12ParametersGenerator(new Jg4Z0Io9());
                }
                throw new IllegalStateException("unknown digest scheme for PBE encryption.");
            }
            if (i11 == 0) {
                return new Gyx10a(new Er.NUIvmoc());
            }
            if (i11 == 1) {
                return new Gyx10a(new LksRT6());
            }
            if (i11 == 2) {
                return new Gyx10a(new Jg4Z0Io9());
            }
            throw new IllegalStateException("unknown digest scheme for PBE encryption.");
        }

        public static JQAVH makePBEMacParameters(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec, int i10, int i11, int i12) {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            RNKsLmd rNKsLmdMakePBEGenerator = makePBEGenerator(i10, i11);
            byte[] encoded = bCPBEKey.getEncoded();
            rNKsLmdMakePBEGenerator.init(encoded, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            JQAVH jqavhGenerateDerivedMacParameters = rNKsLmdMakePBEGenerator.generateDerivedMacParameters(i12);
            for (int i13 = 0; i13 != encoded.length; i13++) {
                encoded[i13] = 0;
            }
            return jqavhGenerateDerivedMacParameters;
        }

        public static JQAVH makePBEParameters(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec, int i10, int i11, String str, int i12, int i13) {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            RNKsLmd rNKsLmdMakePBEGenerator = makePBEGenerator(i10, i11);
            byte[] encoded = bCPBEKey.getEncoded();
            rNKsLmdMakePBEGenerator.init(encoded, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            JQAVH jqavhGenerateDerivedParameters = i13 != 0 ? rNKsLmdMakePBEGenerator.generateDerivedParameters(i12, i13) : rNKsLmdMakePBEGenerator.generateDerivedParameters(i12);
            if (str.startsWith("DES")) {
                if (jqavhGenerateDerivedParameters instanceof Db8eU7XV) {
                    setOddParity(((VX4rr) ((Db8eU7XV) jqavhGenerateDerivedParameters).aXYSYCVY()).aXYSYCVY());
                } else {
                    setOddParity(((VX4rr) jqavhGenerateDerivedParameters).aXYSYCVY());
                }
            }
            for (int i14 = 0; i14 != encoded.length; i14++) {
                encoded[i14] = 0;
            }
            return jqavhGenerateDerivedParameters;
        }

        private static void setOddParity(byte[] bArr) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                byte b10 = bArr[i10];
                bArr[i10] = (byte) ((((b10 >> 7) ^ ((((((b10 >> 1) ^ (b10 >> 2)) ^ (b10 >> 3)) ^ (b10 >> 4)) ^ (b10 >> 5)) ^ (b10 >> 6))) ^ 1) | (b10 & 254));
            }
        }
    }
}
