package Mg;

import Hg.RefundOrOriginalPaymentDetailsDto;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AXWzg4r extends NUIvmoc {
    public static final int $stable = 8;
    private final boolean isViewDetailsCtaEnabled;
    private final ArrayList<RefundOrOriginalPaymentDetailsDto> refundDetails;
    private String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(String title, ArrayList<RefundOrOriginalPaymentDetailsDto> refundDetails, boolean z10) {
        super(title);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(refundDetails, "refundDetails");
        this.title = title;
        this.refundDetails = refundDetails;
        this.isViewDetailsCtaEnabled = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AXWzg4r copy$default(AXWzg4r aXWzg4r, String str, ArrayList arrayList, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aXWzg4r.title;
        }
        if ((i10 & 2) != 0) {
            arrayList = aXWzg4r.refundDetails;
        }
        if ((i10 & 4) != 0) {
            z10 = aXWzg4r.isViewDetailsCtaEnabled;
        }
        return aXWzg4r.copy(str, arrayList, z10);
    }

    @Override // Mg.NUIvmoc
    public Object clone() {
        return super.clone();
    }

    public final String component1() {
        return this.title;
    }

    public final ArrayList<RefundOrOriginalPaymentDetailsDto> component2() {
        return this.refundDetails;
    }

    public final boolean component3() {
        return this.isViewDetailsCtaEnabled;
    }

    public final AXWzg4r copy(String title, ArrayList<RefundOrOriginalPaymentDetailsDto> refundDetails, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(refundDetails, "refundDetails");
        return new AXWzg4r(title, refundDetails, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AXWzg4r)) {
            return false;
        }
        AXWzg4r aXWzg4r = (AXWzg4r) obj;
        return Intrinsics.areEqual(this.title, aXWzg4r.title) && Intrinsics.areEqual(this.refundDetails, aXWzg4r.refundDetails) && this.isViewDetailsCtaEnabled == aXWzg4r.isViewDetailsCtaEnabled;
    }

    public final ArrayList<RefundOrOriginalPaymentDetailsDto> getRefundDetails() {
        return this.refundDetails;
    }

    @Override // Mg.NUIvmoc
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.refundDetails.hashCode()) * 31) + Boolean.hashCode(this.isViewDetailsCtaEnabled);
    }

    public final boolean isViewDetailsCtaEnabled() {
        return this.isViewDetailsCtaEnabled;
    }

    @Override // Mg.NUIvmoc
    public void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "UTHDetailsBottomSheetRefundItem(title=" + this.title + ", refundDetails=" + this.refundDetails + ", isViewDetailsCtaEnabled=" + this.isViewDetailsCtaEnabled + ")";
    }
}
