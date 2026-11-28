package com.paytm.android.chat.usecase.messaging;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements com.paytm.android.chat.usecase.messaging.MY3jR {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final com.paytm.android.chat.data.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(com.paytm.android.chat.AAnYcst communicator, com.paytm.android.chat.data.MY3jR configStore) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = configStore;
    }

    @Override // com.paytm.android.chat.usecase.messaging.MY3jR
    public boolean aXYSYCVY() {
        return true;
    }

    @Override // com.paytm.android.chat.usecase.messaging.MY3jR
    public boolean eLbhX59K() {
        return true;
    }

    @Override // com.paytm.android.chat.usecase.messaging.MY3jR
    public boolean eszJ2B0a(String str) {
        return true;
    }
}
