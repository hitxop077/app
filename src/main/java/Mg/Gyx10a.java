package Mg;

import Hg.CurrencyConversionDetailsDto;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Gyx10a extends NUIvmoc {
    public static final int $stable = 8;
    private final CurrencyConversionDetailsDto currencyConversionDetails;
    private String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(String title, CurrencyConversionDetailsDto currencyConversionDetails) {
        super(title);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(currencyConversionDetails, "currencyConversionDetails");
        this.title = title;
        this.currencyConversionDetails = currencyConversionDetails;
    }

    public static /* synthetic */ Gyx10a copy$default(Gyx10a gyx10a, String str, CurrencyConversionDetailsDto currencyConversionDetailsDto, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gyx10a.title;
        }
        if ((i10 & 2) != 0) {
            currencyConversionDetailsDto = gyx10a.currencyConversionDetails;
        }
        return gyx10a.copy(str, currencyConversionDetailsDto);
    }

    @Override // Mg.NUIvmoc
    public Object clone() {
        return super.clone();
    }

    public final String component1() {
        return this.title;
    }

    public final CurrencyConversionDetailsDto component2() {
        return this.currencyConversionDetails;
    }

    public final Gyx10a copy(String title, CurrencyConversionDetailsDto currencyConversionDetails) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(currencyConversionDetails, "currencyConversionDetails");
        return new Gyx10a(title, currencyConversionDetails);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Gyx10a)) {
            return false;
        }
        Gyx10a gyx10a = (Gyx10a) obj;
        return Intrinsics.areEqual(this.title, gyx10a.title) && Intrinsics.areEqual(this.currencyConversionDetails, gyx10a.currencyConversionDetails);
    }

    public final CurrencyConversionDetailsDto getCurrencyConversionDetails() {
        return this.currencyConversionDetails;
    }

    @Override // Mg.NUIvmoc
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.currencyConversionDetails.hashCode();
    }

    @Override // Mg.NUIvmoc
    public void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "UTHDetailsBottomSheetCurrencyConversionItem(title=" + this.title + ", currencyConversionDetails=" + this.currencyConversionDetails + ")";
    }
}
