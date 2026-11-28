package net.one97.paytm.moneytransfer.eas_revamp.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.PaytmProtectUiModel;
import net.one97.paytm.moneytransfer.eas_revamp.components.HUx1xD;
import net.one97.paytm.moneytransfer.eas_revamp.components.PYjlD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u0003J+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001d\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J+\u0010%\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\"2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00106\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101¨\u00069"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas_revamp/ui/BcXKTU;", "Landroidx/fragment/app/VVpVRy;", "<init>", "()V", "", "getTheme", "()I", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "LBf/RFQ3AA8;", "button", "LBf/XbU7b;", "uiModel", "yhZm6", "(LBf/RFQ3AA8;LBf/XbU7b;)V", "oXxpXY", "zQo6G", "(Landroid/app/Dialog;)V", "", "action", "clickedButton", "wPmIc", "(Ljava/lang/String;LBf/XbU7b;LBf/RFQ3AA8;)V", "LBf/N1vNRFSd;", "type", "ncaY0ovd", "(LBf/N1vNRFSd;)Ljava/lang/String;", "njNibPNp", "Lkotlin/Lazy;", "oBgel", "()LBf/XbU7b;", "", "vo5p9AUA", "Z", "lastCheckboxChecked", "gmzPK", "resultSent", "zYD7SXW6", "popupShownEventFired", "xINpNt2d", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BcXKTU extends androidx.fragment.app.VVpVRy {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean resultSent;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy uiModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.CPitRVD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BcXKTU.kizXFy(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean lastCheckboxChecked;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean popupShownEventFired;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ Bf.XbU7b njNibPNp;
        public final /* synthetic */ BcXKTU vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ Bf.XbU7b njNibPNp;
            public final /* synthetic */ BcXKTU vo5p9AUA;

            public MY3jR(Bf.XbU7b xbU7b, BcXKTU bcXKTU) {
                this.njNibPNp = xbU7b;
                this.vo5p9AUA = bcXKTU;
            }

            public static final Unit dUI84(BcXKTU bcXKTU, boolean z10) {
                bcXKTU.lastCheckboxChecked = z10;
                return Unit.INSTANCE;
            }

            public static final Unit ivfTYNl(BcXKTU bcXKTU, Bf.XbU7b xbU7b) {
                bcXKTU.yhZm6(null, xbU7b);
                bcXKTU.dismiss();
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(BcXKTU bcXKTU, Bf.XbU7b xbU7b, Bf.RFQ3AA8 button) {
                Intrinsics.checkNotNullParameter(button, "button");
                bcXKTU.yhZm6(button, xbU7b);
                bcXKTU.dismiss();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-333840569, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.ui.PaytmProtectHostFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (PaytmProtectHostFragment.kt:83)");
                }
                final Bf.XbU7b xbU7b = this.njNibPNp;
                if (xbU7b != null) {
                    final BcXKTU bcXKTU = this.vo5p9AUA;
                    sFMiYa.rJCQt16(62170149);
                    boolean zANB31q = sFMiYa.aNB31q(bcXKTU) | sFMiYa.aNB31q(xbU7b);
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.AjKBk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BcXKTU.AAnYcst.MY3jR.ivfTYNl(bcXKTU, xbU7b);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    Function0 function0 = (Function0) objSgXstV;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(62175761);
                    boolean zANB31q2 = sFMiYa.aNB31q(bcXKTU) | sFMiYa.aNB31q(xbU7b);
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BcXKTU.AAnYcst.MY3jR.osx7Pl0E(bcXKTU, xbU7b, (Bf.RFQ3AA8) obj);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    Function1 function1 = (Function1) objSgXstV2;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(62181728);
                    boolean zANB31q3 = sFMiYa.aNB31q(bcXKTU);
                    Object objSgXstV3 = sFMiYa.sgXstV();
                    if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.ZIAa4n
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BcXKTU.AAnYcst.MY3jR.dUI84(bcXKTU, ((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV3);
                    }
                    sFMiYa.uYRSwDm();
                    PYjlD.egsKh(xbU7b, function0, function1, (Function1) objSgXstV3, null, sFMiYa, Bf.XbU7b.mTWLV | 24576, 0);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public AAnYcst(Bf.XbU7b xbU7b, BcXKTU bcXKTU) {
            this.njNibPNp = xbU7b;
            this.vo5p9AUA = bcXKTU;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-495839302, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.ui.PaytmProtectHostFragment.onCreateView.<anonymous>.<anonymous> (PaytmProtectHostFragment.kt:82)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            HUx1xD.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-333840569, true, new MY3jR(this.njNibPNp, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.ui.BcXKTU$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BcXKTU eszJ2B0a(Bf.XbU7b uiModel) {
            Intrinsics.checkNotNullParameter(uiModel, "uiModel");
            BcXKTU bcXKTU = new BcXKTU();
            Bundle bundle = new Bundle();
            bundle.putParcelable("paytm_protect_ui_model", PaytmProtectUiModel.INSTANCE.eszJ2B0a(uiModel));
            bcXKTU.setArguments(bundle);
            return bcXKTU;
        }

        public Companion() {
        }
    }

    public static /* synthetic */ void dxmdhl6(BcXKTU bcXKTU, String str, Bf.XbU7b xbU7b, Bf.RFQ3AA8 rfq3aa8, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            rfq3aa8 = null;
        }
        bcXKTU.wPmIc(str, xbU7b, rfq3aa8);
    }

    public static final Bf.XbU7b kizXFy(BcXKTU bcXKTU) {
        Bundle arguments = bcXKTU.getArguments();
        PaytmProtectUiModel paytmProtectUiModel = arguments != null ? (PaytmProtectUiModel) arguments.getParcelable("paytm_protect_ui_model") : null;
        if (paytmProtectUiModel == null) {
            paytmProtectUiModel = null;
        }
        if (paytmProtectUiModel != null) {
            return paytmProtectUiModel.eszJ2B0a();
        }
        return null;
    }

    public static final void tGEOvI2(BcXKTU bcXKTU, Dialog dialog, DialogInterface dialogInterface) {
        if (bcXKTU.isAdded()) {
            bcXKTU.oXxpXY();
            bcXKTU.zQo6G(dialog);
        }
    }

    public static final BcXKTU zECWbFJ(Bf.XbU7b xbU7b) {
        return INSTANCE.eszJ2B0a(xbU7b);
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return net.one97.paytm.moneytransfer.H8UuVVi.PaytmProtectFullScreenDialogTheme;
    }

    public final String ncaY0ovd(Bf.N1vNRFSd type) {
        return type.name();
    }

    public final Bf.XbU7b oBgel() {
        return (Bf.XbU7b) this.uiModel.getValue();
    }

    public final void oXxpXY() {
        Bf.XbU7b xbU7bOBgel = oBgel();
        if (xbU7bOBgel == null || this.popupShownEventFired) {
            return;
        }
        this.popupShownEventFired = true;
        dxmdhl6(this, "PaytmProtect_popup_shown", xbU7bOBgel, null, 4, null);
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.ROakya
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                BcXKTU.tGEOvI2(this.eszJ2B0a, dialogOnCreateDialog, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bf.XbU7b xbU7bOBgel = oBgel();
        if (xbU7bOBgel != null) {
            this.lastCheckboxChecked = xbU7bOBgel.mTWLV();
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-495839302, true, new AAnYcst(xbU7bOBgel, this)));
        return composeView;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.resultSent) {
            yhZm6(null, null);
        }
        this.popupShownEventFired = false;
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        boolean z10 = false;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            androidx.core.view.ZIAa4n.eLbhX59K(window, false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            Bf.XbU7b xbU7bOBgel = oBgel();
            dialog2.setCancelable(xbU7bOBgel != null && xbU7bOBgel.qLLw0g());
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            Bf.XbU7b xbU7bOBgel2 = oBgel();
            if (xbU7bOBgel2 != null && xbU7bOBgel2.qLLw0g()) {
                z10 = true;
            }
            dialog3.setCanceledOnTouchOutside(z10);
        }
    }

    public final void wPmIc(String action, Bf.XbU7b uiModel, Bf.RFQ3AA8 clickedButton) {
        String strZDWsfFRp;
        String strOsx7Pl0E;
        String strNcaY0ovd = ncaY0ovd(uiModel.uYRSwDm());
        if (clickedButton == null || (strZDWsfFRp = clickedButton.zDWsfFRp()) == null) {
            Bf.RFQ3AA8 rfq3aa8 = (Bf.RFQ3AA8) CollectionsKt.firstOrNull(uiModel.ivfTYNl());
            strZDWsfFRp = rfq3aa8 != null ? rfq3aa8.zDWsfFRp() : "Okay, I understand";
        }
        p746yj.Qq2TyU2J.zDWsfFRp(getContext(), "paytm_protect", action, strNcaY0ovd, strZDWsfFRp, (clickedButton == null ? (strOsx7Pl0E = uiModel.osx7Pl0E()) == null || StringsKt.isBlank(strOsx7Pl0E) : !this.lastCheckboxChecked) ? SDKConstants.GA_NO : SDKConstants.GA_YES, net.one97.paytm.pluginupi.common.utils.Bv3FS.eszJ2B0a.ivfTYNl(strNcaY0ovd), null, "mt_paytm_protect_popup", "TPAP_UPI");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x003b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    public final void yhZm6(Bf.RFQ3AA8 button, Bf.XbU7b uiModel) {
        String strDUI84;
        if (this.resultSent) {
            return;
        }
        this.resultSent = true;
        if (uiModel != null) {
            wPmIc("PaytmProtect_popup_interaction", uiModel, button);
        }
        if (!Intrinsics.areEqual(button != null ? button.eszJ2B0a() : null, "DISMISS")) {
            if (!Intrinsics.areEqual(button != null ? button.eszJ2B0a() : null, "PROCEED")) {
                strDUI84 = null;
            } else if (uiModel != null) {
                if (uiModel != null) {
                    strDUI84 = uiModel.dUI84();
                } else {
                    strDUI84 = null;
                }
            } else if (uiModel != null) {
                strDUI84 = uiModel.dUI84();
            } else {
                strDUI84 = null;
            }
        } else if (uiModel != null || (strDUI84 = uiModel.uTIfLNK0()) == null) {
            if (uiModel != null) {
                strDUI84 = uiModel.dUI84();
            } else {
                strDUI84 = null;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("paytm_protect_button_action", button != null ? button.eszJ2B0a() : null);
        bundle.putString("paytm_protect_button_deeplink", button != null ? button.aXYSYCVY() : null);
        bundle.putBoolean("paytm_protect_checkbox_checked", this.lastCheckboxChecked);
        bundle.putString("paytm_protect_consent_message", strDUI84);
        Unit unit = Unit.INSTANCE;
        androidx.fragment.app.H8UuVVi.eszJ2B0a(this, "paytm_protect_result", bundle);
    }

    public final void zQo6G(Dialog dialog) {
        Window window;
        View decorView;
        UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
        if (!mY3jR.q1ORKN().mC2esWGU() || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        p555s5.MY3jR.eszJ2B0a.eszJ2B0a(decorView, p078cf.GU39Hcg.eszJ2B0a.oZ7qYn(mY3jR.q1ORKN().s7zrvy2V()));
    }
}
