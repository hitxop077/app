package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class UjGBKKw {
    public final Object aXYSYCVY;
    public final Object eLbhX59K;
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Object aXYSYCVY;
        public final Ctz0A.AAnYcst eLbhX59K;
        public final Ctz0A.AAnYcst eszJ2B0a;
        public final Object zDWsfFRp;

        public MY3jR(Ctz0A.AAnYcst aAnYcst, Object obj, Ctz0A.AAnYcst aAnYcst2, Object obj2) {
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = obj;
            this.eLbhX59K = aAnYcst2;
            this.zDWsfFRp = obj2;
        }
    }

    public UjGBKKw(Ctz0A.AAnYcst aAnYcst, Object obj, Ctz0A.AAnYcst aAnYcst2, Object obj2) {
        this.eszJ2B0a = new MY3jR(aAnYcst, obj, aAnYcst2, obj2);
        this.aXYSYCVY = obj;
        this.eLbhX59K = obj2;
    }

    public static int aXYSYCVY(MY3jR mY3jR, Object obj, Object obj2) {
        return AXWzg4r.aXYSYCVY(mY3jR.eszJ2B0a, 1, obj) + AXWzg4r.aXYSYCVY(mY3jR.eLbhX59K, 2, obj2);
    }

    public static void ivfTYNl(Lx1jI lx1jI, MY3jR mY3jR, Object obj, Object obj2) {
        AXWzg4r.n84TFkA9(lx1jI, mY3jR.eszJ2B0a, 1, obj);
        AXWzg4r.n84TFkA9(lx1jI, mY3jR.eLbhX59K, 2, obj2);
    }

    public static UjGBKKw zDWsfFRp(Ctz0A.AAnYcst aAnYcst, Object obj, Ctz0A.AAnYcst aAnYcst2, Object obj2) {
        return new UjGBKKw(aAnYcst, obj, aAnYcst2, obj2);
    }

    public MY3jR eLbhX59K() {
        return this.eszJ2B0a;
    }

    public int eszJ2B0a(int i10, Object obj, Object obj2) {
        return Lx1jI.fIz14cTt(i10) + Lx1jI.mK94T(aXYSYCVY(this.eszJ2B0a, obj, obj2));
    }
}
