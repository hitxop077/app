package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O0DWnU implements Q5YIo {
    public final fxz8mb.LNd998w aXYSYCVY;
    public final ANa7XE eszJ2B0a;

    public O0DWnU(ANa7XE aNa7XE, fxz8mb.LNd998w lNd998w) {
        this.eszJ2B0a = aNa7XE;
        this.aXYSYCVY = lNd998w;
    }

    @Override // androidx.compose.foundation.layout.Q5YIo
    public float aXYSYCVY() {
        fxz8mb.LNd998w lNd998w = this.aXYSYCVY;
        return lNd998w.n84TFkA9(this.eszJ2B0a.zDWsfFRp(lNd998w));
    }

    @Override // androidx.compose.foundation.layout.Q5YIo
    public float eLbhX59K(fxz8mb.AXWzg4r aXWzg4r) {
        fxz8mb.LNd998w lNd998w = this.aXYSYCVY;
        return lNd998w.n84TFkA9(this.eszJ2B0a.eLbhX59K(lNd998w, aXWzg4r));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O0DWnU)) {
            return false;
        }
        O0DWnU o0DWnU = (O0DWnU) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, o0DWnU.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, o0DWnU.aXYSYCVY);
    }

    @Override // androidx.compose.foundation.layout.Q5YIo
    public float eszJ2B0a(fxz8mb.AXWzg4r aXWzg4r) {
        fxz8mb.LNd998w lNd998w = this.aXYSYCVY;
        return lNd998w.n84TFkA9(this.eszJ2B0a.eszJ2B0a(lNd998w, aXWzg4r));
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "InsetsPaddingValues(insets=" + this.eszJ2B0a + ", density=" + this.aXYSYCVY + ')';
    }

    @Override // androidx.compose.foundation.layout.Q5YIo
    public float zDWsfFRp() {
        fxz8mb.LNd998w lNd998w = this.aXYSYCVY;
        return lNd998w.n84TFkA9(this.eszJ2B0a.aXYSYCVY(lNd998w));
    }
}
