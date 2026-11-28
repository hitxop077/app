package com.paytm.android.chat.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR$\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/paytm/android/chat/bean/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "Lcom/paytm/android/chat/bean/CtaType;", "getCtaType", "()Lcom/paytm/android/chat/bean/CtaType;", "", "btnText", "Ljava/lang/String;", "getBtnText", "()Ljava/lang/String;", "setBtnText", "(Ljava/lang/String;)V", "deeplink", "getDeeplink", "setDeeplink", "type", "getType", "setType", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("btnText")
    private String btnText;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("type")
    private String type;

    public final String getBtnText() {
        return this.btnText;
    }

    public final CtaType getCtaType() {
        return CtaType.INSTANCE.eszJ2B0a(this.type);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getType() {
        return this.type;
    }

    public final void setBtnText(String str) {
        this.btnText = str;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
