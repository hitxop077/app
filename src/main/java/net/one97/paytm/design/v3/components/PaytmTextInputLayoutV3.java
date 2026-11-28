package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Pc.W7Cnq5;
import Yc.N1vNRFSd;
import Yc.RFQ3AA8;
import Yc.XbU7b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0007\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b8\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010!J\u0019\u0010&\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0013J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b/\u0010'J\u0017\u00101\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0013J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u00020*H\u0016¢\u0006\u0004\b3\u0010-J\u0019\u00105\u001a\u00020\u00112\b\u00104\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b5\u0010'J\u0017\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0013J\u0019\u00109\u001a\u00020\u00112\b\u00108\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b9\u0010-J\u0017\u0010;\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0013J\u0019\u0010=\u001a\u00020\u00112\b\u0010<\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b=\u0010-J\u0017\u0010?\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0013J\u0019\u0010A\u001a\u00020\u00112\b\u0010@\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\bA\u0010-J\u0019\u0010D\u001a\u00020\u00112\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010D\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\u0013J\u0019\u0010G\u001a\u00020\u00112\b\u0010F\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\bG\u0010-J\u0017\u0010I\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bI\u0010!J\u0017\u0010K\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010!J\u0017\u0010L\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\u0013J\u0019\u0010L\u001a\u00020\u00112\b\u0010M\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bL\u0010EJ\u0019\u0010O\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\bO\u0010-J\u0017\u0010Q\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010!J\u0017\u0010R\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\bR\u0010\u0013J\u0019\u0010R\u001a\u00020\u00112\b\u0010S\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bR\u0010EJ\u0019\u0010U\u001a\u00020\u00112\b\u0010T\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\bU\u0010-J\u0017\u0010V\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010!J\u0017\u0010X\u001a\u00020\u00112\u0006\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bX\u0010\u0013J\u0017\u0010Z\u001a\u00020\u00112\u0006\u0010Y\u001a\u00020\u0006H\u0016¢\u0006\u0004\bZ\u0010\u0013J\u0017\u0010\\\u001a\u00020\u00112\u0006\u0010[\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\\\u0010\u0013J\u0017\u0010^\u001a\u00020\u00112\u0006\u0010]\u001a\u00020*H\u0016¢\u0006\u0004\b^\u0010-J\u0017\u0010`\u001a\u00020\u00112\u0006\u0010_\u001a\u00020\u0006H\u0016¢\u0006\u0004\b`\u0010\u0013J/\u0010f\u001a\u00020\u00112\u0006\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020a2\u0006\u0010d\u001a\u00020a2\u0006\u0010e\u001a\u00020aH\u0016¢\u0006\u0004\bf\u0010gJ/\u0010l\u001a\u00020\u00112\u0006\u0010h\u001a\u00020\u00062\u0006\u0010i\u001a\u00020\u00062\u0006\u0010j\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u0006H\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020\u00112\u0006\u0010n\u001a\u00020\u0006H\u0016¢\u0006\u0004\bo\u0010\u0013J\u0017\u0010q\u001a\u00020\u00112\u0006\u0010p\u001a\u00020*H\u0016¢\u0006\u0004\bq\u0010-J\u0017\u0010s\u001a\u00020\u00112\u0006\u0010r\u001a\u00020\u0006H\u0016¢\u0006\u0004\bs\u0010\u0013J\u0017\u0010u\u001a\u00020\u00112\u0006\u0010t\u001a\u00020\u0006H\u0016¢\u0006\u0004\bu\u0010\u0013J\u0017\u0010w\u001a\u00020\u00112\u0006\u0010v\u001a\u00020\u0006H\u0016¢\u0006\u0004\bw\u0010\u0013J\u0017\u0010y\u001a\u00020\u00112\u0006\u0010x\u001a\u00020\u0006H\u0016¢\u0006\u0004\by\u0010\u0013J\u0019\u0010{\u001a\u00020\u00112\b\u0010z\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b{\u0010-J\u0017\u0010}\u001a\u00020\u00112\u0006\u0010|\u001a\u00020aH\u0016¢\u0006\u0004\b}\u0010~J\u001b\u0010\u0080\u0001\u001a\u00020\u00112\b\u0010\u007f\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0005\b\u0080\u0001\u0010-J\u001c\u0010\u0082\u0001\u001a\u00020\u00112\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u0082\u0001\u0010EJ\u001b\u0010\u0083\u0001\u001a\u00020\u00112\b\u0010\u007f\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0005\b\u0083\u0001\u0010-J\u001e\u0010\u0086\u0001\u001a\u00020\u00112\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0019\u0010\u0088\u0001\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0088\u0001\u0010!J\u001a\u0010\u008a\u0001\u001a\u00020\u00112\u0007\u0010\u0089\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u008a\u0001\u0010\u0013J\u001c\u0010\u008c\u0001\u001a\u00020\u00112\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0005\b\u008c\u0001\u0010-J\u001a\u0010\u008e\u0001\u001a\u00020\u00112\u0007\u0010\u008d\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u008e\u0001\u0010\u0013J\u001c\u0010\u0090\u0001\u001a\u00020\u00112\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0005\b\u0090\u0001\u0010-J\u001a\u0010\u0092\u0001\u001a\u00020\u00112\u0007\u0010\u0091\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0013J\u001c\u0010\u0094\u0001\u001a\u00020\u00112\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0005\b\u0094\u0001\u0010'J\u001a\u0010\u0096\u0001\u001a\u00020\u00112\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010$¢\u0006\u0005\b\u0096\u0001\u0010'J\u0011\u0010\u0097\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0097\u0001\u0010\u0015J\u001c\u0010\u0098\u0001\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u0015J\u001d\u0010\u009c\u0001\u001a\u00020\u00112\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R\u0017\u0010¤\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0019\u0010¦\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010£\u0001R\u0019\u0010©\u0001\u001a\u0004\u0018\u00010*8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0017\u0010«\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010£\u0001R\u0016\u0010<\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010£\u0001R\u0017\u0010®\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010£\u0001R\u001c\u0010²\u0001\u001a\u00020\u00068\u0006¢\u0006\u0010\n\u0006\b¯\u0001\u0010£\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u0019\u0010µ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R \u0010¸\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\b¶\u0001\u0010£\u0001\u0012\u0005\b·\u0001\u0010\u0015R\u001b\u0010»\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001¨\u0006¼\u0001"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmTextInputLayoutV3;", "Lcom/google/android/material/textfield/TextInputLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isDisabled", "gGesuy64", "(Z)Z", "rE2D9ww", "()Z", "newEmphasis", "", "setTextAppearanceHelperText", "(I)V", "onFinishInflate", "()V", "Landroid/view/View;", "child", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "resId", "setHintTextAppearance", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setExpandedHintEnabled", "(Z)V", "setHintEnabled", "setHintAnimationEnabled", "", "prefixText", "setPrefixText", "(Ljava/lang/CharSequence;)V", "prefixTextAppearance", "setPrefixTextAppearance", "Landroid/content/res/ColorStateList;", "prefixTextColor", "setPrefixTextColor", "(Landroid/content/res/ColorStateList;)V", "suffixText", "setSuffixText", "suffixTextAppearance", "setSuffixTextAppearance", "suffixTextColor", "setSuffixTextColor", "placeholderText", "setPlaceholderText", "placeholderTextAppearance", "setPlaceholderTextAppearance", "placeholderTextColor", "setPlaceholderTextColor", "helperTextTextAppearance", "setHelperTextTextAppearance", "helperTextColor", "setHelperTextColor", "errorTextAppearance", "setErrorTextAppearance", "errorTextColor", "setErrorTextColor", "Landroid/graphics/drawable/Drawable;", "errorIconDrawable", "setErrorIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "errorIconTintList", "setErrorIconTintList", SFMiYa.WEEX_VIEW_VISIBLE_KEY, "setStartIconVisible", "startIconCheckable", "setStartIconCheckable", "setStartIconDrawable", "startIconDrawable", "startIconTintList", "setStartIconTintList", "endIconCheckable", "setEndIconCheckable", "setEndIconDrawable", "endIconDrawable", "endIconTintList", "setEndIconTintList", "setEndIconVisible", "endIconMode", "setEndIconMode", "boxBackgroundColor", "setBoxBackgroundColor", "boxBackgroundColorId", "setBoxBackgroundColorResource", "boxBackgroundColorStateList", "setBoxBackgroundColorStateList", "boxBackgroundMode", "setBoxBackgroundMode", "", "boxCornerRadiusTopStart", "boxCornerRadiusTopEnd", "boxCornerRadiusBottomStart", "boxCornerRadiusBottomEnd", "setBoxCornerRadii", "(FFFF)V", "boxCornerRadiusTopStartId", "boxCornerRadiusTopEndId", "boxCornerRadiusBottomEndId", "boxCornerRadiusBottomStartId", "setBoxCornerRadiiResources", "(IIII)V", "boxStrokeColor", "setBoxStrokeColor", "boxStrokeColorStateList", "setBoxStrokeColorStateList", "boxStrokeWidth", "setBoxStrokeWidth", "boxStrokeWidthResId", "setBoxStrokeWidthResource", "boxStrokeWidthFocused", "setBoxStrokeWidthFocused", "boxStrokeWidthFocusedResId", "setBoxStrokeWidthFocusedResource", "strokeErrorColor", "setBoxStrokeErrorColor", "alpha", "setAlpha", "(F)V", "tint", "setBackgroundTintList", "foreground", "setForeground", "setForegroundTintList", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "(Landroid/graphics/Typeface;)V", "setCounterEnabled", "maxLength", "setCounterMaxLength", "counterTextColor", "setCounterTextColor", "counterTextAppearance", "setCounterTextAppearance", "counterOverflowTextColor", "setCounterOverflowTextColor", "counterOverflowTextAppearance", "setCounterOverflowTextAppearance", "errorText", "setError", "placeholder", "setPaytmPlaceholderText", "oG3PNj", "nZaGFW", "(Landroid/util/AttributeSet;)V", "jwHWK", SFConstants.VIEW, "r5PETn", "(Landroid/view/View;)V", "cb8NZGY", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "kZTVc", "I", "boxStrokeWidthPx", "jMJwZ", "textAppearanceHelperText", "uvpAZ", "Landroid/content/res/ColorStateList;", "hintTextColorStateList", "v8p4FNN", "textNegativeColor", "xcLzV", "dJso1", "borderColor", "sKXAQ1t", "getDisabledColor", "()I", "disabledColor", "nQhc4EwB", "Z", "disabled", "gYrer6", "getEmphasis$annotations", "emphasis", "i1TWm", "Ljava/lang/CharSequence;", "paytmPlaceholderText", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmTextInputLayoutV3 extends TextInputLayout {

    /* JADX INFO: renamed from: cb8NZGY, reason: from kotlin metadata */
    public final AttributeSet attrs;

    /* JADX INFO: renamed from: dJso1, reason: from kotlin metadata */
    public final int borderColor;

    /* JADX INFO: renamed from: gYrer6, reason: from kotlin metadata */
    public int emphasis;

    /* JADX INFO: renamed from: i1TWm, reason: from kotlin metadata */
    public CharSequence paytmPlaceholderText;

    /* JADX INFO: renamed from: jMJwZ, reason: from kotlin metadata */
    public int textAppearanceHelperText;

    /* JADX INFO: renamed from: kZTVc, reason: from kotlin metadata */
    public final int boxStrokeWidthPx;

    /* JADX INFO: renamed from: nQhc4EwB, reason: from kotlin metadata */
    public boolean disabled;

    /* JADX INFO: renamed from: sKXAQ1t, reason: from kotlin metadata */
    public final int disabledColor;

    /* JADX INFO: renamed from: uvpAZ, reason: from kotlin metadata */
    public final ColorStateList hintTextColorStateList;

    /* JADX INFO: renamed from: v8p4FNN, reason: from kotlin metadata */
    public final int textNegativeColor;

    /* JADX INFO: renamed from: xcLzV, reason: from kotlin metadata */
    public final int helperTextColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputLayoutV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void r5PETn(View view) {
        if (view != null) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        r5PETn(child);
        super.addView(child, index, params);
    }

    public final boolean gGesuy64(boolean isDisabled) {
        setEnabled(!isDisabled);
        this.disabled = isDisabled;
        ColorStateList colorStateListZDWsfFRp = fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), Kc.RFQ3AA8.textinputlayout_box_stroke_color);
        if (colorStateListZDWsfFRp == null) {
            return false;
        }
        setBoxStrokeColorStateList(colorStateListZDWsfFRp);
        EditText editText = getEditText();
        PaytmTextInputEditTextV3 paytmTextInputEditTextV3 = editText instanceof PaytmTextInputEditTextV3 ? (PaytmTextInputEditTextV3) editText : null;
        if (paytmTextInputEditTextV3 != null) {
            paytmTextInputEditTextV3.setDisabledStateForText(isDisabled);
        }
        if (this.disabled) {
            setHelperTextColor(ColorStateList.valueOf(this.disabledColor));
        } else {
            setHelperTextColor(ColorStateList.valueOf(this.helperTextColor));
        }
        boolean zRE2D9ww = rE2D9ww();
        setErrorTextColor(ColorStateList.valueOf(this.textNegativeColor));
        invalidate();
        return zRE2D9ww;
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final int getDisabledColor() {
        return this.disabledColor;
    }

    public final void jwHWK() {
        setHintTextAppearance(this.textAppearanceHelperText);
        setPlaceholderTextAppearance(this.textAppearanceHelperText);
        setHelperTextTextAppearance(this.textAppearanceHelperText);
        setHelperTextColor(ColorStateList.valueOf(this.helperTextColor));
        setErrorTextAppearance(this.textAppearanceHelperText);
    }

    public final void nZaGFW(AttributeSet attrs) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] PaytmTextInputEditTextV3 = Bv3FS.PaytmTextInputEditTextV3;
        Intrinsics.checkNotNullExpressionValue(PaytmTextInputEditTextV3, "PaytmTextInputEditTextV3");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, PaytmTextInputEditTextV3, 0, 0);
        this.emphasis = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmTextInputEditTextV3_v3Emphasis, 0);
        this.disabled = typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmTextInputEditTextV3_v3EnabledState, false);
        this.paytmPlaceholderText = typedArrayObtainStyledAttributes.getText(Bv3FS.PaytmTextInputEditTextV3_v3PlaceHolderText);
        typedArrayObtainStyledAttributes.recycle();
        setPlaceholderText(this.paytmPlaceholderText);
    }

    public final void oG3PNj() {
        setBoxBackgroundMode(2);
        setBoxBackgroundColorResource(R.color.transparent);
        setBoxStrokeColor(this.borderColor);
        setBoxStrokeErrorColor(ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.borderNegativeStrong)));
        int i10 = LNd998w.textinput_stroke_width;
        setBoxStrokeWidthResource(i10);
        setBoxStrokeWidthFocusedResource(i10);
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iELbhX59K = (int) rfq3aa8.eLbhX59K(context, AAnYcst.radiusL);
        setBoxCornerRadiiResources(iELbhX59K, iELbhX59K, iELbhX59K, iELbhX59K);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        r5PETn(getEditText());
    }

    public final boolean rE2D9ww() {
        if (isActivated() && this.disabled) {
            setVisibility(4);
            return true;
        }
        setVisibility(0);
        return false;
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundColor(int boxBackgroundColor) {
        super.setBoxBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.transparent));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundColorResource(int boxBackgroundColorId) {
        super.setBoxBackgroundColorResource(R.color.transparent);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundColorStateList(ColorStateList boxBackgroundColorStateList) {
        Intrinsics.checkNotNullParameter(boxBackgroundColorStateList, "boxBackgroundColorStateList");
        ColorStateList colorStateListZDWsfFRp = fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), R.color.transparent);
        if (colorStateListZDWsfFRp == null) {
            return;
        }
        super.setBoxBackgroundColorStateList(colorStateListZDWsfFRp);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundMode(int boxBackgroundMode) {
        super.setBoxBackgroundMode(2);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxCornerRadii(float boxCornerRadiusTopStart, float boxCornerRadiusTopEnd, float boxCornerRadiusBottomStart, float boxCornerRadiusBottomEnd) {
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fELbhX59K = rfq3aa8.eLbhX59K(context, AAnYcst.radiusL);
        super.setBoxCornerRadii(fELbhX59K, fELbhX59K, fELbhX59K, fELbhX59K);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxCornerRadiiResources(int boxCornerRadiusTopStartId, int boxCornerRadiusTopEndId, int boxCornerRadiusBottomEndId, int boxCornerRadiusBottomStartId) {
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iZDWsfFRp = rfq3aa8.zDWsfFRp(context, AAnYcst.radiusL);
        super.setBoxCornerRadiiResources(iZDWsfFRp, iZDWsfFRp, iZDWsfFRp, iZDWsfFRp);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeColor(int boxStrokeColor) {
        super.setBoxStrokeColor(this.borderColor);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeColorStateList(ColorStateList boxStrokeColorStateList) {
        Intrinsics.checkNotNullParameter(boxStrokeColorStateList, "boxStrokeColorStateList");
        ColorStateList colorStateListZDWsfFRp = fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), Kc.RFQ3AA8.textinputlayout_box_stroke_color);
        if (colorStateListZDWsfFRp == null) {
            return;
        }
        super.setBoxStrokeColorStateList(colorStateListZDWsfFRp);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeErrorColor(ColorStateList strokeErrorColor) {
        super.setBoxStrokeErrorColor(ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.borderNegativeStrong)));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeWidth(int boxStrokeWidth) {
        super.setBoxStrokeWidth(this.boxStrokeWidthPx);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeWidthFocused(int boxStrokeWidthFocused) {
        super.setBoxStrokeWidthFocused(this.boxStrokeWidthPx);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeWidthFocusedResource(int boxStrokeWidthFocusedResId) {
        super.setBoxStrokeWidthFocusedResource(LNd998w.textinput_stroke_width);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeWidthResource(int boxStrokeWidthResId) {
        super.setBoxStrokeWidthResource(LNd998w.textinput_stroke_width);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterEnabled(boolean enabled) {
        super.setCounterEnabled(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterMaxLength(int maxLength) {
        super.setCounterMaxLength(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterOverflowTextAppearance(int counterOverflowTextAppearance) {
        super.setCounterOverflowTextAppearance(AAnYcst.paytmTextAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterOverflowTextColor(ColorStateList counterOverflowTextColor) {
        super.setCounterOverflowTextColor(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterTextAppearance(int counterTextAppearance) {
        super.setCounterTextAppearance(AAnYcst.paytmTextAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterTextColor(ColorStateList counterTextColor) {
        super.setCounterTextColor(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconCheckable(boolean endIconCheckable) {
        super.setEndIconCheckable(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconDrawable(int resId) {
        super.setEndIconDrawable(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconMode(int endIconMode) {
        super.setEndIconMode(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconTintList(ColorStateList endIconTintList) {
        super.setEndIconTintList(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconVisible(boolean visible) {
        super.setEndIconVisible(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setError(CharSequence errorText) {
        super.setError(errorText);
        EditText editText = getEditText();
        PaytmTextInputEditTextV3 paytmTextInputEditTextV3 = editText instanceof PaytmTextInputEditTextV3 ? (PaytmTextInputEditTextV3) editText : null;
        if (paytmTextInputEditTextV3 != null) {
            paytmTextInputEditTextV3.setError(errorText);
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorIconDrawable(Drawable errorIconDrawable) {
        super.setErrorIconDrawable((Drawable) null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorTextAppearance(int errorTextAppearance) {
        super.setErrorTextAppearance(this.textAppearanceHelperText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorTextColor(ColorStateList errorTextColor) {
        super.setErrorTextColor(ColorStateList.valueOf(this.textNegativeColor));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setExpandedHintEnabled(boolean enabled) {
        super.setExpandedHintEnabled(aNB31q());
    }

    @Override // android.view.View
    public void setForeground(Drawable foreground) {
        super.setForeground(null);
    }

    @Override // android.view.View
    public void setForegroundTintList(ColorStateList tint) {
        super.setForegroundTintList(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHelperTextColor(ColorStateList helperTextColor) {
        if (helperTextColor != null) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        }
        super.setHelperTextColor(helperTextColor);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHelperTextTextAppearance(int helperTextTextAppearance) {
        super.setHelperTextTextAppearance(this.textAppearanceHelperText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHintAnimationEnabled(boolean enabled) {
        super.setHintAnimationEnabled(true);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHintEnabled(boolean enabled) {
        super.setHintEnabled(m7KrVcu());
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHintTextAppearance(int resId) {
        super.setHintTextAppearance(this.textAppearanceHelperText);
    }

    public final void setPaytmPlaceholderText(CharSequence placeholder) {
        this.paytmPlaceholderText = placeholder;
        setPlaceholderText(placeholder);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPlaceholderText(CharSequence placeholderText) {
        super.setPlaceholderText(placeholderText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPrefixTextColor(ColorStateList prefixTextColor) {
        Intrinsics.checkNotNullParameter(prefixTextColor, "prefixTextColor");
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconCheckable(boolean startIconCheckable) {
        super.setStartIconCheckable(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconDrawable(int resId) {
        super.setStartIconDrawable(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconTintList(ColorStateList startIconTintList) {
        super.setStartIconTintList(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconVisible(boolean visible) {
        super.setStartIconVisible(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setSuffixTextColor(ColorStateList suffixTextColor) {
        Intrinsics.checkNotNullParameter(suffixTextColor, "suffixTextColor");
    }

    public final void setTextAppearanceHelperText(int newEmphasis) {
        this.emphasis = newEmphasis;
        EditText editText = getEditText();
        PaytmTextInputEditTextV3 paytmTextInputEditTextV3 = editText instanceof PaytmTextInputEditTextV3 ? (PaytmTextInputEditTextV3) editText : null;
        if (paytmTextInputEditTextV3 != null) {
            paytmTextInputEditTextV3.setEmphasis(this.emphasis);
        }
        this.textAppearanceHelperText = this.emphasis == 0 ? N1vNRFSd.eszJ2B0a.osx7Pl0E(this, AAnYcst.paytmTextAppearanceSubText) : N1vNRFSd.eszJ2B0a.osx7Pl0E(this, AAnYcst.paytmTextAppearanceSubTextLowEmphasis);
        jwHWK();
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setTypeface(Typeface typeface) {
        super.setTypeface(Typeface.SANS_SERIF);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputLayoutV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconDrawable(Drawable endIconDrawable) {
        super.setEndIconDrawable((Drawable) null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorIconDrawable(int resId) {
        super.setErrorIconDrawable(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconDrawable(Drawable startIconDrawable) {
        super.setStartIconDrawable((Drawable) null);
    }

    public /* synthetic */ PaytmTextInputLayoutV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? AAnYcst.textInputStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputLayoutV3(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.boxStrokeWidthPx = W7Cnq5.aXYSYCVY(this, LNd998w.textinput_stroke_width);
        ColorStateList colorStateListZDWsfFRp = fc6oya3h.RFQ3AA8.zDWsfFRp(context, Kc.RFQ3AA8.textfield_hint_color);
        this.hintTextColorStateList = colorStateListZDWsfFRp;
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        int iELbhX59K = xbU7b.eLbhX59K(this, AAnYcst.textNegativeStrong);
        this.textNegativeColor = iELbhX59K;
        this.helperTextColor = xbU7b.eLbhX59K(this, AAnYcst.textNeutralStrong);
        this.borderColor = xbU7b.eLbhX59K(this, AAnYcst.borderPrimaryStrong);
        this.disabledColor = xbU7b.eLbhX59K(this, AAnYcst.textNeutralWeak);
        super.setAlpha(1.0f);
        nZaGFW(attributeSet);
        setTextAppearanceHelperText(this.emphasis);
        oG3PNj();
        jwHWK();
        if (this.disabled) {
            gGesuy64(true);
        }
        setDefaultHintTextColor(colorStateListZDWsfFRp);
        setHintTextColor(colorStateListZDWsfFRp);
        setPlaceholderTextColor(colorStateListZDWsfFRp);
        setErrorTextColor(ColorStateList.valueOf(iELbhX59K));
        setHintEnabled(false);
        setExpandedHintEnabled(false);
        setHintAnimationEnabled(false);
        setHelperTextEnabled(true);
        setErrorEnabled(true);
        setErrorIconDrawable((Drawable) null);
        setStartIconDrawable((Drawable) null);
        setStartIconVisible(false);
        setStartIconCheckable(false);
        setEndIconDrawable((Drawable) null);
        setEndIconMode(0);
        setEndIconVisible(false);
        setEndIconCheckable(false);
    }

    private static /* synthetic */ void getEmphasis$annotations() {
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorIconTintList(ColorStateList errorIconTintList) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPlaceholderTextAppearance(int placeholderTextAppearance) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPlaceholderTextColor(ColorStateList placeholderTextColor) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPrefixText(CharSequence prefixText) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPrefixTextAppearance(int prefixTextAppearance) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setSuffixText(CharSequence suffixText) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setSuffixTextAppearance(int suffixTextAppearance) {
    }
}
