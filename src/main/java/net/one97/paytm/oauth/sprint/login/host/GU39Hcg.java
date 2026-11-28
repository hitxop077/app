package net.one97.paytm.oauth.sprint.login.host;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class GU39Hcg {
    public final Function0 aXYSYCVY;
    public final Function0 eLbhX59K;
    public final FragmentActivity eszJ2B0a;
    public String zDWsfFRp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(FragmentActivity activity) {
        this(activity, null, null, 6, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static final String aXYSYCVY(FragmentActivity fragmentActivity) {
        String strELbhX59K = p497q7.BgOcqi.eLbhX59K(fragmentActivity.getApplicationContext());
        return strELbhX59K == null ? "" : strELbhX59K;
    }

    public final boolean dUI84(boolean z10) {
        String str;
        if (!z10 || (str = this.zDWsfFRp) == null) {
            return false;
        }
        String str2 = (String) this.aXYSYCVY.invoke();
        if (Intrinsics.areEqual(str, str2)) {
            return false;
        }
        this.zDWsfFRp = str2;
        Function0 function0 = this.eLbhX59K;
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    public final boolean eLbhX59K() {
        return false;
    }

    public final void ivfTYNl() {
        this.zDWsfFRp = (String) this.aXYSYCVY.invoke();
    }

    public GU39Hcg(FragmentActivity activity, Function0 languageIdProvider, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(languageIdProvider, "languageIdProvider");
        this.eszJ2B0a = activity;
        this.aXYSYCVY = languageIdProvider;
        this.eLbhX59K = function0;
    }

    public /* synthetic */ GU39Hcg(final FragmentActivity fragmentActivity, Function0 function0, Function0 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i10 & 2) != 0 ? new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GU39Hcg.aXYSYCVY(fragmentActivity);
            }
        } : function0, (i10 & 4) != 0 ? null : function1);
    }

    public final void osx7Pl0E() {
    }

    public final void zDWsfFRp() {
    }
}
