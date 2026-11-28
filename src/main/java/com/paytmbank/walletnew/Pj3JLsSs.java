package com.paytmbank.walletnew;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Pj3JLsSs extends OkJT6HP {
    public ImageView gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public LinearLayout xINpNt2d;
    public TextView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
    }

    public Pj3JLsSs(String deeplinkSource) {
        Intrinsics.checkNotNullParameter(deeplinkSource, "deeplinkSource");
        this.njNibPNp = deeplinkSource;
        this.vo5p9AUA = Pj3JLsSs.class.getSimpleName();
    }

    public static /* synthetic */ void dxmdhl6(Pj3JLsSs pj3JLsSs, String str, String str2, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        pj3JLsSs.xINpNt2d(str, str2, arrayList);
    }

    public static final void lF33E(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior.from((FrameLayout) viewFindViewById).setState(3);
    }

    public static final void oBgel(Pj3JLsSs pj3JLsSs, View view) {
        pj3JLsSs.xINpNt2d("custom_event", GAConstants.MONEY_ALREADY_DEDUCTED_OK_CLICKED, CollectionsKt.arrayListOf("add_money"));
        pj3JLsSs.dismiss();
    }

    public static final void wPmIc(Pj3JLsSs pj3JLsSs, View view) {
        pj3JLsSs.xINpNt2d("custom_event", "close_clicked", CollectionsKt.arrayListOf("add_money"));
        pj3JLsSs.dismiss();
    }

    public final void d() {
        String name;
        LinearLayout linearLayout = this.xINpNt2d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            String string = getString(KOcix7AQ.am_post_payment_already_detected_item1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (string.length() > 0) {
                linearLayout.addView(oXxpXY(string));
            }
            String string2 = getString(KOcix7AQ.am_post_payment_already_detected_item2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (string2.length() > 0) {
                linearLayout.addView(oXxpXY(string2));
            }
            String string3 = getString(KOcix7AQ.am_post_payment_already_detected_item3);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            if (string3.length() > 0) {
                linearLayout.addView(oXxpXY(string3));
            }
            if (linearLayout.getChildCount() == 0) {
                try {
                    HashMap map = new HashMap();
                    map.put(HawkEyeUtils.FILE_NAME, this.vo5p9AUA);
                    new MY3jR();
                    Method enclosingMethod = MY3jR.class.getEnclosingMethod();
                    if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                        name = "";
                    }
                    map.put(HawkEyeUtils.FUNCTION_NAME, name);
                    map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
                    map.put("origin", "LOG_DATA");
                    map.put("flowType", "WALLET_POST_TXN");
                    String string4 = getString(KOcix7AQ.am_money_already_deducted_bottom_sheet_howkeye_event);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    HawkEyeUtils.sendSilentHawkEyeEvent(GAConstants.MONEY_ALREADY_DEDUCTED_SCREEN_NAME, (HashMap<String, String>) map, string4, this.njNibPNp);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
    }

    public final View oXxpXY(String str) {
        View viewInflate = LayoutInflater.from(requireContext()).inflate(UpCEL.am_wallet_post_transaction_already_deducted_item, (ViewGroup) this.xINpNt2d, false);
        ((TextView) viewInflate.findViewById(IN53Wicu.tvPostTxnAlreadyDeducted)).setText(str);
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, G3aFYR0.p2bAppBottomSheetDialogTheme);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytmbank.walletnew.ISg1b5il
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Pj3JLsSs.lF33E(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.am_wallet_post_transaction_already_deducted_bottomsheet, viewGroup, false);
        this.gmzPK = (ImageView) viewInflate.findViewById(IN53Wicu.ivClose);
        this.zYD7SXW6 = (TextView) viewInflate.findViewById(IN53Wicu.tvOkGotIt);
        this.xINpNt2d = (LinearLayout) viewInflate.findViewById(IN53Wicu.llMoneyAlreadyDeducted);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        dxmdhl6(this, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, null, CollectionsKt.arrayListOf("add_money"), 2, null);
        if (getActivity() != null) {
            d();
        }
        ImageView imageView = this.gmzPK;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.D97MN16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Pj3JLsSs.wPmIc(this.njNibPNp, view2);
                }
            });
        }
        TextView textView = this.zYD7SXW6;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.RFUjfqf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Pj3JLsSs.oBgel(this.njNibPNp, view2);
                }
            });
        }
    }

    public final void xINpNt2d(String str, String str2, ArrayList arrayList) {
        V5yw5Kcl.uTIfLNK0(this, str, str2, arrayList, com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn(), this.njNibPNp, GAConstants.MONEY_ALREADY_DEDUCTED_SCREEN_NAME, null, 64, null);
    }
}
