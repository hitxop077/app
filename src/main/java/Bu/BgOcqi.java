package Bu;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.common.helper.Logger;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.Fo9J;
import p021ai.protectt.app.security.main.O3Ed;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class BgOcqi implements Application.ActivityLifecycleCallbacks {
    public final List gmzPK;
    public final Fo9J njNibPNp;
    public final O3Ed vo5p9AUA;

    public BgOcqi(Fo9J getCurrentActivity, O3Ed setCurrentActivity, List addRunningActivity) {
        Intrinsics.checkNotNullParameter(getCurrentActivity, "getCurrentActivity");
        Intrinsics.checkNotNullParameter(setCurrentActivity, "setCurrentActivity");
        Intrinsics.checkNotNullParameter(addRunningActivity, "addRunningActivity");
        this.njNibPNp = getCurrentActivity;
        this.vo5p9AUA = setCurrentActivity;
        this.gmzPK = addRunningActivity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        if (logger.getExcludeActivity().length() <= 0 || !StringsKt.contains$default((CharSequence) activity.toString(), (CharSequence) logger.getExcludeActivity(), false, 2, (Object) null)) {
            this.vo5p9AUA.getClass();
            AppProtecttInteractor.INSTANCE.setCurrentActivity(activity);
            Unit unit = Unit.INSTANCE;
        } else {
            LogUtil.error$default(LogUtil.INSTANCE, "ActivityCallback", logger.getExcludeActivity(), null, 4, null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        Object obj = null;
        if (logger.getExcludeActivity().length() > 0 && StringsKt.contains$default((CharSequence) activity.toString(), (CharSequence) logger.getExcludeActivity(), false, 2, (Object) null)) {
            LogUtil.error$default(LogUtil.INSTANCE, "ActivityCallback", logger.getExcludeActivity(), null, 4, null);
            return;
        }
        this.njNibPNp.getClass();
        if (Intrinsics.areEqual(AppProtecttInteractor.INSTANCE.getCurrentActivity(), activity)) {
            List list = this.gmzPK;
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                Object objPrevious = listIterator.previous();
                Activity activity2 = (Activity) objPrevious;
                if (!Intrinsics.areEqual(activity2, activity) && !activity2.isFinishing() && !activity2.isDestroyed()) {
                    obj = objPrevious;
                    break;
                }
            }
            this.vo5p9AUA.getClass();
            AppProtecttInteractor.INSTANCE.setCurrentActivity((Activity) obj);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
