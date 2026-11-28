package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.O5Z56VT6;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.input.pointer.UjGBKKw;
import androidx.compose.ui.layout.AL02fFI;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.Jg4Z0Io9;
import androidx.compose.ui.layout.NUIvmoc;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.node.EY5bX;
import androidx.compose.ui.node.PNhZ1c;
import androidx.compose.ui.node.ROakya;
import androidx.compose.ui.node.VaiTyLF;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.FtzTzIH2;
import androidx.compose.ui.platform.JmDWKvbs;
import androidx.compose.ui.semantics.XR9Xco;
import androidx.core.view.AfGFIA;
import androidx.core.view.Qq2TyU2J;
import androidx.lifecycle.RkdvoZ;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u0000 Õ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Ö\u0001B9\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010 J\u001f\u0010%\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0014¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u001e¢\u0006\u0004\b'\u0010 J7\u0010.\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tH\u0014¢\u0006\u0004\b.\u0010/J\u0011\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u001e2\u0006\u00103\u001a\u00020(H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001eH\u0014¢\u0006\u0004\b6\u0010 J\u000f\u00107\u001a\u00020\u001eH\u0014¢\u0006\u0004\b7\u0010 J%\u0010=\u001a\u0004\u0018\u00010<2\b\u00109\u001a\u0004\u0018\u0001082\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010A\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\rH\u0016¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u001e¢\u0006\u0004\bC\u0010 J\u0017\u0010E\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020\tH\u0014¢\u0006\u0004\bE\u0010FJ\u0019\u0010I\u001a\u00020(2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020(H\u0016¢\u0006\u0004\bK\u0010LJ/\u0010O\u001a\u00020(2\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\r2\u0006\u0010M\u001a\u00020\t2\u0006\u0010N\u001a\u00020\tH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\tH\u0016¢\u0006\u0004\bQ\u0010RJ/\u0010S\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\r2\u0006\u0010M\u001a\u00020\t2\u0006\u0010N\u001a\u00020\tH\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020\r2\u0006\u0010N\u001a\u00020\tH\u0016¢\u0006\u0004\bU\u0010VJG\u0010\\\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020\r2\u0006\u0010W\u001a\u00020\t2\u0006\u0010X\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\t2\u0006\u0010Z\u001a\u00020\t2\u0006\u0010N\u001a\u00020\t2\u0006\u0010[\u001a\u000208H\u0016¢\u0006\u0004\b\\\u0010]J?\u0010\\\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020\r2\u0006\u0010W\u001a\u00020\t2\u0006\u0010X\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\t2\u0006\u0010Z\u001a\u00020\t2\u0006\u0010N\u001a\u00020\tH\u0016¢\u0006\u0004\b\\\u0010^J7\u0010a\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020\r2\u0006\u0010_\u001a\u00020\t2\u0006\u0010`\u001a\u00020\t2\u0006\u0010[\u001a\u0002082\u0006\u0010N\u001a\u00020\tH\u0016¢\u0006\u0004\ba\u0010bJ/\u0010f\u001a\u00020(2\u0006\u0010@\u001a\u00020\r2\u0006\u0010d\u001a\u00020c2\u0006\u0010e\u001a\u00020c2\u0006\u0010[\u001a\u00020(H\u0016¢\u0006\u0004\bf\u0010gJ'\u0010h\u001a\u00020(2\u0006\u0010@\u001a\u00020\r2\u0006\u0010d\u001a\u00020c2\u0006\u0010e\u001a\u00020cH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020(H\u0016¢\u0006\u0004\bj\u0010LR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR6\u0010|\u001a\b\u0012\u0004\u0012\u00020\u001e0t2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001e0t8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u0016\u0010\u007f\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R;\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0t2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0t8\u0006@DX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010w\u001a\u0005\b\u0082\u0001\u0010y\"\u0005\b\u0083\u0001\u0010{R;\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0t2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0t8\u0006@DX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010w\u001a\u0005\b\u0086\u0001\u0010y\"\u0005\b\u0087\u0001\u0010{R3\u0010\u0090\u0001\u001a\u00030\u0089\u00012\u0007\u0010u\u001a\u00030\u0089\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R9\u0010\u0098\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0089\u0001\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0091\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R3\u0010 \u0001\u001a\u00030\u0099\u00012\u0007\u0010u\u001a\u00030\u0099\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R9\u0010¤\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0099\u0001\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0091\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010\u0093\u0001\u001a\u0006\b¢\u0001\u0010\u0095\u0001\"\u0006\b£\u0001\u0010\u0097\u0001R7\u0010¬\u0001\u001a\u0005\u0018\u00010¥\u00012\t\u0010u\u001a\u0005\u0018\u00010¥\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R7\u0010´\u0001\u001a\u0005\u0018\u00010\u00ad\u00012\t\u0010u\u001a\u0005\u0018\u00010\u00ad\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R\u001c\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bµ\u0001\u0010wR\u001c\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b·\u0001\u0010wR8\u0010¼\u0001\u001a\u0011\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0091\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010\u0093\u0001\u001a\u0006\bº\u0001\u0010\u0095\u0001\"\u0006\b»\u0001\u0010\u0097\u0001R\u0016\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010À\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¿\u0001\u0010lR\u0018\u0010Â\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÁ\u0001\u0010lR\u0018\u0010Æ\u0001\u001a\u00030Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0018\u0010È\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÇ\u0001\u0010~R\u001d\u0010Î\u0001\u001a\u00030É\u00018\u0006¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R\u0018\u0010Ò\u0001\u001a\u00030Ï\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R\u0016\u0010Ô\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010L¨\u0006×\u0001"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroid/view/ViewGroup;", "Landroidx/core/view/Qq2TyU2J;", "Landroidx/compose/runtime/Bv3FS;", "Landroidx/compose/ui/node/VaiTyLF;", "Landroid/content/Context;", "context", "Landroidx/compose/runtime/O5Z56VT6;", "parentContext", "", "compositeKeyHash", "Landroidx/compose/ui/input/nestedscroll/AAnYcst;", "dispatcher", "Landroid/view/View;", SFConstants.VIEW, "Landroidx/compose/ui/node/PNhZ1c;", "owner", "<init>", "(Landroid/content/Context;Landroidx/compose/runtime/O5Z56VT6;ILandroidx/compose/ui/input/nestedscroll/AAnYcst;Landroid/view/View;Landroidx/compose/ui/node/PNhZ1c;)V", "min", "max", "preferred", "yxejkub", "(III)I", "Landroidx/compose/ui/viewinterop/InteropView;", "getInteropView", "()Landroid/view/View;", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "", "qLLw0g", "()V", "ivfTYNl", "eszJ2B0a", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "mTWLV", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "disallowIntercept", "requestDisallowInterceptTouchEvent", "(Z)V", "onAttachedToWindow", "onDetachedFromWindow", "", "location", "Landroid/graphics/Rect;", "dirty", "Landroid/view/ViewParent;", "invalidateChildInParent", "([ILandroid/graphics/Rect;)Landroid/view/ViewParent;", "child", "target", "onDescendantInvalidated", "(Landroid/view/View;Landroid/view/View;)V", "uTIfLNK0", "visibility", "onWindowVisibilityChanged", "(I)V", "Landroid/graphics/Region;", "region", "gatherTransparentRegion", "(Landroid/graphics/Region;)Z", "shouldDelayChildPressedState", "()Z", "axes", "type", "onStartNestedScroll", "(Landroid/view/View;Landroid/view/View;II)Z", "getNestedScrollAxes", "()I", "onNestedScrollAccepted", "(Landroid/view/View;Landroid/view/View;II)V", "onStopNestedScroll", "(Landroid/view/View;I)V", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "consumed", "onNestedScroll", "(Landroid/view/View;IIIII[I)V", "(Landroid/view/View;IIIII)V", "dx", "dy", "onNestedPreScroll", "(Landroid/view/View;II[II)V", "", "velocityX", "velocityY", "onNestedFling", "(Landroid/view/View;FFZ)Z", "onNestedPreFling", "(Landroid/view/View;FF)Z", "isNestedScrollingEnabled", "njNibPNp", "I", "vo5p9AUA", "Landroidx/compose/ui/input/nestedscroll/AAnYcst;", "gmzPK", "Landroid/view/View;", "getView", "zYD7SXW6", "Landroidx/compose/ui/node/PNhZ1c;", "Lkotlin/Function0;", "value", "xINpNt2d", "Lkotlin/jvm/functions/Function0;", "getUpdate", "()Lkotlin/jvm/functions/Function0;", "setUpdate", "(Lkotlin/jvm/functions/Function0;)V", p497q7.SFMiYa.PARAM_TYPE_UPDATE, "fdmP9GD", "Z", "hasUpdateBlock", "<set-?>", "vskcqLTQ", "getReset", "setReset", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "pz7TsV", "getRelease", "setRelease", "release", "Landroidx/compose/ui/JQAVH;", "dNE3s", "Landroidx/compose/ui/JQAVH;", "getModifier", "()Landroidx/compose/ui/JQAVH;", "setModifier", "(Landroidx/compose/ui/JQAVH;)V", "modifier", "Lkotlin/Function1;", "i2VlO", "Lkotlin/jvm/functions/Function1;", "getOnModifierChanged$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnModifierChanged$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "onModifierChanged", "Lfxz8mb/LNd998w;", "zigsCJW", "Lfxz8mb/LNd998w;", "getDensity", "()Lfxz8mb/LNd998w;", "setDensity", "(Lfxz8mb/LNd998w;)V", "density", "ca3iT", "getOnDensityChanged$ui_release", "setOnDensityChanged$ui_release", "onDensityChanged", "Landroidx/lifecycle/RkdvoZ;", "bBHqyf", "Landroidx/lifecycle/RkdvoZ;", "getLifecycleOwner", "()Landroidx/lifecycle/RkdvoZ;", "setLifecycleOwner", "(Landroidx/lifecycle/RkdvoZ;)V", "lifecycleOwner", "Lsw8h7mi/JQAVH;", "xnFvJEz", "Lsw8h7mi/JQAVH;", "getSavedStateRegistryOwner", "()Lsw8h7mi/JQAVH;", "setSavedStateRegistryOwner", "(Lsw8h7mi/JQAVH;)V", "savedStateRegistryOwner", "cOkM2", "runUpdate", "sRtu3PUY", "runInvalidate", "ytgMq", "getOnRequestDisallowInterceptTouchEvent$ui_release", "setOnRequestDisallowInterceptTouchEvent$ui_release", "onRequestDisallowInterceptTouchEvent", "lw3QOa", "[I", "qLTwSRg", "lastWidthMeasureSpec", "kEFka3", "lastHeightMeasureSpec", "Landroidx/core/view/AfGFIA;", "nhkrxQ", "Landroidx/core/view/AfGFIA;", "nestedScrollingParentHelper", "gzG2nSGx", "isDrawing", "Landroidx/compose/ui/node/EY5bX;", "aunfN", "Landroidx/compose/ui/node/EY5bX;", "getLayoutNode", "()Landroidx/compose/ui/node/EY5bX;", "layoutNode", "Landroidx/compose/ui/node/ROakya;", "getSnapshotObserver", "()Landroidx/compose/ui/node/ROakya;", "snapshotObserver", "cn2fu", "isValidOwnerScope", "lxTJQA", "AAnYcst", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AndroidViewHolder extends ViewGroup implements Qq2TyU2J, androidx.compose.runtime.Bv3FS, VaiTyLF {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final EY5bX layoutNode;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public RkdvoZ lifecycleOwner;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Function0 runUpdate;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Function1 onDensityChanged;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public androidx.compose.ui.JQAVH modifier;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean hasUpdateBlock;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final View view;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean isDrawing;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Function1 onModifierChanged;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public int lastHeightMeasureSpec;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final int[] location;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final AfGFIA nestedScrollingParentHelper;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int compositeKeyHash;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Function0 release;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public int lastWidthMeasureSpec;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Function0 runInvalidate;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final androidx.compose.ui.input.nestedscroll.AAnYcst dispatcher;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Function0 reset;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Function0 update;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public sw8h7mi.JQAVH savedStateRegistryOwner;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public Function1 onRequestDisallowInterceptTouchEvent;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final PNhZ1c owner;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public fxz8mb.LNd998w density;
    public static final int c7YX1WU9 = 8;
    public static final Function1 unpHX = MY3jR.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ long $toBeConsumed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(long j10, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$toBeConsumed = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidViewHolder.this.new Bv3FS(this.$toBeConsumed, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst = AndroidViewHolder.this.dispatcher;
                long j10 = this.$toBeConsumed;
                this.label = 1;
                if (aAnYcst.eLbhX59K(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        public static final GU39Hcg INSTANCE = new GU39Hcg();

        public GU39Hcg() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(XR9Xco xR9Xco) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function0 {
        public static final Gyx10a INSTANCE = new Gyx10a();

        public Gyx10a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m273invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m273invoke() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        final /* synthetic */ EY5bX $layoutNode;
        final /* synthetic */ AndroidViewHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(EY5bX eY5bX, AndroidViewHolder androidViewHolder) {
            super(1);
            this.$layoutNode = eY5bX;
            this.this$0 = androidViewHolder;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            EY5bX eY5bX = this.$layoutNode;
            AndroidViewHolder androidViewHolder2 = this.this$0;
            Wg91SLQ wg91SLQZDWsfFRp = xbU7b.oG3PNj().zDWsfFRp();
            if (androidViewHolder.getView().getVisibility() != 8) {
                androidViewHolder.isDrawing = true;
                PNhZ1c pNhZ1cIQPti = eY5bX.iQPti();
                AndroidComposeView androidComposeView = pNhZ1cIQPti instanceof AndroidComposeView ? (AndroidComposeView) pNhZ1cIQPti : null;
                if (androidComposeView != null) {
                    androidComposeView.cn2fu(androidViewHolder2, androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(wg91SLQZDWsfFRp));
                }
                androidViewHolder.isDrawing = false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function1 {
        final /* synthetic */ EY5bX $layoutNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(EY5bX eY5bX) {
            super(1);
            this.$layoutNode = eY5bX;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Jg4Z0Io9) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Jg4Z0Io9 jg4Z0Io9) {
            androidx.compose.ui.viewinterop.RFQ3AA8.osx7Pl0E(AndroidViewHolder.this, this.$layoutNode);
            AndroidViewHolder.this.owner.zDWsfFRp(AndroidViewHolder.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ EY5bX $layoutNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(EY5bX eY5bX) {
            super(1);
            this.$layoutNode = eY5bX;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((fxz8mb.LNd998w) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(fxz8mb.LNd998w lNd998w) {
            this.$layoutNode.aXYSYCVY(lNd998w);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $consumed;
        final /* synthetic */ long $viewVelocity;
        int label;
        final /* synthetic */ AndroidViewHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(boolean z10, AndroidViewHolder androidViewHolder, long j10, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$consumed = z10;
            this.this$0 = androidViewHolder;
            this.$viewVelocity = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Lx1jI(this.$consumed, this.this$0, this.$viewVelocity, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
        
            if (r4.eszJ2B0a(r5, r7, r10) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        
            if (r1.eszJ2B0a(r2, r4, r10) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L58
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
                r6 = r10
                goto L58
            L1f:
                kotlin.ResultKt.throwOnFailure(r11)
                boolean r11 = r10.$consumed
                if (r11 != 0) goto L3f
                androidx.compose.ui.viewinterop.AndroidViewHolder r11 = r10.this$0
                androidx.compose.ui.input.nestedscroll.AAnYcst r4 = androidx.compose.ui.viewinterop.AndroidViewHolder.eLbhX59K(r11)
                fxz8mb.LksRT6$MY3jR r11 = fxz8mb.LksRT6.aXYSYCVY
                long r5 = r11.eszJ2B0a()
                long r7 = r10.$viewVelocity
                r10.label = r3
                r9 = r10
                java.lang.Object r11 = r4.eszJ2B0a(r5, r7, r9)
                r6 = r9
                if (r11 != r0) goto L58
                goto L57
            L3f:
                r6 = r10
                androidx.compose.ui.viewinterop.AndroidViewHolder r11 = r6.this$0
                androidx.compose.ui.input.nestedscroll.AAnYcst r1 = androidx.compose.ui.viewinterop.AndroidViewHolder.eLbhX59K(r11)
                r11 = r2
                long r2 = r6.$viewVelocity
                fxz8mb.LksRT6$MY3jR r4 = fxz8mb.LksRT6.aXYSYCVY
                long r4 = r4.eszJ2B0a()
                r6.label = r11
                java.lang.Object r11 = r1.eszJ2B0a(r2, r4, r6)
                if (r11 != r0) goto L58
            L57:
                return r0
            L58:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.viewinterop.AndroidViewHolder.Lx1jI.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AndroidViewHolder) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(AndroidViewHolder androidViewHolder) {
            Handler handler = androidViewHolder.getHandler();
            final Function0 function0 = androidViewHolder.runUpdate;
            handler.post(new Runnable() { // from class: androidx.compose.ui.viewinterop.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ EY5bX $layoutNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(EY5bX eY5bX) {
            super(1);
            this.$layoutNode = eY5bX;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((PNhZ1c) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(PNhZ1c pNhZ1c) {
            AndroidComposeView androidComposeView = pNhZ1c instanceof AndroidComposeView ? (AndroidComposeView) pNhZ1c : null;
            if (androidComposeView != null) {
                androidComposeView.oqgjooY(AndroidViewHolder.this, this.$layoutNode);
            }
            ViewParent parent = AndroidViewHolder.this.getView().getParent();
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            if (parent != androidViewHolder) {
                androidViewHolder.addView(androidViewHolder.getView());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.JQAVH $coreModifier;
        final /* synthetic */ EY5bX $layoutNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(EY5bX eY5bX, androidx.compose.ui.JQAVH jqavh) {
            super(1);
            this.$layoutNode = eY5bX;
            this.$coreModifier = jqavh;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.JQAVH) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.JQAVH jqavh) {
            this.$layoutNode.oZ7qYn(jqavh.ivfTYNl(this.$coreModifier));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function0 {
        public static final SFMiYa INSTANCE = new SFMiYa();

        public SFMiYa() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m274invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m274invoke() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function0 {
        public U080F() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m275invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m275invoke() {
            AndroidViewHolder.this.getLayoutNode().oG3PNj();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function0 {
        public VI3TfJlk() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m276invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m276invoke() {
            if (AndroidViewHolder.this.hasUpdateBlock && AndroidViewHolder.this.isAttachedToWindow()) {
                ViewParent parent = AndroidViewHolder.this.getView().getParent();
                AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
                if (parent == androidViewHolder) {
                    androidViewHolder.getSnapshotObserver().rjljd6i(AndroidViewHolder.this, AndroidViewHolder.unpHX, AndroidViewHolder.this.getUpdate());
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function0 {
        public static final VVpVRy INSTANCE = new VVpVRy();

        public VVpVRy() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m277invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m277invoke() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements UvR31Td {
        public final /* synthetic */ EY5bX aXYSYCVY;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ EY5bX $layoutNode;
            final /* synthetic */ AndroidViewHolder $this_run;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(AndroidViewHolder androidViewHolder, EY5bX eY5bX) {
                super(1);
                this.$this_run = androidViewHolder;
                this.$layoutNode = eY5bX;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(CuakH3s9.MY3jR mY3jR) {
                androidx.compose.ui.viewinterop.RFQ3AA8.osx7Pl0E(this.$this_run, this.$layoutNode);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(CuakH3s9.MY3jR mY3jR) {
            }
        }

        public W7Cnq5(EY5bX eY5bX) {
            this.aXYSYCVY = eY5bX;
        }

        public final int aXYSYCVY(int i10) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            AndroidViewHolder androidViewHolder2 = AndroidViewHolder.this;
            ViewGroup.LayoutParams layoutParams = androidViewHolder2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            androidViewHolder.measure(iMakeMeasureSpec, androidViewHolder2.yxejkub(0, i10, layoutParams.height));
            return AndroidViewHolder.this.getMeasuredWidth();
        }

        public final int eszJ2B0a(int i10) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            androidViewHolder.measure(androidViewHolder.yxejkub(0, i10, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return AndroidViewHolder.this.getMeasuredHeight();
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public int maxIntrinsicHeight(NUIvmoc nUIvmoc, List list, int i10) {
            return eszJ2B0a(i10);
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public int maxIntrinsicWidth(NUIvmoc nUIvmoc, List list, int i10) {
            return aXYSYCVY(i10);
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
            if (AndroidViewHolder.this.getChildCount() == 0) {
                return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.uTIfLNK0(j10), null, MY3jR.INSTANCE, 4, null);
            }
            if (fxz8mb.AAnYcst.uYRSwDm(j10) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumWidth(fxz8mb.AAnYcst.uYRSwDm(j10));
            }
            if (fxz8mb.AAnYcst.uTIfLNK0(j10) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumHeight(fxz8mb.AAnYcst.uTIfLNK0(j10));
            }
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            int iUYRSwDm = fxz8mb.AAnYcst.uYRSwDm(j10);
            int iQ1ORKN = fxz8mb.AAnYcst.q1ORKN(j10);
            ViewGroup.LayoutParams layoutParams = AndroidViewHolder.this.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            int iYxejkub = androidViewHolder.yxejkub(iUYRSwDm, iQ1ORKN, layoutParams.width);
            AndroidViewHolder androidViewHolder2 = AndroidViewHolder.this;
            int iUTIfLNK0 = fxz8mb.AAnYcst.uTIfLNK0(j10);
            int iQLLw0g = fxz8mb.AAnYcst.qLLw0g(j10);
            ViewGroup.LayoutParams layoutParams2 = AndroidViewHolder.this.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2);
            androidViewHolder.measure(iYxejkub, androidViewHolder2.yxejkub(iUTIfLNK0, iQLLw0g, layoutParams2.height));
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, AndroidViewHolder.this.getMeasuredWidth(), AndroidViewHolder.this.getMeasuredHeight(), null, new AAnYcst(AndroidViewHolder.this, this.aXYSYCVY), 4, null);
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public int minIntrinsicHeight(NUIvmoc nUIvmoc, List list, int i10) {
            return eszJ2B0a(i10);
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public int minIntrinsicWidth(NUIvmoc nUIvmoc, List list, int i10) {
            return aXYSYCVY(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((PNhZ1c) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(PNhZ1c pNhZ1c) {
            AndroidComposeView androidComposeView = pNhZ1c instanceof AndroidComposeView ? (AndroidComposeView) pNhZ1c : null;
            if (androidComposeView != null) {
                androidComposeView.o2Yc6s8(AndroidViewHolder.this);
            }
            AndroidViewHolder.this.removeAllViewsInLayout();
        }
    }

    public AndroidViewHolder(Context context, O5Z56VT6 o5z56vt6, int i10, androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst, View view, PNhZ1c pNhZ1c) {
        super(context);
        this.compositeKeyHash = i10;
        this.dispatcher = aAnYcst;
        this.view = view;
        this.owner = pNhZ1c;
        if (o5z56vt6 != null) {
            JmDWKvbs.rjljd6i(this, o5z56vt6);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.update = Gyx10a.INSTANCE;
        this.reset = SFMiYa.INSTANCE;
        this.release = VVpVRy.INSTANCE;
        androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
        this.modifier = mY3jR;
        this.density = fxz8mb.XbU7b.aXYSYCVY(1.0f, 0.0f, 2, null);
        this.runUpdate = new VI3TfJlk();
        this.runInvalidate = new U080F();
        this.location = new int[2];
        this.lastWidthMeasureSpec = Integer.MIN_VALUE;
        this.lastHeightMeasureSpec = Integer.MIN_VALUE;
        this.nestedScrollingParentHelper = new AfGFIA(this);
        EY5bX eY5bX = new EY5bX(false, 0, 3, null);
        eY5bX.vBYu1(this);
        androidx.compose.ui.JQAVH jqavhEszJ2B0a = AL02fFI.eszJ2B0a(androidx.compose.ui.draw.Lx1jI.aXYSYCVY(UjGBKKw.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(androidx.compose.ui.input.nestedscroll.RFQ3AA8.eszJ2B0a(mY3jR, androidx.compose.ui.viewinterop.RFQ3AA8.eszJ2B0a, aAnYcst), true, GU39Hcg.INSTANCE), this), new HicDZW(eY5bX, this)), new JQAVH(eY5bX));
        eY5bX.zDWsfFRp(i10);
        eY5bX.oZ7qYn(this.modifier.ivfTYNl(jqavhEszJ2B0a));
        this.onModifierChanged = new RFQ3AA8(eY5bX, jqavhEszJ2B0a);
        eY5bX.aXYSYCVY(this.density);
        this.onDensityChanged = new LNd998w(eY5bX);
        eY5bX.mdZSo(new N1vNRFSd(eY5bX));
        eY5bX.pRC4y(new XbU7b());
        eY5bX.dUI84(new W7Cnq5(eY5bX));
        this.layoutNode = eY5bX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ROakya getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            hery3p.MY3jR.aXYSYCVY("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.owner.getSnapshotObserver();
    }

    public static final void uYRSwDm(Function0 function0) {
        function0.invoke();
    }

    @Override // androidx.compose.ui.node.VaiTyLF
    public boolean cn2fu() {
        return isAttachedToWindow();
    }

    @Override // androidx.compose.runtime.Bv3FS
    public void eszJ2B0a() {
        this.release.invoke();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        getLocationInWindow(this.location);
        int[] iArr = this.location;
        int i10 = iArr[0];
        region.op(i10, iArr[1], i10 + getWidth(), this.location[1] + getHeight(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final fxz8mb.LNd998w getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: getInteropView, reason: from getter */
    public final View getView() {
        return this.view;
    }

    public final EY5bX getLayoutNode() {
        return this.layoutNode;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final RkdvoZ getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final androidx.compose.ui.JQAVH getModifier() {
        return this.modifier;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.nestedScrollingParentHelper.eszJ2B0a();
    }

    public final Function1<fxz8mb.LNd998w, Unit> getOnDensityChanged$ui_release() {
        return this.onDensityChanged;
    }

    public final Function1<androidx.compose.ui.JQAVH, Unit> getOnModifierChanged$ui_release() {
        return this.onModifierChanged;
    }

    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.onRequestDisallowInterceptTouchEvent;
    }

    public final Function0<Unit> getRelease() {
        return this.release;
    }

    public final Function0<Unit> getReset() {
        return this.reset;
    }

    public final sw8h7mi.JQAVH getSavedStateRegistryOwner() {
        return this.savedStateRegistryOwner;
    }

    public final Function0<Unit> getUpdate() {
        return this.update;
    }

    public final View getView() {
        return this.view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] location, Rect dirty) {
        super.invalidateChildInParent(location, dirty);
        uTIfLNK0();
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.view.isNestedScrollingEnabled();
    }

    @Override // androidx.compose.runtime.Bv3FS
    public void ivfTYNl() {
        this.reset.invoke();
        removeAllViewsInLayout();
    }

    public final void mTWLV() {
        int i10;
        int i11 = this.lastWidthMeasureSpec;
        if (i11 == Integer.MIN_VALUE || (i10 = this.lastHeightMeasureSpec) == Integer.MIN_VALUE) {
            return;
        }
        measure(i11, i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.runUpdate.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View child, View target) {
        super.onDescendantInvalidated(child, target);
        uTIfLNK0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().eszJ2B0a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
        this.view.layout(0, 0, r10 - l10, b10 - t10);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
            return;
        }
        if (this.view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        this.view.measure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(this.view.getMeasuredWidth(), this.view.getMeasuredHeight());
        this.lastWidthMeasureSpec = widthMeasureSpec;
        this.lastHeightMeasureSpec = heightMeasureSpec;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float velocityX, float velocityY, boolean consumed) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.dispatcher.ivfTYNl(), null, null, new Lx1jI(consumed, this, fxz8mb.RkdvoZ.eszJ2B0a(androidx.compose.ui.viewinterop.RFQ3AA8.oZ7qYn(velocityX), androidx.compose.ui.viewinterop.RFQ3AA8.oZ7qYn(velocityY)), null), 3, null);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float velocityX, float velocityY) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.dispatcher.ivfTYNl(), null, null, new Bv3FS(fxz8mb.RkdvoZ.eszJ2B0a(androidx.compose.ui.viewinterop.RFQ3AA8.oZ7qYn(velocityX), androidx.compose.ui.viewinterop.RFQ3AA8.oZ7qYn(velocityY)), null), 3, null);
        return false;
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedPreScroll(View target, int dx, int dy, int[] consumed, int type) {
        if (isNestedScrollingEnabled()) {
            long jZDWsfFRp = this.dispatcher.zDWsfFRp(fu36n3.GU39Hcg.eszJ2B0a(androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dx), androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dy)), androidx.compose.ui.viewinterop.RFQ3AA8.rjljd6i(type));
            consumed[0] = FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uTIfLNK0(jZDWsfFRp));
            consumed[1] = FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uYRSwDm(jZDWsfFRp));
        }
    }

    @Override // androidx.core.view.Qq2TyU2J
    public void onNestedScroll(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, int[] consumed) {
        if (isNestedScrollingEnabled()) {
            long jAXYSYCVY = this.dispatcher.aXYSYCVY(fu36n3.GU39Hcg.eszJ2B0a(androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dxConsumed), androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dyConsumed)), fu36n3.GU39Hcg.eszJ2B0a(androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dxUnconsumed), androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dyUnconsumed)), androidx.compose.ui.viewinterop.RFQ3AA8.rjljd6i(type));
            consumed[0] = FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uTIfLNK0(jAXYSYCVY));
            consumed[1] = FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uYRSwDm(jAXYSYCVY));
        }
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScrollAccepted(View child, View target, int axes, int type) {
        this.nestedScrollingParentHelper.eLbhX59K(child, target, axes, type);
    }

    @Override // androidx.core.view.EY5bX
    public boolean onStartNestedScroll(View child, View target, int axes, int type) {
        return ((axes & 2) == 0 && (axes & 1) == 0) ? false : true;
    }

    @Override // androidx.core.view.EY5bX
    public void onStopNestedScroll(View target, int type) {
        this.nestedScrollingParentHelper.ivfTYNl(target, type);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
    }

    @Override // androidx.compose.runtime.Bv3FS
    public void qLLw0g() {
        if (this.view.getParent() != this) {
            addView(this.view);
        } else {
            this.reset.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        Function1 function1 = this.onRequestDisallowInterceptTouchEvent;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(disallowIntercept));
        }
        super.requestDisallowInterceptTouchEvent(disallowIntercept);
    }

    public final void setDensity(fxz8mb.LNd998w lNd998w) {
        if (lNd998w != this.density) {
            this.density = lNd998w;
            Function1 function1 = this.onDensityChanged;
            if (function1 != null) {
                function1.invoke(lNd998w);
            }
        }
    }

    public final void setLifecycleOwner(RkdvoZ rkdvoZ) {
        if (rkdvoZ != this.lifecycleOwner) {
            this.lifecycleOwner = rkdvoZ;
            androidx.lifecycle.ROakya.aXYSYCVY(this, rkdvoZ);
        }
    }

    public final void setModifier(androidx.compose.ui.JQAVH jqavh) {
        if (jqavh != this.modifier) {
            this.modifier = jqavh;
            Function1 function1 = this.onModifierChanged;
            if (function1 != null) {
                function1.invoke(jqavh);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(Function1<? super fxz8mb.LNd998w, Unit> function1) {
        this.onDensityChanged = function1;
    }

    public final void setOnModifierChanged$ui_release(Function1<? super androidx.compose.ui.JQAVH, Unit> function1) {
        this.onModifierChanged = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(Function1<? super Boolean, Unit> function1) {
        this.onRequestDisallowInterceptTouchEvent = function1;
    }

    public final void setRelease(Function0<Unit> function0) {
        this.release = function0;
    }

    public final void setReset(Function0<Unit> function0) {
        this.reset = function0;
    }

    public final void setSavedStateRegistryOwner(sw8h7mi.JQAVH jqavh) {
        if (jqavh != this.savedStateRegistryOwner) {
            this.savedStateRegistryOwner = jqavh;
            sw8h7mi.SFMiYa.aXYSYCVY(this, jqavh);
        }
    }

    public final void setUpdate(Function0<Unit> function0) {
        this.update = function0;
        this.hasUpdateBlock = true;
        this.runUpdate.invoke();
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public final void uTIfLNK0() {
        if (!this.isDrawing) {
            this.layoutNode.oG3PNj();
            return;
        }
        View view = this.view;
        final Function0 function0 = this.runInvalidate;
        view.postOnAnimation(new Runnable() { // from class: androidx.compose.ui.viewinterop.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                AndroidViewHolder.uYRSwDm(function0);
            }
        });
    }

    public final int yxejkub(int min, int max, int preferred) {
        if (preferred >= 0 || min == max) {
            return View.MeasureSpec.makeMeasureSpec(RangesKt.coerceIn(preferred, min, max), 1073741824);
        }
        if (preferred != -2 || max == Integer.MAX_VALUE) {
            return (preferred != -1 || max == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE);
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScroll(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        if (isNestedScrollingEnabled()) {
            this.dispatcher.aXYSYCVY(fu36n3.GU39Hcg.eszJ2B0a(androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dxConsumed), androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dyConsumed)), fu36n3.GU39Hcg.eszJ2B0a(androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dxUnconsumed), androidx.compose.ui.viewinterop.RFQ3AA8.dUI84(dyUnconsumed)), androidx.compose.ui.viewinterop.RFQ3AA8.rjljd6i(type));
        }
    }
}
