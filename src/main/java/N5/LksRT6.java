package N5;

import android.app.Activity;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LksRT6 {
    public final LinkedHashSet eszJ2B0a = new LinkedHashSet();
    public final Handler aXYSYCVY = new Handler(Looper.getMainLooper());
    public int eLbhX59K = -1;
    public final Executor zDWsfFRp = new Executor() { // from class: N5.XR9Xco
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            LksRT6.aXYSYCVY(this.njNibPNp, runnable);
        }
    };
    public final Consumer ivfTYNl = new Consumer() { // from class: N5.H8UuVVi
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            LksRT6.eszJ2B0a(this.eszJ2B0a, (Integer) obj);
        }
    };

    public static final void aXYSYCVY(LksRT6 lksRT6, Runnable runnable) {
        lksRT6.aXYSYCVY.post(runnable);
    }

    public static final void eszJ2B0a(LksRT6 lksRT6, Integer num) {
        if (num != null && num.intValue() == 1) {
            lksRT6.getClass();
            Iterator it2 = lksRT6.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((O5.W7Cnq5) it2.next()).aXYSYCVY();
            }
            p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "screenRecording", "recording", null, 4, null);
        } else {
            lksRT6.getClass();
            if (lksRT6.eLbhX59K == 1) {
                Iterator it3 = lksRT6.eszJ2B0a.iterator();
                while (it3.hasNext()) {
                    ((O5.W7Cnq5) it3.next()).eszJ2B0a();
                }
            }
        }
        lksRT6.eLbhX59K = num.intValue();
    }

    public final void dUI84(O5.W7Cnq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a.remove(listener);
    }

    public final void eLbhX59K(O5.W7Cnq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a.add(listener);
    }

    public final void ivfTYNl(Activity context, M5.GU39Hcg recordingState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordingState, "recordingState");
        if (Build.VERSION.SDK_INT < 35) {
            recordingState.eszJ2B0a(null);
            return;
        }
        int i10 = this.eLbhX59K;
        if (i10 != -1) {
            recordingState.eszJ2B0a(Boolean.valueOf(i10 == 1));
            return;
        }
        try {
            recordingState.eszJ2B0a(Boolean.valueOf(context.getWindowManager().addScreenRecordingCallback(this.zDWsfFRp, this.ivfTYNl) == 1));
        } catch (Exception e10) {
            e10.getMessage();
            recordingState.eszJ2B0a(null);
        }
    }

    public final void osx7Pl0E(ContextWrapper context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 35 && (context instanceof Activity)) {
            try {
                ((Activity) context).getWindowManager().removeScreenRecordingCallback(this.ivfTYNl);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        this.eLbhX59K = -1;
    }

    public final void zDWsfFRp(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.eszJ2B0a.size() > 0 && Build.VERSION.SDK_INT >= 35) {
            try {
                this.ivfTYNl.accept(Integer.valueOf(context.getWindowManager().addScreenRecordingCallback(this.zDWsfFRp, this.ivfTYNl)));
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }
}
