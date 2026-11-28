package androidx.compose.ui.text;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O0DWnU {
    public final ZTkvew3 aXYSYCVY;
    public final fxz8mb.LNd998w dUI84;
    public final List eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final boolean ivfTYNl;
    public final fxz8mb.AXWzg4r oZ7qYn;
    public final int osx7Pl0E;
    public androidx.compose.ui.text.font.U080F.MY3jR qLLw0g;
    public final androidx.compose.ui.text.font.VI3TfJlk.AAnYcst rjljd6i;
    public final int zDWsfFRp;
    public final long zPJpxWz;

    public /* synthetic */ O0DWnU(LNd998w lNd998w, ZTkvew3 zTkvew3, List list, int i10, boolean z10, int i11, fxz8mb.LNd998w lNd998w2, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, zTkvew3, list, i10, z10, i11, lNd998w2, aXWzg4r, aAnYcst, j10);
    }

    public final fxz8mb.LNd998w aXYSYCVY() {
        return this.dUI84;
    }

    public final List dUI84() {
        return this.eLbhX59K;
    }

    public final androidx.compose.ui.text.font.VI3TfJlk.AAnYcst eLbhX59K() {
        return this.rjljd6i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O0DWnU)) {
            return false;
        }
        O0DWnU o0DWnU = (O0DWnU) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, o0DWnU.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, o0DWnU.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, o0DWnU.eLbhX59K) && this.zDWsfFRp == o0DWnU.zDWsfFRp && this.ivfTYNl == o0DWnU.ivfTYNl && androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(this.osx7Pl0E, o0DWnU.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, o0DWnU.dUI84) && this.oZ7qYn == o0DWnU.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, o0DWnU.rjljd6i) && fxz8mb.AAnYcst.osx7Pl0E(this.zPJpxWz, o0DWnU.zPJpxWz);
    }

    public final long eszJ2B0a() {
        return this.zPJpxWz;
    }

    public int hashCode() {
        return (((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + androidx.compose.ui.text.style.AXWzg4r.osx7Pl0E(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31) + fxz8mb.AAnYcst.yxejkub(this.zPJpxWz);
    }

    public final int ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final boolean oZ7qYn() {
        return this.ivfTYNl;
    }

    public final int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final ZTkvew3 rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "TextLayoutInput(text=" + ((Object) this.eszJ2B0a) + ", style=" + this.aXYSYCVY + ", placeholders=" + this.eLbhX59K + ", maxLines=" + this.zDWsfFRp + ", softWrap=" + this.ivfTYNl + ", overflow=" + ((Object) androidx.compose.ui.text.style.AXWzg4r.dUI84(this.osx7Pl0E)) + ", density=" + this.dUI84 + ", layoutDirection=" + this.oZ7qYn + ", fontFamilyResolver=" + this.rjljd6i + ", constraints=" + ((Object) fxz8mb.AAnYcst.rJCQt16(this.zPJpxWz)) + ')';
    }

    public final fxz8mb.AXWzg4r zDWsfFRp() {
        return this.oZ7qYn;
    }

    public final LNd998w zPJpxWz() {
        return this.eszJ2B0a;
    }

    public O0DWnU(LNd998w lNd998w, ZTkvew3 zTkvew3, List list, int i10, boolean z10, int i11, fxz8mb.LNd998w lNd998w2, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.text.font.U080F.MY3jR mY3jR, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, long j10) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = zTkvew3;
        this.eLbhX59K = list;
        this.zDWsfFRp = i10;
        this.ivfTYNl = z10;
        this.osx7Pl0E = i11;
        this.dUI84 = lNd998w2;
        this.oZ7qYn = aXWzg4r;
        this.rjljd6i = aAnYcst;
        this.zPJpxWz = j10;
        this.qLLw0g = mY3jR;
    }

    public O0DWnU(LNd998w lNd998w, ZTkvew3 zTkvew3, List list, int i10, boolean z10, int i11, fxz8mb.LNd998w lNd998w2, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, long j10) {
        this(lNd998w, zTkvew3, list, i10, z10, i11, lNd998w2, aXWzg4r, (androidx.compose.ui.text.font.U080F.MY3jR) null, aAnYcst, j10);
    }
}
