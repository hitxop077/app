package com.paytm.android.chat.data.models.messages;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a extends ChatMessageDataModel implements IJRDataModel {
    public static final int $stable = 8;
    private NUIvmoc notifData;

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.paytm.android.chat.data.models.messages.MiniAppNotificationBean");
            return (Gyx10a) objClone;
        } catch (CloneNotSupportedException unused) {
            Gyx10a gyx10a = new Gyx10a();
            gyx10a.notifData = this.notifData;
            clone(gyx10a);
            return gyx10a;
        }
    }

    public final NUIvmoc getNotifData() {
        return this.notifData;
    }

    public final void setNotifData(NUIvmoc nUIvmoc) {
        this.notifData = nUIvmoc;
    }
}
