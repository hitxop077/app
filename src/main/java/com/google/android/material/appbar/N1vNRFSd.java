package com.google.android.material.appbar;

import android.R;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.internal.IMpOqqn;
import g13xi.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public static final int[] eszJ2B0a = {R.attr.stateListAnimator};

    public static void aXYSYCVY(View view, float f10) {
        int integer = view.getResources().getInteger(GU39Hcg.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j10 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, g13xi.RFQ3AA8.state_liftable, -g13xi.RFQ3AA8.state_lifted}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j10));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f10).setDuration(j10));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    public static void eLbhX59K(View view, AttributeSet attributeSet, int i10, int i11) {
        Context context = view.getContext();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context, attributeSet, eszJ2B0a, i10, i11, new int[0]);
        try {
            if (typedArrayRjljd6i.hasValue(0)) {
                view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, typedArrayRjljd6i.getResourceId(0, 0)));
            }
        } finally {
            typedArrayRjljd6i.recycle();
        }
    }

    public static void eszJ2B0a(View view) {
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }
}
