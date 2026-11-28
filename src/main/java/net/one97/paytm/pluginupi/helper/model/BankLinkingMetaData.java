package net.one97.paytm.pluginupi.helper.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001-BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010 ¨\u0006."}, d2 = {"Lnet/one97/paytm/pluginupi/helper/model/BankLinkingMetaData;", "Landroid/os/Parcelable;", "", "isMultiBankFlow", "willShowCongratulation", "", "invocationSource", "lapHeader", "lapSubHeader", "isSliderLap", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Z", "ivfTYNl", "()Z", "vo5p9AUA", "zDWsfFRp", "gmzPK", "Ljava/lang/String;", "eszJ2B0a", "zYD7SXW6", "aXYSYCVY", "xINpNt2d", "eLbhX59K", "fdmP9GD", "osx7Pl0E", "CREATOR", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankLinkingMetaData implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final boolean isSliderLap;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String invocationSource;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final boolean isMultiBankFlow;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final boolean willShowCongratulation;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String lapSubHeader;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final String lapHeader;

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.helper.model.BankLinkingMetaData$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public BankLinkingMetaData[] newArray(int i10) {
            return new BankLinkingMetaData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public BankLinkingMetaData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BankLinkingMetaData(parcel);
        }

        public Companion() {
        }
    }

    public BankLinkingMetaData(boolean z10, boolean z11, String invocationSource, String lapHeader, String lapSubHeader, boolean z12) {
        Intrinsics.checkNotNullParameter(invocationSource, "invocationSource");
        Intrinsics.checkNotNullParameter(lapHeader, "lapHeader");
        Intrinsics.checkNotNullParameter(lapSubHeader, "lapSubHeader");
        this.isMultiBankFlow = z10;
        this.willShowCongratulation = z11;
        this.invocationSource = invocationSource;
        this.lapHeader = lapHeader;
        this.lapSubHeader = lapSubHeader;
        this.isSliderLap = z12;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getLapHeader() {
        return this.lapHeader;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getLapSubHeader() {
        return this.lapSubHeader;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankLinkingMetaData)) {
            return false;
        }
        BankLinkingMetaData bankLinkingMetaData = (BankLinkingMetaData) other;
        return this.isMultiBankFlow == bankLinkingMetaData.isMultiBankFlow && this.willShowCongratulation == bankLinkingMetaData.willShowCongratulation && Intrinsics.areEqual(this.invocationSource, bankLinkingMetaData.invocationSource) && Intrinsics.areEqual(this.lapHeader, bankLinkingMetaData.lapHeader) && Intrinsics.areEqual(this.lapSubHeader, bankLinkingMetaData.lapSubHeader) && this.isSliderLap == bankLinkingMetaData.isSliderLap;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getInvocationSource() {
        return this.invocationSource;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.isMultiBankFlow) * 31) + Boolean.hashCode(this.willShowCongratulation)) * 31) + this.invocationSource.hashCode()) * 31) + this.lapHeader.hashCode()) * 31) + this.lapSubHeader.hashCode()) * 31) + Boolean.hashCode(this.isSliderLap);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final boolean getIsMultiBankFlow() {
        return this.isMultiBankFlow;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final boolean getIsSliderLap() {
        return this.isSliderLap;
    }

    public String toString() {
        return "BankLinkingMetaData(isMultiBankFlow=" + this.isMultiBankFlow + ", willShowCongratulation=" + this.willShowCongratulation + ", invocationSource=" + this.invocationSource + ", lapHeader=" + this.lapHeader + ", lapSubHeader=" + this.lapSubHeader + ", isSliderLap=" + this.isSliderLap + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.isMultiBankFlow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.willShowCongratulation ? (byte) 1 : (byte) 0);
        parcel.writeString(this.invocationSource);
        parcel.writeString(this.lapHeader);
        parcel.writeString(this.lapSubHeader);
        parcel.writeByte(this.isSliderLap ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final boolean getWillShowCongratulation() {
        return this.willShowCongratulation;
    }

    public /* synthetic */ BankLinkingMetaData(boolean z10, boolean z11, String str, String str2, String str3, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? "NA" : str, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? "" : str3, (i10 & 32) != 0 ? false : z12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BankLinkingMetaData(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        boolean z10 = parcel.readByte() != 0;
        boolean z11 = parcel.readByte() != 0;
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this(z10, z11, str, str2, string3 == null ? "" : string3, parcel.readByte() != 0);
    }
}
