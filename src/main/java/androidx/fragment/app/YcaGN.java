package androidx.fragment.app;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B7egvu;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class YcaGN {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ ArrayList gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ ArrayList vo5p9AUA;
        public final /* synthetic */ ArrayList xINpNt2d;
        public final /* synthetic */ ArrayList zYD7SXW6;

        public MY3jR(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.njNibPNp = i10;
            this.vo5p9AUA = arrayList;
            this.gmzPK = arrayList2;
            this.zYD7SXW6 = arrayList3;
            this.xINpNt2d = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i10 = 0; i10 < this.njNibPNp; i10++) {
                B7egvu.cSo0B((View) this.vo5p9AUA.get(i10), (String) this.gmzPK.get(i10));
                B7egvu.cSo0B((View) this.zYD7SXW6.get(i10), (String) this.xINpNt2d.get(i10));
            }
        }
    }

    public static void osx7Pl0E(List list, View view) {
        int size = list.size();
        if (rjljd6i(list, view, size)) {
            return;
        }
        if (B7egvu.ceTXybVl(view) != null) {
            list.add(view);
        }
        for (int i10 = size; i10 < list.size(); i10++) {
            View view2 = (View) list.get(i10);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    if (!rjljd6i(list, childAt, size) && B7egvu.ceTXybVl(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    public static boolean q1ORKN(List list) {
        return list == null || list.isEmpty();
    }

    public static boolean rjljd6i(List list, View view, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (list.get(i11) == view) {
                return true;
            }
        }
        return false;
    }

    public abstract void aXYSYCVY(Object obj, ArrayList arrayList);

    public abstract void bsO5Vo(Object obj, View view);

    public void c1pvtY(Fragment fragment, Object obj, p4g65ppv.N1vNRFSd n1vNRFSd, Runnable runnable, Runnable runnable2) {
        runnable2.run();
    }

    public abstract boolean dUI84(Object obj);

    public void eImdmIyv(View view, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Map map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) arrayList.get(i10);
            String strCeTXybVl = B7egvu.ceTXybVl(view2);
            arrayList4.add(strCeTXybVl);
            if (strCeTXybVl != null) {
                B7egvu.cSo0B(view2, null);
                String str = (String) map.get(strCeTXybVl);
                for (int i11 = 0; i11 < size; i11++) {
                    if (str.equals(arrayList3.get(i11))) {
                        B7egvu.cSo0B((View) arrayList2.get(i11), strCeTXybVl);
                        break;
                    }
                }
            }
        }
        androidx.core.view.QChIE25g.eszJ2B0a(view, new MY3jR(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    public abstract void eTQUrp(Object obj, ArrayList arrayList, ArrayList arrayList2);

    public abstract void eszJ2B0a(Object obj, View view);

    public abstract void ivfTYNl(ViewGroup viewGroup, Object obj);

    public abstract void jAM6dcNA(Object obj, View view, ArrayList arrayList);

    public abstract void mK94T(Object obj, View view, ArrayList arrayList);

    public abstract Object mTWLV(Object obj, Object obj2, Object obj3);

    public abstract void n84TFkA9(Object obj, Rect rect);

    public abstract Object nyeBEo(Object obj);

    public abstract Object oZ7qYn(Object obj);

    public void qLLw0g(View view, Rect rect) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    public ArrayList rJCQt16(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = (View) arrayList.get(i10);
            arrayList2.add(B7egvu.ceTXybVl(view));
            B7egvu.cSo0B(view, null);
        }
        return arrayList2;
    }

    public abstract void rtsRj(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3);

    public abstract void sMxPLer(Fragment fragment, Object obj, p4g65ppv.N1vNRFSd n1vNRFSd, Runnable runnable);

    public abstract boolean uTIfLNK0();

    public abstract boolean uYRSwDm(Object obj);

    public abstract Object yxejkub(Object obj, Object obj2, Object obj3);

    public Object zPJpxWz(ViewGroup viewGroup, Object obj) {
        return null;
    }

    public void eLbhX59K(Object obj) {
    }

    public void oyaOvpOs(Object obj, float f10) {
    }

    public void zDWsfFRp(Object obj, Runnable runnable) {
    }
}
