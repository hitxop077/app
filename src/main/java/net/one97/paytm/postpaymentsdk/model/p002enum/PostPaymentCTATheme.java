package net.one97.paytm.postpaymentsdk.model.p002enum;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTATheme;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "LINK", "RECT_DEFAULT", "RECT_HALLOW", "CIRCULAR_RECT_DEFAULT", "CIRCULAR_RECT_HALLOW", "ACCENT_WHITE", "PRIMARY_YELLOW", "PRIMARY_RED", "PRIMARY_CIRCULAR_RECT_GREEN", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PostPaymentCTATheme implements Parcelable {
    LINK,
    RECT_DEFAULT,
    RECT_HALLOW,
    CIRCULAR_RECT_DEFAULT,
    CIRCULAR_RECT_HALLOW,
    ACCENT_WHITE,
    PRIMARY_YELLOW,
    PRIMARY_RED,
    PRIMARY_CIRCULAR_RECT_GREEN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final Parcelable.Creator<PostPaymentCTATheme> CREATOR = new Parcelable.Creator<PostPaymentCTATheme>() { // from class: net.one97.paytm.postpaymentsdk.model.enum.PostPaymentCTATheme.Creator
        @Override // android.os.Parcelable.Creator
        public final PostPaymentCTATheme createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return PostPaymentCTATheme.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PostPaymentCTATheme[] newArray(int i10) {
            return new PostPaymentCTATheme[i10];
        }
    };

    public static EnumEntries<PostPaymentCTATheme> getEntries() {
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
