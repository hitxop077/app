package p725xr;

import java.math.BigInteger;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public VI3TfJlk njNibPNp;

    public MY3jR(VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk == null) {
            throw new IllegalArgumentException("'y' cannot be null");
        }
        this.njNibPNp = vI3TfJlk;
    }

    public static MY3jR zDWsfFRp(Object obj) {
        if (obj == null || (obj instanceof MY3jR)) {
            return (MY3jR) obj;
        }
        if (obj instanceof VI3TfJlk) {
            return new MY3jR((VI3TfJlk) obj);
        }
        throw new IllegalArgumentException("Invalid DHPublicKey: " + obj.getClass().getName());
    }

    public BigInteger ivfTYNl() {
        return this.njNibPNp.egsKh();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }
}
