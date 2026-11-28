package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AfGFIA {
    public static final HicDZW rjljd6i = HicDZW.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    public final String aXYSYCVY;
    public final String dUI84;
    public final PGzD6265 eLbhX59K;
    public final String eszJ2B0a;
    public final Task ivfTYNl;
    public final int oZ7qYn;
    public final Task osx7Pl0E;
    public final B0.VVpVRy zDWsfFRp;

    public AfGFIA(Context context, final B0.VVpVRy vVpVRy, PGzD6265 pGzD6265, String str) {
        new HashMap();
        new HashMap();
        this.eszJ2B0a = context.getPackageName();
        this.aXYSYCVY = B0.RFQ3AA8.eszJ2B0a(context);
        this.zDWsfFRp = vVpVRy;
        this.eLbhX59K = pGzD6265;
        BgOcqi.eszJ2B0a();
        this.dUI84 = str;
        this.ivfTYNl = B0.W7Cnq5.eszJ2B0a().aXYSYCVY(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.EY5bX
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.njNibPNp.eszJ2B0a();
            }
        });
        B0.W7Cnq5 w7Cnq5EszJ2B0a = B0.W7Cnq5.eszJ2B0a();
        Objects.requireNonNull(vVpVRy);
        this.osx7Pl0E = w7Cnq5EszJ2B0a.aXYSYCVY(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.Qq2TyU2J
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return vVpVRy.eszJ2B0a();
            }
        });
        HicDZW hicDZW = rjljd6i;
        this.oZ7qYn = hicDZW.containsKey(str) ? DynamiteModule.eLbhX59K(context, (String) hicDZW.get(str)) : -1;
    }

    public final /* synthetic */ String eszJ2B0a() {
        return f5zilcb.JQAVH.eszJ2B0a().aXYSYCVY(this.dUI84);
    }
}
