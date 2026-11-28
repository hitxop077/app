package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import fc6oya3h.RFQ3AA8;
import phbrmr.MY3jR;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Keypad extends TableLayout {
    public final Typeface OooO;
    public int OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public float OooO0Oo;
    public Drawable OooO0o;
    public Drawable OooO0o0;
    public OooO0O0 OooO0oO;
    public TableRow.LayoutParams OooO0oo;
    public TextView OooOO0;

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO00o implements View.OnClickListener {
        public final /* synthetic */ int OooO00o;

        public OooO00o(int i10) {
            this.OooO00o = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OooO0O0 oooO0O0 = Keypad.this.OooO0oO;
            if (oooO0O0 != null) {
                try {
                    oooO0O0.OooO00o(view, this.OooO00o + 7);
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface OooO0O0 {
        void OooO00o(View view, int i10);
    }

    public Keypad(Context context) {
        this(context, null);
    }

    private TableRow.LayoutParams getItemParamsNew() {
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(0, -1, 1.0f);
        this.OooO0oo = layoutParams;
        layoutParams.setMargins(10, 10, 10, 10);
        return this.OooO0oo;
    }

    private void setClickFeedback(View view) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(MY3jR.selectableItemBackground, typedValue, true);
        view.setBackgroundResource(typedValue.resourceId);
    }

    public final void OooO00o(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.Keypad, 0, 0);
        this.OooO0O0 = typedArrayObtainStyledAttributes.getColor(R.styleable.Keypad_keypad_bg_color, RFQ3AA8.eLbhX59K(getContext(), R.color.npci_text_disabled_light));
        int i10 = R.styleable.Keypad_key_digit_color;
        this.OooO00o = typedArrayObtainStyledAttributes.getColor(i10, RFQ3AA8.eLbhX59K(getContext(), R.color.npci_key_digit_color));
        this.OooO0OO = typedArrayObtainStyledAttributes.getColor(i10, RFQ3AA8.eLbhX59K(getContext(), R.color.npci_key_digit_color_alpha_new));
        this.OooO0Oo = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Keypad_key_digit_size, 32);
        this.OooO0o0 = RFQ3AA8.osx7Pl0E(getContext(), R.drawable.rounded_corner_new);
        this.OooO0o = RFQ3AA8.osx7Pl0E(getContext(), R.drawable.rounded_corner_main);
        this.OooO0oo = getItemParamsNew();
        typedArrayObtainStyledAttributes.recycle();
    }

    public final /* synthetic */ boolean OooO0O0(View view) {
        OooO0O0 oooO0O0 = this.OooO0oO;
        if (oooO0O0 == null) {
            return true;
        }
        try {
            oooO0O0.OooO00o(view, -999);
            return true;
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public final /* synthetic */ void OooO0OO(View view) {
        OooO0O0 oooO0O0 = this.OooO0oO;
        if (oooO0O0 != null) {
            try {
                oooO0O0.OooO00o(view, 7);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final /* synthetic */ void OooO0Oo(View view) {
        OooO0O0 oooO0O0 = this.OooO0oO;
        if (oooO0O0 != null) {
            try {
                oooO0O0.OooO00o(view, 66);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public String getSubmitButtonText() {
        return this.OooOO0.getText().toString();
    }

    public void setOnKeyPressCallback(OooO0O0 oooO0O0) {
        this.OooO0oO = oooO0O0;
    }

    public void setSubmitButtonText(String str) {
        TextView textView = this.OooOO0;
        if (textView != null) {
            textView.setText(str);
            this.OooOO0.setTypeface(this.OooO);
            this.OooOO0.setTextSize(20.0f);
        }
    }

    public Keypad(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OooO00o(attributeSet);
        this.OooO = GU39Hcg.oZ7qYn(getContext(), R.font.nunito_sans_10pt_bold);
        OooO00o();
    }

    public final void OooO00o() {
        setBackgroundColor(this.OooO0O0);
        setGravity(4);
        setWeightSum(4.0f);
        TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(0, -1, 0.7f);
        int i10 = 1;
        int i11 = 0;
        while (true) {
            if (i11 < 3) {
                TableRow tableRow = new TableRow(getContext());
                tableRow.setWeightSum(3.0f);
                tableRow.setLayoutParams(layoutParams);
                int i12 = 0;
                for (int i13 = 3; i12 < i13; i13 = 3) {
                    TextView textView = new TextView(getContext());
                    textView.setGravity(17);
                    textView.setTextColor(this.OooO00o);
                    textView.setTextSize(2, this.OooO0Oo);
                    textView.setText(String.valueOf(i10));
                    textView.setClickable(true);
                    textView.setFocusable(true);
                    textView.setPadding(0, 16, 0, 16);
                    TypedValue typedValue = new TypedValue();
                    getContext().getTheme().resolveAttribute(MY3jR.selectableItemBackground, typedValue, true);
                    textView.setBackgroundResource(typedValue.resourceId);
                    textView.setLayoutParams(this.OooO0oo);
                    setClickFeedback(textView);
                    textView.setOnClickListener(new OooO00o(i10));
                    textView.setBackground(RFQ3AA8.osx7Pl0E(getContext(), R.drawable.rounded_corner_new));
                    textView.setElevation(0.0f);
                    tableRow.addView(textView);
                    i10++;
                    i12++;
                }
                addView(tableRow);
                i11++;
            } else {
                TableRow tableRow2 = new TableRow(getContext());
                tableRow2.setWeightSum(3.0f);
                tableRow2.setLayoutParams(layoutParams);
                TypedValue typedValue2 = new TypedValue();
                TextView textView2 = new TextView(getContext());
                textView2.setGravity(17);
                textView2.setClickable(true);
                textView2.setFocusable(true);
                textView2.setPadding(0, 16, 0, 16);
                textView2.setLayoutParams(this.OooO0oo);
                setClickFeedback(textView2);
                textView2.setOnClickListener(new View.OnClickListener() { // from class: hu.Lx1jI
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.njNibPNp.OooO00o(view);
                    }
                });
                textView2.setOnLongClickListener(new View.OnLongClickListener() { // from class: hu.Bv3FS
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return this.njNibPNp.OooO0O0(view);
                    }
                });
                textView2.setBackground(RFQ3AA8.osx7Pl0E(getContext(), R.drawable.delete_key));
                textView2.setElevation(0.0f);
                tableRow2.addView(textView2);
                TextView textView3 = new TextView(getContext());
                textView3.setGravity(17);
                textView3.setTextColor(this.OooO00o);
                textView3.setText(String.valueOf(0));
                textView3.setClickable(true);
                textView3.setFocusable(true);
                textView3.setTextSize(2, this.OooO0Oo);
                getContext().getTheme().resolveAttribute(MY3jR.selectableItemBackground, typedValue2, true);
                textView3.setBackgroundResource(typedValue2.resourceId);
                textView3.setLayoutParams(this.OooO0oo);
                textView3.setPadding(0, 16, 0, 16);
                setClickFeedback(textView3);
                textView3.setOnClickListener(new View.OnClickListener() { // from class: hu.VVpVRy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.njNibPNp.OooO0OO(view);
                    }
                });
                textView3.setBackground(this.OooO0o0);
                textView3.setElevation(0.0f);
                tableRow2.addView(textView3);
                TextView textView4 = new TextView(getContext());
                this.OooOO0 = textView4;
                textView4.setGravity(17);
                this.OooOO0.setTextColor(this.OooO0OO);
                this.OooOO0.setTextSize(getContext().getResources().getDimension(R.dimen.six));
                this.OooOO0.setTypeface(null, 1);
                this.OooOO0.setClickable(true);
                this.OooOO0.setFocusable(true);
                this.OooOO0.setLayoutParams(this.OooO0oo);
                setClickFeedback(this.OooOO0);
                this.OooOO0.setOnClickListener(new View.OnClickListener() { // from class: hu.SFMiYa
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.njNibPNp.OooO0Oo(view);
                    }
                });
                this.OooOO0.setBackground(this.OooO0o);
                this.OooOO0.setElevation(0.0f);
                tableRow2.addView(this.OooOO0);
                addView(tableRow2);
                return;
            }
        }
    }

    public final /* synthetic */ void OooO00o(View view) {
        OooO0O0 oooO0O0 = this.OooO0oO;
        if (oooO0O0 != null) {
            try {
                oooO0O0.OooO00o(view, 67);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }
}
