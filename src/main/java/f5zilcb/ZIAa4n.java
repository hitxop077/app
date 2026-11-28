package f5zilcb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZIAa4n extends com.google.android.gms.internal.common.SFMiYa implements GU39Hcg {
    public ZIAa4n() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.SFMiYa
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            int i12 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) com.google.android.gms.internal.common.U080F.aXYSYCVY(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.common.U080F.ivfTYNl(parcel);
            fJF5ikJ(i12, strongBinder, bundle);
        } else if (i10 == 2) {
            int i13 = parcel.readInt();
            Bundle bundle2 = (Bundle) com.google.android.gms.internal.common.U080F.aXYSYCVY(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.common.U080F.ivfTYNl(parcel);
            uYRSwDm(i13, bundle2);
        } else {
            if (i10 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) com.google.android.gms.internal.common.U080F.aXYSYCVY(parcel, zzj.CREATOR);
            com.google.android.gms.internal.common.U080F.ivfTYNl(parcel);
            ax4dV(i14, strongBinder2, zzjVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
