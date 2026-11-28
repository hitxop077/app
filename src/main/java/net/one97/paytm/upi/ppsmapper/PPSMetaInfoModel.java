package net.one97.paytm.upi.ppsmapper;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010!R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010!R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b\u0007\u0010*\"\u0004\b+\u0010,R6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"Lnet/one97/paytm/upi/ppsmapper/PPSMetaInfoModel;", "Landroid/os/Parcelable;", "", "pspName", "sfurl", "profileUrl", "", "isRupayCCPayment", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "bottomLogos", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/ArrayList;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getPspName", "setPspName", "(Ljava/lang/String;)V", "vo5p9AUA", "getSfurl", "setSfurl", "gmzPK", "getProfileUrl", "setProfileUrl", "zYD7SXW6", "Z", "()Z", "setRupayCCPayment", "(Z)V", "xINpNt2d", "Ljava/util/ArrayList;", "getBottomLogos", "()Ljava/util/ArrayList;", "setBottomLogos", "(Ljava/util/ArrayList;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PPSMetaInfoModel implements Parcelable {
    public static final Parcelable.Creator<PPSMetaInfoModel> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String profileUrl;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String pspName;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String sfurl;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public ArrayList bottomLogos;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public boolean isRupayCCPayment;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PPSMetaInfoModel[] newArray(int i10) {
            return new PPSMetaInfoModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PPSMetaInfoModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PPSMetaInfoModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.createStringArrayList());
        }
    }

    public PPSMetaInfoModel(String str, String str2, String str3, boolean z10, ArrayList arrayList) {
        this.pspName = str;
        this.sfurl = str2;
        this.profileUrl = str3;
        this.isRupayCCPayment = z10;
        this.bottomLogos = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PPSMetaInfoModel)) {
            return false;
        }
        PPSMetaInfoModel pPSMetaInfoModel = (PPSMetaInfoModel) other;
        return Intrinsics.areEqual(this.pspName, pPSMetaInfoModel.pspName) && Intrinsics.areEqual(this.sfurl, pPSMetaInfoModel.sfurl) && Intrinsics.areEqual(this.profileUrl, pPSMetaInfoModel.profileUrl) && this.isRupayCCPayment == pPSMetaInfoModel.isRupayCCPayment && Intrinsics.areEqual(this.bottomLogos, pPSMetaInfoModel.bottomLogos);
    }

    public int hashCode() {
        String str = this.pspName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sfurl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.profileUrl;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isRupayCCPayment)) * 31;
        ArrayList arrayList = this.bottomLogos;
        return iHashCode3 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "PPSMetaInfoModel(pspName=" + this.pspName + ", sfurl=" + this.sfurl + ", profileUrl=" + this.profileUrl + ", isRupayCCPayment=" + this.isRupayCCPayment + ", bottomLogos=" + this.bottomLogos + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.pspName);
        dest.writeString(this.sfurl);
        dest.writeString(this.profileUrl);
        dest.writeInt(this.isRupayCCPayment ? 1 : 0);
        dest.writeStringList(this.bottomLogos);
    }
}
