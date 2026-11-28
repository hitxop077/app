package net.one97.paytm.upi.transaction.common.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fHÆ\u0003Jh\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010,J\u0006\u0010-\u001a\u00020.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020.HÖ\u0001J\t\u00104\u001a\u00020\u0004HÖ\u0001J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020.R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006:"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/BalanceData;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "totalBalanceInString", "", "totalBalance", "", "totalBalanceNarration", "totalBalancePrefix", "liteBalance", "totalBalancePreExpansionDescription", "balanceDetails", "", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTotalBalanceInString", "()Ljava/lang/String;", "setTotalBalanceInString", "(Ljava/lang/String;)V", "getTotalBalance", "()Ljava/lang/Double;", "setTotalBalance", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getTotalBalanceNarration", "setTotalBalanceNarration", "getTotalBalancePrefix", "setTotalBalancePrefix", "getLiteBalance", "setLiteBalance", "getTotalBalancePreExpansionDescription", "setTotalBalancePreExpansionDescription", "getBalanceDetails", "()Ljava/util/List;", "setBalanceDetails", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lnet/one97/paytm/upi/transaction/common/models/payment/BalanceData;", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BalanceData implements Parcelable, IJRDataModel {
    public static final Parcelable.Creator<BalanceData> CREATOR = new MY3jR();
    private List<String> balanceDetails;
    private String liteBalance;
    private Double totalBalance;
    private String totalBalanceInString;
    private String totalBalanceNarration;
    private String totalBalancePreExpansionDescription;
    private String totalBalancePrefix;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final BalanceData[] newArray(int i10) {
            return new BalanceData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final BalanceData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BalanceData(parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }
    }

    public BalanceData() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BalanceData copy$default(BalanceData balanceData, String str, Double d10, String str2, String str3, String str4, String str5, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = balanceData.totalBalanceInString;
        }
        if ((i10 & 2) != 0) {
            d10 = balanceData.totalBalance;
        }
        if ((i10 & 4) != 0) {
            str2 = balanceData.totalBalanceNarration;
        }
        if ((i10 & 8) != 0) {
            str3 = balanceData.totalBalancePrefix;
        }
        if ((i10 & 16) != 0) {
            str4 = balanceData.liteBalance;
        }
        if ((i10 & 32) != 0) {
            str5 = balanceData.totalBalancePreExpansionDescription;
        }
        if ((i10 & 64) != 0) {
            list = balanceData.balanceDetails;
        }
        String str6 = str5;
        List list2 = list;
        String str7 = str4;
        String str8 = str2;
        return balanceData.copy(str, d10, str8, str3, str7, str6, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotalBalanceInString() {
        return this.totalBalanceInString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getTotalBalance() {
        return this.totalBalance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalBalanceNarration() {
        return this.totalBalanceNarration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalBalancePrefix() {
        return this.totalBalancePrefix;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLiteBalance() {
        return this.liteBalance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTotalBalancePreExpansionDescription() {
        return this.totalBalancePreExpansionDescription;
    }

    public final List<String> component7() {
        return this.balanceDetails;
    }

    public final BalanceData copy(String totalBalanceInString, Double totalBalance, String totalBalanceNarration, String totalBalancePrefix, String liteBalance, String totalBalancePreExpansionDescription, List<String> balanceDetails) {
        return new BalanceData(totalBalanceInString, totalBalance, totalBalanceNarration, totalBalancePrefix, liteBalance, totalBalancePreExpansionDescription, balanceDetails);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BalanceData)) {
            return false;
        }
        BalanceData balanceData = (BalanceData) other;
        return Intrinsics.areEqual(this.totalBalanceInString, balanceData.totalBalanceInString) && Intrinsics.areEqual((Object) this.totalBalance, (Object) balanceData.totalBalance) && Intrinsics.areEqual(this.totalBalanceNarration, balanceData.totalBalanceNarration) && Intrinsics.areEqual(this.totalBalancePrefix, balanceData.totalBalancePrefix) && Intrinsics.areEqual(this.liteBalance, balanceData.liteBalance) && Intrinsics.areEqual(this.totalBalancePreExpansionDescription, balanceData.totalBalancePreExpansionDescription) && Intrinsics.areEqual(this.balanceDetails, balanceData.balanceDetails);
    }

    public final List<String> getBalanceDetails() {
        return this.balanceDetails;
    }

    public final String getLiteBalance() {
        return this.liteBalance;
    }

    public final Double getTotalBalance() {
        return this.totalBalance;
    }

    public final String getTotalBalanceInString() {
        return this.totalBalanceInString;
    }

    public final String getTotalBalanceNarration() {
        return this.totalBalanceNarration;
    }

    public final String getTotalBalancePreExpansionDescription() {
        return this.totalBalancePreExpansionDescription;
    }

    public final String getTotalBalancePrefix() {
        return this.totalBalancePrefix;
    }

    public int hashCode() {
        String str = this.totalBalanceInString;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.totalBalance;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str2 = this.totalBalanceNarration;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.totalBalancePrefix;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.liteBalance;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.totalBalancePreExpansionDescription;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.balanceDetails;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final void setBalanceDetails(List<String> list) {
        this.balanceDetails = list;
    }

    public final void setLiteBalance(String str) {
        this.liteBalance = str;
    }

    public final void setTotalBalance(Double d10) {
        this.totalBalance = d10;
    }

    public final void setTotalBalanceInString(String str) {
        this.totalBalanceInString = str;
    }

    public final void setTotalBalanceNarration(String str) {
        this.totalBalanceNarration = str;
    }

    public final void setTotalBalancePreExpansionDescription(String str) {
        this.totalBalancePreExpansionDescription = str;
    }

    public final void setTotalBalancePrefix(String str) {
        this.totalBalancePrefix = str;
    }

    public String toString() {
        return "BalanceData(totalBalanceInString=" + this.totalBalanceInString + ", totalBalance=" + this.totalBalance + ", totalBalanceNarration=" + this.totalBalanceNarration + ", totalBalancePrefix=" + this.totalBalancePrefix + ", liteBalance=" + this.liteBalance + ", totalBalancePreExpansionDescription=" + this.totalBalancePreExpansionDescription + ", balanceDetails=" + this.balanceDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.totalBalanceInString);
        Double d10 = this.totalBalance;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
        dest.writeString(this.totalBalanceNarration);
        dest.writeString(this.totalBalancePrefix);
        dest.writeString(this.liteBalance);
        dest.writeString(this.totalBalancePreExpansionDescription);
        dest.writeStringList(this.balanceDetails);
    }

    public BalanceData(String str, Double d10, String str2, String str3, String str4, String str5, List<String> list) {
        this.totalBalanceInString = str;
        this.totalBalance = d10;
        this.totalBalanceNarration = str2;
        this.totalBalancePrefix = str3;
        this.liteBalance = str4;
        this.totalBalancePreExpansionDescription = str5;
        this.balanceDetails = list;
    }

    public /* synthetic */ BalanceData(String str, Double d10, String str2, String str3, String str4, String str5, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : d10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : list);
    }
}
