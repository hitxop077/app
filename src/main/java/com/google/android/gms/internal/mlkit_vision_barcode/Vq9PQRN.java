package com.google.android.gms.internal.mlkit_vision_barcode;

import android.content.Context;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Vq9PQRN {
    public static final f5zilcb.W7Cnq5 rtsRj = new f5zilcb.W7Cnq5("AutoZoom");
    public final AtomicBoolean aXYSYCVY;
    public final AYbzSm dUI84;
    public final Object eLbhX59K;
    public final H4Rr41 eszJ2B0a;
    public final ScheduledExecutorService ivfTYNl;
    public H0.N1vNRFSd jAM6dcNA;
    public boolean mTWLV;
    public final String oZ7qYn;
    public final PGzD6265 osx7Pl0E;
    public long q1ORKN;
    public float qLLw0g;
    public int rJCQt16;
    public Executor rjljd6i;
    public long uTIfLNK0;
    public ScheduledFuture uYRSwDm;
    public String yxejkub;
    public final ECK8f zDWsfFRp;
    public float zPJpxWz;

    public Vq9PQRN(Context context, H4Rr41 h4Rr41, String str) {
        SSStvurU.eszJ2B0a();
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(2));
        PGzD6265 pGzD6265EszJ2B0a = Gyx10a.eszJ2B0a();
        AYbzSm aYbzSm = new AYbzSm(context, new B0.VVpVRy(context), new EhjnFU(context, U29Z6dm.zDWsfFRp("scanner-auto-zoom").eLbhX59K()), "scanner-auto-zoom");
        this.eLbhX59K = new Object();
        this.eszJ2B0a = h4Rr41;
        this.aXYSYCVY = new AtomicBoolean(false);
        this.zDWsfFRp = ECK8f.zzz();
        this.ivfTYNl = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
        this.osx7Pl0E = pGzD6265EszJ2B0a;
        this.dUI84 = aYbzSm;
        this.oZ7qYn = str;
        this.rJCQt16 = 1;
        this.zPJpxWz = 1.0f;
        this.qLLw0g = -1.0f;
        this.q1ORKN = pGzD6265EszJ2B0a.eszJ2B0a();
    }

    public static /* bridge */ /* synthetic */ void dUI84(Vq9PQRN vq9PQRN, float f10) {
        synchronized (vq9PQRN.eLbhX59K) {
            vq9PQRN.zPJpxWz = f10;
            vq9PQRN.jAM6dcNA(false);
        }
    }

    public static /* synthetic */ void osx7Pl0E(Vq9PQRN vq9PQRN) {
        ScheduledFuture scheduledFuture;
        synchronized (vq9PQRN.eLbhX59K) {
            try {
                if (vq9PQRN.rJCQt16 == 2 && !vq9PQRN.aXYSYCVY.get() && (scheduledFuture = vq9PQRN.uYRSwDm) != null && !scheduledFuture.isCancelled()) {
                    if (vq9PQRN.zPJpxWz > 1.0f && vq9PQRN.eszJ2B0a() >= vq9PQRN.eszJ2B0a.rjljd6i()) {
                        rtsRj.ivfTYNl("AutoZoom", "Reset zoom = 1");
                        vq9PQRN.q1ORKN(1.0f, SBUCIPYw.SCANNER_AUTO_ZOOM_AUTO_RESET, null);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Vq9PQRN zDWsfFRp(Context context, String str) {
        return new Vq9PQRN(context, H4Rr41.eszJ2B0a, str);
    }

    public final /* synthetic */ Uax1Qkb eLbhX59K(float f10) {
        H0.N1vNRFSd n1vNRFSd = this.jAM6dcNA;
        float fMTWLV = mTWLV(f10);
        D0.LNd998w lNd998w = n1vNRFSd.eszJ2B0a;
        D0.AAnYcst aAnYcst = H0.GU39Hcg.ca3iT;
        if (true != lNd998w.aXYSYCVY().aXYSYCVY(fMTWLV)) {
            fMTWLV = 0.0f;
        }
        return FgkUs1.eszJ2B0a(Float.valueOf(fMTWLV));
    }

    public final long eszJ2B0a() {
        long jConvert;
        synchronized (this.eLbhX59K) {
            jConvert = TimeUnit.MILLISECONDS.convert(this.osx7Pl0E.eszJ2B0a() - this.q1ORKN, TimeUnit.NANOSECONDS);
        }
        return jConvert;
    }

    public final void jAM6dcNA(boolean z10) {
        ScheduledFuture scheduledFuture;
        synchronized (this.eLbhX59K) {
            try {
                this.zDWsfFRp.zzs();
                this.q1ORKN = this.osx7Pl0E.eszJ2B0a();
                if (z10 && (scheduledFuture = this.uYRSwDm) != null) {
                    scheduledFuture.cancel(false);
                    this.uYRSwDm = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final float mTWLV(float f10) {
        float f11 = this.qLLw0g;
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        return (f11 <= 0.0f || f10 <= f11) ? f10 : f11;
    }

    public final void q1ORKN(float f10, SBUCIPYw sBUCIPYw, Mjg9EEu mjg9EEu) {
        synchronized (this.eLbhX59K) {
            try {
                if (this.rjljd6i != null && this.jAM6dcNA != null && this.rJCQt16 == 2) {
                    if (this.aXYSYCVY.compareAndSet(false, true)) {
                        FgkUs1.aXYSYCVY(FgkUs1.eLbhX59K(new S8cdo(this, f10), this.rjljd6i), new GNtmR(this, sBUCIPYw, this.zPJpxWz, mjg9EEu, f10), WEiZIW.eszJ2B0a());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void qLLw0g(float f10) {
        synchronized (this.eLbhX59K) {
            LksRT6.zDWsfFRp(f10 >= 1.0f);
            this.qLLw0g = f10;
        }
    }

    public final void rJCQt16(SBUCIPYw sBUCIPYw, float f10, float f11, Mjg9EEu mjg9EEu) {
        long jConvert;
        if (this.yxejkub != null) {
            HcxteB hcxteB = new HcxteB();
            hcxteB.eszJ2B0a(this.oZ7qYn);
            String str = this.yxejkub;
            str.getClass();
            hcxteB.ivfTYNl(str);
            hcxteB.osx7Pl0E(Float.valueOf(f10));
            hcxteB.eLbhX59K(Float.valueOf(f11));
            synchronized (this.eLbhX59K) {
                jConvert = TimeUnit.MILLISECONDS.convert(this.osx7Pl0E.eszJ2B0a() - this.uTIfLNK0, TimeUnit.NANOSECONDS);
            }
            hcxteB.aXYSYCVY(Long.valueOf(jConvert));
            if (mjg9EEu != null) {
                QUO1U quo1u = new QUO1U();
                quo1u.eLbhX59K(Float.valueOf(mjg9EEu.eLbhX59K()));
                quo1u.ivfTYNl(Float.valueOf(mjg9EEu.ivfTYNl()));
                quo1u.aXYSYCVY(Float.valueOf(mjg9EEu.aXYSYCVY()));
                quo1u.zDWsfFRp(Float.valueOf(mjg9EEu.zDWsfFRp()));
                quo1u.eszJ2B0a(Float.valueOf(0.0f));
                hcxteB.zDWsfFRp(quo1u.osx7Pl0E());
            }
            AYbzSm aYbzSm = this.dUI84;
            W1m5t w1m5t = new W1m5t();
            w1m5t.rjljd6i(hcxteB.oZ7qYn());
            aYbzSm.zDWsfFRp(SDBZv.ivfTYNl(w1m5t), sBUCIPYw);
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0247 A[Catch: all -> 0x0199, TryCatch #0 {all -> 0x0199, blocks: (B:51:0x0188, B:53:0x0196, B:57:0x019c, B:58:0x01c8, B:60:0x01ce, B:63:0x01f7, B:65:0x0206, B:67:0x0215, B:69:0x0220, B:70:0x0245, B:72:0x0247, B:73:0x0264), top: B:82:0x0188, outer: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0247, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void rjljd6i(int i10, Mjg9EEu mjg9EEu) {
        float fOsx7Pl0E;
        synchronized (this.eLbhX59K) {
            try {
                if (this.rJCQt16 != 2) {
                    return;
                }
                if (mjg9EEu.oZ7qYn() && (!this.eszJ2B0a.q1ORKN() || this.eszJ2B0a.aXYSYCVY() <= 0.0f)) {
                    if (!this.mTWLV) {
                        SBUCIPYw sBUCIPYw = SBUCIPYw.SCANNER_AUTO_ZOOM_FIRST_ATTEMPT;
                        float f10 = this.zPJpxWz;
                        rJCQt16(sBUCIPYw, f10, f10, mjg9EEu);
                        this.mTWLV = true;
                    }
                    f5zilcb.W7Cnq5 w7Cnq5 = rtsRj;
                    Locale locale = Locale.getDefault();
                    Float fValueOf = Float.valueOf(mjg9EEu.eLbhX59K());
                    Float fValueOf2 = Float.valueOf(mjg9EEu.ivfTYNl());
                    Float fValueOf3 = Float.valueOf(mjg9EEu.aXYSYCVY());
                    Float fValueOf4 = Float.valueOf(mjg9EEu.zDWsfFRp());
                    Float fValueOf5 = Float.valueOf(0.0f);
                    Integer numValueOf = Integer.valueOf(i10);
                    w7Cnq5.ivfTYNl("AutoZoom", String.format(locale, "Process PredictedArea: [%.2f, %.2f, %.2f, %.2f, %.2f], frameIndex = %d", fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, numValueOf));
                    this.zDWsfFRp.zzt(numValueOf, mjg9EEu);
                    Set setZzw = this.zDWsfFRp.zzw();
                    if (setZzw.size() - 1 > this.eszJ2B0a.oZ7qYn()) {
                        Iterator it2 = setZzw.iterator();
                        int i11 = i10;
                        while (it2.hasNext()) {
                            int iIntValue = ((Integer) it2.next()).intValue();
                            if (i11 > iIntValue) {
                                i11 = iIntValue;
                            }
                        }
                        rtsRj.ivfTYNl("AutoZoom", "Removing recent frameIndex = " + i11);
                        this.zDWsfFRp.zzf(Integer.valueOf(i11));
                    }
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : this.zDWsfFRp.zzu()) {
                        if (((Integer) entry.getKey()).intValue() != i10) {
                            Mjg9EEu mjg9EEu2 = (Mjg9EEu) entry.getValue();
                            if (mjg9EEu2.oZ7qYn() && mjg9EEu.oZ7qYn()) {
                                XFqk1 xFqk1 = new XFqk1(Math.max(mjg9EEu2.eLbhX59K(), mjg9EEu.eLbhX59K()), Math.max(mjg9EEu2.ivfTYNl(), mjg9EEu.ivfTYNl()), Math.min(mjg9EEu2.aXYSYCVY(), mjg9EEu.aXYSYCVY()), Math.min(mjg9EEu2.zDWsfFRp(), mjg9EEu.zDWsfFRp()), 0.0f);
                                fOsx7Pl0E = xFqk1.osx7Pl0E() / ((mjg9EEu2.osx7Pl0E() + mjg9EEu.osx7Pl0E()) - xFqk1.osx7Pl0E());
                            } else {
                                fOsx7Pl0E = 0.0f;
                            }
                            if (fOsx7Pl0E >= this.eszJ2B0a.zDWsfFRp()) {
                                hashSet.add((Integer) entry.getKey());
                            }
                        }
                    }
                    if (hashSet.size() >= this.eszJ2B0a.dUI84() || (this.eszJ2B0a.q1ORKN() && this.eszJ2B0a.eszJ2B0a() <= 0.0f)) {
                        synchronized (this.eLbhX59K) {
                            try {
                                if (eszJ2B0a() >= this.eszJ2B0a.zPJpxWz()) {
                                    Sk4GIh sk4GIhListIterator = ZIAa4n.zzi(Float.valueOf(mjg9EEu.eLbhX59K()), Float.valueOf(mjg9EEu.ivfTYNl()), Float.valueOf(mjg9EEu.aXYSYCVY()), Float.valueOf(mjg9EEu.zDWsfFRp())).listIterator(0);
                                    float f11 = 1.0E9f;
                                    while (sk4GIhListIterator.hasNext()) {
                                        float fELbhX59K = (this.eszJ2B0a.eLbhX59K() / 2.0f) / Math.max(Math.abs(((Float) sk4GIhListIterator.next()).floatValue() - 0.5f), 0.001f);
                                        if (f11 > fELbhX59K) {
                                            f11 = fELbhX59K;
                                        }
                                    }
                                    float fMTWLV = mTWLV(this.zPJpxWz * f11);
                                    if (this.eszJ2B0a.qLLw0g()) {
                                        float f12 = this.zPJpxWz;
                                        float f13 = (fMTWLV - f12) / f12;
                                        if (f13 > this.eszJ2B0a.ivfTYNl() || f13 < (-this.eszJ2B0a.osx7Pl0E())) {
                                            rtsRj.ivfTYNl("AutoZoom", "Going to set zoom = " + fMTWLV);
                                            q1ORKN(fMTWLV, SBUCIPYw.SCANNER_AUTO_ZOOM_AUTO_ZOOM, mjg9EEu);
                                        } else {
                                            rtsRj.ivfTYNl("AutoZoom", "Auto zoom to " + fMTWLV + " is filtered by threshold");
                                            this.q1ORKN = this.osx7Pl0E.eszJ2B0a();
                                        }
                                    } else {
                                        rtsRj.ivfTYNl("AutoZoom", "Going to set zoom = " + fMTWLV);
                                        q1ORKN(fMTWLV, SBUCIPYw.SCANNER_AUTO_ZOOM_AUTO_ZOOM, mjg9EEu);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void uTIfLNK0() {
        synchronized (this.eLbhX59K) {
            try {
                int i10 = this.rJCQt16;
                if (i10 != 2 && i10 != 4) {
                    jAM6dcNA(true);
                    this.uYRSwDm = this.ivfTYNl.scheduleWithFixedDelay(new Runnable() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.STpyeugG
                        @Override // java.lang.Runnable
                        public final void run() {
                            Vq9PQRN.osx7Pl0E(this.njNibPNp);
                        }
                    }, 500L, 500L, TimeUnit.MILLISECONDS);
                    if (this.rJCQt16 == 1) {
                        this.yxejkub = UUID.randomUUID().toString();
                        this.uTIfLNK0 = this.osx7Pl0E.eszJ2B0a();
                        this.mTWLV = false;
                        SBUCIPYw sBUCIPYw = SBUCIPYw.SCANNER_AUTO_ZOOM_START;
                        float f10 = this.zPJpxWz;
                        rJCQt16(sBUCIPYw, f10, f10, null);
                    } else {
                        SBUCIPYw sBUCIPYw2 = SBUCIPYw.SCANNER_AUTO_ZOOM_RESUME;
                        float f11 = this.zPJpxWz;
                        rJCQt16(sBUCIPYw2, f11, f11, null);
                    }
                    this.rJCQt16 = 2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void uYRSwDm(boolean z10) {
        synchronized (this.eLbhX59K) {
            try {
                int i10 = this.rJCQt16;
                if (i10 != 1 && i10 != 4) {
                    jAM6dcNA(true);
                    if (z10) {
                        if (!this.mTWLV) {
                            SBUCIPYw sBUCIPYw = SBUCIPYw.SCANNER_AUTO_ZOOM_FIRST_ATTEMPT;
                            float f10 = this.zPJpxWz;
                            rJCQt16(sBUCIPYw, f10, f10, null);
                        }
                        SBUCIPYw sBUCIPYw2 = SBUCIPYw.SCANNER_AUTO_ZOOM_SCAN_SUCCESS;
                        float f11 = this.zPJpxWz;
                        rJCQt16(sBUCIPYw2, f11, f11, null);
                    } else {
                        SBUCIPYw sBUCIPYw3 = SBUCIPYw.SCANNER_AUTO_ZOOM_SCAN_FAILED;
                        float f12 = this.zPJpxWz;
                        rJCQt16(sBUCIPYw3, f12, f12, null);
                    }
                    this.mTWLV = false;
                    this.rJCQt16 = 1;
                    this.yxejkub = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void yxejkub(H0.N1vNRFSd n1vNRFSd, Executor executor) {
        this.jAM6dcNA = n1vNRFSd;
        this.rjljd6i = executor;
    }

    public final void zPJpxWz() {
        synchronized (this.eLbhX59K) {
            try {
                if (this.rJCQt16 == 4) {
                    return;
                }
                uYRSwDm(false);
                this.ivfTYNl.shutdown();
                this.rJCQt16 = 4;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
