package org.bouncycastle.jce.provider;

import Or.FtRxP0tp;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p211gr.ROakya;
import p486pr.AXWzg4r;
import p486pr.SFMiYa;
import p696wr.AAnYcst;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class JCERSAPublicKey implements RSAPublicKey {
    static final long serialVersionUID = 2675817738516720772L;
    private BigInteger modulus;
    private BigInteger publicExponent;

    public JCERSAPublicKey(FtRxP0tp ftRxP0tp) {
        this.modulus = ftRxP0tp.zDWsfFRp();
        this.publicExponent = ftRxP0tp.aXYSYCVY();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPublicKey)) {
            return false;
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) obj;
        return getModulus().equals(rSAPublicKey.getModulus()) && getPublicExponent().equals(rSAPublicKey.getPublicExponent());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "RSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return KeyUtil.getEncodedSubjectPublicKeyInfo(new AAnYcst(SFMiYa.gA0EO, ROakya.vo5p9AUA), new AXWzg4r(getModulus(), getPublicExponent()));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.RSAKey
    public BigInteger getModulus() {
        return this.modulus;
    }

    @Override // java.security.interfaces.RSAPublicKey
    public BigInteger getPublicExponent() {
        return this.publicExponent;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPublicExponent().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = wt.AXWzg4r.zDWsfFRp();
        stringBuffer.append("RSA Public Key");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("    public exponent: ");
        stringBuffer.append(getPublicExponent().toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public JCERSAPublicKey(RSAPublicKey rSAPublicKey) {
        this.modulus = rSAPublicKey.getModulus();
        this.publicExponent = rSAPublicKey.getPublicExponent();
    }

    public JCERSAPublicKey(RSAPublicKeySpec rSAPublicKeySpec) {
        this.modulus = rSAPublicKeySpec.getModulus();
        this.publicExponent = rSAPublicKeySpec.getPublicExponent();
    }

    public JCERSAPublicKey(O0DWnU o0DWnU) {
        try {
            AXWzg4r aXWzg4rZDWsfFRp = AXWzg4r.zDWsfFRp(o0DWnU.qLLw0g());
            this.modulus = aXWzg4rZDWsfFRp.ivfTYNl();
            this.publicExponent = aXWzg4rZDWsfFRp.dUI84();
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in RSA public key");
        }
    }
}
