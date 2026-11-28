package com.paytmbank.ppssdk.model.ppsEnum;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.ppssdk.model.ppsEnum.BanKPPSBottomLogoType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u0011"}, d2 = {"Lcom/paytmbank/ppssdk/model/ppsEnum/BanKPPSBottomLogoType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "PCI", "ISO", "PPBL", "PPBL_UPI", "PPBL_UPI_RUPAY", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BanKPPSBottomLogoType implements Parcelable {
    PCI,
    ISO,
    PPBL,
    PPBL_UPI,
    PPBL_UPI_RUPAY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final Parcelable.Creator<BanKPPSBottomLogoType> CREATOR = new Parcelable.Creator() { // from class: M8.XlD7V
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return BanKPPSBottomLogoType.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i10) {
            return new BanKPPSBottomLogoType[i10];
        }
    };

    public static EnumEntries<BanKPPSBottomLogoType> getEntries() {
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
