package net.one97.paytm.pluginupi.common.model.transaction;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B+\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J4\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0012J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u0014¨\u0006$"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "Landroid/os/Parcelable;", "", "eduMsgId", "coolOffTime", "upiMaxLimit", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEduMsgId", "getCoolOffTime", "getUpiMaxLimit", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Meta extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable, Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<Meta> CREATOR = new MY3jR();

    @SerializedName("coolOffTime")
    private final String coolOffTime;

    @SerializedName("eduMsgId")
    private final String eduMsgId;

    @SerializedName("upiMaxLimit")
    private final String upiMaxLimit;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final Meta[] newArray(int i10) {
            return new Meta[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Meta createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Meta(parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public Meta() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Meta copy$default(Meta meta, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = meta.eduMsgId;
        }
        if ((i10 & 2) != 0) {
            str2 = meta.coolOffTime;
        }
        if ((i10 & 4) != 0) {
            str3 = meta.upiMaxLimit;
        }
        return meta.copy(str, str2, str3);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEduMsgId() {
        return this.eduMsgId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCoolOffTime() {
        return this.coolOffTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUpiMaxLimit() {
        return this.upiMaxLimit;
    }

    public final Meta copy(String eduMsgId, String coolOffTime, String upiMaxLimit) {
        return new Meta(eduMsgId, coolOffTime, upiMaxLimit);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Meta)) {
            return false;
        }
        Meta meta = (Meta) other;
        return Intrinsics.areEqual(this.eduMsgId, meta.eduMsgId) && Intrinsics.areEqual(this.coolOffTime, meta.coolOffTime) && Intrinsics.areEqual(this.upiMaxLimit, meta.upiMaxLimit);
    }

    public final String getCoolOffTime() {
        return this.coolOffTime;
    }

    public final String getEduMsgId() {
        return this.eduMsgId;
    }

    public final String getUpiMaxLimit() {
        return this.upiMaxLimit;
    }

    public int hashCode() {
        String str = this.eduMsgId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.coolOffTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.upiMaxLimit;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "Meta(eduMsgId=" + this.eduMsgId + ", coolOffTime=" + this.coolOffTime + ", upiMaxLimit=" + this.upiMaxLimit + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.eduMsgId);
        dest.writeString(this.coolOffTime);
        dest.writeString(this.upiMaxLimit);
    }

    public /* synthetic */ Meta(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public Meta(String str, String str2, String str3) {
        this.eduMsgId = str;
        this.coolOffTime = str2;
        this.upiMaxLimit = str3;
    }
}
