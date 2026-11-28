package androidx.compose.ui.platform;

import android.view.DragEvent;
import android.view.View;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DragAndDropModifierOnDragListener implements View.OnDragListener, androidx.compose.ui.draganddrop.RFQ3AA8 {
    public final Function3 eszJ2B0a;
    public final androidx.compose.ui.draganddrop.N1vNRFSd aXYSYCVY = new androidx.compose.ui.draganddrop.N1vNRFSd(MY3jR.INSTANCE);
    public final androidx.collection.AAnYcst eLbhX59K = new androidx.collection.AAnYcst(0, 1, null);
    public final androidx.compose.ui.JQAVH zDWsfFRp = new androidx.compose.ui.node.Kuh1mAB7() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return this.zDWsfFRp.aXYSYCVY.hashCode();
        }

        @Override // androidx.compose.ui.node.Kuh1mAB7
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public androidx.compose.ui.draganddrop.N1vNRFSd zDWsfFRp() {
            return this.zDWsfFRp.aXYSYCVY;
        }

        @Override // androidx.compose.ui.node.Kuh1mAB7
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public void qLLw0g(androidx.compose.ui.draganddrop.N1vNRFSd node) {
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.ui.draganddrop.W7Cnq5 invoke(androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
            return null;
        }
    }

    public DragAndDropModifierOnDragListener(Function3 function3) {
        this.eszJ2B0a = function3;
    }

    @Override // androidx.compose.ui.draganddrop.RFQ3AA8
    public void aXYSYCVY(androidx.compose.ui.draganddrop.LNd998w lNd998w) {
        this.eLbhX59K.add(lNd998w);
    }

    @Override // androidx.compose.ui.draganddrop.RFQ3AA8
    public boolean eszJ2B0a(androidx.compose.ui.draganddrop.LNd998w lNd998w) {
        return this.eLbhX59K.contains(lNd998w);
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        androidx.compose.ui.draganddrop.AAnYcst aAnYcst = new androidx.compose.ui.draganddrop.AAnYcst(dragEvent);
        switch (dragEvent.getAction()) {
            case 1:
                boolean zMbqfW = this.aXYSYCVY.mbqfW(aAnYcst);
                Iterator<E> it2 = this.eLbhX59K.iterator();
                while (it2.hasNext()) {
                    ((androidx.compose.ui.draganddrop.LNd998w) it2.next()).f4bPf(aAnYcst);
                }
                return zMbqfW;
            case 2:
                this.aXYSYCVY.h50zL1N(aAnYcst);
                return false;
            case 3:
                return this.aXYSYCVY.zlPyDfl(aAnYcst);
            case 4:
                this.aXYSYCVY.pwNLHN6(aAnYcst);
                return false;
            case 5:
                this.aXYSYCVY.bYzRfh(aAnYcst);
                return false;
            case 6:
                this.aXYSYCVY.sVizei(aAnYcst);
                return false;
            default:
                return false;
        }
    }

    public androidx.compose.ui.JQAVH zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
