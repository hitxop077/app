package net.one97.paytm.postpaymentsdk.share.view;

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
import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\b\b\u0001\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u000eJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u000eJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u001fR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00103R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00103R\u0016\u0010=\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00100R\u0016\u0010?\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00106R\u0016\u0010A\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00106¨\u0006B"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/share/view/PaperCutReceiptView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "elevation", "", "setShadowBlurRadius", "(F)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "color", "setShadowColor", "(I)V", "setTicketBackgroundColor", SFMiYa.WIDTH, "height", "setTicketTeethDimensions", "(II)V", "dp", "setHorizontalPadding", "setBottomPadding", "eszJ2B0a", "()V", "aXYSYCVY", "eLbhX59K", "", "njNibPNp", "Z", "mDirty", "Landroid/graphics/Path;", "vo5p9AUA", "Landroid/graphics/Path;", "mPath", "Landroid/graphics/Bitmap;", "gmzPK", "Landroid/graphics/Bitmap;", "mShadow", "Landroid/graphics/Paint;", "zYD7SXW6", "Landroid/graphics/Paint;", "mShadowPaint", "xINpNt2d", "I", "mShadowColor", "fdmP9GD", "F", "mShadowBlurRadius", "vskcqLTQ", "mTeethHeight", "pz7TsV", "mTeethWidth", "dNE3s", "mTicketPaint", "i2VlO", "mPaddingBottom", "zigsCJW", "mPaddingHorizontal", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaperCutReceiptView extends View {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Paint mTicketPaint;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public float mShadowBlurRadius;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Bitmap mShadow;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public float mPaddingBottom;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean mDirty;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int mTeethWidth;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Path mPath;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int mTeethHeight;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int mShadowColor;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Paint mShadowPaint;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public float mPaddingHorizontal;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaperCutReceiptView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setShadowBlurRadius(float elevation) {
        this.mShadowBlurRadius = Math.min((elevation / O5Z56VT6.eszJ2B0a.fIz14cTt(24.0f)) * 25.0f, 25.0f);
    }

    public final void aXYSYCVY() {
        if (isInEditMode() || this.mShadowBlurRadius == 0.0f) {
            return;
        }
        Bitmap bitmap = this.mShadow;
        if (bitmap == null) {
            this.mShadow = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        } else if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        Bitmap bitmap2 = this.mShadow;
        Canvas canvas = bitmap2 != null ? new Canvas(bitmap2) : null;
        if (canvas != null) {
            canvas.drawPath(this.mPath, this.mShadowPaint);
        }
        this.mShadow = p174fl.MY3jR.eszJ2B0a.eszJ2B0a(getContext(), this.mShadow, this.mShadowBlurRadius);
    }

    public final void eLbhX59K() {
        this.mShadowPaint.setColorFilter(new PorterDuffColorFilter(this.mShadowColor, PorterDuff.Mode.SRC_IN));
        this.mShadowPaint.setAlpha(90);
    }

    public final void eszJ2B0a() {
        int height = getHeight();
        int width = getWidth();
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        float fFIz14cTt = o5z56vt6.fIz14cTt(this.mPaddingHorizontal);
        float fFIz14cTt2 = this.mPaddingHorizontal;
        float fFIz14cTt3 = o5z56vt6.fIz14cTt(this.mPaddingBottom);
        float f10 = this.mPaddingBottom;
        float f11 = width - fFIz14cTt;
        float f12 = height;
        float f13 = f12 - fFIz14cTt3;
        float fFIz14cTt4 = f12 - o5z56vt6.fIz14cTt(this.mTeethHeight + f10);
        this.mPath.moveTo(fFIz14cTt, 0.0f);
        this.mPath.lineTo(fFIz14cTt, f12 - o5z56vt6.fIz14cTt(this.mTeethHeight + f10));
        int i10 = (int) (this.mTeethWidth + fFIz14cTt2);
        int iM8rcW6 = (int) o5z56vt6.m8rcW6(f11);
        int i11 = this.mTeethWidth * 2;
        if (i11 <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + i11 + ".");
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i10, iM8rcW6, i11);
        if (i10 <= progressionLastElement) {
            while (true) {
                O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
                float f14 = i10;
                float fFIz14cTt5 = o5z56vt7.fIz14cTt(f14);
                fFIz14cTt2 = o5z56vt7.fIz14cTt(this.mTeethWidth + f14);
                if (fFIz14cTt5 > f11) {
                    fFIz14cTt5 -= fFIz14cTt5 - f11;
                }
                if (fFIz14cTt2 > f11) {
                    fFIz14cTt2 -= fFIz14cTt2 - f11;
                }
                this.mPath.lineTo(fFIz14cTt5, f13);
                this.mPath.lineTo(fFIz14cTt2, fFIz14cTt4);
                if (i10 == progressionLastElement) {
                    break;
                } else {
                    i10 += i11;
                }
            }
        }
        if (fFIz14cTt2 < f11) {
            this.mPath.lineTo(fFIz14cTt2 + (f11 - fFIz14cTt2), f13);
        }
        this.mPath.lineTo(f11, 0.0f);
        this.mPath.close();
        aXYSYCVY();
        this.mDirty = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.mDirty) {
            eszJ2B0a();
        }
        if (this.mShadowBlurRadius > 0.0f && !isInEditMode() && (bitmap = this.mShadow) != null) {
            canvas.drawBitmap(bitmap, 0.0f, this.mShadowBlurRadius / 2.0f, (Paint) null);
        }
        canvas.drawPath(this.mPath, this.mTicketPaint);
        super.onDraw(canvas);
    }

    public final void setBottomPadding(float dp2) {
        this.mPaddingBottom = dp2;
        this.mDirty = true;
    }

    public final void setHorizontalPadding(float dp2) {
        this.mPaddingHorizontal = dp2;
        this.mDirty = true;
    }

    public final void setShadowColor(int color) {
        this.mShadowColor = color;
        eLbhX59K();
    }

    public final void setTicketBackgroundColor(int color) {
        this.mTicketPaint.setColor(color);
        this.mDirty = true;
    }

    public final void setTicketTeethDimensions(int width, int height) {
        this.mTeethWidth = width;
        this.mTeethHeight = height;
        this.mDirty = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaperCutReceiptView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaperCutReceiptView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaperCutReceiptView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mDirty = true;
        this.mPath = new Path();
        this.mShadowPaint = new Paint(1);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, Sk.JQAVH.PaperCutReceiptView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i11 = Sk.JQAVH.PaperCutReceiptView_ticketElevation;
        float dimension = 8.0f;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            dimension = typedArrayObtainStyledAttributes.getDimension(i11, 8.0f);
        } else {
            int i12 = Sk.JQAVH.PaperCutReceiptView_android_elevation;
            if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                dimension = typedArrayObtainStyledAttributes.getDimension(i12, 8.0f);
            }
        }
        if (dimension > 0.0f) {
            setShadowBlurRadius(dimension);
        }
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(Sk.JQAVH.PaperCutReceiptView_ticketColor, p205gl.O5Z56VT6.qCP0O()));
        this.mTicketPaint = paint;
        this.mShadowColor = typedArrayObtainStyledAttributes.getColor(Sk.JQAVH.PaperCutReceiptView_ticketShadowColor, p205gl.O5Z56VT6.rJCQt16());
        this.mTeethHeight = typedArrayObtainStyledAttributes.getInt(Sk.JQAVH.PaperCutReceiptView_ticketTeethHeight, 10);
        this.mTeethWidth = typedArrayObtainStyledAttributes.getInt(Sk.JQAVH.PaperCutReceiptView_ticketTeethWidth, 7);
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        this.mPaddingBottom = o5z56vt6.m8rcW6(typedArrayObtainStyledAttributes.getDimension(Sk.JQAVH.PaperCutReceiptView_android_paddingBottom, 4.0f));
        this.mPaddingHorizontal = o5z56vt6.m8rcW6(typedArrayObtainStyledAttributes.getDimension(Sk.JQAVH.PaperCutReceiptView_android_paddingHorizontal, 4.0f));
        setShadowColor(this.mShadowColor);
        typedArrayObtainStyledAttributes.recycle();
    }
}
