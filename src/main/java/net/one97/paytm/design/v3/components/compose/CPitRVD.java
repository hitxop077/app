package net.one97.paytm.design.v3.components.compose;

import androidx.compose.ui.graphics.ANa7XE;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class CPitRVD {
    public final fxz8mb.Jg4Z0Io9 aXYSYCVY;
    public final int eLbhX59K;
    public final float eszJ2B0a;
    public final fxz8mb.GU39Hcg ivfTYNl;
    public final ANa7XE zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final CPitRVD dUI84 = new CPitRVD(0.0f, null, 0, null, null, 31, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CPitRVD eszJ2B0a() {
            return CPitRVD.dUI84;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ CPitRVD(float f10, fxz8mb.Jg4Z0Io9 jg4Z0Io9, int i10, ANa7XE aNa7XE, fxz8mb.GU39Hcg gU39Hcg, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, jg4Z0Io9, i10, aNa7XE, gU39Hcg);
    }

    public final float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final fxz8mb.Jg4Z0Io9 eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CPitRVD)) {
            return false;
        }
        CPitRVD cPitRVD = (CPitRVD) obj;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, cPitRVD.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, cPitRVD.aXYSYCVY) && this.eLbhX59K == cPitRVD.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, cPitRVD.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, cPitRVD.ivfTYNl);
    }

    public int hashCode() {
        int iUYRSwDm = fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a) * 31;
        fxz8mb.Jg4Z0Io9 jg4Z0Io9 = this.aXYSYCVY;
        int iRjljd6i = (((iUYRSwDm + (jg4Z0Io9 == null ? 0 : fxz8mb.Jg4Z0Io9.rjljd6i(jg4Z0Io9.qLLw0g()))) * 31) + Integer.hashCode(this.eLbhX59K)) * 31;
        ANa7XE aNa7XE = this.zDWsfFRp;
        int iN84TFkA9 = (iRjljd6i + (aNa7XE == null ? 0 : ANa7XE.n84TFkA9(aNa7XE.sMxPLer()))) * 31;
        fxz8mb.GU39Hcg gU39Hcg = this.ivfTYNl;
        return iN84TFkA9 + (gU39Hcg != null ? fxz8mb.GU39Hcg.uYRSwDm(gU39Hcg.rJCQt16()) : 0);
    }

    public final ANa7XE ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final fxz8mb.GU39Hcg osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "SearchStyleV3(cornerRadius=" + fxz8mb.GU39Hcg.yxejkub(this.eszJ2B0a) + ", fontSize=" + this.aXYSYCVY + ", inputCharLimit=" + this.eLbhX59K + ", strokeColor=" + this.zDWsfFRp + ", strokeWidth=" + this.ivfTYNl + ")";
    }

    public final int zDWsfFRp() {
        return this.eLbhX59K;
    }

    public CPitRVD(float f10, fxz8mb.Jg4Z0Io9 jg4Z0Io9, int i10, ANa7XE aNa7XE, fxz8mb.GU39Hcg gU39Hcg) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = jg4Z0Io9;
        this.eLbhX59K = i10;
        this.zDWsfFRp = aNa7XE;
        this.ivfTYNl = gU39Hcg;
    }

    public /* synthetic */ CPitRVD(float f10, fxz8mb.Jg4Z0Io9 jg4Z0Io9, int i10, ANa7XE aNa7XE, fxz8mb.GU39Hcg gU39Hcg, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? fxz8mb.GU39Hcg.qLLw0g(64) : f10, (i11 & 2) != 0 ? null : jg4Z0Io9, (i11 & 4) != 0 ? 100 : i10, (i11 & 8) != 0 ? null : aNa7XE, (i11 & 16) != 0 ? null : gU39Hcg, null);
    }
}
