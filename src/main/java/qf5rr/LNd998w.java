package qf5rr;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends MY3jR implements XbU7b {
    public LNd998w(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // qf5rr.XbU7b
    public final String eszJ2B0a() {
        Parcel parcelOuycaSm = ouycaSm(1, m8rcW6());
        String string = parcelOuycaSm.readString();
        parcelOuycaSm.recycle();
        return string;
    }

    @Override // qf5rr.XbU7b
    public final boolean qLLw0g(boolean z10) {
        Parcel parcelM8rcW6 = m8rcW6();
        RFQ3AA8.eszJ2B0a(parcelM8rcW6, true);
        Parcel parcelOuycaSm = ouycaSm(2, parcelM8rcW6);
        boolean zAXYSYCVY = RFQ3AA8.aXYSYCVY(parcelOuycaSm);
        parcelOuycaSm.recycle();
        return zAXYSYCVY;
    }
}
