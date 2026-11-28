package p021ai.protectt.app.security.main;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.common.helper.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class V8oir implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        if (logger.getExcludeActivity().length() > 0 && StringsKt.contains$default((CharSequence) activity.toString(), (CharSequence) logger.getExcludeActivity(), false, 2, (Object) null)) {
            LogUtil.error$default(LogUtil.INSTANCE, "ActivityCallback", logger.getExcludeActivity(), null, 4, null);
            return;
        }
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        companion.setCurrentActivity(activity);
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Intrinsics.checkNotNullParameter(applicationContext, "<set-?>");
        N5ObrQe.lDX89 = applicationContext;
        try {
            N5ObrQe n5ObrQe = N5ObrQe.vfj4A;
            if (n5ObrQe != null) {
                Intrinsics.checkNotNull(n5ObrQe);
                n5ObrQe.ihueSqAL(activity);
            }
            if (companion.getAddRunningActivity().contains(activity)) {
                return;
            }
            companion.getAddRunningActivity().add(activity);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtectt", e10.toString(), e10);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        Activity activity2 = null;
        if (logger.getExcludeActivity().length() > 0 && StringsKt.contains$default((CharSequence) activity.toString(), (CharSequence) logger.getExcludeActivity(), false, 2, (Object) null)) {
            LogUtil.error$default(LogUtil.INSTANCE, "ActivityCallback", logger.getExcludeActivity(), null, 4, null);
            return;
        }
        try {
            N5ObrQe n5ObrQe = N5ObrQe.vfj4A;
            if (n5ObrQe != null) {
                Intrinsics.checkNotNull(n5ObrQe);
                n5ObrQe.zhrt(activity);
            }
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            if (companion.getAddRunningActivity().contains(activity)) {
                companion.getAddRunningActivity().remove(activity);
            }
            if (Intrinsics.areEqual(companion.getCurrentActivity(), activity)) {
                List<Activity> addRunningActivity = companion.getAddRunningActivity();
                ListIterator<Activity> listIterator = addRunningActivity.listIterator(addRunningActivity.size());
                while (listIterator.hasPrevious()) {
                    Activity activityPrevious = listIterator.previous();
                    Activity activity3 = activityPrevious;
                    if (!Intrinsics.areEqual(activity3, activity) && !activity3.isFinishing() && !activity3.isDestroyed()) {
                        activity2 = activityPrevious;
                        break;
                    }
                }
                AppProtecttInteractor.INSTANCE.setCurrentActivity(activity2);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtectt", e10.toString(), e10);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        if (logger.getExcludeActivity().length() > 0 && StringsKt.contains$default((CharSequence) activity.toString(), (CharSequence) logger.getExcludeActivity(), false, 2, (Object) null)) {
            LogUtil.error$default(LogUtil.INSTANCE, "ActivityCallback", logger.getExcludeActivity(), null, 4, null);
            return;
        }
        try {
            N5ObrQe n5ObrQe = N5ObrQe.vfj4A;
            if (n5ObrQe != null) {
                Intrinsics.checkNotNull(n5ObrQe);
                n5ObrQe.yDLVZ(activity);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtectt", e10.toString(), e10);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        if (logger.getExcludeActivity().length() > 0 && StringsKt.contains$default((CharSequence) activity.toString(), (CharSequence) logger.getExcludeActivity(), false, 2, (Object) null)) {
            LogUtil.error$default(LogUtil.INSTANCE, "ActivityCallback", logger.getExcludeActivity(), null, 4, null);
            return;
        }
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        companion.setCurrentActivity(activity);
        try {
            N5ObrQe n5ObrQe = N5ObrQe.vfj4A;
            if (n5ObrQe != null) {
                Intrinsics.checkNotNull(n5ObrQe);
                n5ObrQe.jy5Wq(activity);
            }
            if (companion.getAddRunningActivity().contains(activity)) {
                return;
            }
            companion.getAddRunningActivity().add(activity);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtectt", e10.toString(), e10);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        if (logger.getExcludeActivity().length() > 0 && StringsKt.contains$default((CharSequence) activity.toString(), (CharSequence) logger.getExcludeActivity(), false, 2, (Object) null)) {
            LogUtil.error$default(LogUtil.INSTANCE, "ActivityCallback", logger.getExcludeActivity(), null, 4, null);
            return;
        }
        try {
            N5ObrQe n5ObrQe = N5ObrQe.vfj4A;
            if (n5ObrQe != null) {
                Intrinsics.checkNotNull(n5ObrQe);
                n5ObrQe.xqdx76rP(activity);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppProtectt", e10.toString(), e10);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
