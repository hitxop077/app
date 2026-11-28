package Mg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst extends JmXmcSi {
    public static final int $stable = 0;
    private final String errorMessage;
    private final int httpCode;
    private final boolean isFilterApplied;
    private final int pageNo;
    private final String responseCode;

    public AAnYcst(String str, String str2, int i10, int i11, boolean z10) {
        this.errorMessage = str;
        this.responseCode = str2;
        this.httpCode = i10;
        this.pageNo = i11;
        this.isFilterApplied = z10;
    }

    public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, String str, String str2, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = aAnYcst.errorMessage;
        }
        if ((i12 & 2) != 0) {
            str2 = aAnYcst.responseCode;
        }
        if ((i12 & 4) != 0) {
            i10 = aAnYcst.httpCode;
        }
        if ((i12 & 8) != 0) {
            i11 = aAnYcst.pageNo;
        }
        if ((i12 & 16) != 0) {
            z10 = aAnYcst.isFilterApplied;
        }
        boolean z11 = z10;
        int i13 = i10;
        return aAnYcst.copy(str, str2, i13, i11, z11);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final String component1() {
        return this.errorMessage;
    }

    public final String component2() {
        return this.responseCode;
    }

    public final int component3() {
        return this.httpCode;
    }

    public final int component4() {
        return this.pageNo;
    }

    public final boolean component5() {
        return this.isFilterApplied;
    }

    public final AAnYcst copy(String str, String str2, int i10, int i11, boolean z10) {
        return new AAnYcst(str, str2, i10, i11, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.errorMessage, aAnYcst.errorMessage) && Intrinsics.areEqual(this.responseCode, aAnYcst.responseCode) && this.httpCode == aAnYcst.httpCode && this.pageNo == aAnYcst.pageNo && this.isFilterApplied == aAnYcst.isFilterApplied;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public int hashCode() {
        String str = this.errorMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.responseCode;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.httpCode)) * 31) + Integer.hashCode(this.pageNo)) * 31) + Boolean.hashCode(this.isFilterApplied);
    }

    public final boolean isFilterApplied() {
        return this.isFilterApplied;
    }

    public String toString() {
        return "ErrorItem(errorMessage=" + this.errorMessage + ", responseCode=" + this.responseCode + ", httpCode=" + this.httpCode + ", pageNo=" + this.pageNo + ", isFilterApplied=" + this.isFilterApplied + ")";
    }
}
