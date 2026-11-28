package com.google.android.gms.internal.measurement;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.UserHandle;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CpUzy {
    public static final Method aXYSYCVY = ivfTYNl();
    public static final Method eLbhX59K = zDWsfFRp();
    public final JobScheduler eszJ2B0a;

    public CpUzy(JobScheduler jobScheduler) {
        this.eszJ2B0a = jobScheduler;
    }

    public static int eLbhX59K(Context context, JobInfo jobInfo, String str, String str2) {
        JobScheduler jobScheduler = (JobScheduler) com.google.common.base.O5Z56VT6.uYRSwDm((JobScheduler) context.getSystemService("jobscheduler"));
        return (aXYSYCVY == null || context.checkSelfPermission("android.permission.UPDATE_DEVICE_STATS") != 0) ? jobScheduler.schedule(jobInfo) : new CpUzy(jobScheduler).aXYSYCVY(jobInfo, str, eszJ2B0a(), str2);
    }

    public static int eszJ2B0a() {
        Method method = eLbhX59K;
        if (method != null) {
            try {
                Integer num = (Integer) method.invoke(UserHandle.class, null);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            } catch (IllegalAccessException | InvocationTargetException unused) {
                Log.isLoggable("JobSchedulerCompat", 6);
            }
        }
        return 0;
    }

    public static Method ivfTYNl() {
        try {
            return JobScheduler.class.getDeclaredMethod("scheduleAsPackage", JobInfo.class, String.class, Integer.TYPE, String.class);
        } catch (NoSuchMethodException unused) {
            Log.isLoggable("JobSchedulerCompat", 6);
            return null;
        }
    }

    public static Method zDWsfFRp() {
        try {
            return UserHandle.class.getDeclaredMethod("myUserId", null);
        } catch (NoSuchMethodException unused) {
            Log.isLoggable("JobSchedulerCompat", 6);
            return null;
        }
    }

    public final int aXYSYCVY(JobInfo jobInfo, String str, int i10, String str2) {
        Method method = aXYSYCVY;
        if (method != null) {
            try {
                Integer num = (Integer) method.invoke(this.eszJ2B0a, jobInfo, str, Integer.valueOf(i10), str2);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return this.eszJ2B0a.schedule(jobInfo);
    }
}
