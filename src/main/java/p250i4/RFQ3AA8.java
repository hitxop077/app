package p250i4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Li4/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "vpa", "ifsc", "custId", "title", "subText", "subTextLogoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getVpa", "()Ljava/lang/String;", "getIfsc", "getCustId", "getTitle", "getSubText", "getSubTextLogoUrl", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("custId")
    private final String custId;

    @SerializedName("ifsc")
    private final String ifsc;

    @SerializedName("subText")
    private final String subText;

    @SerializedName("subTextLogoUrl")
    private final String subTextLogoUrl;

    @SerializedName("title")
    private final String title;

    @SerializedName("vpa")
    private final String vpa;

    public RFQ3AA8() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final String getCustId() {
        return this.custId;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getSubTextLogoUrl() {
        return this.subTextLogoUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }

    public RFQ3AA8(String str, String str2, String str3, String str4, String str5, String str6) {
        this.vpa = str;
        this.ifsc = str2;
        this.custId = str3;
        this.title = str4;
        this.subText = str5;
        this.subTextLogoUrl = str6;
    }
}
