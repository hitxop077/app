package net.one97.paytm.pd.search;

import com.paytm.android.pd.tomobile.entity.VVpVRy;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg {
    public final VVpVRy aXYSYCVY;
    public final boolean eLbhX59K;
    public final ContactDetail eszJ2B0a;
    public final MPCChatSourceTracker ivfTYNl;
    public final boolean osx7Pl0E;
    public final Boolean zDWsfFRp;

    public GU39Hcg(ContactDetail detail, VVpVRy vVpVRy, boolean z10, Boolean bool, MPCChatSourceTracker sourceTracker, boolean z11) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        this.eszJ2B0a = detail;
        this.aXYSYCVY = vVpVRy;
        this.eLbhX59K = z10;
        this.zDWsfFRp = bool;
        this.ivfTYNl = sourceTracker;
        this.osx7Pl0E = z11;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final MPCChatSourceTracker eLbhX59K() {
        return this.ivfTYNl;
    }

    public final ContactDetail eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final Boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "MapperOrVpaDetail(easContactDetail=" + this.eszJ2B0a + ", transferMode=" + this.aXYSYCVY + ", shouldOverrideCustomerIDPriority=" + this.eLbhX59K + ", isEnteredMobileNo=" + this.zDWsfFRp + ", sourceTracker=" + this.ivfTYNl + ", isFromMT=" + this.osx7Pl0E + ")";
    }

    public final VVpVRy zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
