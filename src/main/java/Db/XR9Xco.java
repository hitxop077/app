package Db;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XR9Xco extends JsonPrimitive {
    public final String gmzPK;
    public final boolean njNibPNp;
    public final Ab.XbU7b vo5p9AUA;

    public /* synthetic */ XR9Xco(Object obj, boolean z10, Ab.XbU7b xbU7b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z10, (i10 & 4) != 0 ? null : xbU7b);
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public String dUI84() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || XR9Xco.class != obj.getClass()) {
            return false;
        }
        XR9Xco xR9Xco = (XR9Xco) obj;
        return qLLw0g() == xR9Xco.qLLw0g() && Intrinsics.areEqual(dUI84(), xR9Xco.dUI84());
    }

    public int hashCode() {
        return (Boolean.hashCode(qLLw0g()) * 31) + dUI84().hashCode();
    }

    public final Ab.XbU7b q1ORKN() {
        return this.vo5p9AUA;
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public boolean qLLw0g() {
        return this.njNibPNp;
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public String toString() {
        if (!qLLw0g()) {
            return dUI84();
        }
        StringBuilder sb2 = new StringBuilder();
        VX4rr.eLbhX59K(sb2, dUI84());
        return sb2.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR9Xco(Object body, boolean z10, Ab.XbU7b xbU7b) {
        super(null);
        Intrinsics.checkNotNullParameter(body, "body");
        this.njNibPNp = z10;
        this.vo5p9AUA = xbU7b;
        this.gmzPK = body.toString();
        if (xbU7b != null && !xbU7b.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
