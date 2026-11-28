package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class UpiCollectLayoutNewBinding extends VI3TfJlk {
    public final EditText etDummy;
    public final EditText etUpiAddress;
    public final TextInputLayout etUpiAddressTextInputLayout;
    public final ConstraintLayout gridParent;
    public final ImageView ivOptionItemLogo;
    public final ImageView ivRightArrow;
    public final LinearLayout linearParentLayout;
    public final ChargesAndOfferDetailView llChangesAndOfferDetailUpiId;
    protected UpiCollectViewModelNew mUpiCollectModel;
    protected View mView;
    public final TextView orView;
    public final ConstraintLayout parentHeader;
    public final RelativeLayout rlvVerifyNumericContainer;
    public final RelativeLayout rlvVerifyVpaContainer;
    public final RelativeLayout topLayout;
    public final TextView tvDisableErrorMessageCollect;
    public final TextView tvError;
    public final TextView tvLimitExhaust;
    public final TextView tvMoreUpi;
    public final TextView tvNote;
    public final TextView tvOptionItemPrimaryInfo;
    public final TextView tvProceedDeductInfo;
    public final TextView tvSubtext;
    public final TextView tvVerified;
    public final TextView tvVerifiedNumericID;
    public final TextView tvVerifyNumericid;
    public final TextView tvVerifyVpa;
    public final NestedScrollView upiCollectScroll;
    public final LinearLayout upiLinearContainer;
    public final LinearLayout upiOptions;
    public final ProgressBar verifyNumericProgressbar;
    public final ProgressBar verifyProgressbar;
    public final RecyclerView vpaList;

    public UpiCollectLayoutNewBinding(Object obj, View view, int i10, EditText editText, EditText editText2, TextInputLayout textInputLayout, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, ChargesAndOfferDetailView chargesAndOfferDetailView, TextView textView, ConstraintLayout constraintLayout2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, NestedScrollView nestedScrollView, LinearLayout linearLayout2, LinearLayout linearLayout3, ProgressBar progressBar, ProgressBar progressBar2, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.etDummy = editText;
        this.etUpiAddress = editText2;
        this.etUpiAddressTextInputLayout = textInputLayout;
        this.gridParent = constraintLayout;
        this.ivOptionItemLogo = imageView;
        this.ivRightArrow = imageView2;
        this.linearParentLayout = linearLayout;
        this.llChangesAndOfferDetailUpiId = chargesAndOfferDetailView;
        this.orView = textView;
        this.parentHeader = constraintLayout2;
        this.rlvVerifyNumericContainer = relativeLayout;
        this.rlvVerifyVpaContainer = relativeLayout2;
        this.topLayout = relativeLayout3;
        this.tvDisableErrorMessageCollect = textView2;
        this.tvError = textView3;
        this.tvLimitExhaust = textView4;
        this.tvMoreUpi = textView5;
        this.tvNote = textView6;
        this.tvOptionItemPrimaryInfo = textView7;
        this.tvProceedDeductInfo = textView8;
        this.tvSubtext = textView9;
        this.tvVerified = textView10;
        this.tvVerifiedNumericID = textView11;
        this.tvVerifyNumericid = textView12;
        this.tvVerifyVpa = textView13;
        this.upiCollectScroll = nestedScrollView;
        this.upiLinearContainer = linearLayout2;
        this.upiOptions = linearLayout3;
        this.verifyNumericProgressbar = progressBar;
        this.verifyProgressbar = progressBar2;
        this.vpaList = recyclerView;
    }

    public static UpiCollectLayoutNewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiCollectLayoutNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public UpiCollectViewModelNew getUpiCollectModel() {
        return this.mUpiCollectModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setUpiCollectModel(UpiCollectViewModelNew upiCollectViewModelNew);

    public abstract void setView(View view);

    @Deprecated
    public static UpiCollectLayoutNewBinding bind(View view, Object obj) {
        return (UpiCollectLayoutNewBinding) VI3TfJlk.bind(obj, view, R.layout.upi_collect_layout_new);
    }

    @Deprecated
    public static UpiCollectLayoutNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiCollectLayoutNewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_collect_layout_new, viewGroup, z10, obj);
    }

    public static UpiCollectLayoutNewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiCollectLayoutNewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiCollectLayoutNewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_collect_layout_new, null, false, obj);
    }
}
