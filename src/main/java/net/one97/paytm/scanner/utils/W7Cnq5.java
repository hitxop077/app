package net.one97.paytm.scanner.utils;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public final Exception eszJ2B0a;

    public W7Cnq5(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.eszJ2B0a = exception;
    }

    public final boolean aXYSYCVY() {
        String message = this.eszJ2B0a.getMessage();
        return !(message == null || message.length() == 0);
    }

    public final boolean eLbhX59K() {
        StackTraceElement[] stackTrace = this.eszJ2B0a.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        return !(stackTrace.length == 0);
    }

    public final String eszJ2B0a() {
        String str;
        if (eLbhX59K()) {
            StackTraceElement[] stackTrace = this.eszJ2B0a.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            int lineNumber = ((StackTraceElement) ArraysKt.first(stackTrace)).getLineNumber();
            StackTraceElement[] stackTrace2 = this.eszJ2B0a.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace2, "getStackTrace(...)");
            str = "Line: " + lineNumber + ", MethodName: " + ((StackTraceElement) ArraysKt.first(stackTrace2)).getMethodName();
        } else {
            str = null;
        }
        if (!aXYSYCVY()) {
            return str;
        }
        return str + ", Message: " + this.eszJ2B0a.getMessage();
    }
}
