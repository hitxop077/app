package fxz8mb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements Comparable {
    public final float njNibPNp;
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public static final float gmzPK = qLLw0g(0.0f);
    public static final float zYD7SXW6 = qLLw0g(Float.POSITIVE_INFINITY);
    public static final float xINpNt2d = qLLw0g(Float.NaN);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float aXYSYCVY() {
            return GU39Hcg.zYD7SXW6;
        }

        public final float eLbhX59K() {
            return GU39Hcg.xINpNt2d;
        }

        public final float eszJ2B0a() {
            return GU39Hcg.gmzPK;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ GU39Hcg(float f10) {
        this.njNibPNp = f10;
    }

    public static final /* synthetic */ GU39Hcg oZ7qYn(float f10) {
        return new GU39Hcg(f10);
    }

    public static boolean q1ORKN(float f10, Object obj) {
        return (obj instanceof GU39Hcg) && Float.compare(f10, ((GU39Hcg) obj).rJCQt16()) == 0;
    }

    public static final boolean uTIfLNK0(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    public static int uYRSwDm(float f10) {
        return Float.hashCode(f10);
    }

    public static String yxejkub(float f10) {
        if (Float.isNaN(f10)) {
            return "Dp.Unspecified";
        }
        return f10 + ".dp";
    }

    public static int zPJpxWz(float f10, float f11) {
        return Float.compare(f10, f11);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return rjljd6i(((GU39Hcg) obj).rJCQt16());
    }

    public boolean equals(Object obj) {
        return q1ORKN(this.njNibPNp, obj);
    }

    public int hashCode() {
        return uYRSwDm(this.njNibPNp);
    }

    public final /* synthetic */ float rJCQt16() {
        return this.njNibPNp;
    }

    public int rjljd6i(float f10) {
        return zPJpxWz(this.njNibPNp, f10);
    }

    public String toString() {
        return yxejkub(this.njNibPNp);
    }

    public static float qLLw0g(float f10) {
        return f10;
    }
}
