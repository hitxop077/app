package Yk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: renamed from: Yk.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, d2 = {"LYk/MY3jR;", "", "", SFAsyncDataSourceManager.DESTINATION_HEADER, "LYk/AAnYcst;", "message", "", "LYk/N1vNRFSd;", "cta", "ctaList", "<init>", "(Ljava/lang/String;LYk/AAnYcst;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "eLbhX59K", "aXYSYCVY", "LYk/AAnYcst;", "zDWsfFRp", "()LYk/AAnYcst;", "Ljava/util/List;", "()Ljava/util/List;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateBottomSheetDto {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("message")
    private final MandateBottomSheetMessageDto message;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("cta")
    private final List<MandateCtaDto> cta;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
    private final String header;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("ctaList")
    private final List<MandateCtaDto> ctaList;

    public MandateBottomSheetDto() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final List getCtaList() {
        return this.ctaList;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateBottomSheetDto)) {
            return false;
        }
        MandateBottomSheetDto mandateBottomSheetDto = (MandateBottomSheetDto) other;
        return Intrinsics.areEqual(this.header, mandateBottomSheetDto.header) && Intrinsics.areEqual(this.message, mandateBottomSheetDto.message) && Intrinsics.areEqual(this.cta, mandateBottomSheetDto.cta) && Intrinsics.areEqual(this.ctaList, mandateBottomSheetDto.ctaList);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final List getCta() {
        return this.cta;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MandateBottomSheetMessageDto mandateBottomSheetMessageDto = this.message;
        int iHashCode2 = (iHashCode + (mandateBottomSheetMessageDto == null ? 0 : mandateBottomSheetMessageDto.hashCode())) * 31;
        List<MandateCtaDto> list = this.cta;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<MandateCtaDto> list2 = this.ctaList;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "MandateBottomSheetDto(header=" + this.header + ", message=" + this.message + ", cta=" + this.cta + ", ctaList=" + this.ctaList + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final MandateBottomSheetMessageDto getMessage() {
        return this.message;
    }

    public MandateBottomSheetDto(String str, MandateBottomSheetMessageDto mandateBottomSheetMessageDto, List list, List list2) {
        this.header = str;
        this.message = mandateBottomSheetMessageDto;
        this.cta = list;
        this.ctaList = list2;
    }

    public /* synthetic */ MandateBottomSheetDto(String str, MandateBottomSheetMessageDto mandateBottomSheetMessageDto, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : mandateBottomSheetMessageDto, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : list2);
    }
}
