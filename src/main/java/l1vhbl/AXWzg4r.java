package l1vhbl;

import com.google.android.exoplayer2.metadata.Metadata;
import java.io.EOFException;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r {
    public final ZKBAd eszJ2B0a = new ZKBAd(10);

    public Metadata eszJ2B0a(HicDZW hicDZW, ac4fz.AAnYcst.MY3jR mY3jR) throws Throwable {
        Metadata metadataIvfTYNl = null;
        int i10 = 0;
        while (true) {
            try {
                hicDZW.oZ7qYn(this.eszJ2B0a.zDWsfFRp(), 0, 10);
                this.eszJ2B0a.fIz14cTt(0);
                if (this.eszJ2B0a.z3luKc() != 4801587) {
                    break;
                }
                this.eszJ2B0a.sVizei(3);
                int iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                int i11 = iWtGiK9b + 10;
                if (metadataIvfTYNl == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.eszJ2B0a.zDWsfFRp(), 0, bArr, 0, 10);
                    hicDZW.oZ7qYn(bArr, 10, iWtGiK9b);
                    metadataIvfTYNl = new ac4fz.AAnYcst(mY3jR).ivfTYNl(bArr, i11);
                } else {
                    hicDZW.q1ORKN(iWtGiK9b);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        hicDZW.zPJpxWz();
        hicDZW.q1ORKN(i10);
        return metadataIvfTYNl;
    }
}
