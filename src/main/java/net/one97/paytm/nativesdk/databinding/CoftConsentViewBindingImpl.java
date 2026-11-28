package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CoftConsentViewBindingImpl extends CoftConsentViewBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final NestedScrollView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.close, 1);
        sparseIntArray.put(R.id.secure_your_card_title, 2);
        sparseIntArray.put(R.id.coftMessage, 3);
        sparseIntArray.put(R.id.secure_card_icon, 4);
        sparseIntArray.put(R.id.tv_coft_consent_sub_title, 5);
        sparseIntArray.put(R.id.bullet1, 6);
        sparseIntArray.put(R.id.coft_secure_card_points1, 7);
        sparseIntArray.put(R.id.bullet2, 8);
        sparseIntArray.put(R.id.coft_secure_card_points2, 9);
        sparseIntArray.put(R.id.bullet3, 10);
        sparseIntArray.put(R.id.coft_secure_card_points3, 11);
        sparseIntArray.put(R.id.coft_accept_procced, 12);
        sparseIntArray.put(R.id.coft_do_later, 13);
        sparseIntArray.put(R.id.grp_secure_consent_btn, 14);
    }

    public CoftConsentViewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 15, sIncludes, sViewsWithIds));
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

    private CoftConsentViewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[6], (TextView) objArr[8], (TextView) objArr[10], (AppCompatImageView) objArr[1], (TextView) objArr[12], (TextView) objArr[13], (ScrollView) objArr[3], (TextView) objArr[7], (TextView) objArr[9], (TextView) objArr[11], (Group) objArr[14], (AppCompatImageView) objArr[4], (TextView) objArr[2], (TextView) objArr[5]);
        this.mDirtyFlags = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.mboundView0 = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
