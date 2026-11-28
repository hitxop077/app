package androidx.navigation.internal;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final Context eszJ2B0a;

    public W7Cnq5(Context context) {
        this.eszJ2B0a = context;
    }

    public final Context aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K(int i10) {
        try {
            Context context = this.eszJ2B0a;
            Intrinsics.checkNotNull(context);
            String resourceName = context.getResources().getResourceName(i10);
            Intrinsics.checkNotNull(resourceName);
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i10);
        }
    }

    public final Object eszJ2B0a() {
        Context context = this.eszJ2B0a;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }
}
