package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class I1KGSb0S implements KpPYc30 {
    public static final CWlPQz9u aXYSYCVY = new MY3jR();
    public final CWlPQz9u eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[B7egvu.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[B7egvu.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements CWlPQz9u {
        @Override // androidx.datastore.preferences.protobuf.CWlPQz9u
        public boolean aXYSYCVY(Class cls) {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CWlPQz9u
        public YcaGN eszJ2B0a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements CWlPQz9u {
        public CWlPQz9u[] eszJ2B0a;

        public RFQ3AA8(CWlPQz9u... cWlPQz9uArr) {
            this.eszJ2B0a = cWlPQz9uArr;
        }

        @Override // androidx.datastore.preferences.protobuf.CWlPQz9u
        public boolean aXYSYCVY(Class cls) {
            for (CWlPQz9u cWlPQz9u : this.eszJ2B0a) {
                if (cWlPQz9u.aXYSYCVY(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CWlPQz9u
        public YcaGN eszJ2B0a(Class cls) {
            for (CWlPQz9u cWlPQz9u : this.eszJ2B0a) {
                if (cWlPQz9u.aXYSYCVY(cls)) {
                    return cWlPQz9u.eszJ2B0a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public I1KGSb0S() {
        this(eLbhX59K());
    }

    public static boolean aXYSYCVY(YcaGN ycaGN) {
        return AAnYcst.eszJ2B0a[ycaGN.eLbhX59K().ordinal()] != 1;
    }

    public static CWlPQz9u eLbhX59K() {
        return new RFQ3AA8(XR9Xco.eLbhX59K(), zDWsfFRp());
    }

    public static D4KLUvX ivfTYNl(Class cls, YcaGN ycaGN) {
        if (osx7Pl0E(cls)) {
            return ECK8f.ydGaB1bU(cls, ycaGN, VX4rr.aXYSYCVY(), AfGFIA.aXYSYCVY(), FtRxP0tp.f4bPf(), aXYSYCVY(ycaGN) ? O5Z56VT6.aXYSYCVY() : null, QLaNltKD.aXYSYCVY());
        }
        ZQB7k zQB7kEszJ2B0a = VX4rr.eszJ2B0a();
        Gyx10a gyx10aEszJ2B0a = null;
        EY5bX eY5bXEszJ2B0a = AfGFIA.eszJ2B0a();
        BcXKTU bcXKTUD3penA = FtRxP0tp.d3penA();
        if (aXYSYCVY(ycaGN)) {
            gyx10aEszJ2B0a = O5Z56VT6.eszJ2B0a();
        }
        return ECK8f.ydGaB1bU(cls, ycaGN, zQB7kEszJ2B0a, eY5bXEszJ2B0a, bcXKTUD3penA, gyx10aEszJ2B0a, QLaNltKD.eszJ2B0a());
    }

    public static boolean osx7Pl0E(Class cls) {
        return Db8eU7XV.zDWsfFRp || H8UuVVi.class.isAssignableFrom(cls);
    }

    public static CWlPQz9u zDWsfFRp() {
        if (Db8eU7XV.zDWsfFRp) {
            return aXYSYCVY;
        }
        try {
            return (CWlPQz9u) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return aXYSYCVY;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.KpPYc30
    public D4KLUvX eszJ2B0a(Class cls) {
        FtRxP0tp.z3luKc(cls);
        YcaGN ycaGNEszJ2B0a = this.eszJ2B0a.eszJ2B0a(cls);
        if (ycaGNEszJ2B0a.eszJ2B0a()) {
            return osx7Pl0E(cls) ? ZTkvew3.q1ORKN(FtRxP0tp.f4bPf(), O5Z56VT6.aXYSYCVY(), ycaGNEszJ2B0a.aXYSYCVY()) : ZTkvew3.q1ORKN(FtRxP0tp.d3penA(), O5Z56VT6.eszJ2B0a(), ycaGNEszJ2B0a.aXYSYCVY());
        }
        return ivfTYNl(cls, ycaGNEszJ2B0a);
    }

    public I1KGSb0S(CWlPQz9u cWlPQz9u) {
        this.eszJ2B0a = (CWlPQz9u) RkdvoZ.aXYSYCVY(cWlPQz9u, "messageInfoFactory");
    }
}
