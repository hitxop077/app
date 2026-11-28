package p125e2;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.utils.N1vNRFSd;
import com.paytm.android.chat.utils.O5Z56VT6;
import com.paytm.android.chat.utils.VVpVRy;
import com.paytm.utility.RoboTextView;
import fc6oya3h.RFQ3AA8;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public final Function0 aXYSYCVY;
    public final RoboTextView bsO5Vo;
    public final RoboTextView c1pvtY;
    public final RoboTextView dUI84;
    public final RoboTextView eImdmIyv;
    public final Function0 eLbhX59K;
    public final View eszJ2B0a;
    public final ImageView ivfTYNl;
    public final RoboTextView jAM6dcNA;
    public final ConstraintLayout mK94T;
    public final RoboTextView mTWLV;
    public final ImageView n84TFkA9;
    public final RoboTextView oZ7qYn;
    public final View osx7Pl0E;
    public final EditText oyaOvpOs;
    public final RecyclerView q1ORKN;
    public final ConstraintLayout qLLw0g;
    public final RoboTextView rJCQt16;
    public final ConstraintLayout rjljd6i;
    public final CheckBox rtsRj;
    public final RoboTextView sMxPLer;
    public final TextView uTIfLNK0;
    public final TextView uYRSwDm;
    public final RecyclerView yxejkub;
    public final Function0 zDWsfFRp;
    public final RoboTextView zPJpxWz;

    public XbU7b(View stickyHeader, FrameLayout flSplit, View parentView, Function0 onSearchBarFocusChange, Function0 onInfoTooltipClick, Function0 onSearchBarClick) {
        Intrinsics.checkNotNullParameter(stickyHeader, "stickyHeader");
        Intrinsics.checkNotNullParameter(flSplit, "flSplit");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(onSearchBarFocusChange, "onSearchBarFocusChange");
        Intrinsics.checkNotNullParameter(onInfoTooltipClick, "onInfoTooltipClick");
        Intrinsics.checkNotNullParameter(onSearchBarClick, "onSearchBarClick");
        this.eszJ2B0a = parentView;
        this.aXYSYCVY = onSearchBarFocusChange;
        this.eLbhX59K = onInfoTooltipClick;
        this.zDWsfFRp = onSearchBarClick;
        View viewFindViewById = flSplit.findViewById(JmXmcSi.ivInfo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivfTYNl = (ImageView) viewFindViewById;
        View viewFindViewById2 = flSplit.findViewById(JmXmcSi.separator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.osx7Pl0E = viewFindViewById2;
        View viewFindViewById3 = stickyHeader.findViewById(JmXmcSi.tvSearchResult);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.dUI84 = (RoboTextView) viewFindViewById3;
        View viewFindViewById4 = flSplit.findViewById(JmXmcSi.tvResetAmount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        RoboTextView roboTextView = (RoboTextView) viewFindViewById4;
        this.oZ7qYn = roboTextView;
        View viewFindViewById5 = stickyHeader.findViewById(JmXmcSi.clSearch);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.rjljd6i = (ConstraintLayout) viewFindViewById5;
        View viewFindViewById6 = flSplit.findViewById(JmXmcSi.tvAutoSplitEquallyHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.zPJpxWz = (RoboTextView) viewFindViewById6;
        View viewFindViewById7 = parentView.findViewById(JmXmcSi.clBottomBar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.qLLw0g = (ConstraintLayout) viewFindViewById7;
        View viewFindViewById8 = flSplit.findViewById(JmXmcSi.rvEquallySplit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.q1ORKN = (RecyclerView) viewFindViewById8;
        View viewFindViewById9 = parentView.findViewById(JmXmcSi.tvRemainingAmount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.uTIfLNK0 = (TextView) viewFindViewById9;
        View viewFindViewById10 = parentView.findViewById(JmXmcSi.tvRemainingAmountTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.uYRSwDm = (TextView) viewFindViewById10;
        View viewFindViewById11 = flSplit.findViewById(JmXmcSi.rvContacts);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.yxejkub = (RecyclerView) viewFindViewById11;
        View viewFindViewById12 = stickyHeader.findViewById(JmXmcSi.tvSelectionOption);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.mTWLV = (RoboTextView) viewFindViewById12;
        View viewFindViewById13 = flSplit.findViewById(JmXmcSi.tvTotalNumberOfMembers);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.rJCQt16 = (RoboTextView) viewFindViewById13;
        View viewFindViewById14 = flSplit.findViewById(JmXmcSi.tvMembersEditedDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.jAM6dcNA = (RoboTextView) viewFindViewById14;
        View viewFindViewById15 = flSplit.findViewById(JmXmcSi.cbAutoSplitEqually);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById15;
        this.rtsRj = checkBox;
        View viewFindViewById16 = stickyHeader.findViewById(JmXmcSi.etSearch);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.oyaOvpOs = (EditText) viewFindViewById16;
        View viewFindViewById17 = flSplit.findViewById(JmXmcSi.ivNoSearch);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.n84TFkA9 = (ImageView) viewFindViewById17;
        View viewFindViewById18 = flSplit.findViewById(JmXmcSi.tvNoResultsFound);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.bsO5Vo = (RoboTextView) viewFindViewById18;
        View viewFindViewById19 = flSplit.findViewById(JmXmcSi.tvNoResultsDesc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.sMxPLer = (RoboTextView) viewFindViewById19;
        View viewFindViewById20 = stickyHeader.findViewById(JmXmcSi.tvTotalMembersInGroup);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.c1pvtY = (RoboTextView) viewFindViewById20;
        View viewFindViewById21 = stickyHeader.findViewById(JmXmcSi.tvMembersSelectedDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.eImdmIyv = (RoboTextView) viewFindViewById21;
        View viewFindViewById22 = flSplit.findViewById(JmXmcSi.layoutNoSearchResults);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.mK94T = (ConstraintLayout) viewFindViewById22;
        roboTextView.setTextColor(RFQ3AA8.eLbhX59K(parentView.getContext(), NUIvmoc.chat_color_38101010));
        checkBox.setContentDescription(parentView.getContext().getString(LksRT6.chat_auto_split_equally));
    }

    public static final void jdF33N(XbU7b xbU7b, WindowManager windowManager, View view) {
        xbU7b.eLbhX59K.invoke();
        xbU7b.d3penA(windowManager);
    }

    public static final void nyeBEo(Function1 function1, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        function1.invoke(Boolean.valueOf(z10));
    }

    public static final void oZ7qYn(XbU7b xbU7b, View view, boolean z10) {
        if (z10) {
            xbU7b.aXYSYCVY.invoke();
        }
    }

    public static final void rjljd6i(XbU7b xbU7b, View view) {
        xbU7b.zDWsfFRp.invoke();
    }

    public static final void z3luKc(Function1 function1, XbU7b xbU7b, View view) {
        function1.invoke(Boolean.valueOf(xbU7b.rtsRj.isChecked()));
        xbU7b.q1ORKN.setVisibility(0);
    }

    public final TextView bsO5Vo() {
        return this.uYRSwDm;
    }

    public final RoboTextView c1pvtY() {
        return this.c1pvtY;
    }

    public final void ceTXybVl(boolean z10) {
        this.q1ORKN.setVisibility(z10 ? 0 : 8);
        this.oZ7qYn.setVisibility(z10 ? 0 : 8);
        this.ivfTYNl.setVisibility(z10 ? 0 : 8);
        this.zPJpxWz.setVisibility(z10 ? 0 : 8);
        this.rJCQt16.setVisibility(z10 ? 0 : 8);
        this.jAM6dcNA.setVisibility(z10 ? 0 : 8);
        this.osx7Pl0E.setVisibility(z10 ? 0 : 8);
        this.qLLw0g.setVisibility(z10 ? 0 : 8);
    }

    public final void d3penA(WindowManager windowManager) {
        View viewInflate = LayoutInflater.from(this.eszJ2B0a.getContext()).inflate(Jg4Z0Io9.chat_auto_split_info_popup_layout, (ViewGroup) null);
        Context context = this.eszJ2B0a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) N1vNRFSd.eLbhX59K(context, 240.0f), -2, true);
        viewInflate.setBackground(VVpVRy.eLbhX59K(O5Z56VT6.aXYSYCVY(12.0f), O5Z56VT6.aXYSYCVY(16.0f), O5Z56VT6.aXYSYCVY(24.0f), Integer.valueOf(RFQ3AA8.eLbhX59K(this.eszJ2B0a.getContext(), NUIvmoc.white))));
        popupWindow.showAsDropDown(this.ivfTYNl);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(0, O5Z56VT6.aXYSYCVY(26.0f), O5Z56VT6.aXYSYCVY(4.0f), 0);
        viewInflate.setLayoutParams(marginLayoutParams);
        mK94T(popupWindow, windowManager);
    }

    public final void dUI84(Function1 onTextChanged) {
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        this.oyaOvpOs.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: e2.MY3jR
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                XbU7b.oZ7qYn(this.njNibPNp, view, z10);
            }
        });
        this.oyaOvpOs.setOnClickListener(new View.OnClickListener() { // from class: e2.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.rjljd6i(this.njNibPNp, view);
            }
        });
        this.oyaOvpOs.addTextChangedListener(new MY3jR(onTextChanged, this));
    }

    public final RoboTextView eImdmIyv() {
        return this.rJCQt16;
    }

    public final void eTQUrp(boolean z10, final Function1 onCheckListener) {
        Intrinsics.checkNotNullParameter(onCheckListener, "onCheckListener");
        if (z10) {
            this.rtsRj.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e2.RFQ3AA8
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    XbU7b.nyeBEo(onCheckListener, compoundButton, z11);
                }
            });
        } else {
            this.rtsRj.setOnCheckedChangeListener(null);
            this.rtsRj.setChecked(true);
            this.oZ7qYn.setEnabled(false);
        }
        this.rtsRj.setVisibility(z10 ? 0 : 8);
    }

    public final void egsKh(boolean z10) {
        this.yxejkub.setVisibility(z10 ? 0 : 8);
        this.mTWLV.setVisibility(z10 ? 0 : 8);
        this.rjljd6i.setVisibility(z10 ? 0 : 8);
        this.c1pvtY.setVisibility(z10 ? 0 : 8);
        this.eImdmIyv.setVisibility(z10 ? 0 : 8);
    }

    public final void fk0tr(final Function1 resetListener) {
        Intrinsics.checkNotNullParameter(resetListener, "resetListener");
        this.oZ7qYn.setOnClickListener(new View.OnClickListener() { // from class: e2.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.z3luKc(resetListener, this, view);
            }
        });
    }

    public final void gA0EO(boolean z10) {
        this.mK94T.setVisibility(z10 ? 0 : 8);
        this.dUI84.setVisibility(z10 ? 0 : 8);
        this.n84TFkA9.setVisibility(z10 ? 0 : 8);
        this.bsO5Vo.setVisibility(z10 ? 0 : 8);
    }

    public final RoboTextView jAM6dcNA() {
        return this.eImdmIyv;
    }

    public final void mK94T(PopupWindow popupWindow, WindowManager windowManager) {
        Object parent = popupWindow.getContentView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        layoutParams2.flags |= 2;
        layoutParams2.dimAmount = 0.3f;
        windowManager.updateViewLayout(view, layoutParams2);
    }

    public final RecyclerView mTWLV() {
        return this.q1ORKN;
    }

    public final TextView n84TFkA9() {
        return this.uTIfLNK0;
    }

    public final RoboTextView oyaOvpOs() {
        return this.bsO5Vo;
    }

    public final EditText q1ORKN() {
        return this.oyaOvpOs;
    }

    public final CheckBox qLLw0g() {
        return this.rtsRj;
    }

    public final RoboTextView rJCQt16() {
        return this.jAM6dcNA;
    }

    public final RoboTextView rtsRj() {
        return this.sMxPLer;
    }

    public final RoboTextView sMxPLer() {
        return this.mTWLV;
    }

    public final ImageView uTIfLNK0() {
        return this.n84TFkA9;
    }

    public final ConstraintLayout uYRSwDm() {
        return this.mK94T;
    }

    public final void wtGiK9b(final WindowManager windowManager) {
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        this.ivfTYNl.setOnClickListener(new View.OnClickListener() { // from class: e2.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.jdF33N(this.njNibPNp, windowManager, view);
            }
        });
    }

    public final RecyclerView yxejkub() {
        return this.yxejkub;
    }

    public final void zPJpxWz(boolean z10) {
        this.oZ7qYn.setEnabled(z10);
        this.oZ7qYn.setTextColor(RFQ3AA8.eLbhX59K(this.eszJ2B0a.getContext(), z10 ? NUIvmoc.chat_color_00B8F5 : NUIvmoc.chat_color_38101010));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TextWatcher {
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ XbU7b vo5p9AUA;

        public MY3jR(Function1 function1, XbU7b xbU7b) {
            this.njNibPNp = function1;
            this.vo5p9AUA = xbU7b;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strValueOf = String.valueOf(editable);
            this.njNibPNp.invoke(strValueOf);
            this.vo5p9AUA.sMxPLer().setVisibility(strValueOf.length() == 0 ? 0 : 8);
            this.vo5p9AUA.c1pvtY().setVisibility(strValueOf.length() == 0 ? 0 : 8);
            this.vo5p9AUA.jAM6dcNA().setVisibility(strValueOf.length() == 0 ? 0 : 8);
            this.vo5p9AUA.dUI84.setVisibility(StringsKt.isBlank(strValueOf) ? 8 : 0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
