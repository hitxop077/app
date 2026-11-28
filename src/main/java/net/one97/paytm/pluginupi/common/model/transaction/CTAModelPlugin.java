package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\"R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\"R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "label", "type", "deeplink", "title", "position", "Lnet/one97/paytm/pluginupi/common/model/transaction/W7Cnq5;", "extendedInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/W7Cnq5;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lnet/one97/paytm/pluginupi/common/model/transaction/W7Cnq5;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/W7Cnq5;)Lnet/one97/paytm/pluginupi/common/model/transaction/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabel", "setLabel", "(Ljava/lang/String;)V", "getType", "setType", "getDeeplink", "setDeeplink", "getTitle", "setTitle", "getPosition", "setPosition", "Lnet/one97/paytm/pluginupi/common/model/transaction/W7Cnq5;", "getExtendedInfo", "setExtendedInfo", "(Lnet/one97/paytm/pluginupi/common/model/transaction/W7Cnq5;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CTAModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("extendedInfo")
    private ExtendedInfo extendedInfo;

    @SerializedName("label")
    private String label;

    @SerializedName("position")
    private String position;

    @SerializedName("text")
    private String title;

    @SerializedName("type")
    private String type;

    public CTAModelPlugin() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CTAModelPlugin copy$default(CTAModelPlugin cTAModelPlugin, String str, String str2, String str3, String str4, String str5, ExtendedInfo w7Cnq5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cTAModelPlugin.label;
        }
        if ((i10 & 2) != 0) {
            str2 = cTAModelPlugin.type;
        }
        if ((i10 & 4) != 0) {
            str3 = cTAModelPlugin.deeplink;
        }
        if ((i10 & 8) != 0) {
            str4 = cTAModelPlugin.title;
        }
        if ((i10 & 16) != 0) {
            str5 = cTAModelPlugin.position;
        }
        if ((i10 & 32) != 0) {
            w7Cnq5 = cTAModelPlugin.extendedInfo;
        }
        String str6 = str5;
        ExtendedInfo w7Cnq6 = w7Cnq5;
        return cTAModelPlugin.copy(str, str2, str3, str4, str6, w7Cnq6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ExtendedInfo getExtendedInfo() {
        return this.extendedInfo;
    }

    public final CTAModelPlugin copy(String label, String type, String deeplink, String title, String position, ExtendedInfo extendedInfo) {
        return new CTAModelPlugin(label, type, deeplink, title, position, extendedInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTAModelPlugin)) {
            return false;
        }
        CTAModelPlugin cTAModelPlugin = (CTAModelPlugin) other;
        return Intrinsics.areEqual(this.label, cTAModelPlugin.label) && Intrinsics.areEqual(this.type, cTAModelPlugin.type) && Intrinsics.areEqual(this.deeplink, cTAModelPlugin.deeplink) && Intrinsics.areEqual(this.title, cTAModelPlugin.title) && Intrinsics.areEqual(this.position, cTAModelPlugin.position) && Intrinsics.areEqual(this.extendedInfo, cTAModelPlugin.extendedInfo);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final ExtendedInfo getExtendedInfo() {
        return this.extendedInfo;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPosition() {
        return this.position;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deeplink;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.position;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ExtendedInfo w7Cnq5 = this.extendedInfo;
        return iHashCode5 + (w7Cnq5 != null ? w7Cnq5.hashCode() : 0);
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setExtendedInfo(ExtendedInfo w7Cnq5) {
        this.extendedInfo = w7Cnq5;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setPosition(String str) {
        this.position = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "CTAModelPlugin(label=" + this.label + ", type=" + this.type + ", deeplink=" + this.deeplink + ", title=" + this.title + ", position=" + this.position + ", extendedInfo=" + this.extendedInfo + ")";
    }

    public /* synthetic */ CTAModelPlugin(String str, String str2, String str3, String str4, String str5, ExtendedInfo w7Cnq5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : w7Cnq5);
    }

    public CTAModelPlugin(String str, String str2, String str3, String str4, String str5, ExtendedInfo w7Cnq5) {
        this.label = str;
        this.type = str2;
        this.deeplink = str3;
        this.title = str4;
        this.position = str5;
        this.extendedInfo = w7Cnq5;
    }
}
