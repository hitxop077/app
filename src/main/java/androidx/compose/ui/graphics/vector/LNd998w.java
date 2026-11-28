package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.CuakH3s9;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public static int q1ORKN;
    public static final AAnYcst qLLw0g = new AAnYcst(null);
    public final float aXYSYCVY;
    public final long dUI84;
    public final float eLbhX59K;
    public final String eszJ2B0a;
    public final float ivfTYNl;
    public final int oZ7qYn;
    public final SFMiYa osx7Pl0E;
    public final boolean rjljd6i;
    public final float zDWsfFRp;
    public final int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int eszJ2B0a() {
            int i10;
            synchronized (this) {
                i10 = LNd998w.q1ORKN;
                LNd998w.q1ORKN = i10 + 1;
            }
            return i10;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final float aXYSYCVY;
        public final int dUI84;
        public final float eLbhX59K;
        public final String eszJ2B0a;
        public final float ivfTYNl;
        public final boolean oZ7qYn;
        public final long osx7Pl0E;
        public boolean qLLw0g;
        public final ArrayList rjljd6i;
        public final float zDWsfFRp;
        public C0512MY3jR zPJpxWz;

        public /* synthetic */ MY3jR(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f10, f11, f12, f13, j10, i10, z10);
        }

        public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "";
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i10 & 4) != 0) {
                f11 = 0.0f;
            }
            if ((i10 & 8) != 0) {
                f12 = 0.0f;
            }
            if ((i10 & 16) != 0) {
                f13 = 1.0f;
            }
            if ((i10 & 32) != 0) {
                f14 = 1.0f;
            }
            if ((i10 & 64) != 0) {
                f15 = 0.0f;
            }
            if ((i10 & 128) != 0) {
                f16 = 0.0f;
            }
            if ((i10 & 256) != 0) {
                list = U080F.ivfTYNl();
            }
            float f17 = f16;
            List list2 = list;
            float f18 = f15;
            float f19 = f13;
            return mY3jR.eszJ2B0a(str, f10, f11, f12, f19, f14, f18, f17, list2);
        }

        public final MY3jR dUI84() {
            oZ7qYn();
            rjljd6i().eszJ2B0a().add(ivfTYNl((C0512MY3jR) N1vNRFSd.ivfTYNl(this.rjljd6i)));
            return this;
        }

        public final MY3jR eLbhX59K(List list, int i10, String str, BcXKTU bcXKTU, float f10, BcXKTU bcXKTU2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
            oZ7qYn();
            rjljd6i().eszJ2B0a().add(new O5Z56VT6(str, list, i10, bcXKTU, f10, bcXKTU2, f11, f12, i11, i12, f13, f14, f15, f16, null));
            return this;
        }

        public final MY3jR eszJ2B0a(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list) {
            oZ7qYn();
            N1vNRFSd.osx7Pl0E(this.rjljd6i, new C0512MY3jR(str, f10, f11, f12, f13, f14, f15, f16, list, null, ConstantsKt.MINIMUM_BLOCK_SIZE, null));
            return this;
        }

        public final SFMiYa ivfTYNl(C0512MY3jR c0512MY3jR) {
            return new SFMiYa(c0512MY3jR.eLbhX59K(), c0512MY3jR.osx7Pl0E(), c0512MY3jR.zDWsfFRp(), c0512MY3jR.ivfTYNl(), c0512MY3jR.dUI84(), c0512MY3jR.oZ7qYn(), c0512MY3jR.rjljd6i(), c0512MY3jR.zPJpxWz(), c0512MY3jR.aXYSYCVY(), c0512MY3jR.eszJ2B0a());
        }

        public final void oZ7qYn() {
            if (this.qLLw0g) {
                hery3p.MY3jR.aXYSYCVY("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
        }

        public final LNd998w osx7Pl0E() {
            oZ7qYn();
            while (this.rjljd6i.size() > 1) {
                dUI84();
            }
            LNd998w lNd998w = new LNd998w(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, ivfTYNl(this.zPJpxWz), this.osx7Pl0E, this.dUI84, this.oZ7qYn, 0, ConstantsKt.MINIMUM_BLOCK_SIZE, null);
            this.qLLw0g = true;
            return lNd998w;
        }

        public final C0512MY3jR rjljd6i() {
            return (C0512MY3jR) N1vNRFSd.zDWsfFRp(this.rjljd6i);
        }

        public MY3jR(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = f10;
            this.eLbhX59K = f11;
            this.zDWsfFRp = f12;
            this.ivfTYNl = f13;
            this.osx7Pl0E = j10;
            this.dUI84 = i10;
            this.oZ7qYn = z10;
            ArrayList arrayList = new ArrayList();
            this.rjljd6i = arrayList;
            C0512MY3jR c0512MY3jR = new C0512MY3jR(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
            this.zPJpxWz = c0512MY3jR;
            N1vNRFSd.osx7Pl0E(arrayList, c0512MY3jR);
        }

        /* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0512MY3jR {
            public float aXYSYCVY;
            public float dUI84;
            public float eLbhX59K;
            public String eszJ2B0a;
            public float ivfTYNl;
            public float oZ7qYn;
            public float osx7Pl0E;
            public List rjljd6i;
            public float zDWsfFRp;
            public List zPJpxWz;

            public C0512MY3jR(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2) {
                this.eszJ2B0a = str;
                this.aXYSYCVY = f10;
                this.eLbhX59K = f11;
                this.zDWsfFRp = f12;
                this.ivfTYNl = f13;
                this.osx7Pl0E = f14;
                this.dUI84 = f15;
                this.oZ7qYn = f16;
                this.rjljd6i = list;
                this.zPJpxWz = list2;
            }

            public final List aXYSYCVY() {
                return this.rjljd6i;
            }

            public final float dUI84() {
                return this.ivfTYNl;
            }

            public final String eLbhX59K() {
                return this.eszJ2B0a;
            }

            public final List eszJ2B0a() {
                return this.zPJpxWz;
            }

            public final float ivfTYNl() {
                return this.zDWsfFRp;
            }

            public final float oZ7qYn() {
                return this.osx7Pl0E;
            }

            public final float osx7Pl0E() {
                return this.aXYSYCVY;
            }

            public final float rjljd6i() {
                return this.dUI84;
            }

            public final float zDWsfFRp() {
                return this.eLbhX59K;
            }

            public final float zPJpxWz() {
                return this.oZ7qYn;
            }

            public /* synthetic */ C0512MY3jR(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0.0f : f10, (i10 & 4) != 0 ? 0.0f : f11, (i10 & 8) != 0 ? 0.0f : f12, (i10 & 16) != 0 ? 1.0f : f13, (i10 & 32) != 0 ? 1.0f : f14, (i10 & 64) != 0 ? 0.0f : f15, (i10 & 128) != 0 ? 0.0f : f16, (i10 & 256) != 0 ? U080F.ivfTYNl() : list, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new ArrayList() : list2);
            }
        }

        public /* synthetic */ MY3jR(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str, f10, f11, f12, f13, (i11 & 32) != 0 ? ANa7XE.aXYSYCVY.osx7Pl0E() : j10, (i11 & 64) != 0 ? CuakH3s9.eszJ2B0a.mK94T() : i10, (i11 & 128) != 0 ? false : z10, null);
        }
    }

    public /* synthetic */ LNd998w(String str, float f10, float f11, float f12, float f13, SFMiYa sFMiYa, long j10, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f10, f11, f12, f13, sFMiYa, j10, i10, z10, i11);
    }

    public final String dUI84() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.rjljd6i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, lNd998w.aXYSYCVY) && fxz8mb.GU39Hcg.uTIfLNK0(this.eLbhX59K, lNd998w.eLbhX59K) && this.zDWsfFRp == lNd998w.zDWsfFRp && this.ivfTYNl == lNd998w.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E) && ANa7XE.yxejkub(this.dUI84, lNd998w.dUI84) && CuakH3s9.gA0EO(this.oZ7qYn, lNd998w.oZ7qYn) && this.rjljd6i == lNd998w.rjljd6i;
    }

    public int hashCode() {
        return (((((((((((((((this.eszJ2B0a.hashCode() * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + ANa7XE.n84TFkA9(this.dUI84)) * 31) + CuakH3s9.fk0tr(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i);
    }

    public final float ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final SFMiYa oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final int osx7Pl0E() {
        return this.zPJpxWz;
    }

    public final float q1ORKN() {
        return this.zDWsfFRp;
    }

    public final float qLLw0g() {
        return this.ivfTYNl;
    }

    public final int rjljd6i() {
        return this.oZ7qYn;
    }

    public final float zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final long zPJpxWz() {
        return this.dUI84;
    }

    public LNd998w(String str, float f10, float f11, float f12, float f13, SFMiYa sFMiYa, long j10, int i10, boolean z10, int i11) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = f10;
        this.eLbhX59K = f11;
        this.zDWsfFRp = f12;
        this.ivfTYNl = f13;
        this.osx7Pl0E = sFMiYa;
        this.dUI84 = j10;
        this.oZ7qYn = i10;
        this.rjljd6i = z10;
        this.zPJpxWz = i11;
    }

    public /* synthetic */ LNd998w(String str, float f10, float f11, float f12, float f13, SFMiYa sFMiYa, long j10, int i10, boolean z10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f10, f11, f12, f13, sFMiYa, j10, i10, z10, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? qLLw0g.eszJ2B0a() : i11, null);
    }
}
