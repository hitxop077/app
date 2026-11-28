package com.google.android.exoplayer2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IDClkQ0 extends IllegalStateException {
    public final long positionMs;
    public final FgkUs1 timeline;
    public final int windowIndex;

    public IDClkQ0(FgkUs1 fgkUs1, int i10, long j10) {
        this.timeline = fgkUs1;
        this.windowIndex = i10;
        this.positionMs = j10;
    }
}
