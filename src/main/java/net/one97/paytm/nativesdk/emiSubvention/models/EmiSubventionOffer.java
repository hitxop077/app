package net.one97.paytm.nativesdk.emiSubvention.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB\u001b\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiSubventionOffer;", "Landroid/os/Parcelable;", "_subventionType", "Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;", "_amount", "", "<init>", "(Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;Ljava/lang/String;)V", "get_subventionType", "()Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;", "get_amount", "()Ljava/lang/String;", "EmiSubventionOfferDiscount", "EmiSubventionOfferCashback", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiSubventionOffer$EmiSubventionOfferCashback;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiSubventionOffer$EmiSubventionOfferDiscount;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class EmiSubventionOffer implements Parcelable {
    public static final int $stable = 0;
    private final String _amount;
    private final SDKConstants.EmiSubventionType _subventionType;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiSubventionOffer$EmiSubventionOfferCashback;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiSubventionOffer;", "amount", "", "subventionType", "Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;)V", "getAmount", "()Ljava/lang/String;", "getSubventionType", "()Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;", "component1", "component2", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EmiSubventionOfferCashback extends EmiSubventionOffer {
        private final String amount;
        private final SDKConstants.EmiSubventionType subventionType;
        public static final Parcelable.Creator<EmiSubventionOfferCashback> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<EmiSubventionOfferCashback> {
            @Override // android.os.Parcelable.Creator
            public final EmiSubventionOfferCashback createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new EmiSubventionOfferCashback(parcel.readString(), parcel.readInt() == 0 ? null : SDKConstants.EmiSubventionType.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            public final EmiSubventionOfferCashback[] newArray(int i10) {
                return new EmiSubventionOfferCashback[i10];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmiSubventionOfferCashback(String amount, SDKConstants.EmiSubventionType emiSubventionType) {
            super(emiSubventionType, amount, null);
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.amount = amount;
            this.subventionType = emiSubventionType;
        }

        public static /* synthetic */ EmiSubventionOfferCashback copy$default(EmiSubventionOfferCashback emiSubventionOfferCashback, String str, SDKConstants.EmiSubventionType emiSubventionType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = emiSubventionOfferCashback.amount;
            }
            if ((i10 & 2) != 0) {
                emiSubventionType = emiSubventionOfferCashback.subventionType;
            }
            return emiSubventionOfferCashback.copy(str, emiSubventionType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SDKConstants.EmiSubventionType getSubventionType() {
            return this.subventionType;
        }

        public final EmiSubventionOfferCashback copy(String amount, SDKConstants.EmiSubventionType subventionType) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            return new EmiSubventionOfferCashback(amount, subventionType);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmiSubventionOfferCashback)) {
                return false;
            }
            EmiSubventionOfferCashback emiSubventionOfferCashback = (EmiSubventionOfferCashback) other;
            return Intrinsics.areEqual(this.amount, emiSubventionOfferCashback.amount) && this.subventionType == emiSubventionOfferCashback.subventionType;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final SDKConstants.EmiSubventionType getSubventionType() {
            return this.subventionType;
        }

        public int hashCode() {
            int iHashCode = this.amount.hashCode() * 31;
            SDKConstants.EmiSubventionType emiSubventionType = this.subventionType;
            return iHashCode + (emiSubventionType == null ? 0 : emiSubventionType.hashCode());
        }

        public String toString() {
            return "EmiSubventionOfferCashback(amount=" + this.amount + ", subventionType=" + this.subventionType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.amount);
            SDKConstants.EmiSubventionType emiSubventionType = this.subventionType;
            if (emiSubventionType == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(emiSubventionType.name());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiSubventionOffer$EmiSubventionOfferDiscount;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiSubventionOffer;", "amount", "", "subventionType", "Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;)V", "getAmount", "()Ljava/lang/String;", "getSubventionType", "()Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;", "component1", "component2", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EmiSubventionOfferDiscount extends EmiSubventionOffer {
        private final String amount;
        private final SDKConstants.EmiSubventionType subventionType;
        public static final Parcelable.Creator<EmiSubventionOfferDiscount> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<EmiSubventionOfferDiscount> {
            @Override // android.os.Parcelable.Creator
            public final EmiSubventionOfferDiscount createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new EmiSubventionOfferDiscount(parcel.readString(), parcel.readInt() == 0 ? null : SDKConstants.EmiSubventionType.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            public final EmiSubventionOfferDiscount[] newArray(int i10) {
                return new EmiSubventionOfferDiscount[i10];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmiSubventionOfferDiscount(String amount, SDKConstants.EmiSubventionType emiSubventionType) {
            super(emiSubventionType, amount, null);
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.amount = amount;
            this.subventionType = emiSubventionType;
        }

        public static /* synthetic */ EmiSubventionOfferDiscount copy$default(EmiSubventionOfferDiscount emiSubventionOfferDiscount, String str, SDKConstants.EmiSubventionType emiSubventionType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = emiSubventionOfferDiscount.amount;
            }
            if ((i10 & 2) != 0) {
                emiSubventionType = emiSubventionOfferDiscount.subventionType;
            }
            return emiSubventionOfferDiscount.copy(str, emiSubventionType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SDKConstants.EmiSubventionType getSubventionType() {
            return this.subventionType;
        }

        public final EmiSubventionOfferDiscount copy(String amount, SDKConstants.EmiSubventionType subventionType) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            return new EmiSubventionOfferDiscount(amount, subventionType);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmiSubventionOfferDiscount)) {
                return false;
            }
            EmiSubventionOfferDiscount emiSubventionOfferDiscount = (EmiSubventionOfferDiscount) other;
            return Intrinsics.areEqual(this.amount, emiSubventionOfferDiscount.amount) && this.subventionType == emiSubventionOfferDiscount.subventionType;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final SDKConstants.EmiSubventionType getSubventionType() {
            return this.subventionType;
        }

        public int hashCode() {
            int iHashCode = this.amount.hashCode() * 31;
            SDKConstants.EmiSubventionType emiSubventionType = this.subventionType;
            return iHashCode + (emiSubventionType == null ? 0 : emiSubventionType.hashCode());
        }

        public String toString() {
            return "EmiSubventionOfferDiscount(amount=" + this.amount + ", subventionType=" + this.subventionType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.amount);
            SDKConstants.EmiSubventionType emiSubventionType = this.subventionType;
            if (emiSubventionType == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(emiSubventionType.name());
            }
        }
    }

    public /* synthetic */ EmiSubventionOffer(SDKConstants.EmiSubventionType emiSubventionType, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(emiSubventionType, str);
    }

    public final String get_amount() {
        return this._amount;
    }

    public final SDKConstants.EmiSubventionType get_subventionType() {
        return this._subventionType;
    }

    private EmiSubventionOffer(SDKConstants.EmiSubventionType emiSubventionType, String str) {
        this._subventionType = emiSubventionType;
        this._amount = str;
    }
}
