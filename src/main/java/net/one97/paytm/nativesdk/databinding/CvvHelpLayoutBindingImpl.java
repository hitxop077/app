package net.one97.paytm.nativesdk.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import cozkde5.RFQ3AA8;
import epklhjf.MY3jR;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.cvvHelp.model.CvvHelpModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CvvHelpLayoutBindingImpl extends CvvHelpLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ScrollView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.btn_proceed, 4);
    }

    public CvvHelpLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String title;
        String description;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CvvHelpModel cvvHelpModel = this.mCvvHelpModel;
        long j11 = j10 & 3;
        Drawable drawableAXYSYCVY = null;
        Boolean amexCard = null;
        if (j11 != 0) {
            if (cvvHelpModel != null) {
                amexCard = cvvHelpModel.getAmexCard();
                description = cvvHelpModel.getDescription();
                title = cvvHelpModel.getTitle();
            } else {
                title = null;
                description = null;
            }
            boolean zSafeUnbox = VI3TfJlk.safeUnbox(amexCard);
            if (j11 != 0) {
                j10 |= zSafeUnbox ? 8L : 4L;
            }
            drawableAXYSYCVY = MY3jR.aXYSYCVY(this.ivCardLogo.getContext(), zSafeUnbox ? R.drawable.native_amex : R.drawable.non_amex);
        } else {
            title = null;
            description = null;
        }
        if ((j10 & 3) != 0) {
            RFQ3AA8.eszJ2B0a(this.ivCardLogo, drawableAXYSYCVY);
            cozkde5.XbU7b.osx7Pl0E(this.tvCvvHelpTitle, title);
            this.tvDesc.setText(description);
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

    @Override // net.one97.paytm.nativesdk.databinding.CvvHelpLayoutBinding
    public void setCvvHelpModel(CvvHelpModel cvvHelpModel) {
        this.mCvvHelpModel = cvvHelpModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.cvvHelpModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.cvvHelpModel != i10) {
            return false;
        }
        setCvvHelpModel((CvvHelpModel) obj);
        return true;
    }

    private CvvHelpLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Button) objArr[4], (ImageView) objArr[3], (TextView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.ivCardLogo.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.tvCvvHelpTitle.setTag(null);
        this.tvDesc.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
