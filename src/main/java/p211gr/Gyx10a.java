package p211gr;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Gyx10a extends RkdvoZ {
    public static final UvR31Td njNibPNp = new MY3jR(Gyx10a.class, 5);

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return Gyx10a.nyeBEo(bcXKTU.egsKh());
        }
    }

    public static Gyx10a nyeBEo(byte[] bArr) {
        if (bArr.length == 0) {
            return ROakya.vo5p9AUA;
        }
        throw new IllegalStateException("malformed NULL encoding encountered");
    }

    public static Gyx10a wtGiK9b(AfGFIA afGFIA, boolean z10) {
        return (Gyx10a) njNibPNp.ivfTYNl(afGFIA, z10);
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return -1;
    }

    public String toString() {
        return "NULL";
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        return rkdvoZ instanceof Gyx10a;
    }
}
