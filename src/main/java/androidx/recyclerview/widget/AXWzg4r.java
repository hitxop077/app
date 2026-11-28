package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AXWzg4r {
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst);

        androidx.recyclerview.widget.MY3jR.AAnYcst eszJ2B0a(int i10, int i11, int i12, Object obj);
    }

    public AXWzg4r(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public void aXYSYCVY(List list) {
        while (true) {
            int iEszJ2B0a = eszJ2B0a(list);
            if (iEszJ2B0a == -1) {
                return;
            } else {
                zDWsfFRp(list, iEszJ2B0a, iEszJ2B0a + 1);
            }
        }
    }

    public final void eLbhX59K(List list, int i10, androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst, int i11, androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst2) {
        int i12 = aAnYcst.zDWsfFRp;
        int i13 = aAnYcst2.aXYSYCVY;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = aAnYcst.aXYSYCVY;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            aAnYcst.aXYSYCVY = i15 + aAnYcst2.zDWsfFRp;
        }
        int i16 = aAnYcst2.aXYSYCVY;
        if (i16 <= i12) {
            aAnYcst.zDWsfFRp = i12 + aAnYcst2.zDWsfFRp;
        }
        aAnYcst2.aXYSYCVY = i16 + i14;
        list.set(i10, aAnYcst2);
        list.set(i11, aAnYcst);
    }

    public final int eszJ2B0a(List list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((androidx.recyclerview.widget.MY3jR.AAnYcst) list.get(size)).eszJ2B0a != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    public void ivfTYNl(List list, int i10, androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst, int i11, androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst2) {
        boolean z10;
        int i12 = aAnYcst.aXYSYCVY;
        int i13 = aAnYcst.zDWsfFRp;
        boolean z11 = false;
        if (i12 < i13) {
            if (aAnYcst2.aXYSYCVY == i12 && aAnYcst2.zDWsfFRp == i13 - i12) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (aAnYcst2.aXYSYCVY == i13 + 1 && aAnYcst2.zDWsfFRp == i12 - i13) {
            z10 = true;
            z11 = true;
        } else {
            z10 = true;
        }
        int i14 = aAnYcst2.aXYSYCVY;
        if (i13 < i14) {
            aAnYcst2.aXYSYCVY = i14 - 1;
        } else {
            int i15 = aAnYcst2.zDWsfFRp;
            if (i13 < i14 + i15) {
                aAnYcst2.zDWsfFRp = i15 - 1;
                aAnYcst.eszJ2B0a = 2;
                aAnYcst.zDWsfFRp = 1;
                if (aAnYcst2.zDWsfFRp == 0) {
                    list.remove(i11);
                    this.eszJ2B0a.aXYSYCVY(aAnYcst2);
                    return;
                }
                return;
            }
        }
        int i16 = aAnYcst.aXYSYCVY;
        int i17 = aAnYcst2.aXYSYCVY;
        androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcstEszJ2B0a = null;
        if (i16 <= i17) {
            aAnYcst2.aXYSYCVY = i17 + 1;
        } else {
            int i18 = aAnYcst2.zDWsfFRp;
            if (i16 < i17 + i18) {
                aAnYcstEszJ2B0a = this.eszJ2B0a.eszJ2B0a(2, i16 + 1, (i17 + i18) - i16, null);
                aAnYcst2.zDWsfFRp = aAnYcst.aXYSYCVY - aAnYcst2.aXYSYCVY;
            }
        }
        if (z11) {
            list.set(i10, aAnYcst2);
            list.remove(i11);
            this.eszJ2B0a.aXYSYCVY(aAnYcst);
            return;
        }
        if (z10) {
            if (aAnYcstEszJ2B0a != null) {
                int i19 = aAnYcst.aXYSYCVY;
                if (i19 > aAnYcstEszJ2B0a.aXYSYCVY) {
                    aAnYcst.aXYSYCVY = i19 - aAnYcstEszJ2B0a.zDWsfFRp;
                }
                int i20 = aAnYcst.zDWsfFRp;
                if (i20 > aAnYcstEszJ2B0a.aXYSYCVY) {
                    aAnYcst.zDWsfFRp = i20 - aAnYcstEszJ2B0a.zDWsfFRp;
                }
            }
            int i21 = aAnYcst.aXYSYCVY;
            if (i21 > aAnYcst2.aXYSYCVY) {
                aAnYcst.aXYSYCVY = i21 - aAnYcst2.zDWsfFRp;
            }
            int i22 = aAnYcst.zDWsfFRp;
            if (i22 > aAnYcst2.aXYSYCVY) {
                aAnYcst.zDWsfFRp = i22 - aAnYcst2.zDWsfFRp;
            }
        } else {
            if (aAnYcstEszJ2B0a != null) {
                int i23 = aAnYcst.aXYSYCVY;
                if (i23 >= aAnYcstEszJ2B0a.aXYSYCVY) {
                    aAnYcst.aXYSYCVY = i23 - aAnYcstEszJ2B0a.zDWsfFRp;
                }
                int i24 = aAnYcst.zDWsfFRp;
                if (i24 >= aAnYcstEszJ2B0a.aXYSYCVY) {
                    aAnYcst.zDWsfFRp = i24 - aAnYcstEszJ2B0a.zDWsfFRp;
                }
            }
            int i25 = aAnYcst.aXYSYCVY;
            if (i25 >= aAnYcst2.aXYSYCVY) {
                aAnYcst.aXYSYCVY = i25 - aAnYcst2.zDWsfFRp;
            }
            int i26 = aAnYcst.zDWsfFRp;
            if (i26 >= aAnYcst2.aXYSYCVY) {
                aAnYcst.zDWsfFRp = i26 - aAnYcst2.zDWsfFRp;
            }
        }
        list.set(i10, aAnYcst2);
        if (aAnYcst.aXYSYCVY != aAnYcst.zDWsfFRp) {
            list.set(i11, aAnYcst);
        } else {
            list.remove(i11);
        }
        if (aAnYcstEszJ2B0a != null) {
            list.add(i10, aAnYcstEszJ2B0a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public void osx7Pl0E(List list, int i10, androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst, int i11, androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst2) {
        androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcstEszJ2B0a;
        int i12;
        int i13;
        int i14;
        int i15 = aAnYcst.zDWsfFRp;
        int i16 = aAnYcst2.aXYSYCVY;
        androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcstEszJ2B0a2 = null;
        if (i15 >= i16) {
            int i17 = aAnYcst2.zDWsfFRp;
            if (i15 < i16 + i17) {
                aAnYcst2.zDWsfFRp = i17 - 1;
                aAnYcstEszJ2B0a = this.eszJ2B0a.eszJ2B0a(4, aAnYcst.aXYSYCVY, 1, aAnYcst2.eLbhX59K);
            }
            i12 = aAnYcst.aXYSYCVY;
            i13 = aAnYcst2.aXYSYCVY;
            if (i12 <= i13) {
                aAnYcst2.aXYSYCVY = i13 + 1;
            } else {
                i14 = aAnYcst2.zDWsfFRp;
                if (i12 < i13 + i14) {
                    int i18 = (i13 + i14) - i12;
                    aAnYcstEszJ2B0a2 = this.eszJ2B0a.eszJ2B0a(4, i12 + 1, i18, aAnYcst2.eLbhX59K);
                    aAnYcst2.zDWsfFRp -= i18;
                }
            }
            list.set(i11, aAnYcst);
            if (aAnYcst2.zDWsfFRp > 0) {
                list.set(i10, aAnYcst2);
            } else {
                list.remove(i10);
                this.eszJ2B0a.aXYSYCVY(aAnYcst2);
            }
            if (aAnYcstEszJ2B0a != null) {
                list.add(i10, aAnYcstEszJ2B0a);
            }
            if (aAnYcstEszJ2B0a2 != null) {
                list.add(i10, aAnYcstEszJ2B0a2);
            }
        }
        aAnYcst2.aXYSYCVY = i16 - 1;
        aAnYcstEszJ2B0a = null;
        i12 = aAnYcst.aXYSYCVY;
        i13 = aAnYcst2.aXYSYCVY;
        if (i12 <= i13) {
            aAnYcst2.aXYSYCVY = i13 + 1;
        } else {
            i14 = aAnYcst2.zDWsfFRp;
            if (i12 < i13 + i14) {
                int i19 = (i13 + i14) - i12;
                aAnYcstEszJ2B0a2 = this.eszJ2B0a.eszJ2B0a(4, i12 + 1, i19, aAnYcst2.eLbhX59K);
                aAnYcst2.zDWsfFRp -= i19;
            }
        }
        list.set(i11, aAnYcst);
        if (aAnYcst2.zDWsfFRp > 0) {
            list.set(i10, aAnYcst2);
        } else {
            list.remove(i10);
            this.eszJ2B0a.aXYSYCVY(aAnYcst2);
        }
        if (aAnYcstEszJ2B0a != null) {
            list.add(i10, aAnYcstEszJ2B0a);
        }
        if (aAnYcstEszJ2B0a2 != null) {
            list.add(i10, aAnYcstEszJ2B0a2);
        }
    }

    public final void zDWsfFRp(List list, int i10, int i11) {
        androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst = (androidx.recyclerview.widget.MY3jR.AAnYcst) list.get(i10);
        androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst2 = (androidx.recyclerview.widget.MY3jR.AAnYcst) list.get(i11);
        int i12 = aAnYcst2.eszJ2B0a;
        if (i12 == 1) {
            eLbhX59K(list, i10, aAnYcst, i11, aAnYcst2);
        } else if (i12 == 2) {
            ivfTYNl(list, i10, aAnYcst, i11, aAnYcst2);
        } else {
            if (i12 != 4) {
                return;
            }
            osx7Pl0E(list, i10, aAnYcst, i11, aAnYcst2);
        }
    }
}
