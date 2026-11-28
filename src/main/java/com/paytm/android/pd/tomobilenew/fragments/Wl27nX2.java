package com.paytm.android.pd.tomobilenew.fragments;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.android.pd.tomobilenew.reminders.APDReminders;
import com.paytm.android.pd.tomobilenew.viewmodels.VPDContactStore;
import com.paytm.android.pd.tomobilenew.viewmodels.VPDNewRecents;
import com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.Utils;
import p524r4.TmHeaderCtaConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 ¾\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u0006:\u0004¿\u0001À\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\bJ!\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\bJ1\u0010\"\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\bJ\u000f\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b)\u0010\u000eJ\u0017\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0003¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\u00020\t*\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\t2\u0006\u00101\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00100J\u0017\u00105\u001a\u00020\t2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\tH\u0002¢\u0006\u0004\b7\u0010\bJ\u0017\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020\u0013H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u0002H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010A\u001a\u00020\t2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020\u000bH\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010\bJ\u0011\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\t2\u0006\u0010G\u001a\u00020\u0013H\u0002¢\u0006\u0004\bH\u0010:J\u001f\u0010L\u001a\u00020\t2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u000bH\u0002¢\u0006\u0004\bL\u0010MJ\u001d\u0010Q\u001a\u00020\t2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020O0NH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0002H\u0014¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\tH\u0014¢\u0006\u0004\bU\u0010\bJ\u000f\u0010V\u001a\u00020\u000bH\u0014¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u0002H\u0014¢\u0006\u0004\bX\u0010=J\u000f\u0010Y\u001a\u00020\tH\u0016¢\u0006\u0004\bY\u0010\bJ\u000f\u0010Z\u001a\u00020\tH\u0014¢\u0006\u0004\bZ\u0010\bJ\u000f\u0010[\u001a\u00020\tH\u0016¢\u0006\u0004\b[\u0010\bJ\u000f\u0010]\u001a\u00020\\H\u0014¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0003H\u0014¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020aH\u0014¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH\u0014¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u0013H\u0016¢\u0006\u0004\bg\u0010&J\u000f\u0010h\u001a\u00020\u0013H\u0016¢\u0006\u0004\bh\u0010&J\u000f\u0010i\u001a\u00020\u0013H\u0016¢\u0006\u0004\bi\u0010&J\r\u0010j\u001a\u00020\u0013¢\u0006\u0004\bj\u0010&J\u0017\u0010m\u001a\u00020\t2\u0006\u0010l\u001a\u00020kH\u0016¢\u0006\u0004\bm\u0010nJ\u001d\u0010p\u001a\u00020\t2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020O0NH\u0016¢\u0006\u0004\bp\u0010RJ\r\u0010q\u001a\u00020\t¢\u0006\u0004\bq\u0010\bR\"\u0010y\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u001b\u0010\u007f\u001a\u00020z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001f\u0010\u0083\u0001\u001a\u00020\u00048TX\u0094\u0084\u0002¢\u0006\u000f\n\u0005\b\u0080\u0001\u0010|\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R \u0010\u0090\u0001\u001a\u00030\u008c\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008d\u0001\u0010|\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R5\u0010\u0099\u0001\u001a\u00030\u0091\u00012\b\u0010\u0092\u0001\u001a\u00030\u0091\u00018B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R2\u0010\u009e\u0001\u001a\u00020*2\u0007\u0010\u0092\u0001\u001a\u00020*8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u009a\u0001\u0010\u0094\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0005\b\u009d\u0001\u0010-R1\u0010¢\u0001\u001a\u00020\u00132\u0007\u0010\u0092\u0001\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0006\b\u009f\u0001\u0010\u0094\u0001\u001a\u0005\b \u0001\u0010&\"\u0005\b¡\u0001\u0010:R\u0019\u0010¥\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0019\u0010§\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¤\u0001R\u001e\u0010ª\u0001\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¨\u0001\u0010|\u001a\u0005\b©\u0001\u0010&R\u001e\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0«\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0017\u0010´\u0001\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R \u0010¹\u0001\u001a\u00030µ\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¶\u0001\u0010|\u001a\u0006\b·\u0001\u0010¸\u0001R\u0019\u0010»\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¤\u0001R\u0019\u0010½\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¤\u0001¨\u0006Á\u0001"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/fragments/Wl27nX2;", "Lcom/paytm/android/pd/tomobilenew/fragments/SiyNFU;", "Lcom/paytm/android/pd/databinding/W7Cnq5;", "Lx4/LNd998w;", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewToMobile;", "Lcom/paytm/android/pd/tomobilenew/fragments/LNd998w$AAnYcst;", "Lcom/paytm/android/pd/tomobilenew/fragments/KPH7ZX6$AAnYcst;", "<init>", "()V", "", "ybuvckV", "", "newQuery", "h0P4LE", "(Ljava/lang/String;)V", "dNJwzjp3", "vxViW", "t9z87atr", "sdkScreenName", "", p497q7.SFMiYa.KEY_PARAM_BUS_SEARCH_BLOCKED, "rqdlQdup", "(Ljava/lang/String;Z)V", "pkC1aPfm", "Lr4/N1vNRFSd;", "choice", "mr1fTNK", "(Lr4/N1vNRFSd;)V", "mJ8rD82V", "Lr4/VI3TfJlk$AAnYcst;", "listingType", "animate", "listPurpose", "entrySource", "jMuFaJ", "(Lr4/VI3TfJlk$AAnYcst;ZLjava/lang/String;Ljava/lang/String;)V", "yCg4C59z", "hmKWj3", "()Z", "uQYm2Wum", "(Lr4/VI3TfJlk$AAnYcst;Ljava/lang/String;)V", "uwVTjyq", "", "maxCount", "rDW7xvU", "(I)V", "Landroid/widget/PopupWindow;", "qi41xwp", "(Landroid/widget/PopupWindow;)V", "popupWindow", "hYBrF", "Lx4/LNd998w$LNd998w;", "state", "zYSqZs0r", "(Lx4/LNd998w$LNd998w;)V", "aDOYv", "isAutoDismissed", "oc8Tbfa", "(Z)V", "binding", "zYX19F2d", "(Lcom/paytm/android/pd/databinding/W7Cnq5;)V", "LG3/LNd998w;", "action", "ctaLabel", "mCGnzV2j", "(LG3/LNd998w;Ljava/lang/String;)V", "gQPRgpV", "Landroid/view/View;", "gqSXcI", "()Landroid/view/View;", "show", "dmQvF", "Lr4/Bv3FS;", "entry", "longPressSource", "b4SuACK", "(Lr4/Bv3FS;Ljava/lang/String;)V", "", "Lr4/PGzD6265$MY3jR;", "list", "vxfwH", "(Ljava/util/List;)V", "aI4k8", "()Lcom/paytm/android/pd/databinding/W7Cnq5;", "inject", "getSFUrl", "()Ljava/lang/String;", "fXhhr6w", "k1LND7E1", "yhZm6", "onDestroyView", "Lnet/one97/storefront/client/SFDataObserver;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "f5ULtAb", "(Lx4/LNd998w;)V", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lcom/paytm/android/pd/tomobilenew/adapters/Jg4Z0Io9;", "ot8ywK", "()Lcom/paytm/android/pd/tomobilenew/adapters/Jg4Z0Io9;", "onBackPressSFSupported", "isDarkModeSupported", "isCurvyV3DesignEnabled", "nXpFZpm", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "chatChannel", "fhuc3", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "suggestionsList", "zqwV0", "vpxfL5", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "fdmP9GD", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "xpUQKT", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "setViewModelFactory", "(Landroidx/lifecycle/KpPYc30$RFQ3AA8;)V", "viewModelFactory", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDContactStore;", "vskcqLTQ", "Lkotlin/Lazy;", "hjl7J", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDContactStore;", "vmContactStore", "pz7TsV", "m4NIP", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewToMobile;", "viewModel", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents;", "dNE3s", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents;", "recentsViewModel", "Lcom/paytm/android/pd/tomobilenew/fragments/KPH7ZX6;", "i2VlO", "Lcom/paytm/android/pd/tomobilenew/fragments/KPH7ZX6;", "favouriteBottomSheetFragment", "Lcom/paytm/android/pd/tomobilenew/fragments/Wl27nX2$AAnYcst;", "zigsCJW", "ag50RLn1", "()Lcom/paytm/android/pd/tomobilenew/fragments/Wl27nX2$AAnYcst;", "config", "Landroidx/compose/ui/text/input/CWlPQz9u;", "<set-?>", "ca3iT", "Landroidx/compose/runtime/FjjWA4N;", "oUtADv", "()Landroidx/compose/ui/text/input/CWlPQz9u;", "eHqOrL0f", "(Landroidx/compose/ui/text/input/CWlPQz9u;)V", "searchFieldText", "bBHqyf", "k3ZBqHt3", "()I", "lgDOB", "searchBarFocusTrigger", "xnFvJEz", "qxaeMne0", "pjQhqb", "showSearchBarContactIcon", "cOkM2", "Z", "showHeaderCtas", "sRtu3PUY", "showSubtitleLogo", "ytgMq", "bdisc7a", "isContactIconGtmEnabled", "Lkotlinx/coroutines/flow/ItX6BnZf;", "lw3QOa", "Lkotlinx/coroutines/flow/ItX6BnZf;", "searchFieldTextChangeListener", "qLTwSRg", "Ljava/lang/String;", "attachedRecentFragFor", "kEFka3", "Lcom/paytm/android/pd/tomobilenew/adapters/Jg4Z0Io9;", "newToMobileAdapter", "Lcom/paytm/android/pd/tomobilenew/adapters/NUIvmoc;", "nhkrxQ", "s6YWl", "()Lcom/paytm/android/pd/tomobilenew/adapters/NUIvmoc;", "firstItemObserver", "gzG2nSGx", "returningFromAppSettings", "aunfN", "isLaunchFlowLoaderShowing", "lxTJQA", "AAnYcst", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Wl27nX2 extends SiyNFU<com.paytm.android.pd.databinding.W7Cnq5, p703x4.LNd998w, VPDNewToMobile> implements com.paytm.android.pd.tomobilenew.fragments.LNd998w.AAnYcst, KPH7ZX6.AAnYcst {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean isLaunchFlowLoaderShowing;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N searchBarFocusTrigger;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean showHeaderCtas;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N searchFieldText;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public VPDNewRecents recentsViewModel;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public androidx.lifecycle.KpPYc30.RFQ3AA8 viewModelFactory;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean returningFromAppSettings;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public KPH7ZX6 favouriteBottomSheetFragment;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobilenew.adapters.Jg4Z0Io9 newToMobileAdapter;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.ItX6BnZf searchFieldTextChangeListener;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final Lazy firstItemObserver;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String attachedRecentFragFor;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean showSubtitleLogo;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy vmContactStore = androidx.fragment.app.BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(VPDContactStore.class), new VVpVRy(this), new SFMiYa(null, this), new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.CpUzy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Wl27nX2.xDJjduz(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N showSearchBarContactIcon;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy isContactIconGtmEnabled;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy config;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c7YX1WU9 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ p703x4.LNd998w.C2330LNd998w $state;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ Wl27nX2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(p703x4.LNd998w.C2330LNd998w c2330LNd998w, Wl27nX2 wl27nX2, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$state = c2330LNd998w;
            this.this$0 = wl27nX2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(Ref.LongRef longRef, p703x4.LNd998w.C2330LNd998w c2330LNd998w, Wl27nX2 wl27nX2) {
            wl27nX2.oc8Tbfa(System.currentTimeMillis() - longRef.element >= c2330LNd998w.eszJ2B0a());
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Bv3FS bv3FS = new Bv3FS(this.$state, this.this$0, continuation);
            bv3FS.L$0 = obj;
            return bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            final p703x4.LNd998w.C2330LNd998w c2330LNd998w;
            final Wl27nX2 wl27nX2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    c2330LNd998w = this.$state;
                    Wl27nX2 wl27nX3 = this.this$0;
                    Result.Companion companion = Result.INSTANCE;
                    long jAXYSYCVY = c2330LNd998w.aXYSYCVY();
                    this.L$0 = c2330LNd998w;
                    this.L$1 = wl27nX3;
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(jAXYSYCVY, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    wl27nX2 = wl27nX3;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wl27nX2 = (Wl27nX2) this.L$1;
                    c2330LNd998w = (p703x4.LNd998w.C2330LNd998w) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                c2330LNd998w.aXYSYCVY();
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = -1L;
                FragmentActivity activity = wl27nX2.getActivity();
                if (activity != null && !activity.isFinishing()) {
                    String string = wl27nX2.getString(p760z3.VI3TfJlk.pd_set_reminders);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = wl27nX2.getString(p760z3.VI3TfJlk.pd_never_miss_payment);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    new Nc.VI3TfJlk.MY3jR(activity, string, string2, ((com.paytm.android.pd.databinding.W7Cnq5) wl27nX2.dxmdhl6()).cOkM2).eLbhX59K(c2330LNd998w.eszJ2B0a()).qLLw0g(Nc.ECK8f.BOTTOM).dUI84(Nc.AAnYcst.FLOATING).osx7Pl0E(Nc.MY3jR.TRAILING).uTIfLNK0(Boxing.boxInt(p760z3.Lx1jI.ic_reminder_tooltip)).rjljd6i(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.ArqY6z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Wl27nX2.Bv3FS.invokeSuspend$lambda$1$lambda$0(longRef, c2330LNd998w, wl27nX2);
                        }
                    }).eszJ2B0a().bsO5Vo();
                    longRef.element = System.currentTimeMillis();
                    wl27nX2.aDOYv();
                }
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements com.paytm.android.pd.tomobilenew.adapters.Jg4Z0Io9.LNd998w {
        public GU39Hcg() {
        }

        public static final Unit eLbhX59K(Wl27nX2 wl27nX2, boolean z10) {
            wl27nX2.dmQvF(z10);
            return Unit.INSTANCE;
        }

        @Override // com.paytm.android.pd.tomobilenew.adapters.Jg4Z0Io9.LNd998w
        public void eszJ2B0a(p524r4.MY3jR action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (Intrinsics.areEqual(action, p524r4.MY3jR.C2214MY3jR.eszJ2B0a)) {
                Wl27nX2.this.lF33E().ivfTYNl(new G3.XbU7b(Wl27nX2.this.ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_CONTACT_ACCESS_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(Wl27nX2.this.ag50RLn1().getTabIndex()), p524r4.XbU7b.Companion.eszJ2B0a(Wl27nX2.this.zECWbFJ().mtvoSHYx()).getValue(), null, null, null, null, null, null, null, 4064, null));
                Wl27nX2.this.vxViW();
                return;
            }
            if (action instanceof r4.MY3jR.AAnYcst) {
                FragmentActivity activity = Wl27nX2.this.getActivity();
                if (activity == null) {
                    return;
                }
                r4.MY3jR.AAnYcst aAnYcst = (r4.MY3jR.AAnYcst) action;
                Wl27nX2.this.lF33E().ivfTYNl(new G3.XbU7b(Wl27nX2.this.ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_BENEFICIARY_ITEM_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(Wl27nX2.this.ag50RLn1().getTabIndex()), String.valueOf(aAnYcst.eszJ2B0a()), null, null, "Contacts", null, null, null, null, 3936, null));
                ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
                contactDetail.setContactName(aAnYcst.aXYSYCVY().aXYSYCVY());
                contactDetail.setPrimaryPhoneNumber(aAnYcst.aXYSYCVY().eLbhX59K());
                O3.RFQ3AA8 rfq3aa8OXxpXY = Wl27nX2.this.oXxpXY();
                androidx.lifecycle.O5Z56VT6 o5z56vt6EszJ2B0a = androidx.lifecycle.IMpOqqn.eszJ2B0a(activity);
                int mode = com.paytm.android.pd.tomobile.entity.VVpVRy.MOBILE_NUMBER.getMode();
                Boolean boolValueOf = Boolean.valueOf(com.paytm.android.pd.tomobile.W7Cnq5.uTIfLNK0(Wl27nX2.this.oUtADv().oZ7qYn()));
                MPCChatSourceTracker mPCChatSourceTrackerCopy$default = MPCChatSourceTracker.copy$default(Wl27nX2.this.ag50RLn1().getSourceTracker(), Wl27nX2.this.ag50RLn1().getSourceTracker().getName() + "_mt_toMobile", null, MapsKt.plus(Wl27nX2.this.ag50RLn1().getSourceTracker().getAnLabels(), MapsKt.mapOf(TuplesKt.to("event_label5", "contacts"), TuplesKt.to("event_label6", "contacts"))), null, 10, null);
                final Wl27nX2 wl27nX2 = Wl27nX2.this;
                O3.RFQ3AA8.MY3jR.eLbhX59K(rfq3aa8OXxpXY, activity, o5z56vt6EszJ2B0a, mode, contactDetail, false, boolValueOf, mPCChatSourceTrackerCopy$default, false, false, new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.DuA2vx
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Wl27nX2.GU39Hcg.eLbhX59K(wl27nX2, ((Boolean) obj).booleanValue());
                    }
                }, false, 1040, null);
                return;
            }
            if (action instanceof r4.MY3jR.LNd998w) {
                FragmentActivity activity2 = Wl27nX2.this.getActivity();
                if (activity2 == null) {
                    return;
                }
                r4.MY3jR.LNd998w lNd998w = (r4.MY3jR.LNd998w) action;
                String deeplink = lNd998w.aXYSYCVY().getDeeplink();
                Wl27nX2.this.lF33E().ivfTYNl(new G3.XbU7b(Wl27nX2.this.ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_BENEFICIARY_ITEM_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(Wl27nX2.this.ag50RLn1().getTabIndex()), String.valueOf(lNd998w.eszJ2B0a()), lNd998w.aXYSYCVY().getRuleId(), lNd998w.aXYSYCVY().getCustomType(), "Suggested_grid", lNd998w.aXYSYCVY().getExperimentId(), lNd998w.aXYSYCVY().getCombinedRuleIds(), null, null, 3072, null));
                Wl27nX2.this.zECWbFJ().pOWyalWZ(lNd998w.eszJ2B0a(), lNd998w.aXYSYCVY());
                Wl27nX2.this.oXxpXY().osx7Pl0E(activity2, deeplink);
                return;
            }
            if (action instanceof r4.MY3jR.N1vNRFSd) {
                r4.MY3jR.N1vNRFSd n1vNRFSd = (r4.MY3jR.N1vNRFSd) action;
                n1vNRFSd.eszJ2B0a();
                Objects.toString(n1vNRFSd.aXYSYCVY());
                Wl27nX2.this.b4SuACK(new r4.Bv3FS.AAnYcst(n1vNRFSd.aXYSYCVY()), "suggestions_grid");
                return;
            }
            if (action instanceof r4.MY3jR.GU39Hcg) {
                r4.MY3jR.GU39Hcg gU39Hcg = (r4.MY3jR.GU39Hcg) action;
                gU39Hcg.eszJ2B0a();
                Wl27nX2.this.b4SuACK(r4.Bv3FS.MY3jR.C2213MY3jR.eLbhX59K(r4.Bv3FS.MY3jR.Companion, gU39Hcg.aXYSYCVY(), null, 2, null), "recents_list_to_mobile");
                return;
            }
            if (action instanceof r4.MY3jR.W7Cnq5) {
                FragmentActivity activity3 = Wl27nX2.this.getActivity();
                if (activity3 == null) {
                    return;
                }
                r4.MY3jR.W7Cnq5 w7Cnq5 = (r4.MY3jR.W7Cnq5) action;
                Wl27nX2.this.lF33E().ivfTYNl(new G3.XbU7b(Wl27nX2.this.ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_BENEFICIARY_ITEM_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(Wl27nX2.this.ag50RLn1().getTabIndex()), String.valueOf(w7Cnq5.eszJ2B0a()), null, w7Cnq5.aXYSYCVY().zDWsfFRp(), QrScanSessionLogger.ACTION_RECENTS, null, null, null, null, 3872, null));
                boolean zRJCQt16 = com.paytm.android.pd.tomobile.W7Cnq5.rJCQt16(Wl27nX2.this.oUtADv().oZ7qYn());
                Wl27nX2.this.oUtADv().oZ7qYn().length();
                O3.RFQ3AA8.MY3jR.eszJ2B0a(Wl27nX2.this.oXxpXY(), activity3, CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, w7Cnq5.aXYSYCVY().eLbhX59K(), null, MPCChatSourceTracker.copy$default(Wl27nX2.this.ag50RLn1().getSourceTracker(), Wl27nX2.this.ag50RLn1().getSourceTracker().getName() + "_mt_toMobile", null, MapsKt.plus(Wl27nX2.this.ag50RLn1().getSourceTracker().getAnLabels(), MapsKt.mapOf(TuplesKt.to("event_label5", QrScanSessionLogger.ACTION_RECENTS), TuplesKt.to("event_label6", p497q7.SFMiYa.PREF_RECENTS))), null, 10, null), false, zRJCQt16, false, 128, null);
                return;
            }
            if (Intrinsics.areEqual(action, r4.MY3jR.JQAVH.eszJ2B0a)) {
                ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).pz7TsV.setText(p760z3.VI3TfJlk.pd_contacts);
                Wl27nX2.this.attachedRecentFragFor = p524r4.VI3TfJlk.SOURCE_VIEW_ALL_CONTACTS;
                Wl27nX2.this.pjQhqb(false);
                Wl27nX2 wl27nX3 = Wl27nX2.this;
                r4.VI3TfJlk.AAnYcst aAnYcst2 = r4.VI3TfJlk.AAnYcst.ONLY_CONTACTS;
                wl27nX3.jMuFaJ(aAnYcst2, true, p524r4.VI3TfJlk.LIST_PURPOSE_SEE_ALL_CONTACT, p524r4.VI3TfJlk.SOURCE_VIEW_ALL_CONTACTS);
                Wl27nX2.this.uQYm2Wum(aAnYcst2, p524r4.VI3TfJlk.SOURCE_VIEW_ALL_CONTACTS);
                ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).vo5p9AUA.setExpanded(true, false);
                return;
            }
            if (Intrinsics.areEqual(action, r4.MY3jR.Lx1jI.eszJ2B0a)) {
                ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).pz7TsV.setText(p760z3.VI3TfJlk.pd_recents);
                Wl27nX2.this.attachedRecentFragFor = p524r4.VI3TfJlk.SOURCE_VIEW_ALL_RECENTS;
                Wl27nX2.this.pjQhqb(true);
                Wl27nX2 wl27nX4 = Wl27nX2.this;
                r4.VI3TfJlk.AAnYcst aAnYcst3 = r4.VI3TfJlk.AAnYcst.ONLY_RECENTS;
                wl27nX4.jMuFaJ(aAnYcst3, true, p524r4.VI3TfJlk.LIST_PURPOSE_SEE_ALL_RECENT, p524r4.VI3TfJlk.SOURCE_VIEW_ALL_RECENTS);
                Wl27nX2.this.uQYm2Wum(aAnYcst3, p524r4.VI3TfJlk.SOURCE_VIEW_ALL_RECENTS);
                ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).vo5p9AUA.setExpanded(true, false);
                return;
            }
            if (Intrinsics.areEqual(action, r4.MY3jR.HicDZW.eszJ2B0a)) {
                ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).pz7TsV.setText(p760z3.VI3TfJlk.pd_recents);
                Wl27nX2.this.attachedRecentFragFor = p524r4.VI3TfJlk.SOURCE_RECENTS_HEADER_SEARCH;
                Wl27nX2.this.pjQhqb(true);
                Wl27nX2 wl27nX5 = Wl27nX2.this;
                r4.VI3TfJlk.AAnYcst aAnYcst4 = r4.VI3TfJlk.AAnYcst.ONLY_RECENTS;
                wl27nX5.jMuFaJ(aAnYcst4, true, p524r4.VI3TfJlk.LIST_PURPOSE_SEE_ALL_RECENT, p524r4.VI3TfJlk.SOURCE_RECENTS_HEADER_SEARCH);
                Wl27nX2.this.uQYm2Wum(aAnYcst4, p524r4.VI3TfJlk.SOURCE_RECENTS_HEADER_SEARCH);
                ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).vo5p9AUA.setExpanded(false, false);
                Wl27nX2.this.lgDOB(Wl27nX2.this.k3ZBqHt3() + 1);
                return;
            }
            if (!Intrinsics.areEqual(action, r4.MY3jR.RFQ3AA8.eszJ2B0a)) {
                if (!Intrinsics.areEqual(action, r4.MY3jR.XbU7b.eszJ2B0a)) {
                    throw new NoWhenBranchMatchedException();
                }
                Context context = Wl27nX2.this.getContext();
                if (context != null) {
                    Wl27nX2.this.oXxpXY().m7KrVcu(context);
                    return;
                }
                return;
            }
            ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).pz7TsV.setText(p760z3.VI3TfJlk.pd_contacts);
            Wl27nX2.this.attachedRecentFragFor = p524r4.VI3TfJlk.SOURCE_CONTACTS_HEADER_SEARCH;
            Wl27nX2.this.pjQhqb(false);
            Wl27nX2 wl27nX6 = Wl27nX2.this;
            r4.VI3TfJlk.AAnYcst aAnYcst5 = r4.VI3TfJlk.AAnYcst.ONLY_CONTACTS;
            wl27nX6.jMuFaJ(aAnYcst5, true, p524r4.VI3TfJlk.LIST_PURPOSE_SEE_ALL_CONTACT, p524r4.VI3TfJlk.SOURCE_CONTACTS_HEADER_SEARCH);
            Wl27nX2.this.uQYm2Wum(aAnYcst5, p524r4.VI3TfJlk.SOURCE_CONTACTS_HEADER_SEARCH);
            ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).vo5p9AUA.setExpanded(false, false);
            Wl27nX2.this.lgDOB(Wl27nX2.this.k3ZBqHt3() + 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = Wl27nX2.this.new HicDZW(continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Wl27nX2.this.h0P4LE((String) this.L$0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends AnimatorListenerAdapter {
        public final /* synthetic */ p703x4.LNd998w aXYSYCVY;

        public JQAVH(p703x4.LNd998w lNd998w) {
            this.aXYSYCVY = lNd998w;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).cOkM2.removeAnimatorListener(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator p10) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(p10, "p0");
            Wl27nX2 wl27nX2 = Wl27nX2.this;
            p703x4.LNd998w lNd998w = this.aXYSYCVY;
            try {
                Result.Companion companion = Result.INSTANCE;
                wl27nX2.zYSqZs0r((p703x4.LNd998w.C2330LNd998w) lNd998w);
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).cOkM2.removeAnimatorListener(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ Wl27nX2 njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.Wl27nX2$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1123MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[p524r4.Lx1jI.values().length];
                    try {
                        iArr[p524r4.Lx1jI.ALPHABET.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[p524r4.Lx1jI.NUMERIC.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            public MY3jR(Wl27nX2 wl27nX2) {
                this.njNibPNp = wl27nX2;
            }

            public static final Unit q1ORKN(Wl27nX2 wl27nX2) {
                wl27nX2.yCg4C59z();
                wl27nX2.searchFieldTextChangeListener.eLbhX59K("");
                return Unit.INSTANCE;
            }

            public static final Unit qLLw0g(Wl27nX2 wl27nX2) {
                FragmentActivity activity = wl27nX2.getActivity();
                if (activity != null) {
                    wl27nX2.lF33E().ivfTYNl(new G3.XbU7b(wl27nX2.ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_CONTACT_ICON_CLICKED.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(wl27nX2.ag50RLn1().getTabIndex()), null, null, null, null, null, null, p524r4.VI3TfJlk.SOURCE_CONTACT_ICON_CLICKED, null, 3056, null));
                    wl27nX2.oXxpXY().osx7Pl0E(activity, p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().z3luKc());
                }
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(Wl27nX2 wl27nX2, androidx.compose.ui.text.input.CWlPQz9u newTextValue) {
                Intrinsics.checkNotNullParameter(newTextValue, "newTextValue");
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uIvfTYNl = C3.RFQ3AA8.ivfTYNl(wl27nX2.oUtADv(), newTextValue);
                wl27nX2.eHqOrL0f(cWlPQz9uIvfTYNl);
                wl27nX2.searchFieldTextChangeListener.eLbhX59K(cWlPQz9uIvfTYNl.oZ7qYn());
                return Unit.INSTANCE;
            }

            public static final Unit uTIfLNK0(Wl27nX2 wl27nX2, String vpaHandle) {
                Intrinsics.checkNotNullParameter(vpaHandle, "vpaHandle");
                wl27nX2.lF33E().ivfTYNl(new G3.XbU7b(wl27nX2.ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_VPA_HANDLE_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(wl27nX2.ag50RLn1().getTabIndex()), vpaHandle, null, null, null, null, null, null, null, 4064, null));
                return Unit.INSTANCE;
            }

            public static final Unit uYRSwDm(Wl27nX2 wl27nX2, p524r4.Lx1jI type) {
                String str;
                Intrinsics.checkNotNullParameter(type, "type");
                int i10 = C1123MY3jR.eszJ2B0a[type.ordinal()];
                if (i10 == 1) {
                    str = "Alphabet_to_Numeric";
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "Numeric_to_Alphabet";
                }
                String str2 = str;
                wl27nX2.lF33E().ivfTYNl(new G3.XbU7b(wl27nX2.ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_MOBILE_KEYBOARD_SWITCH.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(wl27nX2.ag50RLn1().getTabIndex()), str2, null, null, null, null, null, wl27nX2.attachedRecentFragFor, null, 3040, null));
                return Unit.INSTANCE;
            }

            public static final Unit yxejkub(Wl27nX2 wl27nX2) {
                ((com.paytm.android.pd.databinding.W7Cnq5) wl27nX2.dxmdhl6()).vo5p9AUA.setExpanded(false, true);
                Wl27nX2.odQfI1(wl27nX2, null, 1, null);
                return Unit.INSTANCE;
            }

            public static final Unit zPJpxWz(Wl27nX2 wl27nX2) {
                String source = wl27nX2.attachedRecentFragFor;
                if (source == null) {
                    source = wl27nX2.ag50RLn1().getSource();
                }
                wl27nX2.uwVTjyq(source);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                oZ7qYn((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void oZ7qYn(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1713223332, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewToMobile.afterViewCreation.<anonymous>.<anonymous> (FPDNewToMobile.kt:459)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uOUtADv = this.njNibPNp.oUtADv();
                p524r4.JQAVH keyboardState = this.njNibPNp.ag50RLn1().getKeyboardState();
                p524r4.Lx1jI keyboardType = this.njNibPNp.ag50RLn1().getKeyboardType();
                boolean zAXYSYCVY = this.njNibPNp.oXxpXY().aXYSYCVY("tmSearchBarClearCta");
                boolean z10 = this.njNibPNp.bdisc7a() && this.njNibPNp.qxaeMne0();
                int iK3ZBqHt3 = this.njNibPNp.k3ZBqHt3();
                sFMiYa.rJCQt16(1442248421);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final Wl27nX2 wl27nX2 = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.Sk4GIh
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wl27nX2.LNd998w.MY3jR.rjljd6i(wl27nX2, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function1 function1 = (Function1) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1442258350);
                boolean zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                final Wl27nX2 wl27nX3 = this.njNibPNp;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.UhFXwfhx
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Wl27nX2.LNd998w.MY3jR.q1ORKN(wl27nX3);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function0 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1442264399);
                boolean zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                final Wl27nX2 wl27nX4 = this.njNibPNp;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.OTtpwH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wl27nX2.LNd998w.MY3jR.uTIfLNK0(wl27nX4, (String) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function1 function2 = (Function1) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1442283568);
                boolean zANB31q4 = sFMiYa.aNB31q(this.njNibPNp);
                final Wl27nX2 wl27nX5 = this.njNibPNp;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.QeEV5ji
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wl27nX2.LNd998w.MY3jR.uYRSwDm(wl27nX5, (p524r4.Lx1jI) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                Function1 function3 = (Function1) objSgXstV4;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1442310906);
                boolean zANB31q5 = sFMiYa.aNB31q(this.njNibPNp);
                final Wl27nX2 wl27nX6 = this.njNibPNp;
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.S104V
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Wl27nX2.LNd998w.MY3jR.yxejkub(wl27nX6);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV5);
                }
                Function0 function4 = (Function0) objSgXstV5;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1442317401);
                boolean zANB31q6 = sFMiYa.aNB31q(this.njNibPNp);
                final Wl27nX2 wl27nX7 = this.njNibPNp;
                Object objSgXstV6 = sFMiYa.sgXstV();
                if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.Xad7syi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Wl27nX2.LNd998w.MY3jR.zPJpxWz(wl27nX7);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV6);
                }
                Function0 function5 = (Function0) objSgXstV6;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1442359661);
                boolean zANB31q7 = sFMiYa.aNB31q(this.njNibPNp);
                final Wl27nX2 wl27nX8 = this.njNibPNp;
                Object objSgXstV7 = sFMiYa.sgXstV();
                if (zANB31q7 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.MHwrO
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Wl27nX2.LNd998w.MY3jR.qLLw0g(wl27nX8);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV7);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.pd.tomobilenew.compose.ui.VaiTyLF.jAM6dcNA(mY3jR, zAXYSYCVY, cWlPQz9uOUtADv, keyboardState, keyboardType, null, function1, function0, function2, function3, function4, function5, z10, (Function0) objSgXstV7, iK3ZBqHt3, sFMiYa, 6, 0, 32);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public LNd998w() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1765514089, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewToMobile.afterViewCreation.<anonymous> (FPDNewToMobile.kt:458)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            com.paytm.android.pd.common.compose.ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1713223332, true, new MY3jR(Wl27nX2.this), sFMiYa, 54), sFMiYa, 48, 0);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $act;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(FragmentActivity fragmentActivity, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$act = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Wl27nX2.this.new Lx1jI(this.$act, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPDNewToMobile vPDNewToMobile;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDNewToMobile vPDNewToMobileZECWbFJ = Wl27nX2.this.zECWbFJ();
                com.paytm.android.pd.common.manager.utility.MY3jR mY3jRN84TFkA9 = p760z3.RFQ3AA8.eszJ2B0a().n84TFkA9();
                FragmentActivity fragmentActivity = this.$act;
                this.L$0 = vPDNewToMobileZECWbFJ;
                this.label = 1;
                Object objIvfTYNl = mY3jRN84TFkA9.ivfTYNl(fragmentActivity, this);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vPDNewToMobile = vPDNewToMobileZECWbFJ;
                obj = objIvfTYNl;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vPDNewToMobile = (VPDNewToMobile) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            vPDNewToMobile.nMgzJAb(Intrinsics.areEqual(obj, Boxing.boxBoolean(true)));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.Wl27nX2$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Pair aXYSYCVY(TmHeaderCtaConfig config) {
            String settingsDeeplink;
            String helpDeeplink;
            Intrinsics.checkNotNullParameter(config, "config");
            Boolean helpEnabled = config.getHelpEnabled();
            Boolean bool = Boolean.TRUE;
            boolean z10 = false;
            Boolean boolValueOf = Boolean.valueOf((!Intrinsics.areEqual(helpEnabled, bool) || (helpDeeplink = config.getHelpDeeplink()) == null || StringsKt.isBlank(helpDeeplink)) ? false : true);
            if (Intrinsics.areEqual(config.getSettingsEnabled(), bool) && (settingsDeeplink = config.getSettingsDeeplink()) != null && !StringsKt.isBlank(settingsDeeplink)) {
                z10 = true;
            }
            return new Pair(boolValueOf, Boolean.valueOf(z10));
        }

        public final boolean eLbhX59K(String str, boolean z10) {
            return (!z10 || str == null || StringsKt.isBlank(str) || Intrinsics.areEqual(str, "-1")) ? false : true;
        }

        public final Wl27nX2 eszJ2B0a(AAnYcst config) {
            Intrinsics.checkNotNullParameter(config, "config");
            com.paytm.android.pd.tomobile.GU39Hcg gU39Hcg = com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a;
            gU39Hcg.mTWLV();
            gU39Hcg.q1ORKN();
            Wl27nX2 wl27nX2 = new Wl27nX2();
            Bundle bundle = new Bundle();
            bundle.putSerializable("config", config);
            wl27nX2.setArguments(bundle);
            return wl27nX2;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RecyclerView.AXWzg4r {
        public N1vNRFSd() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (i11 > 30 || i11 < -30) {
                com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
                RecyclerView rvList = ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).sRtu3PUY;
                Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
                hicDZW.q1ORKN(rvList);
                ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).getRoot().clearFocus();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[r4.VI3TfJlk.AAnYcst.values().length];
            try {
                iArr[r4.VI3TfJlk.AAnYcst.ONLY_RECENTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r4.VI3TfJlk.AAnYcst.ONLY_CONTACTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(Function0 function0, Fragment fragment) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SFDataObserver {
        public W7Cnq5() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            super.onSanitizationSuccess(requestType, data);
            com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.qLLw0g(new HashMap());
            Wl27nX2.this.zECWbFJ().kD6QDVn(data);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends RecyclerView.LksRT6 {
        public XbU7b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e10) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e10, "e");
            if (e10.getActionMasked() != 0) {
                return false;
            }
            com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
            RecyclerView rvList = ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
            hicDZW.q1ORKN(rvList);
            ((com.paytm.android.pd.databinding.W7Cnq5) Wl27nX2.this.dxmdhl6()).getRoot().clearFocus();
            return false;
        }
    }

    public Wl27nX2() {
        Function0 function0 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.FOuNY
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Wl27nX2.ilErYR(this.njNibPNp);
            }
        };
        this.viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPDNewToMobile.class), new EzDLb(this), new I8loLBkM(this, function0), null, 8, null);
        this.config = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.C7hy1o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Wl27nX2.bglEEIR(this.njNibPNp);
            }
        });
        this.searchFieldText = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u("", 0L, (androidx.compose.ui.text.Kuh1mAB7) null, 6, (DefaultConstructorMarker) null), null, 2, null);
        this.searchBarFocusTrigger = AWBQ0Hz.ivfTYNl(0, null, 2, null);
        this.showSearchBarContactIcon = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
        this.isContactIconGtmEnabled = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.MNBnd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(Wl27nX2.fHcjTPEy(this.njNibPNp));
            }
        });
        this.searchFieldTextChangeListener = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(oUtADv().oZ7qYn());
        this.newToMobileAdapter = new com.paytm.android.pd.tomobilenew.adapters.Jg4Z0Io9(new GU39Hcg());
        this.firstItemObserver = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.XaeRKn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Wl27nX2.ydWkWRd(this.njNibPNp);
            }
        });
    }

    public static final void aNX6Tlo(Wl27nX2 wl27nX2, String str, View view) {
        Context context = wl27nX2.getContext();
        if (context == null) {
            return;
        }
        wl27nX2.oXxpXY().osx7Pl0E(context, str);
        wl27nX2.mCGnzV2j(G3.LNd998w.TO_MOBILE_REVAMP_TOP_RIGHT_CTA_CLICK, p497q7.SFMiYa.EVENT_HELP);
    }

    public static final AAnYcst bglEEIR(Wl27nX2 wl27nX2) {
        Bundle arguments = wl27nX2.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("config") : null;
        AAnYcst aAnYcst = serializable instanceof AAnYcst ? (AAnYcst) serializable : null;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        throw new IllegalArgumentException("Startup data is required");
    }

    public static final void cAStK(Wl27nX2 wl27nX2, p703x4.LNd998w lNd998w) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            wl27nX2.zYSqZs0r((p703x4.LNd998w.C2330LNd998w) lNd998w);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    public static final boolean eQ6LSz5a(Wl27nX2 wl27nX2, boolean z10) {
        wl27nX2.zECWbFJ().roOlr(z10);
        return true;
    }

    public static final boolean fHcjTPEy(Wl27nX2 wl27nX2) {
        return wl27nX2.oXxpXY().rrOpSI("tmContactIcon", true);
    }

    public static final void gVPJ4(Wl27nX2 wl27nX2, View view) {
        FragmentActivity activity = wl27nX2.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static /* synthetic */ void i73tA(Wl27nX2 wl27nX2, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = G3.N1vNRFSd.TO_MOBILE_V4.getScreenName();
        }
        wl27nX2.rqdlQdup(str, z10);
    }

    public static final R3.LNd998w ilErYR(Wl27nX2 wl27nX2) {
        return new VPDNewToMobile.N1vNRFSd(wl27nX2.hjl7J().getContactFlow(), wl27nX2.ag50RLn1());
    }

    public static /* synthetic */ void lJbmTkk(Wl27nX2 wl27nX2, r4.VI3TfJlk.AAnYcst aAnYcst, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = "";
        }
        wl27nX2.jMuFaJ(aAnYcst, z10, str, str2);
    }

    public static /* synthetic */ void odQfI1(Wl27nX2 wl27nX2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wl27nX2.attachedRecentFragFor;
        }
        wl27nX2.uwVTjyq(str);
    }

    public static final void ofGNXQ6U(Wl27nX2 wl27nX2, View view) {
        Context context = wl27nX2.getContext();
        if (context == null) {
            return;
        }
        APDReminders.INSTANCE.eszJ2B0a(context, new p524r4.O5Z56VT6(wl27nX2.ag50RLn1().getSource(), null, 2, null));
        wl27nX2.gQPRgpV();
    }

    public static final void qYChtxHu(Wl27nX2 wl27nX2, String str, View view) {
        Context context = wl27nX2.getContext();
        if (context == null) {
            return;
        }
        wl27nX2.oXxpXY().osx7Pl0E(context, str);
        wl27nX2.mCGnzV2j(G3.LNd998w.TO_MOBILE_REVAMP_TOP_RIGHT_CTA_CLICK, "Setting");
    }

    private final void qi41xwp(PopupWindow popupWindow) {
        View rootView = popupWindow.getContentView().getRootView();
        Object systemService = popupWindow.getContentView().getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        layoutParams2.flags |= 2;
        layoutParams2.dimAmount = popupWindow.isShowing() ? 0.8f : 0.0f;
        windowManager.updateViewLayout(rootView, layoutParams2);
    }

    public static final long rTaR0(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return StringsKt.isBlank(it2) ? 0L : 300L;
    }

    public static final Unit tfU2Um2C(Wl27nX2 wl27nX2) {
        wl27nX2.mr1fTNK(p524r4.N1vNRFSd.ALLOW);
        wl27nX2.hjl7J().pRC4y();
        wl27nX2.zECWbFJ().e6rmnLZn();
        return Unit.INSTANCE;
    }

    public static final void uIJsixdt(Wl27nX2 wl27nX2, PopupWindow popupWindow, View view) {
        wl27nX2.hYBrF(popupWindow);
    }

    public static final void veWbWp(Wl27nX2 wl27nX2) {
        ImageView backButton = ((com.paytm.android.pd.databinding.W7Cnq5) wl27nX2.dxmdhl6()).gmzPK;
        Intrinsics.checkNotNullExpressionValue(backButton, "backButton");
        TextView expandedTitle = ((com.paytm.android.pd.databinding.W7Cnq5) wl27nX2.dxmdhl6()).pz7TsV;
        Intrinsics.checkNotNullExpressionValue(expandedTitle, "expandedTitle");
        TextView expandedSubtitle = ((com.paytm.android.pd.databinding.W7Cnq5) wl27nX2.dxmdhl6()).fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(expandedSubtitle, "expandedSubtitle");
        ((com.paytm.android.pd.databinding.W7Cnq5) wl27nX2.dxmdhl6()).vo5p9AUA.zDWsfFRp(new p494q4.MY3jR(backButton, expandedTitle, expandedSubtitle, ((com.paytm.android.pd.databinding.W7Cnq5) wl27nX2.dxmdhl6()).cOkM2, ((com.paytm.android.pd.databinding.W7Cnq5) wl27nX2.dxmdhl6()).i2VlO, ((com.paytm.android.pd.databinding.W7Cnq5) wl27nX2.dxmdhl6()).vskcqLTQ));
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 xDJjduz(Wl27nX2 wl27nX2) {
        return wl27nX2.xpUQKT();
    }

    public static final Unit xpah1X(Wl27nX2 wl27nX2) {
        wl27nX2.mr1fTNK(p524r4.N1vNRFSd.DENY);
        wl27nX2.zECWbFJ().nMgzJAb(false);
        return Unit.INSTANCE;
    }

    public static final com.paytm.android.pd.tomobilenew.adapters.NUIvmoc ydWkWRd(Wl27nX2 wl27nX2) {
        return new com.paytm.android.pd.tomobilenew.adapters.NUIvmoc(wl27nX2.newToMobileAdapter);
    }

    public static final androidx.core.view.HTDmd yhHcx(View view, androidx.core.view.HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        view.setPadding(view.getPaddingLeft(), insets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.aXYSYCVY() | androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn()).aXYSYCVY, view.getPaddingRight(), view.getPaddingBottom());
        return insets;
    }

    public static final boolean zDOLcbc(Wl27nX2 wl27nX2, PopupWindow popupWindow, View view, MotionEvent motionEvent) {
        wl27nX2.hYBrF(popupWindow);
        return true;
    }

    public final void aDOYv() {
        lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_REMINDER_TOOLTIP_SHOWN.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), null, null, null, ag50RLn1().getSource(), null, null, ag50RLn1().getSource(), null, null, 3512, null));
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.SiyNFU
    /* JADX INFO: renamed from: aI4k8, reason: merged with bridge method [inline-methods] */
    public com.paytm.android.pd.databinding.W7Cnq5 oBgel() {
        com.paytm.android.pd.databinding.W7Cnq5 w7Cnq5ELbhX59K = com.paytm.android.pd.databinding.W7Cnq5.eLbhX59K(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(w7Cnq5ELbhX59K, "inflate(...)");
        return w7Cnq5ELbhX59K;
    }

    public final AAnYcst ag50RLn1() {
        return (AAnYcst) this.config.getValue();
    }

    public final void b4SuACK(p524r4.Bv3FS entry, String longPressSource) {
        com.paytm.android.pd.tomobilenew.fragments.GU39Hcg.zDWsfFRp(this, entry, ag50RLn1().getPulseCategory(), longPressSource, G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), null, 16, null);
    }

    public final boolean bdisc7a() {
        return ((Boolean) this.isContactIconGtmEnabled.getValue()).booleanValue();
    }

    public final void dNJwzjp3() {
        ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).pz7TsV.post(new Runnable() { // from class: com.paytm.android.pd.tomobilenew.fragments.F2eIDhA8
            @Override // java.lang.Runnable
            public final void run() {
                Wl27nX2.veWbWp(this.njNibPNp);
            }
        });
    }

    public final void dmQvF(boolean show) {
        View view = getView();
        View rootView = view != null ? view.getRootView() : null;
        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        if (viewGroup == null) {
            return;
        }
        if (show) {
            this.isLaunchFlowLoaderShowing = true;
            View viewGqSXcI = gqSXcI();
            if (viewGqSXcI != null) {
                viewGroup.addView(viewGqSXcI);
                return;
            }
            return;
        }
        this.isLaunchFlowLoaderShowing = false;
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewWithTag("tag-loader");
        if (viewGroup2 != null) {
            viewGroup.removeView(viewGroup2);
        }
    }

    public final void eHqOrL0f(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
        this.searchFieldText.setValue(cWlPQz9u);
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.SiyNFU
    /* JADX INFO: renamed from: f5ULtAb, reason: merged with bridge method [inline-methods] */
    public void ncaY0ovd(final p703x4.LNd998w state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Objects.toString(state);
        if (state instanceof x4.LNd998w.RFQ3AA8) {
            rDW7xvU(((x4.LNd998w.RFQ3AA8) state).eszJ2B0a());
            return;
        }
        if (!(state instanceof p703x4.LNd998w.C2330LNd998w)) {
            if (state instanceof x4.LNd998w.AAnYcst) {
                rqdlQdup(G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), zECWbFJ().mtvoSHYx());
                return;
            } else if (state instanceof x4.LNd998w.N1vNRFSd) {
                vxfwH(((x4.LNd998w.N1vNRFSd) state).eszJ2B0a());
                return;
            } else {
                if (!(state instanceof x4.LNd998w.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                t9z87atr();
                return;
            }
        }
        p703x4.LNd998w.C2330LNd998w c2330LNd998w = (p703x4.LNd998w.C2330LNd998w) state;
        if (c2330LNd998w.zDWsfFRp()) {
            LottieAnimationView reminderBtn = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).cOkM2;
            Intrinsics.checkNotNullExpressionValue(reminderBtn, "reminderBtn");
            reminderBtn.setVisibility(0);
            ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).cOkM2.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.B7jyquGm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Wl27nX2.ofGNXQ6U(this.njNibPNp, view);
                }
            });
            ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).cOkM2.setAnimation(p760z3.U080F.reminder_button);
            if (c2330LNd998w.eLbhX59K()) {
                ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).cOkM2.playAnimation();
                ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).cOkM2.addAnimatorListener(new JQAVH(state));
            } else {
                ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).cOkM2.setProgress(1.0f);
                ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).cOkM2.post(new Runnable() { // from class: com.paytm.android.pd.tomobilenew.fragments.IGWlX
                    @Override // java.lang.Runnable
                    public final void run() {
                        Wl27nX2.cAStK(this.njNibPNp, state);
                    }
                });
            }
        }
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.SiyNFU
    /* JADX INFO: renamed from: fXhhr6w, reason: merged with bridge method [inline-methods] */
    public void tGEOvI2(com.paytm.android.pd.databinding.W7Cnq5 binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        androidx.core.view.B7egvu.oG3PNj(binding.vo5p9AUA, new androidx.core.view.RNKsLmd() { // from class: com.paytm.android.pd.tomobilenew.fragments.CadWAic
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return Wl27nX2.yhHcx(view, hTDmd);
            }
        });
        binding.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.MkXy0K3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Wl27nX2.gVPJ4(this.njNibPNp, view);
            }
        });
        binding.pz7TsV.setText(ag50RLn1().getTitleRes());
        binding.fdmP9GD.setText(ag50RLn1().getSubtitleRes());
        binding.fdmP9GD.setVisibility(0);
        String subtitleImage = ag50RLn1().getSubtitleImage();
        this.showSubtitleLogo = INSTANCE.eLbhX59K(subtitleImage, oXxpXY().aXYSYCVY("mt_tm_subtitle_logo"));
        if (this.showSubtitleLogo) {
            ImageView expandedSubtitleLogo = binding.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(expandedSubtitleLogo, "expandedSubtitleLogo");
            com.paytm.android.pd.tomobile.W7Cnq5.oyaOvpOs(expandedSubtitleLogo, subtitleImage);
        } else {
            ImageView expandedSubtitleLogo2 = binding.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(expandedSubtitleLogo2, "expandedSubtitleLogo");
            expandedSubtitleLogo2.setVisibility(8);
        }
        zYX19F2d(binding);
        binding.sRtu3PUY.setAdapter(this.newToMobileAdapter);
        s6YWl().aXYSYCVY();
        ImageView poweredByUpiLogo = binding.xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(poweredByUpiLogo, "poweredByUpiLogo");
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        p373m4.RFQ3AA8.eszJ2B0a(poweredByUpiLogo, boolAkPTh9t.booleanValue());
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.LNd998w.AAnYcst
    public void fhuc3(MPCChatChannel chatChannel) {
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        zECWbFJ().rjEcYLh(chatChannel);
    }

    public final void gQPRgpV() {
        lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_REMINDER_TOP_BUTTON_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), null, null, null, ag50RLn1().getSource(), null, null, null, null, null, 4024, null));
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new W7Cnq5();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        RecyclerView rvList = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
        return rvList;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public String getSFUrl() {
        return ag50RLn1().getSfUrl();
    }

    public final View gqSXcI() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) Utils.dp2px(100.0f), (int) Utils.dp2px(60.0f));
        layoutParams.gravity = 17;
        lottieAnimationView.setLayoutParams(layoutParams);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.setAnimation("paytm_loader_brand.lottie");
        lottieAnimationView.playAnimation();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setTag("tag-loader");
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(lottieAnimationView);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.EfnyevO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Wl27nX2.pI1P8L2(view);
            }
        });
        frameLayout.setBackgroundColor(Color.parseColor("#99FFFFFF"));
        return frameLayout;
    }

    public final void h0P4LE(String newQuery) {
        Wl27nX2 wl27nX2;
        kotlinx.coroutines.flow.ItX6BnZf searchQueryFlow;
        Object value;
        if (StringsKt.isBlank(newQuery)) {
            wl27nX2 = this;
        } else {
            RecyclerView rvList = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
            if (rvList.getVisibility() == 0) {
                this.attachedRecentFragFor = "search";
            }
            wl27nX2 = this;
            lJbmTkk(wl27nX2, r4.VI3TfJlk.AAnYcst.ONLY_RECENTS, false, "search", null, 8, null);
        }
        VPDNewRecents vPDNewRecents = wl27nX2.recentsViewModel;
        if (vPDNewRecents == null || (searchQueryFlow = vPDNewRecents.getSearchQueryFlow()) == null) {
            return;
        }
        do {
            value = searchQueryFlow.getValue();
        } while (!searchQueryFlow.compareAndSet(value, StringsKt.trim((CharSequence) newQuery).toString()));
    }

    public final void hYBrF(PopupWindow popupWindow) {
        popupWindow.dismiss();
    }

    public final VPDContactStore hjl7J() {
        return (VPDContactStore) this.vmContactStore.getValue();
    }

    public final boolean hmKWj3() {
        RecyclerView rvList = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
        if (rvList.getVisibility() == 0) {
            return false;
        }
        com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
        CoordinatorLayout coordinatorLayoutAXYSYCVY = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutAXYSYCVY, "getRoot(...)");
        hicDZW.q1ORKN(coordinatorLayoutAXYSYCVY);
        ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).getRoot().clearFocus();
        ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).pz7TsV.setText(ag50RLn1().getTitleRes());
        TextView expandedSubtitle = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(expandedSubtitle, "expandedSubtitle");
        ViewGroup.LayoutParams layoutParams = expandedSubtitle.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = -2;
        expandedSubtitle.setLayoutParams(layoutParams);
        ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).fdmP9GD.setVisibility(0);
        ImageView expandedSubtitleLogo = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(expandedSubtitleLogo, "expandedSubtitleLogo");
        expandedSubtitleLogo.setVisibility(this.showSubtitleLogo ? 0 : 8);
        pjQhqb(true);
        LinearLayout mtCtaContainer = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).i2VlO;
        Intrinsics.checkNotNullExpressionValue(mtCtaContainer, "mtCtaContainer");
        mtCtaContainer.setVisibility(this.showHeaderCtas ? 0 : 8);
        RecyclerView rvList2 = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(rvList2, "rvList");
        rvList2.setVisibility(0);
        FrameLayout frameLayoutContainer = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).dNE3s;
        Intrinsics.checkNotNullExpressionValue(frameLayoutContainer, "frameLayoutContainer");
        frameLayoutContainer.setVisibility(0);
        ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).vo5p9AUA.setExpanded(true, false);
        int iCNOKsX = getChildFragmentManager().cNOKsX();
        for (int i10 = 0; i10 < iCNOKsX; i10++) {
            getChildFragmentManager().fJF5ikJ();
        }
        this.attachedRecentFragFor = null;
        return true;
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.SiyNFU
    public void inject() {
        p760z3.RFQ3AA8.eszJ2B0a().bsO5Vo(this);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCurvyV3DesignEnabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isDarkModeSupported() {
        return true;
    }

    public final void jMuFaJ(r4.VI3TfJlk.AAnYcst listingType, boolean animate, String listPurpose, String entrySource) {
        RecyclerView rvList = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
        if (rvList.getVisibility() == 0) {
            RecyclerView rvList2 = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(rvList2, "rvList");
            rvList2.setVisibility(8);
            ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).fdmP9GD.setVisibility(4);
            ImageView expandedSubtitleLogo = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(expandedSubtitleLogo, "expandedSubtitleLogo");
            expandedSubtitleLogo.setVisibility(8);
            TextView expandedSubtitle = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(expandedSubtitle, "expandedSubtitle");
            ViewGroup.LayoutParams layoutParams = expandedSubtitle.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = getResources().getDimensionPixelSize(p760z3.JQAVH.dimen_18dp);
            expandedSubtitle.setLayoutParams(layoutParams);
            LinearLayout mtCtaContainer = ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).i2VlO;
            Intrinsics.checkNotNullExpressionValue(mtCtaContainer, "mtCtaContainer");
            mtCtaContainer.setVisibility(8);
            com.paytm.android.pd.tomobilenew.viewmodels.XbU7b xbU7b = com.paytm.android.pd.tomobilenew.viewmodels.XbU7b.njNibPNp;
            xbU7b.eszJ2B0a();
            this.recentsViewModel = (VPDNewRecents) androidx.lifecycle.KpPYc30.AAnYcst.eLbhX59K(androidx.lifecycle.KpPYc30.aXYSYCVY, xbU7b.getViewModelStore(), wPmIc().aXYSYCVY(new VPDNewRecents.AAnYcst(hjl7J().getContactFlow())), null, 4, null).zDWsfFRp(Reflection.getOrCreateKotlinClass(VPDNewRecents.class));
            UvR31Td uvR31TdEszJ2B0a = UvR31Td.INSTANCE.eszJ2B0a(new p524r4.VI3TfJlk(xbU7b.aXYSYCVY(), ag50RLn1().getPulseCategory(), ag50RLn1().getTabIndex(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), listingType, listPurpose, zECWbFJ().ahxwvx7(), false, ag50RLn1().getSourceTracker(), false, false, entrySource, false, 5760, null));
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = childFragmentManager.rtsRj();
            if (animate) {
                int i10 = p760z3.W7Cnq5.mte_frag_slide_up;
                int i11 = p760z3.W7Cnq5.mte_frag_slide_down;
                uvR31TdRtsRj.c1pvtY(i10, i11, i10, i11);
            }
            uvR31TdRtsRj.oyaOvpOs(((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).dNE3s.getId(), uvR31TdEszJ2B0a);
            uvR31TdRtsRj.oZ7qYn(null);
            uvR31TdRtsRj.qLLw0g();
        }
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.SiyNFU
    public void k1LND7E1() {
        ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).ytgMq.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1765514089, true, new LNd998w()));
        ybuvckV();
        dNJwzjp3();
        ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).sRtu3PUY.addOnScrollListener(new N1vNRFSd());
        ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).sRtu3PUY.addOnItemTouchListener(new XbU7b());
    }

    public final int k3ZBqHt3() {
        return ((Number) this.searchBarFocusTrigger.getValue()).intValue();
    }

    public final void lgDOB(int i10) {
        this.searchBarFocusTrigger.setValue(Integer.valueOf(i10));
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.SiyNFU
    /* JADX INFO: renamed from: m4NIP, reason: merged with bridge method [inline-methods] */
    public VPDNewToMobile zECWbFJ() {
        return (VPDNewToMobile) this.viewModel.getValue();
    }

    public final void mCGnzV2j(G3.LNd998w action, String ctaLabel) {
        lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), action.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), ctaLabel, null, null, null, null, null, null, null, null, 4080, null));
    }

    public final void mJ8rD82V() {
        Object objM429constructorimpl;
        this.returningFromAppSettings = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            p497q7.VX4rr.rjljd6i(requireActivity());
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    public final void mr1fTNK(p524r4.N1vNRFSd choice) {
        lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_CONTACT_ACCESS_SYSTEM_POPUP_CLICKED.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), choice.getValue(), null, null, null, null, null, null, null, null, 4080, null));
    }

    public final boolean nXpFZpm() {
        String str = this.attachedRecentFragFor;
        if (!hmKWj3()) {
            lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_BACK_BUTTON_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(ag50RLn1().getTabIndex()), null, null, null, null, null, null, null, null, 4080, null));
            return false;
        }
        lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_BACK_BUTTON_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(ag50RLn1().getTabIndex()), null, null, null, null, null, null, str, null, 3056, null));
        yCg4C59z();
        this.searchFieldTextChangeListener.eLbhX59K("");
        return true;
    }

    public final androidx.compose.ui.text.input.CWlPQz9u oUtADv() {
        return (androidx.compose.ui.text.input.CWlPQz9u) this.searchFieldText.getValue();
    }

    public final void oc8Tbfa(boolean isAutoDismissed) {
        lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_REMINDER_TOOLTIP_DISMISSED.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), isAutoDismissed ? "Auto-dismissed" : "User Dismissed Manually", null, null, null, null, null, ag50RLn1().getSource(), null, null, 3568, null));
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean onBackPressSFSupported() {
        return true;
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.SiyNFU, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Object objM429constructorimpl;
        super.onDestroyView();
        try {
            Result.Companion companion = Result.INSTANCE;
            s6YWl().eLbhX59K();
            ((com.paytm.android.pd.databinding.W7Cnq5) dxmdhl6()).cOkM2.removeAllAnimatorListeners();
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    /* JADX INFO: renamed from: ot8ywK, reason: from getter and merged with bridge method [inline-methods] */
    public com.paytm.android.pd.tomobilenew.adapters.Jg4Z0Io9 getVerticalAdapter() {
        return this.newToMobileAdapter;
    }

    public final void pjQhqb(boolean z10) {
        this.showSearchBarContactIcon.setValue(Boolean.valueOf(z10));
    }

    public final void pkC1aPfm() {
        lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_CONTACT_ACCESS_SYSTEM_POPUP_IMPRESSION.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(ag50RLn1().getTabIndex()), null, null, null, null, null, null, null, null, 4080, null));
    }

    public final boolean qxaeMne0() {
        return ((Boolean) this.showSearchBarContactIcon.getValue()).booleanValue();
    }

    public final void rDW7xvU(int maxCount) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(p760z3.VVpVRy.mte_dialog_pin_error, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        TextView textView = (TextView) viewInflate.findViewById(p760z3.Bv3FS.tvDescPinError);
        if (textView != null) {
            textView.setText(getString(p760z3.VI3TfJlk.pd_error_text_fav_recents, String.valueOf(maxCount)));
        }
        final PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.showAtLocation(getView(), 17, 0, 0);
        viewInflate.setAnimation(AnimationUtils.loadAnimation(context, p760z3.W7Cnq5.wallet_payment_retry_shake));
        View viewFindViewById = viewInflate.findViewById(p760z3.Bv3FS.btnGotIt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((Button) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.HTDmd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Wl27nX2.uIJsixdt(this.njNibPNp, popupWindow, view);
            }
        });
        viewInflate.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.GJpNs6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Wl27nX2.zDOLcbc(this.njNibPNp, popupWindow, view, motionEvent);
            }
        });
        qi41xwp(popupWindow);
    }

    public final void rqdlQdup(String sdkScreenName, boolean blocked) {
        if (!blocked) {
            pkC1aPfm();
        }
        com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        hicDZW.eszJ2B0a(fragmentActivityRequireActivity, sdkScreenName, new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.IGmZk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Wl27nX2.tfU2Um2C(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.FtzTzIH2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Wl27nX2.xpah1X(this.njNibPNp);
            }
        }, new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.HUx1xD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Wl27nX2.eQ6LSz5a(this.njNibPNp, ((Boolean) obj).booleanValue()));
            }
        });
    }

    public final com.paytm.android.pd.tomobilenew.adapters.NUIvmoc s6YWl() {
        return (com.paytm.android.pd.tomobilenew.adapters.NUIvmoc) this.firstItemObserver.getValue();
    }

    public final void t9z87atr() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new Lx1jI(activity, null), 3, null);
    }

    public final void uQYm2Wum(r4.VI3TfJlk.AAnYcst listingType, String entrySource) {
        String value;
        int i10 = RFQ3AA8.eszJ2B0a[listingType.ordinal()];
        if (i10 == 1) {
            value = G3.LNd998w.TO_MOBILE_REVAMP_SEE_ALL_RECENT.getValue();
        } else if (i10 != 2) {
            return;
        } else {
            value = G3.LNd998w.TO_MOBILE_REVAMP_SEE_ALL_CONTACT.getValue();
        }
        lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), value, G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), entrySource, ag50RLn1().getSource(), null, null, null, null, null, null, null, 4064, null));
    }

    public final void uwVTjyq(String entrySource) {
        lF33E().ivfTYNl(new G3.XbU7b(ag50RLn1().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_MOBILE_SEARCH_BAR_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(ag50RLn1().getTabIndex()), null, null, null, null, null, null, entrySource, null, 3056, null));
    }

    public final void vpxfL5() {
        zECWbFJ().rJf1uA1G(true);
    }

    public final void vxViW() {
        if (zECWbFJ().mtvoSHYx()) {
            mJ8rD82V();
        } else {
            i73tA(this, null, false, 1, null);
        }
    }

    public final void vxfwH(List list) {
        if (this.favouriteBottomSheetFragment != null) {
            return;
        }
        KPH7ZX6 kph7zx6EszJ2B0a = KPH7ZX6.INSTANCE.eszJ2B0a(new ArrayList(list), ag50RLn1().getPulseCategory());
        this.favouriteBottomSheetFragment = kph7zx6EszJ2B0a;
        if (kph7zx6EszJ2B0a != null) {
            kph7zx6EszJ2B0a.show(getChildFragmentManager(), "suggested_favourites_fragment");
        }
        zECWbFJ().xh7Miikf();
    }

    public final androidx.lifecycle.KpPYc30.RFQ3AA8 xpUQKT() {
        androidx.lifecycle.KpPYc30.RFQ3AA8 rfq3aa8 = this.viewModelFactory;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void yCg4C59z() {
        eHqOrL0f(new androidx.compose.ui.text.input.CWlPQz9u("", 0L, (androidx.compose.ui.text.Kuh1mAB7) null, 6, (DefaultConstructorMarker) null));
    }

    public final void ybuvckV() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.searchFieldTextChangeListener;
        androidx.lifecycle.VI3TfJlk lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.mTWLV(androidx.lifecycle.JQAVH.eszJ2B0a(itX6BnZf, lifecycle, androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED), new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.IvVqPzQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(Wl27nX2.rTaR0((String) obj));
            }
        }), new HicDZW(null)), androidx.lifecycle.IMpOqqn.eszJ2B0a(this));
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.SiyNFU
    public void yhZm6() {
        super.yhZm6();
        boolean z10 = this.returningFromAppSettings;
        this.returningFromAppSettings = false;
        if (p760z3.RFQ3AA8.eszJ2B0a().n84TFkA9().rjljd6i()) {
            hjl7J().pRC4y();
            zECWbFJ().e6rmnLZn();
        } else if (z10) {
            t9z87atr();
        }
    }

    public final void zYSqZs0r(p703x4.LNd998w.C2330LNd998w state) {
        if (state.ivfTYNl()) {
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new Bv3FS(state, this, null), 3, null);
        }
    }

    public final void zYX19F2d(com.paytm.android.pd.databinding.W7Cnq5 binding) {
        TmHeaderCtaConfig tmHeaderCtaConfigFIz14cTt = p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().fIz14cTt();
        final String helpDeeplink = tmHeaderCtaConfigFIz14cTt.getHelpDeeplink();
        final String settingsDeeplink = tmHeaderCtaConfigFIz14cTt.getSettingsDeeplink();
        Pair pairAXYSYCVY = INSTANCE.aXYSYCVY(tmHeaderCtaConfigFIz14cTt);
        boolean zBooleanValue = ((Boolean) pairAXYSYCVY.component1()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pairAXYSYCVY.component2()).booleanValue();
        this.showHeaderCtas = zBooleanValue || zBooleanValue2;
        LinearLayout mtHelpCta = binding.zigsCJW;
        Intrinsics.checkNotNullExpressionValue(mtHelpCta, "mtHelpCta");
        mtHelpCta.setVisibility(zBooleanValue ? 0 : 8);
        LinearLayout mtSettingsCta = binding.ca3iT;
        Intrinsics.checkNotNullExpressionValue(mtSettingsCta, "mtSettingsCta");
        mtSettingsCta.setVisibility(zBooleanValue2 ? 0 : 8);
        LinearLayout mtCtaContainer = binding.i2VlO;
        Intrinsics.checkNotNullExpressionValue(mtCtaContainer, "mtCtaContainer");
        mtCtaContainer.setVisibility(this.showHeaderCtas ? 0 : 8);
        if (zBooleanValue) {
            binding.zigsCJW.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.IDClkQ0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Wl27nX2.aNX6Tlo(this.njNibPNp, helpDeeplink, view);
                }
            });
        }
        if (zBooleanValue2) {
            binding.ca3iT.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.PI2oT3rO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Wl27nX2.qYChtxHu(this.njNibPNp, settingsDeeplink, view);
                }
            });
        }
        if (zBooleanValue || zBooleanValue2) {
            mCGnzV2j(G3.LNd998w.TO_MOBILE_REVAMP_TOP_RIGHT_CTA_IMPRESSIONS, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{zBooleanValue ? p497q7.SFMiYa.EVENT_HELP : null, zBooleanValue2 ? "Setting" : null}), ", ", null, null, 0, null, null, 62, null));
        }
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.KPH7ZX6.AAnYcst
    public void zqwV0(List suggestionsList) {
        Intrinsics.checkNotNullParameter(suggestionsList, "suggestionsList");
        zECWbFJ().wbdsoq(suggestionsList);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IJRDataModel {
        public static final int $stable = 8;
        private final p524r4.JQAVH keyboardState;
        private final p524r4.Lx1jI keyboardType;
        private final String pulseCategory;
        private final Long screenOpenElapsedMs;
        private final String sfUrl;
        private final boolean showReminderIcon;
        private final String source;
        private final MPCChatSourceTracker sourceTracker;
        private final String subtitleImage;
        private final int subtitleRes;
        private final int tabIndex;
        private final int titleRes;

        public AAnYcst(String source, MPCChatSourceTracker sourceTracker, String sfUrl, boolean z10, p524r4.JQAVH keyboardState, p524r4.Lx1jI keyboardType, int i10, int i11, String str, int i12, String pulseCategory, Long l10) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
            Intrinsics.checkNotNullParameter(sfUrl, "sfUrl");
            Intrinsics.checkNotNullParameter(keyboardState, "keyboardState");
            Intrinsics.checkNotNullParameter(keyboardType, "keyboardType");
            Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
            this.source = source;
            this.sourceTracker = sourceTracker;
            this.sfUrl = sfUrl;
            this.showReminderIcon = z10;
            this.keyboardState = keyboardState;
            this.keyboardType = keyboardType;
            this.titleRes = i10;
            this.subtitleRes = i11;
            this.subtitleImage = str;
            this.tabIndex = i12;
            this.pulseCategory = pulseCategory;
            this.screenOpenElapsedMs = l10;
        }

        public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, String str, MPCChatSourceTracker mPCChatSourceTracker, String str2, boolean z10, p524r4.JQAVH jqavh, p524r4.Lx1jI lx1jI, int i10, int i11, String str3, int i12, String str4, Long l10, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                str = aAnYcst.source;
            }
            if ((i13 & 2) != 0) {
                mPCChatSourceTracker = aAnYcst.sourceTracker;
            }
            if ((i13 & 4) != 0) {
                str2 = aAnYcst.sfUrl;
            }
            if ((i13 & 8) != 0) {
                z10 = aAnYcst.showReminderIcon;
            }
            if ((i13 & 16) != 0) {
                jqavh = aAnYcst.keyboardState;
            }
            if ((i13 & 32) != 0) {
                lx1jI = aAnYcst.keyboardType;
            }
            if ((i13 & 64) != 0) {
                i10 = aAnYcst.titleRes;
            }
            if ((i13 & 128) != 0) {
                i11 = aAnYcst.subtitleRes;
            }
            if ((i13 & 256) != 0) {
                str3 = aAnYcst.subtitleImage;
            }
            if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i12 = aAnYcst.tabIndex;
            }
            if ((i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                str4 = aAnYcst.pulseCategory;
            }
            if ((i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                l10 = aAnYcst.screenOpenElapsedMs;
            }
            String str5 = str4;
            Long l11 = l10;
            String str6 = str3;
            int i14 = i12;
            int i15 = i10;
            int i16 = i11;
            p524r4.JQAVH jqavh2 = jqavh;
            p524r4.Lx1jI lx1jI2 = lx1jI;
            return aAnYcst.copy(str, mPCChatSourceTracker, str2, z10, jqavh2, lx1jI2, i15, i16, str6, i14, str5, l11);
        }

        public final String component1() {
            return this.source;
        }

        public final int component10() {
            return this.tabIndex;
        }

        public final String component11() {
            return this.pulseCategory;
        }

        public final Long component12() {
            return this.screenOpenElapsedMs;
        }

        public final MPCChatSourceTracker component2() {
            return this.sourceTracker;
        }

        public final String component3() {
            return this.sfUrl;
        }

        public final boolean component4() {
            return this.showReminderIcon;
        }

        public final p524r4.JQAVH component5() {
            return this.keyboardState;
        }

        public final p524r4.Lx1jI component6() {
            return this.keyboardType;
        }

        public final int component7() {
            return this.titleRes;
        }

        public final int component8() {
            return this.subtitleRes;
        }

        public final String component9() {
            return this.subtitleImage;
        }

        public final AAnYcst copy(String source, MPCChatSourceTracker sourceTracker, String sfUrl, boolean z10, p524r4.JQAVH keyboardState, p524r4.Lx1jI keyboardType, int i10, int i11, String str, int i12, String pulseCategory, Long l10) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
            Intrinsics.checkNotNullParameter(sfUrl, "sfUrl");
            Intrinsics.checkNotNullParameter(keyboardState, "keyboardState");
            Intrinsics.checkNotNullParameter(keyboardType, "keyboardType");
            Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
            return new AAnYcst(source, sourceTracker, sfUrl, z10, keyboardState, keyboardType, i10, i11, str, i12, pulseCategory, l10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.source, aAnYcst.source) && Intrinsics.areEqual(this.sourceTracker, aAnYcst.sourceTracker) && Intrinsics.areEqual(this.sfUrl, aAnYcst.sfUrl) && this.showReminderIcon == aAnYcst.showReminderIcon && this.keyboardState == aAnYcst.keyboardState && this.keyboardType == aAnYcst.keyboardType && this.titleRes == aAnYcst.titleRes && this.subtitleRes == aAnYcst.subtitleRes && Intrinsics.areEqual(this.subtitleImage, aAnYcst.subtitleImage) && this.tabIndex == aAnYcst.tabIndex && Intrinsics.areEqual(this.pulseCategory, aAnYcst.pulseCategory) && Intrinsics.areEqual(this.screenOpenElapsedMs, aAnYcst.screenOpenElapsedMs);
        }

        public final p524r4.JQAVH getKeyboardState() {
            return this.keyboardState;
        }

        public final p524r4.Lx1jI getKeyboardType() {
            return this.keyboardType;
        }

        public final String getPulseCategory() {
            return this.pulseCategory;
        }

        public final Long getScreenOpenElapsedMs() {
            return this.screenOpenElapsedMs;
        }

        public final String getSfUrl() {
            return this.sfUrl;
        }

        public final boolean getShowReminderIcon() {
            return this.showReminderIcon;
        }

        public final String getSource() {
            return this.source;
        }

        public final MPCChatSourceTracker getSourceTracker() {
            return this.sourceTracker;
        }

        public final String getSubtitleImage() {
            return this.subtitleImage;
        }

        public final int getSubtitleRes() {
            return this.subtitleRes;
        }

        public final int getTabIndex() {
            return this.tabIndex;
        }

        public final int getTitleRes() {
            return this.titleRes;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.source.hashCode() * 31) + this.sourceTracker.hashCode()) * 31) + this.sfUrl.hashCode()) * 31) + Boolean.hashCode(this.showReminderIcon)) * 31) + this.keyboardState.hashCode()) * 31) + this.keyboardType.hashCode()) * 31) + Integer.hashCode(this.titleRes)) * 31) + Integer.hashCode(this.subtitleRes)) * 31;
            String str = this.subtitleImage;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.tabIndex)) * 31) + this.pulseCategory.hashCode()) * 31;
            Long l10 = this.screenOpenElapsedMs;
            return iHashCode2 + (l10 != null ? l10.hashCode() : 0);
        }

        public String toString() {
            return "Config(source=" + this.source + ", sourceTracker=" + this.sourceTracker + ", sfUrl=" + this.sfUrl + ", showReminderIcon=" + this.showReminderIcon + ", keyboardState=" + this.keyboardState + ", keyboardType=" + this.keyboardType + ", titleRes=" + this.titleRes + ", subtitleRes=" + this.subtitleRes + ", subtitleImage=" + this.subtitleImage + ", tabIndex=" + this.tabIndex + ", pulseCategory=" + this.pulseCategory + ", screenOpenElapsedMs=" + this.screenOpenElapsedMs + ")";
        }

        public /* synthetic */ AAnYcst(String str, MPCChatSourceTracker mPCChatSourceTracker, String str2, boolean z10, p524r4.JQAVH jqavh, p524r4.Lx1jI lx1jI, int i10, int i11, String str3, int i12, String str4, Long l10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, mPCChatSourceTracker, str2, z10, jqavh, lx1jI, i10, i11, str3, i12, str4, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : l10);
        }
    }

    public static final void pI1P8L2(View view) {
    }
}
