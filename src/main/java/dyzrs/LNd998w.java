package dyzrs;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends Lx1jI {
    public final dyzrs.MY3jR aXYSYCVY;
    public final int eLbhX59K;
    public final Db8eU7XV eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lx1jI.MY3jR {
        public dyzrs.MY3jR aXYSYCVY;
        public Integer eLbhX59K;
        public Db8eU7XV eszJ2B0a;

        @Override // dyzrs.Lx1jI.MY3jR
        public Db8eU7XV eLbhX59K() {
            Db8eU7XV db8eU7XV = this.eszJ2B0a;
            if (db8eU7XV != null) {
                return db8eU7XV;
            }
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }

        @Override // dyzrs.Lx1jI.MY3jR
        public Lx1jI eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " videoSpec";
            }
            if (this.aXYSYCVY == null) {
                str = str + " audioSpec";
            }
            if (this.eLbhX59K == null) {
                str = str + " outputFormat";
            }
            if (str.isEmpty()) {
                return new LNd998w(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // dyzrs.Lx1jI.MY3jR
        public Lx1jI.MY3jR ivfTYNl(int i10) {
            this.eLbhX59K = Integer.valueOf(i10);
            return this;
        }

        @Override // dyzrs.Lx1jI.MY3jR
        public Lx1jI.MY3jR osx7Pl0E(Db8eU7XV db8eU7XV) {
            if (db8eU7XV == null) {
                throw new NullPointerException("Null videoSpec");
            }
            this.eszJ2B0a = db8eU7XV;
            return this;
        }

        @Override // dyzrs.Lx1jI.MY3jR
        public Lx1jI.MY3jR zDWsfFRp(dyzrs.MY3jR mY3jR) {
            if (mY3jR == null) {
                throw new NullPointerException("Null audioSpec");
            }
            this.aXYSYCVY = mY3jR;
            return this;
        }

        public AAnYcst() {
        }

        public AAnYcst(Lx1jI lx1jI) {
            this.eszJ2B0a = lx1jI.zDWsfFRp();
            this.aXYSYCVY = lx1jI.aXYSYCVY();
            this.eLbhX59K = Integer.valueOf(lx1jI.eLbhX59K());
        }
    }

    @Override // dyzrs.Lx1jI
    public dyzrs.MY3jR aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // dyzrs.Lx1jI
    public Lx1jI.MY3jR dUI84() {
        return new AAnYcst(this);
    }

    @Override // dyzrs.Lx1jI
    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Lx1jI) {
            Lx1jI lx1jI = (Lx1jI) obj;
            if (this.eszJ2B0a.equals(lx1jI.zDWsfFRp()) && this.aXYSYCVY.equals(lx1jI.aXYSYCVY()) && this.eLbhX59K == lx1jI.eLbhX59K()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K;
    }

    public String toString() {
        return "MediaSpec{videoSpec=" + this.eszJ2B0a + ", audioSpec=" + this.aXYSYCVY + ", outputFormat=" + this.eLbhX59K + "}";
    }

    @Override // dyzrs.Lx1jI
    public Db8eU7XV zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public LNd998w(Db8eU7XV db8eU7XV, dyzrs.MY3jR mY3jR, int i10) {
        this.eszJ2B0a = db8eU7XV;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = i10;
    }
}
