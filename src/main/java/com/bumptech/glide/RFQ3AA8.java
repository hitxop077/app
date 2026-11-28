package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import plbwg9.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements ComponentCallbacks2 {
    public static volatile boolean ca3iT;
    public static volatile RFQ3AA8 zigsCJW;
    public final MY3jR dNE3s;
    public final U080F fdmP9GD;
    public final t113bffj.GU39Hcg gmzPK;
    public final d14g6x.Lx1jI njNibPNp;
    public final hw7y7j.LNd998w vo5p9AUA;
    public final plbwg9.RFQ3AA8 vskcqLTQ;
    public final hw7y7j.AAnYcst xINpNt2d;
    public final N1vNRFSd zYD7SXW6;
    public final List pz7TsV = new ArrayList();
    public W7Cnq5 i2VlO = W7Cnq5.NORMAL;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        m4vzy.GU39Hcg build();
    }

    public RFQ3AA8(Context context, d14g6x.Lx1jI lx1jI, t113bffj.GU39Hcg gU39Hcg, hw7y7j.LNd998w lNd998w, hw7y7j.AAnYcst aAnYcst, U080F u080f, plbwg9.RFQ3AA8 rfq3aa8, int i10, MY3jR mY3jR, Map map, List list, List list2, x74g5hxs.MY3jR mY3jR2, XbU7b xbU7b) {
        this.njNibPNp = lx1jI;
        this.vo5p9AUA = lNd998w;
        this.xINpNt2d = aAnYcst;
        this.gmzPK = gU39Hcg;
        this.fdmP9GD = u080f;
        this.vskcqLTQ = rfq3aa8;
        this.dNE3s = mY3jR;
        this.zYD7SXW6 = new N1vNRFSd(context, aAnYcst, Lx1jI.zDWsfFRp(this, list2, mY3jR2), new as0iydu.W7Cnq5(), mY3jR, map, list, lx1jI, xbU7b, i10);
    }

    public static RFQ3AA8 eLbhX59K(Context context) {
        if (zigsCJW == null) {
            GeneratedAppGlideModule generatedAppGlideModuleZDWsfFRp = zDWsfFRp(context.getApplicationContext());
            synchronized (RFQ3AA8.class) {
                try {
                    if (zigsCJW == null) {
                        eszJ2B0a(context, generatedAppGlideModuleZDWsfFRp);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return zigsCJW;
    }

    public static void eszJ2B0a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (ca3iT) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        ca3iT = true;
        try {
            uTIfLNK0(context, generatedAppGlideModule);
        } finally {
            ca3iT = false;
        }
    }

    public static VVpVRy oyaOvpOs(Context context) {
        return q1ORKN(context).zDWsfFRp(context);
    }

    public static U080F q1ORKN(Context context) {
        wjvz9nzo.Lx1jI.ivfTYNl(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return eLbhX59K(context).qLLw0g();
    }

    public static void rJCQt16(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static void uTIfLNK0(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        uYRSwDm(context, new LNd998w(), generatedAppGlideModule);
    }

    public static void uYRSwDm(Context context, LNd998w lNd998w, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List listAXYSYCVY = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.aXYSYCVY()) {
            listAXYSYCVY = new x74g5hxs.LNd998w(applicationContext).aXYSYCVY();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.eLbhX59K().isEmpty()) {
            Set setELbhX59K = generatedAppGlideModule.eLbhX59K();
            Iterator it2 = listAXYSYCVY.iterator();
            while (it2.hasNext()) {
                x74g5hxs.AAnYcst aAnYcst = (x74g5hxs.AAnYcst) it2.next();
                if (setELbhX59K.contains(aAnYcst.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        aAnYcst.toString();
                    }
                    it2.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it3 = listAXYSYCVY.iterator();
            while (it3.hasNext()) {
                ((x74g5hxs.AAnYcst) it3.next()).getClass().toString();
            }
        }
        lNd998w.eLbhX59K(generatedAppGlideModule != null ? generatedAppGlideModule.zDWsfFRp() : null);
        Iterator it4 = listAXYSYCVY.iterator();
        while (it4.hasNext()) {
            ((x74g5hxs.AAnYcst) it4.next()).eszJ2B0a(applicationContext, lNd998w);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.eszJ2B0a(applicationContext, lNd998w);
        }
        RFQ3AA8 rfq3aa8EszJ2B0a = lNd998w.eszJ2B0a(applicationContext, listAXYSYCVY, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(rfq3aa8EszJ2B0a);
        zigsCJW = rfq3aa8EszJ2B0a;
    }

    public static GeneratedAppGlideModule zDWsfFRp(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            Log.isLoggable("Glide", 5);
            return null;
        } catch (IllegalAccessException e10) {
            rJCQt16(e10);
            return null;
        } catch (InstantiationException e11) {
            rJCQt16(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            rJCQt16(e12);
            return null;
        } catch (InvocationTargetException e13) {
            rJCQt16(e13);
            return null;
        }
    }

    public void aXYSYCVY() {
        wjvz9nzo.Bv3FS.aXYSYCVY();
        this.gmzPK.aXYSYCVY();
        this.vo5p9AUA.aXYSYCVY();
        this.xINpNt2d.aXYSYCVY();
    }

    public plbwg9.RFQ3AA8 dUI84() {
        return this.vskcqLTQ;
    }

    public hw7y7j.AAnYcst ivfTYNl() {
        return this.xINpNt2d;
    }

    public void jAM6dcNA(int i10) {
        wjvz9nzo.Bv3FS.aXYSYCVY();
        synchronized (this.pz7TsV) {
            try {
                Iterator it2 = this.pz7TsV.iterator();
                while (it2.hasNext()) {
                    ((VVpVRy) it2.next()).onTrimMemory(i10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.gmzPK.eszJ2B0a(i10);
        this.vo5p9AUA.eszJ2B0a(i10);
        this.xINpNt2d.eszJ2B0a(i10);
    }

    public boolean mTWLV(as0iydu.JQAVH jqavh) {
        synchronized (this.pz7TsV) {
            try {
                Iterator it2 = this.pz7TsV.iterator();
                while (it2.hasNext()) {
                    if (((VVpVRy) it2.next()).jAM6dcNA(jqavh)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Context oZ7qYn() {
        return this.zYD7SXW6.getBaseContext();
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        aXYSYCVY();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        jAM6dcNA(i10);
    }

    public hw7y7j.LNd998w osx7Pl0E() {
        return this.vo5p9AUA;
    }

    public U080F qLLw0g() {
        return this.fdmP9GD;
    }

    public N1vNRFSd rjljd6i() {
        return this.zYD7SXW6;
    }

    public void rtsRj(VVpVRy vVpVRy) {
        synchronized (this.pz7TsV) {
            try {
                if (!this.pz7TsV.contains(vVpVRy)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.pz7TsV.remove(vVpVRy);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void yxejkub(VVpVRy vVpVRy) {
        synchronized (this.pz7TsV) {
            try {
                if (this.pz7TsV.contains(vVpVRy)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.pz7TsV.add(vVpVRy);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public JQAVH zPJpxWz() {
        return this.zYD7SXW6.rjljd6i();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
