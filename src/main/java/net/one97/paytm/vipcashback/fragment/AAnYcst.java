package net.one97.paytm.vipcashback.fragment;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/AAnYcst;", "Lsd/W7Cnq5;", "<init>", "()V", "", "wPmIc", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "rootView", "vo5p9AUA", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gmzPK = 8;

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            if (fragmentManager.iQPti("CashbackAccessibilityFeatures") != null) {
                return;
            }
            new AAnYcst().show(fragmentManager, "CashbackAccessibilityFeatures");
        }

        public Companion() {
        }
    }

    public static final void dxmdhl6(AAnYcst aAnYcst, View view) {
        aAnYcst.dismiss();
    }

    private final void wPmIc() {
        View view = this.rootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.accessibilityFeaturesContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ((ConstraintLayout) viewFindViewById).setBackground(companion.oqgjooY(contextRequireContext, Mp.LNd998w.white, 30.0f, 0.0f));
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view2 = view3;
        }
        View viewFindViewById2 = view2.findViewById(Mp.W7Cnq5.closeAccessibilitySheet);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageButton imageButton = (ImageButton) viewFindViewById2;
        imageButton.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageButton.getContext(), Mp.LNd998w.color_444444));
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                AAnYcst.dxmdhl6(this.njNibPNp, view4);
            }
        });
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
        lNd998w.osx7Pl0E(requireActivity().getCurrentFocus());
        super.setupDialog(dialog, style);
        lNd998w.eLbhX59K(dialog);
        View view = null;
        View viewInflate = View.inflate(getContext(), Mp.GU39Hcg.fragment_cashback_accessibility_features, null);
        this.rootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = viewInflate;
        }
        dialog.setContentView(view);
        wPmIc();
    }
}
