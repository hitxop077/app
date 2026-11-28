package com.paytmbank.ppssdk.util;

import M8.AXWzg4r;
import M8.PxxW8Q1;
import M8.S9Hj6Bxi;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import epklhjf.MY3jR;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u0004\u0018\u00010\u0006J\n\u0010\u0007\u001a\u00020\u0005*\u00020\bJ\n\u0010\t\u001a\u00020\u0005*\u00020\bJ\u0012\u0010\n\u001a\u00020\u0005*\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ?\u0010\r\u001a\u00020\u0005*\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u0005*\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0012\u0010\u0017\u001a\u00020\u0005*\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J\f\u0010\u001a\u001a\u00020\u001b*\u0004\u0018\u00010\u001bJ \u0010\u001c\u001a\u00020\u0005*\u0004\u0018\u00010\u001d2\b\b\u0001\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\fJ\u001e\u0010\u001c\u001a\u00020\u0005*\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\fJ\n\u0010\t\u001a\u00020\u0005*\u00020!J\n\u0010\u0007\u001a\u00020\u0005*\u00020!¨\u0006\""}, d2 = {"Lcom/paytmbank/ppssdk/util/BankPpsExtensions;", "", "<init>", "()V", "printStackTraceIfDebug", "", "", "gone", "Landroid/view/View;", "show", "setHeight", "value", "", "setMargins", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setOrHideText", "Landroid/widget/TextView;", "txt", "", "setCTABg", "ctaType", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTATheme;", "toCamelCase", "", "showToast", "Landroid/content/Context;", "id", "length", "msg", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPpsExtensions {
    public static final int $stable = 0;
    public static final BankPpsExtensions INSTANCE = new BankPpsExtensions();

    private BankPpsExtensions() {
    }

    public static /* synthetic */ void setMargins$default(BankPpsExtensions bankPpsExtensions, View view, Integer num, Integer num2, Integer num3, Integer num4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            num2 = null;
        }
        if ((i10 & 4) != 0) {
            num3 = null;
        }
        if ((i10 & 8) != 0) {
            num4 = null;
        }
        bankPpsExtensions.setMargins(view, num, num2, num3, num4);
    }

    public static /* synthetic */ void showToast$default(BankPpsExtensions bankPpsExtensions, Context context, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        bankPpsExtensions.showToast(context, i10, i11);
    }

    public final void gone(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public final void setCTABg(TextView textView, BankPPSCTATheme ctaType) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        switch (AXWzg4r.eszJ2B0a[ctaType.ordinal()]) {
            case 1:
                textView.setBackground(MY3jR.aXYSYCVY(textView.getContext(), S9Hj6Bxi.bank_pps_bg_bank_pps_primary_white_btn));
                textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), PxxW8Q1.bank_pps_color_101010));
                return;
            case 2:
                textView.setBackground(MY3jR.aXYSYCVY(textView.getContext(), S9Hj6Bxi.bank_pps_bg_bank_pps_theme_success_btn));
                textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), PxxW8Q1.bank_pps_color_101010));
                return;
            case 3:
                textView.setBackground(MY3jR.aXYSYCVY(textView.getContext(), S9Hj6Bxi.bank_pps_bg_bank_pps_secondary_btn));
                textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), PxxW8Q1.bank_pps_color_00bcf1));
                return;
            case 4:
                textView.setBackground(MY3jR.aXYSYCVY(textView.getContext(), S9Hj6Bxi.bank_pps_share_card_bg_strip_top));
                textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), PxxW8Q1.bank_pps_color_00bcf1));
                return;
            case 5:
                textView.setBackground(null);
                textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), PxxW8Q1.bank_pps_color_00bcf1));
                return;
            case 6:
                textView.setBackground(MY3jR.aXYSYCVY(textView.getContext(), S9Hj6Bxi.bank_pps_bg_bank_pps_primary_btn));
                textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), PxxW8Q1.bank_pps_white));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setHeight(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i10;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void setMargins(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMargins(num != null ? num.intValue() : marginLayoutParams.leftMargin, num2 != null ? num2.intValue() : marginLayoutParams.topMargin, num3 != null ? num3.intValue() : marginLayoutParams.rightMargin, num4 != null ? num4.intValue() : marginLayoutParams.rightMargin);
        view.setLayoutParams(marginLayoutParams);
    }

    public final void setOrHideText(TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        CharSequence charSequenceTrim = charSequence != null ? StringsKt.trim(charSequence) : null;
        if (charSequenceTrim == null || charSequenceTrim.length() == 0) {
            gone(textView);
        } else {
            textView.setText(charSequence);
            show(textView);
        }
    }

    public final void show(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public final void showToast(Context context, int i10, int i11) {
        if (context == null) {
            return;
        }
        Toast.makeText(context, context.getString(i10), i11).show();
    }

    public final String toCamelCase(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        List<String> listSplit = new Regex(" ").split(str, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            String str2 = (String) obj2;
            sb2.append(Character.toUpperCase(str2.charAt(0)));
            String strSubstring = str2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            sb2.append(" ");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public static /* synthetic */ void showToast$default(BankPpsExtensions bankPpsExtensions, Context context, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        bankPpsExtensions.showToast(context, str, i10);
    }

    public final void gone(ShimmerFrameLayout shimmerFrameLayout) {
        Intrinsics.checkNotNullParameter(shimmerFrameLayout, "<this>");
        gone((View) shimmerFrameLayout);
        shimmerFrameLayout.zDWsfFRp();
    }

    public final void show(ShimmerFrameLayout shimmerFrameLayout) {
        Intrinsics.checkNotNullParameter(shimmerFrameLayout, "<this>");
        show((View) shimmerFrameLayout);
        shimmerFrameLayout.eLbhX59K();
    }

    public final void showToast(Context context, String msg, int i10) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (context == null) {
            return;
        }
        Toast.makeText(context, msg, i10).show();
    }

    public final void printStackTraceIfDebug(Throwable th2) {
    }
}
