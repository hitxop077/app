package p336kt;

import Zs.AAnYcst;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.bouncycastle.crypto.JQAVH;
import p062bt.U080F;
import p211gr.ItX6BnZf;
import p486pr.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements U080F {
    private static final long serialVersionUID = 1;
    private transient ItX6BnZf attributes;
    private transient Rs.MY3jR params;

    public MY3jR(Rs.MY3jR mY3jR) {
        this.params = mY3jR;
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        this.attributes = vI3TfJlk.zDWsfFRp();
        this.params = (Rs.MY3jR) Zs.MY3jR.aXYSYCVY(vI3TfJlk);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(VI3TfJlk.ivfTYNl((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj instanceof MY3jR) {
            return wt.MY3jR.osx7Pl0E(this.params.aXYSYCVY(), ((MY3jR) obj).params.aXYSYCVY());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AAnYcst.eszJ2B0a(this.params, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public JQAVH getKeyParams() {
        return this.params;
    }

    @Override // p062bt.U080F
    public short[] getSecretData() {
        return this.params.aXYSYCVY();
    }

    public int hashCode() {
        return wt.MY3jR.sgXstV(this.params.aXYSYCVY());
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }
}
