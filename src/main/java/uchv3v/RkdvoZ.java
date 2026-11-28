package uchv3v;

import android.os.RemoteException;
import f5zilcb.AjKBk;
import f5zilcb.Wg91SLQ;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RkdvoZ extends AjKBk {
    public final int njNibPNp;

    public RkdvoZ(byte[] bArr) {
        f5zilcb.VVpVRy.eszJ2B0a(bArr.length == 25);
        this.njNibPNp = Arrays.hashCode(bArr);
    }

    public static byte[] ahxwvx7(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // f5zilcb.Wg91SLQ
    public final i19vi2zz.AAnYcst aXYSYCVY() {
        return i19vi2zz.RFQ3AA8.ahxwvx7(jcL6PiUV());
    }

    @Override // f5zilcb.Wg91SLQ
    public final int eLbhX59K() {
        return this.njNibPNp;
    }

    public final boolean equals(Object obj) {
        i19vi2zz.AAnYcst aAnYcstAXYSYCVY;
        if (!(obj instanceof Wg91SLQ)) {
            return false;
        }
        try {
            Wg91SLQ wg91SLQ = (Wg91SLQ) obj;
            if (wg91SLQ.eLbhX59K() == this.njNibPNp && (aAnYcstAXYSYCVY = wg91SLQ.aXYSYCVY()) != null) {
                return Arrays.equals(jcL6PiUV(), (byte[]) i19vi2zz.RFQ3AA8.jcL6PiUV(aAnYcstAXYSYCVY));
            }
        } catch (RemoteException unused) {
        }
        return false;
    }

    public final int hashCode() {
        return this.njNibPNp;
    }

    public abstract byte[] jcL6PiUV();
}
