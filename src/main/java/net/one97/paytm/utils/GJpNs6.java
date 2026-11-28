package net.one97.paytm.utils;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class GJpNs6 implements RecyclerView.O5Z56VT6 {
    public AAnYcst njNibPNp;
    public GestureDetector vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onItemClick(View view, int i10);

        void zmu1x(View view, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends GestureDetector.SimpleOnGestureListener {
        public final /* synthetic */ RecyclerView njNibPNp;

        public MY3jR(RecyclerView recyclerView) {
            this.njNibPNp = recyclerView;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewFindChildViewUnder = this.njNibPNp.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            if (viewFindChildViewUnder == null || GJpNs6.this.njNibPNp == null) {
                return;
            }
            GJpNs6.this.njNibPNp.zmu1x(viewFindChildViewUnder, this.njNibPNp.getChildAdapterPosition(viewFindChildViewUnder));
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return true;
        }
    }

    public GJpNs6(Context context, RecyclerView recyclerView, AAnYcst aAnYcst) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = new GestureDetector(context, new MY3jR(recyclerView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
        if (viewFindChildViewUnder == null || this.njNibPNp == null || !this.vo5p9AUA.onTouchEvent(motionEvent)) {
            return false;
        }
        this.njNibPNp.onItemClick(viewFindChildViewUnder, recyclerView.getChildAdapterPosition(viewFindChildViewUnder));
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public void onRequestDisallowInterceptTouchEvent(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
