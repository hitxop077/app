package com.paytm.android.ebd.utils;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements androidx.lifecycle.LksRT6 {
        public final /* synthetic */ androidx.lifecycle.RkdvoZ njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        public LNd998w(androidx.lifecycle.RkdvoZ rkdvoZ, AAnYcst aAnYcst) {
            this.njNibPNp = rkdvoZ;
            this.vo5p9AUA = aAnYcst;
        }

        @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY)
        public final void onDestroy() {
            this.njNibPNp.getLifecycle().zDWsfFRp(this);
            this.vo5p9AUA.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public final WeakReference aXYSYCVY;
        public final WeakReference eszJ2B0a;

        public MY3jR(Activity activity, ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(globalLayoutListener, "globalLayoutListener");
            this.eszJ2B0a = new WeakReference(activity);
            this.aXYSYCVY = new WeakReference(globalLayoutListener);
        }

        @Override // com.paytm.android.ebd.utils.JQAVH.AAnYcst
        public void eszJ2B0a() {
            Activity activity = (Activity) this.eszJ2B0a.get();
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) this.aXYSYCVY.get();
            if (activity != null && onGlobalLayoutListener != null) {
                JQAVH.eszJ2B0a.eszJ2B0a(activity).getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            this.eszJ2B0a.clear();
            this.aXYSYCVY.clear();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ Lx1jI gmzPK;
        public boolean njNibPNp;
        public final /* synthetic */ Activity vo5p9AUA;

        public RFQ3AA8(Activity activity, Lx1jI lx1jI) {
            this.vo5p9AUA = activity;
            this.gmzPK = lx1jI;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean zELbhX59K = JQAVH.eszJ2B0a.eLbhX59K(this.vo5p9AUA);
            if (zELbhX59K == this.njNibPNp) {
                return;
            }
            this.njNibPNp = zELbhX59K;
            this.gmzPK.eszJ2B0a(zELbhX59K);
        }
    }

    public static final void ivfTYNl(FragmentActivity fragmentActivity, androidx.lifecycle.RkdvoZ lifecycleOwner, Lx1jI listener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        lifecycleOwner.getLifecycle().eszJ2B0a(new LNd998w(lifecycleOwner, eszJ2B0a.zDWsfFRp(fragmentActivity, listener)));
    }

    public final ViewGroup aXYSYCVY(Activity activity) {
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewGroup) viewFindViewById;
    }

    public final boolean eLbhX59K(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        View viewEszJ2B0a = eszJ2B0a(activity);
        viewEszJ2B0a.getWindowVisibleDisplayFrame(rect);
        int[] iArr = new int[2];
        aXYSYCVY(activity).getLocationOnScreen(iArr);
        int height = viewEszJ2B0a.getRootView().getHeight();
        return ((double) ((height - rect.height()) - iArr[1])) > ((double) height) * 0.15d;
    }

    public final View eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View rootView = aXYSYCVY(activity).getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        return rootView;
    }

    public final AAnYcst zDWsfFRp(Activity activity, Lx1jI lx1jI) {
        if (activity == null) {
            throw new NullPointerException("Parameter:activity must not be null");
        }
        if ((activity.getWindow().getAttributes().softInputMode & 48) == 48) {
            throw new IllegalArgumentException("Parameter:activity window SoftInputMethod is SOFT_INPUT_ADJUST_NOTHING. In this case window will not be resized");
        }
        if (lx1jI == null) {
            throw new NullPointerException("Parameter:listener must not be null");
        }
        View viewEszJ2B0a = eszJ2B0a(activity);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(activity, lx1jI);
        viewEszJ2B0a.getViewTreeObserver().addOnGlobalLayoutListener(rfq3aa8);
        return new MY3jR(activity, rfq3aa8);
    }
}
