package com.google.android.material.badge;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static final boolean eszJ2B0a = false;

    public static SparseArray aXYSYCVY(Context context, ParcelableSparseArray parcelableSparseArray) {
        SparseArray sparseArray = new SparseArray(parcelableSparseArray.size());
        for (int i10 = 0; i10 < parcelableSparseArray.size(); i10++) {
            int iKeyAt = parcelableSparseArray.keyAt(i10);
            BadgeState.State state = (BadgeState.State) parcelableSparseArray.valueAt(i10);
            sparseArray.put(iKeyAt, state != null ? MY3jR.ivfTYNl(context, state) : null);
        }
        return sparseArray;
    }

    public static ParcelableSparseArray eLbhX59K(SparseArray sparseArray) {
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            MY3jR mY3jR = (MY3jR) sparseArray.valueAt(i10);
            parcelableSparseArray.put(iKeyAt, mY3jR != null ? mY3jR.oyaOvpOs() : null);
        }
        return parcelableSparseArray;
    }

    public static void eszJ2B0a(MY3jR mY3jR, View view, FrameLayout frameLayout) {
        ivfTYNl(mY3jR, view, frameLayout);
        if (mY3jR.zPJpxWz() != null) {
            mY3jR.zPJpxWz().setForeground(mY3jR);
        } else {
            if (eszJ2B0a) {
                throw new IllegalArgumentException("Trying to reference null customBadgeParent");
            }
            view.getOverlay().add(mY3jR);
        }
    }

    public static void ivfTYNl(MY3jR mY3jR, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        mY3jR.setBounds(rect);
        mY3jR.sVizei(view, frameLayout);
    }

    public static void osx7Pl0E(Rect rect, float f10, float f11, float f12, float f13) {
        rect.set((int) (f10 - f12), (int) (f11 - f13), (int) (f10 + f12), (int) (f11 + f13));
    }

    public static void zDWsfFRp(MY3jR mY3jR, View view) {
        if (mY3jR == null) {
            return;
        }
        if (eszJ2B0a || mY3jR.zPJpxWz() != null) {
            mY3jR.zPJpxWz().setForeground(null);
        } else {
            view.getOverlay().remove(mY3jR);
        }
    }
}
