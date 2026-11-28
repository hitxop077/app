package p470pb;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmXmcSi extends AliKj1I {
    public final I1KGSb0S ivfTYNl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmXmcSi(I1KGSb0S padding) {
        super(UvR31Td.eszJ2B0a.aXYSYCVY(), padding == I1KGSb0S.ZERO ? 2 : 1, padding == I1KGSb0S.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.ivfTYNl = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof JmXmcSi) && this.ivfTYNl == ((JmXmcSi) obj).ivfTYNl;
    }

    public int hashCode() {
        return this.ivfTYNl.hashCode();
    }
}
