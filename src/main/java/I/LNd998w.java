package I;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public final Map aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public Map aXYSYCVY = null;
        public final String eszJ2B0a;

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        public AAnYcst aXYSYCVY(Annotation annotation) {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new HashMap();
            }
            this.aXYSYCVY.put(annotation.annotationType(), annotation);
            return this;
        }

        public LNd998w eszJ2B0a() {
            return new LNd998w(this.eszJ2B0a, this.aXYSYCVY == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.aXYSYCVY)));
        }
    }

    public static AAnYcst eszJ2B0a(String str) {
        return new AAnYcst(str);
    }

    public static LNd998w zDWsfFRp(String str) {
        return new LNd998w(str, Collections.EMPTY_MAP);
    }

    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public Annotation eLbhX59K(Class cls) {
        return (Annotation) this.aXYSYCVY.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return this.eszJ2B0a.equals(lNd998w.eszJ2B0a) && this.aXYSYCVY.equals(lNd998w.aXYSYCVY);
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.eszJ2B0a + ", properties=" + this.aXYSYCVY.values() + "}";
    }

    public LNd998w(String str, Map map) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = map;
    }
}
