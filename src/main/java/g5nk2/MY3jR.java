package g5nk2;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends RFQ3AA8 {
    public final SideSheetBehavior eszJ2B0a;

    public MY3jR(SideSheetBehavior sideSheetBehavior) {
        this.eszJ2B0a = sideSheetBehavior;
    }

    @Override // g5nk2.RFQ3AA8
    public float aXYSYCVY(int i10) {
        float fIvfTYNl = ivfTYNl();
        return (i10 - fIvfTYNl) / (zDWsfFRp() - fIvfTYNl);
    }

    @Override // g5nk2.RFQ3AA8
    public int dUI84() {
        return -this.eszJ2B0a.bsO5Vo();
    }

    @Override // g5nk2.RFQ3AA8
    public int eLbhX59K(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // g5nk2.RFQ3AA8
    public int eszJ2B0a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // g5nk2.RFQ3AA8
    public int ivfTYNl() {
        return (-this.eszJ2B0a.bsO5Vo()) - this.eszJ2B0a.eTQUrp();
    }

    @Override // g5nk2.RFQ3AA8
    public void mTWLV(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        if (i10 <= this.eszJ2B0a.jdF33N()) {
            marginLayoutParams.leftMargin = i11;
        }
    }

    @Override // g5nk2.RFQ3AA8
    public int oZ7qYn(View view) {
        return view.getRight() + this.eszJ2B0a.eTQUrp();
    }

    @Override // g5nk2.RFQ3AA8
    public int osx7Pl0E() {
        return this.eszJ2B0a.eTQUrp();
    }

    @Override // g5nk2.RFQ3AA8
    public boolean q1ORKN(View view) {
        return view.getRight() < (zDWsfFRp() - ivfTYNl()) / 2;
    }

    @Override // g5nk2.RFQ3AA8
    public boolean qLLw0g(float f10) {
        return f10 > 0.0f;
    }

    @Override // g5nk2.RFQ3AA8
    public int rjljd6i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // g5nk2.RFQ3AA8
    public boolean uTIfLNK0(float f10, float f11) {
        return LNd998w.eszJ2B0a(f10, f11) && Math.abs(f10) > ((float) this.eszJ2B0a.getSignificantVelocityThreshold());
    }

    @Override // g5nk2.RFQ3AA8
    public boolean uYRSwDm(View view, float f10) {
        return Math.abs(((float) view.getLeft()) + (f10 * this.eszJ2B0a.getHideFriction())) > this.eszJ2B0a.mK94T();
    }

    @Override // g5nk2.RFQ3AA8
    public void yxejkub(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.leftMargin = i10;
    }

    @Override // g5nk2.RFQ3AA8
    public int zDWsfFRp() {
        return Math.max(0, this.eszJ2B0a.wtGiK9b() + this.eszJ2B0a.eTQUrp());
    }

    @Override // g5nk2.RFQ3AA8
    public int zPJpxWz() {
        return 1;
    }
}
