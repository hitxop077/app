package Z;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.JQAVH;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.W7Cnq5;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p123e0.XbU7b;
import p276j0.Lx1jI;
import p307k0.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements Application.ActivityLifecycleCallbacks {
    public static final p094d0.MY3jR lw3QOa = p094d0.MY3jR.ivfTYNl();
    public static volatile MY3jR qLTwSRg;
    public Timer bBHqyf;
    public p307k0.LNd998w cOkM2;
    public final boolean ca3iT;
    public final Lx1jI dNE3s;
    public final Set fdmP9GD;
    public final WeakHashMap gmzPK;
    public final p004a0.MY3jR i2VlO;
    public final WeakHashMap njNibPNp;
    public final AtomicInteger pz7TsV;
    public boolean sRtu3PUY;
    public final WeakHashMap vo5p9AUA;
    public Set vskcqLTQ;
    public final Map xINpNt2d;
    public Timer xnFvJEz;
    public boolean ytgMq;
    public final WeakHashMap zYD7SXW6;
    public final com.google.firebase.perf.util.MY3jR zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onUpdateAppState(p307k0.LNd998w lNd998w);
    }

    /* JADX INFO: renamed from: Z.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0252MY3jR {
        void eszJ2B0a();
    }

    public MY3jR(Lx1jI lx1jI, com.google.firebase.perf.util.MY3jR mY3jR) {
        this(lx1jI, mY3jR, p004a0.MY3jR.dUI84(), zPJpxWz());
    }

    public static MY3jR ivfTYNl() {
        if (qLTwSRg == null) {
            synchronized (MY3jR.class) {
                try {
                    if (qLTwSRg == null) {
                        qLTwSRg = new MY3jR(Lx1jI.qLLw0g(), new com.google.firebase.perf.util.MY3jR());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return qLTwSRg;
    }

    public static String osx7Pl0E(Activity activity) {
        return "_st_" + activity.getClass().getSimpleName();
    }

    public static boolean zPJpxWz() {
        return LNd998w.eszJ2B0a();
    }

    public void dUI84(String str, long j10) {
        synchronized (this.xINpNt2d) {
            try {
                Long l10 = (Long) this.xINpNt2d.get(str);
                if (l10 == null) {
                    this.xINpNt2d.put(str, Long.valueOf(j10));
                } else {
                    this.xINpNt2d.put(str, Long.valueOf(l10.longValue() + j10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void jAM6dcNA(Activity activity) {
        if (qLLw0g() && this.i2VlO.f4bPf()) {
            LNd998w lNd998w = new LNd998w(activity);
            this.vo5p9AUA.put(activity, lNd998w);
            if (activity instanceof FragmentActivity) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.zigsCJW, this.dNE3s, this, lNd998w);
                this.gmzPK.put(activity, rfq3aa8);
                ((FragmentActivity) activity).getSupportFragmentManager().qTUhfZ(rfq3aa8, true);
            }
        }
    }

    public final void mTWLV(Activity activity) {
        Trace trace = (Trace) this.zYD7SXW6.get(activity);
        if (trace == null) {
            return;
        }
        this.zYD7SXW6.remove(activity);
        W7Cnq5 w7Cnq5IvfTYNl = ((LNd998w) this.vo5p9AUA.get(activity)).ivfTYNl();
        if (!w7Cnq5IvfTYNl.zDWsfFRp()) {
            lw3QOa.qLLw0g("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        } else {
            JQAVH.eszJ2B0a(trace, (XbU7b.MY3jR) w7Cnq5IvfTYNl.eLbhX59K());
            trace.stop();
        }
    }

    public void oZ7qYn(int i10) {
        this.pz7TsV.addAndGet(i10);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        jAM6dcNA(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.vo5p9AUA.remove(activity);
        if (this.gmzPK.containsKey(activity)) {
            ((FragmentActivity) activity).getSupportFragmentManager().t6NhO2((FragmentManager.Bv3FS) this.gmzPK.remove(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.njNibPNp.isEmpty()) {
                this.bBHqyf = this.zigsCJW.eszJ2B0a();
                this.njNibPNp.put(activity, Boolean.TRUE);
                if (this.ytgMq) {
                    oyaOvpOs(p307k0.LNd998w.FOREGROUND);
                    yxejkub();
                    this.ytgMq = false;
                } else {
                    rJCQt16(com.google.firebase.perf.util.RFQ3AA8.BACKGROUND_TRACE_NAME.toString(), this.xnFvJEz, this.bBHqyf);
                    oyaOvpOs(p307k0.LNd998w.FOREGROUND);
                }
            } else {
                this.njNibPNp.put(activity, Boolean.TRUE);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        try {
            if (qLLw0g() && this.i2VlO.f4bPf()) {
                if (!this.vo5p9AUA.containsKey(activity)) {
                    jAM6dcNA(activity);
                }
                ((LNd998w) this.vo5p9AUA.get(activity)).eLbhX59K();
                Trace trace = new Trace(osx7Pl0E(activity), this.dNE3s, this.zigsCJW, this);
                trace.start();
                this.zYD7SXW6.put(activity, trace);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        try {
            if (qLLw0g()) {
                mTWLV(activity);
            }
            if (this.njNibPNp.containsKey(activity)) {
                this.njNibPNp.remove(activity);
                if (this.njNibPNp.isEmpty()) {
                    this.xnFvJEz = this.zigsCJW.eszJ2B0a();
                    rJCQt16(com.google.firebase.perf.util.RFQ3AA8.FOREGROUND_TRACE_NAME.toString(), this.bBHqyf, this.xnFvJEz);
                    oyaOvpOs(p307k0.LNd998w.BACKGROUND);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void oyaOvpOs(p307k0.LNd998w lNd998w) {
        this.cOkM2 = lNd998w;
        synchronized (this.fdmP9GD) {
            try {
                Iterator it2 = this.fdmP9GD.iterator();
                while (it2.hasNext()) {
                    AAnYcst aAnYcst = (AAnYcst) ((WeakReference) it2.next()).get();
                    if (aAnYcst != null) {
                        aAnYcst.onUpdateAppState(this.cOkM2);
                    } else {
                        it2.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void q1ORKN(Context context) {
        if (this.sRtu3PUY) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.sRtu3PUY = true;
        }
    }

    public boolean qLLw0g() {
        return this.ca3iT;
    }

    public final void rJCQt16(String str, Timer timer, Timer timer2) {
        if (this.i2VlO.f4bPf()) {
            VVpVRy.AAnYcst aAnYcstNyeBEo = VVpVRy.oG3PNj().f4bPf(str).ceTXybVl(timer.ivfTYNl()).d3penA(timer.zDWsfFRp(timer2)).nyeBEo(SessionManager.getInstance().perfSession().eszJ2B0a());
            int andSet = this.pz7TsV.getAndSet(0);
            synchronized (this.xINpNt2d) {
                try {
                    aAnYcstNyeBEo.jdF33N(this.xINpNt2d);
                    if (andSet != 0) {
                        aAnYcstNyeBEo.fk0tr(com.google.firebase.perf.util.AAnYcst.TRACE_STARTED_NOT_STOPPED.toString(), andSet);
                    }
                    this.xINpNt2d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.dNE3s.c1pvtY((VVpVRy) aAnYcstNyeBEo.jAM6dcNA(), p307k0.LNd998w.FOREGROUND_BACKGROUND);
        }
    }

    public boolean rjljd6i() {
        return this.ytgMq;
    }

    public void rtsRj(WeakReference weakReference) {
        synchronized (this.fdmP9GD) {
            this.fdmP9GD.remove(weakReference);
        }
    }

    public void uTIfLNK0(InterfaceC0252MY3jR interfaceC0252MY3jR) {
        synchronized (this.vskcqLTQ) {
            this.vskcqLTQ.add(interfaceC0252MY3jR);
        }
    }

    public void uYRSwDm(WeakReference weakReference) {
        synchronized (this.fdmP9GD) {
            this.fdmP9GD.add(weakReference);
        }
    }

    public final void yxejkub() {
        synchronized (this.vskcqLTQ) {
            try {
                for (InterfaceC0252MY3jR interfaceC0252MY3jR : this.vskcqLTQ) {
                    if (interfaceC0252MY3jR != null) {
                        interfaceC0252MY3jR.eszJ2B0a();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public p307k0.LNd998w zDWsfFRp() {
        return this.cOkM2;
    }

    public MY3jR(Lx1jI lx1jI, com.google.firebase.perf.util.MY3jR mY3jR, p004a0.MY3jR mY3jR2, boolean z10) {
        this.njNibPNp = new WeakHashMap();
        this.vo5p9AUA = new WeakHashMap();
        this.gmzPK = new WeakHashMap();
        this.zYD7SXW6 = new WeakHashMap();
        this.xINpNt2d = new HashMap();
        this.fdmP9GD = new HashSet();
        this.vskcqLTQ = new HashSet();
        this.pz7TsV = new AtomicInteger(0);
        this.cOkM2 = p307k0.LNd998w.BACKGROUND;
        this.sRtu3PUY = false;
        this.ytgMq = true;
        this.dNE3s = lx1jI;
        this.zigsCJW = mY3jR;
        this.i2VlO = mY3jR2;
        this.ca3iT = z10;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
