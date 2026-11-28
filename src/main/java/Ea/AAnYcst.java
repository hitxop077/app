package Ea;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst extends RFQ3AA8 implements NUIvmoc {
    public AAnYcst(int i10, int i11, int i12) {
        super("", IMpOqqn.gzG2nSGx, i10, zPJpxWz(i11, i12));
    }

    public static long zPJpxWz(int i10, int i11) {
        return (((long) ((i11 & 255) << 16)) | ((((long) i10) & 255) << 24)) & 4294967295L;
    }

    public int oZ7qYn() {
        return (short) ((((int) aXYSYCVY()) >> 24) & 255);
    }

    public int rjljd6i() {
        return (short) (((short) aXYSYCVY()) & 255);
    }

    public String toString() {
        return uTIfLNK0().toString();
    }

    public final StringBuilder uTIfLNK0() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(p269io.netty.util.internal.H8UuVVi.rjljd6i(this));
        sb2.append('(');
        sb2.append("OPT flags:");
        sb2.append(rjljd6i());
        sb2.append(" version:");
        sb2.append(uYRSwDm());
        sb2.append(" extendedRecode:");
        sb2.append(oZ7qYn());
        sb2.append(" udp:");
        sb2.append(zDWsfFRp());
        sb2.append(')');
        return sb2;
    }

    public int uYRSwDm() {
        return (short) ((((int) aXYSYCVY()) >> 16) & 255);
    }
}
