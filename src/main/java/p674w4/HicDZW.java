package p674w4;

import com.paytm.android.pd.tobank.states.AAnYcst;
import com.paytm.android.pd.tobank.states.ComposeList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW {
    public final boolean aXYSYCVY;
    public final ComposeList eLbhX59K;
    public final String eszJ2B0a;
    public final ComposeList ivfTYNl;
    public final boolean zDWsfFRp;

    public HicDZW(String name, boolean z10, ComposeList suggestionList, boolean z11, ComposeList placeHolderData) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(suggestionList, "suggestionList");
        Intrinsics.checkNotNullParameter(placeHolderData, "placeHolderData");
        this.eszJ2B0a = name;
        this.aXYSYCVY = z10;
        this.eLbhX59K = suggestionList;
        this.zDWsfFRp = z11;
        this.ivfTYNl = placeHolderData;
    }

    public static /* synthetic */ HicDZW aXYSYCVY(HicDZW hicDZW, String str, boolean z10, ComposeList composeList, boolean z11, ComposeList composeList2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hicDZW.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            z10 = hicDZW.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            composeList = hicDZW.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            z11 = hicDZW.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            composeList2 = hicDZW.ivfTYNl;
        }
        ComposeList composeList3 = composeList2;
        ComposeList composeList4 = composeList;
        return hicDZW.eszJ2B0a(str, z10, composeList4, z11, composeList3);
    }

    public final boolean dUI84() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && this.aXYSYCVY == hicDZW.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, hicDZW.eLbhX59K) && this.zDWsfFRp == hicDZW.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, hicDZW.ivfTYNl);
    }

    public final HicDZW eszJ2B0a(String name, boolean z10, ComposeList suggestionList, boolean z11, ComposeList placeHolderData) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(suggestionList, "suggestionList");
        Intrinsics.checkNotNullParameter(placeHolderData, "placeHolderData");
        return new HicDZW(name, z10, suggestionList, z11, placeHolderData);
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode();
    }

    public final ComposeList ivfTYNl() {
        return this.ivfTYNl;
    }

    public final ComposeList osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "ReminderZeroState(name=" + this.eszJ2B0a + ", isLoading=" + this.aXYSYCVY + ", suggestionList=" + this.eLbhX59K + ", animateZeroStateAfterDeletion=" + this.zDWsfFRp + ", placeHolderData=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ HicDZW(String str, boolean z10, ComposeList composeList, boolean z11, ComposeList composeList2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? AAnYcst.eszJ2B0a(new XbU7b[0]) : composeList, (i10 & 8) != 0 ? true : z11, (i10 & 16) != 0 ? AAnYcst.eszJ2B0a(new String[0]) : composeList2);
    }
}
