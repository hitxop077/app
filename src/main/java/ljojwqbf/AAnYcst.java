package ljojwqbf;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import jcwfs78.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends f5zilcb.N1vNRFSd {
    public AAnYcst(Context context, Looper looper, f5zilcb.LNd998w lNd998w, jcwfs78.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa) {
        super(context, looper, 126, lNd998w, n1vNRFSd, sFMiYa);
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return iInterfaceQueryLocalInterface instanceof Lx1jI ? (Lx1jI) iInterfaceQueryLocalInterface : new Lx1jI(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Feature[] eTQUrp() {
        return GU39Hcg.osx7Pl0E;
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean jNLC3lHE() {
        return true;
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 12451000;
    }
}
