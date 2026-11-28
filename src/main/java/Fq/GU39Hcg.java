package Fq;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class GU39Hcg {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final List osx7Pl0E;
    public final boolean zDWsfFRp;

    public GU39Hcg(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, List findings) {
        Intrinsics.checkNotNullParameter(findings, "findings");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = z13;
        this.ivfTYNl = z14;
        this.osx7Pl0E = findings;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && this.aXYSYCVY == gU39Hcg.aXYSYCVY && this.eLbhX59K == gU39Hcg.eLbhX59K && this.zDWsfFRp == gU39Hcg.zDWsfFRp && this.ivfTYNl == gU39Hcg.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, gU39Hcg.osx7Pl0E);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final int hashCode() {
        boolean z10 = this.eszJ2B0a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = r10 * 31;
        boolean z11 = this.aXYSYCVY;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i11 = (i10 + r11) * 31;
        boolean z12 = this.eLbhX59K;
        ?? r12 = z12;
        if (z12) {
            r12 = 1;
        }
        int i12 = (i11 + r12) * 31;
        boolean z13 = this.zDWsfFRp;
        ?? r13 = z13;
        if (z13) {
            r13 = 1;
        }
        int i13 = (i12 + r13) * 31;
        boolean z14 = this.ivfTYNl;
        return this.osx7Pl0E.hashCode() + ((i13 + (z14 ? 1 : z14)) * 31);
    }

    public final String toString() {
        return "MapsNativeSnapshot(available=" + this.eszJ2B0a + ", writableExec=" + this.aXYSYCVY + ", anonymousExec=" + this.eLbhX59K + ", swappedExec=" + this.zDWsfFRp + ", sharedDirtyExec=" + this.ivfTYNl + ", findings=" + this.osx7Pl0E + ")";
    }
}
