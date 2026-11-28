package org.npci.upi.security.services;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ResultReceiver;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CLRemoteResultReceiver extends Service {
    private final IBinder mBinder = new CLResultReceiver.Stub() { // from class: org.npci.upi.security.services.CLRemoteResultReceiver.1
        @Override // org.npci.upi.security.services.CLResultReceiver
        public void forgotUpiPIN(Bundle bundle) {
            CLRemoteResultReceiver.this.mResultReceiver.send(3, bundle);
        }

        @Override // org.npci.upi.security.services.CLResultReceiver
        public void sendCredential(Bundle bundle) {
            if (bundle == null || !(bundle.containsKey("errorCode") || bundle.containsKey(AddMoneyConstants.THIRD_PARTY_ERROR))) {
                CLRemoteResultReceiver.this.mResultReceiver.send(1, bundle);
            } else {
                CLRemoteResultReceiver.this.mResultReceiver.send(0, bundle);
            }
        }

        @Override // org.npci.upi.security.services.CLResultReceiver
        public void triggerAadhaarOtp(Bundle bundle) {
            CLRemoteResultReceiver.this.mResultReceiver.send(4, bundle);
        }

        @Override // org.npci.upi.security.services.CLResultReceiver
        public void triggerBankOtp(Bundle bundle) {
            CLRemoteResultReceiver.this.mResultReceiver.send(2, bundle);
        }
    };
    private final ResultReceiver mResultReceiver;

    public CLRemoteResultReceiver(ResultReceiver resultReceiver) {
        this.mResultReceiver = resultReceiver;
    }

    public IBinder getBinder() {
        return this.mBinder;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }
}
