package wcdvx3jy;

import java.util.Map;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends AAnYcst implements Map.Entry, KMutableMap.Entry {
    public final HicDZW gmzPK;
    public Object zYD7SXW6;

    public RFQ3AA8(HicDZW hicDZW, Object obj, Object obj2) {
        super(obj, obj2);
        this.gmzPK = hicDZW;
        this.zYD7SXW6 = obj2;
    }

    public void eszJ2B0a(Object obj) {
        this.zYD7SXW6 = obj;
    }

    @Override // wcdvx3jy.AAnYcst, java.util.Map.Entry
    public Object getValue() {
        return this.zYD7SXW6;
    }

    @Override // wcdvx3jy.AAnYcst, java.util.Map.Entry
    public Object setValue(Object obj) {
        Object value = getValue();
        eszJ2B0a(obj);
        this.gmzPK.eLbhX59K(getKey(), obj);
        return value;
    }
}
