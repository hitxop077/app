package com.google.android.gms.internal.mlkit_vision_barcode;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SiyNFU extends S104V {
    public static final long aXYSYCVY;
    public static final long eLbhX59K;
    public static final Unsafe eszJ2B0a;
    public static final long ivfTYNl;
    public static final long osx7Pl0E;
    public static final long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PrivilegedExceptionAction {
        @Override // java.security.PrivilegedExceptionAction
        public final /* bridge */ /* synthetic */ Object run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }
    }

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new MY3jR());
            }
            try {
                eLbhX59K = unsafe.objectFieldOffset(GAJbYy.class.getDeclaredField("gmzPK"));
                aXYSYCVY = unsafe.objectFieldOffset(GAJbYy.class.getDeclaredField("vo5p9AUA"));
                zDWsfFRp = unsafe.objectFieldOffset(GAJbYy.class.getDeclaredField("njNibPNp"));
                ivfTYNl = unsafe.objectFieldOffset(LV4CzgpJ.class.getDeclaredField("eszJ2B0a"));
                osx7Pl0E = unsafe.objectFieldOffset(LV4CzgpJ.class.getDeclaredField("aXYSYCVY"));
                eszJ2B0a = unsafe;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        } catch (PrivilegedActionException e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11.getCause());
        }
    }

    public /* synthetic */ SiyNFU(JnxaAci jnxaAci) {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final LV4CzgpJ aXYSYCVY(GAJbYy gAJbYy, LV4CzgpJ lV4CzgpJ) {
        LV4CzgpJ lV4CzgpJ2;
        do {
            lV4CzgpJ2 = gAJbYy.gmzPK;
            if (lV4CzgpJ == lV4CzgpJ2) {
                break;
            }
        } while (!dUI84(gAJbYy, lV4CzgpJ2, lV4CzgpJ));
        return lV4CzgpJ2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final boolean dUI84(GAJbYy gAJbYy, LV4CzgpJ lV4CzgpJ, LV4CzgpJ lV4CzgpJ2) {
        return SvaBAkIt.eszJ2B0a(eszJ2B0a, gAJbYy, eLbhX59K, lV4CzgpJ, lV4CzgpJ2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final void eLbhX59K(LV4CzgpJ lV4CzgpJ, LV4CzgpJ lV4CzgpJ2) {
        eszJ2B0a.putObject(lV4CzgpJ, osx7Pl0E, lV4CzgpJ2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final DuA2vx eszJ2B0a(GAJbYy gAJbYy, DuA2vx duA2vx) {
        DuA2vx duA2vx2;
        do {
            duA2vx2 = gAJbYy.vo5p9AUA;
            if (duA2vx == duA2vx2) {
                break;
            }
        } while (!ivfTYNl(gAJbYy, duA2vx2, duA2vx));
        return duA2vx2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final boolean ivfTYNl(GAJbYy gAJbYy, DuA2vx duA2vx, DuA2vx duA2vx2) {
        return SvaBAkIt.eszJ2B0a(eszJ2B0a, gAJbYy, aXYSYCVY, duA2vx, duA2vx2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final boolean osx7Pl0E(GAJbYy gAJbYy, Object obj, Object obj2) {
        return SvaBAkIt.eszJ2B0a(eszJ2B0a, gAJbYy, zDWsfFRp, obj, obj2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final void zDWsfFRp(LV4CzgpJ lV4CzgpJ, Thread thread) {
        eszJ2B0a.putObject(lV4CzgpJ, ivfTYNl, thread);
    }
}
