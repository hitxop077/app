package l1vhbl;

import com.google.android.exoplayer2.LzHtV;
import java.io.EOFException;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements LksRT6 {
    public final byte[] eszJ2B0a = new byte[4096];

    @Override // l1vhbl.LksRT6
    public int eszJ2B0a(ay2txtgj.Bv3FS bv3FS, int i10, boolean z10, int i11) throws EOFException {
        int i12 = bv3FS.read(this.eszJ2B0a, 0, Math.min(this.eszJ2B0a.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // l1vhbl.LksRT6
    public void zDWsfFRp(ZKBAd zKBAd, int i10, int i11) {
        zKBAd.sVizei(i10);
    }

    @Override // l1vhbl.LksRT6
    public void aXYSYCVY(LzHtV lzHtV) {
    }

    @Override // l1vhbl.LksRT6
    public void osx7Pl0E(long j10, int i10, int i11, int i12, LksRT6.MY3jR mY3jR) {
    }
}
