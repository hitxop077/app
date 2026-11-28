package G8;

import android.app.Activity;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 implements LksRT6 {
    public final WeakReference aXYSYCVY;
    public final WeakReference eszJ2B0a;

    public W7Cnq5(Activity activity, ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(globalLayoutListener, "globalLayoutListener");
        this.eszJ2B0a = new WeakReference(activity);
        this.aXYSYCVY = new WeakReference(globalLayoutListener);
    }

    @Override // G8.LksRT6
    public void a() {
        Activity activity = (Activity) this.eszJ2B0a.get();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) this.aXYSYCVY.get();
        if (activity != null && onGlobalLayoutListener != null) {
            BgOcqi.eszJ2B0a.aXYSYCVY(activity).getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        this.eszJ2B0a.clear();
        this.aXYSYCVY.clear();
    }
}
