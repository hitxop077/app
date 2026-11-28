package com.paytm.android.pd.tomobilenew.fragments;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.android.pd.tomobilenew.viewmodels.VPDContactStore;
import com.paytm.android.pd.tomobilenew.viewmodels.VPDNewRecents;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0004¹\u0001½\u0001\b\u0007\u0018\u0000 Ï\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0002Ð\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\nJ\u001d\u0010\u001f\u001a\u00020\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\nJ\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010\nJ\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u0010\nJ\u0017\u00102\u001a\u00020\u000b2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000bH\u0002¢\u0006\u0004\b4\u0010\nJ\u0017\u00107\u001a\u00020\u000b2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010\nJ\u000f\u0010:\u001a\u00020\u000bH\u0003¢\u0006\u0004\b:\u0010\nJ\u0013\u0010<\u001a\u00020\u000b*\u00020;H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u000b2\u0006\u0010>\u001a\u000205H\u0002¢\u0006\u0004\b?\u00108J\u0011\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bA\u0010BJI\u0010I\u001a\u00020\u000b\"\u0004\b\u0000\u0010C\"\b\b\u0001\u0010E*\u00020D*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010F2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u000bH\u0014¢\u0006\u0004\bK\u0010\nJ\u000f\u0010L\u001a\u00020\u0002H\u0014¢\u0006\u0004\bL\u0010MJ-\u0010T\u001a\u0004\u0018\u00010@2\u0006\u0010O\u001a\u00020N2\b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\u0002H\u0014¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u000bH\u0014¢\u0006\u0004\bY\u0010\nJ\u000f\u0010Z\u001a\u00020\u000bH\u0016¢\u0006\u0004\bZ\u0010\nJ\u0017\u0010[\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0003H\u0014¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020,H\u0016¢\u0006\u0004\b]\u0010.J\u001f\u0010b\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bb\u0010cJ\u001f\u0010d\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bd\u0010cJ\u001f\u0010h\u001a\u00020\u000b2\u0006\u0010f\u001a\u00020e2\u0006\u0010g\u001a\u000205H\u0016¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\u000b2\u0006\u0010j\u001a\u00020eH\u0016¢\u0006\u0004\bk\u0010lJ\u001f\u0010o\u001a\u00020\u000b2\u0006\u0010n\u001a\u00020m2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u000b2\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\u000bH\u0016¢\u0006\u0004\bs\u0010\nJ\u001f\u0010t\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020m2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bt\u0010pJ\u000f\u0010u\u001a\u00020\u000bH\u0016¢\u0006\u0004\bu\u0010\nR\"\u0010}\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001f\u0010\u0083\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0087\u0001\u001a\u00020\u00048TX\u0094\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0080\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R!\u0010\u008c\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u0080\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R \u0010\u0094\u0001\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0080\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R!\u0010\u0099\u0001\u001a\u00030\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0080\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R!\u0010\u009e\u0001\u001a\u00030\u009a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u0080\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R!\u0010¡\u0001\u001a\u00030\u009a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0080\u0001\u001a\u0006\b \u0001\u0010\u009d\u0001R!\u0010¦\u0001\u001a\u00030¢\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010\u0080\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R!\u0010«\u0001\u001a\u00030§\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¨\u0001\u0010\u0080\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R!\u0010°\u0001\u001a\u00030¬\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010\u0080\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R \u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010¼\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0018\u0010À\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010Ã\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R'\u0010È\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010Å\u0001\u0012\u0004\u0012\u00020\u000b0Ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u0019\u0010Ê\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Â\u0001R\u001a\u0010Î\u0001\u001a\u0005\u0018\u00010Ë\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÌ\u0001\u0010Í\u0001¨\u0006Ñ\u0001"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/fragments/UvR31Td;", "Lcom/paytm/android/pd/base/fragment/XbU7b;", "Lcom/paytm/android/pd/databinding/LNd998w;", "Lx4/AAnYcst;", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents;", "Lcom/paytm/android/pd/tomobilenew/adapters/Gyx10a;", "Lcom/paytm/android/pd/tomobilenew/adapters/U080F;", "Lcom/paytm/android/pd/tomobilenew/adapters/O5Z56VT6;", "Lcom/paytm/android/pd/tomobilenew/fragments/LNd998w$AAnYcst;", "<init>", "()V", "", "pkC1aPfm", "uQYm2Wum", "Lkotlin/Function0;", "andThen", "uIJsixdt", "(Lkotlin/jvm/functions/Function0;)V", "Lx4/AAnYcst$VI3TfJlk;", "state", "ilErYR", "(Lx4/AAnYcst$VI3TfJlk;)V", "Lx4/AAnYcst$VVpVRy;", "zYSqZs0r", "(Lx4/AAnYcst$VVpVRy;)V", "ydWkWRd", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "frcMSIWS", "", "Lnet/one97/paytm/common/entity/IJRDataModel;", "list", "qD9SsQx", "(Ljava/util/List;)V", "rDW7xvU", "uwVTjyq", "f5ULtAb", "Lx4/N1vNRFSd;", "errorState", "hb3ZhO", "(Lx4/N1vNRFSd;)V", "fqMRXWn", "Lx4/AAnYcst$Bv3FS;", "oc8Tbfa", "(Lx4/AAnYcst$Bv3FS;)V", "", "lgDOB", "()Ljava/lang/String;", "rTaR0", "Lr4/N1vNRFSd;", "choice", "ybuvckV", "(Lr4/N1vNRFSd;)V", "vpxfL5", "", p497q7.SFMiYa.KEY_PARAM_BUS_SEARCH_BLOCKED, "veWbWp", "(Z)V", "eQ6LSz5a", "xDJjduz", "Landroid/widget/PopupWindow;", "pI1P8L2", "(Landroid/widget/PopupWindow;)V", "show", "eHSR2Y6h", "Landroid/view/View;", "ot8ywK", "()Landroid/view/View;", "T", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "VH", "Landroidx/recyclerview/widget/Gyx10a;", "Ljava/lang/Runnable;", "commitCallback", "b4SuACK", "(Landroidx/recyclerview/widget/Gyx10a;Ljava/util/List;Ljava/lang/Runnable;)V", "inject", "bdisc7a", "()Lcom/paytm/android/pd/databinding/LNd998w;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "binding", "odQfI1", "(Lcom/paytm/android/pd/databinding/LNd998w;)V", "rVUZ0kT", "yhZm6", "pjQhqb", "(Lx4/AAnYcst;)V", "jAM6dcNA", "Lcom/paytm/android/pd/tomobilenew/viewmodels/MY3jR$MY3jR;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "g6RGH0", "(Lcom/paytm/android/pd/tomobilenew/viewmodels/MY3jR$MY3jR;I)V", "q621agW", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "channel", "isPinned", "rqdlQdup", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;Z)V", "chatChannel", "fhuc3", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "Lcom/paytm/android/pd/tomobile/entity/AAnYcst;", "contactDetail", "lCjgB6Qn", "(Lcom/paytm/android/pd/tomobile/entity/AAnYcst;I)V", "qTUhfZ", "(Lcom/paytm/android/pd/tomobile/entity/AAnYcst;)V", "ziEMq", "iu8f9oI", "kYt7w", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents$LNd998w;", "zigsCJW", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents$LNd998w;", "getVmVPDNewRecentsFactory", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents$LNd998w;", "setVmVPDNewRecentsFactory", "(Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents$LNd998w;)V", "vmVPDNewRecentsFactory", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDContactStore;", "ca3iT", "Lkotlin/Lazy;", "mCGnzV2j", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDContactStore;", "vmContactStore", "bBHqyf", "fHcjTPEy", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents;", "viewModel", "Lr4/VI3TfJlk;", "xnFvJEz", "oUtADv", "()Lr4/VI3TfJlk;", "config", "Landroidx/recyclerview/widget/W7Cnq5;", "cOkM2", "Landroidx/recyclerview/widget/W7Cnq5;", "concatAdapter", "sRtu3PUY", "fXhhr6w", "()Z", "showPayCta", "Lg4/MY3jR;", "ytgMq", "yhHcx", "()Lg4/MY3jR;", "spaceAdapter", "Lcom/paytm/android/pd/tomobilenew/adapters/Lx1jI;", "lw3QOa", "gVPJ4", "()Lcom/paytm/android/pd/tomobilenew/adapters/Lx1jI;", "topMapperAndVpaAdapter", "qLTwSRg", "k3ZBqHt3", "bottomMapperAndVpaAdapter", "Lcom/paytm/android/pd/tomobilenew/adapters/W7Cnq5;", "kEFka3", "qxaeMne0", "()Lcom/paytm/android/pd/tomobilenew/adapters/W7Cnq5;", "contactsAdapter", "Lcom/paytm/android/pd/tomobilenew/adapters/VVpVRy;", "nhkrxQ", "m4NIP", "()Lcom/paytm/android/pd/tomobilenew/adapters/VVpVRy;", "proceedAdapter", "Lcom/paytm/android/pd/tomobilenew/adapters/N1vNRFSd;", "gzG2nSGx", "xpUQKT", "()Lcom/paytm/android/pd/tomobilenew/adapters/N1vNRFSd;", "recentsChannelAdapter", "Lkotlinx/coroutines/H8UuVVi;", "aunfN", "Lkotlinx/coroutines/H8UuVVi;", "recentsFirstEmitLatch", "Lkotlinx/coroutines/IDClkQ0;", "lxTJQA", "Lkotlinx/coroutines/IDClkQ0;", "gatedContactsRenderJob", "com/paytm/android/pd/tomobilenew/fragments/UvR31Td$XbU7b", "c7YX1WU9", "Lcom/paytm/android/pd/tomobilenew/fragments/UvR31Td$XbU7b;", "defaultRVItemAnimator", "com/paytm/android/pd/tomobilenew/fragments/UvR31Td$Bv3FS", "unpHX", "Lcom/paytm/android/pd/tomobilenew/fragments/UvR31Td$Bv3FS;", "sectionLabelSpacingDecoration", "jac3rpKK", "Z", "returningFromAppSettings", "Lkotlin/Function1;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "egwiL", "Lkotlin/jvm/functions/Function1;", "mapperProceedAdapterListener", "hPPIn", "isLaunchFlowLoaderShowing", "Lcom/paytm/android/pd/tomobile/fragments/N1vNRFSd;", "hjl7J", "()Lcom/paytm/android/pd/tomobile/fragments/N1vNRFSd;", "selectionListener", "tEbMphw", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UvR31Td extends com.paytm.android.pd.base.fragment.XbU7b<com.paytm.android.pd.databinding.LNd998w, p703x4.AAnYcst, VPDNewRecents> implements com.paytm.android.pd.tomobilenew.adapters.Gyx10a, com.paytm.android.pd.tomobilenew.adapters.U080F, com.paytm.android.pd.tomobilenew.adapters.O5Z56VT6, com.paytm.android.pd.tomobilenew.fragments.LNd998w.AAnYcst {

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vzUOf = 8;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final XbU7b defaultRVItemAnimator;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public androidx.recyclerview.widget.W7Cnq5 concatAdapter;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Function1 mapperProceedAdapterListener;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean isLaunchFlowLoaderShowing;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean returningFromAppSettings;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 gatedContactsRenderJob;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Bv3FS sectionLabelSpacingDecoration;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public VPDNewRecents.LNd998w vmVPDNewRecentsFactory;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy vmContactStore = androidx.fragment.app.BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(VPDContactStore.class), new VI3TfJlk(this), new Gyx10a(null, this), new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.Qq2TyU2J
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.ydGOtm8(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPDNewRecents.class), new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.I1KGSb0S
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.yxYvjLW(this.njNibPNp);
        }
    }, new com.paytm.android.pd.base.fragment.N1vNRFSd(this, new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.UjGBKKw
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.v0f69u99(this.njNibPNp);
        }
    }), null, 8, null);

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy config = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.QChIE25g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.s6YWl(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy showPayCta = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(UvR31Td.loOdI(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy spaceAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.mfomz4e();
        }
    });

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy topMapperAndVpaAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.uzOFe9(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy bottomMapperAndVpaAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.ag50RLn1(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Lazy contactsAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.gqSXcI(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final Lazy proceedAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.VI3TfJlk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.t9z87atr(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Lazy recentsChannelAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.AfGFIA
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UvR31Td.eHqOrL0f(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public kotlinx.coroutines.H8UuVVi recentsFirstEmitLatch = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.android.pd.tomobilenew.viewmodels.N1vNRFSd.values().length];
            try {
                iArr[com.paytm.android.pd.tomobilenew.viewmodels.N1vNRFSd.TO_MOBILE_FRAG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.paytm.android.pd.tomobilenew.viewmodels.N1vNRFSd.RECENT_FRAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.paytm.android.pd.tomobilenew.viewmodels.N1vNRFSd.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends RecyclerView.U080F {
        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            if (parent.getChildAdapterPosition(view) <= 1 || view.findViewById(p760z3.Bv3FS.tv_label) == null) {
                return;
            }
            outRect.top = (int) (16 * view.getResources().getDisplayMetrics().density);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends RecyclerView.LksRT6 {
        public GU39Hcg() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e10) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e10, "e");
            if (e10.getActionMasked() != 0) {
                return false;
            }
            com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
            RecyclerView rvList = UvR31Td.yCg4C59z(UvR31Td.this).gmzPK;
            Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
            hicDZW.q1ORKN(rvList);
            UvR31Td.yCg4C59z(UvR31Td.this).gmzPK.getRootView().clearFocus();
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(Function0 function0, Fragment fragment) {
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
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UvR31Td this$0;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.UvR31Td$HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1122MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ UvR31Td njNibPNp;

                public C1122MY3jR(UvR31Td uvR31Td) {
                    this.njNibPNp = uvR31Td;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(String str, Continuation continuation) {
                    UvR31Td uvR31Td;
                    int i10;
                    if (this.njNibPNp.y2LsG()) {
                        if (Intrinsics.areEqual(this.njNibPNp.eYV4OT().getCurrentQuery(), str)) {
                            return Unit.INSTANCE;
                        }
                        this.njNibPNp.eYV4OT().nuVNgEgU();
                        this.njNibPNp.rDW7xvU();
                        boolean zAVvcBYIN = this.njNibPNp.eYV4OT().aVvcBYIN();
                        VPDNewRecents vPDNewRecentsEYV4OT = this.njNibPNp.eYV4OT();
                        if (StringsKt.isBlank(str)) {
                            uvR31Td = this.njNibPNp;
                            i10 = p760z3.VI3TfJlk.pd_new_contacts_section_title;
                        } else {
                            uvR31Td = this.njNibPNp;
                            i10 = p760z3.VI3TfJlk.pd_new_in_your_contacts;
                        }
                        String string = uvR31Td.getString(i10);
                        Intrinsics.checkNotNull(string);
                        vPDNewRecentsEYV4OT.ovlLw(str, string, zAVvcBYIN);
                        p373m4.LNd998w.eszJ2B0a.eszJ2B0a();
                        this.njNibPNp.eYV4OT().mVdmkF(str, zAVvcBYIN);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UvR31Td uvR31Td, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uvR31Td;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.ItX6BnZf searchQueryFlow = this.this$0.eYV4OT().getSearchQueryFlow();
                    C1122MY3jR c1122MY3jR = new C1122MY3jR(this.this$0);
                    this.label = 1;
                    if (searchQueryFlow.collect(c1122MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UvR31Td.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UvR31Td uvR31Td = UvR31Td.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(uvR31Td, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(uvR31Td, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $act;
        final /* synthetic */ Function0<Unit> $andThen;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(FragmentActivity fragmentActivity, Function0<Unit> function0, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$act = fragmentActivity;
            this.$andThen = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UvR31Td.this.new JQAVH(this.$act, this.$andThen, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPDNewRecents vPDNewRecents;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDNewRecents vPDNewRecentsEYV4OT = UvR31Td.this.eYV4OT();
                com.paytm.android.pd.common.manager.utility.MY3jR mY3jRN84TFkA9 = p760z3.RFQ3AA8.eszJ2B0a().n84TFkA9();
                FragmentActivity fragmentActivity = this.$act;
                this.L$0 = vPDNewRecentsEYV4OT;
                this.label = 1;
                Object objIvfTYNl = mY3jRN84TFkA9.ivfTYNl(fragmentActivity, this);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vPDNewRecents = vPDNewRecentsEYV4OT;
                obj = objIvfTYNl;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vPDNewRecents = (VPDNewRecents) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (vPDNewRecents.jeZdGEk(Intrinsics.areEqual(obj, Boxing.boxBoolean(true))) || UvR31Td.this.eYV4OT().aVvcBYIN()) {
                VPDNewRecents vPDNewRecentsEYV4OT2 = UvR31Td.this.eYV4OT();
                androidx.lifecycle.VI3TfJlk lifecycle = UvR31Td.this.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                vPDNewRecentsEYV4OT2.bJqVw(lifecycle);
            }
            this.$andThen.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UvR31Td.this.ydWkWRd(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements com.paytm.android.pd.tomobilenew.adapters.VVpVRy.AAnYcst, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public Lx1jI(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof com.paytm.android.pd.tomobilenew.adapters.VVpVRy.AAnYcst) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // com.paytm.android.pd.tomobilenew.adapters.VVpVRy.AAnYcst
        public final /* synthetic */ void eszJ2B0a(ReceiverUserState receiverUserState) {
            this.njNibPNp.invoke(receiverUserState);
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.UvR31Td$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UvR31Td eszJ2B0a(p524r4.VI3TfJlk searchListConfig) {
            Intrinsics.checkNotNullParameter(searchListConfig, "searchListConfig");
            UvR31Td uvR31Td = new UvR31Td();
            Bundle bundle = new Bundle();
            bundle.putSerializable("searchListConfig", searchListConfig);
            uvR31Td.setArguments(bundle);
            return uvR31Td;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UvR31Td.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.H8UuVVi h8UuVVi = UvR31Td.this.recentsFirstEmitLatch;
                this.label = 1;
                if (h8UuVVi.rjljd6i(this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function0 {
        public RFQ3AA8(Object obj) {
            super(0, obj, UvR31Td.class, "autoRequestContactsPermissionIfNeeded", "autoRequestContactsPermissionIfNeeded()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m344invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m344invoke() {
            ((UvR31Td) this.receiver).vpxfL5();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ x4.AAnYcst.VI3TfJlk $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(x4.AAnYcst.VI3TfJlk vI3TfJlk, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$state = vI3TfJlk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UvR31Td.this.new SFMiYa(this.$state, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        
            if (r5.uTIfLNK0(r1, r4) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x008c, code lost:
        
            if (r5.uTIfLNK0(r1, r4) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008e, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L8f
            L1c:
                kotlin.ResultKt.throwOnFailure(r5)
                com.paytm.android.pd.tomobilenew.fragments.UvR31Td r5 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.this
                com.paytm.android.pd.tomobilenew.viewmodels.VPDNewRecents r5 = r5.eYV4OT()
                boolean r5 = r5.csdTuPIG()
                if (r5 == 0) goto L7a
                com.paytm.android.pd.tomobilenew.fragments.UvR31Td r5 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.this
                com.paytm.android.pd.databinding.LNd998w r5 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.yCg4C59z(r5)
                androidx.recyclerview.widget.RecyclerView r5 = r5.gmzPK
                androidx.recyclerview.widget.RecyclerView$VI3TfJlk r5 = r5.getLayoutManager()
                if (r5 == 0) goto L3e
                android.os.Parcelable r5 = r5.onSaveInstanceState()
                goto L3f
            L3e:
                r5 = 0
            L3f:
                x4.AAnYcst$VI3TfJlk r1 = r4.$state
                boolean r1 = r1.aXYSYCVY()
                if (r1 == 0) goto L54
                com.paytm.android.pd.tomobilenew.fragments.UvR31Td r5 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.this
                com.paytm.android.pd.databinding.LNd998w r5 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.yCg4C59z(r5)
                androidx.recyclerview.widget.RecyclerView r5 = r5.gmzPK
                r1 = 0
                r5.scrollToPosition(r1)
                goto L65
            L54:
                com.paytm.android.pd.tomobilenew.fragments.UvR31Td r1 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.this
                com.paytm.android.pd.databinding.LNd998w r1 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.yCg4C59z(r1)
                androidx.recyclerview.widget.RecyclerView r1 = r1.gmzPK
                androidx.recyclerview.widget.RecyclerView$VI3TfJlk r1 = r1.getLayoutManager()
                if (r1 == 0) goto L65
                r1.onRestoreInstanceState(r5)
            L65:
                com.paytm.android.pd.tomobilenew.fragments.UvR31Td r5 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.this
                com.paytm.android.pd.tomobilenew.adapters.N1vNRFSd r5 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.bglEEIR(r5)
                x4.AAnYcst$VI3TfJlk r1 = r4.$state
                androidx.paging.CWlPQz9u r1 = r1.eszJ2B0a()
                r4.label = r3
                java.lang.Object r5 = r5.uTIfLNK0(r1, r4)
                if (r5 != r0) goto L8f
                goto L8e
            L7a:
                com.paytm.android.pd.tomobilenew.fragments.UvR31Td r5 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.this
                com.paytm.android.pd.tomobilenew.adapters.N1vNRFSd r5 = com.paytm.android.pd.tomobilenew.fragments.UvR31Td.bglEEIR(r5)
                androidx.paging.CWlPQz9u$LNd998w r1 = androidx.paging.CWlPQz9u.ivfTYNl
                androidx.paging.CWlPQz9u r1 = r1.eszJ2B0a()
                r4.label = r2
                java.lang.Object r5 = r5.uTIfLNK0(r1, r4)
                if (r5 != r0) goto L8f
            L8e:
                return r0
            L8f:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.fragments.UvR31Td.SFMiYa.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements Function2 {
        public final /* synthetic */ p703x4.N1vNRFSd njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ p703x4.N1vNRFSd njNibPNp;

            public MY3jR(p703x4.N1vNRFSd n1vNRFSd) {
                this.njNibPNp = n1vNRFSd;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-402119436, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewRecents.showSearchListErrorView.<anonymous>.<anonymous> (FPDNewRecents.kt:599)");
                }
                p703x4.N1vNRFSd n1vNRFSd = this.njNibPNp;
                if (Intrinsics.areEqual(n1vNRFSd, x4.N1vNRFSd.MY3jR.eLbhX59K) || Intrinsics.areEqual(n1vNRFSd, x4.N1vNRFSd.RFQ3AA8.eLbhX59K) || Intrinsics.areEqual(n1vNRFSd, x4.N1vNRFSd.W7Cnq5.eLbhX59K) || Intrinsics.areEqual(n1vNRFSd, x4.N1vNRFSd.GU39Hcg.eLbhX59K)) {
                    sFMiYa.rJCQt16(-2101358856);
                    com.paytm.android.pd.tomobilenew.compose.ui.CpUzy.oZ7qYn(yse280u.JQAVH.aXYSYCVY(this.njNibPNp.eszJ2B0a(), sFMiYa, 0), null, sFMiYa, 0, 2);
                    sFMiYa.uYRSwDm();
                } else if (Intrinsics.areEqual(n1vNRFSd, p703x4.N1vNRFSd.C2331N1vNRFSd.eLbhX59K)) {
                    sFMiYa.rJCQt16(-2101105214);
                    com.paytm.android.pd.tomobilenew.compose.ui.CpUzy.qLLw0g(sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                } else if (Intrinsics.areEqual(n1vNRFSd, x4.N1vNRFSd.XbU7b.eLbhX59K)) {
                    sFMiYa.rJCQt16(-2100955391);
                    com.paytm.android.pd.tomobilenew.compose.ui.CpUzy.jAM6dcNA(p760z3.VI3TfJlk.pd_new_enter_full_no_to_search, sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                } else if (Intrinsics.areEqual(n1vNRFSd, x4.N1vNRFSd.LNd998w.eLbhX59K)) {
                    sFMiYa.rJCQt16(-2100770693);
                    com.paytm.android.pd.tomobilenew.compose.ui.CpUzy.jAM6dcNA(p760z3.VI3TfJlk.pd_new_enter_valid_mobile_to_proceed, sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                } else {
                    if (!Intrinsics.areEqual(n1vNRFSd, x4.N1vNRFSd.AAnYcst.eLbhX59K)) {
                        sFMiYa.rJCQt16(-483435645);
                        sFMiYa.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYa.rJCQt16(-2100596535);
                    com.paytm.android.pd.tomobilenew.compose.ui.CpUzy.uTIfLNK0(sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                }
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

        public U080F(p703x4.N1vNRFSd n1vNRFSd) {
            this.njNibPNp = n1vNRFSd;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1476876065, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewRecents.showSearchListErrorView.<anonymous> (FPDNewRecents.kt:598)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            com.paytm.android.pd.common.compose.ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-402119436, true, new MY3jR(this.njNibPNp), sFMiYa, 54), sFMiYa, 48, 0);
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
    public static final class VI3TfJlk extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ x4.AAnYcst.VVpVRy $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(x4.AAnYcst.VVpVRy vVpVRy, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$state = vVpVRy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UvR31Td.this.new VVpVRy(this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UvR31Td uvR31Td = UvR31Td.this;
                this.label = 1;
                if (uvR31Td.ydWkWRd(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UvR31Td uvR31Td2 = UvR31Td.this;
            UvR31Td.vxfwH(uvR31Td2, uvR31Td2.qxaeMne0(), this.$state.eszJ2B0a(), null, 2, null);
            UvR31Td.this.eYV4OT().hLnhOuCL();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends RecyclerView.AXWzg4r {
        public W7Cnq5() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (i11 > 30 || i11 < -30) {
                com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
                RecyclerView rvList = UvR31Td.yCg4C59z(UvR31Td.this).gmzPK;
                Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
                hicDZW.q1ORKN(rvList);
                UvR31Td.yCg4C59z(UvR31Td.this).gmzPK.getRootView().clearFocus();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends androidx.recyclerview.widget.HicDZW {
        @Override // androidx.recyclerview.widget.HicDZW, androidx.recyclerview.widget.RecyclerView.VVpVRy
        public boolean dUI84(RecyclerView.GMtmhHQ viewHolder, List payloads) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            return true;
        }

        @Override // androidx.recyclerview.widget.LksRT6, androidx.recyclerview.widget.RecyclerView.VVpVRy
        public boolean osx7Pl0E(RecyclerView.GMtmhHQ viewHolder) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            return true;
        }
    }

    public UvR31Td() {
        XbU7b xbU7b = new XbU7b();
        xbU7b.bsO5Vo(350L);
        xbU7b.sMxPLer(100L);
        xbU7b.eImdmIyv(200L);
        xbU7b.mK94T(100L);
        this.defaultRVItemAnimator = xbU7b;
        this.sectionLabelSpacingDecoration = new Bv3FS();
        this.mapperProceedAdapterListener = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.RNKsLmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UvR31Td.vxViW(this.njNibPNp, (ReceiverUserState) obj);
            }
        };
    }

    public static final Unit aDOYv(final UvR31Td uvR31Td, x4.AAnYcst.Bv3FS bv3FS, Activity it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        uvR31Td.uwVTjyq();
        O3.RFQ3AA8.MY3jR.eLbhX59K(uvR31Td.awwDYus(), it2, androidx.lifecycle.IMpOqqn.eszJ2B0a(uvR31Td), bv3FS.zDWsfFRp(), bv3FS.eszJ2B0a(), bv3FS.aXYSYCVY(), bv3FS.ivfTYNl(), bv3FS.eLbhX59K(), uvR31Td.eYV4OT().ahGz5t(), uvR31Td.eYV4OT().getSearchListConfig().isFromMT(), new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UvR31Td.gQPRgpV(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        }, false, RedirectTrail.MAX_SERIALIZED_LEN, null);
        return Unit.INSTANCE;
    }

    public static final Unit aNX6Tlo(UvR31Td uvR31Td) {
        uvR31Td.ybuvckV(p524r4.N1vNRFSd.DENY);
        if (uvR31Td.eYV4OT().jeZdGEk(false)) {
            VPDNewRecents vPDNewRecentsEYV4OT = uvR31Td.eYV4OT();
            androidx.lifecycle.VI3TfJlk lifecycle = uvR31Td.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            vPDNewRecentsEYV4OT.bJqVw(lifecycle);
        }
        return Unit.INSTANCE;
    }

    public static final com.paytm.android.pd.tomobilenew.adapters.Lx1jI ag50RLn1(UvR31Td uvR31Td) {
        return new com.paytm.android.pd.tomobilenew.adapters.Lx1jI(uvR31Td, uvR31Td.fXhhr6w());
    }

    public static final boolean bJbjytx9(PopupWindow popupWindow, View view, MotionEvent motionEvent) {
        popupWindow.dismiss();
        return true;
    }

    public static final Unit cAStK(UvR31Td uvR31Td, boolean z10) {
        uvR31Td.eHSR2Y6h(z10);
        return Unit.INSTANCE;
    }

    public static final void dNJwzjp3(UvR31Td uvR31Td, p703x4.AAnYcst aAnYcst) {
        uvR31Td.k5jtefQd(((x4.AAnYcst.W7Cnq5) aAnYcst).eszJ2B0a());
    }

    public static final Unit dmQvF() {
        return Unit.INSTANCE;
    }

    private final void eHSR2Y6h(boolean show) {
        View view = getView();
        View rootView = view != null ? view.getRootView() : null;
        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        if (viewGroup == null) {
            return;
        }
        if (show) {
            this.isLaunchFlowLoaderShowing = true;
            View viewOt8ywK = ot8ywK();
            if (viewOt8ywK != null) {
                viewGroup.addView(viewOt8ywK);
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

    public static final com.paytm.android.pd.tomobilenew.adapters.N1vNRFSd eHqOrL0f(UvR31Td uvR31Td) {
        return new com.paytm.android.pd.tomobilenew.adapters.N1vNRFSd(uvR31Td, uvR31Td.fXhhr6w());
    }

    private final void eQ6LSz5a() {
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

    public static final Unit gQPRgpV(UvR31Td uvR31Td, boolean z10) {
        uvR31Td.eHSR2Y6h(z10);
        return Unit.INSTANCE;
    }

    public static final com.paytm.android.pd.tomobilenew.adapters.W7Cnq5 gqSXcI(UvR31Td uvR31Td) {
        return new com.paytm.android.pd.tomobilenew.adapters.W7Cnq5(uvR31Td, uvR31Td.fXhhr6w());
    }

    public static final Unit h0P4LE(UvR31Td uvR31Td, ReceiverUserState receiverUserState, Activity it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        VPDNewRecents vPDNewRecentsEYV4OT = uvR31Td.eYV4OT();
        final com.paytm.android.pd.tomobile.fragments.N1vNRFSd n1vNRFSdHjl7J = uvR31Td.hjl7J();
        vPDNewRecentsEYV4OT.dPwO8aR(receiverUserState, n1vNRFSdHjl7J != null ? new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UvR31Td.mJ8rD82V(n1vNRFSdHjl7J, (ContactDetail) obj);
            }
        } : null);
        return Unit.INSTANCE;
    }

    public static final Unit i73tA(com.paytm.android.pd.tomobile.fragments.N1vNRFSd n1vNRFSd, ContactDetail selected) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        n1vNRFSd.xaBTL6e(selected);
        return Unit.INSTANCE;
    }

    public static final boolean loOdI(UvR31Td uvR31Td) {
        return !uvR31Td.oUtADv().isLaunchedForResult() && p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().eLbhX59K();
    }

    private final VPDContactStore mCGnzV2j() {
        return (VPDContactStore) this.vmContactStore.getValue();
    }

    public static final Unit mJ8rD82V(com.paytm.android.pd.tomobile.fragments.N1vNRFSd n1vNRFSd, ContactDetail selected) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        n1vNRFSd.xaBTL6e(selected);
        return Unit.INSTANCE;
    }

    public static final p188g4.MY3jR mfomz4e() {
        return new p188g4.MY3jR();
    }

    public static final Unit mr1fTNK(UvR31Td uvR31Td, androidx.paging.JQAVH loadState) {
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        if ((loadState.ivfTYNl().osx7Pl0E() instanceof androidx.paging.H8UuVVi.RFQ3AA8) && (uvR31Td.xpUQKT().getItemCount() > 0 || loadState.eszJ2B0a().eszJ2B0a())) {
            uvR31Td.recentsFirstEmitLatch.uYRSwDm(Unit.INSTANCE);
            uvR31Td.eYV4OT().f65E22u(uvR31Td.xpUQKT().getItemCount());
        }
        return Unit.INSTANCE;
    }

    public static final Unit ofGNXQ6U(final UvR31Td uvR31Td, ContactDetail contactDetail, String str, String str2, String str3, int i10, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        uvR31Td.uwVTjyq();
        if (uvR31Td.hjl7J() != null) {
            com.paytm.android.pd.tomobile.fragments.N1vNRFSd n1vNRFSdHjl7J = uvR31Td.hjl7J();
            if (n1vNRFSdHjl7J != null) {
                n1vNRFSdHjl7J.nTsRtF9(contactDetail);
            }
        } else {
            O3.RFQ3AA8.MY3jR.eLbhX59K(uvR31Td.awwDYus(), activity, androidx.lifecycle.IMpOqqn.eszJ2B0a(uvR31Td), com.paytm.android.pd.tomobile.entity.VVpVRy.MOBILE_NUMBER.getMode(), contactDetail, false, contactDetail.getIsEnteredMobileNo(), MPCChatSourceTracker.copy$default(uvR31Td.eYV4OT().getSearchListConfig().getSource(), uvR31Td.eYV4OT().jZtQfzH(), null, MapsKt.plus(uvR31Td.eYV4OT().getSearchListConfig().getSource().getAnLabels(), MapsKt.mapOf(TuplesKt.to("event_category", str), TuplesKt.to("event_label5", str2), TuplesKt.to("event_label6", str3))), null, 10, null), uvR31Td.eYV4OT().ahGz5t(), uvR31Td.eYV4OT().getSearchListConfig().isFromMT(), new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.GMtmhHQ
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UvR31Td.cAStK(this.njNibPNp, ((Boolean) obj).booleanValue());
                }
            }, false, 1040, null);
        }
        uvR31Td.eYV4OT().pOWyalWZ(String.valueOf(i10), "", "contacts", uvR31Td.eYV4OT().vvJ24K(contactDetail), uvR31Td.eYV4OT().getCurrentQuery().length() == 0 ? "Contacts" : "Search");
        if (uvR31Td.eYV4OT().getCurrentQuery().length() > 0) {
            uvR31Td.eYV4OT().smw6jwGK(String.valueOf(i10), "", uvR31Td.eYV4OT().mVyDwN(contactDetail), "contacts", uvR31Td.eYV4OT().vvJ24K(contactDetail));
        }
        return Unit.INSTANCE;
    }

    private final View ot8ywK() {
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
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.AliKj1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UvR31Td.aI4k8(view);
            }
        });
        frameLayout.setBackgroundColor(Color.parseColor("#99FFFFFF"));
        return frameLayout;
    }

    private final void pI1P8L2(PopupWindow popupWindow) {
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

    public static final boolean qYChtxHu(UvR31Td uvR31Td, boolean z10) {
        if (!uvR31Td.eYV4OT().eexffCIX(z10)) {
            return true;
        }
        VPDNewRecents vPDNewRecentsEYV4OT = uvR31Td.eYV4OT();
        androidx.lifecycle.VI3TfJlk lifecycle = uvR31Td.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        vPDNewRecentsEYV4OT.bJqVw(lifecycle);
        return true;
    }

    private final void rTaR0() {
        kizXFy().ivfTYNl(new G3.XbU7b(oUtADv().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_CONTACT_ACCESS_SYSTEM_POPUP_IMPRESSION.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(oUtADv().getParentTabIndex()), null, null, null, null, null, null, lgDOB(), null, 3056, null));
    }

    public static final p524r4.VI3TfJlk s6YWl(UvR31Td uvR31Td) {
        Bundle arguments = uvR31Td.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("searchListConfig") : null;
        p524r4.VI3TfJlk vI3TfJlk = serializable instanceof p524r4.VI3TfJlk ? (p524r4.VI3TfJlk) serializable : null;
        if (vI3TfJlk != null) {
            return vI3TfJlk;
        }
        throw new IllegalArgumentException("Startup data is required");
    }

    public static final com.paytm.android.pd.tomobilenew.adapters.VVpVRy t9z87atr(UvR31Td uvR31Td) {
        return new com.paytm.android.pd.tomobilenew.adapters.VVpVRy(new Lx1jI(uvR31Td.mapperProceedAdapterListener), uvR31Td.fXhhr6w());
    }

    public static final Unit tfU2Um2C(final UvR31Td uvR31Td, ContactDetail contactDetail, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String pulseCategory = uvR31Td.eYV4OT().getSearchListConfig().getPulseCategory();
        uvR31Td.uwVTjyq();
        String str = "";
        if (uvR31Td.hjl7J() != null) {
            com.paytm.android.pd.tomobile.fragments.N1vNRFSd n1vNRFSdHjl7J = uvR31Td.hjl7J();
            if (n1vNRFSdHjl7J != null) {
                n1vNRFSdHjl7J.pjLCAo(contactDetail);
            }
        } else {
            MPCChatSourceTracker mPCChatSourceTrackerCopy$default = MPCChatSourceTracker.copy$default(uvR31Td.eYV4OT().getSearchListConfig().getSource(), uvR31Td.eYV4OT().jZtQfzH(), null, MapsKt.plus(uvR31Td.eYV4OT().getSearchListConfig().getSource().getAnLabels(), MapsKt.mapOf(TuplesKt.to("event_category", pulseCategory), TuplesKt.to("event_label5", "search"), TuplesKt.to("event_label6", "verified_vpa"))), null, 10, null);
            Map<String, String> extraInfo = mPCChatSourceTrackerCopy$default.getExtraInfo();
            String vpa = contactDetail.getVpa();
            if (vpa == null) {
                vpa = "";
            }
            if (!StringsKt.isBlank(vpa)) {
                extraInfo = MapsKt.plus(extraInfo, MapsKt.mapOf(TuplesKt.to("p2mt_mapper_vpa", vpa)));
                if (Intrinsics.areEqual(uvR31Td.eYV4OT().getCurrentQuery(), vpa)) {
                    extraInfo = MapsKt.plus(extraInfo, MapsKt.mapOf(TuplesKt.to("mte_cust_id_vpa_dont_use", vpa)));
                }
            }
            boolean zRJCQt16 = com.paytm.android.pd.tomobile.W7Cnq5.rJCQt16(uvR31Td.eYV4OT().getCurrentQuery());
            O3.RFQ3AA8.MY3jR.eLbhX59K(uvR31Td.awwDYus(), activity, androidx.lifecycle.IMpOqqn.eszJ2B0a(uvR31Td), com.paytm.android.pd.tomobile.entity.VVpVRy.VPA.getMode(), contactDetail, false, null, MPCChatSourceTracker.copy$default(mPCChatSourceTrackerCopy$default, null, null, null, extraInfo, 7, null), uvR31Td.eYV4OT().ahGz5t(), uvR31Td.eYV4OT().getSearchListConfig().isFromMT(), new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.ItX6BnZf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UvR31Td.xpah1X(this.njNibPNp, ((Boolean) obj).booleanValue());
                }
            }, zRJCQt16, 48, null);
        }
        VPDNewRecents.cSLNcU(uvR31Td.eYV4OT(), "0", "", "verified_vpa", "", null, 16, null);
        String vpa2 = contactDetail.getVpa();
        if (vpa2 != null) {
            String strSubstring = vpa2.substring(StringsKt.indexOf$default((CharSequence) vpa2, "@", 0, false, 6, (Object) null) + 1, vpa2.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring != null) {
                str = strSubstring;
            }
        }
        uvR31Td.eYV4OT().ewis9(str);
        return Unit.INSTANCE;
    }

    public static final com.paytm.android.pd.tomobilenew.adapters.Lx1jI uzOFe9(UvR31Td uvR31Td) {
        return new com.paytm.android.pd.tomobilenew.adapters.Lx1jI(uvR31Td, uvR31Td.fXhhr6w());
    }

    public static final R3.LNd998w v0f69u99(UvR31Td uvR31Td) {
        return new VPDNewRecents.AAnYcst(uvR31Td.mCGnzV2j().getContactFlow());
    }

    public static final Unit vxViW(final UvR31Td uvR31Td, final ReceiverUserState receiverUserState) {
        uvR31Td.dxmdhl6(new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UvR31Td.h0P4LE(this.njNibPNp, receiverUserState, (Activity) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void vxfwH(UvR31Td uvR31Td, androidx.recyclerview.widget.Gyx10a gyx10a, List list, Runnable runnable, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            runnable = null;
        }
        uvR31Td.b4SuACK(gyx10a, list, runnable);
    }

    public static final void waq9tYt(PopupWindow popupWindow, View view) {
        popupWindow.dismiss();
    }

    public static final Unit xpah1X(UvR31Td uvR31Td, boolean z10) {
        uvR31Td.eHSR2Y6h(z10);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ com.paytm.android.pd.databinding.LNd998w yCg4C59z(UvR31Td uvR31Td) {
        return (com.paytm.android.pd.databinding.LNd998w) uvR31Td.nZA6mbkU();
    }

    private final void ybuvckV(p524r4.N1vNRFSd choice) {
        kizXFy().ivfTYNl(new G3.XbU7b(oUtADv().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_CONTACT_ACCESS_SYSTEM_POPUP_CLICKED.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), choice.getValue(), null, null, null, null, null, null, lgDOB(), null, 3056, null));
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 ydGOtm8(UvR31Td uvR31Td) {
        return uvR31Td.xdu68();
    }

    public static final androidx.lifecycle.PNhZ1c yxYvjLW(UvR31Td uvR31Td) {
        int i10 = AAnYcst.eszJ2B0a[uvR31Td.oUtADv().getVmStoreOwnerType().ordinal()];
        if (i10 == 1) {
            return com.paytm.android.pd.tomobilenew.viewmodels.XbU7b.njNibPNp.getViewModelStore();
        }
        if (i10 == 2) {
            return com.paytm.android.pd.tomobilenew.viewmodels.RFQ3AA8.njNibPNp.getViewModelStore();
        }
        if (i10 == 3) {
            return uvR31Td.requireActivity().getViewModelStore();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ void zDOLcbc(UvR31Td uvR31Td, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.EY5bX
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UvR31Td.dmQvF();
                }
            };
        }
        uvR31Td.uIJsixdt(function0);
    }

    public static final Unit zYX19F2d(UvR31Td uvR31Td) {
        uvR31Td.ybuvckV(p524r4.N1vNRFSd.ALLOW);
        uvR31Td.mCGnzV2j().pRC4y();
        VPDNewRecents vPDNewRecentsEYV4OT = uvR31Td.eYV4OT();
        androidx.lifecycle.VI3TfJlk lifecycle = uvR31Td.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        vPDNewRecentsEYV4OT.bJqVw(lifecycle);
        return Unit.INSTANCE;
    }

    public final void b4SuACK(androidx.recyclerview.widget.Gyx10a gyx10a, List list, Runnable runnable) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            gyx10a.submitList(list, runnable);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: bdisc7a, reason: merged with bridge method [inline-methods] */
    public com.paytm.android.pd.databinding.LNd998w sxFvHXY() {
        com.paytm.android.pd.databinding.LNd998w lNd998wELbhX59K = com.paytm.android.pd.databinding.LNd998w.eLbhX59K(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(lNd998wELbhX59K, "inflate(...)");
        return lNd998wELbhX59K;
    }

    public final void f5ULtAb() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new HicDZW(null), 3, null);
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: fHcjTPEy, reason: merged with bridge method [inline-methods] */
    public VPDNewRecents eYV4OT() {
        return (VPDNewRecents) this.viewModel.getValue();
    }

    public final boolean fXhhr6w() {
        return ((Boolean) this.showPayCta.getValue()).booleanValue();
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.LNd998w.AAnYcst
    public void fhuc3(MPCChatChannel chatChannel) {
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        rqdlQdup(chatChannel, chatChannel.isPinned);
    }

    public final void fqMRXWn() {
        RecyclerView recyclerView = ((com.paytm.android.pd.databinding.LNd998w) nZA6mbkU()).gmzPK;
        Intrinsics.checkNotNull(recyclerView);
        if (recyclerView.getVisibility() != 0) {
            com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(recyclerView, false, 1, null);
        }
        ComposeView composeView = ((com.paytm.android.pd.databinding.LNd998w) nZA6mbkU()).vo5p9AUA;
        Intrinsics.checkNotNull(composeView);
        if (composeView.getVisibility() == 0) {
            com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(composeView);
        }
    }

    public final void frcMSIWS() {
        Object objM429constructorimpl;
        int length;
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z10 = TextUtils.isDigitsOnly(eYV4OT().getCurrentQuery()) && 8 <= (length = eYV4OT().getCurrentQuery().length()) && length < 11;
            boolean zUYRSwDm = com.paytm.android.pd.tomobile.W7Cnq5.uYRSwDm(eYV4OT().getCurrentQuery());
            List currentList = gVPJ4().getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            List currentList2 = k3ZBqHt3().getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList2, "getCurrentList(...)");
            List list = currentList;
            if (!list.isEmpty()) {
                currentList2 = list;
            }
            List list2 = currentList2;
            if (z10 || zUYRSwDm) {
                qD9SsQx(list2);
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0160  */
    @Override // com.paytm.android.pd.tomobilenew.adapters.U080F
    public void g6RGH0(com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR item, int position) throws IOException {
        String string;
        boolean z10;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        MPCChatChannel mpcChatChannel = item.eszJ2B0a().getMpcChatChannel();
        uwVTjyq();
        String str2 = mpcChatChannel.isPinned ? mpcChatChannel.customType + "_pinned" : mpcChatChannel.customType;
        boolean zIsBlank = StringsKt.isBlank(eYV4OT().getCurrentQuery());
        String str3 = QrScanSessionLogger.ACTION_RECENTS;
        String str4 = !zIsBlank ? "search" : QrScanSessionLogger.ACTION_RECENTS;
        String pulseCategory = eYV4OT().getSearchListConfig().getPulseCategory();
        VPDNewRecents vPDNewRecentsEYV4OT = eYV4OT();
        String strValueOf = String.valueOf(position);
        if (eYV4OT().getCurrentQuery().length() != 0) {
            str3 = "Search";
        }
        String str5 = str3;
        String str6 = p497q7.SFMiYa.PREF_RECENTS;
        vPDNewRecentsEYV4OT.pOWyalWZ(strValueOf, str2, p497q7.SFMiYa.PREF_RECENTS, "", str5);
        if (eYV4OT().getCurrentQuery().length() > 0) {
            VPDNewRecents vPDNewRecentsEYV4OT2 = eYV4OT();
            String strValueOf2 = String.valueOf(position);
            String str7 = mpcChatChannel.channelImageUrl;
            vPDNewRecentsEYV4OT2.smw6jwGK(strValueOf2, str2, (str7 == null || StringsKt.isBlank(str7)) ? "none" : "oauth", p497q7.SFMiYa.PREF_RECENTS, "");
            str6 = p497q7.SFMiYa.PREF_RECENTS;
        }
        com.paytm.android.pd.tomobile.fragments.N1vNRFSd n1vNRFSdHjl7J = hjl7J();
        if (n1vNRFSdHjl7J != null) {
            n1vNRFSdHjl7J.tV9jQB5(mpcChatChannel);
            return;
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("event_category", pulseCategory), TuplesKt.to("event_label4", str2), TuplesKt.to("event_label5", str4), TuplesKt.to("event_label6", str6));
        String string2 = StringsKt.trim((CharSequence) eYV4OT().getCurrentQuery()).toString();
        ChatPayeeUser chatPayeeUser = mpcChatChannel.userPaymentInfo;
        VpaChatPayeeUser vpaChatPayeeUser = chatPayeeUser instanceof VpaChatPayeeUser ? (VpaChatPayeeUser) chatPayeeUser : null;
        String vpa = vpaChatPayeeUser != null ? vpaChatPayeeUser.getVpa() : null;
        boolean z11 = (vpa == null || StringsKt.isBlank(vpa) || !StringsKt.equals(string2, vpa, true)) ? false : true;
        String str8 = mpcChatChannel.phoneNumber;
        if (str8 != null) {
            StringBuilder sb2 = new StringBuilder();
            int length = str8.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str8.charAt(i10);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            string = sb2.toString();
        } else {
            string = null;
        }
        if (z11 || string == null || StringsKt.isBlank(string) || string.length() < 10) {
            z10 = false;
        } else {
            StringBuilder sb3 = new StringBuilder();
            int length2 = string2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                char cCharAt2 = string2.charAt(i11);
                if (Character.isDigit(cCharAt2)) {
                    sb3.append(cCharAt2);
                }
            }
            if (Intrinsics.areEqual(sb3.toString(), string)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        eYV4OT().b1ka9(p497q7.SFMiYa.PREF_RECENTS);
        if (z10 && (str = mpcChatChannel.subtitle) != null && StringsKt.contains$default((CharSequence) str, '*', false, 2, (Object) null) && eYV4OT().hvhb3(mpcChatChannel, mapMutableMapOf)) {
            return;
        }
        O3.RFQ3AA8 rfq3aa8AwwDYus = awwDYus();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        rfq3aa8AwwDYus.ajI4U(contextRequireContext, CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, mpcChatChannel, null, MPCChatSourceTracker.copy$default(eYV4OT().getSearchListConfig().getSource(), eYV4OT().jZtQfzH(), null, MapsKt.plus(eYV4OT().getSearchListConfig().getSource().getAnLabels(), mapMutableMapOf), null, 10, null), eYV4OT().getSearchListConfig().isFromMT(), z11, z10);
    }

    public final com.paytm.android.pd.tomobilenew.adapters.Lx1jI gVPJ4() {
        return (com.paytm.android.pd.tomobilenew.adapters.Lx1jI) this.topMapperAndVpaAdapter.getValue();
    }

    public final void hb3ZhO(p703x4.N1vNRFSd errorState) {
        RecyclerView rvList = ((com.paytm.android.pd.databinding.LNd998w) nZA6mbkU()).gmzPK;
        Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
        com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(rvList);
        ComposeView errorLytComposeContainer = ((com.paytm.android.pd.databinding.LNd998w) nZA6mbkU()).vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(errorLytComposeContainer, "errorLytComposeContainer");
        com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(errorLytComposeContainer, false, 1, null);
        ((com.paytm.android.pd.databinding.LNd998w) nZA6mbkU()).vo5p9AUA.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1476876065, true, new U080F(errorState)));
        eYV4OT().kD6QDVn(errorState.aXYSYCVY());
    }

    public final com.paytm.android.pd.tomobile.fragments.N1vNRFSd hjl7J() {
        if (oUtADv().isLaunchedForResult()) {
            androidx.lifecycle.RkdvoZ parentFragment = getParentFragment();
            if (parentFragment instanceof com.paytm.android.pd.tomobile.fragments.N1vNRFSd) {
                return (com.paytm.android.pd.tomobile.fragments.N1vNRFSd) parentFragment;
            }
        }
        return null;
    }

    public final void ilErYR(x4.AAnYcst.VI3TfJlk state) {
        frcMSIWS();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new SFMiYa(state, null), 3, null);
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    public void inject() {
        p760z3.RFQ3AA8.eszJ2B0a().zPJpxWz(this);
    }

    @Override // com.paytm.android.pd.tomobilenew.adapters.Gyx10a
    public void iu8f9oI(final ContactDetail item, final int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        eYV4OT().b1ka9("contacts");
        final String str = StringsKt.isBlank(eYV4OT().getCurrentQuery()) ? "contacts" : "search";
        final String pulseCategory = eYV4OT().getSearchListConfig().getPulseCategory();
        final String str2 = "contacts";
        dxmdhl6(new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UvR31Td.ofGNXQ6U(this.njNibPNp, item, pulseCategory, str, str2, position, (Activity) obj);
            }
        });
    }

    @Override // com.paytm.android.pd.tomobilenew.adapters.U080F, com.paytm.android.pd.tomobilenew.adapters.O5Z56VT6
    public String jAM6dcNA() {
        return eYV4OT().getCurrentQuery();
    }

    public final com.paytm.android.pd.tomobilenew.adapters.Lx1jI k3ZBqHt3() {
        return (com.paytm.android.pd.tomobilenew.adapters.Lx1jI) this.bottomMapperAndVpaAdapter.getValue();
    }

    @Override // com.paytm.android.pd.tomobilenew.adapters.Gyx10a
    public void kYt7w() {
        O3.RFQ3AA8 rfq3aa8AwwDYus = awwDYus();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        rfq3aa8AwwDYus.m7KrVcu(contextRequireContext);
    }

    @Override // com.paytm.android.pd.tomobilenew.adapters.O5Z56VT6
    public void lCjgB6Qn(ContactDetail contactDetail, int position) {
        Intrinsics.checkNotNullParameter(contactDetail, "contactDetail");
        VPDNewRecents vPDNewRecentsEYV4OT = eYV4OT();
        p524r4.VI3TfJlk searchListConfig = eYV4OT().getSearchListConfig();
        String str = (String) eYV4OT().getSearchQueryFlow().getValue();
        final com.paytm.android.pd.tomobile.fragments.N1vNRFSd n1vNRFSdHjl7J = hjl7J();
        vPDNewRecentsEYV4OT.bx8pGa(contactDetail, position, searchListConfig, str, n1vNRFSdHjl7J != null ? new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UvR31Td.i73tA(n1vNRFSdHjl7J, (ContactDetail) obj);
            }
        } : null);
    }

    public final String lgDOB() {
        String entrySource = eYV4OT().getSearchListConfig().getEntrySource();
        return StringsKt.isBlank(entrySource) ? eYV4OT().getSearchListConfig().getListPurpose() : entrySource;
    }

    public final com.paytm.android.pd.tomobilenew.adapters.VVpVRy m4NIP() {
        return (com.paytm.android.pd.tomobilenew.adapters.VVpVRy) this.proceedAdapter.getValue();
    }

    public final p524r4.VI3TfJlk oUtADv() {
        return (p524r4.VI3TfJlk) this.config.getValue();
    }

    public final void oc8Tbfa(final x4.AAnYcst.Bv3FS state) {
        dxmdhl6(new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UvR31Td.aDOYv(this.njNibPNp, state, (Activity) obj);
            }
        });
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: odQfI1, reason: merged with bridge method [inline-methods] */
    public void cHqesYC(com.paytm.android.pd.databinding.LNd998w binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        k1LND7E1(binding.gmzPK, binding.vo5p9AUA);
        RecyclerView rvList = binding.gmzPK;
        Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
        fNlKEW8(rvList);
        this.recentsFirstEmitLatch = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.gatedContactsRenderJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.gatedContactsRenderJob = null;
        pkC1aPfm();
        uQYm2Wum();
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p373m4.LNd998w.eszJ2B0a.aXYSYCVY();
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: pjQhqb, reason: merged with bridge method [inline-methods] */
    public void k5jtefQd(final p703x4.AAnYcst state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof x4.AAnYcst.VI3TfJlk) {
            ilErYR((x4.AAnYcst.VI3TfJlk) state);
            return;
        }
        if (state instanceof x4.AAnYcst.N1vNRFSd) {
            fqMRXWn();
            return;
        }
        if (state instanceof x4.AAnYcst.XbU7b) {
            hb3ZhO(((x4.AAnYcst.XbU7b) state).eszJ2B0a());
            return;
        }
        if (state instanceof x4.AAnYcst.LNd998w) {
            fqMRXWn();
            return;
        }
        if (state instanceof x4.AAnYcst.VVpVRy) {
            zYSqZs0r((x4.AAnYcst.VVpVRy) state);
            return;
        }
        if (Intrinsics.areEqual(state, x4.AAnYcst.MY3jR.eszJ2B0a)) {
            vxfwH(this, qxaeMne0(), CollectionsKt.emptyList(), null, 2, null);
            return;
        }
        if (Intrinsics.areEqual(state, x4.AAnYcst.RFQ3AA8.eszJ2B0a)) {
            vxfwH(this, m4NIP(), CollectionsKt.emptyList(), null, 2, null);
            return;
        }
        if (Intrinsics.areEqual(state, x4.AAnYcst.GU39Hcg.eszJ2B0a)) {
            qD9SsQx(CollectionsKt.emptyList());
            return;
        }
        if (Intrinsics.areEqual(state, x4.AAnYcst.JQAVH.eszJ2B0a)) {
            List currentList = gVPJ4().getCurrentList();
            if (currentList.isEmpty()) {
                currentList = k3ZBqHt3().getCurrentList();
            }
            Intrinsics.checkNotNullExpressionValue(currentList, "ifEmpty(...)");
            qD9SsQx(eYV4OT().vZVj6pRS(currentList, p219h4.RFQ3AA8.TYPE_PERSON, 1001));
            return;
        }
        if (Intrinsics.areEqual(state, x4.AAnYcst.HicDZW.eszJ2B0a)) {
            List currentList2 = gVPJ4().getCurrentList();
            if (currentList2.isEmpty()) {
                currentList2 = k3ZBqHt3().getCurrentList();
            }
            Intrinsics.checkNotNullExpressionValue(currentList2, "ifEmpty(...)");
            qD9SsQx(eYV4OT().vZVj6pRS(currentList2, "MERCHANT", 1002));
            return;
        }
        if (Intrinsics.areEqual(state, p703x4.AAnYcst.C2329AAnYcst.eszJ2B0a)) {
            fqMRXWn();
            return;
        }
        if (state instanceof x4.AAnYcst.SFMiYa) {
            frcMSIWS();
            fqMRXWn();
            x4.AAnYcst.SFMiYa sFMiYa = (x4.AAnYcst.SFMiYa) state;
            qD9SsQx(sFMiYa.eszJ2B0a());
            eYV4OT().mam7B(sFMiYa.eLbhX59K(), sFMiYa.aXYSYCVY());
            return;
        }
        if (state instanceof x4.AAnYcst.O5Z56VT6) {
            fqMRXWn();
            x4.AAnYcst.O5Z56VT6 o5z56vt6 = (x4.AAnYcst.O5Z56VT6) state;
            String string = getString(o5z56vt6.eLbhX59K());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(o5z56vt6.aXYSYCVY());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            com.paytm.android.pd.tomobilenew.adapters.VVpVRy vVpVRyM4NIP = m4NIP();
            ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
            contactDetail.setDisplayName(o5z56vt6.eszJ2B0a());
            contactDetail.setPrimaryPhoneNumber(o5z56vt6.eszJ2B0a());
            contactDetail.setReceiverUserState(o5z56vt6.zDWsfFRp() ? ReceiverUserState.INVITE : null);
            Unit unit = Unit.INSTANCE;
            vVpVRyM4NIP.qLLw0g(string, string2, contactDetail);
            return;
        }
        if (state instanceof x4.AAnYcst.AXWzg4r) {
            fqMRXWn();
            qD9SsQx(((x4.AAnYcst.AXWzg4r) state).eszJ2B0a());
            return;
        }
        if (state instanceof x4.AAnYcst.U080F) {
            fqMRXWn();
            qD9SsQx(((x4.AAnYcst.U080F) state).eszJ2B0a());
            return;
        }
        if (Intrinsics.areEqual(state, x4.AAnYcst.Lx1jI.eszJ2B0a)) {
            qD9SsQx(CollectionsKt.emptyList());
            return;
        }
        if (Intrinsics.areEqual(state, x4.AAnYcst.NUIvmoc.eszJ2B0a)) {
            xDJjduz();
            return;
        }
        if (state instanceof x4.AAnYcst.W7Cnq5) {
            fqMRXWn();
            VPDNewRecents vPDNewRecentsEYV4OT = eYV4OT();
            List currentList3 = qxaeMne0().getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList3, "getCurrentList(...)");
            b4SuACK(qxaeMne0(), vPDNewRecentsEYV4OT.wbdsoq(currentList3), new Runnable() { // from class: com.paytm.android.pd.tomobilenew.fragments.Gyx10a
                @Override // java.lang.Runnable
                public final void run() {
                    UvR31Td.dNJwzjp3(this.njNibPNp, state);
                }
            });
            return;
        }
        if (state instanceof x4.AAnYcst.Jg4Z0Io9) {
            List currentList4 = gVPJ4().getCurrentList();
            if (currentList4.isEmpty()) {
                currentList4 = k3ZBqHt3().getCurrentList();
            }
            Intrinsics.checkNotNullExpressionValue(currentList4, "ifEmpty(...)");
            x4.AAnYcst.Jg4Z0Io9 jg4Z0Io9 = (x4.AAnYcst.Jg4Z0Io9) state;
            eYV4OT().dqdxF(currentList4, jg4Z0Io9.eszJ2B0a(), jg4Z0Io9.aXYSYCVY());
            return;
        }
        if (state instanceof x4.AAnYcst.JmXmcSi) {
            fqMRXWn();
            qD9SsQx(((x4.AAnYcst.JmXmcSi) state).eszJ2B0a());
        } else if (state instanceof x4.AAnYcst.Gyx10a) {
            qD9SsQx(((x4.AAnYcst.Gyx10a) state).eszJ2B0a());
        } else {
            if (!(state instanceof x4.AAnYcst.Bv3FS)) {
                throw new NoWhenBranchMatchedException();
            }
            oc8Tbfa((x4.AAnYcst.Bv3FS) state);
        }
    }

    public final void pkC1aPfm() {
        eYV4OT().quq9gmL(oUtADv());
    }

    @Override // com.paytm.android.pd.tomobilenew.adapters.U080F
    public void q621agW(com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR item, int position) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        uwVTjyq();
        MPCChatChannel mpcChatChannel = item.eszJ2B0a().getMpcChatChannel();
        if (!item.eszJ2B0a().getShowVerifiedNameInTitle() || (str = mpcChatChannel.verifiedName) == null) {
            str = mpcChatChannel.channelName;
        }
        com.paytm.android.pd.tomobilenew.fragments.GU39Hcg.zDWsfFRp(this, r4.Bv3FS.MY3jR.Companion.aXYSYCVY(mpcChatChannel, str), eYV4OT().getSearchListConfig().getPulseCategory(), p524r4.U080F.eszJ2B0a.eszJ2B0a(eYV4OT().getSearchListConfig(), !StringsKt.isBlank(eYV4OT().getCurrentQuery())), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), null, 16, null);
    }

    public final void qD9SsQx(List list) {
        if (p497q7.VX4rr.eLbhX59K(requireContext())) {
            vxfwH(this, gVPJ4(), CollectionsKt.emptyList(), null, 2, null);
            vxfwH(this, k3ZBqHt3(), list, null, 2, null);
        } else {
            vxfwH(this, gVPJ4(), list, null, 2, null);
            vxfwH(this, k3ZBqHt3(), CollectionsKt.emptyList(), null, 2, null);
        }
    }

    @Override // com.paytm.android.pd.tomobilenew.adapters.O5Z56VT6
    public void qTUhfZ(final ContactDetail contactDetail) {
        Intrinsics.checkNotNullParameter(contactDetail, "contactDetail");
        eYV4OT().b1ka9("new_vpa");
        dxmdhl6(new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UvR31Td.tfU2Um2C(this.njNibPNp, contactDetail, (Activity) obj);
            }
        });
    }

    public final com.paytm.android.pd.tomobilenew.adapters.W7Cnq5 qxaeMne0() {
        return (com.paytm.android.pd.tomobilenew.adapters.W7Cnq5) this.contactsAdapter.getValue();
    }

    public final void rDW7xvU() {
        vxfwH(this, gVPJ4(), CollectionsKt.emptyList(), null, 2, null);
        vxfwH(this, k3ZBqHt3(), CollectionsKt.emptyList(), null, 2, null);
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    public void rVUZ0kT() {
        super.rVUZ0kT();
        boolean z10 = this.returningFromAppSettings;
        this.returningFromAppSettings = false;
        if (!eYV4OT().aVvcBYIN()) {
            if (z10) {
                zDOLcbc(this, null, 1, null);
                return;
            }
            return;
        }
        mCGnzV2j().pRC4y();
        if (eYV4OT().getIsContactPermissionBlocked()) {
            eYV4OT().jeZdGEk(false);
            VPDNewRecents vPDNewRecentsEYV4OT = eYV4OT();
            androidx.lifecycle.VI3TfJlk lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            vPDNewRecentsEYV4OT.bJqVw(lifecycle);
        }
    }

    public void rqdlQdup(MPCChatChannel channel, boolean isPinned) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        eYV4OT().puVo4fuE(channel);
        eYV4OT().cD2sVQK(isPinned);
        eYV4OT().roOlr();
    }

    public final void uIJsixdt(Function0 andThen) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new JQAVH(activity, andThen, null), 3, null);
    }

    public final void uQYm2Wum() {
        this.concatAdapter = new androidx.recyclerview.widget.W7Cnq5(CollectionsKt.mutableListOf(yhHcx(), xpUQKT(), m4NIP(), gVPJ4(), qxaeMne0(), k3ZBqHt3()));
        RecyclerView recyclerView = ((com.paytm.android.pd.databinding.LNd998w) nZA6mbkU()).gmzPK;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setItemAnimator(this.defaultRVItemAnimator);
        androidx.recyclerview.widget.W7Cnq5 w7Cnq5 = this.concatAdapter;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("concatAdapter");
            w7Cnq5 = null;
        }
        recyclerView.setAdapter(w7Cnq5);
        recyclerView.addItemDecoration(this.sectionLabelSpacingDecoration);
        recyclerView.addOnScrollListener(new W7Cnq5());
        recyclerView.addOnItemTouchListener(new GU39Hcg());
        xpUQKT().qLLw0g(new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UvR31Td.mr1fTNK(this.njNibPNp, (androidx.paging.JQAVH) obj);
            }
        });
    }

    public final void uwVTjyq() {
        com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
        ConstraintLayout constraintLayoutAXYSYCVY = ((com.paytm.android.pd.databinding.LNd998w) nZA6mbkU()).getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutAXYSYCVY, "getRoot(...)");
        hicDZW.q1ORKN(constraintLayoutAXYSYCVY);
    }

    public final void veWbWp(boolean blocked) {
        if (!blocked) {
            rTaR0();
        }
        com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        hicDZW.eszJ2B0a(fragmentActivityRequireActivity, G3.N1vNRFSd.CONTACT_SEARCH_PAGE.getScreenName(), new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UvR31Td.zYX19F2d(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UvR31Td.aNX6Tlo(this.njNibPNp);
            }
        }, new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UvR31Td.qYChtxHu(this.njNibPNp, ((Boolean) obj).booleanValue()));
            }
        });
    }

    public final void vpxfL5() {
        if (eYV4OT().xh7Miikf()) {
            veWbWp(eYV4OT().getIsContactPermissionBlocked());
        }
    }

    public final void xDJjduz() {
        Object systemService = requireContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        com.paytm.android.pd.databinding.VVpVRy vVpVRyELbhX59K = com.paytm.android.pd.databinding.VVpVRy.eLbhX59K((LayoutInflater) systemService);
        Intrinsics.checkNotNullExpressionValue(vVpVRyELbhX59K, "inflate(...)");
        vVpVRyELbhX59K.xINpNt2d.setText(getString(p760z3.VI3TfJlk.pd_error_text_fav_recents, String.valueOf(eYV4OT().vX83xAS8())));
        final PopupWindow popupWindow = new PopupWindow((View) vVpVRyELbhX59K.getRoot(), -1, -1, true);
        popupWindow.showAtLocation(getView(), 17, 0, 0);
        vVpVRyELbhX59K.getRoot().setAnimation(AnimationUtils.loadAnimation(requireContext(), p760z3.W7Cnq5.wallet_payment_retry_shake));
        vVpVRyELbhX59K.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.Jg4Z0Io9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UvR31Td.waq9tYt(popupWindow, view);
            }
        });
        vVpVRyELbhX59K.getRoot().setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.XR9Xco
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return UvR31Td.bJbjytx9(popupWindow, view, motionEvent);
            }
        });
        pI1P8L2(popupWindow);
    }

    public final com.paytm.android.pd.tomobilenew.adapters.N1vNRFSd xpUQKT() {
        return (com.paytm.android.pd.tomobilenew.adapters.N1vNRFSd) this.recentsChannelAdapter.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ydWkWRd(Continuation continuation) {
        LNd998w lNd998w;
        UvR31Td uvR31Td;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objIvfTYNl = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            if (this.recentsFirstEmitLatch.yxejkub()) {
                return Unit.INSTANCE;
            }
            if (eYV4OT().getCurrentQuery().length() > 0) {
                return Unit.INSTANCE;
            }
            if (!eYV4OT().csdTuPIG()) {
                return Unit.INSTANCE;
            }
            long jBxY7oY = eYV4OT().bxY7oY();
            N1vNRFSd n1vNRFSd = new N1vNRFSd(null);
            lNd998w.L$0 = this;
            lNd998w.label = 1;
            objIvfTYNl = kotlinx.coroutines.PxxW8Q1.ivfTYNl(jBxY7oY, n1vNRFSd, lNd998w);
            if (objIvfTYNl == coroutine_suspended) {
                return coroutine_suspended;
            }
            uvR31Td = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uvR31Td = (UvR31Td) lNd998w.L$0;
            ResultKt.throwOnFailure(objIvfTYNl);
        }
        if (((Unit) objIvfTYNl) == null) {
            uvR31Td.recentsFirstEmitLatch.uYRSwDm(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public final p188g4.MY3jR yhHcx() {
        return (p188g4.MY3jR) this.spaceAdapter.getValue();
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    public void yhZm6() {
        p373m4.LNd998w.eszJ2B0a.eLbhX59K();
        eYV4OT().nMgzJAb();
        uIJsixdt(new RFQ3AA8(this));
        f5ULtAb();
    }

    public final void zYSqZs0r(x4.AAnYcst.VVpVRy state) {
        frcMSIWS();
        fqMRXWn();
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.gatedContactsRenderJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        if (eYV4OT().iAHTCl()) {
            this.gatedContactsRenderJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new VVpVRy(state, null), 3, null);
        } else {
            vxfwH(this, qxaeMne0(), CollectionsKt.emptyList(), null, 2, null);
        }
    }

    @Override // com.paytm.android.pd.tomobilenew.adapters.Gyx10a
    public void ziEMq() {
        boolean isContactPermissionBlocked = eYV4OT().getIsContactPermissionBlocked();
        kizXFy().ivfTYNl(new G3.XbU7b(oUtADv().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_CONTACT_ACCESS_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(oUtADv().getParentTabIndex()), p524r4.XbU7b.Companion.eszJ2B0a(isContactPermissionBlocked).getValue(), null, null, null, null, null, lgDOB(), null, 3040, null));
        if (isContactPermissionBlocked) {
            eQ6LSz5a();
        } else {
            veWbWp(false);
        }
    }

    public static final void aI4k8(View view) {
    }
}
