package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u001fR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%¨\u0006)"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/ConvenienceFeeDetails;", "Landroid/os/Parcelable;", "", "headerText", "", "Lnet/one97/paytm/postpaymentsdk/model/PairDetails;", "paymentDetails", "totalPaymentDetails", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "setHeaderText", "(Ljava/lang/String;)V", "vo5p9AUA", "Ljava/util/List;", "aXYSYCVY", "()Ljava/util/List;", "setPaymentDetails", "(Ljava/util/List;)V", "gmzPK", "eLbhX59K", "setTotalPaymentDetails", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConvenienceFeeDetails implements Parcelable {
    public static final Parcelable.Creator<ConvenienceFeeDetails> CREATOR = new MY3jR();
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public List totalPaymentDetails;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String headerText;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public List paymentDetails;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ConvenienceFeeDetails[] newArray(int i10) {
            return new ConvenienceFeeDetails[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ConvenienceFeeDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                arrayList.add(PairDetails.CREATOR.createFromParcel(parcel));
            }
            int i12 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i12);
            for (int i13 = 0; i13 != i12; i13++) {
                arrayList2.add(PairDetails.CREATOR.createFromParcel(parcel));
            }
            return new ConvenienceFeeDetails(string, arrayList, arrayList2);
        }
    }

    public ConvenienceFeeDetails(String headerText, List paymentDetails, List totalPaymentDetails) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        Intrinsics.checkNotNullParameter(totalPaymentDetails, "totalPaymentDetails");
        this.headerText = headerText;
        this.paymentDetails = paymentDetails;
        this.totalPaymentDetails = totalPaymentDetails;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final List getPaymentDetails() {
        return this.paymentDetails;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final List getTotalPaymentDetails() {
        return this.totalPaymentDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConvenienceFeeDetails)) {
            return false;
        }
        ConvenienceFeeDetails convenienceFeeDetails = (ConvenienceFeeDetails) other;
        return Intrinsics.areEqual(this.headerText, convenienceFeeDetails.headerText) && Intrinsics.areEqual(this.paymentDetails, convenienceFeeDetails.paymentDetails) && Intrinsics.areEqual(this.totalPaymentDetails, convenienceFeeDetails.totalPaymentDetails);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    public int hashCode() {
        return (((this.headerText.hashCode() * 31) + this.paymentDetails.hashCode()) * 31) + this.totalPaymentDetails.hashCode();
    }

    public String toString() {
        return "ConvenienceFeeDetails(headerText=" + this.headerText + ", paymentDetails=" + this.paymentDetails + ", totalPaymentDetails=" + this.totalPaymentDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.headerText);
        List list = this.paymentDetails;
        dest.writeInt(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((PairDetails) it2.next()).writeToParcel(dest, flags);
        }
        List list2 = this.totalPaymentDetails;
        dest.writeInt(list2.size());
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            ((PairDetails) it3.next()).writeToParcel(dest, flags);
        }
    }
}
