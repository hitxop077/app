package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements AXWzg4r.MY3jR {
    public final ArrayList aXYSYCVY;
    public final AXWzg4r dUI84;
    public final ArrayList eLbhX59K;
    public wodoxfe.XbU7b eszJ2B0a;
    public Runnable ivfTYNl;
    public int oZ7qYn;
    public final boolean osx7Pl0E;
    public final InterfaceC0683MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public int aXYSYCVY;
        public Object eLbhX59K;
        public int eszJ2B0a;
        public int zDWsfFRp;

        public AAnYcst(int i10, int i11, int i12, Object obj) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.zDWsfFRp = i12;
            this.eLbhX59K = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            int i10 = this.eszJ2B0a;
            if (i10 != aAnYcst.eszJ2B0a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.zDWsfFRp - this.aXYSYCVY) == 1 && this.zDWsfFRp == aAnYcst.aXYSYCVY && this.aXYSYCVY == aAnYcst.zDWsfFRp) {
                return true;
            }
            if (this.zDWsfFRp != aAnYcst.zDWsfFRp || this.aXYSYCVY != aAnYcst.aXYSYCVY) {
                return false;
            }
            Object obj2 = this.eLbhX59K;
            if (obj2 != null) {
                if (!obj2.equals(aAnYcst.eLbhX59K)) {
                    return false;
                }
            } else if (aAnYcst.eLbhX59K != null) {
                return false;
            }
            return true;
        }

        public String eszJ2B0a() {
            int i10 = this.eszJ2B0a;
            if (i10 == 1) {
                return "add";
            }
            if (i10 == 2) {
                return "rm";
            }
            if (i10 != 4) {
                return i10 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public int hashCode() {
            return (((this.eszJ2B0a * 31) + this.aXYSYCVY) * 31) + this.zDWsfFRp;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + eszJ2B0a() + ",s:" + this.aXYSYCVY + "c:" + this.zDWsfFRp + ",p:" + this.eLbhX59K + "]";
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0683MY3jR {
        void aXYSYCVY(AAnYcst aAnYcst);

        void dUI84(int i10, int i11);

        void eLbhX59K(AAnYcst aAnYcst);

        void eszJ2B0a(int i10, int i11);

        void ivfTYNl(int i10, int i11);

        void oZ7qYn(int i10, int i11, Object obj);

        void osx7Pl0E(int i10, int i11);

        RecyclerView.GMtmhHQ zDWsfFRp(int i10);
    }

    public MY3jR(InterfaceC0683MY3jR interfaceC0683MY3jR) {
        this(interfaceC0683MY3jR, false);
    }

    @Override // androidx.recyclerview.widget.AXWzg4r.MY3jR
    public void aXYSYCVY(AAnYcst aAnYcst) {
        if (this.osx7Pl0E) {
            return;
        }
        aAnYcst.eLbhX59K = null;
        this.eszJ2B0a.eszJ2B0a(aAnYcst);
    }

    public final void bsO5Vo(AAnYcst aAnYcst) {
        this.eLbhX59K.add(aAnYcst);
        int i10 = aAnYcst.eszJ2B0a;
        if (i10 == 1) {
            this.zDWsfFRp.ivfTYNl(aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp);
            return;
        }
        if (i10 == 2) {
            this.zDWsfFRp.dUI84(aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp);
            return;
        }
        if (i10 == 4) {
            this.zDWsfFRp.oZ7qYn(aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp, aAnYcst.eLbhX59K);
        } else {
            if (i10 == 8) {
                this.zDWsfFRp.eszJ2B0a(aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + aAnYcst);
        }
    }

    public void c1pvtY(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            aXYSYCVY((AAnYcst) list.get(i10));
        }
        list.clear();
    }

    public final void dUI84(AAnYcst aAnYcst) {
        int i10 = aAnYcst.aXYSYCVY;
        int i11 = aAnYcst.zDWsfFRp + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.zDWsfFRp.zDWsfFRp(i10) != null || oZ7qYn(i10)) {
                if (b10 == 0) {
                    qLLw0g(eszJ2B0a(4, i13, i12, aAnYcst.eLbhX59K));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    bsO5Vo(eszJ2B0a(4, i13, i12, aAnYcst.eLbhX59K));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != aAnYcst.zDWsfFRp) {
            Object obj = aAnYcst.eLbhX59K;
            aXYSYCVY(aAnYcst);
            aAnYcst = eszJ2B0a(4, i13, i12, obj);
        }
        if (b10 == 0) {
            qLLw0g(aAnYcst);
        } else {
            bsO5Vo(aAnYcst);
        }
    }

    public void eImdmIyv() {
        c1pvtY(this.aXYSYCVY);
        c1pvtY(this.eLbhX59K);
        this.oZ7qYn = 0;
    }

    public final void eLbhX59K(AAnYcst aAnYcst) {
        bsO5Vo(aAnYcst);
    }

    @Override // androidx.recyclerview.widget.AXWzg4r.MY3jR
    public AAnYcst eszJ2B0a(int i10, int i11, int i12, Object obj) {
        AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.acquire();
        if (aAnYcst == null) {
            return new AAnYcst(i10, i11, i12, obj);
        }
        aAnYcst.eszJ2B0a = i10;
        aAnYcst.aXYSYCVY = i11;
        aAnYcst.zDWsfFRp = i12;
        aAnYcst.eLbhX59K = obj;
        return aAnYcst;
    }

    public int ivfTYNl(int i10) {
        int size = this.aXYSYCVY.size();
        for (int i11 = 0; i11 < size; i11++) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(i11);
            int i12 = aAnYcst.eszJ2B0a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = aAnYcst.aXYSYCVY;
                    if (i13 <= i10) {
                        int i14 = aAnYcst.zDWsfFRp;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = aAnYcst.aXYSYCVY;
                    if (i15 == i10) {
                        i10 = aAnYcst.zDWsfFRp;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (aAnYcst.zDWsfFRp <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (aAnYcst.aXYSYCVY <= i10) {
                i10 += aAnYcst.zDWsfFRp;
            }
        }
        return i10;
    }

    public boolean jAM6dcNA(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.aXYSYCVY.add(eszJ2B0a(4, i10, i11, obj));
        this.oZ7qYn |= 4;
        return this.aXYSYCVY.size() == 1;
    }

    public final int mK94T(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
            AAnYcst aAnYcst = (AAnYcst) this.eLbhX59K.get(size);
            int i14 = aAnYcst.eszJ2B0a;
            if (i14 == 8) {
                int i15 = aAnYcst.aXYSYCVY;
                int i16 = aAnYcst.zDWsfFRp;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            aAnYcst.aXYSYCVY = i15 + 1;
                            aAnYcst.zDWsfFRp = i16 + 1;
                        } else if (i11 == 2) {
                            aAnYcst.aXYSYCVY = i15 - 1;
                            aAnYcst.zDWsfFRp = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        aAnYcst.zDWsfFRp = i16 + 1;
                    } else if (i11 == 2) {
                        aAnYcst.zDWsfFRp = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        aAnYcst.aXYSYCVY = i15 + 1;
                    } else if (i11 == 2) {
                        aAnYcst.aXYSYCVY = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = aAnYcst.aXYSYCVY;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= aAnYcst.zDWsfFRp;
                    } else if (i14 == 2) {
                        i10 += aAnYcst.zDWsfFRp;
                    }
                } else if (i11 == 1) {
                    aAnYcst.aXYSYCVY = i17 + 1;
                } else if (i11 == 2) {
                    aAnYcst.aXYSYCVY = i17 - 1;
                }
            }
        }
        for (int size2 = this.eLbhX59K.size() - 1; size2 >= 0; size2--) {
            AAnYcst aAnYcst2 = (AAnYcst) this.eLbhX59K.get(size2);
            if (aAnYcst2.eszJ2B0a == 8) {
                int i18 = aAnYcst2.zDWsfFRp;
                if (i18 == aAnYcst2.aXYSYCVY || i18 < 0) {
                    this.eLbhX59K.remove(size2);
                    aXYSYCVY(aAnYcst2);
                }
            } else if (aAnYcst2.zDWsfFRp <= 0) {
                this.eLbhX59K.remove(size2);
                aXYSYCVY(aAnYcst2);
            }
        }
        return i10;
    }

    public boolean mTWLV() {
        return this.aXYSYCVY.size() > 0;
    }

    public boolean n84TFkA9(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.aXYSYCVY.add(eszJ2B0a(2, i10, i11, null));
        this.oZ7qYn |= 2;
        return this.aXYSYCVY.size() == 1;
    }

    public final boolean oZ7qYn(int i10) {
        int size = this.eLbhX59K.size();
        for (int i11 = 0; i11 < size; i11++) {
            AAnYcst aAnYcst = (AAnYcst) this.eLbhX59K.get(i11);
            int i12 = aAnYcst.eszJ2B0a;
            if (i12 == 8) {
                if (uYRSwDm(aAnYcst.zDWsfFRp, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = aAnYcst.aXYSYCVY;
                int i14 = aAnYcst.zDWsfFRp + i13;
                while (i13 < i14) {
                    if (uYRSwDm(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void osx7Pl0E(AAnYcst aAnYcst) {
        boolean z10;
        byte b10;
        int i10 = aAnYcst.aXYSYCVY;
        int i11 = aAnYcst.zDWsfFRp + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.zDWsfFRp.zDWsfFRp(i12) != null || oZ7qYn(i12)) {
                if (b11 == 0) {
                    qLLw0g(eszJ2B0a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    bsO5Vo(eszJ2B0a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != aAnYcst.zDWsfFRp) {
            aXYSYCVY(aAnYcst);
            aAnYcst = eszJ2B0a(2, i10, i13, null);
        }
        if (b11 == 0) {
            qLLw0g(aAnYcst);
        } else {
            bsO5Vo(aAnYcst);
        }
    }

    public boolean oyaOvpOs(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.aXYSYCVY.add(eszJ2B0a(8, i10, i11, null));
        this.oZ7qYn |= 8;
        return this.aXYSYCVY.size() == 1;
    }

    public void q1ORKN(AAnYcst aAnYcst, int i10) {
        this.zDWsfFRp.aXYSYCVY(aAnYcst);
        int i11 = aAnYcst.eszJ2B0a;
        if (i11 == 2) {
            this.zDWsfFRp.osx7Pl0E(i10, aAnYcst.zDWsfFRp);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.zDWsfFRp.oZ7qYn(i10, aAnYcst.zDWsfFRp, aAnYcst.eLbhX59K);
        }
    }

    public final void qLLw0g(AAnYcst aAnYcst) {
        int i10;
        int i11 = aAnYcst.eszJ2B0a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iMK94T = mK94T(aAnYcst.aXYSYCVY, i11);
        int i12 = aAnYcst.aXYSYCVY;
        int i13 = aAnYcst.eszJ2B0a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + aAnYcst);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < aAnYcst.zDWsfFRp; i15++) {
            int iMK94T2 = mK94T(aAnYcst.aXYSYCVY + (i10 * i15), aAnYcst.eszJ2B0a);
            int i16 = aAnYcst.eszJ2B0a;
            if (i16 == 2 ? iMK94T2 != iMK94T : !(i16 == 4 && iMK94T2 == iMK94T + 1)) {
                AAnYcst aAnYcstEszJ2B0a = eszJ2B0a(i16, iMK94T, i14, aAnYcst.eLbhX59K);
                q1ORKN(aAnYcstEszJ2B0a, i12);
                aXYSYCVY(aAnYcstEszJ2B0a);
                if (aAnYcst.eszJ2B0a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iMK94T = iMK94T2;
            } else {
                i14++;
            }
        }
        Object obj = aAnYcst.eLbhX59K;
        aXYSYCVY(aAnYcst);
        if (i14 > 0) {
            AAnYcst aAnYcstEszJ2B0a2 = eszJ2B0a(aAnYcst.eszJ2B0a, iMK94T, i14, obj);
            q1ORKN(aAnYcstEszJ2B0a2, i12);
            aXYSYCVY(aAnYcstEszJ2B0a2);
        }
    }

    public boolean rJCQt16() {
        return (this.eLbhX59K.isEmpty() || this.aXYSYCVY.isEmpty()) ? false : true;
    }

    public void rjljd6i() {
        int size = this.eLbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.zDWsfFRp.eLbhX59K((AAnYcst) this.eLbhX59K.get(i10));
        }
        c1pvtY(this.eLbhX59K);
        this.oZ7qYn = 0;
    }

    public boolean rtsRj(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.aXYSYCVY.add(eszJ2B0a(1, i10, i11, null));
        this.oZ7qYn |= 1;
        return this.aXYSYCVY.size() == 1;
    }

    public void sMxPLer() {
        this.dUI84.aXYSYCVY(this.aXYSYCVY);
        int size = this.aXYSYCVY.size();
        for (int i10 = 0; i10 < size; i10++) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(i10);
            int i11 = aAnYcst.eszJ2B0a;
            if (i11 == 1) {
                eLbhX59K(aAnYcst);
            } else if (i11 == 2) {
                osx7Pl0E(aAnYcst);
            } else if (i11 == 4) {
                dUI84(aAnYcst);
            } else if (i11 == 8) {
                zDWsfFRp(aAnYcst);
            }
            Runnable runnable = this.ivfTYNl;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.aXYSYCVY.clear();
    }

    public int uTIfLNK0(int i10) {
        return uYRSwDm(i10, 0);
    }

    public int uYRSwDm(int i10, int i11) {
        int size = this.eLbhX59K.size();
        while (i11 < size) {
            AAnYcst aAnYcst = (AAnYcst) this.eLbhX59K.get(i11);
            int i12 = aAnYcst.eszJ2B0a;
            if (i12 == 8) {
                int i13 = aAnYcst.aXYSYCVY;
                if (i13 == i10) {
                    i10 = aAnYcst.zDWsfFRp;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (aAnYcst.zDWsfFRp <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = aAnYcst.aXYSYCVY;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = aAnYcst.zDWsfFRp;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += aAnYcst.zDWsfFRp;
                }
            }
            i11++;
        }
        return i10;
    }

    public boolean yxejkub(int i10) {
        return (i10 & this.oZ7qYn) != 0;
    }

    public final void zDWsfFRp(AAnYcst aAnYcst) {
        bsO5Vo(aAnYcst);
    }

    public void zPJpxWz() {
        rjljd6i();
        int size = this.aXYSYCVY.size();
        for (int i10 = 0; i10 < size; i10++) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(i10);
            int i11 = aAnYcst.eszJ2B0a;
            if (i11 == 1) {
                this.zDWsfFRp.eLbhX59K(aAnYcst);
                this.zDWsfFRp.ivfTYNl(aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp);
            } else if (i11 == 2) {
                this.zDWsfFRp.eLbhX59K(aAnYcst);
                this.zDWsfFRp.osx7Pl0E(aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp);
            } else if (i11 == 4) {
                this.zDWsfFRp.eLbhX59K(aAnYcst);
                this.zDWsfFRp.oZ7qYn(aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp, aAnYcst.eLbhX59K);
            } else if (i11 == 8) {
                this.zDWsfFRp.eLbhX59K(aAnYcst);
                this.zDWsfFRp.eszJ2B0a(aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp);
            }
            Runnable runnable = this.ivfTYNl;
            if (runnable != null) {
                runnable.run();
            }
        }
        c1pvtY(this.aXYSYCVY);
        this.oZ7qYn = 0;
    }

    public MY3jR(InterfaceC0683MY3jR interfaceC0683MY3jR, boolean z10) {
        this.eszJ2B0a = new wodoxfe.W7Cnq5(30);
        this.aXYSYCVY = new ArrayList();
        this.eLbhX59K = new ArrayList();
        this.oZ7qYn = 0;
        this.zDWsfFRp = interfaceC0683MY3jR;
        this.osx7Pl0E = z10;
        this.dUI84 = new AXWzg4r(this);
    }
}
