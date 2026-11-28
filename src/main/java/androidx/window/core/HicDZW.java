package androidx.window.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW extends GU39Hcg {
    public final Object aXYSYCVY;
    public final String eLbhX59K;
    public final W7Cnq5 ivfTYNl;
    public final JQAVH zDWsfFRp;

    public HicDZW(Object value, String tag, JQAVH verificationMode, W7Cnq5 logger) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.aXYSYCVY = value;
        this.eLbhX59K = tag;
        this.zDWsfFRp = verificationMode;
        this.ivfTYNl = logger;
    }

    @Override // androidx.window.core.GU39Hcg
    public GU39Hcg eLbhX59K(String message, Function1 condition) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return ((Boolean) condition.invoke(this.aXYSYCVY)).booleanValue() ? this : new XbU7b(this.aXYSYCVY, this.eLbhX59K, message, this.ivfTYNl, this.zDWsfFRp);
    }

    @Override // androidx.window.core.GU39Hcg
    public Object eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
