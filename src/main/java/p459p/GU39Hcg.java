package p459p;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.MY3jR;
import f5zilcb.LNd998w;
import f5zilcb.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends N1vNRFSd {
    public static final MY3jR.AbstractC0848MY3jR iAc5tE;
    public static final MY3jR jjhZYMmG;
    public static final MY3jR.W7Cnq5 mmRtg;

    static {
        MY3jR.W7Cnq5 w7Cnq5 = new MY3jR.W7Cnq5();
        mmRtg = w7Cnq5;
        W7Cnq5 w7Cnq6 = new W7Cnq5();
        iAc5tE = w7Cnq6;
        jjhZYMmG = new MY3jR("AppIndexing.API", w7Cnq6, w7Cnq5);
    }

    public GU39Hcg(Context context, Looper looper, LNd998w lNd998w, com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        super(context, looper, 113, lNd998w, aAnYcst, rfq3aa8);
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* bridge */ /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.appindexing.internal.IAppIndexingService");
        return iInterfaceQueryLocalInterface instanceof XR9Xco ? (XR9Xco) iInterfaceQueryLocalInterface : new XR9Xco(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.firebase.appindexing.internal.IAppIndexingService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.icing.APP_INDEXING_SERVICE";
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean jNLC3lHE() {
        return true;
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 12600000;
    }
}
