package com.paytmbank.ppssdk.widget;

import M8.A1EmNsWL;
import M8.FKpFo;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import com.paytmbank.ppssdk.util.BankPPSDisplayUtils;
import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/paytmbank/ppssdk/widget/BankPPSPaperCutReceiptView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "elevation", "", "setShadowBlurRadius", "(F)V", "color", "setShadowColor", "(I)V", "setTicketBackgroundColor", "dp", "setHorizontalPadding", "setBottomPadding", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSPaperCutReceiptView extends View {
    public final Paint dNE3s;
    public float fdmP9GD;
    public Bitmap gmzPK;
    public float i2VlO;
    public boolean njNibPNp;
    public final int pz7TsV;
    public final Path vo5p9AUA;
    public final int vskcqLTQ;
    public int xINpNt2d;
    public final Paint zYD7SXW6;
    public float zigsCJW;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSPaperCutReceiptView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setShadowBlurRadius(float elevation) {
        this.fdmP9GD = Math.min((elevation / BankPPSDisplayUtils.dpToPx(24.0f)) * 25.0f, 25.0f);
    }

    public final void eszJ2B0a() {
        int height = getHeight();
        int width = getWidth();
        float fDpToPx = BankPPSDisplayUtils.dpToPx(this.zigsCJW);
        float fDpToPx2 = this.zigsCJW;
        float fDpToPx3 = BankPPSDisplayUtils.dpToPx(this.i2VlO);
        float f10 = this.i2VlO;
        float f11 = width - fDpToPx;
        float f12 = height;
        float f13 = f12 - fDpToPx3;
        float fDpToPx4 = f12 - BankPPSDisplayUtils.dpToPx(this.vskcqLTQ + f10);
        this.vo5p9AUA.moveTo(fDpToPx, 0.0f);
        this.vo5p9AUA.lineTo(fDpToPx, f12 - BankPPSDisplayUtils.dpToPx(this.vskcqLTQ + f10));
        int i10 = (int) (this.pz7TsV + fDpToPx2);
        int iPxToDp = (int) BankPPSDisplayUtils.pxToDp(f11);
        int i11 = this.pz7TsV * 2;
        if (i11 <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + i11 + ".");
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i10, iPxToDp, i11);
        if (i10 <= progressionLastElement) {
            while (true) {
                float f14 = i10;
                float fDpToPx5 = BankPPSDisplayUtils.dpToPx(f14);
                fDpToPx2 = BankPPSDisplayUtils.dpToPx(this.pz7TsV + f14);
                if (fDpToPx5 > f11) {
                    fDpToPx5 -= fDpToPx5 - f11;
                }
                if (fDpToPx2 > f11) {
                    fDpToPx2 -= fDpToPx2 - f11;
                }
                this.vo5p9AUA.lineTo(fDpToPx5, f13);
                this.vo5p9AUA.lineTo(fDpToPx2, fDpToPx4);
                if (i10 == progressionLastElement) {
                    break;
                } else {
                    i10 += i11;
                }
            }
        }
        if (fDpToPx2 < f11) {
            this.vo5p9AUA.lineTo((f11 - fDpToPx2) + fDpToPx2, f13);
        }
        this.vo5p9AUA.lineTo(f11, 0.0f);
        this.vo5p9AUA.close();
        if (!isInEditMode() && this.fdmP9GD != 0.0f) {
            Bitmap bitmap = this.gmzPK;
            if (bitmap == null) {
                this.gmzPK = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            } else {
                bitmap.eraseColor(0);
            }
            Bitmap bitmap2 = this.gmzPK;
            Canvas canvas = bitmap2 != null ? new Canvas(bitmap2) : null;
            if (canvas != null) {
                canvas.drawPath(this.vo5p9AUA, this.zYD7SXW6);
            }
            this.gmzPK = FKpFo.eszJ2B0a(getContext(), this.gmzPK, this.fdmP9GD);
        }
        this.njNibPNp = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.njNibPNp) {
            eszJ2B0a();
        }
        if (this.fdmP9GD > 0.0f && !isInEditMode() && (bitmap = this.gmzPK) != null) {
            canvas.drawBitmap(bitmap, 0.0f, this.fdmP9GD / 2.0f, (Paint) null);
        }
        canvas.drawPath(this.vo5p9AUA, this.dNE3s);
        super.onDraw(canvas);
    }

    public final void setBottomPadding(float dp2) {
        this.i2VlO = dp2;
        this.njNibPNp = true;
    }

    public final void setHorizontalPadding(float dp2) {
        this.zigsCJW = dp2;
        this.njNibPNp = true;
    }

    public final void setShadowColor(int color) {
        this.xINpNt2d = color;
        this.zYD7SXW6.setColorFilter(new PorterDuffColorFilter(this.xINpNt2d, PorterDuff.Mode.SRC_IN));
        this.zYD7SXW6.setAlpha(90);
    }

    public final void setTicketBackgroundColor(int color) {
        this.dNE3s.setColor(color);
        this.njNibPNp = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSPaperCutReceiptView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BankPPSPaperCutReceiptView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankPPSPaperCutReceiptView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = true;
        this.vo5p9AUA = new Path();
        this.zYD7SXW6 = new Paint(1);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, A1EmNsWL.BankPPSPaperCutReceiptView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i11 = A1EmNsWL.BankPPSPaperCutReceiptView_bankPPSticketElevation;
        float dimension = 8.0f;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            dimension = typedArrayObtainStyledAttributes.getDimension(i11, 8.0f);
        } else {
            int i12 = A1EmNsWL.BankPPSPaperCutReceiptView_android_elevation;
            if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                dimension = typedArrayObtainStyledAttributes.getDimension(i12, 8.0f);
            }
        }
        if (dimension > 0.0f) {
            setShadowBlurRadius(dimension);
        }
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(A1EmNsWL.BankPPSPaperCutReceiptView_bankPPSticketColor, -1));
        this.dNE3s = paint;
        this.xINpNt2d = typedArrayObtainStyledAttributes.getColor(A1EmNsWL.BankPPSPaperCutReceiptView_bankPPSticketShadowColor, SFMiYa.QR_KEY_BLACK);
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getInt(A1EmNsWL.BankPPSPaperCutReceiptView_bankPPSticketTeethHeight, 10);
        this.pz7TsV = typedArrayObtainStyledAttributes.getInt(A1EmNsWL.BankPPSPaperCutReceiptView_bankPPSticketTeethWidth, 7);
        this.i2VlO = BankPPSDisplayUtils.pxToDp(typedArrayObtainStyledAttributes.getDimension(A1EmNsWL.BankPPSPaperCutReceiptView_android_paddingBottom, 4.0f));
        this.zigsCJW = BankPPSDisplayUtils.pxToDp(typedArrayObtainStyledAttributes.getDimension(A1EmNsWL.BankPPSPaperCutReceiptView_android_paddingHorizontal, 4.0f));
        setShadowColor(this.xINpNt2d);
        typedArrayObtainStyledAttributes.recycle();
    }
}
