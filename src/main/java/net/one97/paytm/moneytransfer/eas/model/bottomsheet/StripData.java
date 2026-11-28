package net.one97.paytm.moneytransfer.eas.model.bottomsheet;

import We.AAnYcst;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J4\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b%\u0010\u0014¨\u0006&"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/StripData;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Landroid/os/Parcelable;", "", "text", "LWe/AAnYcst;", "type", "logo", "<init>", "(Ljava/lang/String;LWe/AAnYcst;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()LWe/AAnYcst;", "component3", "copy", "(Ljava/lang/String;LWe/AAnYcst;Ljava/lang/String;)Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/StripData;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "LWe/AAnYcst;", "getType", "getLogo", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StripData implements IJRDataModel, Parcelable {
    private final String logo;
    private final String text;
    private final AAnYcst type;
    public static final Parcelable.Creator<StripData> CREATOR = new MY3jR();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final StripData[] newArray(int i10) {
            return new StripData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final StripData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StripData(parcel.readString(), parcel.readInt() == 0 ? null : AAnYcst.valueOf(parcel.readString()), parcel.readString());
        }
    }

    public StripData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ StripData copy$default(StripData stripData, String str, AAnYcst aAnYcst, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = stripData.text;
        }
        if ((i10 & 2) != 0) {
            aAnYcst = stripData.type;
        }
        if ((i10 & 4) != 0) {
            str2 = stripData.logo;
        }
        return stripData.copy(str, aAnYcst, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AAnYcst getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public final StripData copy(String text, AAnYcst type, String logo) {
        return new StripData(text, type, logo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StripData)) {
            return false;
        }
        StripData stripData = (StripData) other;
        return Intrinsics.areEqual(this.text, stripData.text) && this.type == stripData.type && Intrinsics.areEqual(this.logo, stripData.logo);
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getText() {
        return this.text;
    }

    public final AAnYcst getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AAnYcst aAnYcst = this.type;
        int iHashCode2 = (iHashCode + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        String str2 = this.logo;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "StripData(text=" + this.text + ", type=" + this.type + ", logo=" + this.logo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        AAnYcst aAnYcst = this.type;
        if (aAnYcst == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aAnYcst.name());
        }
        dest.writeString(this.logo);
    }

    public StripData(String str, AAnYcst aAnYcst, String str2) {
        this.text = str;
        this.type = aAnYcst;
        this.logo = str2;
    }

    public /* synthetic */ StripData(String str, AAnYcst aAnYcst, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : aAnYcst, (i10 & 4) != 0 ? null : str2);
    }
}
