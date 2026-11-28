package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTAType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001aJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010/R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010$\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010/R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010$\u001a\u0004\b:\u0010\u001c\"\u0004\b;\u0010/R6\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/CTA;", "Landroid/os/Parcelable;", "", "id", "label", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTAType;", "type", "deeplink", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTATheme;", "theme", "position", "logoUrl", "Ljava/util/ArrayList;", "Lnet/one97/paytm/postpaymentsdk/model/TitleDetail;", "Lkotlin/collections/ArrayList;", "titleDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTAType;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTATheme;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "aXYSYCVY", "vo5p9AUA", "eLbhX59K", "gmzPK", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTAType;", "dUI84", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTAType;", "zYD7SXW6", "eszJ2B0a", "setDeeplink", "(Ljava/lang/String;)V", "xINpNt2d", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTATheme;", "ivfTYNl", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTATheme;", "setTheme", "(Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentCTATheme;)V", "fdmP9GD", "getPosition", "setPosition", "vskcqLTQ", "zDWsfFRp", "setLogoUrl", "pz7TsV", "Ljava/util/ArrayList;", "osx7Pl0E", "()Ljava/util/ArrayList;", "setTitleDetails", "(Ljava/util/ArrayList;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CTA implements Parcelable {
    public static final Parcelable.Creator<CTA> CREATOR = new MY3jR();
    public static final int dNE3s = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String position;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final PostPaymentCTAType type;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public ArrayList titleDetails;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String label;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public String logoUrl;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public PostPaymentCTATheme theme;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String deeplink;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final CTA[] newArray(int i10) {
            return new CTA[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final CTA createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            PostPaymentCTAType postPaymentCTATypeCreateFromParcel = PostPaymentCTAType.CREATOR.createFromParcel(parcel);
            String string3 = parcel.readString();
            PostPaymentCTATheme postPaymentCTAThemeCreateFromParcel = PostPaymentCTATheme.CREATOR.createFromParcel(parcel);
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(TitleDetail.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new CTA(string, string2, postPaymentCTATypeCreateFromParcel, string3, postPaymentCTAThemeCreateFromParcel, string4, string5, arrayList);
        }
    }

    public CTA(String id2, String label, PostPaymentCTAType type, String str, PostPaymentCTATheme theme, String str2, String str3, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.id = id2;
        this.label = label;
        this.type = type;
        this.deeplink = str;
        this.theme = theme;
        this.position = str2;
        this.logoUrl = str3;
        this.titleDetails = arrayList;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final PostPaymentCTAType getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTA)) {
            return false;
        }
        CTA cta = (CTA) other;
        return Intrinsics.areEqual(this.id, cta.id) && Intrinsics.areEqual(this.label, cta.label) && this.type == cta.type && Intrinsics.areEqual(this.deeplink, cta.deeplink) && this.theme == cta.theme && Intrinsics.areEqual(this.position, cta.position) && Intrinsics.areEqual(this.logoUrl, cta.logoUrl) && Intrinsics.areEqual(this.titleDetails, cta.titleDetails);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str = this.deeplink;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.theme.hashCode()) * 31;
        String str2 = this.position;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logoUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList arrayList = this.titleDetails;
        return iHashCode4 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final PostPaymentCTATheme getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final ArrayList getTitleDetails() {
        return this.titleDetails;
    }

    public String toString() {
        return "CTA(id=" + this.id + ", label=" + this.label + ", type=" + this.type + ", deeplink=" + this.deeplink + ", theme=" + this.theme + ", position=" + this.position + ", logoUrl=" + this.logoUrl + ", titleDetails=" + this.titleDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.label);
        this.type.writeToParcel(dest, flags);
        dest.writeString(this.deeplink);
        this.theme.writeToParcel(dest, flags);
        dest.writeString(this.position);
        dest.writeString(this.logoUrl);
        ArrayList arrayList = this.titleDetails;
        if (arrayList == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((TitleDetail) it2.next()).writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public /* synthetic */ CTA(String str, String str2, PostPaymentCTAType postPaymentCTAType, String str3, PostPaymentCTATheme postPaymentCTATheme, String str4, String str5, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, postPaymentCTAType, (i10 & 8) != 0 ? null : str3, postPaymentCTATheme, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : arrayList);
    }
}
