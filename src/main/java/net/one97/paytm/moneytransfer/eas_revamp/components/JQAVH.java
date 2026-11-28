package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class JQAVH {
    public final Function1 aXYSYCVY;
    public final Function3 eLbhX59K;
    public final Function3 eszJ2B0a;
    public final Function2 zDWsfFRp;

    public JQAVH(Function3 onMessageChange, Function1 onFocusChanged, Function3 function3, Function2 onSuggestedTagsShown) {
        Intrinsics.checkNotNullParameter(onMessageChange, "onMessageChange");
        Intrinsics.checkNotNullParameter(onFocusChanged, "onFocusChanged");
        Intrinsics.checkNotNullParameter(onSuggestedTagsShown, "onSuggestedTagsShown");
        this.eszJ2B0a = onMessageChange;
        this.aXYSYCVY = onFocusChanged;
        this.eLbhX59K = function3;
        this.zDWsfFRp = onSuggestedTagsShown;
    }

    public final Function1 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Function3 eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, jqavh.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, jqavh.zDWsfFRp);
    }

    public final Function3 eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        Function3 function3 = this.eLbhX59K;
        return ((iHashCode + (function3 == null ? 0 : function3.hashCode())) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "AddMessageCallbacks(onMessageChange=" + this.eszJ2B0a + ", onFocusChanged=" + this.aXYSYCVY + ", onCrossIconClicked=" + this.eLbhX59K + ", onSuggestedTagsShown=" + this.zDWsfFRp + ")";
    }

    public final Function2 zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
