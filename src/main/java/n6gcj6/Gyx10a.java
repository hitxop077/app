package n6gcj6;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a extends dklu2j7.MY3jR implements O5Z56VT6 {
    public Gyx10a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.cast.framework.IReconnectionService");
    }

    @Override // n6gcj6.O5Z56VT6
    public final IBinder fIz14cTt(Intent intent) {
        Parcel parcelM8rcW6 = m8rcW6();
        dklu2j7.JmXmcSi.eLbhX59K(parcelM8rcW6, intent);
        Parcel parcelOuycaSm = ouycaSm(3, parcelM8rcW6);
        IBinder strongBinder = parcelOuycaSm.readStrongBinder();
        parcelOuycaSm.recycle();
        return strongBinder;
    }

    @Override // n6gcj6.O5Z56VT6
    public final void ivfTYNl() {
        jcL6PiUV(1, m8rcW6());
    }

    @Override // n6gcj6.O5Z56VT6
    public final int rD35B(Intent intent, int i10, int i11) {
        Parcel parcelM8rcW6 = m8rcW6();
        dklu2j7.JmXmcSi.eLbhX59K(parcelM8rcW6, intent);
        parcelM8rcW6.writeInt(i10);
        parcelM8rcW6.writeInt(i11);
        Parcel parcelOuycaSm = ouycaSm(2, parcelM8rcW6);
        int i12 = parcelOuycaSm.readInt();
        parcelOuycaSm.recycle();
        return i12;
    }

    @Override // n6gcj6.O5Z56VT6
    public final void zzh() {
        jcL6PiUV(4, m8rcW6());
    }
}
