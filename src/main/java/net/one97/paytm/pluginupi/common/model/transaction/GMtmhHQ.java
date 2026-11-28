package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nRB\u0010\r\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\nR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0018\u0010\nR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\b\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u001c\u0010\nR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\b\u001a\u0004\b\u001e\u0010\n¨\u0006 "}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/GMtmhHQ;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Lnet/one97/paytm/pluginupi/common/model/transaction/GMtmhHQ$MY3jR;", "builder", "<init>", "(Lnet/one97/paytm/pluginupi/common/model/transaction/GMtmhHQ$MY3jR;)V", "", "mode", "Ljava/lang/String;", "getMode", "()Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extendedInfo", "Ljava/util/HashMap;", "getExtendedInfo", "()Ljava/util/HashMap;", "orgid", "getOrgid", "sign", "getSign", "mid", "getMid", "msid", "getMsid", "mtid", "getMtid", "purpose", "getPurpose", "refCategory", "getRefCategory", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GMtmhHQ extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("extendedInfo")
    private final HashMap<String, String> extendedInfo;

    @SerializedName("mid")
    private final String mid;

    @SerializedName("mode")
    private final String mode;

    @SerializedName("msid")
    private final String msid;

    @SerializedName("mtid")
    private final String mtid;

    @SerializedName("orgid")
    private final String orgid;

    @SerializedName("purpose")
    private final String purpose;

    @SerializedName("refCategory")
    private final String refCategory;

    @SerializedName("sign")
    private final String sign;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
    }

    public /* synthetic */ GMtmhHQ(MY3jR mY3jR, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR);
    }

    public final HashMap<String, String> getExtendedInfo() {
        return this.extendedInfo;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getMsid() {
        return this.msid;
    }

    public final String getMtid() {
        return this.mtid;
    }

    public final String getOrgid() {
        return this.orgid;
    }

    public final String getPurpose() {
        return this.purpose;
    }

    public final String getRefCategory() {
        return this.refCategory;
    }

    public final String getSign() {
        return this.sign;
    }

    private GMtmhHQ(MY3jR mY3jR) {
        throw null;
    }
}
