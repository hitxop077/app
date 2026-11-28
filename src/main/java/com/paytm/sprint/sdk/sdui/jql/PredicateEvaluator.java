package com.paytm.sprint.sdk.sdui.jql;

import Db.JQAVH;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ \u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\"\u0010\u0014\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J \u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J \u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0002J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¨\u0006\u001d"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/PredicateEvaluator;", "", "<init>", "()V", "matches", "", "element", "Lkotlinx/serialization/json/JsonElement;", "predicate", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "resolve", "path", "", "", "truthy", "v", "isEmpty", "literalEquals", "lit", "Lcom/paytm/sprint/sdk/sdui/jql/JqlLiteral;", "compare", "op", "compareNum", "l", "", "r", "compareStr", "formatNum", "d", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PredicateEvaluator {
    public static final int $stable = 0;
    public static final PredicateEvaluator INSTANCE = new PredicateEvaluator();

    private PredicateEvaluator() {
    }

    private final boolean compare(JsonElement v10, String op2, JqlLiteral lit) {
        boolean z10 = lit instanceof JqlLiteral.Nul;
        if (z10) {
            boolean z11 = v10 == null || (v10 instanceof JsonNull);
            if (Intrinsics.areEqual(op2, "==")) {
                return z11;
            }
            return Intrinsics.areEqual(op2, "!=") && !z11;
        }
        if (v10 == null || (v10 instanceof JsonNull)) {
            return false;
        }
        JsonPrimitive jsonPrimitive = v10 instanceof JsonPrimitive ? (JsonPrimitive) v10 : null;
        if (jsonPrimitive == null) {
            return false;
        }
        if (lit instanceof JqlLiteral.Num) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(jsonPrimitive.dUI84());
            return doubleOrNull != null ? compareNum(doubleOrNull.doubleValue(), op2, ((JqlLiteral.Num) lit).getValue()) : compareStr(jsonPrimitive.dUI84(), op2, formatNum(((JqlLiteral.Num) lit).getValue()));
        }
        if (lit instanceof JqlLiteral.Str) {
            return compareStr(jsonPrimitive.dUI84(), op2, ((JqlLiteral.Str) lit).getValue());
        }
        if (!(lit instanceof JqlLiteral.Bool)) {
            if (z10) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        Boolean boolOsx7Pl0E = JQAVH.osx7Pl0E(jsonPrimitive);
        boolean zBooleanValue = boolOsx7Pl0E != null ? boolOsx7Pl0E.booleanValue() : Intrinsics.areEqual(jsonPrimitive.dUI84(), "true");
        if (Intrinsics.areEqual(op2, "==")) {
            return zBooleanValue == ((JqlLiteral.Bool) lit).getValue();
        }
        return Intrinsics.areEqual(op2, "!=") && zBooleanValue != ((JqlLiteral.Bool) lit).getValue();
    }

    private final boolean compareNum(double l10, String op2, double r10) {
        int iHashCode = op2.hashCode();
        if (iHashCode == 60) {
            return op2.equals("<") && l10 < r10;
        }
        if (iHashCode == 62) {
            return op2.equals(">") && l10 > r10;
        }
        if (iHashCode == 1084) {
            return op2.equals("!=") && l10 != r10;
        }
        if (iHashCode == 1921) {
            return op2.equals("<=") && l10 <= r10;
        }
        if (iHashCode != 1952) {
            return iHashCode == 1983 && op2.equals(">=") && l10 >= r10;
        }
        return op2.equals("==") && l10 == r10;
        return false;
    }

    private final boolean compareStr(String l10, String op2, String r10) {
        int iHashCode = op2.hashCode();
        if (iHashCode == 60) {
            return op2.equals("<") && l10.compareTo(r10) < 0;
        }
        if (iHashCode == 62) {
            return op2.equals(">") && l10.compareTo(r10) > 0;
        }
        if (iHashCode == 1084) {
            return op2.equals("!=") && !Intrinsics.areEqual(l10, r10);
        }
        if (iHashCode == 1921) {
            return op2.equals("<=") && l10.compareTo(r10) <= 0;
        }
        if (iHashCode != 1952) {
            return iHashCode == 1983 && op2.equals(">=") && l10.compareTo(r10) >= 0;
        }
        if (op2.equals("==")) {
            return Intrinsics.areEqual(l10, r10);
        }
        return false;
    }

    private final String formatNum(double d10) {
        long j10 = (long) d10;
        return d10 == ((double) j10) ? String.valueOf(j10) : String.valueOf(d10);
    }

    private final boolean isEmpty(JsonElement v10) {
        if (v10 == null || (v10 instanceof JsonNull)) {
            return true;
        }
        if (v10 instanceof JsonArray) {
            return ((JsonArray) v10).isEmpty();
        }
        if (v10 instanceof JsonObject) {
            return ((JsonObject) v10).isEmpty();
        }
        if (!(v10 instanceof JsonPrimitive)) {
            throw new NoWhenBranchMatchedException();
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) v10;
        return jsonPrimitive.qLLw0g() && jsonPrimitive.dUI84().length() == 0;
    }

    private final boolean literalEquals(JsonElement v10, JqlLiteral lit) {
        return compare(v10, "==", lit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final JsonElement resolve(JsonElement element, List<String> path) {
        Integer intOrNull;
        for (String str : path) {
            element = element instanceof JsonObject ? (JsonElement) ((JsonObject) element).get(str) : (!(element instanceof JsonArray) || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? 0 : (JsonElement) CollectionsKt.getOrNull((List) element, intOrNull.intValue());
            if (element == 0) {
                return null;
            }
        }
        if (element == 0 || (element instanceof JsonNull)) {
            return null;
        }
        return element;
    }

    private final boolean truthy(JsonElement v10) {
        if (v10 != null && !(v10 instanceof JsonNull)) {
            JsonPrimitive jsonPrimitive = v10 instanceof JsonPrimitive ? (JsonPrimitive) v10 : null;
            if (jsonPrimitive == null) {
                return true;
            }
            String strDUI84 = jsonPrimitive.dUI84();
            if (strDUI84.length() > 0 && !Intrinsics.areEqual(strDUI84, SDKConstants.FALSE) && !Intrinsics.areEqual(strDUI84, "0")) {
                return true;
            }
        }
        return false;
    }

    public final boolean matches(JsonElement element, JqlPredicate predicate) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (predicate instanceof JqlPredicate.And) {
            JqlPredicate.And and = (JqlPredicate.And) predicate;
            return matches(element, and.getLeft()) && matches(element, and.getRight());
        }
        if (predicate instanceof JqlPredicate.Or) {
            JqlPredicate.Or or2 = (JqlPredicate.Or) predicate;
            return matches(element, or2.getLeft()) || matches(element, or2.getRight());
        }
        if (predicate instanceof JqlPredicate.Not) {
            return !matches(element, ((JqlPredicate.Not) predicate).getInner());
        }
        if (predicate instanceof JqlPredicate.Truthy) {
            return truthy(resolve(element, ((JqlPredicate.Truthy) predicate).getPath()));
        }
        if (predicate instanceof JqlPredicate.IsEmpty) {
            return isEmpty(resolve(element, ((JqlPredicate.IsEmpty) predicate).getPath()));
        }
        if (!(predicate instanceof JqlPredicate.InList)) {
            if (!(predicate instanceof JqlPredicate.Compare)) {
                throw new NoWhenBranchMatchedException();
            }
            JqlPredicate.Compare compare = (JqlPredicate.Compare) predicate;
            return compare(resolve(element, compare.getPath()), compare.getOp(), compare.getLiteral());
        }
        JqlPredicate.InList inList = (JqlPredicate.InList) predicate;
        JsonElement jsonElementResolve = resolve(element, inList.getPath());
        if (jsonElementResolve == null) {
            List<JqlLiteral> literals = inList.getLiterals();
            if ((literals instanceof Collection) && literals.isEmpty()) {
                return false;
            }
            Iterator<T> it2 = literals.iterator();
            while (it2.hasNext()) {
                if (((JqlLiteral) it2.next()) instanceof JqlLiteral.Nul) {
                    return true;
                }
            }
            return false;
        }
        List<JqlLiteral> literals2 = inList.getLiterals();
        if ((literals2 instanceof Collection) && literals2.isEmpty()) {
            return false;
        }
        Iterator<T> it3 = literals2.iterator();
        while (it3.hasNext()) {
            if (INSTANCE.literalEquals(jsonElementResolve, (JqlLiteral) it3.next())) {
                return true;
            }
        }
        return false;
    }
}
