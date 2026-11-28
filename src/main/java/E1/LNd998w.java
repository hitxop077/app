package E1;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes8.dex */
public class LNd998w implements Application.ActivityLifecycleCallbacks {
    public MY3jR gmzPK;
    public boolean njNibPNp;
    public boolean vo5p9AUA;

    public interface MY3jR {
        void a(boolean z10);
    }

    public final boolean dUI84() {
        return oZ7qYn().importance == 100 || qLLw0g();
    }

    public void ivfTYNl(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    public ActivityManager.RunningAppProcessInfo oZ7qYn() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        osx7Pl0E(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        osx7Pl0E(dUI84());
    }

    public final void osx7Pl0E(boolean z10) {
        if (this.vo5p9AUA != z10) {
            this.vo5p9AUA = z10;
            if (this.njNibPNp) {
                rjljd6i(z10);
                MY3jR mY3jR = this.gmzPK;
                if (mY3jR != null) {
                    mY3jR.a(z10);
                }
            }
        }
    }

    public void q1ORKN() {
        this.njNibPNp = true;
        boolean zDUI84 = dUI84();
        this.vo5p9AUA = zDUI84;
        rjljd6i(zDUI84);
    }

    public boolean qLLw0g() {
        return false;
    }

    public void uTIfLNK0() {
        this.njNibPNp = false;
        this.gmzPK = null;
    }

    public void zDWsfFRp(MY3jR mY3jR) {
        this.gmzPK = mY3jR;
    }

    public boolean zPJpxWz() {
        return this.vo5p9AUA;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    public void rjljd6i(boolean z10) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
