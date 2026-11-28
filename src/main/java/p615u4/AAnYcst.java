package p615u4;

import B3.MY3jR;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p674w4.HicDZW;
import p674w4.LNd998w;
import p674w4.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements MY3jR {
    public final ComposeList aXYSYCVY;
    public final boolean dUI84;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final HicDZW osx7Pl0E;
    public final boolean qLLw0g;
    public final LNd998w rjljd6i;
    public final ComposeList zDWsfFRp;
    public final boolean zPJpxWz;

    public AAnYcst(boolean z10, ComposeList reminders, boolean z11, ComposeList suggestionList, boolean z12, HicDZW reminderZeroState, boolean z13, boolean z14, LNd998w lNd998w, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(reminders, "reminders");
        Intrinsics.checkNotNullParameter(suggestionList, "suggestionList");
        Intrinsics.checkNotNullParameter(reminderZeroState, "reminderZeroState");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = reminders;
        this.eLbhX59K = z11;
        this.zDWsfFRp = suggestionList;
        this.ivfTYNl = z12;
        this.osx7Pl0E = reminderZeroState;
        this.dUI84 = z13;
        this.oZ7qYn = z14;
        this.rjljd6i = lNd998w;
        this.zPJpxWz = z15;
        this.qLLw0g = z16;
    }

    public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, boolean z10, ComposeList composeList, boolean z11, ComposeList composeList2, boolean z12, HicDZW hicDZW, boolean z13, boolean z14, LNd998w lNd998w, boolean z15, boolean z16, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aAnYcst.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            composeList = aAnYcst.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z11 = aAnYcst.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            composeList2 = aAnYcst.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            z12 = aAnYcst.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            hicDZW = aAnYcst.osx7Pl0E;
        }
        if ((i10 & 64) != 0) {
            z13 = aAnYcst.dUI84;
        }
        if ((i10 & 128) != 0) {
            z14 = aAnYcst.oZ7qYn;
        }
        if ((i10 & 256) != 0) {
            lNd998w = aAnYcst.rjljd6i;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z15 = aAnYcst.zPJpxWz;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            z16 = aAnYcst.qLLw0g;
        }
        boolean z17 = z15;
        boolean z18 = z16;
        boolean z19 = z14;
        LNd998w lNd998w2 = lNd998w;
        HicDZW hicDZW2 = hicDZW;
        boolean z20 = z13;
        boolean z21 = z12;
        boolean z22 = z11;
        return aAnYcst.eszJ2B0a(z10, composeList, z22, composeList2, z21, hicDZW2, z20, z19, lNd998w2, z17, z18);
    }

    public final boolean dUI84() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && this.ivfTYNl == aAnYcst.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && this.dUI84 == aAnYcst.dUI84 && this.oZ7qYn == aAnYcst.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && this.zPJpxWz == aAnYcst.zPJpxWz && this.qLLw0g == aAnYcst.qLLw0g;
    }

    public final AAnYcst eszJ2B0a(boolean z10, ComposeList reminders, boolean z11, ComposeList suggestionList, boolean z12, HicDZW reminderZeroState, boolean z13, boolean z14, LNd998w lNd998w, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(reminders, "reminders");
        Intrinsics.checkNotNullParameter(suggestionList, "suggestionList");
        Intrinsics.checkNotNullParameter(reminderZeroState, "reminderZeroState");
        return new AAnYcst(z10, reminders, z11, suggestionList, z12, reminderZeroState, z13, z14, lNd998w, z15, z16);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31;
        LNd998w lNd998w = this.rjljd6i;
        return ((((iHashCode + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + Boolean.hashCode(this.qLLw0g);
    }

    public final HicDZW ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final boolean oZ7qYn() {
        return this.zPJpxWz;
    }

    public final ComposeList osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final ComposeList q1ORKN() {
        return this.zDWsfFRp;
    }

    public final boolean qLLw0g() {
        return this.eszJ2B0a;
    }

    public final boolean rjljd6i() {
        return this.qLLw0g;
    }

    public String toString() {
        return "ReminderScreenState(showZeroState=" + this.eszJ2B0a + ", reminders=" + this.aXYSYCVY + ", remindersLoaded=" + this.eLbhX59K + ", suggestionList=" + this.zDWsfFRp + ", suggestionsLoaded=" + this.ivfTYNl + ", reminderZeroState=" + this.osx7Pl0E + ", showNotificationPermissionBanner=" + this.dUI84 + ", areSuggestedRemindersExpanded=" + this.oZ7qYn + ", newReminder=" + this.rjljd6i + ", showCreateReminderCTA=" + this.zPJpxWz + ", showFloatingCreateReminderCTA=" + this.qLLw0g + ")";
    }

    public final boolean uTIfLNK0() {
        return this.ivfTYNl;
    }

    public final LNd998w zDWsfFRp() {
        return this.rjljd6i;
    }

    public final boolean zPJpxWz() {
        return this.dUI84;
    }

    public /* synthetic */ AAnYcst(boolean z10, ComposeList composeList, boolean z11, ComposeList composeList2, boolean z12, HicDZW hicDZW, boolean z13, boolean z14, LNd998w lNd998w, boolean z15, boolean z16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? com.paytm.android.pd.tobank.states.AAnYcst.eszJ2B0a(new LNd998w[0]) : composeList, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? com.paytm.android.pd.tobank.states.AAnYcst.eszJ2B0a(new XbU7b[0]) : composeList2, (i10 & 16) != 0 ? false : z12, (i10 & 32) != 0 ? new HicDZW(null, false, null, false, null, 31, null) : hicDZW, (i10 & 64) != 0 ? false : z13, (i10 & 128) != 0 ? false : z14, (i10 & 256) != 0 ? null : lNd998w, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z15, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z16);
    }
}
