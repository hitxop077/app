package com.paytmbank.walletnew;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/paytmbank/walletnew/N1vNRFSd;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "njNibPNp", "Ljava/lang/String;", "subHeader", "vo5p9AUA", "convenienceFee", "gmzPK", "gstCharge", "zYD7SXW6", "totalFeeAmount", "xINpNt2d", "gstpercentage", "Landroidx/constraintlayout/widget/ConstraintLayout;", "fdmP9GD", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clAmountLayout", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final ConstraintLayout clAmountLayout;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String gstCharge;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String subHeader;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String convenienceFee;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String gstpercentage;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String totalFeeAmount;

    public N1vNRFSd() {
        View view = getView();
        this.clAmountLayout = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.clAmountLayout) : null;
    }

    public static final void lF33E(N1vNRFSd n1vNRFSd, View view) {
        n1vNRFSd.dismiss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, G3aFYR0.AppBottomSheetDialogTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.subHeader = arguments.getString("subHeader");
            this.convenienceFee = arguments.getString("conveniencefee");
            this.gstCharge = arguments.getString("gstCharge");
            this.totalFeeAmount = arguments.getString("totalFeeAmount");
            this.gstpercentage = arguments.getString("gstPercentage");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.fragment_charges_bottom_sheet, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(IN53Wicu.bacgroundbtmSheet);
        TextView textView = (TextView) view.findViewById(IN53Wicu.tvSubHeader);
        TextView textView2 = (TextView) view.findViewById(IN53Wicu.tvTcAmt);
        TextView textView3 = (TextView) view.findViewById(IN53Wicu.tvChargesBreakup);
        TextView textView4 = (TextView) view.findViewById(IN53Wicu.tvConvenienceFeeAmount);
        TextView textView5 = (TextView) view.findViewById(IN53Wicu.tvConvenienceFee);
        TextView textView6 = (TextView) view.findViewById(IN53Wicu.tvGSTAmount);
        TextView textView7 = (TextView) view.findViewById(IN53Wicu.tvGST);
        ImageView imageView = (ImageView) view.findViewById(IN53Wicu.ivClose);
        String str3 = this.convenienceFee;
        if ((str3 == null || StringsKt.isBlank(str3)) && (((str = this.totalFeeAmount) == null || StringsKt.isBlank(str)) && ((str2 = this.gstCharge) == null || StringsKt.isBlank(str2)))) {
            ConstraintLayout constraintLayout2 = this.clAmountLayout;
            if (constraintLayout2 != null) {
                HPlog.ivfTYNl(constraintLayout2);
            }
        } else {
            ConstraintLayout constraintLayout3 = this.clAmountLayout;
            if (constraintLayout3 != null) {
                HPlog.dUI84(constraintLayout3, false, 1, null);
            }
        }
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setBackgroundColor(0);
        constraintLayout.setBackgroundResource(VxC6IxVA.bg_bottom_sheet);
        Intrinsics.checkNotNull(textView7);
        V5yw5Kcl.ivfTYNl(textView7, this.gstpercentage, this.gstCharge, "GST");
        Intrinsics.checkNotNull(textView);
        V5yw5Kcl.eLbhX59K(textView, this.subHeader);
        Intrinsics.checkNotNull(textView2);
        V5yw5Kcl.eLbhX59K(textView2, V5yw5Kcl.eszJ2B0a(this.totalFeeAmount));
        Intrinsics.checkNotNull(textView4);
        String str4 = this.convenienceFee;
        Intrinsics.checkNotNull(textView5);
        V5yw5Kcl.zDWsfFRp(textView4, str4, textView5);
        Intrinsics.checkNotNull(textView6);
        V5yw5Kcl.zDWsfFRp(textView6, this.gstCharge, textView7);
        String str5 = this.totalFeeAmount;
        if (str5 == null || StringsKt.isBlank(str5)) {
            Intrinsics.checkNotNull(textView3);
            HPlog.ivfTYNl(textView3);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                N1vNRFSd.lF33E(this.njNibPNp, view2);
            }
        });
    }
}
