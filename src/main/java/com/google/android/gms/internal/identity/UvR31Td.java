package com.google.android.gms.internal.identity;

import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import g2e9ul.BgOcqi;
import jcwfs78.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UvR31Td extends BgOcqi {
    public final RNKsLmd njNibPNp;

    public UvR31Td(RNKsLmd rNKsLmd) {
        this.njNibPNp = rNKsLmd;
    }

    public final /* synthetic */ RNKsLmd ahxwvx7() {
        return this.njNibPNp;
    }

    public final void ivfTYNl() {
        this.njNibPNp.zza().eszJ2B0a();
    }

    public final UvR31Td jcL6PiUV(Lx1jI lx1jI) {
        this.njNibPNp.aXYSYCVY(lx1jI);
        return this;
    }

    @Override // g2e9ul.FsJiNjAN
    public final void pRC4y(LocationResult locationResult) {
        this.njNibPNp.zza().eLbhX59K(new I1KGSb0S(this, locationResult));
    }

    @Override // g2e9ul.FsJiNjAN
    public final void ydGaB1bU(LocationAvailability locationAvailability) {
        this.njNibPNp.zza().eLbhX59K(new UjGBKKw(this, locationAvailability));
    }

    @Override // g2e9ul.FsJiNjAN
    public final void zDWsfFRp() {
        this.njNibPNp.zza().eLbhX59K(new QChIE25g(this));
    }
}
