package org.bouncycastle.jcajce.provider.asymmetric.compositesignatures;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.CuakH3s9;
import p211gr.JmXmcSi;
import p272ir.MY3jR;
import p335ks.LNd998w;
import p486pr.VI3TfJlk;
import p516qr.RFQ3AA8;
import p696wr.AAnYcst;
import p696wr.O0DWnU;
import p725xr.SFMiYa;
import p725xr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    private static final AAnYcst ecdsaBrainpoolP256r1Identifier;
    private static final AAnYcst ecdsaBrainpoolP384r1Identifier;
    private static final AAnYcst ecdsaP256Identifier;
    private static final AAnYcst ecdsaP384Identifier;
    private static final AAnYcst ed448Identifier;
    private static final AAnYcst rsaIdentifier;
    private static final AAnYcst dilithium2Identifier = new AAnYcst(MY3jR.pCNha);
    private static final AAnYcst dilithium3Identifier = new AAnYcst(MY3jR.tLvuDX9);
    private static final AAnYcst dilithium5Identifier = new AAnYcst(MY3jR.dSqtT);
    private static final AAnYcst falcon512Identifier = new AAnYcst(MY3jR.leZeY);
    private static final AAnYcst ed25519Identifier = new AAnYcst(Yr.MY3jR.zDWsfFRp);

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.compositesignatures.KeyFactorySpi$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName;

        static {
            int[] iArr = new int[CompositeSignaturesConstants.CompositeName.values().length];
            $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName = iArr;
            try {
                iArr[CompositeSignaturesConstants.CompositeName.MLDSA44_Ed25519_SHA512.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA65_Ed25519_SHA512.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA87_Ed448_SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA44_RSA2048_PSS_SHA256.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA44_RSA2048_PKCS15_SHA256.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA65_RSA3072_PSS_SHA512.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA65_RSA3072_PKCS15_SHA512.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA44_ECDSA_P256_SHA256.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA44_ECDSA_brainpoolP256r1_SHA256.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA65_ECDSA_P256_SHA512.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA65_ECDSA_brainpoolP256r1_SHA512.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA87_ECDSA_P384_SHA512.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.MLDSA87_ECDSA_brainpoolP384r1_SHA512.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.Falcon512_Ed25519_SHA512.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.Falcon512_ECDSA_P256_SHA256.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.CompositeName.Falcon512_ECDSA_brainpoolP256r1_SHA256.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    static {
        JmXmcSi jmXmcSi = SFMiYa.eeLOeo0r;
        ecdsaP256Identifier = new AAnYcst(jmXmcSi, new XbU7b(RFQ3AA8.egsKh));
        ecdsaBrainpoolP256r1Identifier = new AAnYcst(jmXmcSi, new XbU7b(p546rr.AAnYcst.n84TFkA9));
        rsaIdentifier = new AAnYcst(p486pr.SFMiYa.gA0EO);
        ed448Identifier = new AAnYcst(Yr.MY3jR.ivfTYNl);
        ecdsaP384Identifier = new AAnYcst(jmXmcSi, new XbU7b(RFQ3AA8.eTQUrp));
        ecdsaBrainpoolP384r1Identifier = new AAnYcst(jmXmcSi, new XbU7b(p546rr.AAnYcst.eImdmIyv));
    }

    private List<KeyFactory> getKeyFactoriesFromIdentifier(JmXmcSi jmXmcSi) throws NoSuchAlgorithmException, NoSuchProviderException {
        String str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        switch (AnonymousClass1.$SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.ASN1IdentifierCompositeNameMap.get(jmXmcSi).ordinal()]) {
            case 1:
            case 2:
                arrayList2.add("Dilithium");
                arrayList2.add("Ed25519");
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(0), BouncyCastleProvider.PROVIDER_NAME));
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(1), BouncyCastleProvider.PROVIDER_NAME));
                return Collections.unmodifiableList(arrayList);
            case 3:
                arrayList2.add("Dilithium");
                str = "Ed448";
                arrayList2.add(str);
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(0), BouncyCastleProvider.PROVIDER_NAME));
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(1), BouncyCastleProvider.PROVIDER_NAME));
                return Collections.unmodifiableList(arrayList);
            case 4:
            case 5:
            case 6:
            case 7:
                arrayList2.add("Dilithium");
                str = "RSA";
                arrayList2.add(str);
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(0), BouncyCastleProvider.PROVIDER_NAME));
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(1), BouncyCastleProvider.PROVIDER_NAME));
                return Collections.unmodifiableList(arrayList);
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                arrayList2.add("Dilithium");
                arrayList2.add("ECDSA");
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(0), BouncyCastleProvider.PROVIDER_NAME));
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(1), BouncyCastleProvider.PROVIDER_NAME));
                return Collections.unmodifiableList(arrayList);
            case 14:
                arrayList2.add("Falcon");
                arrayList2.add("Ed25519");
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(0), BouncyCastleProvider.PROVIDER_NAME));
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(1), BouncyCastleProvider.PROVIDER_NAME));
                return Collections.unmodifiableList(arrayList);
            case 15:
            case 16:
                arrayList2.add("Falcon");
                arrayList2.add("ECDSA");
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(0), BouncyCastleProvider.PROVIDER_NAME));
                arrayList.add(KeyFactory.getInstance((String) arrayList2.get(1), BouncyCastleProvider.PROVIDER_NAME));
                return Collections.unmodifiableList(arrayList);
            default:
                throw new IllegalArgumentException("Cannot create KeyFactories. Unsupported algorithm identifier.");
        }
    }

    private X509EncodedKeySpec[] getKeysSpecs(JmXmcSi jmXmcSi, p211gr.AAnYcst[] aAnYcstArr) throws IOException {
        X509EncodedKeySpec[] x509EncodedKeySpecArr = new X509EncodedKeySpec[aAnYcstArr.length];
        O0DWnU[] o0DWnUArr = new O0DWnU[aAnYcstArr.length];
        switch (AnonymousClass1.$SwitchMap$org$bouncycastle$jcajce$provider$asymmetric$compositesignatures$CompositeSignaturesConstants$CompositeName[CompositeSignaturesConstants.ASN1IdentifierCompositeNameMap.get(jmXmcSi).ordinal()]) {
            case 1:
                o0DWnUArr[0] = new O0DWnU(dilithium2Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ed25519Identifier, aAnYcstArr[1]);
                break;
            case 2:
                o0DWnUArr[0] = new O0DWnU(dilithium3Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ed25519Identifier, aAnYcstArr[1]);
                break;
            case 3:
                o0DWnUArr[0] = new O0DWnU(dilithium5Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ed448Identifier, aAnYcstArr[1]);
                break;
            case 4:
            case 5:
                o0DWnUArr[0] = new O0DWnU(dilithium2Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(rsaIdentifier, aAnYcstArr[1]);
                break;
            case 6:
            case 7:
                o0DWnUArr[0] = new O0DWnU(dilithium3Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(rsaIdentifier, aAnYcstArr[1]);
                break;
            case 8:
                o0DWnUArr[0] = new O0DWnU(dilithium2Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ecdsaP256Identifier, aAnYcstArr[1]);
                break;
            case 9:
                o0DWnUArr[0] = new O0DWnU(dilithium2Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ecdsaBrainpoolP256r1Identifier, aAnYcstArr[1]);
                break;
            case 10:
                o0DWnUArr[0] = new O0DWnU(dilithium3Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ecdsaP256Identifier, aAnYcstArr[1]);
                break;
            case 11:
                o0DWnUArr[0] = new O0DWnU(dilithium3Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ecdsaBrainpoolP256r1Identifier, aAnYcstArr[1]);
                break;
            case 12:
                o0DWnUArr[0] = new O0DWnU(dilithium5Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ecdsaP384Identifier, aAnYcstArr[1]);
                break;
            case 13:
                o0DWnUArr[0] = new O0DWnU(dilithium5Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ecdsaBrainpoolP384r1Identifier, aAnYcstArr[1]);
                break;
            case 14:
                o0DWnUArr[0] = new O0DWnU(falcon512Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ed25519Identifier, aAnYcstArr[1]);
                break;
            case 15:
                o0DWnUArr[0] = new O0DWnU(falcon512Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ecdsaP256Identifier, aAnYcstArr[1]);
                break;
            case 16:
                o0DWnUArr[0] = new O0DWnU(falcon512Identifier, aAnYcstArr[0]);
                o0DWnUArr[1] = new O0DWnU(ecdsaBrainpoolP256r1Identifier, aAnYcstArr[1]);
                break;
            default:
                throw new IllegalArgumentException("Cannot create key specs. Unsupported algorithm identifier.");
        }
        x509EncodedKeySpecArr[0] = new X509EncodedKeySpec(o0DWnUArr[0].getEncoded());
        x509EncodedKeySpecArr[1] = new X509EncodedKeySpec(o0DWnUArr[1].getEncoded());
        return x509EncodedKeySpecArr;
    }

    @Override // java.security.KeyFactorySpi
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        try {
            if (key instanceof PrivateKey) {
                return generatePrivate(VI3TfJlk.ivfTYNl(key.getEncoded()));
            }
            if (key instanceof PublicKey) {
                return generatePublic(O0DWnU.ivfTYNl(key.getEncoded()));
            }
            throw new InvalidKeyException("Key not recognized");
        } catch (IOException e10) {
            throw new InvalidKeyException("Key could not be parsed: " + e10.getMessage());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(VI3TfJlk vI3TfJlk) throws IOException {
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(vI3TfJlk.c1pvtY());
        JmXmcSi jmXmcSiZDWsfFRp = vI3TfJlk.qLLw0g().zDWsfFRp();
        try {
            List<KeyFactory> keyFactoriesFromIdentifier = getKeyFactoriesFromIdentifier(jmXmcSiZDWsfFRp);
            PrivateKey[] privateKeyArr = new PrivateKey[aliKj1IEgsKh.size()];
            for (int i10 = 0; i10 < aliKj1IEgsKh.size(); i10++) {
                privateKeyArr[i10] = keyFactoriesFromIdentifier.get(i10).generatePrivate(new PKCS8EncodedKeySpec(VI3TfJlk.ivfTYNl(aliKj1IEgsKh.ceTXybVl(i10)).getEncoded()));
            }
            return new p335ks.RFQ3AA8(jmXmcSiZDWsfFRp, privateKeyArr);
        } catch (GeneralSecurityException e10) {
            throw wt.XbU7b.aXYSYCVY(e10.getMessage(), e10);
        }
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(O0DWnU o0DWnU) throws IOException {
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(o0DWnU.dUI84().wtGiK9b());
        JmXmcSi jmXmcSiZDWsfFRp = o0DWnU.zDWsfFRp().zDWsfFRp();
        try {
            List<KeyFactory> keyFactoriesFromIdentifier = getKeyFactoriesFromIdentifier(jmXmcSiZDWsfFRp);
            p211gr.AAnYcst[] aAnYcstArr = new p211gr.AAnYcst[aliKj1IEgsKh.size()];
            for (int i10 = 0; i10 < aliKj1IEgsKh.size(); i10++) {
                if (aliKj1IEgsKh.ceTXybVl(i10) instanceof BcXKTU) {
                    aAnYcstArr[i10] = new CuakH3s9(((BcXKTU) aliKj1IEgsKh.ceTXybVl(i10)).egsKh());
                } else {
                    aAnYcstArr[i10] = (CuakH3s9) aliKj1IEgsKh.ceTXybVl(i10);
                }
            }
            X509EncodedKeySpec[] keysSpecs = getKeysSpecs(jmXmcSiZDWsfFRp, aAnYcstArr);
            PublicKey[] publicKeyArr = new PublicKey[aliKj1IEgsKh.size()];
            for (int i11 = 0; i11 < aliKj1IEgsKh.size(); i11++) {
                publicKeyArr[i11] = keyFactoriesFromIdentifier.get(i11).generatePublic(keysSpecs[i11]);
            }
            return new LNd998w(jmXmcSiZDWsfFRp, publicKeyArr);
        } catch (GeneralSecurityException e10) {
            throw wt.XbU7b.aXYSYCVY(e10.getMessage(), e10);
        }
    }
}
