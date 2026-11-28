package com.paytm.android.pd.scanner.ui;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.paytm.android.pd.tomobile.widgets.CircularImageView;
import com.paytm.android.pd.tomobile.widgets.CircularTextView;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010+\u001a\u00020(8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/paytm/android/pd/scanner/ui/OverlappingRecentViewV2;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "sizeInDp", "", "setRecentImageSize", "(I)V", "", "Lcom/paytm/android/pd/scanner/usecase/NUIvmoc;", "list", "", "eLbhX59K", "(Ljava/util/List;)Z", "eszJ2B0a", "()V", "bubbleData", "Lcom/paytm/android/pd/tomobile/widgets/CircularImageView;", "itemImage", "Lcom/paytm/android/pd/tomobile/widgets/CircularTextView;", "itemInitials", "aXYSYCVY", "(Lcom/paytm/android/pd/scanner/usecase/NUIvmoc;Lcom/paytm/android/pd/tomobile/widgets/CircularImageView;Lcom/paytm/android/pd/tomobile/widgets/CircularTextView;)V", "Lcom/paytm/android/pd/databinding/AAnYcst;", "njNibPNp", "Lcom/paytm/android/pd/databinding/AAnYcst;", "binding", "vo5p9AUA", "I", "DEFAULT_TEXT_COLOR", "gmzPK", "DEFAULT_BG_COLOR", "", "zYD7SXW6", "F", "DEFAULT_BORDER_STROKE_WIDTH", "", "xINpNt2d", "Ljava/lang/String;", "DEFAULT_BORDER_STROKE_COLOR_HEX", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverlappingRecentViewV2 extends FrameLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int DEFAULT_BG_COLOR;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public com.paytm.android.pd.databinding.AAnYcst binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int DEFAULT_TEXT_COLOR;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String DEFAULT_BORDER_STROKE_COLOR_HEX;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final float DEFAULT_BORDER_STROKE_WIDTH;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OverlappingRecentViewV2(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void aXYSYCVY(com.paytm.android.pd.scanner.usecase.NUIvmoc bubbleData, CircularImageView itemImage, CircularTextView itemInitials) {
        int color;
        int color2;
        try {
            color = Color.parseColor(bubbleData.eszJ2B0a());
        } catch (Exception unused) {
            color = this.DEFAULT_BG_COLOR;
        }
        try {
            color2 = Color.parseColor(bubbleData.zDWsfFRp());
        } catch (Exception unused2) {
            color2 = this.DEFAULT_TEXT_COLOR;
        }
        if (itemInitials != null) {
            String upperCase = bubbleData.eLbhX59K().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            itemInitials.setText(upperCase);
        }
        if (itemInitials != null) {
            itemInitials.setTextColor(color2);
        }
        if (itemInitials != null) {
            itemInitials.setSolidColor(color);
        }
        if (itemInitials != null) {
            itemInitials.setStrokeWidth(this.DEFAULT_BORDER_STROKE_WIDTH);
        }
        if (itemInitials != null) {
            itemInitials.setStrokeColor(this.DEFAULT_BORDER_STROKE_COLOR_HEX);
        }
        if (itemImage != null) {
            com.paytm.android.pd.tomobile.W7Cnq5.oyaOvpOs(itemImage, bubbleData.aXYSYCVY());
        }
        if (itemImage != null) {
            itemImage.setBorderColor(Color.parseColor(this.DEFAULT_BORDER_STROKE_COLOR_HEX));
        }
        float f10 = getContext().getResources().getDisplayMetrics().density;
        if (itemImage != null) {
            itemImage.setBorderWidth(this.DEFAULT_BORDER_STROKE_WIDTH * f10);
        }
    }

    public final boolean eLbhX59K(List list) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3;
        RelativeLayout relativeLayout4;
        RelativeLayout relativeLayout5;
        RelativeLayout relativeLayout6;
        RelativeLayout relativeLayout7;
        RelativeLayout relativeLayout8;
        RelativeLayout relativeLayout9;
        RelativeLayout relativeLayout10;
        RelativeLayout relativeLayout11;
        RelativeLayout relativeLayout12;
        RelativeLayout relativeLayout13;
        RelativeLayout relativeLayout14;
        RelativeLayout relativeLayout15;
        RelativeLayout relativeLayout16;
        RelativeLayout relativeLayout17;
        RelativeLayout relativeLayout18;
        RelativeLayout relativeLayout19;
        RelativeLayout relativeLayout20;
        RelativeLayout relativeLayout21;
        RelativeLayout relativeLayout22;
        RelativeLayout relativeLayout23;
        Intrinsics.checkNotNullParameter(list, "list");
        com.paytm.android.pd.databinding.AAnYcst aAnYcst = this.binding;
        if (aAnYcst != null && (relativeLayout23 = aAnYcst.vo5p9AUA) != null) {
            relativeLayout23.setAlpha(1.0f);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst2 = this.binding;
        if (aAnYcst2 != null && (relativeLayout22 = aAnYcst2.gmzPK) != null) {
            relativeLayout22.setAlpha(1.0f);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst3 = this.binding;
        if (aAnYcst3 != null && (relativeLayout21 = aAnYcst3.zYD7SXW6) != null) {
            relativeLayout21.setAlpha(1.0f);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst4 = this.binding;
        if (aAnYcst4 != null && (relativeLayout20 = aAnYcst4.vo5p9AUA) != null) {
            relativeLayout20.setTranslationZ(3.0f);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst5 = this.binding;
        if (aAnYcst5 != null && (relativeLayout19 = aAnYcst5.gmzPK) != null) {
            relativeLayout19.setTranslationZ(2.0f);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst6 = this.binding;
        if (aAnYcst6 != null && (relativeLayout18 = aAnYcst6.zYD7SXW6) != null) {
            relativeLayout18.setTranslationZ(1.0f);
        }
        int size = list.size();
        if (size == 0) {
            com.paytm.android.pd.databinding.AAnYcst aAnYcst7 = this.binding;
            if (aAnYcst7 != null && (relativeLayout3 = aAnYcst7.vo5p9AUA) != null) {
                relativeLayout3.setVisibility(8);
            }
            com.paytm.android.pd.databinding.AAnYcst aAnYcst8 = this.binding;
            if (aAnYcst8 != null && (relativeLayout2 = aAnYcst8.gmzPK) != null) {
                relativeLayout2.setVisibility(8);
            }
            com.paytm.android.pd.databinding.AAnYcst aAnYcst9 = this.binding;
            if (aAnYcst9 != null && (relativeLayout = aAnYcst9.zYD7SXW6) != null) {
                relativeLayout.setVisibility(8);
            }
            return false;
        }
        if (size == 1) {
            com.paytm.android.pd.databinding.AAnYcst aAnYcst10 = this.binding;
            if (aAnYcst10 != null && (relativeLayout6 = aAnYcst10.vo5p9AUA) != null) {
                relativeLayout6.setVisibility(0);
            }
            com.paytm.android.pd.databinding.AAnYcst aAnYcst11 = this.binding;
            if (aAnYcst11 != null && (relativeLayout5 = aAnYcst11.gmzPK) != null) {
                relativeLayout5.setVisibility(8);
            }
            com.paytm.android.pd.databinding.AAnYcst aAnYcst12 = this.binding;
            if (aAnYcst12 != null && (relativeLayout4 = aAnYcst12.zYD7SXW6) != null) {
                relativeLayout4.setVisibility(8);
            }
            com.paytm.android.pd.scanner.usecase.NUIvmoc nUIvmoc = (com.paytm.android.pd.scanner.usecase.NUIvmoc) list.get(0);
            com.paytm.android.pd.databinding.AAnYcst aAnYcst13 = this.binding;
            aXYSYCVY(nUIvmoc, aAnYcst13 != null ? aAnYcst13.xINpNt2d : null, aAnYcst13 != null ? aAnYcst13.pz7TsV : null);
            return true;
        }
        if (size == 2) {
            com.paytm.android.pd.databinding.AAnYcst aAnYcst14 = this.binding;
            if (aAnYcst14 != null && (relativeLayout11 = aAnYcst14.vo5p9AUA) != null) {
                relativeLayout11.setVisibility(0);
            }
            com.paytm.android.pd.databinding.AAnYcst aAnYcst15 = this.binding;
            if (aAnYcst15 != null && (relativeLayout10 = aAnYcst15.vo5p9AUA) != null) {
                relativeLayout10.setAlpha(1.0f);
            }
            com.paytm.android.pd.databinding.AAnYcst aAnYcst16 = this.binding;
            if (aAnYcst16 != null && (relativeLayout9 = aAnYcst16.gmzPK) != null) {
                relativeLayout9.setVisibility(0);
            }
            com.paytm.android.pd.databinding.AAnYcst aAnYcst17 = this.binding;
            if (aAnYcst17 != null && (relativeLayout8 = aAnYcst17.gmzPK) != null) {
                relativeLayout8.setAlpha(0.8f);
            }
            com.paytm.android.pd.databinding.AAnYcst aAnYcst18 = this.binding;
            if (aAnYcst18 != null && (relativeLayout7 = aAnYcst18.zYD7SXW6) != null) {
                relativeLayout7.setVisibility(8);
            }
            com.paytm.android.pd.scanner.usecase.NUIvmoc nUIvmoc2 = (com.paytm.android.pd.scanner.usecase.NUIvmoc) list.get(0);
            com.paytm.android.pd.databinding.AAnYcst aAnYcst19 = this.binding;
            aXYSYCVY(nUIvmoc2, aAnYcst19 != null ? aAnYcst19.xINpNt2d : null, aAnYcst19 != null ? aAnYcst19.pz7TsV : null);
            com.paytm.android.pd.scanner.usecase.NUIvmoc nUIvmoc3 = (com.paytm.android.pd.scanner.usecase.NUIvmoc) list.get(1);
            com.paytm.android.pd.databinding.AAnYcst aAnYcst20 = this.binding;
            aXYSYCVY(nUIvmoc3, aAnYcst20 != null ? aAnYcst20.fdmP9GD : null, aAnYcst20 != null ? aAnYcst20.dNE3s : null);
            return true;
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst21 = this.binding;
        if (aAnYcst21 != null && (relativeLayout17 = aAnYcst21.vo5p9AUA) != null) {
            relativeLayout17.setVisibility(0);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst22 = this.binding;
        if (aAnYcst22 != null && (relativeLayout16 = aAnYcst22.vo5p9AUA) != null) {
            relativeLayout16.setAlpha(1.0f);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst23 = this.binding;
        if (aAnYcst23 != null && (relativeLayout15 = aAnYcst23.gmzPK) != null) {
            relativeLayout15.setVisibility(0);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst24 = this.binding;
        if (aAnYcst24 != null && (relativeLayout14 = aAnYcst24.gmzPK) != null) {
            relativeLayout14.setAlpha(0.8f);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst25 = this.binding;
        if (aAnYcst25 != null && (relativeLayout13 = aAnYcst25.zYD7SXW6) != null) {
            relativeLayout13.setVisibility(0);
        }
        com.paytm.android.pd.databinding.AAnYcst aAnYcst26 = this.binding;
        if (aAnYcst26 != null && (relativeLayout12 = aAnYcst26.zYD7SXW6) != null) {
            relativeLayout12.setAlpha(0.6f);
        }
        com.paytm.android.pd.scanner.usecase.NUIvmoc nUIvmoc4 = (com.paytm.android.pd.scanner.usecase.NUIvmoc) list.get(0);
        com.paytm.android.pd.databinding.AAnYcst aAnYcst27 = this.binding;
        aXYSYCVY(nUIvmoc4, aAnYcst27 != null ? aAnYcst27.xINpNt2d : null, aAnYcst27 != null ? aAnYcst27.pz7TsV : null);
        com.paytm.android.pd.scanner.usecase.NUIvmoc nUIvmoc5 = (com.paytm.android.pd.scanner.usecase.NUIvmoc) list.get(1);
        com.paytm.android.pd.databinding.AAnYcst aAnYcst28 = this.binding;
        aXYSYCVY(nUIvmoc5, aAnYcst28 != null ? aAnYcst28.fdmP9GD : null, aAnYcst28 != null ? aAnYcst28.dNE3s : null);
        com.paytm.android.pd.scanner.usecase.NUIvmoc nUIvmoc6 = (com.paytm.android.pd.scanner.usecase.NUIvmoc) list.get(2);
        com.paytm.android.pd.databinding.AAnYcst aAnYcst29 = this.binding;
        aXYSYCVY(nUIvmoc6, aAnYcst29 != null ? aAnYcst29.vskcqLTQ : null, aAnYcst29 != null ? aAnYcst29.i2VlO : null);
        return true;
    }

    public final void eszJ2B0a() {
        this.binding = com.paytm.android.pd.databinding.AAnYcst.eLbhX59K(LayoutInflater.from(getContext()), this, true);
    }

    public final void setRecentImageSize(int sizeInDp) {
        int i10 = (int) (sizeInDp * getContext().getResources().getDisplayMetrics().density);
        com.paytm.android.pd.databinding.AAnYcst aAnYcst = this.binding;
        if (aAnYcst != null) {
            ViewGroup.LayoutParams layoutParams = aAnYcst.xINpNt2d.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i10;
            }
            ViewGroup.LayoutParams layoutParams2 = aAnYcst.xINpNt2d.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = i10;
            }
            ViewGroup.LayoutParams layoutParams3 = aAnYcst.fdmP9GD.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = i10;
            }
            ViewGroup.LayoutParams layoutParams4 = aAnYcst.fdmP9GD.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = i10;
            }
            ViewGroup.LayoutParams layoutParams5 = aAnYcst.vskcqLTQ.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.width = i10;
            }
            ViewGroup.LayoutParams layoutParams6 = aAnYcst.vskcqLTQ.getLayoutParams();
            if (layoutParams6 != null) {
                layoutParams6.height = i10;
            }
            ViewGroup.LayoutParams layoutParams7 = aAnYcst.pz7TsV.getLayoutParams();
            if (layoutParams7 != null) {
                layoutParams7.width = i10;
            }
            ViewGroup.LayoutParams layoutParams8 = aAnYcst.pz7TsV.getLayoutParams();
            if (layoutParams8 != null) {
                layoutParams8.height = i10;
            }
            ViewGroup.LayoutParams layoutParams9 = aAnYcst.dNE3s.getLayoutParams();
            if (layoutParams9 != null) {
                layoutParams9.width = i10;
            }
            ViewGroup.LayoutParams layoutParams10 = aAnYcst.dNE3s.getLayoutParams();
            if (layoutParams10 != null) {
                layoutParams10.height = i10;
            }
            ViewGroup.LayoutParams layoutParams11 = aAnYcst.i2VlO.getLayoutParams();
            if (layoutParams11 != null) {
                layoutParams11.width = i10;
            }
            ViewGroup.LayoutParams layoutParams12 = aAnYcst.i2VlO.getLayoutParams();
            if (layoutParams12 != null) {
                layoutParams12.height = i10;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OverlappingRecentViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlappingRecentViewV2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.DEFAULT_TEXT_COLOR = -1;
        this.DEFAULT_BG_COLOR = Color.parseColor("#00B8F5");
        this.DEFAULT_BORDER_STROKE_WIDTH = 1.0f;
        this.DEFAULT_BORDER_STROKE_COLOR_HEX = "#4DFFFFFF";
        eszJ2B0a();
    }
}
