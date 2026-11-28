package androidx.datastore.preferences.core;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends XbU7b {
    public final AAnYcst aXYSYCVY;
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(Map.Entry<XbU7b.MY3jR, Object> entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object value = entry.getValue();
            return "  " + entry.getKey().eszJ2B0a() + " = " + (value instanceof byte[] ? ArraysKt.joinToString$default((byte[]) value, (CharSequence) ", ", (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (Function1) null, 56, (Object) null) : String.valueOf(entry.getValue()));
        }
    }

    public /* synthetic */ RFQ3AA8(Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map, (i10 & 2) != 0 ? true : z10);
    }

    @Override // androidx.datastore.preferences.core.XbU7b
    public Object aXYSYCVY(XbU7b.MY3jR key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.eszJ2B0a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    public final void dUI84() {
        this.aXYSYCVY.aXYSYCVY(true);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    public boolean equals(Object obj) {
        boolean zAreEqual;
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        Map map = rfq3aa8.eszJ2B0a;
        if (map == this.eszJ2B0a) {
            return true;
        }
        if (map.size() != this.eszJ2B0a.size()) {
            return false;
        }
        Map map2 = rfq3aa8.eszJ2B0a;
        if (map2.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object obj2 = this.eszJ2B0a.get(entry.getKey());
            if (obj2 != null) {
                Object value = entry.getValue();
                if (!(value instanceof byte[])) {
                    zAreEqual = Intrinsics.areEqual(value, obj2);
                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                    zAreEqual = true;
                } else {
                    zAreEqual = false;
                }
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.core.XbU7b
    public Map eszJ2B0a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.eszJ2B0a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                pair = new Pair(key, bArrCopyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return androidx.datastore.preferences.core.MY3jR.aXYSYCVY(linkedHashMap);
    }

    public int hashCode() {
        Iterator it2 = this.eszJ2B0a.entrySet().iterator();
        int iHashCode = 0;
        while (it2.hasNext()) {
            Object value = ((Map.Entry) it2.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final void ivfTYNl() {
        if (this.aXYSYCVY.eszJ2B0a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void oZ7qYn(XbU7b.AAnYcst... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        ivfTYNl();
        if (pairs.length <= 0) {
            return;
        }
        XbU7b.AAnYcst aAnYcst = pairs[0];
        throw null;
    }

    public final void osx7Pl0E() {
        ivfTYNl();
        this.eszJ2B0a.clear();
    }

    public final void qLLw0g(XbU7b.MY3jR key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        ivfTYNl();
        if (obj == null) {
            rjljd6i(key);
            return;
        }
        if (obj instanceof Set) {
            this.eszJ2B0a.put(key, androidx.datastore.preferences.core.MY3jR.eszJ2B0a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.eszJ2B0a.put(key, obj);
            return;
        }
        Map map = this.eszJ2B0a;
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        map.put(key, bArrCopyOf);
    }

    public final Object rjljd6i(XbU7b.MY3jR key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ivfTYNl();
        return this.eszJ2B0a.remove(key);
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.eszJ2B0a.entrySet(), ",\n", "{\n", "\n}", 0, null, MY3jR.INSTANCE, 24, null);
    }

    public final void zPJpxWz(XbU7b.MY3jR key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        qLLw0g(key, obj);
    }

    public RFQ3AA8(Map preferencesMap, boolean z10) {
        Intrinsics.checkNotNullParameter(preferencesMap, "preferencesMap");
        this.eszJ2B0a = preferencesMap;
        this.aXYSYCVY = new AAnYcst(z10);
    }
}
