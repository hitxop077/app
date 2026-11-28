package rm5okpa;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR implements IInterface {
    public final IBinder njNibPNp;
    public final String vo5p9AUA = "com.google.android.gms.flags.IFlagProvider";

    public MY3jR(IBinder iBinder, String str) {
        this.njNibPNp = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.njNibPNp;
    }
}
