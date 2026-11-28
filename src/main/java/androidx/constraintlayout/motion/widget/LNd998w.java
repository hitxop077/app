package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.W7Cnq5;
import etmafb.VVpVRy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w {
    public HashSet eLbhX59K;
    public final MotionLayout eszJ2B0a;
    public ArrayList ivfTYNl;
    public ArrayList aXYSYCVY = new ArrayList();
    public String zDWsfFRp = "ViewTransitionController";
    public ArrayList osx7Pl0E = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements W7Cnq5.MY3jR {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ RFQ3AA8 njNibPNp;
        public final /* synthetic */ int vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public MY3jR(RFQ3AA8 rfq3aa8, int i10, boolean z10, int i11) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = i10;
            this.gmzPK = z10;
            this.zYD7SXW6 = i11;
        }
    }

    public LNd998w(MotionLayout motionLayout) {
        this.eszJ2B0a = motionLayout;
    }

    public void aXYSYCVY(RFQ3AA8.AAnYcst aAnYcst) {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new ArrayList();
        }
        this.ivfTYNl.add(aAnYcst);
    }

    public void dUI84(RFQ3AA8.AAnYcst aAnYcst) {
        this.osx7Pl0E.add(aAnYcst);
    }

    public void eLbhX59K() {
        ArrayList arrayList = this.ivfTYNl;
        if (arrayList == null) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((RFQ3AA8.AAnYcst) it2.next()).eszJ2B0a();
        }
        this.ivfTYNl.removeAll(this.osx7Pl0E);
        this.osx7Pl0E.clear();
        if (this.ivfTYNl.isEmpty()) {
            this.ivfTYNl = null;
        }
    }

    public void eszJ2B0a(RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY.add(rfq3aa8);
        this.eLbhX59K = null;
        if (rfq3aa8.rjljd6i() == 4) {
            osx7Pl0E(rfq3aa8, true);
        } else if (rfq3aa8.rjljd6i() == 5) {
            osx7Pl0E(rfq3aa8, false);
        }
    }

    public void ivfTYNl() {
        this.eszJ2B0a.invalidate();
    }

    public void oZ7qYn(MotionEvent motionEvent) {
        int currentState = this.eszJ2B0a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new HashSet();
            for (RFQ3AA8 rfq3aa8 : this.aXYSYCVY) {
                int childCount = this.eszJ2B0a.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = this.eszJ2B0a.getChildAt(i10);
                    if (rfq3aa8.zPJpxWz(childAt)) {
                        childAt.getId();
                        this.eLbhX59K.add(childAt);
                    }
                }
            }
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList arrayList = this.ivfTYNl;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = this.ivfTYNl.iterator();
            while (it2.hasNext()) {
                ((RFQ3AA8.AAnYcst) it2.next()).zDWsfFRp(action, x10, y10);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8YiLiUsMh = this.eszJ2B0a.yiLiUsMh(currentState);
            for (RFQ3AA8 rfq3aa9 : this.aXYSYCVY) {
                if (rfq3aa9.q1ORKN(action)) {
                    for (View view : this.eLbhX59K) {
                        if (rfq3aa9.zPJpxWz(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x10, (int) y10)) {
                                rfq3aa9.eLbhX59K(this, this.eszJ2B0a, currentState, rfq3aa8YiLiUsMh, view);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void osx7Pl0E(RFQ3AA8 rfq3aa8, boolean z10) {
        ConstraintLayout.getSharedValues().eszJ2B0a(rfq3aa8.oZ7qYn(), new MY3jR(rfq3aa8, rfq3aa8.oZ7qYn(), z10, rfq3aa8.dUI84()));
    }

    public boolean zDWsfFRp(int i10, VVpVRy vVpVRy) {
        for (RFQ3AA8 rfq3aa8 : this.aXYSYCVY) {
            if (rfq3aa8.ivfTYNl() == i10) {
                rfq3aa8.osx7Pl0E.eszJ2B0a(vVpVRy);
                return true;
            }
        }
        return false;
    }
}
