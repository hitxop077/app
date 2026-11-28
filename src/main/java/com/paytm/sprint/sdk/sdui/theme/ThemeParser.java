package com.paytm.sprint.sdk.sdui.theme;

import X7.bmQ.LXsi;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\u0013"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/ThemeParser;", "", "<init>", "()V", "parseTheme", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeData;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "parseColors", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorStrings;", "obj", "parseTypography", "Lcom/paytm/sprint/sdk/sdui/theme/SDUITypographyJson;", "parseTextStyle", "Lcom/paytm/sprint/sdk/sdui/theme/SDUITextStyleJson;", "parseSpacing", "Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;", "parseBorderRadius", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeParser {
    public static final int $stable = 0;
    public static final ThemeParser INSTANCE = new ThemeParser();

    private ThemeParser() {
    }

    private final SDUIBorderRadius parseBorderRadius(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Integer numUTIfLNK1;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Integer numUTIfLNK2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        Integer numUTIfLNK3;
        JsonPrimitive jsonPrimitiveMTWLV5;
        Integer numUTIfLNK4;
        JsonPrimitive jsonPrimitiveMTWLV6;
        Integer numUTIfLNK5;
        JsonPrimitive jsonPrimitiveMTWLV7;
        Integer numUTIfLNK6;
        if (obj == null) {
            return new SDUIBorderRadius(0, 0, 0, 0, 0, 0, 0, 127, null);
        }
        SDUIBorderRadius sDUIBorderRadius = new SDUIBorderRadius(0, 0, 0, 0, 0, 0, 0, 127, null);
        JsonElement jsonElement = (JsonElement) obj.get("none");
        int none = (jsonElement == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement)) == null || (numUTIfLNK6 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV7)) == null) ? sDUIBorderRadius.getNone() : numUTIfLNK6.intValue();
        JsonElement jsonElement2 = (JsonElement) obj.get("sm");
        int sm2 = (jsonElement2 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement2)) == null || (numUTIfLNK5 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV6)) == null) ? sDUIBorderRadius.getSm() : numUTIfLNK5.intValue();
        JsonElement jsonElement3 = (JsonElement) obj.get("md");
        int md2 = (jsonElement3 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement3)) == null || (numUTIfLNK4 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV5)) == null) ? sDUIBorderRadius.getMd() : numUTIfLNK4.intValue();
        JsonElement jsonElement4 = (JsonElement) obj.get("lg");
        int lg2 = (jsonElement4 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement4)) == null || (numUTIfLNK3 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4)) == null) ? sDUIBorderRadius.getLg() : numUTIfLNK3.intValue();
        JsonElement jsonElement5 = (JsonElement) obj.get("xl");
        int xl2 = (jsonElement5 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement5)) == null || (numUTIfLNK2 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3)) == null) ? sDUIBorderRadius.getXl() : numUTIfLNK2.intValue();
        JsonElement jsonElement6 = (JsonElement) obj.get("xxl");
        int xxl = (jsonElement6 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement6)) == null || (numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2)) == null) ? sDUIBorderRadius.getXxl() : numUTIfLNK1.intValue();
        JsonElement jsonElement7 = (JsonElement) obj.get("full");
        return sDUIBorderRadius.copy(none, sm2, md2, lg2, xl2, xxl, (jsonElement7 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement7)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV)) == null) ? sDUIBorderRadius.getFull() : numUTIfLNK0.intValue());
    }

    private final SDUIColorStrings parseColors(JsonObject obj) {
        String primary;
        String secondary;
        String background;
        String surface;
        String error;
        String success;
        String warning;
        String onPrimary;
        String onSecondary;
        String onBackground;
        String onSurface;
        String onError;
        String border;
        String disabled;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        JsonPrimitive jsonPrimitiveMTWLV10;
        JsonPrimitive jsonPrimitiveMTWLV11;
        JsonPrimitive jsonPrimitiveMTWLV12;
        JsonPrimitive jsonPrimitiveMTWLV13;
        JsonPrimitive jsonPrimitiveMTWLV14;
        if (obj == null) {
            return new SDUIColorStrings(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }
        SDUIColorStrings sDUIColorStrings = new SDUIColorStrings(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        JsonElement jsonElement = (JsonElement) obj.get("primary");
        if (jsonElement == null || (jsonPrimitiveMTWLV14 = Db.JQAVH.mTWLV(jsonElement)) == null || (primary = jsonPrimitiveMTWLV14.dUI84()) == null) {
            primary = sDUIColorStrings.getPrimary();
        }
        JsonElement jsonElement2 = (JsonElement) obj.get(Ac.RFQ3AA8.GTM_EVENT_LABEL_ACCOUNT_TYPE_SECONDARY);
        if (jsonElement2 == null || (jsonPrimitiveMTWLV13 = Db.JQAVH.mTWLV(jsonElement2)) == null || (secondary = jsonPrimitiveMTWLV13.dUI84()) == null) {
            secondary = sDUIColorStrings.getSecondary();
        }
        JsonElement jsonElement3 = (JsonElement) obj.get("background");
        if (jsonElement3 == null || (jsonPrimitiveMTWLV12 = Db.JQAVH.mTWLV(jsonElement3)) == null || (background = jsonPrimitiveMTWLV12.dUI84()) == null) {
            background = sDUIColorStrings.getBackground();
        }
        JsonElement jsonElement4 = (JsonElement) obj.get("surface");
        if (jsonElement4 == null || (jsonPrimitiveMTWLV11 = Db.JQAVH.mTWLV(jsonElement4)) == null || (surface = jsonPrimitiveMTWLV11.dUI84()) == null) {
            surface = sDUIColorStrings.getSurface();
        }
        JsonElement jsonElement5 = (JsonElement) obj.get(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (jsonElement5 == null || (jsonPrimitiveMTWLV10 = Db.JQAVH.mTWLV(jsonElement5)) == null || (error = jsonPrimitiveMTWLV10.dUI84()) == null) {
            error = sDUIColorStrings.getError();
        }
        JsonElement jsonElement6 = (JsonElement) obj.get("success");
        if (jsonElement6 == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement6)) == null || (success = jsonPrimitiveMTWLV9.dUI84()) == null) {
            success = sDUIColorStrings.getSuccess();
        }
        JsonElement jsonElement7 = (JsonElement) obj.get("warning");
        if (jsonElement7 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement7)) == null || (warning = jsonPrimitiveMTWLV8.dUI84()) == null) {
            warning = sDUIColorStrings.getWarning();
        }
        JsonElement jsonElement8 = (JsonElement) obj.get("onPrimary");
        if (jsonElement8 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement8)) == null || (onPrimary = jsonPrimitiveMTWLV7.dUI84()) == null) {
            onPrimary = sDUIColorStrings.getOnPrimary();
        }
        JsonElement jsonElement9 = (JsonElement) obj.get("onSecondary");
        if (jsonElement9 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement9)) == null || (onSecondary = jsonPrimitiveMTWLV6.dUI84()) == null) {
            onSecondary = sDUIColorStrings.getOnSecondary();
        }
        JsonElement jsonElement10 = (JsonElement) obj.get("onBackground");
        if (jsonElement10 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement10)) == null || (onBackground = jsonPrimitiveMTWLV5.dUI84()) == null) {
            onBackground = sDUIColorStrings.getOnBackground();
        }
        JsonElement jsonElement11 = (JsonElement) obj.get("onSurface");
        if (jsonElement11 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement11)) == null || (onSurface = jsonPrimitiveMTWLV4.dUI84()) == null) {
            onSurface = sDUIColorStrings.getOnSurface();
        }
        JsonElement jsonElement12 = (JsonElement) obj.get("onError");
        if (jsonElement12 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement12)) == null || (onError = jsonPrimitiveMTWLV3.dUI84()) == null) {
            onError = sDUIColorStrings.getOnError();
        }
        JsonElement jsonElement13 = (JsonElement) obj.get("border");
        if (jsonElement13 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement13)) == null || (border = jsonPrimitiveMTWLV2.dUI84()) == null) {
            border = sDUIColorStrings.getBorder();
        }
        JsonElement jsonElement14 = (JsonElement) obj.get("disabled");
        if (jsonElement14 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement14)) == null || (disabled = jsonPrimitiveMTWLV.dUI84()) == null) {
            disabled = sDUIColorStrings.getDisabled();
        }
        return sDUIColorStrings.copy(primary, secondary, background, surface, error, success, warning, onPrimary, onSecondary, onBackground, onSurface, onError, border, disabled);
    }

    private final SDUISpacing parseSpacing(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Integer numUTIfLNK1;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Integer numUTIfLNK2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        Integer numUTIfLNK3;
        JsonPrimitive jsonPrimitiveMTWLV5;
        Integer numUTIfLNK4;
        JsonPrimitive jsonPrimitiveMTWLV6;
        Integer numUTIfLNK5;
        if (obj == null) {
            return new SDUISpacing(0, 0, 0, 0, 0, 0, 63, null);
        }
        SDUISpacing sDUISpacing = new SDUISpacing(0, 0, 0, 0, 0, 0, 63, null);
        JsonElement jsonElement = (JsonElement) obj.get("xs");
        int xs2 = (jsonElement == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement)) == null || (numUTIfLNK5 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV6)) == null) ? sDUISpacing.getXs() : numUTIfLNK5.intValue();
        JsonElement jsonElement2 = (JsonElement) obj.get("sm");
        int sm2 = (jsonElement2 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement2)) == null || (numUTIfLNK4 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV5)) == null) ? sDUISpacing.getSm() : numUTIfLNK4.intValue();
        JsonElement jsonElement3 = (JsonElement) obj.get("md");
        int md2 = (jsonElement3 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement3)) == null || (numUTIfLNK3 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV4)) == null) ? sDUISpacing.getMd() : numUTIfLNK3.intValue();
        JsonElement jsonElement4 = (JsonElement) obj.get("lg");
        int lg2 = (jsonElement4 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement4)) == null || (numUTIfLNK2 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3)) == null) ? sDUISpacing.getLg() : numUTIfLNK2.intValue();
        JsonElement jsonElement5 = (JsonElement) obj.get("xl");
        int xl2 = (jsonElement5 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement5)) == null || (numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2)) == null) ? sDUISpacing.getXl() : numUTIfLNK1.intValue();
        JsonElement jsonElement6 = (JsonElement) obj.get("xxl");
        return sDUISpacing.copy(xs2, sm2, md2, lg2, xl2, (jsonElement6 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement6)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV)) == null) ? sDUISpacing.getXxl() : numUTIfLNK0.intValue());
    }

    private final SDUITextStyleJson parseTextStyle(JsonObject obj) {
        String strDUI84;
        String strDUI85;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        Integer numUTIfLNK0;
        Integer numUTIfLNK1 = null;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get("size");
        int iIntValue = (jsonElement == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV5)) == null) ? 14 : numUTIfLNK0.intValue();
        JsonElement jsonElement2 = (JsonElement) obj.get("weight");
        if (jsonElement2 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV4.dUI84()) == null) {
            strDUI84 = "normal";
        }
        JsonElement jsonElement3 = (JsonElement) obj.get("color");
        String strDUI86 = (jsonElement3 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement3)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
        JsonElement jsonElement4 = (JsonElement) obj.get("lineHeight");
        if (jsonElement4 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement4)) != null) {
            numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2);
        }
        Integer num = numUTIfLNK1;
        JsonElement jsonElement5 = (JsonElement) obj.get("fontFamily");
        if (jsonElement5 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) == null || (strDUI85 = jsonPrimitiveMTWLV.dUI84()) == null) {
            strDUI85 = FontDefaults.DEFAULT_FONT_FAMILY;
        }
        return new SDUITextStyleJson(iIntValue, strDUI84, strDUI86, num, strDUI85);
    }

    public final SDUIThemeData parseTheme(JsonObject jsonObject) {
        JsonObject jsonObjectYxejkub;
        if (jsonObject == null) {
            return new SDUIThemeData(null, null, null, null, 15, null);
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get("theme");
        if (jsonElement == null || (jsonObjectYxejkub = Db.JQAVH.yxejkub(jsonElement)) == null) {
            return new SDUIThemeData(null, null, null, null, 15, null);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObjectYxejkub.get("colors");
        SDUIColorStrings colors = parseColors(jsonElement2 != null ? Db.JQAVH.yxejkub(jsonElement2) : null);
        JsonElement jsonElement3 = (JsonElement) jsonObjectYxejkub.get("typography");
        SDUITypographyJson typography = parseTypography(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        JsonElement jsonElement4 = (JsonElement) jsonObjectYxejkub.get("spacing");
        SDUISpacing spacing = parseSpacing(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        JsonElement jsonElement5 = (JsonElement) jsonObjectYxejkub.get("borderRadius");
        return new SDUIThemeData(colors, typography, spacing, parseBorderRadius(jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null));
    }

    private final SDUITypographyJson parseTypography(JsonObject obj) {
        if (obj == null) {
            return new SDUITypographyJson(null, null, null, null, null, null, null, null, null, 511, null);
        }
        SDUITypographyJson sDUITypographyJson = new SDUITypographyJson(null, null, null, null, null, null, null, null, null, 511, null);
        JsonElement jsonElement = (JsonElement) obj.get("h1");
        SDUITextStyleJson textStyle = parseTextStyle(jsonElement != null ? Db.JQAVH.yxejkub(jsonElement) : null);
        if (textStyle == null) {
            textStyle = sDUITypographyJson.getH1();
        }
        JsonElement jsonElement2 = (JsonElement) obj.get("h2");
        SDUITextStyleJson textStyle2 = parseTextStyle(jsonElement2 != null ? Db.JQAVH.yxejkub(jsonElement2) : null);
        if (textStyle2 == null) {
            textStyle2 = sDUITypographyJson.getH2();
        }
        JsonElement jsonElement3 = (JsonElement) obj.get(LXsi.bPc);
        SDUITextStyleJson textStyle3 = parseTextStyle(jsonElement3 != null ? Db.JQAVH.yxejkub(jsonElement3) : null);
        if (textStyle3 == null) {
            textStyle3 = sDUITypographyJson.getH3();
        }
        JsonElement jsonElement4 = (JsonElement) obj.get("h4");
        SDUITextStyleJson textStyle4 = parseTextStyle(jsonElement4 != null ? Db.JQAVH.yxejkub(jsonElement4) : null);
        if (textStyle4 == null) {
            textStyle4 = sDUITypographyJson.getH4();
        }
        JsonElement jsonElement5 = (JsonElement) obj.get("body1");
        SDUITextStyleJson textStyle5 = parseTextStyle(jsonElement5 != null ? Db.JQAVH.yxejkub(jsonElement5) : null);
        if (textStyle5 == null) {
            textStyle5 = sDUITypographyJson.getBody1();
        }
        JsonElement jsonElement6 = (JsonElement) obj.get("body2");
        SDUITextStyleJson textStyle6 = parseTextStyle(jsonElement6 != null ? Db.JQAVH.yxejkub(jsonElement6) : null);
        if (textStyle6 == null) {
            textStyle6 = sDUITypographyJson.getBody2();
        }
        JsonElement jsonElement7 = (JsonElement) obj.get("caption");
        SDUITextStyleJson textStyle7 = parseTextStyle(jsonElement7 != null ? Db.JQAVH.yxejkub(jsonElement7) : null);
        if (textStyle7 == null) {
            textStyle7 = sDUITypographyJson.getCaption();
        }
        JsonElement jsonElement8 = (JsonElement) obj.get("button");
        SDUITextStyleJson textStyle8 = parseTextStyle(jsonElement8 != null ? Db.JQAVH.yxejkub(jsonElement8) : null);
        if (textStyle8 == null) {
            textStyle8 = sDUITypographyJson.getButton();
        }
        JsonElement jsonElement9 = (JsonElement) obj.get("overline");
        SDUITextStyleJson textStyle9 = parseTextStyle(jsonElement9 != null ? Db.JQAVH.yxejkub(jsonElement9) : null);
        if (textStyle9 == null) {
            textStyle9 = sDUITypographyJson.getOverline();
        }
        return sDUITypographyJson.copy(textStyle, textStyle2, textStyle3, textStyle4, textStyle5, textStyle6, textStyle7, textStyle8, textStyle9);
    }
}
