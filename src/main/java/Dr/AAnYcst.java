package Dr;

import org.bouncycastle.crypto.SFMiYa;
import org.bouncycastle.crypto.VVpVRy;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements VVpVRy {
    public final int aXYSYCVY;
    public final Object eLbhX59K;
    public final String eszJ2B0a;
    public final SFMiYa zDWsfFRp;

    public AAnYcst(String str, int i10) {
        this(str, i10, null, SFMiYa.ANY);
    }

    @Override // org.bouncycastle.crypto.VVpVRy
    public String getServiceName() {
        return this.eszJ2B0a;
    }

    public AAnYcst(String str, int i10, Object obj, SFMiYa sFMiYa) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = obj;
        if (obj instanceof SFMiYa) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        this.zDWsfFRp = sFMiYa;
    }
}
