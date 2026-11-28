package Eq;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class GU39Hcg {
    public final XbU7b aXYSYCVY;
    public final XbU7b eLbhX59K;
    public final int eszJ2B0a;
    public final XbU7b ivfTYNl;
    public final XbU7b osx7Pl0E;
    public final XbU7b zDWsfFRp;

    public GU39Hcg(int i10, XbU7b gotPltHook, XbU7b inlineHook, XbU7b prologueModified, XbU7b trampoline, XbU7b suspiciousJump) {
        Intrinsics.checkNotNullParameter(gotPltHook, "gotPltHook");
        Intrinsics.checkNotNullParameter(inlineHook, "inlineHook");
        Intrinsics.checkNotNullParameter(prologueModified, "prologueModified");
        Intrinsics.checkNotNullParameter(trampoline, "trampoline");
        Intrinsics.checkNotNullParameter(suspiciousJump, "suspiciousJump");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = gotPltHook;
        this.eLbhX59K = inlineHook;
        this.zDWsfFRp = prologueModified;
        this.ivfTYNl = trampoline;
        this.osx7Pl0E = suspiciousJump;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gU39Hcg.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, gU39Hcg.osx7Pl0E);
    }

    public final int hashCode() {
        return this.osx7Pl0E.hashCode() + ((this.ivfTYNl.hashCode() + ((this.zDWsfFRp.hashCode() + ((this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (Integer.hashCode(this.eszJ2B0a) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "HookReport(modifiedFunctionCount=" + this.eszJ2B0a + ", gotPltHook=" + this.aXYSYCVY + ", inlineHook=" + this.eLbhX59K + ", prologueModified=" + this.zDWsfFRp + ", trampoline=" + this.ivfTYNl + ", suspiciousJump=" + this.osx7Pl0E + ")";
    }
}
