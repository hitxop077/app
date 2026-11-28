package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BcXKTU implements EfnyevO {
    public static final OhhnIqrf aXYSYCVY = new ROakya();
    public final OhhnIqrf eszJ2B0a;

    public BcXKTU() {
        OhhnIqrf ohhnIqrf;
        ZTkvew3 zTkvew3EszJ2B0a = ZTkvew3.eszJ2B0a();
        try {
            ohhnIqrf = (OhhnIqrf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            ohhnIqrf = aXYSYCVY;
        }
        CPitRVD cPitRVD = new CPitRVD(zTkvew3EszJ2B0a, ohhnIqrf);
        TPlO3.aXYSYCVY(cPitRVD, "messageInfoFactory");
        this.eszJ2B0a = cPitRVD;
    }

    public static boolean aXYSYCVY(Ctz0A ctz0A) {
        return ctz0A.eszJ2B0a() == 1;
    }

    @Override // com.google.android.gms.internal.icing.EfnyevO
    public final GJpNs6 eszJ2B0a(Class cls) {
        FOuNY.rjljd6i(cls);
        Ctz0A ctz0AELbhX59K = this.eszJ2B0a.eLbhX59K(cls);
        if (ctz0AELbhX59K.zza()) {
            return VX4rr.class.isAssignableFrom(cls) ? IvVqPzQ.aXYSYCVY(FOuNY.eLbhX59K(), Kuh1mAB7.eszJ2B0a(), ctz0AELbhX59K.zzb()) : IvVqPzQ.aXYSYCVY(FOuNY.eszJ2B0a(), Kuh1mAB7.aXYSYCVY(), ctz0AELbhX59K.zzb());
        }
        if (VX4rr.class.isAssignableFrom(cls)) {
            return aXYSYCVY(ctz0AELbhX59K) ? CpUzy.oZ7qYn(cls, ctz0AELbhX59K, PI2oT3rO.aXYSYCVY(), PNhZ1c.zDWsfFRp(), FOuNY.eLbhX59K(), Kuh1mAB7.eszJ2B0a(), FjjWA4N.aXYSYCVY()) : CpUzy.oZ7qYn(cls, ctz0AELbhX59K, PI2oT3rO.aXYSYCVY(), PNhZ1c.zDWsfFRp(), FOuNY.eLbhX59K(), null, FjjWA4N.aXYSYCVY());
        }
        return aXYSYCVY(ctz0AELbhX59K) ? CpUzy.oZ7qYn(cls, ctz0AELbhX59K, PI2oT3rO.eszJ2B0a(), PNhZ1c.eLbhX59K(), FOuNY.eszJ2B0a(), Kuh1mAB7.aXYSYCVY(), FjjWA4N.eszJ2B0a()) : CpUzy.oZ7qYn(cls, ctz0AELbhX59K, PI2oT3rO.eszJ2B0a(), PNhZ1c.eLbhX59K(), FOuNY.aXYSYCVY(), null, FjjWA4N.eszJ2B0a());
    }
}
