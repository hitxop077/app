package p783zr;

import kotlin.UByte;
import p754yr.BgOcqi;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends BgOcqi {
    public static final byte[] oZ7qYn = new byte[12];
    public byte[] dUI84;
    public int ivfTYNl;
    public int osx7Pl0E;
    public int zDWsfFRp;

    public MY3jR(boolean z10, byte[] bArr) {
        super(1, z10, bArr);
        int i10 = ((bArr[1] & 255) << 8) | (bArr[0] & 255);
        this.zDWsfFRp = i10;
        this.ivfTYNl = bArr[2] & UByte.MAX_VALUE;
        this.osx7Pl0E = bArr[3] & UByte.MAX_VALUE;
        byte[] bArr2 = new byte[bArr.length - i10];
        this.dUI84 = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, bArr2.length);
    }
}
