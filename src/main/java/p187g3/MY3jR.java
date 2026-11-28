package p187g3;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements Map, KMutableMap {
    public final Map njNibPNp;
    public final ItX6BnZf vo5p9AUA;

    public MY3jR(Map mutableMap) {
        Intrinsics.checkNotNullParameter(mutableMap, "mutableMap");
        this.njNibPNp = mutableMap;
        this.vo5p9AUA = FsJiNjAN.eszJ2B0a(MapsKt.toMap(mutableMap));
    }

    @Override // java.util.Map
    public void clear() {
        this.njNibPNp.clear();
        rjljd6i();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.njNibPNp.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.njNibPNp.containsValue(obj);
    }

    public int dUI84() {
        return this.njNibPNp.size();
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return eszJ2B0a();
    }

    public Set eszJ2B0a() {
        return this.njNibPNp.entrySet();
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.njNibPNp.get(obj);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.njNibPNp.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return osx7Pl0E();
    }

    public Collection oZ7qYn() {
        return this.njNibPNp.values();
    }

    public Set osx7Pl0E() {
        return this.njNibPNp.keySet();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        Object objPut = this.njNibPNp.put(obj, obj2);
        rjljd6i();
        return objPut;
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.njNibPNp.putAll(from);
        rjljd6i();
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        Object objRemove = this.njNibPNp.remove(obj);
        rjljd6i();
        return objRemove;
    }

    public final void rjljd6i() {
        this.vo5p9AUA.setValue(MapsKt.toMap(this.njNibPNp));
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return dUI84();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return oZ7qYn();
    }
}
