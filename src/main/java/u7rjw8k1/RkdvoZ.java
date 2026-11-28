package u7rjw8k1;

import android.content.Context;
import android.os.Bundle;
import androidx.navigation.NavControllerViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ {
    public final androidx.navigation.internal.XbU7b eszJ2B0a;

    public RkdvoZ(LksRT6 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.eszJ2B0a = new androidx.navigation.internal.XbU7b(entry, entry.zDWsfFRp().eImdmIyv());
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public final Bundle eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public final Bundle ivfTYNl(Bundle args, androidx.navigation.internal.W7Cnq5 context) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Context contextAXYSYCVY = context.aXYSYCVY();
        args.setClassLoader(contextAXYSYCVY != null ? contextAXYSYCVY.getClassLoader() : null);
        return args;
    }

    public final Bundle osx7Pl0E() {
        return this.eszJ2B0a.ivfTYNl();
    }

    public final LksRT6 zDWsfFRp(androidx.navigation.internal.W7Cnq5 context, B7egvu destination, androidx.lifecycle.VI3TfJlk.AAnYcst hostLifecycleState, NavControllerViewModel navControllerViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(hostLifecycleState, "hostLifecycleState");
        Bundle bundleEszJ2B0a = eszJ2B0a();
        return this.eszJ2B0a.zDWsfFRp(context, destination, bundleEszJ2B0a != null ? ivfTYNl(bundleEszJ2B0a, context) : null, hostLifecycleState, navControllerViewModel);
    }

    public RkdvoZ(Bundle state) {
        Intrinsics.checkNotNullParameter(state, "state");
        state.setClassLoader(RkdvoZ.class.getClassLoader());
        this.eszJ2B0a = new androidx.navigation.internal.XbU7b(state);
    }
}
