package p051bi;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import fc6oya3h.RFQ3AA8;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.SFMiYa;
import net.one97.paytm.passbook.utility.FsJiNjAN;
import net.one97.paytm.passbook.utility.Lx1jI;
import net.one97.paytm.passbook.utility.UvR31Td;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd implements ViewTreeObserver.OnPreDrawListener, View.OnClickListener {
    public float dNE3s;
    public final LinearLayout fdmP9GD;
    public final int gmzPK;
    public float i2VlO;
    public final View njNibPNp;
    public ImageView pz7TsV;
    public final int vo5p9AUA;
    public final TextView vskcqLTQ;
    public final PopupWindow xINpNt2d;
    public final boolean zYD7SXW6;
    public static final AAnYcst zigsCJW = new AAnYcst(null);
    public static final int ca3iT = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public p051bi.MY3jR aXYSYCVY;
        public Long dUI84;
        public View eLbhX59K;
        public final Context eszJ2B0a;
        public boolean ivfTYNl;
        public int osx7Pl0E;
        public int zDWsfFRp;

        public final MY3jR aXYSYCVY(boolean z10) {
            this.ivfTYNl = z10;
            return this;
        }

        public final MY3jR eLbhX59K(Long l10) {
            this.dUI84 = l10;
            return this;
        }

        public final N1vNRFSd eszJ2B0a() {
            int i10;
            if (this.eszJ2B0a == null) {
                throw new IllegalArgumentException("Missing context");
            }
            View view = this.eLbhX59K;
            if (view == null) {
                throw new IllegalArgumentException("Missing anchor");
            }
            if (this.aXYSYCVY == null) {
                throw new IllegalArgumentException("Missing tooltip");
            }
            int i11 = this.osx7Pl0E;
            if (i11 == 8388611 || i11 == 8388613) {
                if (view.getLayoutDirection() == 1) {
                    i10 = this.osx7Pl0E == 8388611 ? 5 : 3;
                } else {
                    i10 = this.osx7Pl0E & 7;
                }
                this.osx7Pl0E = i10;
            }
            int i12 = this.osx7Pl0E;
            if (i12 == 48 || i12 == 80 || i12 == 3 || i12 == 5) {
                return new N1vNRFSd(this.eszJ2B0a, this.eLbhX59K, this.osx7Pl0E, this.zDWsfFRp, this.ivfTYNl, this.aXYSYCVY, this.dUI84, null);
            }
            throw new IllegalArgumentException(("Unsupported gravity - " + i12).toString());
        }

        public final MY3jR ivfTYNl(int i10) {
            this.zDWsfFRp = i10;
            return this;
        }

        public final MY3jR zDWsfFRp(int i10) {
            this.osx7Pl0E = i10;
            return this;
        }

        public MY3jR(Context context, p051bi.MY3jR mToolTip, View view) {
            Intrinsics.checkNotNullParameter(mToolTip, "mToolTip");
            Intrinsics.checkNotNullParameter(view, zkhTrzmEWKTQ.WjNu);
            this.eszJ2B0a = context;
            this.aXYSYCVY = mToolTip;
            this.eLbhX59K = view;
            this.ivfTYNl = true;
            this.osx7Pl0E = 80;
        }
    }

    public /* synthetic */ N1vNRFSd(Context context, View view, int i10, int i11, boolean z10, p051bi.MY3jR mY3jR, Long l10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, view, i10, i11, z10, mY3jR, l10);
    }

    public static void aXYSYCVY(N1vNRFSd n1vNRFSd) {
        n1vNRFSd.xINpNt2d.dismiss();
    }

    public static void eLbhX59K(N1vNRFSd n1vNRFSd) {
        n1vNRFSd.ivfTYNl(true);
    }

    public static final void zDWsfFRp(final N1vNRFSd n1vNRFSd) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bi.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.eLbhX59K(this.njNibPNp);
            }
        }, 100L);
    }

    public final void dUI84() {
        ivfTYNl(false);
        this.xINpNt2d.showAsDropDown(this.njNibPNp, 0, 0);
        this.fdmP9GD.getViewTreeObserver().addOnPreDrawListener(this);
    }

    public final void ivfTYNl(boolean z10) {
        View view;
        if (this.zYD7SXW6 || (view = this.njNibPNp) == null) {
            return;
        }
        view.setEnabled(z10);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        osx7Pl0E();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean z10;
        this.fdmP9GD.getViewTreeObserver().removeOnPreDrawListener(this);
        Context context = this.fdmP9GD.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return false;
        }
        activity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        Rect rect = new Rect();
        this.njNibPNp.getWindowVisibleDisplayFrame(rect);
        int i10 = rect.top;
        int[] iArr = new int[2];
        this.njNibPNp.getLocationInWindow(iArr);
        int i11 = (iArr[1] - i10) + this.gmzPK;
        int i12 = iArr[0];
        int width = this.njNibPNp.getWidth();
        int height = this.njNibPNp.getHeight();
        int width2 = this.vskcqLTQ.getWidth();
        int height2 = this.vskcqLTQ.getHeight();
        int width3 = this.pz7TsV.getWidth();
        int height3 = height2 + this.pz7TsV.getHeight();
        if (this.vo5p9AUA == 48) {
            Math.max(width2, width3);
            int i13 = (i11 - height3) + 20;
            int i14 = width / 2;
            z10 = false;
            FsJiNjAN.eszJ2B0a(this.fdmP9GD, 0, 20, 0, 0);
            ViewGroup.LayoutParams layoutParams = this.pz7TsV.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams2 = this.vskcqLTQ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            marginLayoutParams.topMargin = -3;
            marginLayoutParams.leftMargin = (Lx1jI.eszJ2B0a.eszJ2B0a(16.0f, activity) + i14) - (width3 / 2);
            this.pz7TsV.setLayoutParams(marginLayoutParams);
            this.vskcqLTQ.setLayoutParams((ViewGroup.MarginLayoutParams) layoutParams2);
            this.dNE3s = i12 + i14;
            this.i2VlO = this.vo5p9AUA == 48 ? i11 : i13;
        } else {
            z10 = false;
        }
        this.xINpNt2d.update(this.njNibPNp, -Lx1jI.eszJ2B0a.eszJ2B0a(16.0f, activity), -(height3 + height), -1, -1);
        return z10;
    }

    public final void osx7Pl0E() {
        this.xINpNt2d.dismiss();
    }

    public N1vNRFSd(Context context, View view, int i10, int i11, boolean z10, p051bi.MY3jR mY3jR, Long l10) {
        this.njNibPNp = view;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = z10;
        LinearLayout linearLayout = new LinearLayout(context);
        this.fdmP9GD = linearLayout;
        linearLayout.setOnClickListener(this);
        TextView textView = new TextView(context);
        this.vskcqLTQ = textView;
        textView.setTextAppearance(UvR31Td.rjljd6i(context, Bv3FS.paytmTextAppearanceBody));
        textView.setPadding(mY3jR.aXYSYCVY(), mY3jR.rjljd6i(), mY3jR.zDWsfFRp(), mY3jR.eszJ2B0a());
        textView.setGravity(mY3jR.dUI84());
        textView.setTextColor(mY3jR.osx7Pl0E());
        textView.setElevation(20.0f);
        int iELbhX59K = mY3jR.eLbhX59K();
        if (iELbhX59K > 0) {
            textView.setLines(iELbhX59K);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        textView.setText(TextUtils.isEmpty(mY3jR.ivfTYNl()) ? context.getString(mY3jR.oZ7qYn()) : mY3jR.ivfTYNl());
        textView.setBackground(RFQ3AA8.osx7Pl0E(context, SFMiYa.pb_tooltip_border));
        ImageView imageView = new ImageView(context);
        this.pz7TsV = imageView;
        imageView.setElevation(Lx1jI.eszJ2B0a.eszJ2B0a(20.0f, context));
        if (i10 == 48) {
            linearLayout.setOrientation(1);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
            this.pz7TsV.setImageResource(SFMiYa.pb_tooltip_arrow);
            this.pz7TsV.setRotation(180.0f);
            linearLayout.addView(this.pz7TsV, new LinearLayout.LayoutParams(-2, -2));
        }
        PopupWindow popupWindow = new PopupWindow(linearLayout, -2, -2);
        this.xINpNt2d = popupWindow;
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchable(true);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: bi.AAnYcst
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                N1vNRFSd.zDWsfFRp(this.njNibPNp);
            }
        });
        if (l10 != null) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bi.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    N1vNRFSd.aXYSYCVY(this.njNibPNp);
                }
            }, l10.longValue());
        }
    }
}
