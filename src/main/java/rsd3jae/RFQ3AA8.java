package rsd3jae;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public final rsd3jae.AAnYcst aXYSYCVY;
    public final View eLbhX59K;
    public final LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements LNd998w {
        public OnBackInvokedCallback eszJ2B0a;

        public AAnYcst() {
        }

        @Override // rsd3jae.RFQ3AA8.LNd998w
        public void aXYSYCVY(rsd3jae.AAnYcst aAnYcst, View view, boolean z10) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.eszJ2B0a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackELbhX59K = eLbhX59K(aAnYcst);
                this.eszJ2B0a = onBackInvokedCallbackELbhX59K;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z10 ? 1000000 : 0, onBackInvokedCallbackELbhX59K);
            }
        }

        public OnBackInvokedCallback eLbhX59K(final rsd3jae.AAnYcst aAnYcst) {
            Objects.requireNonNull(aAnYcst);
            return new OnBackInvokedCallback() { // from class: rsd3jae.N1vNRFSd
                public final void onBackInvoked() {
                    aAnYcst.handleBackInvoked();
                }
            };
        }

        @Override // rsd3jae.RFQ3AA8.LNd998w
        public void eszJ2B0a(View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.eszJ2B0a);
            this.eszJ2B0a = null;
        }

        public boolean zDWsfFRp() {
            return this.eszJ2B0a != null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface LNd998w {
        void aXYSYCVY(rsd3jae.AAnYcst aAnYcst, View view, boolean z10);

        void eszJ2B0a(View view);
    }

    /* JADX INFO: renamed from: rsd3jae.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2224RFQ3AA8 extends AAnYcst {

        /* JADX INFO: renamed from: rsd3jae.RFQ3AA8$RFQ3AA8$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements OnBackAnimationCallback {
            public final /* synthetic */ rsd3jae.AAnYcst eszJ2B0a;

            public MY3jR(rsd3jae.AAnYcst aAnYcst) {
                this.eszJ2B0a = aAnYcst;
            }

            public void onBackCancelled() {
                if (C2224RFQ3AA8.this.zDWsfFRp()) {
                    this.eszJ2B0a.cancelBackProgress();
                }
            }

            public void onBackInvoked() {
                this.eszJ2B0a.handleBackInvoked();
            }

            public void onBackProgressed(BackEvent backEvent) {
                if (C2224RFQ3AA8.this.zDWsfFRp()) {
                    this.eszJ2B0a.updateBackProgress(new androidx.activity.AAnYcst(backEvent));
                }
            }

            public void onBackStarted(BackEvent backEvent) {
                if (C2224RFQ3AA8.this.zDWsfFRp()) {
                    this.eszJ2B0a.startBackProgress(new androidx.activity.AAnYcst(backEvent));
                }
            }
        }

        public C2224RFQ3AA8() {
            super();
        }

        @Override // rsd3jae.RFQ3AA8.AAnYcst
        public OnBackInvokedCallback eLbhX59K(rsd3jae.AAnYcst aAnYcst) {
            return new MY3jR(aAnYcst);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RFQ3AA8(View view) {
        this((rsd3jae.AAnYcst) view, view);
    }

    public static LNd998w eszJ2B0a() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            return new C2224RFQ3AA8();
        }
        if (i10 >= 33) {
            return new AAnYcst();
        }
        return null;
    }

    public boolean aXYSYCVY() {
        return this.eszJ2B0a != null;
    }

    public void eLbhX59K() {
        zDWsfFRp(false);
    }

    public void ivfTYNl() {
        zDWsfFRp(true);
    }

    public void osx7Pl0E() {
        LNd998w lNd998w = this.eszJ2B0a;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(this.eLbhX59K);
        }
    }

    public final void zDWsfFRp(boolean z10) {
        LNd998w lNd998w = this.eszJ2B0a;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY(this.aXYSYCVY, this.eLbhX59K, z10);
        }
    }

    public RFQ3AA8(rsd3jae.AAnYcst aAnYcst, View view) {
        this.eszJ2B0a = eszJ2B0a();
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = view;
    }
}
