package com.paytmbank.walletnew.passbook.subWallet.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.paytmbank.walletnew.MsY3Fb1M;
import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class DividerView extends View {
    public static int gmzPK = 0;
    public static int zYD7SXW6 = 1;
    public Paint njNibPNp;
    public int vo5p9AUA;

    public DividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, MsY3Fb1M.WalletDividerView, 0, 0);
        try {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletDividerView_walletdashGap, 5);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletDividerView_walletdashLength, 5);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletDividerView_walletdashThickness, 3);
            this.vo5p9AUA = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletDividerView_walletdvorientation, zYD7SXW6);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint();
            this.njNibPNp = paint;
            paint.setAntiAlias(true);
            this.njNibPNp.setColor(Color.rgb(Constants.EASY_PAY_MINIMIZE_ASSIST, 229, 237));
            this.njNibPNp.setStyle(Paint.Style.STROKE);
            this.njNibPNp.setStrokeWidth(dimensionPixelSize3);
            this.njNibPNp.setPathEffect(new DashPathEffect(new float[]{dimensionPixelSize2, dimensionPixelSize}, 0.0f));
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.vo5p9AUA == gmzPK) {
            float height = getHeight() * 0.5f;
            canvas.drawLine(0.0f, height, getWidth(), height, this.njNibPNp);
        } else {
            float width = getWidth() * 0.5f;
            canvas.drawLine(width, 0.0f, width, getHeight(), this.njNibPNp);
        }
    }

    public DividerView(Context context) {
        this(context, null);
    }
}
