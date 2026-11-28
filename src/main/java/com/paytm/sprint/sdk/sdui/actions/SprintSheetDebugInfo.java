package com.paytm.sprint.sdk.sdui.actions;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/SprintSheetDebugInfo;", "", "<init>", "()V", "cacheKey", "", "getCacheKey", "()Ljava/lang/String;", "setCacheKey", "(Ljava/lang/String;)V", "peekHeightPx", "", "getPeekHeightPx", "()Ljava/lang/Integer;", "setPeekHeightPx", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "seedHeightPx", "getSeedHeightPx", "setSeedHeightPx", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintSheetDebugInfo {
    public static final int $stable = 8;
    private String cacheKey;
    private Integer peekHeightPx;
    private Integer seedHeightPx;

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final Integer getPeekHeightPx() {
        return this.peekHeightPx;
    }

    public final Integer getSeedHeightPx() {
        return this.seedHeightPx;
    }

    public final void setCacheKey(String str) {
        this.cacheKey = str;
    }

    public final void setPeekHeightPx(Integer num) {
        this.peekHeightPx = num;
    }

    public final void setSeedHeightPx(Integer num) {
        this.seedHeightPx = num;
    }
}
