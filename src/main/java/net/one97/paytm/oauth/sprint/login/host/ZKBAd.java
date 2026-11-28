package net.one97.paytm.oauth.sprint.login.host;

import android.app.Activity;
import com.paytm.sprint.sdk.SprintSafeAreaDelegate;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class ZKBAd implements SprintSafeAreaDelegate {
    public final Function0 eszJ2B0a;

    public ZKBAd(Function0 activityProvider) {
        Intrinsics.checkNotNullParameter(activityProvider, "activityProvider");
        this.eszJ2B0a = activityProvider;
    }

    @Override // com.paytm.sprint.sdk.SprintSafeAreaDelegate
    public int safeAreaBottom() {
        Activity activity = (Activity) this.eszJ2B0a.invoke();
        if (activity == null) {
            return 0;
        }
        return JQAVH.eszJ2B0a.ivfTYNl(activity);
    }

    @Override // com.paytm.sprint.sdk.SprintSafeAreaDelegate
    public int safeAreaTop() {
        Activity activity = (Activity) this.eszJ2B0a.invoke();
        if (activity == null) {
            return 0;
        }
        return JQAVH.eszJ2B0a.rjljd6i(activity);
    }
}
