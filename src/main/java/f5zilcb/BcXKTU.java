package f5zilcb;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BcXKTU extends com.google.android.gms.internal.common.MY3jR implements Wg91SLQ {
    public BcXKTU(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // f5zilcb.Wg91SLQ
    public final i19vi2zz.AAnYcst aXYSYCVY() {
        Parcel parcelM8rcW6 = m8rcW6(1, ouycaSm());
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcelM8rcW6.readStrongBinder());
        parcelM8rcW6.recycle();
        return aAnYcstOuycaSm;
    }

    @Override // f5zilcb.Wg91SLQ
    public final int eLbhX59K() {
        Parcel parcelM8rcW6 = m8rcW6(2, ouycaSm());
        int i10 = parcelM8rcW6.readInt();
        parcelM8rcW6.recycle();
        return i10;
    }
}
