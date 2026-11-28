package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class YcaGN {
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends RFQ3AA8 {
        public final View eszJ2B0a;

        public MY3jR(View view) {
            this.eszJ2B0a = view;
        }

        @Override // androidx.core.view.YcaGN.RFQ3AA8
        public void aXYSYCVY() {
            final View viewFindViewById = this.eszJ2B0a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.eszJ2B0a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: androidx.core.view.QLaNltKD
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }

        @Override // androidx.core.view.YcaGN.RFQ3AA8
        public void eszJ2B0a() {
            View view = this.eszJ2B0a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.eszJ2B0a.getWindowToken(), 0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public abstract void aXYSYCVY();

        public abstract void eszJ2B0a();
    }

    public YcaGN(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.eszJ2B0a = new AAnYcst(view);
        } else {
            this.eszJ2B0a = new MY3jR(view);
        }
    }

    public void aXYSYCVY() {
        this.eszJ2B0a.aXYSYCVY();
    }

    public void eszJ2B0a() {
        this.eszJ2B0a.eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends MY3jR {
        public View aXYSYCVY;
        public WindowInsetsController eLbhX59K;

        public AAnYcst(View view) {
            super(view);
            this.aXYSYCVY = view;
        }

        @Override // androidx.core.view.YcaGN.MY3jR, androidx.core.view.YcaGN.RFQ3AA8
        public void aXYSYCVY() {
            View view = this.aXYSYCVY;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.eLbhX59K;
            if (windowInsetsController == null) {
                View view2 = this.aXYSYCVY;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.aXYSYCVY();
        }

        @Override // androidx.core.view.YcaGN.MY3jR, androidx.core.view.YcaGN.RFQ3AA8
        public void eszJ2B0a() {
            View view;
            WindowInsetsController windowInsetsController = this.eLbhX59K;
            if (windowInsetsController == null) {
                View view2 = this.aXYSYCVY;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.eszJ2B0a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.ZQB7k
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i10) {
                    atomicBoolean.set((i10 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.aXYSYCVY) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.aXYSYCVY.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        public AAnYcst(WindowInsetsController windowInsetsController) {
            super(null);
            this.eLbhX59K = windowInsetsController;
        }
    }

    public YcaGN(WindowInsetsController windowInsetsController) {
        this.eszJ2B0a = new AAnYcst(windowInsetsController);
    }
}
