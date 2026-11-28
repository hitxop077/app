package com.paytm.android.chat.data.models.messages;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RFQ3AA8 extends ChatMessageDataModel {
    public int njNibPNp;

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() {
        try {
            return (RFQ3AA8) super.clone();
        } catch (CloneNotSupportedException unused) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            rfq3aa8.njNibPNp = this.njNibPNp;
            clone(rfq3aa8);
            return rfq3aa8;
        }
    }
}
