package net.one97.paytm.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Spinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ActivitySfHomeDebugBindingImpl extends ActivitySfHomeDebugBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 1);
        sparseIntArray.put(R.id.mockDarkLandingScreenSpinner, 2);
        sparseIntArray.put(R.id.EnforceDeeplinkUrlAllowlist, 3);
        sparseIntArray.put(R.id.IgnoreJsFileInOmSDK, 4);
        sparseIntArray.put(R.id.homePageTestUrl, 5);
        sparseIntArray.put(R.id.homePageMockUrl, 6);
        sparseIntArray.put(R.id.mockHomePageUrl, 7);
        sparseIntArray.put(R.id.addSFVerticalCache, 8);
        sparseIntArray.put(R.id.removeSFVerticalCache, 9);
        sparseIntArray.put(R.id.collect_request_v1, 10);
        sparseIntArray.put(R.id.addReminderData, 11);
        sparseIntArray.put(R.id.updateIslandPopupDismissTime, 12);
        sparseIntArray.put(R.id.disable_lighter_api_call_push, 13);
        sparseIntArray.put(R.id.disable_recco_insertion_from_chat_send_bird, 14);
        sparseIntArray.put(R.id.DarkModeUIDebug, 15);
        sparseIntArray.put(R.id.IgnoreDarkBottomTab, 16);
        sparseIntArray.put(R.id.IgnoreLightBottomTab, 17);
        sparseIntArray.put(R.id.disable_paytm_true_time, 18);
    }

    public ActivitySfHomeDebugBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 19, sIncludes, sViewsWithIds));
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

    private ActivitySfHomeDebugBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (SwitchCompat) objArr[15], (SwitchCompat) objArr[3], (SwitchCompat) objArr[16], (SwitchCompat) objArr[4], (SwitchCompat) objArr[17], (AppCompatTextView) objArr[11], (AppCompatTextView) objArr[8], (SwitchCompat) objArr[10], (SwitchCompat) objArr[13], (SwitchCompat) objArr[18], (SwitchCompat) objArr[14], (SwitchCompat) objArr[6], (SwitchCompat) objArr[5], (Spinner) objArr[2], (AppCompatTextView) objArr[7], (AppCompatTextView) objArr[9], (Toolbar) objArr[1], (AppCompatTextView) objArr[12]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
