package p730y2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: y2.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J|\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b*\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b+\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b,\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b-\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b.\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b/\u0010\u0012¨\u00060"}, d2 = {"Ly2/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "id", "", "ptId", "ptName", "ptPic", "channelUrl", "contactName", "contactPhone", "contactPic", "contactId", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ly2/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getId", "Ljava/lang/String;", "getPtId", "getPtName", "getPtPic", "getChannelUrl", "getContactName", "getContactPhone", "getContactPic", "getContactId", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MPCContactItem implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("channelUrl")
    private final String channelUrl;

    @SerializedName("contactId")
    private final String contactId;

    @SerializedName("contactName")
    private final String contactName;

    @SerializedName("contactPhone")
    private final String contactPhone;

    @SerializedName("contactPic")
    private final String contactPic;

    @SerializedName("id")
    private final Long id;

    @SerializedName("ptId")
    private final String ptId;

    @SerializedName("ptName")
    private final String ptName;

    @SerializedName("ptPic")
    private final String ptPic;

    public MPCContactItem() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ MPCContactItem copy$default(MPCContactItem mPCContactItem, Long l10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = mPCContactItem.id;
        }
        if ((i10 & 2) != 0) {
            str = mPCContactItem.ptId;
        }
        if ((i10 & 4) != 0) {
            str2 = mPCContactItem.ptName;
        }
        if ((i10 & 8) != 0) {
            str3 = mPCContactItem.ptPic;
        }
        if ((i10 & 16) != 0) {
            str4 = mPCContactItem.channelUrl;
        }
        if ((i10 & 32) != 0) {
            str5 = mPCContactItem.contactName;
        }
        if ((i10 & 64) != 0) {
            str6 = mPCContactItem.contactPhone;
        }
        if ((i10 & 128) != 0) {
            str7 = mPCContactItem.contactPic;
        }
        if ((i10 & 256) != 0) {
            str8 = mPCContactItem.contactId;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        String str14 = str2;
        return mPCContactItem.copy(l10, str, str14, str3, str13, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPtId() {
        return this.ptId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPtName() {
        return this.ptName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPtPic() {
        return this.ptPic;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChannelUrl() {
        return this.channelUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getContactPhone() {
        return this.contactPhone;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getContactPic() {
        return this.contactPic;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getContactId() {
        return this.contactId;
    }

    public final MPCContactItem copy(Long id2, String ptId, String ptName, String ptPic, String channelUrl, String contactName, String contactPhone, String contactPic, String contactId) {
        return new MPCContactItem(id2, ptId, ptName, ptPic, channelUrl, contactName, contactPhone, contactPic, contactId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MPCContactItem)) {
            return false;
        }
        MPCContactItem mPCContactItem = (MPCContactItem) other;
        return Intrinsics.areEqual(this.id, mPCContactItem.id) && Intrinsics.areEqual(this.ptId, mPCContactItem.ptId) && Intrinsics.areEqual(this.ptName, mPCContactItem.ptName) && Intrinsics.areEqual(this.ptPic, mPCContactItem.ptPic) && Intrinsics.areEqual(this.channelUrl, mPCContactItem.channelUrl) && Intrinsics.areEqual(this.contactName, mPCContactItem.contactName) && Intrinsics.areEqual(this.contactPhone, mPCContactItem.contactPhone) && Intrinsics.areEqual(this.contactPic, mPCContactItem.contactPic) && Intrinsics.areEqual(this.contactId, mPCContactItem.contactId);
    }

    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public final String getContactId() {
        return this.contactId;
    }

    public final String getContactName() {
        return this.contactName;
    }

    public final String getContactPhone() {
        return this.contactPhone;
    }

    public final String getContactPic() {
        return this.contactPic;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getPtId() {
        return this.ptId;
    }

    public final String getPtName() {
        return this.ptName;
    }

    public final String getPtPic() {
        return this.ptPic;
    }

    public int hashCode() {
        Long l10 = this.id;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.ptId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ptName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ptPic;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.channelUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.contactName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.contactPhone;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.contactPic;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.contactId;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "MPCContactItem(id=" + this.id + ", ptId=" + this.ptId + ", ptName=" + this.ptName + ", ptPic=" + this.ptPic + ", channelUrl=" + this.channelUrl + ", contactName=" + this.contactName + ", contactPhone=" + this.contactPhone + ", contactPic=" + this.contactPic + ", contactId=" + this.contactId + ")";
    }

    public MPCContactItem(Long l10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.id = l10;
        this.ptId = str;
        this.ptName = str2;
        this.ptPic = str3;
        this.channelUrl = str4;
        this.contactName = str5;
        this.contactPhone = str6;
        this.contactPic = str7;
        this.contactId = str8;
    }

    public /* synthetic */ MPCContactItem(Long l10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8);
    }
}
