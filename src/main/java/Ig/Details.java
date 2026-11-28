package Ig;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: Ig.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012J~\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0012J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010+R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b,\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b-\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b.\u0010\u0012R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u00102R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b3\u0010\u0012R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b4\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b5\u0010\u0012R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b6\u0010\u0012R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b7\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b8\u0010\u0012¨\u00069"}, d2 = {"LIg/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "text", "subtext", "subtext2", "deepLink", "", "hidden", "hiddenText", "action", SFMiYa.CST_WIDGET, "labelText", "labelWidget", "pulseEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LIg/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "setText", "(Ljava/lang/String;)V", "getSubtext", "getSubtext2", "getDeepLink", "Z", "getHidden", "setHidden", "(Z)V", "getHiddenText", "getAction", "getWidget", "getLabelText", "getLabelWidget", "getPulseEvent", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Details extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("action")
    private final String action;

    @SerializedName("deepLink")
    private final String deepLink;

    @SerializedName("hidden")
    private boolean hidden;

    @SerializedName("hiddenText")
    private final String hiddenText;

    @SerializedName("labelText")
    private final String labelText;

    @SerializedName("labelWidget")
    private final String labelWidget;

    @SerializedName("pulseEvent")
    private final String pulseEvent;

    @SerializedName("subtext")
    private final String subtext;

    @SerializedName("subtext2")
    private final String subtext2;

    @SerializedName("text")
    private String text;

    @SerializedName(SFMiYa.CST_WIDGET)
    private final String widget;

    public Details(String text, String subtext, String subtext2, String deepLink, boolean z10, String hiddenText, String action, String widget, String labelText, String labelWidget, String pulseEvent) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(subtext, "subtext");
        Intrinsics.checkNotNullParameter(subtext2, "subtext2");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(hiddenText, "hiddenText");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        Intrinsics.checkNotNullParameter(labelWidget, "labelWidget");
        Intrinsics.checkNotNullParameter(pulseEvent, "pulseEvent");
        this.text = text;
        this.subtext = subtext;
        this.subtext2 = subtext2;
        this.deepLink = deepLink;
        this.hidden = z10;
        this.hiddenText = hiddenText;
        this.action = action;
        this.widget = widget;
        this.labelText = labelText;
        this.labelWidget = labelWidget;
        this.pulseEvent = pulseEvent;
    }

    public static /* synthetic */ Details copy$default(Details details, String str, String str2, String str3, String str4, boolean z10, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = details.text;
        }
        if ((i10 & 2) != 0) {
            str2 = details.subtext;
        }
        if ((i10 & 4) != 0) {
            str3 = details.subtext2;
        }
        if ((i10 & 8) != 0) {
            str4 = details.deepLink;
        }
        if ((i10 & 16) != 0) {
            z10 = details.hidden;
        }
        if ((i10 & 32) != 0) {
            str5 = details.hiddenText;
        }
        if ((i10 & 64) != 0) {
            str6 = details.action;
        }
        if ((i10 & 128) != 0) {
            str7 = details.widget;
        }
        if ((i10 & 256) != 0) {
            str8 = details.labelText;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str9 = details.labelWidget;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str10 = details.pulseEvent;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        boolean z11 = z10;
        String str17 = str3;
        return details.copy(str, str2, str17, str4, z11, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLabelWidget() {
        return this.labelWidget;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPulseEvent() {
        return this.pulseEvent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtext2() {
        return this.subtext2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHidden() {
        return this.hidden;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHiddenText() {
        return this.hiddenText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWidget() {
        return this.widget;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLabelText() {
        return this.labelText;
    }

    public final Details copy(String text, String subtext, String subtext2, String deepLink, boolean hidden, String hiddenText, String action, String widget, String labelText, String labelWidget, String pulseEvent) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(subtext, "subtext");
        Intrinsics.checkNotNullParameter(subtext2, "subtext2");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(hiddenText, "hiddenText");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        Intrinsics.checkNotNullParameter(labelWidget, "labelWidget");
        Intrinsics.checkNotNullParameter(pulseEvent, "pulseEvent");
        return new Details(text, subtext, subtext2, deepLink, hidden, hiddenText, action, widget, labelText, labelWidget, pulseEvent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Details)) {
            return false;
        }
        Details details = (Details) other;
        return Intrinsics.areEqual(this.text, details.text) && Intrinsics.areEqual(this.subtext, details.subtext) && Intrinsics.areEqual(this.subtext2, details.subtext2) && Intrinsics.areEqual(this.deepLink, details.deepLink) && this.hidden == details.hidden && Intrinsics.areEqual(this.hiddenText, details.hiddenText) && Intrinsics.areEqual(this.action, details.action) && Intrinsics.areEqual(this.widget, details.widget) && Intrinsics.areEqual(this.labelText, details.labelText) && Intrinsics.areEqual(this.labelWidget, details.labelWidget) && Intrinsics.areEqual(this.pulseEvent, details.pulseEvent);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final boolean getHidden() {
        return this.hidden;
    }

    public final String getHiddenText() {
        return this.hiddenText;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final String getLabelWidget() {
        return this.labelWidget;
    }

    public final String getPulseEvent() {
        return this.pulseEvent;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final String getSubtext2() {
        return this.subtext2;
    }

    public final String getText() {
        return this.text;
    }

    public final String getWidget() {
        return this.widget;
    }

    public int hashCode() {
        return (((((((((((((((((((this.text.hashCode() * 31) + this.subtext.hashCode()) * 31) + this.subtext2.hashCode()) * 31) + this.deepLink.hashCode()) * 31) + Boolean.hashCode(this.hidden)) * 31) + this.hiddenText.hashCode()) * 31) + this.action.hashCode()) * 31) + this.widget.hashCode()) * 31) + this.labelText.hashCode()) * 31) + this.labelWidget.hashCode()) * 31) + this.pulseEvent.hashCode();
    }

    public final void setHidden(boolean z10) {
        this.hidden = z10;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public String toString() {
        return "Details(text=" + this.text + ", subtext=" + this.subtext + ", subtext2=" + this.subtext2 + ", deepLink=" + this.deepLink + ", hidden=" + this.hidden + ", hiddenText=" + this.hiddenText + ", action=" + this.action + ", widget=" + this.widget + ", labelText=" + this.labelText + ", labelWidget=" + this.labelWidget + ", pulseEvent=" + this.pulseEvent + ")";
    }
}
