package f5zilcb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Db8eU7XV extends QLaNltKD {
    public final IBinder dUI84;
    public final /* synthetic */ RFQ3AA8 oZ7qYn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Db8eU7XV(RFQ3AA8 rfq3aa8, int i10, IBinder iBinder, Bundle bundle) {
        super(rfq3aa8, i10, bundle);
        Objects.requireNonNull(rfq3aa8);
        this.oZ7qYn = rfq3aa8;
        this.dUI84 = iBinder;
    }

    @Override // f5zilcb.QLaNltKD
    public final boolean ivfTYNl() {
        try {
            IBinder iBinder = this.dUI84;
            VVpVRy.uTIfLNK0(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            RFQ3AA8 rfq3aa8 = this.oZ7qYn;
            if (!rfq3aa8.d3penA().equals(interfaceDescriptor)) {
                new StringBuilder(String.valueOf(rfq3aa8.d3penA()).length() + 34 + String.valueOf(interfaceDescriptor).length());
                return false;
            }
            IInterface iInterfaceC1pvtY = rfq3aa8.c1pvtY(this.dUI84);
            if (iInterfaceC1pvtY == null) {
                return false;
            }
            if (!rfq3aa8.htsFy(2, 4, iInterfaceC1pvtY) && !rfq3aa8.htsFy(3, 4, iInterfaceC1pvtY)) {
                return false;
            }
            rfq3aa8.qCP0O(null);
            RFQ3AA8.MY3jR mY3jRGbFHS2 = rfq3aa8.gbFHS2();
            Bundle bundleWtGiK9b = rfq3aa8.wtGiK9b();
            if (mY3jRGbFHS2 != null) {
                rfq3aa8.gbFHS2().onConnected(bundleWtGiK9b);
            }
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // f5zilcb.QLaNltKD
    public final void osx7Pl0E(ConnectionResult connectionResult) {
        RFQ3AA8 rfq3aa8 = this.oZ7qYn;
        if (rfq3aa8.supclA() != null) {
            rfq3aa8.supclA().onConnectionFailed(connectionResult);
        }
        rfq3aa8.sVizei(connectionResult);
    }
}
