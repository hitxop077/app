package net.one97.paytm.widget.oswidget;

import android.app.Dialog;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.RFQ3AA8;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.appwidgets.provider.PayGridWidgetProvider;
import net.one97.paytm.appwidgets.qrwidget.QRWidgetProvider;
import net.one97.paytm.appwidgets.singleservice.SingleServiceWidgetProvider;
import net.one97.paytm.appwidgets.singleservice.SingleServiceWidgetProviderTwo;
import net.one97.paytm.landingpage.databinding.DialogAddWidgetBottomSheetBinding;
import net.one97.paytm.utils.ROakya;
import net.one97.paytm.widget.oswidget.MY3jR;
import net.one97.storefront.R;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import p229he.GU39Hcg;
import p229he.JQAVH;
import p229he.LNd998w;
import p229he.Lx1jI;
import p229he.W7Cnq5;
import p229he.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u0003J\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u001f\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010\u0003J\u001f\u0010.\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010,J\u0017\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0014\u0010B\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bA\u0010:¨\u0006E"}, d2 = {"Lnet/one97/paytm/widget/oswidget/MY3jR;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "eKMa02P", "", "dxmdhl6", "()Ljava/lang/String;", "setColors", "", "getTheme", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "yhZm6", SFConstants.CLICK, "zQo6G", "(I)V", "", "tGEOvI2", "()Z", "oXxpXY", "oBgel", "zECWbFJ", "nZA6mbkU", "titleResId", "messageResId", "kizXFy", "(II)V", "awwDYus", "ncaY0ovd", "category", "sendCustomEvent", "(Ljava/lang/String;)V", "Lnet/one97/paytm/landingpage/databinding/DialogAddWidgetBottomSheetBinding;", "njNibPNp", "Lnet/one97/paytm/landingpage/databinding/DialogAddWidgetBottomSheetBinding;", "binding", "vo5p9AUA", "Landroid/view/ViewGroup;", "bottomSheet", "gmzPK", "Ljava/lang/String;", "widgetType", "zYD7SXW6", "I", "widgetState", "xINpNt2d", "skipState", "fdmP9GD", "OS_WIDGET_PERMISSION_CHECK", "vskcqLTQ", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends RFQ3AA8 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String widgetType;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public DialogAddWidgetBottomSheetBinding binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ViewGroup bottomSheet;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int skipState;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int pz7TsV = 8;
    public static final Lazy dNE3s = LazyKt.lazy(new Function0() { // from class: qq.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MY3jR.sxFvHXY();
        }
    });

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int widgetState = 1;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String OS_WIDGET_PERMISSION_CHECK = "os_widget_wallpaper_permission_check_performed";

    /* JADX INFO: renamed from: net.one97.paytm.widget.oswidget.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set eszJ2B0a() {
            return (Set) MY3jR.dNE3s.getValue();
        }

        public Companion() {
        }
    }

    private final String dxmdhl6() {
        HomeOSWidgetActivity.Companion companion = HomeOSWidgetActivity.INSTANCE;
        FragmentActivity activity = getActivity();
        String strAXYSYCVY = companion.aXYSYCVY(activity instanceof HomeOSWidgetActivity ? (HomeOSWidgetActivity) activity : null);
        return strAXYSYCVY == null ? "" : strAXYSYCVY;
    }

    private final void eKMa02P() {
        if (this.widgetType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetType");
        }
        Dialog dialog = getDialog();
        ViewGroup viewGroup = dialog != null ? (ViewGroup) dialog.findViewById(W7Cnq5.design_bottom_sheet) : null;
        this.bottomSheet = viewGroup;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(0);
        }
        ViewGroup viewGroup2 = this.bottomSheet;
        if (viewGroup2 != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewGroup2);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setPeekHeight(-2);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setDraggable(false);
        }
    }

    private final void setColors() {
        Context context;
        if (this.binding == null || (context = getContext()) == null) {
            return;
        }
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding = this.binding;
        if (dialogAddWidgetBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding = null;
        }
        ConstraintLayout constraintLayout = dialogAddWidgetBottomSheetBinding.rootView;
        ROakya rOakya = ROakya.SURFACE_2;
        int i10 = LNd998w.color_FFFFFF;
        constraintLayout.setBackgroundTintList(ColorStateList.valueOf(rOakya.resolveColor(context, i10, null, false)));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding2 = this.binding;
        if (dialogAddWidgetBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding2 = null;
        }
        TextView textView = dialogAddWidgetBottomSheetBinding2.titleTextView;
        ROakya rOakya2 = ROakya.TEXT_NEUTRAL_STRONG;
        int i11 = LNd998w.color_282828;
        textView.setTextColor(rOakya2.resolveColor(context, i11, null, false));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding3 = this.binding;
        if (dialogAddWidgetBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding3 = null;
        }
        dialogAddWidgetBottomSheetBinding3.successTitleTextView.setTextColor(rOakya2.resolveColor(context, i11, null));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding4 = this.binding;
        if (dialogAddWidgetBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding4 = null;
        }
        dialogAddWidgetBottomSheetBinding4.messageTextView.setTextColor(rOakya2.resolveColor(context, i11, null));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding5 = this.binding;
        if (dialogAddWidgetBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding5 = null;
        }
        dialogAddWidgetBottomSheetBinding5.successMessageTextView.setTextColor(rOakya2.resolveColor(context, i11, null));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding6 = this.binding;
        if (dialogAddWidgetBottomSheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding6 = null;
        }
        AppCompatButton appCompatButton = dialogAddWidgetBottomSheetBinding6.negativeButton;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ROakya rOakya3 = ROakya.BACKGROUND_NEUTRAL_INVERSE;
        int i12 = LNd998w.color_00B8F5;
        appCompatButton.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : rOakya3.resolveColor(context, i12, null, false), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(40), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : ROakya.BORDER_PRIMARY_STRONG.resolveColor(context, i12, null, false), (96 & 16) == 0 ? p497q7.LNd998w.osx7Pl0E(1) : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding7 = this.binding;
        if (dialogAddWidgetBottomSheetBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding7 = null;
        }
        dialogAddWidgetBottomSheetBinding7.negativeButton.setTextColor(ROakya.TEXT_PRIMARY_STRONG.resolveColor(context, i12, null, false));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding8 = this.binding;
        if (dialogAddWidgetBottomSheetBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding8 = null;
        }
        AppCompatButton appCompatButton2 = dialogAddWidgetBottomSheetBinding8.positiveButton;
        ROakya rOakya4 = ROakya.TEXT_UNIVERSAL_LIGHT;
        appCompatButton2.setTextColor(rOakya4.resolveColor(context, i10, null, false));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding9 = this.binding;
        if (dialogAddWidgetBottomSheetBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding9 = null;
        }
        AppCompatButton appCompatButton3 = dialogAddWidgetBottomSheetBinding9.positiveButton;
        ROakya rOakya5 = ROakya.BACKGROUND_PRIMARY_STRONG;
        appCompatButton3.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : rOakya5.resolveColor(context, i12, null, false), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(40), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding10 = this.binding;
        if (dialogAddWidgetBottomSheetBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding10 = null;
        }
        dialogAddWidgetBottomSheetBinding10.doneButton.setTextColor(rOakya4.resolveColor(context, i10, null, false));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding11 = this.binding;
        if (dialogAddWidgetBottomSheetBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding11 = null;
        }
        dialogAddWidgetBottomSheetBinding11.doneButton.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : rOakya5.resolveColor(context, i12, null, false), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(40), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding12 = this.binding;
        if (dialogAddWidgetBottomSheetBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding12 = null;
        }
        dialogAddWidgetBottomSheetBinding12.dismissButton.setImageTintList(ColorStateList.valueOf(ROakya.ICON_NEUTRAL_MEDIUM.resolveColor(context, LNd998w.color_7E7E7E, null, true)));
    }

    public static final Set sxFvHXY() {
        return SetsKt.setOf((Object[]) new String[]{p515qq.MY3jR.QR.getType(), p515qq.MY3jR.SCAN.getType(), p515qq.MY3jR.SCAN_LARGE.getType(), p515qq.MY3jR.PAY_GRID.getType()});
    }

    public final void awwDYus() {
        Triple triple;
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding = this.binding;
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding2 = null;
        if (dialogAddWidgetBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding = null;
        }
        dialogAddWidgetBottomSheetBinding.addWidgetBottomSheet.setVisibility(8);
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding3 = this.binding;
        if (dialogAddWidgetBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding3 = null;
        }
        dialogAddWidgetBottomSheetBinding3.widgetAddedBottomSheet.setVisibility(0);
        String str = this.widgetType;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetType");
            str = null;
        }
        if (Intrinsics.areEqual(str, p515qq.MY3jR.QR.getType())) {
            triple = new Triple(Integer.valueOf(JQAVH.os_pqr_title_s2), Integer.valueOf(JQAVH.os_pqr_stitle_s2), Integer.valueOf(XbU7b.add_qr_state_2));
        } else if (Intrinsics.areEqual(str, p515qq.MY3jR.SCAN.getType())) {
            triple = new Triple(Integer.valueOf(JQAVH.os_sqr_title_s2), Integer.valueOf(JQAVH.os_sqr_stitle_s2), Integer.valueOf(XbU7b.add_scan_qr_state_2));
        } else if (Intrinsics.areEqual(str, p515qq.MY3jR.SCAN_LARGE.getType())) {
            triple = new Triple(Integer.valueOf(JQAVH.os_sqr_title_s2), Integer.valueOf(JQAVH.os_sqr_stitle_s2), Integer.valueOf(XbU7b.add_scan_qr_large_state_2));
        } else if (!Intrinsics.areEqual(str, p515qq.MY3jR.PAY_GRID.getType())) {
            return;
        } else {
            triple = new Triple(Integer.valueOf(JQAVH.os_pay_grid_title_s2), Integer.valueOf(JQAVH.os_pay_grid_stitle_s2), Integer.valueOf(XbU7b.add_pay_grid_state_2));
        }
        int iIntValue = ((Number) triple.component1()).intValue();
        int iIntValue2 = ((Number) triple.component2()).intValue();
        int iIntValue3 = ((Number) triple.component3()).intValue();
        ncaY0ovd(iIntValue, iIntValue2);
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding4 = this.binding;
        if (dialogAddWidgetBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding4 = null;
        }
        dialogAddWidgetBottomSheetBinding4.successWidgetTypeImageView.setImageResource(iIntValue3);
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding5 = this.binding;
        if (dialogAddWidgetBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogAddWidgetBottomSheetBinding2 = dialogAddWidgetBottomSheetBinding5;
        }
        dialogAddWidgetBottomSheetBinding2.successBackgroundImageView.setImageResource(XbU7b.home_default_background_2);
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return Lx1jI.TransparentBottomSheetDialog;
    }

    public final void kizXFy(int titleResId, int messageResId) {
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding = this.binding;
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding2 = null;
        if (dialogAddWidgetBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding = null;
        }
        dialogAddWidgetBottomSheetBinding.titleTextView.setText(getString(titleResId));
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding3 = this.binding;
        if (dialogAddWidgetBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogAddWidgetBottomSheetBinding2 = dialogAddWidgetBottomSheetBinding3;
        }
        dialogAddWidgetBottomSheetBinding2.messageTextView.setText(getString(messageResId));
    }

    public final void nZA6mbkU() {
        Triple triple;
        String str = this.widgetType;
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetType");
            str = null;
        }
        if (Intrinsics.areEqual(str, p515qq.MY3jR.QR.getType())) {
            triple = new Triple(Integer.valueOf(JQAVH.os_pqr_title_s1), Integer.valueOf(JQAVH.os_pqr_stitle_s1), Integer.valueOf(XbU7b.add_qr_state_1));
        } else if (Intrinsics.areEqual(str, p515qq.MY3jR.SCAN.getType())) {
            triple = new Triple(Integer.valueOf(JQAVH.os_sqr_title_s1), Integer.valueOf(JQAVH.os_sqr_stitle_s1), Integer.valueOf(XbU7b.add_scan_qr_state_1));
        } else if (Intrinsics.areEqual(str, p515qq.MY3jR.SCAN_LARGE.getType())) {
            triple = new Triple(Integer.valueOf(JQAVH.os_sqr_title_s1), Integer.valueOf(JQAVH.os_sqr_stitle_s1), Integer.valueOf(XbU7b.add_scan_qr_large_state_1));
        } else if (!Intrinsics.areEqual(str, p515qq.MY3jR.PAY_GRID.getType())) {
            return;
        } else {
            triple = new Triple(Integer.valueOf(JQAVH.os_pay_grid_title_s1), Integer.valueOf(JQAVH.os_pay_grid_stitle_s1), Integer.valueOf(XbU7b.add_pay_grid_state_1));
        }
        int iIntValue = ((Number) triple.component1()).intValue();
        int iIntValue2 = ((Number) triple.component2()).intValue();
        int iIntValue3 = ((Number) triple.component3()).intValue();
        kizXFy(iIntValue, iIntValue2);
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding2 = this.binding;
        if (dialogAddWidgetBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding2 = null;
        }
        dialogAddWidgetBottomSheetBinding2.widgetTypeImageView.setImageResource(iIntValue3);
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding3 = this.binding;
        if (dialogAddWidgetBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogAddWidgetBottomSheetBinding = dialogAddWidgetBottomSheetBinding3;
        }
        dialogAddWidgetBottomSheetBinding.backgroundImageView.setImageResource(XbU7b.home_default_background);
    }

    public final void ncaY0ovd(int titleResId, int messageResId) {
        String str = getString(titleResId) + " * ";
        SpannableString spannableString = new SpannableString(str);
        Context context = getContext();
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding = null;
        if (context != null) {
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, XbU7b.home_ic_txn_success);
            int i10 = (int) (32 * getResources().getDisplayMetrics().density);
            if (drawableOsx7Pl0E != null) {
                drawableOsx7Pl0E.setBounds(0, 0, i10, i10);
            }
            if (drawableOsx7Pl0E != null) {
                spannableString.setSpan(new ImageSpan(drawableOsx7Pl0E, 0), str.length() - 2, str.length() - 1, 33);
            }
            DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding2 = this.binding;
            if (dialogAddWidgetBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogAddWidgetBottomSheetBinding2 = null;
            }
            dialogAddWidgetBottomSheetBinding2.successTitleTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
        }
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding3 = this.binding;
        if (dialogAddWidgetBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogAddWidgetBottomSheetBinding = dialogAddWidgetBottomSheetBinding3;
        }
        dialogAddWidgetBottomSheetBinding.successMessageTextView.setText(getString(messageResId));
    }

    public final void oBgel() {
        int i10 = this.skipState;
        if (i10 == 1) {
            sendCustomEvent("Skip_1_CTA");
            yhZm6();
        } else {
            if (i10 != 2) {
                return;
            }
            sendCustomEvent("Skip_2_CTA");
            yhZm6();
        }
    }

    public final void oXxpXY() {
        if (this.widgetType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetType");
        }
        sendCustomEvent("incorrect_widget");
        dismiss();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding = (DialogAddWidgetBottomSheetBinding) DataBindingUtils.getViewBindingFromView(container, inflater.inflate(GU39Hcg.dialog_add_widget_bottom_sheet, container, false));
        this.binding = dialogAddWidgetBottomSheetBinding;
        if (dialogAddWidgetBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogAddWidgetBottomSheetBinding = null;
        }
        View root = dialogAddWidgetBottomSheetBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        FragmentActivity activity = getActivity();
        HomeOSWidgetActivity homeOSWidgetActivity = activity instanceof HomeOSWidgetActivity ? (HomeOSWidgetActivity) activity : null;
        if (homeOSWidgetActivity != null) {
            homeOSWidgetActivity.finish();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        FragmentActivity activity;
        FragmentActivity activity2;
        try {
            super.onStart();
            if (this.bottomSheet != null || (activity = getActivity()) == null || activity.isFinishing() || (activity2 = getActivity()) == null || activity2.isDestroyed()) {
                return;
            }
            if (!tGEOvI2()) {
                oXxpXY();
            }
            eKMa02P();
            oBgel();
            int i10 = this.skipState;
            if (i10 != 1 && i10 != 2) {
                zECWbFJ();
                Dialog dialog = getDialog();
                if (dialog != null) {
                    dialog.show();
                }
                setColors();
                sendCustomEvent("Impression");
            }
        } catch (Exception e10) {
            ExceptionsKt.stackTraceToString(e10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Bundle arguments;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments2 = getArguments();
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding = null;
        String string2 = arguments2 != null ? arguments2.getString("deeplink") : null;
        Bundle arguments3 = getArguments();
        this.widgetState = arguments3 != null ? arguments3.getInt("net.one97.paytm.widget.DIALOG_STATE", 1) : 1;
        String str = "";
        if (string2 == null || string2.length() == 0 ? !((arguments = getArguments()) == null || (string = arguments.getString("net.one97.paytm.widget.EXTRA_WIDGET_TYPE")) == null) : (string = Uri.parse(string2).getQueryParameter("type")) != null) {
            str = string;
        }
        this.widgetType = str;
        int i10 = 0;
        if (string2 != null && string2.length() != 0) {
            try {
                String queryParameter = Uri.parse(string2).getQueryParameter("skipLevel");
                if (queryParameter != null) {
                    i10 = Integer.parseInt(queryParameter);
                }
            } catch (NumberFormatException unused) {
            }
        }
        this.skipState = i10;
        DialogAddWidgetBottomSheetBinding dialogAddWidgetBottomSheetBinding2 = this.binding;
        if (dialogAddWidgetBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogAddWidgetBottomSheetBinding = dialogAddWidgetBottomSheetBinding2;
        }
        dialogAddWidgetBottomSheetBinding.setDialog(this);
    }

    public final void sendCustomEvent(String category) {
        FragmentActivity activity = getActivity();
        HomeOSWidgetActivity homeOSWidgetActivity = activity instanceof HomeOSWidgetActivity ? (HomeOSWidgetActivity) activity : null;
        if (homeOSWidgetActivity != null) {
            String str = this.widgetType;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetType");
                Object obj = Unit.INSTANCE;
                str = obj != null ? (String) obj : "";
            }
            homeOSWidgetActivity.kbvYIwF(str, this.widgetState, category, dxmdhl6());
        }
    }

    public final boolean tGEOvI2() {
        Set setEszJ2B0a = INSTANCE.eszJ2B0a();
        String str = this.widgetType;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetType");
            str = null;
        }
        return setEszJ2B0a.contains(str);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    public final void yhZm6() {
        FragmentActivity activity;
        ComponentName componentName;
        if (Build.VERSION.SDK_INT >= 26) {
            FragmentActivity activity2 = getActivity();
            AppWidgetManager appWidgetManager = activity2 != null ? (AppWidgetManager) activity2.getSystemService(AppWidgetManager.class) : null;
            String str = this.widgetType;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetType");
                str = null;
            }
            if (Intrinsics.areEqual(str, p515qq.MY3jR.QR.getType())) {
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    componentName = new ComponentName(activity3, (Class<?>) QRWidgetProvider.class);
                } else {
                    componentName = null;
                }
            } else if (Intrinsics.areEqual(str, p515qq.MY3jR.SCAN.getType())) {
                FragmentActivity activity4 = getActivity();
                if (activity4 != null) {
                    componentName = new ComponentName(activity4, (Class<?>) SingleServiceWidgetProvider.class);
                } else {
                    componentName = null;
                }
            } else if (Intrinsics.areEqual(str, p515qq.MY3jR.SCAN_LARGE.getType())) {
                FragmentActivity activity5 = getActivity();
                if (activity5 != null) {
                    componentName = new ComponentName(activity5, (Class<?>) SingleServiceWidgetProviderTwo.class);
                } else {
                    componentName = null;
                }
            } else if (!Intrinsics.areEqual(str, p515qq.MY3jR.PAY_GRID.getType()) || (activity = getActivity()) == null) {
                componentName = null;
            } else {
                componentName = new ComponentName(activity, (Class<?>) PayGridWidgetProvider.class);
            }
            if (appWidgetManager != null && appWidgetManager.isRequestPinAppWidgetSupported()) {
                Intent intent = new Intent(getContext(), (Class<?>) HomeOSWidgetActivity.class);
                String str2 = this.widgetType;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widgetType");
                    str2 = null;
                }
                intent.putExtra("net.one97.paytm.widget.EXTRA_WIDGET_TYPE", str2);
                intent.putExtra("net.one97.paytm.widget.DIALOG_STATE", this.skipState == 2 ? 3 : 2);
                Bundle arguments = getArguments();
                intent.putExtra("deeplink", arguments != null ? arguments.getString("deeplink") : null);
                Unit unit = Unit.INSTANCE;
                PendingIntent activities = PendingIntent.getActivities(getActivity(), (int) (System.currentTimeMillis() & 268435455), new Intent[]{intent}, 67108864);
                if (componentName != null) {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putString("deeplink_source", dxmdhl6());
                        appWidgetManager.requestPinAppWidget(componentName, bundle, activities);
                    } catch (Exception unused) {
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
        }
        sendCustomEvent("Add_Widget_CTA");
        dismiss();
        FragmentActivity activity6 = getActivity();
        Intrinsics.checkNotNull(activity6, "null cannot be cast to non-null type net.one97.paytm.widget.oswidget.HomeOSWidgetActivity");
        ((HomeOSWidgetActivity) activity6).z4RQA();
        FragmentActivity activity7 = getActivity();
        Intrinsics.checkNotNull(activity7, "null cannot be cast to non-null type net.one97.paytm.widget.oswidget.HomeOSWidgetActivity");
        ((HomeOSWidgetActivity) activity7).finish();
    }

    public final void zECWbFJ() {
        if (this.widgetState == 2) {
            awwDYus();
        } else {
            nZA6mbkU();
        }
    }

    public final void zQo6G(int click) {
        if (click == 1) {
            sendCustomEvent(SFConstants.CLOSE_BUTTON);
        } else if (click == 2) {
            sendCustomEvent("Cancel_CTA");
        } else if (click == 3) {
            sendCustomEvent("Done_CTA");
        }
        dismiss();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.widget.oswidget.HomeOSWidgetActivity");
        ((HomeOSWidgetActivity) activity).finish();
    }
}
