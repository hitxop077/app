package net.one97.paytm.postpaymentsdk.model.p002enum;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentBottomLogoType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "UPI", "UPI_RUPAY", "UPI_AUTOPAY", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PostPaymentBottomLogoType implements Parcelable {
    UPI,
    UPI_RUPAY,
    UPI_AUTOPAY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final Parcelable.Creator<PostPaymentBottomLogoType> CREATOR = new Parcelable.Creator<PostPaymentBottomLogoType>() { // from class: net.one97.paytm.postpaymentsdk.model.enum.PostPaymentBottomLogoType.Creator
        @Override // android.os.Parcelable.Creator
        public final PostPaymentBottomLogoType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return PostPaymentBottomLogoType.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PostPaymentBottomLogoType[] newArray(int i10) {
            return new PostPaymentBottomLogoType[i10];
        }
    };

    public static EnumEntries<PostPaymentBottomLogoType> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }
}
