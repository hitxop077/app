package com.google.android.gms.internal.identity;

import a4dh7ol.HicDZW;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.collection.ZQB7k;
import com.google.android.gms.common.Feature;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;
import f5zilcb.LNd998w;
import f5zilcb.N1vNRFSd;
import g2e9ul.UjGBKKw;
import java.util.Objects;
import jcwfs78.Lx1jI;
import jcwfs78.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CWlPQz9u extends N1vNRFSd {
    public final ZQB7k iAc5tE;
    public final ZQB7k jjhZYMmG;
    public final ZQB7k mmRtg;
    public final ZQB7k xDFeab8G;

    public CWlPQz9u(Context context, Looper looper, LNd998w lNd998w, jcwfs78.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa) {
        super(context, looper, 23, lNd998w, n1vNRFSd, sFMiYa);
        this.mmRtg = new ZQB7k();
        this.iAc5tE = new ZQB7k();
        this.jjhZYMmG = new ZQB7k();
        this.xDFeab8G = new ZQB7k();
    }

    public final void asrpyB(RNKsLmd rNKsLmd, LocationRequest locationRequest, HicDZW hicDZW) {
        UvR31Td uvR31Td;
        Lx1jI lx1jIZza = rNKsLmd.zza();
        Lx1jI.MY3jR mY3jRAXYSYCVY = lx1jIZza.aXYSYCVY();
        Objects.requireNonNull(mY3jRAXYSYCVY);
        boolean zPGHyP = pGHyP(UjGBKKw.zPJpxWz);
        synchronized (this.iAc5tE) {
            try {
                UvR31Td uvR31Td2 = (UvR31Td) this.iAc5tE.get(mY3jRAXYSYCVY);
                if (uvR31Td2 == null || zPGHyP) {
                    UvR31Td uvR31Td3 = new UvR31Td(rNKsLmd);
                    this.iAc5tE.put(mY3jRAXYSYCVY, uvR31Td3);
                    uvR31Td = uvR31Td3;
                } else {
                    uvR31Td2.jcL6PiUV(lx1jIZza);
                    uvR31Td = uvR31Td2;
                    uvR31Td2 = null;
                }
                if (zPGHyP) {
                    ((FjjWA4N) ceTXybVl()).fxjjp3L(zzee.q1ORKN(uvR31Td2, uvR31Td, mY3jRAXYSYCVY.eszJ2B0a()), locationRequest, new ZKBAd(null, hicDZW));
                } else {
                    ((FjjWA4N) ceTXybVl()).rGuJugJ(new zzei(1, zzeg.qLLw0g(null, locationRequest), null, uvR31Td, null, new AliKj1I(hicDZW, uvR31Td), mY3jRAXYSYCVY.eszJ2B0a()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void ax4dV(RNKsLmd rNKsLmd, LocationRequest locationRequest, HicDZW hicDZW) {
        YcaGN ycaGN;
        Lx1jI lx1jIZza = rNKsLmd.zza();
        Lx1jI.MY3jR mY3jRAXYSYCVY = lx1jIZza.aXYSYCVY();
        Objects.requireNonNull(mY3jRAXYSYCVY);
        boolean zPGHyP = pGHyP(UjGBKKw.zPJpxWz);
        synchronized (this.mmRtg) {
            try {
                YcaGN ycaGN2 = (YcaGN) this.mmRtg.get(mY3jRAXYSYCVY);
                if (ycaGN2 == null || zPGHyP) {
                    YcaGN ycaGN3 = new YcaGN(rNKsLmd);
                    this.mmRtg.put(mY3jRAXYSYCVY, ycaGN3);
                    ycaGN = ycaGN3;
                } else {
                    ycaGN2.jcL6PiUV(lx1jIZza);
                    ycaGN = ycaGN2;
                    ycaGN2 = null;
                }
                if (zPGHyP) {
                    ((FjjWA4N) ceTXybVl()).fxjjp3L(zzee.qLLw0g(ycaGN2, ycaGN, mY3jRAXYSYCVY.eszJ2B0a()), locationRequest, new ZKBAd(null, hicDZW));
                } else {
                    ((FjjWA4N) ceTXybVl()).rGuJugJ(new zzei(1, zzeg.qLLw0g(null, locationRequest), ycaGN, null, null, new AfGFIA(hicDZW, ycaGN), mY3jRAXYSYCVY.eszJ2B0a()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof FjjWA4N ? (FjjWA4N) iInterfaceQueryLocalInterface : new ZIAa4n(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Feature[] eTQUrp() {
        return UjGBKKw.mTWLV;
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean jNLC3lHE() {
        return true;
    }

    public final void k1RnCK1W(Lx1jI.MY3jR mY3jR, boolean z10, HicDZW hicDZW) {
        synchronized (this.mmRtg) {
            try {
                YcaGN ycaGN = (YcaGN) this.mmRtg.remove(mY3jR);
                if (ycaGN == null) {
                    hicDZW.eLbhX59K(Boolean.FALSE);
                    return;
                }
                ycaGN.zDWsfFRp();
                if (!z10) {
                    hicDZW.eLbhX59K(Boolean.TRUE);
                } else if (pGHyP(UjGBKKw.zPJpxWz)) {
                    FjjWA4N fjjWA4N = (FjjWA4N) ceTXybVl();
                    int iIdentityHashCode = System.identityHashCode(ycaGN);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb2.append("ILocationListener@");
                    sb2.append(iIdentityHashCode);
                    fjjWA4N.aB0u11(zzee.qLLw0g(null, ycaGN, sb2.toString()), new ZKBAd(Boolean.TRUE, hicDZW));
                } else {
                    ((FjjWA4N) ceTXybVl()).rGuJugJ(new zzei(2, null, ycaGN, null, null, new Qq2TyU2J(Boolean.TRUE, hicDZW), null));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f5zilcb.RFQ3AA8
    public final void m7KrVcu(int i10) {
        super.m7KrVcu(i10);
        synchronized (this.mmRtg) {
            this.mmRtg.clear();
        }
        synchronized (this.iAc5tE) {
            this.iAc5tE.clear();
        }
        synchronized (this.jjhZYMmG) {
            this.jjhZYMmG.clear();
        }
    }

    public final boolean pGHyP(Feature feature) {
        Feature feature2;
        Feature[] featureArrRtsRj = rtsRj();
        if (featureArrRtsRj != null) {
            int i10 = 0;
            while (true) {
                if (i10 >= featureArrRtsRj.length) {
                    feature2 = null;
                    break;
                }
                feature2 = featureArrRtsRj[i10];
                if (feature.q1ORKN().equals(feature2.q1ORKN())) {
                    break;
                }
                i10++;
            }
            if (feature2 != null && feature2.yxejkub() >= feature.yxejkub()) {
                return true;
            }
        }
        return false;
    }

    public final void pIeOLUO0(Lx1jI.MY3jR mY3jR, boolean z10, HicDZW hicDZW) {
        synchronized (this.iAc5tE) {
            try {
                UvR31Td uvR31Td = (UvR31Td) this.iAc5tE.remove(mY3jR);
                if (uvR31Td == null) {
                    hicDZW.eLbhX59K(Boolean.FALSE);
                    return;
                }
                uvR31Td.ivfTYNl();
                if (!z10) {
                    hicDZW.eLbhX59K(Boolean.TRUE);
                } else if (pGHyP(UjGBKKw.zPJpxWz)) {
                    FjjWA4N fjjWA4N = (FjjWA4N) ceTXybVl();
                    int iIdentityHashCode = System.identityHashCode(uvR31Td);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb2.append("ILocationCallback@");
                    sb2.append(iIdentityHashCode);
                    fjjWA4N.aB0u11(zzee.q1ORKN(null, uvR31Td, sb2.toString()), new ZKBAd(Boolean.TRUE, hicDZW));
                } else {
                    ((FjjWA4N) ceTXybVl()).rGuJugJ(new zzei(2, null, null, uvR31Td, null, new Qq2TyU2J(Boolean.TRUE, hicDZW), null));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 11717000;
    }

    public final void zgyCN88q(LastLocationRequest lastLocationRequest, HicDZW hicDZW) {
        if (pGHyP(UjGBKKw.zPJpxWz)) {
            ((FjjWA4N) ceTXybVl()).pCNha(lastLocationRequest, zzee.yxejkub(new EY5bX(hicDZW)));
        } else if (pGHyP(UjGBKKw.osx7Pl0E)) {
            ((FjjWA4N) ceTXybVl()).zlPyDfl(lastLocationRequest, new EY5bX(hicDZW));
        } else {
            hicDZW.eLbhX59K(((FjjWA4N) ceTXybVl()).zzs());
        }
    }
}
