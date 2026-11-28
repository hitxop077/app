package com.paytm.android.chat.data.models.messages;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy extends ChatMessageDataModel {
    public Lx1jI njNibPNp;

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() {
        try {
            Object objClone = super.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.paytm.android.chat.data.models.messages.ChatUPIRequestDatModel");
            return (VVpVRy) objClone;
        } catch (CloneNotSupportedException unused) {
            VVpVRy vVpVRy = new VVpVRy();
            vVpVRy.njNibPNp = this.njNibPNp;
            clone(vVpVRy);
            return vVpVRy;
        }
    }

    public final Lx1jI oZ7qYn() {
        return this.njNibPNp;
    }

    public final void rjljd6i(Lx1jI lx1jI) {
        this.njNibPNp = lx1jI;
    }
}
