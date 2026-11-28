package mc7vp1;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements View.OnTouchListener {
    public final int gmzPK;
    public final Dialog njNibPNp;
    public final int vo5p9AUA;
    public final int zYD7SXW6;

    public MY3jR(Dialog dialog, Rect rect) {
        this.njNibPNp = dialog;
        this.vo5p9AUA = rect.left;
        this.gmzPK = rect.top;
        this.zYD7SXW6 = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.vo5p9AUA + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.gmzPK + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i10 = this.zYD7SXW6;
            motionEventObtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.njNibPNp.onTouchEvent(motionEventObtain);
    }
}
