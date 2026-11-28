package com.paytm.android.chat.managers.connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CPCLoginListener {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public CPCLoginListener(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final void eszJ2B0a(final Function0 onLoginStateChange) {
        Intrinsics.checkNotNullParameter(onLoginStateChange, "onLoginStateChange");
        aedbszp.MY3jR.aXYSYCVY(this.eszJ2B0a).eLbhX59K(new BroadcastReceiver() { // from class: com.paytm.android.chat.managers.connectivity.CPCLoginListener$registerLoginChangeListener$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent != null) {
                    intent.getAction();
                }
                if (Intrinsics.areEqual("action_update_login_status", intent != null ? intent.getAction() : null)) {
                    onLoginStateChange.invoke();
                }
            }
        }, new IntentFilter("action_update_login_status"));
    }
}
