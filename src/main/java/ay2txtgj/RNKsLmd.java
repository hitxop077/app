package ay2txtgj;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RNKsLmd implements SFMiYa {
    public long aXYSYCVY;
    public final SFMiYa eszJ2B0a;
    public Uri eLbhX59K = Uri.EMPTY;
    public Map zDWsfFRp = Collections.EMPTY_MAP;

    public RNKsLmd(SFMiYa sFMiYa) {
        this.eszJ2B0a = (SFMiYa) t3jmd7k.MY3jR.ivfTYNl(sFMiYa);
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(NUIvmoc nUIvmoc) {
        this.eLbhX59K = nUIvmoc.eszJ2B0a;
        this.zDWsfFRp = Collections.EMPTY_MAP;
        long jAXYSYCVY = this.eszJ2B0a.aXYSYCVY(nUIvmoc);
        this.eLbhX59K = (Uri) t3jmd7k.MY3jR.ivfTYNl(dUI84());
        this.zDWsfFRp = eLbhX59K();
        return jAXYSYCVY;
    }

    @Override // ay2txtgj.SFMiYa
    public void close() {
        this.eszJ2B0a.close();
    }

    @Override // ay2txtgj.SFMiYa
    public Uri dUI84() {
        return this.eszJ2B0a.dUI84();
    }

    @Override // ay2txtgj.SFMiYa
    public Map eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public void jAM6dcNA() {
        this.aXYSYCVY = 0L;
    }

    public Uri mTWLV() {
        return this.eLbhX59K;
    }

    public Map rJCQt16() {
        return this.zDWsfFRp;
    }

    @Override // ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) {
        int i12 = this.eszJ2B0a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.aXYSYCVY += (long) i12;
        }
        return i12;
    }

    public long yxejkub() {
        return this.aXYSYCVY;
    }

    @Override // ay2txtgj.SFMiYa
    public void zDWsfFRp(I1KGSb0S i1KGSb0S) {
        t3jmd7k.MY3jR.ivfTYNl(i1KGSb0S);
        this.eszJ2B0a.zDWsfFRp(i1KGSb0S);
    }
}
