package net.one97.paytm.upi.common.util;

import Io.MandateItem;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ TextView eszJ2B0a;

        public MY3jR(TextView textView, String str) {
            this.eszJ2B0a = textView;
            this.aXYSYCVY = str;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(this.eszJ2B0a);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.setText(ZTkvew3.egsKh(net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(this.aXYSYCVY)));
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(this.eszJ2B0a);
        }
    }

    public static final void aXYSYCVY(LottieAnimationView view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z10) {
            net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(view);
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
            net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(view);
        }
    }

    public static final void dUI84(ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        net.one97.paytm.pluginupi.common.utils.VVpVRy.aNB31q(imageView, str, imageView.getContext(), "TPAP_UPI", "");
    }

    public static final void eLbhX59K(LottieAnimationView view, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!z10) {
            view.setVisibility(8);
            net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(view);
            return;
        }
        if (z11 && p497q7.LNd998w.akPTh9t().booleanValue()) {
            net.one97.paytm.pluginupi.common.utils.SFMiYa.eszJ2B0a.eszJ2B0a(view);
        } else {
            net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(view);
        }
        view.setVisibility(0);
    }

    public static final void eszJ2B0a(View view, Go.AAnYcst bindingUiModel) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(bindingUiModel, "bindingUiModel");
        String strOsx7Pl0E = bindingUiModel.osx7Pl0E();
        if (strOsx7Pl0E == null || StringsKt.isBlank(strOsx7Pl0E)) {
            view.setEnabled(true);
            view.setAlpha(1.0f);
        } else {
            view.setEnabled(false);
            view.setAlpha(0.6f);
        }
    }

    public static final void ivfTYNl(ImageView imageView, String str, String str2, TextView textView, Integer num) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str2 == null || StringsKt.isBlank(str2) || textView == null) {
            return;
        }
        Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(str2 == null ? "" : str2);
        int iIntValue = ((Number) pairZDWsfFRp.component1()).intValue();
        int iIntValue2 = ((Number) pairZDWsfFRp.component2()).intValue();
        if (str == null || str.length() == 0) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).bJd1xA("TPAP_MONEYTRANSFER", "/money-transfer-home"), new ColorDrawable(iIntValue), null, 2, null).aB0u11(new ColorDrawable(iIntValue)).oZ7qYn(), imageView, null, 2, null);
            textView.setText(ZTkvew3.egsKh(net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(str2)));
            textView.setTextColor(iIntValue2);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(textView);
            return;
        }
        textView.setText(ZTkvew3.egsKh(net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(str2)));
        textView.setTextColor(iIntValue2);
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(textView);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context2 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2).bJd1xA("TPAP_MONEYTRANSFER", "/money-transfer-home"), str, null, 2, null).aB0u11(new ColorDrawable(iIntValue)).oZ7qYn().gbFHS2(imageView, new MY3jR(textView, str2));
    }

    public static final void oZ7qYn(TextView textView, String str, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        textView.setText(!TextUtils.isEmpty(str2) ? str2 : "");
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.FAILED_EXECUTION_EXPIRED.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_icon_failed, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.failure_color));
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.COMPLETED.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.default_status_color));
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.EXPIRED.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_icon_expired, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.default_status_color));
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.CANCELLED.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.DECLINED.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_icon_cancel, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.default_status_color));
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_CANCELLATION.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_DECLINE.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_status_pending_16, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.pending_color));
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_EXECUTE.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_UPDATE.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_CREATE.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_status_pending_16, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.pending_color));
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.FAILED_EXECUTION_ACTIVE.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_icon_failed, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.failure_color));
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.FAILED_UPDATE_ACTIVE.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_icon_failed, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.failure_color));
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.FAILED_REVOKE_ACTIVE.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_icon_failed, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.failure_color));
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.FAILED_CREATE.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_icon_failed, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.failure_color));
            if (TextUtils.isEmpty(str2)) {
                textView.setText(textView.getContext().getString(net.one97.paytm.upi.Gyx10a.failed_mandate));
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(textView);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, Hj.N1vNRFSd.PAUSED.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_pause_16dp, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.default_status_color));
            return;
        }
        if (!Intrinsics.areEqual(str, Hj.N1vNRFSd.ACTIVE.getStatus())) {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.ic_status_pending_16, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.pending_color));
            if (TextUtils.isEmpty(str2)) {
                textView.setText(textView.getContext().getString(net.one97.paytm.upi.Gyx10a.pending_mandate));
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(textView);
                return;
            }
            return;
        }
        if (z10) {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.default_status_color));
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(net.one97.paytm.upi.Lx1jI.upi_ic_recurring, 0, 0, 0);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.upi.HicDZW.pending_color));
            textView.setText(net.one97.paytm.upi.Gyx10a.active_mandate_automatic_txt);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(textView);
        }
    }

    public static final void osx7Pl0E(ImageView iv, String str, Drawable placeHolder, Drawable error, TextView nameInitialTv, String str2, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(nameInitialTv, "nameInitialTv");
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(iv);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(nameInitialTv);
            return;
        }
        if (num2 != null) {
            iv.setImageResource(num2.intValue());
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(nameInitialTv);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(nameInitialTv);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = iv.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), str, null, 2, null).aB0u11(placeHolder).zPJpxWz(error).oZ7qYn(), iv, null, 2, null);
            return;
        }
        Resources resources = iv.getResources();
        int i10 = net.one97.paytm.upi.JQAVH.dimen_64dp;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(MathKt.roundToInt(resources.getDimension(i10)), MathKt.roundToInt(iv.getResources().getDimension(i10)), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (num == null || num.intValue() == -1) {
            canvas.drawColor(ZTkvew3.rtsRj()[Random.INSTANCE.nextInt(ZTkvew3.rtsRj().length)]);
        } else {
            canvas.drawColor(num.intValue());
        }
        kvnq9ju.LNd998w lNd998wEszJ2B0a = kvnq9ju.N1vNRFSd.eszJ2B0a(iv.getResources(), bitmapCreateBitmap);
        Intrinsics.checkNotNullExpressionValue(lNd998wEszJ2B0a, "create(...)");
        lNd998wEszJ2B0a.ivfTYNl(true);
        iv.setImageDrawable(lNd998wEszJ2B0a);
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(nameInitialTv);
        nameInitialTv.setText(ZTkvew3.egsKh(net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(str2)));
        nameInitialTv.setElevation(iv.getContext().getResources().getDimension(net.one97.paytm.upi.JQAVH.dimen_8dp));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void qLLw0g(TextView textView, Bo.AAnYcst mandateConfirmationUiModel, Hj.LNd998w requestSource) {
        String strOFBLnx7;
        String strOFBLnx8;
        String string;
        Spanned spannedF4bPf;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(mandateConfirmationUiModel, "mandateConfirmationUiModel");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        String strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(mandateConfirmationUiModel.getAmount());
        String string2 = "";
        String str = (!mandateConfirmationUiModel.getIsFromDeepLinkOrQR() ? (strOFBLnx7 = UpiUtilsKT.eszJ2B0a.oFBLnx7(mandateConfirmationUiModel.getStartDate())) == null : (strOFBLnx7 = UpiUtilsKT.eszJ2B0a.gbFHS2(mandateConfirmationUiModel.getStartDate())) == null) ? strOFBLnx7 : "";
        String str2 = (!mandateConfirmationUiModel.getIsFromDeepLinkOrQR() ? (strOFBLnx8 = UpiUtilsKT.eszJ2B0a.oFBLnx7(mandateConfirmationUiModel.getEndDate())) == null : (strOFBLnx8 = UpiUtilsKT.eszJ2B0a.gbFHS2(mandateConfirmationUiModel.getEndDate())) == null) ? strOFBLnx8 : "";
        if (Intrinsics.areEqual(mandateConfirmationUiModel.getAmountRule(), "MAX")) {
            string = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.label_upi_mandate_upto);
            Intrinsics.checkNotNull(string);
        } else {
            string = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.label_upi_for);
            Intrinsics.checkNotNull(string);
        }
        String str3 = string;
        String recurrencePattern = mandateConfirmationUiModel.getRecurrencePattern();
        if (recurrencePattern != null) {
            switch (recurrencePattern.hashCode()) {
                case -1738378111:
                    if (recurrencePattern.equals("WEEKLY")) {
                        string2 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.lable_every_week);
                    }
                    break;
                case -1681232246:
                    if (recurrencePattern.equals("YEARLY")) {
                        string2 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.lable_every_yearly);
                    }
                    break;
                case 64808441:
                    if (recurrencePattern.equals("DAILY")) {
                        string2 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.lable_daily);
                    }
                    break;
                case 1134556285:
                    if (recurrencePattern.equals("HALFYEARLY")) {
                        string2 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.lable_every_six_month);
                    }
                    break;
                case 1271097434:
                    if (recurrencePattern.equals("FORTNIGHTLY")) {
                        string2 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.lable_every_for_nightly);
                    }
                    break;
                case 1297843654:
                    if (recurrencePattern.equals("BIMONTHLY")) {
                        string2 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.lable_every_two_month);
                    }
                    break;
                case 1720567065:
                    if (recurrencePattern.equals("QUARTERLY")) {
                        string2 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.lable_every_four_month);
                    }
                    break;
                case 1896178312:
                    if (recurrencePattern.equals("ASPRESENTED")) {
                        string2 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.label_as_presented);
                    }
                    break;
                case 1954618349:
                    if (recurrencePattern.equals("MONTHLY")) {
                        string2 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.lable_every_month);
                    }
                    break;
            }
        }
        String str4 = string2;
        Intrinsics.checkNotNull(str4);
        if (mandateConfirmationUiModel.getIsFromDeepLinkOrQR()) {
            String string3 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.view_detail_message, net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(mandateConfirmationUiModel.getPayeeName()), str3, strCeTXybVl, str4, str, str2);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            spannedF4bPf = ExtensionsKt.f4bPf(string3);
        } else if (requestSource == Hj.LNd998w.INTENT) {
            String string4 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.view_detail_intent_message, net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(mandateConfirmationUiModel.getPayeeName()), str3, strCeTXybVl, str4);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            spannedF4bPf = ExtensionsKt.f4bPf(string4);
        } else {
            String string5 = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.view_detail_message, net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(mandateConfirmationUiModel.getPayeeName()), str3, strCeTXybVl, str4, str, str2);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            spannedF4bPf = ExtensionsKt.f4bPf(string5);
        }
        textView.setText(spannedF4bPf);
    }

    public static final void rjljd6i(TextView textView, Spannable spannable) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannable);
    }

    public static final void zDWsfFRp(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public static final void zPJpxWz(TextView textView, MandateItem mandateItem) {
        String state;
        String string;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (mandateItem == null || mandateItem.checkIsIpoTxn() || (state = mandateItem.getState()) == null || StringsKt.isBlank(state)) {
            return;
        }
        String state2 = mandateItem.getState();
        if (Intrinsics.areEqual(state2, Hj.N1vNRFSd.FAILED_EXECUTION_EXPIRED.getStatus()) || Intrinsics.areEqual(state2, Hj.N1vNRFSd.FAILED_EXECUTION_ACTIVE.getStatus()) || Intrinsics.areEqual(state2, Hj.N1vNRFSd.FAILED_UPDATE_ACTIVE.getStatus()) || Intrinsics.areEqual(state2, Hj.N1vNRFSd.FAILED_REVOKE_ACTIVE.getStatus()) || Intrinsics.areEqual(state2, Hj.N1vNRFSd.FAILED_CREATE.getStatus())) {
            textView.setText(textView.getContext().getString(net.one97.paytm.upi.Gyx10a.mandate_failed_desc_text));
            return;
        }
        if (Intrinsics.areEqual(state2, Hj.N1vNRFSd.EXPIRED.getStatus())) {
            textView.setText(textView.getContext().getString(net.one97.paytm.upi.Gyx10a.mandate_expired_desc_text, UpiUtilsKT.eszJ2B0a.oFBLnx7(mandateItem.getValidityEndDate())));
            return;
        }
        if (Intrinsics.areEqual(state2, Hj.N1vNRFSd.PAUSED.getStatus())) {
            String strOFBLnx7 = UpiUtilsKT.eszJ2B0a.oFBLnx7(mandateItem.getPauseEndDate());
            if (strOFBLnx7 != null) {
                textView.setText(textView.getContext().getString(net.one97.paytm.upi.Gyx10a.mandate_paused_desc_text, strOFBLnx7));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(mandateItem.getRecurrence(), "DAILY")) {
            Context context = textView.getContext();
            int i10 = net.one97.paytm.upi.Gyx10a.upi_scheduled_mandate_validity_message_daily;
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            string = context.getString(i10, upiUtilsKT.oFBLnx7(mandateItem.getValidityStartDate()), upiUtilsKT.oFBLnx7(mandateItem.getValidityEndDate()));
        } else {
            string = textView.getContext().getString(net.one97.paytm.upi.Gyx10a.upi_scheduled_mandate_validity_message, Oo.MY3jR.eszJ2B0a.eLbhX59K(textView.getContext(), mandateItem.getRecurrenceRule(), mandateItem.getRecurrence(), mandateItem.getRecurrenceType(), mandateItem.getValidityStartDate()), UpiUtilsKT.eszJ2B0a.oFBLnx7(mandateItem.getValidityEndDate()));
        }
        textView.setText(string);
    }
}
