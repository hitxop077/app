package com.paytmbank.bankmt;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IvVqPzQ {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public PopupWindow aXYSYCVY;
    public final View eLbhX59K;
    public final Context eszJ2B0a;
    public Handler ivfTYNl;
    public final LayoutInflater zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Handler {
        public AAnYcst() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 100 && IvVqPzQ.this.aXYSYCVY != null && IvVqPzQ.this.aXYSYCVY.isShowing()) {
                View contentView = IvVqPzQ.this.aXYSYCVY.getContentView();
                Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type android.view.ViewGroup");
                androidx.transition.RFQ3AA8.eszJ2B0a((ViewGroup) contentView);
                IvVqPzQ.this.aXYSYCVY.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public IvVqPzQ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.eszJ2B0a = ctx;
        this.aXYSYCVY = new PopupWindow(ctx);
        Object systemService = ctx.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        this.zDWsfFRp = layoutInflater;
        this.ivfTYNl = new AAnYcst();
        this.eLbhX59K = layoutInflater.inflate(BgOcqi.bank_mt_layout_tooltip, (ViewGroup) null);
    }

    public final void aXYSYCVY(View anchor, String str) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.aXYSYCVY.setHeight(-2);
        this.aXYSYCVY.setWidth(-1);
        this.aXYSYCVY.setOutsideTouchable(true);
        this.aXYSYCVY.setTouchable(false);
        this.aXYSYCVY.setFocusable(false);
        this.aXYSYCVY.setBackgroundDrawable(new BitmapDrawable());
        this.aXYSYCVY.setContentView(this.eLbhX59K);
        int[] iArr = new int[2];
        anchor.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        Rect rect = new Rect(i10, iArr[1], anchor.getWidth() + i10, iArr[1] + anchor.getHeight());
        this.eLbhX59K.measure(-2, -2);
        int iCenterX = rect.centerX() - (this.eLbhX59K.getMeasuredWidth() / 2);
        int iCenterY = rect.centerY() + (anchor.getHeight() / 2);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f10 = displayMetrics.widthPixels;
        float fBsO5Vo = f10 - p497q7.Lx1jI.bsO5Vo(36);
        View view = this.eLbhX59K;
        int i11 = CWlPQz9u.iv_tooltip_top;
        float fCenterX = rect.centerX() - (view.findViewById(i11).getMeasuredWidth() / 2);
        View viewFindViewById = this.eLbhX59K.findViewById(i11);
        if (fCenterX > fBsO5Vo - p497q7.Lx1jI.bsO5Vo(16)) {
            fCenterX = f10 / 2;
        }
        viewFindViewById.setX(fCenterX);
        ((TextView) this.eLbhX59K.findViewById(CWlPQz9u.tv_verified_name_info)).setText(str);
        View view2 = this.eLbhX59K;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        androidx.transition.RFQ3AA8.eszJ2B0a((ViewGroup) view2);
        this.eLbhX59K.findViewById(i11).setVisibility(0);
        this.aXYSYCVY.showAtLocation(anchor, 0, iCenterX, iCenterY);
    }
}
