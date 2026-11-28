package com.google.firebase.perf.metrics;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.O0DWnU;
import androidx.lifecycle.VI3TfJlk;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.GU39Hcg;
import com.google.firebase.perf.util.N1vNRFSd;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p183g.Gyx10a;
import p183g.W7Cnq5;
import p276j0.Lx1jI;
import p307k0.LNd998w;
import p307k0.VVpVRy;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, LksRT6 {
    public static ExecutorService egwiL;
    public static volatile AppStartTrace jac3rpKK;
    public Context fdmP9GD;
    public final com.google.firebase.perf.util.MY3jR gmzPK;
    public final Timer i2VlO;
    public PerfSession kEFka3;
    public WeakReference pz7TsV;
    public final Lx1jI vo5p9AUA;
    public WeakReference vskcqLTQ;
    public final VVpVRy.AAnYcst xINpNt2d;
    public final p004a0.MY3jR zYD7SXW6;
    public final Timer zigsCJW;
    public static final Timer c7YX1WU9 = new com.google.firebase.perf.util.MY3jR().eszJ2B0a();
    public static final long unpHX = TimeUnit.MINUTES.toMicros(1);
    public boolean njNibPNp = false;
    public boolean dNE3s = false;
    public Timer ca3iT = null;
    public Timer bBHqyf = null;
    public Timer xnFvJEz = null;
    public Timer cOkM2 = null;
    public Timer sRtu3PUY = null;
    public Timer ytgMq = null;
    public Timer lw3QOa = null;
    public Timer qLTwSRg = null;
    public boolean nhkrxQ = false;
    public int gzG2nSGx = 0;
    public final AAnYcst aunfN = new AAnYcst();
    public boolean lxTJQA = false;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements ViewTreeObserver.OnDrawListener {
        public AAnYcst() {
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            AppStartTrace.q1ORKN(AppStartTrace.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Runnable {
        public final AppStartTrace njNibPNp;

        public RFQ3AA8(AppStartTrace appStartTrace) {
            this.njNibPNp = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp.ca3iT == null) {
                this.njNibPNp.nhkrxQ = true;
            }
        }
    }

    public AppStartTrace(Lx1jI lx1jI, com.google.firebase.perf.util.MY3jR mY3jR, p004a0.MY3jR mY3jR2, ExecutorService executorService) {
        this.vo5p9AUA = lx1jI;
        this.gmzPK = mY3jR;
        this.zYD7SXW6 = mY3jR2;
        egwiL = executorService;
        this.xINpNt2d = VVpVRy.oG3PNj().f4bPf("_experiment_app_start_ttid");
        this.i2VlO = Timer.osx7Pl0E(Process.getStartElapsedRealtime());
        Gyx10a gyx10a = (Gyx10a) W7Cnq5.uYRSwDm().zPJpxWz(Gyx10a.class);
        this.zigsCJW = gyx10a != null ? Timer.osx7Pl0E(gyx10a.aXYSYCVY()) : null;
    }

    public static /* synthetic */ int q1ORKN(AppStartTrace appStartTrace) {
        int i10 = appStartTrace.gzG2nSGx;
        appStartTrace.gzG2nSGx = i10 + 1;
        return i10;
    }

    public static boolean rJCQt16(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        String str = packageName + SFMiYa.COLON;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(str))) {
                return true;
            }
        }
        return false;
    }

    public static AppStartTrace uYRSwDm() {
        return jac3rpKK != null ? jac3rpKK : yxejkub(Lx1jI.qLLw0g(), new com.google.firebase.perf.util.MY3jR());
    }

    public static AppStartTrace yxejkub(Lx1jI lx1jI, com.google.firebase.perf.util.MY3jR mY3jR) {
        if (jac3rpKK == null) {
            synchronized (AppStartTrace.class) {
                try {
                    if (jac3rpKK == null) {
                        jac3rpKK = new AppStartTrace(lx1jI, mY3jR, p004a0.MY3jR.dUI84(), new ThreadPoolExecutor(0, 1, 10 + unpHX, TimeUnit.SECONDS, new LinkedBlockingQueue()));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return jac3rpKK;
    }

    public final void bsO5Vo() {
        if (this.lw3QOa != null) {
            return;
        }
        this.lw3QOa = this.gmzPK.eszJ2B0a();
        this.xINpNt2d.wtGiK9b((VVpVRy) VVpVRy.oG3PNj().f4bPf("_experiment_preDrawFoQ").ceTXybVl(mTWLV().ivfTYNl()).d3penA(mTWLV().zDWsfFRp(this.lw3QOa)).jAM6dcNA());
        rtsRj(this.xINpNt2d);
    }

    public synchronized void c1pvtY() {
        if (this.njNibPNp) {
            O0DWnU.q1ORKN().getLifecycle().zDWsfFRp(this);
            ((Application) this.fdmP9GD).unregisterActivityLifecycleCallbacks(this);
            this.njNibPNp = false;
        }
    }

    public final void jAM6dcNA() {
        VVpVRy.AAnYcst aAnYcstD3penA = VVpVRy.oG3PNj().f4bPf(com.google.firebase.perf.util.RFQ3AA8.APP_START_TRACE_NAME.toString()).ceTXybVl(uTIfLNK0().ivfTYNl()).d3penA(uTIfLNK0().zDWsfFRp(this.xnFvJEz));
        ArrayList arrayList = new ArrayList(3);
        arrayList.add((VVpVRy) VVpVRy.oG3PNj().f4bPf(com.google.firebase.perf.util.RFQ3AA8.ON_CREATE_TRACE_NAME.toString()).ceTXybVl(uTIfLNK0().ivfTYNl()).d3penA(uTIfLNK0().zDWsfFRp(this.ca3iT)).jAM6dcNA());
        if (this.bBHqyf != null) {
            VVpVRy.AAnYcst aAnYcstOG3PNj = VVpVRy.oG3PNj();
            aAnYcstOG3PNj.f4bPf(com.google.firebase.perf.util.RFQ3AA8.ON_START_TRACE_NAME.toString()).ceTXybVl(this.ca3iT.ivfTYNl()).d3penA(this.ca3iT.zDWsfFRp(this.bBHqyf));
            arrayList.add((VVpVRy) aAnYcstOG3PNj.jAM6dcNA());
            VVpVRy.AAnYcst aAnYcstOG3PNj2 = VVpVRy.oG3PNj();
            aAnYcstOG3PNj2.f4bPf(com.google.firebase.perf.util.RFQ3AA8.ON_RESUME_TRACE_NAME.toString()).ceTXybVl(this.bBHqyf.ivfTYNl()).d3penA(this.bBHqyf.zDWsfFRp(this.xnFvJEz));
            arrayList.add((VVpVRy) aAnYcstOG3PNj2.jAM6dcNA());
        }
        aAnYcstD3penA.eTQUrp(arrayList).nyeBEo(this.kEFka3.eszJ2B0a());
        this.vo5p9AUA.c1pvtY((VVpVRy) aAnYcstD3penA.jAM6dcNA(), LNd998w.FOREGROUND_BACKGROUND);
    }

    public final Timer mTWLV() {
        Timer timer = this.i2VlO;
        return timer != null ? timer : uTIfLNK0();
    }

    public final void n84TFkA9() {
        if (this.ytgMq != null) {
            return;
        }
        this.ytgMq = this.gmzPK.eszJ2B0a();
        this.xINpNt2d.ceTXybVl(mTWLV().ivfTYNl()).d3penA(mTWLV().zDWsfFRp(this.ytgMq));
        rtsRj(this.xINpNt2d);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            if (!this.nhkrxQ && this.ca3iT == null) {
                this.lxTJQA = this.lxTJQA || rJCQt16(this.fdmP9GD);
                this.vskcqLTQ = new WeakReference(activity);
                this.ca3iT = this.gmzPK.eszJ2B0a();
                if (mTWLV().zDWsfFRp(this.ca3iT) > unpHX) {
                    this.dNE3s = true;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.nhkrxQ || this.dNE3s || !this.zYD7SXW6.oZ7qYn()) {
            return;
        }
        activity.findViewById(R.id.content).getViewTreeObserver().removeOnDrawListener(this.aunfN);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (!this.nhkrxQ && !this.dNE3s) {
                boolean zOZ7qYn = this.zYD7SXW6.oZ7qYn();
                if (zOZ7qYn) {
                    View viewFindViewById = activity.findViewById(R.id.content);
                    viewFindViewById.getViewTreeObserver().addOnDrawListener(this.aunfN);
                    N1vNRFSd.zDWsfFRp(viewFindViewById, new Runnable() { // from class: e0.MY3jR
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.oyaOvpOs();
                        }
                    });
                    GU39Hcg.eszJ2B0a(viewFindViewById, new Runnable() { // from class: e0.AAnYcst
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.n84TFkA9();
                        }
                    }, new Runnable() { // from class: e0.RFQ3AA8
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.bsO5Vo();
                        }
                    });
                }
                if (this.xnFvJEz != null) {
                    return;
                }
                this.pz7TsV = new WeakReference(activity);
                this.xnFvJEz = this.gmzPK.eszJ2B0a();
                this.kEFka3 = SessionManager.getInstance().perfSession();
                p094d0.MY3jR.ivfTYNl().eszJ2B0a("onResume(): " + activity.getClass().getName() + ": " + uTIfLNK0().zDWsfFRp(this.xnFvJEz) + " microseconds");
                egwiL.execute(new Runnable() { // from class: e0.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.jAM6dcNA();
                    }
                });
                if (!zOZ7qYn) {
                    c1pvtY();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.nhkrxQ && this.bBHqyf == null && !this.dNE3s) {
            this.bBHqyf = this.gmzPK.eszJ2B0a();
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_STOP)
    public void onAppEnteredBackground() {
        if (this.nhkrxQ || this.dNE3s || this.sRtu3PUY != null) {
            return;
        }
        this.sRtu3PUY = this.gmzPK.eszJ2B0a();
        this.xINpNt2d.wtGiK9b((VVpVRy) VVpVRy.oG3PNj().f4bPf("_experiment_firstBackgrounding").ceTXybVl(mTWLV().ivfTYNl()).d3penA(mTWLV().zDWsfFRp(this.sRtu3PUY)).jAM6dcNA());
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_START)
    public void onAppEnteredForeground() {
        if (this.nhkrxQ || this.dNE3s || this.cOkM2 != null) {
            return;
        }
        this.cOkM2 = this.gmzPK.eszJ2B0a();
        this.xINpNt2d.wtGiK9b((VVpVRy) VVpVRy.oG3PNj().f4bPf("_experiment_firstForegrounding").ceTXybVl(mTWLV().ivfTYNl()).d3penA(mTWLV().zDWsfFRp(this.cOkM2)).jAM6dcNA());
    }

    public final void oyaOvpOs() {
        if (this.qLTwSRg != null) {
            return;
        }
        this.qLTwSRg = this.gmzPK.eszJ2B0a();
        this.xINpNt2d.wtGiK9b((VVpVRy) VVpVRy.oG3PNj().f4bPf("_experiment_onDrawFoQ").ceTXybVl(mTWLV().ivfTYNl()).d3penA(mTWLV().zDWsfFRp(this.qLTwSRg)).jAM6dcNA());
        if (this.i2VlO != null) {
            this.xINpNt2d.wtGiK9b((VVpVRy) VVpVRy.oG3PNj().f4bPf("_experiment_procStart_to_classLoad").ceTXybVl(mTWLV().ivfTYNl()).d3penA(mTWLV().zDWsfFRp(uTIfLNK0())).jAM6dcNA());
        }
        this.xINpNt2d.z3luKc("systemDeterminedForeground", this.lxTJQA ? "true" : SDKConstants.FALSE);
        this.xINpNt2d.fk0tr("onDrawCount", this.gzG2nSGx);
        this.xINpNt2d.nyeBEo(this.kEFka3.eszJ2B0a());
        rtsRj(this.xINpNt2d);
    }

    public final void rtsRj(final VVpVRy.AAnYcst aAnYcst) {
        if (this.ytgMq == null || this.lw3QOa == null || this.qLTwSRg == null) {
            return;
        }
        egwiL.execute(new Runnable() { // from class: e0.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.vo5p9AUA.c1pvtY((VVpVRy) aAnYcst.jAM6dcNA(), LNd998w.FOREGROUND_BACKGROUND);
            }
        });
        c1pvtY();
    }

    public synchronized void sMxPLer(Context context) {
        try {
            if (this.njNibPNp) {
                return;
            }
            O0DWnU.q1ORKN().getLifecycle().eszJ2B0a(this);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
                this.lxTJQA = this.lxTJQA || rJCQt16(applicationContext);
                this.njNibPNp = true;
                this.fdmP9GD = applicationContext;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final Timer uTIfLNK0() {
        Timer timer = this.zigsCJW;
        return timer != null ? timer : c7YX1WU9;
    }

    public static void setLauncherActivityOnCreateTime(String str) {
    }

    public static void setLauncherActivityOnResumeTime(String str) {
    }

    public static void setLauncherActivityOnStartTime(String str) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
