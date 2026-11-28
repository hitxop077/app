package R0;

import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends W7Cnq5 {
    public final short eLbhX59K;
    public final short zDWsfFRp;

    public N1vNRFSd(W7Cnq5 w7Cnq5, int i10, int i11) {
        super(w7Cnq5);
        this.eLbhX59K = (short) i10;
        this.zDWsfFRp = (short) i11;
    }

    @Override // R0.W7Cnq5
    public void eLbhX59K(p095d1.MY3jR mY3jR, byte[] bArr) {
        mY3jR.eLbhX59K(this.eLbhX59K, this.zDWsfFRp);
    }

    public String toString() {
        short s10 = this.eLbhX59K;
        short s11 = this.zDWsfFRp;
        return "<" + Integer.toBinaryString((s10 & ((1 << s11) - 1)) | (1 << s11) | (1 << this.zDWsfFRp)).substring(1) + Typography.greater;
    }
}
