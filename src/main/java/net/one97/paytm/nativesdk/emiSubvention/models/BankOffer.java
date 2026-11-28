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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/models/BankOffer;", "Landroid/os/Parcelable;", "amount", "", "<init>", "(Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "BankOfferDiscount", "BankOfferCashback", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankOffer$BankOfferCashback;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankOffer$BankOfferDiscount;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BankOffer implements Parcelable {
    public static final int $stable = 0;
    private final String amount;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/models/BankOffer$BankOfferCashback;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankOffer;", "_amount", "", "<init>", "(Ljava/lang/String;)V", "get_amount", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BankOfferCashback extends BankOffer {
        private final String _amount;
        public static final Parcelable.Creator<BankOfferCashback> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BankOfferCashback> {
            @Override // android.os.Parcelable.Creator
            public final BankOfferCashback createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new BankOfferCashback(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final BankOfferCashback[] newArray(int i10) {
                return new BankOfferCashback[i10];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankOfferCashback(String _amount) {
            super(_amount, null);
            Intrinsics.checkNotNullParameter(_amount, "_amount");
            this._amount = _amount;
        }

        public static /* synthetic */ BankOfferCashback copy$default(BankOfferCashback bankOfferCashback, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bankOfferCashback._amount;
            }
            return bankOfferCashback.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get_amount() {
            return this._amount;
        }

        public final BankOfferCashback copy(String _amount) {
            Intrinsics.checkNotNullParameter(_amount, "_amount");
            return new BankOfferCashback(_amount);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BankOfferCashback) && Intrinsics.areEqual(this._amount, ((BankOfferCashback) other)._amount);
        }

        public final String get_amount() {
            return this._amount;
        }

        public int hashCode() {
            return this._amount.hashCode();
        }

        public String toString() {
            return "BankOfferCashback(_amount=" + this._amount + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this._amount);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/models/BankOffer$BankOfferDiscount;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankOffer;", "_amount", "", "<init>", "(Ljava/lang/String;)V", "get_amount", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BankOfferDiscount extends BankOffer {
        private final String _amount;
        public static final Parcelable.Creator<BankOfferDiscount> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BankOfferDiscount> {
            @Override // android.os.Parcelable.Creator
            public final BankOfferDiscount createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new BankOfferDiscount(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final BankOfferDiscount[] newArray(int i10) {
                return new BankOfferDiscount[i10];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankOfferDiscount(String _amount) {
            super(_amount, null);
            Intrinsics.checkNotNullParameter(_amount, "_amount");
            this._amount = _amount;
        }

        public static /* synthetic */ BankOfferDiscount copy$default(BankOfferDiscount bankOfferDiscount, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bankOfferDiscount._amount;
            }
            return bankOfferDiscount.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get_amount() {
            return this._amount;
        }

        public final BankOfferDiscount copy(String _amount) {
            Intrinsics.checkNotNullParameter(_amount, "_amount");
            return new BankOfferDiscount(_amount);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BankOfferDiscount) && Intrinsics.areEqual(this._amount, ((BankOfferDiscount) other)._amount);
        }

        public final String get_amount() {
            return this._amount;
        }

        public int hashCode() {
            return this._amount.hashCode();
        }

        public String toString() {
            return "BankOfferDiscount(_amount=" + this._amount + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this._amount);
        }
    }

    public /* synthetic */ BankOffer(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getAmount() {
        return this.amount;
    }

    private BankOffer(String str) {
        this.amount = str;
    }
}
