package net.one97.paytm.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import com.paytm.utility.RoboTextView;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class LayoutTrainBookingDetailsBindingImpl extends LayoutTrainBookingDetailsBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final ConstraintLayout mboundView1;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(14);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"layout_timer_view"}, new int[]{2}, new int[]{R.layout.layout_timer_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_train_status, 4);
        sparseIntArray.put(R.id.lyt_station_details, 5);
        sparseIntArray.put(R.id.tv_source_station, 6);
        sparseIntArray.put(R.id.tv_dest_station, 7);
        sparseIntArray.put(R.id.tv_dept_time, 8);
        sparseIntArray.put(R.id.tv_arrival_time, 9);
        sparseIntArray.put(R.id.view1, 10);
        sparseIntArray.put(R.id.tv_passenger_details, 11);
        sparseIntArray.put(R.id.tv_info_text, 12);
        sparseIntArray.put(R.id.tv_view_details, 13);
    }

    public LayoutTrainBookingDetailsBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 14, sIncludes, sViewsWithIds));
    }

    private boolean onChangeLytTimerView(LayoutTimerViewBinding layoutTimerViewBinding, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
        VI3TfJlk.executeBindingsOn(this.lytTimerView);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.lytTimerView.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        this.lytTimerView.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeLytTimerView((LayoutTimerViewBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.lytTimerView.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private LayoutTrainBookingDetailsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[5], (LayoutTimerViewBinding) objArr[2], (RoboTextView) objArr[9], (RoboTextView) objArr[8], (RoboTextView) objArr[7], (RoboTextView) objArr[12], (RoboTextView) objArr[11], (RoboTextView) objArr[6], (RoboTextView) objArr[3], (RoboTextView) objArr[4], (RoboTextView) objArr[13], (View) objArr[10]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.lytTimerView);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout2;
        constraintLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
