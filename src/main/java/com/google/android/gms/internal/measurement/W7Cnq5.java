package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements VVpVRy, O5Z56VT6, Iterable {
    public final SortedMap njNibPNp;
    public final Map vo5p9AUA;

    public W7Cnq5() {
        this.njNibPNp = new TreeMap();
        this.vo5p9AUA = new TreeMap();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Boolean aXYSYCVY() {
        return Boolean.TRUE;
    }

    public final void c1pvtY(O5Z56VT6 o5z56vt6) {
        fk0tr(eImdmIyv(), o5z56vt6);
    }

    public final Iterator ceTXybVl() {
        return this.njNibPNp.keySet().iterator();
    }

    public final List d3penA() {
        ArrayList arrayList = new ArrayList(eImdmIyv());
        for (int i10 = 0; i10 < eImdmIyv(); i10++) {
            arrayList.add(mTWLV(i10));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.VVpVRy
    public final O5Z56VT6 dUI84(String str) {
        O5Z56VT6 o5z56vt6;
        if ("length".equals(str)) {
            return new Lx1jI(Double.valueOf(eImdmIyv()));
        }
        return (!qLLw0g(str) || (o5z56vt6 = (O5Z56VT6) this.vo5p9AUA.get(str)) == null) ? O5Z56VT6.mTWLV : o5z56vt6;
    }

    public final int eImdmIyv() {
        if (this.njNibPNp.isEmpty()) {
            return 0;
        }
        return ((Integer) this.njNibPNp.lastKey()).intValue() + 1;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Double eLbhX59K() {
        if (this.njNibPNp.size() == 1) {
            return mTWLV(0).eLbhX59K();
        }
        return this.njNibPNp.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    public final boolean egsKh(int i10) {
        if (i10 >= 0 && i10 <= ((Integer) this.njNibPNp.lastKey()).intValue()) {
            return this.njNibPNp.containsKey(Integer.valueOf(i10));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i10);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        if (eImdmIyv() != w7Cnq5.eImdmIyv()) {
            return false;
        }
        if (this.njNibPNp.isEmpty()) {
            return w7Cnq5.njNibPNp.isEmpty();
        }
        for (int iIntValue = ((Integer) this.njNibPNp.firstKey()).intValue(); iIntValue <= ((Integer) this.njNibPNp.lastKey()).intValue(); iIntValue++) {
            if (!mTWLV(iIntValue).equals(w7Cnq5.mTWLV(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 eszJ2B0a() {
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        for (Map.Entry entry : this.njNibPNp.entrySet()) {
            if (entry.getValue() instanceof VVpVRy) {
                w7Cnq5.njNibPNp.put((Integer) entry.getKey(), (O5Z56VT6) entry.getValue());
            } else {
                w7Cnq5.njNibPNp.put((Integer) entry.getKey(), ((O5Z56VT6) entry.getValue()).eszJ2B0a());
            }
        }
        return w7Cnq5;
    }

    public final void fk0tr(int i10, O5Z56VT6 o5z56vt6) {
        if (i10 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i10);
        }
        if (o5z56vt6 == null) {
            this.njNibPNp.remove(Integer.valueOf(i10));
        } else {
            this.njNibPNp.put(Integer.valueOf(i10), o5z56vt6);
        }
    }

    public final int hashCode() {
        return this.njNibPNp.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new HicDZW(this);
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 ivfTYNl(String str, ZSCv5 zSCv5, List list) {
        return ("concat".equals(str) || "every".equals(str) || Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE.equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || Item.CTA_URL_TYPE_MAP.equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_SORT_VALUE.equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? Qq2TyU2J.zDWsfFRp(str, this, zSCv5, list) : VI3TfJlk.eszJ2B0a(this, new JmXmcSi(str), zSCv5, list);
    }

    public final O5Z56VT6 mTWLV(int i10) {
        O5Z56VT6 o5z56vt6;
        if (i10 < eImdmIyv()) {
            return (!egsKh(i10) || (o5z56vt6 = (O5Z56VT6) this.njNibPNp.get(Integer.valueOf(i10))) == null) ? O5Z56VT6.mTWLV : o5z56vt6;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final void myMyVU() {
        this.njNibPNp.clear();
    }

    public final String nyeBEo(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (!this.njNibPNp.isEmpty()) {
            for (int i10 = 0; i10 < eImdmIyv(); i10++) {
                O5Z56VT6 o5z56vt6MTWLV = mTWLV(i10);
                sb2.append(str);
                if (!(o5z56vt6MTWLV instanceof RkdvoZ) && !(o5z56vt6MTWLV instanceof Gyx10a)) {
                    sb2.append(o5z56vt6MTWLV.zDWsfFRp());
                }
            }
            sb2.delete(0, str.length());
        }
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.VVpVRy
    public final void q1ORKN(String str, O5Z56VT6 o5z56vt6) {
        if (o5z56vt6 == null) {
            this.vo5p9AUA.remove(str);
        } else {
            this.vo5p9AUA.put(str, o5z56vt6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.VVpVRy
    public final boolean qLLw0g(String str) {
        return "length".equals(str) || this.vo5p9AUA.containsKey(str);
    }

    public final void sMxPLer(int i10, O5Z56VT6 o5z56vt6) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i10);
        }
        if (i10 >= eImdmIyv()) {
            fk0tr(i10, o5z56vt6);
            return;
        }
        for (int iIntValue = ((Integer) this.njNibPNp.lastKey()).intValue(); iIntValue >= i10; iIntValue--) {
            O5Z56VT6 o5z56vt7 = (O5Z56VT6) this.njNibPNp.get(Integer.valueOf(iIntValue));
            if (o5z56vt7 != null) {
                fk0tr(iIntValue + 1, o5z56vt7);
                this.njNibPNp.remove(Integer.valueOf(iIntValue));
            }
        }
        fk0tr(i10, o5z56vt6);
    }

    public final String toString() {
        return nyeBEo(",");
    }

    public final void wtGiK9b(int i10) {
        int iIntValue = ((Integer) this.njNibPNp.lastKey()).intValue();
        if (i10 > iIntValue || i10 < 0) {
            return;
        }
        this.njNibPNp.remove(Integer.valueOf(i10));
        if (i10 == iIntValue) {
            int i11 = i10 - 1;
            if (this.njNibPNp.containsKey(Integer.valueOf(i11)) || i11 < 0) {
                return;
            }
            this.njNibPNp.put(Integer.valueOf(i11), O5Z56VT6.mTWLV);
            return;
        }
        while (true) {
            i10++;
            if (i10 > ((Integer) this.njNibPNp.lastKey()).intValue()) {
                return;
            }
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.njNibPNp.get(Integer.valueOf(i10));
            if (o5z56vt6 != null) {
                this.njNibPNp.put(Integer.valueOf(i10 - 1), o5z56vt6);
                this.njNibPNp.remove(Integer.valueOf(i10));
            }
        }
    }

    public final int yxejkub() {
        return this.njNibPNp.size();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final String zDWsfFRp() {
        return toString();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Iterator zzh() {
        return new XbU7b(this, this.njNibPNp.keySet().iterator(), this.vo5p9AUA.keySet().iterator());
    }

    public W7Cnq5(List list) {
        this();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                fk0tr(i10, (O5Z56VT6) list.get(i10));
            }
        }
    }

    public W7Cnq5(O5Z56VT6... o5z56vt6Arr) {
        this(Arrays.asList(o5z56vt6Arr));
    }
}
