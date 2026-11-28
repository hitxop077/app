package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Kc.N1vNRFSd;
import Pc.W7Cnq5;
import Yc.XbU7b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.imageview.ShapeableImageView;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.design.v3.components.PaytmAvatarViewV3;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bv\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u000fJ\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\rJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u000fJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u000fJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\rJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010\u000fJ\u000f\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010\u000fJ\u0017\u0010(\u001a\u00020\"2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010$J\u000f\u0010)\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010\u000fJ\u000f\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010\u000fJ\u000f\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010\u000fJ\u000f\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010\u000fJ+\u0010/\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010.\u001a\u00020\t¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u000b¢\u0006\u0004\b1\u0010\u000fJ\u001f\u00104\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0014¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u000b2\b\b\u0001\u0010A\u001a\u00020\t¢\u0006\u0004\bB\u0010\rJ\u0017\u0010E\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\bG\u0010=J\u0017\u0010H\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bH\u0010@J\u0017\u0010I\u001a\u00020\u000b2\b\b\u0001\u0010A\u001a\u00020\t¢\u0006\u0004\bI\u0010\rJ\u0017\u0010J\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bJ\u0010FJ\u0017\u0010K\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\bK\u0010=J\u0017\u0010L\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bL\u0010@J\u0017\u0010M\u001a\u00020\u000b2\b\b\u0001\u0010A\u001a\u00020\t¢\u0006\u0004\bM\u0010\rJ\u0017\u0010N\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bN\u0010FJ\u0015\u0010Q\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u000b2\b\b\u0001\u0010S\u001a\u00020\t¢\u0006\u0004\bT\u0010\rJ\u0017\u0010T\u001a\u00020\u000b2\b\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\bT\u0010WJ\u0017\u0010X\u001a\u00020\u000b2\b\b\u0001\u0010S\u001a\u00020\t¢\u0006\u0004\bX\u0010\rJ\u0017\u0010X\u001a\u00020\u000b2\b\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\bX\u0010WJ\u0015\u0010T\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\bT\u0010[J\u0017\u0010\\\u001a\u00020\u000b2\b\b\u0001\u0010A\u001a\u00020\t¢\u0006\u0004\b\\\u0010\rJ\u0017\u0010]\u001a\u00020\u000b2\b\b\u0001\u0010S\u001a\u00020\t¢\u0006\u0004\b]\u0010\rJ\u0017\u0010]\u001a\u00020\u000b2\b\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\b]\u0010WJ!\u0010`\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u0001062\u0006\u0010_\u001a\u00020\tH\u0017¢\u0006\u0004\b`\u0010aJ+\u0010`\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u0001062\u0006\u0010_\u001a\u00020\t2\b\u0010b\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\b`\u0010cJ\u0019\u0010`\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b`\u00109J#\u0010`\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u0001062\b\u0010b\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b`\u0010dJ)\u0010`\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u0001062\u0006\u0010e\u001a\u00020\t2\u0006\u0010f\u001a\u00020\tH\u0016¢\u0006\u0004\b`\u0010gJ\u0019\u0010i\u001a\u00020\u000b2\b\u0010h\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\bi\u00109J\u000f\u0010j\u001a\u00020\u000bH\u0016¢\u0006\u0004\bj\u0010\u000fJ\u0017\u0010k\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020\tH\u0016¢\u0006\u0004\bk\u0010\rJ\u001f\u0010n\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020\t2\u0006\u0010m\u001a\u00020\tH\u0016¢\u0006\u0004\bn\u00105J\u000f\u0010o\u001a\u00020\u000bH\u0017¢\u0006\u0004\bo\u0010\u000fJ\u0019\u0010p\u001a\u00020\u000b2\b\u0010h\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\bp\u00109J\u001f\u0010q\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020\t2\u0006\u0010m\u001a\u00020\tH\u0016¢\u0006\u0004\bq\u00105J\u0019\u0010s\u001a\u00020\u000b2\b\u0010r\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bs\u0010@J\u0019\u0010t\u001a\u00020\u000b2\b\u0010r\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bt\u0010@J\u0017\u0010u\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\tH\u0016¢\u0006\u0004\bu\u0010\rJ\u0017\u0010w\u001a\u00020\u000b2\u0006\u0010v\u001a\u00020\tH\u0016¢\u0006\u0004\bw\u0010\rJ\u0019\u0010y\u001a\u00020\u000b2\b\u0010x\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\by\u0010WJ\r\u0010z\u001a\u00020\t¢\u0006\u0004\bz\u0010{J\r\u0010|\u001a\u00020\t¢\u0006\u0004\b|\u0010{J\r\u0010}\u001a\u00020\t¢\u0006\u0004\b}\u0010{J\u000f\u0010~\u001a\u0004\u0018\u00010O¢\u0006\u0004\b~\u0010\u007fJ\u0010\u0010\u0080\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0010\u0010\u0082\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u0010\u0010\u0083\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u0083\u0001\u0010\u0081\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\u000b2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0005\b\u0085\u0001\u0010RR\u001f\u0010\u0089\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010{R\u001f\u0010\u008c\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008a\u0001\u0010\u0087\u0001\u001a\u0005\b\u008b\u0001\u0010{R\u001f\u0010\u008f\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010\u0087\u0001\u001a\u0005\b\u008e\u0001\u0010{R\u001f\u0010\u0092\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0087\u0001\u001a\u0005\b\u0091\u0001\u0010{R\u001f\u0010\u0095\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0093\u0001\u0010\u0087\u0001\u001a\u0005\b\u0094\u0001\u0010{R\u001f\u0010\u0098\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0087\u0001\u001a\u0005\b\u0097\u0001\u0010{R\u001f\u0010\u009b\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u0087\u0001\u001a\u0005\b\u009a\u0001\u0010{R\u001f\u0010\u009e\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009c\u0001\u0010\u0087\u0001\u001a\u0005\b\u009d\u0001\u0010{R\u001f\u0010¡\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009f\u0001\u0010\u0087\u0001\u001a\u0005\b \u0001\u0010{R\u001f\u0010¤\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¢\u0001\u0010\u0087\u0001\u001a\u0005\b£\u0001\u0010{R\u001f\u0010§\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¥\u0001\u0010\u0087\u0001\u001a\u0005\b¦\u0001\u0010{R\u001f\u0010ª\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¨\u0001\u0010\u0087\u0001\u001a\u0005\b©\u0001\u0010{R\u001f\u0010\u00ad\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b«\u0001\u0010\u0087\u0001\u001a\u0005\b¬\u0001\u0010{R\u001f\u0010°\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b®\u0001\u0010\u0087\u0001\u001a\u0005\b¯\u0001\u0010{R\u001f\u0010³\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b±\u0001\u0010\u0087\u0001\u001a\u0005\b²\u0001\u0010{R\u001f\u0010¶\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b´\u0001\u0010\u0087\u0001\u001a\u0005\bµ\u0001\u0010{R\u001f\u0010¹\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b·\u0001\u0010\u0087\u0001\u001a\u0005\b¸\u0001\u0010{R\u001f\u0010¼\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bº\u0001\u0010\u0087\u0001\u001a\u0005\b»\u0001\u0010{R\u001f\u0010¿\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b½\u0001\u0010\u0087\u0001\u001a\u0005\b¾\u0001\u0010{R\u001f\u0010Â\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÀ\u0001\u0010\u0087\u0001\u001a\u0005\bÁ\u0001\u0010{R\u001f\u0010Å\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÃ\u0001\u0010\u0087\u0001\u001a\u0005\bÄ\u0001\u0010{R\u001f\u0010È\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÆ\u0001\u0010\u0087\u0001\u001a\u0005\bÇ\u0001\u0010{R\u001f\u0010Ë\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÉ\u0001\u0010\u0087\u0001\u001a\u0005\bÊ\u0001\u0010{R \u0010Ï\u0001\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÌ\u0001\u0010\u0087\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001R!\u0010Ô\u0001\u001a\u00030Ð\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0001\u0010\u0087\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R!\u0010Ù\u0001\u001a\u00030Õ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0001\u0010\u0087\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R!\u0010Þ\u0001\u001a\u00030Ú\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÛ\u0001\u0010\u0087\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R!\u0010á\u0001\u001a\u00030Ú\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010\u0087\u0001\u001a\u0006\bà\u0001\u0010Ý\u0001R!\u0010æ\u0001\u001a\u00030â\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bã\u0001\u0010\u0087\u0001\u001a\u0006\bä\u0001\u0010å\u0001R!\u0010é\u0001\u001a\u00030â\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bç\u0001\u0010\u0087\u0001\u001a\u0006\bè\u0001\u0010å\u0001R\"\u0010ì\u0001\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bê\u0001\u0010\u0087\u0001\u001a\u0006\bë\u0001\u0010\u0081\u0001R \u0010ï\u0001\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bí\u0001\u0010\u0087\u0001\u001a\u0006\bî\u0001\u0010Î\u0001R\u001f\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\bð\u0001\u0010ñ\u0001\u0012\u0005\bò\u0001\u0010\u000fR\u001f\u0010-\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\bó\u0001\u0010ñ\u0001\u0012\u0005\bô\u0001\u0010\u000fR\u001f\u0010.\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\bõ\u0001\u0010ñ\u0001\u0012\u0005\bö\u0001\u0010\u000fR\u001b\u0010ù\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001b\u0010ü\u0001\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u001b\u0010þ\u0001\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010û\u0001R\u001b\u0010\u0080\u0002\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010û\u0001R \u0010\u0084\u0002\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0081\u0002\u0010\u0087\u0001\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R\u001a\u0010\u0088\u0002\u001a\u00030\u0085\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002¨\u0006\u0089\u0002"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmAvatarViewV3;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "avatarSize", "", "m7KrVcu", "(I)V", "rE2D9ww", "()V", "Landroid/graphics/drawable/Drawable;", "avatarFillDrawable", "avatarIconDrawable", "avatarTopIconDrawable", "nZaGFW", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "pGHyP", "(I)I", "e13FQ6", "ajI4U", "iQPti", "yRhi0ouT", "ceTXybVl", "egsKh", "d3penA", "myMyVU", "aB0u11", "f4bPf", "Landroid/view/ViewGroup$LayoutParams;", "rCZ0V", "(I)Landroid/view/ViewGroup$LayoutParams;", "o2Yc6s8", "bJd1xA", "size", "sVizei", "cNOKsX", "pIeOLUO0", "u4hrVG5i", "cSo0B", "avatarType", "avatarState", "setAvatarStyle", "(III)V", "sgCXktTD", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/view/View;", "p0", "onClick", "(Landroid/view/View;)V", "Landroid/graphics/Bitmap;", ThreatDetectionStatus.TYPE_BLOCK_MODE, "setAvatarImageFillBitmap", "(Landroid/graphics/Bitmap;)V", "drawable", "setAvatarImageFillDrawable", "(Landroid/graphics/drawable/Drawable;)V", "resId", "setAvatarImageFillResource", "Landroid/net/Uri;", "uri", "setAvatarImageFillURI", "(Landroid/net/Uri;)V", "setAvatarIconBitmap", "setAvatarIconDrawable", "setAvatarIconResource", "setAvatarIconURI", "setAvatarTopIconBitmap", "setAvatarTopIconDrawable", "setAvatarTopIconResource", "setAvatarTopIconURI", "", "text", "setInitials", "(Ljava/lang/CharSequence;)V", "color", "setInitialsBackgroundColor", "Landroid/content/res/ColorStateList;", "colors", "(Landroid/content/res/ColorStateList;)V", "setInitialsTextColor", "", "colorPickerKey", "(Ljava/lang/String;)V", "setInitialsBackgroundColorResource", "setIconBackgroundColor", "child", "index", "addView", "(Landroid/view/View;I)V", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", SFConstants.VIEW, "removeView", "removeAllViews", "removeViewAt", "start", "count", "removeViews", "removeAllViewsInLayout", "removeViewInLayout", "removeViewsInLayout", "background", "setBackground", "setBackgroundDrawable", "setBackgroundColor", "resid", "setBackgroundResource", "tint", "setBackgroundTintList", "getAvatarSize", "()I", "getAvatarType", "getAvatarState", "getInitials", "()Ljava/lang/CharSequence;", "getAvatarBackground", "()Landroid/graphics/drawable/Drawable;", "getAvatarContentDrawable", "getAvatarTopIconDrawable", "contentDescription", "setContentDescription", "njNibPNp", "Lkotlin/Lazy;", "getDimenSmallAvatarPx", "dimenSmallAvatarPx", "vo5p9AUA", "getDimenRegularAvatarPx", "dimenRegularAvatarPx", "gmzPK", "getDimenLargeAvatarPx", "dimenLargeAvatarPx", "zYD7SXW6", "getDimenExtraLargeAvatarPx", "dimenExtraLargeAvatarPx", "xINpNt2d", "getDimenTopIconSizePx", "dimenTopIconSizePx", "fdmP9GD", "getDimenTopIconSizeRegularPx", "dimenTopIconSizeRegularPx", "vskcqLTQ", "getDimenTopIconSizeLargePx", "dimenTopIconSizeLargePx", "pz7TsV", "getDimenTopIconSizeExtraLargePx", "dimenTopIconSizeExtraLargePx", "dNE3s", "getDimenTopIconPaddingPx", "dimenTopIconPaddingPx", "i2VlO", "getDimenSmallAvatarStrokeWidthPx", "dimenSmallAvatarStrokeWidthPx", "zigsCJW", "getDimenIconAvatarStrokeWidthPx", "dimenIconAvatarStrokeWidthPx", "ca3iT", "getDimenAvatarStrokeWidthPx", "dimenAvatarStrokeWidthPx", "bBHqyf", "getDimenExtraLargeAvatarStrokeWidthPx", "dimenExtraLargeAvatarStrokeWidthPx", "xnFvJEz", "getDimen2Px", "dimen2Px", "cOkM2", "getDimen4Px", "dimen4Px", "sRtu3PUY", "getDimen6Px", "dimen6Px", "ytgMq", "getDimen16Px", "dimen16Px", "lw3QOa", "getDimen32Px", "dimen32Px", "qLTwSRg", "getDimen64Px", "dimen64Px", "kEFka3", "getTextAppearanceSubTextSemiBold", "textAppearanceSubTextSemiBold", "nhkrxQ", "getTextAppearanceBodyBold", "textAppearanceBodyBold", "gzG2nSGx", "getTextAppearanceTitle3Bold", "textAppearanceTitle3Bold", "aunfN", "getTextAppearanceDisplay1Medium", "textAppearanceDisplay1Medium", "lxTJQA", "getContainerLayout", "()Landroid/widget/FrameLayout;", "containerLayout", "Lcom/google/android/material/imageview/ShapeableImageView;", "c7YX1WU9", "getIvAvatar", "()Lcom/google/android/material/imageview/ShapeableImageView;", "ivAvatar", "Lnet/one97/paytm/design/element/PaytmTextView;", "unpHX", "getPaytmTextView", "()Lnet/one97/paytm/design/element/PaytmTextView;", "paytmTextView", "Landroid/widget/ImageView;", "jac3rpKK", "getIvIcon", "()Landroid/widget/ImageView;", "ivIcon", "egwiL", "getIvSelectedIcon", "ivSelectedIcon", "Landroid/graphics/drawable/GradientDrawable;", "hPPIn", "getAvatarBackgroundDrawable", "()Landroid/graphics/drawable/GradientDrawable;", "avatarBackgroundDrawable", "tEbMphw", "getAvatarIconBackgroundDrawable", "avatarIconBackgroundDrawable", "vzUOf", "getTopIconBackgroundDrawable", "topIconBackgroundDrawable", "tsE7SX", "getSelectedBorderView", "selectedBorderView", "rNBr2J6", "I", "getAvatarSize$annotations", "gWHlGdCk", "getAvatarType$annotations", "mmRtg", "getAvatarState$annotations", "iAc5tE", "Ljava/lang/CharSequence;", "avatarInitialsText", "jjhZYMmG", "Landroid/content/res/ColorStateList;", "avatarInitialsBackgroundColor", "xDFeab8G", "avatarInitialTextColor", "kTQyJgB", "avatarIconBackgroundColor", "qfNLGfG", "getAvatarDefaultBgColor", "()Landroid/content/res/ColorStateList;", "avatarDefaultBgColor", "", "iKLSkMU1", "Z", "isSelected", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmAvatarViewV3 extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final Lazy textAppearanceDisplay1Medium;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy dimenExtraLargeAvatarStrokeWidthPx;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Lazy ivAvatar;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy dimen4Px;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy dimenAvatarStrokeWidthPx;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy dimenTopIconPaddingPx;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Lazy ivSelectedIcon;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy dimenTopIconSizeRegularPx;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public int avatarType;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy dimenLargeAvatarPx;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Lazy textAppearanceTitle3Bold;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final Lazy avatarBackgroundDrawable;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy dimenSmallAvatarStrokeWidthPx;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public CharSequence avatarInitialsText;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public boolean isSelected;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final Lazy ivIcon;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public ColorStateList avatarInitialsBackgroundColor;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Lazy textAppearanceSubTextSemiBold;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public ColorStateList avatarIconBackgroundColor;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy dimen32Px;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final Lazy containerLayout;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public int avatarState;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final Lazy textAppearanceBodyBold;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy dimenSmallAvatarPx;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy dimenTopIconSizeExtraLargePx;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy dimen64Px;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final Lazy avatarDefaultBgColor;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public int avatarSize;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy dimen6Px;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final Lazy avatarIconBackgroundDrawable;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final Lazy selectedBorderView;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy paytmTextView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy dimenRegularAvatarPx;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy dimenTopIconSizeLargePx;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final Lazy topIconBackgroundDrawable;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public ColorStateList avatarInitialTextColor;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy dimenTopIconSizePx;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy dimen2Px;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy dimen16Px;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy dimenExtraLargeAvatarPx;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy dimenIconAvatarStrokeWidthPx;

    public /* synthetic */ PaytmAvatarViewV3(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    public static final GradientDrawable aNB31q(PaytmAvatarViewV3 paytmAvatarViewV3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(paytmAvatarViewV3.getDimenIconAvatarStrokeWidthPx(), XbU7b.eszJ2B0a.eLbhX59K(paytmAvatarViewV3.getIvAvatar(), AAnYcst.borderNeutralWeak));
        return gradientDrawable;
    }

    public static final int akPTh9t(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_extra_large_size);
    }

    public static final ImageView asrpyB(Context context, PaytmAvatarViewV3 paytmAvatarViewV3) {
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(N1vNRFSd.select_themed);
        imageView.setBackground(paytmAvatarViewV3.getTopIconBackgroundDrawable());
        int dimenTopIconPaddingPx = paytmAvatarViewV3.getDimenTopIconPaddingPx();
        imageView.setPadding(dimenTopIconPaddingPx, dimenTopIconPaddingPx, dimenTopIconPaddingPx, dimenTopIconPaddingPx);
        return imageView;
    }

    public static final ImageView ax4dV(Context context) {
        return new ImageView(context);
    }

    public static final int baBvqf(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_small_size);
    }

    public static final int bzHsCEa(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.dimen_04);
    }

    public static final int cn2fu(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_top_icon_small_size);
    }

    public static final int dhljW(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_large_size);
    }

    public static final FrameLayout fIz14cTt(Context context) {
        return new FrameLayout(context);
    }

    public static final int gGesuy64(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmAvatarViewV3.getPaytmTextView(), AAnYcst.paytmTextAppearanceDisplay1Medium);
    }

    public static final int gOqrBax(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.dimen_32);
    }

    public static final int gbFHS2(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_top_icon_extra_large_size);
    }

    private final GradientDrawable getAvatarBackgroundDrawable() {
        return (GradientDrawable) this.avatarBackgroundDrawable.getValue();
    }

    private final ColorStateList getAvatarDefaultBgColor() {
        return (ColorStateList) this.avatarDefaultBgColor.getValue();
    }

    private final GradientDrawable getAvatarIconBackgroundDrawable() {
        return (GradientDrawable) this.avatarIconBackgroundDrawable.getValue();
    }

    private final FrameLayout getContainerLayout() {
        return (FrameLayout) this.containerLayout.getValue();
    }

    private final int getDimen16Px() {
        return ((Number) this.dimen16Px.getValue()).intValue();
    }

    private final int getDimen2Px() {
        return ((Number) this.dimen2Px.getValue()).intValue();
    }

    private final int getDimen32Px() {
        return ((Number) this.dimen32Px.getValue()).intValue();
    }

    private final int getDimen4Px() {
        return ((Number) this.dimen4Px.getValue()).intValue();
    }

    private final int getDimen64Px() {
        return ((Number) this.dimen64Px.getValue()).intValue();
    }

    private final int getDimen6Px() {
        return ((Number) this.dimen6Px.getValue()).intValue();
    }

    private final int getDimenAvatarStrokeWidthPx() {
        return ((Number) this.dimenAvatarStrokeWidthPx.getValue()).intValue();
    }

    private final int getDimenExtraLargeAvatarPx() {
        return ((Number) this.dimenExtraLargeAvatarPx.getValue()).intValue();
    }

    private final int getDimenExtraLargeAvatarStrokeWidthPx() {
        return ((Number) this.dimenExtraLargeAvatarStrokeWidthPx.getValue()).intValue();
    }

    private final int getDimenIconAvatarStrokeWidthPx() {
        return ((Number) this.dimenIconAvatarStrokeWidthPx.getValue()).intValue();
    }

    private final int getDimenLargeAvatarPx() {
        return ((Number) this.dimenLargeAvatarPx.getValue()).intValue();
    }

    private final int getDimenRegularAvatarPx() {
        return ((Number) this.dimenRegularAvatarPx.getValue()).intValue();
    }

    private final int getDimenSmallAvatarPx() {
        return ((Number) this.dimenSmallAvatarPx.getValue()).intValue();
    }

    private final int getDimenSmallAvatarStrokeWidthPx() {
        return ((Number) this.dimenSmallAvatarStrokeWidthPx.getValue()).intValue();
    }

    private final int getDimenTopIconPaddingPx() {
        return ((Number) this.dimenTopIconPaddingPx.getValue()).intValue();
    }

    private final int getDimenTopIconSizeExtraLargePx() {
        return ((Number) this.dimenTopIconSizeExtraLargePx.getValue()).intValue();
    }

    private final int getDimenTopIconSizeLargePx() {
        return ((Number) this.dimenTopIconSizeLargePx.getValue()).intValue();
    }

    private final int getDimenTopIconSizePx() {
        return ((Number) this.dimenTopIconSizePx.getValue()).intValue();
    }

    private final int getDimenTopIconSizeRegularPx() {
        return ((Number) this.dimenTopIconSizeRegularPx.getValue()).intValue();
    }

    private final ShapeableImageView getIvAvatar() {
        return (ShapeableImageView) this.ivAvatar.getValue();
    }

    private final ImageView getIvIcon() {
        return (ImageView) this.ivIcon.getValue();
    }

    private final ImageView getIvSelectedIcon() {
        return (ImageView) this.ivSelectedIcon.getValue();
    }

    private final PaytmTextView getPaytmTextView() {
        return (PaytmTextView) this.paytmTextView.getValue();
    }

    private final FrameLayout getSelectedBorderView() {
        return (FrameLayout) this.selectedBorderView.getValue();
    }

    private final int getTextAppearanceBodyBold() {
        return ((Number) this.textAppearanceBodyBold.getValue()).intValue();
    }

    private final int getTextAppearanceDisplay1Medium() {
        return ((Number) this.textAppearanceDisplay1Medium.getValue()).intValue();
    }

    private final int getTextAppearanceSubTextSemiBold() {
        return ((Number) this.textAppearanceSubTextSemiBold.getValue()).intValue();
    }

    private final int getTextAppearanceTitle3Bold() {
        return ((Number) this.textAppearanceTitle3Bold.getValue()).intValue();
    }

    private final Drawable getTopIconBackgroundDrawable() {
        return (Drawable) this.topIconBackgroundDrawable.getValue();
    }

    public static final int hOK23P5(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.dimen_16);
    }

    public static final int htsFy(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.dimen_01);
    }

    public static final int jNLC3lHE(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.dimen_64);
    }

    public static final int jwHWK(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmAvatarViewV3.getPaytmTextView(), AAnYcst.paytmTextAppearanceSubTextSemiBold);
    }

    public static final PaytmTextView k1RnCK1W(Context context) {
        return new PaytmTextView(context, null, 0, 0, 14, null);
    }

    public static final int kOOHmYh(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.dimen_06);
    }

    public static final int oFBLnx7(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_top_icon_padding);
    }

    public static final int oG3PNj(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmAvatarViewV3.getPaytmTextView(), AAnYcst.paytmTextAppearanceBodyBold);
    }

    public static final int oqgjooY(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_extra_large_stroke_width);
    }

    public static final int pXVfQS(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_regular_size);
    }

    public static final Drawable pfHToxF(Context context) {
        return RFQ3AA8.osx7Pl0E(context, N1vNRFSd.avatar_top_icon_background);
    }

    public static final FrameLayout pv6OM(Context context) {
        return new FrameLayout(context);
    }

    public static final int qCP0O(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_top_icon_regular_size);
    }

    public static final int r5PETn(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmAvatarViewV3.getPaytmTextView(), AAnYcst.paytmTextAppearanceTitle3Bold);
    }

    public static /* synthetic */ void rrOpSI(PaytmAvatarViewV3 paytmAvatarViewV3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmAvatarViewV3.avatarSize;
        }
        paytmAvatarViewV3.m7KrVcu(i10);
    }

    public static /* synthetic */ void setAvatarStyle$default(PaytmAvatarViewV3 paytmAvatarViewV3, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = paytmAvatarViewV3.avatarType;
        }
        if ((i13 & 2) != 0) {
            i11 = paytmAvatarViewV3.avatarSize;
        }
        if ((i13 & 4) != 0) {
            i12 = paytmAvatarViewV3.avatarState;
        }
        paytmAvatarViewV3.setAvatarStyle(i10, i11, i12);
    }

    public static final GradientDrawable sgXstV() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        return gradientDrawable;
    }

    public static final int supclA(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_top_icon_large_size);
    }

    public static final int wZvYQ(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_stroke_width);
    }

    public static final ColorStateList ydGaB1bU(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(paytmAvatarViewV3, AAnYcst.pastel02Weak));
    }

    public static final int yiLiUsMh(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.dimen_02);
    }

    public static final ShapeableImageView zgyCN88q(Context context) {
        return new ShapeableImageView(context);
    }

    public static final int zlPyDfl(PaytmAvatarViewV3 paytmAvatarViewV3) {
        return W7Cnq5.aXYSYCVY(paytmAvatarViewV3, LNd998w.avatar_small_stroke_width);
    }

    public final void aB0u11() {
        getContainerLayout().removeView(getIvAvatar());
        getContainerLayout().removeView(getPaytmTextView());
        getIvAvatar().clearColorFilter();
        if (this.isSelected) {
            getSelectedBorderView().removeAllViews();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        if ((child != null ? child.getParent() : null) != null) {
            ViewParent parent = child.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(child);
            }
        }
        super.addView(child, index);
    }

    public final int ajI4U(int avatarSize) {
        if (avatarSize == 0) {
            return getTextAppearanceSubTextSemiBold();
        }
        if (avatarSize == 1) {
            return getTextAppearanceBodyBold();
        }
        if (avatarSize != 2) {
            return avatarSize != 3 ? getTextAppearanceBodyBold() : getTextAppearanceDisplay1Medium();
        }
        return getTextAppearanceTitle3Bold();
    }

    public final void bJd1xA() {
        if (this.isSelected) {
            getContainerLayout().removeView(getIvIcon());
            getIvSelectedIcon().setLayoutParams(rCZ0V(this.avatarSize));
            ViewGroup.LayoutParams layoutParams = getIvSelectedIcon().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).gravity = 8388661;
            super.addView(getIvSelectedIcon());
            return;
        }
        super.removeView(getIvSelectedIcon());
        int i10 = this.avatarState;
        if (i10 == 1 || i10 == 2) {
            f4bPf(this.avatarSize);
        }
    }

    public final void cNOKsX() {
        getAvatarBackgroundDrawable().setColor(this.avatarInitialsBackgroundColor);
    }

    public final void cSo0B() {
        String string;
        CharSequence contentDescription = getContentDescription();
        String string2 = contentDescription != null ? contentDescription.toString() : null;
        if (string2 == null || StringsKt.isBlank(string2)) {
            int i10 = this.avatarType;
            String str = "Avatar";
            if (i10 == 0) {
                CharSequence charSequence = this.avatarInitialsText;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                if (string.length() > 0) {
                    str = "Avatar with initials " + string;
                }
            } else if (i10 == 1) {
                int i11 = this.avatarState;
                if (i11 == 1) {
                    str = "Profile picture with top icon";
                } else if (i11 != 2) {
                    str = i11 != 3 ? "Profile picture" : "Selected profile picture";
                } else {
                    str = "Profile picture with bottom icon";
                }
            } else if (i10 == 2) {
                int i12 = this.avatarState;
                if (i12 == 1) {
                    str = "Icon with top indicator";
                } else if (i12 != 2) {
                    str = i12 != 3 ? "Icon" : "Selected icon";
                } else {
                    str = "Icon with bottom indicator";
                }
            } else if (i10 == 3) {
                int i13 = this.avatarState;
                if (i13 == 1) {
                    str = "Logo with top icon";
                } else if (i13 != 2) {
                    str = i13 != 3 ? "Logo" : "Selected logo";
                } else {
                    str = "Logo with bottom icon";
                }
            }
            super.setContentDescription(str);
        }
    }

    public final void ceTXybVl() {
        aB0u11();
        getAvatarBackgroundDrawable().setColor(getAvatarDefaultBgColor());
        getContainerLayout().setBackground(getAvatarBackgroundDrawable());
        getIvAvatar().setImageDrawable(null);
        getIvAvatar().setScaleType(ImageView.ScaleType.CENTER_CROP);
        getIvAvatar().setLayoutParams(sVizei(-1));
        getContainerLayout().addView(getIvAvatar());
        ViewGroup.LayoutParams layoutParams = getIvAvatar().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        myMyVU();
    }

    public final void d3penA(int avatarSize) {
        aB0u11();
        getPaytmTextView().setLayoutParams(sVizei(-2));
        setInitialsBackgroundColor(this.avatarInitialsBackgroundColor);
        getContainerLayout().setBackground(getAvatarBackgroundDrawable());
        PaytmTextView paytmTextView = getPaytmTextView();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paytmTextView.setTextAppearance(context, ajI4U(avatarSize));
        getPaytmTextView().setText(this.avatarInitialsText);
        getPaytmTextView().setTextColor(this.avatarInitialTextColor);
        getContainerLayout().addView(getPaytmTextView());
        ViewGroup.LayoutParams layoutParams = getPaytmTextView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        myMyVU();
    }

    public final int e13FQ6(int avatarSize) {
        if (avatarSize == 0) {
            return getDimen16Px();
        }
        if (avatarSize == 1) {
            return getDimen32Px();
        }
        if (avatarSize != 2) {
            return avatarSize != 3 ? getDimen32Px() : getDimen64Px();
        }
        return getDimen32Px();
    }

    public final void egsKh(int avatarSize) {
        aB0u11();
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setInitialsBackgroundColor(ColorStateList.valueOf(RFQ3AA8.eLbhX59K(getContext(), rfq3aa8.zDWsfFRp(context, AAnYcst.backgroundOffset2Medium))));
        getIvAvatar().setImageDrawable(null);
        getIvAvatar().setLayoutParams(sVizei(e13FQ6(avatarSize)));
        getIvAvatar().setShapeAppearanceModel(getIvAvatar().getShapeAppearanceModel().bsO5Vo().rJCQt16(0, 0.0f).uTIfLNK0());
        getIvAvatar().setColorFilter(XbU7b.eszJ2B0a.eLbhX59K(getIvAvatar(), AAnYcst.iconNeutralStrong), PorterDuff.Mode.SRC_IN);
        setIconBackgroundColor(this.avatarIconBackgroundColor);
        getContainerLayout().setBackground(getAvatarIconBackgroundDrawable());
        ViewGroup.LayoutParams layoutParams = getIvAvatar().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        getContainerLayout().addView(getIvAvatar());
        myMyVU();
    }

    public final void f4bPf(int avatarSize) {
        getIvIcon().setLayoutParams(rCZ0V(avatarSize));
        getIvIcon().setBackground(getTopIconBackgroundDrawable());
        ImageView ivIcon = getIvIcon();
        int dimenTopIconPaddingPx = getDimenTopIconPaddingPx();
        ivIcon.setPadding(dimenTopIconPaddingPx, dimenTopIconPaddingPx, dimenTopIconPaddingPx, dimenTopIconPaddingPx);
        getIvIcon().setColorFilter(XbU7b.eszJ2B0a.eLbhX59K(getIvIcon(), AAnYcst.iconNeutralStrong), PorterDuff.Mode.SRC_IN);
        ViewGroup.LayoutParams layoutParams = getIvIcon().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = this.avatarState == 1 ? 8388661 : 8388693;
        getContainerLayout().addView(getIvIcon());
    }

    public final Drawable getAvatarBackground() {
        return getAvatarBackgroundDrawable();
    }

    public final Drawable getAvatarContentDrawable() {
        Drawable drawable = getIvAvatar().getDrawable();
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        return drawable;
    }

    public final int getAvatarSize() {
        return this.avatarSize;
    }

    public final int getAvatarState() {
        return this.avatarState;
    }

    public final Drawable getAvatarTopIconDrawable() {
        Drawable drawable = getIvIcon().getDrawable();
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        return drawable;
    }

    public final int getAvatarType() {
        return this.avatarType;
    }

    /* JADX INFO: renamed from: getInitials, reason: from getter */
    public final CharSequence getAvatarInitialsText() {
        return this.avatarInitialsText;
    }

    public final int iQPti(int avatarSize) {
        if (avatarSize == 0) {
            return getDimenSmallAvatarStrokeWidthPx();
        }
        if (avatarSize == 1) {
            return getDimenAvatarStrokeWidthPx();
        }
        if (avatarSize != 2) {
            return avatarSize != 3 ? getDimenAvatarStrokeWidthPx() : getDimenExtraLargeAvatarStrokeWidthPx();
        }
        return getDimenAvatarStrokeWidthPx();
    }

    public final void m7KrVcu(int avatarSize) {
        int iPGHyP = pGHyP(avatarSize);
        int iYRhi0ouT = yRhi0ouT(avatarSize);
        if (this.isSelected) {
            getContainerLayout().setLayoutParams(sVizei(iPGHyP - iYRhi0ouT));
            ViewGroup.LayoutParams layoutParams = getContainerLayout().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
            getSelectedBorderView().setLayoutParams(sVizei(iPGHyP));
            ViewGroup.LayoutParams layoutParams2 = getSelectedBorderView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
            FrameLayout selectedBorderView = getSelectedBorderView();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setStroke(iQPti(avatarSize), XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.borderPrimaryStrong));
            selectedBorderView.setBackground(gradientDrawable);
            int i10 = this.avatarType;
            if (i10 == 1 || i10 == 3) {
                getIvAvatar().setShapeAppearanceModel(getIvAvatar().getShapeAppearanceModel().bsO5Vo().yxejkub((pGHyP(avatarSize) - iYRhi0ouT) / 2).uTIfLNK0());
            }
        } else {
            getContainerLayout().setLayoutParams(sVizei(iPGHyP));
            ViewGroup.LayoutParams layoutParams3 = getContainerLayout().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
            int i11 = this.avatarType;
            if (i11 == 1 || i11 == 3) {
                getIvAvatar().setShapeAppearanceModel(getIvAvatar().getShapeAppearanceModel().bsO5Vo().yxejkub(pGHyP(avatarSize) / 2).uTIfLNK0());
            }
        }
        GradientDrawable avatarBackgroundDrawable = getAvatarBackgroundDrawable();
        avatarBackgroundDrawable.setSize(iPGHyP, iPGHyP);
        getContainerLayout().setBackground(avatarBackgroundDrawable);
    }

    public final void myMyVU() {
        removeAllViews();
        if (!this.isSelected) {
            super.addView(getContainerLayout());
        } else {
            getSelectedBorderView().addView(getContainerLayout());
            super.addView(getSelectedBorderView());
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0010  */
    public final void nZaGFW(Drawable avatarFillDrawable, Drawable avatarIconDrawable, Drawable avatarTopIconDrawable) {
        int i10 = this.avatarType;
        if (i10 == 1) {
            setAvatarImageFillDrawable(avatarFillDrawable);
        } else if (i10 == 2) {
            setAvatarIconDrawable(avatarIconDrawable);
        } else if (i10 == 3) {
            setAvatarImageFillDrawable(avatarFillDrawable);
        }
        int i11 = this.avatarState;
        if (i11 == 1 || i11 == 2) {
            setAvatarTopIconDrawable(avatarTopIconDrawable);
        }
    }

    public final void o2Yc6s8() {
        if (this.isSelected) {
            getContainerLayout().removeView(getIvIcon());
            super.removeView(getContainerLayout());
        } else {
            super.removeView(getIvIcon());
            getSelectedBorderView().removeView(getContainerLayout());
            super.removeView(getSelectedBorderView());
        }
        rrOpSI(this, 0, 1, null);
        myMyVU();
        bJd1xA();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p10) {
        this.isSelected = !this.isSelected;
        o2Yc6s8();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayoutParams().width == -2 && getLayoutParams().height == -2) {
            return;
        }
        getLayoutParams().width = -2;
        getLayoutParams().height = -2;
    }

    public final int pGHyP(int avatarSize) {
        if (avatarSize == 0) {
            return getDimenSmallAvatarPx();
        }
        if (avatarSize == 1) {
            return getDimenRegularAvatarPx();
        }
        if (avatarSize != 2) {
            return avatarSize != 3 ? getDimenRegularAvatarPx() : getDimenExtraLargeAvatarPx();
        }
        return getDimenLargeAvatarPx();
    }

    public final void pIeOLUO0() {
        getAvatarIconBackgroundDrawable().setColor(this.avatarIconBackgroundColor);
    }

    public final ViewGroup.LayoutParams rCZ0V(int avatarSize) {
        if (avatarSize == 0) {
            return new FrameLayout.LayoutParams(getDimenTopIconSizePx(), getDimenTopIconSizePx());
        }
        if (avatarSize == 1) {
            return new FrameLayout.LayoutParams(getDimenTopIconSizeRegularPx(), getDimenTopIconSizeRegularPx());
        }
        if (avatarSize != 2) {
            return avatarSize != 3 ? new FrameLayout.LayoutParams(getDimenTopIconSizePx(), getDimenTopIconSizePx()) : new FrameLayout.LayoutParams(getDimenTopIconSizeExtraLargePx(), getDimenTopIconSizeExtraLargePx());
        }
        return new FrameLayout.LayoutParams(getDimenTopIconSizeLargePx(), getDimenTopIconSizeLargePx());
    }

    public final void rE2D9ww() {
        int i10 = this.avatarState;
        if (i10 == 0) {
            sgCXktTD();
            return;
        }
        if (i10 == 1) {
            sgCXktTD();
            cNOKsX();
            f4bPf(this.avatarSize);
        } else if (i10 == 2) {
            sgCXktTD();
            f4bPf(this.avatarSize);
        } else if (i10 == 3) {
            sgCXktTD();
            onClick(this);
        } else {
            throw new IllegalArgumentException("Invalid avatar state received: " + this.avatarState);
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        super.removeAllViewsInLayout();
    }

    public final ViewGroup.LayoutParams sVizei(int size) {
        return new FrameLayout.LayoutParams(size, size);
    }

    public final void setAvatarIconBitmap(Bitmap bm2) {
        getIvAvatar().setImageBitmap(bm2);
    }

    public final void setAvatarIconDrawable(Drawable drawable) {
        getIvAvatar().setImageDrawable(drawable);
        if (this.avatarType == 2) {
            getIvAvatar().setColorFilter(XbU7b.eszJ2B0a.eLbhX59K(getIvAvatar(), AAnYcst.iconNeutralStrong), PorterDuff.Mode.SRC_IN);
        }
    }

    public final void setAvatarIconResource(int resId) {
        getIvAvatar().setImageResource(resId);
    }

    public final void setAvatarIconURI(Uri uri) {
        getIvAvatar().setImageURI(uri);
    }

    public final void setAvatarImageFillBitmap(Bitmap bm2) {
        getIvAvatar().setImageBitmap(bm2);
    }

    public final void setAvatarImageFillDrawable(Drawable drawable) {
        getIvAvatar().setImageDrawable(drawable);
    }

    public final void setAvatarImageFillResource(int resId) {
        getIvAvatar().setImageResource(resId);
    }

    public final void setAvatarImageFillURI(Uri uri) {
        getIvAvatar().setImageURI(uri);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    public final void setAvatarStyle(int avatarType, int avatarSize, int avatarState) {
        cSo0B();
        getContainerLayout().removeAllViews();
        getSelectedBorderView().removeAllViews();
        super.removeAllViews();
        setOnClickListener(null);
        this.isSelected = false;
        this.avatarType = avatarType;
        this.avatarSize = avatarSize;
        this.avatarState = avatarState;
        m7KrVcu(avatarSize);
        if (avatarType == 0) {
            setOnClickListener(this);
            d3penA(avatarSize);
        } else if (avatarType == 1) {
            setOnClickListener(this);
            ceTXybVl();
        } else if (avatarType == 2) {
            setOnClickListener(this);
            cNOKsX();
            egsKh(avatarSize);
        } else if (avatarType == 3) {
            setOnClickListener(this);
            ceTXybVl();
        }
        rE2D9ww();
    }

    public final void setAvatarTopIconBitmap(Bitmap bm2) {
        getIvIcon().setImageBitmap(bm2);
    }

    public final void setAvatarTopIconDrawable(Drawable drawable) {
        getIvIcon().setImageDrawable(drawable);
        getIvIcon().setColorFilter(XbU7b.eszJ2B0a.eLbhX59K(getIvIcon(), AAnYcst.iconNeutralStrong), PorterDuff.Mode.SRC_IN);
    }

    public final void setAvatarTopIconResource(int resId) {
        getIvIcon().setImageResource(resId);
    }

    public final void setAvatarTopIconURI(Uri uri) {
        getIvIcon().setImageURI(uri);
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence contentDescription) {
        super.setContentDescription(contentDescription);
        cSo0B();
    }

    public final void setIconBackgroundColor(int color) {
        setIconBackgroundColor(ColorStateList.valueOf(color));
    }

    public final void setInitials(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.avatarInitialsText = text;
        getPaytmTextView().setText(this.avatarInitialsText);
        cSo0B();
    }

    public final void setInitialsBackgroundColor(int color) {
        setInitialsBackgroundColor(ColorStateList.valueOf(color));
    }

    public final void setInitialsBackgroundColorResource(int resId) {
        setInitialsBackgroundColor(RFQ3AA8.zDWsfFRp(getContext(), resId));
    }

    public final void setInitialsTextColor(int color) {
        setInitialsTextColor(ColorStateList.valueOf(color));
    }

    public final void sgCXktTD() {
        getContainerLayout().removeView(getIvIcon());
    }

    public final void u4hrVG5i() {
        getPaytmTextView().setTextColor(this.avatarInitialTextColor);
    }

    public final int yRhi0ouT(int avatarSize) {
        int dimen2Px;
        if (avatarSize != 0) {
            dimen2Px = (avatarSize == 1 || avatarSize == 2 || avatarSize != 3) ? getDimen4Px() : getDimen6Px();
        } else {
            dimen2Px = getDimen2Px();
        }
        return dimen2Px * 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmAvatarViewV3(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dimenSmallAvatarPx = LazyKt.lazy(new Function0() { // from class: dd.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.baBvqf(this.njNibPNp));
            }
        });
        this.dimenRegularAvatarPx = LazyKt.lazy(new Function0() { // from class: dd.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.pXVfQS(this.njNibPNp));
            }
        });
        this.dimenLargeAvatarPx = LazyKt.lazy(new Function0() { // from class: dd.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.dhljW(this.njNibPNp));
            }
        });
        this.dimenExtraLargeAvatarPx = LazyKt.lazy(new Function0() { // from class: dd.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.akPTh9t(this.njNibPNp));
            }
        });
        this.dimenTopIconSizePx = LazyKt.lazy(new Function0() { // from class: dd.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.cn2fu(this.njNibPNp));
            }
        });
        this.dimenTopIconSizeRegularPx = LazyKt.lazy(new Function0() { // from class: dd.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.qCP0O(this.njNibPNp));
            }
        });
        this.dimenTopIconSizeLargePx = LazyKt.lazy(new Function0() { // from class: dd.RkdvoZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.supclA(this.njNibPNp));
            }
        });
        this.dimenTopIconSizeExtraLargePx = LazyKt.lazy(new Function0() { // from class: dd.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.gbFHS2(this.njNibPNp));
            }
        });
        this.dimenTopIconPaddingPx = LazyKt.lazy(new Function0() { // from class: dd.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.oFBLnx7(this.njNibPNp));
            }
        });
        this.dimenSmallAvatarStrokeWidthPx = LazyKt.lazy(new Function0() { // from class: dd.ItX6BnZf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.zlPyDfl(this.njNibPNp));
            }
        });
        this.dimenIconAvatarStrokeWidthPx = LazyKt.lazy(new Function0() { // from class: dd.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.htsFy(this.njNibPNp));
            }
        });
        this.dimenAvatarStrokeWidthPx = LazyKt.lazy(new Function0() { // from class: dd.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.wZvYQ(this.njNibPNp));
            }
        });
        this.dimenExtraLargeAvatarStrokeWidthPx = LazyKt.lazy(new Function0() { // from class: dd.GMtmhHQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.oqgjooY(this.njNibPNp));
            }
        });
        this.dimen2Px = LazyKt.lazy(new Function0() { // from class: dd.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.yiLiUsMh(this.njNibPNp));
            }
        });
        this.dimen4Px = LazyKt.lazy(new Function0() { // from class: dd.EY5bX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.bzHsCEa(this.njNibPNp));
            }
        });
        this.dimen6Px = LazyKt.lazy(new Function0() { // from class: dd.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.kOOHmYh(this.njNibPNp));
            }
        });
        this.dimen16Px = LazyKt.lazy(new Function0() { // from class: dd.AfGFIA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.hOK23P5(this.njNibPNp));
            }
        });
        this.dimen32Px = LazyKt.lazy(new Function0() { // from class: dd.RNKsLmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.gOqrBax(this.njNibPNp));
            }
        });
        this.dimen64Px = LazyKt.lazy(new Function0() { // from class: dd.I1KGSb0S
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.jNLC3lHE(this.njNibPNp));
            }
        });
        this.textAppearanceSubTextSemiBold = LazyKt.lazy(new Function0() { // from class: dd.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.jwHWK(this.njNibPNp));
            }
        });
        this.textAppearanceBodyBold = LazyKt.lazy(new Function0() { // from class: dd.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.oG3PNj(this.njNibPNp));
            }
        });
        this.textAppearanceTitle3Bold = LazyKt.lazy(new Function0() { // from class: dd.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.r5PETn(this.njNibPNp));
            }
        });
        this.textAppearanceDisplay1Medium = LazyKt.lazy(new Function0() { // from class: dd.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAvatarViewV3.gGesuy64(this.njNibPNp));
            }
        });
        this.containerLayout = LazyKt.lazy(new Function0() { // from class: dd.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.fIz14cTt(context);
            }
        });
        this.ivAvatar = LazyKt.lazy(new Function0() { // from class: dd.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.zgyCN88q(context);
            }
        });
        this.paytmTextView = LazyKt.lazy(new Function0() { // from class: dd.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.k1RnCK1W(context);
            }
        });
        this.ivIcon = LazyKt.lazy(new Function0() { // from class: dd.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.ax4dV(context);
            }
        });
        this.ivSelectedIcon = LazyKt.lazy(new Function0() { // from class: dd.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.asrpyB(context, this);
            }
        });
        this.avatarBackgroundDrawable = LazyKt.lazy(new Function0() { // from class: dd.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.sgXstV();
            }
        });
        this.avatarIconBackgroundDrawable = LazyKt.lazy(new Function0() { // from class: dd.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.aNB31q(this.njNibPNp);
            }
        });
        this.topIconBackgroundDrawable = LazyKt.lazy(new Function0() { // from class: dd.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.pfHToxF(context);
            }
        });
        this.selectedBorderView = LazyKt.lazy(new Function0() { // from class: dd.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.pv6OM(context);
            }
        });
        this.avatarSize = 1;
        this.avatarType = 1;
        this.avatarDefaultBgColor = LazyKt.lazy(new Function0() { // from class: dd.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAvatarViewV3.ydGaB1bU(this.njNibPNp);
            }
        });
        int[] PaytmAvatarView = Bv3FS.PaytmAvatarView;
        Intrinsics.checkNotNullExpressionValue(PaytmAvatarView, "PaytmAvatarView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmAvatarView, 0, 0);
        this.avatarSize = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmAvatarView_avatarSize, 1);
        this.avatarType = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmAvatarView_avatarType, 1);
        this.avatarState = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmAvatarView_avatarState, 0);
        this.avatarInitialsText = typedArrayObtainStyledAttributes.getText(Bv3FS.PaytmAvatarView_avatarInitials);
        int i10 = Bv3FS.PaytmAvatarView_avatarInitialsBackgroundColor;
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        this.avatarInitialsBackgroundColor = ColorStateList.valueOf(typedArrayObtainStyledAttributes.getColor(i10, xbU7b.eLbhX59K(getIvAvatar(), AAnYcst.pastel02Weak)));
        this.avatarInitialTextColor = ColorStateList.valueOf(typedArrayObtainStyledAttributes.getColor(Bv3FS.PaytmAvatarView_avatarInitialsTextColor, xbU7b.eLbhX59K(getIvAvatar(), AAnYcst.pastel02Strong)));
        this.avatarIconBackgroundColor = ColorStateList.valueOf(typedArrayObtainStyledAttributes.getColor(Bv3FS.PaytmAvatarView_avatarIconBackgroundColor, xbU7b.eLbhX59K(getIvAvatar(), AAnYcst.backgroundOffset2Medium)));
        setAvatarStyle$default(this, 0, 0, 0, 7, null);
        nZaGFW(typedArrayObtainStyledAttributes.getDrawable(Bv3FS.PaytmAvatarView_avatarImageFillSrc), typedArrayObtainStyledAttributes.getDrawable(Bv3FS.PaytmAvatarView_avatarIconSrc), typedArrayObtainStyledAttributes.getDrawable(Bv3FS.PaytmAvatarView_avatarTopIconSrc));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setIconBackgroundColor(ColorStateList colors) {
        if (colors != null) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
            this.avatarIconBackgroundColor = colors;
            pIeOLUO0();
        }
    }

    public final void setInitialsBackgroundColor(ColorStateList colors) {
        if (colors != null) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
            this.avatarInitialsBackgroundColor = colors;
            cNOKsX();
        }
    }

    public final void setInitialsTextColor(ColorStateList colors) {
        if (colors != null) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
            this.avatarInitialTextColor = colors;
            u4hrVG5i();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if ((child != null ? child.getParent() : null) != null) {
            ViewParent parent = child.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(child);
            }
        }
        super.addView(child, index, params);
    }

    public final void setInitialsBackgroundColor(String colorPickerKey) {
        Intrinsics.checkNotNullParameter(colorPickerKey, "colorPickerKey");
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(Yc.W7Cnq5.aXYSYCVY(colorPickerKey));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        this.avatarInitialsBackgroundColor = colorStateListValueOf;
        cNOKsX();
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        if ((child != null ? child.getParent() : null) != null) {
            ViewParent parent = child.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(child);
            }
        }
        super.addView(child);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        if ((child != null ? child.getParent() : null) != null) {
            ViewParent parent = child.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(child);
            }
        }
        super.addView(child, params);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
        if ((child != null ? child.getParent() : null) != null) {
            ViewParent parent = child.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(child);
            }
        }
        super.addView(child, width, height);
    }

    private static /* synthetic */ void getAvatarSize$annotations() {
    }

    private static /* synthetic */ void getAvatarState$annotations() {
    }

    private static /* synthetic */ void getAvatarType$annotations() {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
    }
}
