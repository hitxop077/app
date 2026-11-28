package com.google.android.gms.internal.identity;

import a4dh7ol.HicDZW;
import jcwfs78.Gyx10a;
import jcwfs78.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa implements Gyx10a, RNKsLmd {
    public Lx1jI aXYSYCVY;
    public boolean eLbhX59K = true;
    public final VVpVRy eszJ2B0a;
    public final /* synthetic */ U080F zDWsfFRp;

    public SFMiYa(U080F u080f, Lx1jI lx1jI, VVpVRy vVpVRy) {
        this.zDWsfFRp = u080f;
        this.aXYSYCVY = lx1jI;
        this.eszJ2B0a = vVpVRy;
    }

    @Override // com.google.android.gms.internal.identity.RNKsLmd
    public final synchronized void aXYSYCVY(Lx1jI lx1jI) {
        Lx1jI lx1jI2 = this.aXYSYCVY;
        if (lx1jI2 != lx1jI) {
            lx1jI2.eszJ2B0a();
            this.aXYSYCVY = lx1jI;
        }
    }

    @Override // jcwfs78.Gyx10a
    public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) {
        Lx1jI.MY3jR mY3jRAXYSYCVY;
        boolean z10;
        CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
        HicDZW hicDZW = (HicDZW) obj2;
        synchronized (this) {
            mY3jRAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
            z10 = this.eLbhX59K;
            this.aXYSYCVY.eszJ2B0a();
        }
        if (mY3jRAXYSYCVY == null) {
            hicDZW.eLbhX59K(Boolean.FALSE);
        } else {
            this.eszJ2B0a.eszJ2B0a(cWlPQz9u, mY3jRAXYSYCVY, z10, hicDZW);
        }
    }

    @Override // com.google.android.gms.internal.identity.RNKsLmd
    public final void eszJ2B0a() {
        Lx1jI.MY3jR mY3jRAXYSYCVY;
        synchronized (this) {
            this.eLbhX59K = false;
            mY3jRAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
        }
        if (mY3jRAXYSYCVY != null) {
            this.zDWsfFRp.jAM6dcNA(mY3jRAXYSYCVY, 2441);
        }
    }

    @Override // com.google.android.gms.internal.identity.RNKsLmd
    public final synchronized Lx1jI zza() {
        return this.aXYSYCVY;
    }
}
