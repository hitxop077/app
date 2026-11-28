package com.google.android.gms.internal.mlkit_vision_text_common;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U9qpao {
    public static final O0DWnU q1ORKN = O0DWnU.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    public static QChIE25g qLLw0g;
    public final String aXYSYCVY;
    public final String dUI84;
    public final LiQxZ8 eLbhX59K;
    public final String eszJ2B0a;
    public final Task ivfTYNl;
    public final int oZ7qYn;
    public final Task osx7Pl0E;
    public final B0.VVpVRy zDWsfFRp;
    public final Map rjljd6i = new HashMap();
    public final Map zPJpxWz = new HashMap();

    public U9qpao(Context context, final B0.VVpVRy vVpVRy, LiQxZ8 liQxZ8, String str) {
        this.eszJ2B0a = context.getPackageName();
        this.aXYSYCVY = B0.RFQ3AA8.eszJ2B0a(context);
        this.zDWsfFRp = vVpVRy;
        this.eLbhX59K = liQxZ8;
        HcxteB.eszJ2B0a();
        this.dUI84 = str;
        this.ivfTYNl = B0.W7Cnq5.eszJ2B0a().aXYSYCVY(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.YyEXxj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.njNibPNp.aXYSYCVY();
            }
        });
        B0.W7Cnq5 w7Cnq5EszJ2B0a = B0.W7Cnq5.eszJ2B0a();
        Objects.requireNonNull(vVpVRy);
        this.osx7Pl0E = w7Cnq5EszJ2B0a.aXYSYCVY(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.DGR3YH
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return vVpVRy.eszJ2B0a();
            }
        });
        O0DWnU o0DWnU = q1ORKN;
        this.oZ7qYn = o0DWnU.containsKey(str) ? DynamiteModule.eLbhX59K(context, (String) o0DWnU.get(str)) : -1;
    }

    public static long eszJ2B0a(List list, double d10) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    public static synchronized QChIE25g rjljd6i() {
        try {
            QChIE25g qChIE25g = qLLw0g;
            if (qChIE25g != null) {
                return qChIE25g;
            }
            p4g65ppv.JQAVH jqavhEszJ2B0a = p4g65ppv.XbU7b.eszJ2B0a(Resources.getSystem().getConfiguration());
            RNKsLmd rNKsLmd = new RNKsLmd();
            for (int i10 = 0; i10 < jqavhEszJ2B0a.osx7Pl0E(); i10++) {
                rNKsLmd.eszJ2B0a(B0.RFQ3AA8.aXYSYCVY(jqavhEszJ2B0a.eLbhX59K(i10)));
            }
            QChIE25g qChIE25gAXYSYCVY = rNKsLmd.aXYSYCVY();
            qLLw0g = qChIE25gAXYSYCVY;
            return qChIE25gAXYSYCVY;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final /* synthetic */ String aXYSYCVY() {
        return f5zilcb.JQAVH.eszJ2B0a().aXYSYCVY(this.dUI84);
    }

    public final /* synthetic */ void dUI84(Wk92Wgca wk92Wgca, L0.AXWzg4r aXWzg4r) {
        CWlPQz9u cWlPQz9u = (CWlPQz9u) this.zPJpxWz.get(wk92Wgca);
        if (cWlPQz9u != null) {
            for (Object obj : cWlPQz9u.zzo()) {
                ArrayList arrayList = new ArrayList(cWlPQz9u.zzc(obj));
                Collections.sort(arrayList);
                AQgXmd6m aQgXmd6m = new AQgXmd6m();
                Iterator it2 = arrayList.iterator();
                long jLongValue = 0;
                while (it2.hasNext()) {
                    jLongValue += ((Long) it2.next()).longValue();
                }
                aQgXmd6m.eszJ2B0a(Long.valueOf(jLongValue / ((long) arrayList.size())));
                aQgXmd6m.eLbhX59K(Long.valueOf(eszJ2B0a(arrayList, 100.0d)));
                aQgXmd6m.osx7Pl0E(Long.valueOf(eszJ2B0a(arrayList, 75.0d)));
                aQgXmd6m.zDWsfFRp(Long.valueOf(eszJ2B0a(arrayList, 50.0d)));
                aQgXmd6m.aXYSYCVY(Long.valueOf(eszJ2B0a(arrayList, 25.0d)));
                aQgXmd6m.ivfTYNl(Long.valueOf(eszJ2B0a(arrayList, 0.0d)));
                ivfTYNl(aXWzg4r.eszJ2B0a(obj, arrayList.size(), aQgXmd6m.dUI84()), wk92Wgca, zPJpxWz());
            }
            this.zPJpxWz.remove(wk92Wgca);
        }
    }

    public final /* synthetic */ void eLbhX59K(R2PfpT r2PfpT, Wk92Wgca wk92Wgca, String str) {
        r2PfpT.eLbhX59K(wk92Wgca);
        String strAXYSYCVY = r2PfpT.aXYSYCVY();
        Dr1V6Z2y dr1V6Z2y = new Dr1V6Z2y();
        dr1V6Z2y.aXYSYCVY(this.eszJ2B0a);
        dr1V6Z2y.eLbhX59K(this.aXYSYCVY);
        dr1V6Z2y.oZ7qYn(rjljd6i());
        dr1V6Z2y.dUI84(Boolean.TRUE);
        dr1V6Z2y.q1ORKN(strAXYSYCVY);
        dr1V6Z2y.zPJpxWz(str);
        dr1V6Z2y.rjljd6i(this.osx7Pl0E.jAM6dcNA() ? (String) this.osx7Pl0E.uYRSwDm() : this.zDWsfFRp.eszJ2B0a());
        dr1V6Z2y.zDWsfFRp(10);
        dr1V6Z2y.qLLw0g(Integer.valueOf(this.oZ7qYn));
        r2PfpT.zDWsfFRp(dr1V6Z2y);
        this.eLbhX59K.eszJ2B0a(r2PfpT);
    }

    public final void ivfTYNl(final R2PfpT r2PfpT, final Wk92Wgca wk92Wgca, final String str) {
        B0.W7Cnq5.zDWsfFRp().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.JAqdjbz
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.eLbhX59K(r2PfpT, wk92Wgca, str);
            }
        });
    }

    public final /* synthetic */ void oZ7qYn(final Wk92Wgca wk92Wgca, Object obj, long j10, final L0.AXWzg4r aXWzg4r) {
        if (!this.zPJpxWz.containsKey(wk92Wgca)) {
            this.zPJpxWz.put(wk92Wgca, VI3TfJlk.zzp());
        }
        ((CWlPQz9u) this.zPJpxWz.get(wk92Wgca)).zzm(obj, Long.valueOf(j10));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (qLLw0g(wk92Wgca, jElapsedRealtime, 30L)) {
            this.rjljd6i.put(wk92Wgca, Long.valueOf(jElapsedRealtime));
            B0.W7Cnq5.zDWsfFRp().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.FjZwupG8
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.dUI84(wk92Wgca, aXWzg4r);
                }
            });
        }
    }

    public final void osx7Pl0E(NirTNuLI nirTNuLI, Wk92Wgca wk92Wgca) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (qLLw0g(wk92Wgca, jElapsedRealtime, 30L)) {
            this.rjljd6i.put(wk92Wgca, Long.valueOf(jElapsedRealtime));
            ivfTYNl(nirTNuLI.zza(), wk92Wgca, zPJpxWz());
        }
    }

    public final boolean qLLw0g(Wk92Wgca wk92Wgca, long j10, long j11) {
        return this.rjljd6i.get(wk92Wgca) == null || j10 - ((Long) this.rjljd6i.get(wk92Wgca)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    public final void zDWsfFRp(R2PfpT r2PfpT, Wk92Wgca wk92Wgca) {
        ivfTYNl(r2PfpT, wk92Wgca, zPJpxWz());
    }

    public final String zPJpxWz() {
        if (this.ivfTYNl.jAM6dcNA()) {
            return (String) this.ivfTYNl.uYRSwDm();
        }
        return f5zilcb.JQAVH.eszJ2B0a().aXYSYCVY(this.dUI84);
    }
}
