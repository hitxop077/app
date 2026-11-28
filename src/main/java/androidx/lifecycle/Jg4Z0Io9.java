package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 {
    public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends HicDZW {
        @Override // androidx.lifecycle.HicDZW, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            CWlPQz9u.INSTANCE.eLbhX59K(activity);
        }
    }

    public static final void eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aXYSYCVY.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new MY3jR());
    }
}
