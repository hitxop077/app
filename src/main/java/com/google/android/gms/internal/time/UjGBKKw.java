package com.google.android.gms.internal.time;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class UjGBKKw {
    public static final UjGBKKw ivfTYNl = new UjGBKKw(new Object() { // from class: com.google.android.gms.internal.time.ZKBAd
    });
    public Task aXYSYCVY;
    public int eLbhX59K;
    public final Object eszJ2B0a = new Object();
    public final ZKBAd zDWsfFRp;

    public UjGBKKw(ZKBAd zKBAd) {
        Objects.requireNonNull(zKBAd);
        this.zDWsfFRp = zKBAd;
    }

    public static UjGBKKw eLbhX59K() {
        return ivfTYNl;
    }

    public static /* synthetic */ Task eszJ2B0a(UjGBKKw ujGBKKw, VI3TfJlk vI3TfJlk, Task task) {
        if (task.jAM6dcNA()) {
            return a4dh7ol.Lx1jI.osx7Pl0E(new I1KGSb0S(ujGBKKw, (LksRT6) task.uYRSwDm(), new Jg4Z0Io9(OQ2mkx.eszJ2B0a(), Db8eU7XV.eszJ2B0a("ShareableTimeSignalSupplierAdapter"))));
        }
        vI3TfJlk.zzb();
        synchronized (ujGBKKw.eszJ2B0a) {
            ujGBKKw.aXYSYCVY = null;
            ujGBKKw.eLbhX59K = 0;
        }
        return B7egvu.eszJ2B0a(task);
    }

    public static /* bridge */ /* synthetic */ boolean ivfTYNl(UjGBKKw ujGBKKw) {
        synchronized (ujGBKKw.eszJ2B0a) {
            try {
                int i10 = ujGBKKw.eLbhX59K - 1;
                ujGBKKw.eLbhX59K = i10;
                if (i10 != 0) {
                    return false;
                }
                ujGBKKw.aXYSYCVY = null;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Task aXYSYCVY(Context context) {
        synchronized (this.eszJ2B0a) {
            try {
                Task task = this.aXYSYCVY;
                if (task != null) {
                    this.eLbhX59K++;
                    return task.q1ORKN(OQ2mkx.eszJ2B0a(), new a4dh7ol.RFQ3AA8() { // from class: com.google.android.gms.internal.time.EY5bX
                        @Override // a4dh7ol.RFQ3AA8
                        public final Object eszJ2B0a(Task task2) {
                            UjGBKKw ujGBKKw = UjGBKKw.ivfTYNl;
                            return task2.jAM6dcNA() ? a4dh7ol.Lx1jI.osx7Pl0E((I1KGSb0S) task2.uYRSwDm()) : B7egvu.eszJ2B0a(task2);
                        }
                    });
                }
                final HicDZW hicDZW = new HicDZW(context.getApplicationContext(), HicDZW.mTWLV);
                this.eLbhX59K = 1;
                Task taskQ1ORKN = hicDZW.eszJ2B0a().q1ORKN(OQ2mkx.eszJ2B0a(), new a4dh7ol.RFQ3AA8() { // from class: com.google.android.gms.internal.time.Qq2TyU2J
                    @Override // a4dh7ol.RFQ3AA8
                    public final Object eszJ2B0a(Task task2) {
                        return UjGBKKw.eszJ2B0a(this.eszJ2B0a, hicDZW, task2);
                    }
                });
                this.aXYSYCVY = taskQ1ORKN;
                return taskQ1ORKN.q1ORKN(OQ2mkx.eszJ2B0a(), new a4dh7ol.RFQ3AA8() { // from class: com.google.android.gms.internal.time.AfGFIA
                    @Override // a4dh7ol.RFQ3AA8
                    public final Object eszJ2B0a(Task task2) {
                        UjGBKKw ujGBKKw = UjGBKKw.ivfTYNl;
                        return task2.jAM6dcNA() ? a4dh7ol.Lx1jI.osx7Pl0E((I1KGSb0S) task2.uYRSwDm()) : B7egvu.eszJ2B0a(task2);
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        String str;
        synchronized (this.eszJ2B0a) {
            str = "ShareableTimeSignalSupplierManager{shareableSimpleClientInitializerFactory=" + String.valueOf(this.zDWsfFRp) + ", createShareableTimeSignalSupplierAdapterTask=" + String.valueOf(this.aXYSYCVY) + ", usageCount=" + this.eLbhX59K + "}";
        }
        return str;
    }
}
