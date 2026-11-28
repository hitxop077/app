package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ArqY6z extends VX4rr implements LzHtV {
    private static final ArqY6z zzj;
    private int zzb;
    private boolean zze;
    private int zzf;
    private String zzg = "";
    private Db8eU7XV zzh = VX4rr.q1ORKN();
    private Db8eU7XV zzi = VX4rr.q1ORKN();

    static {
        ArqY6z arqY6z = new ArqY6z();
        zzj = arqY6z;
        VX4rr.eLbhX59K(ArqY6z.class, arqY6z);
    }

    public static ArqY6z mTWLV() {
        return zzj;
    }

    @Override // com.google.android.gms.internal.icing.VX4rr
    public final Object eszJ2B0a(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return VX4rr.zDWsfFRp(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001ဇ\u0000\u0002င\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", EzDLb.class, "zzi", EzDLb.class});
        }
        if (i11 == 3) {
            return new ArqY6z();
        }
        MHwrO mHwrO = null;
        if (i11 == 4) {
            return new DuA2vx(mHwrO);
        }
        if (i11 != 5) {
            return null;
        }
        return zzj;
    }

    public final boolean uTIfLNK0() {
        return this.zze;
    }

    public final int uYRSwDm() {
        return this.zzf;
    }

    public final String yxejkub() {
        return this.zzg;
    }
}
