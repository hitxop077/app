package com.paytmbank.walletnew;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 H2\u00060\u0001j\u0002`\u0002:\u0001IB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004JU\u0010*\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u001e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001e2\u0018\b\u0002\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u001e0%j\b\u0012\u0004\u0012\u00020\u001e`&2\u0016\b\u0002\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R \u0010:\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010-R\u0018\u0010D\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010-R\u0016\u0010G\u001a\u0004\u0018\u00010/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/paytmbank/walletnew/f0;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "bottomSheet", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "o", "n", "q", "p", "r", "", "sxFvHXY", "()Ljava/lang/String;", "eYV4OT", "s", GAUtil.EVENT, "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "", "custom", "eS7gMnr", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;)V", "njNibPNp", "Ljava/lang/String;", "finalAmount", "Lcom/paytmbank/walletnew/j3;", "vo5p9AUA", "Lcom/paytmbank/walletnew/j3;", "_binding", "Lcom/paytmbank/walletnew/x0;", "gmzPK", "Lcom/paytmbank/walletnew/x0;", "viewModel", "", "zYD7SXW6", "Ljava/util/List;", "amountList", "", "xINpNt2d", "Z", "isThresholdChanged", "fdmP9GD", "isDefaultSelectedChanged", "vskcqLTQ", "minThreshold", "pz7TsV", "selectedMinAmount", "nZA6mbkU", "()Lcom/paytmbank/walletnew/j3;", "binding", "dNE3s", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f0 extends OkJT6HP {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isDefaultSelectedChanged;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public x0 viewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String finalAmount;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String selectedMinAmount;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public j3 _binding;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String minThreshold;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isThresholdChanged;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public List amountList;

    /* JADX INFO: renamed from: com.paytmbank.walletnew.f0$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f0 eszJ2B0a(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            f0 f0Var = new f0();
            f0Var.setArguments(bundle);
            return f0Var;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/paytmbank/walletnew/f0$c", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/paytmbank/walletnew/VC4Hbc;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends TypeToken<List<? extends AMAmountSuggestion>> {
    }

    public static final void awwDYus(f0 f0Var, View view) {
        j3 j3Var;
        RadioButton radioButton;
        RadioButton radioButton2;
        androidx.lifecycle.AfGFIA afGFIAZ4RQA;
        androidx.lifecycle.AfGFIA afGFIAZY0gbzI;
        Spinner spinner;
        RadioButton radioButton3;
        androidx.lifecycle.AfGFIA afGFIAZ4RQA2;
        RadioButton radioButton4;
        j3 j3Var2 = f0Var.get_binding();
        if ((j3Var2 == null || (radioButton4 = j3Var2.f3441d) == null || !radioButton4.isChecked()) && ((j3Var = f0Var.get_binding()) == null || (radioButton = j3Var.f3444g) == null || !radioButton.isChecked())) {
            return;
        }
        j3 j3Var3 = f0Var.get_binding();
        if (j3Var3 == null || (radioButton3 = j3Var3.f3441d) == null || !radioButton3.isChecked()) {
            j3 j3Var4 = f0Var.get_binding();
            if (j3Var4 != null && (radioButton2 = j3Var4.f3444g) != null && radioButton2.isChecked()) {
                x0 x0Var = f0Var.viewModel;
                if (x0Var != null && (afGFIAZ4RQA = x0Var.z4RQA()) != null) {
                    afGFIAZ4RQA.postValue(Boolean.TRUE);
                }
                String strSxFvHXY = f0Var.sxFvHXY();
                String strEYV4OT = f0Var.eYV4OT();
                String str = f0Var.selectedMinAmount;
                if (str == null) {
                    str = "";
                }
                String str2 = f0Var.finalAmount;
                if (str2 == null) {
                    str2 = "";
                }
                ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf("automatic", strSxFvHXY, strEYV4OT, str, str2);
                Pair pair = new Pair(GAConstants.PULSE_HC1, f0Var.eYV4OT());
                String str3 = f0Var.finalAmount;
                f0Var.eS7gMnr("custom_event", "proceed_clicked", arrayListArrayListOf, MapsKt.mapOf(pair, new Pair(GAConstants.PULSE_HC2, str3 != null ? str3 : "")));
            }
        } else {
            x0 x0Var2 = f0Var.viewModel;
            if (x0Var2 != null && (afGFIAZ4RQA2 = x0Var2.z4RQA()) != null) {
                afGFIAZ4RQA2.postValue(Boolean.FALSE);
            }
            String strSxFvHXY2 = f0Var.sxFvHXY();
            String str4 = f0Var.finalAmount;
            if (str4 == null) {
                str4 = "";
            }
            ArrayList arrayListArrayListOf2 = CollectionsKt.arrayListOf(GAConstants.ONETIME, strSxFvHXY2, str4);
            Pair pair2 = new Pair(GAConstants.PULSE_HC1, "");
            String str5 = f0Var.finalAmount;
            f0Var.eS7gMnr("custom_event", "proceed_clicked", arrayListArrayListOf2, MapsKt.mapOf(pair2, new Pair(GAConstants.PULSE_HC2, str5 != null ? str5 : "")));
        }
        x0 x0Var3 = f0Var.viewModel;
        if (x0Var3 != null && (afGFIAZY0gbzI = x0Var3.zY0gbzI()) != null) {
            j3 j3Var5 = f0Var.get_binding();
            afGFIAZY0gbzI.postValue(p497q7.Lx1jI.gOqrBax(String.valueOf((j3Var5 == null || (spinner = j3Var5.f3449l) == null) ? null : spinner.getSelectedItem())));
        }
        f0Var.dismiss();
    }

    public static final void dxmdhl6(TextView textView, f0 f0Var, View view) {
        textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(f0Var.requireContext(), GOEop.color_101010));
        Wgo6ZTRg wgo6ZTRg = Wgo6ZTRg.eszJ2B0a;
        j3 j3Var = f0Var.get_binding();
        ConstraintLayout constraintLayout = j3Var != null ? j3Var.f3447j : null;
        wgo6ZTRg.osx7Pl0E(constraintLayout != null ? constraintLayout : null);
    }

    public static final void eKMa02P(f0 f0Var, View view) {
        zQo6G(f0Var, "custom_event", GAConstants.CLOSE_SHEET, null, null, 12, null);
        f0Var.dismiss();
    }

    public static final Unit kizXFy(f0 f0Var, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        f0Var.isDefaultSelectedChanged = true;
        f0Var.p();
        zQo6G(f0Var, "custom_event", GAConstants.AUTO_ADD_BOTTOM_SHEET_OPTION_CHANGED, CollectionsKt.arrayListOf(GAConstants.ONETIME), null, 8, null);
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Context applicationContext = f0Var.requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        cJRWalletUtility.setPreviousSelectionInPreferences(applicationContext, AddMoneyConstants.ADD_MONEY_TYPE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    private final void m() {
        String strOZ7qYn;
        final TextView textView;
        j3 j3Var;
        TextView textView2;
        Group group;
        Group group2;
        TextView textView3;
        ImageView imageView;
        androidx.lifecycle.ZKBAd zKBAdRGuJugJ;
        s();
        r();
        x0 x0Var = this.viewModel;
        if (x0Var != null && (zKBAdRGuJugJ = x0Var.rGuJugJ()) != null) {
            zKBAdRGuJugJ.observe(requireActivity(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.QmCPgh5
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    f0.zECWbFJ(this.njNibPNp, (Integer) obj);
                }
            });
        }
        j3 j3Var2 = get_binding();
        if (j3Var2 != null && (imageView = j3Var2.f3448k) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Dr1V6Z2y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f0.eKMa02P(this.njNibPNp, view);
                }
            });
        }
        j3 j3Var3 = get_binding();
        if (j3Var3 != null && (textView3 = j3Var3.f3456s) != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.IgMXFwQt
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f0.awwDYus(this.njNibPNp, view);
                }
            });
        }
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String previousSelectionInPreferences = cJRWalletUtility.getPreviousSelectionInPreferences(applicationContext);
        if (Intrinsics.areEqual(previousSelectionInPreferences, AddMoneyConstants.ADD_MONEY_SUBSCRIPTION_TYPE)) {
            o();
            q();
        } else if (Intrinsics.areEqual(previousSelectionInPreferences, AddMoneyConstants.ADD_MONEY_TYPE) || (strOZ7qYn = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn()) == null) {
            n();
            p();
        } else {
            int iHashCode = strOZ7qYn.hashCode();
            if (iHashCode != -698611625) {
                if (iHashCode != -132749366) {
                    if (iHashCode == 1054095277 && strOZ7qYn.equals("PAYTM_ADHAAR_OTP_KYC")) {
                        o();
                        q();
                    }
                } else if (strOZ7qYn.equals("PAYTM_MIN_KYC")) {
                    n();
                    p();
                }
                n();
                p();
            } else if (strOZ7qYn.equals(CJRWalletConstants.PAYTM_PRIME_WALLET)) {
                o();
                q();
            } else {
                n();
                p();
            }
        }
        j3 j3Var4 = get_binding();
        if (j3Var4 != null && (group2 = j3Var4.f3443f) != null) {
            V5yw5Kcl.dUI84(group2, new Function1() { // from class: com.paytmbank.walletnew.UnFfHj
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f0.wPmIc(this.njNibPNp, (View) obj);
                }
            });
        }
        j3 j3Var5 = get_binding();
        if (j3Var5 != null && (group = j3Var5.f3440c) != null) {
            V5yw5Kcl.dUI84(group, new Function1() { // from class: com.paytmbank.walletnew.FEpoa5w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f0.kizXFy(this.njNibPNp, (View) obj);
                }
            });
        }
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_BOTTOMSHEET_OFFER_TEXT, "");
        if (stringfromGTM.length() > 0 && !StringsKt.equals(stringfromGTM, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, true) && (j3Var = get_binding()) != null && (textView2 = j3Var.f3446i) != null) {
            textView2.setVisibility(0);
            textView2.setText(stringfromGTM);
        }
        j3 j3Var6 = get_binding();
        if (j3Var6 == null || (textView = j3Var6.f3459v) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Ox2Gu9O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f0.dxmdhl6(textView, this, view);
            }
        });
    }

    public static final boolean ncaY0ovd(f0 f0Var, View view, MotionEvent motionEvent) {
        String str = f0Var.minThreshold;
        if (str == null) {
            str = "";
        }
        zQo6G(f0Var, "custom_event", GAConstants.AUTO_ADD_MONEY_THRESHOLD_CLICKED, CollectionsKt.arrayListOf("", "", "", str), null, 8, null);
        return false;
    }

    public static final void oBgel(f0 f0Var, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            f0Var.a(viewFindViewById);
            bottomSheetBehaviorFrom.setState(3);
        }
    }

    public static final void oXxpXY(AppCompatTextView appCompatTextView, j3 j3Var) {
        if (appCompatTextView.getLayout() != null && appCompatTextView.getLayout().getWidth() - appCompatTextView.getLayout().getLineWidth(appCompatTextView.getLineCount() - 1) >= j3Var.f3449l.getMeasuredWidth()) {
            Wgo6ZTRg.eszJ2B0a.dUI84(j3Var.f3449l, Integer.valueOf((int) appCompatTextView.getLayout().getLineWidth(appCompatTextView.getLineCount() - 1)), 0, 0, 0);
            return;
        }
        appCompatTextView.setText(((Object) appCompatTextView.getText()) + "\n");
    }

    public static final Unit wPmIc(f0 f0Var, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        f0Var.isDefaultSelectedChanged = true;
        f0Var.q();
        zQo6G(f0Var, "custom_event", GAConstants.AUTO_ADD_BOTTOM_SHEET_OPTION_CHANGED, CollectionsKt.arrayListOf("automatic"), null, 8, null);
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Context applicationContext = f0Var.requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        cJRWalletUtility.setPreviousSelectionInPreferences(applicationContext, AddMoneyConstants.ADD_MONEY_SUBSCRIPTION_TYPE);
        return Unit.INSTANCE;
    }

    public static final void zECWbFJ(f0 f0Var, Integer num) {
        Iterable iterableWithIndex;
        j3 j3Var;
        Spinner spinner;
        Object obj = null;
        String string = num != null ? num.toString() : null;
        f0Var.selectedMinAmount = string;
        f0Var.minThreshold = string;
        List list = f0Var.amountList;
        if (list == null || (iterableWithIndex = CollectionsKt.withIndex(list)) == null) {
            return;
        }
        for (Object obj2 : iterableWithIndex) {
            String strGOqrBax = p497q7.Lx1jI.gOqrBax((String) ((IndexedValue) obj2).getValue());
            if (Intrinsics.areEqual(strGOqrBax != null ? StringsKt.toIntOrNull(strGOqrBax) : null, num)) {
                obj = obj2;
                break;
            }
        }
        IndexedValue indexedValue = (IndexedValue) obj;
        if (indexedValue == null || (j3Var = f0Var.get_binding()) == null || (spinner = j3Var.f3449l) == null) {
            return;
        }
        spinner.setSelection(indexedValue.getIndex());
    }

    public static /* synthetic */ void zQo6G(f0 f0Var, String str, String str2, ArrayList arrayList, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        if ((i10 & 8) != 0) {
            map = null;
        }
        f0Var.eS7gMnr(str, str2, arrayList, map);
    }

    public final void a(View bottomSheet) {
        ViewGroup.LayoutParams layoutParams = bottomSheet.getLayoutParams();
        layoutParams.height = -2;
        bottomSheet.setLayoutParams(layoutParams);
    }

    public final void eS7gMnr(String event, String action, ArrayList labels, Map custom) {
        androidx.databinding.JQAVH jqavhHE6Cgm;
        String strOZ7qYn = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
        x0 x0Var = this.viewModel;
        V5yw5Kcl.q1ORKN(this, event, action, labels, strOZ7qYn, (x0Var == null || (jqavhHE6Cgm = x0Var.hE6Cgm()) == null) ? null : (String) jqavhHE6Cgm.get(), GAConstants.WALLET_AUTO_BOTTOM_SHEET, custom);
    }

    public final String eYV4OT() {
        return !this.isThresholdChanged ? "def_min" : "changed_min";
    }

    public final void n() {
        String string;
        Spinner spinner;
        Object selectedItem;
        j3 j3Var = get_binding();
        if (j3Var == null || (spinner = j3Var.f3449l) == null || (selectedItem = spinner.getSelectedItem()) == null || (string = selectedItem.toString()) == null) {
            string = "";
        }
        zQo6G(this, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, null, CollectionsKt.arrayListOf(GAConstants.DEFAULT_ONE_TIME, "", "", string), null, 10, null);
    }

    /* JADX INFO: renamed from: nZA6mbkU, reason: from getter */
    public final j3 get_binding() {
        return this._binding;
    }

    public final void o() {
        String string;
        Spinner spinner;
        Object selectedItem;
        j3 j3Var = get_binding();
        if (j3Var == null || (spinner = j3Var.f3449l) == null || (selectedItem = spinner.getSelectedItem()) == null || (string = selectedItem.toString()) == null) {
            string = "";
        }
        zQo6G(this, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, null, CollectionsKt.arrayListOf(GAConstants.DEFAULT_AUTOMATIC, "", "", string), null, 10, null);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.finalAmount = arguments.getString("amount");
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytmbank.walletnew.YPTPpCF
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                f0.oBgel(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = j3.a(inflater, container, false);
        if (getActivity() != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            PUGL0nwi.MY3jR mY3jR = PUGL0nwi.zDWsfFRp;
            FragmentActivity activity = getActivity();
            this.viewModel = (x0) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity, mY3jR.eszJ2B0a(activity != null ? activity.getApplication() : null, this)).eszJ2B0a(x0.class);
        }
        j3 j3Var = get_binding();
        if (j3Var != null) {
            j3Var.a(this.viewModel);
        }
        j3 j3Var2 = get_binding();
        if (j3Var2 != null) {
            j3Var2.setLifecycleOwner(this);
        }
        m();
        j3 j3Var3 = get_binding();
        if (j3Var3 != null) {
            return j3Var3.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.viewModel = null;
        this._binding = null;
    }

    public final void p() {
        TextView textView;
        String string;
        Resources resources;
        RadioButton radioButton;
        RadioButton radioButton2;
        TextView textView2;
        TextView textView3;
        j3 j3Var = get_binding();
        if (j3Var != null && (textView3 = j3Var.f3445h) != null) {
            V5yw5Kcl.osx7Pl0E(textView3, false);
        }
        j3 j3Var2 = get_binding();
        if (j3Var2 != null && (textView2 = j3Var2.f3442e) != null) {
            V5yw5Kcl.osx7Pl0E(textView2, true);
        }
        j3 j3Var3 = get_binding();
        if (j3Var3 != null && (radioButton2 = j3Var3.f3441d) != null) {
            radioButton2.setChecked(true);
        }
        j3 j3Var4 = get_binding();
        if (j3Var4 != null && (radioButton = j3Var4.f3444g) != null) {
            radioButton.setChecked(false);
        }
        j3 j3Var5 = get_binding();
        if (j3Var5 == null || (textView = j3Var5.f3456s) == null) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        FragmentActivity activity = getActivity();
        if (activity == null || (resources = activity.getResources()) == null || (string = resources.getString(KOcix7AQ.addmoney_button_text)) == null) {
            string = "";
        }
        String str = this.finalAmount;
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str != null ? str : ""}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
    }

    public final void q() {
        TextView textView;
        String string;
        Resources resources;
        RadioButton radioButton;
        RadioButton radioButton2;
        TextView textView2;
        TextView textView3;
        j3 j3Var = get_binding();
        if (j3Var != null && (textView3 = j3Var.f3445h) != null) {
            V5yw5Kcl.osx7Pl0E(textView3, true);
        }
        j3 j3Var2 = get_binding();
        if (j3Var2 != null && (textView2 = j3Var2.f3442e) != null) {
            V5yw5Kcl.osx7Pl0E(textView2, false);
        }
        j3 j3Var3 = get_binding();
        if (j3Var3 != null && (radioButton2 = j3Var3.f3441d) != null) {
            radioButton2.setChecked(false);
        }
        j3 j3Var4 = get_binding();
        if (j3Var4 != null && (radioButton = j3Var4.f3444g) != null) {
            radioButton.setChecked(true);
        }
        j3 j3Var5 = get_binding();
        if (j3Var5 == null || (textView = j3Var5.f3456s) == null) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        FragmentActivity activity = getActivity();
        if (activity == null || (resources = activity.getResources()) == null || (string = resources.getString(KOcix7AQ.addmoney_setup_automatic_button_text)) == null) {
            string = "";
        }
        String str = this.finalAmount;
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str != null ? str : ""}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
    }

    public final void r() {
        Spinner spinner;
        Object objFromJson = new Gson().fromJson(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_SUBSCRIPTION_SUGGESTIVE_AMOUNT_LIST, AddMoneyConstants.AM_WALLET_SUGGESTIVE_SUBSCRIPTION_AMOUNT_LIST_LOCALIZED), new c().getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        List list = (List) objFromJson;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((AMAmountSuggestion) it2.next()).getDisplayValue());
        }
        this.amountList = arrayList;
        j3 j3Var = get_binding();
        if (j3Var == null || (spinner = j3Var.f3449l) == null) {
            return;
        }
        spinner.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytmbank.walletnew.SoFvzAAJ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return f0.ncaY0ovd(this.njNibPNp, view, motionEvent);
            }
        });
        Context contextRequireContext = requireContext();
        int i10 = UpCEL.support_simple_spinner_dropdown_item;
        List listEmptyList = this.amountList;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(contextRequireContext, i10, listEmptyList));
        HH3PK3D hh3pk3d = new HH3PK3D();
        hh3pk3d.q1ORKN(40.0f);
        hh3pk3d.rjljd6i(20.0f);
        hh3pk3d.zDWsfFRp(new float[]{16.0f, 16.0f, 16.0f, 16.0f});
        hh3pk3d.dUI84(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), GOEop.color_12101010));
        hh3pk3d.aXYSYCVY(10.0f);
        hh3pk3d.eLbhX59K(-1);
        hh3pk3d.osx7Pl0E(0.618f);
        hh3pk3d.zPJpxWz(0);
        spinner.setPopupBackgroundDrawable(hh3pk3d);
        spinner.setOnItemSelectedListener(new AAnYcst(spinner));
    }

    public final void s() {
        x0 x0Var;
        final j3 j3Var;
        String str = this.finalAmount;
        if (str == null || (x0Var = this.viewModel) == null) {
            return;
        }
        String strGOqrBax = p497q7.Lx1jI.gOqrBax(str);
        Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCleanString(...)");
        if (!x0Var.tsmgBj0M(strGOqrBax) || (j3Var = get_binding()) == null) {
            return;
        }
        TextView textView = j3Var.f3445h;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(KOcix7AQ.add_money_automatically);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{this.finalAmount}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
        TextView textView2 = j3Var.f3442e;
        String string2 = getString(KOcix7AQ.proceed_to_add_money_one_time);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str3 = String.format(string2, Arrays.copyOf(new Object[]{this.finalAmount}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView2.setText(str3);
        final AppCompatTextView appCompatTextView = j3Var.f3436A;
        appCompatTextView.post(new Runnable() { // from class: com.paytmbank.walletnew.L3JcJ
            @Override // java.lang.Runnable
            public final void run() {
                f0.oXxpXY(appCompatTextView, j3Var);
            }
        });
    }

    public final String sxFvHXY() {
        RadioButton radioButton;
        RadioButton radioButton2;
        RadioButton radioButton3;
        if (!this.isDefaultSelectedChanged) {
            j3 j3Var = get_binding();
            return (j3Var == null || (radioButton3 = j3Var.f3441d) == null || !radioButton3.isChecked()) ? "def_auto" : "def_add";
        }
        j3 j3Var2 = get_binding();
        if (j3Var2 != null && (radioButton2 = j3Var2.f3441d) != null && radioButton2.isChecked()) {
            return "changed_to_add";
        }
        j3 j3Var3 = get_binding();
        return (j3Var3 == null || (radioButton = j3Var3.f3444g) == null || !radioButton.isChecked()) ? "def_auto" : "changed_to_auto";
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements AdapterView.OnItemSelectedListener {
        public final /* synthetic */ Spinner vo5p9AUA;

        public AAnYcst(Spinner spinner) {
            this.vo5p9AUA = spinner;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            String str = f0.this.selectedMinAmount;
            if (str == null || str.equals(p497q7.Lx1jI.gOqrBax(this.vo5p9AUA.getSelectedItem().toString()))) {
                return;
            }
            f0.this.isThresholdChanged = true;
            f0.this.selectedMinAmount = this.vo5p9AUA.getSelectedItem().toString();
            f0.zQo6G(f0.this, "custom_event", GAConstants.AUTO_ADD_MONEY_THRESHOLD_CHANGED, CollectionsKt.arrayListOf("", "", "", this.vo5p9AUA.getSelectedItem().toString()), null, 8, null);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }
}
