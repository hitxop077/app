package Tj;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upiplugin.databinding.DialogDuringCallPaymentWarningBinding;
import net.one97.storefront.utils.SFConstants;
import p562sd.GU39Hcg;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010&\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R$\u0010*\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R$\u0010.\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R$\u00102\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001d\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R$\u00106\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001d\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R$\u0010:\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001d\u001a\u0004\b8\u0010\u001f\"\u0004\b9\u0010!R$\u0010>\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001d\u001a\u0004\b<\u0010\u001f\"\u0004\b=\u0010!R$\u0010B\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001d\u001a\u0004\b@\u0010\u001f\"\u0004\bA\u0010!R$\u0010J\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IRA\u0010U\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\u0004\u0012\u00020\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T¨\u0006X"}, d2 = {"LTj/RFQ3AA8;", "Lsd/GU39Hcg;", "<init>", "()V", "", "mEx3H", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Lnet/one97/paytm/upiplugin/databinding/DialogDuringCallPaymentWarningBinding;", "njNibPNp", "Lnet/one97/paytm/upiplugin/databinding/DialogDuringCallPaymentWarningBinding;", "viewBinding", "", "vo5p9AUA", "Ljava/lang/String;", "getHeadingText", "()Ljava/lang/String;", "zECWbFJ", "(Ljava/lang/String;)V", "headingText", "gmzPK", "getMessageText", "tGEOvI2", "messageText", "zYD7SXW6", "getActionText", "oBgel", "actionText", "xINpNt2d", "getPackageName", "yhZm6", "packageName", "fdmP9GD", "getPrimaryCtaText", "kizXFy", "primaryCtaText", "vskcqLTQ", "getSecondaryCtaText", "nZA6mbkU", "secondaryCtaText", "pz7TsV", "getPrimaryCtaDeeplink", "ncaY0ovd", "primaryCtaDeeplink", "dNE3s", "getSecondaryCtaDeeplink", "eKMa02P", "secondaryCtaDeeplink", "i2VlO", "getAccessibilityAppDisplayName", "dxmdhl6", "accessibilityAppDisplayName", "Landroid/graphics/drawable/Drawable;", "zigsCJW", "Landroid/graphics/drawable/Drawable;", "getAccessibilityAppIcon", "()Landroid/graphics/drawable/Drawable;", "oXxpXY", "(Landroid/graphics/drawable/Drawable;)V", "accessibilityAppIcon", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "deeplink", "ca3iT", "Lkotlin/jvm/functions/Function1;", "getOnPayAuthorised", "()Lkotlin/jvm/functions/Function1;", "zQo6G", "(Lkotlin/jvm/functions/Function1;)V", "onPayAuthorised", "bBHqyf", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends GU39Hcg {
    public static final int xnFvJEz = 8;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Function1 onPayAuthorised;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String secondaryCtaDeeplink;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String primaryCtaText;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String messageText;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String accessibilityAppDisplayName;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public DialogDuringCallPaymentWarningBinding viewBinding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String primaryCtaDeeplink;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String headingText;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String secondaryCtaText;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String packageName;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String actionText;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Drawable accessibilityAppIcon;

    public static final void lF33E(RFQ3AA8 rfq3aa8, View view) {
        String str = rfq3aa8.primaryCtaDeeplink;
        if (str != null && !StringsKt.isBlank(str)) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(rfq3aa8.getActivity(), rfq3aa8.primaryCtaDeeplink);
        }
        Function1 function1 = rfq3aa8.onPayAuthorised;
        if (function1 != null) {
            function1.invoke(rfq3aa8.primaryCtaDeeplink);
        }
        rfq3aa8.dismissAllowingStateLoss();
    }

    private final void mEx3H() {
        DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding = this.viewBinding;
        DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding2 = null;
        if (dialogDuringCallPaymentWarningBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogDuringCallPaymentWarningBinding = null;
        }
        dialogDuringCallPaymentWarningBinding.bvAuthorisePay.setOnClickListener(new View.OnClickListener() { // from class: Tj.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.lF33E(this.njNibPNp, view);
            }
        });
        DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding3 = this.viewBinding;
        if (dialogDuringCallPaymentWarningBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            dialogDuringCallPaymentWarningBinding2 = dialogDuringCallPaymentWarningBinding3;
        }
        dialogDuringCallPaymentWarningBinding2.bvSecondary.setOnClickListener(new View.OnClickListener() { // from class: Tj.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.wPmIc(this.njNibPNp, view);
            }
        });
    }

    public static final void wPmIc(RFQ3AA8 rfq3aa8, View view) {
        String str = rfq3aa8.secondaryCtaDeeplink;
        if (str != null && !StringsKt.isBlank(str)) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(rfq3aa8.getActivity(), rfq3aa8.secondaryCtaDeeplink);
            Context contextRequireContext = rfq3aa8.requireContext();
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(rfq3aa8.secondaryCtaDeeplink);
            Intrinsics.checkNotNull(arrayListArrayListOf, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            Qq2TyU2J.ivfTYNl(contextRequireContext, "", "know_more_click", arrayListArrayListOf, null, "integrity", "TPAP_MONEYTRANSFER");
        }
        Function1 function1 = rfq3aa8.onPayAuthorised;
        if (function1 != null) {
            function1.invoke(null);
        }
        rfq3aa8.dismissAllowingStateLoss();
    }

    public final void dxmdhl6(String str) {
        this.accessibilityAppDisplayName = str;
    }

    public final void eKMa02P(String str) {
        this.secondaryCtaDeeplink = str;
    }

    public final void kizXFy(String str) {
        this.primaryCtaText = str;
    }

    public final void nZA6mbkU(String str) {
        this.secondaryCtaText = str;
    }

    public final void ncaY0ovd(String str) {
        this.primaryCtaDeeplink = str;
    }

    public final void oBgel(String str) {
        this.actionText = str;
    }

    public final void oXxpXY(Drawable drawable) {
        this.accessibilityAppIcon = drawable;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            Uc.AAnYcst.qLLw0g(activity, boolAkPTh9t.booleanValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ec  */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            Uc.AAnYcst.qLLw0g(activity, boolAkPTh9t.booleanValue());
        }
        this.viewBinding = DialogDuringCallPaymentWarningBinding.inflate(inflater);
        String str = this.packageName;
        DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding = null;
        if (str != null && str.length() != 0) {
            DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding2 = this.viewBinding;
            if (dialogDuringCallPaymentWarningBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                dialogDuringCallPaymentWarningBinding2 = null;
            }
            dialogDuringCallPaymentWarningBinding2.ivWarning.setImageResource(p363lp.LNd998w.ic_accessibility_warning);
        }
        DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding3 = this.viewBinding;
        if (dialogDuringCallPaymentWarningBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogDuringCallPaymentWarningBinding3 = null;
        }
        TextView tvTitle = dialogDuringCallPaymentWarningBinding3.tvTitle;
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        ExtensionsKt.mK94T(tvTitle, this.headingText);
        DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding4 = this.viewBinding;
        if (dialogDuringCallPaymentWarningBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogDuringCallPaymentWarningBinding4 = null;
        }
        TextView tvDescription = dialogDuringCallPaymentWarningBinding4.tvDescription;
        Intrinsics.checkNotNullExpressionValue(tvDescription, "tvDescription");
        ExtensionsKt.mK94T(tvDescription, this.messageText);
        DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding5 = this.viewBinding;
        if (dialogDuringCallPaymentWarningBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogDuringCallPaymentWarningBinding5 = null;
        }
        TextView tvNote = dialogDuringCallPaymentWarningBinding5.tvNote;
        Intrinsics.checkNotNullExpressionValue(tvNote, "tvNote");
        ExtensionsKt.mK94T(tvNote, this.actionText);
        String str2 = this.primaryCtaText;
        if (str2 != null) {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding6 = this.viewBinding;
                if (dialogDuringCallPaymentWarningBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    dialogDuringCallPaymentWarningBinding6 = null;
                }
                dialogDuringCallPaymentWarningBinding6.bvAuthorisePay.setText(str2);
            }
        }
        String str3 = this.secondaryCtaText;
        if (str3 != null) {
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding7 = this.viewBinding;
                if (dialogDuringCallPaymentWarningBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    dialogDuringCallPaymentWarningBinding7 = null;
                }
                PaytmButtonV3 bvSecondary = dialogDuringCallPaymentWarningBinding7.bvSecondary;
                Intrinsics.checkNotNullExpressionValue(bvSecondary, "bvSecondary");
                ZKBAd.osx7Pl0E(bvSecondary);
                DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding8 = this.viewBinding;
                if (dialogDuringCallPaymentWarningBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    dialogDuringCallPaymentWarningBinding8 = null;
                }
                dialogDuringCallPaymentWarningBinding8.bvSecondary.setText(str3);
            }
        }
        Drawable drawable = this.accessibilityAppIcon;
        if (drawable != null) {
            DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding9 = this.viewBinding;
            if (dialogDuringCallPaymentWarningBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                dialogDuringCallPaymentWarningBinding9 = null;
            }
            dialogDuringCallPaymentWarningBinding9.appIcon.setImageDrawable(drawable);
            DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding10 = this.viewBinding;
            if (dialogDuringCallPaymentWarningBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                dialogDuringCallPaymentWarningBinding10 = null;
            }
            ImageView imageView = dialogDuringCallPaymentWarningBinding10.appIcon;
            String string = this.accessibilityAppDisplayName;
            if (string == null) {
                string = getString(p363lp.GU39Hcg.upi_active_call_warning_dialog_image_content_desc);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                if (StringsKt.isBlank(string)) {
                    string = null;
                }
                if (string == null) {
                    string = getString(p363lp.GU39Hcg.upi_active_call_warning_dialog_image_content_desc);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
            imageView.setContentDescription(string);
        } else {
            DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding11 = this.viewBinding;
            if (dialogDuringCallPaymentWarningBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                dialogDuringCallPaymentWarningBinding11 = null;
            }
            ImageView appIcon = dialogDuringCallPaymentWarningBinding11.appIcon;
            Intrinsics.checkNotNullExpressionValue(appIcon, "appIcon");
            p618u7.MY3jR.eszJ2B0a(appIcon);
        }
        String str4 = this.accessibilityAppDisplayName;
        if (str4 != null) {
            if (StringsKt.isBlank(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding12 = this.viewBinding;
                if (dialogDuringCallPaymentWarningBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    dialogDuringCallPaymentWarningBinding12 = null;
                }
                dialogDuringCallPaymentWarningBinding12.appName.setVisibility(0);
                DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding13 = this.viewBinding;
                if (dialogDuringCallPaymentWarningBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    dialogDuringCallPaymentWarningBinding13 = null;
                }
                dialogDuringCallPaymentWarningBinding13.appName.setText(str4);
            }
        }
        String str5 = this.accessibilityAppDisplayName;
        if ((str5 != null && !StringsKt.isBlank(str5)) || this.accessibilityAppIcon != null) {
            DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding14 = this.viewBinding;
            if (dialogDuringCallPaymentWarningBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                dialogDuringCallPaymentWarningBinding14 = null;
            }
            LinearLayout appInfo = dialogDuringCallPaymentWarningBinding14.appInfo;
            Intrinsics.checkNotNullExpressionValue(appInfo, "appInfo");
            ZKBAd.osx7Pl0E(appInfo);
        }
        setCancelable(false);
        DialogDuringCallPaymentWarningBinding dialogDuringCallPaymentWarningBinding15 = this.viewBinding;
        if (dialogDuringCallPaymentWarningBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            dialogDuringCallPaymentWarningBinding = dialogDuringCallPaymentWarningBinding15;
        }
        View root = dialogDuringCallPaymentWarningBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        mEx3H();
    }

    public final void tGEOvI2(String str) {
        this.messageText = str;
    }

    public final void yhZm6(String str) {
        this.packageName = str;
    }

    public final void zECWbFJ(String str) {
        this.headingText = str;
    }

    public final void zQo6G(Function1 function1) {
        this.onPayAuthorised = function1;
    }
}
