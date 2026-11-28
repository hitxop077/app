package com.paytm.sprint.sdk.sdui.jql;

import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\nH\u0002J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u0002J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003H\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u0003H\u0002J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicateParser;", "", SFMiYa.SOURCE_PARAM, "", "<init>", "(Ljava/lang/String;)V", "pos", "", "n", "parse", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "parseOr", "parseAnd", "parseNot", "parseAtom", "parsePath", "", "tryOp", "parseLiteralList", "Lcom/paytm/sprint/sdk/sdui/jql/JqlLiteral;", "parseLiteral", "parseString", "Lcom/paytm/sprint/sdk/sdui/jql/JqlLiteral$Str;", "quote", "", "parseNumber", "Lcom/paytm/sprint/sdk/sdui/jql/JqlLiteral$Num;", "skipWs", "", "peek", "()Ljava/lang/Character;", "match", "", "token", "matchKeyword", "word", "expect", "c", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JqlPredicateParser {
    private final int n;
    private int pos;
    private final String src;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> OPERATORS = CollectionsKt.listOf((Object[]) new String[]{"==", "!=", ">=", "<=", ">", "<"});

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicateParser$Companion;", "", "<init>", "()V", "OPERATORS", "", "", "getOPERATORS", "()Ljava/util/List;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<String> getOPERATORS() {
            return JqlPredicateParser.OPERATORS;
        }

        private Companion() {
        }
    }

    public JqlPredicateParser(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.src = src;
        this.n = src.length();
    }

    private final void expect(char c10) {
        skipWs();
        int i10 = this.pos;
        if (i10 < this.n && this.src.charAt(i10) == c10) {
            this.pos++;
            return;
        }
        throw new IllegalStateException(("Expected '" + c10 + "' at " + this.pos + " in predicate: " + this.src).toString());
    }

    private final boolean match(String token) {
        skipWs();
        if (!StringsKt.startsWith$default(this.src, token, this.pos, false, 4, (Object) null)) {
            return false;
        }
        this.pos += token.length();
        return true;
    }

    private final boolean matchKeyword(String word) {
        skipWs();
        if (!StringsKt.startsWith$default(this.src, word, this.pos, false, 4, (Object) null)) {
            return false;
        }
        int length = this.pos + word.length();
        if (length < this.n && (Character.isLetterOrDigit(this.src.charAt(length)) || this.src.charAt(length) == '_')) {
            return false;
        }
        this.pos = length;
        return true;
    }

    private final JqlPredicate parseAnd() {
        JqlPredicate not = parseNot();
        while (true) {
            skipWs();
            if (!match("&&")) {
                return not;
            }
            not = new JqlPredicate.And(not, parseNot());
        }
    }

    private final JqlPredicate parseAtom() {
        skipWs();
        if (match("(")) {
            JqlPredicate or2 = parseOr();
            skipWs();
            expect(')');
            return or2;
        }
        List<String> path = parsePath();
        skipWs();
        if (matchKeyword("in")) {
            skipWs();
            expect('[');
            List<JqlLiteral> literalList = parseLiteralList();
            skipWs();
            expect(']');
            return new JqlPredicate.InList(path, literalList);
        }
        if (matchKeyword(DataTraceBuffer.STATUS_EMPTY)) {
            return new JqlPredicate.IsEmpty(path);
        }
        String strTryOp = tryOp();
        if (strTryOp == null) {
            return new JqlPredicate.Truthy(path);
        }
        skipWs();
        return new JqlPredicate.Compare(path, strTryOp, parseLiteral());
    }

    private final JqlLiteral parseLiteral() {
        skipWs();
        Character chPeek = peek();
        if (chPeek == null) {
            throw new IllegalStateException(("Expected literal in predicate: " + this.src).toString());
        }
        char cCharValue = chPeek.charValue();
        if (cCharValue == '\'' || cCharValue == '\"') {
            return parseString(cCharValue);
        }
        if (cCharValue == '-' || Character.isDigit(cCharValue)) {
            return parseNumber();
        }
        if (matchKeyword("true")) {
            return new JqlLiteral.Bool(true);
        }
        if (matchKeyword(SDKConstants.FALSE)) {
            return new JqlLiteral.Bool(false);
        }
        if (matchKeyword(SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            return JqlLiteral.Nul.INSTANCE;
        }
        throw new IllegalStateException(("Invalid literal at " + this.pos + " in predicate: " + this.src).toString());
    }

    private final List<JqlLiteral> parseLiteralList() {
        ArrayList arrayList = new ArrayList();
        skipWs();
        Character chPeek = peek();
        if (chPeek == null || chPeek.charValue() != ']') {
            do {
                arrayList.add(parseLiteral());
                skipWs();
            } while (match(","));
        }
        return arrayList;
    }

    private final JqlPredicate parseNot() {
        skipWs();
        int i10 = this.pos;
        if (i10 < this.n && this.src.charAt(i10) == '!') {
            int i11 = this.pos;
            if (i11 + 1 >= this.n || this.src.charAt(i11 + 1) != '=') {
                this.pos++;
                return new JqlPredicate.Not(parseNot());
            }
        }
        return parseAtom();
    }

    private final JqlLiteral.Num parseNumber() {
        int i10 = this.pos;
        Character chPeek = peek();
        if (chPeek != null && chPeek.charValue() == '-') {
            this.pos++;
        }
        while (true) {
            int i11 = this.pos;
            if (i11 >= this.n || !(Character.isDigit(this.src.charAt(i11)) || this.src.charAt(this.pos) == '.')) {
                break;
            }
            this.pos++;
        }
        String strSubstring = this.src.substring(i10, this.pos);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Double doubleOrNull = StringsKt.toDoubleOrNull(strSubstring);
        if (doubleOrNull != null) {
            return new JqlLiteral.Num(doubleOrNull.doubleValue());
        }
        throw new IllegalStateException(("Invalid number in predicate: " + this.src).toString());
    }

    private final JqlPredicate parseOr() {
        JqlPredicate and = parseAnd();
        while (true) {
            skipWs();
            if (!match("||")) {
                return and;
            }
            and = new JqlPredicate.Or(and, parseAnd());
        }
    }

    private final List<String> parsePath() {
        skipWs();
        expect('@');
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i10 = this.pos;
            if (i10 >= this.n || this.src.charAt(i10) != '.') {
                break;
            }
            int i11 = this.pos + 1;
            this.pos = i11;
            while (true) {
                int i12 = this.pos;
                if (i12 >= this.n || !(Character.isLetterOrDigit(this.src.charAt(i12)) || this.src.charAt(this.pos) == '_' || this.src.charAt(this.pos) == '-')) {
                    break;
                }
                this.pos++;
            }
            int i13 = this.pos;
            if (i11 == i13) {
                throw new IllegalStateException(("Empty path segment in predicate: " + this.src).toString());
            }
            String strSubstring = this.src.substring(i11, i13);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            arrayList.add(strSubstring);
        }
        return arrayList;
    }

    private final JqlLiteral.Str parseString(char quote) {
        this.pos++;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i10 = this.pos;
            if (i10 >= this.n || this.src.charAt(i10) == quote) {
                break;
            }
            char cCharAt = this.src.charAt(this.pos);
            if (cCharAt == '\\') {
                int i11 = this.pos;
                if (i11 + 1 < this.n) {
                    sb2.append(this.src.charAt(i11 + 1));
                    this.pos += 2;
                }
            }
            sb2.append(cCharAt);
            this.pos++;
        }
        int i12 = this.pos;
        if (i12 < this.n) {
            this.pos = i12 + 1;
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new JqlLiteral.Str(string);
        }
        throw new IllegalStateException(("Unclosed string literal in predicate: " + this.src).toString());
    }

    private final Character peek() {
        int i10 = this.pos;
        if (i10 < this.n) {
            return Character.valueOf(this.src.charAt(i10));
        }
        return null;
    }

    private final void skipWs() {
        while (true) {
            int i10 = this.pos;
            if (i10 >= this.n || !CharsKt.isWhitespace(this.src.charAt(i10))) {
                return;
            } else {
                this.pos++;
            }
        }
    }

    private final String tryOp() {
        skipWs();
        for (String str : OPERATORS) {
            if (StringsKt.startsWith$default(this.src, str, this.pos, false, 4, (Object) null)) {
                this.pos += str.length();
                return str;
            }
        }
        return null;
    }

    public final JqlPredicate parse() {
        JqlPredicate or2 = parseOr();
        skipWs();
        if (this.pos >= this.n) {
            return or2;
        }
        throw new IllegalStateException(("Unexpected '" + this.src.charAt(this.pos) + "' at " + this.pos + " in predicate: " + this.src).toString());
    }
}
