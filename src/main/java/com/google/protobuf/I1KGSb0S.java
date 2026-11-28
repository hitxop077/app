package com.google.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class I1KGSb0S implements FtRxP0tp {
    public static final CWlPQz9u aXYSYCVY = new MY3jR();
    public final CWlPQz9u eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements CWlPQz9u {
        public CWlPQz9u[] eszJ2B0a;

        public AAnYcst(CWlPQz9u... cWlPQz9uArr) {
            this.eszJ2B0a = cWlPQz9uArr;
        }

        @Override // com.google.protobuf.CWlPQz9u
        public boolean aXYSYCVY(Class cls) {
            for (CWlPQz9u cWlPQz9u : this.eszJ2B0a) {
                if (cWlPQz9u.aXYSYCVY(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.CWlPQz9u
        public YcaGN eszJ2B0a(Class cls) {
            for (CWlPQz9u cWlPQz9u : this.eszJ2B0a) {
                if (cWlPQz9u.aXYSYCVY(cls)) {
                    return cWlPQz9u.eszJ2B0a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements CWlPQz9u {
        @Override // com.google.protobuf.CWlPQz9u
        public boolean aXYSYCVY(Class cls) {
            return false;
        }

        @Override // com.google.protobuf.CWlPQz9u
        public YcaGN eszJ2B0a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    public I1KGSb0S() {
        this(aXYSYCVY());
    }

    public static CWlPQz9u aXYSYCVY() {
        return new AAnYcst(XR9Xco.eLbhX59K(), eLbhX59K());
    }

    public static CWlPQz9u eLbhX59K() {
        try {
            return (CWlPQz9u) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return aXYSYCVY;
        }
    }

    public static KpPYc30 ivfTYNl(Class cls, YcaGN ycaGN) {
        if (H8UuVVi.class.isAssignableFrom(cls)) {
            return zDWsfFRp(ycaGN) ? ECK8f.m7KrVcu(cls, ycaGN, VX4rr.aXYSYCVY(), AfGFIA.aXYSYCVY(), PNhZ1c.myMyVU(), O5Z56VT6.aXYSYCVY(), QLaNltKD.aXYSYCVY()) : ECK8f.m7KrVcu(cls, ycaGN, VX4rr.aXYSYCVY(), AfGFIA.aXYSYCVY(), PNhZ1c.myMyVU(), null, QLaNltKD.aXYSYCVY());
        }
        return zDWsfFRp(ycaGN) ? ECK8f.m7KrVcu(cls, ycaGN, VX4rr.eszJ2B0a(), AfGFIA.eszJ2B0a(), PNhZ1c.z3luKc(), O5Z56VT6.eszJ2B0a(), QLaNltKD.eszJ2B0a()) : ECK8f.m7KrVcu(cls, ycaGN, VX4rr.eszJ2B0a(), AfGFIA.eszJ2B0a(), PNhZ1c.egsKh(), null, QLaNltKD.eszJ2B0a());
    }

    public static boolean zDWsfFRp(YcaGN ycaGN) {
        return ycaGN.eLbhX59K() == Db8eU7XV.PROTO2;
    }

    @Override // com.google.protobuf.FtRxP0tp
    public KpPYc30 eszJ2B0a(Class cls) {
        PNhZ1c.ceTXybVl(cls);
        YcaGN ycaGNEszJ2B0a = this.eszJ2B0a.eszJ2B0a(cls);
        if (ycaGNEszJ2B0a.eszJ2B0a()) {
            return H8UuVVi.class.isAssignableFrom(cls) ? ZTkvew3.q1ORKN(PNhZ1c.myMyVU(), O5Z56VT6.aXYSYCVY(), ycaGNEszJ2B0a.aXYSYCVY()) : ZTkvew3.q1ORKN(PNhZ1c.z3luKc(), O5Z56VT6.eszJ2B0a(), ycaGNEszJ2B0a.aXYSYCVY());
        }
        return ivfTYNl(cls, ycaGNEszJ2B0a);
    }

    public I1KGSb0S(CWlPQz9u cWlPQz9u) {
        this.eszJ2B0a = (CWlPQz9u) RkdvoZ.aXYSYCVY(cWlPQz9u, "messageInfoFactory");
    }
}
