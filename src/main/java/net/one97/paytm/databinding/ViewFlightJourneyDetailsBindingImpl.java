package net.one97.paytm.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.paytm.utility.RoboTextView;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ViewFlightJourneyDetailsBindingImpl extends ViewFlightJourneyDetailsBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_flight_icon, 1);
        sparseIntArray.put(R.id.tv_source_station_name, 2);
        sparseIntArray.put(R.id.tv_source_station_time, 3);
        sparseIntArray.put(R.id.tv_dest_station_name, 4);
        sparseIntArray.put(R.id.tv_dest_station_time, 5);
        sparseIntArray.put(R.id.view_non_stop, 6);
        sparseIntArray.put(R.id.view_with_stop, 7);
        sparseIntArray.put(R.id.view1, 8);
        sparseIntArray.put(R.id.tv_stop, 9);
        sparseIntArray.put(R.id.view2, 10);
    }

    public ViewFlightJourneyDetailsBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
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

    private ViewFlightJourneyDetailsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[1], (RoboTextView) objArr[4], (RoboTextView) objArr[5], (RoboTextView) objArr[2], (RoboTextView) objArr[3], (RoboTextView) objArr[9], (View) objArr[8], (View) objArr[10], (View) objArr[6], (ConstraintLayout) objArr[7]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
