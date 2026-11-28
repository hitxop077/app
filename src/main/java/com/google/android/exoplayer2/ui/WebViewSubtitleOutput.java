package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.MY3jR {
    public int fdmP9GD;
    public List gmzPK;
    public final CanvasSubtitleOutput njNibPNp;
    public final WebView vo5p9AUA;
    public float vskcqLTQ;
    public float xINpNt2d;
    public com.google.android.exoplayer2.ui.AAnYcst zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends WebView {
        public MY3jR(WebViewSubtitleOutput webViewSubtitleOutput, Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    public static int aXYSYCVY(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : -100;
        }
        return -50;
    }

    public static String eLbhX59K(Layout.Alignment alignment) {
        if (alignment == null) {
            return SFConstants.CENTER;
        }
        int i10 = AAnYcst.eszJ2B0a[alignment.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? SFConstants.CENTER : "end";
        }
        return "start";
    }

    public static String oZ7qYn(ce98vs.AAnYcst aAnYcst) {
        float f10 = aAnYcst.ytgMq;
        if (f10 == 0.0f) {
            return "";
        }
        int i10 = aAnYcst.sRtu3PUY;
        return t3jmd7k.YcaGN.mK94T("%s(%.2fdeg)", (i10 == 2 || i10 == 1) ? "skewY" : "skewX", Float.valueOf(f10));
    }

    public static String osx7Pl0E(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    public static String zDWsfFRp(com.google.android.exoplayer2.ui.AAnYcst aAnYcst) {
        int i10 = aAnYcst.zDWsfFRp;
        if (i10 == 1) {
            return t3jmd7k.YcaGN.mK94T("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", W7Cnq5.aXYSYCVY(aAnYcst.ivfTYNl));
        }
        if (i10 == 2) {
            return t3jmd7k.YcaGN.mK94T("0.1em 0.12em 0.15em %s", W7Cnq5.aXYSYCVY(aAnYcst.ivfTYNl));
        }
        if (i10 != 3) {
            return i10 != 4 ? "unset" : t3jmd7k.YcaGN.mK94T("-0.05em -0.05em 0.15em %s", W7Cnq5.aXYSYCVY(aAnYcst.ivfTYNl));
        }
        return t3jmd7k.YcaGN.mK94T("0.06em 0.08em 0.15em %s", W7Cnq5.aXYSYCVY(aAnYcst.ivfTYNl));
    }

    public void dUI84() {
        this.vo5p9AUA.destroy();
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.MY3jR
    public void eszJ2B0a(List list, com.google.android.exoplayer2.ui.AAnYcst aAnYcst, float f10, int i10, float f11) {
        this.zYD7SXW6 = aAnYcst;
        this.xINpNt2d = f10;
        this.fdmP9GD = i10;
        this.vskcqLTQ = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            ce98vs.AAnYcst aAnYcst2 = (ce98vs.AAnYcst) list.get(i11);
            if (aAnYcst2.zYD7SXW6 != null) {
                arrayList.add(aAnYcst2);
            } else {
                arrayList2.add(aAnYcst2);
            }
        }
        if (!this.gmzPK.isEmpty() || !arrayList2.isEmpty()) {
            this.gmzPK = arrayList2;
            rjljd6i();
        }
        this.njNibPNp.eszJ2B0a(arrayList, aAnYcst, f10, i10, f11);
        invalidate();
    }

    public final String ivfTYNl(int i10, float f10) {
        float fOsx7Pl0E = ZQB7k.osx7Pl0E(i10, f10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fOsx7Pl0E == -3.4028235E38f ? "unset" : t3jmd7k.YcaGN.mK94T("%.2fpx", Float.valueOf(fOsx7Pl0E / getContext().getResources().getDisplayMetrics().density));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.gmzPK.isEmpty()) {
            return;
        }
        rjljd6i();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:28:0x0109  */
    /* JADX WARN: Code duplicated, block: B:31:0x0124  */
    /* JADX WARN: Code duplicated, block: B:32:0x0127  */
    /* JADX WARN: Code duplicated, block: B:35:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x013e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0148  */
    /* JADX WARN: Code duplicated, block: B:43:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x015c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0186  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fa  */
    public final void rjljd6i() {
        float f10;
        String strMK94T;
        int iAXYSYCVY;
        boolean z10;
        String str;
        float f11;
        String strMK94T2;
        int i10;
        int i11;
        String str2;
        String str3;
        String str4;
        Object obj;
        String str5;
        Jg4Z0Io9.AAnYcst aAnYcstEszJ2B0a;
        Layout.Alignment alignment;
        String str6;
        boolean z11;
        StringBuilder sb2 = new StringBuilder();
        float f12 = 1.2f;
        sb2.append(t3jmd7k.YcaGN.mK94T("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", W7Cnq5.aXYSYCVY(this.zYD7SXW6.eszJ2B0a), ivfTYNl(this.fdmP9GD, this.xINpNt2d), Float.valueOf(1.2f), zDWsfFRp(this.zYD7SXW6)));
        HashMap map = new HashMap();
        map.put(W7Cnq5.eszJ2B0a("default_bg"), t3jmd7k.YcaGN.mK94T("background-color:%s;", W7Cnq5.aXYSYCVY(this.zYD7SXW6.aXYSYCVY)));
        int i12 = 0;
        while (i12 < this.gmzPK.size()) {
            ce98vs.AAnYcst aAnYcst = (ce98vs.AAnYcst) this.gmzPK.get(i12);
            float f13 = aAnYcst.pz7TsV;
            float f14 = f13 != -3.4028235E38f ? f13 * 100.0f : 50.0f;
            int iAXYSYCVY2 = aXYSYCVY(aAnYcst.dNE3s);
            float f15 = aAnYcst.xINpNt2d;
            float f16 = f12;
            if (f15 != -3.4028235E38f) {
                if (aAnYcst.fdmP9GD != 1) {
                    String strMK94T3 = t3jmd7k.YcaGN.mK94T("%.2f%%", Float.valueOf(f15 * 100.0f));
                    iAXYSYCVY = aAnYcst.sRtu3PUY == 1 ? -aXYSYCVY(aAnYcst.vskcqLTQ) : aXYSYCVY(aAnYcst.vskcqLTQ);
                    f10 = -3.4028235E38f;
                    str = strMK94T3;
                    z10 = false;
                } else {
                    f10 = -3.4028235E38f;
                    if (f15 >= 0.0f) {
                        strMK94T = t3jmd7k.YcaGN.mK94T("%.2fem", Float.valueOf(f15 * f16));
                        z10 = false;
                        iAXYSYCVY = 0;
                    } else {
                        strMK94T = t3jmd7k.YcaGN.mK94T("%.2fem", Float.valueOf(((-f15) - 1.0f) * f16));
                        iAXYSYCVY = 0;
                        z10 = true;
                    }
                }
                f11 = aAnYcst.i2VlO;
                if (f11 != f10) {
                    strMK94T2 = t3jmd7k.YcaGN.mK94T("%.2f%%", Float.valueOf(f11 * 100.0f));
                } else {
                    strMK94T2 = "fit-content";
                }
                String str7 = strMK94T2;
                String strELbhX59K = eLbhX59K(aAnYcst.vo5p9AUA);
                String strOsx7Pl0E = osx7Pl0E(aAnYcst.sRtu3PUY);
                String strIvfTYNl = ivfTYNl(aAnYcst.xnFvJEz, aAnYcst.cOkM2);
                if (aAnYcst.ca3iT) {
                    i10 = aAnYcst.bBHqyf;
                } else {
                    i10 = this.zYD7SXW6.eLbhX59K;
                }
                String strAXYSYCVY = W7Cnq5.aXYSYCVY(i10);
                i11 = aAnYcst.sRtu3PUY;
                str2 = SFConstants.RIGHT;
                str3 = SFConstants.TOP;
                if (i11 != 1) {
                    if (z10) {
                        str2 = SFConstants.LEFT;
                    }
                    str4 = str2;
                    obj = SFConstants.TOP;
                } else if (i11 != 2) {
                    if (z10) {
                        str3 = "bottom";
                    }
                    str4 = str3;
                    obj = SFConstants.LEFT;
                } else {
                    if (!z10) {
                        str2 = SFConstants.LEFT;
                    }
                    str4 = str2;
                    obj = SFConstants.TOP;
                }
                if (i11 != 2 || i11 == 1) {
                    str5 = "height";
                    int i13 = iAXYSYCVY;
                    iAXYSYCVY = iAXYSYCVY2;
                    iAXYSYCVY2 = i13;
                } else {
                    str5 = p497q7.SFMiYa.WIDTH;
                }
                String str8 = str5;
                aAnYcstEszJ2B0a = Jg4Z0Io9.eszJ2B0a(aAnYcst.njNibPNp, getContext().getResources().getDisplayMetrics().density);
                for (String str9 : map.keySet()) {
                    str6 = (String) map.put(str9, (String) map.get(str9));
                    if (str6 != null || str6.equals(map.get(str9))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    t3jmd7k.MY3jR.osx7Pl0E(z11);
                }
                sb2.append(t3jmd7k.YcaGN.mK94T("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str4, str, str8, str7, strELbhX59K, strOsx7Pl0E, strIvfTYNl, strAXYSYCVY, Integer.valueOf(iAXYSYCVY2), Integer.valueOf(iAXYSYCVY), oZ7qYn(aAnYcst)));
                sb2.append(t3jmd7k.YcaGN.mK94T("<span class='%s'>", "default_bg"));
                alignment = aAnYcst.gmzPK;
                if (alignment != null) {
                    sb2.append(t3jmd7k.YcaGN.mK94T("<span style='display:inline-block; text-align:%s;'>", eLbhX59K(alignment)));
                    sb2.append(aAnYcstEszJ2B0a.eszJ2B0a);
                    sb2.append("</span>");
                } else {
                    sb2.append(aAnYcstEszJ2B0a.eszJ2B0a);
                }
                sb2.append("</span>");
                sb2.append("</div>");
                i12++;
                f12 = f16;
            } else {
                f10 = -3.4028235E38f;
                strMK94T = t3jmd7k.YcaGN.mK94T("%.2f%%", Float.valueOf((1.0f - this.vskcqLTQ) * 100.0f));
                iAXYSYCVY = -100;
                z10 = false;
            }
            str = strMK94T;
            f11 = aAnYcst.i2VlO;
            if (f11 != f10) {
                strMK94T2 = t3jmd7k.YcaGN.mK94T("%.2f%%", Float.valueOf(f11 * 100.0f));
            } else {
                strMK94T2 = "fit-content";
            }
            String str10 = strMK94T2;
            String strELbhX59K2 = eLbhX59K(aAnYcst.vo5p9AUA);
            String strOsx7Pl0E2 = osx7Pl0E(aAnYcst.sRtu3PUY);
            String strIvfTYNl2 = ivfTYNl(aAnYcst.xnFvJEz, aAnYcst.cOkM2);
            if (aAnYcst.ca3iT) {
                i10 = aAnYcst.bBHqyf;
            } else {
                i10 = this.zYD7SXW6.eLbhX59K;
            }
            String strAXYSYCVY2 = W7Cnq5.aXYSYCVY(i10);
            i11 = aAnYcst.sRtu3PUY;
            str2 = SFConstants.RIGHT;
            str3 = SFConstants.TOP;
            if (i11 != 1) {
                if (z10) {
                    str2 = SFConstants.LEFT;
                }
                str4 = str2;
                obj = SFConstants.TOP;
            } else if (i11 != 2) {
                if (z10) {
                    str3 = "bottom";
                }
                str4 = str3;
                obj = SFConstants.LEFT;
            } else {
                if (!z10) {
                    str2 = SFConstants.LEFT;
                }
                str4 = str2;
                obj = SFConstants.TOP;
            }
            if (i11 != 2) {
                str5 = "height";
                int i14 = iAXYSYCVY;
                iAXYSYCVY = iAXYSYCVY2;
                iAXYSYCVY2 = i14;
            } else {
                str5 = "height";
                int i15 = iAXYSYCVY;
                iAXYSYCVY = iAXYSYCVY2;
                iAXYSYCVY2 = i15;
            }
            String str11 = str5;
            aAnYcstEszJ2B0a = Jg4Z0Io9.eszJ2B0a(aAnYcst.njNibPNp, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
                str6 = (String) map.put(str9, (String) map.get(str9));
                if (str6 != null) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                t3jmd7k.MY3jR.osx7Pl0E(z11);
            }
            sb2.append(t3jmd7k.YcaGN.mK94T("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str4, str, str11, str10, strELbhX59K2, strOsx7Pl0E2, strIvfTYNl2, strAXYSYCVY2, Integer.valueOf(iAXYSYCVY2), Integer.valueOf(iAXYSYCVY), oZ7qYn(aAnYcst)));
            sb2.append(t3jmd7k.YcaGN.mK94T("<span class='%s'>", "default_bg"));
            alignment = aAnYcst.gmzPK;
            if (alignment != null) {
                sb2.append(t3jmd7k.YcaGN.mK94T("<span style='display:inline-block; text-align:%s;'>", eLbhX59K(alignment)));
                sb2.append(aAnYcstEszJ2B0a.eszJ2B0a);
                sb2.append("</span>");
            } else {
                sb2.append(aAnYcstEszJ2B0a.eszJ2B0a);
            }
            sb2.append("</span>");
            sb2.append("</div>");
            i12++;
            f12 = f16;
        }
        sb2.append("</div></body></html>");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("<html><head><style>");
        for (String str12 : map.keySet()) {
            sb3.append(str12);
            sb3.append("{");
            sb3.append((String) map.get(str12));
            sb3.append("}");
        }
        sb3.append("</style></head>");
        sb2.insert(0, sb3.toString());
        this.vo5p9AUA.loadData(Base64.encodeToString(sb2.toString().getBytes(com.google.common.base.N1vNRFSd.eLbhX59K), 1), SFConstants.MIME_TYPE_HTML, "base64");
    }

    public WebViewSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = Collections.EMPTY_LIST;
        this.zYD7SXW6 = com.google.android.exoplayer2.ui.AAnYcst.dUI84;
        this.xINpNt2d = 0.0533f;
        this.fdmP9GD = 0;
        this.vskcqLTQ = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.njNibPNp = canvasSubtitleOutput;
        MY3jR mY3jR = new MY3jR(this, context, attributeSet);
        this.vo5p9AUA = mY3jR;
        mY3jR.setBackgroundColor(0);
        addView(canvasSubtitleOutput);
        addView(mY3jR);
    }
}
