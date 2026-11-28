package androidx.compose.foundation.text.selection;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface Gyx10a {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
        public static final Gyx10a aXYSYCVY = new Gyx10a() { // from class: androidx.compose.foundation.text.selection.Bv3FS
            @Override // androidx.compose.foundation.text.selection.Gyx10a
            public final Lx1jI eszJ2B0a(XR9Xco xR9Xco) {
                return Gyx10a.MY3jR.oZ7qYn(xR9Xco);
            }
        };
        public static final Gyx10a eLbhX59K = new Gyx10a() { // from class: androidx.compose.foundation.text.selection.VVpVRy
            @Override // androidx.compose.foundation.text.selection.Gyx10a
            public final Lx1jI eszJ2B0a(XR9Xco xR9Xco) {
                return Gyx10a.MY3jR.osx7Pl0E(xR9Xco);
            }
        };
        public static final Gyx10a zDWsfFRp = new Gyx10a() { // from class: androidx.compose.foundation.text.selection.SFMiYa
            @Override // androidx.compose.foundation.text.selection.Gyx10a
            public final Lx1jI eszJ2B0a(XR9Xco xR9Xco) {
                return Gyx10a.MY3jR.zPJpxWz(xR9Xco);
            }
        };
        public static final Gyx10a ivfTYNl = new Gyx10a() { // from class: androidx.compose.foundation.text.selection.U080F
            @Override // androidx.compose.foundation.text.selection.Gyx10a
            public final Lx1jI eszJ2B0a(XR9Xco xR9Xco) {
                return Gyx10a.MY3jR.rjljd6i(xR9Xco);
            }
        };
        public static final Gyx10a osx7Pl0E = new Gyx10a() { // from class: androidx.compose.foundation.text.selection.VI3TfJlk
            @Override // androidx.compose.foundation.text.selection.Gyx10a
            public final Lx1jI eszJ2B0a(XR9Xco xR9Xco) {
                return Gyx10a.MY3jR.dUI84(xR9Xco);
            }
        };

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements RFQ3AA8 {
            public static final AAnYcst eszJ2B0a = new AAnYcst();

            @Override // androidx.compose.foundation.text.selection.RFQ3AA8
            public final long eszJ2B0a(JQAVH jqavh, int i10) {
                return jqavh.qLLw0g().wtGiK9b(i10);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.Gyx10a$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0420MY3jR implements RFQ3AA8 {
            public static final C0420MY3jR eszJ2B0a = new C0420MY3jR();

            @Override // androidx.compose.foundation.text.selection.RFQ3AA8
            public final long eszJ2B0a(JQAVH jqavh, int i10) {
                return androidx.compose.foundation.text.EY5bX.eLbhX59K(jqavh.eLbhX59K(), i10);
            }
        }

        public static final Lx1jI dUI84(XR9Xco xR9Xco) {
            Lx1jI.MY3jR mY3jRELbhX59K;
            Lx1jI.MY3jR mY3jRQ1ORKN;
            Lx1jI.MY3jR mY3jRIvfTYNl;
            Lx1jI.MY3jR mY3jRELbhX59K2;
            Lx1jI lx1jIIvfTYNl = xR9Xco.ivfTYNl();
            if (lx1jIIvfTYNl == null) {
                return zDWsfFRp.eszJ2B0a(xR9Xco);
            }
            if (xR9Xco.eszJ2B0a()) {
                mY3jRELbhX59K = lx1jIIvfTYNl.ivfTYNl();
                mY3jRQ1ORKN = NUIvmoc.q1ORKN(xR9Xco, xR9Xco.oZ7qYn(), mY3jRELbhX59K);
                mY3jRELbhX59K2 = lx1jIIvfTYNl.eLbhX59K();
                mY3jRIvfTYNl = mY3jRQ1ORKN;
            } else {
                mY3jRELbhX59K = lx1jIIvfTYNl.eLbhX59K();
                mY3jRQ1ORKN = NUIvmoc.q1ORKN(xR9Xco, xR9Xco.dUI84(), mY3jRELbhX59K);
                mY3jRIvfTYNl = lx1jIIvfTYNl.ivfTYNl();
                mY3jRELbhX59K2 = mY3jRQ1ORKN;
            }
            if (Intrinsics.areEqual(mY3jRQ1ORKN, mY3jRELbhX59K)) {
                return lx1jIIvfTYNl;
            }
            return NUIvmoc.oZ7qYn(new Lx1jI(mY3jRIvfTYNl, mY3jRELbhX59K2, xR9Xco.zDWsfFRp() == N1vNRFSd.CROSSED || (xR9Xco.zDWsfFRp() == N1vNRFSd.COLLAPSED && mY3jRIvfTYNl.eLbhX59K() > mY3jRELbhX59K2.eLbhX59K())), xR9Xco);
        }

        public static final Lx1jI oZ7qYn(XR9Xco xR9Xco) {
            return new Lx1jI(xR9Xco.oZ7qYn().eszJ2B0a(xR9Xco.oZ7qYn().dUI84()), xR9Xco.dUI84().eszJ2B0a(xR9Xco.dUI84().ivfTYNl()), xR9Xco.zDWsfFRp() == N1vNRFSd.CROSSED);
        }

        public static final Lx1jI osx7Pl0E(XR9Xco xR9Xco) {
            return NUIvmoc.oZ7qYn(aXYSYCVY.eszJ2B0a(xR9Xco), xR9Xco);
        }

        public static final Lx1jI rjljd6i(XR9Xco xR9Xco) {
            return NUIvmoc.ivfTYNl(xR9Xco, C0420MY3jR.eszJ2B0a);
        }

        public static final Lx1jI zPJpxWz(XR9Xco xR9Xco) {
            return NUIvmoc.ivfTYNl(xR9Xco, AAnYcst.eszJ2B0a);
        }

        public final Gyx10a q1ORKN() {
            return aXYSYCVY;
        }

        public final Gyx10a qLLw0g() {
            return osx7Pl0E;
        }

        public final Gyx10a uTIfLNK0() {
            return ivfTYNl;
        }

        public final Gyx10a uYRSwDm() {
            return zDWsfFRp;
        }
    }

    Lx1jI eszJ2B0a(XR9Xco xR9Xco);
}
