package p399n;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import f5zilcb.VVpVRy;
import java.lang.ref.WeakReference;
import p459p.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 {
    public static WeakReference eszJ2B0a;

    public static synchronized W7Cnq5 aXYSYCVY(Context context) {
        VVpVRy.uTIfLNK0(context);
        WeakReference weakReference = eszJ2B0a;
        W7Cnq5 w7Cnq5 = weakReference == null ? null : (W7Cnq5) weakReference.get();
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        JmXmcSi jmXmcSi = new JmXmcSi(context.getApplicationContext());
        eszJ2B0a = new WeakReference(jmXmcSi);
        return jmXmcSi;
    }

    public abstract Task eLbhX59K(MY3jR mY3jR);

    public abstract Task eszJ2B0a(MY3jR mY3jR);
}
