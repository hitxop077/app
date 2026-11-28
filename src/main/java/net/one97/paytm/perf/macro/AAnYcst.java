package net.one97.paytm.perf.macro;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final String aXYSYCVY = "EXTRA_CONFIG_FROM_MACRO";

    public final void aXYSYCVY(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        CPitRVD.eszJ2B0a.eszJ2B0a(context).eImdmIyv("enable_prepone", z10, true);
        if (z10) {
            Toast.makeText(context, "Enabling Prepone", 0).show();
        } else {
            Toast.makeText(context, "Disabling Prepone", 0).show();
        }
    }

    public final void eszJ2B0a(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!p480pl.MY3jR.rjljd6i() || intent == null) {
            return;
        }
        String str = aXYSYCVY;
        if (intent.hasExtra(str)) {
            eszJ2B0a.aXYSYCVY(context, intent.getBooleanExtra(str, true));
            intent.removeExtra(str);
        }
    }
}
