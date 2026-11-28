package com.paytm.sprint.sdk.sdui.jql;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002J\u0016\u0010\u000f\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002J\u0016\u0010\u0014\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002J\u0016\u0010\u001a\u001a\u00020\u001b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPathParser;", "", "path", "", "<init>", "(Ljava/lang/String;)V", "pos", "", "length", "parse", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPath;", "parseDotKey", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "existingTokens", "", "parseBracket", "parseFilter", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Filter;", "parseQuotedKey", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Key;", "parseSingleQuotedKey", "parseQuotedKeyBody", "quote", "", "parseWildcard", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Wildcard;", "parseIndex", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Index;", "expect", "", "char", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsonPathParser {
    public static final int $stable = 8;
    private final int length;
    private final String path;
    private int pos;

    public JsonPathParser(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.length = path.length();
    }

    private final void expect(char c10) {
        int i10 = this.pos;
        if (i10 >= this.length || this.path.charAt(i10) != c10) {
            throw new IllegalStateException(("Expected '" + c10 + "' at pos " + this.pos + " in path: " + this.path).toString());
        }
    }

    private final JsonPathToken parseBracket(List<? extends JsonPathToken> existingTokens) {
        if (this.path.charAt(this.pos) == '\"') {
            return parseQuotedKey(existingTokens);
        }
        if (this.path.charAt(this.pos) == '\'') {
            return parseSingleQuotedKey(existingTokens);
        }
        if (this.path.charAt(this.pos) == '*') {
            return parseWildcard(existingTokens);
        }
        if (this.path.charAt(this.pos) == '?') {
            return parseFilter(existingTokens);
        }
        if (this.path.charAt(this.pos) == '-' || Character.isDigit(this.path.charAt(this.pos))) {
            return parseIndex(existingTokens);
        }
        throw new IllegalStateException(("Invalid bracket token at pos " + this.pos + " in path: " + this.path).toString());
    }

    private final JsonPathToken parseDotKey(List<? extends JsonPathToken> existingTokens) {
        String pathSoFar;
        String str;
        int i10 = this.pos;
        while (true) {
            int i11 = this.pos;
            if (i11 >= this.length || !JsonPathParserKt.isAllowedKeyChar(this.path.charAt(i11))) {
                break;
            }
            this.pos++;
        }
        int i12 = this.pos;
        if (i10 == i12) {
            throw new IllegalStateException(("Invalid key at pos " + this.pos + " in path: " + this.path).toString());
        }
        String strSubstring = this.path.substring(i10, i12);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        JsonPathToken jsonPathToken = (JsonPathToken) CollectionsKt.lastOrNull((List) existingTokens);
        if (jsonPathToken == null || (pathSoFar = jsonPathToken.getPathSoFar()) == null) {
            pathSoFar = "$";
        }
        int i13 = this.pos;
        if (i13 + 1 < this.length && this.path.charAt(i13) == '(' && this.path.charAt(this.pos + 1) == ')') {
            this.pos += 2;
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return new JsonPathToken.Func(lowerCase, pathSoFar + "." + strSubstring + "()");
        }
        if (Intrinsics.areEqual(pathSoFar, "$")) {
            str = "$." + strSubstring;
        } else {
            str = pathSoFar + "." + strSubstring;
        }
        return new JsonPathToken.Key(strSubstring, str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0053 A[SYNTHETIC] */
    private final JsonPathToken.Filter parseFilter(List<? extends JsonPathToken> existingTokens) {
        String pathSoFar;
        expect('?');
        this.pos++;
        expect('(');
        int i10 = this.pos + 1;
        this.pos = i10;
        int i11 = 1;
        Character chValueOf = null;
        while (true) {
            int i12 = this.pos;
            if (i12 < this.length) {
                char cCharAt = this.path.charAt(i12);
                if (chValueOf != null) {
                    if (cCharAt == '\\') {
                        int i13 = this.pos;
                        if (i13 + 1 < this.length) {
                            this.pos = i13 + 1;
                        } else if (cCharAt == chValueOf.charValue()) {
                            chValueOf = null;
                        }
                    } else if (cCharAt == chValueOf.charValue()) {
                        chValueOf = null;
                    }
                } else if (cCharAt != '\"') {
                    switch (cCharAt) {
                        case '\'':
                            chValueOf = Character.valueOf(cCharAt);
                            continue;
                        case '(':
                            i11++;
                            continue;
                        case ')':
                            i11--;
                            if (i11 != 0) {
                            }
                            break;
                        default:
                            continue;
                    }
                } else {
                    chValueOf = Character.valueOf(cCharAt);
                    continue;
                }
                this.pos++;
            }
        }
        if (i11 != 0) {
            throw new IllegalStateException(("Unclosed filter predicate in path: " + this.path).toString());
        }
        String strSubstring = this.path.substring(i10, this.pos);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trim((CharSequence) strSubstring).toString();
        this.pos++;
        while (true) {
            int i14 = this.pos;
            if (i14 < this.length && CharsKt.isWhitespace(this.path.charAt(i14))) {
                this.pos++;
            }
        }
        expect(']');
        this.pos++;
        try {
            JqlPredicate jqlPredicate = new JqlPredicateParser(string).parse();
            JsonPathToken jsonPathToken = (JsonPathToken) CollectionsKt.lastOrNull((List) existingTokens);
            if (jsonPathToken == null || (pathSoFar = jsonPathToken.getPathSoFar()) == null) {
                pathSoFar = "$";
            }
            return new JsonPathToken.Filter(jqlPredicate, string, pathSoFar + "[?(" + string + ")]");
        } catch (Exception e10) {
            throw new IllegalStateException(("Invalid JQL filter predicate '" + string + "' in path: " + this.path + " (" + e10.getMessage() + ")").toString());
        }
    }

    private final JsonPathToken.Index parseIndex(List<? extends JsonPathToken> existingTokens) {
        String pathSoFar;
        int i10 = this.pos;
        if (i10 < this.length && this.path.charAt(i10) == '-') {
            this.pos++;
        }
        while (true) {
            int i11 = this.pos;
            if (i11 >= this.length || !Character.isDigit(this.path.charAt(i11))) {
                break;
            }
            this.pos++;
        }
        String strSubstring = this.path.substring(i10, this.pos);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
        if (intOrNull == null) {
            throw new IllegalStateException(("Invalid array index at pos " + i10 + " in path: " + this.path).toString());
        }
        int iIntValue = intOrNull.intValue();
        expect(']');
        this.pos++;
        JsonPathToken jsonPathToken = (JsonPathToken) CollectionsKt.lastOrNull((List) existingTokens);
        if (jsonPathToken == null || (pathSoFar = jsonPathToken.getPathSoFar()) == null) {
            pathSoFar = "$";
        }
        return new JsonPathToken.Index(iIntValue, pathSoFar + "[" + iIntValue + "]");
    }

    private final JsonPathToken.Key parseQuotedKey(List<? extends JsonPathToken> existingTokens) {
        String pathSoFar;
        this.pos++;
        String quotedKeyBody = parseQuotedKeyBody(Typography.quote);
        expect(']');
        this.pos++;
        JsonPathToken jsonPathToken = (JsonPathToken) CollectionsKt.lastOrNull((List) existingTokens);
        if (jsonPathToken == null || (pathSoFar = jsonPathToken.getPathSoFar()) == null) {
            pathSoFar = "$";
        }
        return new JsonPathToken.Key(quotedKeyBody, pathSoFar + "[\"" + quotedKeyBody + "\"]");
    }

    private final String parseQuotedKeyBody(char quote) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i10 = this.pos;
            if (i10 >= this.length || this.path.charAt(i10) == quote) {
                break;
            }
            char cCharAt = this.path.charAt(this.pos);
            if (cCharAt == '\\') {
                int i11 = this.pos;
                if (i11 + 1 < this.length) {
                    sb2.append(this.path.charAt(i11 + 1));
                    this.pos += 2;
                }
            }
            sb2.append(cCharAt);
            this.pos++;
        }
        int i12 = this.pos;
        if (i12 != this.length) {
            this.pos = i12 + 1;
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        throw new IllegalStateException(("Unclosed quoted key in path: " + this.path).toString());
    }

    private final JsonPathToken.Key parseSingleQuotedKey(List<? extends JsonPathToken> existingTokens) {
        String pathSoFar;
        this.pos++;
        String quotedKeyBody = parseQuotedKeyBody('\'');
        expect(']');
        this.pos++;
        JsonPathToken jsonPathToken = (JsonPathToken) CollectionsKt.lastOrNull((List) existingTokens);
        if (jsonPathToken == null || (pathSoFar = jsonPathToken.getPathSoFar()) == null) {
            pathSoFar = "$";
        }
        return new JsonPathToken.Key(quotedKeyBody, pathSoFar + "[\"" + quotedKeyBody + "\"]");
    }

    private final JsonPathToken.Wildcard parseWildcard(List<? extends JsonPathToken> existingTokens) {
        String pathSoFar;
        this.pos++;
        expect(']');
        this.pos++;
        JsonPathToken jsonPathToken = (JsonPathToken) CollectionsKt.lastOrNull((List) existingTokens);
        if (jsonPathToken == null || (pathSoFar = jsonPathToken.getPathSoFar()) == null) {
            pathSoFar = "$";
        }
        return new JsonPathToken.Wildcard(pathSoFar + "[*]");
    }

    public final JsonPath parse() {
        ArrayList arrayList = new ArrayList();
        expect(Typography.dollar);
        arrayList.add(new JsonPathToken.Root("$"));
        this.pos++;
        while (true) {
            int i10 = this.pos;
            if (i10 >= this.length) {
                return new JsonPath(arrayList, this.path);
            }
            char cCharAt = this.path.charAt(i10);
            if (cCharAt == '.') {
                this.pos++;
                arrayList.add(parseDotKey(arrayList));
            } else {
                if (cCharAt != '[') {
                    throw new IllegalStateException(("Unexpected char '" + this.path.charAt(this.pos) + "' at pos " + this.pos + " in path: " + this.path).toString());
                }
                this.pos++;
                arrayList.add(parseBracket(arrayList));
            }
        }
    }
}
