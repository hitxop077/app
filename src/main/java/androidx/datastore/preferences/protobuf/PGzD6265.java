package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class PGzD6265 extends InputStream {
    public long dNE3s;
    public boolean fdmP9GD;
    public int gmzPK = 0;
    public Iterator njNibPNp;
    public int pz7TsV;
    public ByteBuffer vo5p9AUA;
    public byte[] vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;

    public PGzD6265(Iterable iterable) {
        this.njNibPNp = iterable.iterator();
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            this.gmzPK++;
        }
        this.zYD7SXW6 = -1;
        if (eszJ2B0a()) {
            return;
        }
        this.vo5p9AUA = RkdvoZ.ivfTYNl;
        this.zYD7SXW6 = 0;
        this.xINpNt2d = 0;
        this.dNE3s = 0L;
    }

    public final boolean eszJ2B0a() {
        this.zYD7SXW6++;
        if (!this.njNibPNp.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.njNibPNp.next();
        this.vo5p9AUA = byteBuffer;
        this.xINpNt2d = byteBuffer.position();
        if (this.vo5p9AUA.hasArray()) {
            this.fdmP9GD = true;
            this.vskcqLTQ = this.vo5p9AUA.array();
            this.pz7TsV = this.vo5p9AUA.arrayOffset();
        } else {
            this.fdmP9GD = false;
            this.dNE3s = ZIAa4n.qLLw0g(this.vo5p9AUA);
            this.vskcqLTQ = null;
        }
        return true;
    }

    public final void ivfTYNl(int i10) {
        int i11 = this.xINpNt2d + i10;
        this.xINpNt2d = i11;
        if (i11 == this.vo5p9AUA.limit()) {
            eszJ2B0a();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.zYD7SXW6 == this.gmzPK) {
            return -1;
        }
        if (this.fdmP9GD) {
            int i10 = this.vskcqLTQ[this.xINpNt2d + this.pz7TsV] & UByte.MAX_VALUE;
            ivfTYNl(1);
            return i10;
        }
        int iSMxPLer = ZIAa4n.sMxPLer(((long) this.xINpNt2d) + this.dNE3s) & UByte.MAX_VALUE;
        ivfTYNl(1);
        return iSMxPLer;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (this.zYD7SXW6 == this.gmzPK) {
            return -1;
        }
        int iLimit = this.vo5p9AUA.limit();
        int i12 = this.xINpNt2d;
        int i13 = iLimit - i12;
        if (i11 > i13) {
            i11 = i13;
        }
        if (this.fdmP9GD) {
            System.arraycopy(this.vskcqLTQ, i12 + this.pz7TsV, bArr, i10, i11);
            ivfTYNl(i11);
            return i11;
        }
        int iPosition = this.vo5p9AUA.position();
        AliKj1I.eLbhX59K(this.vo5p9AUA, this.xINpNt2d);
        this.vo5p9AUA.get(bArr, i10, i11);
        AliKj1I.eLbhX59K(this.vo5p9AUA, iPosition);
        ivfTYNl(i11);
        return i11;
    }
}
