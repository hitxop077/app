package Kb;

import android.app.Activity;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.auth.activity.AJRAuthActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w implements p136ed.MY3jR {
    @Override // p136ed.MY3jR
    public void eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p227hc.LNd998w.mTWLV(activity, true, null);
    }

    @Override // p136ed.MY3jR
    public Map getActivityMap() {
        return MapsKt.mapOf(new Pair(p136ed.MY3jR.EnumC1348MY3jR.AuthActivity, AJRAuthActivity.class), new Pair(p136ed.MY3jR.EnumC1348MY3jR.WebViewActivity, AJREmbedWebView.class));
    }
}
