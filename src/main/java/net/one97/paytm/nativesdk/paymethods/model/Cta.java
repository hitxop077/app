package net.one97.paytm.nativesdk.paymethods.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0007HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R \u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R \u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u00061"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/Cta;", "Ljava/io/Serializable;", "text", "", "button", "action", "label", "", "type", "deeplink", "position", "extendedInfo", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getText", "()Ljava/lang/Object;", "setText", "(Ljava/lang/Object;)V", "getButton", "setButton", "getAction", "setAction", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "getType", "setType", "getDeeplink", "setDeeplink", "getPosition", "setPosition", "getExtendedInfo", "setExtendedInfo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Cta implements Serializable {
    public static final int $stable = 8;

    @SerializedName("action")
    private Object action;

    @SerializedName("button")
    private Object button;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("extendedInfo")
    private Object extendedInfo;

    @SerializedName("label")
    private String label;

    @SerializedName("position")
    private String position;

    @SerializedName("text")
    private Object text;

    @SerializedName("type")
    private String type;

    public Cta(Object obj, Object obj2, Object obj3, String str, String str2, String str3, String str4, Object obj4) {
        this.text = obj;
        this.button = obj2;
        this.action = obj3;
        this.label = str;
        this.type = str2;
        this.deeplink = str3;
        this.position = str4;
        this.extendedInfo = obj4;
    }

    public static /* synthetic */ Cta copy$default(Cta cta, Object obj, Object obj2, Object obj3, String str, String str2, String str3, String str4, Object obj4, int i10, Object obj5) {
        if ((i10 & 1) != 0) {
            obj = cta.text;
        }
        if ((i10 & 2) != 0) {
            obj2 = cta.button;
        }
        if ((i10 & 4) != 0) {
            obj3 = cta.action;
        }
        if ((i10 & 8) != 0) {
            str = cta.label;
        }
        if ((i10 & 16) != 0) {
            str2 = cta.type;
        }
        if ((i10 & 32) != 0) {
            str3 = cta.deeplink;
        }
        if ((i10 & 64) != 0) {
            str4 = cta.position;
        }
        if ((i10 & 128) != 0) {
            obj4 = cta.extendedInfo;
        }
        String str5 = str4;
        Object obj6 = obj4;
        String str6 = str2;
        String str7 = str3;
        return cta.copy(obj, obj2, obj3, str, str6, str7, str5, obj6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Object getExtendedInfo() {
        return this.extendedInfo;
    }

    public final Cta copy(Object text, Object button, Object action, String label, String type, String deeplink, String position, Object extendedInfo) {
        return new Cta(text, button, action, label, type, deeplink, position, extendedInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cta)) {
            return false;
        }
        Cta cta = (Cta) other;
        return Intrinsics.areEqual(this.text, cta.text) && Intrinsics.areEqual(this.button, cta.button) && Intrinsics.areEqual(this.action, cta.action) && Intrinsics.areEqual(this.label, cta.label) && Intrinsics.areEqual(this.type, cta.type) && Intrinsics.areEqual(this.deeplink, cta.deeplink) && Intrinsics.areEqual(this.position, cta.position) && Intrinsics.areEqual(this.extendedInfo, cta.extendedInfo);
    }

    public final Object getAction() {
        return this.action;
    }

    public final Object getButton() {
        return this.button;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final Object getExtendedInfo() {
        return this.extendedInfo;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPosition() {
        return this.position;
    }

    public final Object getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Object obj = this.text;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.button;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.action;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str = this.label;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deeplink;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.position;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Object obj4 = this.extendedInfo;
        return iHashCode7 + (obj4 != null ? obj4.hashCode() : 0);
    }

    public final void setAction(Object obj) {
        this.action = obj;
    }

    public final void setButton(Object obj) {
        this.button = obj;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setExtendedInfo(Object obj) {
        this.extendedInfo = obj;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setPosition(String str) {
        this.position = str;
    }

    public final void setText(Object obj) {
        this.text = obj;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "Cta(text=" + this.text + ", button=" + this.button + ", action=" + this.action + ", label=" + this.label + ", type=" + this.type + ", deeplink=" + this.deeplink + ", position=" + this.position + ", extendedInfo=" + this.extendedInfo + ")";
    }
}
