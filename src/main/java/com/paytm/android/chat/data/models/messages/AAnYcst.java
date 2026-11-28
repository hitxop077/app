package com.paytm.android.chat.data.models.messages;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class AAnYcst extends ChatMessageDataModel {
    public List njNibPNp;
    public String vo5p9AUA;

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() {
        try {
            return (AAnYcst) super.clone();
        } catch (CloneNotSupportedException unused) {
            AAnYcst aAnYcst = new AAnYcst();
            aAnYcst.njNibPNp = this.njNibPNp;
            clone(aAnYcst);
            return aAnYcst;
        }
    }
}
