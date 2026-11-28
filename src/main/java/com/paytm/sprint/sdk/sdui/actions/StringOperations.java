package com.paytm.sprint.sdk.sdui.actions;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¨\u0006\r"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/StringOperations;", "", "<init>", "()V", "evaluate", "", "op", "argsString", "isStringOperation", "", "funcName", "normalize", "arg", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StringOperations {
    public static final int $stable = 0;
    public static final StringOperations INSTANCE = new StringOperations();

    private StringOperations() {
    }

    private final String normalize(String arg) {
        return StringsKt.removeSurrounding(StringsKt.removeSurrounding(StringsKt.trim((CharSequence) arg).toString(), (CharSequence) "'"), (CharSequence) "\"");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        r0 = kotlin.text.StringsKt.split$default((java.lang.CharSequence) r15, new java.lang.String[]{","}, false, 0, 6, (java.lang.Object) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004b, code lost:
    
        if (r0.size() == 2) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        r1 = normalize((java.lang.String) r0.get(0));
        r0 = normalize((java.lang.String) r0.get(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        return net.one97.paytm.nativesdk.Constants.SDKConstants.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
    
        r14 = r14.toUpperCase(r6);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, "toUpperCase(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007e, code lost:
    
        return java.lang.String.valueOf(kotlin.text.StringsKt.contains(r1, r0, kotlin.jvm.internal.Intrinsics.areEqual(r14, "ICONTAINS")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0029, code lost:
    
        if (r1.equals("ICONTAINS") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r1.equals("CONTAINS") == false) goto L56;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String evaluate(java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.StringOperations.evaluate(java.lang.String, java.lang.String):java.lang.String");
    }

    public final boolean isStringOperation(String funcName) {
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"ISEMPTY", "NOTEMPTY", "ISBLANK", "NOTBLANK", "CONTAINS", "ICONTAINS"});
        String upperCase = funcName.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return listListOf.contains(upperCase);
    }
}
