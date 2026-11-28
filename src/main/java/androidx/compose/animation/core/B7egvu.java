package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class B7egvu implements AliKj1I {
    public final int eszJ2B0a;

    public B7egvu(int i10) {
        this.eszJ2B0a = i10;
    }

    public boolean equals(Object obj) {
        return (obj instanceof B7egvu) && ((B7egvu) obj).eszJ2B0a == this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.animation.core.HicDZW
    public HUwff eszJ2B0a(Wg91SLQ wg91SLQ) {
        return new FtzTzIH2(this.eszJ2B0a);
    }

    public /* synthetic */ B7egvu(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
