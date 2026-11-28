package net.one97.paytm.upi.databinding;

import Zo.CreateMandateUiModelPlugin;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class FragmentDefferedMandatePosttxnBindingImpl extends FragmentDefferedMandatePosttxnBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ivBackArrow, 6);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvPostTxnDefferedHeader, 7);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.glLeft, 8);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.glRight, 9);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.rv_mandate_status, 10);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.cvRoot, 11);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.initialsTv, 12);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.amountInWords, 13);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upiPinIncorrectHeading, 14);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.reEnterUpiPin, 15);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.setMpin, 16);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.wrongMpinGroup, 17);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.bottomBarLayout, 18);
    }

    public FragmentDefferedMandatePosttxnBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 19, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        String payeeAccountVpa;
        String strD3penA;
        String payeeAccountName;
        String amount;
        Bo.AAnYcst mandateConfirmationUiModel;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.mUiData;
        long j11 = 3 & j10;
        String logoUrl = null;
        if (j11 != 0) {
            i10 = net.one97.paytm.upi.HicDZW.upi_paytm_blue;
            if (createMandateUiModelPlugin != null) {
                amount = createMandateUiModelPlugin.getAmount();
                mandateConfirmationUiModel = createMandateUiModelPlugin.getMandateConfirmationUiModel();
                payeeAccountName = createMandateUiModelPlugin.getPayeeAccountName();
                payeeAccountVpa = createMandateUiModelPlugin.getPayeeAccountVpa();
            } else {
                payeeAccountVpa = null;
                amount = null;
                mandateConfirmationUiModel = null;
                payeeAccountName = null;
            }
            String strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount);
            logoUrl = mandateConfirmationUiModel != null ? mandateConfirmationUiModel.getLogoUrl() : null;
            strD3penA = ExtensionsKt.d3penA(strCeTXybVl);
        } else {
            i10 = 0;
            payeeAccountVpa = null;
            strD3penA = null;
            payeeAccountName = null;
        }
        if (j11 != 0) {
            net.one97.paytm.upi.common.util.N1vNRFSd.ivfTYNl(this.ivMerchantLogo, logoUrl, payeeAccountName, this.initialsTv, Integer.valueOf(i10));
            cozkde5.XbU7b.osx7Pl0E(this.tvAmount, strD3penA);
            cozkde5.XbU7b.osx7Pl0E(this.tvPayeeName, payeeAccountName);
            cozkde5.XbU7b.osx7Pl0E(this.tvPayeeVpa, payeeAccountVpa);
        }
        if ((j10 & 2) != 0) {
            TextView textView = this.uptoPlaceHolder;
            cozkde5.XbU7b.osx7Pl0E(textView, net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(textView.getResources().getString(net.one97.paytm.upi.Gyx10a.label_upi_mandate_upto)));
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

    @Override // net.one97.paytm.upi.databinding.FragmentDefferedMandatePosttxnBinding
    public void setUiData(CreateMandateUiModelPlugin createMandateUiModelPlugin) {
        this.mUiData = createMandateUiModelPlugin;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i != i10) {
            return false;
        }
        setUiData((CreateMandateUiModelPlugin) obj);
        return true;
    }

    private FragmentDefferedMandatePosttxnBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[13], (FrameLayout) objArr[18], (MaterialCardView) objArr[11], (Guideline) objArr[8], (Guideline) objArr[9], (TextView) objArr[12], (ImageView) objArr[6], (UpiCircularImageView) objArr[1], (TextView) objArr[15], (RecyclerView) objArr[10], (TextView) objArr[16], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[2], (TextView) objArr[7], (TextView) objArr[14], (TextView) objArr[3], (Group) objArr[17]);
        this.mDirtyFlags = -1L;
        this.ivMerchantLogo.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        this.tvAmount.setTag(null);
        this.tvPayeeName.setTag(null);
        this.tvPayeeVpa.setTag(null);
        this.uptoPlaceHolder.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
