package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class I1KGSb0S extends PGzD6265 implements UjGBKKw {
    public I1KGSb0S() {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
    }

    @Override // com.google.android.play.integrity.internal.PGzD6265
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 2) {
            Bundle bundle = (Bundle) ItX6BnZf.eszJ2B0a(parcel, Bundle.CREATOR);
            ItX6BnZf.aXYSYCVY(parcel);
            k1RnCK1W(bundle);
            return true;
        }
        if (i10 == 3) {
            Bundle bundle2 = (Bundle) ItX6BnZf.eszJ2B0a(parcel, Bundle.CREATOR);
            ItX6BnZf.aXYSYCVY(parcel);
            q1ORKN(bundle2);
            return true;
        }
        if (i10 == 4) {
            Bundle bundle3 = (Bundle) ItX6BnZf.eszJ2B0a(parcel, Bundle.CREATOR);
            ItX6BnZf.aXYSYCVY(parcel);
            nZaGFW(bundle3);
            return true;
        }
        if (i10 != 5) {
            return false;
        }
        Bundle bundle4 = (Bundle) ItX6BnZf.eszJ2B0a(parcel, Bundle.CREATOR);
        ItX6BnZf.aXYSYCVY(parcel);
        dUI84(bundle4);
        return true;
    }
}
