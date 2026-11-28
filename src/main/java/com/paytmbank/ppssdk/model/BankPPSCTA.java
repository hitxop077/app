package com.paytmbank.ppssdk.model;

import M8.WLWkA;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0014¨\u0006/"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSCTA;", "Landroid/os/Parcelable;", "id", "", "label", "type", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTAType;", "deeplink", "theme", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTATheme;", "position", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTAType;Ljava/lang/String;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTATheme;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "getType", "()Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTAType;", "getDeeplink", "setDeeplink", "(Ljava/lang/String;)V", "getTheme", "()Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTATheme;", "setTheme", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTATheme;)V", "getPosition", "setPosition", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSCTA implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSCTA> CREATOR = new WLWkA();
    private String deeplink;
    private final String id;
    private final String label;
    private String position;
    private BankPPSCTATheme theme;
    private final BankPPSCTAType type;

    public BankPPSCTA(String id2, String label, BankPPSCTAType type, String str, BankPPSCTATheme theme, String str2) {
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
    }

    public static /* synthetic */ BankPPSCTA copy$default(BankPPSCTA bankPPSCTA, String str, String str2, BankPPSCTAType bankPPSCTAType, String str3, BankPPSCTATheme bankPPSCTATheme, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPSCTA.id;
        }
        if ((i10 & 2) != 0) {
            str2 = bankPPSCTA.label;
        }
        if ((i10 & 4) != 0) {
            bankPPSCTAType = bankPPSCTA.type;
        }
        if ((i10 & 8) != 0) {
            str3 = bankPPSCTA.deeplink;
        }
        if ((i10 & 16) != 0) {
            bankPPSCTATheme = bankPPSCTA.theme;
        }
        if ((i10 & 32) != 0) {
            str4 = bankPPSCTA.position;
        }
        BankPPSCTATheme bankPPSCTATheme2 = bankPPSCTATheme;
        String str5 = str4;
        return bankPPSCTA.copy(str, str2, bankPPSCTAType, str3, bankPPSCTATheme2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BankPPSCTAType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BankPPSCTATheme getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    public final BankPPSCTA copy(String id2, String label, BankPPSCTAType type, String deeplink, BankPPSCTATheme theme, String position) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(theme, "theme");
        return new BankPPSCTA(id2, label, type, deeplink, theme, position);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSCTA)) {
            return false;
        }
        BankPPSCTA bankPPSCTA = (BankPPSCTA) other;
        return Intrinsics.areEqual(this.id, bankPPSCTA.id) && Intrinsics.areEqual(this.label, bankPPSCTA.label) && this.type == bankPPSCTA.type && Intrinsics.areEqual(this.deeplink, bankPPSCTA.deeplink) && this.theme == bankPPSCTA.theme && Intrinsics.areEqual(this.position, bankPPSCTA.position);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPosition() {
        return this.position;
    }

    public final BankPPSCTATheme getTheme() {
        return this.theme;
    }

    public final BankPPSCTAType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.type.hashCode() + ((this.label.hashCode() + (this.id.hashCode() * 31)) * 31)) * 31;
        String str = this.deeplink;
        int iHashCode2 = (this.theme.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.position;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setPosition(String str) {
        this.position = str;
    }

    public final void setTheme(BankPPSCTATheme bankPPSCTATheme) {
        Intrinsics.checkNotNullParameter(bankPPSCTATheme, "<set-?>");
        this.theme = bankPPSCTATheme;
    }

    public String toString() {
        return "BankPPSCTA(id=" + this.id + ", label=" + this.label + ", type=" + this.type + ", deeplink=" + this.deeplink + ", theme=" + this.theme + ", position=" + this.position + ")";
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
    }

    public /* synthetic */ BankPPSCTA(String str, String str2, BankPPSCTAType bankPPSCTAType, String str3, BankPPSCTATheme bankPPSCTATheme, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bankPPSCTAType, (i10 & 8) != 0 ? null : str3, bankPPSCTATheme, str4);
    }
}
