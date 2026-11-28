package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VvCWING {
    public static final OCAzv q1ORKN = OCAzv.zzc("optional-module-barcode", HKdYpEQOaC.NHxzOOINrH);
    public static VGS72NY qLLw0g;
    public final String aXYSYCVY;
    public final String dUI84;
    public final GUko5pr eLbhX59K;
    public final String eszJ2B0a;
    public final Task ivfTYNl;
    public final int oZ7qYn;
    public final Task osx7Pl0E;
    public final B0.VVpVRy zDWsfFRp;
    public final Map rjljd6i = new HashMap();
    public final Map zPJpxWz = new HashMap();

    public VvCWING(Context context, final B0.VVpVRy vVpVRy, GUko5pr gUko5pr, String str) {
        this.eszJ2B0a = context.getPackageName();
        this.aXYSYCVY = B0.RFQ3AA8.eszJ2B0a(context);
        this.zDWsfFRp = vVpVRy;
        this.eLbhX59K = gUko5pr;
        DTIDQgE.eszJ2B0a();
        this.dUI84 = str;
        this.ivfTYNl = B0.W7Cnq5.eszJ2B0a().aXYSYCVY(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_common.Pp7Xv6vv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.njNibPNp.eszJ2B0a();
            }
        });
        B0.W7Cnq5 w7Cnq5EszJ2B0a = B0.W7Cnq5.eszJ2B0a();
        vVpVRy.getClass();
        this.osx7Pl0E = w7Cnq5EszJ2B0a.aXYSYCVY(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_common.I4xWns
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return vVpVRy.eszJ2B0a();
            }
        });
        OCAzv oCAzv = q1ORKN;
        this.oZ7qYn = oCAzv.containsKey(str) ? DynamiteModule.eLbhX59K(context, (String) oCAzv.get(str)) : -1;
    }

    public static synchronized VGS72NY zDWsfFRp() {
        try {
            VGS72NY vgs72ny = qLLw0g;
            if (vgs72ny != null) {
                return vgs72ny;
            }
            p4g65ppv.JQAVH jqavhEszJ2B0a = p4g65ppv.XbU7b.eszJ2B0a(Resources.getSystem().getConfiguration());
            V1NyTkH v1NyTkH = new V1NyTkH();
            for (int i10 = 0; i10 < jqavhEszJ2B0a.osx7Pl0E(); i10++) {
                v1NyTkH.eLbhX59K(B0.RFQ3AA8.aXYSYCVY(jqavhEszJ2B0a.eLbhX59K(i10)));
            }
            VGS72NY vgs72nyZDWsfFRp = v1NyTkH.zDWsfFRp();
            qLLw0g = vgs72nyZDWsfFRp;
            return vgs72nyZDWsfFRp;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final /* synthetic */ void aXYSYCVY(UqxrpY uqxrpY, MsY3Fb1M msY3Fb1M, String str) {
        uqxrpY.eLbhX59K(msY3Fb1M);
        String strEszJ2B0a = uqxrpY.eszJ2B0a();
        EknO3 eknO3 = new EknO3();
        eknO3.aXYSYCVY(this.eszJ2B0a);
        eknO3.eLbhX59K(this.aXYSYCVY);
        eknO3.oZ7qYn(zDWsfFRp());
        eknO3.dUI84(Boolean.TRUE);
        eknO3.q1ORKN(strEszJ2B0a);
        eknO3.zPJpxWz(str);
        eknO3.rjljd6i(this.osx7Pl0E.jAM6dcNA() ? (String) this.osx7Pl0E.uYRSwDm() : this.zDWsfFRp.eszJ2B0a());
        eknO3.zDWsfFRp(10);
        eknO3.qLLw0g(Integer.valueOf(this.oZ7qYn));
        uqxrpY.zDWsfFRp(eknO3);
        this.eLbhX59K.eszJ2B0a(uqxrpY);
    }

    public final void eLbhX59K(LNzHhbfh lNzHhbfh, final MsY3Fb1M msY3Fb1M) {
        OSWQdga oSWQdga;
        IN53Wicu iN53Wicu;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.rjljd6i.get(msY3Fb1M) != null && jElapsedRealtime - ((Long) this.rjljd6i.get(msY3Fb1M)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.rjljd6i.put(msY3Fb1M, Long.valueOf(jElapsedRealtime));
        int i10 = lNzHhbfh.eszJ2B0a;
        int i11 = lNzHhbfh.aXYSYCVY;
        int i12 = lNzHhbfh.eLbhX59K;
        int i13 = lNzHhbfh.zDWsfFRp;
        int i14 = lNzHhbfh.ivfTYNl;
        long j10 = lNzHhbfh.osx7Pl0E;
        int i15 = lNzHhbfh.dUI84;
        VxC6IxVA vxC6IxVA = new VxC6IxVA();
        if (i10 == -1) {
            oSWQdga = OSWQdga.BITMAP;
        } else if (i10 == 35) {
            oSWQdga = OSWQdga.YUV_420_888;
        } else if (i10 == 842094169) {
            oSWQdga = OSWQdga.YV12;
        } else if (i10 != 16) {
            oSWQdga = i10 != 17 ? OSWQdga.UNKNOWN_FORMAT : OSWQdga.NV21;
        } else {
            oSWQdga = OSWQdga.NV16;
        }
        vxC6IxVA.zDWsfFRp(oSWQdga);
        if (i11 == 1) {
            iN53Wicu = IN53Wicu.BITMAP;
        } else if (i11 == 2) {
            iN53Wicu = IN53Wicu.BYTEARRAY;
        } else if (i11 != 3) {
            iN53Wicu = i11 != 4 ? IN53Wicu.ANDROID_MEDIA_IMAGE : IN53Wicu.FILEPATH;
        } else {
            iN53Wicu = IN53Wicu.BYTEBUFFER;
        }
        vxC6IxVA.osx7Pl0E(iN53Wicu);
        vxC6IxVA.eLbhX59K(Integer.valueOf(i12));
        vxC6IxVA.ivfTYNl(Integer.valueOf(i13));
        vxC6IxVA.dUI84(Integer.valueOf(i14));
        vxC6IxVA.aXYSYCVY(Long.valueOf(j10));
        vxC6IxVA.oZ7qYn(Integer.valueOf(i15));
        UpCEL upCELZPJpxWz = vxC6IxVA.zPJpxWz();
        QZbqw9bE qZbqw9bE = new QZbqw9bE();
        qZbqw9bE.zDWsfFRp(upCELZPJpxWz);
        final UqxrpY uqxrpYIvfTYNl = KWmkxbj.ivfTYNl(qZbqw9bE);
        final String strAXYSYCVY = this.ivfTYNl.jAM6dcNA() ? (String) this.ivfTYNl.uYRSwDm() : f5zilcb.JQAVH.eszJ2B0a().aXYSYCVY(this.dUI84);
        B0.W7Cnq5.zDWsfFRp().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_vision_common.PH21eun
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.aXYSYCVY(uqxrpYIvfTYNl, msY3Fb1M, strAXYSYCVY);
            }
        });
    }

    public final /* synthetic */ String eszJ2B0a() {
        return f5zilcb.JQAVH.eszJ2B0a().aXYSYCVY(this.dUI84);
    }
}
