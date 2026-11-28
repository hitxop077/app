package p676w6;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements IJRDataModel {
    private boolean isSelected;
    private String mBankChannelCode;
    private String mBankLogoUrl;
    private String mBankName;
    private ArrayList<String> mUserNameList;

    public MY3jR(String str, String str2, ArrayList<String> arrayList, boolean z10, String str3) {
        this.mBankName = str;
        this.mBankLogoUrl = str2;
        this.mUserNameList = arrayList;
        this.isSelected = z10;
        this.mBankChannelCode = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, ArrayList arrayList, boolean z10, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.mBankName;
        }
        if ((i10 & 2) != 0) {
            str2 = mY3jR.mBankLogoUrl;
        }
        if ((i10 & 4) != 0) {
            arrayList = mY3jR.mUserNameList;
        }
        if ((i10 & 8) != 0) {
            z10 = mY3jR.isSelected;
        }
        if ((i10 & 16) != 0) {
            str3 = mY3jR.mBankChannelCode;
        }
        String str4 = str3;
        ArrayList arrayList2 = arrayList;
        return mY3jR.copy(str, str2, arrayList2, z10, str4);
    }

    public final String component1() {
        return this.mBankName;
    }

    public final String component2() {
        return this.mBankLogoUrl;
    }

    public final ArrayList<String> component3() {
        return this.mUserNameList;
    }

    public final boolean component4() {
        return this.isSelected;
    }

    public final String component5() {
        return this.mBankChannelCode;
    }

    public final MY3jR copy(String str, String str2, ArrayList<String> arrayList, boolean z10, String str3) {
        return new MY3jR(str, str2, arrayList, z10, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.mBankName, mY3jR.mBankName) && Intrinsics.areEqual(this.mBankLogoUrl, mY3jR.mBankLogoUrl) && Intrinsics.areEqual(this.mUserNameList, mY3jR.mUserNameList) && this.isSelected == mY3jR.isSelected && Intrinsics.areEqual(this.mBankChannelCode, mY3jR.mBankChannelCode);
    }

    public final String getMBankChannelCode() {
        return this.mBankChannelCode;
    }

    public final String getMBankLogoUrl() {
        return this.mBankLogoUrl;
    }

    public final String getMBankName() {
        return this.mBankName;
    }

    public final ArrayList<String> getMUserNameList() {
        return this.mUserNameList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        String str = this.mBankName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.mBankLogoUrl;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ArrayList<String> arrayList = this.mUserNameList;
        int iHashCode3 = (iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        boolean z10 = this.isSelected;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = (iHashCode3 + r10) * 31;
        String str3 = this.mBankChannelCode;
        return i10 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setMBankChannelCode(String str) {
        this.mBankChannelCode = str;
    }

    public final void setMBankLogoUrl(String str) {
        this.mBankLogoUrl = str;
    }

    public final void setMBankName(String str) {
        this.mBankName = str;
    }

    public final void setMUserNameList(ArrayList<String> arrayList) {
        this.mUserNameList = arrayList;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public String toString() {
        return "BankUserName(mBankName=" + this.mBankName + ", mBankLogoUrl=" + this.mBankLogoUrl + ", mUserNameList=" + this.mUserNameList + ", isSelected=" + this.isSelected + ", mBankChannelCode=" + this.mBankChannelCode + ")";
    }
}
