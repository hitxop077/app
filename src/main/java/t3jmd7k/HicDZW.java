package t3jmd7k;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements Iterable {
    public final Object njNibPNp = new Object();
    public final Map vo5p9AUA = new HashMap();
    public Set gmzPK = Collections.EMPTY_SET;
    public List zYD7SXW6 = Collections.EMPTY_LIST;

    public void aXYSYCVY(Object obj) {
        synchronized (this.njNibPNp) {
            try {
                ArrayList arrayList = new ArrayList(this.zYD7SXW6);
                arrayList.add(obj);
                this.zYD7SXW6 = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.vo5p9AUA.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.gmzPK);
                    hashSet.add(obj);
                    this.gmzPK = Collections.unmodifiableSet(hashSet);
                }
                this.vo5p9AUA.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int count(Object obj) {
        int iIntValue;
        synchronized (this.njNibPNp) {
            try {
                iIntValue = this.vo5p9AUA.containsKey(obj) ? ((Integer) this.vo5p9AUA.get(obj)).intValue() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iIntValue;
    }

    public void eLbhX59K(Object obj) {
        synchronized (this.njNibPNp) {
            try {
                Integer num = (Integer) this.vo5p9AUA.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.zYD7SXW6);
                arrayList.remove(obj);
                this.zYD7SXW6 = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.vo5p9AUA.remove(obj);
                    HashSet hashSet = new HashSet(this.gmzPK);
                    hashSet.remove(obj);
                    this.gmzPK = Collections.unmodifiableSet(hashSet);
                } else {
                    this.vo5p9AUA.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Set elementSet() {
        Set set;
        synchronized (this.njNibPNp) {
            set = this.gmzPK;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it2;
        synchronized (this.njNibPNp) {
            it2 = this.zYD7SXW6.iterator();
        }
        return it2;
    }
}
