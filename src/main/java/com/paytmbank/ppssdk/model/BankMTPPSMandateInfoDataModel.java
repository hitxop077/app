package com.paytmbank.ppssdk.model;

import Jk.lHPv.dmEsJK;
import M8.Sg6cNNJ;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nHÆ\u0003JW\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\"HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\"R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R.\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006."}, d2 = {"Lcom/paytmbank/ppssdk/model/BankMTPPSMandateInfoDataModel;", "Landroid/os/Parcelable;", SFAsyncDataSourceManager.DESTINATION_HEADER, "", "headerLogo", "subHeader", "mandateSubType", "itemList", "Ljava/util/ArrayList;", "Lcom/paytmbank/ppssdk/model/BankMTPPSMandateItemList;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "getHeader", "()Ljava/lang/String;", "setHeader", "(Ljava/lang/String;)V", "getHeaderLogo", "setHeaderLogo", "getSubHeader", "setSubHeader", "getMandateSubType", "setMandateSubType", "getItemList", "()Ljava/util/ArrayList;", "setItemList", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankMTPPSMandateInfoDataModel implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankMTPPSMandateInfoDataModel> CREATOR = new Sg6cNNJ();
    private String header;
    private String headerLogo;
    private ArrayList<BankMTPPSMandateItemList> itemList;
    private String mandateSubType;
    private String subHeader;

    public BankMTPPSMandateInfoDataModel() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankMTPPSMandateInfoDataModel copy$default(BankMTPPSMandateInfoDataModel bankMTPPSMandateInfoDataModel, String str, String str2, String str3, String str4, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankMTPPSMandateInfoDataModel.header;
        }
        if ((i10 & 2) != 0) {
            str2 = bankMTPPSMandateInfoDataModel.headerLogo;
        }
        if ((i10 & 4) != 0) {
            str3 = bankMTPPSMandateInfoDataModel.subHeader;
        }
        if ((i10 & 8) != 0) {
            str4 = bankMTPPSMandateInfoDataModel.mandateSubType;
        }
        if ((i10 & 16) != 0) {
            arrayList = bankMTPPSMandateInfoDataModel.itemList;
        }
        ArrayList arrayList2 = arrayList;
        String str5 = str3;
        return bankMTPPSMandateInfoDataModel.copy(str, str2, str5, str4, arrayList2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderLogo() {
        return this.headerLogo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMandateSubType() {
        return this.mandateSubType;
    }

    public final ArrayList<BankMTPPSMandateItemList> component5() {
        return this.itemList;
    }

    public final BankMTPPSMandateInfoDataModel copy(String header, String headerLogo, String subHeader, String mandateSubType, ArrayList<BankMTPPSMandateItemList> itemList) {
        return new BankMTPPSMandateInfoDataModel(header, headerLogo, subHeader, mandateSubType, itemList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankMTPPSMandateInfoDataModel)) {
            return false;
        }
        BankMTPPSMandateInfoDataModel bankMTPPSMandateInfoDataModel = (BankMTPPSMandateInfoDataModel) other;
        return Intrinsics.areEqual(this.header, bankMTPPSMandateInfoDataModel.header) && Intrinsics.areEqual(this.headerLogo, bankMTPPSMandateInfoDataModel.headerLogo) && Intrinsics.areEqual(this.subHeader, bankMTPPSMandateInfoDataModel.subHeader) && Intrinsics.areEqual(this.mandateSubType, bankMTPPSMandateInfoDataModel.mandateSubType) && Intrinsics.areEqual(this.itemList, bankMTPPSMandateInfoDataModel.itemList);
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getHeaderLogo() {
        return this.headerLogo;
    }

    public final ArrayList<BankMTPPSMandateItemList> getItemList() {
        return this.itemList;
    }

    public final String getMandateSubType() {
        return this.mandateSubType;
    }

    public final String getSubHeader() {
        return this.subHeader;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerLogo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subHeader;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mandateSubType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ArrayList<BankMTPPSMandateItemList> arrayList = this.itemList;
        return iHashCode4 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setHeader(String str) {
        this.header = str;
    }

    public final void setHeaderLogo(String str) {
        this.headerLogo = str;
    }

    public final void setItemList(ArrayList<BankMTPPSMandateItemList> arrayList) {
        this.itemList = arrayList;
    }

    public final void setMandateSubType(String str) {
        this.mandateSubType = str;
    }

    public final void setSubHeader(String str) {
        this.subHeader = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.header);
        dest.writeString(this.headerLogo);
        dest.writeString(this.subHeader);
        dest.writeString(this.mandateSubType);
        ArrayList<BankMTPPSMandateItemList> arrayList = this.itemList;
        int i10 = 0;
        if (arrayList == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(arrayList.size());
        int size = arrayList.size();
        while (i10 < size) {
            BankMTPPSMandateItemList bankMTPPSMandateItemList = arrayList.get(i10);
            i10++;
            bankMTPPSMandateItemList.writeToParcel(dest, flags);
        }
    }

    public BankMTPPSMandateInfoDataModel(String str, String str2, String str3, String str4, ArrayList<BankMTPPSMandateItemList> arrayList) {
        this.header = str;
        this.headerLogo = str2;
        this.subHeader = str3;
        this.mandateSubType = str4;
        this.itemList = arrayList;
    }

    public String toString() {
        return SMGb.aOQa + this.header + ", headerLogo=" + this.headerLogo + ", subHeader=" + this.subHeader + ", mandateSubType=" + this.mandateSubType + ", itemList=" + this.itemList + dmEsJK.myIEkJkxgLJHJ;
    }

    public /* synthetic */ BankMTPPSMandateInfoDataModel(String str, String str2, String str3, String str4, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : arrayList);
    }
}
