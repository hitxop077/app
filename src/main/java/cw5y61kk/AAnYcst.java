package cw5y61kk;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.ItX6BnZf;
import p4g65ppv.LNd998w;
import sw8h7mi.Lx1jI;
import sw8h7mi.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final Map aXYSYCVY;
    public final Map eLbhX59K;
    public final Map eszJ2B0a;
    public final W7Cnq5.AAnYcst ivfTYNl;
    public final Map zDWsfFRp;

    public AAnYcst(Map initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.eszJ2B0a = MapsKt.toMutableMap(initialState);
        this.aXYSYCVY = new LinkedHashMap();
        this.eLbhX59K = new LinkedHashMap();
        this.zDWsfFRp = new LinkedHashMap();
        this.ivfTYNl = new W7Cnq5.AAnYcst() { // from class: cw5y61kk.MY3jR
            @Override // sw8h7mi.W7Cnq5.AAnYcst
            public final Bundle eszJ2B0a() {
                return AAnYcst.ivfTYNl(this.eszJ2B0a);
            }
        };
    }

    public static final Bundle ivfTYNl(AAnYcst aAnYcst) {
        Pair[] pairArr;
        for (Map.Entry entry : MapsKt.toMap(aAnYcst.zDWsfFRp).entrySet()) {
            aAnYcst.osx7Pl0E((String) entry.getKey(), ((ItX6BnZf) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : MapsKt.toMap(aAnYcst.aXYSYCVY).entrySet()) {
            aAnYcst.osx7Pl0E((String) entry2.getKey(), ((W7Cnq5.AAnYcst) entry2.getValue()).eszJ2B0a());
        }
        Map map = aAnYcst.eszJ2B0a;
        if (map.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry3 : map.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry3.getKey(), entry3.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleAXYSYCVY = LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        return bundleAXYSYCVY;
    }

    public final Object aXYSYCVY(String key) {
        Object value;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            ItX6BnZf itX6BnZf = (ItX6BnZf) this.zDWsfFRp.get(key);
            if (itX6BnZf != null && (value = itX6BnZf.getValue()) != null) {
                return value;
            }
            return this.eszJ2B0a.get(key);
        } catch (ClassCastException unused) {
            zDWsfFRp(key);
            return null;
        }
    }

    public final W7Cnq5.AAnYcst eLbhX59K() {
        return this.ivfTYNl;
    }

    public final void osx7Pl0E(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eszJ2B0a.put(key, obj);
        ItX6BnZf itX6BnZf = (ItX6BnZf) this.eLbhX59K.get(key);
        if (itX6BnZf != null) {
            itX6BnZf.setValue(obj);
        }
        ItX6BnZf itX6BnZf2 = (ItX6BnZf) this.zDWsfFRp.get(key);
        if (itX6BnZf2 != null) {
            itX6BnZf2.setValue(obj);
        }
    }

    public final Object zDWsfFRp(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objRemove = this.eszJ2B0a.remove(key);
        this.eLbhX59K.remove(key);
        this.zDWsfFRp.remove(key);
        return objRemove;
    }

    public /* synthetic */ AAnYcst(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? MapsKt.emptyMap() : map);
    }
}
