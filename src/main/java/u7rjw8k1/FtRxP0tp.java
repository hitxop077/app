package u7rjw8k1;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FtRxP0tp {
    public final boolean aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public Object q1ORKN;
    public KClass qLLw0g;
    public final int rjljd6i;
    public final boolean zDWsfFRp;
    public String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public boolean aXYSYCVY;
        public boolean dUI84;
        public boolean eszJ2B0a;
        public KClass ivfTYNl;
        public boolean oZ7qYn;
        public Object osx7Pl0E;
        public String zDWsfFRp;
        public int eLbhX59K = -1;
        public int rjljd6i = -1;
        public int zPJpxWz = -1;
        public int qLLw0g = -1;
        public int q1ORKN = -1;

        public static /* synthetic */ MY3jR qLLw0g(MY3jR mY3jR, int i10, boolean z10, boolean z11, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            return mY3jR.dUI84(i10, z10, z11);
        }

        public final MY3jR aXYSYCVY(int i10) {
            this.rjljd6i = i10;
            return this;
        }

        public final MY3jR dUI84(int i10, boolean z10, boolean z11) {
            this.eLbhX59K = i10;
            this.zDWsfFRp = null;
            this.dUI84 = z10;
            this.oZ7qYn = z11;
            return this;
        }

        public final MY3jR eLbhX59K(int i10) {
            this.zPJpxWz = i10;
            return this;
        }

        public final FtRxP0tp eszJ2B0a() {
            String str = this.zDWsfFRp;
            if (str != null) {
                return new FtRxP0tp(this.eszJ2B0a, this.aXYSYCVY, str, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN);
            }
            KClass kClass = this.ivfTYNl;
            if (kClass != null) {
                return new FtRxP0tp(this.eszJ2B0a, this.aXYSYCVY, kClass, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN);
            }
            Object obj = this.osx7Pl0E;
            if (obj == null) {
                return new FtRxP0tp(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN);
            }
            boolean z10 = this.eszJ2B0a;
            boolean z11 = this.aXYSYCVY;
            Intrinsics.checkNotNull(obj);
            return new FtRxP0tp(z10, z11, obj, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN);
        }

        public final MY3jR ivfTYNl(int i10) {
            this.qLLw0g = i10;
            return this;
        }

        public final MY3jR oZ7qYn(Object route, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(route, "route");
            this.osx7Pl0E = route;
            dUI84(arrjw.LNd998w.eLbhX59K(p739yb.Gyx10a.eszJ2B0a(Reflection.getOrCreateKotlinClass(route.getClass()))), z10, z11);
            return this;
        }

        public final MY3jR osx7Pl0E(int i10) {
            this.q1ORKN = i10;
            return this;
        }

        public final MY3jR q1ORKN(boolean z10) {
            this.aXYSYCVY = z10;
            return this;
        }

        public final MY3jR rjljd6i(String str, boolean z10, boolean z11) {
            this.zDWsfFRp = str;
            this.eLbhX59K = -1;
            this.dUI84 = z10;
            this.oZ7qYn = z11;
            return this;
        }

        public final MY3jR zDWsfFRp(boolean z10) {
            this.eszJ2B0a = z10;
            return this;
        }

        public final MY3jR zPJpxWz(KClass route, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(route, "route");
            this.ivfTYNl = route;
            this.eLbhX59K = -1;
            this.dUI84 = z10;
            this.oZ7qYn = z11;
            return this;
        }
    }

    public FtRxP0tp(boolean z10, boolean z11, int i10, boolean z12, boolean z13, int i11, int i12, int i13, int i14) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = i10;
        this.zDWsfFRp = z12;
        this.ivfTYNl = z13;
        this.osx7Pl0E = i11;
        this.dUI84 = i12;
        this.oZ7qYn = i13;
        this.rjljd6i = i14;
    }

    public final int aXYSYCVY() {
        return this.dUI84;
    }

    public final KClass dUI84() {
        return this.qLLw0g;
    }

    public final int eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof FtRxP0tp)) {
            FtRxP0tp ftRxP0tp = (FtRxP0tp) obj;
            if (this.eszJ2B0a == ftRxP0tp.eszJ2B0a && this.aXYSYCVY == ftRxP0tp.aXYSYCVY && this.eLbhX59K == ftRxP0tp.eLbhX59K && Intrinsics.areEqual(this.zPJpxWz, ftRxP0tp.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, ftRxP0tp.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, ftRxP0tp.q1ORKN) && this.zDWsfFRp == ftRxP0tp.zDWsfFRp && this.ivfTYNl == ftRxP0tp.ivfTYNl && this.osx7Pl0E == ftRxP0tp.osx7Pl0E && this.dUI84 == ftRxP0tp.dUI84 && this.oZ7qYn == ftRxP0tp.oZ7qYn && this.rjljd6i == ftRxP0tp.rjljd6i) {
                return true;
            }
        }
        return false;
    }

    public final int eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        int i10 = (((((zPJpxWz() ? 1 : 0) * 31) + (q1ORKN() ? 1 : 0)) * 31) + this.eLbhX59K) * 31;
        String str = this.zPJpxWz;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        KClass kClass = this.qLLw0g;
        int iHashCode2 = (iHashCode + (kClass != null ? kClass.hashCode() : 0)) * 31;
        Object obj = this.q1ORKN;
        return ((((((((((((iHashCode2 + (obj != null ? obj.hashCode() : 0)) * 31) + (rjljd6i() ? 1 : 0)) * 31) + (qLLw0g() ? 1 : 0)) * 31) + this.osx7Pl0E) * 31) + this.dUI84) * 31) + this.oZ7qYn) * 31) + this.rjljd6i;
    }

    public final int ivfTYNl() {
        return this.eLbhX59K;
    }

    public final Object oZ7qYn() {
        return this.q1ORKN;
    }

    public final String osx7Pl0E() {
        return this.zPJpxWz;
    }

    public final boolean q1ORKN() {
        return this.aXYSYCVY;
    }

    public final boolean qLLw0g() {
        return this.ivfTYNl;
    }

    public final boolean rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(FtRxP0tp.class.getSimpleName());
        sb2.append("(");
        if (this.eszJ2B0a) {
            sb2.append("launchSingleTop ");
        }
        if (this.aXYSYCVY) {
            sb2.append("restoreState ");
        }
        String str = this.zPJpxWz;
        if ((str != null || this.eLbhX59K != -1) && str != null) {
            sb2.append("popUpTo(");
            String str2 = this.zPJpxWz;
            if (str2 != null) {
                sb2.append(str2);
            } else {
                KClass kClass = this.qLLw0g;
                if (kClass != null) {
                    sb2.append(kClass);
                } else {
                    Object obj = this.q1ORKN;
                    if (obj != null) {
                        sb2.append(obj);
                    } else {
                        sb2.append("0x");
                        sb2.append(Integer.toHexString(this.eLbhX59K));
                    }
                }
            }
            if (this.zDWsfFRp) {
                sb2.append(" inclusive");
            }
            if (this.ivfTYNl) {
                sb2.append(" saveState");
            }
            sb2.append(")");
        }
        if (this.osx7Pl0E != -1 || this.dUI84 != -1 || this.oZ7qYn != -1 || this.rjljd6i != -1) {
            sb2.append("anim(enterAnim=0x");
            sb2.append(Integer.toHexString(this.osx7Pl0E));
            sb2.append(" exitAnim=0x");
            sb2.append(Integer.toHexString(this.dUI84));
            sb2.append(" popEnterAnim=0x");
            sb2.append(Integer.toHexString(this.oZ7qYn));
            sb2.append(" popExitAnim=0x");
            sb2.append(Integer.toHexString(this.rjljd6i));
            sb2.append(")");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final int zDWsfFRp() {
        return this.rjljd6i;
    }

    public final boolean zPJpxWz() {
        return this.eszJ2B0a;
    }

    public FtRxP0tp(boolean z10, boolean z11, String str, boolean z12, boolean z13, int i10, int i11, int i12, int i13) {
        this(z10, z11, B7egvu.fdmP9GD.eLbhX59K(str).hashCode(), z12, z13, i10, i11, i12, i13);
        this.zPJpxWz = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FtRxP0tp(boolean z10, boolean z11, KClass kClass, boolean z12, boolean z13, int i10, int i11, int i12, int i13) {
        this(z10, z11, arrjw.LNd998w.eLbhX59K(p739yb.Gyx10a.eszJ2B0a(kClass)), z12, z13, i10, i11, i12, i13);
        Intrinsics.checkNotNull(kClass);
        this.qLLw0g = kClass;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FtRxP0tp(boolean z10, boolean z11, Object popUpToRouteObject, boolean z12, boolean z13, int i10, int i11, int i12, int i13) {
        this(z10, z11, arrjw.LNd998w.eLbhX59K(p739yb.Gyx10a.eszJ2B0a(Reflection.getOrCreateKotlinClass(popUpToRouteObject.getClass()))), z12, z13, i10, i11, i12, i13);
        Intrinsics.checkNotNullParameter(popUpToRouteObject, "popUpToRouteObject");
        this.q1ORKN = popUpToRouteObject;
    }
}
