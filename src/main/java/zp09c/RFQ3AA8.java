package zp09c;

import android.util.Size;
import androidx.camera.core.impl.DfHk7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends D4KLUvX {
    public final int aXYSYCVY;
    public final int dUI84;
    public final DfHk7 eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final int oZ7qYn;
    public final KpPYc30 osx7Pl0E;
    public final int rjljd6i;
    public final Size zDWsfFRp;
    public final int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends D4KLUvX.MY3jR {
        public Integer aXYSYCVY;
        public Integer dUI84;
        public DfHk7 eLbhX59K;
        public String eszJ2B0a;
        public Integer ivfTYNl;
        public Integer oZ7qYn;
        public KpPYc30 osx7Pl0E;
        public Integer rjljd6i;
        public Size zDWsfFRp;
        public Integer zPJpxWz;

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR aXYSYCVY(int i10) {
            this.zPJpxWz = Integer.valueOf(i10);
            return this;
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR dUI84(int i10) {
            this.rjljd6i = Integer.valueOf(i10);
            return this;
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR eLbhX59K(int i10) {
            this.dUI84 = Integer.valueOf(i10);
            return this;
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " mimeType";
            }
            if (this.aXYSYCVY == null) {
                str = str + " profile";
            }
            if (this.eLbhX59K == null) {
                str = str + " inputTimebase";
            }
            if (this.zDWsfFRp == null) {
                str = str + " resolution";
            }
            if (this.ivfTYNl == null) {
                str = str + " colorFormat";
            }
            if (this.osx7Pl0E == null) {
                str = str + " dataSpace";
            }
            if (this.dUI84 == null) {
                str = str + " captureFrameRate";
            }
            if (this.oZ7qYn == null) {
                str = str + " encodeFrameRate";
            }
            if (this.rjljd6i == null) {
                str = str + " IFrameInterval";
            }
            if (this.zPJpxWz == null) {
                str = str + " bitrate";
            }
            if (str.isEmpty()) {
                return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY.intValue(), this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl.intValue(), this.osx7Pl0E, this.dUI84.intValue(), this.oZ7qYn.intValue(), this.rjljd6i.intValue(), this.zPJpxWz.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR ivfTYNl(KpPYc30 kpPYc30) {
            if (kpPYc30 == null) {
                throw new NullPointerException("Null dataSpace");
            }
            this.osx7Pl0E = kpPYc30;
            return this;
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR oZ7qYn(DfHk7 dfHk7) {
            if (dfHk7 == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.eLbhX59K = dfHk7;
            return this;
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR osx7Pl0E(int i10) {
            this.oZ7qYn = Integer.valueOf(i10);
            return this;
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR qLLw0g(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.zDWsfFRp = size;
            return this;
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR rjljd6i(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR zDWsfFRp(int i10) {
            this.ivfTYNl = Integer.valueOf(i10);
            return this;
        }

        @Override // zp09c.D4KLUvX.MY3jR
        public D4KLUvX.MY3jR zPJpxWz(int i10) {
            this.aXYSYCVY = Integer.valueOf(i10);
            return this;
        }

        public AAnYcst() {
        }

        public AAnYcst(D4KLUvX d4KLUvX) {
            this.eszJ2B0a = d4KLUvX.eszJ2B0a();
            this.aXYSYCVY = Integer.valueOf(d4KLUvX.qLLw0g());
            this.eLbhX59K = d4KLUvX.aXYSYCVY();
            this.zDWsfFRp = d4KLUvX.q1ORKN();
            this.ivfTYNl = Integer.valueOf(d4KLUvX.dUI84());
            this.osx7Pl0E = d4KLUvX.oZ7qYn();
            this.dUI84 = Integer.valueOf(d4KLUvX.osx7Pl0E());
            this.oZ7qYn = Integer.valueOf(d4KLUvX.rjljd6i());
            this.rjljd6i = Integer.valueOf(d4KLUvX.zPJpxWz());
            this.zPJpxWz = Integer.valueOf(d4KLUvX.ivfTYNl());
        }
    }

    @Override // zp09c.D4KLUvX, zp09c.Lx1jI
    public DfHk7 aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // zp09c.D4KLUvX
    public int dUI84() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof D4KLUvX) {
            D4KLUvX d4KLUvX = (D4KLUvX) obj;
            if (this.eszJ2B0a.equals(d4KLUvX.eszJ2B0a()) && this.aXYSYCVY == d4KLUvX.qLLw0g() && this.eLbhX59K.equals(d4KLUvX.aXYSYCVY()) && this.zDWsfFRp.equals(d4KLUvX.q1ORKN()) && this.ivfTYNl == d4KLUvX.dUI84() && this.osx7Pl0E.equals(d4KLUvX.oZ7qYn()) && this.dUI84 == d4KLUvX.osx7Pl0E() && this.oZ7qYn == d4KLUvX.rjljd6i() && this.rjljd6i == d4KLUvX.zPJpxWz() && this.zPJpxWz == d4KLUvX.ivfTYNl()) {
                return true;
            }
        }
        return false;
    }

    @Override // zp09c.D4KLUvX, zp09c.Lx1jI
    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((((((((((((((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl) * 1000003) ^ this.osx7Pl0E.hashCode()) * 1000003) ^ this.dUI84) * 1000003) ^ this.oZ7qYn) * 1000003) ^ this.rjljd6i) * 1000003) ^ this.zPJpxWz;
    }

    @Override // zp09c.D4KLUvX
    public int ivfTYNl() {
        return this.zPJpxWz;
    }

    @Override // zp09c.D4KLUvX
    public KpPYc30 oZ7qYn() {
        return this.osx7Pl0E;
    }

    @Override // zp09c.D4KLUvX
    public int osx7Pl0E() {
        return this.dUI84;
    }

    @Override // zp09c.D4KLUvX
    public Size q1ORKN() {
        return this.zDWsfFRp;
    }

    @Override // zp09c.D4KLUvX
    public int qLLw0g() {
        return this.aXYSYCVY;
    }

    @Override // zp09c.D4KLUvX
    public int rjljd6i() {
        return this.oZ7qYn;
    }

    public String toString() {
        return "VideoEncoderConfig{mimeType=" + this.eszJ2B0a + ", profile=" + this.aXYSYCVY + ", inputTimebase=" + this.eLbhX59K + ", resolution=" + this.zDWsfFRp + ", colorFormat=" + this.ivfTYNl + ", dataSpace=" + this.osx7Pl0E + ", captureFrameRate=" + this.dUI84 + ", encodeFrameRate=" + this.oZ7qYn + ", IFrameInterval=" + this.rjljd6i + ", bitrate=" + this.zPJpxWz + "}";
    }

    @Override // zp09c.D4KLUvX
    public D4KLUvX.MY3jR uTIfLNK0() {
        return new AAnYcst(this);
    }

    @Override // zp09c.D4KLUvX
    public int zPJpxWz() {
        return this.rjljd6i;
    }

    public RFQ3AA8(String str, int i10, DfHk7 dfHk7, Size size, int i11, KpPYc30 kpPYc30, int i12, int i13, int i14, int i15) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = dfHk7;
        this.zDWsfFRp = size;
        this.ivfTYNl = i11;
        this.osx7Pl0E = kpPYc30;
        this.dUI84 = i12;
        this.oZ7qYn = i13;
        this.rjljd6i = i14;
        this.zPJpxWz = i15;
    }
}
