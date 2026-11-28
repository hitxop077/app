package com.paytm.android.pd.tomobilenew.reminders.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.B7egvu;
import androidx.core.view.RNKsLmd;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.pd.common.activities.APDSearchSheet;
import com.paytm.android.pd.common.compose.ZKBAd;
import com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.pd.MPDSearchConfig;
import net.one97.paytm.design.element.PaytmOverflowMenu;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p554s4.O5Z56VT6;
import p760z3.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Ç\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001i\b\u0007\u0018\u0000 \u007f2\u00020\u0001:\u0004\u0080\u0001\u0081\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0019\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010#\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020%¢\u0006\u0004\b)\u0010*R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR+\u0010H\u001a\u00020%2\u0006\u0010C\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010*\"\u0004\bG\u0010(R+\u0010L\u001a\u00020%2\u0006\u0010C\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010*\"\u0004\bK\u0010(R+\u0010P\u001a\u00020%2\u0006\u0010C\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010E\u001a\u0004\bN\u0010*\"\u0004\bO\u0010(R\u001b\u0010V\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b]\u0010S\u001a\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010l\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001b\u0010q\u001a\u00020m8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010S\u001a\u0004\bo\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010|\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010~\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{¨\u0006\u0086\u0001²\u0006\u000e\u0010\u0083\u0001\u001a\u00030\u0082\u00018\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0085\u0001\u001a\u00030\u0084\u00018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/XbU7b;", "Lcom/paytm/android/pd/base/fragment/RFQ3AA8;", "<init>", "()V", "Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/U080F;", GAUtil.EVENT, "", "ii763sXT", "(Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/U080F;)V", "Landroid/view/View;", SFConstants.VIEW, "", "viewHistoryCTAText", "bbm3Ae8Q", "(Landroid/view/View;Ljava/lang/String;)V", "Lu4/MY3jR;", "ctaType", "y2LsG", "(Lu4/MY3jR;)V", "", "index", "bPMWP", "(I)V", "onResume", "onPause", "inject", "ekiPo", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "isActive", "eLTtT", "(Z)V", "dtqdTx", "()Z", "LH3/MY3jR;", "zYD7SXW6", "LH3/MY3jR;", "k5jtefQd", "()LH3/MY3jR;", "setConfigStore", "(LH3/MY3jR;)V", "configStore", "LG3/MY3jR;", "xINpNt2d", "LG3/MY3jR;", "getAnalyticsManager", "()LG3/MY3jR;", "setAnalyticsManager", "(LG3/MY3jR;)V", "analyticsManager", "Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders$RFQ3AA8;", "fdmP9GD", "Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders$RFQ3AA8;", "getVmFactory", "()Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders$RFQ3AA8;", "setVmFactory", "(Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders$RFQ3AA8;)V", "vmFactory", "<set-?>", "vskcqLTQ", "Landroidx/compose/runtime/FjjWA4N;", "aDAs2Wj", "egPsQi", "isInResumedState", "pz7TsV", "verQq", "xUx1Ru", "shouldShowReminders", "dNE3s", "zHXKq7", "b2Rm3GCi", "isTabActive", "Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/XbU7b$AAnYcst;", "i2VlO", "Lkotlin/Lazy;", "rVUZ0kT", "()Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/XbU7b$AAnYcst;", "config", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "zigsCJW", "Lby9d0b1/AAnYcst;", "searchLauncher", "Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders;", "ca3iT", "l67YuttP", "()Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders;", "viewModel", "Lnet/one97/paytm/design/element/PaytmOverflowMenu;", "bBHqyf", "Lnet/one97/paytm/design/element/PaytmOverflowMenu;", "paytmOverflowMenu", "Lw4/LNd998w;", "xnFvJEz", "Lw4/LNd998w;", "menuClickedForReminderData", "com/paytm/android/pd/tomobilenew/reminders/ui/fragment/XbU7b$Lx1jI", "cOkM2", "Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/XbU7b$Lx1jI;", "popupClickListener", "LPc/LNd998w;", "sRtu3PUY", "oTNo2", "()LPc/LNd998w;", "overflowMenuAdapter", "Landroidx/recyclerview/widget/RecyclerView;", "ytgMq", "Landroidx/recyclerview/widget/RecyclerView;", "overflowMenuRecyclerView", "Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/ReminderConfirmationBottomSheet;", "lw3QOa", "Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/ReminderConfirmationBottomSheet;", "deleteConfirmationDialog", "qLTwSRg", "Z", "fireOptedReminderImpressionEvent", "kEFka3", "fireSuggestedImpressionEvent", "nhkrxQ", "AAnYcst", "MY3jR", "Lu4/AAnYcst;", "state", "LM3/N1vNRFSd;", "snackBarEvent", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends com.paytm.android.pd.base.fragment.RFQ3AA8 {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public PaytmOverflowMenu paytmOverflowMenu;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lx1jI popupClickListener;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final FjjWA4N isTabActive;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public VPDReminders.RFQ3AA8 vmFactory;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy config;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean fireSuggestedImpressionEvent;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ReminderConfirmationBottomSheet deleteConfirmationDialog;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final FjjWA4N shouldShowReminders;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean fireOptedReminderImpressionEvent;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy overflowMenuAdapter;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final FjjWA4N isInResumedState;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public G3.MY3jR analyticsManager;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public p674w4.LNd998w menuClickedForReminderData;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public RecyclerView overflowMenuRecyclerView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public H3.MY3jR configStore;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public by9d0b1.AAnYcst searchLauncher;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gzG2nSGx = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends com.paytm.utility.permission.JQAVH {
        public GU39Hcg() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            XbU7b.this.l67YuttP().lfkSI();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ U080F $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(U080F u080f, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$event = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new HicDZW(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDReminders vPDRemindersL67YuttP = XbU7b.this.l67YuttP();
                p674w4.LNd998w lNd998wAXYSYCVY = ((U080F.LNd998w) this.$event).aXYSYCVY();
                this.label = 1;
                if (vPDRemindersL67YuttP.yFlnvGrD(lNd998wAXYSYCVY, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            VPDReminders vPDRemindersL67YuttP2 = XbU7b.this.l67YuttP();
            G3.LNd998w lNd998w = G3.LNd998w.REMINDER_MARK_AS_PAID_CTA_CLICKED;
            String strValueOf = String.valueOf(((U080F.LNd998w) this.$event).eszJ2B0a());
            String strJAM6dcNA = ((U080F.LNd998w) this.$event).aXYSYCVY().jAM6dcNA();
            if (strJAM6dcNA == null) {
                strJAM6dcNA = "Reminder Type not found";
            }
            VPDReminders.mbqfW(vPDRemindersL67YuttP2, lNd998w, strValueOf, null, strJAM6dcNA, XbU7b.this.rVUZ0kT().getSource(), null, null, XbU7b.this.rVUZ0kT().getEventValue(), null, null, 868, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activityContext;
        final /* synthetic */ U080F $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(U080F u080f, FragmentActivity fragmentActivity, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$event = u080f;
            this.$activityContext = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new JQAVH(this.$event, this.$activityContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDReminders vPDRemindersL67YuttP = XbU7b.this.l67YuttP();
                U080F.GU39Hcg gU39Hcg = (U080F.GU39Hcg) this.$event;
                FragmentActivity fragmentActivity = this.$activityContext;
                this.label = 1;
                if (vPDRemindersL67YuttP.ywA25jds(gU39Hcg, fragmentActivity, this) == coroutine_suspended) {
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
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activityContext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(FragmentActivity fragmentActivity, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$activityContext = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new LNd998w(this.$activityContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                O3.RFQ3AA8 rfq3aa8FNlKEW8 = XbU7b.this.fNlKEW8();
                FragmentActivity fragmentActivity = this.$activityContext;
                this.label = 1;
                obj = rfq3aa8FNlKEW8.u4hrVG5i(fragmentActivity, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            O3.RFQ3AA8.MY3jR.aXYSYCVY(XbU7b.this.fNlKEW8(), this.$activityContext, "Length Not Empty -> " + (str.length() > 0), "mt_reminder_screen", "FetchUserName", null, 16, null);
            XbU7b.this.l67YuttP().mam7B(str);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Pc.LNd998w.AAnYcst {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ p674w4.LNd998w njNibPNp;
            public final /* synthetic */ XbU7b vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1124MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ String $recPayId;
                int label;
                final /* synthetic */ XbU7b this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1124MY3jR(XbU7b xbU7b, String str, Continuation<? super C1124MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = xbU7b;
                    this.$recPayId = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1124MY3jR(this.this$0, this.$recPayId, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        VPDReminders vPDRemindersL67YuttP = this.this$0.l67YuttP();
                        String str = this.$recPayId;
                        this.label = 1;
                        if (vPDRemindersL67YuttP.uGNMI(str, this) == coroutine_suspended) {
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
                    return ((C1124MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(p674w4.LNd998w lNd998w, XbU7b xbU7b) {
                this.njNibPNp = lNd998w;
                this.vo5p9AUA = xbU7b;
            }

            public static final Unit dUI84(XbU7b xbU7b) {
                ReminderConfirmationBottomSheet reminderConfirmationBottomSheet = xbU7b.deleteConfirmationDialog;
                if (reminderConfirmationBottomSheet != null) {
                    reminderConfirmationBottomSheet.aXYSYCVY();
                }
                xbU7b.deleteConfirmationDialog = null;
                VPDReminders.mbqfW(xbU7b.l67YuttP(), G3.LNd998w.REMINDER_DELETE_REMINDER_POP_UP_DISMISSED, null, null, null, xbU7b.rVUZ0kT().getSource(), null, null, xbU7b.rVUZ0kT().getEventValue(), null, null, 878, null);
                return Unit.INSTANCE;
            }

            public static final Unit ivfTYNl(p674w4.LNd998w lNd998w, XbU7b xbU7b) {
                String strYxejkub = lNd998w.yxejkub();
                RkdvoZ viewLifecycleOwner = xbU7b.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), Q5YIo.aXYSYCVY(), null, new C1124MY3jR(xbU7b, strYxejkub, null), 2, null);
                ReminderConfirmationBottomSheet reminderConfirmationBottomSheet = xbU7b.deleteConfirmationDialog;
                if (reminderConfirmationBottomSheet != null) {
                    reminderConfirmationBottomSheet.aXYSYCVY();
                }
                xbU7b.deleteConfirmationDialog = null;
                VPDReminders.mbqfW(xbU7b.l67YuttP(), G3.LNd998w.REMINDER_DELETE_REMINDER_POP_UP_OPTION_SELECTED, "Yes, Delete", null, null, xbU7b.rVUZ0kT().getSource(), null, null, xbU7b.rVUZ0kT().getEventValue(), null, null, 876, null);
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(XbU7b xbU7b) {
                ReminderConfirmationBottomSheet reminderConfirmationBottomSheet = xbU7b.deleteConfirmationDialog;
                if (reminderConfirmationBottomSheet != null) {
                    reminderConfirmationBottomSheet.aXYSYCVY();
                }
                xbU7b.deleteConfirmationDialog = null;
                VPDReminders.mbqfW(xbU7b.l67YuttP(), G3.LNd998w.REMINDER_DELETE_REMINDER_POP_UP_OPTION_SELECTED, "Don't Delete", null, null, xbU7b.rVUZ0kT().getSource(), null, null, xbU7b.rVUZ0kT().getEventValue(), null, null, 876, null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1292680931, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.FPDReminders.popupClickListener.<no name provided>.onCustomItemClick.<anonymous>.<anonymous> (FPDReminders.kt:145)");
                }
                p674w4.LNd998w lNd998w = this.njNibPNp;
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(VI3TfJlk.reminder_delete_confirmation, sFMiYa, 0);
                String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(VI3TfJlk.reminder_yes_delete, sFMiYa, 0);
                String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(VI3TfJlk.reminder_don_t_delete, sFMiYa, 0);
                sFMiYa.rJCQt16(-1071921940);
                boolean zMTWLV = sFMiYa.mTWLV(this.njNibPNp) | sFMiYa.aNB31q(this.vo5p9AUA);
                final p674w4.LNd998w lNd998w2 = this.njNibPNp;
                final XbU7b xbU7b = this.vo5p9AUA;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.W7Cnq5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return XbU7b.Lx1jI.MY3jR.ivfTYNl(lNd998w2, xbU7b);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-1071892802);
                boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA);
                final XbU7b xbU7b2 = this.vo5p9AUA;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.GU39Hcg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return XbU7b.Lx1jI.MY3jR.osx7Pl0E(xbU7b2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function1 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-1071872425);
                boolean zANB31q2 = sFMiYa.aNB31q(this.vo5p9AUA);
                final XbU7b xbU7b3 = this.vo5p9AUA;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.HicDZW
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return XbU7b.Lx1jI.MY3jR.dUI84(xbU7b3);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                SFMiYa.eLbhX59K(lNd998w, strAXYSYCVY, strAXYSYCVY2, strAXYSYCVY3, null, function0, function1, (Function0) objSgXstV3, sFMiYa, 0, 16);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
        }

        public Lx1jI() {
        }

        @Override // Pc.LNd998w.AAnYcst
        public void eszJ2B0a(int i10) {
            p674w4.LNd998w lNd998w;
            p674w4.LNd998w lNd998w2;
            XbU7b xbU7b;
            FragmentActivity activity;
            if (i10 == 0) {
                FragmentActivity activity2 = XbU7b.this.getActivity();
                if (activity2 != null && !activity2.isFinishing() && XbU7b.this.isAdded() && (lNd998w = XbU7b.this.menuClickedForReminderData) != null) {
                    XbU7b xbU7b2 = XbU7b.this;
                    String strRtsRj = lNd998w.rtsRj();
                    if (strRtsRj.length() > 0) {
                        xbU7b2.fNlKEW8().osx7Pl0E(activity2, strRtsRj);
                        VPDReminders.mbqfW(xbU7b2.l67YuttP(), G3.LNd998w.REMINDER_KEBAB_MENU_OPTION_SELECTED, "view_history", null, null, xbU7b2.rVUZ0kT().getSource(), null, null, xbU7b2.rVUZ0kT().getEventValue(), null, null, 876, null);
                    }
                }
            } else if (i10 == 1 && (lNd998w2 = XbU7b.this.menuClickedForReminderData) != null && (activity = (xbU7b = XbU7b.this).getActivity()) != null && !activity.isFinishing() && xbU7b.isAdded()) {
                VPDReminders.mbqfW(xbU7b.l67YuttP(), G3.LNd998w.REMINDER_KEBAB_MENU_OPTION_SELECTED, SFConstants.DELETE_ITEM, null, null, xbU7b.rVUZ0kT().getSource(), null, null, xbU7b.rVUZ0kT().getEventValue(), null, null, 876, null);
                xbU7b.deleteConfirmationDialog = new ReminderConfirmationBottomSheet(activity);
                ReminderConfirmationBottomSheet reminderConfirmationBottomSheet = xbU7b.deleteConfirmationDialog;
                if (reminderConfirmationBottomSheet != null) {
                    reminderConfirmationBottomSheet.setCancelable(false);
                }
                ReminderConfirmationBottomSheet reminderConfirmationBottomSheet2 = xbU7b.deleteConfirmationDialog;
                if (reminderConfirmationBottomSheet2 != null) {
                    reminderConfirmationBottomSheet2.setComposable(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1292680931, true, new MY3jR(lNd998w2, xbU7b)));
                }
                ReminderConfirmationBottomSheet reminderConfirmationBottomSheet3 = xbU7b.deleteConfirmationDialog;
                if (reminderConfirmationBottomSheet3 != null) {
                    reminderConfirmationBottomSheet3.zPJpxWz();
                }
                VPDReminders.mbqfW(xbU7b.l67YuttP(), G3.LNd998w.REMINDER_DELETE_REMINDER_POP_UP_SHOWN, null, null, null, xbU7b.rVUZ0kT().getSource(), null, null, xbU7b.rVUZ0kT().getEventValue(), null, null, 878, null);
            }
            PaytmOverflowMenu paytmOverflowMenu = XbU7b.this.paytmOverflowMenu;
            if (paytmOverflowMenu != null) {
                paytmOverflowMenu.yxejkub();
            }
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a(AAnYcst config) {
            Intrinsics.checkNotNullParameter(config, "config");
            com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.zPJpxWz();
            XbU7b xbU7b = new XbU7b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("config", config);
            xbU7b.setArguments(bundle);
            return xbU7b;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ XbU7b this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(XbU7b xbU7b, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = xbU7b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.xUx1Ru(!((p615u4.AAnYcst) this.L$0).osx7Pl0E().isEmpty());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(p615u4.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CWlPQz9u cWlPQz9uN40GqHTQ = XbU7b.this.l67YuttP().getState();
                MY3jR mY3jR = new MY3jR(XbU7b.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(cWlPQz9uN40GqHTQ, mY3jR, this) == coroutine_suspended) {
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
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p615u4.MY3jR.values().length];
            try {
                iArr[p615u4.MY3jR.TOOL_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p615u4.MY3jR.NO_SUGGESTION_PLACE_HOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p615u4.MY3jR.SUGGESTION_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p615u4.MY3jR.FLOATING_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ XbU7b njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1125MY3jR implements Function2 {
                public final /* synthetic */ XbU7b njNibPNp;

                /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b$W7Cnq5$MY3jR$MY3jR$AAnYcst */
                /* JADX INFO: compiled from: Obfuscated */
                public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
                    public AAnYcst(Object obj) {
                        super(1, obj, XbU7b.class, "onUiEvent", "onUiEvent(Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/RemindersUiEvent;)V", 0);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((U080F) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(U080F p10) {
                        Intrinsics.checkNotNullParameter(p10, "p0");
                        ((XbU7b) this.receiver).ii763sXT(p10);
                    }
                }

                /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b$W7Cnq5$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1126MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ QwG7ExJ $state$delegate;
                    int label;
                    final /* synthetic */ XbU7b this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C1126MY3jR(XbU7b xbU7b, QwG7ExJ qwG7ExJ, Continuation<? super C1126MY3jR> continuation) {
                        super(2, continuation);
                        this.this$0 = xbU7b;
                        this.$state$delegate = qwG7ExJ;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C1126MY3jR(this.this$0, this.$state$delegate, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        if (this.this$0.aDAs2Wj()) {
                            if (C1125MY3jR.eLbhX59K(this.$state$delegate).dUI84() && this.this$0.fireOptedReminderImpressionEvent) {
                                this.this$0.fireOptedReminderImpressionEvent = false;
                                VPDReminders.mbqfW(this.this$0.l67YuttP(), G3.LNd998w.SET_REMINDER_IMPRESSIONS, "opted", String.valueOf(C1125MY3jR.eLbhX59K(this.$state$delegate).osx7Pl0E().size()), null, this.this$0.rVUZ0kT().getSource(), null, null, this.this$0.rVUZ0kT().getEventValue(), null, null, 872, null);
                            }
                            if (C1125MY3jR.eLbhX59K(this.$state$delegate).uTIfLNK0() && this.this$0.fireSuggestedImpressionEvent) {
                                this.this$0.fireSuggestedImpressionEvent = false;
                                VPDReminders.mbqfW(this.this$0.l67YuttP(), G3.LNd998w.SET_REMINDER_IMPRESSIONS, "suggested", String.valueOf(RangesKt.coerceAtLeast(C1125MY3jR.eLbhX59K(this.$state$delegate).q1ORKN().size() - 1, 0)), null, this.this$0.rVUZ0kT().getSource(), null, null, this.this$0.rVUZ0kT().getEventValue(), null, null, 872, null);
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((C1126MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b$W7Cnq5$MY3jR$MY3jR$RFQ3AA8 */
                /* JADX INFO: compiled from: Obfuscated */
                public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
                    public RFQ3AA8(Object obj) {
                        super(1, obj, VPDReminders.class, "onVmEvent", "onVmEvent(Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/RemindersVmEvent;)V", 0);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((com.paytm.android.pd.tomobilenew.reminders.viewmodel.MY3jR) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(com.paytm.android.pd.tomobilenew.reminders.viewmodel.MY3jR p10) {
                        Intrinsics.checkNotNullParameter(p10, "p0");
                        ((VPDReminders) this.receiver).pOWyalWZ(p10);
                    }
                }

                public C1125MY3jR(XbU7b xbU7b) {
                    this.njNibPNp = xbU7b;
                }

                public static final p615u4.AAnYcst eLbhX59K(QwG7ExJ qwG7ExJ) {
                    return (p615u4.AAnYcst) qwG7ExJ.getValue();
                }

                public static final M3.N1vNRFSd zDWsfFRp(QwG7ExJ qwG7ExJ) {
                    return (M3.N1vNRFSd) qwG7ExJ.getValue();
                }

                public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1994137659, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.FPDReminders.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FPDReminders.kt:301)");
                    }
                    QwG7ExJ qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(this.njNibPNp.l67YuttP().getState(), null, null, null, sFMiYa, 0, 7);
                    QwG7ExJ qwG7ExJAXYSYCVY = androidx.lifecycle.compose.MY3jR.aXYSYCVY(this.njNibPNp.l67YuttP().getSnackBarEvent(), new M3.N1vNRFSd(null, null, 3, null), null, null, null, sFMiYa, 0, 14);
                    Boolean boolValueOf = Boolean.valueOf(this.njNibPNp.aDAs2Wj());
                    Boolean boolValueOf2 = Boolean.valueOf(eLbhX59K(qwG7ExJELbhX59K).dUI84());
                    Boolean boolValueOf3 = Boolean.valueOf(eLbhX59K(qwG7ExJELbhX59K).uTIfLNK0());
                    sFMiYa.rJCQt16(1264720711);
                    boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp) | sFMiYa.mTWLV(qwG7ExJELbhX59K);
                    XbU7b xbU7b = this.njNibPNp;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new C1126MY3jR(xbU7b, qwG7ExJELbhX59K, null);
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    sFMiYa.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.ivfTYNl(boolValueOf, boolValueOf2, boolValueOf3, (Function2) objSgXstV, sFMiYa, 0);
                    if (this.njNibPNp.aDAs2Wj() || this.njNibPNp.verQq()) {
                        p615u4.AAnYcst aAnYcstELbhX59K = eLbhX59K(qwG7ExJELbhX59K);
                        M3.N1vNRFSd n1vNRFSdZDWsfFRp = zDWsfFRp(qwG7ExJAXYSYCVY);
                        boolean zZHXKq7 = this.njNibPNp.zHXKq7();
                        Object obj = this.njNibPNp;
                        sFMiYa.rJCQt16(1264780881);
                        boolean zANB31q2 = sFMiYa.aNB31q(obj);
                        Object objSgXstV2 = sFMiYa.sgXstV();
                        if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new AAnYcst(obj);
                            sFMiYa.z3luKc(objSgXstV2);
                        }
                        sFMiYa.uYRSwDm();
                        Function1 function1 = (Function1) ((KFunction) objSgXstV2);
                        Object objL67YuttP = this.njNibPNp.l67YuttP();
                        sFMiYa.rJCQt16(1264782714);
                        boolean zANB31q3 = sFMiYa.aNB31q(objL67YuttP);
                        Object objSgXstV3 = sFMiYa.sgXstV();
                        if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new RFQ3AA8(objL67YuttP);
                            sFMiYa.z3luKc(objSgXstV3);
                        }
                        sFMiYa.uYRSwDm();
                        com.paytm.android.pd.tomobilenew.reminders.ui.screen.VI3TfJlk.jdF33N(aAnYcstELbhX59K, n1vNRFSdZDWsfFRp, null, zZHXKq7, function1, (Function1) ((KFunction) objSgXstV3), sFMiYa, 0, 4);
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            public MY3jR(XbU7b xbU7b) {
                this.njNibPNp = xbU7b;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(674340091, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.FPDReminders.onCreateView.<anonymous>.<anonymous>.<anonymous> (FPDReminders.kt:299)");
                }
                LksRT6.eszJ2B0a(com.paytm.android.pd.tobank.ui.IMpOqqn.osx7Pl0E().zDWsfFRp(Boolean.valueOf(this.njNibPNp.rVUZ0kT().isOpenedInTab())), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1994137659, true, new C1125MY3jR(this.njNibPNp), sFMiYa, 54), sFMiYa, HTDmd.rjljd6i | 48);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public W7Cnq5() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1234008146, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.FPDReminders.onCreateView.<anonymous>.<anonymous> (FPDReminders.kt:298)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(674340091, true, new MY3jR(XbU7b.this), sFMiYa, 54), sFMiYa, 48, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b$XbU7b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1127XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activityContext;
        final /* synthetic */ O5Z56VT6 $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1127XbU7b(FragmentActivity fragmentActivity, O5Z56VT6 o5z56vt6, Continuation<? super C1127XbU7b> continuation) {
            super(2, continuation);
            this.$activityContext = fragmentActivity;
            this.$it = o5z56vt6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new C1127XbU7b(this.$activityContext, this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDReminders vPDRemindersL67YuttP = XbU7b.this.l67YuttP();
                FragmentActivity fragmentActivity = this.$activityContext;
                O5Z56VT6 o5z56vt6 = this.$it;
                this.label = 1;
                if (vPDRemindersL67YuttP.xh7Miikf(fragmentActivity, o5z56vt6, this) == coroutine_suspended) {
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
            return ((C1127XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public XbU7b() {
        Boolean bool = Boolean.FALSE;
        this.isInResumedState = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.shouldShowReminders = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.isTabActive = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.config = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.cHqesYC(this.njNibPNp);
            }
        });
        Function0 function0 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.nixfT0(this.njNibPNp);
            }
        };
        this.viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(VPDReminders.class), new com.paytm.android.pd.base.fragment.MY3jR(this), new com.paytm.android.pd.base.fragment.AAnYcst(this, function0), null, 8, null);
        this.popupClickListener = new Lx1jI();
        this.overflowMenuAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.ujRx4Hw0(this.njNibPNp);
            }
        });
        this.fireOptedReminderImpressionEvent = true;
        this.fireSuggestedImpressionEvent = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean aDAs2Wj() {
        return ((Boolean) this.isInResumedState.getValue()).booleanValue();
    }

    public static final AAnYcst cHqesYC(XbU7b xbU7b) {
        Bundle arguments = xbU7b.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("config") : null;
        AAnYcst aAnYcst = serializable instanceof AAnYcst ? (AAnYcst) serializable : null;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        throw new IllegalArgumentException("Startup data is required");
    }

    public static final androidx.core.view.HTDmd iQdQxA(XbU7b xbU7b, View view, androidx.core.view.HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), xbU7b.rVUZ0kT().isOpenedInTab() ? 0 : insets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.aXYSYCVY() | androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn()).zDWsfFRp);
        return insets;
    }

    public static final R3.LNd998w nixfT0(XbU7b xbU7b) {
        return new VPDReminders.MY3jR(xbU7b.rVUZ0kT());
    }

    private final Pc.LNd998w oTNo2() {
        return (Pc.LNd998w) this.overflowMenuAdapter.getValue();
    }

    public static final Pc.LNd998w ujRx4Hw0(XbU7b xbU7b) {
        return new Pc.LNd998w(xbU7b.popupClickListener);
    }

    public static final void wfoNLtWI(XbU7b xbU7b, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            Intent data = result.getData();
            Serializable serializableExtra = data != null ? data.getSerializableExtra("result") : null;
            O5Z56VT6 o5z56vt6 = serializableExtra instanceof O5Z56VT6 ? (O5Z56VT6) serializableExtra : null;
            if (o5z56vt6 == null) {
                com.paytm.android.pd.tomobilenew.reminders.ui.fragment.JQAVH.aXYSYCVY("SearchSelectionType not found", "SearchResult");
                return;
            }
            FragmentActivity activity = xbU7b.getActivity();
            if (activity == null || activity.isFinishing() || !xbU7b.isAdded()) {
                return;
            }
            RkdvoZ viewLifecycleOwner = xbU7b.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, xbU7b.new C1127XbU7b(activity, o5z56vt6, null), 3, null);
        }
    }

    public final void b2Rm3GCi(boolean z10) {
        this.isTabActive.setValue(Boolean.valueOf(z10));
    }

    public final void bPMWP(int index) {
        VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_KEBAB_MENU_CLICKED, String.valueOf(index), null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 876, null);
    }

    public final void bbm3Ae8Q(View view, String viewHistoryCTAText) {
        String str;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || !isAdded()) {
            return;
        }
        if (this.paytmOverflowMenu == null) {
            this.paytmOverflowMenu = new PaytmOverflowMenu.MY3jR(activity).ivfTYNl(3).eszJ2B0a();
            int i10 = p760z3.GU39Hcg.surface1;
            int iMK94T = com.paytm.android.pd.tomobile.W7Cnq5.mK94T(activity, i10);
            int i11 = p760z3.GU39Hcg.textNeutralStrong;
            int iMK94T2 = com.paytm.android.pd.tomobile.W7Cnq5.mK94T(activity, i11);
            int i12 = p760z3.GU39Hcg.paytmTextAppearanceBodySemiBold;
            Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(activity, p760z3.Lx1jI.history);
            if (viewHistoryCTAText == null) {
                String string = activity.getString(VI3TfJlk.pd_reminder_view_history);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                str = string;
            } else {
                str = viewHistoryCTAText;
            }
            Pc.XbU7b xbU7b = new Pc.XbU7b(drawableAXYSYCVY, str, false, Integer.valueOf(iMK94T), Integer.valueOf(iMK94T2), Integer.valueOf(i12), 4, null);
            int iMK94T3 = com.paytm.android.pd.tomobile.W7Cnq5.mK94T(activity, i10);
            int iMK94T4 = com.paytm.android.pd.tomobile.W7Cnq5.mK94T(activity, i11);
            Drawable drawableAXYSYCVY2 = epklhjf.MY3jR.aXYSYCVY(activity, p760z3.Lx1jI.delete);
            String string2 = activity.getString(VI3TfJlk.pd_reminder_delete);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            oTNo2().uTIfLNK0(CollectionsKt.listOf((Object[]) new Pc.XbU7b[]{xbU7b, new Pc.XbU7b(drawableAXYSYCVY2, string2, false, Integer.valueOf(iMK94T3), Integer.valueOf(iMK94T4), Integer.valueOf(i12), 4, null)}));
            PaytmOverflowMenu paytmOverflowMenu = this.paytmOverflowMenu;
            RecyclerView overflowMenuRecyclerView = paytmOverflowMenu != null ? paytmOverflowMenu.getOverflowMenuRecyclerView() : null;
            this.overflowMenuRecyclerView = overflowMenuRecyclerView;
            if (overflowMenuRecyclerView != null) {
                overflowMenuRecyclerView.setAdapter(oTNo2());
            }
        }
        PaytmOverflowMenu paytmOverflowMenu2 = this.paytmOverflowMenu;
        if (paytmOverflowMenu2 != null) {
            paytmOverflowMenu2.setPopupBackground(com.paytm.android.pd.tomobile.W7Cnq5.mK94T(activity, p760z3.GU39Hcg.surface1));
        }
        PaytmOverflowMenu paytmOverflowMenu3 = this.paytmOverflowMenu;
        if (paytmOverflowMenu3 != null) {
            paytmOverflowMenu3.setArrowColor(com.paytm.android.pd.tomobile.W7Cnq5.mK94T(activity, p760z3.GU39Hcg.surface1));
        }
        PaytmOverflowMenu paytmOverflowMenu4 = this.paytmOverflowMenu;
        if (paytmOverflowMenu4 != null) {
            paytmOverflowMenu4.eImdmIyv(view);
        }
    }

    public final boolean dtqdTx() {
        VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_BACK_CTA_CLICKED, null, null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 878, null);
        return false;
    }

    public final void eLTtT(boolean isActive) {
        b2Rm3GCi(isActive);
    }

    public final void egPsQi(boolean z10) {
        this.isInResumedState.setValue(Boolean.valueOf(z10));
    }

    @Override // com.paytm.android.pd.base.fragment.RFQ3AA8
    public void ekiPo() {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && isAdded()) {
            RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new LNd998w(activity, null), 3, null);
            if (Build.VERSION.SDK_INT >= 33 && !com.paytm.utility.permission.VVpVRy.eLbhX59K(activity, "android.permission.POST_NOTIFICATIONS")) {
                l67YuttP().b1ka9();
                VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_ENABLE_NOTIFICATION_BANNER_DISPLAYED, null, null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 878, null);
            }
        }
        RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner2), null, null, new N1vNRFSd(null), 3, null);
    }

    public final void ii763sXT(U080F event) {
        FragmentActivity activity;
        FragmentActivity activity2;
        FragmentActivity activity3;
        FragmentActivity activity4;
        if (event instanceof U080F.N1vNRFSd) {
            U080F.N1vNRFSd n1vNRFSd = (U080F.N1vNRFSd) event;
            this.menuClickedForReminderData = n1vNRFSd.aXYSYCVY();
            bbm3Ae8Q(n1vNRFSd.eLbhX59K(), n1vNRFSd.aXYSYCVY().oyaOvpOs());
            bPMWP(n1vNRFSd.eszJ2B0a());
            return;
        }
        if (Intrinsics.areEqual(event, U080F.MY3jR.eszJ2B0a)) {
            if (Build.VERSION.SDK_INT < 33 || (activity4 = getActivity()) == null || activity4.isFinishing() || !isAdded()) {
                return;
            }
            VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_ALLOW_NOTIFICATION_CTA_CLICKED, null, null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 878, null);
            com.paytm.utility.permission.VVpVRy.dUI84(activity4, "android.permission.POST_NOTIFICATIONS", com.paytm.utility.permission.VVpVRy.MY3jR.DEFAULT, "PAYTM_DISCOVERY", "discovery_reminder", "discovery_reminder", new GU39Hcg(), Boolean.FALSE);
            return;
        }
        by9d0b1.AAnYcst aAnYcst = null;
        if (event instanceof U080F.LNd998w) {
            RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new HicDZW(event, null), 3, null);
            return;
        }
        if (event instanceof U080F.RFQ3AA8) {
            com.paytm.android.pd.tomobilenew.reminders.ui.fragment.JQAVH.eLbhX59K("OnCreateReminderClicked", null, 2, null);
            FragmentActivity activity5 = getActivity();
            if (activity5 == null || activity5.isFinishing() || !isAdded()) {
                return;
            }
            y2LsG(((U080F.RFQ3AA8) event).eszJ2B0a());
            List listBzHsCEa = k5jtefQd().bzHsCEa();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listBzHsCEa, 10));
            Iterator it2 = listBzHsCEa.iterator();
            while (it2.hasNext()) {
                arrayList.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
            }
            MPDSearchConfig mPDSearchConfig = new MPDSearchConfig("mt_reminder_screen", "mt_reminder", CollectionsKt.toHashSet(arrayList), true, getString(VI3TfJlk.pd_new_search_bar_hint_reminder), false, false, null, null, null, false, false, new MPCChatSourceTracker("mt_reminder_screen", CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, null, null, 12, null), rVUZ0kT().getSource(), "", getString(VI3TfJlk.pd_new_search_title_reminder), 2016, null);
            APDSearchSheet.Companion companion = APDSearchSheet.INSTANCE;
            by9d0b1.AAnYcst aAnYcst2 = this.searchLauncher;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchLauncher");
            } else {
                aAnYcst = aAnYcst2;
            }
            companion.eLbhX59K(activity5, mPDSearchConfig, aAnYcst, k5jtefQd().pwNLHN6());
            return;
        }
        if (event instanceof U080F.GU39Hcg) {
            com.paytm.android.pd.tomobilenew.reminders.ui.fragment.JQAVH.eLbhX59K("OnSetReminderClicked", null, 2, null);
            FragmentActivity activity6 = getActivity();
            if (activity6 == null || activity6.isFinishing() || !isAdded()) {
                return;
            }
            RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner2), null, null, new JQAVH(event, activity6, null), 3, null);
            return;
        }
        if (event instanceof U080F.W7Cnq5) {
            com.paytm.android.pd.tomobilenew.reminders.ui.fragment.JQAVH.eLbhX59K("OnPayClicked", null, 2, null);
            U080F.W7Cnq5 w7Cnq5 = (U080F.W7Cnq5) event;
            String strUTIfLNK0 = w7Cnq5.eszJ2B0a().uTIfLNK0();
            if (strUTIfLNK0.length() <= 0 || (activity3 = getActivity()) == null || activity3.isFinishing() || !isAdded()) {
                return;
            }
            fNlKEW8().osx7Pl0E(activity3, strUTIfLNK0);
            VPDReminders vPDRemindersL67YuttP = l67YuttP();
            G3.LNd998w lNd998w = G3.LNd998w.REMINDER_PAY_NOW_CTA_CLICKED;
            String strValueOf = String.valueOf(w7Cnq5.aXYSYCVY());
            String strJAM6dcNA = w7Cnq5.eszJ2B0a().jAM6dcNA();
            if (strJAM6dcNA == null) {
                strJAM6dcNA = "Reminder Type not found";
            }
            VPDReminders.mbqfW(vPDRemindersL67YuttP, lNd998w, strValueOf, null, strJAM6dcNA, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 868, null);
            return;
        }
        if (Intrinsics.areEqual(event, U080F.AAnYcst.eszJ2B0a)) {
            com.paytm.android.pd.tomobilenew.reminders.ui.fragment.JQAVH.eLbhX59K("OnBackPressed", null, 2, null);
            FragmentActivity activity7 = getActivity();
            if (activity7 == null || activity7.isFinishing() || !isAdded()) {
                return;
            }
            activity7.onBackPressed();
            return;
        }
        if (event instanceof U080F.XbU7b) {
            VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_TAPPED, "opted", null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 876, null);
            if (!fNlKEW8().aXYSYCVY("optedRmndrCtaEnabled") || (activity2 = getActivity()) == null) {
                return;
            }
            fNlKEW8().osx7Pl0E(activity2, ((U080F.XbU7b) event).eszJ2B0a());
            return;
        }
        if (!(event instanceof U080F.HicDZW)) {
            throw new NoWhenBranchMatchedException();
        }
        VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_TAPPED, "suggested", null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 876, null);
        if (!fNlKEW8().aXYSYCVY("sgstdRmndrCtaEnabled") || (activity = getActivity()) == null) {
            return;
        }
        fNlKEW8().osx7Pl0E(activity, ((U080F.HicDZW) event).eszJ2B0a());
    }

    @Override // com.paytm.android.pd.base.fragment.RFQ3AA8
    public void inject() {
        p760z3.RFQ3AA8.eszJ2B0a().osx7Pl0E(this);
    }

    public final H3.MY3jR k5jtefQd() {
        H3.MY3jR mY3jR = this.configStore;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configStore");
        return null;
    }

    public final VPDReminders l67YuttP() {
        return (VPDReminders) this.viewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.searchLauncher = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.N1vNRFSd
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                XbU7b.wfoNLtWI(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = LayoutInflater.from(requireContext()).inflate(p760z3.VVpVRy.fpd_reminders, container, false);
        ComposeView composeView = viewInflate != null ? (ComposeView) viewInflate.findViewById(p760z3.Bv3FS.compose_view) : null;
        if (viewInflate != null) {
            B7egvu.oG3PNj(viewInflate.findViewById(p760z3.Bv3FS.compose_view), new RNKsLmd() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.fragment.MY3jR
                @Override // androidx.core.view.RNKsLmd
                public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                    return XbU7b.iQdQxA(this.njNibPNp, view, hTDmd);
                }
            });
        }
        if (composeView != null) {
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1234008146, true, new W7Cnq5()));
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        egPsQi(false);
        eLTtT(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        egPsQi(true);
        l67YuttP().rjEcYLh();
        eLTtT(true);
    }

    public final AAnYcst rVUZ0kT() {
        return (AAnYcst) this.config.getValue();
    }

    public final boolean verQq() {
        return ((Boolean) this.shouldShowReminders.getValue()).booleanValue();
    }

    public final void xUx1Ru(boolean z10) {
        this.shouldShowReminders.setValue(Boolean.valueOf(z10));
    }

    public final void y2LsG(p615u4.MY3jR ctaType) {
        int i10 = RFQ3AA8.eszJ2B0a[ctaType.ordinal()];
        if (i10 == 1) {
            VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_CREATE_REMINDER_TOOLBAR_CTA_CLICKED, null, null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 878, null);
            return;
        }
        if (i10 == 2) {
            VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_CREATE_REMINDER_NO_SUGGESTION_PLACEHOLDER_CTA_CLICKED, null, null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 878, null);
        } else if (i10 == 3) {
            VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_CREATE_REMINDER_SUGGESTION_LIST_CTA_CLICKED, null, null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 878, null);
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            VPDReminders.mbqfW(l67YuttP(), G3.LNd998w.REMINDER_CREATE_REMINDER_FLOATING_CTA_CLICKED, null, null, null, rVUZ0kT().getSource(), null, null, rVUZ0kT().getEventValue(), null, null, 878, null);
        }
    }

    public final boolean zHXKq7() {
        return ((Boolean) this.isTabActive.getValue()).booleanValue();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IJRDataModel {
        public static final int $stable = 0;
        private final String eventValue;
        private final boolean isOpenedInTab;
        private final String source;

        public AAnYcst(boolean z10, String source, String eventValue) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(eventValue, "eventValue");
            this.isOpenedInTab = z10;
            this.source = source;
            this.eventValue = eventValue;
        }

        public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, boolean z10, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = aAnYcst.isOpenedInTab;
            }
            if ((i10 & 2) != 0) {
                str = aAnYcst.source;
            }
            if ((i10 & 4) != 0) {
                str2 = aAnYcst.eventValue;
            }
            return aAnYcst.copy(z10, str, str2);
        }

        public final boolean component1() {
            return this.isOpenedInTab;
        }

        public final String component2() {
            return this.source;
        }

        public final String component3() {
            return this.eventValue;
        }

        public final AAnYcst copy(boolean z10, String source, String eventValue) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(eventValue, "eventValue");
            return new AAnYcst(z10, source, eventValue);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.isOpenedInTab == aAnYcst.isOpenedInTab && Intrinsics.areEqual(this.source, aAnYcst.source) && Intrinsics.areEqual(this.eventValue, aAnYcst.eventValue);
        }

        public final String getEventValue() {
            return this.eventValue;
        }

        public final String getSource() {
            return this.source;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isOpenedInTab) * 31) + this.source.hashCode()) * 31) + this.eventValue.hashCode();
        }

        public final boolean isOpenedInTab() {
            return this.isOpenedInTab;
        }

        public String toString() {
            return "Config(isOpenedInTab=" + this.isOpenedInTab + ", source=" + this.source + ", eventValue=" + this.eventValue + ")";
        }

        public /* synthetic */ AAnYcst(boolean z10, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10, str, str2);
        }
    }
}
