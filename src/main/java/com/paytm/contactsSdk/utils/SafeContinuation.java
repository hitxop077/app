package com.paytm.contactsSdk.utils;

import androidx.work.XR9Xco;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/contactsSdk/utils/SafeContinuation;", "T", "", "Lkotlinx/coroutines/SFMiYa;", "Landroidx/work/XR9Xco$MY3jR;", "continuation", "<init>", "(Lkotlinx/coroutines/SFMiYa;)V", "result", "", "resumeSafely", "(Landroidx/work/XR9Xco$MY3jR;)V", "Lkotlinx/coroutines/SFMiYa;", "", "hasResumed", "Z", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SafeContinuation<T> {
    private final SFMiYa continuation;
    private boolean hasResumed;

    public SafeContinuation(SFMiYa continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        this.continuation = continuation;
    }

    public final void resumeSafely(XR9Xco.MY3jR result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.hasResumed) {
            return;
        }
        this.hasResumed = true;
        this.continuation.resumeWith(Result.m429constructorimpl(result));
    }
}
