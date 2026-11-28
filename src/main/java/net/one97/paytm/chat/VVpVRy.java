package net.one97.paytm.chat;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy {
    public final int aXYSYCVY;
    public final HandlerThread eLbhX59K;
    public final Context eszJ2B0a;
    public final Handler zDWsfFRp;

    public VVpVRy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("FileLogger", 0);
        Intrinsics.checkNotNull(sharedPreferences);
        this.aXYSYCVY = dUI84(sharedPreferences);
        HandlerThread handlerThread = new HandlerThread("Dumper", 10);
        handlerThread.start();
        this.eLbhX59K = handlerThread;
        this.zDWsfFRp = new Handler(handlerThread.getLooper());
    }

    public static final void ivfTYNl(VVpVRy vVpVRy, File file, Activity activity) {
        vVpVRy.oZ7qYn(file, activity);
    }

    public static final void zDWsfFRp(final VVpVRy vVpVRy, final Activity activity) throws IOException {
        final File file = new File(vVpVRy.eszJ2B0a.getCacheDir(), vVpVRy.aXYSYCVY + "-dump-" + System.currentTimeMillis() + ".txt");
        file.createNewFile();
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        Intrinsics.checkNotNull(allStackTraces);
        for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\n----------------------------------------------\n");
            Intrinsics.checkNotNull(key);
            Intrinsics.checkNotNull(value);
            sb2.append(vVpVRy.osx7Pl0E(key, value));
            FilesKt.appendText$default(file, sb2.toString(), null, 2, null);
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.chat.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                VVpVRy.ivfTYNl(this.njNibPNp, file, activity);
            }
        });
    }

    public final int dUI84(SharedPreferences preference) {
        Intrinsics.checkNotNullParameter(preference, "preference");
        int i10 = preference.getInt("sessionNumber", 0) + 1;
        preference.edit().putInt("sessionNumber", i10).apply();
        return i10;
    }

    public final void eLbhX59K(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.zDWsfFRp.post(new Runnable() { // from class: net.one97.paytm.chat.Lx1jI
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                VVpVRy.zDWsfFRp(this.njNibPNp, activity);
            }
        });
    }

    public final void oZ7qYn(File file, Activity activity) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Context context = this.eszJ2B0a;
        Uri uriOZ7qYn = FileProvider.oZ7qYn(context, context.getPackageName() + ".provider", file);
        Intrinsics.checkNotNullExpressionValue(uriOZ7qYn, "getUriForFile(...)");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uriOZ7qYn);
        intent.setType(p497q7.SFMiYa.ACCEPT_VALUE);
        intent.addFlags(1);
        activity.startActivity(Intent.createChooser(intent, null));
    }

    public final String osx7Pl0E(Thread thread, StackTraceElement[] stackTraceElements) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(stackTraceElements, "stackTraceElements");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread: " + thread.getName() + " (state=" + thread.getState() + ")\n");
        for (StackTraceElement stackTraceElement : stackTraceElements) {
            sb2.append("\tat " + stackTraceElement + "\n");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
