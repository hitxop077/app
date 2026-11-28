package bcbyb2;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SSStvurU extends f5zilcb.RFQ3AA8 {
    public SSStvurU(Context context, Looper looper, f5zilcb.RFQ3AA8.MY3jR mY3jR, f5zilcb.RFQ3AA8.AAnYcst aAnYcst) {
        super(context, looper, 93, mY3jR, aAnYcst, null);
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof Rdh1Vb ? (Rdh1Vb) iInterfaceQueryLocalInterface : new NkLCk(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 12451000;
    }
}
