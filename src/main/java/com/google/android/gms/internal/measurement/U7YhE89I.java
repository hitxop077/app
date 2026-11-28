package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U7YhE89I {
    public final boolean eszJ2B0a;

    public U7YhE89I(TtSjNo ttSjNo) {
        com.google.common.base.O5Z56VT6.yxejkub(ttSjNo, "BuildInfo must be non-null");
        this.eszJ2B0a = !ttSjNo.zza();
    }

    public final boolean eszJ2B0a(String str) {
        com.google.common.base.O5Z56VT6.yxejkub(str, "flagName must not be null");
        if (this.eszJ2B0a) {
            return ((com.google.common.collect.DuA2vx) VsPVe.eszJ2B0a.get()).containsValue(str);
        }
        return true;
    }
}
