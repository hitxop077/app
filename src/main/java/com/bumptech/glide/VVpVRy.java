package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import plbwg9.Gyx10a;
import plbwg9.O5Z56VT6;
import plbwg9.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy implements ComponentCallbacks2, plbwg9.Bv3FS {
    public boolean ca3iT;
    public final CopyOnWriteArrayList dNE3s;
    public final O5Z56VT6 fdmP9GD;
    public final plbwg9.JQAVH gmzPK;
    public m4vzy.GU39Hcg i2VlO;
    public final com.bumptech.glide.RFQ3AA8 njNibPNp;
    public final plbwg9.AAnYcst pz7TsV;
    public final Context vo5p9AUA;
    public final Runnable vskcqLTQ;
    public final VI3TfJlk xINpNt2d;
    public final Gyx10a zYD7SXW6;
    public boolean zigsCJW;
    public static final m4vzy.GU39Hcg bBHqyf = (m4vzy.GU39Hcg) m4vzy.GU39Hcg.pv6OM(Bitmap.class).oqgjooY();
    public static final m4vzy.GU39Hcg xnFvJEz = (m4vzy.GU39Hcg) m4vzy.GU39Hcg.pv6OM(ufnph8.RFQ3AA8.class).oqgjooY();
    public static final m4vzy.GU39Hcg cOkM2 = (m4vzy.GU39Hcg) ((m4vzy.GU39Hcg) m4vzy.GU39Hcg.nZaGFW(d14g6x.JQAVH.eLbhX59K).e13FQ6(GU39Hcg.LOW)).asrpyB(true);

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VVpVRy vVpVRy = VVpVRy.this;
            vVpVRy.gmzPK.aXYSYCVY(vVpVRy);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements plbwg9.AAnYcst.MY3jR {
        public final Gyx10a eszJ2B0a;

        public RFQ3AA8(Gyx10a gyx10a) {
            this.eszJ2B0a = gyx10a;
        }

        @Override // plbwg9.AAnYcst.MY3jR
        public void eszJ2B0a(boolean z10) {
            if (z10) {
                synchronized (VVpVRy.this) {
                    this.eszJ2B0a.ivfTYNl();
                }
            }
        }
    }

    public VVpVRy(com.bumptech.glide.RFQ3AA8 rfq3aa8, plbwg9.JQAVH jqavh, VI3TfJlk vI3TfJlk, Context context) {
        this(rfq3aa8, jqavh, vI3TfJlk, new Gyx10a(), rfq3aa8.dUI84(), context);
    }

    public Bv3FS aXYSYCVY() {
        return eszJ2B0a(Bitmap.class).eszJ2B0a(bBHqyf);
    }

    public final synchronized void dUI84() {
        try {
            Iterator it2 = this.fdmP9GD.aXYSYCVY().iterator();
            while (it2.hasNext()) {
                osx7Pl0E((as0iydu.JQAVH) it2.next());
            }
            this.fdmP9GD.eszJ2B0a();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public Bv3FS eLbhX59K() {
        return eszJ2B0a(Drawable.class);
    }

    public Bv3FS eszJ2B0a(Class cls) {
        return new Bv3FS(this.njNibPNp, this, cls, this.vo5p9AUA);
    }

    public void ivfTYNl(View view) {
        osx7Pl0E(new AAnYcst(view));
    }

    public synchronized boolean jAM6dcNA(as0iydu.JQAVH jqavh) {
        m4vzy.LNd998w request = jqavh.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.zYD7SXW6.eszJ2B0a(request)) {
            return false;
        }
        this.fdmP9GD.zDWsfFRp(jqavh);
        jqavh.setRequest(null);
        return true;
    }

    public synchronized void mTWLV(m4vzy.GU39Hcg gU39Hcg) {
        this.i2VlO = (m4vzy.GU39Hcg) ((m4vzy.GU39Hcg) gU39Hcg.clone()).aXYSYCVY();
    }

    public List oZ7qYn() {
        return this.dNE3s;
    }

    @Override // plbwg9.Bv3FS
    public synchronized void onDestroy() {
        this.fdmP9GD.onDestroy();
        dUI84();
        this.zYD7SXW6.aXYSYCVY();
        this.gmzPK.eszJ2B0a(this);
        this.gmzPK.eszJ2B0a(this.pz7TsV);
        wjvz9nzo.Bv3FS.c1pvtY(this.vskcqLTQ);
        this.njNibPNp.rtsRj(this);
    }

    @Override // plbwg9.Bv3FS
    public synchronized void onStart() {
        yxejkub();
        this.fdmP9GD.onStart();
    }

    @Override // plbwg9.Bv3FS
    public synchronized void onStop() {
        try {
            this.fdmP9GD.onStop();
            if (this.ca3iT) {
                dUI84();
            } else {
                uYRSwDm();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.zigsCJW) {
            uTIfLNK0();
        }
    }

    public void osx7Pl0E(as0iydu.JQAVH jqavh) {
        if (jqavh == null) {
            return;
        }
        rtsRj(jqavh);
    }

    public synchronized void q1ORKN() {
        this.zYD7SXW6.eLbhX59K();
    }

    public Bv3FS qLLw0g(String str) {
        return eLbhX59K().xAepMXB(str);
    }

    public synchronized void rJCQt16(as0iydu.JQAVH jqavh, m4vzy.LNd998w lNd998w) {
        this.fdmP9GD.eLbhX59K(jqavh);
        this.zYD7SXW6.dUI84(lNd998w);
    }

    public synchronized m4vzy.GU39Hcg rjljd6i() {
        return this.i2VlO;
    }

    public final void rtsRj(as0iydu.JQAVH jqavh) {
        boolean zJAM6dcNA = jAM6dcNA(jqavh);
        m4vzy.LNd998w request = jqavh.getRequest();
        if (zJAM6dcNA || this.njNibPNp.mTWLV(jqavh) || request == null) {
            return;
        }
        jqavh.setRequest(null);
        request.clear();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.zYD7SXW6 + ", treeNode=" + this.xINpNt2d + "}";
    }

    public synchronized void uTIfLNK0() {
        q1ORKN();
        Iterator it2 = this.xINpNt2d.eszJ2B0a().iterator();
        while (it2.hasNext()) {
            ((VVpVRy) it2.next()).q1ORKN();
        }
    }

    public synchronized void uYRSwDm() {
        this.zYD7SXW6.zDWsfFRp();
    }

    public synchronized void yxejkub() {
        this.zYD7SXW6.osx7Pl0E();
    }

    public Bv3FS zDWsfFRp() {
        return eszJ2B0a(ufnph8.RFQ3AA8.class).eszJ2B0a(xnFvJEz);
    }

    public SFMiYa zPJpxWz(Class cls) {
        return this.njNibPNp.rjljd6i().ivfTYNl(cls);
    }

    public VVpVRy(com.bumptech.glide.RFQ3AA8 rfq3aa8, plbwg9.JQAVH jqavh, VI3TfJlk vI3TfJlk, Gyx10a gyx10a, plbwg9.RFQ3AA8 rfq3aa9, Context context) {
        this.fdmP9GD = new O5Z56VT6();
        MY3jR mY3jR = new MY3jR();
        this.vskcqLTQ = mY3jR;
        this.njNibPNp = rfq3aa8;
        this.gmzPK = jqavh;
        this.xINpNt2d = vI3TfJlk;
        this.zYD7SXW6 = gyx10a;
        this.vo5p9AUA = context;
        plbwg9.AAnYcst aAnYcstEszJ2B0a = rfq3aa9.eszJ2B0a(context.getApplicationContext(), new RFQ3AA8(gyx10a));
        this.pz7TsV = aAnYcstEszJ2B0a;
        rfq3aa8.yxejkub(this);
        if (wjvz9nzo.Bv3FS.rtsRj()) {
            wjvz9nzo.Bv3FS.sMxPLer(mY3jR);
        } else {
            jqavh.aXYSYCVY(this);
        }
        jqavh.aXYSYCVY(aAnYcstEszJ2B0a);
        this.dNE3s = new CopyOnWriteArrayList(rfq3aa8.rjljd6i().eLbhX59K());
        mTWLV(rfq3aa8.rjljd6i().zDWsfFRp());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class AAnYcst extends as0iydu.LNd998w {
        public AAnYcst(View view) {
            super(view);
        }

        @Override // as0iydu.JQAVH
        public void onLoadFailed(Drawable drawable) {
        }

        @Override // as0iydu.LNd998w
        public void zDWsfFRp(Drawable drawable) {
        }

        @Override // as0iydu.JQAVH
        public void onResourceReady(Object obj, tef9i2.XbU7b xbU7b) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
