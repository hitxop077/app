package androidx.core.widget;

import android.widget.ListView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg extends MY3jR {
    public final ListView qLTwSRg;

    public GU39Hcg(ListView listView) {
        super(listView);
        this.qLTwSRg = listView;
    }

    @Override // androidx.core.widget.MY3jR
    public boolean aXYSYCVY(int i10) {
        ListView listView = this.qLTwSRg;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i11 = firstVisiblePosition + childCount;
        if (i10 > 0) {
            if (i11 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i10 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.MY3jR
    public boolean eszJ2B0a(int i10) {
        return false;
    }

    @Override // androidx.core.widget.MY3jR
    public void zPJpxWz(int i10, int i11) {
        this.qLTwSRg.scrollListBy(i11);
    }
}
