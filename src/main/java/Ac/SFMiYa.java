package Ac;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa {
    public int aXYSYCVY;
    public final long dUI84;
    public int eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public boolean ivfTYNl;
    public final Runnable oZ7qYn;
    public final Handler osx7Pl0E;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(GU39Hcg gU39Hcg);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Application.ActivityLifecycleCallbacks {
        public MY3jR() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity a10, Bundle bundle) {
            Intrinsics.checkNotNullParameter(a10, "a");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity a10) {
            Intrinsics.checkNotNullParameter(a10, "a");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            SFMiYa.this.eLbhX59K--;
            if (SFMiYa.this.eLbhX59K == 0) {
                SFMiYa.this.osx7Pl0E.postDelayed(SFMiYa.this.oZ7qYn, SFMiYa.this.dUI84);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            SFMiYa.this.eLbhX59K++;
            if (SFMiYa.this.eLbhX59K == 1) {
                if (!SFMiYa.this.zDWsfFRp) {
                    SFMiYa.this.osx7Pl0E.removeCallbacks(SFMiYa.this.oZ7qYn);
                } else {
                    SFMiYa.this.eszJ2B0a.eszJ2B0a(GU39Hcg.ON_RESUME);
                    SFMiYa.this.zDWsfFRp = false;
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity a10, Bundle out) {
            Intrinsics.checkNotNullParameter(a10, "a");
            Intrinsics.checkNotNullParameter(out, "out");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            SFMiYa.this.aXYSYCVY++;
            if (SFMiYa.this.aXYSYCVY == 1 && SFMiYa.this.ivfTYNl) {
                SFMiYa.this.eszJ2B0a.eszJ2B0a(GU39Hcg.ON_START);
                SFMiYa.this.ivfTYNl = false;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            SFMiYa.this.aXYSYCVY--;
            SFMiYa.this.rJCQt16();
        }
    }

    public SFMiYa(Context context, AAnYcst listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = listener;
        this.zDWsfFRp = true;
        this.ivfTYNl = true;
        this.osx7Pl0E = new Handler(Looper.getMainLooper());
        this.dUI84 = 700L;
        this.oZ7qYn = new Runnable() { // from class: Ac.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                SFMiYa.yxejkub(this.njNibPNp);
            }
        };
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        listener.eszJ2B0a(GU39Hcg.ON_CREATE);
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new MY3jR());
    }

    public static final void yxejkub(SFMiYa sFMiYa) {
        sFMiYa.mTWLV();
        sFMiYa.rJCQt16();
    }

    public final void mTWLV() {
        if (this.eLbhX59K == 0) {
            this.zDWsfFRp = true;
            this.eszJ2B0a.eszJ2B0a(GU39Hcg.ON_PAUSE);
        }
    }

    public final void rJCQt16() {
        if (this.aXYSYCVY == 0 && this.zDWsfFRp) {
            this.eszJ2B0a.eszJ2B0a(GU39Hcg.ON_STOP);
            this.ivfTYNl = true;
        }
    }
}
