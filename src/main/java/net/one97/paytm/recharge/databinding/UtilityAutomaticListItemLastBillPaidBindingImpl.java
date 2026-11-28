package net.one97.paytm.recharge.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import net.one97.paytm.recharge.MY3jR;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UtilityAutomaticListItemLastBillPaidBindingImpl extends UtilityAutomaticListItemLastBillPaidBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final CardView mboundView0;
    private final ConstraintLayout mboundView1;
    private final UtilityAutomaticListItemHeaderBinding mboundView11;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(4);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"utility_automatic_list_item_header"}, new int[]{2}, new int[]{SFMiYa.utility_automatic_list_item_header});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(VVpVRy.txt_last_bill_paid, 3);
    }

    public UtilityAutomaticListItemLastBillPaidBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel = this.mItem;
        if ((j10 & 3) != 0) {
            this.mboundView11.setItem(cJRAutomaticSubscriptionItemModel);
        }
        VI3TfJlk.executeBindingsOn(this.mboundView11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.mboundView11.hasPendingBindings();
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
        this.mboundView11.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.recharge.databinding.UtilityAutomaticListItemLastBillPaidBinding
    public void setItem(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel) {
        this.mItem = cJRAutomaticSubscriptionItemModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(MY3jR.eszJ2B0a);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.mboundView11.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (MY3jR.eszJ2B0a != i10) {
            return false;
        }
        setItem((CJRAutomaticSubscriptionItemModel) obj);
        return true;
    }

    private UtilityAutomaticListItemLastBillPaidBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        CardView cardView = (CardView) objArr[0];
        this.mboundView0 = cardView;
        cardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        UtilityAutomaticListItemHeaderBinding utilityAutomaticListItemHeaderBinding = (UtilityAutomaticListItemHeaderBinding) objArr[2];
        this.mboundView11 = utilityAutomaticListItemHeaderBinding;
        setContainedBinding(utilityAutomaticListItemHeaderBinding);
        setRootTag(view);
        invalidateAll();
    }
}
