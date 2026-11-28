package com.google.firebase.iid;

import a4dh7ol.Lx1jI;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.firebase.messaging.EY5bX;
import com.google.firebase.messaging.VVpVRy;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FirebaseInstanceIdReceiver extends CloudMessagingReceiver {
    public static Intent osx7Pl0E(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    public int aXYSYCVY(Context context, CloudMessage cloudMessage) {
        try {
            return ((Integer) Lx1jI.eszJ2B0a(new VVpVRy(context).dUI84(cloudMessage.qLLw0g()))).intValue();
        } catch (InterruptedException | ExecutionException unused) {
            return 500;
        }
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    public void eLbhX59K(Context context, Bundle bundle) {
        Intent intentOsx7Pl0E = osx7Pl0E(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (EY5bX.eTQUrp(intentOsx7Pl0E)) {
            EY5bX.rtsRj(intentOsx7Pl0E);
        }
    }
}
