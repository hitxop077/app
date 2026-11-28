package net.one97.paytm.oauth.sprint.login.host;

import android.app.Activity;
import android.os.Bundle;
import com.paytm.sprint.sdk.SprintFragment;
import com.paytm.sprint.sdk.SprintModelParcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Qq2TyU2J {
    public static final Qq2TyU2J eszJ2B0a = new Qq2TyU2J();

    public final void eszJ2B0a(Bundle bundle, Activity activity) {
        SprintModelParcelable sprintModelParcelable;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (bundle == null || (sprintModelParcelable = (SprintModelParcelable) bundle.getParcelable(SprintFragment.ARG_MODEL)) == null) {
            return;
        }
        bundle.putParcelable(SprintFragment.ARG_MODEL, SprintModelParcelable.INSTANCE.fromSprintModel(JQAVH.eszJ2B0a.eszJ2B0a(sprintModelParcelable.toSprintModel(), activity)));
    }
}
