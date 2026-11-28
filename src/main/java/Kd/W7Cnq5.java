package Kd;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.landingpage.databinding.MuteNotificationBottomSheetBinding;
import net.one97.paytm.utils.ROakya;
import net.one97.paytm.utils.VaiTyLF;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p229he.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0001LB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0004J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J+\u00104\u001a\u00020\u00072\u0006\u00101\u001a\u00020.2\u0006\u00102\u001a\u00020.2\n\b\u0002\u00103\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u0010\u0004R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006M"}, d2 = {"LKd/W7Cnq5;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "Lhg/AAnYcst;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onDetach", "", "getTheme", "()I", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCreate", "(Landroid/os/Bundle;)V", "LNd/W7Cnq5;", "option", "gQqCm", "(LNd/W7Cnq5;)V", "yhZm6", "cHqesYC", "awwDYus", "y2LsG", "zQo6G", "", "muteUntil", "", "tGEOvI2", "(J)Ljava/lang/String;", "eventAction", "eventLabel", "eventLabel3", "eKMa02P", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "safeDismiss", "setColors", "Lnet/one97/paytm/landingpage/databinding/MuteNotificationBottomSheetBinding;", "njNibPNp", "Lnet/one97/paytm/landingpage/databinding/MuteNotificationBottomSheetBinding;", "binding", "Lnet/one97/storefront/modal/sfcommon/Item;", "vo5p9AUA", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "LJd/LNd998w;", "gmzPK", "LJd/LNd998w;", "muteOptionsAdapter", "zYD7SXW6", "LNd/W7Cnq5;", "selectedOption", "Lhg/MY3jR;", "xINpNt2d", "Lhg/MY3jR;", "muteCallback", "fdmP9GD", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W7Cnq5 extends com.google.android.material.bottomsheet.RFQ3AA8 implements p231hg.AAnYcst {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Jd.LNd998w muteOptionsAdapter;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MuteNotificationBottomSheetBinding binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Item item;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public p231hg.MY3jR muteCallback;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Nd.W7Cnq5 selectedOption;

    /* JADX INFO: renamed from: Kd.W7Cnq5$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            Bundle bundle = new Bundle();
            bundle.putSerializable("sf_reminder_item", item);
            w7Cnq5.setArguments(bundle);
            return w7Cnq5;
        }

        public Companion() {
        }
    }

    private final void awwDYus() {
        MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding = this.binding;
        if (muteNotificationBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            muteNotificationBottomSheetBinding = null;
        }
        muteNotificationBottomSheetBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: Kd.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.eYV4OT(this.njNibPNp, view);
            }
        });
        muteNotificationBottomSheetBinding.cancelButton.setOnClickListener(new View.OnClickListener() { // from class: Kd.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.xdu68(this.njNibPNp, view);
            }
        });
        muteNotificationBottomSheetBinding.proceedButton.setOnClickListener(new View.OnClickListener() { // from class: Kd.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.sxFvHXY(this.njNibPNp, view);
            }
        });
    }

    public static final void bPMWP(W7Cnq5 w7Cnq5, DialogInterface dialogInterface) {
        if (w7Cnq5.isAdded()) {
            nZA6mbkU(w7Cnq5, "background_dismiss_clicked", "notification_bottomsheet", null, 4, null);
            w7Cnq5.safeDismiss();
        }
    }

    public static final void eYV4OT(W7Cnq5 w7Cnq5, View view) {
        nZA6mbkU(w7Cnq5, SFMiYa.APP_RATING_CROSS_BUTTON_CLICKED, "notification_bottomsheet", null, 4, null);
        w7Cnq5.safeDismiss();
    }

    public static final void kizXFy(W7Cnq5 w7Cnq5, View view) {
        if (!w7Cnq5.isAdded() || w7Cnq5.isStateSaved()) {
            return;
        }
        w7Cnq5.dismiss();
    }

    public static /* synthetic */ void nZA6mbkU(W7Cnq5 w7Cnq5, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        w7Cnq5.eKMa02P(str, str2, str3);
    }

    public static final void ncaY0ovd(final W7Cnq5 w7Cnq5, DialogInterface dialogInterface) {
        try {
            BottomSheetDialog bottomSheetDialog = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : null;
            if (bottomSheetDialog == null) {
                return;
            }
            View viewFindViewById = bottomSheetDialog.findViewById(g13xi.W7Cnq5.touch_outside);
            Context context = w7Cnq5.getContext();
            if (context != null) {
                int iResolveColor = ROakya.OVERLAY_STRONG.resolveColor(context, p229he.LNd998w.transparent, null);
                if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundColor(iResolveColor);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: Kd.XbU7b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            W7Cnq5.kizXFy(this.njNibPNp, view);
                        }
                    });
                }
            }
        } catch (Exception unused) {
        }
    }

    private final void setColors() {
        MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding = this.binding;
        if (muteNotificationBottomSheetBinding == null) {
            return;
        }
        if (muteNotificationBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            muteNotificationBottomSheetBinding = null;
        }
        Context context = muteNotificationBottomSheetBinding.getRoot().getContext();
        if (context != null) {
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding2 = this.binding;
            if (muteNotificationBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding2 = null;
            }
            muteNotificationBottomSheetBinding2.closeButton.setImageTintList(ColorStateList.valueOf(ROakya.ICON_NEUTRAL_MEDIUM.resolveColor(context, p229he.LNd998w.color_7E7E7E, null, true)));
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding3 = this.binding;
            if (muteNotificationBottomSheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding3 = null;
            }
            TextView textView = muteNotificationBottomSheetBinding3.muteInfoText;
            net.one97.paytm.profilecard.utils.AAnYcst aAnYcst = new net.one97.paytm.profilecard.utils.AAnYcst();
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding4 = this.binding;
            if (muteNotificationBottomSheetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding4 = null;
            }
            Context context2 = muteNotificationBottomSheetBinding4.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setCompoundDrawables(aAnYcst.dUI84(context2, p229he.XbU7b.home_mute_info, p497q7.LNd998w.osx7Pl0E(24), p497q7.LNd998w.osx7Pl0E(24), Integer.valueOf(ROakya.ICON_NEUTRAL_STRONG.resolveColor(context, p229he.LNd998w.white, null, false))), null, null, null);
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding5 = this.binding;
            if (muteNotificationBottomSheetBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding5 = null;
            }
            TextView textView2 = muteNotificationBottomSheetBinding5.titleText;
            ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
            int i10 = p229he.LNd998w.color_101010;
            textView2.setTextColor(rOakya.resolveColor(context, i10, null, false));
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding6 = this.binding;
            if (muteNotificationBottomSheetBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding6 = null;
            }
            muteNotificationBottomSheetBinding6.descriptionText.setTextColor(rOakya.resolveColor(context, i10, null, false));
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding7 = this.binding;
            if (muteNotificationBottomSheetBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding7 = null;
            }
            TextView textView3 = muteNotificationBottomSheetBinding7.muteInfoText;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            textView3.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : ROakya.BACKGROUND_NOTICE_WEAK.resolveColor(context, SFSColorUtils.getParsedColor("FFF8E1", context), null, true), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(6), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding8 = this.binding;
            if (muteNotificationBottomSheetBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding8 = null;
            }
            muteNotificationBottomSheetBinding8.muteInfoText.setTextColor(rOakya.resolveColor(context, p229he.LNd998w.color_75p_101010, null, false));
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding9 = this.binding;
            if (muteNotificationBottomSheetBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding9 = null;
            }
            AppCompatButton appCompatButton = muteNotificationBottomSheetBinding9.cancelButton;
            ROakya rOakya2 = ROakya.BACKGROUND_NEUTRAL_INVERSE;
            int i11 = p229he.LNd998w.color_00B8F5;
            appCompatButton.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : rOakya2.resolveColor(context, i11, null, false), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(40), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : ROakya.BORDER_PRIMARY_STRONG.resolveColor(context, i11, null, false), (96 & 16) == 0 ? p497q7.LNd998w.osx7Pl0E(1) : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding10 = this.binding;
            if (muteNotificationBottomSheetBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding10 = null;
            }
            muteNotificationBottomSheetBinding10.cancelButton.setTextColor(ROakya.TEXT_PRIMARY_STRONG.resolveColor(context, i11, null, false));
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding11 = this.binding;
            if (muteNotificationBottomSheetBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding11 = null;
            }
            AppCompatButton appCompatButton2 = muteNotificationBottomSheetBinding11.proceedButton;
            ROakya rOakya3 = ROakya.TEXT_UNIVERSAL_LIGHT;
            int i12 = p229he.LNd998w.color_FFFFFF;
            appCompatButton2.setTextColor(rOakya3.resolveColor(context, i12, null, false));
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding12 = this.binding;
            if (muteNotificationBottomSheetBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding12 = null;
            }
            muteNotificationBottomSheetBinding12.proceedButton.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : ROakya.BACKGROUND_PRIMARY_STRONG.resolveColor(context, i11, null, false), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(40), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding13 = this.binding;
            if (muteNotificationBottomSheetBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding13 = null;
            }
            muteNotificationBottomSheetBinding13.muteNotificationBottomSheet.setBackgroundTintList(ColorStateList.valueOf(ROakya.SURFACE_2.resolveColor(context, i12, null, false)));
        }
    }

    public static final void sxFvHXY(W7Cnq5 w7Cnq5, View view) {
        w7Cnq5.zQo6G();
    }

    public static final void xdu68(W7Cnq5 w7Cnq5, View view) {
        nZA6mbkU(w7Cnq5, "cancel_clicked", "notification_bottomsheet", null, 4, null);
        w7Cnq5.safeDismiss();
    }

    public final void cHqesYC() {
        int[] intArray;
        String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(requireContext(), "pay_notif_mute_hr");
        if (strOZ7qYn == null) {
            strOZ7qYn = "[8]";
        }
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim(strOZ7qYn, '[', ']'), new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt.trim((CharSequence) it2.next()).toString())));
            }
            intArray = CollectionsKt.toIntArray(arrayList);
        } catch (Exception unused) {
            intArray = new int[]{Integer.parseInt("8")};
        }
        this.muteOptionsAdapter = new Jd.LNd998w(net.one97.paytm.homepage.utils.W7Cnq5.eszJ2B0a.aXYSYCVY(intArray, getContext()), this);
        MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding = this.binding;
        if (muteNotificationBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            muteNotificationBottomSheetBinding = null;
        }
        RecyclerView recyclerView = muteNotificationBottomSheetBinding.muteOptionsRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Jd.LNd998w lNd998w = this.muteOptionsAdapter;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("muteOptionsAdapter");
            lNd998w = null;
        }
        recyclerView.setAdapter(lNd998w);
        recyclerView.setItemAnimator(null);
    }

    public final void eKMa02P(String eventAction, String eventLabel, String eventLabel3) {
        VaiTyLF.MY3jR mY3jR = VaiTyLF.eszJ2B0a;
        Context context = getContext();
        Item item = this.item;
        String str = item != null ? item.getmId() : null;
        Item item2 = this.item;
        VaiTyLF.MY3jR.aXYSYCVY(mY3jR, context, eventAction, "/", eventLabel, "/", "header-notification", str, item2 != null ? item2.getItemType() : null, null, eventLabel3, null, 1280, null);
    }

    @Override // p231hg.AAnYcst
    public void gQqCm(Nd.W7Cnq5 option) {
        Intrinsics.checkNotNullParameter(option, "option");
        Objects.toString(option);
        this.selectedOption = option;
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return Lx1jI.TransparentBottomSheetDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof p231hg.MY3jR) {
            this.muteCallback = (p231hg.MY3jR) context;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("sf_reminder_item") : null;
        this.item = serializable instanceof Item ? (Item) serializable : null;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
        behavior.setState(3);
        behavior.setSkipCollapsed(true);
        behavior.setFitToContents(true);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Kd.N1vNRFSd
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                W7Cnq5.ncaY0ovd(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        MuteNotificationBottomSheetBinding muteNotificationBottomSheetBindingInflate = MuteNotificationBottomSheetBinding.inflate(inflater, container, false);
        this.binding = muteNotificationBottomSheetBindingInflate;
        if (muteNotificationBottomSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            muteNotificationBottomSheetBindingInflate = null;
        }
        View root = muteNotificationBottomSheetBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.muteCallback = null;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        p231hg.MY3jR mY3jR = this.muteCallback;
        if (mY3jR != null) {
            mY3jR.hFmLjv();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        yhZm6();
        awwDYus();
        y2LsG();
        nZA6mbkU(this, "notification_bottomsheet_impression", "notification_bottomsheet", null, 4, null);
        cHqesYC();
        setColors();
    }

    public final void safeDismiss() {
        if (isAdded()) {
            try {
                try {
                    dismiss();
                } catch (Exception unused) {
                    dismissAllowingStateLoss();
                }
            } catch (Exception unused2) {
            }
        }
    }

    public final String tGEOvI2(long muteUntil) {
        if (muteUntil == -1) {
            return "Always Muted";
        }
        return "Until " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(muteUntil));
    }

    public final void y2LsG() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: Kd.LNd998w
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    W7Cnq5.bPMWP(this.njNibPNp, dialogInterface);
                }
            });
        }
    }

    public final void yhZm6() {
        Context context = getContext();
        if (context != null) {
            String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(context) ? p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "muteLogoImageDark") : p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "muteNotiLogoImage");
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, p229he.XbU7b.picasso_default_placeholder);
            if (drawableOsx7Pl0E != null) {
                drawableOsx7Pl0E.setTint(ROakya.BACKGROUND_OFFSET_1_WEAK.resolveColor(context, p229he.LNd998w.color_FFFFFF, null));
            }
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRAB0u11 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), strOZ7qYn, null, 2, null).aB0u11(drawableOsx7Pl0E);
            MuteNotificationBottomSheetBinding muteNotificationBottomSheetBinding = this.binding;
            if (muteNotificationBottomSheetBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                muteNotificationBottomSheetBinding = null;
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRAB0u11, muteNotificationBottomSheetBinding.bannerImage, null, 2, null);
        }
    }

    public final void zQo6G() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Objects.toString(this.selectedOption);
        Objects.toString(this.selectedOption);
        Nd.W7Cnq5 w7Cnq5 = this.selectedOption;
        eKMa02P("proceed_clicked", "notification_bottomsheet", String.valueOf(w7Cnq5 != null ? Integer.valueOf(w7Cnq5.eszJ2B0a()) : null));
        Nd.W7Cnq5 w7Cnq6 = this.selectedOption;
        Integer numValueOf = w7Cnq6 != null ? Integer.valueOf(w7Cnq6.eszJ2B0a()) : null;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            jCurrentTimeMillis = -1;
        } else if (numValueOf != null) {
            Nd.W7Cnq5 w7Cnq7 = this.selectedOption;
            jCurrentTimeMillis += w7Cnq7 != null ? ((long) w7Cnq7.eszJ2B0a()) * ((long) 3600000) : 0L;
        }
        Context context = getContext();
        if (context != null) {
            C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.HOME).nyeBEo("paymentNotificationMute", jCurrentTimeMillis, true);
            tGEOvI2(jCurrentTimeMillis);
        }
        safeDismiss();
    }
}
