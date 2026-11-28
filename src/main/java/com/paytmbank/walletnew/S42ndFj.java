package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class S42ndFj extends RecyclerView.GMtmhHQ {
    public final UHllT gmzPK;
    public final J0 njNibPNp;
    public final x0 vo5p9AUA;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[IGmZk.values().length];
            try {
                iArr[IGmZk.TO_WALLET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IGmZk.TO_GIFTVOUCHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ClickableSpan {
        public N1vNRFSd() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            UHllT.MY3jR.eszJ2B0a(S42ndFj.this.yiLiUsMh(), "custom_event", GAConstants.AAM_SETTINGS_CLICKED, CollectionsKt.arrayListOf("AAM Settings"), null, 8, null);
            c.eszJ2B0a.c1pvtY(S42ndFj.this.itemView.getContext());
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(S42ndFj.this.itemView.getContext(), GOEop.color_00b8f5));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ClickableSpan {
        public W7Cnq5() {
        }

        /* JADX WARN: Code duplicated, block: B:19:0x004f  */
        /* JADX WARN: Code duplicated, block: B:21:0x005b  */
        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            double d10;
            Activity activityA;
            Intrinsics.checkNotNullParameter(view, "view");
            if (TextUtils.isEmpty(S42ndFj.this.aNB31q())) {
                d10 = 0.0d;
            } else {
                try {
                    d10 = Double.parseDouble(S42ndFj.this.aNB31q());
                } catch (NumberFormatException e10) {
                    e10.printStackTrace();
                    d10 = 0.0d;
                }
            }
            String strU = S42ndFj.this.yiLiUsMh().u();
            if (strU == null || !strU.equals(RsBhoBTN.PAYTM_PRIME_WALLET.toString())) {
                x0 x0VarWZvYQ = S42ndFj.this.wZvYQ();
                if ((x0VarWZvYQ != null ? x0VarWZvYQ.f65E22u() : 0.0d) >= d10) {
                    activityA = S42ndFj.this.yiLiUsMh().a();
                    if (activityA != null) {
                        S42ndFj.this.yiLiUsMh().nCkWf(activityA);
                    }
                } else {
                    S42ndFj.this.yiLiUsMh().d(S42ndFj.this.aNB31q());
                }
            } else {
                activityA = S42ndFj.this.yiLiUsMh().a();
                if (activityA != null) {
                    S42ndFj.this.yiLiUsMh().nCkWf(activityA);
                }
            }
            UHllT.MY3jR.eszJ2B0a(S42ndFj.this.yiLiUsMh(), "custom_event", GAConstants.GV_KNOW_MORE_CLICKED, CollectionsKt.arrayListOf("Know More"), null, 8, null);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(S42ndFj.this.itemView.getContext(), GOEop.color_00b8f5));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S42ndFj(J0 binding, x0 x0Var, UHllT listener) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = binding;
        this.vo5p9AUA = x0Var;
        this.gmzPK = listener;
        this.zYD7SXW6 = S42ndFj.class.getSimpleName();
    }

    public static final void akPTh9t(S42ndFj s42ndFj, View view) {
        s42ndFj.gmzPK.p();
    }

    public static final void eTQUrp(AddMoneyItem addMoneyItem, S42ndFj s42ndFj, View view) {
        if (addMoneyItem.getOfferDeeplink().length() > 0) {
            IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
            Context context = s42ndFj.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            addMoneyListener.checkDeepLinking(context, addMoneyItem.getOfferDeeplink());
            s42ndFj.gmzPK.ytgMq(addMoneyItem.getOfferName(), addMoneyItem.getOfferCtCampaignId(), addMoneyItem.getOfferBannerId(), addMoneyItem.getOfferId());
        }
    }

    public static final void fk0tr(S42ndFj s42ndFj, AmSuggestionAmount amSuggestionAmount, String str, View view) {
        String name;
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        String str2 = str;
        UHllT.MY3jR.eszJ2B0a(s42ndFj.gmzPK, "custom_event", GAConstants.SUGGESTIVE_AMOUNT_CLICKED, CollectionsKt.arrayListOf("", amSuggestionAmount.getDisplayValue(), "", "", amSuggestionAmount.getCtCampaignId(), amSuggestionAmount.getBannerId(), amSuggestionAmount.getId()), null, 8, null);
        x0 x0Var = s42ndFj.vo5p9AUA;
        Double dValueOf = null;
        IGmZk iGmZk = (x0Var == null || (afGFIAUahdTd = x0Var.uahdTd()) == null) ? null : (IGmZk) afGFIAUahdTd.getValue();
        int i10 = iGmZk == null ? -1 : MY3jR.eszJ2B0a[iGmZk.ordinal()];
        if (i10 == 1) {
            String strANB31q = s42ndFj.aNB31q();
            if (strANB31q == null || strANB31q.length() == 0) {
                x0 x0Var2 = s42ndFj.vo5p9AUA;
                Intrinsics.checkNotNull(str2);
                if (!((Boolean) x0Var2.pOWyalWZ(str2).getFirst()).booleanValue()) {
                    str2 = null;
                }
                if (str2 != null) {
                    s42ndFj.njNibPNp.f2493d.setText(c.eszJ2B0a.ivfTYNl(str2));
                    return;
                }
                return;
            }
            x0 x0Var3 = s42ndFj.vo5p9AUA;
            Double doubleOrNull = StringsKt.toDoubleOrNull(s42ndFj.aNB31q());
            if (doubleOrNull != null) {
                double dDoubleValue = doubleOrNull.doubleValue();
                Double doubleOrNull2 = StringsKt.toDoubleOrNull(amSuggestionAmount.getValue());
                dValueOf = Double.valueOf(dDoubleValue + (doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d));
            }
            if (((Boolean) x0Var3.pOWyalWZ(String.valueOf(dValueOf)).getFirst()).booleanValue()) {
                s42ndFj.sVizei(amSuggestionAmount);
                return;
            }
            return;
        }
        if (i10 != 2) {
            String str3 = s42ndFj.zYD7SXW6;
            new AAnYcst();
            Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str3, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "addSuggestiveAmountView else block", "");
            return;
        }
        String strANB31q2 = s42ndFj.aNB31q();
        if (strANB31q2 == null || strANB31q2.length() == 0) {
            x0 x0Var4 = s42ndFj.vo5p9AUA;
            Intrinsics.checkNotNull(str2);
            if (!((Boolean) x0Var4.kYt7w(str2).getFirst()).booleanValue()) {
                str2 = null;
            }
            if (str2 != null) {
                s42ndFj.njNibPNp.f2493d.setText(c.eszJ2B0a.ivfTYNl(str2));
                return;
            }
            return;
        }
        x0 x0Var5 = s42ndFj.vo5p9AUA;
        Double doubleOrNull3 = StringsKt.toDoubleOrNull(s42ndFj.aNB31q());
        if (doubleOrNull3 != null) {
            double dDoubleValue2 = doubleOrNull3.doubleValue();
            Double doubleOrNull4 = StringsKt.toDoubleOrNull(amSuggestionAmount.getValue());
            dValueOf = Double.valueOf(dDoubleValue2 + (doubleOrNull4 != null ? doubleOrNull4.doubleValue() : 0.0d));
        }
        if (((Boolean) x0Var5.kYt7w(String.valueOf(dValueOf)).getFirst()).booleanValue()) {
            s42ndFj.sVizei(amSuggestionAmount);
        }
    }

    public static final void htsFy(S42ndFj s42ndFj, View view) {
        x0 x0Var = s42ndFj.vo5p9AUA;
        if (x0Var != null ? Intrinsics.areEqual(x0Var.fRUMnd(), Boolean.FALSE) : false) {
            x0 x0Var2 = s42ndFj.vo5p9AUA;
            if (x0Var2 != null) {
                x0Var2.ewis9(true);
            }
            x0 x0Var3 = s42ndFj.vo5p9AUA;
            if (x0Var3 != null) {
                x0Var3.ytuWpJ(true);
            }
            s42ndFj.gmzPK.q();
        }
    }

    public static final void jNLC3lHE(S42ndFj s42ndFj, View view) {
        s42ndFj.gmzPK.p();
    }

    public static final void jdF33N(S42ndFj s42ndFj, EditText editText) {
        try {
            Activity activityA = s42ndFj.gmzPK.a();
            Object systemService = activityA != null ? activityA.getSystemService("input_method") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(editText, 1);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static final void m7KrVcu(S42ndFj s42ndFj, View view) {
        UHllT uHllT = s42ndFj.gmzPK;
        String strT = uHllT.t();
        if (strT == null) {
            strT = "";
        }
        UHllT.MY3jR.eszJ2B0a(uHllT, "custom_event", GAConstants.PROMO_CODE_REMOVED, null, MapsKt.mapOf(new Pair(GAConstants.PULSE_HC1, strT)), 4, null);
        s42ndFj.f4bPf(false, "", "");
        x0 x0Var = s42ndFj.vo5p9AUA;
        if (x0Var != null) {
            x0Var.n40GqHTQ();
        }
        s42ndFj.gmzPK.a((String) null);
    }

    public static final void nyeBEo(S42ndFj s42ndFj, View view) {
        Pair pairPOWyalWZ;
        x0 x0Var = s42ndFj.vo5p9AUA;
        if (x0Var != null) {
            x0Var.ytuWpJ(false);
        }
        x0 x0Var2 = s42ndFj.vo5p9AUA;
        if (x0Var2 == null || (pairPOWyalWZ = x0Var2.pOWyalWZ(s42ndFj.aNB31q())) == null || !((Boolean) pairPOWyalWZ.getFirst()).booleanValue()) {
            return;
        }
        s42ndFj.gmzPK.handlePromoClick(s42ndFj.aNB31q());
    }

    public static final void pXVfQS(S42ndFj s42ndFj, View view) {
        UHllT.MY3jR.eszJ2B0a(s42ndFj.gmzPK, "custom_event", "amount_field_clicked", null, null, 12, null);
    }

    public static final void wtGiK9b(S42ndFj s42ndFj, View view, boolean z10) {
        if (z10) {
            if (s42ndFj.gmzPK.eLbhX59K()) {
                s42ndFj.gmzPK.c(false);
            }
            UHllT.MY3jR.eszJ2B0a(s42ndFj.gmzPK, "custom_event", "amount_field_clicked", null, null, 12, null);
        }
    }

    public final String aNB31q() {
        String strGOqrBax = p497q7.Lx1jI.gOqrBax(String.valueOf(this.njNibPNp.f2493d.getText()));
        return strGOqrBax == null ? "" : strGOqrBax;
    }

    public final void baBvqf() {
        this.njNibPNp.f2504o.performClick();
    }

    public final void c1pvtY(final EditText editText) {
        editText.postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.JhemOkF
            @Override // java.lang.Runnable
            public final void run() {
                S42ndFj.jdF33N(this.njNibPNp, editText);
            }
        }, 100L);
    }

    public final void cn2fu() {
        String string;
        TextView textView = this.njNibPNp.f2498i;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView.getText());
        Resources resources = this.itemView.getResources();
        if (resources == null || (string = resources.getString(KOcix7AQ.know_more)) == null) {
            string = "";
        }
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (!StringsKt.endsWith$default(text, (CharSequence) string, false, 2, (Object) null)) {
            spannableStringBuilder.append((CharSequence) (" " + string));
        }
        spannableStringBuilder.setSpan(new W7Cnq5(), textView.getText().length(), spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
    }

    public final void d3penA(boolean z10) {
        TextView info = this.njNibPNp.f2498i;
        Intrinsics.checkNotNullExpressionValue(info, "info");
        V5yw5Kcl.aXYSYCVY(info, z10);
    }

    public final void dhljW() {
        this.njNibPNp.f2504o.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.NDCqtK
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                S42ndFj.htsFy(this.njNibPNp, view);
            }
        });
    }

    public final void eImdmIyv(IGmZk iGmZk) {
        androidx.databinding.JQAVH jqavhHE6Cgm;
        androidx.databinding.JQAVH jqavhHE6Cgm2;
        String name;
        androidx.databinding.JQAVH jqavhAdXMZ;
        Context context = this.itemView.getContext();
        if (context != null) {
            x0 x0Var = this.vo5p9AUA;
            if (x0Var != null && (jqavhAdXMZ = x0Var.adXMZ()) != null) {
                jqavhAdXMZ.set("");
            }
            int i10 = iGmZk == null ? -1 : MY3jR.eszJ2B0a[iGmZk.ordinal()];
            String str = null;
            if (i10 == 1) {
                String strOZ7qYn = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
                x0 x0Var2 = this.vo5p9AUA;
                if (x0Var2 != null && (jqavhHE6Cgm = x0Var2.hE6Cgm()) != null) {
                    str = (String) jqavhHE6Cgm.get();
                }
                MkXy0K3.zDWsfFRp(context, "add_money", "add_money_account_selected", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, CollectionsKt.arrayListOf(strOZ7qYn, "Wallet", "", str), "");
                J0 j10 = this.njNibPNp;
                j10.f2495f.setText(context.getString(KOcix7AQ.paytm_wallet));
                j10.f2494e.setEnabled(true);
                j10.f2501l.setVisibility(0);
                j10.f2507r.setVisibility(0);
                gbFHS2();
                this.gmzPK.b(String.valueOf(this.njNibPNp.f2493d.getText()));
                d3penA(false);
                j10.f2494e.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.paytm_blue));
                return;
            }
            if (i10 != 2) {
                String str2 = this.zYD7SXW6;
                new GU39Hcg();
                Method enclosingMethod = GU39Hcg.class.getEnclosingMethod();
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str2, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "showAddMoneyDestination else block", "");
                return;
            }
            String strOZ7qYn2 = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
            x0 x0Var3 = this.vo5p9AUA;
            if (x0Var3 != null && (jqavhHE6Cgm2 = x0Var3.hE6Cgm()) != null) {
                str = (String) jqavhHE6Cgm2.get();
            }
            MkXy0K3.zDWsfFRp(context, "add_money", "add_money_account_selected", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, CollectionsKt.arrayListOf(strOZ7qYn2, GAConstants.GV, "", str), "");
            J0 j11 = this.njNibPNp;
            j11.f2504o.setText(context.getString(KOcix7AQ.add_money_gv_bottom_sheet_proceed));
            j11.f2495f.setText(context.getString(KOcix7AQ.paytm_giftvoucher));
            j11.f2494e.setEnabled(false);
            j11.f2501l.setVisibility(8);
            j11.f2507r.setVisibility(8);
            f4bPf(false, "", "");
            d3penA(true);
            TextView promoApplyMessage = j11.f2506q;
            Intrinsics.checkNotNullExpressionValue(promoApplyMessage, "promoApplyMessage");
            V5yw5Kcl.aXYSYCVY(promoApplyMessage, false);
            j11.f2494e.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.color_4000baf2));
        }
    }

    public final void egsKh(Boolean bool) {
        x0 x0Var;
        x0 x0Var2;
        androidx.lifecycle.ZKBAd zKBAdHOufK;
        String str;
        String string;
        Resources resources;
        androidx.lifecycle.ZKBAd zKBAdHOufK2;
        String str2;
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) || !AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_VISIBLE_ON_LANDING, false) || (((x0Var = this.vo5p9AUA) == null || (zKBAdHOufK2 = x0Var.hOufK()) == null || (str2 = (String) zKBAdHOufK2.getValue()) == null || !StringsKt.equals(str2, "ACTIVE", true)) && ((x0Var2 = this.vo5p9AUA) == null || (zKBAdHOufK = x0Var2.hOufK()) == null || (str = (String) zKBAdHOufK.getValue()) == null || !StringsKt.equals(str, "PAUSED_BY_USER", true)))) {
            this.njNibPNp.f2510u.setVisibility(8);
            return;
        }
        Resources resources2 = this.itemView.getResources();
        String str3 = "";
        if (resources2 == null || (string = resources2.getString(KOcix7AQ.active_text_am)) == null) {
            string = "";
        }
        String str4 = (String) this.vo5p9AUA.hOufK().getValue();
        if (str4 == null || !StringsKt.equals(str4, "PAUSED_BY_USER", true) || ((resources = this.itemView.getResources()) != null && (string = resources.getString(KOcix7AQ.am_aam_subscription_paused_text)) != null)) {
            str3 = string;
        }
        kOOHmYh(str3);
    }

    public final void f4bPf(boolean z10, String str, String str2) {
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS2;
        if (!z10) {
            zlPyDfl();
            x0 x0Var = this.vo5p9AUA;
            if (x0Var != null) {
                x0Var.vOPeUOp(null);
            }
            x0 x0Var2 = this.vo5p9AUA;
            if (x0Var2 != null && (cJRAddMoneyHelperVZVj6pRS = x0Var2.vZVj6pRS()) != null) {
                cJRAddMoneyHelperVZVj6pRS.removePromocode();
            }
            this.gmzPK.c((String) null);
            return;
        }
        this.njNibPNp.f2494e.setVisibility(8);
        this.njNibPNp.f2508s.setVisibility(0);
        this.njNibPNp.f2514y.setVisibility(0);
        TextView promoApplyMessage = this.njNibPNp.f2506q;
        Intrinsics.checkNotNullExpressionValue(promoApplyMessage, "promoApplyMessage");
        V5yw5Kcl.rtsRj(promoApplyMessage, str2);
        this.gmzPK.c(str);
        x0 x0Var3 = this.vo5p9AUA;
        if (x0Var3 == null || (cJRAddMoneyHelperVZVj6pRS2 = x0Var3.vZVj6pRS()) == null) {
            return;
        }
        cJRAddMoneyHelperVZVj6pRS2.setPromocode(str);
    }

    public final void fIz14cTt(final AddMoneyItem addMoneyItem) {
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        RelativeLayout relativeLayout = this.njNibPNp.f2501l;
        x0 x0Var = this.vo5p9AUA;
        if (((x0Var == null || (afGFIAUahdTd = x0Var.uahdTd()) == null) ? null : (IGmZk) afGFIAUahdTd.getValue()) != IGmZk.TO_WALLET || p497q7.Lx1jI.mdZSo(this.itemView.getContext()) == null) {
            Intrinsics.checkNotNull(relativeLayout);
            V5yw5Kcl.aXYSYCVY(relativeLayout, false);
            return;
        }
        ImageView imageView = (ImageView) this.njNibPNp.f2501l.findViewById(IN53Wicu.img_offer_icon);
        if (addMoneyItem.getOfferImageUrl().length() == 0) {
            Intrinsics.checkNotNull(imageView);
            V5yw5Kcl.aXYSYCVY(imageView, false);
        } else {
            Intrinsics.checkNotNull(imageView);
            V5yw5Kcl.aXYSYCVY(imageView, true);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), addMoneyItem.getOfferImageUrl(), null, 2, null), imageView, null, 2, null);
        }
        if (addMoneyItem.getOfferName().length() == 0) {
            Intrinsics.checkNotNull(relativeLayout);
            V5yw5Kcl.aXYSYCVY(relativeLayout, false);
        } else {
            ((TextView) this.njNibPNp.f2501l.findViewById(IN53Wicu.tv_bank_addmoney)).setText(addMoneyItem.getOfferName());
            Intrinsics.checkNotNull(relativeLayout);
            V5yw5Kcl.aXYSYCVY(relativeLayout, true);
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.N92vio
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                S42ndFj.eTQUrp(addMoneyItem, this, view);
            }
        });
    }

    public final void gbFHS2() {
        String string;
        if (String.valueOf(this.njNibPNp.f2493d.getText()).length() == 0) {
            TextView textView = this.njNibPNp.f2504o;
            Resources resources = this.itemView.getResources();
            textView.setText(resources != null ? resources.getString(KOcix7AQ.proceed) : null);
            return;
        }
        TextView textView2 = this.njNibPNp.f2504o;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Resources resources2 = this.itemView.getResources();
        if (resources2 == null || (string = resources2.getString(KOcix7AQ.am_addmoney_proceed_text)) == null) {
            string = "";
        }
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(this.njNibPNp.f2493d.getText())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView2.setText(str);
        Intrinsics.checkNotNull(textView2);
    }

    public final boolean hOK23P5(String str) {
        String name;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.gmzPK.getAmount())) {
            try {
                String strGOqrBax = p497q7.Lx1jI.gOqrBax(str);
                Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCleanString(...)");
                double d10 = Double.parseDouble(strGOqrBax);
                String strGOqrBax2 = p497q7.Lx1jI.gOqrBax(this.gmzPK.getAmount());
                return !Intrinsics.areEqual(d10, strGOqrBax2 != null ? Double.valueOf(Double.parseDouble(strGOqrBax2)) : null);
            } catch (NumberFormatException e10) {
                String simpleName = S42ndFj.class.getSimpleName();
                new LNd998w();
                Method enclosingMethod = LNd998w.class.getEnclosingMethod();
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(simpleName, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "checkIsAmountChanged catch block message: " + e10.getMessage(), "");
            }
        }
        return true;
    }

    public final void kOOHmYh(String str) {
        TextView textView = this.njNibPNp.f2510u;
        textView.setText(str);
        textView.setVisibility(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView.getText());
        Resources resources = this.itemView.getResources();
        spannableStringBuilder.append((CharSequence) (" " + (resources != null ? resources.getString(KOcix7AQ.settings) : null)));
        spannableStringBuilder.setSpan(new N1vNRFSd(), textView.getText().length(), spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
    }

    public final void mK94T(AddMoneyItem addMoneyItem) {
        List suggestionAmountList = addMoneyItem.getSuggestionAmountList();
        if (!suggestionAmountList.isEmpty()) {
            this.njNibPNp.f2511v.removeAllViews();
            Iterator it2 = suggestionAmountList.iterator();
            while (it2.hasNext()) {
                this.njNibPNp.f2511v.addView(n84TFkA9((AmSuggestionAmount) it2.next()));
            }
        }
        cn2fu();
    }

    public final View n84TFkA9(final AmSuggestionAmount amSuggestionAmount) {
        View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(UpCEL.am_layout_money_suggestion, (ViewGroup) this.njNibPNp.f2511v, false);
        TextView textView = (TextView) viewInflate.findViewById(IN53Wicu.amount_tv);
        textView.setText(amSuggestionAmount.getDisplayValue());
        final String strRJf1uA1G = p497q7.Lx1jI.rJf1uA1G(amSuggestionAmount.getValue());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Xug4N
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                S42ndFj.fk0tr(this.njNibPNp, amSuggestionAmount, strRJf1uA1G, view);
            }
        });
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final void oFBLnx7() {
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        x0 x0Var = this.vo5p9AUA;
        if (x0Var != null && (afGFIAUahdTd = x0Var.uahdTd()) != null) {
            afGFIAUahdTd.setValue(IGmZk.TO_WALLET);
        }
        CustomAmountTextInputEditText customAmountTextInputEditText = this.njNibPNp.f2493d;
        c cVar = c.eszJ2B0a;
        x0 x0Var2 = this.vo5p9AUA;
        Double dValueOf = x0Var2 != null ? Double.valueOf(x0Var2.f65E22u()) : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(dValueOf);
        customAmountTextInputEditText.setText(cVar.ivfTYNl(sb2.toString()));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    public final void oqgjooY() {
        J0 j10 = this.njNibPNp;
        j10.f2494e.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.VGS72NY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                S42ndFj.nyeBEo(this.njNibPNp, view);
            }
        });
        j10.f2508s.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.SX9p2j7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                S42ndFj.m7KrVcu(this.njNibPNp, view);
            }
        });
        if (this.gmzPK.c()) {
            InternationalUserConfig internationalUserConfigB = this.gmzPK.b();
            if (internationalUserConfigB != null ? Intrinsics.areEqual(internationalUserConfigB.getIsAmGiftVoucherDisabled(), Boolean.TRUE) : false) {
                j10.f2495f.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), GOEop.color_000000));
                j10.f2495f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                j10.f2499j.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.OCAzv
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        S42ndFj.jNLC3lHE(this.njNibPNp, view);
                    }
                });
                j10.f2495f.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.JM2ea8B
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        S42ndFj.akPTh9t(this.njNibPNp, view);
                    }
                });
            }
        } else {
            j10.f2499j.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.OCAzv
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    S42ndFj.jNLC3lHE(this.njNibPNp, view);
                }
            });
            j10.f2495f.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.JM2ea8B
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    S42ndFj.akPTh9t(this.njNibPNp, view);
                }
            });
        }
        dhljW();
    }

    public final void sMxPLer() {
        int i10;
        String strG = this.gmzPK.g();
        if (TextUtils.isEmpty(strG)) {
            i10 = 0;
        } else {
            Intrinsics.checkNotNull(strG);
            i10 = Integer.parseInt(strG);
        }
        if (i10 <= 0) {
            i10 = 5;
        }
        this.njNibPNp.f2493d.setMaxDigitsBeforeDecimalPoint(i10);
        this.njNibPNp.f2493d.setImeOptions(6);
    }

    public final void sVizei(AmSuggestionAmount amSuggestionAmount) {
        double d10 = Double.parseDouble(aNB31q());
        Double doubleOrNull = StringsKt.toDoubleOrNull(amSuggestionAmount.getValue());
        this.njNibPNp.f2493d.setText(c.eszJ2B0a.ivfTYNl(p497q7.Lx1jI.mam7B(Double.valueOf(d10 + (doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d)))));
    }

    public final boolean sgXstV(String str) {
        String name;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS2;
        if (!TextUtils.isEmpty(str)) {
            x0 x0Var = this.vo5p9AUA;
            if (!TextUtils.isEmpty((x0Var == null || (cJRAddMoneyHelperVZVj6pRS2 = x0Var.vZVj6pRS()) == null) ? null : cJRAddMoneyHelperVZVj6pRS2.getMAddMoneyAmount())) {
                try {
                    String strGOqrBax = p497q7.Lx1jI.gOqrBax(str);
                    Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCleanString(...)");
                    double d10 = Double.parseDouble(strGOqrBax);
                    x0 x0Var2 = this.vo5p9AUA;
                    String strGOqrBax2 = p497q7.Lx1jI.gOqrBax((x0Var2 == null || (cJRAddMoneyHelperVZVj6pRS = x0Var2.vZVj6pRS()) == null) ? null : cJRAddMoneyHelperVZVj6pRS.getMAddMoneyAmount());
                    return !Intrinsics.areEqual(d10, strGOqrBax2 != null ? Double.valueOf(Double.parseDouble(strGOqrBax2)) : null);
                } catch (NumberFormatException e10) {
                    String simpleName = S42ndFj.class.getSimpleName();
                    new RFQ3AA8();
                    Method enclosingMethod = RFQ3AA8.class.getEnclosingMethod();
                    HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(simpleName, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "checkIsAmountChanged catch block message: " + e10.getMessage(), "");
                }
            }
        }
        return true;
    }

    public final void supclA() {
        this.njNibPNp.f2493d.setPrefix("");
        this.njNibPNp.f2493d.setNumberCheckEnabled(this.gmzPK.l());
        sMxPLer();
        this.njNibPNp.f2493d.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.IeaDhWyT
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                S42ndFj.pXVfQS(this.njNibPNp, view);
            }
        });
        this.njNibPNp.f2493d.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.paytmbank.walletnew.DTIDQgE
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                S42ndFj.wtGiK9b(this.njNibPNp, view, z10);
            }
        });
        this.njNibPNp.f2493d.addTextChangedListener(new XbU7b());
    }

    public final x0 wZvYQ() {
        return this.vo5p9AUA;
    }

    public final UHllT yiLiUsMh() {
        return this.gmzPK;
    }

    public final void z3luKc(GrTvJ4t loaderWrapper) {
        Intrinsics.checkNotNullParameter(loaderWrapper, "loaderWrapper");
        if (this.gmzPK.f()) {
            if (loaderWrapper.a()) {
                this.njNibPNp.f2500k.setVisibility(0);
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.njNibPNp.f2488A);
            } else if (loaderWrapper.a()) {
                this.njNibPNp.f2504o.setEnabled(false);
                this.njNibPNp.f2500k.setVisibility(0);
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.njNibPNp.f2488A);
            } else {
                this.njNibPNp.f2504o.setEnabled(true);
                this.njNibPNp.f2500k.setVisibility(8);
                net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(this.njNibPNp.f2488A);
            }
        }
    }

    public final void zlPyDfl() {
        this.njNibPNp.f2508s.setVisibility(8);
        this.njNibPNp.f2506q.setVisibility(8);
        this.njNibPNp.f2494e.setVisibility(0);
        this.njNibPNp.f2502m.setVisibility(8);
        this.njNibPNp.f2514y.setVisibility(8);
        this.gmzPK.a((String) null);
    }

    public final void ceTXybVl(Object addMoneyItem, boolean z10) {
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS2;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS3;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS4;
        androidx.databinding.JQAVH jqavhWAaBOFLE;
        androidx.databinding.JQAVH jqavhWAaBOFLE2;
        androidx.databinding.JQAVH jqavhDqdxF;
        Intrinsics.checkNotNullParameter(addMoneyItem, "addMoneyItem");
        J0 j10 = this.njNibPNp;
        if (addMoneyItem instanceof AddMoneyItem) {
            AddMoneyItem addMoneyItem2 = (AddMoneyItem) addMoneyItem;
            String title = addMoneyItem2.getTitle();
            if (title.length() == 0) {
                title = this.itemView.getContext().getString(KOcix7AQ.am_add_money_to);
                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            }
            j10.f2499j.setText(title);
            supclA();
            String strS = this.gmzPK.s();
            if (strS.length() > 0) {
                CustomAmountTextInputEditText customAmountTextInputEditText = j10.f2493d;
                String strIvfTYNl = c.eszJ2B0a.ivfTYNl(strS);
                if (strIvfTYNl == null) {
                    strIvfTYNl = "";
                }
                customAmountTextInputEditText.setText(strIvfTYNl);
                Editable text = j10.f2493d.getText();
                int length = text != null ? text.length() : 0;
                if (length > 0) {
                    j10.f2493d.setSelection(length);
                }
            }
            x0 x0Var = this.vo5p9AUA;
            if ((x0Var == null || (jqavhDqdxF = x0Var.dqdxF()) == null) ? false : Intrinsics.areEqual(jqavhDqdxF.get(), Boolean.TRUE)) {
                x0 x0Var2 = this.vo5p9AUA;
                if ((x0Var2 == null || (jqavhWAaBOFLE2 = x0Var2.wAaBOFLE()) == null) ? false : Intrinsics.areEqual(jqavhWAaBOFLE2.get(), Boolean.FALSE)) {
                    x0 x0Var3 = this.vo5p9AUA;
                    if (x0Var3 != null && (jqavhWAaBOFLE = x0Var3.wAaBOFLE()) != null) {
                        jqavhWAaBOFLE.set(Boolean.TRUE);
                    }
                    j10.f2493d.requestFocus();
                    CustomAmountTextInputEditText customAmountTextInputEditText2 = j10.f2493d;
                    Intrinsics.checkNotNullExpressionValue(customAmountTextInputEditText2, qYkcJkCHDCbfS.uoCeXzMOoXQdt);
                    c1pvtY(customAmountTextInputEditText2);
                }
            }
            x0 x0Var4 = this.vo5p9AUA;
            Boolean boolValueOf = null;
            Boolean boolValueOf2 = (x0Var4 == null || (cJRAddMoneyHelperVZVj6pRS4 = x0Var4.vZVj6pRS()) == null) ? null : Boolean.valueOf(cJRAddMoneyHelperVZVj6pRS4.getIsPromoCodeApplied());
            Intrinsics.checkNotNull(boolValueOf2);
            if (boolValueOf2.booleanValue()) {
                x0 x0Var5 = this.vo5p9AUA;
                String str = (x0Var5 == null || (cJRAddMoneyHelperVZVj6pRS3 = x0Var5.vZVj6pRS()) == null) ? null : cJRAddMoneyHelperVZVj6pRS3.getmAppliedPromoCode();
                x0 x0Var6 = this.vo5p9AUA;
                f4bPf(true, str, (x0Var6 == null || (cJRAddMoneyHelperVZVj6pRS2 = x0Var6.vZVj6pRS()) == null) ? null : cJRAddMoneyHelperVZVj6pRS2.getMPromoTextMsg());
            } else {
                f4bPf(false, "", "");
            }
            x0 x0Var7 = this.vo5p9AUA;
            if (x0Var7 != null && (cJRAddMoneyHelperVZVj6pRS = x0Var7.vZVj6pRS()) != null) {
                boolValueOf = Boolean.valueOf(cJRAddMoneyHelperVZVj6pRS.getProceedCallStarted());
            }
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                z3luKc(new GrTvJ4t("Please wait", true));
            } else {
                z3luKc(new GrTvJ4t("", false));
            }
            mK94T(addMoneyItem2);
            oqgjooY();
            eImdmIyv(addMoneyItem2.getDestinationType());
            egsKh(Boolean.valueOf(addMoneyItem2.getIsAAMSubscribed()));
            fIz14cTt(addMoneyItem2);
            if (z10) {
                this.njNibPNp.f2491b.setVisibility(8);
            } else {
                this.njNibPNp.f2491b.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements TextWatcher {
        public XbU7b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            androidx.databinding.JQAVH jqavhAdXMZ;
            androidx.databinding.JQAVH jqavhHE6Cgm;
            androidx.lifecycle.AfGFIA afGFIAUahdTd;
            if (!S42ndFj.this.yiLiUsMh().h() && S42ndFj.this.hOK23P5(String.valueOf(editable))) {
                S42ndFj.this.yiLiUsMh().b(true);
            }
            if (S42ndFj.this.sgXstV(String.valueOf(editable))) {
                S42ndFj.this.f4bPf(false, "", "");
            }
            if (editable == null || editable.length() != 0) {
                x0 x0VarWZvYQ = S42ndFj.this.wZvYQ();
                if (x0VarWZvYQ != null && (jqavhAdXMZ = x0VarWZvYQ.adXMZ()) != null) {
                    jqavhAdXMZ.set("");
                }
                S42ndFj.this.njNibPNp.f2509t.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(S42ndFj.this.itemView.getContext(), GOEop.black));
            } else {
                S42ndFj.this.njNibPNp.f2509t.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(S42ndFj.this.itemView.getContext(), GOEop.color_7f8386));
            }
            x0 x0VarWZvYQ2 = S42ndFj.this.wZvYQ();
            String str = null;
            if (((x0VarWZvYQ2 == null || (afGFIAUahdTd = x0VarWZvYQ2.uahdTd()) == null) ? null : (IGmZk) afGFIAUahdTd.getValue()) != IGmZk.TO_GIFTVOUCHER) {
                S42ndFj.this.gbFHS2();
            }
            S42ndFj.this.yiLiUsMh().b(String.valueOf(S42ndFj.this.njNibPNp.f2493d.getText()));
            Context context = S42ndFj.this.itemView.getContext();
            String strOZ7qYn = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
            x0 x0VarWZvYQ3 = S42ndFj.this.wZvYQ();
            if (x0VarWZvYQ3 != null && (jqavhHE6Cgm = x0VarWZvYQ3.hE6Cgm()) != null) {
                str = (String) jqavhHE6Cgm.get();
            }
            MkXy0K3.zDWsfFRp(context, "add_money", "add_money_amount_entered", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, CollectionsKt.arrayListOf(strOZ7qYn, "", "", str), null);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
