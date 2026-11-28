package com.paytm.sprint.sdk.debug;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003RL\u0010\u0004\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/sprint/sdk/debug/JqlDiagnostics;", "", "<init>", "()V", "sink", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "path", "message", "", "getSink", "()Lkotlin/jvm/functions/Function2;", "setSink", "(Lkotlin/jvm/functions/Function2;)V", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JqlDiagnostics {
    private static volatile Function2<? super String, ? super String, Unit> sink;
    public static final JqlDiagnostics INSTANCE = new JqlDiagnostics();
    public static final int $stable = 8;

    private JqlDiagnostics() {
    }

    public final Function2<String, String, Unit> getSink() {
        return sink;
    }

    public final void setSink(Function2<? super String, ? super String, Unit> function2) {
        sink = function2;
    }
}
