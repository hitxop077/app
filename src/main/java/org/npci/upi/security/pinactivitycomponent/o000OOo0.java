package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import easypay.manager.Constants;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.List;
import org.npci.upi.security.pinactivitycomponent.widget.FormItemEditText;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o000OOo0 extends RecyclerView.GU39Hcg {
    public SwitchCompat OooO;
    public final Context OooO00o;
    public List OooO0O0;
    public AppCompatTextView OooO0OO;
    public AppCompatTextView OooO0Oo;
    public AppCompatTextView OooO0o;
    public AppCompatTextView OooO0o0;
    public AppCompatImageView OooO0oO;
    public LinearLayoutCompat OooO0oo;
    public FormItemEditText OooOO0;
    public final o000OO00 OooOOO0;
    public SharedPreferences OooOOo0;
    public int OooOO0O = 0;
    public int OooOO0o = 0;
    public final TranslateAnimation OooOOO = new TranslateAnimation(0.0f, 10.0f, 0.0f, 0.0f);
    public CountDownTimer OooOOOO = null;
    public boolean OooOOOo = false;
    public int OooOOo = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0O0 extends CountDownTimer {
        public OooO0O0(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            o000OOo0 o000ooo0 = o000OOo0.this;
            o000ooo0.OooOOOo = false;
            if (o000ooo0.OooOOo > 0) {
                o000ooo0.OooO0o.setText("RESEND OTP");
            } else {
                o000ooo0.OooO00o("HIDE_TIMER", "HIDE");
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            o000OOo0 o000ooo0 = o000OOo0.this;
            o000ooo0.OooOOOo = true;
            o000ooo0.OooO0o.setText((((int) (j10 / 1000)) % 60) + "s");
        }
    }

    public o000OOo0(Context context, ArrayList arrayList, o000OO00 o000oo00) {
        this.OooO00o = context;
        this.OooO0O0 = arrayList;
        this.OooOOO0 = o000oo00;
    }

    public final void OooO() {
        this.OooOOOO = new OooO0O0(OooOOO.OooOO0, 1000L).start();
    }

    public void OooO00o(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        str.getClass();
        switch (str) {
            case "ERROR-IV":
                this.OooO0OO.setText("");
                this.OooO0OO.setVisibility(0);
                this.OooO0o.setVisibility(4);
                this.OooO0OO.setCompoundDrawablesWithIntrinsicBounds(RFQ3AA8.osx7Pl0E(this.OooO00o, R.drawable.ic_error_icon), (Drawable) null, (Drawable) null, (Drawable) null);
                this.OooO0OO.setText(str2);
                this.OooO0OO.setTextColor(RFQ3AA8.eLbhX59K(this.OooO00o, R.color.npci_color_orange));
                this.OooOOO.setDuration(500L);
                this.OooOOO.setInterpolator(new CycleInterpolator(2.0f));
                this.OooO0OO.startAnimation(this.OooOOO);
                this.OooOOO.setAnimationListener(new OooO00o());
                break;
            case "INFO":
            case "RETRY":
                this.OooO0OO.setVisibility(0);
                this.OooO0OO.setCompoundDrawables(null, null, null, null);
                this.OooO0OO.setText(str2);
                this.OooO0OO.setTextColor(RFQ3AA8.eLbhX59K(this.OooO00o, R.color.pb_color));
                break;
            case "TIMER":
                this.OooO0OO.setVisibility(4);
                this.OooO0oO.setVisibility(4);
                this.OooO0o.setVisibility(0);
                this.OooO0o.setCompoundDrawables(null, null, null, null);
                this.OooO0o.setTextColor(RFQ3AA8.eLbhX59K(this.OooO00o, R.color.pb_color));
                break;
            case "CARD_EXP":
                this.OooO0OO.setVisibility(0);
                this.OooO0oO.setVisibility(4);
                this.OooO0o.setVisibility(4);
                this.OooO0OO.setText(str2);
                this.OooO0OO.setCompoundDrawablesWithIntrinsicBounds(RFQ3AA8.osx7Pl0E(this.OooO00o, R.drawable.ic_edit_icon), (Drawable) null, (Drawable) null, (Drawable) null);
                this.OooO0OO.setTextColor(RFQ3AA8.eLbhX59K(this.OooO00o, R.color.pb_color));
                break;
            case "HIDE_TIMER":
                this.OooO0OO.setVisibility(4);
                this.OooO0oO.setVisibility(4);
                this.OooO0o.setVisibility(4);
                break;
        }
    }

    public final void OooO0O0() {
        this.OooO0OO.setVisibility(4);
    }

    public final void OooO0OO() {
        this.OooO0oO.setVisibility(4);
    }

    public o00 OooO0o() {
        return (o00) this.OooO0O0.get(this.OooOO0O);
    }

    public List OooO0o0() {
        List list = this.OooO0O0;
        return list != null ? list : new ArrayList();
    }

    public String OooO0oO() {
        FormItemEditText formItemEditText = this.OooOO0;
        return (formItemEditText == null || formItemEditText.getText() == null) ? "" : this.OooOO0.getText().toString();
    }

    public final void OooO0oo() {
        this.OooO0OO.setVisibility(4);
        this.OooO0o.setVisibility(4);
        this.OooO0oO.setVisibility(0);
    }

    public void OooOO0() {
        CountDownTimer countDownTimer = this.OooOOOO;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.OooO0O0;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(OooO0OO oooO0OO, int i10) {
        oooO0OO.setIsRecyclable(false);
        int adapterPosition = oooO0OO.getAdapterPosition();
        this.OooOO0O = adapterPosition;
        int i11 = this.OooOO0o;
        if (adapterPosition > i11) {
            oooO0OO.itemView.startAnimation(AnimationUtils.loadAnimation(this.OooO00o, R.anim.npci_slide_in_from_right));
        } else if (i11 != 0) {
            oooO0OO.itemView.startAnimation(AnimationUtils.loadAnimation(this.OooO00o, R.anim.npci_slide_in_from_left));
        }
        this.OooOO0o = this.OooOO0O;
        oooO0OO.OooO00o((o00) this.OooO0O0.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public OooO0OO onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new OooO0OO(LayoutInflater.from(this.OooO00o).inflate(R.layout.layout_pi_data, viewGroup, false));
    }

    public void OooO0Oo() {
    }

    public final int OooO00o(float f10) {
        return (int) (f10 * (this.OooO00o.getResources().getDisplayMetrics().densityDpi / Constants.ACTION_NB_PREVIOUS_BTN_CLICKED));
    }

    public void OooO00o() {
        this.OooOO0.setText("");
    }

    public o00 OooO00o(int i10) {
        return (o00) this.OooO0O0.get(i10);
    }

    public void OooO00o(String str) {
        if (this.OooOO0.getText() != null) {
            this.OooOO0.getText().replace(0, this.OooOO0.length(), str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0OO extends RecyclerView.GMtmhHQ {
        public OooO0OO(View view) {
            super(view);
        }

        public void OooO00o(final o00 o00Var) {
            o000OOo0.this.OooO0Oo = (AppCompatTextView) this.itemView.findViewById(R.id.tv_pi_title);
            o000OOo0.this.OooOO0 = (FormItemEditText) this.itemView.findViewById(R.id.et_pi_input);
            o000OOo0.this.OooO0OO = (AppCompatTextView) this.itemView.findViewById(R.id.tv_pi_message);
            o000OOo0.this.OooO0o = (AppCompatTextView) this.itemView.findViewById(R.id.tv_pi_timer);
            o000OOo0.this.OooO0oO = (AppCompatImageView) this.itemView.findViewById(R.id.iv_pi_completed);
            o000OOo0.this.OooO0o0 = (AppCompatTextView) this.itemView.findViewById(R.id.tv_educational_info);
            o000OOo0.this.OooO0oo = (LinearLayoutCompat) this.itemView.findViewById(R.id.ll_maestro_card);
            o000OOo0.this.OooO = (SwitchCompat) this.itemView.findViewById(R.id.sc_maestro_card);
            o000OOo0.this.OooO0Oo.setText(o00Var.OooO());
            int i10 = Integer.parseInt(o00Var.OooOO0o());
            o000OOo0.this.OooOO0.setMaxLength(i10);
            if (o00Var.OooOO0O().equalsIgnoreCase("PIN")) {
                o000OOo0.this.OooOO0.setViewShape(0);
            } else if (o00Var.OooOO0O().equalsIgnoreCase("CARD_EXP")) {
                o000OOo0.this.OooOO0.setMaxLength(i10);
                o000OOo0.this.OooOO0.setViewShape(1);
                o000OOo0.this.OooOO0.setValidityField(true);
                o000OOo0.this.OooO00o("CARD_EXP", "Edit Card Number");
                o000OOo0.this.OooO0OO.setOnClickListener(new View.OnClickListener() { // from class: hu.JmXmcSi
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.njNibPNp.OooO00o(o00Var, view);
                    }
                });
            } else {
                o000OOo0.this.OooOO0.setViewShape(1);
            }
            o000OOo0 o000ooo0 = o000OOo0.this;
            o000ooo0.OooOO0.setSpace(o000ooo0.OooO00o(1.0f));
            o000OOo0.this.OooOO0.setGravity(4);
            o000OOo0.this.OooOO0.setLineStrokeCentered(true);
            o000OOo0 o000ooo1 = o000OOo0.this;
            o000ooo1.OooOO0.setLineStrokeSelected(o000ooo1.OooO00o(10.0f));
            o000OOo0 o000ooo2 = o000OOo0.this;
            o000ooo2.OooOO0.setColorStates(RFQ3AA8.zDWsfFRp(o000ooo2.OooO00o, R.color.form_item_input_colors_transparent));
            o000OOo0.this.OooOO0.requestFocus();
            o000OOo0.this.OooOO0.setShowSoftInputOnFocus(false);
            o000OOo0.this.OooOO0.addTextChangedListener(new OooO00o(i10, o00Var));
            if (!o00Var.OooO0o0().isEmpty()) {
                o000OOo0.this.OooO0o0.setVisibility(0);
                o000OOo0.this.OooO0o0.setText(o00Var.OooO0o0());
            }
            if (o00Var.OooOO0().equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) && o00Var.OooO00o()) {
                o000OOo0.this.OooOOo = o00Var.OooO0O0();
                o000OOo0.this.OooO00o("TIMER", "START");
                o000OOo0.this.OooO();
                o000OOo0.this.OooO0o.setOnClickListener(new View.OnClickListener() { // from class: hu.Jg4Z0Io9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.njNibPNp.OooO0O0(o00Var, view);
                    }
                });
            }
            if (o00Var.OooO0Oo() != null && !o00Var.OooO0Oo().isEmpty()) {
                o000OOo0.this.OooO00o("ERROR-IV", o00Var.OooO0Oo());
            }
            if (o00Var.OooOO0().equalsIgnoreCase("CARD") && o00Var.OooO0oo().equalsIgnoreCase("CARDDETAILS") && o00Var.OooO0o() != null && !o00Var.OooO0o().isEmpty()) {
                o000OOo0.this.OooOO0.setText(o00Var.OooO0o());
                o000OOo0.this.OooOO0.post(new Runnable() { // from class: hu.XR9Xco
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.OooO00o();
                    }
                });
            }
            if (o00Var.OooOO0().equalsIgnoreCase("CARD") && o00Var.OooO0oo().equalsIgnoreCase("CARDDETAILS") && !o00Var.OooOO0O().equalsIgnoreCase("CARD_EXP")) {
                o000OOo0.this.OooO0oo.setVisibility(0);
                o000OOo0.this.OooO.setSelected(false);
                o000OOo0.this.OooO.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: hu.H8UuVVi
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                        this.njNibPNp.OooO00o(o00Var, compoundButton, z10);
                    }
                });
            }
            if (o00Var.OooOO0().equalsIgnoreCase("otp") && o00Var.OooO0oo().equalsIgnoreCase("AADHAAR")) {
                o000OOo0 o000ooo3 = o000OOo0.this;
                o000ooo3.OooOOo0 = o000ooo3.OooO00o.getSharedPreferences("DataUPI", 0);
                String string = o000OOo0.this.OooOOo0.getString("otp_type_aadhaar", "");
                if (string.isEmpty() || string.length() != Integer.parseInt(o00Var.OooOO0o())) {
                    return;
                }
                o000OOo0.this.OooO00o(string);
                return;
            }
            if (o00Var.OooOO0().equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) && o00Var.OooO0oo().equalsIgnoreCase("SMS")) {
                o000OOo0 o000ooo4 = o000OOo0.this;
                o000ooo4.OooOOo0 = o000ooo4.OooO00o.getSharedPreferences("DataUPI", 0);
                String string2 = o000OOo0.this.OooOOo0.getString("otp_type_bank", "");
                if (string2.isEmpty() || string2.length() != Integer.parseInt(o00Var.OooOO0o())) {
                    return;
                }
                o000OOo0.this.OooO00o(string2);
            }
        }

        public final /* synthetic */ void OooO0O0(o00 o00Var, View view) {
            o000OOo0 o000ooo0 = o000OOo0.this;
            if (o000ooo0.OooOOOo || o000ooo0.OooO0o.getText() == null || o000OOo0.this.OooO0o.getText().toString().isEmpty() || !o000OOo0.this.OooO0o.getText().toString().equalsIgnoreCase("RESEND OTP")) {
                return;
            }
            o000OOo0 o000ooo1 = o000OOo0.this;
            o000ooo1.OooOOo--;
            o000ooo1.OooO();
            o00Var.OooO0O0(true);
            o000OOo0.this.OooOOO0.OooO00o(o00Var);
            o00Var.OooO0O0(false);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class OooO00o implements TextWatcher {
            public final /* synthetic */ int OooO00o;
            public final /* synthetic */ o00 OooO0O0;

            public OooO00o(int i10, o00 o00Var) {
                this.OooO00o = i10;
                this.OooO0O0 = o00Var;
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                if (charSequence != null) {
                    if (charSequence.length() == this.OooO00o) {
                        o000OOo0.this.OooO0oo();
                        return;
                    }
                    if (this.OooO0O0.OooOO0O().equalsIgnoreCase("CARD_EXP")) {
                        o000OOo0.this.OooO0OO();
                        o000OOo0.this.OooO00o("CARD_EXP", "Edit Card Number");
                        return;
                    }
                    o000OOo0 o000ooo0 = o000OOo0.this;
                    if (o000ooo0.OooOOOo) {
                        o000ooo0.OooO00o("TIMER", "START");
                    } else {
                        o000ooo0.OooO0O0();
                        o000OOo0.this.OooO0OO();
                    }
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        }

        public final /* synthetic */ void OooO00o(o00 o00Var, View view) {
            o000OOo0.this.OooOOO0.OooO00o(o00Var);
        }

        public final /* synthetic */ void OooO00o() {
            o000OOo0.this.OooOO0.requestFocus();
        }

        public final /* synthetic */ void OooO00o(o00 o00Var, CompoundButton compoundButton, boolean z10) {
            o00Var.OooO0OO(z10);
            o000OOo0.this.OooOOO0.OooO00o(o00Var);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO00o implements Animation.AnimationListener {
        public OooO00o() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
