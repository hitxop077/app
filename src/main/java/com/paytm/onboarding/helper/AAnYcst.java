package com.paytm.onboarding.helper;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public final String zDWsfFRp;

    public AAnYcst(String key, String nextKey, String name, String result, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(nextKey, "nextKey");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        this.eszJ2B0a = key;
        this.aXYSYCVY = nextKey;
        this.eLbhX59K = name;
        this.zDWsfFRp = result;
        this.ivfTYNl = j10;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final long ivfTYNl() {
        return this.ivfTYNl;
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
