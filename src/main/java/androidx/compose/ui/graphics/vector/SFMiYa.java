package androidx.compose.ui.graphics.vector;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa extends VI3TfJlk implements Iterable, KMappedMarker {
    public final List dNE3s;
    public final float fdmP9GD;
    public final float gmzPK;
    public final List i2VlO;
    public final String njNibPNp;
    public final float pz7TsV;
    public final float vo5p9AUA;
    public final float vskcqLTQ;
    public final float xINpNt2d;
    public final float zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Iterator, KMappedMarker {
        public final Iterator njNibPNp;

        public MY3jR(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa.i2VlO.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public VI3TfJlk next() {
            return (VI3TfJlk) this.njNibPNp.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public SFMiYa(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2) {
        super(null);
        this.njNibPNp = str;
        this.vo5p9AUA = f10;
        this.gmzPK = f11;
        this.zYD7SXW6 = f12;
        this.xINpNt2d = f13;
        this.fdmP9GD = f14;
        this.vskcqLTQ = f15;
        this.pz7TsV = f16;
        this.dNE3s = list;
        this.i2VlO = list2;
    }

    public final float c1pvtY() {
        return this.fdmP9GD;
    }

    public final List dUI84() {
        return this.dNE3s;
    }

    public final int eImdmIyv() {
        return this.i2VlO.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof SFMiYa)) {
            SFMiYa sFMiYa = (SFMiYa) obj;
            return Intrinsics.areEqual(this.njNibPNp, sFMiYa.njNibPNp) && this.vo5p9AUA == sFMiYa.vo5p9AUA && this.gmzPK == sFMiYa.gmzPK && this.zYD7SXW6 == sFMiYa.zYD7SXW6 && this.xINpNt2d == sFMiYa.xINpNt2d && this.fdmP9GD == sFMiYa.fdmP9GD && this.vskcqLTQ == sFMiYa.vskcqLTQ && this.pz7TsV == sFMiYa.pz7TsV && Intrinsics.areEqual(this.dNE3s, sFMiYa.dNE3s) && Intrinsics.areEqual(this.i2VlO, sFMiYa.i2VlO);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((this.njNibPNp.hashCode() * 31) + Float.hashCode(this.vo5p9AUA)) * 31) + Float.hashCode(this.gmzPK)) * 31) + Float.hashCode(this.zYD7SXW6)) * 31) + Float.hashCode(this.xINpNt2d)) * 31) + Float.hashCode(this.fdmP9GD)) * 31) + Float.hashCode(this.vskcqLTQ)) * 31) + Float.hashCode(this.pz7TsV)) * 31) + this.dNE3s.hashCode()) * 31) + this.i2VlO.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new MY3jR(this);
    }

    public final VI3TfJlk ivfTYNl(int i10) {
        return (VI3TfJlk) this.i2VlO.get(i10);
    }

    public final float mTWLV() {
        return this.vo5p9AUA;
    }

    public final float nyeBEo() {
        return this.vskcqLTQ;
    }

    public final float q1ORKN() {
        return this.gmzPK;
    }

    public final String qLLw0g() {
        return this.njNibPNp;
    }

    public final float sMxPLer() {
        return this.xINpNt2d;
    }

    public final float wtGiK9b() {
        return this.pz7TsV;
    }

    public final float yxejkub() {
        return this.zYD7SXW6;
    }
}
