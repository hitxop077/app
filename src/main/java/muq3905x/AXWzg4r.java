package muq3905x;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r implements ay2txtgj.SFMiYa {
    public final int aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final ay2txtgj.SFMiYa eszJ2B0a;
    public int ivfTYNl;
    public final byte[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(t3jmd7k.ZKBAd zKBAd);
    }

    public AXWzg4r(ay2txtgj.SFMiYa sFMiYa, int i10, MY3jR mY3jR) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 > 0);
        this.eszJ2B0a = sFMiYa;
        this.aXYSYCVY = i10;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = new byte[1];
        this.ivfTYNl = i10;
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(ay2txtgj.NUIvmoc nUIvmoc) {
        throw new UnsupportedOperationException();
    }

    @Override // ay2txtgj.SFMiYa
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // ay2txtgj.SFMiYa
    public Uri dUI84() {
        return this.eszJ2B0a.dUI84();
    }

    @Override // ay2txtgj.SFMiYa
    public Map eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K();
    }

    @Override // ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) {
        if (this.ivfTYNl == 0) {
            if (!yxejkub()) {
                return -1;
            }
            this.ivfTYNl = this.aXYSYCVY;
        }
        int i12 = this.eszJ2B0a.read(bArr, i10, Math.min(this.ivfTYNl, i11));
        if (i12 != -1) {
            this.ivfTYNl -= i12;
        }
        return i12;
    }

    public final boolean yxejkub() {
        if (this.eszJ2B0a.read(this.zDWsfFRp, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.zDWsfFRp[0] & 255) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int i13 = this.eszJ2B0a.read(bArr, i12, i11);
            if (i13 == -1) {
                return false;
            }
            i12 += i13;
            i11 -= i13;
        }
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        if (i10 > 0) {
            this.eLbhX59K.aXYSYCVY(new t3jmd7k.ZKBAd(bArr, i10));
        }
        return true;
    }

    @Override // ay2txtgj.SFMiYa
    public void zDWsfFRp(ay2txtgj.I1KGSb0S i1KGSb0S) {
        t3jmd7k.MY3jR.ivfTYNl(i1KGSb0S);
        this.eszJ2B0a.zDWsfFRp(i1KGSb0S);
    }
}
