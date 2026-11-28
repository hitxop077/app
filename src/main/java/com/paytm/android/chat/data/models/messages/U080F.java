package com.paytm.android.chat.data.models.messages;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class U080F extends ChatMessageDataModel {
    public String fdmP9GD;
    public long gmzPK;
    public String njNibPNp;
    public String vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public int zYD7SXW6;

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() {
        try {
            return (U080F) super.clone();
        } catch (CloneNotSupportedException unused) {
            U080F u080f = new U080F();
            u080f.njNibPNp = this.njNibPNp;
            u080f.vo5p9AUA = this.vo5p9AUA;
            u080f.gmzPK = this.gmzPK;
            u080f.zYD7SXW6 = this.zYD7SXW6;
            u080f.xINpNt2d = this.xINpNt2d;
            u080f.fdmP9GD = this.fdmP9GD;
            u080f.vskcqLTQ = this.vskcqLTQ;
            clone(u080f);
            return u080f;
        }
    }
}
