package com.google.android.gms.internal.icing;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends f5zilcb.N1vNRFSd {
    public XbU7b(Context context, Looper looper, f5zilcb.LNd998w lNd998w, jcwfs78.N1vNRFSd n1vNRFSd, jcwfs78.SFMiYa sFMiYa) {
        super(context, looper, 19, lNd998w, n1vNRFSd, sFMiYa);
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* bridge */ /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        return iInterfaceQueryLocalInterface instanceof AAnYcst ? (AAnYcst) iInterfaceQueryLocalInterface : new AAnYcst(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch";
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.icing.LIGHTWEIGHT_INDEX_SERVICE";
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
