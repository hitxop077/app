package com.google.android.gms.internal.icing;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VI3TfJlk {
    public static volatile U080F aXYSYCVY;
    public static final Object eszJ2B0a = new Object();
    public static final AtomicReference eLbhX59K = new AtomicReference();
    public static final NUIvmoc zDWsfFRp = new NUIvmoc(SFMiYa.eszJ2B0a);
    public static final AtomicInteger ivfTYNl = new AtomicInteger();

    public static void eszJ2B0a(final Context context) {
        synchronized (eszJ2B0a) {
            try {
                U080F u080f = aXYSYCVY;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (u080f == null || u080f.eszJ2B0a() != context) {
                    Bv3FS.eszJ2B0a();
                    Gyx10a.eszJ2B0a();
                    aXYSYCVY = new Lx1jI(context, Jg4Z0Io9.eszJ2B0a(new AXWzg4r(context) { // from class: com.google.android.gms.internal.icing.VVpVRy
                        public final Context eszJ2B0a;

                        {
                            this.eszJ2B0a = context;
                        }
                    }));
                    ivfTYNl.incrementAndGet();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
