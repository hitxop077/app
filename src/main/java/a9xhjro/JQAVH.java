package a9xhjro;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH extends MY3jR implements Bv3FS {
    public JQAVH(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a9xhjro.Bv3FS
    public final void wZvYQ(String str, Bundle bundle, SFMiYa sFMiYa) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        HicDZW.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(sFMiYa);
        ouycaSm(2, parcelM8rcW6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a9xhjro.Bv3FS
    public final void wtGiK9b(String str, Bundle bundle, SFMiYa sFMiYa) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        HicDZW.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(sFMiYa);
        ouycaSm(3, parcelM8rcW6);
    }
}
