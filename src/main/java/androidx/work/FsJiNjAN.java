package androidx.work;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class FsJiNjAN {
    public static final XR9Xco eLbhX59K(Context context, String str, WorkerParameters workerParameters) {
        try {
            Object objNewInstance = zDWsfFRp(str).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n                val co…Parameters)\n            }");
            return (XR9Xco) objNewInstance;
        } catch (Throwable th2) {
            H8UuVVi.ivfTYNl().zDWsfFRp(Kuh1mAB7.eszJ2B0a, "Could not instantiate " + str, th2);
            throw th2;
        }
    }

    public static final Class zDWsfFRp(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str).asSubclass(XR9Xco.class);
            Intrinsics.checkNotNullExpressionValue(clsAsSubclass, "{\n                Class.…class.java)\n            }");
            return clsAsSubclass;
        } catch (Throwable th2) {
            H8UuVVi.ivfTYNl().zDWsfFRp(Kuh1mAB7.eszJ2B0a, "Invalid class: " + str, th2);
            throw th2;
        }
    }

    public final XR9Xco aXYSYCVY(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        XR9Xco xR9XcoEszJ2B0a = eszJ2B0a(appContext, workerClassName, workerParameters);
        if (xR9XcoEszJ2B0a == null) {
            xR9XcoEszJ2B0a = eLbhX59K(appContext, workerClassName, workerParameters);
        }
        if (!xR9XcoEszJ2B0a.isUsed()) {
            return xR9XcoEszJ2B0a;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }

    public abstract XR9Xco eszJ2B0a(Context context, String str, WorkerParameters workerParameters);
}
