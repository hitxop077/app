package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016Jj\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0016J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010%R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010%R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010%R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010%R6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\"\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u0010%¨\u00068"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateInfoDataModel;", "Landroid/os/Parcelable;", "", SFAsyncDataSourceManager.DESTINATION_HEADER, "headerLogo", "subHeader", "mandateSubType", "Ljava/util/ArrayList;", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateItemList;", "Lkotlin/collections/ArrayList;", "itemList", "mandateType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "eszJ2B0a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateInfoDataModel;", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eLbhX59K", "setHeader", "(Ljava/lang/String;)V", "vo5p9AUA", "zDWsfFRp", "setHeaderLogo", "gmzPK", "oZ7qYn", "setSubHeader", "zYD7SXW6", "osx7Pl0E", "setMandateSubType", "xINpNt2d", "Ljava/util/ArrayList;", "ivfTYNl", "()Ljava/util/ArrayList;", "setItemList", "(Ljava/util/ArrayList;)V", "fdmP9GD", "dUI84", "setMandateType", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostPaymentMandateInfoDataModel implements Parcelable {
    public static final Parcelable.Creator<PostPaymentMandateInfoDataModel> CREATOR = new MY3jR();
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String mandateType;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String subHeader;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String header;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String headerLogo;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public ArrayList itemList;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String mandateSubType;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PostPaymentMandateInfoDataModel[] newArray(int i10) {
            return new PostPaymentMandateInfoDataModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PostPaymentMandateInfoDataModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(PostPaymentMandateItemList.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new PostPaymentMandateInfoDataModel(string, string2, string3, string4, arrayList, parcel.readString());
        }
    }

    public PostPaymentMandateInfoDataModel(String str, String str2, String str3, String str4, ArrayList arrayList, String str5) {
        this.header = str;
        this.headerLogo = str2;
        this.subHeader = str3;
        this.mandateSubType = str4;
        this.itemList = arrayList;
        this.mandateType = str5;
    }

    public static /* synthetic */ PostPaymentMandateInfoDataModel aXYSYCVY(PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, String str, String str2, String str3, String str4, ArrayList arrayList, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = postPaymentMandateInfoDataModel.header;
        }
        if ((i10 & 2) != 0) {
            str2 = postPaymentMandateInfoDataModel.headerLogo;
        }
        if ((i10 & 4) != 0) {
            str3 = postPaymentMandateInfoDataModel.subHeader;
        }
        if ((i10 & 8) != 0) {
            str4 = postPaymentMandateInfoDataModel.mandateSubType;
        }
        if ((i10 & 16) != 0) {
            arrayList = postPaymentMandateInfoDataModel.itemList;
        }
        if ((i10 & 32) != 0) {
            str5 = postPaymentMandateInfoDataModel.mandateType;
        }
        ArrayList arrayList2 = arrayList;
        String str6 = str5;
        return postPaymentMandateInfoDataModel.eszJ2B0a(str, str2, str3, str4, arrayList2, str6);
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getMandateType() {
        return this.mandateType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPaymentMandateInfoDataModel)) {
            return false;
        }
        PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel = (PostPaymentMandateInfoDataModel) other;
        return Intrinsics.areEqual(this.header, postPaymentMandateInfoDataModel.header) && Intrinsics.areEqual(this.headerLogo, postPaymentMandateInfoDataModel.headerLogo) && Intrinsics.areEqual(this.subHeader, postPaymentMandateInfoDataModel.subHeader) && Intrinsics.areEqual(this.mandateSubType, postPaymentMandateInfoDataModel.mandateSubType) && Intrinsics.areEqual(this.itemList, postPaymentMandateInfoDataModel.itemList) && Intrinsics.areEqual(this.mandateType, postPaymentMandateInfoDataModel.mandateType);
    }

    public final PostPaymentMandateInfoDataModel eszJ2B0a(String header, String headerLogo, String subHeader, String mandateSubType, ArrayList itemList, String mandateType) {
        return new PostPaymentMandateInfoDataModel(header, headerLogo, subHeader, mandateSubType, itemList, mandateType);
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
        ArrayList arrayList = this.itemList;
        int iHashCode5 = (iHashCode4 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str5 = this.mandateType;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final ArrayList getItemList() {
        return this.itemList;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getMandateSubType() {
        return this.mandateSubType;
    }

    public String toString() {
        return "PostPaymentMandateInfoDataModel(header=" + this.header + ", headerLogo=" + this.headerLogo + ", subHeader=" + this.subHeader + ", mandateSubType=" + this.mandateSubType + ", itemList=" + this.itemList + ", mandateType=" + this.mandateType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.header);
        dest.writeString(this.headerLogo);
        dest.writeString(this.subHeader);
        dest.writeString(this.mandateSubType);
        ArrayList arrayList = this.itemList;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PostPaymentMandateItemList) it2.next()).writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.mandateType);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getHeaderLogo() {
        return this.headerLogo;
    }
}
