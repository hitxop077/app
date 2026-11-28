package M8;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.ppssdk.model.BankPPSShareToWhatsAppModel;
import com.paytmbank.ppssdk.model.BankPPSUserModel;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IJQvNt implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        return new BankPPSShareToWhatsAppModel(BankPPSUserModel.CREATOR.createFromParcel(parcel), (Uri) parcel.readParcelable(BankPPSShareToWhatsAppModel.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? null : BankPPSSourceVertical.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new BankPPSShareToWhatsAppModel[i10];
    }
}
