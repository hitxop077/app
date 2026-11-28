package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O0DWnU implements RkdvoZ {
    public static final AAnYcst dNE3s = new AAnYcst(null);
    public static final O0DWnU i2VlO = new O0DWnU();
    public int njNibPNp;
    public int vo5p9AUA;
    public Handler xINpNt2d;
    public boolean gmzPK = true;
    public boolean zYD7SXW6 = true;
    public final PGzD6265 fdmP9GD = new PGzD6265(this);
    public final Runnable vskcqLTQ = new Runnable() { // from class: androidx.lifecycle.UvR31Td
        @Override // java.lang.Runnable
        public final void run() {
            O0DWnU.rjljd6i(this.njNibPNp);
        }
    };
    public final CWlPQz9u.MY3jR pz7TsV = new LNd998w();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            O0DWnU.i2VlO.oZ7qYn(context);
        }

        public final RkdvoZ eszJ2B0a() {
            return O0DWnU.i2VlO;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public static final void eszJ2B0a(Activity activity, Application.ActivityLifecycleCallbacks callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends HicDZW {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends HicDZW {
            final /* synthetic */ O0DWnU this$0;

            public MY3jR(O0DWnU o0DWnU) {
                this.this$0 = o0DWnU;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.ivfTYNl();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.osx7Pl0E();
            }
        }

        public RFQ3AA8() {
        }

        @Override // androidx.lifecycle.HicDZW, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                CWlPQz9u.INSTANCE.aXYSYCVY(activity).ivfTYNl(O0DWnU.this.pz7TsV);
            }
        }

        @Override // androidx.lifecycle.HicDZW, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            O0DWnU.this.zDWsfFRp();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            MY3jR.eszJ2B0a(activity, new MY3jR(O0DWnU.this));
        }

        @Override // androidx.lifecycle.HicDZW, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            O0DWnU.this.dUI84();
        }
    }

    public static final RkdvoZ q1ORKN() {
        return dNE3s.eszJ2B0a();
    }

    public static final void rjljd6i(O0DWnU o0DWnU) {
        o0DWnU.zPJpxWz();
        o0DWnU.qLLw0g();
    }

    public final void dUI84() {
        this.njNibPNp--;
        qLLw0g();
    }

    @Override // androidx.lifecycle.RkdvoZ
    public VI3TfJlk getLifecycle() {
        return this.fdmP9GD;
    }

    public final void ivfTYNl() {
        int i10 = this.vo5p9AUA + 1;
        this.vo5p9AUA = i10;
        if (i10 == 1) {
            if (this.gmzPK) {
                this.fdmP9GD.rjljd6i(VI3TfJlk.MY3jR.ON_RESUME);
                this.gmzPK = false;
            } else {
                Handler handler = this.xINpNt2d;
                Intrinsics.checkNotNull(handler);
                handler.removeCallbacks(this.vskcqLTQ);
            }
        }
    }

    public final void oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.xINpNt2d = new Handler();
        this.fdmP9GD.rjljd6i(VI3TfJlk.MY3jR.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new RFQ3AA8());
    }

    public final void osx7Pl0E() {
        int i10 = this.njNibPNp + 1;
        this.njNibPNp = i10;
        if (i10 == 1 && this.zYD7SXW6) {
            this.fdmP9GD.rjljd6i(VI3TfJlk.MY3jR.ON_START);
            this.zYD7SXW6 = false;
        }
    }

    public final void qLLw0g() {
        if (this.njNibPNp == 0 && this.gmzPK) {
            this.fdmP9GD.rjljd6i(VI3TfJlk.MY3jR.ON_STOP);
            this.zYD7SXW6 = true;
        }
    }

    public final void zDWsfFRp() {
        int i10 = this.vo5p9AUA - 1;
        this.vo5p9AUA = i10;
        if (i10 == 0) {
            Handler handler = this.xINpNt2d;
            Intrinsics.checkNotNull(handler);
            handler.postDelayed(this.vskcqLTQ, 700L);
        }
    }

    public final void zPJpxWz() {
        if (this.vo5p9AUA == 0) {
            this.gmzPK = true;
            this.fdmP9GD.rjljd6i(VI3TfJlk.MY3jR.ON_PAUSE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements CWlPQz9u.MY3jR {
        public LNd998w() {
        }

        @Override // androidx.lifecycle.CWlPQz9u.MY3jR
        public void onResume() {
            O0DWnU.this.ivfTYNl();
        }

        @Override // androidx.lifecycle.CWlPQz9u.MY3jR
        public void onStart() {
            O0DWnU.this.osx7Pl0E();
        }

        @Override // androidx.lifecycle.CWlPQz9u.MY3jR
        public void onCreate() {
        }
    }
}
