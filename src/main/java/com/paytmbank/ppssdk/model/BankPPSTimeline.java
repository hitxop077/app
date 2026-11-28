package com.paytmbank.ppssdk.model;

import M8.HTDmd;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTimeLineNodeStatus;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003JU\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020%HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020%R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R.\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u00061"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSTimeline;", "Landroid/os/Parcelable;", "imageurl", "", "title", "message", "bankPPSCTAS", "Ljava/util/ArrayList;", "Lcom/paytmbank/ppssdk/model/BankPPSCTA;", "Lkotlin/collections/ArrayList;", "nodeStatusRes", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTimeLineNodeStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTimeLineNodeStatus;)V", "getImageurl", "()Ljava/lang/String;", "setImageurl", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getMessage", "setMessage", "getBankPPSCTAS", "()Ljava/util/ArrayList;", "setBankPPSCTAS", "(Ljava/util/ArrayList;)V", "getNodeStatusRes", "()Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTimeLineNodeStatus;", "setNodeStatusRes", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTimeLineNodeStatus;)V", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSTimeline implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSTimeline> CREATOR = new HTDmd();
    private ArrayList<BankPPSCTA> bankPPSCTAS;
    private String imageurl;
    private String message;
    private BankPPSTimeLineNodeStatus nodeStatusRes;
    private String title;

    public BankPPSTimeline(String str, String title, String str2, ArrayList<BankPPSCTA> arrayList, BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.imageurl = str;
        this.title = title;
        this.message = str2;
        this.bankPPSCTAS = arrayList;
        this.nodeStatusRes = bankPPSTimeLineNodeStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankPPSTimeline copy$default(BankPPSTimeline bankPPSTimeline, String str, String str2, String str3, ArrayList arrayList, BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPSTimeline.imageurl;
        }
        if ((i10 & 2) != 0) {
            str2 = bankPPSTimeline.title;
        }
        if ((i10 & 4) != 0) {
            str3 = bankPPSTimeline.message;
        }
        if ((i10 & 8) != 0) {
            arrayList = bankPPSTimeline.bankPPSCTAS;
        }
        if ((i10 & 16) != 0) {
            bankPPSTimeLineNodeStatus = bankPPSTimeline.nodeStatusRes;
        }
        BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus2 = bankPPSTimeLineNodeStatus;
        String str4 = str3;
        return bankPPSTimeline.copy(str, str2, str4, arrayList, bankPPSTimeLineNodeStatus2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageurl() {
        return this.imageurl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final ArrayList<BankPPSCTA> component4() {
        return this.bankPPSCTAS;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BankPPSTimeLineNodeStatus getNodeStatusRes() {
        return this.nodeStatusRes;
    }

    public final BankPPSTimeline copy(String imageurl, String title, String message, ArrayList<BankPPSCTA> bankPPSCTAS, BankPPSTimeLineNodeStatus nodeStatusRes) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new BankPPSTimeline(imageurl, title, message, bankPPSCTAS, nodeStatusRes);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSTimeline)) {
            return false;
        }
        BankPPSTimeline bankPPSTimeline = (BankPPSTimeline) other;
        return Intrinsics.areEqual(this.imageurl, bankPPSTimeline.imageurl) && Intrinsics.areEqual(this.title, bankPPSTimeline.title) && Intrinsics.areEqual(this.message, bankPPSTimeline.message) && Intrinsics.areEqual(this.bankPPSCTAS, bankPPSTimeline.bankPPSCTAS) && this.nodeStatusRes == bankPPSTimeline.nodeStatusRes;
    }

    public final ArrayList<BankPPSCTA> getBankPPSCTAS() {
        return this.bankPPSCTAS;
    }

    public final String getImageurl() {
        return this.imageurl;
    }

    public final String getMessage() {
        return this.message;
    }

    public final BankPPSTimeLineNodeStatus getNodeStatusRes() {
        return this.nodeStatusRes;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.imageurl;
        int iHashCode = (this.title.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<BankPPSCTA> arrayList = this.bankPPSCTAS;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus = this.nodeStatusRes;
        return iHashCode3 + (bankPPSTimeLineNodeStatus != null ? bankPPSTimeLineNodeStatus.hashCode() : 0);
    }

    public final void setBankPPSCTAS(ArrayList<BankPPSCTA> arrayList) {
        this.bankPPSCTAS = arrayList;
    }

    public final void setImageurl(String str) {
        this.imageurl = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setNodeStatusRes(BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus) {
        this.nodeStatusRes = bankPPSTimeLineNodeStatus;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "BankPPSTimeline(imageurl=" + this.imageurl + ", title=" + this.title + ", message=" + this.message + ", bankPPSCTAS=" + this.bankPPSCTAS + ", nodeStatusRes=" + this.nodeStatusRes + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.imageurl);
        dest.writeString(this.title);
        dest.writeString(this.message);
        ArrayList<BankPPSCTA> arrayList = this.bankPPSCTAS;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                BankPPSCTA bankPPSCTA = arrayList.get(i10);
                i10++;
                bankPPSCTA.writeToParcel(dest, flags);
            }
        }
        BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus = this.nodeStatusRes;
        if (bankPPSTimeLineNodeStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(bankPPSTimeLineNodeStatus.name());
        }
    }
}
