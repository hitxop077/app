package p708x9;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 extends LinkedHashMap {
    private final Map<Integer, Object> indexToKey = new LinkedHashMap();
    private final Map<Object, Integer> keyToIndex = new LinkedHashMap();
    private int index = 0;

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
        this.index = 0;
        this.indexToKey.clear();
        this.keyToIndex.clear();
    }

    public int getIndexOfKey(Object obj) {
        return this.keyToIndex.get(obj).intValue();
    }

    public Object getValueAtIndex(int i10) {
        return get(this.indexToKey.get(Integer.valueOf(i10)));
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.indexToKey.put(Integer.valueOf(this.index), obj);
        this.keyToIndex.put(obj, Integer.valueOf(this.index));
        this.index++;
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        throw new UnsupportedOperationException("IndexedLinkedHashMap is put/clear only");
    }
}
