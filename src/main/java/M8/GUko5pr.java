package M8;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.ppssdk.model.BankPPSSFEventsMeta;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GUko5pr implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        HashMap map = null;
        Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
        Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
        if (parcel.readInt() != 0) {
            int i10 = parcel.readInt();
            HashMap map2 = new HashMap(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                map2.put(parcel.readString(), parcel.readString());
            }
            map = map2;
        }
        return new BankPPSSFEventsMeta(numValueOf, boolValueOf, map);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new BankPPSSFEventsMeta[i10];
    }
}
