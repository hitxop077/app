package net.one97.paytm.postpaymentsdk.model.p002enum;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentInstrumentTypes;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", SDKConstants.GA_KEY_UPI, "UpiCC", "UpiLite", "UpiAutopay", "UpiLiteAutoPay", "UpiCircle", "GiftVoucher", "Wallet", "UpiEMI", "Postpaid", "PaytmPostpaid", "CardPostpayEmiNB", "PaytmNetbanking", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PaymentInstrumentTypes implements Parcelable {
    Upi,
    UpiCC,
    UpiLite,
    UpiAutopay,
    UpiLiteAutoPay,
    UpiCircle,
    GiftVoucher,
    Wallet,
    UpiEMI,
    Postpaid,
    PaytmPostpaid,
    CardPostpayEmiNB,
    PaytmNetbanking;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final Parcelable.Creator<PaymentInstrumentTypes> CREATOR = new Parcelable.Creator<PaymentInstrumentTypes>() { // from class: net.one97.paytm.postpaymentsdk.model.enum.PaymentInstrumentTypes.Creator
        @Override // android.os.Parcelable.Creator
        public final PaymentInstrumentTypes createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return PaymentInstrumentTypes.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PaymentInstrumentTypes[] newArray(int i10) {
            return new PaymentInstrumentTypes[i10];
        }
    };

    public static EnumEntries<PaymentInstrumentTypes> getEntries() {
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
