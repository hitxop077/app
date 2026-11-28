package com.google.android.gms.internal.time;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ECK8f extends f5zilcb.N1vNRFSd {
    public ECK8f(Context context, Looper looper, f5zilcb.LNd998w lNd998w, jcwfs78.N1vNRFSd n1vNRFSd, jcwfs78.SFMiYa sFMiYa) {
        super(context, looper, 326, lNd998w, n1vNRFSd, sFMiYa);
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.time.trustedtime.internal.ITrustedTimeService");
        return iInterfaceQueryLocalInterface instanceof JmXmcSi ? (JmXmcSi) iInterfaceQueryLocalInterface : new JmXmcSi(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.time.trustedtime.internal.ITrustedTimeService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Feature[] eTQUrp() {
        return cfjx7a8d.XbU7b.aXYSYCVY;
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.time.trustedtime.service.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean jNLC3lHE() {
        return true;
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 240600000;
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean ydGaB1bU() {
        return true;
    }
}
