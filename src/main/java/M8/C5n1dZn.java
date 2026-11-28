package M8;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.ppssdk.BankMTPpsInstrumnetDataModel;
import com.paytmbank.ppssdk.BankPPSMTPaymentInstrumnetItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class C5n1dZn implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        return new BankMTPpsInstrumnetDataModel(parcel.readInt() == 0 ? null : BankPPSMTPaymentInstrumnetItem.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BankPPSMTPaymentInstrumnetItem.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BankPPSMTPaymentInstrumnetItem.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BankPPSMTPaymentInstrumnetItem.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BankPPSMTPaymentInstrumnetItem.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BankPPSMTPaymentInstrumnetItem.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? BankPPSMTPaymentInstrumnetItem.CREATOR.createFromParcel(parcel) : null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new BankMTPpsInstrumnetDataModel[i10];
    }
}
