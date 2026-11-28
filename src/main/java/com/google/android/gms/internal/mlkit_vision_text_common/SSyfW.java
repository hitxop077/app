package com.google.android.gms.internal.mlkit_vision_text_common;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SSyfW {
    public Integer aXYSYCVY;
    public OmqZlU eszJ2B0a;

    public final SSyfW aXYSYCVY(Integer num) {
        this.aXYSYCVY = Integer.valueOf(num.intValue() & IntCompanionObject.MAX_VALUE);
        return this;
    }

    public final SSyfW eszJ2B0a(OmqZlU omqZlU) {
        this.eszJ2B0a = omqZlU;
        return this;
    }

    public final MPwmFsf zDWsfFRp() {
        return new MPwmFsf(this, null);
    }
}
