package p211gr;

import java.util.Date;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class FtRxP0tp extends Bv3FS {
    public FtRxP0tp(Date date) {
        super(date);
    }

    @Override // p211gr.Bv3FS, p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 24, yiLiUsMh());
    }

    @Override // p211gr.Bv3FS, p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, yiLiUsMh().length);
    }

    public final byte[] yiLiUsMh() {
        byte[] bArr = this.njNibPNp;
        if (bArr[bArr.length - 1] != 90) {
            return bArr;
        }
        if (!aNB31q()) {
            byte[] bArr2 = this.njNibPNp;
            byte[] bArr3 = new byte[bArr2.length + 4];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length - 1);
            System.arraycopy(AXWzg4r.dUI84("0000Z"), 0, bArr3, this.njNibPNp.length - 1, 5);
            return bArr3;
        }
        if (!fIz14cTt()) {
            byte[] bArr4 = this.njNibPNp;
            byte[] bArr5 = new byte[bArr4.length + 2];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length - 1);
            System.arraycopy(AXWzg4r.dUI84("00Z"), 0, bArr5, this.njNibPNp.length - 1, 3);
            return bArr5;
        }
        if (!ydGaB1bU()) {
            return this.njNibPNp;
        }
        int length = this.njNibPNp.length - 2;
        while (length > 0 && this.njNibPNp[length] == 48) {
            length--;
        }
        byte[] bArr6 = this.njNibPNp;
        if (bArr6[length] == 46) {
            byte[] bArr7 = new byte[length + 1];
            System.arraycopy(bArr6, 0, bArr7, 0, length);
            bArr7[length] = 90;
            return bArr7;
        }
        byte[] bArr8 = new byte[length + 2];
        int i10 = length + 1;
        System.arraycopy(bArr6, 0, bArr8, 0, i10);
        bArr8[i10] = 90;
        return bArr8;
    }

    public FtRxP0tp(byte[] bArr) {
        super(bArr);
    }

    @Override // p211gr.Bv3FS, p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return this;
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return this;
    }
}
