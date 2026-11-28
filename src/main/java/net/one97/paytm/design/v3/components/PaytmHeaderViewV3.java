package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Pc.W7Cnq5;
import Yc.N1vNRFSd;
import Yc.XbU7b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.design.v3.components.PaytmHeaderViewV3;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\bG\b\u0007\u0018\u0000 ù\u00012\u00020\u0001:\u0002ú\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ!\u0010\u0013\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b!\u0010\u0018J\u0017\u0010#\u001a\u00020\n2\b\b\u0001\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010\fJ\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u000f¢\u0006\u0004\b%\u0010\u001bJ\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00020\u001c¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\b¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u0010-J\u0017\u00102\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b2\u0010\u0018J\u0017\u00103\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b3\u0010\u0018J\u0015\u00105\u001a\u00020\n2\u0006\u00104\u001a\u00020\b¢\u0006\u0004\b5\u0010\fJ\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\u001c¢\u0006\u0004\b9\u0010\u001fJ\u0017\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010\fJ\u0019\u0010=\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b=\u0010\u001bJ\u0019\u0010>\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b>\u0010\u001bJ!\u0010B\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010A\u001a\u00020\bH\u0017¢\u0006\u0004\bB\u0010CJ+\u0010B\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010A\u001a\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010DH\u0017¢\u0006\u0004\bB\u0010FJ\u0017\u0010I\u001a\u00020\n2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u0019\u0010B\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bB\u0010KJ#\u0010B\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bB\u0010LJ)\u0010B\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010OJ\u0019\u0010Q\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bQ\u0010KJ\u000f\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u00107J\u0017\u0010S\u001a\u00020\n2\u0006\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bS\u0010\fJ\u001f\u0010V\u001a\u00020\n2\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\bH\u0016¢\u0006\u0004\bV\u0010WJ\u0019\u0010X\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bX\u0010KJ\u001f\u0010Y\u001a\u00020\n2\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\bH\u0016¢\u0006\u0004\bY\u0010WJ\u0017\u0010[\u001a\u00020\n2\u0006\u0010Z\u001a\u00020\bH\u0016¢\u0006\u0004\b[\u0010\fJ\u0019\u0010^\u001a\u00020\n2\b\u0010]\u001a\u0004\u0018\u00010\\H\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\n2\u0006\u0010`\u001a\u00020\bH\u0016¢\u0006\u0004\ba\u0010\fJ\u0017\u0010c\u001a\u00020\n2\u0006\u0010b\u001a\u00020\bH\u0016¢\u0006\u0004\bc\u0010\fJ\u000f\u0010d\u001a\u00020\nH\u0002¢\u0006\u0004\bd\u00107J\u000f\u0010e\u001a\u00020\nH\u0002¢\u0006\u0004\be\u00107J#\u0010h\u001a\u00020\n2\b\u0010f\u001a\u0004\u0018\u00010\u000f2\b\u0010g\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bh\u0010\u0014J\u000f\u0010i\u001a\u00020\nH\u0002¢\u0006\u0004\bi\u00107J\u000f\u0010j\u001a\u00020\nH\u0002¢\u0006\u0004\bj\u00107J\u000f\u0010k\u001a\u00020\nH\u0002¢\u0006\u0004\bk\u00107J\u0019\u0010l\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bl\u0010\u001bJ\u0019\u0010m\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bm\u0010\u001bJ\u000f\u0010n\u001a\u00020\nH\u0002¢\u0006\u0004\bn\u00107J\u0017\u0010p\u001a\u00020\n2\u0006\u0010o\u001a\u00020\u001cH\u0002¢\u0006\u0004\bp\u0010\u001fJ\u000f\u0010q\u001a\u00020\nH\u0002¢\u0006\u0004\bq\u00107J\u0017\u0010t\u001a\u00020\n2\u0006\u0010s\u001a\u00020rH\u0002¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020\n2\u0006\u0010v\u001a\u00020rH\u0002¢\u0006\u0004\bw\u0010uJ\u000f\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\nH\u0002¢\u0006\u0004\b{\u00107J\u0019\u0010}\u001a\u00020\b2\b\b\u0002\u0010|\u001a\u00020\u001cH\u0002¢\u0006\u0004\b}\u0010~J\u001b\u0010\u0081\u0001\u001a\u00020\n2\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0083\u0001\u00107J\u0011\u0010\u0084\u0001\u001a\u00020xH\u0002¢\u0006\u0005\b\u0084\u0001\u0010zJ\u0011\u0010\u0085\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0085\u0001\u00107J\u0011\u0010\u0086\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0086\u0001\u00107J\u0011\u0010\u0087\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0087\u0001\u00107J\u0011\u0010\u0088\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0088\u0001\u00107J\u0019\u0010\u0089\u0001\u001a\u00020\n2\u0006\u00108\u001a\u00020\u001cH\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u001fJ\u001a\u0010\u008b\u0001\u001a\u00020\n2\u0007\u0010\u008a\u0001\u001a\u00020\u0015H\u0002¢\u0006\u0005\b\u008b\u0001\u0010\u0018J\u0011\u0010\u008c\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u008c\u0001\u00107J\u001a\u0010\u008d\u0001\u001a\u00020G2\u0006\u0010P\u001a\u00020?H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001a\u0010\u008f\u0001\u001a\u00020\u001c2\u0006\u0010P\u001a\u00020?H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001f\u0010\u0094\u0001\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0005\b\u0093\u0001\u0010/R\u001f\u0010\u0097\u0001\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0095\u0001\u0010\u0092\u0001\u001a\u0005\b\u0096\u0001\u0010/R \u0010\u009b\u0001\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0092\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R \u0010\u009e\u0001\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u0092\u0001\u001a\u0006\b\u009d\u0001\u0010\u009a\u0001R \u0010¡\u0001\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0092\u0001\u001a\u0006\b \u0001\u0010\u009a\u0001R \u0010¤\u0001\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¢\u0001\u0010\u0092\u0001\u001a\u0006\b£\u0001\u0010\u009a\u0001R\u001f\u0010§\u0001\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¥\u0001\u0010\u0092\u0001\u001a\u0005\b¦\u0001\u0010/R\u001f\u0010ª\u0001\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¨\u0001\u0010\u0092\u0001\u001a\u0005\b©\u0001\u0010/R\u001f\u0010\u00ad\u0001\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b«\u0001\u0010\u0092\u0001\u001a\u0005\b¬\u0001\u0010/R\u001f\u0010°\u0001\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b®\u0001\u0010\u0092\u0001\u001a\u0005\b¯\u0001\u0010/R\u001f\u0010³\u0001\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b±\u0001\u0010\u0092\u0001\u001a\u0005\b²\u0001\u0010(R!\u0010¸\u0001\u001a\u00030´\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0001\u0010\u0092\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R \u0010¼\u0001\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0001\u0010\u0092\u0001\u001a\u0006\bº\u0001\u0010»\u0001R \u0010¿\u0001\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b½\u0001\u0010\u0092\u0001\u001a\u0006\b¾\u0001\u0010»\u0001R \u0010Â\u0001\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÀ\u0001\u0010\u0092\u0001\u001a\u0006\bÁ\u0001\u0010»\u0001R \u0010Å\u0001\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÃ\u0001\u0010\u0092\u0001\u001a\u0006\bÄ\u0001\u0010»\u0001R \u0010É\u0001\u001a\u00020\u007f8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÆ\u0001\u0010\u0092\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R \u0010Ì\u0001\u001a\u00020\u007f8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÊ\u0001\u0010\u0092\u0001\u001a\u0006\bË\u0001\u0010È\u0001R \u0010Ð\u0001\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÍ\u0001\u0010\u0092\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u001b\u0010Ó\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001a\u00101\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Ò\u0001R\u0018\u0010o\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010Ù\u0001\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u0019\u0010Û\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Ö\u0001R\u001b\u0010Ý\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ò\u0001R\u001a\u0010f\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u001b\u0010á\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010ß\u0001R\u001b\u0010ã\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ß\u0001R\u001b\u0010å\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010Ò\u0001R\u0019\u0010è\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0017\u0010ê\u0001\u001a\u00020\b8\u0002X\u0082D¢\u0006\b\n\u0006\bé\u0001\u0010ç\u0001R\u0019\u0010ì\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ç\u0001R\u0019\u0010î\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010Ö\u0001R\u0019\u0010ñ\u0001\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u0019\u0010ó\u0001\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bò\u0001\u0010ð\u0001R\u001f\u0010g\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bô\u0001\u0010\u0092\u0001\u001a\u0006\bõ\u0001\u0010Ï\u0001R \u0010ø\u0001\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bö\u0001\u0010\u0092\u0001\u001a\u0006\b÷\u0001\u0010»\u0001¨\u0006û\u0001"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmHeaderViewV3;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "type", "", "setHeaderTypeValue", "(I)V", "avatarSize", "setAvatarSize", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/widget/ImageView;", "titleIcon", "setTitleIcon", "(Landroid/graphics/drawable/Drawable;Landroid/widget/ImageView;)V", "", "initials", "setInitials", "(Ljava/lang/String;)V", "drawableRes", "setAvatarDrawableResource", "(Landroid/graphics/drawable/Drawable;)V", "", "isVisible", "setTitleIconVisibility", "(Z)V", "text", "setActionTextView", "logoResId", "setHeaderLogoType", "resId", "setLogo", "Lnet/one97/paytm/design/v3/components/PaytmToolbarV3;", "getToolbar", "()Lnet/one97/paytm/design/v3/components/PaytmToolbarV3;", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getisExtended", "()Z", "getHeaderTypeValue", "()I", "getTitleIconVisibility", "title", "setTitle", "setSubtitle", "avatarType", "setAvatarType", "akPTh9t", "()V", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setDarkTheme", "color", "setBackgroundColor", "background", "setBackground", "setBackgroundDrawable", "Landroid/view/View;", "child", "index", "addView", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "", "elevation", "setElevation", "(F)V", "(Landroid/view/View;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", SFConstants.VIEW, "removeView", "removeAllViews", "removeViewAt", "start", "count", "removeViews", "(II)V", "removeViewInLayout", "removeViewsInLayout", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "minHeight", "setMinimumHeight", "minWidth", "setMinimumWidth", "htsFy", "gOqrBax", "titleIconDrawable", "titleImageView", "baBvqf", "dhljW", "ydGaB1bU", "pIeOLUO0", "yiLiUsMh", "rrOpSI", "pXVfQS", "isExtended", "setExtended", "eTQUrp", "Lnet/one97/paytm/design/element/PaytmTextView;", "titleTextView", "d3penA", "(Lnet/one97/paytm/design/element/PaytmTextView;)V", "subtitleTextView", "ceTXybVl", "Landroidx/constraintlayout/widget/ConstraintLayout;", "z3luKc", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "mK94T", "isDefaultAvatar", "fIz14cTt", "(Z)I", "Lnet/one97/paytm/design/v3/components/PaytmAvatarViewV3;", "avatarView", "setDataBasedOnType", "(Lnet/one97/paytm/design/v3/components/PaytmAvatarViewV3;)V", "ax4dV", "egsKh", "getUserLayout", "wtGiK9b", "oqgjooY", "nyeBEo", "yRhi0ouT", "hexColor", "hOK23P5", "jdF33N", "m7KrVcu", "(Landroid/view/View;)F", "jNLC3lHE", "(Landroid/view/View;)Z", "njNibPNp", "Lkotlin/Lazy;", "getTextAppearanceTitle3Bold", "textAppearanceTitle3Bold", "vo5p9AUA", "getTextAppearanceTitleBodyMedium", "textAppearanceTitleBodyMedium", "gmzPK", "getTitleTextColorDark", "()Landroid/content/res/ColorStateList;", "titleTextColorDark", "zYD7SXW6", "getSubtitleTextColorDark", "subtitleTextColorDark", "xINpNt2d", "getTitleTextColorLight", "titleTextColorLight", "fdmP9GD", "getSubtitleTextColorLight", "subtitleTextColorLight", "vskcqLTQ", "getHeaderPadding", "headerPadding", "pz7TsV", "getTextAppearanceBodySemiBold", "textAppearanceBodySemiBold", "dNE3s", "getTextAppearanceSubtextRegular", "textAppearanceSubtextRegular", "i2VlO", "getTextAppearanceSubtextMedium", "textAppearanceSubtextMedium", "zigsCJW", "getPaytmToolbar", "paytmToolbar", "Landroid/widget/ScrollView;", "ca3iT", "getExtendedLayoutScrollView", "()Landroid/widget/ScrollView;", "extendedLayoutScrollView", "bBHqyf", "getTitleCollapsedTv", "()Lnet/one97/paytm/design/element/PaytmTextView;", "titleCollapsedTv", "xnFvJEz", "getSubtitleCollapsedTv", "subtitleCollapsedTv", "cOkM2", "getDefaultTitleTv", "defaultTitleTv", "sRtu3PUY", "getDefaultSubtitleTv", "defaultSubtitleTv", "ytgMq", "getAvatar", "()Lnet/one97/paytm/design/v3/components/PaytmAvatarViewV3;", "avatar", "lw3QOa", "getDefaultAvatar", "defaultAvatar", "qLTwSRg", "getLogoView", "()Landroid/widget/ImageView;", "logoView", "kEFka3", "Ljava/lang/String;", "subtitle", "nhkrxQ", "gzG2nSGx", "Z", "aunfN", "Landroid/view/View;", "userLayout", "lxTJQA", "darkTheme", "c7YX1WU9", "action", "unpHX", "Landroid/graphics/drawable/Drawable;", "jac3rpKK", "avatarDrawable", "egwiL", "headerLogoDrawable", "hPPIn", "profileInitials", "tEbMphw", "I", "currentAvatarType", "vzUOf", "currentAvatarState", "tsE7SX", "headerType", "rNBr2J6", "shouldShowTitleIcon", "gWHlGdCk", "Landroidx/constraintlayout/widget/ConstraintLayout;", "contentLayout", "mmRtg", "extendedContainer", "iAc5tE", "getTitleImageView", "jjhZYMmG", "getActionTextView", "actionTextView", "xDFeab8G", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmHeaderViewV3 extends LinearLayout {
    public static final int qfNLGfG = 0;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public View userLayout;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy titleCollapsedTv;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String action;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy defaultTitleTv;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy extendedLayoutScrollView;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy textAppearanceSubtextRegular;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public Drawable headerLogoDrawable;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy subtitleTextColorLight;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public ConstraintLayout contentLayout;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy titleTextColorDark;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean isExtended;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public String profileInitials;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy textAppearanceSubtextMedium;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public final Lazy titleImageView;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public Drawable avatarDrawable;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public final Lazy actionTextView;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String subtitle;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy defaultAvatar;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public boolean darkTheme;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public ConstraintLayout extendedContainer;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy textAppearanceTitle3Bold;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy textAppearanceBodySemiBold;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy logoView;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public boolean shouldShowTitleIcon;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy defaultSubtitleTv;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public int currentAvatarType;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public int headerType;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Drawable titleIconDrawable;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy textAppearanceTitleBodyMedium;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy headerPadding;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final int currentAvatarState;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy titleTextColorLight;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy subtitleCollapsedTv;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy avatar;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy subtitleTextColorDark;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy paytmToolbar;
    public static final int kTQyJgB = 8;
    public static final int iKLSkMU1 = 1;
    public static final int pl7gz = 2;
    public static final int dUMDR3 = 3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderViewV3(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.textAppearanceTitle3Bold = LazyKt.lazy(new Function0() { // from class: dd.HTDmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderViewV3.e13FQ6(this.njNibPNp));
            }
        });
        this.textAppearanceTitleBodyMedium = LazyKt.lazy(new Function0() { // from class: dd.OhhnIqrf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderViewV3.ajI4U(this.njNibPNp));
            }
        });
        this.titleTextColorDark = LazyKt.lazy(new Function0() { // from class: dd.HUwff
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.pGHyP(this.njNibPNp);
            }
        });
        this.subtitleTextColorDark = LazyKt.lazy(new Function0() { // from class: dd.LzHtV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.oFBLnx7(this.njNibPNp);
            }
        });
        this.titleTextColorLight = LazyKt.lazy(new Function0() { // from class: dd.ANa7XE
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.zgyCN88q(this.njNibPNp);
            }
        });
        this.subtitleTextColorLight = LazyKt.lazy(new Function0() { // from class: dd.CpUzy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.gbFHS2(this.njNibPNp);
            }
        });
        this.headerPadding = LazyKt.lazy(new Function0() { // from class: dd.IvVqPzQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderViewV3.bzHsCEa(this.njNibPNp));
            }
        });
        this.textAppearanceBodySemiBold = LazyKt.lazy(new Function0() { // from class: dd.PI2oT3rO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderViewV3.supclA(this.njNibPNp));
            }
        });
        this.textAppearanceSubtextRegular = LazyKt.lazy(new Function0() { // from class: dd.IGmZk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderViewV3.qCP0O(this.njNibPNp));
            }
        });
        this.textAppearanceSubtextMedium = LazyKt.lazy(new Function0() { // from class: dd.FtzTzIH2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderViewV3.cn2fu(this.njNibPNp));
            }
        });
        this.paytmToolbar = LazyKt.lazy(new Function0() { // from class: dd.GJpNs6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.wZvYQ(context, this);
            }
        });
        this.extendedLayoutScrollView = LazyKt.lazy(new Function0() { // from class: dd.EfnyevO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.aNB31q(context);
            }
        });
        this.titleCollapsedTv = LazyKt.lazy(new Function0() { // from class: dd.FOuNY
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.iQPti(context, this);
            }
        });
        this.subtitleCollapsedTv = LazyKt.lazy(new Function0() { // from class: dd.C7hy1o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.zlPyDfl(context, this);
            }
        });
        this.defaultTitleTv = LazyKt.lazy(new Function0() { // from class: dd.MNBnd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.sgXstV(context, this);
            }
        });
        this.defaultSubtitleTv = LazyKt.lazy(new Function0() { // from class: dd.XaeRKn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.myMyVU(context, this);
            }
        });
        this.avatar = LazyKt.lazy(new Function0() { // from class: dd.F2eIDhA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.fk0tr(context, this);
            }
        });
        this.defaultAvatar = LazyKt.lazy(new Function0() { // from class: dd.ZIAa4n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.f4bPf(context, this);
            }
        });
        this.logoView = LazyKt.lazy(new Function0() { // from class: dd.FjjWA4N
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.kOOHmYh(context);
            }
        });
        this.currentAvatarType = -1;
        int i10 = qfNLGfG;
        this.headerType = i10;
        this.titleImageView = LazyKt.lazy(new Function0() { // from class: dd.Ctz0A
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.rCZ0V(context);
            }
        });
        this.actionTextView = LazyKt.lazy(new Function0() { // from class: dd.MCUSO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderViewV3.eImdmIyv(context, this);
            }
        });
        setOrientation(1);
        super.addView(getPaytmToolbar());
        eTQUrp();
        int[] PaytmHeaderV3 = Bv3FS.PaytmHeaderV3;
        Intrinsics.checkNotNullExpressionValue(PaytmHeaderV3, "PaytmHeaderV3");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmHeaderV3, 0, 0);
        this.title = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmHeaderV3_title);
        this.subtitle = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmHeaderV3_subtitle);
        this.darkTheme = typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmHeaderV3_dark, false);
        this.action = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmHeaderV3_action);
        this.titleIconDrawable = typedArrayObtainStyledAttributes.getDrawable(Bv3FS.PaytmHeaderV3_headerTitleIcon);
        this.headerType = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmHeaderV3_headerType, i10);
        this.currentAvatarType = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmHeaderV3_headerAvatarType, -1);
        this.avatarDrawable = typedArrayObtainStyledAttributes.getDrawable(Bv3FS.PaytmHeaderV3_avatarDrawable);
        this.headerLogoDrawable = typedArrayObtainStyledAttributes.getDrawable(Bv3FS.PaytmHeaderV3_headerLogoDrawable);
        this.profileInitials = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmHeaderV3_profileInitials);
        pXVfQS();
        htsFy();
        String str = this.title;
        if (str != null) {
            setTitle(str);
        }
        String string = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmHeaderDefault_subtitle);
        if (string != null) {
            setSubtitle(string);
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.background}, 0, 0);
        if (typedArrayObtainStyledAttributes2.getDrawable(0) == null) {
            super.setBackgroundColor(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.backgroundNeutralInverse));
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    public static final ScrollView aNB31q(Context context) {
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setNestedScrollingEnabled(false);
        scrollView.setOverScrollMode(2);
        return scrollView;
    }

    public static final int ajI4U(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderViewV3, AAnYcst.paytmTextAppearanceBodyMedium);
    }

    public static final void asrpyB(PaytmHeaderViewV3 paytmHeaderViewV3, RFQ3AA8 rfq3aa8, View view) {
        if (paytmHeaderViewV3.getDefaultSubtitleTv().getLineCount() > 1 || paytmHeaderViewV3.getDefaultTitleTv().getLineCount() > 1) {
            rfq3aa8.rtsRj(view.getId(), 3, paytmHeaderViewV3.getDefaultSubtitleTv().getId(), 4);
        } else {
            rfq3aa8.rtsRj(view.getId(), 3, paytmHeaderViewV3.getDefaultAvatar().getId(), 4);
        }
        ConstraintLayout constraintLayout = paytmHeaderViewV3.extendedContainer;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
            constraintLayout = null;
        }
        rfq3aa8.rjljd6i(constraintLayout);
    }

    public static final int bzHsCEa(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmHeaderViewV3, AAnYcst.headerPadding);
    }

    public static final int cn2fu(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderViewV3, AAnYcst.paytmTextAppearanceSubTextMedium);
    }

    public static final int e13FQ6(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderViewV3, AAnYcst.paytmTextAppearanceTitle3Bold);
    }

    public static final PaytmTextView eImdmIyv(Context context, PaytmHeaderViewV3 paytmHeaderViewV3) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setId(View.generateViewId());
        paytmTextView.setSingleLine();
        paytmTextView.setMaxLines(1);
        paytmTextView.setEllipsize(TextUtils.TruncateAt.END);
        paytmTextView.setTextAppearance(context, paytmHeaderViewV3.getTextAppearanceSubtextMedium());
        paytmTextView.setTextSize(12.0f);
        paytmTextView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, Yc.RFQ3AA8.eszJ2B0a.zDWsfFRp(context, AAnYcst.textPrimaryMedium)));
        paytmTextView.setVisibility(8);
        return paytmTextView;
    }

    public static final PaytmAvatarViewV3 f4bPf(Context context, PaytmHeaderViewV3 paytmHeaderViewV3) {
        PaytmAvatarViewV3 paytmAvatarViewV3 = new PaytmAvatarViewV3(context, null, 2, null);
        paytmAvatarViewV3.setId(View.generateViewId());
        paytmAvatarViewV3.setAvatarStyle(paytmHeaderViewV3.currentAvatarType, paytmHeaderViewV3.fIz14cTt(true), paytmHeaderViewV3.currentAvatarState);
        return paytmAvatarViewV3;
    }

    public static final PaytmAvatarViewV3 fk0tr(Context context, PaytmHeaderViewV3 paytmHeaderViewV3) {
        PaytmAvatarViewV3 paytmAvatarViewV3 = new PaytmAvatarViewV3(context, null, 2, null);
        paytmAvatarViewV3.setId(View.generateViewId());
        paytmAvatarViewV3.setAvatarStyle(paytmHeaderViewV3.currentAvatarType, paytmAvatarViewV3.getAvatarSize(), paytmHeaderViewV3.currentAvatarState);
        return paytmAvatarViewV3;
    }

    public static final void gA0EO(PaytmHeaderViewV3 paytmHeaderViewV3, View view, int i10, int i11, int i12, int i13) {
        paytmHeaderViewV3.getTitleCollapsedTv().setAlpha(1.0f - paytmHeaderViewV3.m7KrVcu(paytmHeaderViewV3.getDefaultTitleTv()));
        paytmHeaderViewV3.getSubtitleCollapsedTv().setAlpha(1.0f - paytmHeaderViewV3.m7KrVcu(paytmHeaderViewV3.getDefaultTitleTv()));
        paytmHeaderViewV3.getAvatar().setAlpha(1.0f - paytmHeaderViewV3.m7KrVcu(paytmHeaderViewV3.getDefaultTitleTv()));
        paytmHeaderViewV3.getActionTextView().setAlpha(1.0f - paytmHeaderViewV3.m7KrVcu(paytmHeaderViewV3.getDefaultTitleTv()));
        paytmHeaderViewV3.getTitleImageView().setAlpha(1.0f - paytmHeaderViewV3.m7KrVcu(paytmHeaderViewV3.getDefaultTitleTv()));
    }

    public static final ColorStateList gbFHS2(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderViewV3, AAnYcst.textLightMediumEmphasis));
    }

    private final PaytmTextView getActionTextView() {
        return (PaytmTextView) this.actionTextView.getValue();
    }

    private final PaytmAvatarViewV3 getAvatar() {
        return (PaytmAvatarViewV3) this.avatar.getValue();
    }

    private final PaytmAvatarViewV3 getDefaultAvatar() {
        return (PaytmAvatarViewV3) this.defaultAvatar.getValue();
    }

    private final PaytmTextView getDefaultSubtitleTv() {
        return (PaytmTextView) this.defaultSubtitleTv.getValue();
    }

    private final PaytmTextView getDefaultTitleTv() {
        return (PaytmTextView) this.defaultTitleTv.getValue();
    }

    private final ScrollView getExtendedLayoutScrollView() {
        return (ScrollView) this.extendedLayoutScrollView.getValue();
    }

    private final int getHeaderPadding() {
        return ((Number) this.headerPadding.getValue()).intValue();
    }

    private final ImageView getLogoView() {
        return (ImageView) this.logoView.getValue();
    }

    private final PaytmToolbarV3 getPaytmToolbar() {
        return (PaytmToolbarV3) this.paytmToolbar.getValue();
    }

    private final PaytmTextView getSubtitleCollapsedTv() {
        return (PaytmTextView) this.subtitleCollapsedTv.getValue();
    }

    private final ColorStateList getSubtitleTextColorDark() {
        return (ColorStateList) this.subtitleTextColorDark.getValue();
    }

    private final ColorStateList getSubtitleTextColorLight() {
        return (ColorStateList) this.subtitleTextColorLight.getValue();
    }

    private final int getTextAppearanceBodySemiBold() {
        return ((Number) this.textAppearanceBodySemiBold.getValue()).intValue();
    }

    private final int getTextAppearanceSubtextMedium() {
        return ((Number) this.textAppearanceSubtextMedium.getValue()).intValue();
    }

    private final int getTextAppearanceSubtextRegular() {
        return ((Number) this.textAppearanceSubtextRegular.getValue()).intValue();
    }

    private final int getTextAppearanceTitle3Bold() {
        return ((Number) this.textAppearanceTitle3Bold.getValue()).intValue();
    }

    private final int getTextAppearanceTitleBodyMedium() {
        return ((Number) this.textAppearanceTitleBodyMedium.getValue()).intValue();
    }

    private final PaytmTextView getTitleCollapsedTv() {
        return (PaytmTextView) this.titleCollapsedTv.getValue();
    }

    private final ImageView getTitleImageView() {
        return (ImageView) this.titleImageView.getValue();
    }

    private final ColorStateList getTitleTextColorDark() {
        return (ColorStateList) this.titleTextColorDark.getValue();
    }

    private final ColorStateList getTitleTextColorLight() {
        return (ColorStateList) this.titleTextColorLight.getValue();
    }

    private final void getUserLayout() {
        if (this.userLayout == null) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
            if (getChildCount() <= 1) {
                this.userLayout = null;
                return;
            }
            View childAt = getChildAt(1);
            if ((childAt instanceof LinearLayout) && ((LinearLayout) childAt).getId() == 0) {
                this.userLayout = null;
            } else {
                this.userLayout = childAt;
            }
        }
    }

    public static final PaytmTextView iQPti(Context context, PaytmHeaderViewV3 paytmHeaderViewV3) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmHeaderViewV3.d3penA(paytmTextView);
        return paytmTextView;
    }

    public static final void k1RnCK1W(PaytmHeaderViewV3 paytmHeaderViewV3, RFQ3AA8 rfq3aa8, View view) {
        if (paytmHeaderViewV3.getDefaultTitleTv().getLineCount() > 1 || paytmHeaderViewV3.getDefaultSubtitleTv().getLineCount() > 1) {
            rfq3aa8.rtsRj(view.getId(), 3, paytmHeaderViewV3.getDefaultTitleTv().getId(), 4);
        } else {
            rfq3aa8.rtsRj(view.getId(), 3, paytmHeaderViewV3.getDefaultAvatar().getId(), 4);
        }
    }

    public static final ImageView kOOHmYh(Context context) {
        ImageView imageView = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        return imageView;
    }

    public static final PaytmTextView myMyVU(Context context, PaytmHeaderViewV3 paytmHeaderViewV3) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        paytmTextView.setPadding(0, W7Cnq5.aXYSYCVY(paytmHeaderViewV3, LNd998w.dimen_04), 0, 0);
        paytmTextView.setTextAppearance(context, N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderViewV3, AAnYcst.paytmTextAppearanceBodyMedium));
        paytmTextView.setTextColor(ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderViewV3, AAnYcst.textNeutralMedium)));
        paytmTextView.setMaxLines(4);
        paytmTextView.setEllipsize(TextUtils.TruncateAt.END);
        paytmTextView.setSingleLine(false);
        return paytmTextView;
    }

    public static final ColorStateList oFBLnx7(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderViewV3, AAnYcst.textNeutralMedium));
    }

    public static final ColorStateList pGHyP(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderViewV3, AAnYcst.textNeutralStrong));
    }

    public static final int qCP0O(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderViewV3, AAnYcst.paytmTextAppearanceSubTextRegular);
    }

    public static final ImageView rCZ0V(Context context) {
        ImageView imageView = new ImageView(context);
        imageView.setId(View.generateViewId());
        int i10 = LNd998w.dimen_16;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(W7Cnq5.aXYSYCVY(imageView, i10), W7Cnq5.aXYSYCVY(imageView, i10)));
        imageView.setVisibility(8);
        return imageView;
    }

    public static /* synthetic */ int sVizei(PaytmHeaderViewV3 paytmHeaderViewV3, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return paytmHeaderViewV3.fIz14cTt(z10);
    }

    private final void setDataBasedOnType(PaytmAvatarViewV3 avatarView) {
        int i10 = this.currentAvatarType;
        if (i10 == 0) {
            String str = this.profileInitials;
            if (str != null) {
                avatarView.setInitials(str);
                Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(str);
                avatarView.setInitialsBackgroundColor(((Number) pairZDWsfFRp.getFirst()).intValue());
                avatarView.setInitialsTextColor(((Number) pairZDWsfFRp.getSecond()).intValue());
            }
        } else if (i10 == 1 || i10 == 2 || i10 == 3) {
            avatarView.setAvatarIconDrawable(this.avatarDrawable);
        } else {
            akPTh9t();
        }
        if (this.currentAvatarType != -1) {
            avatarView.setVisibility(0);
        }
    }

    private final void setExtended(boolean isExtended) {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        this.isExtended = isExtended;
        String str = this.title;
        if (str == null || str.length() == 0) {
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Extended Header configuration without Title is not supported");
        }
        if (!isExtended) {
            oqgjooY();
            return;
        }
        ConstraintLayout constraintLayout = this.extendedContainer;
        if (constraintLayout != null) {
            ConstraintLayout constraintLayout2 = null;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                constraintLayout = null;
            }
            if (constraintLayout.getParent() != null) {
                ConstraintLayout constraintLayout3 = this.extendedContainer;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                    constraintLayout3 = null;
                }
                ViewParent parent = constraintLayout3.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    ConstraintLayout constraintLayout4 = this.extendedContainer;
                    if (constraintLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                    } else {
                        constraintLayout2 = constraintLayout4;
                    }
                    viewGroup.removeView(constraintLayout2);
                }
            }
        }
        getExtendedLayoutScrollView().removeAllViews();
        mK94T();
        jdF33N();
    }

    public static final PaytmTextView sgXstV(Context context, PaytmHeaderViewV3 paytmHeaderViewV3) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        paytmTextView.setTextAppearance(context, N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderViewV3, AAnYcst.paytmTextAppearanceTitle3Bold));
        paytmTextView.setTextColor(ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderViewV3, AAnYcst.textNeutralStrong)));
        paytmTextView.setMaxLines(2);
        paytmTextView.setEllipsize(TextUtils.TruncateAt.END);
        paytmTextView.setSingleLine(false);
        return paytmTextView;
    }

    public static final int supclA(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderViewV3, AAnYcst.paytmTextAppearanceBodySemiBold);
    }

    public static final PaytmToolbarV3 wZvYQ(Context context, PaytmHeaderViewV3 paytmHeaderViewV3) {
        PaytmToolbarV3 paytmToolbarV3 = new PaytmToolbarV3(context, null, 0, 6, null);
        paytmToolbarV3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        paytmToolbarV3.setNavigationIconEnabled$design_release(true);
        paytmToolbarV3.setPaddingRelative(paytmHeaderViewV3.getHeaderPadding(), 0, paytmHeaderViewV3.getHeaderPadding(), 0);
        return paytmToolbarV3;
    }

    public static final ColorStateList zgyCN88q(PaytmHeaderViewV3 paytmHeaderViewV3) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderViewV3, AAnYcst.textUniversalStrong));
    }

    public static final PaytmTextView zlPyDfl(Context context, PaytmHeaderViewV3 paytmHeaderViewV3) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmHeaderViewV3.ceTXybVl(paytmTextView);
        return paytmTextView;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        if (this.subtitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child, index);
    }

    public final void akPTh9t() {
        getDefaultAvatar().setVisibility(8);
        getAvatar().setVisibility(8);
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    public final void ax4dV() {
        View view;
        try {
            if (getDefaultTitleTv().getId() == -1) {
                getDefaultTitleTv().setId(View.generateViewId());
            }
            if (getDefaultSubtitleTv().getId() == -1) {
                getDefaultSubtitleTv().setId(View.generateViewId());
            }
            if (getDefaultAvatar().getId() == -1) {
                getDefaultAvatar().setId(View.generateViewId());
            }
            View view2 = this.userLayout;
            if (view2 != null && view2.getId() == -1 && (view = this.userLayout) != null) {
                view.setId(View.generateViewId());
            }
            ConstraintLayout constraintLayout = this.extendedContainer;
            ConstraintLayout constraintLayout2 = null;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                constraintLayout = null;
            }
            if (constraintLayout.getId() == -1) {
                ConstraintLayout constraintLayout3 = this.extendedContainer;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                    constraintLayout3 = null;
                }
                constraintLayout3.setId(View.generateViewId());
            }
            final RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            ConstraintLayout constraintLayout4 = this.extendedContainer;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                constraintLayout4 = null;
            }
            rfq3aa8.mTWLV(constraintLayout4);
            if (this.currentAvatarType != -1) {
                rfq3aa8.rtsRj(getDefaultAvatar().getId(), 6, 0, 6);
                rfq3aa8.rtsRj(getDefaultAvatar().getId(), 3, 0, 3);
            }
            if (this.currentAvatarType != -1) {
                rfq3aa8.oyaOvpOs(getDefaultTitleTv().getId(), 6, getDefaultAvatar().getId(), 7, W7Cnq5.aXYSYCVY(this, LNd998w.dimen_8dp));
                rfq3aa8.rtsRj(getDefaultTitleTv().getId(), 3, getDefaultAvatar().getId(), 3);
            } else {
                rfq3aa8.rtsRj(getDefaultTitleTv().getId(), 6, 0, 6);
                rfq3aa8.rtsRj(getDefaultTitleTv().getId(), 3, 0, 3);
            }
            rfq3aa8.rtsRj(getDefaultSubtitleTv().getId(), 6, getDefaultTitleTv().getId(), 6);
            rfq3aa8.oyaOvpOs(getDefaultSubtitleTv().getId(), 3, getDefaultTitleTv().getId(), 4, W7Cnq5.aXYSYCVY(this, LNd998w.dimen_4dp));
            final View view3 = this.userLayout;
            if (view3 != null) {
                rfq3aa8.rtsRj(view3.getId(), 6, 0, 6);
                rfq3aa8.rtsRj(view3.getId(), 7, 0, 7);
                if (this.currentAvatarType != -1) {
                    String str = this.subtitle;
                    if (str == null || str.length() == 0) {
                        getDefaultSubtitleTv().post(new Runnable() { // from class: dd.IDClkQ0
                            @Override // java.lang.Runnable
                            public final void run() {
                                PaytmHeaderViewV3.k1RnCK1W(this.njNibPNp, rfq3aa8, view3);
                            }
                        });
                        ConstraintLayout constraintLayout5 = this.extendedContainer;
                        if (constraintLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                            constraintLayout5 = null;
                        }
                        rfq3aa8.rjljd6i(constraintLayout5);
                    } else {
                        getDefaultSubtitleTv().post(new Runnable() { // from class: dd.Wg91SLQ
                            @Override // java.lang.Runnable
                            public final void run() {
                                PaytmHeaderViewV3.asrpyB(this.njNibPNp, rfq3aa8, view3);
                            }
                        });
                    }
                } else {
                    String str2 = this.subtitle;
                    if (str2 == null || str2.length() == 0) {
                        rfq3aa8.rtsRj(view3.getId(), 3, getDefaultTitleTv().getId(), 4);
                    } else {
                        rfq3aa8.rtsRj(view3.getId(), 3, getDefaultSubtitleTv().getId(), 4);
                    }
                }
            }
            ConstraintLayout constraintLayout6 = this.extendedContainer;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
            } else {
                constraintLayout2 = constraintLayout6;
            }
            rfq3aa8.rjljd6i(constraintLayout2);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void baBvqf(Drawable titleIconDrawable, ImageView titleImageView) {
        if (this.headerType != pl7gz) {
            setTitleIcon(titleIconDrawable, titleImageView);
        } else if (titleImageView != null) {
            titleImageView.setVisibility(8);
        }
    }

    public final void ceTXybVl(PaytmTextView subtitleTextView) {
        subtitleTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        Context context = subtitleTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        subtitleTextView.setTextAppearance(context, getTextAppearanceTitleBodyMedium());
        subtitleTextView.setTextColor(getSubtitleTextColorDark());
        subtitleTextView.setText(this.subtitle);
        subtitleTextView.setSingleLine();
        subtitleTextView.setMaxLines(1);
        subtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
        subtitleTextView.setVisibility(8);
        subtitleTextView.setIncludeFontPadding(false);
    }

    public final void d3penA(PaytmTextView titleTextView) {
        titleTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        Context context = titleTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        titleTextView.setTextAppearance(context, getTextAppearanceTitle3Bold());
        titleTextView.setTextColor(getTitleTextColorDark());
        titleTextView.setText(this.title);
        titleTextView.setSingleLine();
        titleTextView.setMaxLines(1);
        titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        titleTextView.setIncludeFontPadding(false);
    }

    public final void dhljW() {
        int i10 = this.headerType;
        if (i10 == iKLSkMU1) {
            PaytmTextView titleCollapsedTv = getTitleCollapsedTv();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            titleCollapsedTv.setTextAppearance(context, getTextAppearanceTitle3Bold());
            getTitleCollapsedTv().setTextSize(18.0f);
            PaytmTextView subtitleCollapsedTv = getSubtitleCollapsedTv();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            subtitleCollapsedTv.setTextAppearance(context2, getTextAppearanceTitleBodyMedium());
            getSubtitleCollapsedTv().setTextSize(14.0f);
        } else if (i10 == pl7gz) {
            PaytmTextView titleCollapsedTv2 = getTitleCollapsedTv();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            titleCollapsedTv2.setTextAppearance(context3, getTextAppearanceBodySemiBold());
            getTitleCollapsedTv().setTextSize(14.0f);
            PaytmTextView subtitleCollapsedTv2 = getSubtitleCollapsedTv();
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            subtitleCollapsedTv2.setTextAppearance(context4, getTextAppearanceSubtextRegular());
            getSubtitleCollapsedTv().setTextSize(12.0f);
        } else {
            PaytmTextView titleCollapsedTv3 = getTitleCollapsedTv();
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            titleCollapsedTv3.setTextAppearance(context5, getTextAppearanceTitle3Bold());
            getTitleCollapsedTv().setTextSize(22.0f);
            PaytmTextView subtitleCollapsedTv3 = getSubtitleCollapsedTv();
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            subtitleCollapsedTv3.setTextAppearance(context6, getTextAppearanceTitleBodyMedium());
            getSubtitleCollapsedTv().setTextSize(14.0f);
        }
        getSubtitleCollapsedTv().setTextColor(getSubtitleTextColorDark());
    }

    public final void eTQUrp() {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        if (this.contentLayout != null) {
            try {
                PaytmToolbarV3 paytmToolbar = getPaytmToolbar();
                ConstraintLayout constraintLayout = this.contentLayout;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                    constraintLayout = null;
                }
                paytmToolbar.removeView(constraintLayout);
            } catch (Exception unused) {
                Yc.RFQ3AA8 rfq3aa9 = Yc.RFQ3AA8.eszJ2B0a;
            }
        }
        ydGaB1bU();
        ConstraintLayout constraintLayoutZ3luKc = z3luKc();
        this.contentLayout = constraintLayoutZ3luKc;
        if (constraintLayoutZ3luKc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
            constraintLayoutZ3luKc = null;
        }
        if (constraintLayoutZ3luKc.getParent() != null) {
            ConstraintLayout constraintLayout2 = this.contentLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                constraintLayout2 = null;
            }
            ViewParent parent = constraintLayout2.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                ConstraintLayout constraintLayout3 = this.contentLayout;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                    constraintLayout3 = null;
                }
                viewGroup.removeView(constraintLayout3);
            }
        }
        PaytmToolbarV3 paytmToolbar2 = getPaytmToolbar();
        ConstraintLayout constraintLayout4 = this.contentLayout;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
            constraintLayout4 = null;
        }
        paytmToolbar2.addView(constraintLayout4);
        ConstraintLayout constraintLayout5 = this.contentLayout;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
            constraintLayout5 = null;
        }
        int childCount = constraintLayout5.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ConstraintLayout constraintLayout6 = this.contentLayout;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                constraintLayout6 = null;
            }
            constraintLayout6.getChildAt(i10);
            Yc.RFQ3AA8 rfq3aa10 = Yc.RFQ3AA8.eszJ2B0a;
        }
    }

    public final ConstraintLayout egsKh() {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        constraintLayout.setClipToPadding(false);
        constraintLayout.setClipChildren(false);
        constraintLayout.setId(View.generateViewId());
        constraintLayout.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        int i10 = LNd998w.dimen_16;
        constraintLayout.setPadding(W7Cnq5.aXYSYCVY(constraintLayout, i10), 0, W7Cnq5.aXYSYCVY(constraintLayout, i10), W7Cnq5.aXYSYCVY(constraintLayout, i10));
        getDefaultAvatar().setId(View.generateViewId());
        getDefaultTitleTv().setId(View.generateViewId());
        getDefaultSubtitleTv().setId(View.generateViewId());
        if (this.currentAvatarType != -1) {
            if (getDefaultAvatar().getParent() != null) {
                ViewParent parent = getDefaultAvatar().getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(getDefaultAvatar());
                }
            }
            getDefaultAvatar().setVisibility(0);
            getDefaultAvatar().setAvatarStyle(this.currentAvatarType, fIz14cTt(true), this.currentAvatarState);
            setDataBasedOnType(getDefaultAvatar());
            PaytmAvatarViewV3 defaultAvatar = getDefaultAvatar();
            constraintLayout.addView(defaultAvatar);
            Yc.AAnYcst.mTWLV(defaultAvatar, 0, 1, null);
            Yc.AAnYcst.oyaOvpOs(defaultAvatar);
            Yc.AAnYcst.dUI84(defaultAvatar, true);
        }
        getDefaultTitleTv().setText(this.title);
        if (getDefaultTitleTv().getParent() != null) {
            ViewParent parent2 = getDefaultTitleTv().getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(getDefaultTitleTv());
            }
        }
        PaytmTextView defaultTitleTv = getDefaultTitleTv();
        constraintLayout.addView(defaultTitleTv);
        if (this.currentAvatarType != -1) {
            Yc.AAnYcst.rJCQt16(defaultTitleTv, getDefaultAvatar(), W7Cnq5.aXYSYCVY(defaultTitleTv, LNd998w.dimen_8dp));
            Yc.AAnYcst.c1pvtY(defaultTitleTv, getDefaultAvatar(), 0, 2, null);
        } else {
            Yc.AAnYcst.mTWLV(defaultTitleTv, 0, 1, null);
            Yc.AAnYcst.oyaOvpOs(defaultTitleTv);
        }
        Yc.AAnYcst.rjljd6i(defaultTitleTv, 0, 1, null);
        Yc.AAnYcst.dUI84(defaultTitleTv, true);
        Yc.AAnYcst.uYRSwDm(defaultTitleTv, 2);
        Yc.AAnYcst.uTIfLNK0(defaultTitleTv, 0.0f);
        getDefaultSubtitleTv().setText(this.subtitle);
        if (getDefaultSubtitleTv().getParent() != null) {
            ViewParent parent3 = getDefaultSubtitleTv().getParent();
            ViewGroup viewGroup3 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(getDefaultSubtitleTv());
            }
        }
        PaytmTextView defaultSubtitleTv = getDefaultSubtitleTv();
        constraintLayout.addView(defaultSubtitleTv);
        Yc.AAnYcst.rtsRj(defaultSubtitleTv, getDefaultTitleTv(), 0, 2, null);
        Yc.AAnYcst.n84TFkA9(defaultSubtitleTv, getDefaultTitleTv(), W7Cnq5.aXYSYCVY(defaultSubtitleTv, LNd998w.dimen_4dp));
        Yc.AAnYcst.rjljd6i(defaultSubtitleTv, 0, 1, null);
        Yc.AAnYcst.dUI84(defaultSubtitleTv, true);
        Yc.AAnYcst.uYRSwDm(defaultSubtitleTv, 2);
        Yc.AAnYcst.uTIfLNK0(defaultSubtitleTv, 0.0f);
        getUserLayout();
        View view = this.userLayout;
        if (view != null) {
            if (view.getParent() != null) {
                ViewParent parent4 = view.getParent();
                ViewGroup viewGroup4 = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
                if (viewGroup4 != null) {
                    viewGroup4.removeView(view);
                }
            }
            constraintLayout.addView(view);
            Yc.AAnYcst.mTWLV(view, 0, 1, null);
            Yc.AAnYcst.rjljd6i(view, 0, 1, null);
            Yc.AAnYcst.dUI84(view, true);
            if (this.currentAvatarType != -1) {
                String str = this.subtitle;
                if (str == null || str.length() == 0) {
                    if (getDefaultTitleTv().getLineCount() > 1 || getDefaultSubtitleTv().getLineCount() > 1) {
                        Yc.AAnYcst.bsO5Vo(view, getDefaultTitleTv(), 0, 2, null);
                        return constraintLayout;
                    }
                    Yc.AAnYcst.bsO5Vo(view, getDefaultAvatar(), 0, 2, null);
                    return constraintLayout;
                }
                if (getDefaultSubtitleTv().getLineCount() > 1 || getDefaultTitleTv().getLineCount() > 1) {
                    Yc.AAnYcst.bsO5Vo(view, getDefaultSubtitleTv(), 0, 2, null);
                    return constraintLayout;
                }
                Yc.AAnYcst.bsO5Vo(view, getDefaultAvatar(), 0, 2, null);
                return constraintLayout;
            }
            String str2 = this.subtitle;
            if (str2 != null && str2.length() != 0) {
                Yc.AAnYcst.bsO5Vo(view, getDefaultSubtitleTv(), 0, 2, null);
                return constraintLayout;
            }
            Yc.AAnYcst.bsO5Vo(view, getDefaultTitleTv(), 0, 2, null);
        }
        return constraintLayout;
    }

    public final int fIz14cTt(boolean isDefaultAvatar) {
        if (this.currentAvatarType == -1) {
            return 4;
        }
        int i10 = this.headerType;
        if (i10 == iKLSkMU1) {
            return 1;
        }
        if (i10 == pl7gz) {
            return 0;
        }
        return isDefaultAvatar ? 2 : 1;
    }

    public final void gOqrBax() {
        try {
            getPaytmToolbar().removeView(getLogoView());
        } catch (Exception unused) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        Yc.RFQ3AA8 rfq3aa9 = Yc.RFQ3AA8.eszJ2B0a;
        setTitle(this.title);
        setSubtitle(this.subtitle);
        setActionTextView(this.action);
        setTitleIcon(this.titleIconDrawable, getTitleImageView());
        setAvatarType(this.currentAvatarType);
        dhljW();
    }

    /* JADX INFO: renamed from: getHeaderTypeValue, reason: from getter */
    public final int getHeaderType() {
        return this.headerType;
    }

    /* JADX INFO: renamed from: getSubTitle, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: getTitleIconVisibility, reason: from getter */
    public final boolean getShouldShowTitleIcon() {
        return this.shouldShowTitleIcon;
    }

    public final PaytmToolbarV3 getToolbar() {
        return getPaytmToolbar();
    }

    /* JADX INFO: renamed from: getisExtended, reason: from getter */
    public final boolean getIsExtended() {
        return this.isExtended;
    }

    public final void hOK23P5(String hexColor) {
        if (Intrinsics.areEqual(hexColor, "#00000000")) {
            return;
        }
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    public final void htsFy() {
        int i10 = this.headerType;
        Drawable drawable = i10 == dUMDR3 ? this.headerLogoDrawable : null;
        if (drawable != null) {
            yiLiUsMh(drawable);
        } else if (i10 == qfNLGfG) {
            setExtended(true);
            gOqrBax();
        } else {
            setExtended(false);
            gOqrBax();
        }
    }

    public final boolean jNLC3lHE(View view) {
        Rect rect = new Rect();
        getExtendedLayoutScrollView().getHitRect(rect);
        return view.getLocalVisibleRect(rect);
    }

    public final void jdF33N() {
        getExtendedLayoutScrollView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: dd.HUx1xD
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                PaytmHeaderViewV3.gA0EO(this.eszJ2B0a, view, i10, i11, i12, i13);
            }
        });
    }

    public final float m7KrVcu(View view) {
        if (!view.isShown()) {
            return 0.0f;
        }
        Rect rect = new Rect();
        view.getLocalVisibleRect(rect);
        int iWidth = rect.width() * rect.height();
        int width = view.getWidth() * view.getHeight();
        if (iWidth == width) {
            return jNLC3lHE(view) ? 1.0f : 0.0f;
        }
        return iWidth / width;
    }

    public final void mK94T() {
        try {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
            getExtendedLayoutScrollView().removeAllViews();
            getExtendedLayoutScrollView().setNestedScrollingEnabled(false);
            super.removeView(getExtendedLayoutScrollView());
            getTitleCollapsedTv().setAlpha(0.0f);
            getSubtitleCollapsedTv().setAlpha(0.0f);
            getAvatar().setAlpha(0.0f);
            getActionTextView().setAlpha(0.0f);
            getTitleImageView().setAlpha(0.0f);
            ConstraintLayout constraintLayoutEgsKh = egsKh();
            this.extendedContainer = constraintLayoutEgsKh;
            ConstraintLayout constraintLayout = null;
            if (constraintLayoutEgsKh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                constraintLayoutEgsKh = null;
            }
            constraintLayoutEgsKh.setId(View.generateViewId());
            if (getExtendedLayoutScrollView().getParent() != null) {
                ViewParent parent = getExtendedLayoutScrollView().getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(getExtendedLayoutScrollView());
                }
            }
            ScrollView extendedLayoutScrollView = getExtendedLayoutScrollView();
            ConstraintLayout constraintLayout2 = this.extendedContainer;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
            } else {
                constraintLayout = constraintLayout2;
            }
            extendedLayoutScrollView.addView(constraintLayout);
            super.addView(getExtendedLayoutScrollView(), new LinearLayout.LayoutParams(-1, -2));
            ax4dV();
            if (this.currentAvatarType != -1) {
                getDefaultAvatar().setVisibility(0);
                getDefaultAvatar().setAvatarStyle(this.currentAvatarType, fIz14cTt(true), this.currentAvatarState);
                setDataBasedOnType(getDefaultAvatar());
            }
        } catch (Exception e10) {
            e10.getMessage();
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Extended Header should be a parent container and it should have 1 child to render.");
        }
    }

    public final void nyeBEo() {
        String str;
        String str2 = this.subtitle;
        if (str2 != null && str2.length() != 0 && ((str = this.title) == null || str.length() == 0)) {
            oqgjooY();
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Header Default with Subtitle and without Title is not supported");
        }
        if (this.isExtended) {
            super.removeView(getExtendedLayoutScrollView());
            oqgjooY();
            mK94T();
            ax4dV();
            getDefaultSubtitleTv().setMaxLines(4);
            getDefaultSubtitleTv().setEllipsize(TextUtils.TruncateAt.END);
        } else {
            oqgjooY();
            getSubtitleCollapsedTv().setMaxLines(4);
            getSubtitleCollapsedTv().setEllipsize(TextUtils.TruncateAt.END);
        }
        if (this.isExtended || this.contentLayout == null) {
            return;
        }
        pIeOLUO0();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    public final void oqgjooY() {
        View view;
        super.removeView(getExtendedLayoutScrollView());
        getUserLayout();
        ConstraintLayout constraintLayout = null;
        if (this.headerType != qfNLGfG && (view = this.userLayout) != null) {
            if ((view != null ? view.getParent() : null) != null) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(this.userLayout);
        }
        if (this.contentLayout != null) {
            PaytmToolbarV3 paytmToolbar = getPaytmToolbar();
            ConstraintLayout constraintLayout2 = this.contentLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                constraintLayout2 = null;
            }
            if (paytmToolbar.findViewById(constraintLayout2.getId()) == null) {
                Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
                eTQUrp();
            }
        } else {
            Yc.RFQ3AA8 rfq3aa9 = Yc.RFQ3AA8.eszJ2B0a;
            eTQUrp();
        }
        getTitleCollapsedTv().setText(this.title);
        getSubtitleCollapsedTv().setText(this.subtitle);
        getAvatar().setAvatarStyle(this.currentAvatarType, sVizei(this, false, 1, null), this.currentAvatarState);
        getTitleCollapsedTv().setAlpha(1.0f);
        getSubtitleCollapsedTv().setAlpha(1.0f);
        getAvatar().setAlpha(1.0f);
        getActionTextView().setAlpha(1.0f);
        getTitleImageView().setAlpha(1.0f);
        pIeOLUO0();
        getTitleCollapsedTv().setVisibility(0);
        getAvatar().setVisibility(this.currentAvatarType != 4 ? 0 : 8);
        getActionTextView().setVisibility(this.headerType != pl7gz ? 8 : 0);
        getTitleImageView().setVisibility(this.headerType != iKLSkMU1 ? 8 : 0);
        ConstraintLayout constraintLayout3 = this.contentLayout;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
        } else {
            constraintLayout = constraintLayout3;
        }
        constraintLayout.requestLayout();
        getPaytmToolbar().requestLayout();
    }

    public final void pIeOLUO0() {
        if (this.contentLayout == null) {
            return;
        }
        try {
            ydGaB1bU();
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            ConstraintLayout constraintLayout = this.contentLayout;
            ConstraintLayout constraintLayout2 = null;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                constraintLayout = null;
            }
            rfq3aa8.mTWLV(constraintLayout);
            CharSequence text = getSubtitleCollapsedTv().getText();
            boolean z10 = true;
            boolean z11 = text == null || text.length() == 0;
            CharSequence text2 = getActionTextView().getText();
            if (text2 != null && text2.length() != 0) {
                z10 = false;
            }
            rfq3aa8.uYRSwDm(getTitleCollapsedTv().getId(), 4);
            if (!z11 || !z10) {
                if (z10) {
                    rfq3aa8.oyaOvpOs(getTitleCollapsedTv().getId(), 4, getSubtitleCollapsedTv().getId(), 3, W7Cnq5.aXYSYCVY(this, LNd998w.dimen_4dp));
                } else {
                    rfq3aa8.rtsRj(getTitleCollapsedTv().getId(), 4, getActionTextView().getId(), 3);
                    rfq3aa8.rtsRj(getActionTextView().getId(), 3, getTitleCollapsedTv().getId(), 4);
                }
                if (this.currentAvatarType != -1) {
                    rfq3aa8.oyaOvpOs(getTitleCollapsedTv().getId(), 6, getAvatar().getId(), 7, W7Cnq5.aXYSYCVY(this, LNd998w.dimen_4dp));
                } else {
                    rfq3aa8.rtsRj(getTitleCollapsedTv().getId(), 6, 0, 6);
                }
            } else if (this.currentAvatarType != -1) {
                rfq3aa8.oyaOvpOs(getTitleCollapsedTv().getId(), 3, getAvatar().getId(), 3, 0);
                rfq3aa8.oyaOvpOs(getTitleCollapsedTv().getId(), 4, getAvatar().getId(), 4, 0);
            } else {
                rfq3aa8.oyaOvpOs(getTitleCollapsedTv().getId(), 4, 0, 4, 0);
                rfq3aa8.oyaOvpOs(getTitleCollapsedTv().getId(), 3, 0, 3, 0);
            }
            rfq3aa8.uYRSwDm(getActionTextView().getId(), 6);
            if (this.headerType == pl7gz) {
                if (z11) {
                    rfq3aa8.oyaOvpOs(getActionTextView().getId(), 6, getTitleCollapsedTv().getId(), 6, 0);
                    rfq3aa8.rtsRj(getActionTextView().getId(), 3, getTitleCollapsedTv().getId(), 4);
                    rfq3aa8.oyaOvpOs(getActionTextView().getId(), 7, 0, 7, 0);
                    rfq3aa8.wZvYQ(getActionTextView().getId(), 2);
                    rfq3aa8.kOOHmYh(getActionTextView().getId(), 0.0f);
                } else {
                    rfq3aa8.oyaOvpOs(getActionTextView().getId(), 6, getSubtitleCollapsedTv().getId(), 7, W7Cnq5.aXYSYCVY(this, LNd998w.dimen_4dp));
                    rfq3aa8.oyaOvpOs(getActionTextView().getId(), 3, getSubtitleCollapsedTv().getId(), 3, 0);
                    rfq3aa8.oyaOvpOs(getActionTextView().getId(), 4, getSubtitleCollapsedTv().getId(), 4, 0);
                    rfq3aa8.oyaOvpOs(getActionTextView().getId(), 7, 0, 7, 0);
                    rfq3aa8.wZvYQ(getActionTextView().getId(), 0);
                    rfq3aa8.kOOHmYh(getActionTextView().getId(), 0.0f);
                    rfq3aa8.oyaOvpOs(getSubtitleCollapsedTv().getId(), 7, getActionTextView().getId(), 6, W7Cnq5.aXYSYCVY(this, LNd998w.dimen_2dp));
                    rfq3aa8.sMxPLer(getSubtitleCollapsedTv().getId(), 0.5f);
                }
            } else if (z11) {
                rfq3aa8.oyaOvpOs(getActionTextView().getId(), 6, getTitleCollapsedTv().getId(), 6, 0);
            } else {
                rfq3aa8.oyaOvpOs(getActionTextView().getId(), 6, getSubtitleCollapsedTv().getId(), 7, W7Cnq5.aXYSYCVY(this, LNd998w.dimen_2dp));
            }
            ConstraintLayout constraintLayout3 = this.contentLayout;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
            } else {
                constraintLayout2 = constraintLayout3;
            }
            rfq3aa8.rjljd6i(constraintLayout2);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void pXVfQS() {
        if (this.darkTheme) {
            getPaytmToolbar().setDarkTheme$design_release(true);
            yRhi0ouT(false);
        } else {
            getPaytmToolbar().setDarkTheme$design_release(false);
            yRhi0ouT(true);
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    public final void rrOpSI(Drawable logoResId) {
        if (logoResId != null) {
            setLogo(logoResId);
        } else {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
    }

    public final void setActionTextView(String text) {
        if (this.headerType == pl7gz) {
            this.action = text;
            PaytmTextView actionTextView = getActionTextView();
            if (text == null) {
                text = "";
            }
            actionTextView.setText(text);
            if (!this.isExtended && this.contentLayout != null) {
                pIeOLUO0();
            }
        } else {
            getActionTextView().setText("");
        }
        getActionTextView().setVisibility(0);
    }

    public final void setAvatarDrawableResource(Drawable drawableRes) {
        this.avatarDrawable = drawableRes;
        if (this.isExtended) {
            getDefaultAvatar().setAvatarIconDrawable(this.avatarDrawable);
            getDefaultAvatar().setAvatarStyle(this.currentAvatarType, fIz14cTt(true), this.currentAvatarState);
            return;
        }
        getAvatar().setAvatarIconDrawable(this.avatarDrawable);
        getAvatar().setAvatarStyle(this.currentAvatarType, sVizei(this, false, 1, null), this.currentAvatarState);
    }

    public final void setAvatarSize(int avatarSize) {
        try {
            if (this.isExtended) {
                if (this.currentAvatarType == -1) {
                    akPTh9t();
                } else {
                    getDefaultAvatar().setAvatarStyle(this.currentAvatarType, fIz14cTt(true), this.currentAvatarState);
                    setDataBasedOnType(getDefaultAvatar());
                }
                ax4dV();
                pIeOLUO0();
            } else {
                if (this.currentAvatarType == -1) {
                    akPTh9t();
                } else {
                    getAvatar().setAvatarStyle(this.currentAvatarType, sVizei(this, false, 1, null), this.currentAvatarState);
                    setDataBasedOnType(getAvatar());
                }
                dhljW();
                baBvqf(this.titleIconDrawable, getTitleImageView());
                if (this.contentLayout != null) {
                    pIeOLUO0();
                }
            }
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void setAvatarType(int avatarType) {
        try {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
            this.currentAvatarType = avatarType;
            if (!this.isExtended) {
                if (avatarType == -1) {
                    akPTh9t();
                } else {
                    getAvatar().setAvatarStyle(this.currentAvatarType, sVizei(this, false, 1, null), this.currentAvatarState);
                    setDataBasedOnType(getAvatar());
                }
                pIeOLUO0();
                return;
            }
            if (avatarType == -1) {
                akPTh9t();
            } else {
                setAvatarSize(fIz14cTt(true));
                getDefaultAvatar().setAvatarStyle(this.currentAvatarType, fIz14cTt(true), this.currentAvatarState);
                getAvatar().setAvatarStyle(this.currentAvatarType, sVizei(this, false, 1, null), this.currentAvatarState);
            }
            setDataBasedOnType(getDefaultAvatar());
            setDataBasedOnType(getAvatar());
            ax4dV();
            pIeOLUO0();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
        if (background instanceof ColorDrawable) {
            hOK23P5(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackground(background);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        hOK23P5(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(color));
        super.setBackgroundColor(color);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
        if (background instanceof ColorDrawable) {
            hOK23P5(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackgroundDrawable(background);
        }
    }

    public final void setDarkTheme(boolean enabled) {
        this.darkTheme = enabled;
        getPaytmToolbar().setDarkTheme$design_release(enabled);
        if (this.darkTheme) {
            setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getPaytmToolbar().getContext(), Kc.RFQ3AA8.v3_dark_surface_1));
        } else {
            setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getPaytmToolbar().getContext(), Kc.RFQ3AA8.v3_light_surface_1));
        }
        yRhi0ouT(!enabled);
    }

    public final void setHeaderLogoType(int logoResId) {
        this.headerLogoDrawable = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), logoResId);
        rrOpSI(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), logoResId));
    }

    public final void setHeaderTypeValue(int type) {
        this.headerType = type;
        htsFy();
        if (this.isExtended || this.contentLayout == null) {
            return;
        }
        pIeOLUO0();
    }

    public final void setInitials(String initials) {
        Intrinsics.checkNotNullParameter(initials, "initials");
        this.profileInitials = initials;
    }

    public final void setLogo(Drawable resId) {
        Intrinsics.checkNotNullParameter(resId, "resId");
        getLogoView().setImageDrawable(resId);
    }

    public final void setSubtitle(String text) {
        this.subtitle = text;
        getSubtitleCollapsedTv().setText(this.subtitle);
        getSubtitleCollapsedTv().setVisibility((text == null || text.length() == 0) ? 8 : 0);
        getDefaultSubtitleTv().setText(this.subtitle);
        nyeBEo();
    }

    public final void setTitle(String title) {
        this.title = title;
        getTitleCollapsedTv().setText(title);
        getDefaultTitleTv().setText(title);
        wtGiK9b();
    }

    public final void setTitleIcon(Drawable drawable, ImageView titleIcon) {
        String title;
        if (drawable != null && titleIcon != null) {
            titleIcon.setImageDrawable(drawable);
        }
        if (titleIcon != null) {
            titleIcon.setVisibility((drawable == null || (title = getTitle()) == null || title.length() == 0 || !this.shouldShowTitleIcon) ? 8 : 0);
        }
        if (this.isExtended || this.contentLayout == null) {
            return;
        }
        pIeOLUO0();
    }

    public final void setTitleIconVisibility(boolean isVisible) {
        String title;
        try {
            if (this.headerType == iKLSkMU1) {
                this.shouldShowTitleIcon = isVisible;
                if (!this.isExtended) {
                    if (!isVisible || this.titleIconDrawable == null || (title = getTitle()) == null || title.length() == 0) {
                        getTitleImageView().setVisibility(8);
                    } else {
                        baBvqf(this.titleIconDrawable, getTitleImageView());
                        getTitleImageView().setVisibility(0);
                    }
                    if (this.contentLayout != null) {
                        pIeOLUO0();
                    }
                }
            } else {
                this.shouldShowTitleIcon = false;
                getTitleImageView().setVisibility(8);
            }
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void wtGiK9b() {
        String str = this.title;
        if (str == null || str.length() == 0) {
            if (this.isExtended) {
                oqgjooY();
                throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Extended Header Default without Title is not supported");
            }
            String str2 = this.subtitle;
            if (str2 != null && str2.length() != 0) {
                throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Header Default with Subtitle and without Title is not supported");
            }
        }
        if (this.isExtended) {
            super.removeView(getExtendedLayoutScrollView());
            oqgjooY();
            ConstraintLayout constraintLayout = this.extendedContainer;
            if (constraintLayout != null) {
                ConstraintLayout constraintLayout2 = null;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                    constraintLayout = null;
                }
                if (constraintLayout.getParent() != null) {
                    ConstraintLayout constraintLayout3 = this.extendedContainer;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                        constraintLayout3 = null;
                    }
                    ViewParent parent = constraintLayout3.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        ConstraintLayout constraintLayout4 = this.extendedContainer;
                        if (constraintLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("extendedContainer");
                        } else {
                            constraintLayout2 = constraintLayout4;
                        }
                        viewGroup.removeView(constraintLayout2);
                    }
                }
            }
            getExtendedLayoutScrollView().removeAllViews();
            mK94T();
            ax4dV();
            jdF33N();
            getDefaultTitleTv().setMaxLines(2);
            getDefaultTitleTv().setEllipsize(TextUtils.TruncateAt.END);
        } else {
            oqgjooY();
            getTitleCollapsedTv().setMaxLines(2);
            getTitleCollapsedTv().setEllipsize(TextUtils.TruncateAt.END);
        }
        invalidate();
        requestLayout();
    }

    public final void yRhi0ouT(boolean enabled) {
        getTitleCollapsedTv().setTextColor(enabled ? getTitleTextColorDark() : getTitleTextColorLight());
        getSubtitleCollapsedTv().setTextColor(enabled ? getSubtitleTextColorDark() : getSubtitleTextColorLight());
        getDefaultTitleTv().setTextColor(enabled ? getTitleTextColorDark() : getTitleTextColorLight());
        getDefaultSubtitleTv().setTextColor(enabled ? getSubtitleTextColorDark() : getSubtitleTextColorLight());
    }

    public final void ydGaB1bU() {
        ImageView titleImageView;
        PaytmAvatarViewV3 avatar;
        PaytmTextView actionTextView;
        try {
            if (getTitleCollapsedTv().getId() == -1) {
                getTitleCollapsedTv().setId(View.generateViewId());
            }
            if (getSubtitleCollapsedTv().getId() == -1) {
                getSubtitleCollapsedTv().setId(View.generateViewId());
            }
            PaytmTextView actionTextView2 = getActionTextView();
            if (actionTextView2 != null && actionTextView2.getId() == -1 && (actionTextView = getActionTextView()) != null) {
                actionTextView.setId(View.generateViewId());
            }
            PaytmAvatarViewV3 avatar2 = getAvatar();
            if (avatar2 != null && avatar2.getId() == -1 && (avatar = getAvatar()) != null) {
                avatar.setId(View.generateViewId());
            }
            ImageView titleImageView2 = getTitleImageView();
            if (titleImageView2 == null || titleImageView2.getId() != -1 || (titleImageView = getTitleImageView()) == null) {
                return;
            }
            titleImageView.setId(View.generateViewId());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void yiLiUsMh(Drawable logoResId) {
        if (this.contentLayout != null) {
            PaytmToolbarV3 paytmToolbar = getPaytmToolbar();
            ConstraintLayout constraintLayout = this.contentLayout;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                constraintLayout = null;
            }
            paytmToolbar.removeView(constraintLayout);
        }
        getPaytmToolbar().removeView(getExtendedLayoutScrollView());
        rrOpSI(logoResId);
        getPaytmToolbar().setTitle("");
        try {
            getPaytmToolbar().removeView(getLogoView());
        } catch (Exception unused) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        PaytmToolbarV3 paytmToolbar2 = getPaytmToolbar();
        ImageView logoView = getLogoView();
        Toolbar.LayoutParams layoutParams = new Toolbar.LayoutParams(-2, -2);
        layoutParams.eszJ2B0a = 17;
        Unit unit = Unit.INSTANCE;
        paytmToolbar2.addView(logoView, layoutParams);
    }

    public final ConstraintLayout z3luKc() {
        CharSequence text;
        CharSequence text2;
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        constraintLayout.setClipChildren(false);
        constraintLayout.setClipToPadding(false);
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        PaytmAvatarViewV3 avatar = getAvatar();
        if (avatar.getParent() != null) {
            ViewParent parent = avatar.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(avatar);
            }
        }
        constraintLayout.addView(avatar);
        Yc.AAnYcst.mTWLV(avatar, 0, 1, null);
        Yc.AAnYcst.oyaOvpOs(avatar);
        Yc.AAnYcst.aXYSYCVY(avatar);
        if (getTitleCollapsedTv().getParent() != null) {
            ViewParent parent2 = getTitleCollapsedTv().getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(getTitleCollapsedTv());
            }
        }
        PaytmTextView titleCollapsedTv = getTitleCollapsedTv();
        constraintLayout.addView(titleCollapsedTv);
        PaytmAvatarViewV3 avatar2 = getAvatar();
        String str = this.title;
        Yc.AAnYcst.rJCQt16(titleCollapsedTv, avatar2, W7Cnq5.aXYSYCVY(titleCollapsedTv, (str == null || str.length() <= 0) ? LNd998w.dimen_0dp : LNd998w.dimen_8dp));
        Yc.AAnYcst.oyaOvpOs(titleCollapsedTv);
        Yc.AAnYcst.rjljd6i(titleCollapsedTv, 0, 1, null);
        Yc.AAnYcst.dUI84(titleCollapsedTv, true);
        Yc.AAnYcst.uYRSwDm(titleCollapsedTv, 2);
        Yc.AAnYcst.uTIfLNK0(titleCollapsedTv, 0.0f);
        if (getSubtitleCollapsedTv().getParent() != null) {
            ViewParent parent3 = getSubtitleCollapsedTv().getParent();
            ViewGroup viewGroup3 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(getSubtitleCollapsedTv());
            }
        }
        PaytmTextView subtitleCollapsedTv = getSubtitleCollapsedTv();
        constraintLayout.addView(subtitleCollapsedTv);
        Yc.AAnYcst.rtsRj(subtitleCollapsedTv, getTitleCollapsedTv(), 0, 2, null);
        PaytmTextView titleCollapsedTv2 = getTitleCollapsedTv();
        int i10 = LNd998w.dimen_4dp;
        Yc.AAnYcst.n84TFkA9(subtitleCollapsedTv, titleCollapsedTv2, W7Cnq5.aXYSYCVY(subtitleCollapsedTv, i10));
        int i11 = this.headerType;
        int i12 = pl7gz;
        if (i11 != i12 || (text2 = getActionTextView().getText()) == null || text2.length() == 0) {
            Yc.AAnYcst.rjljd6i(subtitleCollapsedTv, 0, 1, null);
            Yc.AAnYcst.uTIfLNK0(subtitleCollapsedTv, 0.0f);
        } else {
            Yc.AAnYcst.zPJpxWz(subtitleCollapsedTv, getActionTextView(), W7Cnq5.aXYSYCVY(subtitleCollapsedTv, i10));
            Yc.AAnYcst.uTIfLNK0(subtitleCollapsedTv, 0.0f);
        }
        Yc.AAnYcst.dUI84(subtitleCollapsedTv, true);
        Yc.AAnYcst.uYRSwDm(subtitleCollapsedTv, 2);
        if (this.headerType == i12 && (text = getActionTextView().getText()) != null && text.length() != 0) {
            ViewGroup.LayoutParams layoutParams = getSubtitleCollapsedTv().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            layoutParams2.myMyVU = 0.5f;
            getSubtitleCollapsedTv().setLayoutParams(layoutParams2);
        }
        ImageView titleImageView = getTitleImageView();
        if (titleImageView != null) {
            if (titleImageView.getParent() != null) {
                ViewParent parent4 = titleImageView.getParent();
                ViewGroup viewGroup4 = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
                if (viewGroup4 != null) {
                    viewGroup4.removeView(titleImageView);
                }
            }
            constraintLayout.addView(titleImageView);
            Yc.AAnYcst.rJCQt16(titleImageView, getTitleCollapsedTv(), W7Cnq5.aXYSYCVY(titleImageView, LNd998w.dimen_5dp));
            Yc.AAnYcst.c1pvtY(titleImageView, getTitleCollapsedTv(), 0, 2, null);
            Yc.AAnYcst.zDWsfFRp(titleImageView, getTitleCollapsedTv(), 0, 2, null);
        }
        if (getActionTextView().getParent() != null) {
            ViewParent parent5 = getActionTextView().getParent();
            ViewGroup viewGroup5 = parent5 instanceof ViewGroup ? (ViewGroup) parent5 : null;
            if (viewGroup5 != null) {
                viewGroup5.removeView(getActionTextView());
            }
        }
        PaytmTextView actionTextView = getActionTextView();
        constraintLayout.addView(actionTextView);
        if (this.headerType == i12) {
            CharSequence text3 = getSubtitleCollapsedTv().getText();
            if (text3 == null || text3.length() == 0) {
                Yc.AAnYcst.rtsRj(actionTextView, getTitleCollapsedTv(), 0, 2, null);
                Yc.AAnYcst.n84TFkA9(actionTextView, getTitleCollapsedTv(), W7Cnq5.aXYSYCVY(actionTextView, LNd998w.dimen_2dp));
                Yc.AAnYcst.rjljd6i(actionTextView, 0, 1, null);
                Yc.AAnYcst.uYRSwDm(actionTextView, 2);
                Yc.AAnYcst.uTIfLNK0(actionTextView, 0.0f);
            } else {
                Yc.AAnYcst.rJCQt16(actionTextView, getSubtitleCollapsedTv(), W7Cnq5.aXYSYCVY(actionTextView, i10));
                Yc.AAnYcst.c1pvtY(actionTextView, getSubtitleCollapsedTv(), 0, 2, null);
                Yc.AAnYcst.zDWsfFRp(actionTextView, getSubtitleCollapsedTv(), 0, 2, null);
                Yc.AAnYcst.rjljd6i(actionTextView, 0, 1, null);
                Yc.AAnYcst.uYRSwDm(actionTextView, 0);
                Yc.AAnYcst.uTIfLNK0(actionTextView, 0.0f);
            }
        } else {
            actionTextView.setVisibility(8);
        }
        return constraintLayout;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if (this.subtitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        if (this.subtitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        if (this.subtitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child, params);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
        if (this.subtitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child, width, height);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // android.view.View
    public void setElevation(float elevation) {
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
    }

    @Override // android.view.View
    public void setMinimumWidth(int minWidth) {
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
    }
}
