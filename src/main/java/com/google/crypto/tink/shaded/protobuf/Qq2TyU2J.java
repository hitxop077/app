package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qq2TyU2J implements IJQvNt {
    public static final O0DWnU aXYSYCVY = new MY3jR();
    public final O0DWnU eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements O0DWnU {
        public O0DWnU[] eszJ2B0a;

        public AAnYcst(O0DWnU... o0DWnUArr) {
            this.eszJ2B0a = o0DWnUArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.O0DWnU
        public boolean aXYSYCVY(Class cls) {
            for (O0DWnU o0DWnU : this.eszJ2B0a) {
                if (o0DWnU.aXYSYCVY(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.O0DWnU
        public UvR31Td eszJ2B0a(Class cls) {
            for (O0DWnU o0DWnU : this.eszJ2B0a) {
                if (o0DWnU.aXYSYCVY(cls)) {
                    return o0DWnU.eszJ2B0a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements O0DWnU {
        @Override // com.google.crypto.tink.shaded.protobuf.O0DWnU
        public boolean aXYSYCVY(Class cls) {
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.O0DWnU
        public UvR31Td eszJ2B0a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    public Qq2TyU2J() {
        this(aXYSYCVY());
    }

    public static O0DWnU aXYSYCVY() {
        return new AAnYcst(H8UuVVi.eLbhX59K(), eLbhX59K());
    }

    public static O0DWnU eLbhX59K() {
        try {
            return (O0DWnU) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return aXYSYCVY;
        }
    }

    public static CuakH3s9 ivfTYNl(Class cls, UvR31Td uvR31Td) {
        if (LksRT6.class.isAssignableFrom(cls)) {
            return zDWsfFRp(uvR31Td) ? BgOcqi.sVizei(cls, uvR31Td, ZTkvew3.aXYSYCVY(), ZKBAd.aXYSYCVY(), D4KLUvX.myMyVU(), AXWzg4r.aXYSYCVY(), QChIE25g.aXYSYCVY()) : BgOcqi.sVizei(cls, uvR31Td, ZTkvew3.aXYSYCVY(), ZKBAd.aXYSYCVY(), D4KLUvX.myMyVU(), null, QChIE25g.aXYSYCVY());
        }
        return zDWsfFRp(uvR31Td) ? BgOcqi.sVizei(cls, uvR31Td, ZTkvew3.eszJ2B0a(), ZKBAd.eszJ2B0a(), D4KLUvX.z3luKc(), AXWzg4r.eszJ2B0a(), QChIE25g.eszJ2B0a()) : BgOcqi.sVizei(cls, uvR31Td, ZTkvew3.eszJ2B0a(), ZKBAd.eszJ2B0a(), D4KLUvX.egsKh(), null, QChIE25g.eszJ2B0a());
    }

    public static boolean zDWsfFRp(UvR31Td uvR31Td) {
        return uvR31Td.eLbhX59K() == ZnYtB8l.PROTO2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.IJQvNt
    public CuakH3s9 eszJ2B0a(Class cls) {
        D4KLUvX.ceTXybVl(cls);
        UvR31Td uvR31TdEszJ2B0a = this.eszJ2B0a.eszJ2B0a(cls);
        if (uvR31TdEszJ2B0a.eszJ2B0a()) {
            return LksRT6.class.isAssignableFrom(cls) ? FsJiNjAN.uTIfLNK0(D4KLUvX.myMyVU(), AXWzg4r.aXYSYCVY(), uvR31TdEszJ2B0a.aXYSYCVY()) : FsJiNjAN.uTIfLNK0(D4KLUvX.z3luKc(), AXWzg4r.eszJ2B0a(), uvR31TdEszJ2B0a.aXYSYCVY());
        }
        return ivfTYNl(cls, uvR31TdEszJ2B0a);
    }

    public Qq2TyU2J(O0DWnU o0DWnU) {
        this.eszJ2B0a = (O0DWnU) IMpOqqn.aXYSYCVY(o0DWnU, "messageInfoFactory");
    }
}
