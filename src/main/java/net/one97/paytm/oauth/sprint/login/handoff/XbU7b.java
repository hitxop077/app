package net.one97.paytm.oauth.sprint.login.handoff;

import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b {
    public static WeakReference aXYSYCVY;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final int eLbhX59K = 8;

    public final FragmentActivity aXYSYCVY() {
        WeakReference weakReference = aXYSYCVY;
        if (weakReference != null) {
            return (FragmentActivity) weakReference.get();
        }
        return null;
    }

    public final void eszJ2B0a(FragmentActivity host) {
        Intrinsics.checkNotNullParameter(host, "host");
        aXYSYCVY = new WeakReference(host);
    }
}
