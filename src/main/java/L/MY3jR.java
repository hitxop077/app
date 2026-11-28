package L;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public LNd998w.MY3jR aXYSYCVY = LNd998w.MY3jR.DEFAULT;
    public int eszJ2B0a;

    /* JADX INFO: renamed from: L.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0109MY3jR implements LNd998w {
        public final int eLbhX59K;
        public final LNd998w.MY3jR zDWsfFRp;

        public C0109MY3jR(int i10, LNd998w.MY3jR mY3jR) {
            this.eLbhX59K = i10;
            this.zDWsfFRp = mY3jR;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return LNd998w.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return this.eLbhX59K == lNd998w.tag() && this.zDWsfFRp.equals(lNd998w.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.eLbhX59K) + (this.zDWsfFRp.hashCode() ^ 2041407134);
        }

        @Override // L.LNd998w
        public LNd998w.MY3jR intEncoding() {
            return this.zDWsfFRp;
        }

        @Override // L.LNd998w
        public int tag() {
            return this.eLbhX59K;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.eLbhX59K + "intEncoding=" + this.zDWsfFRp + ')';
        }
    }

    public static MY3jR aXYSYCVY() {
        return new MY3jR();
    }

    public MY3jR eLbhX59K(int i10) {
        this.eszJ2B0a = i10;
        return this;
    }

    public LNd998w eszJ2B0a() {
        return new C0109MY3jR(this.eszJ2B0a, this.aXYSYCVY);
    }
}
