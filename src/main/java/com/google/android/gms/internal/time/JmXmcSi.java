package com.google.android.gms.internal.time;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.ApiMetadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi extends MY3jR implements IInterface {
    public JmXmcSi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.time.trustedtime.internal.ITrustedTimeService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ahxwvx7(AXWzg4r aXWzg4r, ApiMetadata apiMetadata) {
        Parcel parcelM8rcW6 = m8rcW6();
        int i10 = DrXCNOo9.eszJ2B0a;
        parcelM8rcW6.writeStrongBinder(aXWzg4r);
        DrXCNOo9.eLbhX59K(parcelM8rcW6, apiMetadata);
        ouycaSm(1, parcelM8rcW6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void jcL6PiUV(NUIvmoc nUIvmoc, ApiMetadata apiMetadata) {
        Parcel parcelM8rcW6 = m8rcW6();
        int i10 = DrXCNOo9.eszJ2B0a;
        parcelM8rcW6.writeStrongBinder(nUIvmoc);
        DrXCNOo9.eLbhX59K(parcelM8rcW6, apiMetadata);
        ouycaSm(4, parcelM8rcW6);
    }
}
