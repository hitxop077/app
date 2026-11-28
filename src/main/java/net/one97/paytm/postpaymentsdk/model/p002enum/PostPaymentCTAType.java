package net.one97.paytm.postpaymentsdk.model.p002enum;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bj\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTAType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, "INLINE", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PostPaymentCTAType implements Parcelable {
    DEFAULT,
    INLINE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final Parcelable.Creator<PostPaymentCTAType> CREATOR = new Parcelable.Creator<PostPaymentCTAType>() { // from class: net.one97.paytm.postpaymentsdk.model.enum.PostPaymentCTAType.Creator
        @Override // android.os.Parcelable.Creator
        public final PostPaymentCTAType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return PostPaymentCTAType.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PostPaymentCTAType[] newArray(int i10) {
            return new PostPaymentCTAType[i10];
        }
    };

    public static EnumEntries<PostPaymentCTAType> getEntries() {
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
