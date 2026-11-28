package com.google.android.gms.internal.mlkit_vision_text_common;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class A7mylo {
    public RxOSikXE aXYSYCVY;
    public Boolean eLbhX59K;
    public Long eszJ2B0a;
    public Boolean ivfTYNl;
    public Boolean zDWsfFRp;

    public final A7mylo aXYSYCVY(Boolean bool) {
        this.ivfTYNl = bool;
        return this;
    }

    public final A7mylo eLbhX59K(Long l10) {
        this.eszJ2B0a = Long.valueOf(l10.longValue() & LongCompanionObject.MAX_VALUE);
        return this;
    }

    public final A7mylo eszJ2B0a(Boolean bool) {
        this.zDWsfFRp = bool;
        return this;
    }

    public final A7mylo ivfTYNl(Boolean bool) {
        this.eLbhX59K = bool;
        return this;
    }

    public final YHkH3a osx7Pl0E() {
        return new YHkH3a(this, null);
    }

    public final A7mylo zDWsfFRp(RxOSikXE rxOSikXE) {
        this.aXYSYCVY = rxOSikXE;
        return this;
    }
}
