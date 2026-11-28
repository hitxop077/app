package com.travel.train.model.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0017\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0017\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0092\u0001\u00101\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0004HÖ\u0001R,\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R \u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR,\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013R \u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR,\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010\u0013R \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006:"}, d2 = {"Lcom/travel/train/model/trainticket/TimerBox;", "Lcom/paytm/network/model/IJRPaytmDataModel;", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "", "", "value", "", "maxValue", "primaryText", "textColor", "secondaryText", "bgColor", "expiryPopup", "Lcom/travel/train/model/trainticket/ExpiryPopup;", "<init>", "(Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/travel/train/model/trainticket/ExpiryPopup;)V", "getIcon", "()Ljava/util/Map;", "setIcon", "(Ljava/util/Map;)V", "getValue", "()Ljava/lang/Long;", "setValue", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getMaxValue", "setMaxValue", "getPrimaryText", "()Ljava/lang/String;", "setPrimaryText", "(Ljava/lang/String;)V", "getTextColor", "setTextColor", "getSecondaryText", "setSecondaryText", "getBgColor", "setBgColor", "getExpiryPopup", "()Lcom/travel/train/model/trainticket/ExpiryPopup;", "setExpiryPopup", "(Lcom/travel/train/model/trainticket/ExpiryPopup;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/travel/train/model/trainticket/ExpiryPopup;)Lcom/travel/train/model/trainticket/TimerBox;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TimerBox extends IJRPaytmDataModel {

    @SerializedName(Item.KEY_CTA_BG_COLOR)
    private Map<String, String> bgColor;

    @SerializedName("expiry_popup")
    private ExpiryPopup expiryPopup;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private Map<String, String> icon;

    @SerializedName("max_value")
    private Long maxValue;

    @SerializedName("primary_text")
    private String primaryText;

    @SerializedName("secondary_text")
    private String secondaryText;

    @SerializedName(Item.KEY_CTA_TEXT_COLOR)
    private Map<String, String> textColor;

    @SerializedName("value")
    private Long value;

    public TimerBox() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimerBox copy$default(TimerBox timerBox, Map map, Long l10, Long l11, String str, Map map2, String str2, Map map3, ExpiryPopup expiryPopup, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = timerBox.icon;
        }
        if ((i10 & 2) != 0) {
            l10 = timerBox.value;
        }
        if ((i10 & 4) != 0) {
            l11 = timerBox.maxValue;
        }
        if ((i10 & 8) != 0) {
            str = timerBox.primaryText;
        }
        if ((i10 & 16) != 0) {
            map2 = timerBox.textColor;
        }
        if ((i10 & 32) != 0) {
            str2 = timerBox.secondaryText;
        }
        if ((i10 & 64) != 0) {
            map3 = timerBox.bgColor;
        }
        if ((i10 & 128) != 0) {
            expiryPopup = timerBox.expiryPopup;
        }
        Map map4 = map3;
        ExpiryPopup expiryPopup2 = expiryPopup;
        Map map5 = map2;
        String str3 = str2;
        return timerBox.copy(map, l10, l11, str, map5, str3, map4, expiryPopup2);
    }

    public final Map<String, String> component1() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getMaxValue() {
        return this.maxValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    public final Map<String, String> component5() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSecondaryText() {
        return this.secondaryText;
    }

    public final Map<String, String> component7() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ExpiryPopup getExpiryPopup() {
        return this.expiryPopup;
    }

    public final TimerBox copy(Map<String, String> icon, Long value, Long maxValue, String primaryText, Map<String, String> textColor, String secondaryText, Map<String, String> bgColor, ExpiryPopup expiryPopup) {
        return new TimerBox(icon, value, maxValue, primaryText, textColor, secondaryText, bgColor, expiryPopup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimerBox)) {
            return false;
        }
        TimerBox timerBox = (TimerBox) other;
        return Intrinsics.areEqual(this.icon, timerBox.icon) && Intrinsics.areEqual(this.value, timerBox.value) && Intrinsics.areEqual(this.maxValue, timerBox.maxValue) && Intrinsics.areEqual(this.primaryText, timerBox.primaryText) && Intrinsics.areEqual(this.textColor, timerBox.textColor) && Intrinsics.areEqual(this.secondaryText, timerBox.secondaryText) && Intrinsics.areEqual(this.bgColor, timerBox.bgColor) && Intrinsics.areEqual(this.expiryPopup, timerBox.expiryPopup);
    }

    public final Map<String, String> getBgColor() {
        return this.bgColor;
    }

    public final ExpiryPopup getExpiryPopup() {
        return this.expiryPopup;
    }

    public final Map<String, String> getIcon() {
        return this.icon;
    }

    public final Long getMaxValue() {
        return this.maxValue;
    }

    public final String getPrimaryText() {
        return this.primaryText;
    }

    public final String getSecondaryText() {
        return this.secondaryText;
    }

    public final Map<String, String> getTextColor() {
        return this.textColor;
    }

    public final Long getValue() {
        return this.value;
    }

    public int hashCode() {
        Map<String, String> map = this.icon;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Long l10 = this.value;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.maxValue;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str = this.primaryText;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map2 = this.textColor;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.secondaryText;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map3 = this.bgColor;
        int iHashCode7 = (iHashCode6 + (map3 == null ? 0 : map3.hashCode())) * 31;
        ExpiryPopup expiryPopup = this.expiryPopup;
        return iHashCode7 + (expiryPopup != null ? expiryPopup.hashCode() : 0);
    }

    public final void setBgColor(Map<String, String> map) {
        this.bgColor = map;
    }

    public final void setExpiryPopup(ExpiryPopup expiryPopup) {
        this.expiryPopup = expiryPopup;
    }

    public final void setIcon(Map<String, String> map) {
        this.icon = map;
    }

    public final void setMaxValue(Long l10) {
        this.maxValue = l10;
    }

    public final void setPrimaryText(String str) {
        this.primaryText = str;
    }

    public final void setSecondaryText(String str) {
        this.secondaryText = str;
    }

    public final void setTextColor(Map<String, String> map) {
        this.textColor = map;
    }

    public final void setValue(Long l10) {
        this.value = l10;
    }

    public String toString() {
        return "TimerBox(icon=" + this.icon + ", value=" + this.value + ", maxValue=" + this.maxValue + ", primaryText=" + this.primaryText + ", textColor=" + this.textColor + ", secondaryText=" + this.secondaryText + ", bgColor=" + this.bgColor + ", expiryPopup=" + this.expiryPopup + ")";
    }

    public /* synthetic */ TimerBox(Map map, Long l10, Long l11, String str, Map map2, String str2, Map map3, ExpiryPopup expiryPopup, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : l11, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : map2, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : map3, (i10 & 128) != 0 ? null : expiryPopup);
    }

    public TimerBox(Map<String, String> map, Long l10, Long l11, String str, Map<String, String> map2, String str2, Map<String, String> map3, ExpiryPopup expiryPopup) {
        this.icon = map;
        this.value = l10;
        this.maxValue = l11;
        this.primaryText = str;
        this.textColor = map2;
        this.secondaryText = str2;
        this.bgColor = map3;
        this.expiryPopup = expiryPopup;
    }
}
