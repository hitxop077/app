package Lh;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 32\u00020\u0001:\u000245B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J+\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u00100\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010'R\u0016\u00102\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010'¨\u00066"}, d2 = {"LLh/JQAVH;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initViews", "(Landroid/view/View;)V", "getIntentData", "initUI", "tGEOvI2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "njNibPNp", "Z", "isRetryable", "LPh/MY3jR;", "vo5p9AUA", "LPh/MY3jR;", "listener", "", "gmzPK", "Ljava/lang/String;", "errorDesc", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "tvErrorTitle", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "ivClose", "fdmP9GD", "tvErrorDesc", "vskcqLTQ", "btAction", "pz7TsV", "btActionTwo", "dNE3s", "AAnYcst", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JQAVH extends net.one97.paytm.passbook.base.RFQ3AA8 {
    public static final int i2VlO = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView tvErrorDesc;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String errorDesc;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isRetryable;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView btActionTwo;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Ph.MY3jR listener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView btAction;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView ivClose;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView tvErrorTitle;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Ph.MY3jR aXYSYCVY;
        public final Bundle eszJ2B0a = new Bundle();

        public final void aXYSYCVY(String str) {
            if (str != null) {
                this.eszJ2B0a.putString("errorDesc", str);
            }
        }

        public final void eLbhX59K(boolean z10) {
            this.eszJ2B0a.putBoolean("isRetryable", z10);
        }

        public final JQAVH eszJ2B0a() {
            JQAVH jqavh = new JQAVH();
            jqavh.setArguments(this.eszJ2B0a);
            Ph.MY3jR mY3jR = this.aXYSYCVY;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
                mY3jR = null;
            }
            jqavh.listener = mY3jR;
            return jqavh;
        }

        public final void zDWsfFRp(Ph.MY3jR listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.aXYSYCVY = listener;
        }
    }

    private final void getIntentData() {
        Bundle arguments = getArguments();
        this.isRetryable = arguments != null ? arguments.getBoolean("isRetryable") : false;
        Bundle arguments2 = getArguments();
        this.errorDesc = arguments2 != null ? arguments2.getString("errorDesc") : null;
    }

    private final void initUI() {
        TextView textView = this.tvErrorTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorTitle");
            textView = null;
        }
        textView.setText(getString(Gyx10a.passbook_tag_text_get_tag_error_v2));
        if (this.isRetryable) {
            TextView textView3 = this.btActionTwo;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btActionTwo");
                textView3 = null;
            }
            NUIvmoc.eImdmIyv(textView3, false, 1, null);
            TextView textView4 = this.tvErrorDesc;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvErrorDesc");
                textView4 = null;
            }
            String str = this.errorDesc;
            textView4.setText((str == null || StringsKt.isBlank(str)) ? getString(Gyx10a.passbook_tag_text_get_desc_retry) : this.errorDesc);
            TextView textView5 = this.btAction;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btAction");
            } else {
                textView2 = textView5;
            }
            textView2.setText(getString(Gyx10a.passbook_tag_text_try_again));
            return;
        }
        TextView textView6 = this.btActionTwo;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btActionTwo");
            textView6 = null;
        }
        NUIvmoc.jAM6dcNA(textView6);
        TextView textView7 = this.tvErrorDesc;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorDesc");
            textView7 = null;
        }
        String str2 = this.errorDesc;
        textView7.setText((str2 == null || StringsKt.isBlank(str2)) ? getString(Gyx10a.passbook_tag_text_get_desc_no_retry) : this.errorDesc);
        TextView textView8 = this.btAction;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btAction");
        } else {
            textView2 = textView8;
        }
        textView2.setText(getString(Gyx10a.passbook_tag_text_ok_got_it));
    }

    private final void initViews(View view) {
        this.tvErrorTitle = (TextView) view.findViewById(U080F.tv_error_title);
        this.ivClose = (ImageView) view.findViewById(U080F.iv_close);
        this.tvErrorDesc = (TextView) view.findViewById(U080F.tv_error_desc);
        this.btAction = (TextView) view.findViewById(U080F.bt_action);
        this.btActionTwo = (TextView) view.findViewById(U080F.bt_action_two);
    }

    public static final void ncaY0ovd(JQAVH jqavh, View view) {
        Ph.MY3jR mY3jR = jqavh.listener;
        if (mY3jR != null) {
            mY3jR.backClick();
            jqavh.dismissAllowingStateLoss();
        }
    }

    private final void tGEOvI2() {
        TextView textView = this.btAction;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btAction");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: Lh.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.zQo6G(this.njNibPNp, view);
            }
        });
        TextView textView2 = this.btActionTwo;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btActionTwo");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: Lh.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.yhZm6(this.njNibPNp, view);
            }
        });
        ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: Lh.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.ncaY0ovd(this.njNibPNp, view);
            }
        });
    }

    public static final void yhZm6(JQAVH jqavh, View view) {
        Ph.MY3jR mY3jR = jqavh.listener;
        if (mY3jR != null) {
            mY3jR.backClick();
            jqavh.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zECWbFJ(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setHideable(true);
            frameLayout.setBackgroundResource(R.color.transparent);
        }
    }

    public static final void zQo6G(JQAVH jqavh, View view) {
        if (jqavh.isRetryable) {
            Ph.MY3jR mY3jR = jqavh.listener;
            if (mY3jR != null) {
                mY3jR.pressRetry();
                jqavh.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        Ph.MY3jR mY3jR2 = jqavh.listener;
        if (mY3jR2 != null) {
            mY3jR2.backClick();
            jqavh.dismissAllowingStateLoss();
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Lh.XbU7b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                JQAVH.zECWbFJ(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(VI3TfJlk.pass_bottomsheet_get_tags_error, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initViews(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getIntentData();
        initUI();
        tGEOvI2();
    }
}
