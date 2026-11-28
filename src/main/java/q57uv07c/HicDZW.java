package q57uv07c;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface HicDZW {
    public static final ByteBuffer eszJ2B0a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Exception {
        public AAnYcst(MY3jR mY3jR) {
            String strValueOf = String.valueOf(mY3jR);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18);
            sb2.append("Unhandled format: ");
            sb2.append(strValueOf);
            super(sb2.toString());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR ivfTYNl = new MY3jR(-1, -1, -1);
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int zDWsfFRp;

        public MY3jR(int i10, int i11, int i12) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.zDWsfFRp = t3jmd7k.YcaGN.yRhi0ouT(i12) ? t3jmd7k.YcaGN.kOOHmYh(i12, i11) : -1;
        }

        public String toString() {
            int i10 = this.eszJ2B0a;
            int i11 = this.aXYSYCVY;
            int i12 = this.eLbhX59K;
            StringBuilder sb2 = new StringBuilder(83);
            sb2.append("AudioFormat[sampleRate=");
            sb2.append(i10);
            sb2.append(", channelCount=");
            sb2.append(i11);
            sb2.append(", encoding=");
            sb2.append(i12);
            sb2.append(']');
            return sb2.toString();
        }
    }

    void aXYSYCVY(ByteBuffer byteBuffer);

    boolean eLbhX59K();

    MY3jR eszJ2B0a(MY3jR mY3jR);

    void flush();

    boolean isActive();

    ByteBuffer ivfTYNl();

    void reset();

    void zDWsfFRp();
}
