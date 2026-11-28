package p349lb;

import p257ib.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class W7Cnq5 {
    public static final EY5bX eszJ2B0a = new EY5bX("NO_OWNER");
    public static final EY5bX aXYSYCVY = new EY5bX("ALREADY_LOCKED_BY_OWNER");

    public static /* synthetic */ MY3jR aXYSYCVY(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return eszJ2B0a(z10);
    }

    public static final MY3jR eszJ2B0a(boolean z10) {
        return new XbU7b(z10);
    }
}
