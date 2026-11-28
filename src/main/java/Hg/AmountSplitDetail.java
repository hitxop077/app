package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: renamed from: Hg.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J$\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J^\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010$R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010$R6\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u000e\"\u0004\b+\u0010,R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u00100R\u0011\u00101\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"LHg/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "purposeEnum", SFAsyncDataSourceManager.DESTINATION_HEADER, "subHeader", "Ljava/util/ArrayList;", "LHg/MY3jR;", "Lkotlin/collections/ArrayList;", "amountsInOrder", CJRQRScanResultModel.KEY_TOTAL_AMOUNT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;LHg/MY3jR;)V", "getAmountDetails", "()Ljava/util/ArrayList;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()LHg/MY3jR;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;LHg/MY3jR;)LHg/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPurposeEnum", "setPurposeEnum", "(Ljava/lang/String;)V", "getHeader", "setHeader", "getSubHeader", "setSubHeader", "Ljava/util/ArrayList;", "getAmountsInOrder", "setAmountsInOrder", "(Ljava/util/ArrayList;)V", "LHg/MY3jR;", "getTotalAmount", "setTotalAmount", "(LHg/MY3jR;)V", "isEmptyContainer", "()Z", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AmountSplitDetail extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("amountsInOrder")
    private ArrayList<AmountDto> amountsInOrder;

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
    private String header;

    @SerializedName("purposeEnum")
    private String purposeEnum;

    @SerializedName("subHeader")
    private String subHeader;

    @SerializedName(CJRQRScanResultModel.KEY_TOTAL_AMOUNT)
    private AmountDto totalAmount;

    public AmountSplitDetail() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AmountSplitDetail copy$default(AmountSplitDetail amountSplitDetail, String str, String str2, String str3, ArrayList arrayList, AmountDto amountDto, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = amountSplitDetail.purposeEnum;
        }
        if ((i10 & 2) != 0) {
            str2 = amountSplitDetail.header;
        }
        if ((i10 & 4) != 0) {
            str3 = amountSplitDetail.subHeader;
        }
        if ((i10 & 8) != 0) {
            arrayList = amountSplitDetail.amountsInOrder;
        }
        if ((i10 & 16) != 0) {
            amountDto = amountSplitDetail.totalAmount;
        }
        AmountDto amountDto2 = amountDto;
        String str4 = str3;
        return amountSplitDetail.copy(str, str2, str4, arrayList, amountDto2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPurposeEnum() {
        return this.purposeEnum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    public final ArrayList<AmountDto> component4() {
        return this.amountsInOrder;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AmountDto getTotalAmount() {
        return this.totalAmount;
    }

    public final AmountSplitDetail copy(String purposeEnum, String header, String subHeader, ArrayList<AmountDto> amountsInOrder, AmountDto totalAmount) {
        return new AmountSplitDetail(purposeEnum, header, subHeader, amountsInOrder, totalAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmountSplitDetail)) {
            return false;
        }
        AmountSplitDetail amountSplitDetail = (AmountSplitDetail) other;
        return Intrinsics.areEqual(this.purposeEnum, amountSplitDetail.purposeEnum) && Intrinsics.areEqual(this.header, amountSplitDetail.header) && Intrinsics.areEqual(this.subHeader, amountSplitDetail.subHeader) && Intrinsics.areEqual(this.amountsInOrder, amountSplitDetail.amountsInOrder) && Intrinsics.areEqual(this.totalAmount, amountSplitDetail.totalAmount);
    }

    public final ArrayList<AmountDto> getAmountDetails() {
        ArrayList<AmountDto> arrayList = this.amountsInOrder;
        ArrayList<AmountDto> arrayList2 = arrayList != null ? new ArrayList<>(arrayList) : null;
        ArrayList<AmountDto> arrayList3 = arrayList2 == null || arrayList2.isEmpty() ? null : arrayList2;
        if (arrayList3 != null) {
            AmountDto amountDto = arrayList3.get(arrayList3.size() - 1);
            if (amountDto != null) {
                amountDto.setDashedLineEnabled(true);
            }
            AmountDto amountDto2 = this.totalAmount;
            if (amountDto2 != null) {
                amountDto2.setTextBold(true);
                arrayList3.add(amountDto2);
            }
        }
        return arrayList2;
    }

    public final ArrayList<AmountDto> getAmountsInOrder() {
        return this.amountsInOrder;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getPurposeEnum() {
        return this.purposeEnum;
    }

    public final String getSubHeader() {
        return this.subHeader;
    }

    public final AmountDto getTotalAmount() {
        return this.totalAmount;
    }

    public int hashCode() {
        String str = this.purposeEnum;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.header;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subHeader;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList<AmountDto> arrayList = this.amountsInOrder;
        int iHashCode4 = (iHashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        AmountDto amountDto = this.totalAmount;
        return iHashCode4 + (amountDto != null ? amountDto.hashCode() : 0);
    }

    public final boolean isEmptyContainer() {
        return this.purposeEnum == null && this.header == null && this.subHeader == null && this.amountsInOrder == null && this.totalAmount == null;
    }

    public final void setAmountsInOrder(ArrayList<AmountDto> arrayList) {
        this.amountsInOrder = arrayList;
    }

    public final void setHeader(String str) {
        this.header = str;
    }

    public final void setPurposeEnum(String str) {
        this.purposeEnum = str;
    }

    public final void setSubHeader(String str) {
        this.subHeader = str;
    }

    public final void setTotalAmount(AmountDto amountDto) {
        this.totalAmount = amountDto;
    }

    public String toString() {
        return "AmountSplitDetail(purposeEnum=" + this.purposeEnum + ", header=" + this.header + ", subHeader=" + this.subHeader + ", amountsInOrder=" + this.amountsInOrder + ", totalAmount=" + this.totalAmount + ")";
    }

    public /* synthetic */ AmountSplitDetail(String str, String str2, String str3, ArrayList arrayList, AmountDto amountDto, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : arrayList, (i10 & 16) != 0 ? null : amountDto);
    }

    public AmountSplitDetail(String str, String str2, String str3, ArrayList<AmountDto> arrayList, AmountDto amountDto) {
        this.purposeEnum = str;
        this.header = str2;
        this.subHeader = str3;
        this.amountsInOrder = arrayList;
        this.totalAmount = amountDto;
    }
}
