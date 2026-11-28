package L;

import java.io.OutputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends OutputStream {
    public long njNibPNp = 0;

    public long eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.njNibPNp++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.njNibPNp += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 >= 0 && i10 <= bArr.length && i11 >= 0 && (i12 = i10 + i11) <= bArr.length && i12 >= 0) {
            this.njNibPNp += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
