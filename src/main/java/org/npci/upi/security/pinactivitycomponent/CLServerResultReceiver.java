package org.npci.upi.security.pinactivitycomponent;

import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import org.npci.upi.security.services.CLResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CLServerResultReceiver extends ResultReceiver {
    public final CLResultReceiver OooO00o;

    public CLServerResultReceiver(CLResultReceiver cLResultReceiver) {
        super(new Handler());
        this.OooO00o = cLResultReceiver;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i10, Bundle bundle) {
        super.onReceiveResult(i10, bundle);
        try {
            if (i10 == 2) {
                this.OooO00o.triggerBankOtp(bundle);
                return;
            }
            if (i10 == 3) {
                this.OooO00o.forgotUpiPIN(bundle);
            } else if (i10 == 4) {
                this.OooO00o.triggerAadhaarOtp(bundle);
            } else {
                this.OooO00o.sendCredential(bundle);
            }
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("onReceiveResult", "" + e10.getLocalizedMessage());
        }
    }
}
