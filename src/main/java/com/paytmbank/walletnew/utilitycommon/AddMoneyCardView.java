package com.paytmbank.walletnew.utilitycommon;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.BlLMP4ep;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.MsY3Fb1M;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VxC6IxVA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AddMoneyCardView extends LinearLayout {
    public int aunfN;
    public float bBHqyf;
    public ImageView c7YX1WU9;
    public float cOkM2;
    public int ca3iT;
    public LinearLayout dNE3s;
    public LottieAnimationView egwiL;
    public TextView fdmP9GD;
    public TextView gmzPK;
    public float gzG2nSGx;
    public LottieAnimationView hPPIn;
    public ImageView i2VlO;
    public LinearLayout jac3rpKK;
    public float kEFka3;
    public int lw3QOa;
    public int lxTJQA;
    public float nhkrxQ;
    public LayoutInflater njNibPNp;
    public TextView pz7TsV;
    public float qLTwSRg;
    public String sRtu3PUY;
    public RelativeLayout tEbMphw;
    public RadioButton tsE7SX;
    public ImageView unpHX;
    public TextView vo5p9AUA;
    public TextView vskcqLTQ;
    public View vzUOf;
    public TextView xINpNt2d;
    public String xnFvJEz;
    public float ytgMq;
    public TextView zYD7SXW6;
    public int zigsCJW;

    public AddMoneyCardView(Context context) {
        super(context);
        aXYSYCVY(null);
    }

    private void setAnimation(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("payments_loader.json");
        lottieAnimationView.loop(true);
        lottieAnimationView.playAnimation();
    }

    public void aXYSYCVY(AttributeSet attributeSet) {
        this.njNibPNp = (LayoutInflater) getContext().getSystemService("layout_inflater");
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, MsY3Fb1M.AddMoneyCardView);
        try {
            this.zigsCJW = typedArrayObtainStyledAttributes.getResourceId(MsY3Fb1M.AddMoneyCardView_layoutFile, 0);
            this.lw3QOa = typedArrayObtainStyledAttributes.getResourceId(MsY3Fb1M.AddMoneyCardView_leftIcon, 0);
            this.ca3iT = typedArrayObtainStyledAttributes.getColor(MsY3Fb1M.AddMoneyCardView_circleColor, 0);
            int i10 = MsY3Fb1M.AddMoneyCardView_circleRadius;
            Resources resources = getResources();
            int i11 = BlLMP4ep.dimen_0dp;
            this.bBHqyf = typedArrayObtainStyledAttributes.getDimensionPixelSize(i10, (int) resources.getDimension(i11));
            this.xnFvJEz = typedArrayObtainStyledAttributes.getString(MsY3Fb1M.AddMoneyCardView_title);
            this.cOkM2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.AddMoneyCardView_titleTextSize, (int) getResources().getDimension(i11));
            this.sRtu3PUY = typedArrayObtainStyledAttributes.getString(MsY3Fb1M.AddMoneyCardView_subtitle);
            this.ytgMq = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.AddMoneyCardView_subTitleTextSize, (int) getResources().getDimension(i11));
            this.qLTwSRg = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.AddMoneyCardView_iconLeftMargin, (int) getResources().getDimension(i11));
            this.kEFka3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.AddMoneyCardView_iconTopMargin, (int) getResources().getDimension(i11));
            this.gzG2nSGx = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.AddMoneyCardView_iconHeight, (int) getResources().getDimension(i11));
            this.nhkrxQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.AddMoneyCardView_iconWidth, (int) getResources().getDimension(i11));
            this.aunfN = typedArrayObtainStyledAttributes.getColor(MsY3Fb1M.AddMoneyCardView_titleColor, -1);
            this.lxTJQA = typedArrayObtainStyledAttributes.getColor(MsY3Fb1M.AddMoneyCardView_subTitleColor, -1);
            typedArrayObtainStyledAttributes.recycle();
            int i12 = this.zigsCJW;
            View viewInflate = i12 == 0 ? this.njNibPNp.inflate(UpCEL.uam_card_view, (ViewGroup) null) : this.njNibPNp.inflate(i12, (ViewGroup) null);
            this.tsE7SX = (RadioButton) viewInflate.findViewById(IN53Wicu.rb_select);
            this.i2VlO = (ImageView) viewInflate.findViewById(IN53Wicu.icon);
            this.vo5p9AUA = (TextView) viewInflate.findViewById(IN53Wicu.title);
            this.gmzPK = (TextView) viewInflate.findViewById(IN53Wicu.subTitle);
            this.xINpNt2d = (TextView) viewInflate.findViewById(IN53Wicu.actionKnowMore);
            this.c7YX1WU9 = (ImageView) viewInflate.findViewById(IN53Wicu.circularImageView);
            this.unpHX = (ImageView) viewInflate.findViewById(IN53Wicu.iv_info);
            this.egwiL = (LottieAnimationView) viewInflate.findViewById(IN53Wicu.wallet_loader);
            this.vskcqLTQ = (TextView) viewInflate.findViewById(IN53Wicu.description);
            this.fdmP9GD = (TextView) viewInflate.findViewById(IN53Wicu.viewBalanceButton);
            this.hPPIn = (LottieAnimationView) viewInflate.findViewById(IN53Wicu.lav_progress);
            this.pz7TsV = (TextView) viewInflate.findViewById(IN53Wicu.tv_fee_title);
            this.jac3rpKK = (LinearLayout) viewInflate.findViewById(IN53Wicu.item_open_container);
            this.tEbMphw = (RelativeLayout) viewInflate.findViewById(IN53Wicu.rl_content);
            this.vzUOf = viewInflate.findViewById(IN53Wicu.v_divider);
            this.zYD7SXW6 = (TextView) viewInflate.findViewById(IN53Wicu.tv_ppb_account_status);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(IN53Wicu.btnProceedFD);
            this.dNE3s = linearLayout;
            linearLayout.setVisibility(8);
            setTitle(this.xnFvJEz);
            setSubTitle(this.sRtu3PUY);
            int i13 = this.aunfN;
            if (i13 != -1) {
                setTitleColor(i13);
            }
            int i14 = this.lxTJQA;
            if (i14 != -1) {
                setSubTitleColor(i14);
            }
            if (this.c7YX1WU9 != null && this.ca3iT != 0) {
                Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), VxC6IxVA.wallet_avatar_initials_background);
                kvnq9ju.MY3jR.uYRSwDm(drawableOsx7Pl0E, this.ca3iT);
                this.c7YX1WU9.setImageDrawable(drawableOsx7Pl0E);
                if (this.bBHqyf != 0.0f) {
                    ViewGroup.LayoutParams layoutParams = this.c7YX1WU9.getLayoutParams();
                    int i15 = (int) this.bBHqyf;
                    layoutParams.height = i15;
                    layoutParams.width = i15;
                    this.c7YX1WU9.setLayoutParams(layoutParams);
                }
            }
            ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(IN53Wicu.imageLayout);
            if (viewGroup != null && this.bBHqyf != 0.0f) {
                ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                int i16 = (int) this.bBHqyf;
                layoutParams2.height = i16;
                layoutParams2.width = i16;
                viewGroup.setLayoutParams(layoutParams2);
            }
            ImageView imageView = this.i2VlO;
            if (imageView != null) {
                int i17 = this.lw3QOa;
                if (i17 != 0) {
                    imageView.setImageResource(i17);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.i2VlO.getLayoutParams();
                if (this.qLTwSRg != getResources().getDimension(i11)) {
                    marginLayoutParams.leftMargin = (int) this.qLTwSRg;
                }
                if (this.kEFka3 != getResources().getDimension(i11)) {
                    marginLayoutParams.topMargin = (int) this.kEFka3;
                }
                if (this.nhkrxQ != getResources().getDimension(i11)) {
                    marginLayoutParams.width = (int) this.nhkrxQ;
                }
                if (this.gzG2nSGx != getResources().getDimension(i11)) {
                    marginLayoutParams.height = (int) this.gzG2nSGx;
                }
                this.i2VlO.setLayoutParams(marginLayoutParams);
            }
            removeAllViews();
            addView(viewInflate);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void eLbhX59K(boolean z10) {
        if (z10) {
            this.dNE3s.setVisibility(0);
        } else {
            this.dNE3s.setVisibility(8);
        }
    }

    public void eszJ2B0a(int i10) {
        View view = this.vzUOf;
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    public void setCircleColor(int i10) {
        this.ca3iT = i10;
        if (this.c7YX1WU9 == null || i10 == 0) {
            return;
        }
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), VxC6IxVA.wallet_avatar_initials_background);
        kvnq9ju.MY3jR.uYRSwDm(drawableOsx7Pl0E, this.ca3iT);
        this.c7YX1WU9.setImageDrawable(drawableOsx7Pl0E);
    }

    public void setClickListenerOnActionViewBalance(View.OnClickListener onClickListener) {
        TextView textView = this.fdmP9GD;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }

    public void setClickOnKnowMore(View.OnClickListener onClickListener) {
        TextView textView = this.xINpNt2d;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }

    public void setContentVisibility(int i10) {
        RelativeLayout relativeLayout = this.tEbMphw;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(i10);
        }
        View view = this.vzUOf;
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    public void setDescription(String str) {
        if (this.vskcqLTQ != null) {
            if (TextUtils.isEmpty(str)) {
                this.vskcqLTQ.setVisibility(8);
            } else {
                this.vskcqLTQ.setVisibility(0);
                this.vskcqLTQ.setText(str);
            }
        }
    }

    public void setIcon(int i10) {
        this.lw3QOa = i10;
        ImageView imageView = this.i2VlO;
        if (imageView != null) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10));
        }
    }

    @Override // android.view.View
    public void setId(int i10) {
        LinearLayout linearLayout = this.jac3rpKK;
        if (linearLayout != null) {
            linearLayout.setId(i10);
        }
    }

    public void setInfoIconVisibility(int i10) {
        this.unpHX.setVisibility(i10);
    }

    public void setInfoViewClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.unpHX;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setKnowMoreActionText(String str) {
        if (this.xINpNt2d != null) {
            if (TextUtils.isEmpty(str)) {
                this.xINpNt2d.setVisibility(8);
            } else {
                this.xINpNt2d.setVisibility(0);
                this.xINpNt2d.setText(str);
            }
        }
    }

    public void setKnowMoreActionVisibility(boolean z10) {
        this.xINpNt2d.setVisibility(z10 ? 0 : 8);
    }

    public void setOnClickListenerForProceedFD(View.OnClickListener onClickListener) {
        this.dNE3s.setOnClickListener(onClickListener);
    }

    public void setPpbAccountStatus(String str) {
        if (this.zYD7SXW6 != null) {
            if (TextUtils.isEmpty(str)) {
                this.zYD7SXW6.setVisibility(8);
            } else {
                this.zYD7SXW6.setVisibility(0);
                this.zYD7SXW6.setText(str);
            }
        }
    }

    public void setRadioButtonCheck(boolean z10) {
        this.tsE7SX.setChecked(z10);
    }

    public void setSubTitle(String str) {
        this.sRtu3PUY = str;
        if (this.gmzPK != null) {
            if (TextUtils.isEmpty(str)) {
                this.gmzPK.setVisibility(8);
            } else {
                this.gmzPK.setVisibility(0);
                this.gmzPK.setText(str);
            }
        }
    }

    public void setSubTitleColor(int i10) {
        TextView textView = this.gmzPK;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public void setSubTitleTextSize(float f10) {
        TextView textView;
        if (f10 == 0.0f || (textView = this.gmzPK) == null) {
            return;
        }
        textView.setTextSize(0, f10);
        this.ytgMq = f10;
    }

    public void setTitle(String str) {
        this.xnFvJEz = str;
        TextView textView = this.vo5p9AUA;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTitleColor(int i10) {
        TextView textView = this.vo5p9AUA;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public void setTitleSize(float f10) {
        TextView textView;
        if (f10 == 0.0f || (textView = this.vo5p9AUA) == null) {
            return;
        }
        textView.setTextSize(0, f10);
        this.cOkM2 = f10;
    }

    public void setTransactionFee(double d10) {
        if (this.pz7TsV != null) {
            if (Double.compare(d10, 0.0d) <= 0) {
                this.pz7TsV.setVisibility(8);
                this.unpHX.setVisibility(8);
            } else {
                this.pz7TsV.setText(getContext().getString(KOcix7AQ.uam_transfer_fee));
                this.pz7TsV.setVisibility(8);
                this.unpHX.setVisibility(8);
            }
        }
    }

    public void setViewBalanceActionVisibility(boolean z10) {
        this.fdmP9GD.setVisibility(z10 ? 0 : 8);
    }

    public void zDWsfFRp(boolean z10) {
        if (z10) {
            this.gmzPK.setVisibility(0);
            this.hPPIn.setVisibility(0);
        } else {
            this.gmzPK.setVisibility(8);
            this.hPPIn.setVisibility(8);
        }
    }

    public AddMoneyCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        aXYSYCVY(attributeSet);
    }

    public AddMoneyCardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        aXYSYCVY(attributeSet);
    }
}
