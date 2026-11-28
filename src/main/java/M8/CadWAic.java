package M8;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.ppssdk.model.BankPPPSMetaInfo;
import com.paytmbank.ppssdk.model.BankPPSTimeline;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class CadWAic implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        ArrayList arrayList2 = null;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfoCreateFromParcel = parcel.readInt() == 0 ? null : BankPPSTxnReferenceInfo.CREATOR.createFromParcel(parcel);
        if (parcel.readInt() == 0) {
            arrayList = null;
        } else {
            int i10 = parcel.readInt();
            arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                arrayList.add(BankPPPSMetaInfo.CREATOR.createFromParcel(parcel));
            }
        }
        if (parcel.readInt() != 0) {
            int i12 = parcel.readInt();
            arrayList2 = new ArrayList(i12);
            for (int i13 = 0; i13 != i12; i13++) {
                arrayList2.add(BankPPSTimeline.CREATOR.createFromParcel(parcel));
            }
        }
        return new BankPPSTxnMeta(string, bankPPSTxnReferenceInfoCreateFromParcel, arrayList, arrayList2, BankPPSUITheme.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new BankPPSTxnMeta[i10];
    }
}
