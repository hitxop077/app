package Yl;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u0016\u0010(\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00101R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010'¨\u0006C"}, d2 = {"LYl/XbU7b;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onClick", "(Landroid/view/View;)V", "", "shouldShow", "zECWbFJ", "(Z)V", "Landroid/widget/RelativeLayout;", "njNibPNp", "Landroid/widget/RelativeLayout;", "wPmIc", "()Landroid/widget/RelativeLayout;", "oBgel", "(Landroid/widget/RelativeLayout;)V", "cancelMyTicketLayout", "vo5p9AUA", "dxmdhl6", "tGEOvI2", "unableToExitLayout", "gmzPK", "Z", "showCancelMyTicket", "", "zYD7SXW6", "Ljava/lang/String;", "mProductName", "xINpNt2d", "mProductVariant", "", "fdmP9GD", "I", "selectedPosition", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "vskcqLTQ", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "selectedTicket", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketQRItemModel;", "pz7TsV", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketQRItemModel;", "selectedQRCode", "dNE3s", "ticketType", "Llm/GU39Hcg;", "i2VlO", "Llm/GU39Hcg;", "gtmEventHelper", "zigsCJW", "isCancellable", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XbU7b extends p562sd.W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean showCancelMyTicket;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public p360lm.GU39Hcg gtmEventHelper;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RelativeLayout cancelMyTicketLayout;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public CJRActiveMetroTicketQRItemModel selectedQRCode;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RelativeLayout unableToExitLayout;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CJRActiveMetroTicketModel selectedTicket;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String mProductVariant;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mProductName;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean isCancellable;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int selectedPosition = -1;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int ticketType = CJRMetroUtils.eszJ2B0a.uYRSwDm();

    public static final void oXxpXY(XbU7b xbU7b) {
        Window window;
        Dialog dialog = xbU7b.getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawableResource(net.one97.paytm.recharge.JQAVH.color_translucent);
    }

    public final RelativeLayout dxmdhl6() {
        RelativeLayout relativeLayout = this.unableToExitLayout;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unableToExitLayout");
        return null;
    }

    public final void oBgel(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.cancelMyTicketLayout = relativeLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = net.one97.paytm.recharge.VVpVRy.layout_unable_to_exit;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            int i11 = net.one97.paytm.recharge.VVpVRy.cancel_my_ticket;
            if (numValueOf == null || numValueOf.intValue() != i11 || p025am.MY3jR.INSTANCE.validateIsAlreadyClicked(this)) {
                return;
            }
            dismiss();
            p360lm.GU39Hcg gU39Hcg = this.gtmEventHelper;
            if (gU39Hcg != null) {
                CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
                String strZPJpxWz = companion.zPJpxWz(this.mProductVariant);
                String strIvfTYNl = companion.ivfTYNl(this.ticketType);
                String UTILITY = Qq2TyU2J.eszJ2B0a;
                Intrinsics.checkNotNullExpressionValue(UTILITY, "UTILITY");
                p360lm.GU39Hcg.fk0tr(gU39Hcg, strZPJpxWz, "cancel_metro_qr_ticket_clicked", null, strIvfTYNl, UTILITY, null, null, 100, null);
                return;
            }
            return;
        }
        if (!p497q7.Lx1jI.eGN7m5(getContext())) {
            Context context = getContext();
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            String string = context2.getString(Gyx10a.title_connection_problem);
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            p497q7.Lx1jI.vX83xAS8(context, string, context3.getString(Gyx10a.msg_connection_problem));
            return;
        }
        if (p025am.MY3jR.INSTANCE.validateIsAlreadyClicked(this)) {
            return;
        }
        dismiss();
        p360lm.GU39Hcg gU39Hcg2 = this.gtmEventHelper;
        if (gU39Hcg2 != null) {
            CJRMetroUtils.Companion companion2 = CJRMetroUtils.eszJ2B0a;
            String strZPJpxWz2 = companion2.zPJpxWz(this.mProductVariant);
            String strIvfTYNl2 = companion2.ivfTYNl(this.ticketType);
            String UTILITY2 = Qq2TyU2J.eszJ2B0a;
            Intrinsics.checkNotNullExpressionValue(UTILITY2, "UTILITY");
            p360lm.GU39Hcg.fk0tr(gU39Hcg2, strZPJpxWz2, "unable_to_exit_station_clicked", null, strIvfTYNl2, UTILITY2, null, null, 100, null);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() == null) {
            throw new RuntimeException("Argument expected");
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("show_Cancel_option_Metro")) {
            Bundle arguments2 = getArguments();
            Boolean boolValueOf = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("show_Cancel_option_Metro", false)) : null;
            Intrinsics.checkNotNull(boolValueOf);
            this.showCancelMyTicket = boolValueOf.booleanValue();
        }
        Bundle arguments3 = getArguments();
        this.mProductName = arguments3 != null ? arguments3.getString("operator") : null;
        Bundle arguments4 = getArguments();
        this.isCancellable = arguments4 != null ? arguments4.getBoolean("is_cancellable") : false;
        Bundle arguments5 = getArguments();
        this.mProductVariant = arguments5 != null ? arguments5.getString(p497q7.SFMiYa.EXTRA_METRO_TICKET_VARIANT, null) : null;
        Bundle arguments6 = getArguments();
        this.selectedPosition = arguments6 != null ? arguments6.getInt("extra_intent_item_position", -1) : -1;
        Bundle arguments7 = getArguments();
        Serializable serializable = arguments7 != null ? arguments7.getSerializable("extra.ticket") : null;
        this.selectedTicket = serializable instanceof CJRActiveMetroTicketModel ? (CJRActiveMetroTicketModel) serializable : null;
        Bundle arguments8 = getArguments();
        Serializable serializable2 = arguments8 != null ? arguments8.getSerializable("extra.qr.code") : null;
        this.selectedQRCode = serializable2 instanceof CJRActiveMetroTicketQRItemModel ? (CJRActiveMetroTicketQRItemModel) serializable2 : null;
        this.ticketType = CJRMetroUtils.eszJ2B0a.oyaOvpOs(this.selectedTicket);
        if (getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            this.gtmEventHelper = new p360lm.GU39Hcg(context);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.clearFlags(2);
        }
        new Handler().postDelayed(new Runnable() { // from class: Yl.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.oXxpXY(this.njNibPNp);
            }
        }, 300L);
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.layout_metro_need_help_sheet, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = net.one97.paytm.recharge.VVpVRy.cancel_my_ticket;
        oBgel((RelativeLayout) view.findViewById(i10));
        tGEOvI2((RelativeLayout) view.findViewById(net.one97.paytm.recharge.VVpVRy.layout_unable_to_exit));
        if (this.showCancelMyTicket) {
            TextView textView = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.txtCancel);
            Context context = getContext();
            textView.setText(context != null ? context.getString(Gyx10a.metro_mumbai_cancel, this.mProductName) : null);
        } else {
            wPmIc().setVisibility(8);
            view.findViewById(net.one97.paytm.recharge.VVpVRy.view_divider).setVisibility(8);
        }
        ((ImageView) view.findViewById(net.one97.paytm.recharge.VVpVRy.img_dialog_close)).setOnClickListener(this);
        dxmdhl6().setOnClickListener(this);
        wPmIc().setOnClickListener(this);
        if (this.isCancellable) {
            return;
        }
        view.findViewById(net.one97.paytm.recharge.VVpVRy.view_divider).setVisibility(8);
        view.findViewById(i10).setVisibility(8);
    }

    public final void tGEOvI2(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.unableToExitLayout = relativeLayout;
    }

    public final RelativeLayout wPmIc() {
        RelativeLayout relativeLayout = this.cancelMyTicketLayout;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelMyTicketLayout");
        return null;
    }

    public final void zECWbFJ(boolean shouldShow) {
        this.showCancelMyTicket = shouldShow;
        RelativeLayout relativeLayoutWPmIc = wPmIc();
        if (relativeLayoutWPmIc != null) {
            relativeLayoutWPmIc.setVisibility(shouldShow ? 0 : 8);
        }
    }
}
