package plbwg9;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import pswdyn.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements HicDZW {
    public volatile boolean aXYSYCVY;
    public final Set eszJ2B0a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnDrawListener {
        public final /* synthetic */ View njNibPNp;

        /* JADX INFO: renamed from: plbwg9.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC2192MY3jR implements Runnable {
            public final /* synthetic */ ViewTreeObserver.OnDrawListener njNibPNp;

            public RunnableC2192MY3jR(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.njNibPNp = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                Jg4Z0Io9.aXYSYCVY().oZ7qYn();
                GU39Hcg.this.aXYSYCVY = true;
                GU39Hcg.aXYSYCVY(MY3jR.this.njNibPNp, this.njNibPNp);
                GU39Hcg.this.eszJ2B0a.clear();
            }
        }

        public MY3jR(View view) {
            this.njNibPNp = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            wjvz9nzo.Bv3FS.sMxPLer(new RunnableC2192MY3jR(this));
        }
    }

    public static void aXYSYCVY(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }

    @Override // plbwg9.HicDZW
    public void eszJ2B0a(Activity activity) {
        if (!this.aXYSYCVY && this.eszJ2B0a.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new MY3jR(decorView));
        }
    }
}
