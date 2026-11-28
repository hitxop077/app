package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SiyNFU extends VX4rr implements LzHtV {
    private static final SiyNFU zzi;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private Db8eU7XV zzg = VX4rr.q1ORKN();
    private ArqY6z zzh;

    static {
        SiyNFU siyNFU = new SiyNFU();
        zzi = siyNFU;
        VX4rr.eLbhX59K(SiyNFU.class, siyNFU);
    }

    @Override // com.google.android.gms.internal.icing.VX4rr
    public final Object eszJ2B0a(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return VX4rr.zDWsfFRp(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg", EzDLb.class, "zzh"});
        }
        if (i11 == 3) {
            return new SiyNFU();
        }
        MHwrO mHwrO = null;
        if (i11 == 4) {
            return new I8loLBkM(mHwrO);
        }
        if (i11 != 5) {
            return null;
        }
        return zzi;
    }
}
