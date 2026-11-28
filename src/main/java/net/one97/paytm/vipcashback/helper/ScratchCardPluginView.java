package net.one97.paytm.vipcashback.helper;

import Oa.zP.COsHXoE;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.imageview.ShapeableImageView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView;
import net.one97.paytm.vipcashback.pps.utils.LzHtV;
import net.one97.paytm.vipcashback.pps.utils.OhhnIqrf;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.utils.IJQvNt;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 ×\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002Ø\u0001B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J-\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J-\u0010#\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020\u000e*\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010&J\u001f\u0010/\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020'2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020'2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b1\u00100J5\u00104\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000eH\u0002¢\u0006\u0004\b6\u0010\u0010J\u0017\u00108\u001a\u00020\n2\u0006\u00107\u001a\u00020'H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020'H\u0002¢\u0006\u0004\b>\u0010*J'\u0010A\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u00142\u0006\u0010,\u001a\u00020'2\b\b\u0002\u0010@\u001a\u00020\n¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u000e¢\u0006\u0004\bC\u0010\u0010J1\u0010H\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u00010\u00142\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u000e2\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bJ\u0010KJ]\u0010S\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\n2F\u0010R\u001aB\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0015\u0012\u0013\u0018\u00010N¢\u0006\f\bO\u0012\b\bP\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010-¢\u0006\f\bO\u0012\b\bP\u0012\u0004\b\b(Q\u0012\u0004\u0012\u00020\u000e0M¢\u0006\u0004\bS\u0010TJ\u001b\u0010W\u001a\u00020\u000e*\u00020\u00142\b\b\u0002\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u0014¢\u0006\u0004\bZ\u0010&J\u0019\u0010]\u001a\u00020\u000e2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010`\u001a\u00020\u000e2\b\u0010G\u001a\u0004\u0018\u00010_H\u0016¢\u0006\u0004\b`\u0010aJ\u0019\u0010d\u001a\u00020\u000e2\b\u0010c\u001a\u0004\u0018\u00010bH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bg\u0010hJ7\u0010l\u001a\u00020\u000e2\u001c\u0010j\u001a\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010i2\b\u0010k\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bl\u0010mJ7\u0010n\u001a\u00020\u000e2\u001c\u0010j\u001a\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010i2\b\u0010k\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bn\u0010mJ7\u0010o\u001a\u00020\u000e2\u001c\u0010j\u001a\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010i2\b\u0010k\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bo\u0010mJ#\u0010t\u001a\u00020\u000e2\b\u0010q\u001a\u0004\u0018\u00010p2\b\u0010s\u001a\u0004\u0018\u00010rH\u0016¢\u0006\u0004\bt\u0010uJ#\u0010x\u001a\u00020\u000e2\b\u0010q\u001a\u0004\u0018\u00010p2\b\u0010w\u001a\u0004\u0018\u00010vH\u0016¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020\u0002¢\u0006\u0004\bz\u0010{J\r\u0010|\u001a\u00020\n¢\u0006\u0004\b|\u0010}J\r\u0010~\u001a\u00020\u000e¢\u0006\u0004\b~\u0010\u0010J\r\u0010\u007f\u001a\u00020\u000e¢\u0006\u0004\b\u007f\u0010\u0010J\u0011\u0010\u0080\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0010J\u0011\u0010\u0081\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u0010J\u0011\u0010\u0082\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0082\u0001\u0010\u0010Jh\u0010\u008a\u0001\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010'2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010'2\u001d\u0010\u0087\u0001\u001a\u0018\u0012\u0004\u0012\u00020'\u0018\u00010\u0085\u0001j\u000b\u0012\u0004\u0012\u00020'\u0018\u0001`\u0086\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010'2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010'H\u0096\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u009c\u0001\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009e\u0001\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009b\u0001R\u001a\u0010 \u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0098\u0001R\u0019\u0010£\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010¥\u0001\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u009b\u0001R\u001a\u0010§\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¦\u0001\u0010\u0090\u0001R.\u0010«\u0001\u001a\u0017\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000e\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001b\u0010®\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0019\u0010°\u0001\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010\u009b\u0001R\u0019\u0010²\u0001\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u009b\u0001R\u0019\u0010´\u0001\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u009b\u0001R\u0019\u0010·\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0019\u0010º\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001a\u0010¾\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001a\u0010Å\u0001\u001a\u00030Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u0019\u0010Ç\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010¶\u0001R\u001a\u0010?\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u00ad\u0001R\u0018\u0010@\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010\u008d\u0001R(\u0010Î\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÊ\u0001\u0010¶\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0005\bÍ\u0001\u0010*R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0018\u0010Ö\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001¨\u0006Ù\u0001"}, d2 = {"Lnet/one97/paytm/vipcashback/helper/ScratchCardPluginView;", "Landroid/widget/FrameLayout;", "Lnet/one97/paytm/vipcashback/pps/utils/Lx1jI;", "Lnet/one97/paytm/referral/utility/AAnYcst;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "", "hideHeader", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "", "eImdmIyv", "()V", "dhljW", "gbFHS2", "sgXstV", "Landroid/view/View;", SFConstants.VIEW, "times", "Lkotlin/Function0;", "onComplete", "mK94T", "(Landroid/view/View;ILkotlin/jvm/functions/Function0;)V", "supclA", "wtGiK9b", "container", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "Landroid/animation/Animator;", "animations", "sMxPLer", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)V", "htsFy", "(Landroid/view/View;)V", "", "deeplink", "sVizei", "(Ljava/lang/String;)V", "oqgjooY", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "mCardInfo", "gOqrBax", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)V", "bzHsCEa", "cardView", "targetPosition", "bsO5Vo", "(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)V", "oFBLnx7", "originalRedemptionType", "hOK23P5", "(Ljava/lang/String;)Z", "Landroid/graphics/drawable/GradientDrawable;", "getRoundedBorderDrawable", "()Landroid/graphics/drawable/GradientDrawable;", "message", "f4bPf", "primaryCardView", "isStripClickable", "yRhi0ouT", "(Landroid/view/View;Ljava/lang/String;Z)V", "qCP0O", "bonusRewardImageUrl", "secondaryCardView", "Laq/GU39Hcg;", "adapter", "ajI4U", "(Ljava/lang/String;Landroid/view/View;Laq/GU39Hcg;Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)V", "cn2fu", "(Laq/GU39Hcg;)V", "enableTouchEvent", "Lkotlin/Function4;", "Landroid/view/ViewGroup;", "Lkotlin/ParameterName;", "name", TooltipItemAddressModel.TYPE_ITEM, "itemCallback", "myMyVU", "(ZLkotlin/jvm/functions/Function4;)V", "", "duration", "aNB31q", "(Landroid/view/View;J)V", "topView", "akPTh9t", "Lnet/one97/paytm/vipcashback/helper/XbU7b;", "it", "pe41HzYS", "(Lnet/one97/paytm/vipcashback/helper/XbU7b;)V", "Laq/RFQ3AA8;", "setAdapter", "(Laq/RFQ3AA8;)V", "Landroidx/viewpager2/widget/ViewPager2$Lx1jI;", "pageTransformer", "setSnapMovementsInCards", "(Landroidx/viewpager2/widget/ViewPager2$Lx1jI;)V", "Landroidx/viewpager2/widget/ViewPager2;", "getMainViewPager", "()Landroidx/viewpager2/widget/ViewPager2;", "LZp/AAnYcst;", "quadruple", "isSFResponseSuccess", "setCashbackPoint", "(LZp/AAnYcst;Ljava/lang/Boolean;)V", "setCashbackWon", "setCashbackVoucher", "Lnet/one97/storefront/network/RequestType;", "requestType", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "data", "xtDvlagA", "(Lnet/one97/storefront/network/RequestType;Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "", AddMoneyConstants.THIRD_PARTY_ERROR, "dSqtT", "(Lnet/one97/storefront/network/RequestType;Ljava/lang/Throwable;)V", "getScratchCardInterface", "()Lnet/one97/paytm/vipcashback/pps/utils/Lx1jI;", "m7KrVcu", "()Z", "e13FQ6", "rrOpSI", "kOOHmYh", "jNLC3lHE", "wZvYQ", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "mnnFu", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "vo5p9AUA", "Z", "Landroidx/cardview/widget/CardView;", "gmzPK", "Landroidx/cardview/widget/CardView;", "miniCardContainer", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "tvYouWonText", "", "xINpNt2d", "F", "miniCardInclination", "fdmP9GD", "J", "miniCardDurationSlideIn", "vskcqLTQ", "miniCardDurationRotation", "pz7TsV", "miniCardBounceDistance", "dNE3s", "I", "miniCardBounceTimes", "i2VlO", "miniCardBounceDuration", "zigsCJW", "bigCardContainer", "Lkotlin/Function2;", "ca3iT", "Lkotlin/jvm/functions/Function2;", "callback", "bBHqyf", "Landroid/view/View;", "mergeCardView", "xnFvJEz", "cardSwappingDuration", "cOkM2", "bigCardVisibleGoneDuration", "sRtu3PUY", "recyclerViewShowAnimation", "ytgMq", "Ljava/lang/String;", "LOG_TAG", "lw3QOa", "Landroidx/recyclerview/widget/RecyclerView;", "rewardsRecyclerView", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "qLTwSRg", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "shimmer", "kEFka3", "Laq/GU39Hcg;", "railAdapter", "Lnet/one97/paytm/vipcashback/helper/JQAVH;", "nhkrxQ", "Lnet/one97/paytm/vipcashback/helper/JQAVH;", "animationStage", "gzG2nSGx", "dealTopImageUrl", "aunfN", "lxTJQA", "c7YX1WU9", "getTAG", "()Ljava/lang/String;", "setTAG", RkpDetection.RKP_TAG, "Landroidx/recyclerview/widget/RecyclerView$O5Z56VT6;", "unpHX", "Landroidx/recyclerview/widget/RecyclerView$O5Z56VT6;", "horizontalSwipeInterceptor", "Landroid/view/View$OnClickListener;", "jac3rpKK", "Landroid/view/View$OnClickListener;", "listenerToShowBigCard", "egwiL", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ScratchCardPluginView extends FrameLayout implements net.one97.paytm.vipcashback.pps.utils.Lx1jI, net.one97.paytm.referral.utility.AAnYcst {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int hPPIn = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public View primaryCardView;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public View mergeCardView;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String TAG;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public long bigCardVisibleGoneDuration;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Function2 callback;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int miniCardBounceTimes;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public long miniCardDurationSlideIn;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CardView miniCardContainer;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public String dealTopImageUrl;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public long miniCardBounceDuration;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final View.OnClickListener listenerToShowBigCard;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public p029aq.GU39Hcg railAdapter;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public RecyclerView rewardsRecyclerView;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public boolean isStripClickable;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public net.one97.paytm.vipcashback.helper.JQAVH animationStage;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public float miniCardBounceDistance;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ShimmerFrameLayout shimmer;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public long recyclerViewShowAnimation;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public RecyclerView.O5Z56VT6 horizontalSwipeInterceptor;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final boolean hideHeader;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public long miniCardDurationRotation;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public float miniCardInclination;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public long cardSwappingDuration;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String LOG_TAG;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView tvYouWonText;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public CardView bigCardContainer;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ ScratchCardPluginView eLbhX59K;
        public final /* synthetic */ ImageView eszJ2B0a;

        public LNd998w(ImageView imageView, View view, ScratchCardPluginView scratchCardPluginView) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = view;
            this.eLbhX59K = scratchCardPluginView;
        }

        public static final Unit ivfTYNl(final ScratchCardPluginView scratchCardPluginView) {
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.DrXCNOo9
                @Override // java.lang.Runnable
                public final void run() {
                    ScratchCardPluginView.LNd998w.osx7Pl0E(scratchCardPluginView);
                }
            }, 200L);
            return Unit.INSTANCE;
        }

        public static final void osx7Pl0E(ScratchCardPluginView scratchCardPluginView) {
            scratchCardPluginView.animationStage = net.one97.paytm.vipcashback.helper.JQAVH.SECONDARY_ANIMATION_DONE;
            if (scratchCardPluginView.railAdapter != null) {
                scratchCardPluginView.cn2fu(scratchCardPluginView.railAdapter);
            }
        }

        public static final void zDWsfFRp(ImageView imageView, View view, final ScratchCardPluginView scratchCardPluginView) {
            OhhnIqrf.njNibPNp.myMyVU(imageView, view, 1000L, new Function0() { // from class: net.one97.paytm.vipcashback.helper.ZnYtB8l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ScratchCardPluginView.LNd998w.ivfTYNl(scratchCardPluginView);
                }
            });
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Handler handler = new Handler();
            final ImageView imageView = this.eszJ2B0a;
            final View view = this.aXYSYCVY;
            final ScratchCardPluginView scratchCardPluginView = this.eLbhX59K;
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.VX4rr
                @Override // java.lang.Runnable
                public final void run() {
                    ScratchCardPluginView.LNd998w.zDWsfFRp(imageView, view, scratchCardPluginView);
                }
            }, 600L);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.helper.ScratchCardPluginView$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(View headerContainer, TextView titleView, boolean z10, Integer num) {
            Intrinsics.checkNotNullParameter(headerContainer, "headerContainer");
            Intrinsics.checkNotNullParameter(titleView, "titleView");
            Context context = titleView.getContext();
            if (z10) {
                headerContainer.setBackgroundColor(0);
                titleView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.white));
            } else {
                if (num != null) {
                    headerContainer.setBackgroundColor(num.intValue());
                }
                titleView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.color_101010));
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AnimatorListenerAdapter {
        public N1vNRFSd() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ScratchCardPluginView scratchCardPluginView = ScratchCardPluginView.this;
            CardView cardView = scratchCardPluginView.bigCardContainer;
            if (cardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
                cardView = null;
            }
            scratchCardPluginView.akPTh9t(cardView);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements ViewTreeObserver.OnGlobalLayoutListener {
        public SFMiYa() {
        }

        public static final void eLbhX59K(final ScratchCardPluginView scratchCardPluginView) {
            TextView textView = scratchCardPluginView.tvYouWonText;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
                textView = null;
            }
            textView.requestFocus();
            TextView textView3 = scratchCardPluginView.tvYouWonText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
            } else {
                textView2 = textView3;
            }
            textView2.setSelected(true);
            if (Build.VERSION.SDK_INT < 28) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.Db8eU7XV
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScratchCardPluginView.SFMiYa.zDWsfFRp(scratchCardPluginView);
                    }
                }, 100L);
            }
        }

        public static final void zDWsfFRp(ScratchCardPluginView scratchCardPluginView) {
            scratchCardPluginView.sgXstV();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            TextView textView = ScratchCardPluginView.this.tvYouWonText;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
                textView = null;
            }
            if (textView.getWidth() > 0) {
                TextView textView3 = ScratchCardPluginView.this.tvYouWonText;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
                    textView3 = null;
                }
                if (textView3.getHeight() > 0) {
                    TextView textView4 = ScratchCardPluginView.this.tvYouWonText;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
                        textView4 = null;
                    }
                    textView4.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    TextView textView5 = ScratchCardPluginView.this.tvYouWonText;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
                    } else {
                        textView2 = textView5;
                    }
                    final ScratchCardPluginView scratchCardPluginView = ScratchCardPluginView.this;
                    textView2.post(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.TPlO3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScratchCardPluginView.SFMiYa.eLbhX59K(scratchCardPluginView);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends AnimatorListenerAdapter {
        public U080F() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            ScratchCardPluginView.this.animationStage = net.one97.paytm.vipcashback.helper.JQAVH.PRIMARY_ANIMATION_END;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AnimatorListenerAdapter {
        public W7Cnq5() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ScratchCardPluginView scratchCardPluginView = ScratchCardPluginView.this;
            CardView cardView = scratchCardPluginView.bigCardContainer;
            if (cardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
                cardView = null;
            }
            scratchCardPluginView.akPTh9t(cardView);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Animator.AnimatorListener {
        public XbU7b() {
        }

        public static final void aXYSYCVY(ScratchCardPluginView scratchCardPluginView) {
            scratchCardPluginView.animationStage = net.one97.paytm.vipcashback.helper.JQAVH.SECONDARY_ANIMATION_DONE;
            if (scratchCardPluginView.railAdapter != null) {
                scratchCardPluginView.cn2fu(scratchCardPluginView.railAdapter);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Handler handler = new Handler();
            final ScratchCardPluginView scratchCardPluginView = ScratchCardPluginView.this;
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.B7egvu
                @Override // java.lang.Runnable
                public final void run() {
                    ScratchCardPluginView.XbU7b.aXYSYCVY(scratchCardPluginView);
                }
            }, 200L);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScratchCardPluginView(Context context) {
        this(context, null, 0, false, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void baBvqf(final ScratchCardPluginView scratchCardPluginView) {
        CardView cardView = scratchCardPluginView.miniCardContainer;
        Intrinsics.checkNotNull(cardView);
        scratchCardPluginView.mK94T(cardView, scratchCardPluginView.miniCardBounceTimes, new Function0() { // from class: net.one97.paytm.vipcashback.helper.FsJiNjAN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScratchCardPluginView.zlPyDfl(this.njNibPNp);
            }
        });
    }

    public static final void c1pvtY(View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iIntValue;
        view.setLayoutParams(layoutParams);
    }

    public static final void ceTXybVl(ScratchCardPluginView scratchCardPluginView, View view) {
        net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(scratchCardPluginView, scratchCardPluginView.getContext(), "cashback_offers", "SC_vouchers_won_clicked", null, "new_mt_post_txn_screen_sdk", "cashback", 8, null);
        scratchCardPluginView.sVizei(CommonUtility.eszJ2B0a.ydGaB1bU());
    }

    public static final void d3penA(ScratchCardPluginView scratchCardPluginView, View view) {
        Context context = scratchCardPluginView.getContext();
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(scratchCardPluginView, context, "cashback_offers", commonUtility.jNLC3lHE() ? "SC_gold_points_won_clicked" : "SC_points_won_clicked", null, "new_mt_post_txn_screen_sdk", "cashback", 8, null);
        scratchCardPluginView.sVizei(commonUtility.jNLC3lHE() ? commonUtility.fk0tr() : commonUtility.mK94T());
    }

    public static final void eTQUrp(final View view, final ScratchCardPluginView scratchCardPluginView, final int i10, final Function0 function0) {
        view.animate().translationY(view.getTranslationY() + scratchCardPluginView.miniCardBounceDistance).setDuration(scratchCardPluginView.miniCardBounceDuration / ((long) 2)).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.ECK8f
            @Override // java.lang.Runnable
            public final void run() {
                ScratchCardPluginView.nyeBEo(this.njNibPNp, view, i10, function0);
            }
        }).start();
    }

    public static final void egsKh(ScratchCardPluginView scratchCardPluginView, View view) {
        net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(scratchCardPluginView, scratchCardPluginView.getContext(), "cashback_offers", "SC_cashback_won_clicked", null, "new_mt_post_txn_screen_sdk", "cashback", 8, null);
        scratchCardPluginView.sVizei(CommonUtility.eszJ2B0a.eTQUrp());
    }

    public static final void fIz14cTt(View view) {
        view.setVisibility(4);
        view.setAlpha(1.0f);
    }

    public static final void fk0tr(ScratchCardPluginView scratchCardPluginView) {
        CardView cardView = scratchCardPluginView.bigCardContainer;
        CardView cardView2 = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView = null;
        }
        cardView.setVisibility(8);
        CardView cardView3 = scratchCardPluginView.bigCardContainer;
        if (cardView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
        } else {
            cardView2 = cardView3;
        }
        scratchCardPluginView.htsFy(cardView2);
    }

    public static final void gA0EO(ScratchCardPluginView scratchCardPluginView) {
        Function2 function2 = scratchCardPluginView.callback;
        if (function2 != null) {
            function2.invoke(1, "collapse");
        }
    }

    private final GradientDrawable getRoundedBorderDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(p497q7.LNd998w.osx7Pl0E(36));
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(p497q7.LNd998w.osx7Pl0E(1), fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), Mp.LNd998w.color_F4F5F7));
        return gradientDrawable;
    }

    private final boolean hOK23P5(String originalRedemptionType) {
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        if (commonUtility.jNLC3lHE() && Intrinsics.areEqual("GOLDCOINS", originalRedemptionType)) {
            return true;
        }
        return !commonUtility.jNLC3lHE() && Intrinsics.areEqual("COINS", originalRedemptionType);
    }

    public static final void jdF33N(final ScratchCardPluginView scratchCardPluginView) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        CardView cardView = scratchCardPluginView.bigCardContainer;
        RecyclerView recyclerView = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView = null;
        }
        RecyclerView recyclerView2 = scratchCardPluginView.rewardsRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
            recyclerView2 = null;
        }
        scratchCardPluginView.bsO5Vo(cardView, 0, recyclerView2, arrayList);
        CardView cardView2 = scratchCardPluginView.bigCardContainer;
        if (cardView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView2 = null;
        }
        RecyclerView recyclerView3 = scratchCardPluginView.rewardsRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
            recyclerView3 = null;
        }
        scratchCardPluginView.sMxPLer(cardView2, recyclerView3, arrayList);
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new AAnYcst());
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.AL02fFI
            @Override // java.lang.Runnable
            public final void run() {
                ScratchCardPluginView.gA0EO(this.njNibPNp);
            }
        }, scratchCardPluginView.bigCardVisibleGoneDuration / ((long) 3));
        CardView cardView3 = scratchCardPluginView.bigCardContainer;
        if (cardView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView3 = null;
        }
        cardView3.animate().alpha(0.0f).setDuration(scratchCardPluginView.bigCardVisibleGoneDuration).withEndAction(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.I1KGSb0S
            @Override // java.lang.Runnable
            public final void run() {
                ScratchCardPluginView.fk0tr(this.njNibPNp);
            }
        }).start();
        RecyclerView recyclerView4 = scratchCardPluginView.rewardsRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.animate().alpha(1.0f).setDuration(scratchCardPluginView.recyclerViewShowAnimation).start();
        if (!scratchCardPluginView.hideHeader) {
            ((ConstraintLayout) scratchCardPluginView.findViewById(Mp.W7Cnq5.headerContainer)).animate().alpha(1.0f).setDuration(scratchCardPluginView.recyclerViewShowAnimation).withStartAction(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.UjGBKKw
                @Override // java.lang.Runnable
                public final void run() {
                    ScratchCardPluginView.z3luKc(this.njNibPNp);
                }
            }).start();
        }
        animatorSet.start();
    }

    public static final void nyeBEo(ScratchCardPluginView scratchCardPluginView, View view, int i10, Function0 function0) {
        scratchCardPluginView.mK94T(view, i10 - 1, function0);
    }

    public static final void pXVfQS(final ScratchCardPluginView scratchCardPluginView) {
        CardView cardView = scratchCardPluginView.miniCardContainer;
        Intrinsics.checkNotNull(cardView);
        cardView.animate().rotation(scratchCardPluginView.miniCardInclination).setDuration(scratchCardPluginView.miniCardDurationRotation).withEndAction(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.BgOcqi
            @Override // java.lang.Runnable
            public final void run() {
                ScratchCardPluginView.baBvqf(this.njNibPNp);
            }
        }).start();
    }

    private final void sVizei(String deeplink) {
        if (deeplink == null || deeplink.length() == 0) {
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(getContext(), deeplink);
    }

    public static final void ydGaB1bU(ScratchCardPluginView scratchCardPluginView) {
        TextView textView = scratchCardPluginView.tvYouWonText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
            textView = null;
        }
        textView.requestFocus();
        TextView textView3 = scratchCardPluginView.tvYouWonText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
        } else {
            textView2 = textView3;
        }
        textView2.setSelected(true);
    }

    public static final void yiLiUsMh(ScratchCardPluginView scratchCardPluginView, View view) {
        scratchCardPluginView.supclA();
    }

    public static final void z3luKc(final ScratchCardPluginView scratchCardPluginView) {
        ((ConstraintLayout) scratchCardPluginView.findViewById(Mp.W7Cnq5.headerContainer)).setVisibility(0);
        ((LinearLayout) scratchCardPluginView.findViewById(Mp.W7Cnq5.v4CashbackSummaryLayout)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.helper.UvR31Td
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScratchCardPluginView.egsKh(this.njNibPNp, view);
            }
        });
        ((LinearLayout) scratchCardPluginView.findViewById(Mp.W7Cnq5.v4DealSummaryLayout)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.helper.O0DWnU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScratchCardPluginView.ceTXybVl(this.njNibPNp, view);
            }
        });
        ((LinearLayout) scratchCardPluginView.findViewById(Mp.W7Cnq5.v4CoinsSummaryLayout)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.helper.QLaNltKD
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScratchCardPluginView.d3penA(this.njNibPNp, view);
            }
        });
    }

    public static final Unit zlPyDfl(ScratchCardPluginView scratchCardPluginView) {
        if (scratchCardPluginView.isStripClickable) {
            ((ImageView) scratchCardPluginView.findViewById(Mp.W7Cnq5.miniCardImageView)).setOnClickListener(scratchCardPluginView.listenerToShowBigCard);
            ((TextView) scratchCardPluginView.findViewById(Mp.W7Cnq5.tvYouWonText)).setOnClickListener(scratchCardPluginView.listenerToShowBigCard);
        } else {
            scratchCardPluginView.supclA();
        }
        return Unit.INSTANCE;
    }

    public final void aNB31q(final View view, long j10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().alpha(0.0f).setDuration(j10).withEndAction(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.ZTkvew3
            @Override // java.lang.Runnable
            public final void run() {
                ScratchCardPluginView.fIz14cTt(view);
            }
        }).start();
    }

    public final void ajI4U(String bonusRewardImageUrl, View secondaryCardView, p029aq.GU39Hcg adapter, ScratchCardData mCardInfo) {
        Intrinsics.checkNotNullParameter(bonusRewardImageUrl, "bonusRewardImageUrl");
        Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
        if (this.primaryCardView != null) {
            if (secondaryCardView == null && adapter == null) {
                return;
            }
            this.dealTopImageUrl = bonusRewardImageUrl;
            this.mergeCardView = secondaryCardView;
            this.railAdapter = adapter;
            if (this.animationStage == net.one97.paytm.vipcashback.helper.JQAVH.PRIMARY_ANIMATION_END && secondaryCardView != null) {
                IJQvNt.eszJ2B0a.rCZ0V(secondaryCardView, mCardInfo);
                this.animationStage = net.one97.paytm.vipcashback.helper.JQAVH.SECONDARY_ANIMATION_START;
                if (mCardInfo.isBlntProtTip) {
                    bzHsCEa(bonusRewardImageUrl, mCardInfo);
                } else {
                    gOqrBax(bonusRewardImageUrl, mCardInfo);
                }
            }
        }
    }

    public final void akPTh9t(View topView) {
        Intrinsics.checkNotNullParameter(topView, "topView");
        AppCompatImageView appCompatImageView = (AppCompatImageView) topView.findViewById(Mp.W7Cnq5.v4_after_bg_image);
        if (appCompatImageView != null) {
            appCompatImageView.animate().scaleX(1.05f).scaleY(1.03f).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
        }
    }

    public final void bsO5Vo(View cardView, int targetPosition, RecyclerView recyclerView, List animations) {
        View view;
        RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(RangesKt.coerceAtMost(targetPosition, (adapter != null ? adapter.getItemCount() : 1) - 1));
        if (gMtmhHQFindViewHolderForAdapterPosition == null || (view = gMtmhHQFindViewHolderForAdapterPosition.itemView) == null) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        cardView.getLocationOnScreen(iArr);
        view.getLocationOnScreen(iArr2);
        int i10 = iArr2[0] - iArr[0];
        int i11 = iArr2[1] - iArr[1];
        float translationX = cardView.getTranslationX() + i10;
        float translationY = cardView.getTranslationY() + i11;
        view.getWidth();
        cardView.getWidth();
        view.getHeight();
        cardView.getHeight();
        cardView.setPivotX(0.0f);
        cardView.setPivotY(0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(cardView, "translationX", translationX), ObjectAnimator.ofFloat(cardView, "translationY", translationY), ObjectAnimator.ofFloat(cardView, "scaleX", 0.82f), ObjectAnimator.ofFloat(cardView, "scaleY", 0.82f), ObjectAnimator.ofFloat(cardView, "rotation", cardView.getRotation(), 0.0f));
        animations.add(animatorSet);
    }

    public final void bzHsCEa(String imageUrl, ScratchCardData mCardInfo) {
        this.animationStage = net.one97.paytm.vipcashback.helper.JQAVH.SECONDARY_ANIMATION_START;
        View view = this.mergeCardView;
        if (view == null) {
            view = new View(getContext());
        }
        oqgjooY(view);
        CardView cardView = this.bigCardContainer;
        CardView cardView2 = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView = null;
        }
        cardView.addView(view);
        view.setTranslationY(getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_416dp));
        ShapeableImageView shapeableImageView = (ShapeableImageView) view.findViewById(Mp.W7Cnq5.v4_after_bg_image);
        if (shapeableImageView != null) {
            q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.eszJ2B0a().rJCQt16(0, p497q7.LNd998w.osx7Pl0E(20)).uTIfLNK0();
            Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK0, "build(...)");
            shapeableImageView.setShapeAppearanceModel(sFMiYaUTIfLNK0);
            ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        View view2 = this.primaryCardView;
        AppCompatImageView appCompatImageView = view2 != null ? (AppCompatImageView) view2.findViewById(Mp.W7Cnq5.blntLogo) : null;
        View view3 = this.primaryCardView;
        List listListOf = CollectionsKt.listOf((Object[]) new View[]{appCompatImageView, view3 != null ? (TextView) view3.findViewById(Mp.W7Cnq5.tv_blnt_msg) : null});
        int i10 = Mp.W7Cnq5.winTextForBlntMergeCard;
        TextView textView = (TextView) view.findViewById(i10);
        float f10 = 0.0f;
        textView.setAlpha(0.0f);
        textView.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        CardView cardView3 = this.bigCardContainer;
        if (cardView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
        } else {
            cardView2 = cardView3;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cardView2.findViewById(i10), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(3500L);
        List<View> list = listListOf;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (View view4 : list) {
            float f11 = f10;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, "translationY", f11, -getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_20dp));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f, 0.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet2.setDuration(450L);
            arrayList.add(animatorSet2);
            f10 = f11;
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        AnimatorSet[] animatorSetArr = (AnimatorSet[]) arrayList.toArray(new AnimatorSet[0]);
        animatorSet3.playTogether((Animator[]) Arrays.copyOf(animatorSetArr, animatorSetArr.length));
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(ObjectAnimator.ofFloat(view, "translationY", getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_398dp), getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_35dp)));
        animatorSet4.setDuration(800L);
        animatorSet4.addListener(new XbU7b());
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.addListener(new W7Cnq5());
        animatorSet.play(animatorSet3).after(450L);
        animatorSet.play(valueAnimatorOfInt).after(animatorSet3).after(350L);
        animatorSet.play(animatorSet4).after(700L);
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
    }

    public final void cn2fu(p029aq.GU39Hcg adapter) {
        if (adapter == null) {
            return;
        }
        this.railAdapter = adapter;
        View view = this.mergeCardView;
        if (view == null || this.animationStage == net.one97.paytm.vipcashback.helper.JQAVH.SECONDARY_ANIMATION_DONE) {
            if (view != null || this.animationStage == net.one97.paytm.vipcashback.helper.JQAVH.PRIMARY_ANIMATION_END) {
                oFBLnx7();
                wtGiK9b();
            }
        }
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void dSqtT(RequestType requestType, Throwable error) {
        LinearLayout linearLayout = (LinearLayout) findViewById(Mp.W7Cnq5.v4CoinsSummaryLayout);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(Mp.W7Cnq5.v4DealSummaryLayout);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(Mp.W7Cnq5.v4CashbackSummaryLayout);
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    public final void dhljW() {
        CardView cardView = this.miniCardContainer;
        if (cardView != null) {
            cardView.setVisibility(0);
        }
        CardView cardView2 = this.miniCardContainer;
        Intrinsics.checkNotNull(cardView2);
        cardView2.animate().translationY(getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_60dp)).setDuration(this.miniCardDurationSlideIn).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.YcaGN
            @Override // java.lang.Runnable
            public final void run() {
                ScratchCardPluginView.pXVfQS(this.njNibPNp);
            }
        }).start();
    }

    public final void e13FQ6() {
        RecyclerView recyclerView = this.rewardsRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
    }

    public final void eImdmIyv() {
        if (this.hideHeader) {
            return;
        }
        boolean zIsDarkModeEnabled = false;
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                zIsDarkModeEnabled = hicDZWELbhX59K.isDarkModeEnabled();
            }
        } catch (Exception unused) {
        }
        Integer numValueOf = null;
        try {
            String strGbFHS2 = Tp.N1vNRFSd.eszJ2B0a.gbFHS2();
            if (!TextUtils.isEmpty(strGbFHS2)) {
                numValueOf = Integer.valueOf(Color.parseColor(strGbFHS2));
            }
        } catch (Exception unused2) {
        }
        Companion companion = INSTANCE;
        View viewFindViewById = findViewById(Mp.W7Cnq5.headerContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = findViewById(Mp.W7Cnq5.tvYourRewards);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        companion.eszJ2B0a(viewFindViewById, (TextView) viewFindViewById2, zIsDarkModeEnabled, numValueOf);
    }

    public final void f4bPf(String message) {
        String str;
        String buildType = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBuildType();
        if (buildType != null) {
            int iHashCode = buildType.hashCode();
            if (iHashCode == -1897523141) {
                buildType.equals(SDKConstants.KEY_STAGING_API);
                return;
            }
            if (iHashCode == 95458899) {
                str = "debug";
            } else if (iHashCode != 547382528) {
                return;
            } else {
                str = "launchtime";
            }
            buildType.equals(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f2  */
    public final void gOqrBax(String imageUrl, ScratchCardData mCardInfo) {
        String bonusRewardCard;
        View viewFindViewById;
        this.animationStage = net.one97.paytm.vipcashback.helper.JQAVH.SECONDARY_ANIMATION_START;
        View view = this.primaryCardView;
        if (view != null && (viewFindViewById = view.findViewById(Mp.W7Cnq5.tvBoostText)) != null) {
            viewFindViewById.setVisibility(8);
        }
        View view2 = this.mergeCardView;
        if (view2 == null) {
            view2 = new View(getContext());
        }
        oqgjooY(view2);
        CardView cardView = this.bigCardContainer;
        CardView cardView2 = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView = null;
        }
        cardView.addView(view2);
        ImageView imageView = new ImageView(getContext());
        Resources resources = getContext().getResources();
        int i10 = Mp.N1vNRFSd.dimen_268dp;
        int dimension = (int) resources.getDimension(i10);
        Resources resources2 = getContext().getResources();
        int i11 = Mp.N1vNRFSd.dimen_416dp;
        imageView.setLayoutParams(new ConstraintLayout.LayoutParams(dimension, (int) resources2.getDimension(i11)));
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImportantForAccessibility(2);
        if (Intrinsics.areEqual("pro_tip", mCardInfo.redemptionType)) {
            String str = mCardInfo.type;
            if (str == null) {
                str = "";
            }
            if (StringsKt.equals("SUPERCASH", str, true)) {
                bonusRewardCard = "https://webappsstatic.paytm.com/growth/assets/cb/sc_pps/goldBonusReward.webp";
            } else {
                bonusRewardCard = CommonMethods.eszJ2B0a.oFBLnx7().getBonusRewardCard();
            }
        } else {
            bonusRewardCard = CommonMethods.eszJ2B0a.oFBLnx7().getBonusRewardCard();
        }
        int i12 = Mp.XbU7b.sc_revamp_placeholder;
        if (Build.VERSION.SDK_INT < 26) {
            LzHtV.MY3jR mY3jR = LzHtV.eszJ2B0a;
            if (mY3jR.zDWsfFRp()) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context).aXYSYCVY(), bonusRewardCard, null, 2, null).aB0u11(Integer.valueOf(i12)).pv6OM(mY3jR.osx7Pl0E(getContext().getResources().getDimensionPixelOffset(i11)), mY3jR.osx7Pl0E(getContext().getResources().getDimensionPixelOffset(i10))), imageView, null, 2, null);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR3 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context2), bonusRewardCard, null, 2, null).aB0u11(Integer.valueOf(i12)), imageView, null, 2, null);
            }
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR4 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR4.eszJ2B0a(context3), bonusRewardCard, null, 2, null).aB0u11(Integer.valueOf(i12)), imageView, null, 2, null);
        }
        CardView cardView3 = this.bigCardContainer;
        if (cardView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView3 = null;
        }
        cardView3.addView(imageView);
        view2.setTranslationY(getContext().getResources().getDimension(i11));
        imageView.setTranslationY(getContext().getResources().getDimension(i11));
        ShapeableImageView shapeableImageView = (ShapeableImageView) view2.findViewById(Mp.W7Cnq5.v4_after_bg_image);
        if (shapeableImageView != null) {
            q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.eszJ2B0a().rJCQt16(0, p497q7.LNd998w.osx7Pl0E(20)).uTIfLNK0();
            Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK0, "build(...)");
            shapeableImageView.setShapeAppearanceModel(sFMiYaUTIfLNK0);
            ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        View view3 = this.primaryCardView;
        ImageView imageView2 = view3 != null ? (ImageView) view3.findViewById(Mp.W7Cnq5.iv_cashback_coins_img) : null;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        View view4 = this.primaryCardView;
        TextView textView = view4 != null ? (TextView) view4.findViewById(Mp.W7Cnq5.tv_you_won) : null;
        View view5 = this.primaryCardView;
        TextView textView2 = view5 != null ? (TextView) view5.findViewById(Mp.W7Cnq5.tv_cashback_rewards) : null;
        View view6 = this.primaryCardView;
        TextView textView3 = view6 != null ? (TextView) view6.findViewById(Mp.W7Cnq5.tv_cashback_type_label) : null;
        View view7 = this.primaryCardView;
        View viewFindViewById2 = view7 != null ? view7.findViewById(Mp.W7Cnq5.tvEarnedFor) : null;
        View view8 = this.primaryCardView;
        List listListOf = CollectionsKt.listOf((Object[]) new View[]{textView, textView2, textView3, viewFindViewById2, view8 != null ? view8.findViewById(Mp.W7Cnq5.cashbackSeparator) : null});
        int i13 = Mp.W7Cnq5.winTextForMergeCard;
        TextView textView4 = (TextView) view2.findViewById(i13);
        float f10 = 0.0f;
        textView4.setAlpha(0.0f);
        textView4.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        CardView cardView4 = this.bigCardContainer;
        if (cardView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
        } else {
            cardView2 = cardView4;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cardView2.findViewById(i13), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(3500L);
        List<View> list = listListOf;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (View view9 : list) {
            float f11 = f10;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view9, "translationY", f11, -getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_20dp));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view9, "alpha", 1.0f, 0.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet2.setDuration(450L);
            arrayList.add(animatorSet2);
            f10 = f11;
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        AnimatorSet[] animatorSetArr = (AnimatorSet[]) arrayList.toArray(new AnimatorSet[0]);
        animatorSet3.playTogether((Animator[]) Arrays.copyOf(animatorSetArr, animatorSetArr.length));
        AnimatorSet animatorSet4 = new AnimatorSet();
        Resources resources3 = getContext().getResources();
        int i14 = Mp.N1vNRFSd.dimen_398dp;
        float dimension2 = resources3.getDimension(i14);
        Resources resources4 = getContext().getResources();
        int i15 = Mp.N1vNRFSd.dimen_35dp;
        animatorSet4.playTogether(ObjectAnimator.ofFloat(view2, "translationY", dimension2, resources4.getDimension(i15)), ObjectAnimator.ofFloat(imageView, "translationY", getContext().getResources().getDimension(i14), getContext().getResources().getDimension(i15)));
        animatorSet4.setDuration(800L);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.addListener(new LNd998w(imageView, view2, this));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 1);
        valueAnimatorOfInt2.setDuration(100L);
        valueAnimatorOfInt2.addListener(new N1vNRFSd());
        animatorSet.play(animatorSet3).after(450L);
        animatorSet.play(valueAnimatorOfInt2).after(animatorSet3).after(350L);
        animatorSet.play(animatorSet4).after(700L);
        animatorSet.play(valueAnimatorOfInt).after(1200L);
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
    }

    public final void gbFHS2() {
        TextView textView = this.tvYouWonText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
            textView = null;
        }
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setMarqueeRepeatLimit(-1);
        textView.setSingleLine(true);
        textView.setHorizontalFadingEdgeEnabled(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        textView.setSelected(false);
        TextView textView3 = this.tvYouWonText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
        } else {
            textView2 = textView3;
        }
        textView2.getViewTreeObserver().addOnGlobalLayoutListener(new SFMiYa());
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public ViewPager2 getMainViewPager() {
        View viewFindViewById = findViewById(Mp.W7Cnq5.rvCarousel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewPager2) viewFindViewById;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void htsFy(View container) {
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        layoutParams.height = (int) getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_416dp);
        container.setLayoutParams(layoutParams);
    }

    public final boolean m7KrVcu() {
        return this.mergeCardView != null;
    }

    public final void mK94T(final View view, final int times, final Function0 onComplete) {
        if (times <= 0) {
            onComplete.invoke();
        } else {
            view.animate().translationY(view.getTranslationY() - this.miniCardBounceDistance).setDuration(this.miniCardBounceDuration / ((long) 2)).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.Kuh1mAB7
                @Override // java.lang.Runnable
                public final void run() {
                    ScratchCardPluginView.eTQUrp(view, this, times, onComplete);
                }
            }).start();
        }
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String eventCategory, String eventAction, ArrayList labels, String screenName, String verticalId) {
        this.njNibPNp.mnnFu(context, eventCategory, eventAction, labels, screenName, verticalId);
    }

    public final void myMyVU(boolean enableTouchEvent, Function4 itemCallback) {
        Intrinsics.checkNotNullParameter(itemCallback, "itemCallback");
        f4bPf("enableTouchHandling " + enableTouchEvent);
        if (enableTouchEvent) {
            this.horizontalSwipeInterceptor = new RFQ3AA8(itemCallback, this);
            RecyclerView recyclerView = this.rewardsRecyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
                recyclerView = null;
            }
            RecyclerView.O5Z56VT6 o5z56vt6 = this.horizontalSwipeInterceptor;
            Intrinsics.checkNotNull(o5z56vt6);
            recyclerView.addOnItemTouchListener(o5z56vt6);
        }
    }

    public final void oFBLnx7() {
        RecyclerView recyclerView = this.rewardsRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView3 = this.rewardsRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.railAdapter);
        RecyclerView recyclerView4 = this.rewardsRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setAlpha(0.0f);
        RecyclerView recyclerView5 = this.rewardsRecyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.setVisibility(4);
    }

    public final void oqgjooY(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    public final void qCP0O() {
        findViewById(Mp.W7Cnq5.shimmerLayout).setVisibility(8);
        ShimmerFrameLayout shimmerFrameLayout = this.shimmer;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmer");
            shimmerFrameLayout = null;
        }
        shimmerFrameLayout.mTWLV();
        findViewById(Mp.W7Cnq5.tvYouWonText).setVisibility(0);
        jNLC3lHE();
        gbFHS2();
    }

    public final void rrOpSI() {
        ShimmerFrameLayout shimmerFrameLayout = this.shimmer;
        if (shimmerFrameLayout != null) {
            if (shimmerFrameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shimmer");
                shimmerFrameLayout = null;
            }
            shimmerFrameLayout.mTWLV();
        }
        setVisibility(0);
        View viewFindViewById = findViewById(Mp.W7Cnq5.stripHeaderRoot);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        View viewFindViewById2 = findViewById(Mp.W7Cnq5.llPaytmBrandView);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        View viewFindViewById3 = findViewById(Mp.W7Cnq5.paytmBrandView);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        }
        View viewFindViewById4 = findViewById(Mp.W7Cnq5.blankView);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
        }
        View viewFindViewById5 = findViewById(Mp.W7Cnq5.tvYouWonText);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(8);
        }
        View viewFindViewById6 = findViewById(Mp.W7Cnq5.miniCardContainer);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setVisibility(8);
        }
        View viewFindViewById7 = findViewById(Mp.W7Cnq5.shimmerLayout);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setVisibility(8);
        }
        View viewFindViewById8 = findViewById(Mp.W7Cnq5.scratchCardAnimationShimmer);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setVisibility(8);
        }
        View viewFindViewById9 = findViewById(Mp.W7Cnq5.rewardsRecyclerView);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setVisibility(8);
        }
        View viewFindViewById10 = findViewById(Mp.W7Cnq5.bigCardContainer);
        if (viewFindViewById10 != null) {
            viewFindViewById10.setVisibility(8);
        }
        View viewFindViewById11 = findViewById(Mp.W7Cnq5.headerContainer);
        if (viewFindViewById11 != null) {
            viewFindViewById11.setVisibility(8);
        }
    }

    public final void sMxPLer(final View container, RecyclerView recyclerView, List animations) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(container.getHeight() + p497q7.LNd998w.osx7Pl0E(74), p497q7.LNd998w.osx7Pl0E(300));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.helper.QChIE25g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScratchCardPluginView.c1pvtY(container, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        animations.add(valueAnimatorOfInt);
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setCashbackPoint(Zp.AAnYcst quadruple, Boolean isSFResponseSuccess) {
        Intrinsics.checkNotNull(quadruple, "null cannot be cast to non-null type net.one97.paytm.vipcashback.model.Quadruple<*, *, *, *, *>");
        Object fourth = quadruple.getFourth();
        Intrinsics.checkNotNull(fourth, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) fourth).booleanValue();
        Object first = quadruple.getFirst();
        String str = first instanceof String ? (String) first : null;
        if (str == null) {
            str = "";
        }
        if (zBooleanValue && Intrinsics.areEqual(isSFResponseSuccess, Boolean.TRUE) && hOK23P5(str)) {
            Object second = quadruple.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) second).intValue();
            Object third = quadruple.getThird();
            Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) third).intValue();
            LinearLayout linearLayout = (LinearLayout) findViewById(Mp.W7Cnq5.v4DealSummaryLayout);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            CounterAnimationTextView counterAnimationTextView = (CounterAnimationTextView) findViewById(Mp.W7Cnq5.v4CoinsSummary);
            counterAnimationTextView.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(iIntValue, iIntValue2);
            counterAnimationTextView.setTextColor(getContext().getColor(Mp.LNd998w.color_414244));
            counterAnimationTextView.jAM6dcNA(new Lx1jI());
            if (Intrinsics.areEqual(str, "COINS")) {
                Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_FIRST_COINS", String.valueOf(iIntValue2), false, 4, null);
            } else if (Intrinsics.areEqual(str, "GOLDCOINS")) {
                Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_GOLD_COINS", String.valueOf(iIntValue2), false, 4, null);
            }
        }
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setCashbackVoucher(Zp.AAnYcst quadruple, Boolean isSFResponseSuccess) {
        Intrinsics.checkNotNull(quadruple, "null cannot be cast to non-null type net.one97.paytm.vipcashback.model.Quadruple<*, *, *, *, *>");
        Object fourth = quadruple.getFourth();
        Intrinsics.checkNotNull(fourth, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) fourth).booleanValue() && Intrinsics.areEqual(isSFResponseSuccess, Boolean.TRUE)) {
            Object second = quadruple.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) second).intValue();
            Object third = quadruple.getThird();
            Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) third).intValue();
            LinearLayout linearLayout = (LinearLayout) findViewById(Mp.W7Cnq5.v4DealSummaryLayout);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            CounterAnimationTextView counterAnimationTextView = (CounterAnimationTextView) findViewById(Mp.W7Cnq5.v4DealSummary);
            counterAnimationTextView.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(iIntValue, iIntValue2);
            counterAnimationTextView.setTextColor(getContext().getColor(Mp.LNd998w.color_414244));
            counterAnimationTextView.jAM6dcNA(new Bv3FS());
            Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "MY_VOUCHER", String.valueOf(iIntValue2), false, 4, null);
        }
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setCashbackWon(Zp.AAnYcst quadruple, Boolean isSFResponseSuccess) {
        Intrinsics.checkNotNull(quadruple, "null cannot be cast to non-null type net.one97.paytm.vipcashback.model.Quadruple<*, *, *, *, *>");
        Object fourth = quadruple.getFourth();
        Intrinsics.checkNotNull(fourth, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) fourth).booleanValue() && Intrinsics.areEqual(isSFResponseSuccess, Boolean.TRUE)) {
            Object second = quadruple.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) second).intValue();
            Object third = quadruple.getThird();
            Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) third).intValue();
            LinearLayout linearLayout = (LinearLayout) findViewById(Mp.W7Cnq5.v4CashbackSummaryLayout);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            CounterAnimationTextView counterAnimationTextView = (CounterAnimationTextView) findViewById(Mp.W7Cnq5.v4CashbackSummary);
            counterAnimationTextView.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(iIntValue, iIntValue2);
            counterAnimationTextView.setTextColor(getContext().getColor(Mp.LNd998w.color_414244));
            counterAnimationTextView.jAM6dcNA(new VVpVRy());
            Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "CASHBACK", String.valueOf(iIntValue2), false, 4, null);
        }
    }

    public final void setTAG(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.TAG = str;
    }

    public final void sgXstV() {
        TextView textView = this.tvYouWonText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
            textView = null;
        }
        if (textView.isAttachedToWindow()) {
            TextView textView3 = this.tvYouWonText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
                textView3 = null;
            }
            if (textView3.getWidth() > 0) {
                TextView textView4 = this.tvYouWonText;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
                    textView4 = null;
                }
                textView4.setSelected(false);
                TextView textView5 = this.tvYouWonText;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
                } else {
                    textView2 = textView5;
                }
                textView2.post(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.CWlPQz9u
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScratchCardPluginView.ydGaB1bU(this.njNibPNp);
                    }
                });
            }
        }
    }

    public final void supclA() {
        CardView cardView = this.bigCardContainer;
        CardView cardView2 = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView = null;
        }
        cardView.setVisibility(0);
        View viewFindViewById = findViewById(Mp.W7Cnq5.tvYouWonText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        aNB31q(viewFindViewById, 400L);
        View viewFindViewById2 = findViewById(Mp.W7Cnq5.miniCardContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        aNB31q(viewFindViewById2, 100L);
        wZvYQ();
        CardView cardView3 = this.bigCardContainer;
        if (cardView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView3 = null;
        }
        cardView3.removeAllViews();
        CardView cardView4 = this.bigCardContainer;
        if (cardView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView4 = null;
        }
        cardView4.addView(this.primaryCardView);
        CardView cardView5 = this.bigCardContainer;
        if (cardView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
        } else {
            cardView2 = cardView5;
        }
        cardView2.animate().translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).rotation(0.0f).setInterpolator(new DecelerateInterpolator(1.5f)).setDuration(700L).setListener(new U080F()).start();
    }

    public final void wtGiK9b() {
        RecyclerView recyclerView = this.rewardsRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
            recyclerView = null;
        }
        recyclerView.setAlpha(0.0f);
        RecyclerView recyclerView3 = this.rewardsRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setVisibility(0);
        RecyclerView recyclerView4 = this.rewardsRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsRecyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.post(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.ZQB7k
            @Override // java.lang.Runnable
            public final void run() {
                ScratchCardPluginView.jdF33N(this.njNibPNp);
            }
        });
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void xtDvlagA(RequestType requestType, SanitizedResponseModel data) {
        ImageView imageView;
        LinearLayout linearLayout = (LinearLayout) findViewById(Mp.W7Cnq5.v4CoinsSummaryLayout);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(Mp.W7Cnq5.v4DealSummaryLayout);
        CounterAnimationTextView counterAnimationTextView = (CounterAnimationTextView) findViewById(Mp.W7Cnq5.v4CoinsSummary);
        CounterAnimationTextView counterAnimationTextView2 = (CounterAnimationTextView) findViewById(Mp.W7Cnq5.v4DealSummary);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(Mp.W7Cnq5.v4CashbackSummaryLayout);
        CounterAnimationTextView counterAnimationTextView3 = (CounterAnimationTextView) findViewById(Mp.W7Cnq5.v4CashbackSummary);
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        if (commonUtility.jNLC3lHE() && (imageView = (ImageView) findViewById(Mp.W7Cnq5.v4CoinImage)) != null) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Mp.XbU7b.cashback_ic_goldcoins));
        }
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        if (counterAnimationTextView3 != null) {
            counterAnimationTextView3.setVisibility(0);
        }
        linearLayout.setBackground(getRoundedBorderDrawable());
        linearLayout2.setBackground(getRoundedBorderDrawable());
        linearLayout3.setBackground(getRoundedBorderDrawable());
        counterAnimationTextView2.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(Integer.parseInt(commonUtility.aNB31q()), Integer.parseInt(commonUtility.aNB31q()));
        Context context = getContext();
        int i10 = Mp.LNd998w.color_414244;
        counterAnimationTextView2.setTextColor(context.getColor(i10));
        counterAnimationTextView2.jAM6dcNA(new GU39Hcg());
        int i11 = Integer.parseInt(commonUtility.jNLC3lHE() ? commonUtility.z3luKc() : commonUtility.eImdmIyv());
        counterAnimationTextView.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(i11, i11);
        counterAnimationTextView.setTextColor(getContext().getColor(i10));
        counterAnimationTextView.jAM6dcNA(new HicDZW());
        counterAnimationTextView3.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(Integer.parseInt(commonUtility.nyeBEo()), Integer.parseInt(commonUtility.nyeBEo()));
        counterAnimationTextView3.setTextColor(getContext().getColor(i10));
        counterAnimationTextView3.jAM6dcNA(new JQAVH());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x009f  */
    public final void yRhi0ouT(View primaryCardView, String imageUrl, boolean isStripClickable) {
        Intrinsics.checkNotNullParameter(primaryCardView, "primaryCardView");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        if (this.animationStage != net.one97.paytm.vipcashback.helper.JQAVH.ANIMATION_IDLE) {
            return;
        }
        this.animationStage = net.one97.paytm.vipcashback.helper.JQAVH.PRIMARY_ANIMATION_START;
        findViewById(Mp.W7Cnq5.shimmerLayout).setVisibility(8);
        ShimmerFrameLayout shimmerFrameLayout = this.shimmer;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmer");
            shimmerFrameLayout = null;
        }
        shimmerFrameLayout.mTWLV();
        findViewById(Mp.W7Cnq5.tvYouWonText).setVisibility(0);
        jNLC3lHE();
        if (Build.VERSION.SDK_INT < 26) {
            LzHtV.MY3jR mY3jR = LzHtV.eszJ2B0a;
            if (mY3jR.zDWsfFRp()) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context).aXYSYCVY(), imageUrl, null, 2, null).pv6OM(mY3jR.osx7Pl0E(getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.dimen_90dp)), mY3jR.osx7Pl0E(getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.dimen_58dp))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), (ImageView) findViewById(Mp.W7Cnq5.miniCardImageView), null, 2, null);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR3 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context2), imageUrl, null, 2, null).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)).sgCXktTD(B7.JQAVH.HIGH), (ImageView) findViewById(Mp.W7Cnq5.miniCardImageView), null, 2, null);
            }
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR4 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR4.eszJ2B0a(context3), imageUrl, null, 2, null).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)).sgCXktTD(B7.JQAVH.HIGH), (ImageView) findViewById(Mp.W7Cnq5.miniCardImageView), null, 2, null);
        }
        this.primaryCardView = primaryCardView;
        dhljW();
        this.isStripClickable = isStripClickable;
        gbFHS2();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScratchCardPluginView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScratchCardPluginView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, false, 8, null);
        Intrinsics.checkNotNullParameter(context, COsHXoE.JJgiyMPPTt);
    }

    public /* synthetic */ ScratchCardPluginView(Context context, AttributeSet attributeSet, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? false : z10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScratchCardPluginView(Context context, AttributeSet attributeSet, int i10, boolean z10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = new net.one97.paytm.referral.utility.MY3jR(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()));
        this.hideHeader = z10;
        this.miniCardInclination = -10.0f;
        this.miniCardDurationSlideIn = 250L;
        this.miniCardDurationRotation = 150L;
        this.miniCardBounceDistance = 10.0f;
        this.miniCardBounceTimes = 2;
        this.miniCardBounceDuration = 350L;
        this.cardSwappingDuration = 300L;
        this.bigCardVisibleGoneDuration = SFConstants.SF_INFO_BAR_SWITCHING_DELAY;
        this.recyclerViewShowAnimation = 1200L;
        this.LOG_TAG = "ScratchCardPluginView";
        this.animationStage = net.one97.paytm.vipcashback.helper.JQAVH.ANIMATION_IDLE;
        this.dealTopImageUrl = "";
        this.TAG = "PPS_REVAMP";
        setClickable(true);
        setFocusable(true);
        View.inflate(context, Mp.GU39Hcg.layout_scratch_card_plugin, this);
        this.miniCardContainer = (CardView) findViewById(Mp.W7Cnq5.miniCardContainer);
        this.tvYouWonText = (TextView) findViewById(Mp.W7Cnq5.tvYouWonText);
        CardView cardView = (CardView) findViewById(Mp.W7Cnq5.bigCardContainer);
        this.bigCardContainer = cardView;
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView = null;
        }
        cardView.setVisibility(8);
        TextView textView = this.tvYouWonText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
            textView = null;
        }
        textView.setSelected(true);
        TextView textView2 = this.tvYouWonText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
            textView2 = null;
        }
        textView2.setFocusable(true);
        CardView cardView2 = this.bigCardContainer;
        if (cardView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView2 = null;
        }
        cardView2.setTranslationX(0.0f);
        CardView cardView3 = this.bigCardContainer;
        if (cardView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView3 = null;
        }
        cardView3.setTranslationY(0.0f);
        CardView cardView4 = this.bigCardContainer;
        if (cardView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView4 = null;
        }
        cardView4.setScaleX(0.125f);
        CardView cardView5 = this.bigCardContainer;
        if (cardView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView5 = null;
        }
        cardView5.setScaleY(0.125f);
        CardView cardView6 = this.bigCardContainer;
        if (cardView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView6 = null;
        }
        cardView6.setRotation(this.miniCardInclination);
        CardView cardView7 = this.bigCardContainer;
        if (cardView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView7 = null;
        }
        cardView7.setPivotX(0.0f);
        CardView cardView8 = this.bigCardContainer;
        if (cardView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView8 = null;
        }
        cardView8.setPivotY(0.0f);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{context.getColor(Mp.LNd998w.color_270061), context.getColor(Mp.LNd998w.color_A162FF)});
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{context.getColor(Mp.LNd998w.color_e2e1e7), context.getColor(Mp.LNd998w.color_fcfcfc)});
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(p497q7.LNd998w.osx7Pl0E(50));
        findViewById(Mp.W7Cnq5.shimmerBar1).setBackground(gradientDrawable2);
        findViewById(Mp.W7Cnq5.shimmerBar2).setBackground(gradientDrawable2);
        TextView textView3 = this.tvYouWonText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
            textView3 = null;
        }
        textView3.setBackground(gradientDrawable);
        TextView textView4 = this.tvYouWonText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouWonText");
            textView4 = null;
        }
        textView4.setSelected(true);
        CardView cardView9 = this.bigCardContainer;
        if (cardView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bigCardContainer");
            cardView9 = null;
        }
        cardView9.setLayoutTransition(null);
        int i11 = Mp.W7Cnq5.rewardsRecyclerView;
        this.rewardsRecyclerView = (RecyclerView) findViewById(i11);
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) findViewById(Mp.W7Cnq5.scratchCardAnimationShimmer);
        this.shimmer = shimmerFrameLayout2;
        if (shimmerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmer");
        } else {
            shimmerFrameLayout = shimmerFrameLayout2;
        }
        shimmerFrameLayout.yxejkub();
        kOOHmYh();
        if (z10) {
            findViewById(Mp.W7Cnq5.headerContainer).setVisibility(8);
        }
        try {
            String strGbFHS2 = Tp.N1vNRFSd.eszJ2B0a.gbFHS2();
            if (!TextUtils.isEmpty(strGbFHS2)) {
                findViewById(i11).setBackgroundColor(Color.parseColor(strGbFHS2));
                if (!z10) {
                    findViewById(Mp.W7Cnq5.headerContainer).setBackgroundColor(Color.parseColor(strGbFHS2));
                }
            }
        } catch (Exception unused) {
        }
        eImdmIyv();
        this.listenerToShowBigCard = new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.helper.RNKsLmd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScratchCardPluginView.yiLiUsMh(this.njNibPNp, view);
            }
        };
    }

    public final net.one97.paytm.vipcashback.pps.utils.Lx1jI getScratchCardInterface() {
        return this;
    }

    public void jNLC3lHE() {
    }

    public void kOOHmYh() {
    }

    public void wZvYQ() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RecyclerView.O5Z56VT6 {
        public final /* synthetic */ ScratchCardPluginView fdmP9GD;
        public boolean gmzPK;
        public float njNibPNp;
        public float vo5p9AUA;
        public final /* synthetic */ Function4 xINpNt2d;
        public final float zYD7SXW6 = 50.0f;

        public RFQ3AA8(Function4 function4, ScratchCardPluginView scratchCardPluginView) {
            this.xINpNt2d = function4;
            this.fdmP9GD = scratchCardPluginView;
        }

        public final int eszJ2B0a(RecyclerView recyclerView, float f10, float f11) {
            View viewFindChildViewUnder = recyclerView.findChildViewUnder(f10, f11);
            if (viewFindChildViewUnder != null) {
                return recyclerView.getChildAdapterPosition(viewFindChildViewUnder);
            }
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x006e  */
        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e10) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e10, "e");
            int action = e10.getAction();
            if (action == 0) {
                this.njNibPNp = e10.getX();
                this.vo5p9AUA = e10.getY();
                this.gmzPK = true;
                return false;
            }
            if (action == 1) {
                this.gmzPK = false;
            } else if (action != 2) {
                if (action == 3) {
                    this.gmzPK = false;
                }
            } else if (this.gmzPK) {
                float fAbs = Math.abs(e10.getX() - this.njNibPNp);
                float fAbs2 = Math.abs(e10.getY() - this.vo5p9AUA);
                if (fAbs > this.zYD7SXW6 && fAbs > fAbs2) {
                    this.xINpNt2d.invoke(5, Integer.valueOf(eszJ2B0a(rv, this.njNibPNp, this.vo5p9AUA)), null, null);
                    ScratchCardPluginView scratchCardPluginView = this.fdmP9GD;
                    net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(scratchCardPluginView, scratchCardPluginView.getContext(), "cashback_offers", "is_open_direct_carousel", null, "new_mt_post_txn_screen_sdk", "cashback", 8, null);
                    this.gmzPK = false;
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public void onTouchEvent(RecyclerView rv, MotionEvent e10) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e10, "e");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public void onRequestDisallowInterceptTouchEvent(boolean z10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void pe41HzYS(net.one97.paytm.vipcashback.helper.XbU7b it2) {
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setAdapter(p029aq.RFQ3AA8 adapter) {
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setSnapMovementsInCards(ViewPager2.Lx1jI pageTransformer) {
    }
}
