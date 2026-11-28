package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentBreakupTone;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PaymentBreakupRow;", "Landroid/os/Parcelable;", "", "label", "value", "Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;", "tone", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "vo5p9AUA", "eLbhX59K", "gmzPK", "Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;", "aXYSYCVY", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentBreakupRow implements Parcelable {
    public static final Parcelable.Creator<PaymentBreakupRow> CREATOR = new MY3jR();
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    @SerializedName("tone")
    private final PaymentBreakupTone tone;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    @SerializedName("label")
    private final String label;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    @SerializedName("value")
    private final String value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaymentBreakupRow[] newArray(int i10) {
            return new PaymentBreakupRow[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaymentBreakupRow createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentBreakupRow(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : PaymentBreakupTone.CREATOR.createFromParcel(parcel));
        }
    }

    public PaymentBreakupRow() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final PaymentBreakupTone getTone() {
        return this.tone;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentBreakupRow)) {
            return false;
        }
        PaymentBreakupRow paymentBreakupRow = (PaymentBreakupRow) other;
        return Intrinsics.areEqual(this.label, paymentBreakupRow.label) && Intrinsics.areEqual(this.value, paymentBreakupRow.value) && this.tone == paymentBreakupRow.tone;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PaymentBreakupTone paymentBreakupTone = this.tone;
        return iHashCode2 + (paymentBreakupTone != null ? paymentBreakupTone.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.label);
        dest.writeString(this.value);
        PaymentBreakupTone paymentBreakupTone = this.tone;
        if (paymentBreakupTone == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            paymentBreakupTone.writeToParcel(dest, flags);
        }
    }

    public PaymentBreakupRow(String str, String str2, PaymentBreakupTone paymentBreakupTone) {
        this.label = str;
        this.value = str2;
        this.tone = paymentBreakupTone;
    }

    public String toString() {
        return qYkcJkCHDCbfS.YZbxPJlFLskz + this.label + ", value=" + this.value + ", tone=" + this.tone + ")";
    }

    public /* synthetic */ PaymentBreakupRow(String str, String str2, PaymentBreakupTone paymentBreakupTone, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : paymentBreakupTone);
    }
}
