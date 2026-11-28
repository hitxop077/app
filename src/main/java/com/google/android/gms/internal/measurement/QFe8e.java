package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QFe8e {
    public static final Object oZ7qYn = new Object();
    public static final AtomicInteger qLLw0g;
    public static volatile Vaeqw rjljd6i;
    public static U7YhE89I zPJpxWz;
    public final String aXYSYCVY;
    public volatile boolean dUI84;
    public Object eLbhX59K;
    public final WywG0aI eszJ2B0a;
    public volatile Object ivfTYNl;
    public final boolean osx7Pl0E;
    public volatile int zDWsfFRp;

    static {
        new AtomicReference();
        zPJpxWz = new U7YhE89I(new TtSjNo() { // from class: com.google.android.gms.internal.measurement.Z0E0Z
            @Override // com.google.android.gms.internal.measurement.TtSjNo
            public final boolean zza() {
                return QFe8e.uYRSwDm();
            }
        });
        qLLw0g = new AtomicInteger();
    }

    public static /* synthetic */ QFe8e aXYSYCVY(WywG0aI wywG0aI, String str, Double d10, boolean z10) {
        return new DztMZac(wywG0aI, str, d10, true);
    }

    public static /* synthetic */ QFe8e eLbhX59K(WywG0aI wywG0aI, String str, Long l10, boolean z10) {
        return new FUFQHvXg(wywG0aI, str, l10, true);
    }

    public static /* synthetic */ QFe8e eszJ2B0a(WywG0aI wywG0aI, String str, Boolean bool, boolean z10) {
        return new NZ3tK(wywG0aI, str, bool, true);
    }

    public static void q1ORKN(final Context context) {
        if (rjljd6i != null || context == null) {
            return;
        }
        Object obj = oZ7qYn;
        synchronized (obj) {
            try {
                if (rjljd6i == null) {
                    synchronized (obj) {
                        try {
                            Vaeqw vaeqw = rjljd6i;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (vaeqw == null || vaeqw.eszJ2B0a() != context) {
                                if (vaeqw != null) {
                                    KOcix7AQ.zDWsfFRp();
                                    D04vrp.eLbhX59K();
                                    L6ItbIS.aXYSYCVY();
                                }
                                rjljd6i = new WU4rYI(context, com.google.common.base.IMpOqqn.eszJ2B0a(new com.google.common.base.RkdvoZ() { // from class: com.google.android.gms.internal.measurement.HhNhs
                                    @Override // com.google.common.base.RkdvoZ
                                    public final Object get() {
                                        return EIrKRl7y.MY3jR.eszJ2B0a(context);
                                    }
                                }));
                                qLLw0g.incrementAndGet();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static void uTIfLNK0() {
        qLLw0g.incrementAndGet();
    }

    public static /* synthetic */ boolean uYRSwDm() {
        return true;
    }

    public static /* synthetic */ QFe8e zDWsfFRp(WywG0aI wywG0aI, String str, String str2, boolean z10) {
        return new AZpXlk8(wywG0aI, str, str2, true);
    }

    public final Object dUI84(Vaeqw vaeqw) {
        com.google.common.base.GU39Hcg gU39Hcg;
        WywG0aI wywG0aI = this.eszJ2B0a;
        if (!wywG0aI.ivfTYNl && ((gU39Hcg = wywG0aI.rjljd6i) == null || ((Boolean) gU39Hcg.apply(vaeqw.eszJ2B0a())).booleanValue())) {
            L6ItbIS l6ItbISEszJ2B0a = L6ItbIS.eszJ2B0a(vaeqw.eszJ2B0a());
            WywG0aI wywG0aI2 = this.eszJ2B0a;
            Object objDUI84 = l6ItbISEszJ2B0a.dUI84(wywG0aI2.ivfTYNl ? null : rjljd6i(wywG0aI2.eLbhX59K));
            if (objDUI84 != null) {
                return oZ7qYn(objDUI84);
            }
        }
        return null;
    }

    public abstract Object oZ7qYn(Object obj);

    /* JADX WARN: Code duplicated, block: B:34:0x007c A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:8:0x001c, B:10:0x0020, B:12:0x0029, B:14:0x0039, B:20:0x0055, B:22:0x0060, B:35:0x0080, B:38:0x0088, B:39:0x008d, B:40:0x0091, B:25:0x0067, B:34:0x007c, B:28:0x006e, B:31:0x0075, B:41:0x0095), top: B:47:0x001c }] */
    public final Object osx7Pl0E() {
        Object objZPJpxWz;
        if (!this.osx7Pl0E) {
            com.google.common.base.O5Z56VT6.oyaOvpOs(zPJpxWz.eszJ2B0a(this.aXYSYCVY), "Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.");
        }
        int i10 = qLLw0g.get();
        if (this.zDWsfFRp < i10) {
            synchronized (this) {
                try {
                    if (this.zDWsfFRp < i10) {
                        Vaeqw vaeqw = rjljd6i;
                        com.google.common.base.U080F u080fAbsent = com.google.common.base.U080F.absent();
                        String strEszJ2B0a = null;
                        if (vaeqw != null) {
                            u080fAbsent = (com.google.common.base.U080F) vaeqw.aXYSYCVY().get();
                            if (u080fAbsent.isPresent()) {
                                GYgUjW6 gYgUjW6 = (GYgUjW6) u080fAbsent.get();
                                WywG0aI wywG0aI = this.eszJ2B0a;
                                strEszJ2B0a = gYgUjW6.eszJ2B0a(wywG0aI.aXYSYCVY, wywG0aI.eszJ2B0a, wywG0aI.zDWsfFRp, this.aXYSYCVY);
                            }
                        }
                        com.google.common.base.O5Z56VT6.oyaOvpOs(vaeqw != null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        if (this.eszJ2B0a.osx7Pl0E) {
                            objZPJpxWz = dUI84(vaeqw);
                            if (objZPJpxWz == null && (objZPJpxWz = zPJpxWz(vaeqw)) == null) {
                                objZPJpxWz = yxejkub();
                            }
                        } else {
                            objZPJpxWz = zPJpxWz(vaeqw);
                            if (objZPJpxWz == null && (objZPJpxWz = dUI84(vaeqw)) == null) {
                                objZPJpxWz = yxejkub();
                            }
                        }
                        if (u080fAbsent.isPresent()) {
                            objZPJpxWz = strEszJ2B0a == null ? yxejkub() : oZ7qYn(strEszJ2B0a);
                        }
                        this.ivfTYNl = objZPJpxWz;
                        this.zDWsfFRp = i10;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.ivfTYNl;
    }

    public final String qLLw0g() {
        return rjljd6i(this.eszJ2B0a.zDWsfFRp);
    }

    public final String rjljd6i(String str) {
        if (str != null && str.isEmpty()) {
            return this.aXYSYCVY;
        }
        return str + this.aXYSYCVY;
    }

    public final Object yxejkub() {
        return this.eLbhX59K;
    }

    public final Object zPJpxWz(Vaeqw vaeqw) {
        MsY3Fb1M msY3Fb1MAXYSYCVY;
        Object objDUI84;
        if (this.eszJ2B0a.aXYSYCVY == null) {
            msY3Fb1MAXYSYCVY = D04vrp.aXYSYCVY(vaeqw.eszJ2B0a(), this.eszJ2B0a.eszJ2B0a, new Runnable() { // from class: com.google.android.gms.internal.measurement.CzMj7lJ
                @Override // java.lang.Runnable
                public final void run() {
                    QFe8e.uTIfLNK0();
                }
            });
        } else if (QLQNwrw.aXYSYCVY(vaeqw.eszJ2B0a(), this.eszJ2B0a.aXYSYCVY)) {
            msY3Fb1MAXYSYCVY = this.eszJ2B0a.oZ7qYn ? KOcix7AQ.eszJ2B0a(vaeqw.eszJ2B0a().getContentResolver(), TjMcvU.eszJ2B0a(TjMcvU.aXYSYCVY(vaeqw.eszJ2B0a(), this.eszJ2B0a.aXYSYCVY.getLastPathSegment())), new Runnable() { // from class: com.google.android.gms.internal.measurement.CzMj7lJ
                @Override // java.lang.Runnable
                public final void run() {
                    QFe8e.uTIfLNK0();
                }
            }) : KOcix7AQ.eszJ2B0a(vaeqw.eszJ2B0a().getContentResolver(), this.eszJ2B0a.aXYSYCVY, new Runnable() { // from class: com.google.android.gms.internal.measurement.CzMj7lJ
                @Override // java.lang.Runnable
                public final void run() {
                    QFe8e.uTIfLNK0();
                }
            });
        } else {
            msY3Fb1MAXYSYCVY = null;
        }
        if (msY3Fb1MAXYSYCVY == null || (objDUI84 = msY3Fb1MAXYSYCVY.dUI84(qLLw0g())) == null) {
            return null;
        }
        return oZ7qYn(objDUI84);
    }

    public QFe8e(WywG0aI wywG0aI, String str, Object obj, boolean z10) {
        this.zDWsfFRp = -1;
        String str2 = wywG0aI.eszJ2B0a;
        if (str2 == null && wywG0aI.aXYSYCVY == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str2 != null && wywG0aI.aXYSYCVY != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.eszJ2B0a = wywG0aI;
        this.aXYSYCVY = str;
        this.eLbhX59K = obj;
        this.osx7Pl0E = z10;
        this.dUI84 = false;
    }
}
