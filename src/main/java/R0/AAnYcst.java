package R0;

import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends W7Cnq5 {
    public final short eLbhX59K;
    public final short zDWsfFRp;

    public AAnYcst(W7Cnq5 w7Cnq5, int i10, int i11) {
        super(w7Cnq5);
        this.eLbhX59K = (short) i10;
        this.zDWsfFRp = (short) i11;
    }

    @Override // R0.W7Cnq5
    public void eLbhX59K(p095d1.MY3jR mY3jR, byte[] bArr) {
        int i10 = 0;
        while (true) {
            short s10 = this.zDWsfFRp;
            if (i10 >= s10) {
                return;
            }
            if (i10 == 0 || (i10 == 31 && s10 <= 62)) {
                mY3jR.eLbhX59K(31, 5);
                short s11 = this.zDWsfFRp;
                if (s11 > 62) {
                    mY3jR.eLbhX59K(s11 - 31, 16);
                } else if (i10 == 0) {
                    mY3jR.eLbhX59K(Math.min((int) s11, 31), 5);
                } else {
                    mY3jR.eLbhX59K(s11 - 31, 5);
                }
            }
            mY3jR.eLbhX59K(bArr[this.eLbhX59K + i10], 8);
            i10++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append((int) this.eLbhX59K);
        sb2.append("::");
        sb2.append((this.eLbhX59K + this.zDWsfFRp) - 1);
        sb2.append(Typography.greater);
        return sb2.toString();
    }
}
