package Or;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public class VaiTyLF implements org.bouncycastle.crypto.JQAVH {
    public Hashtable njNibPNp;

    public static class AAnYcst {
        public Hashtable eszJ2B0a = new Hashtable();

        public AAnYcst aXYSYCVY(int i10, byte[] bArr) {
            if (bArr == null) {
                throw new IllegalArgumentException("Parameter value must not be null.");
            }
            if (i10 != 0 && (i10 < 4 || i10 >= 63 || i10 == 48)) {
                throw new IllegalArgumentException("Parameter types must be in the range 0,5..47,49..62.");
            }
            if (i10 == 4) {
                throw new IllegalArgumentException("Parameter type 4 is reserved for internal use.");
            }
            this.eszJ2B0a.put(wt.HicDZW.ivfTYNl(i10), bArr);
            return this;
        }

        public AAnYcst eLbhX59K(byte[] bArr) {
            return aXYSYCVY(0, bArr);
        }

        public VaiTyLF eszJ2B0a() {
            return new VaiTyLF(this.eszJ2B0a);
        }
    }

    public VaiTyLF(Hashtable hashtable) {
        this.njNibPNp = hashtable;
    }

    public Hashtable aXYSYCVY() {
        return this.njNibPNp;
    }

    public byte[] eszJ2B0a() {
        return (byte[]) this.njNibPNp.get(wt.HicDZW.ivfTYNl(0));
    }
}
