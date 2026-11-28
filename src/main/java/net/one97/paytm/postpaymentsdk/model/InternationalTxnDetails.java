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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$¨\u0006'"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/InternationalTxnDetails;", "Landroid/os/Parcelable;", "", "foreignAmount", "foreignCurrency", "", "Lnet/one97/paytm/postpaymentsdk/model/PairDetails;", "paymentDetails", "convertedDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getForeignAmount", "vo5p9AUA", "getForeignCurrency", "gmzPK", "Ljava/util/List;", "aXYSYCVY", "()Ljava/util/List;", "zYD7SXW6", "eszJ2B0a", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InternationalTxnDetails implements Parcelable {
    public static final Parcelable.Creator<InternationalTxnDetails> CREATOR = new MY3jR();
    public static final int xINpNt2d = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final List paymentDetails;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String foreignAmount;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String foreignCurrency;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final List convertedDetails;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final InternationalTxnDetails[] newArray(int i10) {
            return new InternationalTxnDetails[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final InternationalTxnDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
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
            return new InternationalTxnDetails(string, string2, arrayList, arrayList2);
        }
    }

    public InternationalTxnDetails(String foreignAmount, String foreignCurrency, List paymentDetails, List convertedDetails) {
        Intrinsics.checkNotNullParameter(foreignAmount, "foreignAmount");
        Intrinsics.checkNotNullParameter(foreignCurrency, "foreignCurrency");
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        Intrinsics.checkNotNullParameter(convertedDetails, "convertedDetails");
        this.foreignAmount = foreignAmount;
        this.foreignCurrency = foreignCurrency;
        this.paymentDetails = paymentDetails;
        this.convertedDetails = convertedDetails;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final List getPaymentDetails() {
        return this.paymentDetails;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InternationalTxnDetails)) {
            return false;
        }
        InternationalTxnDetails internationalTxnDetails = (InternationalTxnDetails) other;
        return Intrinsics.areEqual(this.foreignAmount, internationalTxnDetails.foreignAmount) && Intrinsics.areEqual(this.foreignCurrency, internationalTxnDetails.foreignCurrency) && Intrinsics.areEqual(this.paymentDetails, internationalTxnDetails.paymentDetails) && Intrinsics.areEqual(this.convertedDetails, internationalTxnDetails.convertedDetails);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final List getConvertedDetails() {
        return this.convertedDetails;
    }

    public int hashCode() {
        return (((((this.foreignAmount.hashCode() * 31) + this.foreignCurrency.hashCode()) * 31) + this.paymentDetails.hashCode()) * 31) + this.convertedDetails.hashCode();
    }

    public String toString() {
        return "InternationalTxnDetails(foreignAmount=" + this.foreignAmount + ", foreignCurrency=" + this.foreignCurrency + ", paymentDetails=" + this.paymentDetails + ", convertedDetails=" + this.convertedDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.foreignAmount);
        dest.writeString(this.foreignCurrency);
        List list = this.paymentDetails;
        dest.writeInt(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((PairDetails) it2.next()).writeToParcel(dest, flags);
        }
        List list2 = this.convertedDetails;
        dest.writeInt(list2.size());
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            ((PairDetails) it3.next()).writeToParcel(dest, flags);
        }
    }
}
