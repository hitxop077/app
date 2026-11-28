package androidx.compose.ui.node;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AjKBk implements VaiTyLF {
    public final androidx.compose.ui.layout.O0DWnU njNibPNp;
    public final QLaNltKD vo5p9AUA;

    public AjKBk(androidx.compose.ui.layout.O0DWnU o0DWnU, QLaNltKD qLaNltKD) {
        this.njNibPNp = o0DWnU;
        this.vo5p9AUA = qLaNltKD;
    }

    public final androidx.compose.ui.layout.O0DWnU aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // androidx.compose.ui.node.VaiTyLF
    public boolean cn2fu() {
        return this.vo5p9AUA.iH2Sq1o7().oyaOvpOs();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AjKBk)) {
            return false;
        }
        AjKBk ajKBk = (AjKBk) obj;
        return Intrinsics.areEqual(this.njNibPNp, ajKBk.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, ajKBk.vo5p9AUA);
    }

    public final QLaNltKD eszJ2B0a() {
        return this.vo5p9AUA;
    }

    public int hashCode() {
        return (this.njNibPNp.hashCode() * 31) + this.vo5p9AUA.hashCode();
    }

    public String toString() {
        return "PlaceableResult(result=" + this.njNibPNp + ", placeable=" + this.vo5p9AUA + ')';
    }
}
