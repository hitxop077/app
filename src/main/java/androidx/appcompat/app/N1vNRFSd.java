package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public static RFQ3AA8 njNibPNp = new RFQ3AA8(new LNd998w());
    public static int vo5p9AUA = -100;
    public static p4g65ppv.JQAVH gmzPK = null;
    public static p4g65ppv.JQAVH zYD7SXW6 = null;
    public static Boolean xINpNt2d = null;
    public static boolean fdmP9GD = false;
    public static final androidx.collection.AAnYcst vskcqLTQ = new androidx.collection.AAnYcst();
    public static final Object pz7TsV = new Object();
    public static final Object dNE3s = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public static void aXYSYCVY(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }

        public static LocaleList eszJ2B0a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static LocaleList eszJ2B0a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Executor {
        public final Executor gmzPK;
        public final Object njNibPNp = new Object();
        public final Queue vo5p9AUA = new ArrayDeque();
        public Runnable zYD7SXW6;

        public RFQ3AA8(Executor executor) {
            this.gmzPK = executor;
        }

        public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, Runnable runnable) {
            rfq3aa8.getClass();
            try {
                runnable.run();
            } finally {
                rfq3aa8.aXYSYCVY();
            }
        }

        public void aXYSYCVY() {
            synchronized (this.njNibPNp) {
                try {
                    Runnable runnable = (Runnable) this.vo5p9AUA.poll();
                    this.zYD7SXW6 = runnable;
                    if (runnable != null) {
                        this.gmzPK.execute(runnable);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.njNibPNp) {
                try {
                    this.vo5p9AUA.add(new Runnable() { // from class: androidx.appcompat.app.XbU7b
                        @Override // java.lang.Runnable
                        public final void run() {
                            N1vNRFSd.RFQ3AA8.eszJ2B0a(this.njNibPNp, runnable);
                        }
                    });
                    if (this.zYD7SXW6 == null) {
                        aXYSYCVY();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static boolean c1pvtY(Context context) {
        if (xINpNt2d == null) {
            try {
                Bundle bundle = AppLocalesMetadataHolderService.eszJ2B0a(context).metaData;
                if (bundle != null) {
                    xINpNt2d = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                xINpNt2d = Boolean.FALSE;
            }
        }
        return xINpNt2d.booleanValue();
    }

    public static void dUI84() {
        synchronized (pz7TsV) {
            try {
                Iterator it2 = vskcqLTQ.iterator();
                while (it2.hasNext()) {
                    N1vNRFSd n1vNRFSd = (N1vNRFSd) ((WeakReference) it2.next()).get();
                    if (n1vNRFSd != null) {
                        n1vNRFSd.osx7Pl0E();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void eLbhX59K(Context context) {
        rrOpSI(context);
        fdmP9GD = true;
    }

    public static void egsKh(N1vNRFSd n1vNRFSd) {
        synchronized (pz7TsV) {
            try {
                Iterator it2 = vskcqLTQ.iterator();
                while (it2.hasNext()) {
                    N1vNRFSd n1vNRFSd2 = (N1vNRFSd) ((WeakReference) it2.next()).get();
                    if (n1vNRFSd2 == n1vNRFSd || n1vNRFSd2 == null) {
                        it2.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void hOK23P5(final Context context) {
        if (c1pvtY(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (fdmP9GD) {
                    return;
                }
                njNibPNp.execute(new Runnable() { // from class: androidx.appcompat.app.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        N1vNRFSd.eLbhX59K(context);
                    }
                });
                return;
            }
            synchronized (dNE3s) {
                try {
                    p4g65ppv.JQAVH jqavh = gmzPK;
                    if (jqavh == null) {
                        if (zYD7SXW6 == null) {
                            zYD7SXW6 = p4g65ppv.JQAVH.aXYSYCVY(ypmo8tp.W7Cnq5.aXYSYCVY(context));
                        }
                        if (zYD7SXW6.ivfTYNl()) {
                        } else {
                            gmzPK = zYD7SXW6;
                        }
                    } else if (!jqavh.equals(zYD7SXW6)) {
                        p4g65ppv.JQAVH jqavh2 = gmzPK;
                        zYD7SXW6 = jqavh2;
                        ypmo8tp.W7Cnq5.eszJ2B0a(context, jqavh2.dUI84());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static Object jAM6dcNA() {
        Context contextUYRSwDm;
        Iterator it2 = vskcqLTQ.iterator();
        while (it2.hasNext()) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) ((WeakReference) it2.next()).get();
            if (n1vNRFSd != null && (contextUYRSwDm = n1vNRFSd.uYRSwDm()) != null) {
                return contextUYRSwDm.getSystemService("locale");
            }
        }
        return null;
    }

    public static p4g65ppv.JQAVH oyaOvpOs() {
        return gmzPK;
    }

    public static N1vNRFSd qLLw0g(Dialog dialog, androidx.appcompat.app.RFQ3AA8 rfq3aa8) {
        return new AppCompatDelegateImpl(dialog, rfq3aa8);
    }

    public static void rrOpSI(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (uTIfLNK0().ivfTYNl()) {
                    String strAXYSYCVY = ypmo8tp.W7Cnq5.aXYSYCVY(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        AAnYcst.aXYSYCVY(systemService, MY3jR.eszJ2B0a(strAXYSYCVY));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    public static void sgXstV(int i10) {
        if ((i10 == -1 || i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3) && vo5p9AUA != i10) {
            vo5p9AUA = i10;
            dUI84();
        }
    }

    public static p4g65ppv.JQAVH uTIfLNK0() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objJAM6dcNA = jAM6dcNA();
            if (objJAM6dcNA != null) {
                return p4g65ppv.JQAVH.rjljd6i(AAnYcst.eszJ2B0a(objJAM6dcNA));
            }
        } else {
            p4g65ppv.JQAVH jqavh = gmzPK;
            if (jqavh != null) {
                return jqavh;
            }
        }
        return p4g65ppv.JQAVH.zDWsfFRp();
    }

    public static int yxejkub() {
        return vo5p9AUA;
    }

    public static void z3luKc(N1vNRFSd n1vNRFSd) {
        synchronized (pz7TsV) {
            egsKh(n1vNRFSd);
        }
    }

    public static void zDWsfFRp(N1vNRFSd n1vNRFSd) {
        synchronized (pz7TsV) {
            egsKh(n1vNRFSd);
            vskcqLTQ.add(new WeakReference(n1vNRFSd));
        }
    }

    public static N1vNRFSd zPJpxWz(Activity activity, androidx.appcompat.app.RFQ3AA8 rfq3aa8) {
        return new AppCompatDelegateImpl(activity, rfq3aa8);
    }

    public abstract void aNB31q(Toolbar toolbar);

    public abstract void bsO5Vo();

    public abstract boolean ceTXybVl(int i10);

    public abstract void d3penA(int i10);

    public abstract void eImdmIyv(Configuration configuration);

    public abstract void eTQUrp();

    public abstract void f4bPf(View view);

    public abstract void fIz14cTt(int i10);

    public abstract void fk0tr();

    public abstract void gA0EO();

    public abstract void ivfTYNl(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void jdF33N(Bundle bundle);

    public abstract nozcevf.AAnYcst m7KrVcu(nozcevf.AAnYcst.MY3jR mY3jR);

    public abstract void mK94T(Bundle bundle);

    public abstract androidx.appcompat.app.MY3jR.AAnYcst mTWLV();

    public abstract void myMyVU(View view, ViewGroup.LayoutParams layoutParams);

    public abstract ActionBar n84TFkA9();

    public abstract void nyeBEo(Bundle bundle);

    public abstract boolean osx7Pl0E();

    public abstract View q1ORKN(int i10);

    public abstract int rJCQt16();

    public Context rjljd6i(Context context) {
        oZ7qYn(context);
        return context;
    }

    public abstract MenuInflater rtsRj();

    public abstract void sMxPLer();

    public abstract void sVizei(CharSequence charSequence);

    public abstract Context uYRSwDm();

    public abstract void wtGiK9b();

    public void oZ7qYn(Context context) {
    }

    public void ydGaB1bU(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }
}
