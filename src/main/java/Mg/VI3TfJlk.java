package Mg;

import Hg.AmountDto;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class VI3TfJlk extends NUIvmoc {
    public static final int $stable = 8;
    private final ArrayList<AmountDto> amountDetails;
    private String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(String title, ArrayList<AmountDto> amountDetails) {
        super(title);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(amountDetails, "amountDetails");
        this.title = title;
        this.amountDetails = amountDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VI3TfJlk copy$default(VI3TfJlk vI3TfJlk, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = vI3TfJlk.title;
        }
        if ((i10 & 2) != 0) {
            arrayList = vI3TfJlk.amountDetails;
        }
        return vI3TfJlk.copy(str, arrayList);
    }

    @Override // Mg.NUIvmoc
    public Object clone() {
        return super.clone();
    }

    public final String component1() {
        return this.title;
    }

    public final ArrayList<AmountDto> component2() {
        return this.amountDetails;
    }

    public final VI3TfJlk copy(String title, ArrayList<AmountDto> amountDetails) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(amountDetails, "amountDetails");
        return new VI3TfJlk(title, amountDetails);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return Intrinsics.areEqual(this.title, vI3TfJlk.title) && Intrinsics.areEqual(this.amountDetails, vI3TfJlk.amountDetails);
    }

    public final ArrayList<AmountDto> getAmountDetails() {
        return this.amountDetails;
    }

    @Override // Mg.NUIvmoc
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.amountDetails.hashCode();
    }

    @Override // Mg.NUIvmoc
    public void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "UTHDetailsBottomSheetChargesDetailItem(title=" + this.title + ", amountDetails=" + this.amountDetails + ")";
    }
}
