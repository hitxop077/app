package net.one97.paytm.referral.fragment;

import Jq.nWf.npHpAFFKC;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.paytm.network.model.NetworkCustomError;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.referral.viewmodel.ContactReferralViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.utils.SFCacheUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LksRT6 extends p562sd.W7Cnq5 implements View.OnClickListener {
    public ContactReferralViewModel dNE3s;
    public CharSequence fdmP9GD;
    public EditText gmzPK;
    public boolean i2VlO;
    public final Fragment njNibPNp;
    public ImageButton pz7TsV;
    public View vo5p9AUA;
    public AppCompatButton vskcqLTQ;
    public TextView xINpNt2d;
    public TextView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public LksRT6(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.njNibPNp = fragment;
        this.i2VlO = true;
    }

    private final void dismissBottomSheet() {
        Object systemService = requireActivity().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View view = this.vo5p9AUA;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        dismissAllowingStateLoss();
    }

    public static final Unit kizXFy(LksRT6 lksRT6, NetworkCustomError networkCustomError) {
        String string;
        lksRT6.tGEOvI2("error_message", "referral code bottom sheet", "/code_edit_screen");
        TextView textView = lksRT6.xINpNt2d;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
            textView = null;
        }
        if (networkCustomError == null || (string = networkCustomError.getMessage()) == null) {
            string = lksRT6.getString(Mp.HicDZW.referral_code_unavailable);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
        EditText editText = lksRT6.gmzPK;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
            editText = null;
        }
        FragmentActivity activity = lksRT6.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp((AppCompatActivity) activity, Mp.LNd998w.color_FD5154));
        TextView textView3 = lksRT6.xINpNt2d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = lksRT6.xINpNt2d;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
        } else {
            textView2 = textView4;
        }
        lksRT6.oBgel(textView2.getText());
        return Unit.INSTANCE;
    }

    public static final void ncaY0ovd(LksRT6 lksRT6, net.one97.paytm.referral.model.NUIvmoc nUIvmoc) {
        String string;
        net.one97.paytm.referral.model.GU39Hcg gU39Hcg;
        String code;
        net.one97.paytm.referral.model.O5Z56VT6 data;
        String code2;
        net.one97.paytm.referral.model.O5Z56VT6 data2;
        net.one97.paytm.referral.model.O5Z56VT6 data3;
        TextView textView = null;
        String code3 = (nUIvmoc == null || (data3 = nUIvmoc.getData()) == null) ? null : data3.getCode();
        if (code3 != null && code3.length() != 0) {
            String strRJf1uA1G = lksRT6.zECWbFJ().rJf1uA1G();
            String str = "";
            if (nUIvmoc == null || (data2 = nUIvmoc.getData()) == null || (code = data2.getCode()) == null) {
                code = "";
            }
            if (!Intrinsics.areEqual(strRJf1uA1G, code)) {
                ContactReferralViewModel contactReferralViewModelZECWbFJ = lksRT6.zECWbFJ();
                if (nUIvmoc != null && (data = nUIvmoc.getData()) != null && (code2 = data.getCode()) != null) {
                    str = code2;
                }
                contactReferralViewModelZECWbFJ.lOS5q(str);
            }
            lksRT6.dismissBottomSheet();
            return;
        }
        ArrayList<net.one97.paytm.referral.model.GU39Hcg> errors = nUIvmoc.getErrors();
        if (errors != null && !errors.isEmpty()) {
            lksRT6.tGEOvI2("error_message", "referral code bottom sheet", "/code_edit_screen");
            EditText editText = lksRT6.gmzPK;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
                editText = null;
            }
            FragmentActivity activity = lksRT6.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp((AppCompatActivity) activity, Mp.LNd998w.color_FD5154));
            TextView textView2 = lksRT6.xINpNt2d;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
                textView2 = null;
            }
            textView2.setVisibility(0);
            ArrayList<net.one97.paytm.referral.model.GU39Hcg> errors2 = nUIvmoc.getErrors();
            if (errors2 == null || errors2.isEmpty()) {
                string = lksRT6.getString(Mp.HicDZW.referral_code_unavailable);
            } else {
                ArrayList<net.one97.paytm.referral.model.GU39Hcg> errors3 = nUIvmoc.getErrors();
                string = (errors3 == null || (gU39Hcg = errors3.get(0)) == null) ? null : gU39Hcg.getMessage();
            }
            TextView textView3 = lksRT6.xINpNt2d;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
            } else {
                textView = textView3;
            }
            textView.setText(string);
            lksRT6.oBgel(string);
        }
        nUIvmoc.setErrors(new ArrayList<>());
    }

    public static final void sxFvHXY(Dialog dialog) {
        FrameLayout frameLayout = (FrameLayout) dialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setDraggable(false);
            bottomSheetBehaviorFrom.setPeekHeight(0);
        }
    }

    public final void awwDYus() {
        EditText editText = this.gmzPK;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
            editText = null;
        }
        editText.addTextChangedListener(new AAnYcst());
    }

    public final void eKMa02P() {
        if (this.i2VlO) {
            tGEOvI2("type_event", "referral code bottom sheet", "/code_edit_screen");
            this.i2VlO = !this.i2VlO;
        }
        TextView textView = this.zYD7SXW6;
        EditText editText = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textCount");
            textView = null;
        }
        EditText editText2 = this.gmzPK;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
            editText2 = null;
        }
        int length = 20 - editText2.getText().length();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(length);
        textView.setText(sb2.toString());
        ContactReferralViewModel contactReferralViewModelZECWbFJ = zECWbFJ();
        EditText editText3 = this.gmzPK;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
        } else {
            editText = editText3;
        }
        int iLLajV96G = contactReferralViewModelZECWbFJ.lLajV96G(editText.getText().toString());
        if (iLLajV96G == zECWbFJ().getVALID_CODE()) {
            eYV4OT();
            return;
        }
        if (iLLajV96G == zECWbFJ().getLENGTH_ERROR()) {
            String string = getString(Mp.HicDZW.new_referral_code_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            zQo6G(string);
        } else if (iLLajV96G == zECWbFJ().getONLY_NUMBERS_ERROR()) {
            String string2 = getString(Mp.HicDZW.referral_code_all_digit_validation);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            zQo6G(string2);
        } else if (iLLajV96G == zECWbFJ().getBLANK_CODE()) {
            eYV4OT();
        }
    }

    public final void eYV4OT() {
        EditText editText = this.gmzPK;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
            editText = null;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp((AppCompatActivity) activity, Mp.LNd998w.color_00B8F5));
        TextView textView = this.xINpNt2d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
            textView = null;
        }
        textView.setVisibility(8);
        this.fdmP9GD = null;
    }

    public final void nZA6mbkU(ContactReferralViewModel contactReferralViewModel) {
        Intrinsics.checkNotNullParameter(contactReferralViewModel, "<set-?>");
        this.dNE3s = contactReferralViewModel;
    }

    public final void oBgel(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0 || Intrinsics.areEqual(charSequence, this.fdmP9GD)) {
            return;
        }
        this.fdmP9GD = charSequence;
        TextView textView = this.xINpNt2d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
            textView = null;
        }
        textView.announceForAccessibility(charSequence);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(view, "view");
        int id2 = view.getId();
        ImageButton imageButton = this.pz7TsV;
        AppCompatButton appCompatButton = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeButton");
            imageButton = null;
        }
        if (id2 == imageButton.getId()) {
            dismissBottomSheet();
            return;
        }
        AppCompatButton appCompatButton2 = this.vskcqLTQ;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            appCompatButton2 = null;
        }
        if (id2 == appCompatButton2.getId()) {
            tGEOvI2("save_button_clicked", "referral code bottom sheet", "/code_edit_screen");
            int valid_code = zECWbFJ().getVALID_CODE();
            ContactReferralViewModel contactReferralViewModelZECWbFJ = zECWbFJ();
            EditText editText = this.gmzPK;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
                editText = null;
            }
            if (valid_code == contactReferralViewModelZECWbFJ.lLajV96G(editText.getText().toString())) {
                EditText editText2 = this.gmzPK;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
                    editText2 = null;
                }
                String string = editText2.getText().toString();
                if (!CommonUtility.eszJ2B0a.baBvqf(string)) {
                    string = URLEncoder.encode(string, "UTF-8");
                }
                Intrinsics.checkNotNull(string);
                SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData("referralcode", new SFCacheDataType.StringTypeSF(string), true), false);
                ContactReferralViewModel contactReferralViewModelZECWbFJ2 = zECWbFJ();
                EditText editText3 = this.gmzPK;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
                    editText3 = null;
                }
                contactReferralViewModelZECWbFJ2.tsmgBj0M(editText3.getText().toString());
            }
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            AppCompatButton appCompatButton3 = this.vskcqLTQ;
            if (appCompatButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            } else {
                appCompatButton = appCompatButton3;
            }
            companion.jdF33N(appCompatButton);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setStyle(0, Mp.JQAVH.referral_bottom_sheet_theme);
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(final Dialog dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
        lNd998w.osx7Pl0E(requireActivity().getCurrentFocus());
        super.setupDialog(dialog, i10);
        lNd998w.eLbhX59K(dialog);
        View view = null;
        View viewInflate = View.inflate(getContext(), Mp.GU39Hcg.fragment_edit_referral_code, null);
        this.vo5p9AUA = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewInflate = null;
        }
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        initUI();
        View view2 = this.vo5p9AUA;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view2;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.paytm.referral.fragment.Jg4Z0Io9
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                LksRT6.sxFvHXY(dialog);
            }
        });
    }

    public final void tGEOvI2(String action, String category, String screen) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Fragment fragment = this.njNibPNp;
        if (fragment instanceof ContactReferralLandingFragment) {
            ((ContactReferralLandingFragment) fragment).fHcjTPEy(action, category, ((ContactReferralLandingFragment) fragment).b4SuACK(), "/code_edit_screen");
        }
    }

    public final void yhZm6() {
        zECWbFJ().getReferralCodeStatus().observe(this, new RNKsLmd() { // from class: net.one97.paytm.referral.fragment.XR9Xco
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                LksRT6.ncaY0ovd(this.njNibPNp, (net.one97.paytm.referral.model.NUIvmoc) obj);
            }
        });
        zECWbFJ().getNetworkCustomErrorCode().observe(this, new MY3jR(new Function1() { // from class: net.one97.paytm.referral.fragment.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LksRT6.kizXFy(this.njNibPNp, (NetworkCustomError) obj);
            }
        }));
    }

    public final ContactReferralViewModel zECWbFJ() {
        ContactReferralViewModel contactReferralViewModel = this.dNE3s;
        if (contactReferralViewModel != null) {
            return contactReferralViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
        return null;
    }

    public final void zQo6G(String str) {
        tGEOvI2("error_message", "referral code bottom sheet", "/code_edit_screen");
        TextView textView = this.xINpNt2d;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
            textView = null;
        }
        textView.setText(str);
        EditText editText = this.gmzPK;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
            editText = null;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp((AppCompatActivity) activity, Mp.LNd998w.color_FD5154));
        TextView textView3 = this.xINpNt2d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
        } else {
            textView2 = textView3;
        }
        textView2.setVisibility(0);
        oBgel(str);
    }

    private final void initUI() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        nZA6mbkU((ContactReferralViewModel) net.one97.paytm.referral.utility.RFQ3AA8.eLbhX59K((AppCompatActivity) activity, ContactReferralViewModel.class));
        View view = this.vo5p9AUA;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        this.gmzPK = (EditText) view.findViewById(Mp.W7Cnq5.etRCode);
        View view2 = this.vo5p9AUA;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view2 = null;
        }
        this.zYD7SXW6 = (TextView) view2.findViewById(Mp.W7Cnq5.tvRCodeCount);
        View view3 = this.vo5p9AUA;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        AppCompatButton appCompatButton = (AppCompatButton) view3.findViewById(Mp.W7Cnq5.bRCodeSave);
        this.vskcqLTQ = appCompatButton;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            appCompatButton = null;
        }
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context contextRequireContext = requireContext();
        String str = npHpAFFKC.WVvNmWWtYaPrQO;
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, str);
        appCompatButton.setBackground(CommonMethods.Companion.dhljW(companion, contextRequireContext, Mp.LNd998w.color_00B8F5, 0, 20.0f, 20.0f, 20.0f, 20.0f, -1, -1, 4, null));
        View view4 = this.vo5p9AUA;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        this.xINpNt2d = (TextView) view4.findViewById(Mp.W7Cnq5.tvRCodeError);
        View view5 = this.vo5p9AUA;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view5 = null;
        }
        this.pz7TsV = (ImageButton) view5.findViewById(Mp.W7Cnq5.ibRCodeClose);
        View view6 = this.vo5p9AUA;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view6 = null;
        }
        View viewFindViewById = view6.findViewById(Mp.W7Cnq5.editReferralCodeContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
        ImageButton imageButton = this.pz7TsV;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeButton");
            imageButton = null;
        }
        imageButton.setOnClickListener(this);
        AppCompatButton appCompatButton2 = this.vskcqLTQ;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            appCompatButton2 = null;
        }
        appCompatButton2.setOnClickListener(this);
        awwDYus();
        yhZm6();
        tGEOvI2("code_sheet_visible", "referral code bottom sheet", "/code_edit_screen");
        EditText editText = this.gmzPK;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
            editText = null;
        }
        editText.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) requireActivity().getSystemService("input_method");
        Intrinsics.checkNotNull(inputMethodManager);
        EditText editText2 = this.gmzPK;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterCodeEditText");
            editText2 = null;
        }
        inputMethodManager.showSoftInput(editText2, 1);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, str);
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        View view7 = this.vo5p9AUA;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view7 = null;
        }
        constraintLayout.setBackground(companion.htsFy(contextRequireContext2, -1, xbU7b.eLbhX59K(view7, Mp.RFQ3AA8.backgroundOffsetWeak), 30.0f, 30.0f, 0.0f, 0.0f, -1, -1));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LksRT6.this.eKMa02P();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
