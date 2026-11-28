package com.paytm.android.chat.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.paytm.android.chat.AXWzg4r;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.fragment.CharPortraitView;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.IMpOqqn;
import p217h2.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class ChatHeadView extends FrameLayout {
    public RelativeLayout gmzPK;
    public ImageView njNibPNp;
    public CharPortraitView vo5p9AUA;

    public ChatHeadView(Context context) {
        super(context);
        eszJ2B0a(context);
    }

    public final void eszJ2B0a(Context context) {
        LayoutInflater.from(context).inflate(Jg4Z0Io9.chat_layout_chat_head_view, this);
        this.njNibPNp = (ImageView) findViewById(JmXmcSi.image_chat_head_view);
        this.vo5p9AUA = (CharPortraitView) findViewById(JmXmcSi.text_chat_head_view);
        this.gmzPK = (RelativeLayout) findViewById(JmXmcSi.container);
    }

    public TextView getInitialTextView() {
        return this.vo5p9AUA;
    }

    public void setContainerBG(int i10) {
        this.gmzPK.setBackgroundColor(getResources().getColor(i10));
    }

    public void setUI(String str, String str2) {
        setUI(str, str2, null, null, null);
    }

    public void setUI(String str, String str2, RFQ3AA8 rfq3aa8, Boolean bool) {
        setUI(str, str2, null, null, rfq3aa8, bool);
    }

    public ChatHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        eszJ2B0a(context);
    }

    public void setUI(String str, String str2, String str3, String str4) {
        setUI(str, str2, str3, str4, null);
    }

    public void setUI(String str, String str2, String str3, String str4, RFQ3AA8 rfq3aa8) {
        if (this.njNibPNp == null || this.vo5p9AUA == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.njNibPNp.setVisibility(0);
            this.vo5p9AUA.setVisibility(8);
            IMpOqqn.eszJ2B0a(getContext(), str, this.njNibPNp);
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            if (AppUtilKt.oFBLnx7(str2)) {
                this.njNibPNp.setVisibility(8);
                this.vo5p9AUA.setVisibility(0);
                this.vo5p9AUA.rjljd6i(str2, rfq3aa8);
                return;
            } else {
                this.njNibPNp.setVisibility(0);
                this.vo5p9AUA.setVisibility(8);
                this.njNibPNp.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), AXWzg4r.chat_avatar_icon));
                return;
            }
        }
        if (AppUtilKt.oFBLnx7(str3)) {
            this.vo5p9AUA.rjljd6i(str3, rfq3aa8);
            return;
        }
        this.njNibPNp.setVisibility(0);
        this.vo5p9AUA.setVisibility(8);
        this.njNibPNp.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), AXWzg4r.chat_avatar_icon));
    }

    public ChatHeadView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        eszJ2B0a(context);
    }

    public void setUI(String str, String str2, String str3, String str4, RFQ3AA8 rfq3aa8, Boolean bool) {
        if (this.njNibPNp == null || this.vo5p9AUA == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.njNibPNp.setVisibility(0);
            this.vo5p9AUA.setVisibility(8);
            IMpOqqn.aXYSYCVY(getContext(), str, this.njNibPNp, bool);
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            if (AppUtilKt.oFBLnx7(str2)) {
                this.njNibPNp.setVisibility(8);
                this.vo5p9AUA.setVisibility(0);
                this.vo5p9AUA.rjljd6i(str2, rfq3aa8);
                return;
            } else {
                this.njNibPNp.setVisibility(0);
                this.vo5p9AUA.setVisibility(8);
                this.njNibPNp.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), AXWzg4r.chat_avatar_icon));
                return;
            }
        }
        if (AppUtilKt.oFBLnx7(str3)) {
            this.vo5p9AUA.rjljd6i(str3, rfq3aa8);
            return;
        }
        this.njNibPNp.setVisibility(0);
        this.vo5p9AUA.setVisibility(8);
        this.njNibPNp.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), AXWzg4r.chat_avatar_icon));
    }
}
