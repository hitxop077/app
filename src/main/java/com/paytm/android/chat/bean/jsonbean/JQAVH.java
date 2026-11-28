package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.JsonObject;
import com.paytm.android.chat.utils.AppUtilKt;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH {
    public final TxNotifyData aXYSYCVY;
    public final String eLbhX59K;
    public final ChatPayeeUser eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public JQAVH(ChatPayeeUser chatPayeeUser, TxNotifyData txNotifyData, String str, String str2, String str3) {
        this.eszJ2B0a = chatPayeeUser;
        this.aXYSYCVY = txNotifyData;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
        this.ivfTYNl = str3;
    }

    public final String eszJ2B0a() {
        JsonObject asJsonObject = this.eszJ2B0a != null ? AppUtilKt.sMxPLer().toJsonTree(this.eszJ2B0a).getAsJsonObject() : new JsonObject();
        String str = this.eLbhX59K;
        if (str != null) {
            asJsonObject.addProperty("paymentSource", str);
        }
        String str2 = this.zDWsfFRp;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            asJsonObject.addProperty("sourceMethod", this.zDWsfFRp);
        }
        if (this.aXYSYCVY != null) {
            asJsonObject.add("txNotifyRequest", AppUtilKt.sMxPLer().toJsonTree(this.aXYSYCVY));
        }
        String str3 = this.ivfTYNl;
        if (str3 != null && str3.length() != 0) {
            asJsonObject.addProperty("mobileNumEntered", this.ivfTYNl);
        }
        Objects.toString(asJsonObject);
        String string = asJsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
