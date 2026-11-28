package com.paytm.android.chat.data.models.messages;

import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class Bv3FS extends ChatMessageDataModel implements IJRDataModel {
    public p433o2.MY3jR bean;
    public int inlineCTARollOut;
    public boolean isTransferFailed;
    public List<String> quickReplies;
    public String upiPinErrorCTAText;
    public String upiPinErrorDeepLink;
    public String upiPinErrorDesc;

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() throws CloneNotSupportedException {
        try {
            return (Bv3FS) super.clone();
        } catch (CloneNotSupportedException unused) {
            Bv3FS bv3FS = new Bv3FS();
            bv3FS.bean = this.bean;
            bv3FS.quickReplies = this.quickReplies;
            bv3FS.isTransferFailed = this.isTransferFailed;
            bv3FS.upiPinErrorDesc = this.upiPinErrorDesc;
            bv3FS.upiPinErrorCTAText = this.upiPinErrorCTAText;
            bv3FS.upiPinErrorDeepLink = this.upiPinErrorDeepLink;
            clone(bv3FS);
            return bv3FS;
        }
    }

    public Bv3FS copy(MessagePaymentStatus messagePaymentStatus) {
        Bv3FS bv3FS;
        Bv3FS bv3FS2 = null;
        try {
            bv3FS = (Bv3FS) clone();
            try {
                bv3FS.bean = this.bean;
                bv3FS.quickReplies = this.quickReplies;
                bv3FS.isTransferFailed = this.isTransferFailed;
                bv3FS.paymentStatus = messagePaymentStatus;
                bv3FS.upiPinErrorDesc = this.upiPinErrorDesc;
                bv3FS.upiPinErrorCTAText = this.upiPinErrorCTAText;
                bv3FS.upiPinErrorDeepLink = this.upiPinErrorDeepLink;
            } catch (Exception unused) {
                bv3FS2 = bv3FS;
                bv3FS = bv3FS2;
            }
        } catch (Exception unused2) {
        }
        return bv3FS == null ? this : bv3FS;
    }
}
