package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class CWlPQz9u extends PGzD6265 implements BgOcqi {
    public CWlPQz9u() {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
    }

    @Override // com.google.android.play.integrity.internal.PGzD6265
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            return false;
        }
        Bundle bundle = (Bundle) ItX6BnZf.eszJ2B0a(parcel, Bundle.CREATOR);
        ItX6BnZf.aXYSYCVY(parcel);
        dUI84(bundle);
        return true;
    }
}
