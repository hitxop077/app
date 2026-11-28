package De;

import android.app.Application;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public final Application aXYSYCVY;
    public final Context eszJ2B0a;

    public MY3jR(Context context, Application app2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(app2, "app");
        this.eszJ2B0a = context;
        this.aXYSYCVY = app2;
    }

    public final Context aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Application eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
