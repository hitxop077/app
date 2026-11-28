package G8;

import android.app.Activity;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IJQvNt {
    public static final IJQvNt eszJ2B0a = new IJQvNt();

    public static final void aXYSYCVY(p497q7.JmXmcSi jmXmcSi, Activity activity, IGWlX iGWlX, View view) {
        jmXmcSi.cancel();
        if (p497q7.Lx1jI.eGN7m5(activity)) {
            RkdvoZ.eszJ2B0a(activity.getApplicationContext()).aXYSYCVY(iGWlX);
        } else {
            eszJ2B0a.eszJ2B0a(iGWlX, activity);
        }
    }

    public final void eszJ2B0a(final IGWlX request, final Activity activity) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            return;
        }
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(activity);
        jmXmcSi.setTitle(activity.getResources().getString(YcaGN.no_connection));
        jmXmcSi.zDWsfFRp(activity.getResources().getString(YcaGN.no_internet));
        jmXmcSi.eLbhX59K(-3, activity.getResources().getString(YcaGN.network_retry_yes), new View.OnClickListener() { // from class: G8.CuakH3s9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IJQvNt.aXYSYCVY(jmXmcSi, activity, request, view);
            }
        });
        jmXmcSi.show();
    }
}
