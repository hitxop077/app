package com.paytm.android.pd.scanner.ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 Ò\u00012\u00020\u0001:\u0006Ó\u0001Ô\u0001Õ\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010#\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\fJ\u000f\u0010.\u001a\u00020\u0010H\u0014¢\u0006\u0004\b.\u0010\u0017J\u000f\u0010/\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010\u0017J\u000f\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\u0017J\u000f\u00101\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u0010\u0017J\u000f\u00102\u001a\u00020\u0010H\u0002¢\u0006\u0004\b2\u0010\u0017J\u000f\u00103\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\rH\u0002¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u00020\rH\u0002¢\u0006\u0004\b6\u00104J\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0010H\u0002¢\u0006\u0004\b:\u0010\u0017J\u0017\u0010;\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b;\u0010(J\u0017\u0010<\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b<\u0010(J\u0017\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\n2\u0006\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\b@\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\bA\u0010?J\u001f\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\r2\u0006\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u0004\u0018\u00010\r2\u0006\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0006H\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u0010KJ\u000f\u0010M\u001a\u00020\rH\u0002¢\u0006\u0004\bM\u00104J\u000f\u0010N\u001a\u00020\rH\u0002¢\u0006\u0004\bN\u00104J\u000f\u0010O\u001a\u00020\rH\u0002¢\u0006\u0004\bO\u00104J\u001f\u0010R\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020P2\u0006\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\bR\u0010SJ#\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0U2\u0006\u0010T\u001a\u00020\rH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\rH\u0002¢\u0006\u0004\bX\u00104J\u0017\u0010Z\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\rH\u0002¢\u0006\u0004\bZ\u00109J\u001f\u0010]\u001a\u00020\r2\u0006\u0010[\u001a\u00020\r2\u0006\u0010\\\u001a\u00020\rH\u0002¢\u0006\u0004\b]\u0010^J\u001f\u0010a\u001a\u00020\r2\u0006\u0010_\u001a\u00020\r2\u0006\u0010`\u001a\u00020\rH\u0002¢\u0006\u0004\ba\u0010^J\u001b\u0010c\u001a\u00020\u0006*\u00020\u00062\u0006\u0010b\u001a\u00020\u0006H\u0002¢\u0006\u0004\bc\u0010dJ7\u0010i\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%2\u0006\u0010e\u001a\u00020\r2\u0006\u0010f\u001a\u00020\r2\u0006\u0010g\u001a\u00020\r2\u0006\u0010h\u001a\u00020\u0006H\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\rH\u0002¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u0010H\u0002¢\u0006\u0004\bn\u0010\u0017J\u000f\u0010o\u001a\u00020\u0010H\u0002¢\u0006\u0004\bo\u0010\u0017J\u001f\u0010r\u001a\u00020\u00102\u0006\u0010p\u001a\u00020\r2\u0006\u0010q\u001a\u00020\rH\u0002¢\u0006\u0004\br\u0010\u0012J\u000f\u0010s\u001a\u00020\u0010H\u0002¢\u0006\u0004\bs\u0010\u0017J\u000f\u0010t\u001a\u00020\u0010H\u0002¢\u0006\u0004\bt\u0010\u0017J\u0017\u0010u\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bu\u0010,J\u0017\u0010v\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bv\u0010,J\u0017\u0010w\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bw\u0010,J\u000f\u0010x\u001a\u00020\nH\u0002¢\u0006\u0004\bx\u0010\fJ\u001f\u0010z\u001a\u00020\n2\u0006\u0010y\u001a\u00020\r2\u0006\u0010f\u001a\u00020\rH\u0002¢\u0006\u0004\bz\u0010{J\u001f\u0010|\u001a\u00020\n2\u0006\u0010y\u001a\u00020\r2\u0006\u0010f\u001a\u00020\rH\u0002¢\u0006\u0004\b|\u0010{J\u0017\u0010~\u001a\u00020\u00102\u0006\u0010}\u001a\u00020\rH\u0002¢\u0006\u0004\b~\u0010\u0015J\u000f\u0010\u007f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u007f\u0010\u0017J\u0019\u0010\u0080\u0001\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0005\b\u0080\u0001\u00109J,\u0010\u0083\u0001\u001a\u00020\u00102\u0006\u0010}\u001a\u00020\r2\u0007\u0010\u0081\u0001\u001a\u00020\n2\u0007\u0010\u0082\u0001\u001a\u00020\nH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\u00102\u0007\u0010\u0085\u0001\u001a\u00020\nH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010\u008a\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R,\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R)\u0010\u0096\u0001\u001a\u00020\u00062\u0007\u0010\u0093\u0001\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u0094\u0001\u0010\u0089\u0001\u001a\u0005\b\u0095\u0001\u0010KR\u0019\u0010\u0099\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0098\u0001R)\u0010\u009e\u0001\u001a\u00020\r2\u0007\u0010\u0093\u0001\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u009c\u0001\u0010\u0098\u0001\u001a\u0005\b\u009d\u0001\u00104R\u0019\u0010¡\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0019\u0010£\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010\u0098\u0001R\u0019\u0010¥\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u0098\u0001R\u0019\u0010§\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u0098\u0001R\u0019\u0010©\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010 \u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¬\u0001R\u0018\u0010³\u0001\u001a\u00030°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0018\u0010·\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0018\u0010¹\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¶\u0001R\u0018\u0010»\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010¶\u0001R\u0018\u0010½\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010¶\u0001R\u0018\u0010¿\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¶\u0001R\u0018\u0010Ã\u0001\u001a\u00030À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Å\u0001\u001a\u00030À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Â\u0001R\u0018\u0010Ç\u0001\u001a\u00030À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Â\u0001R\u0019\u0010É\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010 \u0001R\u0016\u0010Ë\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0001\u00104R\u0016\u0010Í\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0001\u00104R\u0016\u0010Ï\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0001\u00104R\u0016\u0010Ñ\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u00104¨\u0006Ö\u0001"}, d2 = {"Lcom/paytm/android/pd/scanner/ui/ScannerZoomCylinderDialView;", "Landroid/view/View;", "Landroid/content/Context;", "ctx", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "f4bPf", "()Z", "", "minZoom", "maxZoom", "", "oyaOvpOs", "(FF)V", "ratio", "gbFHS2", "(F)V", "rJCQt16", "()V", "targetRatio", "", "durationMs", "Lkotlin/Function0;", "onRampFinished", "q1ORKN", "(FJLkotlin/jvm/functions/Function0;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", GAUtil.EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "performClick", "onDetachedFromWindow", "jAM6dcNA", "dhljW", "pXVfQS", "htsFy", "eImdmIyv", "()F", "oFBLnx7", "c1pvtY", "renderRatio", "cn2fu", "(F)F", "mTWLV", "nyeBEo", "mK94T", "markRatio", "zlPyDfl", "(F)Z", "myMyVU", "sgXstV", "highlightSnapRatio", "oqgjooY", "(FF)I", "egsKh", "(F)Ljava/lang/Float;", "stepsFromInnerBand", "kOOHmYh", "(I)F", "ceTXybVl", "()I", "fk0tr", "d3penA", "z3luKc", "fIz14cTt", "Lcom/paytm/android/pd/scanner/ui/ScannerZoomCylinderDialView$AAnYcst;", "frame", "wtGiK9b", "(Lcom/paytm/android/pd/scanner/ui/ScannerZoomCylinderDialView$AAnYcst;F)V", SFConstants.CENTER, "Lkotlin/Pair;", "qCP0O", "(F)Lkotlin/Pair;", "n84TFkA9", "candidate", "rtsRj", "current", "deltaRatio", "sMxPLer", "(FF)F", "offsetPx", "viewHeight", "bsO5Vo", "alpha", "qLLw0g", "(II)I", "cx", "y", "halfSpan", "midColorArgb", "eTQUrp", "(Landroid/graphics/Canvas;FFFI)V", "zoomRatio", "sVizei", "(F)I", "rrOpSI", "hOK23P5", "fromZoom", "toZoom", "jdF33N", "akPTh9t", "wZvYQ", "gOqrBax", "bzHsCEa", "jNLC3lHE", "yiLiUsMh", "x", "supclA", "(FF)Z", "ydGaB1bU", "target", "aNB31q", "baBvqf", "m7KrVcu", "fromUserGesture", "isFringeRebound", "uYRSwDm", "(FZZ)V", "landsOnWhole", "gA0EO", "(Z)V", "njNibPNp", "I", "touchSlopPx", "Lcom/paytm/android/pd/scanner/ui/ScannerZoomCylinderDialView$RFQ3AA8;", "vo5p9AUA", "Lcom/paytm/android/pd/scanner/ui/ScannerZoomCylinderDialView$RFQ3AA8;", "getDialListener", "()Lcom/paytm/android/pd/scanner/ui/ScannerZoomCylinderDialView$RFQ3AA8;", "setDialListener", "(Lcom/paytm/android/pd/scanner/ui/ScannerZoomCylinderDialView$RFQ3AA8;)V", "dialListener", "value", "gmzPK", "getMaxSelectableWholeStep", "maxSelectableWholeStep", "zYD7SXW6", "F", "hardwareMinZoom", "xINpNt2d", "hardwareMaxZoom", "fdmP9GD", "getCenterRatio", "centerRatio", "vskcqLTQ", "Z", "isFingerDown", "pz7TsV", "lastTouchY", "dNE3s", "touchDownX", "i2VlO", "touchDownY", "zigsCJW", "dragExceededSlop", "Landroid/animation/ValueAnimator;", "ca3iT", "Landroid/animation/ValueAnimator;", "idleZoomRampAnimator", "bBHqyf", "overscrollSettleAnimator", "Landroid/graphics/RectF;", "xnFvJEz", "Landroid/graphics/RectF;", "pillRect", "Landroid/graphics/Paint;", "cOkM2", "Landroid/graphics/Paint;", "backgroundPaint", "sRtu3PUY", "strokePaint", "ytgMq", "tickPaint", "lw3QOa", "majorLabelPaint", "qLTwSRg", "trianglePaint", "Landroid/graphics/Path;", "kEFka3", "Landroid/graphics/Path;", "leftArrowPath", "nhkrxQ", "rightArrowPath", "gzG2nSGx", "pillContentClipPath", "aunfN", "pillContentClipConfigured", "getPixelsPerZoomRatio", "pixelsPerZoomRatio", "getHorizontalPaddingPx", "horizontalPaddingPx", "getTickMinorPx", "tickMinorPx", "getMajorLabelTextSizePx", "majorLabelTextSizePx", "lxTJQA", "MY3jR", "RFQ3AA8", "AAnYcst", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScannerZoomCylinderDialView extends View {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean pillContentClipConfigured;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ValueAnimator overscrollSettleAnimator;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Paint backgroundPaint;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ValueAnimator idleZoomRampAnimator;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public float touchDownX;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public float centerRatio;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int maxSelectableWholeStep;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Path pillContentClipPath;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public float touchDownY;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Path leftArrowPath;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Paint majorLabelPaint;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final Path rightArrowPath;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int touchSlopPx;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public float lastTouchY;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Paint trianglePaint;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Paint strokePaint;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RFQ3AA8 dialListener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isFingerDown;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public float hardwareMaxZoom;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final RectF pillRect;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Paint tickPaint;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public float hardwareMinZoom;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean dragExceededSlop;
    public static final int c7YX1WU9 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final float aXYSYCVY;
        public final float eLbhX59K;
        public final Canvas eszJ2B0a;
        public final float ivfTYNl;
        public final float zDWsfFRp;

        public AAnYcst(Canvas canvas, float f10, float f11, float f12, float f13) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.eszJ2B0a = canvas;
            this.aXYSYCVY = f10;
            this.eLbhX59K = f11;
            this.zDWsfFRp = f12;
            this.ivfTYNl = f13;
        }

        public final float aXYSYCVY() {
            return this.ivfTYNl;
        }

        public final float eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Float.compare(this.aXYSYCVY, aAnYcst.aXYSYCVY) == 0 && Float.compare(this.eLbhX59K, aAnYcst.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, aAnYcst.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, aAnYcst.ivfTYNl) == 0;
        }

        public final Canvas eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((((this.eszJ2B0a.hashCode() * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl);
        }

        public final float ivfTYNl() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "CylinderDialMarkFrame(canvas=" + this.eszJ2B0a + ", laneCenterX=" + this.aXYSYCVY + ", verticalOriginY=" + this.eLbhX59K + ", verticalClipPadPx=" + this.zDWsfFRp + ", highlightSnapRatio=" + this.ivfTYNl + ")";
        }

        public final float zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(float f10, boolean z10);

        void eLbhX59K();

        void eszJ2B0a(float f10, boolean z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScannerZoomCylinderDialView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    private final float getHorizontalPaddingPx() {
        return getResources().getDisplayMetrics().density * 6.0f;
    }

    private final float getMajorLabelTextSizePx() {
        return getResources().getDisplayMetrics().scaledDensity * 16.0f;
    }

    private final float getPixelsPerZoomRatio() {
        return getResources().getDisplayMetrics().density * 64.0f;
    }

    private final float getTickMinorPx() {
        return getResources().getDisplayMetrics().density * 12.0f;
    }

    public static final void uTIfLNK0(ScannerZoomCylinderDialView scannerZoomCylinderDialView, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        scannerZoomCylinderDialView.centerRatio = ((Float) animatedValue).floatValue();
        scannerZoomCylinderDialView.invalidate();
        RFQ3AA8 rfq3aa8 = scannerZoomCylinderDialView.dialListener;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY(scannerZoomCylinderDialView.cn2fu(scannerZoomCylinderDialView.centerRatio), false);
        }
    }

    public static final void yxejkub(ScannerZoomCylinderDialView scannerZoomCylinderDialView, Ref.FloatRef floatRef, boolean z10, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        scannerZoomCylinderDialView.centerRatio = fFloatValue;
        scannerZoomCylinderDialView.jdF33N(floatRef.element, fFloatValue);
        floatRef.element = scannerZoomCylinderDialView.centerRatio;
        scannerZoomCylinderDialView.invalidate();
        RFQ3AA8 rfq3aa8 = scannerZoomCylinderDialView.dialListener;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY(scannerZoomCylinderDialView.cn2fu(scannerZoomCylinderDialView.centerRatio), z10);
        }
    }

    public final void aNB31q(float target) {
        rJCQt16();
        float f10 = this.centerRatio;
        this.centerRatio = target;
        if (Math.abs(f10 - target) > 0.001f) {
            hOK23P5();
        }
        invalidate();
        float fCn2fu = cn2fu(this.centerRatio);
        RFQ3AA8 rfq3aa8 = this.dialListener;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY(fCn2fu, true);
        }
        RFQ3AA8 rfq3aa9 = this.dialListener;
        if (rfq3aa9 != null) {
            rfq3aa9.eszJ2B0a(fCn2fu, true);
        }
    }

    public final void akPTh9t() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(p555s5.MY3jR.eszJ2B0a.eszJ2B0a(this, p555s5.AAnYcst.IMPACT_MEDIUM)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            performHapticFeedback(6);
        }
    }

    public final void baBvqf() {
        boolean z10 = this.dragExceededSlop;
        float f10 = this.maxSelectableWholeStep;
        float f11 = this.centerRatio;
        if (f11 > f10 + 2.0E-5f) {
            uYRSwDm(RangesKt.coerceIn(f10, this.hardwareMinZoom, this.hardwareMaxZoom), z10, true);
            return;
        }
        float f12 = this.hardwareMinZoom;
        if (f11 < f12 - 2.0E-5f) {
            uYRSwDm(f12, z10, true);
        } else {
            uYRSwDm(m7KrVcu(f11), z10, false);
        }
    }

    public final float bsO5Vo(float offsetPx, float viewHeight) {
        float f10 = offsetPx / (viewHeight / 3.2f);
        return RangesKt.coerceIn((float) Math.exp(-(f10 * f10)), 0.0f, 1.0f);
    }

    public final boolean bzHsCEa(MotionEvent event) {
        if (!this.dragExceededSlop) {
            float x10 = event.getX() - this.touchDownX;
            float y10 = event.getY() - this.touchDownY;
            float f10 = (x10 * x10) + (y10 * y10);
            int i10 = this.touchSlopPx;
            if (f10 > i10 * i10) {
                this.dragExceededSlop = true;
            }
        }
        if (!this.dragExceededSlop) {
            return true;
        }
        float y11 = event.getY() - this.lastTouchY;
        this.lastTouchY = event.getY();
        float f11 = this.centerRatio;
        float fRtsRj = rtsRj(RangesKt.coerceIn(sMxPLer(f11, y11 / getPixelsPerZoomRatio()) + f11, getHardwareMinZoom(), c1pvtY()));
        this.centerRatio = fRtsRj;
        jdF33N(f11, fRtsRj);
        invalidate();
        RFQ3AA8 rfq3aa8 = this.dialListener;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY(cn2fu(this.centerRatio), true);
        }
        return true;
    }

    public final float c1pvtY() {
        return oFBLnx7();
    }

    public final int ceTXybVl() {
        return 4;
    }

    public final float cn2fu(float renderRatio) {
        return RangesKt.coerceIn(renderRatio, this.hardwareMinZoom, this.hardwareMaxZoom);
    }

    public final float d3penA() {
        return ceTXybVl() * 0.2f;
    }

    public final void dhljW() {
        float horizontalPaddingPx = getHorizontalPaddingPx();
        this.pillRect.set(horizontalPaddingPx, 0.0f, getWidth() - horizontalPaddingPx, getHeight());
        pXVfQS();
        htsFy();
    }

    /* JADX INFO: renamed from: eImdmIyv, reason: from getter */
    public final float getHardwareMinZoom() {
        return this.hardwareMinZoom;
    }

    public final void eTQUrp(Canvas canvas, float cx, float y10, float halfSpan, int midColorArgb) {
        float f10 = cx - halfSpan;
        float f11 = cx + halfSpan;
        float fCoerceIn = RangesKt.coerceIn(0.28f, 0.08f, 0.42f);
        this.tickPaint.setShader(new LinearGradient(f10, y10, f11, y10, new int[]{0, midColorArgb, midColorArgb, 0}, new float[]{0.0f, fCoerceIn, 1.0f - fCoerceIn, 1.0f}, Shader.TileMode.CLAMP));
        this.tickPaint.setColor(-1);
        canvas.drawLine(f10, y10, f11, y10, this.tickPaint);
        this.tickPaint.setShader(null);
    }

    public final Float egsKh(float markRatio) {
        int iFk0tr = fk0tr();
        if (iFk0tr < 1) {
            return null;
        }
        float f10 = this.hardwareMinZoom;
        if (markRatio < f10 - 2.0E-5f) {
            return Float.valueOf(kOOHmYh(Math.min(RangesKt.coerceAtLeast((int) Math.ceil(((f10 - markRatio) / 0.2f) - 1.0E-4f), 1), iFk0tr)));
        }
        float f11 = this.maxSelectableWholeStep;
        if (markRatio > 2.0E-5f + f11) {
            return Float.valueOf(kOOHmYh(Math.min(RangesKt.coerceAtLeast((int) Math.ceil(((markRatio - f11) / 0.2f) - 1.0E-4f), 1), iFk0tr)));
        }
        return null;
    }

    public final boolean f4bPf() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        return this.isFingerDown || ((valueAnimator = this.idleZoomRampAnimator) != null && valueAnimator.isRunning()) || ((valueAnimator2 = this.overscrollSettleAnimator) != null && valueAnimator2.isRunning());
    }

    public final float fIz14cTt() {
        return Math.max(oFBLnx7(), this.maxSelectableWholeStep + z3luKc());
    }

    public final int fk0tr() {
        return 8;
    }

    public final void gA0EO(boolean landsOnWhole) {
        if (landsOnWhole) {
            hOK23P5();
        } else {
            rrOpSI();
        }
    }

    public final boolean gOqrBax(MotionEvent event) {
        this.isFingerDown = true;
        this.dragExceededSlop = false;
        rJCQt16();
        jAM6dcNA();
        this.touchDownX = event.getX();
        this.touchDownY = event.getY();
        this.lastTouchY = event.getY();
        getParent().requestDisallowInterceptTouchEvent(true);
        RFQ3AA8 rfq3aa8 = this.dialListener;
        if (rfq3aa8 != null) {
            rfq3aa8.eLbhX59K();
        }
        return true;
    }

    public final void gbFHS2(float ratio) {
        if (f4bPf()) {
            return;
        }
        float fCoerceIn = RangesKt.coerceIn(ratio, this.hardwareMinZoom, this.hardwareMaxZoom);
        if (Math.abs(fCoerceIn - this.centerRatio) < 0.015f) {
            return;
        }
        this.centerRatio = fCoerceIn;
        invalidate();
    }

    public final float getCenterRatio() {
        return this.centerRatio;
    }

    public final RFQ3AA8 getDialListener() {
        return this.dialListener;
    }

    public final int getMaxSelectableWholeStep() {
        return this.maxSelectableWholeStep;
    }

    public final void hOK23P5() {
        wZvYQ();
    }

    public final void htsFy() {
        float fCenterX = this.pillRect.centerX();
        float height = getHeight() / 2.0f;
        float f10 = getResources().getDisplayMetrics().density;
        float f11 = 10.0f * f10;
        float f12 = f10 * 2.0f;
        float f13 = f10 * 0.5f;
        float f14 = (fCenterX - f11) - f12;
        float f15 = fCenterX + f11 + f12;
        RectF rectF = this.pillRect;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(Math.min((f14 - rectF.left) - f13, (rectF.right - f13) - f15), 0.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(getHeight() / 2.0f, 0.0f) - f12;
        float fCoerceAtLeast3 = fCoerceAtLeast / 1.44f;
        if (fCoerceAtLeast3 > fCoerceAtLeast2) {
            fCoerceAtLeast3 = RangesKt.coerceAtLeast(fCoerceAtLeast2, 0.0f);
            fCoerceAtLeast = 2.0f * fCoerceAtLeast3 * 0.72f;
        }
        float f16 = fCoerceAtLeast * 0.72f;
        float f17 = fCoerceAtLeast3 * 0.72f;
        RectF rectF2 = this.pillRect;
        float f18 = rectF2.left + f13;
        float f19 = rectF2.right - f13;
        this.leftArrowPath.rewind();
        float f20 = height - f17;
        this.leftArrowPath.moveTo(f18, f20);
        float f21 = f17 + height;
        this.leftArrowPath.lineTo(f18, f21);
        this.leftArrowPath.lineTo(f18 + f16, height);
        this.leftArrowPath.close();
        this.rightArrowPath.rewind();
        this.rightArrowPath.moveTo(f19, f20);
        this.rightArrowPath.lineTo(f19, f21);
        this.rightArrowPath.lineTo(f19 - f16, height);
        this.rightArrowPath.close();
    }

    public final void jAM6dcNA() {
        ValueAnimator valueAnimator = this.overscrollSettleAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.overscrollSettleAnimator = null;
    }

    public final boolean jNLC3lHE(MotionEvent event) {
        this.isFingerDown = false;
        getParent().requestDisallowInterceptTouchEvent(false);
        if (this.dragExceededSlop) {
            baBvqf();
            return true;
        }
        performClick();
        if (supclA(event.getX(), event.getY())) {
            return true;
        }
        baBvqf();
        return true;
    }

    public final void jdF33N(float fromZoom, float toZoom) {
        float f10 = this.hardwareMinZoom;
        float f11 = this.maxSelectableWholeStep;
        float fCoerceIn = RangesKt.coerceIn(fromZoom, f10, f11);
        float fCoerceIn2 = RangesKt.coerceIn(toZoom, f10, f11);
        int iSVizei = sVizei(fCoerceIn);
        int iSVizei2 = sVizei(fCoerceIn2);
        if (iSVizei == iSVizei2) {
            return;
        }
        int i10 = iSVizei2 > iSVizei ? 1 : -1;
        while (true) {
            iSVizei += i10;
            if ((i10 <= 0 || iSVizei > iSVizei2) && (i10 >= 0 || iSVizei < iSVizei2)) {
                return;
            }
            float f12 = this.hardwareMinZoom + (iSVizei * 0.2f);
            if (Math.abs(f12 - MathKt.roundToInt(f12)) <= 0.051f) {
                hOK23P5();
            } else {
                rrOpSI();
            }
        }
    }

    public final float kOOHmYh(int stepsFromInnerBand) {
        int iFk0tr = fk0tr();
        return ((1.0f - ((RangesKt.coerceIn(stepsFromInnerBand, 1, iFk0tr) - 1) / RangesKt.coerceAtLeast(iFk0tr - 1, 1))) * 0.72f) + 0.08f;
    }

    public final float m7KrVcu(float ratio) {
        float fRint = (float) Math.rint((ratio - this.hardwareMinZoom) / 0.2f);
        float f10 = this.hardwareMinZoom;
        return RangesKt.coerceIn((fRint * 0.2f) + f10, f10, this.maxSelectableWholeStep);
    }

    public final void mK94T(Canvas canvas) {
        Canvas canvas2;
        float fCenterX = this.pillRect.centerX();
        float height = getHeight() / 2.0f;
        float f10 = getResources().getDisplayMetrics().density * 40.0f;
        float f11 = this.hardwareMinZoom;
        float fRint = f11 + (((float) Math.rint((this.centerRatio - f11) / 0.2f)) * 0.2f);
        Pair pairQCP0O = qCP0O(this.centerRatio);
        int iCeil = (int) Math.ceil(((((Number) pairQCP0O.getFirst()).floatValue() - this.hardwareMinZoom) / 0.2f) - 1.0E-4f);
        int iFloor = (int) Math.floor(((((Number) pairQCP0O.getSecond()).floatValue() - this.hardwareMinZoom) / 0.2f) + 1.0E-4f);
        if (iCeil > iFloor) {
            return;
        }
        int i10 = iCeil;
        while (true) {
            float f12 = this.hardwareMinZoom + (i10 * 0.2f);
            if (f12 > fIz14cTt() + 2.0E-5f) {
                return;
            }
            if (zlPyDfl(f12)) {
                canvas2 = canvas;
                wtGiK9b(new AAnYcst(canvas2, fCenterX, height, f10, fRint), f12);
            } else {
                canvas2 = canvas;
            }
            if (i10 == iFloor) {
                return;
            }
            i10++;
            canvas = canvas2;
        }
    }

    public final void mTWLV() {
        float f10 = getResources().getDisplayMetrics().density;
        this.backgroundPaint.setColor(S104V.eszJ2B0a);
        this.strokePaint.setColor(S104V.aXYSYCVY);
        this.strokePaint.setStrokeWidth(0.6f * f10);
        this.trianglePaint.setColor(S104V.eLbhX59K);
        this.tickPaint.setStrokeWidth(f10 * 1.0f);
        this.majorLabelPaint.setTextSize(getMajorLabelTextSizePx());
    }

    public final boolean myMyVU(float markRatio) {
        int iRint = (int) Math.rint(markRatio);
        return 1 <= iRint && iRint <= this.maxSelectableWholeStep && Math.abs(markRatio - ((float) iRint)) <= 0.051f;
    }

    public final float n84TFkA9() {
        return (getHeight() / 2.0f) / Math.max(getPixelsPerZoomRatio(), 0.01f);
    }

    public final void nyeBEo(Canvas canvas) {
        float fWidth = this.pillRect.width() / 2.0f;
        canvas.drawRoundRect(this.pillRect, fWidth, fWidth, this.backgroundPaint);
        canvas.drawRoundRect(this.pillRect, fWidth, fWidth, this.strokePaint);
    }

    public final float oFBLnx7() {
        return Math.min(this.hardwareMaxZoom + d3penA(), this.maxSelectableWholeStep + d3penA());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        rJCQt16();
        jAM6dcNA();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        mTWLV();
        nyeBEo(canvas);
        if (this.pillContentClipConfigured) {
            canvas.save();
            canvas.clipPath(this.pillContentClipPath);
        }
        mK94T(canvas);
        canvas.drawPath(this.leftArrowPath, this.trianglePaint);
        canvas.drawPath(this.rightArrowPath, this.trianglePaint);
        if (this.pillContentClipConfigured) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        dhljW();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            return gOqrBax(event);
        }
        if (actionMasked == 1) {
            return jNLC3lHE(event);
        }
        if (actionMasked != 2) {
            return actionMasked != 3 ? super.onTouchEvent(event) : yiLiUsMh();
        }
        return bzHsCEa(event);
    }

    public final int oqgjooY(float highlightSnapRatio, float markRatio) {
        if (Math.abs(markRatio - highlightSnapRatio) <= 0.05f) {
            return 255;
        }
        return Constants.ACTION_REMOVE_NB_LAYOUT;
    }

    public final void oyaOvpOs(float minZoom, float maxZoom) {
        float fMax = Math.max(1.0f, minZoom);
        this.hardwareMinZoom = fMax;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(maxZoom, fMax);
        this.hardwareMaxZoom = fCoerceAtLeast;
        this.maxSelectableWholeStep = Math.min(5, RangesKt.coerceAtLeast((int) Math.floor(fCoerceAtLeast), 1));
        this.centerRatio = f4bPf() ? rtsRj(RangesKt.coerceIn(this.centerRatio, getHardwareMinZoom(), c1pvtY())) : RangesKt.coerceIn(this.centerRatio, this.hardwareMinZoom, this.hardwareMaxZoom);
        invalidate();
    }

    public final void pXVfQS() {
        this.pillContentClipPath.reset();
        this.pillContentClipConfigured = false;
        if (this.pillRect.width() <= 1.0f || this.pillRect.height() <= 1.0f) {
            return;
        }
        float fWidth = this.pillRect.width() / 2.0f;
        this.pillContentClipPath.addRoundRect(this.pillRect, fWidth, fWidth, Path.Direction.CW);
        this.pillContentClipConfigured = true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    public final void q1ORKN(float targetRatio, long durationMs, Function0 onRampFinished) {
        if (this.isFingerDown) {
            if (onRampFinished != null) {
                onRampFinished.invoke();
                return;
            }
            return;
        }
        rJCQt16();
        float fCoerceIn = RangesKt.coerceIn(targetRatio, this.hardwareMinZoom, this.hardwareMaxZoom);
        float f10 = this.centerRatio;
        if (Math.abs(fCoerceIn - f10) >= 0.008f) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, fCoerceIn);
            valueAnimatorOfFloat.setDuration(durationMs);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.paytm.android.pd.scanner.ui.QeEV5ji
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ScannerZoomCylinderDialView.uTIfLNK0(this.eszJ2B0a, valueAnimator);
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            valueAnimatorOfFloat.addListener(new LNd998w(fCoerceIn, onRampFinished));
            valueAnimatorOfFloat.start();
            this.idleZoomRampAnimator = valueAnimatorOfFloat;
            return;
        }
        this.centerRatio = fCoerceIn;
        invalidate();
        float fCn2fu = cn2fu(this.centerRatio);
        RFQ3AA8 rfq3aa8 = this.dialListener;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY(fCn2fu, false);
        }
        RFQ3AA8 rfq3aa9 = this.dialListener;
        if (rfq3aa9 != null) {
            rfq3aa9.eszJ2B0a(fCn2fu, false);
        }
        if (onRampFinished != null) {
            onRampFinished.invoke();
        }
    }

    public final Pair qCP0O(float center) {
        float fN84TFkA9 = n84TFkA9();
        return new Pair(Float.valueOf(Math.max(Math.min(this.hardwareMinZoom - d3penA(), this.hardwareMinZoom - z3luKc()), (center - fN84TFkA9) - 0.2f)), Float.valueOf(Math.min(fIz14cTt(), center + fN84TFkA9 + 0.2f)));
    }

    public final int qLLw0g(int i10, int i11) {
        return (i10 & 16777215) | (RangesKt.coerceIn(i11, 0, 255) << 24);
    }

    public final void rJCQt16() {
        ValueAnimator valueAnimator = this.idleZoomRampAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.idleZoomRampAnimator = null;
    }

    public final void rrOpSI() {
        akPTh9t();
    }

    public final float rtsRj(float candidate) {
        float fCoerceIn = RangesKt.coerceIn(candidate, getHardwareMinZoom(), c1pvtY());
        float f10 = this.maxSelectableWholeStep;
        float fD3penA = d3penA();
        float fMin = fCoerceIn > f10 + 2.0E-5f ? Math.min(fCoerceIn, f10 + fD3penA) : fCoerceIn;
        float f11 = this.hardwareMinZoom;
        return fCoerceIn < f11 - 2.0E-5f ? Math.max(fMin, f11 - fD3penA) : fMin;
    }

    public final float sMxPLer(float current, float deltaRatio) {
        float f10;
        float f11 = this.maxSelectableWholeStep;
        float f12 = this.hardwareMinZoom;
        if (current > f11) {
            f10 = current - f11;
        } else {
            f10 = current < f12 ? f12 - current : 0.0f;
        }
        if (f10 <= 0.0f) {
            return deltaRatio;
        }
        return ((current <= f11 || deltaRatio <= 0.0f) && (current >= f12 || deltaRatio >= 0.0f)) ? deltaRatio : deltaRatio * (1.0f - (RangesKt.coerceIn(f10 / d3penA(), 0.0f, 1.0f) * 0.7f));
    }

    public final int sVizei(float zoomRatio) {
        return (int) Math.floor(((zoomRatio - this.hardwareMinZoom) / 0.2f) + 1.0E-5f);
    }

    public final void setDialListener(RFQ3AA8 rfq3aa8) {
        this.dialListener = rfq3aa8;
    }

    public final boolean sgXstV(float markRatio) {
        if (markRatio < this.hardwareMinZoom - 1.0E-4f || markRatio > this.maxSelectableWholeStep + 0.01f || markRatio < 1.0f || myMyVU(markRatio)) {
            return false;
        }
        float f10 = (markRatio - this.hardwareMinZoom) / 0.2f;
        return f10 > 1.0E-4f && Math.abs(f10 - ((float) Math.rint((double) f10))) <= 0.051f;
    }

    public final boolean supclA(float x10, float y10) {
        if (!ydGaB1bU(x10, y10)) {
            return false;
        }
        float height = getHeight() / 2.0f;
        float fCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(this.centerRatio + ((height - y10) / getPixelsPerZoomRatio())), 1, this.maxSelectableWholeStep);
        if (Math.abs(y10 - (height - ((fCoerceIn - this.centerRatio) * getPixelsPerZoomRatio()))) > getPixelsPerZoomRatio() * 0.48f) {
            return false;
        }
        aNB31q(RangesKt.coerceIn(fCoerceIn, this.hardwareMinZoom, this.hardwareMaxZoom));
        return true;
    }

    public final void uYRSwDm(float target, final boolean fromUserGesture, boolean isFringeRebound) {
        jAM6dcNA();
        float f10 = this.centerRatio;
        boolean zMyMyVU = myMyVU(target);
        if (Math.abs(target - f10) < 0.008f) {
            this.centerRatio = target;
            invalidate();
            float fCn2fu = cn2fu(this.centerRatio);
            RFQ3AA8 rfq3aa8 = this.dialListener;
            if (rfq3aa8 != null) {
                rfq3aa8.aXYSYCVY(fCn2fu, fromUserGesture);
            }
            RFQ3AA8 rfq3aa9 = this.dialListener;
            if (rfq3aa9 != null) {
                rfq3aa9.eszJ2B0a(fCn2fu, fromUserGesture);
            }
            gA0EO(zMyMyVU);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, target);
        valueAnimatorOfFloat.setDuration(isFringeRebound ? 560L : 190L);
        valueAnimatorOfFloat.setInterpolator(isFringeRebound ? new ArqY6z(0.55f, 9.5f) : new DecelerateInterpolator());
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = f10;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.paytm.android.pd.scanner.ui.OTtpwH
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScannerZoomCylinderDialView.yxejkub(this.eszJ2B0a, floatRef, fromUserGesture, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addListener(new N1vNRFSd(floatRef, target, fromUserGesture, f10, zMyMyVU));
        valueAnimatorOfFloat.start();
        this.overscrollSettleAnimator = valueAnimatorOfFloat;
    }

    public final void wZvYQ() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(p555s5.MY3jR.eszJ2B0a.eszJ2B0a(this, p555s5.AAnYcst.IMPACT_HEAVY)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            if (Build.VERSION.SDK_INT >= 34) {
                performHapticFeedback(17);
            } else {
                performHapticFeedback(0);
            }
        }
    }

    public final void wtGiK9b(AAnYcst frame, float markRatio) {
        Canvas canvasEszJ2B0a = frame.eszJ2B0a();
        float fELbhX59K = frame.eLbhX59K();
        float fIvfTYNl = frame.ivfTYNl();
        float fZDWsfFRp = frame.zDWsfFRp();
        float fAXYSYCVY = frame.aXYSYCVY();
        float pixelsPerZoomRatio = (markRatio - this.centerRatio) * getPixelsPerZoomRatio();
        float f10 = fIvfTYNl - pixelsPerZoomRatio;
        if (f10 < (-fZDWsfFRp) || f10 > getHeight() + fZDWsfFRp) {
            return;
        }
        float fBsO5Vo = bsO5Vo(pixelsPerZoomRatio, getHeight());
        boolean zMyMyVU = myMyVU(markRatio);
        if (zMyMyVU) {
            int iRint = (int) Math.rint(markRatio);
            this.majorLabelPaint.setColor(qLLw0g(S104V.eLbhX59K, oqgjooY(fAXYSYCVY, markRatio)));
            this.majorLabelPaint.setTextSize(getMajorLabelTextSizePx() * ((fBsO5Vo * 0.28f) + 0.72f));
            canvasEszJ2B0a.drawText(iRint + "x", fELbhX59K, f10 + (this.majorLabelPaint.getTextSize() * 0.35f), this.majorLabelPaint);
            this.majorLabelPaint.setTextSize(getMajorLabelTextSizePx());
            return;
        }
        float fZ3luKc = this.maxSelectableWholeStep + z3luKc() + 0.01f;
        float f11 = this.hardwareMinZoom;
        boolean z10 = markRatio >= f11 - 1.0E-4f && markRatio <= fZ3luKc && markRatio >= 1.0f;
        boolean z11 = markRatio >= (f11 - z3luKc()) - 2.0E-5f && markRatio < this.hardwareMinZoom - 2.0E-5f;
        if (zMyMyVU) {
            return;
        }
        if (z10 || z11) {
            int iOqgjooY = oqgjooY(fAXYSYCVY, markRatio);
            Float fEgsKh = egsKh(markRatio);
            if (fEgsKh != null) {
                iOqgjooY = RangesKt.coerceIn((int) (iOqgjooY * fEgsKh.floatValue()), 0, 255);
            }
            eTQUrp(canvasEszJ2B0a, fELbhX59K, f10, getTickMinorPx() * ((fBsO5Vo * 0.15f) + 0.85f), qLLw0g(S104V.eLbhX59K, iOqgjooY));
        }
    }

    public final boolean ydGaB1bU(float x10, float y10) {
        RectF rectF = this.pillRect;
        return x10 >= rectF.left && x10 <= rectF.right && y10 >= rectF.top && y10 <= rectF.bottom;
    }

    public final boolean yiLiUsMh() {
        this.isFingerDown = false;
        getParent().requestDisallowInterceptTouchEvent(false);
        baBvqf();
        return true;
    }

    public final float z3luKc() {
        return fk0tr() * 0.2f;
    }

    public final boolean zlPyDfl(float markRatio) {
        if (!myMyVU(markRatio) && markRatio >= this.hardwareMinZoom - 2.0E-5f && markRatio <= this.maxSelectableWholeStep + 2.0E-5f) {
            return sgXstV(markRatio);
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScannerZoomCylinderDialView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public /* synthetic */ ScannerZoomCylinderDialView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScannerZoomCylinderDialView(Context ctx, AttributeSet attributeSet, int i10) {
        super(ctx, attributeSet, i10);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.touchSlopPx = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setClickable(true);
        setContentDescription(getContext().getString(p760z3.VI3TfJlk.pd_a11y_zoom_dial));
        this.maxSelectableWholeStep = 5;
        this.hardwareMinZoom = 1.0f;
        this.hardwareMaxZoom = 5.0f;
        this.centerRatio = 1.0f;
        this.pillRect = new RectF();
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        this.strokePaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style2);
        paint3.setStrokeCap(Paint.Cap.BUTT);
        this.tickPaint = paint3;
        Paint paint4 = new Paint(129);
        paint4.setTypeface(Typeface.DEFAULT_BOLD);
        paint4.setTextAlign(Paint.Align.CENTER);
        this.majorLabelPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        this.trianglePaint = paint5;
        this.leftArrowPath = new Path();
        this.rightArrowPath = new Path();
        this.pillContentClipPath = new Path();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Animator.AnimatorListener {
        public final /* synthetic */ float aXYSYCVY;
        public final /* synthetic */ Function0 eLbhX59K;

        public LNd998w(float f10, Function0 function0) {
            this.aXYSYCVY = f10;
            this.eLbhX59K = function0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ScannerZoomCylinderDialView.this.idleZoomRampAnimator = null;
            ScannerZoomCylinderDialView.this.centerRatio = this.aXYSYCVY;
            ScannerZoomCylinderDialView.this.invalidate();
            ScannerZoomCylinderDialView scannerZoomCylinderDialView = ScannerZoomCylinderDialView.this;
            float fCn2fu = scannerZoomCylinderDialView.cn2fu(scannerZoomCylinderDialView.getCenterRatio());
            RFQ3AA8 dialListener = ScannerZoomCylinderDialView.this.getDialListener();
            if (dialListener != null) {
                dialListener.aXYSYCVY(fCn2fu, false);
            }
            RFQ3AA8 dialListener2 = ScannerZoomCylinderDialView.this.getDialListener();
            if (dialListener2 != null) {
                dialListener2.eszJ2B0a(fCn2fu, false);
            }
            if (Math.abs(fCn2fu - MathKt.roundToInt(fCn2fu)) <= 0.051f) {
                ScannerZoomCylinderDialView.this.hOK23P5();
            }
            Function0 function0 = this.eLbhX59K;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Animator.AnimatorListener {
        public final /* synthetic */ Ref.FloatRef aXYSYCVY;
        public final /* synthetic */ float eLbhX59K;
        public final /* synthetic */ float ivfTYNl;
        public final /* synthetic */ boolean osx7Pl0E;
        public final /* synthetic */ boolean zDWsfFRp;

        public N1vNRFSd(Ref.FloatRef floatRef, float f10, boolean z10, float f11, boolean z11) {
            this.aXYSYCVY = floatRef;
            this.eLbhX59K = f10;
            this.zDWsfFRp = z10;
            this.ivfTYNl = f11;
            this.osx7Pl0E = z11;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ScannerZoomCylinderDialView.this.overscrollSettleAnimator = null;
            ScannerZoomCylinderDialView.this.jdF33N(this.aXYSYCVY.element, this.eLbhX59K);
            ScannerZoomCylinderDialView.this.centerRatio = this.eLbhX59K;
            ScannerZoomCylinderDialView.this.invalidate();
            ScannerZoomCylinderDialView scannerZoomCylinderDialView = ScannerZoomCylinderDialView.this;
            float fCn2fu = scannerZoomCylinderDialView.cn2fu(scannerZoomCylinderDialView.getCenterRatio());
            RFQ3AA8 dialListener = ScannerZoomCylinderDialView.this.getDialListener();
            if (dialListener != null) {
                dialListener.aXYSYCVY(fCn2fu, this.zDWsfFRp);
            }
            RFQ3AA8 dialListener2 = ScannerZoomCylinderDialView.this.getDialListener();
            if (dialListener2 != null) {
                dialListener2.eszJ2B0a(fCn2fu, this.zDWsfFRp);
            }
            if (ScannerZoomCylinderDialView.this.sVizei(this.ivfTYNl) == ScannerZoomCylinderDialView.this.sVizei(this.eLbhX59K)) {
                ScannerZoomCylinderDialView.this.gA0EO(this.osx7Pl0E);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
