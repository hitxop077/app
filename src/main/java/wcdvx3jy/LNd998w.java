package wcdvx3jy;

import java.util.Set;
import kotlin.collections.AbstractMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w extends AbstractMap implements ltl6b3m.XbU7b {
    public final AXWzg4r njNibPNp;
    public final int vo5p9AUA;
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = 8;
    public static final LNd998w xINpNt2d = new LNd998w(AXWzg4r.ivfTYNl.eszJ2B0a(), 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w eszJ2B0a() {
            LNd998w lNd998w = LNd998w.xINpNt2d;
            Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
            return lNd998w;
        }

        public MY3jR() {
        }
    }

    public LNd998w(AXWzg4r aXWzg4r, int i10) {
        this.njNibPNp = aXWzg4r;
        this.vo5p9AUA = i10;
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.njNibPNp.qLLw0g(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.njNibPNp.yxejkub(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // kotlin.collections.AbstractMap
    public final Set getEntries() {
        return rjljd6i();
    }

    @Override // kotlin.collections.AbstractMap
    public int getSize() {
        return this.vo5p9AUA;
    }

    @Override // ltl6b3m.XbU7b
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public XbU7b builder() {
        return new XbU7b(this);
    }

    @Override // kotlin.collections.AbstractMap
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public ltl6b3m.AAnYcst getValues() {
        return new NUIvmoc(this);
    }

    public final AXWzg4r qLLw0g() {
        return this.njNibPNp;
    }

    public final ltl6b3m.LNd998w rjljd6i() {
        return new SFMiYa(this);
    }

    public LNd998w uTIfLNK0(Object obj, Object obj2) {
        AXWzg4r.AAnYcst aAnYcstFIz14cTt = this.njNibPNp.fIz14cTt(obj != null ? obj.hashCode() : 0, obj, obj2, 0);
        return aAnYcstFIz14cTt == null ? this : new LNd998w(aAnYcstFIz14cTt.eszJ2B0a(), size() + aAnYcstFIz14cTt.aXYSYCVY());
    }

    public LNd998w uYRSwDm(Object obj) {
        AXWzg4r aXWzg4rSVizei = this.njNibPNp.sVizei(obj != null ? obj.hashCode() : 0, obj, 0);
        if (this.njNibPNp == aXWzg4rSVizei) {
            return this;
        }
        return aXWzg4rSVizei == null ? gmzPK.eszJ2B0a() : new LNd998w(aXWzg4rSVizei, size() - 1);
    }

    @Override // kotlin.collections.AbstractMap
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public ltl6b3m.LNd998w getKeys() {
        return new VI3TfJlk(this);
    }
}
