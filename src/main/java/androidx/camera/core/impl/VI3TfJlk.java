package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk extends GAJbYy {
    public final Size aXYSYCVY;
    public final D4KLUvX dUI84;
    public final Size eLbhX59K;
    public final int ivfTYNl;
    public final boolean oZ7qYn;
    public final Range osx7Pl0E;
    public final nuw20tz.AfGFIA zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GAJbYy.MY3jR {
        public Size aXYSYCVY;
        public Boolean dUI84;
        public nuw20tz.AfGFIA eLbhX59K;
        public Size eszJ2B0a;
        public Range ivfTYNl;
        public D4KLUvX osx7Pl0E;
        public Integer zDWsfFRp;

        @Override // androidx.camera.core.impl.GAJbYy.MY3jR
        public GAJbYy.MY3jR aXYSYCVY(nuw20tz.AfGFIA afGFIA) {
            if (afGFIA == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.eLbhX59K = afGFIA;
            return this;
        }

        @Override // androidx.camera.core.impl.GAJbYy.MY3jR
        public GAJbYy.MY3jR dUI84(int i10) {
            this.zDWsfFRp = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.GAJbYy.MY3jR
        public GAJbYy.MY3jR eLbhX59K(Range range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.ivfTYNl = range;
            return this;
        }

        @Override // androidx.camera.core.impl.GAJbYy.MY3jR
        public GAJbYy eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " resolution";
            }
            if (this.aXYSYCVY == null) {
                str = str + " originalConfiguredResolution";
            }
            if (this.eLbhX59K == null) {
                str = str + " dynamicRange";
            }
            if (this.zDWsfFRp == null) {
                str = str + " sessionType";
            }
            if (this.ivfTYNl == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.dUI84 == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new VI3TfJlk(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp.intValue(), this.ivfTYNl, this.osx7Pl0E, this.dUI84.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.GAJbYy.MY3jR
        public GAJbYy.MY3jR ivfTYNl(Size size) {
            if (size == null) {
                throw new NullPointerException("Null originalConfiguredResolution");
            }
            this.aXYSYCVY = size;
            return this;
        }

        @Override // androidx.camera.core.impl.GAJbYy.MY3jR
        public GAJbYy.MY3jR oZ7qYn(boolean z10) {
            this.dUI84 = Boolean.valueOf(z10);
            return this;
        }

        @Override // androidx.camera.core.impl.GAJbYy.MY3jR
        public GAJbYy.MY3jR osx7Pl0E(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.eszJ2B0a = size;
            return this;
        }

        @Override // androidx.camera.core.impl.GAJbYy.MY3jR
        public GAJbYy.MY3jR zDWsfFRp(D4KLUvX d4KLUvX) {
            this.osx7Pl0E = d4KLUvX;
            return this;
        }

        public AAnYcst() {
        }

        public AAnYcst(GAJbYy gAJbYy) {
            this.eszJ2B0a = gAJbYy.osx7Pl0E();
            this.aXYSYCVY = gAJbYy.ivfTYNl();
            this.eLbhX59K = gAJbYy.aXYSYCVY();
            this.zDWsfFRp = Integer.valueOf(gAJbYy.dUI84());
            this.ivfTYNl = gAJbYy.eLbhX59K();
            this.osx7Pl0E = gAJbYy.zDWsfFRp();
            this.dUI84 = Boolean.valueOf(gAJbYy.oZ7qYn());
        }
    }

    @Override // androidx.camera.core.impl.GAJbYy
    public nuw20tz.AfGFIA aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // androidx.camera.core.impl.GAJbYy
    public int dUI84() {
        return this.ivfTYNl;
    }

    @Override // androidx.camera.core.impl.GAJbYy
    public Range eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        D4KLUvX d4KLUvX;
        if (obj == this) {
            return true;
        }
        if (obj instanceof GAJbYy) {
            GAJbYy gAJbYy = (GAJbYy) obj;
            if (this.aXYSYCVY.equals(gAJbYy.osx7Pl0E()) && this.eLbhX59K.equals(gAJbYy.ivfTYNl()) && this.zDWsfFRp.equals(gAJbYy.aXYSYCVY()) && this.ivfTYNl == gAJbYy.dUI84() && this.osx7Pl0E.equals(gAJbYy.eLbhX59K()) && ((d4KLUvX = this.dUI84) != null ? d4KLUvX.equals(gAJbYy.zDWsfFRp()) : gAJbYy.zDWsfFRp() == null) && this.oZ7qYn == gAJbYy.oZ7qYn()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.aXYSYCVY.hashCode() ^ 1000003) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl) * 1000003) ^ this.osx7Pl0E.hashCode()) * 1000003;
        D4KLUvX d4KLUvX = this.dUI84;
        return ((iHashCode ^ (d4KLUvX == null ? 0 : d4KLUvX.hashCode())) * 1000003) ^ (this.oZ7qYn ? 1231 : 1237);
    }

    @Override // androidx.camera.core.impl.GAJbYy
    public Size ivfTYNl() {
        return this.eLbhX59K;
    }

    @Override // androidx.camera.core.impl.GAJbYy
    public boolean oZ7qYn() {
        return this.oZ7qYn;
    }

    @Override // androidx.camera.core.impl.GAJbYy
    public Size osx7Pl0E() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.GAJbYy
    public GAJbYy.MY3jR rjljd6i() {
        return new AAnYcst(this);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.aXYSYCVY + ", originalConfiguredResolution=" + this.eLbhX59K + ", dynamicRange=" + this.zDWsfFRp + ", sessionType=" + this.ivfTYNl + ", expectedFrameRateRange=" + this.osx7Pl0E + ", implementationOptions=" + this.dUI84 + ", zslDisabled=" + this.oZ7qYn + "}";
    }

    @Override // androidx.camera.core.impl.GAJbYy
    public D4KLUvX zDWsfFRp() {
        return this.dUI84;
    }

    public VI3TfJlk(Size size, Size size2, nuw20tz.AfGFIA afGFIA, int i10, Range range, D4KLUvX d4KLUvX, boolean z10) {
        this.aXYSYCVY = size;
        this.eLbhX59K = size2;
        this.zDWsfFRp = afGFIA;
        this.ivfTYNl = i10;
        this.osx7Pl0E = range;
        this.dUI84 = d4KLUvX;
        this.oZ7qYn = z10;
    }
}
