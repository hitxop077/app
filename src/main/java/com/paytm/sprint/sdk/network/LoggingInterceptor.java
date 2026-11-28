package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.debug.SprintLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/paytm/sprint/sdk/network/LoggingInterceptor;", "Lcom/paytm/sprint/sdk/network/SprintRequestInterceptor;", "logFunction", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "intercept", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "request", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoggingInterceptor implements SprintRequestInterceptor {
    public static final int $stable = 0;
    private final Function1<String, Unit> logFunction;

    public LoggingInterceptor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        SprintLogger.INSTANCE.d("SprintNetwork", it2);
        return Unit.INSTANCE;
    }

    @Override // com.paytm.sprint.sdk.network.SprintRequestInterceptor
    public NetworkRequest intercept(NetworkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.logFunction.invoke("[SprintNetwork] " + request.getMethod() + " " + request.getUrl());
        if (!request.getHeaders().isEmpty()) {
            this.logFunction.invoke("[SprintNetwork] Headers: " + request.getHeaders());
        }
        if (request.getBody() != null) {
            this.logFunction.invoke("[SprintNetwork] Body: " + request.getBody());
        }
        return request;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoggingInterceptor(Function1<? super String, Unit> logFunction) {
        Intrinsics.checkNotNullParameter(logFunction, "logFunction");
        this.logFunction = logFunction;
    }

    public /* synthetic */ LoggingInterceptor(Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Function1() { // from class: com.paytm.sprint.sdk.network.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoggingInterceptor._init_$lambda$0((String) obj);
            }
        } : function1);
    }
}
