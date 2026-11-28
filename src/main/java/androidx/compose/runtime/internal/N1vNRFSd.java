package androidx.compose.runtime.internal;

import androidx.compose.runtime.ANa7XE;
import androidx.compose.runtime.IMpOqqn;
import androidx.compose.runtime.JmDWKvbs;
import androidx.compose.runtime.XR9Xco;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wcdvx3jy.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends wcdvx3jy.LNd998w implements ANa7XE {
    public static final AAnYcst fdmP9GD = new AAnYcst(null);
    public static final N1vNRFSd vskcqLTQ;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a() {
            return N1vNRFSd.vskcqLTQ;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends wcdvx3jy.XbU7b implements ANa7XE.MY3jR {
        public N1vNRFSd vskcqLTQ;

        public MY3jR(N1vNRFSd n1vNRFSd) {
            super(n1vNRFSd);
            this.vskcqLTQ = n1vNRFSd;
        }

        @Override // wcdvx3jy.XbU7b, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof XR9Xco) {
                return uYRSwDm((XR9Xco) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof JmDWKvbs) {
                return yxejkub((JmDWKvbs) obj);
            }
            return false;
        }

        @Override // wcdvx3jy.XbU7b, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof XR9Xco) {
                return rJCQt16((XR9Xco) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof XR9Xco) ? obj2 : jAM6dcNA((XR9Xco) obj, (JmDWKvbs) obj2);
        }

        public /* bridge */ JmDWKvbs jAM6dcNA(XR9Xco xR9Xco, JmDWKvbs jmDWKvbs) {
            return (JmDWKvbs) super.getOrDefault(xR9Xco, jmDWKvbs);
        }

        public /* bridge */ JmDWKvbs rJCQt16(XR9Xco xR9Xco) {
            return (JmDWKvbs) super.get(xR9Xco);
        }

        @Override // wcdvx3jy.XbU7b, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof XR9Xco) {
                return rtsRj((XR9Xco) obj);
            }
            return null;
        }

        public /* bridge */ JmDWKvbs rtsRj(XR9Xco xR9Xco) {
            return (JmDWKvbs) super.remove(xR9Xco);
        }

        @Override // wcdvx3jy.XbU7b
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd build() {
            N1vNRFSd n1vNRFSd;
            if (dUI84() == this.vskcqLTQ.qLLw0g()) {
                n1vNRFSd = this.vskcqLTQ;
            } else {
                qLLw0g(new bb5cu.N1vNRFSd());
                n1vNRFSd = new N1vNRFSd(dUI84(), size());
            }
            this.vskcqLTQ = n1vNRFSd;
            return n1vNRFSd;
        }

        public /* bridge */ boolean uYRSwDm(XR9Xco xR9Xco) {
            return super.containsKey(xR9Xco);
        }

        public /* bridge */ boolean yxejkub(JmDWKvbs jmDWKvbs) {
            return super.containsValue(jmDWKvbs);
        }
    }

    static {
        AXWzg4r aXWzg4rEszJ2B0a = AXWzg4r.ivfTYNl.eszJ2B0a();
        Intrinsics.checkNotNull(aXWzg4rEszJ2B0a, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        vskcqLTQ = new N1vNRFSd(aXWzg4rEszJ2B0a, 0);
    }

    public N1vNRFSd(AXWzg4r aXWzg4r, int i10) {
        super(aXWzg4r, i10);
    }

    @Override // wcdvx3jy.LNd998w, kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof XR9Xco) {
            return jAM6dcNA((XR9Xco) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof JmDWKvbs) {
            return rtsRj((JmDWKvbs) obj);
        }
        return false;
    }

    @Override // androidx.compose.runtime.RkdvoZ
    public Object eszJ2B0a(XR9Xco xR9Xco) {
        return IMpOqqn.aXYSYCVY(this, xR9Xco);
    }

    @Override // wcdvx3jy.LNd998w, kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof XR9Xco) {
            return oyaOvpOs((XR9Xco) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof XR9Xco) ? obj2 : n84TFkA9((XR9Xco) obj, (JmDWKvbs) obj2);
    }

    public /* bridge */ boolean jAM6dcNA(XR9Xco xR9Xco) {
        return super.containsKey(xR9Xco);
    }

    public /* bridge */ JmDWKvbs n84TFkA9(XR9Xco xR9Xco, JmDWKvbs jmDWKvbs) {
        return (JmDWKvbs) super.getOrDefault(xR9Xco, jmDWKvbs);
    }

    public /* bridge */ JmDWKvbs oyaOvpOs(XR9Xco xR9Xco) {
        return (JmDWKvbs) super.get(xR9Xco);
    }

    @Override // wcdvx3jy.LNd998w
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public MY3jR builder() {
        return new MY3jR(this);
    }

    public /* bridge */ boolean rtsRj(JmDWKvbs jmDWKvbs) {
        return super.containsValue(jmDWKvbs);
    }

    @Override // androidx.compose.runtime.ANa7XE
    public ANa7XE zDWsfFRp(XR9Xco xR9Xco, JmDWKvbs jmDWKvbs) {
        AXWzg4r.AAnYcst aAnYcstFIz14cTt = qLLw0g().fIz14cTt(xR9Xco.hashCode(), xR9Xco, jmDWKvbs, 0);
        return aAnYcstFIz14cTt == null ? this : new N1vNRFSd(aAnYcstFIz14cTt.eszJ2B0a(), size() + aAnYcstFIz14cTt.aXYSYCVY());
    }
}
