package p537ri;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: renamed from: ri.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JF\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lri/HicDZW;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "logoUrl", ViewHolderFactory.TYPE_TEXT_HEADER, "msg", "", "Lri/LNd998w;", "btnCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lri/HicDZW;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLogoUrl", "getHeading", "getMsg", "Ljava/util/List;", "getBtnCta", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentBottomSheet extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("btnCtas")
    private final List<ButtonCta> btnCta;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private final String heading;

    @SerializedName("logoUrl")
    private final String logoUrl;

    @SerializedName("msg")
    private final String msg;

    public InstrumentBottomSheet() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstrumentBottomSheet copy$default(InstrumentBottomSheet instrumentBottomSheet, String str, String str2, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = instrumentBottomSheet.logoUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = instrumentBottomSheet.heading;
        }
        if ((i10 & 4) != 0) {
            str3 = instrumentBottomSheet.msg;
        }
        if ((i10 & 8) != 0) {
            list = instrumentBottomSheet.btnCta;
        }
        return instrumentBottomSheet.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    public final List<ButtonCta> component4() {
        return this.btnCta;
    }

    public final InstrumentBottomSheet copy(String logoUrl, String heading, String msg, List<ButtonCta> btnCta) {
        return new InstrumentBottomSheet(logoUrl, heading, msg, btnCta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentBottomSheet)) {
            return false;
        }
        InstrumentBottomSheet instrumentBottomSheet = (InstrumentBottomSheet) other;
        return Intrinsics.areEqual(this.logoUrl, instrumentBottomSheet.logoUrl) && Intrinsics.areEqual(this.heading, instrumentBottomSheet.heading) && Intrinsics.areEqual(this.msg, instrumentBottomSheet.msg) && Intrinsics.areEqual(this.btnCta, instrumentBottomSheet.btnCta);
    }

    public final List<ButtonCta> getBtnCta() {
        return this.btnCta;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        String str = this.logoUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.heading;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.msg;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<ButtonCta> list = this.btnCta;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "InstrumentBottomSheet(logoUrl=" + this.logoUrl + ", heading=" + this.heading + ", msg=" + this.msg + ", btnCta=" + this.btnCta + ")";
    }

    public /* synthetic */ InstrumentBottomSheet(String str, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : list);
    }

    public InstrumentBottomSheet(String str, String str2, String str3, List<ButtonCta> list) {
        this.logoUrl = str;
        this.heading = str2;
        this.msg = str3;
        this.btnCta = list;
    }
}
