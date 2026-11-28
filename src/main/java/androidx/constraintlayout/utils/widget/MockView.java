package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MockView extends View {
    public int dNE3s;
    public String fdmP9GD;
    public Paint gmzPK;
    public int i2VlO;
    public Paint njNibPNp;
    public int pz7TsV;
    public Paint vo5p9AUA;
    public Rect vskcqLTQ;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;
    public int zigsCJW;

    public MockView(Context context) {
        super(context);
        this.njNibPNp = new Paint();
        this.vo5p9AUA = new Paint();
        this.gmzPK = new Paint();
        this.zYD7SXW6 = true;
        this.xINpNt2d = true;
        this.fdmP9GD = null;
        this.vskcqLTQ = new Rect();
        this.pz7TsV = Color.argb(255, 0, 0, 0);
        this.dNE3s = Color.argb(255, 200, 200, 200);
        this.i2VlO = Color.argb(255, 50, 50, 50);
        this.zigsCJW = 4;
        eszJ2B0a(context, null);
    }

    private void eszJ2B0a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.MockView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.MockView_mock_label) {
                    this.fdmP9GD = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == XbU7b.MockView_mock_showDiagonals) {
                    this.zYD7SXW6 = typedArrayObtainStyledAttributes.getBoolean(index, this.zYD7SXW6);
                } else if (index == XbU7b.MockView_mock_diagonalsColor) {
                    this.pz7TsV = typedArrayObtainStyledAttributes.getColor(index, this.pz7TsV);
                } else if (index == XbU7b.MockView_mock_labelBackgroundColor) {
                    this.i2VlO = typedArrayObtainStyledAttributes.getColor(index, this.i2VlO);
                } else if (index == XbU7b.MockView_mock_labelColor) {
                    this.dNE3s = typedArrayObtainStyledAttributes.getColor(index, this.dNE3s);
                } else if (index == XbU7b.MockView_mock_showLabel) {
                    this.xINpNt2d = typedArrayObtainStyledAttributes.getBoolean(index, this.xINpNt2d);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.fdmP9GD == null) {
            try {
                this.fdmP9GD = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.njNibPNp.setColor(this.pz7TsV);
        this.njNibPNp.setAntiAlias(true);
        this.vo5p9AUA.setColor(this.dNE3s);
        this.vo5p9AUA.setAntiAlias(true);
        this.gmzPK.setColor(this.i2VlO);
        this.zigsCJW = Math.round(this.zigsCJW * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.zYD7SXW6) {
            width--;
            height--;
            float f10 = width;
            float f11 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f10, f11, this.njNibPNp);
            canvas2.drawLine(0.0f, f11, f10, 0.0f, this.njNibPNp);
            canvas2.drawLine(0.0f, 0.0f, f10, 0.0f, this.njNibPNp);
            canvas2.drawLine(f10, 0.0f, f10, f11, this.njNibPNp);
            canvas2.drawLine(f10, f11, 0.0f, f11, this.njNibPNp);
            canvas2.drawLine(0.0f, f11, 0.0f, 0.0f, this.njNibPNp);
        } else {
            canvas2 = canvas;
        }
        String str = this.fdmP9GD;
        if (str == null || !this.xINpNt2d) {
            return;
        }
        this.vo5p9AUA.getTextBounds(str, 0, str.length(), this.vskcqLTQ);
        float fWidth = (width - this.vskcqLTQ.width()) / 2.0f;
        float fHeight = ((height - this.vskcqLTQ.height()) / 2.0f) + this.vskcqLTQ.height();
        this.vskcqLTQ.offset((int) fWidth, (int) fHeight);
        Rect rect = this.vskcqLTQ;
        int i10 = rect.left;
        int i11 = this.zigsCJW;
        rect.set(i10 - i11, rect.top - i11, rect.right + i11, rect.bottom + i11);
        canvas2.drawRect(this.vskcqLTQ, this.gmzPK);
        canvas2.drawText(this.fdmP9GD, fWidth, fHeight, this.vo5p9AUA);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new Paint();
        this.vo5p9AUA = new Paint();
        this.gmzPK = new Paint();
        this.zYD7SXW6 = true;
        this.xINpNt2d = true;
        this.fdmP9GD = null;
        this.vskcqLTQ = new Rect();
        this.pz7TsV = Color.argb(255, 0, 0, 0);
        this.dNE3s = Color.argb(255, 200, 200, 200);
        this.i2VlO = Color.argb(255, 50, 50, 50);
        this.zigsCJW = 4;
        eszJ2B0a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new Paint();
        this.vo5p9AUA = new Paint();
        this.gmzPK = new Paint();
        this.zYD7SXW6 = true;
        this.xINpNt2d = true;
        this.fdmP9GD = null;
        this.vskcqLTQ = new Rect();
        this.pz7TsV = Color.argb(255, 0, 0, 0);
        this.dNE3s = Color.argb(255, 200, 200, 200);
        this.i2VlO = Color.argb(255, 50, 50, 50);
        this.zigsCJW = 4;
        eszJ2B0a(context, attributeSet);
    }
}
