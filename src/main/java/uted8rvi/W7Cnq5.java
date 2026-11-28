package uted8rvi;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends dklu2j7.MY3jR implements VVpVRy {
    public W7Cnq5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker");
    }

    @Override // uted8rvi.VVpVRy
    public final i19vi2zz.AAnYcst ivfTYNl() {
        Parcel parcelOuycaSm = ouycaSm(2, m8rcW6());
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcelOuycaSm.readStrongBinder());
        parcelOuycaSm.recycle();
        return aAnYcstOuycaSm;
    }
}
