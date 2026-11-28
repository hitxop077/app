package org.bouncycastle.jcajce.provider.asymmetric.ies;

import java.io.IOException;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.Enumeration;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.LNd998w;
import p211gr.MCUSO;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p577ss.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    VI3TfJlk currentSpec;

    @Override // java.security.AlgorithmParametersSpi
    public byte[] engineGetEncoded() {
        try {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            if (this.currentSpec.aXYSYCVY() != null) {
                w7Cnq5.eszJ2B0a(new MCUSO(false, 0, new BcXKTU(this.currentSpec.aXYSYCVY())));
            }
            if (this.currentSpec.eLbhX59K() != null) {
                w7Cnq5.eszJ2B0a(new MCUSO(false, 1, new BcXKTU(this.currentSpec.eLbhX59K())));
            }
            w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.currentSpec.zDWsfFRp()));
            byte[] bArrIvfTYNl = this.currentSpec.ivfTYNl();
            if (bArrIvfTYNl != null) {
                W7Cnq5 w7Cnq6 = new W7Cnq5();
                w7Cnq6.eszJ2B0a(new p211gr.VI3TfJlk(this.currentSpec.eszJ2B0a()));
                w7Cnq6.eszJ2B0a(new BcXKTU(bArrIvfTYNl));
                w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq6));
            }
            w7Cnq5.eszJ2B0a(this.currentSpec.osx7Pl0E() ? LNd998w.zYD7SXW6 : LNd998w.gmzPK);
            return new FjjWA4N(w7Cnq5).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
            throw new RuntimeException("Error encoding IESParameters");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != null) {
            return localEngineGetParameterSpec(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }

    @Override // java.security.AlgorithmParametersSpi
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof VI3TfJlk)) {
            throw new InvalidParameterSpecException("IESParameterSpec required to initialise a IES algorithm parameters object");
        }
        this.currentSpec = (VI3TfJlk) algorithmParameterSpec;
    }

    @Override // java.security.AlgorithmParametersSpi
    public String engineToString() {
        return "IES Parameters";
    }

    public boolean isASN1FormatString(String str) {
        return str == null || str.equals("ASN.1");
    }

    public AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls == VI3TfJlk.class || cls == AlgorithmParameterSpec.class) {
            return this.currentSpec;
        }
        throw new InvalidParameterSpecException("unknown parameter spec passed to ElGamal parameters object.");
    }

    @Override // java.security.AlgorithmParametersSpi
    public byte[] engineGetEncoded(String str) {
        if (isASN1FormatString(str) || str.equalsIgnoreCase("X.509")) {
            return engineGetEncoded();
        }
        return null;
    }

    @Override // java.security.AlgorithmParametersSpi
    public void engineInit(byte[] bArr) throws IOException {
        try {
            AliKj1I aliKj1I = (AliKj1I) RkdvoZ.sMxPLer(bArr);
            if (aliKj1I.size() > 5) {
                throw new IOException("sequence too big");
            }
            Enumeration enumerationD3penA = aliKj1I.d3penA();
            BigInteger bigInteger = null;
            boolean zCeTXybVl = false;
            BigInteger bigIntegerCeTXybVl = null;
            byte[] bArrEgsKh = null;
            byte[] bArrEgsKh2 = null;
            byte[] bArrEgsKh3 = null;
            while (enumerationD3penA.hasMoreElements()) {
                Object objNextElement = enumerationD3penA.nextElement();
                if (objNextElement instanceof AfGFIA) {
                    AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(objNextElement);
                    if (afGFIAHOK23P5.kOOHmYh() == 0) {
                        bArrEgsKh = Jg4Z0Io9.wtGiK9b(afGFIAHOK23P5, false).egsKh();
                    } else if (afGFIAHOK23P5.kOOHmYh() == 1) {
                        bArrEgsKh2 = Jg4Z0Io9.wtGiK9b(afGFIAHOK23P5, false).egsKh();
                    }
                } else if (objNextElement instanceof p211gr.VI3TfJlk) {
                    bigIntegerCeTXybVl = p211gr.VI3TfJlk.fk0tr(objNextElement).ceTXybVl();
                } else if (objNextElement instanceof AliKj1I) {
                    AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(objNextElement);
                    BigInteger bigIntegerCeTXybVl2 = p211gr.VI3TfJlk.fk0tr(aliKj1IEgsKh.ceTXybVl(0)).ceTXybVl();
                    bArrEgsKh3 = Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(1)).egsKh();
                    bigInteger = bigIntegerCeTXybVl2;
                } else if (objNextElement instanceof LNd998w) {
                    zCeTXybVl = LNd998w.fk0tr(objNextElement).ceTXybVl();
                }
            }
            BigInteger bigInteger2 = bigIntegerCeTXybVl;
            this.currentSpec = bigInteger != null ? new VI3TfJlk(bArrEgsKh, bArrEgsKh2, bigInteger2.intValue(), bigInteger.intValue(), bArrEgsKh3, zCeTXybVl) : new VI3TfJlk(bArrEgsKh, bArrEgsKh2, bigInteger2.intValue(), -1, null, zCeTXybVl);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IOException("Not a valid IES Parameter encoding.");
        } catch (ClassCastException unused2) {
            throw new IOException("Not a valid IES Parameter encoding.");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public void engineInit(byte[] bArr, String str) throws IOException {
        if (isASN1FormatString(str) || str.equalsIgnoreCase("X.509")) {
            engineInit(bArr);
            return;
        }
        throw new IOException("Unknown parameter format " + str);
    }
}
