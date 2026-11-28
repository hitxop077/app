package net.one97.paytm.recharge.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.recharge.MY3jR;
import net.one97.paytm.recharge.automatic.widgets.CJRAutomaticDisabledView;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionProductModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UtilityAutomaticListItemHeaderBindingImpl extends UtilityAutomaticListItemHeaderBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    public UtilityAutomaticListItemHeaderBindingImpl(XbU7b xbU7b, View[] viewArr) {
        this(xbU7b, viewArr, VI3TfJlk.mapBindings(xbU7b, viewArr, 4, sIncludes, sViewsWithIds));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String operator;
        String nickname;
        int i10;
        CJRAutomaticSubscriptionProductModel product;
        int status;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel = this.mItem;
        long j12 = j10 & 3;
        String str = null;
        boolean z10 = false;
        if (j12 != 0) {
            if (cJRAutomaticSubscriptionItemModel != null) {
                product = cJRAutomaticSubscriptionItemModel.getProduct();
                status = cJRAutomaticSubscriptionItemModel.getStatus();
                nickname = cJRAutomaticSubscriptionItemModel.getNickname();
            } else {
                product = null;
                nickname = null;
                status = 0;
            }
            operator = product != null ? product.getOperator() : null;
            j11 = 0;
            boolean z11 = status == 1;
            boolean zIsEmpty = TextUtils.isEmpty(nickname);
            if (j12 != 0) {
                j10 |= z11 ? 8L : 4L;
            }
            if ((j10 & 3) != 0) {
                j10 = zIsEmpty ? j10 | 32 : j10 | 16;
            }
            i10 = z11 ? 8 : 0;
            z10 = zIsEmpty;
        } else {
            j11 = 0;
            operator = null;
            nickname = null;
            i10 = 0;
        }
        String rechargeNumber = ((j10 & 32) == j11 || cJRAutomaticSubscriptionItemModel == null) ? null : cJRAutomaticSubscriptionItemModel.getRechargeNumber();
        long j13 = j10 & 3;
        if (j13 != j11) {
            str = z10 ? rechargeNumber : nickname;
        }
        if (j13 != j11) {
            this.disabled.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.number, str);
            cozkde5.XbU7b.osx7Pl0E(this.operatorName, operator);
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.recharge.databinding.UtilityAutomaticListItemHeaderBinding
    public void setItem(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel) {
        this.mItem = cJRAutomaticSubscriptionItemModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(MY3jR.eszJ2B0a);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (MY3jR.eszJ2B0a != i10) {
            return false;
        }
        setItem((CJRAutomaticSubscriptionItemModel) obj);
        return true;
    }

    private UtilityAutomaticListItemHeaderBindingImpl(XbU7b xbU7b, View[] viewArr, Object[] objArr) {
        super(xbU7b, viewArr[0], 0, (CJRAutomaticDisabledView) objArr[3], (ImageView) objArr[0], (TextView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.disabled.setTag(null);
        this.icon.setTag(null);
        this.number.setTag(null);
        this.operatorName.setTag(null);
        setRootTag(viewArr);
        invalidateAll();
    }
}
