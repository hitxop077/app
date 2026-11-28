package com.paytm.android.chat.viewmodels;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public final int aXYSYCVY;
    public final List eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final double zDWsfFRp;

    public GU39Hcg(boolean z10, int i10, List splitList, double d10) {
        Intrinsics.checkNotNullParameter(splitList, "splitList");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = splitList;
        this.zDWsfFRp = d10;
        this.ivfTYNl = !(d10 == 0.0d);
    }

    public final double aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final List eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && this.aXYSYCVY == gU39Hcg.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K) && Double.compare(this.zDWsfFRp, gU39Hcg.zDWsfFRp) == 0;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + Double.hashCode(this.zDWsfFRp);
    }

    public final boolean ivfTYNl() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "SplitResult(switchToManualMode=" + this.eszJ2B0a + ", editedMemberCount=" + this.aXYSYCVY + ", splitList=" + this.eLbhX59K + ", remainingAmount=" + this.zDWsfFRp + ")";
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ GU39Hcg(boolean z10, int i10, List list, double d10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? 0 : i10, list, d10);
    }
}
