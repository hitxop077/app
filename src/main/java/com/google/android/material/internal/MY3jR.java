package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public AAnYcst eLbhX59K;
    public boolean ivfTYNl;
    public boolean zDWsfFRp;
    public final Map eszJ2B0a = new HashMap();
    public final Set aXYSYCVY = new HashSet();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(Set set);
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0858MY3jR implements JQAVH.MY3jR {
        public C0858MY3jR() {
        }

        @Override // com.google.android.material.internal.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(JQAVH jqavh, boolean z10) {
            if (!z10) {
                MY3jR mY3jR = MY3jR.this;
                if (!mY3jR.jAM6dcNA(jqavh, mY3jR.ivfTYNl)) {
                    return;
                }
            } else if (!MY3jR.this.dUI84(jqavh)) {
                return;
            }
            MY3jR.this.uTIfLNK0();
        }
    }

    public final boolean dUI84(JQAVH jqavh) {
        int id2 = jqavh.getId();
        if (this.aXYSYCVY.contains(Integer.valueOf(id2))) {
            return false;
        }
        JQAVH jqavh2 = (JQAVH) this.eszJ2B0a.get(Integer.valueOf(qLLw0g()));
        if (jqavh2 != null) {
            jAM6dcNA(jqavh2, false);
        }
        boolean zAdd = this.aXYSYCVY.add(Integer.valueOf(id2));
        if (!jqavh.isChecked()) {
            jqavh.setChecked(true);
        }
        return zAdd;
    }

    public void ivfTYNl(JQAVH jqavh) {
        this.eszJ2B0a.put(Integer.valueOf(jqavh.getId()), jqavh);
        if (jqavh.isChecked()) {
            dUI84(jqavh);
        }
        jqavh.setInternalOnCheckedChangeListener(new C0858MY3jR());
    }

    public final boolean jAM6dcNA(JQAVH jqavh, boolean z10) {
        int id2 = jqavh.getId();
        if (!this.aXYSYCVY.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (z10 && this.aXYSYCVY.size() == 1 && this.aXYSYCVY.contains(Integer.valueOf(id2))) {
            jqavh.setChecked(true);
            return false;
        }
        boolean zRemove = this.aXYSYCVY.remove(Integer.valueOf(id2));
        if (jqavh.isChecked()) {
            jqavh.setChecked(false);
        }
        return zRemove;
    }

    public void mTWLV(boolean z10) {
        this.ivfTYNl = z10;
    }

    public void oZ7qYn() {
        boolean zIsEmpty = this.aXYSYCVY.isEmpty();
        Iterator it2 = this.eszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            jAM6dcNA((JQAVH) it2.next(), false);
        }
        if (zIsEmpty) {
            return;
        }
        uTIfLNK0();
    }

    public void osx7Pl0E(int i10) {
        JQAVH jqavh = (JQAVH) this.eszJ2B0a.get(Integer.valueOf(i10));
        if (jqavh != null && dUI84(jqavh)) {
            uTIfLNK0();
        }
    }

    public boolean q1ORKN() {
        return this.zDWsfFRp;
    }

    public int qLLw0g() {
        if (!this.zDWsfFRp || this.aXYSYCVY.isEmpty()) {
            return -1;
        }
        return ((Integer) this.aXYSYCVY.iterator().next()).intValue();
    }

    public void rJCQt16(boolean z10) {
        if (this.zDWsfFRp != z10) {
            this.zDWsfFRp = z10;
            oZ7qYn();
        }
    }

    public Set rjljd6i() {
        return new HashSet(this.aXYSYCVY);
    }

    public final void uTIfLNK0() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a(rjljd6i());
        }
    }

    public void uYRSwDm(JQAVH jqavh) {
        jqavh.setInternalOnCheckedChangeListener(null);
        this.eszJ2B0a.remove(Integer.valueOf(jqavh.getId()));
        this.aXYSYCVY.remove(Integer.valueOf(jqavh.getId()));
    }

    public void yxejkub(AAnYcst aAnYcst) {
        this.eLbhX59K = aAnYcst;
    }

    public List zPJpxWz(ViewGroup viewGroup) {
        Set setRjljd6i = rjljd6i();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof JQAVH) && setRjljd6i.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }
}
