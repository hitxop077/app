package spfdptq;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static final MY3jR uTIfLNK0 = new MY3jR(null);
    public static final Map uYRSwDm = MapsKt.hashMapOf(TuplesKt.to("embedding.weight", "embed.weight"), TuplesKt.to("dense1.weight", "fc1.weight"), TuplesKt.to("dense2.weight", "fc2.weight"), TuplesKt.to("dense3.weight", "fc3.weight"), TuplesKt.to("dense1.bias", "fc1.bias"), TuplesKt.to("dense2.bias", "fc2.bias"), TuplesKt.to("dense3.bias", "fc3.bias"));
    public final spfdptq.MY3jR aXYSYCVY;
    public final spfdptq.MY3jR dUI84;
    public final spfdptq.MY3jR eLbhX59K;
    public final spfdptq.MY3jR eszJ2B0a;
    public final spfdptq.MY3jR ivfTYNl;
    public final spfdptq.MY3jR oZ7qYn;
    public final spfdptq.MY3jR osx7Pl0E;
    public final Map q1ORKN;
    public final spfdptq.MY3jR qLLw0g;
    public final spfdptq.MY3jR rjljd6i;
    public final spfdptq.MY3jR zDWsfFRp;
    public final spfdptq.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map aXYSYCVY(File file) {
            Map mapELbhX59K = JQAVH.eLbhX59K(file);
            if (mapELbhX59K == null) {
                return null;
            }
            HashMap map = new HashMap();
            Map mapEszJ2B0a = AAnYcst.eszJ2B0a();
            for (Map.Entry entry : mapELbhX59K.entrySet()) {
                String str = (String) entry.getKey();
                if (mapEszJ2B0a.containsKey(entry.getKey()) && (str = (String) mapEszJ2B0a.get(entry.getKey())) == null) {
                    return null;
                }
                map.put(str, entry.getValue());
            }
            return map;
        }

        public final AAnYcst eszJ2B0a(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            Map mapAXYSYCVY = aXYSYCVY(file);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (mapAXYSYCVY == null) {
                return null;
            }
            try {
                return new AAnYcst(mapAXYSYCVY, defaultConstructorMarker);
            } catch (Exception unused) {
                return null;
            }
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ AAnYcst(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public static final /* synthetic */ Map eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return null;
        }
        try {
            return uYRSwDm;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
            return null;
        }
    }

    public final spfdptq.MY3jR aXYSYCVY(spfdptq.MY3jR dense, String[] texts, String task) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(dense, "dense");
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(task, "task");
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            spfdptq.MY3jR mY3jRELbhX59K = HicDZW.eLbhX59K(HicDZW.ivfTYNl(texts, 128, this.eszJ2B0a), this.aXYSYCVY);
            HicDZW.eszJ2B0a(mY3jRELbhX59K, this.ivfTYNl);
            HicDZW.rjljd6i(mY3jRELbhX59K);
            spfdptq.MY3jR mY3jRELbhX59K2 = HicDZW.eLbhX59K(mY3jRELbhX59K, this.eLbhX59K);
            HicDZW.eszJ2B0a(mY3jRELbhX59K2, this.osx7Pl0E);
            HicDZW.rjljd6i(mY3jRELbhX59K2);
            spfdptq.MY3jR mY3jRDUI84 = HicDZW.dUI84(mY3jRELbhX59K2, 2);
            spfdptq.MY3jR mY3jRELbhX59K3 = HicDZW.eLbhX59K(mY3jRDUI84, this.zDWsfFRp);
            HicDZW.eszJ2B0a(mY3jRELbhX59K3, this.dUI84);
            HicDZW.rjljd6i(mY3jRELbhX59K3);
            spfdptq.MY3jR mY3jRDUI85 = HicDZW.dUI84(mY3jRELbhX59K, mY3jRELbhX59K.aXYSYCVY(1));
            spfdptq.MY3jR mY3jRDUI86 = HicDZW.dUI84(mY3jRDUI84, mY3jRDUI84.aXYSYCVY(1));
            spfdptq.MY3jR mY3jRDUI87 = HicDZW.dUI84(mY3jRELbhX59K3, mY3jRELbhX59K3.aXYSYCVY(1));
            HicDZW.osx7Pl0E(mY3jRDUI85, 1);
            HicDZW.osx7Pl0E(mY3jRDUI86, 1);
            HicDZW.osx7Pl0E(mY3jRDUI87, 1);
            spfdptq.MY3jR mY3jRZDWsfFRp = HicDZW.zDWsfFRp(HicDZW.aXYSYCVY(new spfdptq.MY3jR[]{mY3jRDUI85, mY3jRDUI86, mY3jRDUI87, dense}), this.oZ7qYn, this.zPJpxWz);
            HicDZW.rjljd6i(mY3jRZDWsfFRp);
            spfdptq.MY3jR mY3jRZDWsfFRp2 = HicDZW.zDWsfFRp(mY3jRZDWsfFRp, this.rjljd6i, this.qLLw0g);
            HicDZW.rjljd6i(mY3jRZDWsfFRp2);
            spfdptq.MY3jR mY3jR = (spfdptq.MY3jR) this.q1ORKN.get(Intrinsics.stringPlus(task, ".weight"));
            spfdptq.MY3jR mY3jR2 = (spfdptq.MY3jR) this.q1ORKN.get(Intrinsics.stringPlus(task, ".bias"));
            if (mY3jR != null && mY3jR2 != null) {
                spfdptq.MY3jR mY3jRZDWsfFRp3 = HicDZW.zDWsfFRp(mY3jRZDWsfFRp2, mY3jR, mY3jR2);
                HicDZW.zPJpxWz(mY3jRZDWsfFRp3);
                return mY3jRZDWsfFRp3;
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public AAnYcst(Map map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.eszJ2B0a = (spfdptq.MY3jR) obj;
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.aXYSYCVY = HicDZW.q1ORKN((spfdptq.MY3jR) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.eLbhX59K = HicDZW.q1ORKN((spfdptq.MY3jR) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.zDWsfFRp = HicDZW.q1ORKN((spfdptq.MY3jR) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.ivfTYNl = (spfdptq.MY3jR) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.osx7Pl0E = (spfdptq.MY3jR) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.dUI84 = (spfdptq.MY3jR) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.oZ7qYn = HicDZW.qLLw0g((spfdptq.MY3jR) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.rjljd6i = HicDZW.qLLw0g((spfdptq.MY3jR) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.zPJpxWz = (spfdptq.MY3jR) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.qLLw0g = (spfdptq.MY3jR) obj11;
        this.q1ORKN = new HashMap();
        for (String str : SetsKt.setOf((Object[]) new String[]{XbU7b.MY3jR.MTML_INTEGRITY_DETECT.toKey(), XbU7b.MY3jR.MTML_APP_EVENT_PREDICTION.toKey()})) {
            String strStringPlus = Intrinsics.stringPlus(str, ".weight");
            String strStringPlus2 = Intrinsics.stringPlus(str, ".bias");
            spfdptq.MY3jR mY3jR = (spfdptq.MY3jR) map.get(strStringPlus);
            spfdptq.MY3jR mY3jR2 = (spfdptq.MY3jR) map.get(strStringPlus2);
            if (mY3jR != null) {
                this.q1ORKN.put(strStringPlus, HicDZW.qLLw0g(mY3jR));
            }
            if (mY3jR2 != null) {
                this.q1ORKN.put(strStringPlus2, mY3jR2);
            }
        }
    }
}
