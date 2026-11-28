package com.paytm.android.chat.data.models.messages;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends ChatMessageDataModel {
    public boolean gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public boolean equals(Object obj) {
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.njNibPNp == mY3jR.njNibPNp && this.gmzPK == mY3jR.gmzPK && this.vo5p9AUA == mY3jR.vo5p9AUA && super.equals(obj);
    }
}
