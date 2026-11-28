package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F extends SFMiYa {
    public final boolean eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(XR9Xco writer, boolean z10) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.eLbhX59K = z10;
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void uYRSwDm(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.eLbhX59K) {
            super.uYRSwDm(value);
        } else {
            super.qLLw0g(value);
        }
    }
}
