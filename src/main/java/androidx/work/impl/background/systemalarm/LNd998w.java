package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.H8UuVVi;
import androidx.work.impl.AXWzg4r;
import androidx.work.impl.ECK8f;
import androidx.work.impl.FsJiNjAN;
import androidx.work.impl.IMpOqqn;
import androidx.work.impl.XbU7b;
import androidx.work.impl.ZQB7k;
import androidx.work.impl.utils.AfGFIA;
import androidx.work.impl.utils.QLaNltKD;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import weea2.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w implements XbU7b {
    public static final String ca3iT = H8UuVVi.rjljd6i("SystemAlarmDispatcher");
    public RFQ3AA8 dNE3s;
    public final androidx.work.impl.background.systemalarm.MY3jR fdmP9GD;
    public final QLaNltKD gmzPK;
    public IMpOqqn i2VlO;
    public final Context njNibPNp;
    public Intent pz7TsV;
    public final k5en3m.AAnYcst vo5p9AUA;
    public final List vskcqLTQ;
    public final ZQB7k xINpNt2d;
    public final AXWzg4r zYD7SXW6;
    public final FsJiNjAN zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Runnable {
        public final int gmzPK;
        public final LNd998w njNibPNp;
        public final Intent vo5p9AUA;

        public AAnYcst(LNd998w lNd998w, Intent intent, int i10) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = intent;
            this.gmzPK = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.aXYSYCVY(this.vo5p9AUA, this.gmzPK);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class RunnableC0732LNd998w implements Runnable {
        public final LNd998w njNibPNp;

        public RunnableC0732LNd998w(LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (LNd998w.this.vskcqLTQ) {
                LNd998w lNd998w = LNd998w.this;
                lNd998w.pz7TsV = (Intent) lNd998w.vskcqLTQ.get(0);
            }
            Intent intent = LNd998w.this.pz7TsV;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = LNd998w.this.pz7TsV.getIntExtra("KEY_START_ID", 0);
                H8UuVVi h8UuVViIvfTYNl = H8UuVVi.ivfTYNl();
                String str = LNd998w.ca3iT;
                h8UuVViIvfTYNl.eszJ2B0a(str, "Processing command " + LNd998w.this.pz7TsV + ", " + intExtra);
                PowerManager.WakeLock wakeLockAXYSYCVY = AfGFIA.aXYSYCVY(LNd998w.this.njNibPNp, action + " (" + intExtra + ")");
                try {
                    H8UuVVi.ivfTYNl().eszJ2B0a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockAXYSYCVY);
                    wakeLockAXYSYCVY.acquire();
                    LNd998w lNd998w2 = LNd998w.this;
                    lNd998w2.fdmP9GD.yxejkub(lNd998w2.pz7TsV, intExtra, lNd998w2);
                    H8UuVVi.ivfTYNl().eszJ2B0a(str, "Releasing operation wake lock (" + action + ") " + wakeLockAXYSYCVY);
                    wakeLockAXYSYCVY.release();
                    LNd998w.this.vo5p9AUA.eLbhX59K().execute(new RunnableC0732LNd998w(LNd998w.this));
                } catch (Throwable th2) {
                    try {
                        H8UuVVi.ivfTYNl().zDWsfFRp(LNd998w.ca3iT, "Unexpected error in onHandleIntent", th2);
                        H8UuVVi h8UuVViIvfTYNl2 = H8UuVVi.ivfTYNl();
                    } finally {
                        H8UuVVi.ivfTYNl().eszJ2B0a(LNd998w.ca3iT, "Releasing operation wake lock (" + action + ") " + wakeLockAXYSYCVY);
                        wakeLockAXYSYCVY.release();
                        LNd998w.this.vo5p9AUA.eLbhX59K().execute(new RunnableC0732LNd998w(LNd998w.this));
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY();
    }

    public LNd998w(Context context) {
        this(context, null, null, null);
    }

    public boolean aXYSYCVY(Intent intent, int i10) {
        H8UuVVi h8UuVViIvfTYNl = H8UuVVi.ivfTYNl();
        String str = ca3iT;
        h8UuVViIvfTYNl.eszJ2B0a(str, "Adding command " + intent + " (" + i10 + ")");
        eLbhX59K();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            H8UuVVi.ivfTYNl().qLLw0g(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && zPJpxWz("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.vskcqLTQ) {
            try {
                boolean zIsEmpty = this.vskcqLTQ.isEmpty();
                this.vskcqLTQ.add(intent);
                if (zIsEmpty) {
                    q1ORKN();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public ZQB7k dUI84() {
        return this.xINpNt2d;
    }

    public final void eLbhX59K() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    @Override // androidx.work.impl.XbU7b
    public void eszJ2B0a(VVpVRy vVpVRy, boolean z10) {
        this.vo5p9AUA.eLbhX59K().execute(new AAnYcst(this, androidx.work.impl.background.systemalarm.MY3jR.zDWsfFRp(this.njNibPNp, vVpVRy, z10), 0));
    }

    public AXWzg4r ivfTYNl() {
        return this.zYD7SXW6;
    }

    public QLaNltKD oZ7qYn() {
        return this.gmzPK;
    }

    public k5en3m.AAnYcst osx7Pl0E() {
        return this.vo5p9AUA;
    }

    public final void q1ORKN() {
        eLbhX59K();
        PowerManager.WakeLock wakeLockAXYSYCVY = AfGFIA.aXYSYCVY(this.njNibPNp, "ProcessCommand");
        try {
            wakeLockAXYSYCVY.acquire();
            this.xINpNt2d.gA0EO().aXYSYCVY(new MY3jR());
        } finally {
            wakeLockAXYSYCVY.release();
        }
    }

    public void qLLw0g() {
        H8UuVVi.ivfTYNl().eszJ2B0a(ca3iT, "Destroying SystemAlarmDispatcher");
        this.zYD7SXW6.uTIfLNK0(this);
        this.dNE3s = null;
    }

    public FsJiNjAN rjljd6i() {
        return this.zigsCJW;
    }

    public void uTIfLNK0(RFQ3AA8 rfq3aa8) {
        if (this.dNE3s != null) {
            H8UuVVi.ivfTYNl().eLbhX59K(ca3iT, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.dNE3s = rfq3aa8;
        }
    }

    public void zDWsfFRp() {
        H8UuVVi h8UuVViIvfTYNl = H8UuVVi.ivfTYNl();
        String str = ca3iT;
        h8UuVViIvfTYNl.eszJ2B0a(str, "Checking if commands are complete.");
        eLbhX59K();
        synchronized (this.vskcqLTQ) {
            try {
                if (this.pz7TsV != null) {
                    H8UuVVi.ivfTYNl().eszJ2B0a(str, "Removing command " + this.pz7TsV);
                    if (!((Intent) this.vskcqLTQ.remove(0)).equals(this.pz7TsV)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.pz7TsV = null;
                }
                k5en3m.MY3jR mY3jRZDWsfFRp = this.vo5p9AUA.zDWsfFRp();
                if (!this.fdmP9GD.uYRSwDm() && this.vskcqLTQ.isEmpty() && !mY3jRZDWsfFRp.fIz14cTt()) {
                    H8UuVVi.ivfTYNl().eszJ2B0a(str, "No more commands & intents.");
                    RFQ3AA8 rfq3aa8 = this.dNE3s;
                    if (rfq3aa8 != null) {
                        rfq3aa8.aXYSYCVY();
                    }
                } else if (!this.vskcqLTQ.isEmpty()) {
                    q1ORKN();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean zPJpxWz(String str) {
        eLbhX59K();
        synchronized (this.vskcqLTQ) {
            try {
                Iterator it2 = this.vskcqLTQ.iterator();
                while (it2.hasNext()) {
                    if (str.equals(((Intent) it2.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public LNd998w(Context context, AXWzg4r aXWzg4r, ZQB7k zQB7k, FsJiNjAN fsJiNjAN) {
        Context applicationContext = context.getApplicationContext();
        this.njNibPNp = applicationContext;
        this.i2VlO = IMpOqqn.create();
        zQB7k = zQB7k == null ? ZQB7k.eImdmIyv(context) : zQB7k;
        this.xINpNt2d = zQB7k;
        this.fdmP9GD = new androidx.work.impl.background.systemalarm.MY3jR(applicationContext, zQB7k.sMxPLer().eszJ2B0a(), this.i2VlO);
        this.gmzPK = new QLaNltKD(zQB7k.sMxPLer().qLLw0g());
        aXWzg4r = aXWzg4r == null ? zQB7k.eTQUrp() : aXWzg4r;
        this.zYD7SXW6 = aXWzg4r;
        k5en3m.AAnYcst aAnYcstGA0EO = zQB7k.gA0EO();
        this.vo5p9AUA = aAnYcstGA0EO;
        this.zigsCJW = fsJiNjAN == null ? new ECK8f(aXWzg4r, aAnYcstGA0EO) : fsJiNjAN;
        aXWzg4r.ivfTYNl(this);
        this.vskcqLTQ = new ArrayList();
        this.pz7TsV = null;
    }
}
