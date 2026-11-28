package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b\u0012\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b!\u0010\u001eJ\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R+\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\b8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b9\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b;\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010(\u001a\u0004\b=\u0010 R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bB\u0010(\u001a\u0004\bC\u0010 ¨\u0006D"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/TxnMeta;", "Landroid/os/Parcelable;", "", SFAsyncDataSourceManager.DESTINATION_HEADER, "Lnet/one97/paytm/postpaymentsdk/model/TxnReferenceInfo;", "txnReferenceInfo", "Ljava/util/ArrayList;", "Lnet/one97/paytm/postpaymentsdk/model/MetaInfo;", "Lkotlin/collections/ArrayList;", "metaInfo", "Lnet/one97/paytm/postpaymentsdk/model/Timeline;", "timeLine", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSDKUITheme;", "uiTheme", "languageLabel", "locale", "txnStatusHeader", "Lnet/one97/paytm/postpaymentsdk/model/ConvenienceFeeDetails;", "convenienceFeeDetails", "note", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/TxnReferenceInfo;Ljava/util/ArrayList;Ljava/util/ArrayList;Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSDKUITheme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/ConvenienceFeeDetails;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "aXYSYCVY", "vo5p9AUA", "Lnet/one97/paytm/postpaymentsdk/model/TxnReferenceInfo;", "dUI84", "()Lnet/one97/paytm/postpaymentsdk/model/TxnReferenceInfo;", "gmzPK", "Ljava/util/ArrayList;", "zDWsfFRp", "()Ljava/util/ArrayList;", "zYD7SXW6", "osx7Pl0E", "xINpNt2d", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSDKUITheme;", "rjljd6i", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSDKUITheme;", "fdmP9GD", "eLbhX59K", "vskcqLTQ", "getLocale", "pz7TsV", "oZ7qYn", "dNE3s", "Lnet/one97/paytm/postpaymentsdk/model/ConvenienceFeeDetails;", "eszJ2B0a", "()Lnet/one97/paytm/postpaymentsdk/model/ConvenienceFeeDetails;", "i2VlO", "ivfTYNl", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TxnMeta implements Parcelable {
    public static final Parcelable.Creator<TxnMeta> CREATOR = new MY3jR();
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public final ConvenienceFeeDetails convenienceFeeDetails;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final String languageLabel;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final ArrayList metaInfo;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public final String note;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String header;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public final String txnStatusHeader;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final TxnReferenceInfo txnReferenceInfo;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final String locale;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final PostPaymentSDKUITheme uiTheme;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final ArrayList timeLine;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final TxnMeta[] newArray(int i10) {
            return new TxnMeta[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final TxnMeta createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            TxnReferenceInfo txnReferenceInfoCreateFromParcel = parcel.readInt() == 0 ? null : TxnReferenceInfo.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(MetaInfo.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i12 = parcel.readInt();
                arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(Timeline.CREATOR.createFromParcel(parcel));
                }
            }
            return new TxnMeta(string, txnReferenceInfoCreateFromParcel, arrayList, arrayList2, PostPaymentSDKUITheme.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? ConvenienceFeeDetails.CREATOR.createFromParcel(parcel) : null, parcel.readString());
        }
    }

    public TxnMeta(String str, TxnReferenceInfo txnReferenceInfo, ArrayList arrayList, ArrayList arrayList2, PostPaymentSDKUITheme uiTheme, String str2, String str3, String str4, ConvenienceFeeDetails convenienceFeeDetails, String str5) {
        Intrinsics.checkNotNullParameter(uiTheme, "uiTheme");
        this.header = str;
        this.txnReferenceInfo = txnReferenceInfo;
        this.metaInfo = arrayList;
        this.timeLine = arrayList2;
        this.uiTheme = uiTheme;
        this.languageLabel = str2;
        this.locale = str3;
        this.txnStatusHeader = str4;
        this.convenienceFeeDetails = convenienceFeeDetails;
        this.note = str5;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final TxnReferenceInfo getTxnReferenceInfo() {
        return this.txnReferenceInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getLanguageLabel() {
        return this.languageLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TxnMeta)) {
            return false;
        }
        TxnMeta txnMeta = (TxnMeta) other;
        return Intrinsics.areEqual(this.header, txnMeta.header) && Intrinsics.areEqual(this.txnReferenceInfo, txnMeta.txnReferenceInfo) && Intrinsics.areEqual(this.metaInfo, txnMeta.metaInfo) && Intrinsics.areEqual(this.timeLine, txnMeta.timeLine) && this.uiTheme == txnMeta.uiTheme && Intrinsics.areEqual(this.languageLabel, txnMeta.languageLabel) && Intrinsics.areEqual(this.locale, txnMeta.locale) && Intrinsics.areEqual(this.txnStatusHeader, txnMeta.txnStatusHeader) && Intrinsics.areEqual(this.convenienceFeeDetails, txnMeta.convenienceFeeDetails) && Intrinsics.areEqual(this.note, txnMeta.note);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final ConvenienceFeeDetails getConvenienceFeeDetails() {
        return this.convenienceFeeDetails;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TxnReferenceInfo txnReferenceInfo = this.txnReferenceInfo;
        int iHashCode2 = (iHashCode + (txnReferenceInfo == null ? 0 : txnReferenceInfo.hashCode())) * 31;
        ArrayList arrayList = this.metaInfo;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList arrayList2 = this.timeLine;
        int iHashCode4 = (((iHashCode3 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31) + this.uiTheme.hashCode()) * 31;
        String str2 = this.languageLabel;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.locale;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.txnStatusHeader;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ConvenienceFeeDetails convenienceFeeDetails = this.convenienceFeeDetails;
        int iHashCode8 = (iHashCode7 + (convenienceFeeDetails == null ? 0 : convenienceFeeDetails.hashCode())) * 31;
        String str5 = this.note;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getTxnStatusHeader() {
        return this.txnStatusHeader;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final ArrayList getTimeLine() {
        return this.timeLine;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final PostPaymentSDKUITheme getUiTheme() {
        return this.uiTheme;
    }

    public String toString() {
        return "TxnMeta(header=" + this.header + ", txnReferenceInfo=" + this.txnReferenceInfo + ", metaInfo=" + this.metaInfo + ", timeLine=" + this.timeLine + ", uiTheme=" + this.uiTheme + ", languageLabel=" + this.languageLabel + ", locale=" + this.locale + ", txnStatusHeader=" + this.txnStatusHeader + ", convenienceFeeDetails=" + this.convenienceFeeDetails + ", note=" + this.note + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.header);
        TxnReferenceInfo txnReferenceInfo = this.txnReferenceInfo;
        if (txnReferenceInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            txnReferenceInfo.writeToParcel(dest, flags);
        }
        ArrayList arrayList = this.metaInfo;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((MetaInfo) it2.next()).writeToParcel(dest, flags);
            }
        }
        ArrayList arrayList2 = this.timeLine;
        if (arrayList2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList2.size());
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                ((Timeline) it3.next()).writeToParcel(dest, flags);
            }
        }
        this.uiTheme.writeToParcel(dest, flags);
        dest.writeString(this.languageLabel);
        dest.writeString(this.locale);
        dest.writeString(this.txnStatusHeader);
        ConvenienceFeeDetails convenienceFeeDetails = this.convenienceFeeDetails;
        if (convenienceFeeDetails == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            convenienceFeeDetails.writeToParcel(dest, flags);
        }
        dest.writeString(this.note);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final ArrayList getMetaInfo() {
        return this.metaInfo;
    }

    public /* synthetic */ TxnMeta(String str, TxnReferenceInfo txnReferenceInfo, ArrayList arrayList, ArrayList arrayList2, PostPaymentSDKUITheme postPaymentSDKUITheme, String str2, String str3, String str4, ConvenienceFeeDetails convenienceFeeDetails, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : txnReferenceInfo, (i10 & 4) != 0 ? null : arrayList, (i10 & 8) != 0 ? null : arrayList2, postPaymentSDKUITheme, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : convenienceFeeDetails, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str5);
    }
}
