package com.paytm.android.chat.usecase;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public final List aXYSYCVY;
    public final int eLbhX59K;
    public final boolean eszJ2B0a;
    public final int zDWsfFRp;

    public GU39Hcg(boolean z10, List membersInfoList, int i10, int i11) {
        Intrinsics.checkNotNullParameter(membersInfoList, "membersInfoList");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = membersInfoList;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && this.eLbhX59K == gU39Hcg.eLbhX59K && this.zDWsfFRp == gU39Hcg.zDWsfFRp;
    }

    public final List eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "MemberSelectionResult(isAllSelected=" + this.eszJ2B0a + ", membersInfoList=" + this.aXYSYCVY + ", numberOfMembersSelected=" + this.eLbhX59K + ", totalNoOfMembers=" + this.zDWsfFRp + ")";
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
