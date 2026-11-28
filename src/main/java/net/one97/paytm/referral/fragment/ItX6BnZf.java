package net.one97.paytm.referral.fragment;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/referral/fragment/ItX6BnZf;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initUI", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Lnet/one97/paytm/referral/model/IMpOqqn;", "data", "oBgel", "(Lnet/one97/paytm/referral/model/IMpOqqn;)V", "", "oXxpXY", "()Ljava/lang/String;", "dxmdhl6", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "mRootView", "vo5p9AUA", "Lnet/one97/paytm/referral/model/IMpOqqn;", "tncData", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ItX6BnZf extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View mRootView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public net.one97.paytm.referral.model.IMpOqqn tncData;

    private final void initUI() {
        View view = this.mRootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.terms_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View view3 = this.mRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        View viewFindViewById2 = view3.findViewById(Mp.W7Cnq5.tv_terms_and_condition);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        View view4 = this.mRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        View viewFindViewById3 = view4.findViewById(Mp.W7Cnq5.tncReferralContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById3;
        textView.setText(dxmdhl6());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CommonMethods.eszJ2B0a.r5PETn(activity, textView2, oXxpXY());
        }
        View view5 = this.mRootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view2 = view5;
        }
        View viewFindViewById4 = view2.findViewById(Mp.W7Cnq5.closeBottomSheet);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ImageButton imageButton = (ImageButton) viewFindViewById4;
        imageButton.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageButton.getContext(), Mp.LNd998w.color_444444));
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.referral.fragment.AliKj1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                ItX6BnZf.wPmIc(this.njNibPNp, view6);
            }
        });
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        constraintLayout.setBackground(companion.oqgjooY(contextRequireContext, Mp.LNd998w.white, 30.0f, 0.0f));
    }

    public static final void wPmIc(ItX6BnZf itX6BnZf, View view) {
        itX6BnZf.dismiss();
    }

    public final String dxmdhl6() {
        net.one97.paytm.referral.model.PGzD6265 data;
        String terms_title;
        net.one97.paytm.referral.model.IMpOqqn iMpOqqn = this.tncData;
        return (iMpOqqn == null || (data = iMpOqqn.getData()) == null || (terms_title = data.getTerms_title()) == null) ? "" : terms_title;
    }

    public final void oBgel(net.one97.paytm.referral.model.IMpOqqn data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.tncData = data;
    }

    public final String oXxpXY() {
        net.one97.paytm.referral.model.PGzD6265 data;
        String terms;
        net.one97.paytm.referral.model.IMpOqqn iMpOqqn = this.tncData;
        return (iMpOqqn == null || (data = iMpOqqn.getData()) == null || (terms = data.getTerms()) == null) ? "" : terms;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
        lNd998w.osx7Pl0E(requireActivity().getCurrentFocus());
        super.setupDialog(dialog, style);
        lNd998w.eLbhX59K(dialog);
        View view = null;
        View viewInflate = View.inflate(getContext(), Mp.GU39Hcg.fragment_tandc_referral, null);
        this.mRootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = viewInflate;
        }
        dialog.setContentView(view);
        initUI();
    }
}
