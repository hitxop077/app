package wcdvx3jy;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractMutableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b extends AbstractMutableMap implements ltl6b3m.XbU7b.MY3jR {
    public int fdmP9GD;
    public AXWzg4r gmzPK;
    public LNd998w njNibPNp;
    public bb5cu.N1vNRFSd vo5p9AUA = new bb5cu.N1vNRFSd();
    public int xINpNt2d;
    public Object zYD7SXW6;

    public XbU7b(LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
        this.gmzPK = this.njNibPNp.qLLw0g();
        this.fdmP9GD = this.njNibPNp.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        AXWzg4r aXWzg4rEszJ2B0a = AXWzg4r.ivfTYNl.eszJ2B0a();
        Intrinsics.checkNotNull(aXWzg4rEszJ2B0a, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.gmzPK = aXWzg4rEszJ2B0a;
        q1ORKN(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.gmzPK.qLLw0g(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    public final AXWzg4r dUI84() {
        return this.gmzPK;
    }

    @Override // ltl6b3m.XbU7b.MY3jR
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public LNd998w build() {
        LNd998w lNd998w;
        if (this.gmzPK == this.njNibPNp.qLLw0g()) {
            lNd998w = this.njNibPNp;
        } else {
            this.vo5p9AUA = new bb5cu.N1vNRFSd();
            lNd998w = new LNd998w(this.gmzPK, size());
        }
        this.njNibPNp = lNd998w;
        return lNd998w;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.gmzPK.yxejkub(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Set getEntries() {
        return new GU39Hcg(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Set getKeys() {
        return new JQAVH(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public int getSize() {
        return this.fdmP9GD;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Collection getValues() {
        return new Bv3FS(this);
    }

    public final bb5cu.N1vNRFSd oZ7qYn() {
        return this.vo5p9AUA;
    }

    public final int osx7Pl0E() {
        return this.xINpNt2d;
    }

    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.zYD7SXW6 = null;
        this.gmzPK = this.gmzPK.jdF33N(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.zYD7SXW6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        LNd998w lNd998wBuild = map instanceof LNd998w ? (LNd998w) map : null;
        if (lNd998wBuild == null) {
            XbU7b xbU7b = map instanceof XbU7b ? (XbU7b) map : null;
            lNd998wBuild = xbU7b != null ? xbU7b.build() : null;
        }
        if (lNd998wBuild == null) {
            super.putAll(map);
            return;
        }
        bb5cu.AAnYcst aAnYcst = new bb5cu.AAnYcst(0, 1, null);
        int size = size();
        AXWzg4r aXWzg4r = this.gmzPK;
        AXWzg4r aXWzg4rQLLw0g = lNd998wBuild.qLLw0g();
        Intrinsics.checkNotNull(aXWzg4rQLLw0g, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.gmzPK = aXWzg4r.gA0EO(aXWzg4rQLLw0g, 0, aAnYcst, this);
        int size2 = (lNd998wBuild.size() + size) - aAnYcst.eszJ2B0a();
        if (size != size2) {
            q1ORKN(size2);
        }
    }

    public void q1ORKN(int i10) {
        this.fdmP9GD = i10;
        this.xINpNt2d++;
    }

    public final void qLLw0g(bb5cu.N1vNRFSd n1vNRFSd) {
        this.vo5p9AUA = n1vNRFSd;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.zYD7SXW6 = null;
        AXWzg4r aXWzg4rZ3luKc = this.gmzPK.z3luKc(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (aXWzg4rZ3luKc == null) {
            aXWzg4rZ3luKc = AXWzg4r.ivfTYNl.eszJ2B0a();
            Intrinsics.checkNotNull(aXWzg4rZ3luKc, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.gmzPK = aXWzg4rZ3luKc;
        return this.zYD7SXW6;
    }

    public final void rjljd6i(int i10) {
        this.xINpNt2d = i10;
    }

    public final void zPJpxWz(Object obj) {
        this.zYD7SXW6 = obj;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        AXWzg4r aXWzg4rEgsKh = this.gmzPK.egsKh(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (aXWzg4rEgsKh == null) {
            aXWzg4rEgsKh = AXWzg4r.ivfTYNl.eszJ2B0a();
            Intrinsics.checkNotNull(aXWzg4rEgsKh, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.gmzPK = aXWzg4rEgsKh;
        return size != size();
    }
}
