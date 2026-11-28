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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B7\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J@\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0014J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0019R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010$\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "Landroid/os/Parcelable;", "", "text", "type", "Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;", "meta", "logoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getType", "Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;", "getMeta", "getLogoUrl", "setLogoUrl", "(Ljava/lang/String;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentSheetLabel extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable, Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<InstrumentSheetLabel> CREATOR = new MY3jR();

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("meta")
    private final Meta meta;

    @SerializedName("text")
    private final String text;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final InstrumentSheetLabel[] newArray(int i10) {
            return new InstrumentSheetLabel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final InstrumentSheetLabel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InstrumentSheetLabel(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Meta.CREATOR.createFromParcel(parcel), parcel.readString());
        }
    }

    public InstrumentSheetLabel() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ InstrumentSheetLabel copy$default(InstrumentSheetLabel instrumentSheetLabel, String str, String str2, Meta meta, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = instrumentSheetLabel.text;
        }
        if ((i10 & 2) != 0) {
            str2 = instrumentSheetLabel.type;
        }
        if ((i10 & 4) != 0) {
            meta = instrumentSheetLabel.meta;
        }
        if ((i10 & 8) != 0) {
            str3 = instrumentSheetLabel.logoUrl;
        }
        return instrumentSheetLabel.copy(str, str2, meta, str3);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final InstrumentSheetLabel copy(String text, String type, Meta meta, String logoUrl) {
        return new InstrumentSheetLabel(text, type, meta, logoUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentSheetLabel)) {
            return false;
        }
        InstrumentSheetLabel instrumentSheetLabel = (InstrumentSheetLabel) other;
        return Intrinsics.areEqual(this.text, instrumentSheetLabel.text) && Intrinsics.areEqual(this.type, instrumentSheetLabel.type) && Intrinsics.areEqual(this.meta, instrumentSheetLabel.meta) && Intrinsics.areEqual(this.logoUrl, instrumentSheetLabel.logoUrl);
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Meta meta = this.meta;
        int iHashCode3 = (iHashCode2 + (meta == null ? 0 : meta.hashCode())) * 31;
        String str3 = this.logoUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public String toString() {
        return "InstrumentSheetLabel(text=" + this.text + ", type=" + this.type + ", meta=" + this.meta + ", logoUrl=" + this.logoUrl + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeString(this.type);
        Meta meta = this.meta;
        if (meta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            meta.writeToParcel(dest, flags);
        }
        dest.writeString(this.logoUrl);
    }

    public /* synthetic */ InstrumentSheetLabel(String str, String str2, Meta meta, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : meta, (i10 & 8) != 0 ? null : str3);
    }

    public InstrumentSheetLabel(String str, String str2, Meta meta, String str3) {
        this.text = str;
        this.type = str2;
        this.meta = meta;
        this.logoUrl = str3;
    }
}
