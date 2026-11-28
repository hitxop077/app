package com.paytmmoney.lite.mod.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/paytmmoney/lite/mod/exception/PmLiteNotInitializedException;", "Lcom/paytmmoney/lite/mod/exception/PmLiteException;", "message", "", "(Ljava/lang/String;)V", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PmLiteNotInitializedException extends PmLiteException {
    public PmLiteNotInitializedException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ PmLiteNotInitializedException(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "PaytmMoneyManager has not been initialized. Call init() first." : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PmLiteNotInitializedException(String message) {
        super(message, null, 2, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
