package net.one97.paytm.moneytransfer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import net.one97.paytm.upi.databinding.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FragmentToSelfBindingImpl extends FragmentToSelfBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.self_shimmer_layout, 1);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.logo_container, 2);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.backButton, 3);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_page_name, 4);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.helpButton, 5);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.menuButton, 6);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.listHolder, 7);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.cardLabel, 8);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.selfAccountList, 9);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.sfFrame, 10);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.guideline, 11);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.emptyImageView, 12);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.emptyLayoutTitle, 13);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.btn_add_bank, 14);
    }

    public FragmentToSelfBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 15, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Illegal instructions before constructor call */
    private FragmentToSelfBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        ImageView imageView = (ImageView) objArr[3];
        PaytmButtonV3 paytmButtonV3 = (PaytmButtonV3) objArr[14];
        TextView textView = (TextView) objArr[8];
        ImageView imageView2 = (ImageView) objArr[12];
        TextView textView2 = (TextView) objArr[13];
        Guideline guideline = (Guideline) objArr[11];
        TextView textView3 = (TextView) objArr[5];
        LinearLayout linearLayout = (LinearLayout) objArr[7];
        Object obj = objArr[2];
        O0DWnU o0DWnUEszJ2B0a = obj != null ? O0DWnU.eszJ2B0a((View) obj) : null;
        ImageView imageView3 = (ImageView) objArr[6];
        RecyclerView recyclerView = (RecyclerView) objArr[9];
        Object obj2 = objArr[1];
        super(xbU7b, view, 0, imageView, paytmButtonV3, textView, imageView2, textView2, guideline, textView3, linearLayout, o0DWnUEszJ2B0a, imageView3, recyclerView, obj2 != null ? N1vNRFSd.eszJ2B0a((View) obj2) : null, (FrameLayout) objArr[10], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
