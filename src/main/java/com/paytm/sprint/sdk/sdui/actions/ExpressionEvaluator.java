package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.BindsValueKt;
import com.paytm.sprint.sdk.sdui.engine.SprintEventPayload;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bJ\"\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bJ\"\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bJ,\u0010\u0017\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bJ*\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016J\"\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bJ\"\u0010\u001b\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J$\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J$\u0010\u001d\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\bH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\bH\u0002J\u0018\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\bH\u0002J \u0010(\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010)2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0002J\"\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010-\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\bH\u0002J\"\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J\"\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u00102\u001a\u0004\u0018\u00010\b2\u0006\u00103\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u00104\u001a\u0004\u0018\u00010\b2\u0006\u00103\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016J\"\u00105\u001a\u0004\u0018\u00010\b2\u0006\u00103\u001a\u00020\b2\u0006\u00106\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u00107\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0002J \u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\bH\u0002J\u000e\u0010<\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bJ\u0018\u0010=\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020>2\u0006\u0010?\u001a\u00020!H\u0002J\u0010\u0010@\u001a\u00020A2\u0006\u0010?\u001a\u00020!H\u0002J\u0010\u0010B\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u0010\u0010C\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0002J\u000e\u0010D\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bJ\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020\b0F2\u0006\u0010\u000e\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/ExpressionEvaluator;", "", "<init>", "()V", "TEMPLATE_PATTERN", "Lkotlin/text/Regex;", "COMPARISON_PATTERN", "LOGICAL_AND", "", "LOGICAL_OR", "LOGICAL_NOT", "FUNCTION_PATTERN", "evaluate", "", "expression", "stateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "currentValue", "resolveTemplates", "template", "resolveTemplateFromStateProvider", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "evaluateWithStateFallback", "resolveTemplatesWithStateFallback", "EVENT_SCOPE_PREFIX", "hasEventOverlay", "resolveTemplateFromBindsValue", "tryEvaluateTernary", "tryEvaluateElvis", "isElvisFallthrough", "value", "findTopLevelElvis", "", "s", "findTopLevelChar", "target", "", "findTernaryColon", "rest", "splitTopLevel", "", "op", "evaluateTernaryCondition", "condition", "isDynamicOperand", "resolveConditionOperand", "operand", "resolveBranchExpression", "branch", "tryResolveItemComparisonPlaceholder", "placeholder", "tryResolveSprintParentItemComparisonPlaceholder", "tryResolveScopedComparisonPlaceholder", "prefix", "evaluateResolvedBoolean", "evaluateComparison", SFConstants.LEFT, "operator", SFConstants.RIGHT, "reduceMathInString", "formatFixedHalfUp", "", "places", "pow10Long", "", "resolveFunctions", "normalizeValue", "hasTemplates", "extractStateKeys", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExpressionEvaluator {
    public static final String EVENT_SCOPE_PREFIX = "event.";
    public static final ExpressionEvaluator INSTANCE = new ExpressionEvaluator();
    private static final Regex TEMPLATE_PATTERN = new Regex("\\{\\{([^}]+)\\}\\}");
    private static final Regex COMPARISON_PATTERN = new Regex("(.*?)\\s*(==|!=|>=|<=|>|<)\\s*(.*)");
    private static final String LOGICAL_AND = "&&";
    private static final String LOGICAL_OR = "||";
    private static final String LOGICAL_NOT = "!";
    private static final Regex FUNCTION_PATTERN = new Regex("([A-Z][A-Z_]*)\\(([^()]*)\\)");
    public static final int $stable = 8;

    private ExpressionEvaluator() {
    }

    public static /* synthetic */ boolean evaluate$default(ExpressionEvaluator expressionEvaluator, String str, StateProvider stateProvider, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return expressionEvaluator.evaluate(str, stateProvider, str2);
    }

    private final boolean evaluateComparison(String left, String operator, String right) {
        String strResolveFunctions = resolveFunctions(normalizeValue(left));
        String strResolveFunctions2 = resolveFunctions(normalizeValue(right));
        Double doubleOrNull = StringsKt.toDoubleOrNull(strResolveFunctions);
        Double doubleOrNull2 = StringsKt.toDoubleOrNull(strResolveFunctions2);
        if (doubleOrNull == null || doubleOrNull2 == null) {
            int iHashCode = operator.hashCode();
            if (iHashCode == 60) {
                return operator.equals("<") && strResolveFunctions.compareTo(strResolveFunctions2) < 0;
            }
            if (iHashCode == 62) {
                return operator.equals(">") && strResolveFunctions.compareTo(strResolveFunctions2) > 0;
            }
            if (iHashCode == 1084) {
                return operator.equals("!=") && !Intrinsics.areEqual(strResolveFunctions, strResolveFunctions2);
            }
            if (iHashCode == 1921) {
                return operator.equals("<=") && strResolveFunctions.compareTo(strResolveFunctions2) <= 0;
            }
            if (iHashCode != 1952) {
                return iHashCode == 1983 && operator.equals(">=") && strResolveFunctions.compareTo(strResolveFunctions2) >= 0;
            }
            if (operator.equals("==")) {
                return Intrinsics.areEqual(strResolveFunctions, strResolveFunctions2);
            }
            return false;
        }
        int iHashCode2 = operator.hashCode();
        if (iHashCode2 == 60) {
            return operator.equals("<") && doubleOrNull.doubleValue() < doubleOrNull2.doubleValue();
        }
        if (iHashCode2 == 62) {
            return operator.equals(">") && doubleOrNull.doubleValue() > doubleOrNull2.doubleValue();
        }
        if (iHashCode2 == 1084) {
            return operator.equals("!=") && !Intrinsics.areEqual(doubleOrNull, doubleOrNull2);
        }
        if (iHashCode2 == 1921) {
            return operator.equals("<=") && doubleOrNull.doubleValue() <= doubleOrNull2.doubleValue();
        }
        if (iHashCode2 != 1952) {
            return iHashCode2 == 1983 && operator.equals(">=") && doubleOrNull.doubleValue() >= doubleOrNull2.doubleValue();
        }
        if (operator.equals("==")) {
            return Intrinsics.areEqual(doubleOrNull, doubleOrNull2);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6 A[LOOP:0: B:47:0x00c0->B:49:0x00c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x0122 A[LOOP:2: B:63:0x011c->B:65:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x013a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:76:0x0155  */
    /* JADX WARN: Code duplicated, block: B:78:0x015d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[LOOP:1: B:54:0x00e3->B:93:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[LOOP:3: B:70:0x013f->B:97:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r10.equals("1") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
    
        if (r10.equals("true") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r10.equals("yes") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean evaluateResolvedBoolean(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.ExpressionEvaluator.evaluateResolvedBoolean(java.lang.String):boolean");
    }

    /* JADX WARN: Failed to calculate best type for var: r6v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v0 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    private final boolean evaluateTernaryCondition(java.lang.String r19, com.paytm.sprint.sdk.sdui.engine.BindsValue r20, java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.ExpressionEvaluator.evaluateTernaryCondition(java.lang.String, com.paytm.sprint.sdk.sdui.engine.BindsValue, java.lang.String):boolean");
    }

    public static /* synthetic */ boolean evaluateWithStateFallback$default(ExpressionEvaluator expressionEvaluator, String str, BindsValue bindsValue, StateProvider stateProvider, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return expressionEvaluator.evaluateWithStateFallback(str, bindsValue, stateProvider, str2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    /* JADX WARN: Code duplicated, block: B:23:0x0034  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    private final int findTernaryColon(String rest) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        Character chValueOf = null;
        while (i10 < rest.length()) {
            char cCharAt = rest.charAt(i10);
            if (chValueOf != null) {
                if (cCharAt == chValueOf.charValue()) {
                    chValueOf = null;
                }
            } else if (cCharAt == '\"') {
                chValueOf = Character.valueOf(cCharAt);
            } else if (cCharAt != ':') {
                if (cCharAt != '?') {
                    if (cCharAt == '[') {
                        i11++;
                    } else if (cCharAt != ']') {
                        switch (cCharAt) {
                            case '\'':
                                chValueOf = Character.valueOf(cCharAt);
                                break;
                            case '(':
                                i11++;
                                break;
                            case ')':
                                i11--;
                                break;
                        }
                    } else {
                        i11--;
                    }
                } else if (i11 == 0) {
                    int i13 = i10 + 1;
                    while (i13 < rest.length() && CharsKt.isWhitespace(rest.charAt(i13))) {
                        i13++;
                    }
                    if (i13 >= rest.length() || rest.charAt(i13) != ':') {
                        i12++;
                    } else {
                        i10 = i13;
                    }
                }
            } else if (i11 != 0) {
                continue;
            } else {
                if (i12 == 0) {
                    return i10;
                }
                i12--;
            }
            i10++;
        }
        return -1;
    }

    private final int findTopLevelChar(String s10, char target) {
        int i10 = 0;
        Character chValueOf = null;
        for (int i11 = 0; i11 < s10.length(); i11++) {
            char cCharAt = s10.charAt(i11);
            if (chValueOf != null) {
                if (cCharAt == chValueOf.charValue()) {
                    chValueOf = null;
                }
            } else if (cCharAt == '\'' || cCharAt == '\"') {
                chValueOf = Character.valueOf(cCharAt);
            } else if (cCharAt == '(' || cCharAt == '[') {
                i10++;
            } else if (cCharAt == ')' || cCharAt == ']') {
                i10--;
            } else if (cCharAt == target && i10 == 0) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    private final int findTopLevelElvis(String s10) {
        int i10 = 0;
        Character chValueOf = null;
        for (int i11 = 0; i11 < s10.length(); i11++) {
            char cCharAt = s10.charAt(i11);
            if (chValueOf != null) {
                if (cCharAt == chValueOf.charValue()) {
                    chValueOf = null;
                }
            } else if (cCharAt == '\"') {
                chValueOf = Character.valueOf(cCharAt);
            } else if (cCharAt != '?') {
                if (cCharAt == '[') {
                    i10++;
                } else if (cCharAt != ']') {
                    switch (cCharAt) {
                        case '\'':
                            chValueOf = Character.valueOf(cCharAt);
                            break;
                        case '(':
                            i10++;
                            break;
                        case ')':
                            i10--;
                            break;
                    }
                } else {
                    i10--;
                }
            } else if (i10 == 0) {
                int i12 = i11 + 1;
                while (i12 < s10.length() && CharsKt.isWhitespace(s10.charAt(i12))) {
                    i12++;
                }
                if (i12 < s10.length() && s10.charAt(i12) == ':') {
                    return i11;
                }
            } else {
                continue;
            }
        }
        return -1;
    }

    private final String formatFixedHalfUp(double value, int places) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            if (places <= 0) {
                return "0";
            }
            return "0." + StringsKt.repeat("0", places);
        }
        if (places == 0) {
            return String.valueOf((long) Math.rint(value));
        }
        if (places < 0 || places > 10) {
            return String.valueOf(value);
        }
        long jPow10Long = pow10Long(places);
        long jRint = (long) Math.rint(value * jPow10Long);
        long jAbs = Math.abs(jRint);
        long j10 = jAbs / jPow10Long;
        String strPadStart = StringsKt.padStart(String.valueOf(jAbs % jPow10Long), places, '0');
        return (jRint < 0 ? Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER : "") + j10 + "." + strPadStart;
    }

    private final boolean isDynamicOperand(String s10) {
        String string = StringsKt.trim((CharSequence) s10).toString();
        if (string.length() == 0) {
            return false;
        }
        if ((StringsKt.startsWith$default(string, "'", false, 2, (Object) null) && StringsKt.endsWith$default(string, "'", false, 2, (Object) null)) || ((StringsKt.startsWith$default(string, "\"", false, 2, (Object) null) && StringsKt.endsWith$default(string, "\"", false, 2, (Object) null)) || StringsKt.toDoubleOrNull(string) != null || Intrinsics.areEqual(string, "true") || Intrinsics.areEqual(string, SDKConstants.FALSE))) {
            return false;
        }
        return StringsKt.startsWith$default(string, "item.", false, 2, (Object) null) || StringsKt.startsWith$default(string, "$", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) ".", false, 2, (Object) null);
    }

    private final boolean isElvisFallthrough(String value) {
        String string = StringsKt.trim((CharSequence) value).toString();
        if (string.length() == 0 || Intrinsics.areEqual(string, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            return true;
        }
        return StringsKt.startsWith$default(string, "{", false, 2, (Object) null) && StringsKt.endsWith$default(string, "}", false, 2, (Object) null);
    }

    private final String normalizeValue(String value) {
        return StringsKt.trim((CharSequence) StringsKt.removeSurrounding(StringsKt.removeSurrounding(StringsKt.trim((CharSequence) value).toString(), (CharSequence) "'"), (CharSequence) "\"")).toString();
    }

    private final long pow10Long(int places) {
        long j10 = 1;
        for (int i10 = 0; i10 < places; i10++) {
            j10 *= 10;
        }
        return j10;
    }

    private final String resolveBranchExpression(String branch, BindsValue bindValue, String currentValue) {
        String string = StringsKt.trim((CharSequence) branch).toString();
        if (StringsKt.startsWith$default(string, "(", false, 2, (Object) null) && StringsKt.endsWith$default(string, ")", false, 2, (Object) null)) {
            String strSubstring = string.substring(1, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            string = StringsKt.trim((CharSequence) strSubstring).toString();
        }
        String strTryEvaluateTernary = tryEvaluateTernary(string, bindValue, currentValue);
        if (strTryEvaluateTernary != null) {
            return strTryEvaluateTernary;
        }
        if (string.length() >= 2) {
            char cFirst = StringsKt.first(string);
            char cLast = StringsKt.last(string);
            if ((cFirst == '\'' && cLast == '\'') || (cFirst == '\"' && cLast == '\"')) {
                String strSubstring2 = string.substring(1, string.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return strSubstring2;
            }
        }
        return resolveTemplateFromBindsValue(string, bindValue, currentValue);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    private final String resolveConditionOperand(String operand, BindsValue bindValue, String currentValue) {
        String string = StringsKt.trim((CharSequence) operand).toString();
        if (string.length() >= 2) {
            char cFirst = StringsKt.first(string);
            char cLast = StringsKt.last(string);
            if ((cFirst != '\'' || cLast != '\'') && (cFirst != '\"' || cLast != '\"')) {
                if (StringsKt.toDoubleOrNull(string) == null && isDynamicOperand(string)) {
                    return resolveTemplateFromBindsValue(string, bindValue, currentValue);
                }
            }
        } else if (StringsKt.toDoubleOrNull(string) == null) {
            return resolveTemplateFromBindsValue(string, bindValue, currentValue);
        }
        return string;
    }

    private final String resolveFunctions(String expression) {
        Number numberEvaluate;
        String string;
        Double doubleOrNull;
        int iIntValue;
        String strEvaluate;
        int i10 = 32;
        while (true) {
            int i11 = i10 - 1;
            if (i10 <= 0) {
                break;
            }
            Object obj = null;
            for (Object obj2 : Regex.findAll$default(FUNCTION_PATTERN, expression, 0, 2, null)) {
                if (!StringsKt.contains$default((CharSequence) ((MatchResult) obj2).getGroupValues().get(2), '(', false, 2, (Object) null)) {
                    obj = obj2;
                    break;
                }
            }
            MatchResult matchResult = (MatchResult) obj;
            if (matchResult == null) {
                break;
            }
            String str = matchResult.getGroupValues().get(1);
            String str2 = matchResult.getGroupValues().get(2);
            StringOperations stringOperations = StringOperations.INSTANCE;
            if (stringOperations.isStringOperation(str) && (strEvaluate = stringOperations.evaluate(str, str2)) != null) {
                expression = StringsKt.replaceRange((CharSequence) expression, matchResult.getRange(), (CharSequence) strEvaluate).toString();
            } else if (StringsKt.equals(str, "FIXED", true)) {
                List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
                }
                if (arrayList.size() != 2 || (doubleOrNull = StringsKt.toDoubleOrNull((String) arrayList.get(0))) == null) {
                    break;
                }
                double dDoubleValue = doubleOrNull.doubleValue();
                Integer intOrNull = StringsKt.toIntOrNull((String) arrayList.get(1));
                if (intOrNull == null || (iIntValue = intOrNull.intValue()) < 0 || iIntValue > 10) {
                    break;
                }
                expression = StringsKt.replaceRange((CharSequence) expression, matchResult.getRange(), (CharSequence) formatFixedHalfUp(dDoubleValue, iIntValue)).toString();
            } else {
                List listSplit$default2 = StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null);
                ArrayList<String> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
                Iterator it3 = listSplit$default2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(StringsKt.trim((CharSequence) it3.next()).toString());
                }
                ArrayList arrayList3 = new ArrayList();
                for (String str3 : arrayList2) {
                    Object longOrNull = StringsKt.toLongOrNull(str3);
                    if (longOrNull == null) {
                        longOrNull = StringsKt.toDoubleOrNull(str3);
                    }
                    if (longOrNull != null) {
                        arrayList3.add(longOrNull);
                    }
                }
                if (arrayList3.size() != arrayList2.size() || (numberEvaluate = MathOperations.INSTANCE.evaluate(str, arrayList3)) == null) {
                    break;
                }
                if (numberEvaluate instanceof Long) {
                    string = String.valueOf(numberEvaluate.longValue());
                } else if (numberEvaluate instanceof Double) {
                    string = Intrinsics.areEqual((Double) numberEvaluate, (double) ((long) numberEvaluate.doubleValue())) ? String.valueOf((long) numberEvaluate.doubleValue()) : String.valueOf(numberEvaluate.doubleValue());
                } else {
                    string = numberEvaluate.toString();
                }
                expression = StringsKt.replaceRange((CharSequence) expression, matchResult.getRange(), (CharSequence) string).toString();
            }
            i10 = i11;
        }
        return expression;
    }

    private final String resolveTemplateFromBindsValue(String expression, BindsValue bindValue, String currentValue) {
        String string;
        String string2;
        String string3;
        if (StringsKt.contains$default((CharSequence) expression, (CharSequence) "event.", false, 2, (Object) null) && !hasEventOverlay(bindValue)) {
            return "{{" + expression + "}}";
        }
        String strTryEvaluateTernary = tryEvaluateTernary(expression, bindValue, currentValue);
        if (strTryEvaluateTernary != null) {
            return strTryEvaluateTernary;
        }
        String strTryEvaluateElvis = tryEvaluateElvis(expression, bindValue, currentValue);
        if (strTryEvaluateElvis != null) {
            return strTryEvaluateElvis;
        }
        String str = "";
        if (Intrinsics.areEqual(expression, "value") || Intrinsics.areEqual(expression, "currentValue")) {
            return currentValue == null ? "" : currentValue;
        }
        if (StringsKt.startsWith$default(expression, "state.", false, 2, (Object) null)) {
            String string4 = StringsKt.trim((CharSequence) StringsKt.removePrefix(expression, (CharSequence) "state.")).toString();
            MatchResult matchResultFind$default = Regex.find$default(COMPARISON_PATTERN, string4, 0, 2, null);
            if (matchResultFind$default != null) {
                MatchResult.Destructured destructured = matchResultFind$default.getDestructured();
                String str2 = destructured.getMatch().getGroupValues().get(1);
                String str3 = destructured.getMatch().getGroupValues().get(2);
                String str4 = destructured.getMatch().getGroupValues().get(3);
                String string5 = StringsKt.trim((CharSequence) str2).toString();
                if (new Regex("^[a-zA-Z_][a-zA-Z0-9_]*$").matches(string5)) {
                    Object value = bindValue.getValue(string5);
                    if (value != null && (string3 = value.toString()) != null) {
                        str = string3;
                    }
                    return evaluateComparison(str, str3, StringsKt.trim((CharSequence) str4).toString()) ? "true" : SDKConstants.FALSE;
                }
            }
            Object value2 = bindValue.getValue(string4);
            return (value2 == null || (string2 = value2.toString()) == null) ? "" : string2;
        }
        if (StringsKt.startsWith$default(expression, "item.", false, 2, (Object) null)) {
            String strTryResolveItemComparisonPlaceholder = tryResolveItemComparisonPlaceholder(expression, bindValue);
            if (strTryResolveItemComparisonPlaceholder != null) {
                return strTryResolveItemComparisonPlaceholder;
            }
            return bindValue.resolveString("{" + expression + "}");
        }
        if (StringsKt.startsWith$default(expression, BindsValueKt.SPRINT_PARENT_ITEM_KEYWORD, false, 2, (Object) null)) {
            String strTryResolveSprintParentItemComparisonPlaceholder = tryResolveSprintParentItemComparisonPlaceholder(expression, bindValue);
            if (strTryResolveSprintParentItemComparisonPlaceholder != null) {
                return strTryResolveSprintParentItemComparisonPlaceholder;
            }
            return bindValue.resolveString("{" + expression + "}");
        }
        if (!StringsKt.startsWith$default(expression, "$", false, 2, (Object) null)) {
            Object value3 = bindValue.getValue(expression);
            return (value3 == null || (string = value3.toString()) == null) ? "" : string;
        }
        return bindValue.resolveString("{" + expression + "}");
    }

    private final String resolveTemplateFromStateProvider(String expression, StateProvider stateProvider, String currentValue) {
        String string;
        Object obj;
        String string2;
        String string3;
        if (Intrinsics.areEqual(expression, "value") || Intrinsics.areEqual(expression, "currentValue")) {
            return currentValue == null ? "" : currentValue;
        }
        if (StringsKt.startsWith$default(expression, "state.", false, 2, (Object) null)) {
            Object value = stateProvider.getValue(StringsKt.removePrefix(expression, (CharSequence) "state."));
            return (value == null || (string3 = value.toString()) == null) ? "" : string3;
        }
        if (StringsKt.startsWith$default(expression, "form.", false, 2, (Object) null)) {
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(expression, (CharSequence) "form."), new String[]{"."}, false, 0, 6, (Object) null);
            return (listSplit$default.size() < 2 || (obj = stateProvider.getFormData((String) listSplit$default.get(0)).get(listSplit$default.get(1))) == null || (string2 = obj.toString()) == null) ? "" : string2;
        }
        Object value2 = stateProvider.getValue(expression);
        return (value2 == null || (string = value2.toString()) == null) ? "" : string;
    }

    public static /* synthetic */ String resolveTemplates$default(ExpressionEvaluator expressionEvaluator, String str, StateProvider stateProvider, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return expressionEvaluator.resolveTemplates(str, stateProvider, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveTemplates$lambda$0(StateProvider stateProvider, String str, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        return INSTANCE.resolveTemplateFromStateProvider(StringsKt.trim((CharSequence) matchResult.getGroupValues().get(1)).toString(), stateProvider, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveTemplates$lambda$2(BindsValue bindsValue, String str, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        return INSTANCE.resolveTemplateFromBindsValue(StringsKt.trim((CharSequence) matchResult.getGroupValues().get(1)).toString(), bindsValue, str);
    }

    public static /* synthetic */ String resolveTemplatesWithStateFallback$default(ExpressionEvaluator expressionEvaluator, String str, BindsValue bindsValue, StateProvider stateProvider, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return expressionEvaluator.resolveTemplatesWithStateFallback(str, bindsValue, stateProvider, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveTemplatesWithStateFallback$lambda$1(BindsValue bindsValue, String str, StateProvider stateProvider, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        String string = StringsKt.trim((CharSequence) matchResult.getGroupValues().get(1)).toString();
        ExpressionEvaluator expressionEvaluator = INSTANCE;
        String strResolveTemplateFromBindsValue = expressionEvaluator.resolveTemplateFromBindsValue(string, bindsValue, str);
        return strResolveTemplateFromBindsValue.length() > 0 ? strResolveTemplateFromBindsValue : expressionEvaluator.resolveTemplateFromStateProvider(string, stateProvider, str);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    private final List<String> splitTopLevel(String s10, String op2) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        int i10 = 0;
        int i11 = 0;
        Character chValueOf = null;
        while (i10 < s10.length()) {
            char cCharAt = s10.charAt(i10);
            if (chValueOf != null) {
                if (cCharAt == chValueOf.charValue()) {
                    chValueOf = null;
                }
                i10++;
            } else {
                if (cCharAt == '\"') {
                    str = op2;
                    str2 = s10;
                    chValueOf = Character.valueOf(cCharAt);
                    i10++;
                    s10 = str2;
                } else if (cCharAt == '[') {
                    str = op2;
                    str2 = s10;
                    i11++;
                    i10++;
                    s10 = str2;
                } else if (cCharAt != ']') {
                    switch (cCharAt) {
                        case '\'':
                            str = op2;
                            str2 = s10;
                            chValueOf = Character.valueOf(cCharAt);
                            i10++;
                            s10 = str2;
                            break;
                        case '(':
                            str = op2;
                            str2 = s10;
                            i11++;
                            i10++;
                            s10 = str2;
                            break;
                        case ')':
                            str = op2;
                            str2 = s10;
                            i11--;
                            i10++;
                            s10 = str2;
                            break;
                        default:
                            if (i11 == 0) {
                                String str3 = s10;
                                str = op2;
                                str2 = str3;
                                if (StringsKt.startsWith$default(str3, str, i10, false, 4, (Object) null)) {
                                    String strSubstring = str2.substring(length, i10);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    arrayList.add(StringsKt.trim((CharSequence) strSubstring).toString());
                                    length = i10 + str.length();
                                    s10 = str2;
                                    i10 = length;
                                }
                            } else {
                                str = op2;
                                str2 = s10;
                            }
                            i10++;
                            s10 = str2;
                            break;
                    }
                } else {
                    str = op2;
                    str2 = s10;
                    i11--;
                    i10++;
                    s10 = str2;
                }
                op2 = str;
            }
        }
        String str4 = s10;
        if (arrayList.isEmpty()) {
            return null;
        }
        String strSubstring2 = str4.substring(length);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        arrayList.add(StringsKt.trim((CharSequence) strSubstring2).toString());
        return arrayList;
    }

    private final String tryEvaluateElvis(String expression, BindsValue bindValue, String currentValue) {
        int iFindTopLevelElvis = findTopLevelElvis(expression);
        if (iFindTopLevelElvis < 0) {
            return null;
        }
        String strSubstring = expression.substring(0, iFindTopLevelElvis);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trim((CharSequence) strSubstring).toString();
        String strSubstring2 = expression.substring(StringsKt.indexOf$default((CharSequence) expression, ':', iFindTopLevelElvis + 1, false, 4, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String string2 = StringsKt.trim((CharSequence) strSubstring2).toString();
        String strResolveBranchExpression = resolveBranchExpression(string, bindValue, currentValue);
        return !isElvisFallthrough(strResolveBranchExpression) ? strResolveBranchExpression : resolveBranchExpression(string2, bindValue, currentValue);
    }

    private final String tryEvaluateTernary(String expression, BindsValue bindValue, String currentValue) {
        int iFindTopLevelChar = findTopLevelChar(expression, '?');
        if (iFindTopLevelChar < 0) {
            return null;
        }
        int i10 = iFindTopLevelChar + 1;
        int i11 = i10;
        while (i11 < expression.length() && CharsKt.isWhitespace(expression.charAt(i11))) {
            i11++;
        }
        if (i11 < expression.length() && expression.charAt(i11) == ':') {
            return null;
        }
        String strSubstring = expression.substring(i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int iFindTernaryColon = findTernaryColon(strSubstring);
        if (iFindTernaryColon < 0) {
            return null;
        }
        String strSubstring2 = expression.substring(0, iFindTopLevelChar);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String string = StringsKt.trim((CharSequence) strSubstring2).toString();
        String strSubstring3 = strSubstring.substring(0, iFindTernaryColon);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String string2 = StringsKt.trim((CharSequence) strSubstring3).toString();
        String strSubstring4 = strSubstring.substring(iFindTernaryColon + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        String string3 = StringsKt.trim((CharSequence) strSubstring4).toString();
        if (!evaluateTernaryCondition(string, bindValue, currentValue)) {
            string2 = string3;
        }
        return resolveBranchExpression(string2, bindValue, currentValue);
    }

    private final String tryResolveScopedComparisonPlaceholder(String placeholder, String prefix, BindsValue bindValue) {
        String string;
        MatchResult matchResultFind$default;
        String str = "$" + prefix;
        if (StringsKt.startsWith$default(StringsKt.trim((CharSequence) placeholder).toString(), str, false, 2, (Object) null)) {
            string = prefix + StringsKt.removePrefix(StringsKt.trim((CharSequence) placeholder).toString(), (CharSequence) str);
        } else {
            string = StringsKt.trim((CharSequence) placeholder).toString();
        }
        if (!StringsKt.startsWith$default(string, prefix, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) LOGICAL_AND, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) LOGICAL_OR, false, 2, (Object) null) || (matchResultFind$default = Regex.find$default(COMPARISON_PATTERN, string, 0, 2, null)) == null || matchResultFind$default.getRange().getFirst() != 0 || matchResultFind$default.getRange().getLast() != string.length() - 1) {
            return null;
        }
        MatchResult.Destructured destructured = matchResultFind$default.getDestructured();
        String str2 = destructured.getMatch().getGroupValues().get(1);
        String str3 = destructured.getMatch().getGroupValues().get(2);
        String str4 = destructured.getMatch().getGroupValues().get(3);
        String string2 = StringsKt.trim((CharSequence) str2).toString();
        if (!StringsKt.startsWith$default(string2, prefix, false, 2, (Object) null)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        sb2.append(string2);
        sb2.append("}");
        return evaluateComparison(bindValue.resolveString(sb2.toString()), str3, str4) ? "true" : SDKConstants.FALSE;
    }

    public final boolean evaluate(String expression, StateProvider stateProvider, String currentValue) {
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        if (expression == null || StringsKt.isBlank(expression)) {
            return true;
        }
        return evaluateResolvedBoolean(StringsKt.trim((CharSequence) resolveTemplates(expression, stateProvider, currentValue)).toString());
    }

    public final boolean evaluateWithStateFallback(String expression, BindsValue bindValue, StateProvider stateProvider, String currentValue) {
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        if (expression == null || StringsKt.isBlank(expression)) {
            return true;
        }
        return evaluateResolvedBoolean(StringsKt.trim((CharSequence) resolveTemplatesWithStateFallback(expression, bindValue, stateProvider, currentValue)).toString());
    }

    public final Set<String> extractStateKeys(String expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = Regex.findAll$default(TEMPLATE_PATTERN, expression, 0, 2, null).iterator();
        while (it2.hasNext()) {
            String string = StringsKt.trim((CharSequence) ((MatchResult) it2.next()).getGroupValues().get(1)).toString();
            if (StringsKt.startsWith$default(string, "state.", false, 2, (Object) null)) {
                linkedHashSet.add(StringsKt.removePrefix(string, (CharSequence) "state."));
            }
        }
        return linkedHashSet;
    }

    public final boolean hasEventOverlay(BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        return bindValue.getValue(SprintEventPayload.KEY_NAME) != null;
    }

    public final boolean hasTemplates(String expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        return StringsKt.contains$default((CharSequence) expression, (CharSequence) "{{", false, 2, (Object) null);
    }

    public final String reduceMathInString(String expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        return resolveFunctions(expression);
    }

    public final String resolveTemplates(String template, final StateProvider stateProvider, final String currentValue) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        return !StringsKt.contains$default((CharSequence) template, (CharSequence) "{{", false, 2, (Object) null) ? template : TEMPLATE_PATTERN.replace(template, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExpressionEvaluator.resolveTemplates$lambda$0(stateProvider, currentValue, (MatchResult) obj);
            }
        });
    }

    public final String resolveTemplatesWithStateFallback(String template, final BindsValue bindValue, final StateProvider stateProvider, final String currentValue) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        return !StringsKt.contains$default((CharSequence) template, (CharSequence) "{{", false, 2, (Object) null) ? template : TEMPLATE_PATTERN.replace(template, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExpressionEvaluator.resolveTemplatesWithStateFallback$lambda$1(bindValue, currentValue, stateProvider, (MatchResult) obj);
            }
        });
    }

    public final String tryResolveItemComparisonPlaceholder(String placeholder, BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        return tryResolveScopedComparisonPlaceholder(placeholder, "item.", bindValue);
    }

    public final String tryResolveSprintParentItemComparisonPlaceholder(String placeholder, BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        return tryResolveScopedComparisonPlaceholder(placeholder, BindsValueKt.SPRINT_PARENT_ITEM_KEYWORD, bindValue);
    }

    public static /* synthetic */ boolean evaluate$default(ExpressionEvaluator expressionEvaluator, String str, BindsValue bindsValue, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return expressionEvaluator.evaluate(str, bindsValue, str2);
    }

    public static /* synthetic */ String resolveTemplates$default(ExpressionEvaluator expressionEvaluator, String str, BindsValue bindsValue, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return expressionEvaluator.resolveTemplates(str, bindsValue, str2);
    }

    public final String resolveTemplates(String template, final BindsValue bindValue, final String currentValue) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        return !StringsKt.contains$default((CharSequence) template, (CharSequence) "{{", false, 2, (Object) null) ? template : TEMPLATE_PATTERN.replace(template, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExpressionEvaluator.resolveTemplates$lambda$2(bindValue, currentValue, (MatchResult) obj);
            }
        });
    }

    public final boolean evaluate(String expression, BindsValue bindValue, String currentValue) {
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (expression == null || StringsKt.isBlank(expression)) {
            return true;
        }
        return evaluateResolvedBoolean(StringsKt.trim((CharSequence) resolveTemplates(expression, bindValue, currentValue)).toString());
    }
}
