package dyzrs;

import android.util.Range;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends dyzrs.MY3jR {
    public final Range dUI84;
    public final int ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final Range zDWsfFRp;

    /* JADX INFO: renamed from: dyzrs.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1332AAnYcst extends dyzrs.MY3jR.AbstractC1333MY3jR {
        public Integer aXYSYCVY;
        public Integer eLbhX59K;
        public Range eszJ2B0a;
        public Integer ivfTYNl;
        public Range zDWsfFRp;

        @Override // dyzrs.MY3jR.AbstractC1333MY3jR
        public dyzrs.MY3jR.AbstractC1333MY3jR aXYSYCVY(Range range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.eszJ2B0a = range;
            return this;
        }

        @Override // dyzrs.MY3jR.AbstractC1333MY3jR
        public dyzrs.MY3jR.AbstractC1333MY3jR eLbhX59K(int i10) {
            this.ivfTYNl = Integer.valueOf(i10);
            return this;
        }

        @Override // dyzrs.MY3jR.AbstractC1333MY3jR
        public dyzrs.MY3jR eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " bitrate";
            }
            if (this.aXYSYCVY == null) {
                str = str + " sourceFormat";
            }
            if (this.eLbhX59K == null) {
                str = str + " source";
            }
            if (this.zDWsfFRp == null) {
                str = str + " sampleRate";
            }
            if (this.ivfTYNl == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY.intValue(), this.eLbhX59K.intValue(), this.zDWsfFRp, this.ivfTYNl.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // dyzrs.MY3jR.AbstractC1333MY3jR
        public dyzrs.MY3jR.AbstractC1333MY3jR ivfTYNl(int i10) {
            this.eLbhX59K = Integer.valueOf(i10);
            return this;
        }

        public dyzrs.MY3jR.AbstractC1333MY3jR osx7Pl0E(int i10) {
            this.aXYSYCVY = Integer.valueOf(i10);
            return this;
        }

        @Override // dyzrs.MY3jR.AbstractC1333MY3jR
        public dyzrs.MY3jR.AbstractC1333MY3jR zDWsfFRp(Range range) {
            if (range == null) {
                throw new NullPointerException("Null sampleRate");
            }
            this.zDWsfFRp = range;
            return this;
        }
    }

    @Override // dyzrs.MY3jR
    public Range aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // dyzrs.MY3jR
    public int eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dyzrs.MY3jR) {
            dyzrs.MY3jR mY3jR = (dyzrs.MY3jR) obj;
            if (this.zDWsfFRp.equals(mY3jR.aXYSYCVY()) && this.ivfTYNl == mY3jR.osx7Pl0E() && this.osx7Pl0E == mY3jR.ivfTYNl() && this.dUI84.equals(mY3jR.zDWsfFRp()) && this.oZ7qYn == mY3jR.eLbhX59K()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((this.zDWsfFRp.hashCode() ^ 1000003) * 1000003) ^ this.ivfTYNl) * 1000003) ^ this.osx7Pl0E) * 1000003) ^ this.dUI84.hashCode()) * 1000003) ^ this.oZ7qYn;
    }

    @Override // dyzrs.MY3jR
    public int ivfTYNl() {
        return this.osx7Pl0E;
    }

    @Override // dyzrs.MY3jR
    public int osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "AudioSpec{bitrate=" + this.zDWsfFRp + ", sourceFormat=" + this.ivfTYNl + ", source=" + this.osx7Pl0E + ", sampleRate=" + this.dUI84 + ", channelCount=" + this.oZ7qYn + "}";
    }

    @Override // dyzrs.MY3jR
    public Range zDWsfFRp() {
        return this.dUI84;
    }

    public AAnYcst(Range range, int i10, int i11, Range range2, int i12) {
        this.zDWsfFRp = range;
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        this.dUI84 = range2;
        this.oZ7qYn = i12;
    }
}
