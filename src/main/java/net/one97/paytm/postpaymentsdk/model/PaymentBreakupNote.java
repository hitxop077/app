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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PaymentBreakupNote;", "Landroid/os/Parcelable;", "", "text", "Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;", "tone", SDKConstants.ICON_URL, "<init>", "(Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "aXYSYCVY", "vo5p9AUA", "Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;", "eLbhX59K", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;", "gmzPK", "eszJ2B0a", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentBreakupNote implements Parcelable {
    public static final Parcelable.Creator<PaymentBreakupNote> CREATOR = new MY3jR();
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    @SerializedName(SDKConstants.ICON_URL)
    private final String iconUrl;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    @SerializedName("text")
    private final String text;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    @SerializedName("tone")
    private final PaymentBreakupTone tone;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaymentBreakupNote[] newArray(int i10) {
            return new PaymentBreakupNote[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaymentBreakupNote createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentBreakupNote(parcel.readString(), parcel.readInt() == 0 ? null : PaymentBreakupTone.CREATOR.createFromParcel(parcel), parcel.readString());
        }
    }

    public PaymentBreakupNote() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final PaymentBreakupTone getTone() {
        return this.tone;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentBreakupNote)) {
            return false;
        }
        PaymentBreakupNote paymentBreakupNote = (PaymentBreakupNote) other;
        return Intrinsics.areEqual(this.text, paymentBreakupNote.text) && this.tone == paymentBreakupNote.tone && Intrinsics.areEqual(this.iconUrl, paymentBreakupNote.iconUrl);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PaymentBreakupTone paymentBreakupTone = this.tone;
        int iHashCode2 = (iHashCode + (paymentBreakupTone == null ? 0 : paymentBreakupTone.hashCode())) * 31;
        String str2 = this.iconUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PaymentBreakupNote(text=" + this.text + ", tone=" + this.tone + ", iconUrl=" + this.iconUrl + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        PaymentBreakupTone paymentBreakupTone = this.tone;
        if (paymentBreakupTone == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            paymentBreakupTone.writeToParcel(dest, flags);
        }
        dest.writeString(this.iconUrl);
    }

    public PaymentBreakupNote(String str, PaymentBreakupTone paymentBreakupTone, String str2) {
        this.text = str;
        this.tone = paymentBreakupTone;
        this.iconUrl = str2;
    }

    public /* synthetic */ PaymentBreakupNote(String str, PaymentBreakupTone paymentBreakupTone, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : paymentBreakupTone, (i10 & 4) != 0 ? null : str2);
    }
}
