package com.google.android.gms.internal.mlkit_vision_barcode;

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
/* JADX INFO: loaded from: classes.dex */
public final class AYbzSm {
    public static final Ctz0A q1ORKN = Ctz0A.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    public static ZIAa4n qLLw0g;
    public final String aXYSYCVY;
    public final String dUI84;
    public final OnA77TW eLbhX59K;
    public final String eszJ2B0a;
    public final Task ivfTYNl;
    public final int oZ7qYn;
    public final Task osx7Pl0E;
    public final B0.VVpVRy zDWsfFRp;
    public final Map rjljd6i = new HashMap();
    public final Map zPJpxWz = new HashMap();

    public AYbzSm(Context context, final B0.VVpVRy vVpVRy, OnA77TW onA77TW, String str) {
        this.eszJ2B0a = context.getPackageName();
        this.aXYSYCVY = B0.RFQ3AA8.eszJ2B0a(context);
        this.zDWsfFRp = vVpVRy;
        this.eLbhX59K = onA77TW;
        YMR2Hx.eszJ2B0a();
        this.dUI84 = str;
        this.ivfTYNl = B0.W7Cnq5.eszJ2B0a().aXYSYCVY(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.YyteyjS
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.njNibPNp.aXYSYCVY();
            }
        });
        B0.W7Cnq5 w7Cnq5EszJ2B0a = B0.W7Cnq5.eszJ2B0a();
        Objects.requireNonNull(vVpVRy);
        this.osx7Pl0E = w7Cnq5EszJ2B0a.aXYSYCVY(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.PE2vz0kR
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return vVpVRy.eszJ2B0a();
            }
        });
        Ctz0A ctz0A = q1ORKN;
        this.oZ7qYn = ctz0A.containsKey(str) ? DynamiteModule.eLbhX59K(context, (String) ctz0A.get(str)) : -1;
    }

    public static long eszJ2B0a(List list, double d10) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    public static synchronized ZIAa4n rjljd6i() {
        try {
            ZIAa4n zIAa4n = qLLw0g;
            if (zIAa4n != null) {
                return zIAa4n;
            }
            p4g65ppv.JQAVH jqavhEszJ2B0a = p4g65ppv.XbU7b.eszJ2B0a(Resources.getSystem().getConfiguration());
            BcXKTU bcXKTU = new BcXKTU();
            for (int i10 = 0; i10 < jqavhEszJ2B0a.osx7Pl0E(); i10++) {
                bcXKTU.ivfTYNl(B0.RFQ3AA8.aXYSYCVY(jqavhEszJ2B0a.eLbhX59K(i10)));
            }
            ZIAa4n zIAa4nDUI84 = bcXKTU.dUI84();
            qLLw0g = zIAa4nDUI84;
            return zIAa4nDUI84;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final /* synthetic */ String aXYSYCVY() {
        return f5zilcb.JQAVH.eszJ2B0a().aXYSYCVY(this.dUI84);
    }

    public final /* synthetic */ void dUI84(SBUCIPYw sBUCIPYw, H0.Lx1jI lx1jI) {
        LzHtV lzHtV = (LzHtV) this.zPJpxWz.get(sBUCIPYw);
        if (lzHtV != null) {
            for (Object obj : lzHtV.zzw()) {
                ArrayList arrayList = new ArrayList(lzHtV.zze(obj));
                Collections.sort(arrayList);
                LyrCVI lyrCVI = new LyrCVI();
                Iterator it2 = arrayList.iterator();
                long jLongValue = 0;
                while (it2.hasNext()) {
                    jLongValue += ((Long) it2.next()).longValue();
                }
                lyrCVI.eszJ2B0a(Long.valueOf(jLongValue / ((long) arrayList.size())));
                lyrCVI.eLbhX59K(Long.valueOf(eszJ2B0a(arrayList, 100.0d)));
                lyrCVI.osx7Pl0E(Long.valueOf(eszJ2B0a(arrayList, 75.0d)));
                lyrCVI.zDWsfFRp(Long.valueOf(eszJ2B0a(arrayList, 50.0d)));
                lyrCVI.aXYSYCVY(Long.valueOf(eszJ2B0a(arrayList, 25.0d)));
                lyrCVI.ivfTYNl(Long.valueOf(eszJ2B0a(arrayList, 0.0d)));
                ivfTYNl(lx1jI.eszJ2B0a(obj, arrayList.size(), lyrCVI.dUI84()), sBUCIPYw, zPJpxWz());
            }
            this.zPJpxWz.remove(sBUCIPYw);
        }
    }

    public final /* synthetic */ void eLbhX59K(PRSqf pRSqf, SBUCIPYw sBUCIPYw, String str) {
        pRSqf.zDWsfFRp(sBUCIPYw);
        String strAXYSYCVY = pRSqf.aXYSYCVY();
        Do6pME6L do6pME6L = new Do6pME6L();
        do6pME6L.aXYSYCVY(this.eszJ2B0a);
        do6pME6L.eLbhX59K(this.aXYSYCVY);
        do6pME6L.oZ7qYn(rjljd6i());
        do6pME6L.dUI84(Boolean.TRUE);
        do6pME6L.q1ORKN(strAXYSYCVY);
        do6pME6L.zPJpxWz(str);
        do6pME6L.rjljd6i(this.osx7Pl0E.jAM6dcNA() ? (String) this.osx7Pl0E.uYRSwDm() : this.zDWsfFRp.eszJ2B0a());
        do6pME6L.zDWsfFRp(10);
        do6pME6L.qLLw0g(Integer.valueOf(this.oZ7qYn));
        pRSqf.eLbhX59K(do6pME6L);
        this.eLbhX59K.eszJ2B0a(pRSqf);
    }

    public final void ivfTYNl(final PRSqf pRSqf, final SBUCIPYw sBUCIPYw, final String str) {
        B0.W7Cnq5.zDWsfFRp().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.M8XAB7gM
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.eLbhX59K(pRSqf, sBUCIPYw, str);
            }
        });
    }

    public final /* synthetic */ void oZ7qYn(final SBUCIPYw sBUCIPYw, Object obj, long j10, final H0.Lx1jI lx1jI) {
        if (!this.zPJpxWz.containsKey(sBUCIPYw)) {
            this.zPJpxWz.put(sBUCIPYw, ECK8f.zzz());
        }
        ((LzHtV) this.zPJpxWz.get(sBUCIPYw)).zzt(obj, Long.valueOf(j10));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (qLLw0g(sBUCIPYw, jElapsedRealtime, 30L)) {
            this.rjljd6i.put(sBUCIPYw, Long.valueOf(jElapsedRealtime));
            B0.W7Cnq5.zDWsfFRp().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.Ne38DS
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.dUI84(sBUCIPYw, lx1jI);
                }
            });
        }
    }

    public final void osx7Pl0E(AqSRMSe aqSRMSe, SBUCIPYw sBUCIPYw) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (qLLw0g(sBUCIPYw, jElapsedRealtime, 30L)) {
            this.rjljd6i.put(sBUCIPYw, Long.valueOf(jElapsedRealtime));
            ivfTYNl(aqSRMSe.zza(), sBUCIPYw, zPJpxWz());
        }
    }

    public final boolean qLLw0g(SBUCIPYw sBUCIPYw, long j10, long j11) {
        return this.rjljd6i.get(sBUCIPYw) == null || j10 - ((Long) this.rjljd6i.get(sBUCIPYw)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    public final void zDWsfFRp(PRSqf pRSqf, SBUCIPYw sBUCIPYw) {
        ivfTYNl(pRSqf, sBUCIPYw, zPJpxWz());
    }

    public final String zPJpxWz() {
        if (this.ivfTYNl.jAM6dcNA()) {
            return (String) this.ivfTYNl.uYRSwDm();
        }
        return f5zilcb.JQAVH.eszJ2B0a().aXYSYCVY(this.dUI84);
    }
}
