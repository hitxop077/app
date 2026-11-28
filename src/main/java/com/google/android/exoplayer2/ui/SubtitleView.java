package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.MHwrO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SubtitleView extends FrameLayout implements MHwrO.LNd998w {
    public MY3jR dNE3s;
    public boolean fdmP9GD;
    public int gmzPK;
    public View i2VlO;
    public List njNibPNp;
    public int pz7TsV;
    public AAnYcst vo5p9AUA;
    public boolean vskcqLTQ;
    public float xINpNt2d;
    public float zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(List list, AAnYcst aAnYcst, float f10, int i10, float f11);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private List<ce98vs.AAnYcst> getCuesWithStylingPreferencesApplied() {
        if (this.fdmP9GD && this.vskcqLTQ) {
            return this.njNibPNp;
        }
        ArrayList arrayList = new ArrayList(this.njNibPNp.size());
        for (int i10 = 0; i10 < this.njNibPNp.size(); i10++) {
            arrayList.add(yxejkub((ce98vs.AAnYcst) this.njNibPNp.get(i10)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (t3jmd7k.YcaGN.eszJ2B0a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private AAnYcst getUserCaptionStyle() {
        if (t3jmd7k.YcaGN.eszJ2B0a < 19 || isInEditMode()) {
            return AAnYcst.dUI84;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? AAnYcst.dUI84 : AAnYcst.eszJ2B0a(captioningManager.getUserStyle());
    }

    private <T extends View & MY3jR> void setView(T t10) {
        removeView(this.i2VlO);
        View view = this.i2VlO;
        if (view instanceof WebViewSubtitleOutput) {
            ((WebViewSubtitleOutput) view).dUI84();
        }
        this.i2VlO = t10;
        this.dNE3s = t10;
        addView(t10);
    }

    public final void bsO5Vo() {
        this.dNE3s.eszJ2B0a(getCuesWithStylingPreferencesApplied(), this.vo5p9AUA, this.zYD7SXW6, this.gmzPK, this.xINpNt2d);
    }

    @Override // com.google.android.exoplayer2.MHwrO.LNd998w
    public void onCues(List list) {
        setCues(list);
    }

    public final void oyaOvpOs(int i10, float f10) {
        this.gmzPK = i10;
        this.zYD7SXW6 = f10;
        bsO5Vo();
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.vskcqLTQ = z10;
        bsO5Vo();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.fdmP9GD = z10;
        bsO5Vo();
    }

    public void setBottomPaddingFraction(float f10) {
        this.xINpNt2d = f10;
        bsO5Vo();
    }

    public void setCues(List<ce98vs.AAnYcst> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.njNibPNp = list;
        bsO5Vo();
    }

    public void setFixedTextSize(int i10, float f10) {
        Context context = getContext();
        oyaOvpOs(2, TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    public void setFractionalTextSize(float f10) {
        setFractionalTextSize(f10, false);
    }

    public void setStyle(AAnYcst aAnYcst) {
        this.vo5p9AUA = aAnYcst;
        bsO5Vo();
    }

    public void setUserDefaultStyle() {
        setStyle(getUserCaptionStyle());
    }

    public void setUserDefaultTextSize() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setViewType(int i10) {
        if (this.pz7TsV == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new CanvasSubtitleOutput(getContext()));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new WebViewSubtitleOutput(getContext()));
        }
        this.pz7TsV = i10;
    }

    public final ce98vs.AAnYcst yxejkub(ce98vs.AAnYcst aAnYcst) {
        ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcstAXYSYCVY = aAnYcst.aXYSYCVY();
        if (!this.fdmP9GD) {
            ZQB7k.eLbhX59K(c0786AAnYcstAXYSYCVY);
        } else if (!this.vskcqLTQ) {
            ZQB7k.zDWsfFRp(c0786AAnYcstAXYSYCVY);
        }
        return c0786AAnYcstAXYSYCVY.eszJ2B0a();
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = Collections.EMPTY_LIST;
        this.vo5p9AUA = AAnYcst.dUI84;
        this.gmzPK = 0;
        this.zYD7SXW6 = 0.0533f;
        this.xINpNt2d = 0.08f;
        this.fdmP9GD = true;
        this.vskcqLTQ = true;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context);
        this.dNE3s = canvasSubtitleOutput;
        this.i2VlO = canvasSubtitleOutput;
        addView(canvasSubtitleOutput);
        this.pz7TsV = 1;
    }

    public void setFractionalTextSize(float f10, boolean z10) {
        oyaOvpOs(z10 ? 1 : 0, f10);
    }
}
