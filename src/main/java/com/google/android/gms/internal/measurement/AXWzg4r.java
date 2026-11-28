package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r extends SFMiYa implements VVpVRy {
    public final List gmzPK;
    public ZSCv5 xINpNt2d;
    public final List zYD7SXW6;

    public AXWzg4r(AXWzg4r aXWzg4r) {
        super(aXWzg4r.njNibPNp);
        ArrayList arrayList = new ArrayList(aXWzg4r.gmzPK.size());
        this.gmzPK = arrayList;
        arrayList.addAll(aXWzg4r.gmzPK);
        ArrayList arrayList2 = new ArrayList(aXWzg4r.zYD7SXW6.size());
        this.zYD7SXW6 = arrayList2;
        arrayList2.addAll(aXWzg4r.zYD7SXW6);
        this.xINpNt2d = aXWzg4r.xINpNt2d;
    }

    @Override // com.google.android.gms.internal.measurement.SFMiYa, com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 eszJ2B0a() {
        return new AXWzg4r(this);
    }

    @Override // com.google.android.gms.internal.measurement.SFMiYa
    public final O5Z56VT6 osx7Pl0E(ZSCv5 zSCv5, List list) {
        ZSCv5 zSCv5ZDWsfFRp = this.xINpNt2d.zDWsfFRp();
        for (int i10 = 0; i10 < this.gmzPK.size(); i10++) {
            if (i10 < list.size()) {
                zSCv5ZDWsfFRp.ivfTYNl((String) this.gmzPK.get(i10), zSCv5.aXYSYCVY((O5Z56VT6) list.get(i10)));
            } else {
                zSCv5ZDWsfFRp.ivfTYNl((String) this.gmzPK.get(i10), O5Z56VT6.mTWLV);
            }
        }
        for (O5Z56VT6 o5z56vt6 : this.zYD7SXW6) {
            O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5ZDWsfFRp.aXYSYCVY(o5z56vt6);
            if (o5z56vt6AXYSYCVY instanceof Jg4Z0Io9) {
                o5z56vt6AXYSYCVY = zSCv5ZDWsfFRp.aXYSYCVY(o5z56vt6);
            }
            if (o5z56vt6AXYSYCVY instanceof Bv3FS) {
                return ((Bv3FS) o5z56vt6AXYSYCVY).osx7Pl0E();
            }
        }
        return O5Z56VT6.mTWLV;
    }

    public AXWzg4r(String str, List list, List list2, ZSCv5 zSCv5) {
        super(str);
        this.gmzPK = new ArrayList();
        this.xINpNt2d = zSCv5;
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.gmzPK.add(((O5Z56VT6) it2.next()).zDWsfFRp());
            }
        }
        this.zYD7SXW6 = new ArrayList(list2);
    }
}
