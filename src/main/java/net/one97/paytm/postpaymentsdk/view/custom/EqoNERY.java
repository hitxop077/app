package net.one97.paytm.postpaymentsdk.view.custom;

import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class EqoNERY {
    public TextView aXYSYCVY;
    public LottieAnimationView eLbhX59K;
    public TextView eszJ2B0a;

    public EqoNERY(TextView textView, TextView textView2, LottieAnimationView lottieAnimationView) {
        this.eszJ2B0a = textView;
        this.aXYSYCVY = textView2;
        this.eLbhX59K = lottieAnimationView;
    }

    public final TextView aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final LottieAnimationView eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EqoNERY)) {
            return false;
        }
        EqoNERY eqoNERY = (EqoNERY) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, eqoNERY.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, eqoNERY.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, eqoNERY.eLbhX59K);
    }

    public final TextView eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        TextView textView = this.eszJ2B0a;
        int iHashCode = (textView == null ? 0 : textView.hashCode()) * 31;
        TextView textView2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (textView2 == null ? 0 : textView2.hashCode())) * 31;
        LottieAnimationView lottieAnimationView = this.eLbhX59K;
        return iHashCode2 + (lottieAnimationView != null ? lottieAnimationView.hashCode() : 0);
    }

    public final void ivfTYNl(TextView textView) {
        this.aXYSYCVY = textView;
    }

    public final void osx7Pl0E(LottieAnimationView lottieAnimationView) {
        this.eLbhX59K = lottieAnimationView;
    }

    public String toString() {
        return "PrimaryCardStickyAnchors(amountView=" + this.eszJ2B0a + ", nameView=" + this.aXYSYCVY + ", successView=" + this.eLbhX59K + ")";
    }

    public final void zDWsfFRp(TextView textView) {
        this.eszJ2B0a = textView;
    }

    public /* synthetic */ EqoNERY(TextView textView, TextView textView2, LottieAnimationView lottieAnimationView, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : textView, (i10 & 2) != 0 ? null : textView2, (i10 & 4) != 0 ? null : lottieAnimationView);
    }
}
