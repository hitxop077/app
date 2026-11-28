package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingService extends EnhancedIntentService {
    public static final String ACTION_DIRECT_BOOT_REMOTE_INTENT = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT";
    static final String ACTION_NEW_TOKEN = "com.google.firebase.messaging.NEW_TOKEN";
    static final String ACTION_REMOTE_INTENT = "com.google.android.c2dm.intent.RECEIVE";
    static final String EXTRA_TOKEN = "token";
    private static final int RECENTLY_RECEIVED_MESSAGE_IDS_MAX_SIZE = 10;
    private static final Queue<String> recentlyReceivedMessageIds = new ArrayDeque(10);
    private ap6shhu.MY3jR rpc;

    public static void resetForTesting() {
        recentlyReceivedMessageIds.clear();
    }

    public final String dUI84(Intent intent) {
        String stringExtra = intent.getStringExtra("google.message_id");
        return stringExtra == null ? intent.getStringExtra("message_id") : stringExtra;
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    public Intent getStartCommandIntent(Intent intent) {
        return Kuh1mAB7.aXYSYCVY().eLbhX59K();
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    public void handleIntent(Intent intent) {
        String action = intent.getAction();
        if (ACTION_REMOTE_INTENT.equals(action) || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            rjljd6i(intent);
        } else if (ACTION_NEW_TOKEN.equals(action)) {
            onNewToken(intent.getStringExtra("token"));
        } else {
            intent.getAction();
        }
    }

    public final boolean ivfTYNl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Queue<String> queue = recentlyReceivedMessageIds;
        if (queue.contains(str)) {
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        }
        if (queue.size() >= 10) {
            queue.remove();
        }
        queue.add(str);
        return false;
    }

    public final ap6shhu.MY3jR oZ7qYn(Context context) {
        if (this.rpc == null) {
            this.rpc = new ap6shhu.MY3jR(context.getApplicationContext());
        }
        return this.rpc;
    }

    public final void osx7Pl0E(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.remove("androidx.content.wakelockid");
        if (AfGFIA.oyaOvpOs(extras)) {
            AfGFIA afGFIA = new AfGFIA(extras);
            ExecutorService executorServiceIvfTYNl = SFMiYa.ivfTYNl();
            try {
                if (new XbU7b(this, afGFIA, executorServiceIvfTYNl).eszJ2B0a()) {
                    executorServiceIvfTYNl.shutdown();
                    return;
                } else {
                    executorServiceIvfTYNl.shutdown();
                    if (EY5bX.eTQUrp(intent)) {
                        EY5bX.oyaOvpOs(intent);
                    }
                }
            } catch (Throwable th2) {
                executorServiceIvfTYNl.shutdown();
                throw th2;
            }
        }
        onMessageReceived(new RemoteMessage(extras));
    }

    public final void rjljd6i(Intent intent) {
        if (!ivfTYNl(intent.getStringExtra("google.message_id"))) {
            zPJpxWz(intent);
        }
        oZ7qYn(this).aXYSYCVY(new CloudMessage(intent));
    }

    public void setRpcForTesting(ap6shhu.MY3jR mY3jR) {
        this.rpc = mY3jR;
    }

    public final void zPJpxWz(Intent intent) {
        String stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = "gcm";
        }
        switch (stringExtra) {
            case "deleted_messages":
                onDeletedMessages();
                break;
            case "gcm":
                EY5bX.bsO5Vo(intent);
                osx7Pl0E(intent);
                break;
            case "send_error":
                onSendError(dUI84(intent), new FsJiNjAN(intent.getStringExtra(AddMoneyConstants.THIRD_PARTY_ERROR)));
                break;
            case "send_event":
                onMessageSent(intent.getStringExtra("google.message_id"));
                break;
        }
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(RemoteMessage remoteMessage) {
    }

    public void onMessageSent(String str) {
    }

    public void onNewToken(String str) {
    }

    public void onSendError(String str, Exception exc) {
    }
}
