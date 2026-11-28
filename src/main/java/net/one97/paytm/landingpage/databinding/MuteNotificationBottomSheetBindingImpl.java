package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MuteNotificationBottomSheetBindingImpl extends MuteNotificationBottomSheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ScrollView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.muteNotificationBottomSheet, 1);
        sparseIntArray.put(W7Cnq5.titleText, 2);
        sparseIntArray.put(W7Cnq5.closeButton, 3);
        sparseIntArray.put(W7Cnq5.descriptionText, 4);
        sparseIntArray.put(W7Cnq5.bannerImage, 5);
        sparseIntArray.put(W7Cnq5.mute_info_text, 6);
        sparseIntArray.put(W7Cnq5.muteOptionsRecyclerView, 7);
        sparseIntArray.put(W7Cnq5.proceedButton, 8);
        sparseIntArray.put(W7Cnq5.cancelButton, 9);
    }

    public MuteNotificationBottomSheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private MuteNotificationBottomSheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[5], (AppCompatButton) objArr[9], (ImageView) objArr[3], (TextView) objArr[4], (TextView) objArr[6], (ConstraintLayout) objArr[1], (RecyclerView) objArr[7], (AppCompatButton) objArr[8], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
