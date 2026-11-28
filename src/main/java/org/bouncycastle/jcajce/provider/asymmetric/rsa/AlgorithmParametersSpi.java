package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.VI3TfJlk;
import p457os.LNd998w;
import p486pr.NUIvmoc;
import p486pr.SFMiYa;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {

    public static class OAEP extends AlgorithmParametersSpi {
        OAEPParameterSpec currentSpec;

        @Override // java.security.AlgorithmParametersSpi
        public byte[] engineGetEncoded() {
            JmXmcSi oid = DigestFactory.getOID(this.currentSpec.getDigestAlgorithm());
            ROakya rOakya = ROakya.vo5p9AUA;
            try {
                return new NUIvmoc(new AAnYcst(oid, rOakya), new AAnYcst(SFMiYa.myMyVU, new AAnYcst(DigestFactory.getOID(((MGF1ParameterSpec) this.currentSpec.getMGFParameters()).getDigestAlgorithm()), rOakya)), new AAnYcst(SFMiYa.sgXstV, new BcXKTU(((PSource.PSpecified) this.currentSpec.getPSource()).getValue()))).eLbhX59K(ASN1Encoding.DER);
            } catch (IOException unused) {
                throw new RuntimeException("Error encoding OAEPParameters");
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (!(algorithmParameterSpec instanceof OAEPParameterSpec)) {
                throw new InvalidParameterSpecException("OAEPParameterSpec required to initialise an OAEP algorithm parameters object");
            }
            this.currentSpec = (OAEPParameterSpec) algorithmParameterSpec;
        }

        @Override // java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "OAEP Parameters";
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
            if (cls == OAEPParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return this.currentSpec;
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to OAEP parameters object.");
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
                NUIvmoc nUIvmocIvfTYNl = NUIvmoc.ivfTYNl(bArr);
                if (nUIvmocIvfTYNl.dUI84().zDWsfFRp().mTWLV(SFMiYa.myMyVU)) {
                    this.currentSpec = new OAEPParameterSpec(LNd998w.aXYSYCVY(nUIvmocIvfTYNl.zDWsfFRp().zDWsfFRp()), OAEPParameterSpec.DEFAULT.getMGFAlgorithm(), new MGF1ParameterSpec(LNd998w.aXYSYCVY(AAnYcst.dUI84(nUIvmocIvfTYNl.dUI84().qLLw0g()).zDWsfFRp())), new PSource.PSpecified(Jg4Z0Io9.fk0tr(nUIvmocIvfTYNl.qLLw0g().qLLw0g()).egsKh()));
                    return;
                }
                throw new IOException("unknown mask generation function: " + nUIvmocIvfTYNl.dUI84().zDWsfFRp());
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IOException("Not a valid OAEP Parameter encoding.");
            } catch (ClassCastException unused2) {
                throw new IOException("Not a valid OAEP Parameter encoding.");
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (str.equalsIgnoreCase("X.509") || str.equalsIgnoreCase("ASN.1")) {
                engineInit(bArr);
                return;
            }
            throw new IOException("Unknown parameter format " + str);
        }
    }

    public static class PSS extends AlgorithmParametersSpi {
        PSSParameterSpec currentSpec;

        @Override // java.security.AlgorithmParametersSpi
        public byte[] engineGetEncoded() throws IOException {
            PSSParameterSpec pSSParameterSpec = this.currentSpec;
            JmXmcSi oid = DigestFactory.getOID(pSSParameterSpec.getDigestAlgorithm());
            JmXmcSi jmXmcSi = p427nr.AAnYcst.uTIfLNK0;
            AAnYcst aAnYcst = (jmXmcSi.mTWLV(oid) || p427nr.AAnYcst.uYRSwDm.mTWLV(oid)) ? new AAnYcst(oid) : new AAnYcst(oid, ROakya.vo5p9AUA);
            MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) pSSParameterSpec.getMGFParameters();
            if (mGF1ParameterSpec != null) {
                return new p486pr.JmXmcSi(aAnYcst, new AAnYcst(SFMiYa.myMyVU, new AAnYcst(DigestFactory.getOID(mGF1ParameterSpec.getDigestAlgorithm()), ROakya.vo5p9AUA)), new VI3TfJlk(pSSParameterSpec.getSaltLength()), new VI3TfJlk(pSSParameterSpec.getTrailerField())).eLbhX59K(ASN1Encoding.DER);
            }
            if (!pSSParameterSpec.getMGFAlgorithm().equals("SHAKE128")) {
                jmXmcSi = p427nr.AAnYcst.uYRSwDm;
            }
            return new p486pr.JmXmcSi(aAnYcst, new AAnYcst(jmXmcSi), new VI3TfJlk(pSSParameterSpec.getSaltLength()), new VI3TfJlk(pSSParameterSpec.getTrailerField())).eLbhX59K(ASN1Encoding.DER);
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (!(algorithmParameterSpec instanceof PSSParameterSpec)) {
                throw new InvalidParameterSpecException("PSSParameterSpec required to initialise an PSS algorithm parameters object");
            }
            this.currentSpec = (PSSParameterSpec) algorithmParameterSpec;
        }

        @Override // java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "PSS Parameters";
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
            if (cls == PSSParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return this.currentSpec;
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to PSS parameters object.");
        }

        @Override // java.security.AlgorithmParametersSpi
        public byte[] engineGetEncoded(String str) throws IOException {
            if (str.equalsIgnoreCase("X.509") || str.equalsIgnoreCase("ASN.1")) {
                return engineGetEncoded();
            }
            return null;
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(byte[] bArr) throws IOException {
            try {
                p486pr.JmXmcSi jmXmcSiIvfTYNl = p486pr.JmXmcSi.ivfTYNl(bArr);
                JmXmcSi jmXmcSiZDWsfFRp = jmXmcSiIvfTYNl.dUI84().zDWsfFRp();
                if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.myMyVU)) {
                    this.currentSpec = new PSSParameterSpec(LNd998w.aXYSYCVY(jmXmcSiIvfTYNl.zDWsfFRp().zDWsfFRp()), PSSParameterSpec.DEFAULT.getMGFAlgorithm(), new MGF1ParameterSpec(LNd998w.aXYSYCVY(AAnYcst.dUI84(jmXmcSiIvfTYNl.dUI84().qLLw0g()).zDWsfFRp())), jmXmcSiIvfTYNl.qLLw0g().intValue(), jmXmcSiIvfTYNl.q1ORKN().intValue());
                    return;
                }
                JmXmcSi jmXmcSi = p427nr.AAnYcst.uTIfLNK0;
                if (jmXmcSiZDWsfFRp.mTWLV(jmXmcSi) || jmXmcSiZDWsfFRp.mTWLV(p427nr.AAnYcst.uYRSwDm)) {
                    this.currentSpec = new PSSParameterSpec(LNd998w.aXYSYCVY(jmXmcSiIvfTYNl.zDWsfFRp().zDWsfFRp()), jmXmcSiZDWsfFRp.mTWLV(jmXmcSi) ? "SHAKE128" : "SHAKE256", null, jmXmcSiIvfTYNl.qLLw0g().intValue(), jmXmcSiIvfTYNl.q1ORKN().intValue());
                } else {
                    throw new IOException("unknown mask generation function: " + jmXmcSiIvfTYNl.dUI84().zDWsfFRp());
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IOException("Not a valid PSS Parameter encoding.");
            } catch (ClassCastException unused2) {
                throw new IOException("Not a valid PSS Parameter encoding.");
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

    @Override // java.security.AlgorithmParametersSpi
    public AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != null) {
            return localEngineGetParameterSpec(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }

    public boolean isASN1FormatString(String str) {
        return str == null || str.equals("ASN.1");
    }

    public abstract AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException;
}
