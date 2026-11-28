package M8;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.ppssdk.model.BankMTPPSMandateInfoDataModel;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSInternationalTxnDetails;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSPostTxnAnalyticsDataModel;
import com.paytmbank.ppssdk.model.BankPPSSFEventsMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSPaymentInstrumentType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class QeEV5ji implements Parcelable.Creator {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList;
        HashMap map;
        boolean z10;
        BankPPSInternationalTxnDetails bankPPSInternationalTxnDetailsCreateFromParcel;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        BankPPSSourceVertical bankPPSSourceVerticalCreateFromParcel = BankPPSSourceVertical.CREATOR.createFromParcel(parcel);
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        boolean z11 = parcel.readInt() != 0;
        BankPPSTxnStatus bankPPSTxnStatusCreateFromParcel = BankPPSTxnStatus.CREATOR.createFromParcel(parcel);
        String string11 = parcel.readString();
        String string12 = parcel.readString();
        String string13 = parcel.readString();
        boolean z12 = false;
        String string14 = parcel.readString();
        if (parcel.readInt() != 0) {
            z12 = true;
        }
        String string15 = parcel.readString();
        BankPPSTxnMeta bankPPSTxnMetaCreateFromParcel = parcel.readInt() == 0 ? null : BankPPSTxnMeta.CREATOR.createFromParcel(parcel);
        if (parcel.readInt() == 0) {
            arrayList = null;
        } else {
            int i10 = parcel.readInt();
            arrayList = new ArrayList(i10);
            for (?? r10 = z12; r10 != i10; r10++) {
                arrayList.add(BankPPSCTA.CREATOR.createFromParcel(parcel));
                i10 = i10;
            }
            bankPPSTxnStatusCreateFromParcel = bankPPSTxnStatusCreateFromParcel;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0 ? true : z12);
        String string16 = parcel.readString();
        BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModelCreateFromParcel = parcel.readInt() == 0 ? null : BankPPSPostTxnAnalyticsDataModel.CREATOR.createFromParcel(parcel);
        boolean z13 = true;
        BankPPSTxnStatus bankPPSTxnStatus = bankPPSTxnStatusCreateFromParcel;
        String string17 = parcel.readString();
        if (parcel.readInt() == 0) {
            z13 = z12;
        }
        if (parcel.readInt() == 0) {
            map = null;
        } else {
            int i11 = parcel.readInt();
            map = new HashMap(i11);
            ?? r11 = z12;
            while (r11 != i11) {
                map.put(parcel.readString(), parcel.readString());
                i11 = i11;
                r11 = (r11 == true ? 1 : 0) + 1;
            }
        }
        BankPPSSFEventsMeta bankPPSSFEventsMetaCreateFromParcel = parcel.readInt() == 0 ? null : BankPPSSFEventsMeta.CREATOR.createFromParcel(parcel);
        ArrayList arrayList2 = arrayList;
        if (parcel.readInt() != 0) {
            z10 = true;
            bankPPSInternationalTxnDetailsCreateFromParcel = null;
        } else {
            z10 = false;
            bankPPSInternationalTxnDetailsCreateFromParcel = null;
        }
        float f10 = parcel.readFloat();
        boolean z14 = parcel.readInt() != 0 ? z13 : false;
        if (parcel.readInt() != 0) {
            bankPPSInternationalTxnDetailsCreateFromParcel = BankPPSInternationalTxnDetails.CREATOR.createFromParcel(parcel);
        }
        return new BankPPSPostTransactionUIDataModel(bankPPSSourceVerticalCreateFromParcel, string, string2, string3, string4, numValueOf, string5, string6, numValueOf2, string7, string8, string9, string10, z11, bankPPSTxnStatus, string11, string12, string13, string14, z12, string15, bankPPSTxnMetaCreateFromParcel, arrayList2, arrayListCreateStringArrayList, boolValueOf, string16, bankPPSPostTxnAnalyticsDataModelCreateFromParcel, string17, z13, map, bankPPSSFEventsMetaCreateFromParcel, z10, f10, z14, bankPPSInternationalTxnDetailsCreateFromParcel, parcel.readInt() == 0 ? null : BankMTPPSMandateInfoDataModel.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BankPPSPaymentInstrumentType.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new BankPPSPostTransactionUIDataModel[i10];
    }
}
