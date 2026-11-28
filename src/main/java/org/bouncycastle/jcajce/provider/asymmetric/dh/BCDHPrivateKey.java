package org.bouncycastle.jcajce.provider.asymmetric.dh;

import Or.JQAVH;
import Or.VVpVRy;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p211gr.XbU7b;
import p428ns.AAnYcst;
import p486pr.LNd998w;
import p486pr.SFMiYa;
import p486pr.VI3TfJlk;
import p547rs.Lx1jI;

/* JADX INFO: loaded from: classes5.dex */
public class BCDHPrivateKey implements DHPrivateKey, Lx1jI {
    static final long serialVersionUID = 311058815616901812L;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private transient Or.Lx1jI dhPrivateKey;
    private transient DHParameterSpec dhSpec;
    private transient VI3TfJlk info;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BigInteger f4110x;

    public BCDHPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public Or.Lx1jI engineGetKeyParameters() {
        Or.Lx1jI lx1jI = this.dhPrivateKey;
        if (lx1jI != null) {
            return lx1jI;
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        return dHParameterSpec instanceof AAnYcst ? new Or.Lx1jI(this.f4110x, ((AAnYcst) dHParameterSpec).eszJ2B0a()) : new Or.Lx1jI(this.f4110x, new JQAVH(dHParameterSpec.getP(), this.dhSpec.getG(), null, this.dhSpec.getL()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        return getX().equals(dHPrivateKey.getX()) && getParams().getG().equals(dHPrivateKey.getParams().getG()) && getParams().getP().equals(dHPrivateKey.getParams().getP()) && getParams().getL() == dHPrivateKey.getParams().getL();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
    }

    @Override // p547rs.Lx1jI
    public XbU7b getBagAttribute(JmXmcSi jmXmcSi) {
        return this.attrCarrier.getBagAttribute(jmXmcSi);
    }

    @Override // p547rs.Lx1jI
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        VI3TfJlk vI3TfJlk;
        try {
            VI3TfJlk vI3TfJlk2 = this.info;
            if (vI3TfJlk2 != null) {
                return vI3TfJlk2.eLbhX59K(ASN1Encoding.DER);
            }
            DHParameterSpec dHParameterSpec = this.dhSpec;
            if (!(dHParameterSpec instanceof AAnYcst) || ((AAnYcst) dHParameterSpec).aXYSYCVY() == null) {
                vI3TfJlk = new VI3TfJlk(new p696wr.AAnYcst(SFMiYa.gOqrBax, new LNd998w(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).toASN1Primitive()), new p211gr.VI3TfJlk(getX()));
            } else {
                JQAVH jqavhEszJ2B0a = ((AAnYcst) this.dhSpec).eszJ2B0a();
                VVpVRy vVpVRyOZ7qYn = jqavhEszJ2B0a.oZ7qYn();
                vI3TfJlk = new VI3TfJlk(new p696wr.AAnYcst(p725xr.SFMiYa.csdTuPIG, new p725xr.AAnYcst(jqavhEszJ2B0a.osx7Pl0E(), jqavhEszJ2B0a.aXYSYCVY(), jqavhEszJ2B0a.dUI84(), jqavhEszJ2B0a.eLbhX59K(), vVpVRyOZ7qYn != null ? new p725xr.LNd998w(vVpVRyOZ7qYn.aXYSYCVY(), vVpVRyOZ7qYn.eszJ2B0a()) : null).toASN1Primitive()), new p211gr.VI3TfJlk(getX()));
            }
            return vI3TfJlk.eLbhX59K(ASN1Encoding.DER);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    @Override // javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
        return this.f4110x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.attrCarrier.setBagAttribute(jmXmcSi, xbU7b);
    }

    public String toString() {
        return DHUtil.privateKeyToString("DH", this.f4110x, new JQAVH(this.dhSpec.getP(), this.dhSpec.getG()));
    }

    public BCDHPrivateKey(Or.Lx1jI lx1jI) {
        this.f4110x = lx1jI.eLbhX59K();
        this.dhSpec = new AAnYcst(lx1jI.aXYSYCVY());
    }

    public BCDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.f4110x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    public BCDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.f4110x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    public BCDHPrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        Or.Lx1jI lx1jI;
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(vI3TfJlk.qLLw0g().qLLw0g());
        p211gr.VI3TfJlk vI3TfJlk2 = (p211gr.VI3TfJlk) vI3TfJlk.c1pvtY();
        JmXmcSi jmXmcSiZDWsfFRp = vI3TfJlk.qLLw0g().zDWsfFRp();
        this.info = vI3TfJlk;
        this.f4110x = vI3TfJlk2.ceTXybVl();
        if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.gOqrBax)) {
            LNd998w lNd998wIvfTYNl = LNd998w.ivfTYNl(aliKj1IEgsKh);
            if (lNd998wIvfTYNl.dUI84() != null) {
                this.dhSpec = new DHParameterSpec(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp(), lNd998wIvfTYNl.dUI84().intValue());
                lx1jI = new Or.Lx1jI(this.f4110x, new JQAVH(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp(), null, lNd998wIvfTYNl.dUI84().intValue()));
            } else {
                this.dhSpec = new DHParameterSpec(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp());
                lx1jI = new Or.Lx1jI(this.f4110x, new JQAVH(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp()));
            }
        } else {
            if (!jmXmcSiZDWsfFRp.mTWLV(p725xr.SFMiYa.csdTuPIG)) {
                throw new IllegalArgumentException("unknown algorithm type: " + jmXmcSiZDWsfFRp);
            }
            p725xr.AAnYcst aAnYcstIvfTYNl = p725xr.AAnYcst.ivfTYNl(aliKj1IEgsKh);
            this.dhSpec = new AAnYcst(aAnYcstIvfTYNl.q1ORKN(), aAnYcstIvfTYNl.yxejkub(), aAnYcstIvfTYNl.zDWsfFRp(), aAnYcstIvfTYNl.dUI84(), 0);
            lx1jI = new Or.Lx1jI(this.f4110x, new JQAVH(aAnYcstIvfTYNl.q1ORKN(), aAnYcstIvfTYNl.zDWsfFRp(), aAnYcstIvfTYNl.yxejkub(), aAnYcstIvfTYNl.dUI84(), null));
        }
        this.dhPrivateKey = lx1jI;
    }
}
