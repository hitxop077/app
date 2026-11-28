package com.paytm.android.chat.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.RkdvoZ;
import androidx.paging.CWlPQz9u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.BgOcqi;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.YcaGN;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.snackbar.Snackbar;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.activity.ChatSearchActivity;
import com.paytm.android.chat.adapter.ChatHomeViewPager;
import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.bottomsheet.ChatAppVersionUpdateBS;
import com.paytm.android.chat.utils.AliKj1I;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.I1KGSb0S;
import com.paytm.android.chat.utils.PGzD6265;
import com.paytm.android.chat.utils.UvR31Td;
import com.paytm.android.chat.viewmodels.VPCChatHome;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.utility.RoboTextView;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Ú\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u00062\u00020\u0007:\u0002Û\u0001B\t\b\u0016¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\tJ\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\tJ\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\tJ\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\tJ\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\tJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\tJ\u0019\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\tJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\tJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ+\u0010&\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b&\u0010'J3\u0010*\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010)\u001a\u00020(2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010\tJ\u000f\u00101\u001a\u00020\rH\u0014¢\u0006\u0004\b1\u0010\tJ\u0017\u00104\u001a\u00020\r2\u0006\u00103\u001a\u000202H\u0014¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\r2\u0006\u00106\u001a\u00020\u0004H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010?\u001a\u00020\r2\u0006\u0010:\u001a\u00020=2\u0006\u0010>\u001a\u00020#H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\r2\u0006\u0010:\u001a\u00020=2\u0006\u0010>\u001a\u00020#H\u0016¢\u0006\u0004\bA\u0010@J\u000f\u0010B\u001a\u00020\rH\u0016¢\u0006\u0004\bB\u0010\tJ\u000f\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bC\u0010\tJA\u0010K\u001a\u00020\r2\u0006\u0010E\u001a\u00020D2\u0012\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0G0F2\u0006\u0010>\u001a\u00020#2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\r0IH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\rH\u0014¢\u0006\u0004\bM\u0010\tJ\u000f\u0010N\u001a\u00020\rH\u0014¢\u0006\u0004\bN\u0010\tJ\u000f\u0010O\u001a\u00020\rH\u0016¢\u0006\u0004\bO\u0010\tJ\u000f\u0010P\u001a\u00020\rH\u0016¢\u0006\u0004\bP\u0010\tJ\r\u0010Q\u001a\u00020\n¢\u0006\u0004\bQ\u0010RR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010TR\u0018\u0010e\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\"\u0010u\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010}\u001a\u00020v8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010\u0085\u0001\u001a\u00020~8\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u008d\u0001\u001a\u00030\u0086\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u0095\u0001\u001a\u00030\u008e\u00018\u0010@\u0010X\u0091.¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R*\u0010\u009d\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R*\u0010¥\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R*\u0010\u00ad\u0001\u001a\u00030¦\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R*\u0010µ\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R \u0010º\u0001\u001a\u00020\u00038TX\u0094\u0084\u0002¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R\u001d\u0010½\u0001\u001a\u00020\n8\u0014X\u0094D¢\u0006\u000e\n\u0005\b»\u0001\u0010T\u001a\u0005\b¼\u0001\u0010RR\u001f\u0010Â\u0001\u001a\u00020#8\u0014X\u0094\u0004¢\u0006\u0010\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001R\"\u0010Ç\u0001\u001a\u0004\u0018\u00010\u00028TX\u0094\u0084\u0002¢\u0006\u0010\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010Ê\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u0019\u0010Ì\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010¿\u0001R\u0019\u0010Ï\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Î\u0001R\u0019\u0010Ó\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Î\u0001R;\u0010Ù\u0001\u001a&\u0012\u0004\u0012\u00020#\u0012\u0007\u0012\u0005\u0018\u00010Õ\u00010Ô\u0001j\u0012\u0012\u0004\u0012\u00020#\u0012\u0007\u0012\u0005\u0018\u00010Õ\u0001`Ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001¨\u0006Ü\u0001"}, d2 = {"Lcom/paytm/android/chat/fragment/Gyx10a;", "Lcom/paytm/android/chat/base/XbU7b;", "LM2/VVpVRy;", "Lcom/paytm/android/chat/viewmodels/VPCChatHome;", "LY2/XbU7b;", "Lcom/paytm/android/chat/adapter/MY3jR$N1vNRFSd;", "Ln3/AAnYcst$AAnYcst;", "Lf2/JQAVH$MY3jR;", "<init>", "()V", "", "showSnackBarIfChannelNA", "(Z)V", "", "s6YWl", "Landroid/content/Context;", "context", "", "url", "nXpFZpm", "(Landroid/content/Context;Ljava/lang/String;)V", "zqnm7T", "bdisc7a", "aI4k8", "gPR8wSDL", "nixfT0", "ot8ywK", "isFromEmbeddedView", "xpUQKT", "yx4qN1St", "m4NIP", "ag50RLn1", "show", "bnJzqfq", "fHcjTPEy", "", "stillFrameNumber", "deeplink", "zLvhw", "(Ljava/lang/String;ILjava/lang/String;)V", "", "animDuration", "yCg4C59z", "(IJLjava/lang/String;Ljava/lang/String;)V", "Landroid/app/Application;", "application", "zECWbFJ", "(Landroid/app/Application;)V", "catQJwg", "initView", "Landroid/view/View;", SFConstants.VIEW, "ncaY0ovd", "(Landroid/view/View;)V", "state", "gqSXcI", "(LY2/XbU7b;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "fl0uGCpi", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "Lh2/Gyx10a;", "position", "rFPiQv6", "(Lh2/Gyx10a;I)V", "pOWyalWZ", "iH2Sq1o7", "gUh8W", "Lcom/paytm/android/chat/adapter/MY3jR;", "adapter", "Lkotlinx/coroutines/flow/HicDZW;", "Landroidx/paging/CWlPQz9u;", "data", "Lkotlin/Function0;", "onCompleted", "sgCXktTD", "(Lcom/paytm/android/chat/adapter/MY3jR;Lkotlinx/coroutines/flow/HicDZW;ILkotlin/jvm/functions/Function0;)V", "yhZm6", "zQo6G", "ewis9", "znIff", "hTBFqFPh", "()Z", "vskcqLTQ", "Z", "Lcom/paytm/android/chat/adapter/ChatHomeViewPager;", "pz7TsV", "Lcom/paytm/android/chat/adapter/ChatHomeViewPager;", "viewPagerAdapter", "Lf2/JQAVH;", "dNE3s", "Lf2/JQAVH;", "bottomButtonAdapter", "Lcom/paytm/android/chat/fragment/JmXmcSi;", "i2VlO", "Lcom/paytm/android/chat/fragment/JmXmcSi;", "markAsReadConfirmationDialog", "zigsCJW", "isKeyboardOpen", "ca3iT", "Ljava/lang/Integer;", "hostStatusBarColor", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bBHqyf", "Landroidx/constraintlayout/widget/ConstraintLayout;", "layoutLoader", "Landroid/widget/RelativeLayout;", "xnFvJEz", "Landroid/widget/RelativeLayout;", "layoutEmptyView", "LR2/N1vNRFSd;", "cOkM2", "LR2/N1vNRFSd;", "hKDYFgjB", "()LR2/N1vNRFSd;", "setPulseEventHelper", "(LR2/N1vNRFSd;)V", "pulseEventHelper", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "sRtu3PUY", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "wPmIc", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "LQ2/RFQ3AA8;", "ytgMq", "LQ2/RFQ3AA8;", "kNsovV", "()LQ2/RFQ3AA8;", "setAccessibilityManager", "(LQ2/RFQ3AA8;)V", "accessibilityManager", "LS2/MY3jR;", "lw3QOa", "LS2/MY3jR;", "o5jRF", "()LS2/MY3jR;", "setSessionManager", "(LS2/MY3jR;)V", "sessionManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "qLTwSRg", "Lcom/paytm/android/chat/contact/GU39Hcg;", "mEx3H", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "Lcom/paytm/android/chat/GU39Hcg;", "kEFka3", "Lcom/paytm/android/chat/GU39Hcg;", "eeNMl", "()Lcom/paytm/android/chat/GU39Hcg;", "setGenericChatInteractionHelper", "(Lcom/paytm/android/chat/GU39Hcg;)V", "genericChatInteractionHelper", "Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "nhkrxQ", "Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "r3XKhbvb", "()Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "setNotificationManager", "(Lcom/paytm/android/chat/utils/notification/RFQ3AA8;)V", "notificationManager", "Lcom/paytm/android/chat/data/MY3jR;", "gzG2nSGx", "Lcom/paytm/android/chat/data/MY3jR;", "yuVF0a", "()Lcom/paytm/android/chat/data/MY3jR;", "setConfigStore", "(Lcom/paytm/android/chat/data/MY3jR;)V", "configStore", "Le3/LNd998w;", "aunfN", "Le3/LNd998w;", "getUtilityUseCase", "()Le3/LNd998w;", "setUtilityUseCase", "(Le3/LNd998w;)V", "utilityUseCase", "lxTJQA", "Lkotlin/Lazy;", "l9JoL", "()Lcom/paytm/android/chat/viewmodels/VPCChatHome;", "viewModel", "c7YX1WU9", "lF33E", "shouldRetainInstance", "unpHX", "I", "getLayoutId", "()I", "layoutId", "jac3rpKK", "Ll3/AAnYcst;", "aIDER", "()LM2/VVpVRy;", "binding", "egwiL", "J", "chatLoaderWaitTimeInMillis", "hPPIn", "maxPinnedCount", "tEbMphw", "Ljava/lang/String;", "updateTitleText", "vzUOf", "updateDescriptionText", "tsE7SX", "chatContactAccessPrivacyPolicyUrl", "Ljava/util/HashMap;", "Lkotlinx/coroutines/IDClkQ0;", "Lkotlin/collections/HashMap;", "rNBr2J6", "Ljava/util/HashMap;", "dataUpdateJobs", "gWHlGdCk", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Gyx10a extends com.paytm.android.chat.base.XbU7b<M2.VVpVRy, VPCChatHome, Y2.XbU7b> implements com.paytm.android.chat.adapter.MY3jR.N1vNRFSd, p403n3.AAnYcst.InterfaceC1572AAnYcst, f2.JQAVH.MY3jR {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public p126e3.LNd998w utilityUseCase;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ConstraintLayout layoutLoader;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final boolean shouldRetainInstance;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public R2.N1vNRFSd pulseEventHelper;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Integer hostStatusBarColor;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public long chatLoaderWaitTimeInMillis;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public com.paytm.android.chat.data.MY3jR configStore;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public int maxPinnedCount;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public JmXmcSi markAsReadConfirmationDialog;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public com.paytm.android.chat.GU39Hcg genericChatInteractionHelper;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public S2.MY3jR sessionManager;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public com.paytm.android.chat.utils.notification.RFQ3AA8 notificationManager;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean showSnackBarIfChannelNA;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public RelativeLayout layoutEmptyView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public Q2.RFQ3AA8 accessibilityManager;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean isKeyboardOpen;
    public static final /* synthetic */ KProperty[] mmRtg = {Reflection.property1(new PropertyReference1Impl(Gyx10a.class, "binding", "getBinding()Lcom/paytm/android/chat/databinding/ChatFragmentChatHomeBinding;", 0))};

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int iAc5tE = 8;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final ChatHomeViewPager viewPagerAdapter = new ChatHomeViewPager();

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final p156f2.JQAVH bottomButtonAdapter = new p156f2.JQAVH(this);

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(VPCChatHome.class), new com.paytm.android.chat.base.W7Cnq5(this), new com.paytm.android.chat.base.GU39Hcg(this), null, 8, null);

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final int layoutId = com.paytm.android.chat.Jg4Z0Io9.chat_fragment_chat_home;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final p341l3.AAnYcst binding = p341l3.LNd998w.eLbhX59K(this, AAnYcst.INSTANCE);

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public String updateTitleText = "";

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public String updateDescriptionText = "";

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String chatContactAccessPrivacyPolicyUrl = "";

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final HashMap dataUpdateJobs = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1, M2.VVpVRy.class, "bind", "bind(Landroid/view/View;)Lcom/paytm/android/chat/databinding/ChatFragmentChatHomeBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final M2.VVpVRy invoke(View p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return M2.VVpVRy.eszJ2B0a(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.android.chat.adapter.MY3jR $adapter;
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $data;
        final /* synthetic */ Function0<Unit> $onCompleted;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ com.paytm.android.chat.adapter.MY3jR $adapter;
            final /* synthetic */ kotlinx.coroutines.flow.HicDZW $data;
            final /* synthetic */ Function0<Unit> $onCompleted;
            int label;

            /* JADX INFO: renamed from: com.paytm.android.chat.fragment.Gyx10a$Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0963MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ com.paytm.android.chat.adapter.MY3jR $adapter;
                final /* synthetic */ Function0<Unit> $onCompleted;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0963MY3jR(com.paytm.android.chat.adapter.MY3jR mY3jR, Function0<Unit> function0, Continuation<? super C0963MY3jR> continuation) {
                    super(2, continuation);
                    this.$adapter = mY3jR;
                    this.$onCompleted = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0963MY3jR c0963MY3jR = new C0963MY3jR(this.$adapter, this.$onCompleted, continuation);
                    c0963MY3jR.L$0 = obj;
                    return c0963MY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
                    return ((C0963MY3jR) create(cWlPQz9u, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        CWlPQz9u cWlPQz9u = (CWlPQz9u) this.L$0;
                        com.paytm.android.chat.adapter.MY3jR mY3jR = this.$adapter;
                        this.label = 1;
                        if (mY3jR.uTIfLNK0(cWlPQz9u, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.$onCompleted.invoke();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, com.paytm.android.chat.adapter.MY3jR mY3jR, Function0<Unit> function0, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$data = hicDZW;
                this.$adapter = mY3jR;
                this.$onCompleted = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$data, this.$adapter, this.$onCompleted, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZW = this.$data;
                    C0963MY3jR c0963MY3jR = new C0963MY3jR(this.$adapter, this.$onCompleted, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZW, c0963MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(kotlinx.coroutines.flow.HicDZW hicDZW, com.paytm.android.chat.adapter.MY3jR mY3jR, Function0<Unit> function0, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$data = hicDZW;
            this.$adapter = mY3jR;
            this.$onCompleted = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Gyx10a.this.new Bv3FS(this.$data, this.$adapter, this.$onCompleted, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Gyx10a gyx10a = Gyx10a.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(this.$data, this.$adapter, this.$onCompleted, null);
                this.label = 1;
                if (AliKj1I.zDWsfFRp(gyx10a, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
    public static final class GU39Hcg implements ChatAppVersionUpdateBS.MY3jR {
        public final /* synthetic */ ChatAppVersionUpdateBS aXYSYCVY;
        public final /* synthetic */ FragmentActivity eszJ2B0a;

        public GU39Hcg(FragmentActivity fragmentActivity, ChatAppVersionUpdateBS chatAppVersionUpdateBS) {
            this.eszJ2B0a = fragmentActivity;
            this.aXYSYCVY = chatAppVersionUpdateBS;
        }

        @Override // com.paytm.android.chat.bottomsheet.ChatAppVersionUpdateBS.MY3jR
        public void onClick() {
            p497q7.Lx1jI.sjlceay(this.eszJ2B0a);
            this.aXYSYCVY.aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jRMK94T = N2.MY3jR.eszJ2B0a().mK94T();
                this.label = 1;
                if (mY3jRMK94T.oyaOvpOs(this) == coroutine_suspended) {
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
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Gyx10a.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Gyx10a gyx10a = Gyx10a.this;
            gyx10a.chatLoaderWaitTimeInMillis = gyx10a.yuVF0a().rE2D9ww();
            Gyx10a gyx10a2 = Gyx10a.this;
            gyx10a2.maxPinnedCount = gyx10a2.yuVF0a().pGHyP();
            Gyx10a gyx10a3 = Gyx10a.this;
            gyx10a3.updateTitleText = gyx10a3.yuVF0a().e13FQ6();
            Gyx10a gyx10a4 = Gyx10a.this;
            gyx10a4.updateDescriptionText = gyx10a4.yuVF0a().nZaGFW();
            Gyx10a gyx10a5 = Gyx10a.this;
            gyx10a5.chatContactAccessPrivacyPolicyUrl = gyx10a5.yuVF0a().aB0u11();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Jg4Z0Io9 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $dontShowAgain;
            int label;
            final /* synthetic */ Gyx10a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(boolean z10, Gyx10a gyx10a, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$dontShowAgain = z10;
                this.this$0 = gyx10a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$dontShowAgain, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                N2.MY3jR.eszJ2B0a().mK94T().mTWLV("dont_show_mark_as_read", this.$dontShowAgain);
                this.this$0.dxmdhl6().b1ka9();
                this.this$0.r3XKhbvb().eszJ2B0a();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w() {
        }

        @Override // com.paytm.android.chat.fragment.Jg4Z0Io9
        public void eszJ2B0a(boolean z10) {
            if (Gyx10a.this.aIDER() != null) {
                Gyx10a gyx10a = Gyx10a.this;
                RkdvoZ viewLifecycleOwner = gyx10a.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), p310k3.MY3jR.aXYSYCVY(), null, new MY3jR(z10, gyx10a, null), 2, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ Gyx10a njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.fragment.Gyx10a$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C0964MY3jR extends FunctionReferenceImpl implements Function0 {
                public C0964MY3jR(Object obj) {
                    super(0, obj, Gyx10a.class, "onChatHomeSearchBarClick", "onChatHomeSearchBarClick()V", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m332invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m332invoke() {
                    ((Gyx10a) this.receiver).ag50RLn1();
                }
            }

            public MY3jR(Gyx10a gyx10a) {
                this.njNibPNp = gyx10a;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1722561934, i10, -1, "com.paytm.android.chat.fragment.FPCChatHome.setupSearchBarCompose.<anonymous>.<anonymous>.<anonymous> (FPCChatHome.kt:686)");
                }
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_module_search_bar_hint, sFMiYa, 0);
                Gyx10a gyx10a = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q = sFMiYa.aNB31q(gyx10a);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new C0964MY3jR(gyx10a);
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.ui.components.common.AliKj1I.eLbhX59K(strAXYSYCVY, (Function0) ((KFunction) objSgXstV), null, sFMiYa, 0, 4);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public Lx1jI() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1980998396, i10, -1, "com.paytm.android.chat.fragment.FPCChatHome.setupSearchBarCompose.<anonymous>.<anonymous> (FPCChatHome.kt:680)");
            }
            Xc.XbU7b.rjljd6i(p497q7.LNd998w.akPTh9t().booleanValue() ? Uc.MY3jR.PAYTM_DARK_V3 : Uc.MY3jR.PAYTM_LIGHT_V3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1722561934, true, new MY3jR(Gyx10a.this), sFMiYa, 54), sFMiYa, 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.fragment.Gyx10a$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gyx10a aXYSYCVY(boolean z10) {
            return new Gyx10a(z10);
        }

        public final Gyx10a eszJ2B0a(String inviteViaLinkUriString) {
            Intrinsics.checkNotNullParameter(inviteViaLinkUriString, "inviteViaLinkUriString");
            Gyx10a gyx10a = new Gyx10a();
            Bundle bundle = new Bundle();
            bundle.putString("invite_via_link_uri", inviteViaLinkUriString);
            gyx10a.setArguments(bundle);
            return gyx10a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ViewPager2.HicDZW {
        public N1vNRFSd() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageSelected(int i10) {
            Gyx10a.this.zqnm7T();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AppBarLayout.Behavior.MY3jR {
        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.RFQ3AA8
        public boolean eszJ2B0a(AppBarLayout appBarLayout) {
            Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AnimatorListenerAdapter {
        public final /* synthetic */ int aXYSYCVY;

        public W7Cnq5(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation, boolean z10) {
            M2.VVpVRy vVpVRyAIDER;
            LottieAnimationView lottieAnimationView;
            Intrinsics.checkNotNullParameter(animation, "animation");
            M2.VVpVRy vVpVRyAIDER2 = Gyx10a.this.aIDER();
            if ((vVpVRyAIDER2 != null ? vVpVRyAIDER2.fdmP9GD : null) == null || this.aXYSYCVY == -1 || (vVpVRyAIDER = Gyx10a.this.aIDER()) == null || (lottieAnimationView = vVpVRyAIDER.fdmP9GD) == null) {
                return;
            }
            lottieAnimationView.setFrame(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ Gyx10a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Gyx10a gyx10a, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gyx10a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.yx4qN1St();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Gyx10a.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (N2.MY3jR.eszJ2B0a().mK94T().getBoolean("dont_show_mark_as_read", false)) {
                    Gyx10a.this.r3XKhbvb().eszJ2B0a();
                    Gyx10a.this.dxmdhl6().b1ka9();
                } else if (Gyx10a.this.getViewLifecycleOwner().getLifecycle().aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED)) {
                    MNBnd mNBndELbhX59K = p310k3.MY3jR.eLbhX59K();
                    MY3jR mY3jR = new MY3jR(Gyx10a.this, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Gyx10a.this.hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.MARK_AS_READ_CLICK, String.valueOf(Gyx10a.this.dxmdhl6().getTotalChannelsCount()), String.valueOf(Gyx10a.this.dxmdhl6().getTotalUnReadMsgCount()), "Chat home");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Gyx10a() {
    }

    public static final void bglEEIR(Gyx10a gyx10a, long j10, Throwable th2) {
        LottieAnimationView lottieAnimationView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        RoboTextView roboTextView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator duration2;
        RoboTextView roboTextView2;
        M2.VVpVRy vVpVRyAIDER = gyx10a.aIDER();
        if ((vVpVRyAIDER != null ? vVpVRyAIDER.xINpNt2d : null) != null) {
            M2.VVpVRy vVpVRyAIDER2 = gyx10a.aIDER();
            if (Intrinsics.areEqual((vVpVRyAIDER2 == null || (roboTextView2 = vVpVRyAIDER2.xINpNt2d) == null) ? null : Float.valueOf(roboTextView2.getAlpha()), 0.0f)) {
                M2.VVpVRy vVpVRyAIDER3 = gyx10a.aIDER();
                if ((vVpVRyAIDER3 != null ? vVpVRyAIDER3.fdmP9GD : null) != null) {
                    M2.VVpVRy vVpVRyAIDER4 = gyx10a.aIDER();
                    if (vVpVRyAIDER4 != null && (roboTextView = vVpVRyAIDER4.xINpNt2d) != null && (viewPropertyAnimatorAnimate2 = roboTextView.animate()) != null && (duration2 = viewPropertyAnimatorAnimate2.setDuration(j10)) != null) {
                        duration2.alpha(1.0f);
                    }
                    M2.VVpVRy vVpVRyAIDER5 = gyx10a.aIDER();
                    if (vVpVRyAIDER5 == null || (lottieAnimationView = vVpVRyAIDER5.fdmP9GD) == null || (viewPropertyAnimatorAnimate = lottieAnimationView.animate()) == null || (duration = viewPropertyAnimatorAnimate.setDuration(j10)) == null) {
                        return;
                    }
                    duration.alpha(0.0f);
                }
            }
        }
    }

    public static final Unit fXhhr6w(Gyx10a gyx10a) {
        gyx10a.bnJzqfq(true);
        gyx10a.wPmIc().eImdmIyv();
        gyx10a.hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.CONTACT_PERMISSION_CONFIRM, String.valueOf(gyx10a.dxmdhl6().getTotalChannelsCount()), String.valueOf(gyx10a.dxmdhl6().getTotalUnReadMsgCount()));
        return Unit.INSTANCE;
    }

    public static final Unit gVPJ4(Gyx10a gyx10a) {
        gyx10a.bnJzqfq(true);
        return Unit.INSTANCE;
    }

    public static final void hYBrF(Gyx10a gyx10a, View view) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        M2.VVpVRy vVpVRyAIDER = gyx10a.aIDER();
        if (vVpVRyAIDER == null || (lottieAnimationView = vVpVRyAIDER.fdmP9GD) == null || lottieAnimationView.isAnimating()) {
            return;
        }
        M2.VVpVRy vVpVRyAIDER2 = gyx10a.aIDER();
        if (vVpVRyAIDER2 != null && (lottieAnimationView2 = vVpVRyAIDER2.fdmP9GD) != null) {
            lottieAnimationView2.playAnimation();
        }
        gyx10a.hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.CHAT_MESSAGE_HEADER_CLICK, new String[0]);
    }

    public static /* synthetic */ void hjl7J(Gyx10a gyx10a, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        gyx10a.xpUQKT(z10);
    }

    public static final void hmKWj3(Gyx10a gyx10a, long j10, com.airbnb.lottie.HicDZW hicDZW) {
        LottieAnimationView lottieAnimationView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        RoboTextView roboTextView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator duration2;
        M2.VVpVRy vVpVRyAIDER = gyx10a.aIDER();
        if ((vVpVRyAIDER != null ? vVpVRyAIDER.xINpNt2d : null) != null) {
            M2.VVpVRy vVpVRyAIDER2 = gyx10a.aIDER();
            if ((vVpVRyAIDER2 != null ? vVpVRyAIDER2.fdmP9GD : null) != null) {
                M2.VVpVRy vVpVRyAIDER3 = gyx10a.aIDER();
                if (vVpVRyAIDER3 != null && (roboTextView = vVpVRyAIDER3.xINpNt2d) != null && (viewPropertyAnimatorAnimate2 = roboTextView.animate()) != null && (duration2 = viewPropertyAnimatorAnimate2.setDuration(j10)) != null) {
                    duration2.alpha(0.0f);
                }
                M2.VVpVRy vVpVRyAIDER4 = gyx10a.aIDER();
                if (vVpVRyAIDER4 == null || (lottieAnimationView = vVpVRyAIDER4.fdmP9GD) == null || (viewPropertyAnimatorAnimate = lottieAnimationView.animate()) == null || (duration = viewPropertyAnimatorAnimate.setDuration(j10)) == null) {
                    return;
                }
                duration.alpha(1.0f);
            }
        }
    }

    public static final void jMuFaJ(Gyx10a gyx10a, View view) {
        FragmentActivity activity;
        if (!gyx10a.hTBFqFPh() || (activity = gyx10a.getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    public static final void k3ZBqHt3(Gyx10a gyx10a) {
        TextView textView;
        M2.VVpVRy vVpVRyAIDER = gyx10a.aIDER();
        if (vVpVRyAIDER == null || (textView = vVpVRyAIDER.cOkM2) == null) {
            return;
        }
        com.paytm.android.chat.Bv3FS.eTQUrp(textView, false);
    }

    public static final void lJbmTkk(Gyx10a gyx10a, View view) {
        if (gyx10a.aIDER() != null) {
            RkdvoZ viewLifecycleOwner = gyx10a.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), p310k3.MY3jR.aXYSYCVY(), null, gyx10a.new XbU7b(null), 2, null);
        }
    }

    private final void nXpFZpm(Context context, String url) {
        String aid = yuVF0a().qLLw0g().getAid();
        if (aid != null) {
            Bundle bundle = new Bundle();
            bundle.putBundle("sParams", PGzD6265.aXYSYCVY(yuVF0a().fIz14cTt()));
            k1LND7E1().bsO5Vo(context, aid, url, bundle, false);
        }
    }

    public static final void oUtADv(Gyx10a gyx10a) {
        ConstraintLayout constraintLayout = gyx10a.layoutLoader;
        if (constraintLayout != null) {
            com.paytm.android.chat.Bv3FS.eTQUrp(constraintLayout, constraintLayout != null ? Intrinsics.areEqual(constraintLayout.getTag(), Boolean.TRUE) : false);
        }
    }

    public static final void pI1P8L2(Gyx10a gyx10a) {
        TextView textView;
        M2.VVpVRy vVpVRyAIDER = gyx10a.aIDER();
        if (vVpVRyAIDER == null || (textView = vVpVRyAIDER.cOkM2) == null) {
            return;
        }
        textView.sendAccessibilityEvent(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
    }

    public static final void qCGxj(Gyx10a gyx10a, View view) {
        gyx10a.startActivity(new Intent(gyx10a.getActivity(), (Class<?>) ChatSearchActivity.class));
        gyx10a.hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.NEW_CHAT_CTA_CLICK, String.valueOf(gyx10a.dxmdhl6().getTotalChannelsCount()), String.valueOf(gyx10a.dxmdhl6().getTotalUnReadMsgCount()));
    }

    public static final void qi41xwp(Gyx10a gyx10a, String str, View view) {
        gyx10a.k1LND7E1().osx7Pl0E(gyx10a.getContext(), str);
        gyx10a.hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.CHAT_MESSAGE_HEADER_DEEPLINK_CLICK, new String[0]);
    }

    public static final void qxaeMne0() {
        T2.MY3jR.eszJ2B0a.nyeBEo();
    }

    private final void s6YWl() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), p310k3.MY3jR.aXYSYCVY(), null, new JQAVH(null), 2, null);
    }

    public static final Long vpxfL5(Gyx10a gyx10a) {
        return StringsKt.toLongOrNull(gyx10a.k1LND7E1().htsFy());
    }

    public static final Unit ydWkWRd(Gyx10a gyx10a, h2.Gyx10a.RFQ3AA8 rfq3aa8, int i10, MPCChatChannel it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        gyx10a.dxmdhl6().um2Aw(rfq3aa8, i10);
        return Unit.INSTANCE;
    }

    public static final Unit yhHcx(Gyx10a gyx10a) {
        gyx10a.bnJzqfq(true);
        return Unit.INSTANCE;
    }

    public final void aI4k8() {
        ImageView imageView;
        ComposeView composeView;
        M2.VVpVRy vVpVRyAIDER = aIDER();
        if (vVpVRyAIDER != null && (composeView = vVpVRyAIDER.xnFvJEz) != null) {
            Q2.RFQ3AA8 rfq3aa8KNsovV = kNsovV();
            String string = getString(LksRT6.chat_module_search_bar_hint);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Q2.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8KNsovV, composeView, string, true, null, 8, null);
        }
        M2.VVpVRy vVpVRyAIDER2 = aIDER();
        if (vVpVRyAIDER2 == null || (imageView = vVpVRyAIDER2.vo5p9AUA) == null) {
            return;
        }
        Q2.RFQ3AA8 rfq3aa8KNsovV2 = kNsovV();
        String string2 = getString(LksRT6.chat_back_to_paytm_home);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Q2.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8KNsovV2, imageView, string2, true, null, 8, null);
    }

    public M2.VVpVRy aIDER() {
        return (M2.VVpVRy) this.binding.getValue(this, mmRtg[0]);
    }

    public final void ag50RLn1() {
        if (!VX4rr.eLbhX59K(getActivity())) {
            hjl7J(this, false, 1, null);
        } else {
            bnJzqfq(true);
            hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.SEARCH_ICON_CLICK, String.valueOf(dxmdhl6().getTotalChannelsCount()), String.valueOf(dxmdhl6().getTotalUnReadChannels()));
        }
    }

    public final void bdisc7a() {
        FragmentActivity activity;
        if (!this.showSnackBarIfChannelNA || (activity = getActivity()) == null) {
            return;
        }
        Snackbar snackbarE13FQ6 = Snackbar.e13FQ6(activity.findViewById(com.paytm.android.chat.JmXmcSi.fl_main_container), getString(LksRT6.chat_msg_not_a_part_of_group), 0);
        snackbarE13FQ6.egsKh().setBackgroundColor(Color.parseColor("#FF9D00"));
        Intrinsics.checkNotNullExpressionValue(snackbarE13FQ6, "also(...)");
        snackbarE13FQ6.kOOHmYh();
    }

    public final void bnJzqfq(boolean show) {
        Context context = getContext();
        if (context != null && show) {
            dxmdhl6().m9CVKvQy(context);
        }
    }

    @Override // com.paytm.android.chat.base.XbU7b
    public void catQJwg() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("invite_via_link_uri", "") : null;
        wPmIc().jAM6dcNA();
        dxmdhl6().eeLOeo0r();
        Context context = getContext();
        if (context != null) {
            dxmdhl6().rjEcYLh(context);
        }
        if (string != null) {
            dxmdhl6().l7N8t(string);
        }
    }

    public final com.paytm.android.chat.GU39Hcg eeNMl() {
        com.paytm.android.chat.GU39Hcg gU39Hcg = this.genericChatInteractionHelper;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genericChatInteractionHelper");
        return null;
    }

    @Override // p403n3.AAnYcst.InterfaceC1572AAnYcst
    public void ewis9() {
        this.isKeyboardOpen = true;
        fHcjTPEy(false);
    }

    public final void fHcjTPEy(boolean show) {
        Object objM429constructorimpl;
        RecyclerView recyclerView;
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z10 = show && !this.isKeyboardOpen;
            M2.VVpVRy vVpVRyAIDER = aIDER();
            if (vVpVRyAIDER != null && (recyclerView = vVpVRyAIDER.ca3iT) != null) {
                com.paytm.android.chat.Bv3FS.eTQUrp(recyclerView, z10);
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    @Override // f2.JQAVH.MY3jR
    public void fl0uGCpi(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        k1LND7E1().osx7Pl0E(getContext(), item.getMUrl());
        hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.CHAT_HOME_BOTTOMBAR_CLICK, item.getmName());
    }

    public final void gPR8wSDL() {
        AppBarLayout appBarLayout;
        M2.VVpVRy vVpVRyAIDER = aIDER();
        ViewGroup.LayoutParams layoutParams = (vVpVRyAIDER == null || (appBarLayout = vVpVRyAIDER.bBHqyf) == null) ? null : appBarLayout.getLayoutParams();
        CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
        CoordinatorLayout.Behavior behavior = layoutParams2 != null ? layoutParams2.getBehavior() : null;
        AppBarLayout.Behavior behavior2 = behavior instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) behavior : null;
        if (behavior2 != null) {
            behavior2.sVizei(new RFQ3AA8());
        }
    }

    @Override // com.paytm.android.chat.adapter.MY3jR.N1vNRFSd
    public void gUh8W() {
        hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.CHAT_HOME_TOP_ARROW_IMPRESSION, new String[0]);
    }

    @Override // com.paytm.android.chat.base.XbU7b
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // com.paytm.android.chat.base.XbU7b
    /* JADX INFO: renamed from: gqSXcI, reason: merged with bridge method [inline-methods] */
    public void kizXFy(Y2.XbU7b state) {
        M2.VVpVRy vVpVRyAIDER;
        ConstraintLayout constraintLayoutAXYSYCVY;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RoboTextView roboTextView;
        RoboTextView roboTextView2;
        RoboTextView roboTextView3;
        RoboTextView roboTextView4;
        RoboTextView roboTextView5;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        ComposeView composeView;
        RoboTextView roboTextView6;
        ViewPager2 viewPager2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof Y2.XbU7b.C0240XbU7b) {
            if (((Y2.XbU7b.C0240XbU7b) state).eszJ2B0a()) {
                ConstraintLayout constraintLayout = this.layoutLoader;
                if (constraintLayout != null) {
                    constraintLayout.setTag(Boolean.TRUE);
                }
                ConstraintLayout constraintLayout2 = this.layoutLoader;
                if (constraintLayout2 != null) {
                    constraintLayout2.postDelayed(new Runnable() { // from class: com.paytm.android.chat.fragment.MY3jR
                        @Override // java.lang.Runnable
                        public final void run() {
                            Gyx10a.oUtADv(this.njNibPNp);
                        }
                    }, this.chatLoaderWaitTimeInMillis);
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout3 = this.layoutLoader;
            if (constraintLayout3 != null) {
                constraintLayout3.setTag(Boolean.FALSE);
            }
            ConstraintLayout constraintLayout4 = this.layoutLoader;
            if (constraintLayout4 != null) {
                com.paytm.android.chat.Bv3FS.eTQUrp(constraintLayout4, false);
                return;
            }
            return;
        }
        if (state instanceof Y2.XbU7b.RFQ3AA8) {
            M2.VVpVRy vVpVRyAIDER2 = aIDER();
            if (vVpVRyAIDER2 != null && (viewPager2 = vVpVRyAIDER2.zYD7SXW6) != null) {
                com.paytm.android.chat.Bv3FS.eImdmIyv(viewPager2, ((Y2.XbU7b.RFQ3AA8) state).aXYSYCVY());
            }
            M2.VVpVRy vVpVRyAIDER3 = aIDER();
            if (vVpVRyAIDER3 != null && (roboTextView6 = vVpVRyAIDER3.gmzPK) != null) {
                Y2.XbU7b.RFQ3AA8 rfq3aa8 = (Y2.XbU7b.RFQ3AA8) state;
                com.paytm.android.chat.Bv3FS.eTQUrp(roboTextView6, (rfq3aa8.aXYSYCVY() || rfq3aa8.eszJ2B0a()) ? false : true);
            }
            M2.VVpVRy vVpVRyAIDER4 = aIDER();
            if (vVpVRyAIDER4 != null && (composeView = vVpVRyAIDER4.xnFvJEz) != null) {
                com.paytm.android.chat.Bv3FS.eTQUrp(composeView, !((Y2.XbU7b.RFQ3AA8) state).aXYSYCVY());
            }
            if (!((Y2.XbU7b.RFQ3AA8) state).aXYSYCVY()) {
                RelativeLayout relativeLayout = this.layoutEmptyView;
                if (relativeLayout != null) {
                    com.paytm.android.chat.Bv3FS.eTQUrp(relativeLayout, false);
                }
                fHcjTPEy(true);
                return;
            }
            gPR8wSDL();
            RelativeLayout relativeLayout2 = this.layoutEmptyView;
            if (relativeLayout2 != null) {
                com.paytm.android.chat.Bv3FS.eTQUrp(relativeLayout2, true);
                return;
            }
            return;
        }
        if (state instanceof Y2.XbU7b.AAnYcst) {
            Y2.XbU7b.AAnYcst aAnYcst = (Y2.XbU7b.AAnYcst) state;
            List listAXYSYCVY = aAnYcst.aXYSYCVY();
            this.viewPagerAdapter.submitList((List) (listAXYSYCVY.isEmpty() ? null : listAXYSYCVY), new Runnable() { // from class: com.paytm.android.chat.fragment.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    Gyx10a.qxaeMne0();
                }
            });
            if (aAnYcst.eszJ2B0a()) {
                hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.CHAT_HOME_SCREEN_LOAD, "Channel Listing");
                dxmdhl6().cC1u7();
                return;
            }
            return;
        }
        if (state instanceof Y2.XbU7b.MY3jR) {
            return;
        }
        if (state instanceof Y2.XbU7b.HicDZW) {
            M2.VVpVRy vVpVRyAIDER5 = aIDER();
            if (vVpVRyAIDER5 != null && (textView4 = vVpVRyAIDER5.cOkM2) != null) {
                textView4.setText(getString(LksRT6.chat_cannot_fav_more_than_five_chat_error, String.valueOf(this.maxPinnedCount)));
            }
            M2.VVpVRy vVpVRyAIDER6 = aIDER();
            if (vVpVRyAIDER6 != null && (textView3 = vVpVRyAIDER6.cOkM2) != null) {
                com.paytm.android.chat.Bv3FS.eTQUrp(textView3, true);
            }
            M2.VVpVRy vVpVRyAIDER7 = aIDER();
            if (vVpVRyAIDER7 != null && (textView2 = vVpVRyAIDER7.cOkM2) != null) {
                textView2.postDelayed(new Runnable() { // from class: com.paytm.android.chat.fragment.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        Gyx10a.pI1P8L2(this.njNibPNp);
                    }
                }, 100L);
            }
            M2.VVpVRy vVpVRyAIDER8 = aIDER();
            if (vVpVRyAIDER8 == null || (textView = vVpVRyAIDER8.cOkM2) == null) {
                return;
            }
            textView.postDelayed(new Runnable() { // from class: com.paytm.android.chat.fragment.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    Gyx10a.k3ZBqHt3(this.njNibPNp);
                }
            }, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
            return;
        }
        if (state instanceof Y2.XbU7b.W7Cnq5) {
            if (((Y2.XbU7b.W7Cnq5) state).eszJ2B0a()) {
                M2.VVpVRy vVpVRyAIDER9 = aIDER();
                if (vVpVRyAIDER9 != null && (roboTextView5 = vVpVRyAIDER9.gmzPK) != null) {
                    roboTextView5.setEnabled(true);
                }
                M2.VVpVRy vVpVRyAIDER10 = aIDER();
                if (vVpVRyAIDER10 == null || (roboTextView4 = vVpVRyAIDER10.gmzPK) == null) {
                    return;
                }
                Context context = getContext();
                roboTextView4.setTextColor(context != null ? com.paytm.android.chat.Bv3FS.z3luKc(context, com.paytm.android.chat.Gyx10a.textPrimaryMedium) : Color.parseColor("#00B8F5"));
                return;
            }
            M2.VVpVRy vVpVRyAIDER11 = aIDER();
            if (vVpVRyAIDER11 != null && (roboTextView3 = vVpVRyAIDER11.gmzPK) != null) {
                roboTextView3.sendAccessibilityEvent(1);
            }
            M2.VVpVRy vVpVRyAIDER12 = aIDER();
            if (vVpVRyAIDER12 != null && (roboTextView2 = vVpVRyAIDER12.gmzPK) != null) {
                roboTextView2.setEnabled(false);
            }
            M2.VVpVRy vVpVRyAIDER13 = aIDER();
            if (vVpVRyAIDER13 == null || (roboTextView = vVpVRyAIDER13.gmzPK) == null) {
                return;
            }
            Context context2 = getContext();
            roboTextView.setTextColor(context2 != null ? com.paytm.android.chat.Bv3FS.z3luKc(context2, com.paytm.android.chat.Gyx10a.textNeutralWeak) : Color.parseColor("#38101010"));
            return;
        }
        if (state instanceof Y2.XbU7b.Bv3FS) {
            UvR31Td.eszJ2B0a(((Y2.XbU7b.Bv3FS) state).eszJ2B0a());
            return;
        }
        if (state instanceof Y2.XbU7b.LNd998w) {
            M2.VVpVRy vVpVRyAIDER14 = aIDER();
            if ((vVpVRyAIDER14 != null ? vVpVRyAIDER14.xINpNt2d : null) != null) {
                M2.VVpVRy vVpVRyAIDER15 = aIDER();
                if ((vVpVRyAIDER15 != null ? vVpVRyAIDER15.fdmP9GD : null) != null) {
                    Y2.XbU7b.LNd998w lNd998w = (Y2.XbU7b.LNd998w) state;
                    zLvhw(lNd998w.eLbhX59K(), lNd998w.aXYSYCVY(), lNd998w.eszJ2B0a());
                    return;
                }
                return;
            }
            return;
        }
        if (state instanceof Y2.XbU7b.JQAVH) {
            Y2.XbU7b.JQAVH jqavh = (Y2.XbU7b.JQAVH) state;
            this.bottomButtonAdapter.submitList(jqavh.eszJ2B0a());
            M2.VVpVRy vVpVRyAIDER16 = aIDER();
            if (vVpVRyAIDER16 != null && (recyclerView2 = vVpVRyAIDER16.ca3iT) != null) {
                recyclerView2.setAdapter(this.bottomButtonAdapter);
            }
            M2.VVpVRy vVpVRyAIDER17 = aIDER();
            if (vVpVRyAIDER17 == null || (recyclerView = vVpVRyAIDER17.ca3iT) == null) {
                return;
            }
            List listEszJ2B0a = jqavh.eszJ2B0a();
            com.paytm.android.chat.Bv3FS.eTQUrp(recyclerView, !(listEszJ2B0a == null || listEszJ2B0a.isEmpty()));
            return;
        }
        if (state instanceof Y2.XbU7b.GU39Hcg) {
            FragmentActivity activity = getActivity();
            if (activity == null || !com.paytm.android.chat.Bv3FS.eszJ2B0a(activity)) {
                return;
            }
            com.paytm.android.chat.GU39Hcg.egsKh(eeNMl(), activity, ((Y2.XbU7b.GU39Hcg) state).eszJ2B0a(), null, false, null, null, false, 124, null);
            return;
        }
        if (!(state instanceof Y2.XbU7b.Lx1jI)) {
            if (!(state instanceof Y2.XbU7b.N1vNRFSd)) {
                throw new NoWhenBranchMatchedException();
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || !com.paytm.android.chat.Bv3FS.eszJ2B0a(activity2)) {
                return;
            }
            nXpFZpm(activity2, ((Y2.XbU7b.N1vNRFSd) state).eszJ2B0a());
            return;
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 == null || !com.paytm.android.chat.Bv3FS.eszJ2B0a(activity3) || (vVpVRyAIDER = aIDER()) == null || (constraintLayoutAXYSYCVY = vVpVRyAIDER.getRoot()) == null) {
            return;
        }
        Context baseContext = activity3.getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        Y2.XbU7b.Lx1jI lx1jI = (Y2.XbU7b.Lx1jI) state;
        I1KGSb0S.eszJ2B0a(constraintLayoutAXYSYCVY, baseContext, lx1jI.eszJ2B0a(), lx1jI.aXYSYCVY(), false, 0).kOOHmYh();
    }

    public final R2.N1vNRFSd hKDYFgjB() {
        R2.N1vNRFSd n1vNRFSd = this.pulseEventHelper;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pulseEventHelper");
        return null;
    }

    public final boolean hTBFqFPh() {
        return true;
    }

    @Override // com.paytm.android.chat.adapter.MY3jR.N1vNRFSd
    public void iH2Sq1o7() {
        hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.CHAT_HOME_TOP_ARROW_CLICK, new String[0]);
    }

    @Override // com.paytm.android.chat.base.XbU7b
    public void initView() {
        RoboTextView roboTextView;
        ImageView imageView;
        RoboTextView roboTextView2;
        ViewPager2 viewPager2;
        ViewPager2 viewPager3;
        ViewPager2 viewPager4;
        M2.SFMiYa sFMiYa;
        M2.Lx1jI lx1jI;
        M2.VVpVRy vVpVRyAIDER = aIDER();
        RelativeLayout relativeLayout = null;
        this.layoutLoader = (vVpVRyAIDER == null || (lx1jI = vVpVRyAIDER.dNE3s) == null) ? null : lx1jI.vo5p9AUA;
        M2.VVpVRy vVpVRyAIDER2 = aIDER();
        if (vVpVRyAIDER2 != null && (sFMiYa = vVpVRyAIDER2.vskcqLTQ) != null) {
            relativeLayout = sFMiYa.vo5p9AUA;
        }
        this.layoutEmptyView = relativeLayout;
        M2.VVpVRy vVpVRyAIDER3 = aIDER();
        if (vVpVRyAIDER3 != null && (viewPager4 = vVpVRyAIDER3.zYD7SXW6) != null) {
            viewPager4.setOffscreenPageLimit(3);
        }
        M2.VVpVRy vVpVRyAIDER4 = aIDER();
        if (vVpVRyAIDER4 != null && (viewPager3 = vVpVRyAIDER4.zYD7SXW6) != null) {
            viewPager3.setAdapter(this.viewPagerAdapter);
        }
        M2.VVpVRy vVpVRyAIDER5 = aIDER();
        if (vVpVRyAIDER5 != null && (viewPager2 = vVpVRyAIDER5.zYD7SXW6) != null) {
            viewPager2.zPJpxWz(new N1vNRFSd());
        }
        this.viewPagerAdapter.q1ORKN(this);
        m4NIP();
        M2.VVpVRy vVpVRyAIDER6 = aIDER();
        if (vVpVRyAIDER6 != null && (roboTextView2 = vVpVRyAIDER6.zigsCJW) != null) {
            roboTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.fragment.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Gyx10a.qCGxj(this.njNibPNp, view);
                }
            });
        }
        M2.VVpVRy vVpVRyAIDER7 = aIDER();
        if (vVpVRyAIDER7 != null && (imageView = vVpVRyAIDER7.vo5p9AUA) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.fragment.Bv3FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Gyx10a.jMuFaJ(this.njNibPNp, view);
                }
            });
        }
        M2.VVpVRy vVpVRyAIDER8 = aIDER();
        if (vVpVRyAIDER8 != null && (roboTextView = vVpVRyAIDER8.gmzPK) != null) {
            roboTextView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.fragment.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Gyx10a.lJbmTkk(this.njNibPNp, view);
                }
            });
        }
        aI4k8();
        p403n3.AAnYcst.eLbhX59K(getActivity(), this);
        bdisc7a();
    }

    public final Q2.RFQ3AA8 kNsovV() {
        Q2.RFQ3AA8 rfq3aa8 = this.accessibilityManager;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @Override // com.paytm.android.chat.base.XbU7b
    /* JADX INFO: renamed from: l9JoL, reason: merged with bridge method [inline-methods] */
    public VPCChatHome dxmdhl6() {
        return (VPCChatHome) this.viewModel.getValue();
    }

    @Override // com.paytm.android.chat.base.XbU7b
    /* JADX INFO: renamed from: lF33E, reason: from getter */
    public boolean getShouldRetainInstance() {
        return this.shouldRetainInstance;
    }

    public final void m4NIP() {
        ComposeView composeView;
        M2.VVpVRy vVpVRyAIDER = aIDER();
        if (vVpVRyAIDER == null || (composeView = vVpVRyAIDER.xnFvJEz) == null) {
            return;
        }
        composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1980998396, true, new Lx1jI()));
    }

    @Override // com.paytm.android.chat.base.XbU7b
    public com.paytm.android.chat.contact.GU39Hcg mEx3H() {
        com.paytm.android.chat.contact.GU39Hcg gU39Hcg = this.contactsManager;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsManager");
        return null;
    }

    @Override // com.paytm.android.chat.base.XbU7b
    public void ncaY0ovd(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.ncaY0ovd(view);
        T2.MY3jR.eszJ2B0a.f4bPf();
    }

    public final void nixfT0() {
        Window window;
        Context context;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null || (context = getContext()) == null) {
            return;
        }
        if (this.hostStatusBarColor == null) {
            this.hostStatusBarColor = Integer.valueOf(window.getStatusBarColor());
        }
        window.setStatusBarColor(com.paytm.android.chat.Bv3FS.z3luKc(context, Kc.AAnYcst.backgroundNeutralInverse));
    }

    public final S2.MY3jR o5jRF() {
        S2.MY3jR mY3jR = this.sessionManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionManager");
        return null;
    }

    public final void ot8ywK() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        Integer num = this.hostStatusBarColor;
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        this.hostStatusBarColor = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.paytm.android.chat.adapter.MY3jR.N1vNRFSd
    public void pOWyalWZ(p217h2.Gyx10a item, int position) {
        String minSupportVersion;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof h2.Gyx10a.RFQ3AA8) {
            p672w2.U080F u080fAXYSYCVY = ((h2.Gyx10a.RFQ3AA8) item).aXYSYCVY();
            FragmentActivity activity = getActivity();
            if (activity == null || !com.paytm.android.chat.Bv3FS.eszJ2B0a(activity)) {
                return;
            }
            Long l10 = (Long) AppUtilKt.kOOHmYh("get app version", new Function0() { // from class: com.paytm.android.chat.fragment.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Gyx10a.vpxfL5(this.njNibPNp);
                }
            });
            if (l10 != null) {
                long jLongValue = l10.longValue();
                ChannelMetaData channelMetaDataPXVfQS = u080fAXYSYCVY.pXVfQS();
                if (jLongValue < ((channelMetaDataPXVfQS == null || (minSupportVersion = channelMetaDataPXVfQS.getMinSupportVersion()) == null || (longOrNull = StringsKt.toLongOrNull(minSupportVersion)) == null) ? 0L : longOrNull.longValue())) {
                    ChatAppVersionUpdateBS chatAppVersionUpdateBS = new ChatAppVersionUpdateBS(activity);
                    chatAppVersionUpdateBS.setTitle(this.updateTitleText);
                    chatAppVersionUpdateBS.setDescription(this.updateDescriptionText);
                    chatAppVersionUpdateBS.setClickListener(new GU39Hcg(activity, chatAppVersionUpdateBS));
                    chatAppVersionUpdateBS.rjljd6i();
                    return;
                }
            }
            o5jRF().eszJ2B0a().put(u080fAXYSYCVY.myMyVU(), u080fAXYSYCVY);
            com.paytm.android.chat.GU39Hcg.egsKh(eeNMl(), activity, u080fAXYSYCVY.myMyVU(), null, true, new MPCChatSourceTracker("chatHomeScreen", CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null), "interface", false, 68, null);
            Pair pairRtsRj = R2.N1vNRFSd.rtsRj(hKDYFgjB(), u080fAXYSYCVY, null, 2, null);
            String str = (String) pairRtsRj.component2();
            dxmdhl6().getTotalUnReadMsgCount();
            if (str != null) {
                R2.N1vNRFSd n1vNRFSdHKDYFgjB = hKDYFgjB();
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.EXISTING_CHAT_CLICK;
                String[] strArr = new String[6];
                strArr[0] = hKDYFgjB().jAM6dcNA(u080fAXYSYCVY, null).getFirst();
                strArr[1] = String.valueOf(position);
                strArr[2] = String.valueOf(u080fAXYSYCVY.rE2D9ww() > 0);
                strArr[3] = str;
                String strFIz14cTt = u080fAXYSYCVY.fIz14cTt();
                strArr[4] = strFIz14cTt != null ? strFIz14cTt : "N/A";
                strArr[5] = "Homescreen";
                n1vNRFSdHKDYFgjB.rjljd6i("chat-home-screen", w7Cnq5, strArr);
                return;
            }
            R2.N1vNRFSd n1vNRFSdHKDYFgjB2 = hKDYFgjB();
            R2.W7Cnq5 w7Cnq6 = R2.W7Cnq5.EXISTING_CHAT_CLICK;
            String[] strArr2 = new String[6];
            strArr2[0] = hKDYFgjB().jAM6dcNA(u080fAXYSYCVY, null).getFirst();
            strArr2[1] = String.valueOf(position);
            strArr2[2] = String.valueOf(u080fAXYSYCVY.rE2D9ww() > 0);
            strArr2[3] = "N/A";
            String strFIz14cTt2 = u080fAXYSYCVY.fIz14cTt();
            strArr2[4] = strFIz14cTt2 != null ? strFIz14cTt2 : "N/A";
            strArr2[5] = "Homescreen";
            n1vNRFSdHKDYFgjB2.rjljd6i("chat-home-screen", w7Cnq6, strArr2);
        }
    }

    public final com.paytm.android.chat.utils.notification.RFQ3AA8 r3XKhbvb() {
        com.paytm.android.chat.utils.notification.RFQ3AA8 rfq3aa8 = this.notificationManager;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationManager");
        return null;
    }

    @Override // com.paytm.android.chat.adapter.MY3jR.N1vNRFSd
    public void rFPiQv6(p217h2.Gyx10a item, final int position) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(item, "item");
        final h2.Gyx10a.RFQ3AA8 rfq3aa8 = item instanceof h2.Gyx10a.RFQ3AA8 ? (h2.Gyx10a.RFQ3AA8) item : null;
        if (rfq3aa8 == null || (activity = getActivity()) == null) {
            return;
        }
        k1LND7E1().oqgjooY(activity, com.paytm.android.chat.data.models.channels.converter.AAnYcst.osx7Pl0E(rfq3aa8.aXYSYCVY(), false, yuVF0a().oFBLnx7(), dxmdhl6().hLnhOuCL()), rfq3aa8.eszJ2B0a().rjljd6i(), "chat-home-screen", "/chat-home-screen", new Function1() { // from class: com.paytm.android.chat.fragment.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Gyx10a.ydWkWRd(this.njNibPNp, rfq3aa8, position, (MPCChatChannel) obj);
            }
        });
    }

    @Override // com.paytm.android.chat.adapter.MY3jR.N1vNRFSd
    public void sgCXktTD(com.paytm.android.chat.adapter.MY3jR adapter, kotlinx.coroutines.flow.HicDZW data, int position, Function0 onCompleted) {
        IDClkQ0 iDClkQ0;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onCompleted, "onCompleted");
        if (this.dataUpdateJobs.get(Integer.valueOf(position)) == null || ((iDClkQ0 = (IDClkQ0) this.dataUpdateJobs.get(Integer.valueOf(position))) != null && iDClkQ0.yxejkub())) {
            HashMap map = this.dataUpdateJobs;
            Integer numValueOf = Integer.valueOf(position);
            RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            map.put(numValueOf, kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new Bv3FS(data, adapter, onCompleted, null), 3, null));
        }
    }

    @Override // com.paytm.android.chat.base.XbU7b
    public com.paytm.android.chat.managers.syncing.MY3jR wPmIc() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    public final void xpUQKT(boolean isFromEmbeddedView) {
        if (isFromEmbeddedView) {
            hKDYFgjB().rjljd6i("chat-home-screen", R2.W7Cnq5.CONTACT_ACCESS_CLICK, new String[0]);
        }
        Context context = getContext();
        if (context != null) {
            p126e3.RFQ3AA8.eLbhX59K(context, "chat-home-screen", new Function0() { // from class: com.paytm.android.chat.fragment.SFMiYa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Gyx10a.fXhhr6w(this.njNibPNp);
                }
            }, new Function0() { // from class: com.paytm.android.chat.fragment.U080F
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Gyx10a.yhHcx(this.njNibPNp);
                }
            }, new Function0() { // from class: com.paytm.android.chat.fragment.VI3TfJlk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Gyx10a.gVPJ4(this.njNibPNp);
                }
            });
        }
    }

    public final void yCg4C59z(int stillFrameNumber, final long animDuration, String url, final String deeplink) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        LottieAnimationView lottieAnimationView3;
        M2.VVpVRy vVpVRyAIDER;
        LottieAnimationView lottieAnimationView4;
        M2.VVpVRy vVpVRyAIDER2;
        LottieAnimationView lottieAnimationView5;
        LottieAnimationView lottieAnimationView6;
        LottieAnimationView lottieAnimationView7;
        LottieAnimationView lottieAnimationView8;
        LottieAnimationView lottieAnimationView9;
        LottieAnimationView lottieAnimationView10;
        LottieAnimationView lottieAnimationView11;
        M2.VVpVRy vVpVRyAIDER3 = aIDER();
        if (vVpVRyAIDER3 != null && (lottieAnimationView11 = vVpVRyAIDER3.fdmP9GD) != null) {
            lottieAnimationView11.removeAllAnimatorListeners();
        }
        M2.VVpVRy vVpVRyAIDER4 = aIDER();
        if (vVpVRyAIDER4 != null && (lottieAnimationView10 = vVpVRyAIDER4.fdmP9GD) != null) {
            lottieAnimationView10.removeAllLottieOnCompositionLoadedListener();
        }
        M2.VVpVRy vVpVRyAIDER5 = aIDER();
        if (vVpVRyAIDER5 != null && (lottieAnimationView9 = vVpVRyAIDER5.fdmP9GD) != null) {
            lottieAnimationView9.addAnimatorListener(new W7Cnq5(stillFrameNumber));
        }
        M2.VVpVRy vVpVRyAIDER6 = aIDER();
        if (vVpVRyAIDER6 != null && (lottieAnimationView8 = vVpVRyAIDER6.fdmP9GD) != null) {
            lottieAnimationView8.addLottieOnCompositionLoadedListener(new BgOcqi() { // from class: com.paytm.android.chat.fragment.AAnYcst
                @Override // com.airbnb.lottie.BgOcqi
                public final void nuVNgEgU(com.airbnb.lottie.HicDZW hicDZW) {
                    Gyx10a.hmKWj3(this.njNibPNp, animDuration, hicDZW);
                }
            });
        }
        M2.VVpVRy vVpVRyAIDER7 = aIDER();
        if (vVpVRyAIDER7 != null && (lottieAnimationView7 = vVpVRyAIDER7.fdmP9GD) != null) {
            lottieAnimationView7.setFailureListener(new YcaGN() { // from class: com.paytm.android.chat.fragment.RFQ3AA8
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj) {
                    Gyx10a.bglEEIR(this.njNibPNp, animDuration, (Throwable) obj);
                }
            });
        }
        M2.VVpVRy vVpVRyAIDER8 = aIDER();
        if (((vVpVRyAIDER8 == null || (lottieAnimationView6 = vVpVRyAIDER8.fdmP9GD) == null) ? null : lottieAnimationView6.getComposition()) == null && (vVpVRyAIDER2 = aIDER()) != null && (lottieAnimationView5 = vVpVRyAIDER2.fdmP9GD) != null) {
            lottieAnimationView5.setAnimationFromUrl(url);
        }
        M2.VVpVRy vVpVRyAIDER9 = aIDER();
        if (vVpVRyAIDER9 != null && (lottieAnimationView3 = vVpVRyAIDER9.fdmP9GD) != null && !lottieAnimationView3.isAnimating() && (vVpVRyAIDER = aIDER()) != null && (lottieAnimationView4 = vVpVRyAIDER.fdmP9GD) != null) {
            lottieAnimationView4.playAnimation();
        }
        if (deeplink != null) {
            M2.VVpVRy vVpVRyAIDER10 = aIDER();
            if (vVpVRyAIDER10 == null || (lottieAnimationView2 = vVpVRyAIDER10.fdmP9GD) == null) {
                return;
            }
            lottieAnimationView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.fragment.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Gyx10a.qi41xwp(this.njNibPNp, deeplink, view);
                }
            });
            return;
        }
        M2.VVpVRy vVpVRyAIDER11 = aIDER();
        if (vVpVRyAIDER11 == null || (lottieAnimationView = vVpVRyAIDER11.fdmP9GD) == null) {
            return;
        }
        lottieAnimationView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.fragment.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.hYBrF(this.njNibPNp, view);
            }
        });
    }

    @Override // com.paytm.android.chat.base.XbU7b
    public void yhZm6() {
        nixfT0();
        o5jRF().mTWLV(false);
        dxmdhl6().sgsBv();
        r3XKhbvb().eszJ2B0a();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new HicDZW(null), 3, null);
    }

    public final com.paytm.android.chat.data.MY3jR yuVF0a() {
        com.paytm.android.chat.data.MY3jR mY3jR = this.configStore;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configStore");
        return null;
    }

    public final void yx4qN1St() {
        JmXmcSi jmXmcSi = this.markAsReadConfirmationDialog;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        FragmentActivity activity = getActivity();
        if (activity == null || !com.paytm.android.chat.Bv3FS.eszJ2B0a(activity)) {
            return;
        }
        JmXmcSi jmXmcSiEszJ2B0a = JmXmcSi.INSTANCE.eszJ2B0a(new LNd998w());
        this.markAsReadConfirmationDialog = jmXmcSiEszJ2B0a;
        if (jmXmcSiEszJ2B0a != null) {
            jmXmcSiEszJ2B0a.show(getChildFragmentManager(), (String) null);
        }
    }

    @Override // com.paytm.android.chat.base.XbU7b
    public void zECWbFJ(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        N2.MY3jR.eszJ2B0a().zPJpxWz(this);
        s6YWl();
    }

    public final void zLvhw(String url, int stillFrameNumber, String deeplink) {
        LottieAnimationView lottieAnimationView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        RoboTextView roboTextView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator duration2;
        RoboTextView roboTextView2;
        LottieAnimationView lottieAnimationView2;
        if (url != null && !StringsKt.isBlank(url)) {
            yCg4C59z(stillFrameNumber, 300L, url, deeplink);
            return;
        }
        M2.VVpVRy vVpVRyAIDER = aIDER();
        Float fValueOf = null;
        if (vVpVRyAIDER != null && (lottieAnimationView2 = vVpVRyAIDER.fdmP9GD) != null) {
            lottieAnimationView2.setOnClickListener(null);
        }
        M2.VVpVRy vVpVRyAIDER2 = aIDER();
        if (vVpVRyAIDER2 != null && (roboTextView2 = vVpVRyAIDER2.xINpNt2d) != null) {
            fValueOf = Float.valueOf(roboTextView2.getAlpha());
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            M2.VVpVRy vVpVRyAIDER3 = aIDER();
            if (vVpVRyAIDER3 != null && (roboTextView = vVpVRyAIDER3.xINpNt2d) != null && (viewPropertyAnimatorAnimate2 = roboTextView.animate()) != null && (duration2 = viewPropertyAnimatorAnimate2.setDuration(300L)) != null) {
                duration2.alpha(1.0f);
            }
            M2.VVpVRy vVpVRyAIDER4 = aIDER();
            if (vVpVRyAIDER4 == null || (lottieAnimationView = vVpVRyAIDER4.fdmP9GD) == null || (viewPropertyAnimatorAnimate = lottieAnimationView.animate()) == null || (duration = viewPropertyAnimatorAnimate.setDuration(300L)) == null) {
                return;
            }
            duration.alpha(0.0f);
        }
    }

    @Override // com.paytm.android.chat.base.XbU7b
    public void zQo6G() {
        ot8ywK();
        o5jRF().mTWLV(true);
        dxmdhl6().ewis9();
    }

    @Override // p403n3.AAnYcst.InterfaceC1572AAnYcst
    public void znIff() {
        this.isKeyboardOpen = false;
        fHcjTPEy(true);
    }

    public final void zqnm7T() {
        dxmdhl6().mbqfW();
    }

    public Gyx10a(boolean z10) {
        this.showSnackBarIfChannelNA = z10;
    }
}
