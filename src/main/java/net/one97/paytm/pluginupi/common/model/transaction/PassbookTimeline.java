package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.AXWzg4r, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J$\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0082\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0011J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010%\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010%\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b1\u0010\u0011\"\u0004\b2\u0010(R6\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u0018\"\u0004\b5\u00106R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010%\u001a\u0004\b7\u0010\u0011\"\u0004\b8\u0010(¨\u00069"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/AXWzg4r;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "imageurl", "message", "title", "nodeImgUrl", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, PaytmDbTables$EventLogColumns.COLUMN_TIME, "Ljava/util/ArrayList;", "Lnet/one97/paytm/pluginupi/common/model/transaction/AAnYcst;", "Lkotlin/collections/ArrayList;", "ctas", "nodeStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/ArrayList;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/AXWzg4r;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageurl", "setImageurl", "(Ljava/lang/String;)V", "getMessage", "setMessage", "getTitle", "setTitle", "getNodeImgUrl", "setNodeImgUrl", "getDescription", "setDescription", "getTime", "setTime", "Ljava/util/ArrayList;", "getCtas", "setCtas", "(Ljava/util/ArrayList;)V", "getNodeStatus", "setNodeStatus", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PassbookTimeline extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("ctaList")
    private ArrayList<CTAModelPlugin> ctas;

    @SerializedName(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName("imageurl")
    private String imageurl;

    @SerializedName("message")
    private String message;

    @SerializedName(p497q7.SFMiYa.KEY_CONTACT_IMAGEURL)
    private String nodeImgUrl;

    @SerializedName("nodeStatus")
    private String nodeStatus;

    @SerializedName("lastUpdatedTimeStamp")
    private String time;

    @SerializedName("title")
    private String title;

    public PassbookTimeline() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PassbookTimeline copy$default(PassbookTimeline passbookTimeline, String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = passbookTimeline.imageurl;
        }
        if ((i10 & 2) != 0) {
            str2 = passbookTimeline.message;
        }
        if ((i10 & 4) != 0) {
            str3 = passbookTimeline.title;
        }
        if ((i10 & 8) != 0) {
            str4 = passbookTimeline.nodeImgUrl;
        }
        if ((i10 & 16) != 0) {
            str5 = passbookTimeline.description;
        }
        if ((i10 & 32) != 0) {
            str6 = passbookTimeline.time;
        }
        if ((i10 & 64) != 0) {
            arrayList = passbookTimeline.ctas;
        }
        if ((i10 & 128) != 0) {
            str7 = passbookTimeline.nodeStatus;
        }
        ArrayList arrayList2 = arrayList;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        return passbookTimeline.copy(str, str2, str3, str4, str9, str10, arrayList2, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageurl() {
        return this.imageurl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNodeImgUrl() {
        return this.nodeImgUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    public final ArrayList<CTAModelPlugin> component7() {
        return this.ctas;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNodeStatus() {
        return this.nodeStatus;
    }

    public final PassbookTimeline copy(String imageurl, String message, String title, String nodeImgUrl, String description, String time, ArrayList<CTAModelPlugin> ctas, String nodeStatus) {
        return new PassbookTimeline(imageurl, message, title, nodeImgUrl, description, time, ctas, nodeStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassbookTimeline)) {
            return false;
        }
        PassbookTimeline passbookTimeline = (PassbookTimeline) other;
        return Intrinsics.areEqual(this.imageurl, passbookTimeline.imageurl) && Intrinsics.areEqual(this.message, passbookTimeline.message) && Intrinsics.areEqual(this.title, passbookTimeline.title) && Intrinsics.areEqual(this.nodeImgUrl, passbookTimeline.nodeImgUrl) && Intrinsics.areEqual(this.description, passbookTimeline.description) && Intrinsics.areEqual(this.time, passbookTimeline.time) && Intrinsics.areEqual(this.ctas, passbookTimeline.ctas) && Intrinsics.areEqual(this.nodeStatus, passbookTimeline.nodeStatus);
    }

    public final ArrayList<CTAModelPlugin> getCtas() {
        return this.ctas;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImageurl() {
        return this.imageurl;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getNodeImgUrl() {
        return this.nodeImgUrl;
    }

    public final String getNodeStatus() {
        return this.nodeStatus;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.imageurl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nodeImgUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.time;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ArrayList<CTAModelPlugin> arrayList = this.ctas;
        int iHashCode7 = (iHashCode6 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str7 = this.nodeStatus;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setCtas(ArrayList<CTAModelPlugin> arrayList) {
        this.ctas = arrayList;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setImageurl(String str) {
        this.imageurl = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setNodeImgUrl(String str) {
        this.nodeImgUrl = str;
    }

    public final void setNodeStatus(String str) {
        this.nodeStatus = str;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "PassbookTimeline(imageurl=" + this.imageurl + ", message=" + this.message + ", title=" + this.title + ", nodeImgUrl=" + this.nodeImgUrl + ", description=" + this.description + ", time=" + this.time + ", ctas=" + this.ctas + ", nodeStatus=" + this.nodeStatus + ")";
    }

    public /* synthetic */ PassbookTimeline(String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : arrayList, (i10 & 128) != 0 ? null : str7);
    }

    public PassbookTimeline(String str, String str2, String str3, String str4, String str5, String str6, ArrayList<CTAModelPlugin> arrayList, String str7) {
        this.imageurl = str;
        this.message = str2;
        this.title = str3;
        this.nodeImgUrl = str4;
        this.description = str5;
        this.time = str6;
        this.ctas = arrayList;
        this.nodeStatus = str7;
    }
}
