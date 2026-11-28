package l3ox0gl;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: l3ox0gl.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1536AAnYcst {
        Object aXYSYCVY(Object obj, int i10);

        int eszJ2B0a(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(Object obj, Rect rect);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Comparator {
        public final boolean gmzPK;
        public final Rect njNibPNp = new Rect();
        public final Rect vo5p9AUA = new Rect();
        public final MY3jR zYD7SXW6;

        public RFQ3AA8(boolean z10, MY3jR mY3jR) {
            this.gmzPK = z10;
            this.zYD7SXW6 = mY3jR;
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            Rect rect = this.njNibPNp;
            Rect rect2 = this.vo5p9AUA;
            this.zYD7SXW6.eszJ2B0a(obj, rect);
            this.zYD7SXW6.eszJ2B0a(obj2, rect2);
            int i10 = rect.top;
            int i11 = rect2.top;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.left;
            int i13 = rect2.left;
            if (i12 < i13) {
                return this.gmzPK ? 1 : -1;
            }
            if (i12 > i13) {
                return this.gmzPK ? -1 : 1;
            }
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            if (i14 < i15) {
                return -1;
            }
            if (i14 > i15) {
                return 1;
            }
            int i16 = rect.right;
            int i17 = rect2.right;
            if (i16 < i17) {
                return this.gmzPK ? 1 : -1;
            }
            if (i16 > i17) {
                return this.gmzPK ? -1 : 1;
            }
            return 0;
        }
    }

    public static boolean aXYSYCVY(int i10, Rect rect, Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static int dUI84(int i10, int i11) {
        return (i10 * 13 * i10) + (i11 * i11);
    }

    public static Object eLbhX59K(Object obj, InterfaceC1536AAnYcst interfaceC1536AAnYcst, MY3jR mY3jR, Object obj2, Rect rect, int i10) {
        Rect rect2 = new Rect(rect);
        if (i10 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i10 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i10 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int iEszJ2B0a = interfaceC1536AAnYcst.eszJ2B0a(obj);
        Rect rect3 = new Rect();
        Object obj3 = null;
        for (int i11 = 0; i11 < iEszJ2B0a; i11++) {
            Object objAXYSYCVY = interfaceC1536AAnYcst.aXYSYCVY(obj, i11);
            if (objAXYSYCVY != obj2) {
                mY3jR.eszJ2B0a(objAXYSYCVY, rect3);
                if (oZ7qYn(i10, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    obj3 = objAXYSYCVY;
                }
            }
        }
        return obj3;
    }

    public static boolean eszJ2B0a(int i10, Rect rect, Rect rect2, Rect rect3) {
        boolean zAXYSYCVY = aXYSYCVY(i10, rect, rect2);
        if (aXYSYCVY(i10, rect, rect3) || !zAXYSYCVY) {
            return false;
        }
        return !zPJpxWz(i10, rect, rect3) || i10 == 17 || i10 == 66 || qLLw0g(i10, rect, rect2) < uTIfLNK0(i10, rect, rect3);
    }

    public static Object ivfTYNl(Object obj, ArrayList arrayList, boolean z10) {
        int size = arrayList.size();
        int iLastIndexOf = (obj == null ? -1 : arrayList.lastIndexOf(obj)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z10 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    public static boolean oZ7qYn(int i10, Rect rect, Rect rect2, Rect rect3) {
        if (!rjljd6i(rect, rect2, i10)) {
            return false;
        }
        if (rjljd6i(rect, rect3, i10) && !eszJ2B0a(i10, rect, rect2, rect3)) {
            return !eszJ2B0a(i10, rect, rect3, rect2) && dUI84(qLLw0g(i10, rect, rect2), yxejkub(i10, rect, rect2)) < dUI84(qLLw0g(i10, rect, rect3), yxejkub(i10, rect, rect3));
        }
        return true;
    }

    public static Object osx7Pl0E(Object obj, ArrayList arrayList, boolean z10) {
        int size = arrayList.size();
        int iIndexOf = (obj == null ? size : arrayList.indexOf(obj)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z10 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    public static int q1ORKN(int i10, Rect rect, Rect rect2) {
        int i11;
        int i12;
        if (i10 == 17) {
            i11 = rect.left;
            i12 = rect2.right;
        } else if (i10 == 33) {
            i11 = rect.top;
            i12 = rect2.bottom;
        } else if (i10 == 66) {
            i11 = rect2.left;
            i12 = rect.right;
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i11 = rect2.top;
            i12 = rect.bottom;
        }
        return i11 - i12;
    }

    public static int qLLw0g(int i10, Rect rect, Rect rect2) {
        return Math.max(0, q1ORKN(i10, rect, rect2));
    }

    public static boolean rjljd6i(Rect rect, Rect rect2, int i10) {
        if (i10 == 17) {
            int i11 = rect.right;
            int i12 = rect2.right;
            return (i11 > i12 || rect.left >= i12) && rect.left > rect2.left;
        }
        if (i10 == 33) {
            int i13 = rect.bottom;
            int i14 = rect2.bottom;
            return (i13 > i14 || rect.top >= i14) && rect.top > rect2.top;
        }
        if (i10 == 66) {
            int i15 = rect.left;
            int i16 = rect2.left;
            return (i15 < i16 || rect.right <= i16) && rect.right < rect2.right;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        return (i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom;
    }

    public static int uTIfLNK0(int i10, Rect rect, Rect rect2) {
        return Math.max(1, uYRSwDm(i10, rect, rect2));
    }

    public static int uYRSwDm(int i10, Rect rect, Rect rect2) {
        int i11;
        int i12;
        if (i10 == 17) {
            i11 = rect.left;
            i12 = rect2.left;
        } else if (i10 == 33) {
            i11 = rect.top;
            i12 = rect2.top;
        } else if (i10 == 66) {
            i11 = rect2.right;
            i12 = rect.right;
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i11 = rect2.bottom;
            i12 = rect.bottom;
        }
        return i11 - i12;
    }

    public static int yxejkub(int i10, Rect rect, Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }

    public static Object zDWsfFRp(Object obj, InterfaceC1536AAnYcst interfaceC1536AAnYcst, MY3jR mY3jR, Object obj2, int i10, boolean z10, boolean z11) {
        int iEszJ2B0a = interfaceC1536AAnYcst.eszJ2B0a(obj);
        ArrayList arrayList = new ArrayList(iEszJ2B0a);
        for (int i11 = 0; i11 < iEszJ2B0a; i11++) {
            arrayList.add(interfaceC1536AAnYcst.aXYSYCVY(obj, i11));
        }
        Collections.sort(arrayList, new RFQ3AA8(z10, mY3jR));
        if (i10 == 1) {
            return osx7Pl0E(obj2, arrayList, z11);
        }
        if (i10 == 2) {
            return ivfTYNl(obj2, arrayList, z11);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    public static boolean zPJpxWz(int i10, Rect rect, Rect rect2) {
        if (i10 == 17) {
            return rect.left >= rect2.right;
        }
        if (i10 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i10 == 66) {
            return rect.right <= rect2.left;
        }
        if (i10 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }
}
