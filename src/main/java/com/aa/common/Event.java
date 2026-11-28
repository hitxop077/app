package com.aa.common;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00018\u00008G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/aa/common/Event;", "T", "", "content", "(Ljava/lang/Object;)V", "contentIfNotHandled", "getContentIfNotHandled", "()Ljava/lang/Object;", "hasBeenHandled", "", "mContent", "Ljava/lang/Object;", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Event<T> {
    private boolean hasBeenHandled;
    private final T mContent;

    public Event(T t10) {
        if (t10 == null) {
            throw new IllegalArgumentException("null values in Event are not allowed.");
        }
        this.mContent = t10;
    }

    public final T getContentIfNotHandled() {
        if (this.hasBeenHandled) {
            return null;
        }
        this.hasBeenHandled = true;
        return this.mContent;
    }

    /* JADX INFO: renamed from: hasBeenHandled, reason: from getter */
    public final boolean getHasBeenHandled() {
        return this.hasBeenHandled;
    }
}
