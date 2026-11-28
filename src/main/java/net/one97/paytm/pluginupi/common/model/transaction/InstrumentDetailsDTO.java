package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012JX\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010#R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010+R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010(\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010(\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u0010+¨\u00060"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", ViewHolderFactory.TYPE_TEXT_HEADER, "subHeaderCTA", "title", "Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;", "collapsedSubHeader", "expandedSubHeader", "subHeader2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;)Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "setHeading", "(Ljava/lang/String;)V", "getSubHeaderCTA", "setSubHeaderCTA", "getTitle", "setTitle", "Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;", "getCollapsedSubHeader", "setCollapsedSubHeader", "(Lnet/one97/paytm/pluginupi/common/model/transaction/PGzD6265;)V", "getExpandedSubHeader", "setExpandedSubHeader", "getSubHeader2", "setSubHeader2", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentDetailsDTO extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("collapsedSubheader")
    private SubHeaderDTO collapsedSubHeader;

    @SerializedName("expandedSubheader")
    private SubHeaderDTO expandedSubHeader;

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
    private String heading;

    @SerializedName("subheader2")
    private SubHeaderDTO subHeader2;

    @SerializedName("subHeaderCta")
    private String subHeaderCTA;

    @SerializedName("title")
    private String title;

    public InstrumentDetailsDTO() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ InstrumentDetailsDTO copy$default(InstrumentDetailsDTO instrumentDetailsDTO, String str, String str2, String str3, SubHeaderDTO subHeaderDTO, SubHeaderDTO subHeaderDTO2, SubHeaderDTO subHeaderDTO3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = instrumentDetailsDTO.heading;
        }
        if ((i10 & 2) != 0) {
            str2 = instrumentDetailsDTO.subHeaderCTA;
        }
        if ((i10 & 4) != 0) {
            str3 = instrumentDetailsDTO.title;
        }
        if ((i10 & 8) != 0) {
            subHeaderDTO = instrumentDetailsDTO.collapsedSubHeader;
        }
        if ((i10 & 16) != 0) {
            subHeaderDTO2 = instrumentDetailsDTO.expandedSubHeader;
        }
        if ((i10 & 32) != 0) {
            subHeaderDTO3 = instrumentDetailsDTO.subHeader2;
        }
        SubHeaderDTO subHeaderDTO4 = subHeaderDTO2;
        SubHeaderDTO subHeaderDTO5 = subHeaderDTO3;
        return instrumentDetailsDTO.copy(str, str2, str3, subHeaderDTO, subHeaderDTO4, subHeaderDTO5);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubHeaderCTA() {
        return this.subHeaderCTA;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SubHeaderDTO getCollapsedSubHeader() {
        return this.collapsedSubHeader;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SubHeaderDTO getExpandedSubHeader() {
        return this.expandedSubHeader;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SubHeaderDTO getSubHeader2() {
        return this.subHeader2;
    }

    public final InstrumentDetailsDTO copy(String heading, String subHeaderCTA, String title, SubHeaderDTO collapsedSubHeader, SubHeaderDTO expandedSubHeader, SubHeaderDTO subHeader2) {
        return new InstrumentDetailsDTO(heading, subHeaderCTA, title, collapsedSubHeader, expandedSubHeader, subHeader2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentDetailsDTO)) {
            return false;
        }
        InstrumentDetailsDTO instrumentDetailsDTO = (InstrumentDetailsDTO) other;
        return Intrinsics.areEqual(this.heading, instrumentDetailsDTO.heading) && Intrinsics.areEqual(this.subHeaderCTA, instrumentDetailsDTO.subHeaderCTA) && Intrinsics.areEqual(this.title, instrumentDetailsDTO.title) && Intrinsics.areEqual(this.collapsedSubHeader, instrumentDetailsDTO.collapsedSubHeader) && Intrinsics.areEqual(this.expandedSubHeader, instrumentDetailsDTO.expandedSubHeader) && Intrinsics.areEqual(this.subHeader2, instrumentDetailsDTO.subHeader2);
    }

    public final SubHeaderDTO getCollapsedSubHeader() {
        return this.collapsedSubHeader;
    }

    public final SubHeaderDTO getExpandedSubHeader() {
        return this.expandedSubHeader;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final SubHeaderDTO getSubHeader2() {
        return this.subHeader2;
    }

    public final String getSubHeaderCTA() {
        return this.subHeaderCTA;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subHeaderCTA;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SubHeaderDTO subHeaderDTO = this.collapsedSubHeader;
        int iHashCode4 = (iHashCode3 + (subHeaderDTO == null ? 0 : subHeaderDTO.hashCode())) * 31;
        SubHeaderDTO subHeaderDTO2 = this.expandedSubHeader;
        int iHashCode5 = (iHashCode4 + (subHeaderDTO2 == null ? 0 : subHeaderDTO2.hashCode())) * 31;
        SubHeaderDTO subHeaderDTO3 = this.subHeader2;
        return iHashCode5 + (subHeaderDTO3 != null ? subHeaderDTO3.hashCode() : 0);
    }

    public final void setCollapsedSubHeader(SubHeaderDTO subHeaderDTO) {
        this.collapsedSubHeader = subHeaderDTO;
    }

    public final void setExpandedSubHeader(SubHeaderDTO subHeaderDTO) {
        this.expandedSubHeader = subHeaderDTO;
    }

    public final void setHeading(String str) {
        this.heading = str;
    }

    public final void setSubHeader2(SubHeaderDTO subHeaderDTO) {
        this.subHeader2 = subHeaderDTO;
    }

    public final void setSubHeaderCTA(String str) {
        this.subHeaderCTA = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "InstrumentDetailsDTO(heading=" + this.heading + ", subHeaderCTA=" + this.subHeaderCTA + ", title=" + this.title + ", collapsedSubHeader=" + this.collapsedSubHeader + ", expandedSubHeader=" + this.expandedSubHeader + ", subHeader2=" + this.subHeader2 + ")";
    }

    public /* synthetic */ InstrumentDetailsDTO(String str, String str2, String str3, SubHeaderDTO subHeaderDTO, SubHeaderDTO subHeaderDTO2, SubHeaderDTO subHeaderDTO3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : subHeaderDTO, (i10 & 16) != 0 ? null : subHeaderDTO2, (i10 & 32) != 0 ? null : subHeaderDTO3);
    }

    public InstrumentDetailsDTO(String str, String str2, String str3, SubHeaderDTO subHeaderDTO, SubHeaderDTO subHeaderDTO2, SubHeaderDTO subHeaderDTO3) {
        this.heading = str;
        this.subHeaderCTA = str2;
        this.title = str3;
        this.collapsedSubHeader = subHeaderDTO;
        this.expandedSubHeader = subHeaderDTO2;
        this.subHeader2 = subHeaderDTO3;
    }
}
