package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends RkdvoZ {
    public final byte njNibPNp;
    public static final UvR31Td vo5p9AUA = new MY3jR(LNd998w.class, 1);
    public static final LNd998w gmzPK = new LNd998w((byte) 0);
    public static final LNd998w zYD7SXW6 = new LNd998w((byte) -1);

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return LNd998w.nyeBEo(bcXKTU.egsKh());
        }
    }

    public LNd998w(byte b10) {
        this.njNibPNp = b10;
    }

    public static LNd998w egsKh(boolean z10) {
        return z10 ? zYD7SXW6 : gmzPK;
    }

    public static LNd998w fk0tr(Object obj) {
        if (obj == null || (obj instanceof LNd998w)) {
            return (LNd998w) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (LNd998w) vo5p9AUA.aXYSYCVY((byte[]) obj);
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct boolean from byte[]: " + e10.getMessage());
        }
    }

    public static LNd998w nyeBEo(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
        }
        byte b10 = bArr[0];
        if (b10 != -1) {
            return b10 != 0 ? new LNd998w(b10) : gmzPK;
        }
        return zYD7SXW6;
    }

    public static LNd998w wtGiK9b(AfGFIA afGFIA, boolean z10) {
        return (LNd998w) vo5p9AUA.ivfTYNl(afGFIA, z10);
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return ceTXybVl() ? zYD7SXW6 : gmzPK;
    }

    public boolean ceTXybVl() {
        return this.njNibPNp != 0;
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return false;
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return ceTXybVl() ? 1 : 0;
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        h8UuVVi.uTIfLNK0(z10, 1, this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, 1);
    }

    public String toString() {
        return ceTXybVl() ? "TRUE" : "FALSE";
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        return (rkdvoZ instanceof LNd998w) && ceTXybVl() == ((LNd998w) rkdvoZ).ceTXybVl();
    }
}
