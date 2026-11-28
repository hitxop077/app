package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.fragment.app.UvR31Td;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.ZKBAd;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS<S> extends androidx.fragment.app.VVpVRy {
    public TextView aunfN;
    public boolean bBHqyf;
    public CheckableImageButton c7YX1WU9;
    public int cOkM2;
    public CharSequence ca3iT;
    public DayViewDecorator dNE3s;
    public boolean egwiL;
    public DateSelector fdmP9GD;
    public CharSequence gzG2nSGx;
    public CharSequence hPPIn;
    public JQAVH i2VlO;
    public Button jac3rpKK;
    public CharSequence kEFka3;
    public CharSequence lw3QOa;
    public TextView lxTJQA;
    public int nhkrxQ;
    public CalendarConstraints pz7TsV;
    public int qLTwSRg;
    public CharSequence sRtu3PUY;
    public CharSequence tEbMphw;
    public q2br1ibc.HicDZW unpHX;
    public Gyx10a vskcqLTQ;
    public int xINpNt2d;
    public int xnFvJEz;
    public int ytgMq;
    public int zigsCJW;
    public static final Object vzUOf = "CONFIRM_BUTTON_TAG";
    public static final Object tsE7SX = "CANCEL_BUTTON_TAG";
    public static final Object rNBr2J6 = "TOGGLE_BUTTON_TAG";
    public final LinkedHashSet njNibPNp = new LinkedHashSet();
    public final LinkedHashSet vo5p9AUA = new LinkedHashSet();
    public final LinkedHashSet gmzPK = new LinkedHashSet();
    public final LinkedHashSet zYD7SXW6 = new LinkedHashSet();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it2 = Bv3FS.this.vo5p9AUA.iterator();
            while (it2.hasNext()) {
                ((View.OnClickListener) it2.next()).onClick(view);
            }
            Bv3FS.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends VI3TfJlk {
        public LNd998w() {
        }

        @Override // com.google.android.material.datepicker.VI3TfJlk
        public void aXYSYCVY(Object obj) {
            Bv3FS bv3FS = Bv3FS.this;
            bv3FS.cHqesYC(bv3FS.zQo6G());
            Bv3FS.this.jac3rpKK.setEnabled(Bv3FS.this.oBgel().g6RGH0());
        }

        @Override // com.google.android.material.datepicker.VI3TfJlk
        public void eszJ2B0a() {
            Bv3FS.this.jac3rpKK.setEnabled(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it2 = Bv3FS.this.njNibPNp.iterator();
            if (!it2.hasNext()) {
                Bv3FS.this.dismiss();
            } else {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                Bv3FS.this.ncaY0ovd();
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements RNKsLmd {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ View vo5p9AUA;

        public RFQ3AA8(int i10, View view, int i11) {
            this.njNibPNp = i10;
            this.vo5p9AUA = view;
            this.gmzPK = i11;
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            int i10 = hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.oZ7qYn()).aXYSYCVY;
            if (this.njNibPNp >= 0) {
                this.vo5p9AUA.getLayoutParams().height = this.njNibPNp + i10;
                View view2 = this.vo5p9AUA;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.vo5p9AUA;
            view3.setPadding(view3.getPaddingLeft(), this.gmzPK + i10, this.vo5p9AUA.getPaddingRight(), this.vo5p9AUA.getPaddingBottom());
            return hTDmd;
        }
    }

    public static Drawable dxmdhl6(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, epklhjf.MY3jR.aXYSYCVY(context, g13xi.XbU7b.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], epklhjf.MY3jR.aXYSYCVY(context, g13xi.XbU7b.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    public static boolean eYV4OT(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(qphrm.AAnYcst.zDWsfFRp(context, g13xi.RFQ3AA8.materialCalendarStyle, JQAVH.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    public static /* synthetic */ void fNlKEW8(Bv3FS bv3FS, View view) {
        bv3FS.jac3rpKK.setEnabled(bv3FS.oBgel().g6RGH0());
        bv3FS.c7YX1WU9.toggle();
        bv3FS.xnFvJEz = bv3FS.xnFvJEz == 1 ? 0 : 1;
        bv3FS.bPMWP(bv3FS.c7YX1WU9);
        bv3FS.xdu68();
    }

    public static boolean nZA6mbkU(Context context) {
        return eYV4OT(context, R.attr.windowFullscreen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector oBgel() {
        if (this.fdmP9GD == null) {
            this.fdmP9GD = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.fdmP9GD;
    }

    public static boolean sxFvHXY(Context context) {
        return eYV4OT(context, g13xi.RFQ3AA8.nestedScrollable);
    }

    public static int yhZm6(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_calendar_content_padding);
        int i10 = Month.oZ7qYn().zYD7SXW6;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_calendar_day_width) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_calendar_month_horizontal_padding));
    }

    public static CharSequence zECWbFJ(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    public final boolean awwDYus() {
        return getResources().getConfiguration().orientation == 2;
    }

    public final void bPMWP(CheckableImageButton checkableImageButton) {
        this.c7YX1WU9.setContentDescription(this.xnFvJEz == 1 ? checkableImageButton.getContext().getString(g13xi.Lx1jI.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(g13xi.Lx1jI.mtrl_picker_toggle_to_text_input_mode));
    }

    public void cHqesYC(String str) {
        this.lxTJQA.setContentDescription(tGEOvI2());
        this.lxTJQA.setText(str);
    }

    public final void eKMa02P(Context context) {
        this.c7YX1WU9.setTag(rNBr2J6);
        this.c7YX1WU9.setImageDrawable(dxmdhl6(context));
        this.c7YX1WU9.setChecked(this.xnFvJEz != 0);
        B7egvu.iQPti(this.c7YX1WU9, null);
        bPMWP(this.c7YX1WU9);
        this.c7YX1WU9.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.fNlKEW8(this.njNibPNp, view);
            }
        });
    }

    public final int kizXFy(Context context) {
        int i10 = this.xINpNt2d;
        return i10 != 0 ? i10 : oBgel().cn2fu(context);
    }

    public final Object ncaY0ovd() {
        return oBgel().xtDvlagA();
    }

    public final void oXxpXY(Window window) {
        if (this.egwiL) {
            return;
        }
        View viewFindViewById = requireView().findViewById(g13xi.W7Cnq5.fullscreen_header);
        com.google.android.material.internal.N1vNRFSd.eszJ2B0a(window, true, ZKBAd.oZ7qYn(viewFindViewById), null);
        B7egvu.oG3PNj(viewFindViewById, new RFQ3AA8(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.egwiL = true;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it2 = this.gmzPK.iterator();
        while (it2.hasNext()) {
            ((DialogInterface.OnCancelListener) it2.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.xINpNt2d = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.fdmP9GD = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.pz7TsV = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.dNE3s = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.zigsCJW = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.ca3iT = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.xnFvJEz = bundle.getInt("INPUT_MODE_KEY");
        this.cOkM2 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.sRtu3PUY = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.ytgMq = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.lw3QOa = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.qLTwSRg = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.kEFka3 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.nhkrxQ = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.gzG2nSGx = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.ca3iT;
        if (text == null) {
            text = requireContext().getResources().getText(this.zigsCJW);
        }
        this.hPPIn = text;
        this.tEbMphw = zECWbFJ(text);
    }

    @Override // androidx.fragment.app.VVpVRy
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), kizXFy(requireContext()));
        Context context = dialog.getContext();
        this.bBHqyf = nZA6mbkU(context);
        int i10 = g13xi.RFQ3AA8.materialCalendarStyle;
        int i11 = g13xi.Bv3FS.Widget_MaterialComponents_MaterialCalendar;
        this.unpHX = new q2br1ibc.HicDZW(context, null, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, g13xi.VVpVRy.MaterialCalendar, i10, i11);
        int color = typedArrayObtainStyledAttributes.getColor(g13xi.VVpVRy.MaterialCalendar_backgroundTint, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.unpHX.sVizei(context);
        this.unpHX.oqgjooY(ColorStateList.valueOf(color));
        this.unpHX.akPTh9t(B7egvu.n84TFkA9(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.bBHqyf ? g13xi.HicDZW.mtrl_picker_fullscreen : g13xi.HicDZW.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        DayViewDecorator dayViewDecorator = this.dNE3s;
        if (dayViewDecorator != null) {
            dayViewDecorator.oZ7qYn(context);
        }
        if (this.bBHqyf) {
            viewInflate.findViewById(g13xi.W7Cnq5.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(yhZm6(context), -2));
        } else {
            viewInflate.findViewById(g13xi.W7Cnq5.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(yhZm6(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(g13xi.W7Cnq5.mtrl_picker_header_selection_text);
        this.lxTJQA = textView;
        B7egvu.pGHyP(textView, 1);
        this.c7YX1WU9 = (CheckableImageButton) viewInflate.findViewById(g13xi.W7Cnq5.mtrl_picker_header_toggle);
        this.aunfN = (TextView) viewInflate.findViewById(g13xi.W7Cnq5.mtrl_picker_title_text);
        eKMa02P(context);
        this.jac3rpKK = (Button) viewInflate.findViewById(g13xi.W7Cnq5.confirm_button);
        if (oBgel().g6RGH0()) {
            this.jac3rpKK.setEnabled(true);
        } else {
            this.jac3rpKK.setEnabled(false);
        }
        this.jac3rpKK.setTag(vzUOf);
        CharSequence charSequence = this.sRtu3PUY;
        if (charSequence != null) {
            this.jac3rpKK.setText(charSequence);
        } else {
            int i10 = this.cOkM2;
            if (i10 != 0) {
                this.jac3rpKK.setText(i10);
            }
        }
        CharSequence charSequence2 = this.lw3QOa;
        if (charSequence2 != null) {
            this.jac3rpKK.setContentDescription(charSequence2);
        } else if (this.ytgMq != 0) {
            this.jac3rpKK.setContentDescription(getContext().getResources().getText(this.ytgMq));
        }
        this.jac3rpKK.setOnClickListener(new MY3jR());
        Button button = (Button) viewInflate.findViewById(g13xi.W7Cnq5.cancel_button);
        button.setTag(tsE7SX);
        CharSequence charSequence3 = this.kEFka3;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.qLTwSRg;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.gzG2nSGx;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.nhkrxQ != 0) {
            button.setContentDescription(getContext().getResources().getText(this.nhkrxQ));
        }
        button.setOnClickListener(new AAnYcst());
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it2 = this.zYD7SXW6.iterator();
        while (it2.hasNext()) {
            ((DialogInterface.OnDismissListener) it2.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.xINpNt2d);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.fdmP9GD);
        CalendarConstraints.AAnYcst aAnYcst = new CalendarConstraints.AAnYcst(this.pz7TsV);
        JQAVH jqavh = this.i2VlO;
        Month monthYhZm6 = jqavh == null ? null : jqavh.yhZm6();
        if (monthYhZm6 != null) {
            aAnYcst.aXYSYCVY(monthYhZm6.fdmP9GD);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aAnYcst.eszJ2B0a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.dNE3s);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.zigsCJW);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.ca3iT);
        bundle.putInt("INPUT_MODE_KEY", this.xnFvJEz);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.cOkM2);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.sRtu3PUY);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.ytgMq);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.lw3QOa);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.qLTwSRg);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.kEFka3);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.nhkrxQ);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.gzG2nSGx);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.bBHqyf) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.unpHX);
            oXxpXY(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.unpHX, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new mc7vp1.MY3jR(requireDialog(), rect));
        }
        xdu68();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        this.vskcqLTQ.catQJwg();
        super.onStop();
    }

    public final String tGEOvI2() {
        return oBgel().kHUok5hr(requireContext());
    }

    public final void xdu68() {
        int iKizXFy = kizXFy(requireContext());
        JQAVH jqavhAwwDYus = JQAVH.awwDYus(oBgel(), iKizXFy, this.pz7TsV, this.dNE3s);
        this.i2VlO = jqavhAwwDYus;
        Gyx10a gyx10aFNlKEW8 = jqavhAwwDYus;
        if (this.xnFvJEz == 1) {
            gyx10aFNlKEW8 = VVpVRy.fNlKEW8(oBgel(), iKizXFy, this.pz7TsV);
        }
        this.vskcqLTQ = gyx10aFNlKEW8;
        y2LsG();
        cHqesYC(zQo6G());
        UvR31Td uvR31TdRtsRj = getChildFragmentManager().rtsRj();
        uvR31TdRtsRj.oyaOvpOs(g13xi.W7Cnq5.mtrl_calendar_frame, this.vskcqLTQ);
        uvR31TdRtsRj.q1ORKN();
        this.vskcqLTQ.ekiPo(new LNd998w());
    }

    public final void y2LsG() {
        this.aunfN.setText((this.xnFvJEz == 1 && awwDYus()) ? this.tEbMphw : this.hPPIn);
    }

    public String zQo6G() {
        return oBgel().aaT6EaG(getContext());
    }
}
