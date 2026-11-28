package com.paytmbank.walletnew.passbook.subWallet;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.walletwrapper.WalletBaseActivity;
import fc6oya3h.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class WalletLandingPageActivity extends WalletBaseActivity implements View.OnClickListener {
    private Button bContinueReading;
    private ImageView ivBackArrow;
    private ImageView ivBottomImage;
    private LinearLayout llBottomImage;
    private LinearLayout llPage2Text;
    private LinearLayout llRoot;
    private RelativeLayout rlContinueReading;
    private ScrollView scrollViewLandingPage;
    private TextView tvAddLinkWalletLanding;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, WalletLandingPageActivity.this.llRoot.getMeasuredHeight() - (WalletLandingPageActivity.this.llBottomImage.getMeasuredHeight() + WalletLandingPageActivity.this.findViewById(IN53Wicu.backHeaderLL).getMeasuredHeight()), 0, 0);
            WalletLandingPageActivity.this.llBottomImage.setLayoutParams(layoutParams);
        }
    }

    private void addDynamicMargin() {
        this.llBottomImage.getViewTreeObserver().addOnGlobalLayoutListener(new MY3jR());
    }

    private void addLinkToText() {
        String string = getString(KOcix7AQ.wallet_passbook_wallet_landing_page2_text3);
        int iIndexOf = string.indexOf("here");
        this.tvAddLinkWalletLanding.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvAddLinkWalletLanding.setHighlightColor(0);
        SpannableString spannableString = new SpannableString(string);
        int i10 = iIndexOf + 4;
        spannableString.setSpan("here", iIndexOf, i10, 33);
        spannableString.setSpan(new AAnYcst(), iIndexOf, i10, 33);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(GOEop.paytm_blue)), iIndexOf, i10, 33);
        this.tvAddLinkWalletLanding.setText(spannableString);
    }

    public static void slide_down(Context context, View view) {
        Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, view.getTop(), point.y);
        translateAnimation.setDuration(800L);
        view.startAnimation(translateAnimation);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == IN53Wicu.iv_back) {
            onBackPressed();
        } else if (view.getId() == IN53Wicu.btn_continue_reading) {
            this.llPage2Text.setVisibility(0);
            this.scrollViewLandingPage.smoothScrollTo(0, this.llRoot.getMeasuredHeight() - findViewById(IN53Wicu.backHeaderLL).getMeasuredHeight());
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(UpCEL.wallet_pass_activity_wallet_landing_page);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        this.rlContinueReading = (RelativeLayout) findViewById(IN53Wicu.rl_continue_reading);
        this.bContinueReading = (Button) findViewById(IN53Wicu.btn_continue_reading);
        this.tvAddLinkWalletLanding = (TextView) findViewById(IN53Wicu.tv_add_link_wallet_landing);
        this.llPage2Text = (LinearLayout) findViewById(IN53Wicu.ll_page2_text);
        this.ivBottomImage = (ImageView) findViewById(IN53Wicu.iv_bottom_image_wallet_landing_page);
        this.ivBackArrow = (ImageView) findViewById(IN53Wicu.iv_back);
        this.scrollViewLandingPage = (ScrollView) findViewById(IN53Wicu.scrollViewLandingPage);
        this.llBottomImage = (LinearLayout) findViewById(IN53Wicu.llBottomImage);
        this.llRoot = (LinearLayout) findViewById(IN53Wicu.llRoot);
        this.ivBackArrow.setOnClickListener(this);
        this.bContinueReading.setOnClickListener(this);
        addDynamicMargin();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ClickableSpan {
        public AAnYcst() {
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
        }
    }
}
