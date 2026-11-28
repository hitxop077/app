package net.one97.paytm;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Mck3C6 implements ViewTreeObserver.OnPreDrawListener, View.OnClickListener {
    public final Nm.MY3jR dNE3s;
    public final ImageView fdmP9GD;
    public final PopupWindow gmzPK;
    public LNd998w i2VlO;
    public final View njNibPNp;
    public float pz7TsV;
    public final int vo5p9AUA;
    public float vskcqLTQ;
    public final TextView xINpNt2d;
    public final LinearLayout zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Mck3C6.this.gmzPK.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void eszJ2B0a(Mck3C6 mck3C6);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Mck3C6.this.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public View aXYSYCVY;
        public Nm.MY3jR eLbhX59K;
        public final Context eszJ2B0a;
        public int zDWsfFRp = 80;

        public RFQ3AA8(Context context) {
            this.eszJ2B0a = context;
        }

        public RFQ3AA8 aXYSYCVY(View view) {
            this.aXYSYCVY = view;
            return this;
        }

        public RFQ3AA8 eLbhX59K(int i10) {
            this.zDWsfFRp = i10;
            return this;
        }

        public Mck3C6 eszJ2B0a() {
            int i10 = this.zDWsfFRp;
            if (i10 == 8388611 || i10 == 8388613) {
                if (this.aXYSYCVY.getLayoutDirection() == 1) {
                    this.zDWsfFRp = this.zDWsfFRp == 8388611 ? 5 : 3;
                } else {
                    this.zDWsfFRp &= 7;
                }
            }
            int i11 = this.zDWsfFRp;
            if (i11 != 48 && i11 != 80 && i11 != 3 && i11 != 5) {
                throw new IllegalArgumentException("Unsupported gravity - " + this.zDWsfFRp);
            }
            if (!this.eLbhX59K.ivfTYNl()) {
                return new Mck3C6(this.eszJ2B0a, this.aXYSYCVY, this.zDWsfFRp, this.eLbhX59K);
            }
            Context context = this.eszJ2B0a;
            View view = this.aXYSYCVY;
            int i12 = this.zDWsfFRp;
            Nm.MY3jR mY3jR = this.eLbhX59K;
            return new Mck3C6(context, view, i12, mY3jR, mY3jR.ivfTYNl());
        }

        public RFQ3AA8 zDWsfFRp(Nm.MY3jR mY3jR) {
            this.eLbhX59K = mY3jR;
            return this;
        }
    }

    public void aXYSYCVY() {
        this.zYD7SXW6.setPivotX(this.vskcqLTQ);
        this.zYD7SXW6.setPivotY(this.pz7TsV);
        this.zYD7SXW6.animate().setDuration(300L).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new AAnYcst());
    }

    public void eLbhX59K(LNd998w lNd998w) {
        this.i2VlO = lNd998w;
    }

    public void ivfTYNl(long j10) {
        new Handler(Looper.getMainLooper()).postDelayed(new MY3jR(), j10);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        LNd998w lNd998w = this.i2VlO;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(this);
        }
        aXYSYCVY();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        int iMax;
        int i10;
        this.zYD7SXW6.getViewTreeObserver().removeOnPreDrawListener(this);
        Context context = this.zYD7SXW6.getContext();
        if (!(context instanceof Activity)) {
            return false;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        Rect rect = new Rect();
        this.njNibPNp.getWindowVisibleDisplayFrame(rect);
        int i13 = rect.top;
        int[] iArr = new int[2];
        this.njNibPNp.getLocationInWindow(iArr);
        Rect rect2 = new Rect();
        this.njNibPNp.getLocalVisibleRect(rect2);
        int i14 = iArr[1] - i13;
        int i15 = iArr[0];
        int width = this.njNibPNp.getWidth();
        int height = this.njNibPNp.getHeight();
        int width2 = this.xINpNt2d.getWidth();
        int height2 = this.xINpNt2d.getHeight();
        int width3 = this.fdmP9GD.getWidth();
        int height3 = this.fdmP9GD.getHeight();
        int i16 = this.vo5p9AUA;
        if (i16 == 48 || i16 == 80) {
            int iMax2 = Math.max(width2, width3);
            int i17 = this.vo5p9AUA == 48 ? i14 - (height2 + height3) : rect2.bottom;
            int i18 = i15 + (width / 2);
            int i19 = i18 - (iMax2 / 2);
            if (i19 + iMax2 > i11) {
                i19 = i11 - iMax2;
            }
            Math.max(0, i19);
            this.zYD7SXW6.setPadding(i11 - (this.dNE3s.eLbhX59K().getMeasuredWidth() + 5), 0, 0, i12 - ((this.dNE3s.eLbhX59K().getMeasuredHeight() + rect2.bottom) + 100));
            this.vskcqLTQ = i18;
            this.pz7TsV = this.vo5p9AUA == 48 ? i14 : i17;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, rect2.bottom - 22, 2, 0);
            this.zYD7SXW6.setLayoutParams(layoutParams);
            return true;
        }
        int i20 = width2 + width3;
        int iMax3 = Math.max(height2, height3);
        if (this.vo5p9AUA == 3) {
            iMax = Math.max(0, i15 - i20);
            i10 = i11 - i15;
            this.xINpNt2d.setMaxWidth(((i11 - i10) - iMax) - width3);
        } else {
            iMax = width + i15;
            i10 = 0;
        }
        int i21 = i14 + (height / 2);
        int i22 = i21 - (iMax3 / 2);
        if (i22 + iMax3 > i12) {
            i22 = i12 - iMax3;
        }
        int iMax4 = Math.max(0, i22);
        this.zYD7SXW6.setPadding(iMax, iMax4, i10, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.fdmP9GD.getLayoutParams();
        marginLayoutParams.topMargin = (i21 - iMax4) - (height3 / 2);
        this.fdmP9GD.setLayoutParams(marginLayoutParams);
        this.vskcqLTQ = this.vo5p9AUA == 3 ? i15 : iMax;
        this.pz7TsV = i21;
        return true;
    }

    public void zDWsfFRp() {
        this.gmzPK.showAsDropDown(this.njNibPNp);
        this.zYD7SXW6.getViewTreeObserver().addOnPreDrawListener(this);
    }

    public Mck3C6(Context context, View view, int i10, Nm.MY3jR mY3jR) {
        this.njNibPNp = view;
        this.vo5p9AUA = i10;
        this.dNE3s = mY3jR;
        LinearLayout linearLayout = new LinearLayout(context);
        this.zYD7SXW6 = linearLayout;
        linearLayout.setOnClickListener(this);
        TextView textView = new TextView(context);
        this.xINpNt2d = textView;
        textView.setPadding(mY3jR.osx7Pl0E(), mY3jR.uYRSwDm(), mY3jR.oZ7qYn(), mY3jR.aXYSYCVY());
        textView.setGravity(mY3jR.qLLw0g());
        textView.setTextColor(mY3jR.zPJpxWz());
        textView.setTextSize(0, mY3jR.uTIfLNK0());
        textView.setTypeface(mY3jR.yxejkub(), mY3jR.mTWLV());
        int iDUI84 = mY3jR.dUI84();
        if (iDUI84 > 0) {
            textView.setLines(iDUI84);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        CharSequence charSequenceRjljd6i = mY3jR.rjljd6i();
        textView.setText(TextUtils.isEmpty(charSequenceRjljd6i) ? context.getString(mY3jR.q1ORKN()) : charSequenceRjljd6i);
        int iEszJ2B0a = mY3jR.eszJ2B0a();
        float fZDWsfFRp = mY3jR.zDWsfFRp();
        if (fZDWsfFRp > 0.0f) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iEszJ2B0a);
            gradientDrawable.setGradientType(0);
            gradientDrawable.setCornerRadius(fZDWsfFRp);
            textView.setBackgroundDrawable(gradientDrawable);
        } else {
            textView.setBackgroundColor(iEszJ2B0a);
        }
        ImageView imageView = new ImageView(context);
        this.fdmP9GD = imageView;
        imageView.setVisibility(8);
        imageView.setColorFilter(new PorterDuffColorFilter(iEszJ2B0a, PorterDuff.Mode.MULTIPLY));
        if (i10 == 3) {
            linearLayout.setOrientation(0);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
            imageView.setImageResource(R.drawable.ic_arrow_right_tooltip);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
        } else if (i10 == 5) {
            linearLayout.setOrientation(0);
            imageView.setImageResource(R.drawable.ic_arrow_left_tooltip);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        } else if (i10 == 48) {
            linearLayout.setOrientation(1);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
            imageView.setImageResource(R.drawable.ic_arrow_down_tooltip);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
        } else if (i10 == 80) {
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.gmzPK = new PopupWindow(linearLayout, -1, -1);
    }

    public Mck3C6(Context context, View view, int i10, Nm.MY3jR mY3jR, boolean z10) {
        this.njNibPNp = view;
        this.vo5p9AUA = i10;
        this.dNE3s = mY3jR;
        LinearLayout linearLayout = new LinearLayout(context);
        this.zYD7SXW6 = linearLayout;
        linearLayout.setOnClickListener(this);
        this.xINpNt2d = new TextView(context);
        int iEszJ2B0a = mY3jR.eszJ2B0a();
        ImageView imageView = new ImageView(context);
        this.fdmP9GD = imageView;
        imageView.setColorFilter(new PorterDuffColorFilter(iEszJ2B0a, PorterDuff.Mode.MULTIPLY));
        if (i10 == 3) {
            linearLayout.setOrientation(0);
            linearLayout.addView(mY3jR.eLbhX59K(), new LinearLayout.LayoutParams(-2, -2));
            imageView.setImageResource(R.drawable.ic_arrow_right_tooltip);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
        } else if (i10 == 5) {
            linearLayout.setOrientation(0);
            imageView.setImageResource(R.drawable.ic_arrow_left_tooltip);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(mY3jR.eLbhX59K(), new LinearLayout.LayoutParams(-2, -2));
        } else if (i10 == 48) {
            linearLayout.setOrientation(1);
            linearLayout.addView(mY3jR.eLbhX59K(), new LinearLayout.LayoutParams(-2, -2));
            imageView.setImageResource(R.drawable.ic_arrow_down_tooltip);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
        } else if (i10 == 80) {
            linearLayout.addView(mY3jR.eLbhX59K(), new LinearLayout.LayoutParams(-2, -2));
        }
        this.gmzPK = new PopupWindow(linearLayout, -1, -1);
    }
}
