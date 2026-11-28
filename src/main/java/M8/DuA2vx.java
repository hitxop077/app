package M8;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.ppssdk.model.BankPPSInternationalTxnDetails;
import com.paytmbank.ppssdk.model.BankPPSPairDetails;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class DuA2vx implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 != i10; i11++) {
            arrayList.add(BankPPSPairDetails.CREATOR.createFromParcel(parcel));
        }
        int i12 = parcel.readInt();
        ArrayList arrayList2 = new ArrayList(i12);
        for (int i13 = 0; i13 != i12; i13++) {
            arrayList2.add(BankPPSPairDetails.CREATOR.createFromParcel(parcel));
        }
        return new BankPPSInternationalTxnDetails(string, string2, arrayList, arrayList2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new BankPPSInternationalTxnDetails[i10];
    }
}
