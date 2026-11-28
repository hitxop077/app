package p305jt;

import Qs.JQAVH;
import Qs.Lx1jI;
import Qs.RFQ3AA8;
import Zs.AAnYcst;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import p062bt.SFMiYa;
import p211gr.ItX6BnZf;
import p486pr.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements PrivateKey, SFMiYa {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient ItX6BnZf attributes;
    private transient JQAVH keyParams;

    public MY3jR(JQAVH jqavh) {
        this.keyParams = jqavh;
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        this.attributes = vI3TfJlk.zDWsfFRp();
        this.keyParams = (JQAVH) Zs.MY3jR.aXYSYCVY(vI3TfJlk);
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        try {
            return wt.MY3jR.eLbhX59K(this.keyParams.getEncoded(), ((MY3jR) obj).keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to perform equals");
        }
    }

    @Override // p062bt.SFMiYa
    public SFMiYa extractKeyShard(int i10) {
        JQAVH jqavh = this.keyParams;
        return jqavh instanceof Lx1jI ? new MY3jR(((Lx1jI) jqavh).eLbhX59K(i10)) : new MY3jR(((RFQ3AA8) jqavh).aXYSYCVY(i10));
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AAnYcst.eszJ2B0a(this.keyParams, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // p062bt.SFMiYa
    public long getIndex() {
        if (getUsagesRemaining() == 0) {
            throw new IllegalStateException("key exhausted");
        }
        JQAVH jqavh = this.keyParams;
        return jqavh instanceof Lx1jI ? ((Lx1jI) jqavh).oZ7qYn() : ((RFQ3AA8) jqavh).eLbhX59K();
    }

    public org.bouncycastle.crypto.JQAVH getKeyParams() {
        return this.keyParams;
    }

    @Override // p062bt.SFMiYa, p062bt.VVpVRy
    public int getLevels() {
        JQAVH jqavh = this.keyParams;
        if (jqavh instanceof Lx1jI) {
            return 1;
        }
        return ((RFQ3AA8) jqavh).dUI84();
    }

    @Override // p062bt.SFMiYa
    public long getUsagesRemaining() {
        JQAVH jqavh = this.keyParams;
        return jqavh instanceof Lx1jI ? ((Lx1jI) jqavh).mTWLV() : ((RFQ3AA8) jqavh).qLLw0g();
    }

    public int hashCode() {
        try {
            return wt.MY3jR.z3luKc(this.keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to calculate hashCode");
        }
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }
}
