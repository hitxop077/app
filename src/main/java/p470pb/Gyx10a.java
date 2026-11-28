package p470pb;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Gyx10a extends AliKj1I {
    public final I1KGSb0S ivfTYNl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(I1KGSb0S padding) {
        super(HicDZW.eszJ2B0a.eszJ2B0a(), padding == I1KGSb0S.ZERO ? 2 : 1, padding == I1KGSb0S.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.ivfTYNl = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Gyx10a) && this.ivfTYNl == ((Gyx10a) obj).ivfTYNl;
    }

    public int hashCode() {
        return this.ivfTYNl.hashCode();
    }
}
