package p489q;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GMtmhHQ {
    public final Class aXYSYCVY;
    public final Class eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public @interface MY3jR {
    }

    public GMtmhHQ(Class cls, Class cls2) {
        this.eszJ2B0a = cls;
        this.aXYSYCVY = cls2;
    }

    public static GMtmhHQ aXYSYCVY(Class cls) {
        return new GMtmhHQ(MY3jR.class, cls);
    }

    public static GMtmhHQ eszJ2B0a(Class cls, Class cls2) {
        return new GMtmhHQ(cls, cls2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GMtmhHQ.class != obj.getClass()) {
            return false;
        }
        GMtmhHQ gMtmhHQ = (GMtmhHQ) obj;
        if (this.aXYSYCVY.equals(gMtmhHQ.aXYSYCVY)) {
            return this.eszJ2B0a.equals(gMtmhHQ.eszJ2B0a);
        }
        return false;
    }

    public int hashCode() {
        return (this.aXYSYCVY.hashCode() * 31) + this.eszJ2B0a.hashCode();
    }

    public String toString() {
        if (this.eszJ2B0a == MY3jR.class) {
            return this.aXYSYCVY.getName();
        }
        return "@" + this.eszJ2B0a.getName() + " " + this.aXYSYCVY.getName();
    }
}
