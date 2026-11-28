package com.google.android.exoplayer2;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class IGWlX extends IOException {
    public final boolean contentIsMalformed;
    public final int dataType;

    public IGWlX(String str, Throwable th2, boolean z10, int i10) {
        super(str, th2);
        this.contentIsMalformed = z10;
        this.dataType = i10;
    }

    public static IGWlX createForMalformedContainer(String str, Throwable th2) {
        return new IGWlX(str, th2, true, 1);
    }

    public static IGWlX createForMalformedDataOfUnknownType(String str, Throwable th2) {
        return new IGWlX(str, th2, true, 0);
    }

    public static IGWlX createForMalformedManifest(String str, Throwable th2) {
        return new IGWlX(str, th2, true, 4);
    }

    public static IGWlX createForManifestWithUnsupportedFeature(String str, Throwable th2) {
        return new IGWlX(str, th2, false, 4);
    }

    public static IGWlX createForUnsupportedContainerFeature(String str) {
        return new IGWlX(str, null, false, 1);
    }
}
