package dyzrs;

import android.util.Range;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends Db8eU7XV {
    public final U080F eLbhX59K;
    public final Range ivfTYNl;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Db8eU7XV.MY3jR {
        public Integer aXYSYCVY;
        public Range eLbhX59K;
        public U080F eszJ2B0a;
        public Integer zDWsfFRp;

        @Override // dyzrs.Db8eU7XV.MY3jR
        public Db8eU7XV.MY3jR aXYSYCVY(int i10) {
            this.zDWsfFRp = Integer.valueOf(i10);
            return this;
        }

        @Override // dyzrs.Db8eU7XV.MY3jR
        public Db8eU7XV.MY3jR eLbhX59K(Range range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.eLbhX59K = range;
            return this;
        }

        @Override // dyzrs.Db8eU7XV.MY3jR
        public Db8eU7XV eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " qualitySelector";
            }
            if (this.aXYSYCVY == null) {
                str = str + " encodeFrameRate";
            }
            if (this.eLbhX59K == null) {
                str = str + " bitrate";
            }
            if (this.zDWsfFRp == null) {
                str = str + " aspectRatio";
            }
            if (str.isEmpty()) {
                return new GU39Hcg(this.eszJ2B0a, this.aXYSYCVY.intValue(), this.eLbhX59K, this.zDWsfFRp.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // dyzrs.Db8eU7XV.MY3jR
        public Db8eU7XV.MY3jR ivfTYNl(U080F u080f) {
            if (u080f == null) {
                throw new NullPointerException("Null qualitySelector");
            }
            this.eszJ2B0a = u080f;
            return this;
        }

        @Override // dyzrs.Db8eU7XV.MY3jR
        public Db8eU7XV.MY3jR zDWsfFRp(int i10) {
            this.aXYSYCVY = Integer.valueOf(i10);
            return this;
        }

        public AAnYcst() {
        }

        public AAnYcst(Db8eU7XV db8eU7XV) {
            this.eszJ2B0a = db8eU7XV.ivfTYNl();
            this.aXYSYCVY = Integer.valueOf(db8eU7XV.zDWsfFRp());
            this.eLbhX59K = db8eU7XV.eLbhX59K();
            this.zDWsfFRp = Integer.valueOf(db8eU7XV.aXYSYCVY());
        }
    }

    @Override // dyzrs.Db8eU7XV
    public int aXYSYCVY() {
        return this.osx7Pl0E;
    }

    @Override // dyzrs.Db8eU7XV
    public Range eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) obj;
            if (this.eLbhX59K.equals(db8eU7XV.ivfTYNl()) && this.zDWsfFRp == db8eU7XV.zDWsfFRp() && this.ivfTYNl.equals(db8eU7XV.eLbhX59K()) && this.osx7Pl0E == db8eU7XV.aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.eLbhX59K.hashCode() ^ 1000003) * 1000003) ^ this.zDWsfFRp) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003) ^ this.osx7Pl0E;
    }

    @Override // dyzrs.Db8eU7XV
    public U080F ivfTYNl() {
        return this.eLbhX59K;
    }

    @Override // dyzrs.Db8eU7XV
    public Db8eU7XV.MY3jR osx7Pl0E() {
        return new AAnYcst(this);
    }

    public String toString() {
        return "VideoSpec{qualitySelector=" + this.eLbhX59K + ", encodeFrameRate=" + this.zDWsfFRp + ", bitrate=" + this.ivfTYNl + ", aspectRatio=" + this.osx7Pl0E + "}";
    }

    @Override // dyzrs.Db8eU7XV
    public int zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public GU39Hcg(U080F u080f, int i10, Range range, int i11) {
        this.eLbhX59K = u080f;
        this.zDWsfFRp = i10;
        this.ivfTYNl = range;
        this.osx7Pl0E = i11;
    }
}
