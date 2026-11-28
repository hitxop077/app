package M8;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.ppssdk.C2;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class O5Z56VT6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        Uri uri = (Uri) parcel.readParcelable(C2.class.getClassLoader());
        Uri uri2 = (Uri) parcel.readParcelable(C2.class.getClassLoader());
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        boolean z10 = false;
        if (parcel.readInt() != 0) {
            z10 = true;
        }
        return new C2(string, string2, uri, uri2, string3, string4, string5, string6, string7, z10, parcel.readInt() != 0, (Pair) parcel.readSerializable(), parcel.readInt() == 0 ? null : BankPPSSourceVertical.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new C2[i10];
    }
}
