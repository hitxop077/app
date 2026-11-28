package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.Lx1jI;
import Yc.RFQ3AA8;
import Yc.XbU7b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.design.v3.components.PaytmListItemView;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b[\b\u0007\u0018\u0000 Ô\u00012\u00020\u0001:\u0002Õ\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u0013\u0010\u001c\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\fJ\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\fJ\u0017\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b)\u0010(J\u0017\u0010,\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b.\u0010-J\u0017\u00101\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\u0018J\u0015\u00104\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u0018J\u0015\u00106\u001a\u00020\n2\u0006\u00105\u001a\u00020\u001e¢\u0006\u0004\b6\u0010!J!\u00109\u001a\u00020\n2\u0006\u00107\u001a\u00020\u00062\n\b\u0002\u00108\u001a\u0004\u0018\u00010/¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010/¢\u0006\u0004\b;\u00102J\u0017\u0010=\u001a\u00020\n2\b\b\u0002\u0010<\u001a\u00020\u001e¢\u0006\u0004\b=\u0010!J\u0017\u0010>\u001a\u00020\n2\b\b\u0002\u0010<\u001a\u00020\u001e¢\u0006\u0004\b>\u0010!J-\u0010A\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u00062\n\b\u0002\u0010@\u001a\u0004\u0018\u00010*2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010*¢\u0006\u0004\bC\u0010-J\u0017\u0010D\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\bD\u00102J\u0015\u0010E\u001a\u00020\n2\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\bE\u0010\u0018J\u0017\u0010F\u001a\u00020\n2\b\b\u0002\u0010<\u001a\u00020\u001e¢\u0006\u0004\bF\u0010!J\u0017\u0010G\u001a\u00020\n2\b\b\u0002\u0010<\u001a\u00020\u001e¢\u0006\u0004\bG\u0010!J\u0017\u0010H\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010/¢\u0006\u0004\bH\u00102J\u0017\u0010I\u001a\u00020\n2\b\b\u0002\u0010<\u001a\u00020\u001e¢\u0006\u0004\bI\u0010!JK\u0010L\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010\u0003\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010J\u001a\u00020\u001e2\n\b\u0002\u00108\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010K\u001a\u00020\u0006¢\u0006\u0004\bL\u0010MJ-\u0010O\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020*2\n\b\u0002\u00108\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010N\u001a\u00020\u0006¢\u0006\u0004\bO\u0010PJ-\u0010T\u001a\u00020\n2\b\b\u0002\u0010Q\u001a\u00020*2\b\b\u0002\u0010R\u001a\u00020\u00062\n\b\u0002\u0010S\u001a\u0004\u0018\u00010/¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\bV\u00102Ja\u0010_\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020*2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010Y\u001a\u00020*2\b\b\u0002\u0010Z\u001a\u00020\u00062\b\b\u0002\u0010[\u001a\u00020\u00062\b\b\u0002\u0010\\\u001a\u00020\u001e2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010^\u001a\u00020\u0006¢\u0006\u0004\b_\u0010`J-\u0010b\u001a\u00020\n2\b\b\u0002\u0010a\u001a\u00020*2\b\b\u0002\u0010W\u001a\u00020*2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010/¢\u0006\u0004\bb\u0010cJ\u0019\u0010f\u001a\u00020\n2\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010iR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010r\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010oR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u0019\u0010\u0086\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0088\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0085\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0085\u0001R\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008a\u0001R\u0019\u0010\u0094\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u008a\u0001R\u0019\u0010\u0096\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0085\u0001R\u001b\u0010\u0099\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u008f\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0085\u0001R\u0019\u0010\u009f\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u008a\u0001R\u0019\u0010¡\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u008a\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010\u008f\u0001R\u0019\u0010¥\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u008a\u0001R\u0019\u0010§\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u0098\u0001R\u0019\u0010©\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0085\u0001R\u0019\u0010«\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010\u0085\u0001R\u0019\u0010\u00ad\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u008a\u0001R\u001b\u0010¯\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010\u008f\u0001R\u0019\u0010±\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010\u0085\u0001R\u0019\u0010³\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010\u0098\u0001R\u001b\u0010µ\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010\u008f\u0001R\u0019\u0010·\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010\u0085\u0001R\u0019\u0010¹\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u0098\u0001R\u0019\u0010»\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010\u0085\u0001R\u001b\u0010½\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010\u008f\u0001R\u0019\u0010¿\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010\u0098\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010\u008f\u0001R\u0019\u0010Ã\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010\u0098\u0001R\u0019\u0010Å\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010\u0085\u0001R\u0019\u0010Ç\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010\u0085\u0001R\u0019\u0010É\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u008a\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010\u008f\u0001R\u0019\u0010Í\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010\u0085\u0001R\u0019\u0010Ï\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010\u0098\u0001R\u0019\u0010Ñ\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010\u0098\u0001R\u001b\u0010Ó\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010\u008f\u0001¨\u0006Ö\u0001"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmListItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "eTQUrp", "()V", "z3luKc", "Landroid/content/res/TypedArray;", "typedArray", "oyaOvpOs", "(Landroid/content/res/TypedArray;)V", "eImdmIyv", "(I)I", "type", "mK94T", "alignment", "jdF33N", "(I)V", "gA0EO", "n84TFkA9", "bsO5Vo", "c1pvtY", "sMxPLer", "", "isMultiline", "fk0tr", "(Z)V", "egsKh", "ceTXybVl", "wtGiK9b", "Landroid/view/View;", SFConstants.VIEW, "setLeftView", "(Landroid/view/View;)V", "setRightView", "", "text", "setPrimaryText", "(Ljava/lang/String;)V", "setSecondaryText", "Landroid/graphics/drawable/Drawable;", "drawable", "setPrimaryIcon", "(Landroid/graphics/drawable/Drawable;)V", "setLeftViewAlignment", "setRightViewAlignment", SFMiYa.WEEX_VIEW_VISIBLE_KEY, "setSeparatorVisible", "componentType", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "setLeftComponent", "(ILandroid/graphics/drawable/Drawable;)V", "setLeftComponentIcon", "checked", "setLeftComponentRadio", "setLeftComponentCheckbox", "avatarType", "initials", "setLeftComponentAvatar", "(ILjava/lang/String;Landroid/graphics/drawable/Drawable;)V", "setLeftComponentAvatarInitials", "setLeftComponentAvatarDrawable", "setRightComponent", "setRightComponentCheckbox", "setRightComponentRadio", "setRightComponentIcon", "setRightComponentToggle", "isMuted", "iconPosition", "setRightComponentBadge", "(Ljava/lang/String;IIZLandroid/graphics/drawable/Drawable;I)V", "buttonType", "setRightComponentButton", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;I)V", "legendText", "statusType", "statusDrawable", "setRightComponentLegendStatus", "(Ljava/lang/String;ILandroid/graphics/drawable/Drawable;)V", "setRightComponentLegendStatusDrawable", "metaText", "rightDrawable", "badgeText", "badgeContext", "badgeType", "badgeIsMuted", "badgeIcon", "badgeIconPosition", "setRightComponentMetaBadge", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;IIZLandroid/graphics/drawable/Drawable;I)V", "detailText", "setRightComponentDetailMeta", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "", "contentDescription", "setContentDescription", "(Ljava/lang/CharSequence;)V", "njNibPNp", "Landroidx/constraintlayout/widget/ConstraintLayout;", "leftContainer", "vo5p9AUA", "rightContainer", "Landroid/widget/TextView;", "gmzPK", "Landroid/widget/TextView;", "primaryTextView", "zYD7SXW6", "secondaryTextView", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "primaryIconView", "Landroid/widget/LinearLayout;", "fdmP9GD", "Landroid/widget/LinearLayout;", "textContainer", "Lnet/one97/paytm/design/v3/components/PaytmSeparatorV3;", "vskcqLTQ", "Lnet/one97/paytm/design/v3/components/PaytmSeparatorV3;", "separator", "pz7TsV", "Landroid/view/View;", "leftView", "dNE3s", "rightView", "i2VlO", "I", "leftViewAlignment", "zigsCJW", "rightViewAlignment", "ca3iT", "Z", "showSeparator", "bBHqyf", "leftComponentType", "xnFvJEz", "Landroid/graphics/drawable/Drawable;", "leftComponentIcon", "cOkM2", "leftComponentRadioChecked", "sRtu3PUY", "leftComponentCheckboxChecked", "ytgMq", "leftComponentAvatarType", "lw3QOa", "Ljava/lang/String;", "leftComponentAvatarInitials", "qLTwSRg", "leftComponentAvatarDrawable", "kEFka3", "rightComponentType", "nhkrxQ", "rightComponentCheckboxChecked", "gzG2nSGx", "rightComponentRadioChecked", "aunfN", "rightComponentIcon", "lxTJQA", "rightComponentToggleChecked", "c7YX1WU9", "rightComponentBadgeText", "unpHX", "rightComponentBadgeContext", "jac3rpKK", "rightComponentBadgeType", "egwiL", "rightComponentBadgeIsMuted", "hPPIn", "rightComponentBadgeIcon", "tEbMphw", "rightComponentBadgeIconPosition", "vzUOf", "rightComponentButtonText", "tsE7SX", "rightComponentButtonIcon", "rNBr2J6", "rightComponentButtonType", "gWHlGdCk", "rightComponentLegendStatusText", "mmRtg", "rightComponentLegendStatusType", "iAc5tE", "rightComponentLegendStatusDrawable", "jjhZYMmG", "rightComponentMetaText", "xDFeab8G", "rightComponentMetaRightDrawable", "kTQyJgB", "rightComponentMetaBadgeText", "qfNLGfG", "rightComponentMetaBadgeContext", "iKLSkMU1", "rightComponentMetaBadgeType", "pl7gz", "rightComponentMetaBadgeIsMuted", "dUMDR3", "rightComponentMetaBadgeIcon", "utI2b6", "rightComponentMetaBadgeIconPosition", "qIFPdAS", "rightComponentDetailText", "rIHX3", "rightComponentDetailMetaText", "rVVCuD", "rightComponentDetailMetaRightDrawable", "jG3Kcwxd", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmListItemView extends ConstraintLayout {
    public static final int pLwVUFgf = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public Drawable rightComponentIcon;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public int leftComponentType;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String rightComponentBadgeText;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean leftComponentRadioChecked;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean showSeparator;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public View rightView;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public Drawable rightComponentMetaBadgeIcon;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean rightComponentBadgeIsMuted;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final LinearLayout textContainer;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public String rightComponentLegendStatusText;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final TextView primaryTextView;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean rightComponentRadioChecked;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public Drawable rightComponentBadgeIcon;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int leftViewAlignment;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public Drawable rightComponentLegendStatusDrawable;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public int rightComponentMetaBadgeType;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public int rightComponentBadgeType;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public String rightComponentMetaText;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public int rightComponentType;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public String rightComponentMetaBadgeText;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String leftComponentAvatarInitials;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public boolean rightComponentToggleChecked;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public int rightComponentLegendStatusType;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean rightComponentCheckboxChecked;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final ConstraintLayout leftContainer;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean rightComponentMetaBadgeIsMuted;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public View leftView;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public String rightComponentDetailText;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Drawable leftComponentAvatarDrawable;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public int rightComponentMetaBadgeContext;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public String rightComponentDetailMetaText;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public int rightComponentButtonType;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public Drawable rightComponentDetailMetaRightDrawable;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean leftComponentCheckboxChecked;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public int rightComponentBadgeIconPosition;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public Drawable rightComponentButtonIcon;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public int rightComponentBadgeContext;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public int rightComponentMetaBadgeIconPosition;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ConstraintLayout rightContainer;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public PaytmSeparatorV3 separator;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public String rightComponentButtonText;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public Drawable rightComponentMetaRightDrawable;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final ImageView primaryIconView;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public Drawable leftComponentIcon;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public int leftComponentAvatarType;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final TextView secondaryTextView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int rightViewAlignment;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmListItemView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void eTQUrp() {
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: dd.Wl27nX2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                PaytmListItemView.nyeBEo(this.njNibPNp, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
    }

    public static final void jAM6dcNA(PaytmListItemView paytmListItemView) {
        paytmListItemView.sMxPLer();
    }

    public static final void nyeBEo(final PaytmListItemView paytmListItemView, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i13 != i17) {
            paytmListItemView.post(new Runnable() { // from class: dd.Sk4GIh
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.sMxPLer();
                }
            });
            paytmListItemView.post(new Runnable() { // from class: dd.UhFXwfhx
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.ceTXybVl();
                }
            });
            if (paytmListItemView.showSeparator) {
                paytmListItemView.post(new Runnable() { // from class: dd.OTtpwH
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.egsKh();
                    }
                });
            }
        }
    }

    public static final void rtsRj(PaytmListItemView paytmListItemView) {
        paytmListItemView.ceTXybVl();
        if (paytmListItemView.showSeparator) {
            paytmListItemView.egsKh();
            PaytmSeparatorV3 paytmSeparatorV3 = paytmListItemView.separator;
            if (paytmSeparatorV3 != null) {
                ViewGroup.LayoutParams layoutParams = paytmSeparatorV3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.q1ORKN = 0;
                layoutParams2.bsO5Vo = 0;
                if (paytmListItemView.leftContainer.getChildCount() == 0) {
                    layoutParams2.oyaOvpOs = 0;
                    layoutParams2.setMarginStart(paytmListItemView.c1pvtY(12));
                } else {
                    layoutParams2.oyaOvpOs = 0;
                    layoutParams2.setMarginStart(paytmListItemView.leftContainer.getWidth() + paytmListItemView.c1pvtY(24));
                }
                layoutParams2.setMarginEnd(0);
                paytmSeparatorV3.setLayoutParams(layoutParams2);
                paytmSeparatorV3.setVisibility(0);
                paytmSeparatorV3.bringToFront();
                RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            }
        }
    }

    public static /* synthetic */ void setLeftComponent$default(PaytmListItemView paytmListItemView, int i10, Drawable drawable, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            drawable = null;
        }
        paytmListItemView.setLeftComponent(i10, drawable);
    }

    public static /* synthetic */ void setLeftComponentAvatar$default(PaytmListItemView paytmListItemView, int i10, String str, Drawable drawable, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            drawable = null;
        }
        paytmListItemView.setLeftComponentAvatar(i10, str, drawable);
    }

    public static /* synthetic */ void setLeftComponentCheckbox$default(PaytmListItemView paytmListItemView, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        paytmListItemView.setLeftComponentCheckbox(z10);
    }

    public static /* synthetic */ void setLeftComponentRadio$default(PaytmListItemView paytmListItemView, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        paytmListItemView.setLeftComponentRadio(z10);
    }

    public static /* synthetic */ void setRightComponentBadge$default(PaytmListItemView paytmListItemView, String str, int i10, int i11, boolean z10, Drawable drawable, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = "";
        }
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            z10 = false;
        }
        if ((i13 & 16) != 0) {
            drawable = null;
        }
        paytmListItemView.setRightComponentBadge(str, i10, i11, z10, drawable, (i13 & 32) != 0 ? 0 : i12);
    }

    public static /* synthetic */ void setRightComponentButton$default(PaytmListItemView paytmListItemView, String str, Drawable drawable, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "";
        }
        if ((i11 & 2) != 0) {
            drawable = null;
        }
        if ((i11 & 4) != 0) {
            i10 = 2;
        }
        paytmListItemView.setRightComponentButton(str, drawable, i10);
    }

    public static /* synthetic */ void setRightComponentCheckbox$default(PaytmListItemView paytmListItemView, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        paytmListItemView.setRightComponentCheckbox(z10);
    }

    public static /* synthetic */ void setRightComponentDetailMeta$default(PaytmListItemView paytmListItemView, String str, String str2, Drawable drawable, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            drawable = null;
        }
        paytmListItemView.setRightComponentDetailMeta(str, str2, drawable);
    }

    public static /* synthetic */ void setRightComponentLegendStatus$default(PaytmListItemView paytmListItemView, String str, int i10, Drawable drawable, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "";
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            drawable = paytmListItemView.rightComponentLegendStatusDrawable;
        }
        paytmListItemView.setRightComponentLegendStatus(str, i10, drawable);
    }

    public static /* synthetic */ void setRightComponentMetaBadge$default(PaytmListItemView paytmListItemView, String str, Drawable drawable, String str2, int i10, int i11, boolean z10, Drawable drawable2, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = "";
        }
        if ((i13 & 2) != 0) {
            drawable = null;
        }
        if ((i13 & 4) != 0) {
            str2 = "";
        }
        if ((i13 & 8) != 0) {
            i10 = 0;
        }
        if ((i13 & 16) != 0) {
            i11 = 0;
        }
        if ((i13 & 32) != 0) {
            z10 = false;
        }
        if ((i13 & 64) != 0) {
            drawable2 = null;
        }
        if ((i13 & 128) != 0) {
            i12 = 0;
        }
        paytmListItemView.setRightComponentMetaBadge(str, drawable, str2, i10, i11, z10, drawable2, i12);
    }

    public static /* synthetic */ void setRightComponentRadio$default(PaytmListItemView paytmListItemView, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        paytmListItemView.setRightComponentRadio(z10);
    }

    public static /* synthetic */ void setRightComponentToggle$default(PaytmListItemView paytmListItemView, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        paytmListItemView.setRightComponentToggle(z10);
    }

    private final void wtGiK9b() {
        String string;
        String string2;
        CharSequence contentDescription = getContentDescription();
        String string3 = contentDescription != null ? contentDescription.toString() : null;
        if (string3 == null || StringsKt.isBlank(string3)) {
            CharSequence text = this.primaryTextView.getText();
            String str = "";
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            CharSequence text2 = this.secondaryTextView.getText();
            if (text2 != null && (string2 = text2.toString()) != null) {
                str = string2;
            }
            boolean z10 = this.primaryIconView.getVisibility() == 0;
            boolean z11 = this.leftContainer.getChildCount() > 0;
            boolean z12 = this.rightContainer.getChildCount() > 0;
            StringBuilder sb2 = new StringBuilder();
            if (string.length() > 0) {
                sb2.append(string);
            }
            if (str.length() > 0) {
                if (string.length() > 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
            }
            if (z10) {
                if (string.length() <= 0 && str.length() <= 0) {
                    sb2.append("List item with icon");
                } else {
                    sb2.append(" with icon");
                }
            }
            if (z11) {
                if (string.length() <= 0 && str.length() <= 0 && !z10) {
                    sb2.append("List item with left component");
                } else {
                    sb2.append(" with left component");
                }
            }
            if (z12) {
                if (string.length() <= 0 && str.length() <= 0 && !z10 && !z11) {
                    sb2.append("List item with right component");
                } else {
                    sb2.append(" with right component");
                }
            }
            if (string.length() == 0 && str.length() == 0 && !z10 && !z11 && !z12) {
                sb2.append("List item");
            }
            super.setContentDescription(sb2.toString());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void bsO5Vo() {
        switch (this.rightComponentType) {
            case 0:
                setRightView(null);
                break;
            case 1:
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                PaytmCheckBoxV3 paytmCheckBoxV3 = new PaytmCheckBoxV3(context, null, 0, 6, null);
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(c1pvtY(24), c1pvtY(24));
                layoutParams.rjljd6i = 0;
                layoutParams.q1ORKN = 0;
                layoutParams.bsO5Vo = 0;
                paytmCheckBoxV3.setLayoutParams(layoutParams);
                paytmCheckBoxV3.setChecked(this.rightComponentCheckboxChecked);
                paytmCheckBoxV3.setShowLabel(false);
                setRightView(paytmCheckBoxV3);
                break;
            case 2:
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                PaytmRadioButtonV3 paytmRadioButtonV3 = new PaytmRadioButtonV3(context2, null, 0, 6, null);
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(c1pvtY(24), c1pvtY(24));
                layoutParams2.rjljd6i = 0;
                layoutParams2.q1ORKN = 0;
                layoutParams2.bsO5Vo = 0;
                paytmRadioButtonV3.setLayoutParams(layoutParams2);
                paytmRadioButtonV3.setChecked(this.rightComponentRadioChecked);
                paytmRadioButtonV3.setShowLabel(false);
                setRightView(paytmRadioButtonV3);
                break;
            case 3:
                ImageView imageView = new ImageView(getContext());
                ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(c1pvtY(24), c1pvtY(24));
                layoutParams3.rjljd6i = 0;
                layoutParams3.q1ORKN = 0;
                layoutParams3.bsO5Vo = 0;
                imageView.setLayoutParams(layoutParams3);
                imageView.setImageDrawable(this.rightComponentIcon);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                setRightView(imageView);
                break;
            case 4:
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                PaytmSwitchV3 paytmSwitchV3 = new PaytmSwitchV3(context3, null, 0, 6, null);
                ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams4.rjljd6i = 0;
                layoutParams4.q1ORKN = 0;
                layoutParams4.bsO5Vo = 0;
                paytmSwitchV3.setLayoutParams(layoutParams4);
                paytmSwitchV3.setChecked(this.rightComponentToggleChecked);
                setRightView(paytmSwitchV3);
                break;
            case 5:
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                PaytmBadgeV3 paytmBadgeV3 = new PaytmBadgeV3(context4, null, 0, 0, 14, null);
                ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams5.rjljd6i = 0;
                layoutParams5.q1ORKN = 0;
                layoutParams5.bsO5Vo = 0;
                paytmBadgeV3.setLayoutParams(layoutParams5);
                paytmBadgeV3.setText(this.rightComponentBadgeText);
                paytmBadgeV3.setBadgeStyle(eImdmIyv(this.rightComponentBadgeContext), this.rightComponentBadgeIsMuted, mK94T(this.rightComponentBadgeType), this.rightComponentBadgeIcon, this.rightComponentBadgeIconPosition);
                setRightView(paytmBadgeV3);
                break;
            case 6:
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                PaytmButtonV3 paytmButtonV3 = new PaytmButtonV3(context5, null, 0, 6, null);
                ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams6.rjljd6i = 0;
                layoutParams6.q1ORKN = 0;
                layoutParams6.bsO5Vo = 0;
                paytmButtonV3.setLayoutParams(layoutParams6);
                paytmButtonV3.setText(this.rightComponentButtonText);
                if (this.rightComponentButtonType == 2) {
                    paytmButtonV3.setIcon(this.rightComponentButtonIcon);
                    paytmButtonV3.setIconGravity(4);
                } else {
                    paytmButtonV3.setIcon(null);
                }
                int i10 = this.rightComponentButtonType;
                paytmButtonV3.setButtonStyle(i10, 2, (i10 != 2 || this.rightComponentButtonIcon == null) ? 2 : 1, true);
                setRightView(paytmButtonV3);
                break;
            case 7:
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(1);
                linearLayout.setGravity(8388613);
                ConstraintLayout.LayoutParams layoutParams7 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams7.rjljd6i = 0;
                layoutParams7.q1ORKN = 0;
                layoutParams7.bsO5Vo = 0;
                linearLayout.setLayoutParams(layoutParams7);
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                PaytmTextView paytmTextView = new PaytmTextView(context6, null, 0, 0, 14, null);
                paytmTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                paytmTextView.setText(this.rightComponentLegendStatusText);
                paytmTextView.setTextAppearance(Lx1jI.Body_Medium_V3);
                paytmTextView.setTextColor(XbU7b.eszJ2B0a.eLbhX59K(paytmTextView, AAnYcst.textNeutralStrong));
                paytmTextView.setGravity(8388613);
                RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                Context context7 = getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                PaytmStatusTextView paytmStatusTextView = new PaytmStatusTextView(context7, null, 0, 6, null);
                paytmStatusTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                paytmStatusTextView.setStatus(this.rightComponentLegendStatusType);
                paytmStatusTextView.setDrawableAlignment(1);
                paytmStatusTextView.setStatusDrawable(this.rightComponentLegendStatusDrawable);
                paytmStatusTextView.setStatusText(this.rightComponentLegendStatusText);
                linearLayout.addView(paytmTextView);
                linearLayout.addView(paytmStatusTextView);
                setRightView(linearLayout);
                break;
            case 8:
                RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
                LinearLayout linearLayout2 = new LinearLayout(getContext());
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(8388613);
                ConstraintLayout.LayoutParams layoutParams8 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams8.rjljd6i = 0;
                layoutParams8.q1ORKN = 0;
                layoutParams8.bsO5Vo = 0;
                linearLayout2.setLayoutParams(layoutParams8);
                LinearLayout linearLayout3 = new LinearLayout(getContext());
                linearLayout3.setOrientation(0);
                linearLayout3.setGravity(16);
                linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                Context context8 = getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                PaytmTextView paytmTextView2 = new PaytmTextView(context8, null, 0, 0, 14, null);
                paytmTextView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                paytmTextView2.setText(this.rightComponentMetaText);
                Context context9 = paytmTextView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                paytmTextView2.setTextAppearance(context9, Lx1jI.Subtext_Regular);
                XbU7b xbU7b = XbU7b.eszJ2B0a;
                int i11 = AAnYcst.textNeutralModerate;
                paytmTextView2.setTextColor(xbU7b.eLbhX59K(paytmTextView2, i11));
                paytmTextView2.setVisibility(this.rightComponentMetaText.length() > 0 ? 0 : 8);
                linearLayout3.addView(paytmTextView2);
                Drawable drawable = this.rightComponentMetaRightDrawable;
                if (drawable != null) {
                    View view = new View(getContext());
                    view.setLayoutParams(new LinearLayout.LayoutParams(c1pvtY(4), 0));
                    linearLayout3.addView(view);
                    ImageView imageView2 = new ImageView(getContext());
                    imageView2.setLayoutParams(new LinearLayout.LayoutParams(c1pvtY(16), c1pvtY(16)));
                    imageView2.setImageDrawable(drawable);
                    imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    imageView2.setColorFilter(xbU7b.eLbhX59K(imageView2, i11));
                    linearLayout3.addView(imageView2);
                }
                linearLayout2.addView(linearLayout3);
                if (this.rightComponentMetaBadgeText.length() > 0) {
                    View view2 = new View(getContext());
                    view2.setLayoutParams(new LinearLayout.LayoutParams(0, c1pvtY(4)));
                    linearLayout2.addView(view2);
                    Context context10 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    PaytmBadgeV3 paytmBadgeV4 = new PaytmBadgeV3(context10, null, 0, 0, 14, null);
                    LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams9.gravity = 8388613;
                    paytmBadgeV4.setLayoutParams(layoutParams9);
                    paytmBadgeV4.setText(this.rightComponentMetaBadgeText);
                    paytmBadgeV4.setBadgeStyle(eImdmIyv(this.rightComponentMetaBadgeContext), this.rightComponentMetaBadgeIsMuted, mK94T(this.rightComponentMetaBadgeType), this.rightComponentMetaBadgeIcon, this.rightComponentMetaBadgeIconPosition);
                    linearLayout2.addView(paytmBadgeV4);
                }
                setRightView(linearLayout2);
                break;
            case 9:
                LinearLayout linearLayout4 = new LinearLayout(getContext());
                linearLayout4.setOrientation(1);
                linearLayout4.setGravity(8388613);
                ConstraintLayout.LayoutParams layoutParams10 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams10.rjljd6i = 0;
                layoutParams10.q1ORKN = 0;
                layoutParams10.bsO5Vo = 0;
                linearLayout4.setLayoutParams(layoutParams10);
                Context context11 = getContext();
                Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                PaytmTextView paytmTextView3 = new PaytmTextView(context11, null, 0, 0, 14, null);
                paytmTextView3.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                paytmTextView3.setText(this.rightComponentDetailText);
                Context context12 = paytmTextView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                paytmTextView3.setTextAppearance(context12, Lx1jI.Title4_SemiBold_V3);
                XbU7b xbU7b2 = XbU7b.eszJ2B0a;
                paytmTextView3.setTextColor(xbU7b2.eLbhX59K(paytmTextView3, AAnYcst.textNeutralStrong));
                paytmTextView3.setGravity(8388613);
                LinearLayout linearLayout5 = new LinearLayout(getContext());
                linearLayout5.setOrientation(0);
                linearLayout5.setGravity(16);
                linearLayout5.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                Context context13 = getContext();
                Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
                PaytmTextView paytmTextView4 = new PaytmTextView(context13, null, 0, 0, 14, null);
                paytmTextView4.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                paytmTextView4.setText(this.rightComponentDetailMetaText);
                Context context14 = paytmTextView4.getContext();
                Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
                paytmTextView4.setTextAppearance(context14, Lx1jI.Subtext_Regular);
                int i12 = AAnYcst.textNeutralModerate;
                paytmTextView4.setTextColor(xbU7b2.eLbhX59K(paytmTextView4, i12));
                linearLayout5.addView(paytmTextView4);
                Drawable drawable2 = this.rightComponentDetailMetaRightDrawable;
                if (drawable2 != null) {
                    View view3 = new View(getContext());
                    view3.setLayoutParams(new LinearLayout.LayoutParams(c1pvtY(4), 0));
                    linearLayout5.addView(view3);
                    ImageView imageView3 = new ImageView(getContext());
                    imageView3.setLayoutParams(new LinearLayout.LayoutParams(c1pvtY(16), c1pvtY(16)));
                    imageView3.setImageDrawable(drawable2);
                    imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    imageView3.setColorFilter(xbU7b2.eLbhX59K(imageView3, i12));
                    linearLayout5.addView(imageView3);
                }
                linearLayout4.addView(paytmTextView3);
                linearLayout4.addView(linearLayout5);
                setRightView(linearLayout4);
                break;
        }
    }

    public final int c1pvtY(int i10) {
        return (int) (i10 * getResources().getDisplayMetrics().density);
    }

    public final void ceTXybVl() {
        ViewGroup.LayoutParams layoutParams = this.textContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (this.leftContainer.getChildCount() == 0) {
            layoutParams2.oyaOvpOs = 0;
            layoutParams2.rtsRj = -1;
        } else {
            layoutParams2.rtsRj = this.leftContainer.getId();
            layoutParams2.oyaOvpOs = -1;
        }
        if (this.rightContainer.getChildCount() == 0) {
            layoutParams2.bsO5Vo = 0;
            layoutParams2.n84TFkA9 = -1;
        } else {
            layoutParams2.n84TFkA9 = this.rightContainer.getId();
            layoutParams2.bsO5Vo = -1;
        }
        if ((this.leftContainer.getChildCount() == 0 && this.rightContainer.getChildCount() == 0) || this.leftContainer.getChildCount() == 0 || this.rightContainer.getChildCount() != 0) {
            layoutParams2.setMarginStart(c1pvtY(12));
            layoutParams2.setMarginEnd(c1pvtY(12));
        } else {
            layoutParams2.setMarginStart(c1pvtY(12));
            layoutParams2.setMarginEnd(c1pvtY(12));
        }
        this.textContainer.setLayoutParams(layoutParams2);
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
    }

    public final int eImdmIyv(int context) {
        if (context == 0) {
            return 0;
        }
        int i10 = 1;
        if (context != 1) {
            i10 = 2;
            if (context != 2) {
                i10 = 3;
                if (context != 3) {
                    i10 = 4;
                    if (context != 4) {
                        return context != 5 ? 0 : -100;
                    }
                }
            }
        }
        return i10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void egsKh() {
        PaytmSeparatorV3 paytmSeparatorV3 = this.separator;
        if (paytmSeparatorV3 != null) {
            ViewGroup.LayoutParams layoutParams = paytmSeparatorV3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.q1ORKN = 0;
            layoutParams2.bsO5Vo = 0;
            if (this.leftContainer.getChildCount() == 0) {
                layoutParams2.oyaOvpOs = 0;
                layoutParams2.setMarginStart(c1pvtY(12));
            } else {
                layoutParams2.oyaOvpOs = 0;
                layoutParams2.setMarginStart(this.leftContainer.getWidth() + c1pvtY(24));
            }
            layoutParams2.setMarginEnd(0);
            paytmSeparatorV3.setVisibility(this.showSeparator ? 0 : 8);
            paytmSeparatorV3.bringToFront();
            paytmSeparatorV3.setLayoutParams(layoutParams2);
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        }
    }

    public final void fk0tr(boolean isMultiline) {
        ViewGroup.LayoutParams layoutParams = this.secondaryTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        int iC1pvtY = isMultiline ? c1pvtY(12) : 0;
        if (layoutParams2.bottomMargin != iC1pvtY) {
            layoutParams2.bottomMargin = iC1pvtY;
            this.secondaryTextView.setLayoutParams(layoutParams2);
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        }
    }

    public final void gA0EO(int alignment) {
        View view = this.rightView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (alignment == 0) {
                layoutParams2.rjljd6i = 0;
                layoutParams2.q1ORKN = 0;
            } else if (alignment == 1) {
                layoutParams2.rjljd6i = 0;
                layoutParams2.q1ORKN = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = c1pvtY(12);
            }
            view.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = this.rightContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        if (alignment == 0) {
            layoutParams4.rjljd6i = 0;
            layoutParams4.q1ORKN = 0;
        } else if (alignment == 1) {
            layoutParams4.rjljd6i = 0;
            layoutParams4.q1ORKN = -1;
        }
        this.rightContainer.setLayoutParams(layoutParams4);
    }

    public final void jdF33N(int alignment) {
        View view = this.leftView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (alignment == 0) {
                layoutParams2.rjljd6i = 0;
                layoutParams2.q1ORKN = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
            } else if (alignment == 1) {
                layoutParams2.rjljd6i = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = c1pvtY(12);
                layoutParams2.q1ORKN = -1;
            }
            view.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = this.leftContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        if (alignment == 0) {
            layoutParams4.rjljd6i = 0;
            layoutParams4.q1ORKN = 0;
        } else if (alignment == 1) {
            layoutParams4.rjljd6i = 0;
            layoutParams4.q1ORKN = -1;
        }
        this.leftContainer.setLayoutParams(layoutParams4);
    }

    public final int mK94T(int type) {
        if (type == 0) {
            return 0;
        }
        int i10 = 1;
        if (type != 1) {
            i10 = 2;
            if (type != 2) {
                return 0;
            }
        }
        return i10;
    }

    public final void n84TFkA9() {
        int i10 = this.leftComponentType;
        if (i10 == 0) {
            setLeftView(null);
            return;
        }
        if (i10 == 1) {
            ImageView imageView = new ImageView(getContext());
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(c1pvtY(32), c1pvtY(32));
            layoutParams.rjljd6i = 0;
            layoutParams.q1ORKN = 0;
            layoutParams.oyaOvpOs = 0;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageDrawable(this.leftComponentIcon);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            setLeftView(imageView);
            return;
        }
        if (i10 == 2) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PaytmRadioButtonV3 paytmRadioButtonV3 = new PaytmRadioButtonV3(context, null, 0, 6, null);
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(c1pvtY(24), c1pvtY(24));
            layoutParams2.rjljd6i = 0;
            layoutParams2.q1ORKN = 0;
            layoutParams2.oyaOvpOs = 0;
            paytmRadioButtonV3.setLayoutParams(layoutParams2);
            paytmRadioButtonV3.setChecked(this.leftComponentRadioChecked);
            paytmRadioButtonV3.setShowLabel(false);
            setLeftView(paytmRadioButtonV3);
            return;
        }
        if (i10 == 3) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            PaytmCheckBoxV3 paytmCheckBoxV3 = new PaytmCheckBoxV3(context2, null, 0, 6, null);
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(c1pvtY(24), c1pvtY(24));
            layoutParams3.rjljd6i = 0;
            layoutParams3.q1ORKN = 0;
            layoutParams3.oyaOvpOs = 0;
            paytmCheckBoxV3.setLayoutParams(layoutParams3);
            paytmCheckBoxV3.setChecked(this.leftComponentCheckboxChecked);
            paytmCheckBoxV3.setShowLabel(false);
            setLeftView(paytmCheckBoxV3);
            return;
        }
        if (i10 != 4) {
            return;
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        PaytmAvatarViewV3 paytmAvatarViewV3 = new PaytmAvatarViewV3(context3, null, 2, null);
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams4.rjljd6i = 0;
        layoutParams4.q1ORKN = 0;
        layoutParams4.oyaOvpOs = 0;
        paytmAvatarViewV3.setLayoutParams(layoutParams4);
        int i11 = this.leftComponentAvatarType;
        if (i11 == 0) {
            paytmAvatarViewV3.setAvatarStyle(2, 1, 0);
            Drawable drawable = this.leftComponentAvatarDrawable;
            if (drawable != null) {
                paytmAvatarViewV3.setAvatarIconDrawable(drawable);
            }
        } else if (i11 == 1) {
            paytmAvatarViewV3.setAvatarStyle(1, 1, 0);
            Drawable drawable2 = this.leftComponentAvatarDrawable;
            if (drawable2 != null) {
                paytmAvatarViewV3.setAvatarImageFillDrawable(drawable2);
            }
        } else if (i11 == 2) {
            paytmAvatarViewV3.setAvatarStyle(0, 1, 0);
            String str = this.leftComponentAvatarInitials;
            if (str != null) {
                paytmAvatarViewV3.setInitials(str);
            }
        } else if (i11 == 3) {
            paytmAvatarViewV3.setAvatarStyle(3, 1, 0);
            Drawable drawable3 = this.leftComponentAvatarDrawable;
            if (drawable3 != null) {
                paytmAvatarViewV3.setAvatarImageFillDrawable(drawable3);
            }
        }
        setLeftView(paytmAvatarViewV3);
    }

    public final void oyaOvpOs(TypedArray typedArray) {
        String string = typedArray.getString(Bv3FS.PaytmListItemView_primaryText);
        String string2 = typedArray.getString(Bv3FS.PaytmListItemView_secondaryText);
        Drawable drawable = typedArray.getDrawable(Bv3FS.PaytmListItemView_primaryIcon);
        this.leftViewAlignment = typedArray.getInt(Bv3FS.PaytmListItemView_leftViewAlignment, 0);
        this.rightViewAlignment = typedArray.getInt(Bv3FS.PaytmListItemView_rightViewAlignment, 0);
        this.showSeparator = typedArray.getBoolean(Bv3FS.PaytmListItemView_separator, false);
        this.leftComponentType = typedArray.getInt(Bv3FS.PaytmListItemView_leftComponent, 0);
        this.leftComponentIcon = typedArray.getDrawable(Bv3FS.PaytmListItemView_leftComponentIcon);
        this.leftComponentAvatarType = typedArray.getInt(Bv3FS.PaytmListItemView_listItem_avatarType, 1);
        this.leftComponentAvatarInitials = typedArray.getString(Bv3FS.PaytmListItemView_listItem_avatarInitials);
        this.leftComponentAvatarDrawable = typedArray.getDrawable(Bv3FS.PaytmListItemView_listItem_avatarDrawable);
        this.rightComponentType = typedArray.getInt(Bv3FS.PaytmListItemView_rightComponent, 0);
        this.rightComponentCheckboxChecked = typedArray.getBoolean(Bv3FS.PaytmListItemView_rightComponentCheckboxChecked, false);
        this.rightComponentRadioChecked = typedArray.getBoolean(Bv3FS.PaytmListItemView_rightComponentRadioChecked, false);
        this.rightComponentIcon = typedArray.getDrawable(Bv3FS.PaytmListItemView_rightComponentIcon);
        this.rightComponentToggleChecked = typedArray.getBoolean(Bv3FS.PaytmListItemView_rightComponentToggleChecked, false);
        String string3 = typedArray.getString(Bv3FS.PaytmListItemView_rightComponentBadgeText);
        if (string3 == null) {
            string3 = "";
        }
        this.rightComponentBadgeText = string3;
        this.rightComponentBadgeContext = typedArray.getInt(Bv3FS.PaytmListItemView_rightComponentBadgeContext, 0);
        this.rightComponentBadgeType = typedArray.getInt(Bv3FS.PaytmListItemView_rightComponentBadgeType, 0);
        this.rightComponentBadgeIsMuted = typedArray.getBoolean(Bv3FS.PaytmListItemView_rightComponentBadgeIsMuted, false);
        this.rightComponentBadgeIcon = typedArray.getDrawable(Bv3FS.PaytmListItemView_rightComponentBadgeIcon);
        this.rightComponentBadgeIconPosition = typedArray.getInt(Bv3FS.PaytmListItemView_rightComponentBadgeIconPosition, 0);
        String string4 = typedArray.getString(Bv3FS.PaytmListItemView_rightComponentButtonText);
        if (string4 == null) {
            string4 = "";
        }
        this.rightComponentButtonText = string4;
        this.rightComponentButtonIcon = typedArray.getDrawable(Bv3FS.PaytmListItemView_rightComponentButtonIcon);
        int i10 = typedArray.getInt(Bv3FS.PaytmListItemView_rightComponentButtonType, 0);
        this.rightComponentButtonType = (i10 == 0 || i10 != 1) ? 2 : 1;
        String string5 = typedArray.getString(Bv3FS.PaytmListItemView_rightComponentLegendStatusText);
        if (string5 == null) {
            string5 = "";
        }
        this.rightComponentLegendStatusText = string5;
        this.rightComponentLegendStatusType = typedArray.getInt(Bv3FS.PaytmListItemView_rightComponentLegendStatusType, 0);
        this.rightComponentLegendStatusDrawable = typedArray.getDrawable(Bv3FS.PaytmListItemView_rightComponentLegendStatusDrawable);
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        String string6 = typedArray.getString(Bv3FS.PaytmListItemView_rightComponentMetaText);
        if (string6 == null) {
            string6 = "";
        }
        this.rightComponentMetaText = string6;
        this.rightComponentMetaRightDrawable = typedArray.getDrawable(Bv3FS.PaytmListItemView_rightComponentMetaRightDrawable);
        String string7 = typedArray.getString(Bv3FS.PaytmListItemView_rightComponentMetaBadgeText);
        if (string7 == null) {
            string7 = "";
        }
        this.rightComponentMetaBadgeText = string7;
        this.rightComponentMetaBadgeContext = typedArray.getInt(Bv3FS.PaytmListItemView_rightComponentMetaBadgeContext, 0);
        this.rightComponentMetaBadgeType = typedArray.getInt(Bv3FS.PaytmListItemView_rightComponentMetaBadgeType, 0);
        this.rightComponentMetaBadgeIsMuted = typedArray.getBoolean(Bv3FS.PaytmListItemView_rightComponentMetaBadgeIsMuted, false);
        this.rightComponentMetaBadgeIcon = typedArray.getDrawable(Bv3FS.PaytmListItemView_rightComponentMetaBadgeIcon);
        this.rightComponentMetaBadgeIconPosition = typedArray.getInt(Bv3FS.PaytmListItemView_rightComponentMetaBadgeIconPosition, 0);
        String string8 = typedArray.getString(Bv3FS.PaytmListItemView_rightComponentDetailText);
        if (string8 == null) {
            string8 = "";
        }
        this.rightComponentDetailText = string8;
        String string9 = typedArray.getString(Bv3FS.PaytmListItemView_rightComponentDetailMetaText);
        this.rightComponentDetailMetaText = string9 != null ? string9 : "";
        this.rightComponentDetailMetaRightDrawable = typedArray.getDrawable(Bv3FS.PaytmListItemView_rightComponentDetailMetaRightDrawable);
        setPrimaryText(string);
        setSecondaryText(string2);
        setPrimaryIcon(drawable);
        setSeparatorVisible(this.showSeparator);
        if (this.leftComponentType != 0) {
            n84TFkA9();
        }
        if (this.rightComponentType != 0) {
            bsO5Vo();
        }
    }

    public final void sMxPLer() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if ((getHeight() - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin > c1pvtY(72)) {
                if (marginLayoutParams.topMargin != c1pvtY(12)) {
                    marginLayoutParams.topMargin = c1pvtY(12);
                    setLayoutParams(layoutParams);
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                }
                fk0tr(true);
            } else {
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    setLayoutParams(layoutParams);
                    RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
                }
                fk0tr(false);
            }
            egsKh();
        }
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence contentDescription) {
        super.setContentDescription(contentDescription);
        wtGiK9b();
    }

    public final void setLeftComponent(int componentType, Drawable icon) {
        this.leftComponentType = componentType;
        this.leftComponentIcon = icon;
        n84TFkA9();
    }

    public final void setLeftComponentAvatar(int avatarType, String initials, Drawable drawable) {
        this.leftComponentAvatarType = avatarType;
        this.leftComponentAvatarInitials = initials;
        this.leftComponentAvatarDrawable = drawable;
        if (this.leftComponentType == 4) {
            n84TFkA9();
        }
    }

    public final void setLeftComponentAvatarDrawable(Drawable drawable) {
        this.leftComponentAvatarDrawable = drawable;
        if (this.leftComponentType == 4) {
            int i10 = this.leftComponentAvatarType;
            if (i10 == 0 || i10 == 1 || i10 == 3) {
                n84TFkA9();
            }
        }
    }

    public final void setLeftComponentAvatarInitials(String initials) {
        this.leftComponentAvatarInitials = initials;
        if (this.leftComponentType == 4 && this.leftComponentAvatarType == 2) {
            n84TFkA9();
        }
    }

    public final void setLeftComponentCheckbox(boolean checked) {
        this.leftComponentCheckboxChecked = checked;
        if (this.leftComponentType == 3) {
            n84TFkA9();
        }
    }

    public final void setLeftComponentIcon(Drawable icon) {
        this.leftComponentIcon = icon;
        if (this.leftComponentType == 1) {
            n84TFkA9();
        }
    }

    public final void setLeftComponentRadio(boolean checked) {
        this.leftComponentRadioChecked = checked;
        if (this.leftComponentType == 2) {
            n84TFkA9();
        }
    }

    public final void setLeftView(View view) {
        this.leftContainer.removeAllViews();
        this.leftView = view;
        if (view != null) {
            this.leftContainer.addView(view);
            jdF33N(this.leftViewAlignment);
        }
        ceTXybVl();
    }

    public final void setLeftViewAlignment(int alignment) {
        this.leftViewAlignment = alignment;
        jdF33N(alignment);
    }

    public final void setPrimaryIcon(Drawable drawable) {
        this.primaryIconView.setImageDrawable(drawable);
        this.primaryIconView.setVisibility(drawable != null ? 0 : 8);
        wtGiK9b();
    }

    public final void setPrimaryText(String text) {
        this.primaryTextView.setText(text);
        wtGiK9b();
    }

    public final void setRightComponent(int componentType) {
        this.rightComponentType = componentType;
        bsO5Vo();
    }

    public final void setRightComponentBadge(String text, int context, int type, boolean isMuted, Drawable icon, int iconPosition) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.rightComponentBadgeText = text;
        this.rightComponentBadgeContext = context;
        this.rightComponentBadgeType = type;
        this.rightComponentBadgeIsMuted = isMuted;
        this.rightComponentBadgeIcon = icon;
        this.rightComponentBadgeIconPosition = iconPosition;
        if (this.rightComponentType == 5) {
            bsO5Vo();
        }
    }

    public final void setRightComponentButton(String text, Drawable icon, int buttonType) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.rightComponentButtonText = text;
        this.rightComponentButtonIcon = icon;
        this.rightComponentButtonType = buttonType;
        if (this.rightComponentType == 6) {
            bsO5Vo();
        }
    }

    public final void setRightComponentCheckbox(boolean checked) {
        this.rightComponentCheckboxChecked = checked;
        if (this.rightComponentType == 1) {
            bsO5Vo();
        }
    }

    public final void setRightComponentDetailMeta(String detailText, String metaText, Drawable rightDrawable) {
        Intrinsics.checkNotNullParameter(detailText, "detailText");
        Intrinsics.checkNotNullParameter(metaText, "metaText");
        this.rightComponentDetailText = detailText;
        this.rightComponentDetailMetaText = metaText;
        this.rightComponentDetailMetaRightDrawable = rightDrawable;
        if (this.rightComponentType == 9) {
            bsO5Vo();
        }
    }

    public final void setRightComponentIcon(Drawable icon) {
        this.rightComponentIcon = icon;
        if (this.rightComponentType == 3) {
            bsO5Vo();
        }
    }

    public final void setRightComponentLegendStatus(String legendText, int statusType, Drawable statusDrawable) {
        Intrinsics.checkNotNullParameter(legendText, "legendText");
        this.rightComponentLegendStatusText = legendText;
        this.rightComponentLegendStatusType = statusType;
        this.rightComponentLegendStatusDrawable = statusDrawable;
        if (this.rightComponentType == 7) {
            bsO5Vo();
        }
    }

    public final void setRightComponentLegendStatusDrawable(Drawable drawable) {
        this.rightComponentLegendStatusDrawable = drawable;
        if (this.rightComponentType == 7) {
            bsO5Vo();
        }
    }

    public final void setRightComponentMetaBadge(String metaText, Drawable rightDrawable, String badgeText, int badgeContext, int badgeType, boolean badgeIsMuted, Drawable badgeIcon, int badgeIconPosition) {
        Intrinsics.checkNotNullParameter(metaText, "metaText");
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        this.rightComponentMetaText = metaText;
        this.rightComponentMetaRightDrawable = rightDrawable;
        this.rightComponentMetaBadgeText = badgeText;
        this.rightComponentMetaBadgeContext = badgeContext;
        this.rightComponentMetaBadgeType = badgeType;
        this.rightComponentMetaBadgeIsMuted = badgeIsMuted;
        this.rightComponentMetaBadgeIcon = badgeIcon;
        this.rightComponentMetaBadgeIconPosition = badgeIconPosition;
        if (this.rightComponentType == 8) {
            bsO5Vo();
        }
    }

    public final void setRightComponentRadio(boolean checked) {
        this.rightComponentRadioChecked = checked;
        if (this.rightComponentType == 2) {
            bsO5Vo();
        }
    }

    public final void setRightComponentToggle(boolean checked) {
        this.rightComponentToggleChecked = checked;
        if (this.rightComponentType == 4) {
            bsO5Vo();
        }
    }

    public final void setRightView(View view) {
        this.rightContainer.removeAllViews();
        this.rightView = view;
        if (view != null) {
            this.rightContainer.addView(view);
            gA0EO(this.rightViewAlignment);
        }
        ceTXybVl();
    }

    public final void setRightViewAlignment(int alignment) {
        this.rightViewAlignment = alignment;
        gA0EO(alignment);
    }

    public final void setSecondaryText(String text) {
        this.secondaryTextView.setText(text);
        this.secondaryTextView.setVisibility(text == null || text.length() == 0 ? 8 : 0);
        wtGiK9b();
    }

    public final void setSeparatorVisible(boolean visible) {
        this.showSeparator = visible;
        PaytmSeparatorV3 paytmSeparatorV3 = this.separator;
        if (paytmSeparatorV3 != null) {
            paytmSeparatorV3.setVisibility(visible ? 0 : 8);
        }
        post(new Runnable() { // from class: dd.B7jyquGm
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.sMxPLer();
            }
        });
        if (visible) {
            post(new Runnable() { // from class: dd.IGWlX
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.z3luKc();
                }
            });
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void z3luKc() {
        PaytmSeparatorV3 paytmSeparatorV3 = this.separator;
        if (paytmSeparatorV3 != null) {
            ViewGroup.LayoutParams layoutParams = paytmSeparatorV3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.q1ORKN = 0;
            layoutParams2.rjljd6i = -1;
            layoutParams2.oyaOvpOs = this.textContainer.getId();
            layoutParams2.bsO5Vo = 0;
            layoutParams2.setMarginStart(0);
            layoutParams2.setMarginEnd(0);
            paytmSeparatorV3.setLayoutParams(layoutParams2);
            paytmSeparatorV3.setVisibility(this.showSeparator ? 0 : 8);
            paytmSeparatorV3.bringToFront();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaytmListItemView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public PaytmListItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.leftComponentAvatarType = 1;
        this.rightComponentBadgeText = "";
        this.rightComponentButtonText = "";
        this.rightComponentButtonType = 2;
        this.rightComponentLegendStatusText = "";
        this.rightComponentMetaText = "";
        this.rightComponentMetaBadgeText = "";
        this.rightComponentDetailText = "";
        this.rightComponentDetailMetaText = "";
        ViewGroup.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        setMinHeight(c1pvtY(72));
        setLayoutParams(layoutParams);
        post(new Runnable() { // from class: dd.CadWAic
            @Override // java.lang.Runnable
            public final void run() {
                PaytmListItemView.jAM6dcNA(this.njNibPNp);
            }
        });
        PaytmSeparatorV3 paytmSeparatorV3 = new PaytmSeparatorV3(context, null, 2, null);
        paytmSeparatorV3.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, c1pvtY(1));
        layoutParams2.q1ORKN = 0;
        paytmSeparatorV3.setLayoutParams(layoutParams2);
        this.separator = paytmSeparatorV3;
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        constraintLayout.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -1);
        layoutParams3.oyaOvpOs = 0;
        layoutParams3.rjljd6i = 0;
        layoutParams3.q1ORKN = 0;
        layoutParams3.setMarginStart(c1pvtY(12));
        constraintLayout.setLayoutParams(layoutParams3);
        this.leftContainer = constraintLayout;
        ConstraintLayout constraintLayout2 = new ConstraintLayout(context);
        constraintLayout2.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -1);
        layoutParams4.bsO5Vo = 0;
        layoutParams4.rjljd6i = 0;
        layoutParams4.q1ORKN = 0;
        layoutParams4.setMarginEnd(c1pvtY(14));
        constraintLayout2.setLayoutParams(layoutParams4);
        this.rightContainer = constraintLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(View.generateViewId());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams5.rtsRj = constraintLayout.getId();
        layoutParams5.n84TFkA9 = constraintLayout2.getId();
        layoutParams5.rjljd6i = 0;
        layoutParams5.q1ORKN = 0;
        layoutParams5.setMarginStart(c1pvtY(12));
        layoutParams5.setMarginEnd(c1pvtY(12));
        linearLayout.setLayoutParams(layoutParams5);
        this.textContainer = linearLayout;
        addView(constraintLayout);
        addView(constraintLayout2);
        addView(linearLayout);
        addView(this.separator);
        PaytmSeparatorV3 paytmSeparatorV4 = this.separator;
        if (paytmSeparatorV4 != null) {
            ViewGroup.LayoutParams layoutParams6 = paytmSeparatorV4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams6;
            layoutParams7.oyaOvpOs = constraintLayout.getId();
            layoutParams7.bsO5Vo = 0;
            layoutParams7.q1ORKN = 0;
            layoutParams7.setMarginStart(c1pvtY(12) + c1pvtY(12));
            layoutParams7.setMarginEnd(0);
            paytmSeparatorV4.setLayoutParams(layoutParams7);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setId(View.generateViewId());
        paytmTextView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        paytmTextView.setEllipsize(truncateAt);
        paytmTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        paytmTextView.setTextAppearance(Lx1jI.Title4_Medium_V3);
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        int i11 = AAnYcst.textNeutralStrong;
        paytmTextView.setTextColor(xbU7b.eLbhX59K(paytmTextView, i11));
        this.primaryTextView = paytmTextView;
        ImageView imageView = new ImageView(context);
        imageView.setId(View.generateViewId());
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(c1pvtY(20), c1pvtY(20));
        layoutParams8.setMarginStart(c1pvtY(8));
        layoutParams8.gravity = 16;
        imageView.setLayoutParams(layoutParams8);
        imageView.setVisibility(8);
        this.primaryIconView = imageView;
        PaytmTextView paytmTextView2 = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView2.setId(View.generateViewId());
        paytmTextView2.setMaxLines(4);
        paytmTextView2.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.topMargin = c1pvtY(4);
        paytmTextView2.setLayoutParams(layoutParams9);
        paytmTextView2.setTextAppearance(Lx1jI.Body_Regular);
        paytmTextView2.setTextColor(xbU7b.eLbhX59K(paytmTextView2, i11));
        this.secondaryTextView = paytmTextView2;
        linearLayout2.addView(paytmTextView);
        linearLayout2.addView(imageView);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(paytmTextView2);
        eTQUrp();
        post(new Runnable() { // from class: dd.MkXy0K3
            @Override // java.lang.Runnable
            public final void run() {
                PaytmListItemView.rtsRj(this.njNibPNp);
            }
        });
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Bv3FS.PaytmListItemView, i10, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            oyaOvpOs(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
