package net.one97.paytm.app.init;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI {
    public final String aXYSYCVY;
    public int eLbhX59K;
    public final CJRJarvisApplication eszJ2B0a;

    public Lx1jI(CJRJarvisApplication app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        this.eszJ2B0a = app2;
        this.aXYSYCVY = "LAUNCH_KEYS";
        this.eLbhX59K = 100;
    }

    public final void aXYSYCVY() {
        if (this.eszJ2B0a.getIsBackgroundLaunch()) {
            this.eszJ2B0a.handleAppLaunchInBackground();
        } else {
            this.eszJ2B0a.cancelFirebaseTracesBeyondLimit();
        }
    }

    public final void eszJ2B0a() {
        List<ActivityManager.AppTask> list;
        Object systemService = this.eszJ2B0a.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
        StringBuilder sb2 = new StringBuilder();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        List<ActivityManager.RunningAppProcessInfo> list2 = runningAppProcesses;
        if (list2 != null && !list2.isEmpty()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(0);
            sb2.append("SDK_VERSION=" + Build.VERSION.SDK_INT + "_IMPORTANCE=" + runningAppProcessInfo.importance + "_");
            this.eLbhX59K = runningAppProcessInfo.importance;
        }
        if (this.eLbhX59K != 100 || (list = appTasks) == null || list.isEmpty()) {
            return;
        }
        try {
            ActivityManager.RecentTaskInfo taskInfo = appTasks.get(0).getTaskInfo();
            if (taskInfo != null) {
                Intent baseIntent = taskInfo.baseIntent;
                Intrinsics.checkNotNullExpressionValue(baseIntent, "baseIntent");
                sb2.append("baseIntent=" + baseIntent);
                Set<String> categories = baseIntent.getCategories();
                if (StringsKt.equals("android.intent.action.MAIN", baseIntent.getAction(), true) && categories != null && categories.contains("android.intent.category.LAUNCHER")) {
                    this.eszJ2B0a.setBackgroundLaunch(false);
                    Bi.LNd998w.eszJ2B0a.yxejkub(false);
                    this.eszJ2B0a.setCurrentLaunchStateIsBackground(false);
                    this.eszJ2B0a.getIsBackgroundLaunch();
                } else {
                    this.eszJ2B0a.getIsBackgroundLaunch();
                }
                if (KPH7ZX6.ivfTYNl(baseIntent)) {
                    this.eszJ2B0a.setDeepLinkLaunch(true);
                    this.eszJ2B0a.setBackgroundLaunch(false);
                    Bi.LNd998w.eszJ2B0a.yxejkub(false);
                    this.eszJ2B0a.setCurrentLaunchStateIsBackground(false);
                }
                ComponentName componentName = taskInfo.baseActivity;
                if (componentName != null) {
                    sb2.append("baseActivity=" + componentName);
                }
                ComponentName componentName2 = taskInfo.topActivity;
                if (componentName2 != null) {
                    sb2.append("topActivity=" + componentName2);
                }
                sb2.append("numActivities=" + taskInfo.numActivities);
                this.eszJ2B0a.setRecordTaskInfo(sb2.toString());
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        Objects.toString(appTasks);
        appTasks.size();
        int size = appTasks.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                Objects.toString(appTasks.get(i10).getTaskInfo());
            } catch (Exception e11) {
                e11.getMessage();
            }
        }
    }
}
