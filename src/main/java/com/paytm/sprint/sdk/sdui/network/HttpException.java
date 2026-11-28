package com.paytm.sprint.sdk.sdui.network;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/network/HttpException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "statusCode", "", "message", "", "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpException extends Exception {
    public static final int $stable = 0;
    private final int statusCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpException(int i10, String message) {
        super("HTTP " + i10 + ": " + message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.statusCode = i10;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }
}
