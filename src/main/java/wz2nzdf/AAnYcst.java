package wz2nzdf;

import java.util.Iterator;
import kotlin.collections.AbstractSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ltl6b3m.W7Cnq5;
import wcdvx3jy.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends AbstractSet implements W7Cnq5 {
    public static final AAnYcst fdmP9GD;
    public final LNd998w gmzPK;
    public final Object njNibPNp;
    public final Object vo5p9AUA;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a() {
            return AAnYcst.fdmP9GD;
        }

        public MY3jR() {
        }
    }

    static {
        bb5cu.RFQ3AA8 rfq3aa8 = bb5cu.RFQ3AA8.eszJ2B0a;
        fdmP9GD = new AAnYcst(rfq3aa8, rfq3aa8, LNd998w.gmzPK.eszJ2B0a());
    }

    public AAnYcst(Object obj, Object obj2, LNd998w lNd998w) {
        this.njNibPNp = obj;
        this.vo5p9AUA = obj2;
        this.gmzPK = lNd998w;
    }

    @Override // java.util.Collection, java.util.Set, ltl6b3m.W7Cnq5
    public W7Cnq5 add(Object obj) {
        if (this.gmzPK.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new AAnYcst(obj, obj, this.gmzPK.uTIfLNK0(obj, new wz2nzdf.MY3jR()));
        }
        Object obj2 = this.vo5p9AUA;
        Object obj3 = this.gmzPK.get(obj2);
        Intrinsics.checkNotNull(obj3);
        return new AAnYcst(this.njNibPNp, obj, this.gmzPK.uTIfLNK0(obj2, ((wz2nzdf.MY3jR) obj3).ivfTYNl(obj)).uTIfLNK0(obj, new wz2nzdf.MY3jR(obj2)));
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.gmzPK.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public int get_size() {
        return this.gmzPK.size();
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new RFQ3AA8(this.njNibPNp, this.gmzPK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set, ltl6b3m.W7Cnq5
    public W7Cnq5 remove(Object obj) {
        wz2nzdf.MY3jR mY3jR = (wz2nzdf.MY3jR) this.gmzPK.get(obj);
        if (mY3jR == null) {
            return this;
        }
        LNd998w lNd998wUYRSwDm = this.gmzPK.uYRSwDm(obj);
        if (mY3jR.aXYSYCVY()) {
            V v10 = lNd998wUYRSwDm.get(mY3jR.zDWsfFRp());
            Intrinsics.checkNotNull(v10);
            lNd998wUYRSwDm = lNd998wUYRSwDm.uTIfLNK0(mY3jR.zDWsfFRp(), ((wz2nzdf.MY3jR) v10).ivfTYNl(mY3jR.eLbhX59K()));
        }
        if (mY3jR.eszJ2B0a()) {
            V v11 = lNd998wUYRSwDm.get(mY3jR.eLbhX59K());
            Intrinsics.checkNotNull(v11);
            lNd998wUYRSwDm = lNd998wUYRSwDm.uTIfLNK0(mY3jR.eLbhX59K(), ((wz2nzdf.MY3jR) v11).osx7Pl0E(mY3jR.zDWsfFRp()));
        }
        return new AAnYcst(!mY3jR.aXYSYCVY() ? mY3jR.eLbhX59K() : this.njNibPNp, !mY3jR.eszJ2B0a() ? mY3jR.zDWsfFRp() : this.vo5p9AUA, lNd998wUYRSwDm);
    }
}
