package p518qt;

import Zs.RFQ3AA8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.crypto.JQAVH;
import p032at.RkdvoZ;
import p211gr.JmXmcSi;
import p696wr.O0DWnU;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements PublicKey {
    private static final long serialVersionUID = -5617456225328969766L;
    private transient RkdvoZ keyParams;
    private transient JmXmcSi treeDigest;

    public LNd998w(JmXmcSi jmXmcSi, RkdvoZ rkdvoZ) {
        this.treeDigest = jmXmcSi;
        this.keyParams = rkdvoZ;
    }

    private void init(O0DWnU o0DWnU) throws IOException {
        RkdvoZ rkdvoZ = (RkdvoZ) RFQ3AA8.eszJ2B0a(o0DWnU);
        this.keyParams = rkdvoZ;
        this.treeDigest = N1vNRFSd.eszJ2B0a(rkdvoZ.aXYSYCVY());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(O0DWnU.ivfTYNl((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            try {
                if (this.treeDigest.mTWLV(lNd998w.treeDigest) && MY3jR.eLbhX59K(this.keyParams.getEncoded(), lNd998w.keyParams.getEncoded())) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return Zs.LNd998w.eszJ2B0a(this.keyParams).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int getHeight() {
        return this.keyParams.eLbhX59K().aXYSYCVY();
    }

    public JQAVH getKeyParams() {
        return this.keyParams;
    }

    public String getTreeDigest() {
        return N1vNRFSd.aXYSYCVY(this.treeDigest);
    }

    public int hashCode() {
        try {
            return this.treeDigest.hashCode() + (MY3jR.z3luKc(this.keyParams.getEncoded()) * 37);
        } catch (IOException unused) {
            return this.treeDigest.hashCode();
        }
    }

    public LNd998w(O0DWnU o0DWnU) throws IOException {
        init(o0DWnU);
    }
}
