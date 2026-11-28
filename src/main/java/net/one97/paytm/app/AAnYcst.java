package net.one97.paytm.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.utils.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst implements Application.ActivityLifecycleCallbacks {
    public CJRJarvisApplication njNibPNp;
    public WeakReference vo5p9AUA;

    public AAnYcst(CJRJarvisApplication cJRJarvisApplication) {
        this.njNibPNp = cJRJarvisApplication;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        UvR31Td.oyaOvpOs(p497q7.SFMiYa.KEY_CRASHLYTICS_ACTIVE_MODULE, activity.getLocalClassName());
        UvR31Td.oyaOvpOs(p497q7.SFMiYa.KEY_CRASHLYTICS_ACTIVE_USER, p497q7.LNd998w.gOqrBax(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity == null || !(activity instanceof AJRMainActivity)) {
            return;
        }
        CJRJarvisApplication.getAppContext().setMainActivityCreated(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        super.onActivityPreCreated(activity, bundle);
        this.njNibPNp.resetLastBGTIme("Activity Created : " + activity.getLocalClassName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity) {
        super.onActivityPreDestroyed(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.vo5p9AUA = new WeakReference(activity);
    }

    public Activity zDWsfFRp() {
        WeakReference weakReference = this.vo5p9AUA;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
