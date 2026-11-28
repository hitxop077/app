package androidx.compose.ui.draganddrop;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import androidx.compose.ui.graphics.Qq2TyU2J;
import androidx.compose.ui.graphics.Wg91SLQ;
import fu36n3.VVpVRy;
import fxz8mb.AXWzg4r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends View.DragShadowBuilder {
    public final long aXYSYCVY;
    public final Function1 eLbhX59K;
    public final fxz8mb.LNd998w eszJ2B0a;

    public /* synthetic */ MY3jR(fxz8mb.LNd998w lNd998w, long j10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, j10, function1);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        androidx.compose.ui.graphics.drawscope.MY3jR mY3jR = new androidx.compose.ui.graphics.drawscope.MY3jR();
        fxz8mb.LNd998w lNd998w = this.eszJ2B0a;
        long j10 = this.aXYSYCVY;
        AXWzg4r aXWzg4r = AXWzg4r.Ltr;
        Wg91SLQ wg91SLQAXYSYCVY = Qq2TyU2J.aXYSYCVY(canvas);
        Function1 function1 = this.eLbhX59K;
        androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr = mY3jR.fk0tr();
        fxz8mb.LNd998w lNd998wEszJ2B0a = c0508MY3jRFk0tr.eszJ2B0a();
        AXWzg4r aXWzg4rAXYSYCVY = c0508MY3jRFk0tr.aXYSYCVY();
        Wg91SLQ wg91SLQELbhX59K = c0508MY3jRFk0tr.eLbhX59K();
        long jZDWsfFRp = c0508MY3jRFk0tr.zDWsfFRp();
        androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr2 = mY3jR.fk0tr();
        c0508MY3jRFk0tr2.zPJpxWz(lNd998w);
        c0508MY3jRFk0tr2.qLLw0g(aXWzg4r);
        c0508MY3jRFk0tr2.rjljd6i(wg91SLQAXYSYCVY);
        c0508MY3jRFk0tr2.q1ORKN(j10);
        wg91SLQAXYSYCVY.c1pvtY();
        function1.invoke(mY3jR);
        wg91SLQAXYSYCVY.rJCQt16();
        androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr3 = mY3jR.fk0tr();
        c0508MY3jRFk0tr3.zPJpxWz(lNd998wEszJ2B0a);
        c0508MY3jRFk0tr3.qLLw0g(aXWzg4rAXYSYCVY);
        c0508MY3jRFk0tr3.rjljd6i(wg91SLQELbhX59K);
        c0508MY3jRFk0tr3.q1ORKN(jZDWsfFRp);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point point, Point point2) {
        fxz8mb.LNd998w lNd998w = this.eszJ2B0a;
        point.set(lNd998w.e0iijGfH(lNd998w.u4hrVG5i(VVpVRy.rjljd6i(this.aXYSYCVY))), lNd998w.e0iijGfH(lNd998w.u4hrVG5i(VVpVRy.dUI84(this.aXYSYCVY))));
        point2.set(point.x / 2, point.y / 2);
    }

    public MY3jR(fxz8mb.LNd998w lNd998w, long j10, Function1 function1) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = j10;
        this.eLbhX59K = function1;
    }
}
