package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SFMiYa {
    public int aXYSYCVY;
    public int eLbhX59K;
    public int ivfTYNl;
    public boolean oZ7qYn;
    public boolean rjljd6i;
    public int zDWsfFRp;
    public boolean eszJ2B0a = true;
    public int osx7Pl0E = 0;
    public int dUI84 = 0;

    public View aXYSYCVY(RecyclerView.Jg4Z0Io9 jg4Z0Io9) {
        View viewYxejkub = jg4Z0Io9.yxejkub(this.eLbhX59K);
        this.eLbhX59K += this.zDWsfFRp;
        return viewYxejkub;
    }

    public boolean eszJ2B0a(RecyclerView.IMpOqqn iMpOqqn) {
        int i10 = this.eLbhX59K;
        return i10 >= 0 && i10 < iMpOqqn.aXYSYCVY();
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.aXYSYCVY + ", mCurrentPosition=" + this.eLbhX59K + ", mItemDirection=" + this.zDWsfFRp + ", mLayoutDirection=" + this.ivfTYNl + ", mStartLine=" + this.osx7Pl0E + ", mEndLine=" + this.dUI84 + '}';
    }
}
