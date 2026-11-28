package Cb;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class KpPYc30 implements Ab.XbU7b, Bv3FS {
    public final GMtmhHQ aXYSYCVY;
    public List dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final String[] ivfTYNl;
    public final boolean[] oZ7qYn;
    public final List[] osx7Pl0E;
    public final Lazy q1ORKN;
    public final Lazy qLLw0g;
    public Map rjljd6i;
    public int zDWsfFRp;
    public final Lazy zPJpxWz;

    public KpPYc30(String serialName, GMtmhHQ gMtmhHQ, int i10) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.eszJ2B0a = serialName;
        this.aXYSYCVY = gMtmhHQ;
        this.eLbhX59K = i10;
        this.zDWsfFRp = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.ivfTYNl = strArr;
        int i12 = this.eLbhX59K;
        this.osx7Pl0E = new List[i12];
        this.oZ7qYn = new boolean[i12];
        this.rjljd6i = MapsKt.emptyMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.zPJpxWz = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: Cb.CuakH3s9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return KpPYc30.rJCQt16(this.njNibPNp);
            }
        });
        this.qLLw0g = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: Cb.IJQvNt
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return KpPYc30.sMxPLer(this.njNibPNp);
            }
        });
        this.q1ORKN = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: Cb.D4KLUvX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(KpPYc30.uTIfLNK0(this.njNibPNp));
            }
        });
    }

    private final int oyaOvpOs() {
        return ((Number) this.q1ORKN.getValue()).intValue();
    }

    public static final p739yb.AAnYcst[] rJCQt16(KpPYc30 kpPYc30) {
        p739yb.AAnYcst[] aAnYcstArrChildSerializers;
        GMtmhHQ gMtmhHQ = kpPYc30.aXYSYCVY;
        return (gMtmhHQ == null || (aAnYcstArrChildSerializers = gMtmhHQ.childSerializers()) == null) ? VaiTyLF.eszJ2B0a : aAnYcstArrChildSerializers;
    }

    public static final Ab.XbU7b[] sMxPLer(KpPYc30 kpPYc30) {
        ArrayList arrayList;
        p739yb.AAnYcst[] aAnYcstArrTypeParametersSerializers;
        GMtmhHQ gMtmhHQ = kpPYc30.aXYSYCVY;
        if (gMtmhHQ == null || (aAnYcstArrTypeParametersSerializers = gMtmhHQ.typeParametersSerializers()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(aAnYcstArrTypeParametersSerializers.length);
            for (p739yb.AAnYcst aAnYcst : aAnYcstArrTypeParametersSerializers) {
                arrayList.add(aAnYcst.getDescriptor());
            }
        }
        return TPlO3.aXYSYCVY(arrayList);
    }

    public static final int uTIfLNK0(KpPYc30 kpPYc30) {
        return PNhZ1c.aXYSYCVY(kpPYc30, kpPYc30.rtsRj());
    }

    public static /* synthetic */ void yxejkub(KpPYc30 kpPYc30, String str, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        kpPYc30.uYRSwDm(str, z10);
    }

    public final void bsO5Vo(Annotation a10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        if (this.dUI84 == null) {
            this.dUI84 = new ArrayList(1);
        }
        List list = this.dUI84;
        Intrinsics.checkNotNull(list);
        list.add(a10);
    }

    @Override // Ab.XbU7b
    public List dUI84(int i10) {
        List list = this.osx7Pl0E[i10];
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // Ab.XbU7b
    public int eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) this.rjljd6i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KpPYc30)) {
            return false;
        }
        Ab.XbU7b xbU7b = (Ab.XbU7b) obj;
        if (!Intrinsics.areEqual(oZ7qYn(), xbU7b.oZ7qYn()) || !Arrays.equals(rtsRj(), ((KpPYc30) obj).rtsRj()) || ivfTYNl() != xbU7b.ivfTYNl()) {
            return false;
        }
        int iIvfTYNl = ivfTYNl();
        for (int i10 = 0; i10 < iIvfTYNl; i10++) {
            if (!Intrinsics.areEqual(zDWsfFRp(i10).oZ7qYn(), xbU7b.zDWsfFRp(i10).oZ7qYn()) || !Intrinsics.areEqual(zDWsfFRp(i10).getKind(), xbU7b.zDWsfFRp(i10).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // Cb.Bv3FS
    public Set eszJ2B0a() {
        return this.rjljd6i.keySet();
    }

    @Override // Ab.XbU7b
    public List getAnnotations() {
        List list = this.dUI84;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // Ab.XbU7b
    public Ab.VVpVRy getKind() {
        return Ab.SFMiYa.MY3jR.eszJ2B0a;
    }

    public int hashCode() {
        return oyaOvpOs();
    }

    @Override // Ab.XbU7b
    public final int ivfTYNl() {
        return this.eLbhX59K;
    }

    public final p739yb.AAnYcst[] jAM6dcNA() {
        return (p739yb.AAnYcst[]) this.zPJpxWz.getValue();
    }

    public final Map mTWLV() {
        HashMap map = new HashMap();
        int length = this.ivfTYNl.length;
        for (int i10 = 0; i10 < length; i10++) {
            map.put(this.ivfTYNl[i10], Integer.valueOf(i10));
        }
        return map;
    }

    public final void n84TFkA9(Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        List arrayList = this.osx7Pl0E[this.zDWsfFRp];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.osx7Pl0E[this.zDWsfFRp] = arrayList;
        }
        arrayList.add(annotation);
    }

    @Override // Ab.XbU7b
    public String oZ7qYn() {
        return this.eszJ2B0a;
    }

    @Override // Ab.XbU7b
    public String osx7Pl0E(int i10) {
        return this.ivfTYNl[i10];
    }

    @Override // Ab.XbU7b
    public boolean rjljd6i(int i10) {
        return this.oZ7qYn[i10];
    }

    public final Ab.XbU7b[] rtsRj() {
        return (Ab.XbU7b[]) this.qLLw0g.getValue();
    }

    public String toString() {
        return PNhZ1c.eLbhX59K(this);
    }

    public final void uYRSwDm(String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        String[] strArr = this.ivfTYNl;
        int i10 = this.zDWsfFRp + 1;
        this.zDWsfFRp = i10;
        strArr[i10] = name;
        this.oZ7qYn[i10] = z10;
        this.osx7Pl0E[i10] = null;
        if (i10 == this.eLbhX59K - 1) {
            this.rjljd6i = mTWLV();
        }
    }

    @Override // Ab.XbU7b
    public Ab.XbU7b zDWsfFRp(int i10) {
        return jAM6dcNA()[i10].getDescriptor();
    }

    public /* synthetic */ KpPYc30(String str, GMtmhHQ gMtmhHQ, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : gMtmhHQ, i10);
    }
}
