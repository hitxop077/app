package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IJQvNt {
    public static final WindowInsets eszJ2B0a = HTDmd.aXYSYCVY.eImdmIyv();
    public static boolean aXYSYCVY = false;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static boolean eszJ2B0a(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }
    }

    public static WindowInsets aXYSYCVY(View view, WindowInsets windowInsets) {
        Object tag = view.getTag(qojn7z.RFQ3AA8.tag_on_apply_window_listener);
        Object tag2 = view.getTag(qojn7z.RFQ3AA8.tag_window_insets_animation_callback);
        final View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = tag instanceof View.OnApplyWindowInsetsListener ? (View.OnApplyWindowInsetsListener) tag : tag2 instanceof View.OnApplyWindowInsetsListener ? (View.OnApplyWindowInsetsListener) tag2 : null;
        final WindowInsets[] windowInsetsArr = {eszJ2B0a};
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.core.view.CuakH3s9
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets2) {
                return IJQvNt.eszJ2B0a(windowInsetsArr, onApplyWindowInsetsListener, view2, windowInsets2);
            }
        });
        view.dispatchApplyWindowInsets(windowInsets);
        Object tag3 = view.getTag(qojn7z.RFQ3AA8.tag_compat_insets_dispatch);
        if (tag3 instanceof View.OnApplyWindowInsetsListener) {
            onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) tag3;
        }
        view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener);
        WindowInsets windowInsets2 = windowInsetsArr[0];
        if (windowInsets2 != null && !windowInsets2.isConsumed() && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                aXYSYCVY(viewGroup.getChildAt(i10), windowInsetsArr[0]);
            }
        }
        WindowInsets windowInsets3 = windowInsetsArr[0];
        return windowInsets3 != null ? windowInsets3 : eszJ2B0a;
    }

    public static boolean eLbhX59K(ViewGroup viewGroup) {
        return MY3jR.eszJ2B0a(viewGroup);
    }

    public static /* synthetic */ WindowInsets eszJ2B0a(WindowInsets[] windowInsetsArr, View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, View view, WindowInsets windowInsets) {
        windowInsetsArr[0] = onApplyWindowInsetsListener != null ? onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets) : view.onApplyWindowInsets(windowInsets);
        return eszJ2B0a;
    }
}
