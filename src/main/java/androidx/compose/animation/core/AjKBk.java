package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AjKBk implements AliKj1I {
    public final int aXYSYCVY;
    public final ItX6BnZf eLbhX59K;
    public final int eszJ2B0a;

    public AjKBk(int i10, int i11, ItX6BnZf itX6BnZf) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = itX6BnZf;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AjKBk) {
            AjKBk ajKBk = (AjKBk) obj;
            if (ajKBk.eszJ2B0a == this.eszJ2B0a && ajKBk.aXYSYCVY == this.aXYSYCVY && Intrinsics.areEqual(ajKBk.eLbhX59K, this.eLbhX59K)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.eszJ2B0a * 31) + this.eLbhX59K.hashCode()) * 31) + this.aXYSYCVY;
    }

    @Override // androidx.compose.animation.core.AliKj1I, androidx.compose.animation.core.HicDZW
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public HTDmd eszJ2B0a(Wg91SLQ wg91SLQ) {
        return new HTDmd(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
    }

    public /* synthetic */ AjKBk(int i10, int i11, ItX6BnZf itX6BnZf, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 300 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? ZKBAd.zDWsfFRp() : itX6BnZf);
    }
}
