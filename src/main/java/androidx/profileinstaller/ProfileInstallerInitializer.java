package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements d3p77zx.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static Handler eszJ2B0a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    public static void osx7Pl0E(final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: xdukyd3.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                androidx.profileinstaller.RFQ3AA8.oZ7qYn(context);
            }
        });
    }

    @Override // d3p77zx.AAnYcst
    public List dependencies() {
        return Collections.EMPTY_LIST;
    }

    public void ivfTYNl(final Context context) {
        (Build.VERSION.SDK_INT >= 28 ? MY3jR.eszJ2B0a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new Runnable() { // from class: xdukyd3.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.osx7Pl0E(context);
            }
        }, new Random().nextInt(Math.max(1000, 1)) + 5000);
    }

    @Override // d3p77zx.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public AAnYcst create(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: xdukyd3.XbU7b
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                this.njNibPNp.ivfTYNl(applicationContext);
            }
        });
        return new AAnYcst();
    }
}
