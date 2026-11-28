package com.paytm.android.chat.data.models.messages;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa extends ChatMessageDataModel {
    public Lx1jI njNibPNp;

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() {
        try {
            Object objClone = super.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.paytm.android.chat.data.models.messages.ChatUPIResponseDataModel");
            return (SFMiYa) objClone;
        } catch (CloneNotSupportedException unused) {
            SFMiYa sFMiYa = new SFMiYa();
            sFMiYa.njNibPNp = this.njNibPNp;
            clone(sFMiYa);
            return sFMiYa;
        }
    }

    public final Lx1jI oZ7qYn() {
        return this.njNibPNp;
    }

    public final void rjljd6i(Lx1jI lx1jI) {
        this.njNibPNp = lx1jI;
    }
}
