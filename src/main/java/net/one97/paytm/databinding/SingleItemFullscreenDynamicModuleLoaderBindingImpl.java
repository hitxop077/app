package net.one97.paytm.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class SingleItemFullscreenDynamicModuleLoaderBindingImpl extends SingleItemFullscreenDynamicModuleLoaderBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_icon, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.rl_success, 3);
        sparseIntArray.put(R.id.tv_status, 4);
        sparseIntArray.put(R.id.tv_download_percent, 5);
        sparseIntArray.put(R.id.pb_download, 6);
        sparseIntArray.put(R.id.ll_failed, 7);
        sparseIntArray.put(R.id.tv_failed, 8);
        sparseIntArray.put(R.id.tv_retry, 9);
        sparseIntArray.put(R.id.ll_back, 10);
        sparseIntArray.put(R.id.tv_back, 11);
    }

    public SingleItemFullscreenDynamicModuleLoaderBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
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

    private SingleItemFullscreenDynamicModuleLoaderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[1], (LinearLayout) objArr[10], (LinearLayout) objArr[7], (ProgressBar) objArr[6], (RelativeLayout) objArr[3], (RelativeLayout) objArr[0], (TextView) objArr[11], (TextView) objArr[5], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[4], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.root.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
