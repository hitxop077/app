package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class L6ItbIS implements MsY3Fb1M {
    public static L6ItbIS eLbhX59K;
    public final ContentObserver aXYSYCVY;
    public final Context eszJ2B0a;

    public L6ItbIS() {
        this.eszJ2B0a = null;
        this.aXYSYCVY = null;
    }

    public static synchronized void aXYSYCVY() {
        Context context;
        try {
            L6ItbIS l6ItbIS = eLbhX59K;
            if (l6ItbIS != null && (context = l6ItbIS.eszJ2B0a) != null && l6ItbIS.aXYSYCVY != null) {
                context.getContentResolver().unregisterContentObserver(eLbhX59K.aXYSYCVY);
            }
            eLbhX59K = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static L6ItbIS eszJ2B0a(Context context) {
        L6ItbIS l6ItbIS;
        synchronized (L6ItbIS.class) {
            try {
                if (eLbhX59K == null) {
                    eLbhX59K = fc6oya3h.W7Cnq5.aXYSYCVY(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new L6ItbIS(context) : new L6ItbIS();
                }
                l6ItbIS = eLbhX59K;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return l6ItbIS;
    }

    public final /* synthetic */ String eLbhX59K(String str) {
        return PiBgHC.eszJ2B0a(this.eszJ2B0a.getContentResolver(), str, null);
    }

    @Override // com.google.android.gms.internal.measurement.MsY3Fb1M
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public final String dUI84(final String str) {
        Context context = this.eszJ2B0a;
        if (context != null && !BdD6v.aXYSYCVY(context)) {
            try {
                return (String) MoZI6DVe.eszJ2B0a(new U8IuGi0() { // from class: com.google.android.gms.internal.measurement.YPuLKyXn
                    @Override // com.google.android.gms.internal.measurement.U8IuGi0
                    public final Object zza() {
                        return this.eszJ2B0a.eLbhX59K(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException unused) {
            }
        }
        return null;
    }

    public L6ItbIS(Context context) {
        this.eszJ2B0a = context;
        UyXz6Ev uyXz6Ev = new UyXz6Ev(this, null);
        this.aXYSYCVY = uyXz6Ev;
        context.getContentResolver().registerContentObserver(VvllXs.eszJ2B0a, true, uyXz6Ev);
    }
}
