package com.google.android.gms.internal.identity;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import jcwfs78.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZIAa4n extends MY3jR implements FjjWA4N {
    public ZIAa4n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.identity.FjjWA4N
    public final void aB0u11(zzee zzeeVar, W7Cnq5 w7Cnq5) {
        Parcel parcelM8rcW6 = m8rcW6();
        AXWzg4r.aXYSYCVY(parcelM8rcW6, zzeeVar);
        AXWzg4r.eLbhX59K(parcelM8rcW6, w7Cnq5);
        jcL6PiUV(89, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.identity.FjjWA4N
    public final void fxjjp3L(zzee zzeeVar, LocationRequest locationRequest, W7Cnq5 w7Cnq5) {
        Parcel parcelM8rcW6 = m8rcW6();
        AXWzg4r.aXYSYCVY(parcelM8rcW6, zzeeVar);
        AXWzg4r.aXYSYCVY(parcelM8rcW6, locationRequest);
        AXWzg4r.eLbhX59K(parcelM8rcW6, w7Cnq5);
        jcL6PiUV(88, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.identity.FjjWA4N
    public final void pCNha(LastLocationRequest lastLocationRequest, zzee zzeeVar) {
        Parcel parcelM8rcW6 = m8rcW6();
        AXWzg4r.aXYSYCVY(parcelM8rcW6, lastLocationRequest);
        AXWzg4r.aXYSYCVY(parcelM8rcW6, zzeeVar);
        jcL6PiUV(90, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.identity.FjjWA4N
    public final void r5PETn(LocationSettingsRequest locationSettingsRequest, RFQ3AA8 rfq3aa8, String str) {
        Parcel parcelM8rcW6 = m8rcW6();
        AXWzg4r.aXYSYCVY(parcelM8rcW6, locationSettingsRequest);
        AXWzg4r.eLbhX59K(parcelM8rcW6, rfq3aa8);
        parcelM8rcW6.writeString(null);
        jcL6PiUV(63, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.identity.FjjWA4N
    public final void rGuJugJ(zzei zzeiVar) {
        Parcel parcelM8rcW6 = m8rcW6();
        AXWzg4r.aXYSYCVY(parcelM8rcW6, zzeiVar);
        jcL6PiUV(59, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.identity.FjjWA4N
    public final void zlPyDfl(LastLocationRequest lastLocationRequest, OhhnIqrf ohhnIqrf) {
        Parcel parcelM8rcW6 = m8rcW6();
        AXWzg4r.aXYSYCVY(parcelM8rcW6, lastLocationRequest);
        AXWzg4r.eLbhX59K(parcelM8rcW6, ohhnIqrf);
        jcL6PiUV(82, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.identity.FjjWA4N
    public final Location zzs() {
        Parcel parcelOuycaSm = ouycaSm(7, m8rcW6());
        Location location = (Location) AXWzg4r.eszJ2B0a(parcelOuycaSm, Location.CREATOR);
        parcelOuycaSm.recycle();
        return location;
    }
}
