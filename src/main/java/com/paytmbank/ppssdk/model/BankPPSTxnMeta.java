package com.paytmbank.ppssdk.model;

import M8.CadWAic;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\t\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001d\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0003J\u001d\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\rHÆ\u0003Jg\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\t2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020 HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020 R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R%\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006,"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSTxnMeta;", "Landroid/os/Parcelable;", SFAsyncDataSourceManager.DESTINATION_HEADER, "", "bankPPSTxnReferenceInfo", "Lcom/paytmbank/ppssdk/model/BankPPSTxnReferenceInfo;", "bankPPPSMetaInfo", "Ljava/util/ArrayList;", "Lcom/paytmbank/ppssdk/model/BankPPPSMetaInfo;", "Lkotlin/collections/ArrayList;", "timeLine", "Lcom/paytmbank/ppssdk/model/BankPPSTimeline;", "bankPPSUITheme", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSUITheme;", "<init>", "(Ljava/lang/String;Lcom/paytmbank/ppssdk/model/BankPPSTxnReferenceInfo;Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSUITheme;)V", "getHeader", "()Ljava/lang/String;", "getBankPPSTxnReferenceInfo", "()Lcom/paytmbank/ppssdk/model/BankPPSTxnReferenceInfo;", "getBankPPPSMetaInfo", "()Ljava/util/ArrayList;", "getTimeLine", "getBankPPSUITheme", "()Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSUITheme;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSTxnMeta implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSTxnMeta> CREATOR = new CadWAic();
    private final ArrayList<BankPPPSMetaInfo> bankPPPSMetaInfo;
    private final BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
    private final BankPPSUITheme bankPPSUITheme;
    private final String header;
    private final ArrayList<BankPPSTimeline> timeLine;

    public BankPPSTxnMeta(String str, BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo, ArrayList<BankPPPSMetaInfo> arrayList, ArrayList<BankPPSTimeline> arrayList2, BankPPSUITheme bankPPSUITheme) {
        Intrinsics.checkNotNullParameter(bankPPSUITheme, "bankPPSUITheme");
        this.header = str;
        this.bankPPSTxnReferenceInfo = bankPPSTxnReferenceInfo;
        this.bankPPPSMetaInfo = arrayList;
        this.timeLine = arrayList2;
        this.bankPPSUITheme = bankPPSUITheme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankPPSTxnMeta copy$default(BankPPSTxnMeta bankPPSTxnMeta, String str, BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo, ArrayList arrayList, ArrayList arrayList2, BankPPSUITheme bankPPSUITheme, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPSTxnMeta.header;
        }
        if ((i10 & 2) != 0) {
            bankPPSTxnReferenceInfo = bankPPSTxnMeta.bankPPSTxnReferenceInfo;
        }
        if ((i10 & 4) != 0) {
            arrayList = bankPPSTxnMeta.bankPPPSMetaInfo;
        }
        if ((i10 & 8) != 0) {
            arrayList2 = bankPPSTxnMeta.timeLine;
        }
        if ((i10 & 16) != 0) {
            bankPPSUITheme = bankPPSTxnMeta.bankPPSUITheme;
        }
        BankPPSUITheme bankPPSUITheme2 = bankPPSUITheme;
        ArrayList arrayList3 = arrayList;
        return bankPPSTxnMeta.copy(str, bankPPSTxnReferenceInfo, arrayList3, arrayList2, bankPPSUITheme2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BankPPSTxnReferenceInfo getBankPPSTxnReferenceInfo() {
        return this.bankPPSTxnReferenceInfo;
    }

    public final ArrayList<BankPPPSMetaInfo> component3() {
        return this.bankPPPSMetaInfo;
    }

    public final ArrayList<BankPPSTimeline> component4() {
        return this.timeLine;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BankPPSUITheme getBankPPSUITheme() {
        return this.bankPPSUITheme;
    }

    public final BankPPSTxnMeta copy(String header, BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo, ArrayList<BankPPPSMetaInfo> bankPPPSMetaInfo, ArrayList<BankPPSTimeline> timeLine, BankPPSUITheme bankPPSUITheme) {
        Intrinsics.checkNotNullParameter(bankPPSUITheme, "bankPPSUITheme");
        return new BankPPSTxnMeta(header, bankPPSTxnReferenceInfo, bankPPPSMetaInfo, timeLine, bankPPSUITheme);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSTxnMeta)) {
            return false;
        }
        BankPPSTxnMeta bankPPSTxnMeta = (BankPPSTxnMeta) other;
        return Intrinsics.areEqual(this.header, bankPPSTxnMeta.header) && Intrinsics.areEqual(this.bankPPSTxnReferenceInfo, bankPPSTxnMeta.bankPPSTxnReferenceInfo) && Intrinsics.areEqual(this.bankPPPSMetaInfo, bankPPSTxnMeta.bankPPPSMetaInfo) && Intrinsics.areEqual(this.timeLine, bankPPSTxnMeta.timeLine) && this.bankPPSUITheme == bankPPSTxnMeta.bankPPSUITheme;
    }

    public final ArrayList<BankPPPSMetaInfo> getBankPPPSMetaInfo() {
        return this.bankPPPSMetaInfo;
    }

    public final BankPPSTxnReferenceInfo getBankPPSTxnReferenceInfo() {
        return this.bankPPSTxnReferenceInfo;
    }

    public final BankPPSUITheme getBankPPSUITheme() {
        return this.bankPPSUITheme;
    }

    public final String getHeader() {
        return this.header;
    }

    public final ArrayList<BankPPSTimeline> getTimeLine() {
        return this.timeLine;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo = this.bankPPSTxnReferenceInfo;
        int iHashCode2 = (iHashCode + (bankPPSTxnReferenceInfo == null ? 0 : bankPPSTxnReferenceInfo.hashCode())) * 31;
        ArrayList<BankPPPSMetaInfo> arrayList = this.bankPPPSMetaInfo;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<BankPPSTimeline> arrayList2 = this.timeLine;
        return this.bankPPSUITheme.hashCode() + ((iHashCode3 + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "BankPPSTxnMeta(header=" + this.header + ", bankPPSTxnReferenceInfo=" + this.bankPPSTxnReferenceInfo + ", bankPPPSMetaInfo=" + this.bankPPPSMetaInfo + ", timeLine=" + this.timeLine + ", bankPPSUITheme=" + this.bankPPSUITheme + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.header);
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo = this.bankPPSTxnReferenceInfo;
        int i10 = 0;
        if (bankPPSTxnReferenceInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSTxnReferenceInfo.writeToParcel(dest, flags);
        }
        ArrayList<BankPPPSMetaInfo> arrayList = this.bankPPPSMetaInfo;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                BankPPPSMetaInfo bankPPPSMetaInfo = arrayList.get(i11);
                i11++;
                bankPPPSMetaInfo.writeToParcel(dest, flags);
            }
        }
        ArrayList<BankPPSTimeline> arrayList2 = this.timeLine;
        if (arrayList2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList2.size());
            int size2 = arrayList2.size();
            while (i10 < size2) {
                BankPPSTimeline bankPPSTimeline = arrayList2.get(i10);
                i10++;
                bankPPSTimeline.writeToParcel(dest, flags);
            }
        }
        this.bankPPSUITheme.writeToParcel(dest, flags);
    }
}
