package com.paytmbank.walletnew.passbook.customview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ToggleButton;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.UpCEL;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ToggleStatusButton extends LinearLayout {
    public ToggleButton njNibPNp;

    public ToggleStatusButton(Context context, String str) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(UpCEL.wallet_pass_search_toggle_button, (ViewGroup) this, false);
        ToggleButton toggleButton = (ToggleButton) viewInflate.findViewById(IN53Wicu.tb_pb_search);
        this.njNibPNp = toggleButton;
        toggleButton.setTextOn(str);
        this.njNibPNp.setTextOff(str);
        this.njNibPNp.setText(str);
        super.addView(viewInflate);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        throw new IllegalArgumentException("View addition not allowed here");
    }

    public final /* synthetic */ void eszJ2B0a(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(this);
    }

    public ToggleButton getToggleBtn() {
        return this.njNibPNp;
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.njNibPNp.isChecked();
    }

    public void setChecked(boolean z10) {
        this.njNibPNp.setChecked(z10);
    }

    @Override // android.view.View
    public void setOnClickListener(final View.OnClickListener onClickListener) {
        this.njNibPNp.setOnClickListener(new View.OnClickListener() { // from class: b9.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.eszJ2B0a(onClickListener, view);
            }
        });
    }
}
