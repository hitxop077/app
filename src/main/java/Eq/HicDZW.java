package Eq;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p104db.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW {
    public final boolean aXYSYCVY;
    public final int dUI84;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final List oZ7qYn;
    public final boolean osx7Pl0E;
    public final boolean zDWsfFRp;

    public HicDZW(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10, List findings) {
        Intrinsics.checkNotNullParameter(findings, "findings");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = z13;
        this.ivfTYNl = z14;
        this.osx7Pl0E = z15;
        this.dUI84 = i10;
        this.oZ7qYn = findings;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return this.eszJ2B0a == hicDZW.eszJ2B0a && this.aXYSYCVY == hicDZW.aXYSYCVY && this.eLbhX59K == hicDZW.eLbhX59K && this.zDWsfFRp == hicDZW.zDWsfFRp && this.ivfTYNl == hicDZW.ivfTYNl && this.osx7Pl0E == hicDZW.osx7Pl0E && this.dUI84 == hicDZW.dUI84 && Intrinsics.areEqual(this.oZ7qYn, hicDZW.oZ7qYn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9 */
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
        ?? r14 = z14;
        if (z14) {
            r14 = 1;
        }
        int i14 = (i13 + r14) * 31;
        boolean z15 = this.osx7Pl0E;
        return this.oZ7qYn.hashCode() + Gyx10a.eszJ2B0a(this.dUI84, (i14 + (z15 ? 1 : z15)) * 31, 31);
    }

    public final String toString() {
        return "HookNativeSnapshot(available=" + this.eszJ2B0a + ", gotPltHook=" + this.aXYSYCVY + ", inlineHook=" + this.eLbhX59K + ", prologueModified=" + this.zDWsfFRp + ", trampoline=" + this.ivfTYNl + ", suspiciousJump=" + this.osx7Pl0E + ", modifiedCount=" + this.dUI84 + ", findings=" + this.oZ7qYn + ")";
    }
}
