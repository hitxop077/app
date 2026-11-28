package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.AliKj1I, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0004¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJL\u0010\r\u001a\u00020\u00002\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R6\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR6\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"LHg/AliKj1I;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Ljava/util/ArrayList;", "LHg/Gyx10a;", "Lkotlin/collections/ArrayList;", "nameOrder", "LHg/VI3TfJlk;", "logoOrder", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "component1", "()Ljava/util/ArrayList;", "component2", "copy", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)LHg/AliKj1I;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "getNameOrder", "setNameOrder", "(Ljava/util/ArrayList;)V", "getLogoOrder", "setLogoOrder", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SourceDetails extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("logoOrder")
    private ArrayList<LogoOrder> logoOrder;

    @SerializedName("nameOrder")
    private ArrayList<NameOrder> nameOrder;

    public SourceDetails() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SourceDetails copy$default(SourceDetails sourceDetails, ArrayList arrayList, ArrayList arrayList2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = sourceDetails.nameOrder;
        }
        if ((i10 & 2) != 0) {
            arrayList2 = sourceDetails.logoOrder;
        }
        return sourceDetails.copy(arrayList, arrayList2);
    }

    public final ArrayList<NameOrder> component1() {
        return this.nameOrder;
    }

    public final ArrayList<LogoOrder> component2() {
        return this.logoOrder;
    }

    public final SourceDetails copy(ArrayList<NameOrder> nameOrder, ArrayList<LogoOrder> logoOrder) {
        return new SourceDetails(nameOrder, logoOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceDetails)) {
            return false;
        }
        SourceDetails sourceDetails = (SourceDetails) other;
        return Intrinsics.areEqual(this.nameOrder, sourceDetails.nameOrder) && Intrinsics.areEqual(this.logoOrder, sourceDetails.logoOrder);
    }

    public final ArrayList<LogoOrder> getLogoOrder() {
        return this.logoOrder;
    }

    public final ArrayList<NameOrder> getNameOrder() {
        return this.nameOrder;
    }

    public int hashCode() {
        ArrayList<NameOrder> arrayList = this.nameOrder;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<LogoOrder> arrayList2 = this.logoOrder;
        return iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public final void setLogoOrder(ArrayList<LogoOrder> arrayList) {
        this.logoOrder = arrayList;
    }

    public final void setNameOrder(ArrayList<NameOrder> arrayList) {
        this.nameOrder = arrayList;
    }

    public String toString() {
        return "SourceDetails(nameOrder=" + this.nameOrder + ", logoOrder=" + this.logoOrder + ")";
    }

    public /* synthetic */ SourceDetails(ArrayList arrayList, ArrayList arrayList2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : arrayList2);
    }

    public SourceDetails(ArrayList<NameOrder> arrayList, ArrayList<LogoOrder> arrayList2) {
        this.nameOrder = arrayList;
        this.logoOrder = arrayList2;
    }
}
