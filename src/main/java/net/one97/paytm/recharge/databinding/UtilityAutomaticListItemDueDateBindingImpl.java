package net.one97.paytm.recharge.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import com.paytm.utility.RoboTextView;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.MY3jR;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UtilityAutomaticListItemDueDateBindingImpl extends UtilityAutomaticListItemDueDateBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final CardView mboundView0;
    private final ConstraintLayout mboundView1;
    private final UtilityAutomaticListItemHeaderBinding mboundView11;
    private final TextView mboundView3;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(5);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"utility_automatic_list_item_header"}, new int[]{4}, new int[]{SFMiYa.utility_automatic_list_item_header});
        sViewsWithIds = null;
    }

    public UtilityAutomaticListItemDueDateBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String dueAmt;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel = this.mItem;
        long j11 = j10 & 3;
        String paymentDate = null;
        if (j11 != 0) {
            if (cJRAutomaticSubscriptionItemModel != null) {
                paymentDate = cJRAutomaticSubscriptionItemModel.getPaymentDate();
                dueAmt = cJRAutomaticSubscriptionItemModel.getDueAmt();
            } else {
                dueAmt = null;
            }
            String strHLnhOuCL = Lx1jI.hLnhOuCL(paymentDate, this.mboundView3.getResources().getString(Gyx10a.automatic_payment_history_due_date_sql_format), this.mboundView3.getResources().getString(Gyx10a.automatic_payment_history_due_date_display_format));
            String strCNOKsX = Lx1jI.cNOKsX(dueAmt);
            String string = this.mboundView3.getResources().getString(Gyx10a.pay_date_date, strHLnhOuCL);
            String string2 = this.dueAmount.getResources().getString(Gyx10a.due_amount_amount, strCNOKsX);
            str = string;
            paymentDate = string2;
        } else {
            str = null;
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.dueAmount, paymentDate);
            this.mboundView11.setItem(cJRAutomaticSubscriptionItemModel);
            cozkde5.XbU7b.osx7Pl0E(this.mboundView3, str);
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

    @Override // net.one97.paytm.recharge.databinding.UtilityAutomaticListItemDueDateBinding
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

    private UtilityAutomaticListItemDueDateBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (RoboTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.dueAmount.setTag(null);
        CardView cardView = (CardView) objArr[0];
        this.mboundView0 = cardView;
        cardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        UtilityAutomaticListItemHeaderBinding utilityAutomaticListItemHeaderBinding = (UtilityAutomaticListItemHeaderBinding) objArr[4];
        this.mboundView11 = utilityAutomaticListItemHeaderBinding;
        setContainedBinding(utilityAutomaticListItemHeaderBinding);
        TextView textView = (TextView) objArr[3];
        this.mboundView3 = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
