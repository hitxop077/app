package com.paytm.sprint.sdk.sdui.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jk\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\bH\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002¨\u0006 "}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/RichTextMarkup;", "", "<init>", "()V", "toSpans", "", "Lcom/paytm/sprint/sdk/sdui/engine/RichTextSpan;", "content", "", "markup", "baseColor", "baseFontSize", "", "baseFontWeight", "linkColor", "linkFontWeight", "spanActions", "Lkotlinx/serialization/json/JsonElement;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)Ljava/util/List;", "parseHtml", "ctx", "Lcom/paytm/sprint/sdk/sdui/engine/RichTextMarkup$StyleCtx;", "extractHref", Item.KEY_TAG, "decodeEntities", "s", "parseMarkdown", "actionForHref", "href", "actionMap", "Lkotlinx/serialization/json/JsonObject;", "StyleCtx", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RichTextMarkup {
    public static final int $stable = 0;
    public static final RichTextMarkup INSTANCE = new RichTextMarkup();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/RichTextMarkup$StyleCtx;", "", "baseColor", "", "baseFontSize", "", "baseFontWeight", "linkColor", "linkFontWeight", "actionMap", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getBaseColor", "()Ljava/lang/String;", "getBaseFontSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBaseFontWeight", "getLinkColor", "getLinkFontWeight", "getActionMap", "()Lkotlinx/serialization/json/JsonObject;", "baseSpan", "Lcom/paytm/sprint/sdk/sdui/engine/RichTextSpan;", "text", "bold", "", "linkSpan", "href", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StyleCtx {
        private final JsonObject actionMap;
        private final String baseColor;
        private final Integer baseFontSize;
        private final String baseFontWeight;
        private final String linkColor;
        private final String linkFontWeight;

        public StyleCtx(String str, Integer num, String str2, String str3, String str4, JsonObject jsonObject) {
            this.baseColor = str;
            this.baseFontSize = num;
            this.baseFontWeight = str2;
            this.linkColor = str3;
            this.linkFontWeight = str4;
            this.actionMap = jsonObject;
        }

        public static /* synthetic */ RichTextSpan baseSpan$default(StyleCtx styleCtx, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return styleCtx.baseSpan(str, z10);
        }

        public final RichTextSpan baseSpan(String text, boolean bold) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new RichTextSpan(text, this.baseColor, this.baseFontSize, bold ? "bold" : this.baseFontWeight, null, null, null, null, 240, null);
        }

        public final JsonObject getActionMap() {
            return this.actionMap;
        }

        public final String getBaseColor() {
            return this.baseColor;
        }

        public final Integer getBaseFontSize() {
            return this.baseFontSize;
        }

        public final String getBaseFontWeight() {
            return this.baseFontWeight;
        }

        public final String getLinkColor() {
            return this.linkColor;
        }

        public final String getLinkFontWeight() {
            return this.linkFontWeight;
        }

        public final RichTextSpan linkSpan(String text, String href) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(href, "href");
            String str = this.linkColor;
            if (str == null) {
                str = this.baseColor;
            }
            String str2 = str;
            Integer num = this.baseFontSize;
            String str3 = this.linkFontWeight;
            if (str3 == null) {
                str3 = this.baseFontWeight;
            }
            return new RichTextSpan(text, str2, num, str3, null, null, null, RichTextMarkup.INSTANCE.actionForHref(href, this.actionMap), 112, null);
        }
    }

    private RichTextMarkup() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonElement actionForHref(String href, JsonObject actionMap) {
        JsonElement jsonElement;
        final String string = StringsKt.trim((CharSequence) href).toString();
        if (string.length() == 0) {
            return null;
        }
        if (actionMap != null && (jsonElement = (JsonElement) actionMap.get(string)) != null) {
            return jsonElement;
        }
        if (!StringsKt.contains$default((CharSequence) string, (CharSequence) "://", false, 2, (Object) null) && !StringsKt.startsWith$default(string, p497q7.SFMiYa.CALL_URI_CONSTANT_PREFIX, false, 2, (Object) null) && !StringsKt.startsWith$default(string, p497q7.SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT, false, 2, (Object) null)) {
            return null;
        }
        Db.AliKj1I aliKj1I = new Db.AliKj1I();
        Db.HicDZW.eLbhX59K(aliKj1I, "onClick", new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.U8IuGi0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RichTextMarkup.actionForHref$lambda$5$lambda$4(string, (Db.RFQ3AA8) obj);
            }
        });
        return aliKj1I.eszJ2B0a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit actionForHref$lambda$5$lambda$4(final String str, Db.RFQ3AA8 putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Db.HicDZW.eszJ2B0a(putJsonArray, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.MoZI6DVe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RichTextMarkup.actionForHref$lambda$5$lambda$4$lambda$3(str, (Db.AliKj1I) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit actionForHref$lambda$5$lambda$4$lambda$3(String str, Db.AliKj1I addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        Db.HicDZW.aXYSYCVY(addJsonObject, "type", "deeplink");
        Db.HicDZW.aXYSYCVY(addJsonObject, "url", str);
        return Unit.INSTANCE;
    }

    private final String decodeEntities(String s10) {
        return StringsKt.indexOf$default((CharSequence) s10, Typography.amp, 0, false, 6, (Object) null) < 0 ? s10 : StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s10, "&amp;", "&", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null), "&quot;", "\"", false, 4, (Object) null), "&#39;", "'", false, 4, (Object) null), "&apos;", "'", false, 4, (Object) null), "&nbsp;", " ", false, 4, (Object) null);
    }

    private final String extractHref(String tag) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) tag, "href", 0, true, 2, (Object) null);
        if (iIndexOf$default < 0) {
            return null;
        }
        int i10 = iIndexOf$default + 4;
        while (i10 < tag.length() && CharsKt.isWhitespace(tag.charAt(i10))) {
            i10++;
        }
        if (i10 >= tag.length() || tag.charAt(i10) != '=') {
            return null;
        }
        do {
            i10++;
            if (i10 >= tag.length()) {
                break;
            }
        } while (CharsKt.isWhitespace(tag.charAt(i10)));
        if (i10 >= tag.length()) {
            return null;
        }
        char cCharAt = tag.charAt(i10);
        if (cCharAt == '\"' || cCharAt == '\'') {
            int i11 = i10 + 1;
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) tag, cCharAt, i11, false, 4, (Object) null);
            if (iIndexOf$default2 < 0) {
                return null;
            }
            String strSubstring = tag.substring(i11, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        int i12 = i10;
        while (i12 < tag.length() && !CharsKt.isWhitespace(tag.charAt(i12))) {
            i12++;
        }
        String strSubstring2 = tag.substring(i10, i12);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        if (strSubstring2.length() > 0) {
            return strSubstring2;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.String] */
    private final List<RichTextSpan> parseHtml(String content, StyleCtx ctx) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.IntRef intRef = new Ref.IntRef();
        int i10 = 0;
        while (i10 < content.length()) {
            char cCharAt = content.charAt(i10);
            if (cCharAt != '<') {
                sb2.append(cCharAt);
                i10++;
            } else {
                String str = content;
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, Typography.greater, i10, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    sb2.append(cCharAt);
                    i10++;
                } else {
                    String strSubstring = str.substring(i10 + 1, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String string = StringsKt.trim((CharSequence) strSubstring).toString();
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase, "br") || Intrinsics.areEqual(lowerCase, "br/") || Intrinsics.areEqual(lowerCase, "br /") || StringsKt.startsWith$default(lowerCase, "br ", false, 2, (Object) null)) {
                        sb2.append('\n');
                    } else if (Intrinsics.areEqual(lowerCase, p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A) || StringsKt.startsWith$default(lowerCase, "a ", false, 2, (Object) null)) {
                        parseHtml$flush(sb2, objectRef, arrayList, ctx, intRef);
                        objectRef.element = extractHref(string);
                    } else if (Intrinsics.areEqual(lowerCase, "/a")) {
                        parseHtml$flush(sb2, objectRef, arrayList, ctx, intRef);
                        objectRef.element = null;
                    } else if (Intrinsics.areEqual(lowerCase, "b") || Intrinsics.areEqual(lowerCase, "strong")) {
                        parseHtml$flush(sb2, objectRef, arrayList, ctx, intRef);
                        intRef.element++;
                    } else if (Intrinsics.areEqual(lowerCase, "/b") || Intrinsics.areEqual(lowerCase, "/strong")) {
                        parseHtml$flush(sb2, objectRef, arrayList, ctx, intRef);
                        int i11 = intRef.element;
                        if (i11 > 0) {
                            intRef.element = i11 - 1;
                        }
                    }
                    i10 = iIndexOf$default + 1;
                }
                content = str;
            }
        }
        parseHtml$flush(sb2, objectRef, arrayList, ctx, intRef);
        return arrayList;
    }

    private static final void parseHtml$flush(StringBuilder sb2, Ref.ObjectRef<String> objectRef, ArrayList<RichTextSpan> arrayList, StyleCtx styleCtx, Ref.IntRef intRef) {
        RichTextSpan richTextSpanBaseSpan;
        if (sb2.length() == 0) {
            return;
        }
        RichTextMarkup richTextMarkup = INSTANCE;
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strDecodeEntities = richTextMarkup.decodeEntities(string);
        String str = objectRef.element;
        if (str != null) {
            richTextSpanBaseSpan = styleCtx.linkSpan(strDecodeEntities, str);
        } else {
            richTextSpanBaseSpan = styleCtx.baseSpan(strDecodeEntities, intRef.element > 0);
        }
        arrayList.add(richTextSpanBaseSpan);
        sb2.setLength(0);
    }

    private final List<RichTextSpan> parseMarkdown(String content, StyleCtx ctx) {
        int i10;
        int i11;
        int iIndexOf$default;
        int i12;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int i13 = 0;
        while (i13 < content.length()) {
            char cCharAt = content.charAt(i13);
            if (cCharAt == '*' && (i12 = i13 + 1) < content.length() && content.charAt(i12) == '*') {
                parseMarkdown$flushPlain(sb2, arrayList, ctx, booleanRef);
                booleanRef.element = !booleanRef.element;
                i13 += 2;
            } else {
                if (cCharAt == '[') {
                    int i14 = i13 + 1;
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) content, ']', i14, false, 4, (Object) null);
                    if (iIndexOf$default2 < 0 || (i10 = iIndexOf$default2 + 1) >= content.length()) {
                        i10 = -1;
                    }
                    int i15 = i10;
                    if (iIndexOf$default2 > i13 && i15 >= 0 && content.charAt(i15) == '(' && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) content, ')', (i11 = i15 + 1), false, 4, (Object) null)) > i15) {
                        String strSubstring = content.substring(i14, iIndexOf$default2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String strSubstring2 = content.substring(i11, iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        String string = StringsKt.trim((CharSequence) strSubstring2).toString();
                        parseMarkdown$flushPlain(sb2, arrayList, ctx, booleanRef);
                        arrayList.add(ctx.linkSpan(strSubstring, string));
                        i13 = iIndexOf$default + 1;
                    }
                }
                sb2.append(cCharAt);
                i13++;
            }
        }
        parseMarkdown$flushPlain(sb2, arrayList, ctx, booleanRef);
        return arrayList;
    }

    private static final void parseMarkdown$flushPlain(StringBuilder sb2, ArrayList<RichTextSpan> arrayList, StyleCtx styleCtx, Ref.BooleanRef booleanRef) {
        if (sb2.length() == 0) {
            return;
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        arrayList.add(styleCtx.baseSpan(string, booleanRef.element));
        sb2.setLength(0);
    }

    public static /* synthetic */ List toSpans$default(RichTextMarkup richTextMarkup, String str, String str2, String str3, Integer num, String str4, String str5, String str6, JsonElement jsonElement, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            num = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            str6 = null;
        }
        if ((i10 & 128) != 0) {
            jsonElement = null;
        }
        return richTextMarkup.toSpans(str, str2, str3, num, str4, str5, str6, jsonElement);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    public final List<RichTextSpan> toSpans(String content, String markup, String baseColor, Integer baseFontSize, String baseFontWeight, String linkColor, String linkFontWeight, JsonElement spanActions) {
        String lowerCase;
        List<RichTextSpan> listListOf;
        Intrinsics.checkNotNullParameter(content, "content");
        StyleCtx styleCtx = new StyleCtx(baseColor, baseFontSize, baseFontWeight, linkColor, linkFontWeight, spanActions instanceof JsonObject ? (JsonObject) spanActions : null);
        if (markup != null) {
            lowerCase = markup.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            listListOf = CollectionsKt.listOf(StyleCtx.baseSpan$default(styleCtx, content, false, 2, null));
        } else {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 3479) {
                if (iHashCode != 3213227) {
                    if (iHashCode == 246938863 && lowerCase.equals("markdown")) {
                        listListOf = parseMarkdown(content, styleCtx);
                    }
                } else if (lowerCase.equals("html")) {
                    listListOf = parseHtml(content, styleCtx);
                }
                listListOf = CollectionsKt.listOf(StyleCtx.baseSpan$default(styleCtx, content, false, 2, null));
            } else if (lowerCase.equals("md")) {
                listListOf = parseMarkdown(content, styleCtx);
            } else {
                listListOf = CollectionsKt.listOf(StyleCtx.baseSpan$default(styleCtx, content, false, 2, null));
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((RichTextSpan) obj).getText().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
