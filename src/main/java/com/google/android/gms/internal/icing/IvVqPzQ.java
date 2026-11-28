package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IvVqPzQ implements GJpNs6 {
    public final MNBnd aXYSYCVY;
    public final boolean eLbhX59K;
    public final HUwff eszJ2B0a;
    public final BgOcqi zDWsfFRp;

    public IvVqPzQ(MNBnd mNBnd, BgOcqi bgOcqi, HUwff hUwff) {
        this.aXYSYCVY = mNBnd;
        this.eLbhX59K = bgOcqi.eszJ2B0a(hUwff);
        this.zDWsfFRp = bgOcqi;
        this.eszJ2B0a = hUwff;
    }

    public static IvVqPzQ aXYSYCVY(MNBnd mNBnd, BgOcqi bgOcqi, HUwff hUwff) {
        return new IvVqPzQ(mNBnd, bgOcqi, hUwff);
    }

    @Override // com.google.android.gms.internal.icing.GJpNs6
    public final boolean eLbhX59K(Object obj, Object obj2) {
        if (!this.aXYSYCVY.aXYSYCVY(obj).equals(this.aXYSYCVY.aXYSYCVY(obj2))) {
            return false;
        }
        if (!this.eLbhX59K) {
            return true;
        }
        this.zDWsfFRp.aXYSYCVY(obj);
        this.zDWsfFRp.aXYSYCVY(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.icing.GJpNs6
    public final int eszJ2B0a(Object obj) {
        int iHashCode = this.aXYSYCVY.aXYSYCVY(obj).hashCode();
        if (!this.eLbhX59K) {
            return iHashCode;
        }
        this.zDWsfFRp.aXYSYCVY(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.icing.GJpNs6
    public final void zDWsfFRp(Object obj, Object obj2) {
        FOuNY.osx7Pl0E(this.aXYSYCVY, obj, obj2);
        if (this.eLbhX59K) {
            FOuNY.ivfTYNl(this.zDWsfFRp, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.icing.GJpNs6
    public final void zze(Object obj) {
        this.aXYSYCVY.eLbhX59K(obj);
        this.zDWsfFRp.eLbhX59K(obj);
    }
}
