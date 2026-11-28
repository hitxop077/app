package hd07qwtb;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends VI3TfJlk {
    public final byte[] aXYSYCVY;
    public final qszy7qz.XbU7b eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends VI3TfJlk.MY3jR {
        public byte[] aXYSYCVY;
        public qszy7qz.XbU7b eLbhX59K;
        public String eszJ2B0a;

        @Override // hd07qwtb.VI3TfJlk.MY3jR
        public VI3TfJlk.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // hd07qwtb.VI3TfJlk.MY3jR
        public VI3TfJlk.MY3jR eLbhX59K(byte[] bArr) {
            this.aXYSYCVY = bArr;
            return this;
        }

        @Override // hd07qwtb.VI3TfJlk.MY3jR
        public VI3TfJlk eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " backendName";
            }
            if (this.eLbhX59K == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new LNd998w(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // hd07qwtb.VI3TfJlk.MY3jR
        public VI3TfJlk.MY3jR zDWsfFRp(qszy7qz.XbU7b xbU7b) {
            if (xbU7b == null) {
                throw new NullPointerException("Null priority");
            }
            this.eLbhX59K = xbU7b;
            return this;
        }
    }

    @Override // hd07qwtb.VI3TfJlk
    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // hd07qwtb.VI3TfJlk
    public byte[] eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof VI3TfJlk) {
            VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
            if (this.eszJ2B0a.equals(vI3TfJlk.aXYSYCVY())) {
                if (Arrays.equals(this.aXYSYCVY, vI3TfJlk instanceof LNd998w ? ((LNd998w) vI3TfJlk).aXYSYCVY : vI3TfJlk.eLbhX59K()) && this.eLbhX59K.equals(vI3TfJlk.zDWsfFRp())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.aXYSYCVY)) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    @Override // hd07qwtb.VI3TfJlk
    public qszy7qz.XbU7b zDWsfFRp() {
        return this.eLbhX59K;
    }

    public LNd998w(String str, byte[] bArr, qszy7qz.XbU7b xbU7b) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = bArr;
        this.eLbhX59K = xbU7b;
    }
}
