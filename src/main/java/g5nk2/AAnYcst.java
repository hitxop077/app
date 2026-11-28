package g5nk2;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends RFQ3AA8 {
    public final SideSheetBehavior eszJ2B0a;

    public AAnYcst(SideSheetBehavior sideSheetBehavior) {
        this.eszJ2B0a = sideSheetBehavior;
    }

    @Override // g5nk2.RFQ3AA8
    public float aXYSYCVY(int i10) {
        float fIvfTYNl = ivfTYNl();
        return (fIvfTYNl - i10) / (fIvfTYNl - zDWsfFRp());
    }

    @Override // g5nk2.RFQ3AA8
    public int dUI84() {
        return zDWsfFRp();
    }

    @Override // g5nk2.RFQ3AA8
    public int eLbhX59K(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // g5nk2.RFQ3AA8
    public int eszJ2B0a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // g5nk2.RFQ3AA8
    public int ivfTYNl() {
        return this.eszJ2B0a.jdF33N();
    }

    @Override // g5nk2.RFQ3AA8
    public void mTWLV(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int iJdF33N = this.eszJ2B0a.jdF33N();
        if (i10 <= iJdF33N) {
            marginLayoutParams.rightMargin = iJdF33N - i10;
        }
    }

    @Override // g5nk2.RFQ3AA8
    public int oZ7qYn(View view) {
        return view.getLeft() - this.eszJ2B0a.eTQUrp();
    }

    @Override // g5nk2.RFQ3AA8
    public int osx7Pl0E() {
        return this.eszJ2B0a.jdF33N();
    }

    @Override // g5nk2.RFQ3AA8
    public boolean q1ORKN(View view) {
        return view.getLeft() > (ivfTYNl() + zDWsfFRp()) / 2;
    }

    @Override // g5nk2.RFQ3AA8
    public boolean qLLw0g(float f10) {
        return f10 < 0.0f;
    }

    @Override // g5nk2.RFQ3AA8
    public int rjljd6i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // g5nk2.RFQ3AA8
    public boolean uTIfLNK0(float f10, float f11) {
        return LNd998w.eszJ2B0a(f10, f11) && Math.abs(f10) > ((float) this.eszJ2B0a.getSignificantVelocityThreshold());
    }

    @Override // g5nk2.RFQ3AA8
    public boolean uYRSwDm(View view, float f10) {
        return Math.abs(((float) view.getRight()) + (f10 * this.eszJ2B0a.getHideFriction())) > this.eszJ2B0a.mK94T();
    }

    @Override // g5nk2.RFQ3AA8
    public void yxejkub(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.rightMargin = i10;
    }

    @Override // g5nk2.RFQ3AA8
    public int zDWsfFRp() {
        return Math.max(0, (ivfTYNl() - this.eszJ2B0a.bsO5Vo()) - this.eszJ2B0a.eTQUrp());
    }

    @Override // g5nk2.RFQ3AA8
    public int zPJpxWz() {
        return 0;
    }
}
