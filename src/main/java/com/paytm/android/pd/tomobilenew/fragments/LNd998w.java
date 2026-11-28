package com.paytm.android.pd.tomobilenew.fragments;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Toast;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.ui.platform.ComposeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.android.pd.tobank.states.ComposeList;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p176fn.XDu.zkhTrzmEWKTQ;
import p524r4.CTAConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u009c\u00012\u00020\u0001:\u0004\u009d\u0001\u009e\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u001d\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010!J)\u0010&\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\nJ\u001f\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J-\u00107\u001a\u0004\u0018\u0001062\u0006\u00103\u001a\u0002022\b\u00105\u001a\u0004\u0018\u0001042\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u0002092\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020\b2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0004\bA\u0010BR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010c\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\\\u0010]\u0012\u0004\bb\u0010\u0003\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010k\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010s\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010{\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR0\u0010\u0084\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00020|8B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R1\u0010\u0088\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00020|8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0005\b\u0085\u0001\u0010\u007f\u001a\u0006\b\u0086\u0001\u0010\u0081\u0001\"\u0006\b\u0087\u0001\u0010\u0083\u0001R1\u0010\u008c\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00020|8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0005\b\u0089\u0001\u0010\u007f\u001a\u0006\b\u008a\u0001\u0010\u0081\u0001\"\u0006\b\u008b\u0001\u0010\u0083\u0001R4\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001a2\b\u0010}\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0005\b\u008d\u0001\u0010\u007f\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0005\b\u0090\u0001\u0010\u001fR\u0019\u0010\u0094\u0001\u001a\u00020|8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R'\u0010\u0097\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/fragments/LNd998w;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "Lr4/Bv3FS;", "entry", "", "pulseCategory", "", "b2Rm3GCi", "(Lr4/Bv3FS;Ljava/lang/String;)V", "Landroid/content/Context;", "ctxt", "bbm3Ae8Q", "(Landroid/content/Context;Lr4/Bv3FS;Ljava/lang/String;)V", "Lr4/Bv3FS$AAnYcst;", "kNsovV", "(Lr4/Bv3FS$AAnYcst;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lr4/Bv3FS$MY3jR;", "gPR8wSDL", "(Lr4/Bv3FS$MY3jR;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "zqnm7T", "(Lr4/Bv3FS;)Ljava/util/List;", "l9JoL", "Lkotlin/Function1;", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "cHqesYC", "()Lkotlin/jvm/functions/Function1;", "chatChannel", "nixfT0", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "eLTtT", "()Ljava/lang/String;", "aIDER", "LG3/LNd998w;", "action", "option", "ujRx4Hw0", "(LG3/LNd998w;Ljava/lang/String;Ljava/lang/String;)V", "ii763sXT", "actionText", "wfoNLtWI", "(Ljava/lang/String;Ljava/lang/String;)V", "iQdQxA", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "handler", "r3XKhbvb", "(Lkotlin/jvm/functions/Function1;)V", "LO3/RFQ3AA8;", "njNibPNp", "LO3/RFQ3AA8;", "rVUZ0kT", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "LH3/MY3jR;", "vo5p9AUA", "LH3/MY3jR;", "k5jtefQd", "()LH3/MY3jR;", "setConfigStore", "(LH3/MY3jR;)V", "configStore", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "gmzPK", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "getUtility", "()Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "setUtility", "(Lcom/paytm/android/pd/common/manager/utility/MY3jR;)V", "utility", "Lkotlinx/coroutines/UjGBKKw;", "zYD7SXW6", "Lkotlinx/coroutines/UjGBKKw;", "getDefaultDispatcher", "()Lkotlinx/coroutines/UjGBKKw;", "setDefaultDispatcher", "(Lkotlinx/coroutines/UjGBKKw;)V", "getDefaultDispatcher$annotations", "defaultDispatcher", "Lz3/LNd998w;", "xINpNt2d", "Lz3/LNd998w;", "dtqdTx", "()Lz3/LNd998w;", "setPdRouter", "(Lz3/LNd998w;)V", "pdRouter", "LG3/MY3jR;", "fdmP9GD", "LG3/MY3jR;", "bPMWP", "()LG3/MY3jR;", "setAnalyticsManager", "(LG3/MY3jR;)V", "analyticsManager", "Lcom/paytm/android/pd/tomobilenew/usecase/AL02fFI;", "vskcqLTQ", "Lcom/paytm/android/pd/tomobilenew/usecase/AL02fFI;", "zHXKq7", "()Lcom/paytm/android/pd/tomobilenew/usecase/AL02fFI;", "setSuggestionChannelResolver", "(Lcom/paytm/android/pd/tomobilenew/usecase/AL02fFI;)V", "suggestionChannelResolver", "", "<set-?>", "pz7TsV", "Landroidx/compose/runtime/FjjWA4N;", "oTNo2", "()Z", "yuVF0a", "(Z)V", "favActionRowState", "dNE3s", "verQq", "eeNMl", "favProgressState", "i2VlO", "aDAs2Wj", "o5jRF", "showReminderCta", "zigsCJW", "l67YuttP", "()Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "hKDYFgjB", "localChatChannel", "ca3iT", "Z", "actionPerformed", "bBHqyf", "Lkotlin/jvm/functions/Function1;", "onFavourite", "Lkotlinx/coroutines/IDClkQ0;", "xnFvJEz", "Lkotlinx/coroutines/IDClkQ0;", "channelResolution", "cOkM2", "MY3jR", "AAnYcst", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LNd998w extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int sRtu3PUY = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Function1 onFavourite;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean actionPerformed;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N favProgressState;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public G3.MY3jR analyticsManager;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N showReminderCta;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public O3.RFQ3AA8 communicator;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N favActionRowState = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public H3.MY3jR configStore;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public com.paytm.android.pd.tomobilenew.usecase.AL02fFI suggestionChannelResolver;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public p760z3.LNd998w pdRouter;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 channelResolution;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public kotlinx.coroutines.UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N localChatChannel;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void fhuc3(MPCChatChannel mPCChatChannel);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.gPR8wSDL(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.kNsovV(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1120LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ p524r4.Bv3FS $entry;
        final /* synthetic */ String $pulseCategory;
        final /* synthetic */ Bundle $savedInstanceState;
        int label;
        final /* synthetic */ LNd998w this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1120LNd998w(p524r4.Bv3FS bv3FS, LNd998w lNd998w, String str, Bundle bundle, Continuation<? super C1120LNd998w> continuation) {
            super(2, continuation);
            this.$entry = bv3FS;
            this.this$0 = lNd998w;
            this.$pulseCategory = str;
            this.$savedInstanceState = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1120LNd998w(this.$entry, this.this$0, this.$pulseCategory, this.$savedInstanceState, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            if (r4.this$0.kNsovV((r4.Bv3FS.AAnYcst) r5, r2, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
        
            if (r4.this$0.gPR8wSDL((r4.Bv3FS.MY3jR) r5, r3, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
        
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
                if (r1 == 0) goto L1b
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
                goto L46
            L1b:
                kotlin.ResultKt.throwOnFailure(r5)
                r4.Bv3FS r5 = r4.$entry
                boolean r1 = r5 instanceof r4.Bv3FS.AAnYcst
                if (r1 == 0) goto L33
                com.paytm.android.pd.tomobilenew.fragments.LNd998w r1 = r4.this$0
                r4.Bv3FS$AAnYcst r5 = (r4.Bv3FS.AAnYcst) r5
                java.lang.String r2 = r4.$pulseCategory
                r4.label = r3
                java.lang.Object r5 = com.paytm.android.pd.tomobilenew.fragments.LNd998w.awwDYus(r1, r5, r2, r4)
                if (r5 != r0) goto L46
                goto L45
            L33:
                boolean r1 = r5 instanceof r4.Bv3FS.MY3jR
                if (r1 == 0) goto L56
                com.paytm.android.pd.tomobilenew.fragments.LNd998w r1 = r4.this$0
                r4.Bv3FS$MY3jR r5 = (r4.Bv3FS.MY3jR) r5
                java.lang.String r3 = r4.$pulseCategory
                r4.label = r2
                java.lang.Object r5 = com.paytm.android.pd.tomobilenew.fragments.LNd998w.nZA6mbkU(r1, r5, r3, r4)
                if (r5 != r0) goto L46
            L45:
                return r0
            L46:
                android.os.Bundle r5 = r4.$savedInstanceState
                if (r5 != 0) goto L53
                com.paytm.android.pd.tomobilenew.fragments.LNd998w r5 = r4.this$0
                r4.Bv3FS r0 = r4.$entry
                java.lang.String r1 = r4.$pulseCategory
                com.paytm.android.pd.tomobilenew.fragments.LNd998w.yhZm6(r5, r0, r1)
            L53:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L56:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.fragments.LNd998w.C1120LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1120LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.LNd998w$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final CharSequence aXYSYCVY(Function1 function1, int i10) {
            return (CharSequence) function1.invoke(Integer.valueOf(i10));
        }

        public final String eLbhX59K(List ctas, boolean z10, boolean z11, boolean z12, final Function1 label) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(ctas, "ctas");
            Intrinsics.checkNotNullParameter(label, "label");
            List listJAM6dcNA = com.paytm.android.pd.tomobilenew.compose.ui.I1KGSb0S.jAM6dcNA(ctas, z11, z12);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listJAM6dcNA.iterator();
            while (it2.hasNext()) {
                String cta = ((CTAConfig) it2.next()).getCta();
                if (Intrinsics.areEqual(cta, CTAConfig.FAVOURITE_CTA)) {
                    numValueOf = Integer.valueOf(z10 ? p760z3.VI3TfJlk.pd_new_suggestion_remove_from_favourites : p760z3.VI3TfJlk.pd_new_suggestion_add_to_favourites);
                } else {
                    numValueOf = Intrinsics.areEqual(cta, CTAConfig.REMINDER_CTA) ? Integer.valueOf(p760z3.VI3TfJlk.pd_new_suggestion_set_a_reminder) : null;
                }
                if (numValueOf != null) {
                    arrayList.add(numValueOf);
                }
            }
            return CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LNd998w.Companion.aXYSYCVY(label, ((Integer) obj).intValue());
                }
            }, 30, null);
        }

        public Companion() {
        }

        public final LNd998w zDWsfFRp(p524r4.Bv3FS entry, String str, String longPressSource, String screenName) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(str, zkhTrzmEWKTQ.EJAH);
            Intrinsics.checkNotNullParameter(longPressSource, "longPressSource");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            LNd998w lNd998w = new LNd998w();
            Bundle bundle = new Bundle();
            bundle.putSerializable("long_press_entry", entry);
            bundle.putString("source", str);
            bundle.putString("long_press_source", longPressSource);
            bundle.putString("screen_name", screenName);
            lNd998w.setArguments(bundle);
            return lNd998w;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ p524r4.Bv3FS njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;
        public final /* synthetic */ ComposeView zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ p524r4.Bv3FS njNibPNp;
            public final /* synthetic */ LNd998w vo5p9AUA;
            public final /* synthetic */ ComposeView zYD7SXW6;

            public MY3jR(p524r4.Bv3FS bv3FS, LNd998w lNd998w, String str, ComposeView composeView) {
                this.njNibPNp = bv3FS;
                this.vo5p9AUA = lNd998w;
                this.gmzPK = str;
                this.zYD7SXW6 = composeView;
            }

            public static final Unit dUI84(LNd998w lNd998w) {
                lNd998w.dismiss();
                return Unit.INSTANCE;
            }

            public static final Unit ivfTYNl(LNd998w lNd998w, p524r4.Bv3FS bv3FS, String str) {
                lNd998w.actionPerformed = true;
                lNd998w.b2Rm3GCi(bv3FS, str);
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(LNd998w lNd998w, ComposeView composeView, p524r4.Bv3FS bv3FS, String str) {
                lNd998w.actionPerformed = true;
                Context context = composeView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                lNd998w.bbm3Ae8Q(context, bv3FS, str);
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
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1066282336, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDLongPressSheet.onCreateView.<anonymous>.<anonymous>.<anonymous> (FPDLongPressSheet.kt:192)");
                }
                String name = this.njNibPNp.getName();
                String avatarUrl = this.njNibPNp.getAvatarUrl();
                String initials = this.njNibPNp.getInitials();
                boolean zIsFav = this.njNibPNp.isFav();
                ComposeList.Companion companion = ComposeList.INSTANCE;
                List<CTAConfig> ctas = p524r4.VVpVRy.eszJ2B0a(this.vo5p9AUA.k5jtefQd(), this.njNibPNp).getCtas();
                if (ctas == null) {
                    ctas = CollectionsKt.emptyList();
                }
                ComposeList composeListEszJ2B0a = companion.eszJ2B0a(ctas);
                boolean zOTNo2 = this.vo5p9AUA.oTNo2();
                boolean zVerQq = this.vo5p9AUA.verQq();
                boolean zADAs2Wj = this.vo5p9AUA.aDAs2Wj();
                sFMiYa.rJCQt16(2146799488);
                boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.aNB31q(this.njNibPNp) | sFMiYa.mTWLV(this.gmzPK);
                final LNd998w lNd998w = this.vo5p9AUA;
                final p524r4.Bv3FS bv3FS = this.njNibPNp;
                final String str = this.gmzPK;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LNd998w.N1vNRFSd.MY3jR.ivfTYNl(lNd998w, bv3FS, str);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(2146809590);
                boolean zANB31q2 = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.aNB31q(this.zYD7SXW6) | sFMiYa.aNB31q(this.njNibPNp) | sFMiYa.mTWLV(this.gmzPK);
                final LNd998w lNd998w2 = this.vo5p9AUA;
                final ComposeView composeView = this.zYD7SXW6;
                final p524r4.Bv3FS bv3FS2 = this.njNibPNp;
                final String str2 = this.gmzPK;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LNd998w.N1vNRFSd.MY3jR.osx7Pl0E(lNd998w2, composeView, bv3FS2, str2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function1 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(2146821137);
                boolean zANB31q3 = sFMiYa.aNB31q(this.vo5p9AUA);
                final LNd998w lNd998w3 = this.vo5p9AUA;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.W7Cnq5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LNd998w.N1vNRFSd.MY3jR.dUI84(lNd998w3);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.pd.tomobilenew.compose.ui.I1KGSb0S.qLLw0g(name, avatarUrl, initials, zIsFav, composeListEszJ2B0a, zOTNo2, zVerQq, zADAs2Wj, function0, function1, (Function0) objSgXstV3, sFMiYa, 0, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public N1vNRFSd(p524r4.Bv3FS bv3FS, LNd998w lNd998w, String str, ComposeView composeView) {
            this.njNibPNp = bv3FS;
            this.vo5p9AUA = lNd998w;
            this.gmzPK = str;
            this.zYD7SXW6 = composeView;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(726987917, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDLongPressSheet.onCreateView.<anonymous>.<anonymous> (FPDLongPressSheet.kt:191)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            com.paytm.android.pd.common.compose.ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1066282336, true, new MY3jR(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6), sFMiYa, 54), sFMiYa, 48, 0);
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
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
        public RFQ3AA8(Object obj) {
            super(1, obj, LNd998w.class, "getString", "getString(I)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final String invoke(int i10) {
            return ((LNd998w) this.receiver).getString(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $ctxt;
        final /* synthetic */ p524r4.Bv3FS $entry;
        final /* synthetic */ String $pulseCategory;
        int label;
        final /* synthetic */ LNd998w this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(p524r4.Bv3FS bv3FS, LNd998w lNd998w, String str, Context context, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$entry = bv3FS;
            this.this$0 = lNd998w;
            this.$pulseCategory = str;
            this.$ctxt = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$entry, this.this$0, this.$pulseCategory, this.$ctxt, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p554s4.O5Z56VT6 o5z56vt6ZDWsfFRp;
            r4.PGzD6265.MY3jR item;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Objects.toString(this.$entry);
                LNd998w lNd998w = this.this$0;
                String string = lNd998w.getString(p760z3.VI3TfJlk.pd_new_suggestion_set_a_reminder);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                lNd998w.wfoNLtWI(string, this.$pulseCategory);
                kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.this$0.channelResolution;
                if (iDClkQ0 != null) {
                    this.label = 1;
                    if (iDClkQ0.rrOpSI(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MPCChatChannel mPCChatChannelL67YuttP = this.this$0.l67YuttP();
            if (mPCChatChannelL67YuttP == null || (o5z56vt6ZDWsfFRp = p554s4.AXWzg4r.eszJ2B0a(mPCChatChannelL67YuttP)) == null) {
                p524r4.Bv3FS bv3FS = this.$entry;
                r4.Bv3FS.AAnYcst aAnYcst = bv3FS instanceof r4.Bv3FS.AAnYcst ? (r4.Bv3FS.AAnYcst) bv3FS : null;
                o5z56vt6ZDWsfFRp = (aAnYcst == null || (item = aAnYcst.getItem()) == null) ? null : this.this$0.zHXKq7().zDWsfFRp(item);
            }
            if (o5z56vt6ZDWsfFRp != null) {
                this.this$0.dtqdTx().zDWsfFRp(this.$ctxt, o5z56vt6ZDWsfFRp, this.$pulseCategory);
            } else {
                this.this$0.dtqdTx().ivfTYNl(this.$ctxt, this.$pulseCategory);
            }
            this.this$0.dismiss();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ p524r4.Bv3FS $entry;
        final /* synthetic */ String $pulseCategory;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ LNd998w this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(p524r4.Bv3FS bv3FS, LNd998w lNd998w, String str, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$entry = bv3FS;
            this.this$0 = lNd998w;
            this.$pulseCategory = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = new XbU7b(this.$entry, this.this$0, this.$pulseCategory, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ab, code lost:
        
            if (r8 == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 230
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.fragments.LNd998w.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LNd998w() {
        Boolean bool = Boolean.FALSE;
        this.favProgressState = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.showReminderCta = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.localChatChannel = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    }

    public static /* synthetic */ void egPsQi(LNd998w lNd998w, G3.LNd998w lNd998w2, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        lNd998w.ujRx4Hw0(lNd998w2, str, str2);
    }

    public static final void xUx1Ru(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
    }

    public static final Unit y2LsG(AAnYcst aAnYcst, MPCChatChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        aAnYcst.fhuc3(channel);
        return Unit.INSTANCE;
    }

    public final boolean aDAs2Wj() {
        return ((Boolean) this.showReminderCta.getValue()).booleanValue();
    }

    public final String aIDER() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("screen_name")) == null) ? "" : string;
    }

    public final void b2Rm3GCi(p524r4.Bv3FS entry, String pulseCategory) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(entry, this, pulseCategory, null), 3, null);
    }

    public final G3.MY3jR bPMWP() {
        G3.MY3jR mY3jR = this.analyticsManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public final void bbm3Ae8Q(Context ctxt, p524r4.Bv3FS entry, String pulseCategory) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new W7Cnq5(entry, this, pulseCategory, ctxt, null), 3, null);
    }

    public final Function1 cHqesYC() {
        Function1 function1 = this.onFavourite;
        if (function1 != null) {
            return function1;
        }
        androidx.lifecycle.RkdvoZ parentFragment = getParentFragment();
        final AAnYcst aAnYcst = parentFragment instanceof AAnYcst ? (AAnYcst) parentFragment : null;
        if (aAnYcst == null) {
            fc6oya3h.XbU7b activity = getActivity();
            aAnYcst = activity instanceof AAnYcst ? (AAnYcst) activity : null;
            if (aAnYcst == null) {
                return null;
            }
        }
        return new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LNd998w.y2LsG(aAnYcst, (MPCChatChannel) obj);
            }
        };
    }

    public final p760z3.LNd998w dtqdTx() {
        p760z3.LNd998w lNd998w = this.pdRouter;
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pdRouter");
        return null;
    }

    public final String eLTtT() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("long_press_source")) == null) ? "" : string;
    }

    public final void eeNMl(boolean z10) {
        this.favProgressState.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object gPR8wSDL(r4.Bv3FS.MY3jR mY3jR, String str, Continuation continuation) {
        GU39Hcg gU39Hcg;
        Object objRJCQt16;
        LNd998w lNd998w;
        r4.Bv3FS.MY3jR mY3jR2;
        LNd998w lNd998w2;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object obj = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            O3.RFQ3AA8 rfq3aa8RVUZ0kT = rVUZ0kT();
            String channelUrl = mY3jR.getChannelUrl();
            gU39Hcg.L$0 = this;
            gU39Hcg.L$1 = mY3jR;
            gU39Hcg.L$2 = this;
            gU39Hcg.label = 1;
            objRJCQt16 = rfq3aa8RVUZ0kT.rJCQt16(channelUrl, str, gU39Hcg);
            if (objRJCQt16 == coroutine_suspended) {
                return coroutine_suspended;
            }
            lNd998w = this;
            mY3jR2 = mY3jR;
            lNd998w2 = lNd998w;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lNd998w2 = (LNd998w) gU39Hcg.L$2;
            mY3jR2 = (r4.Bv3FS.MY3jR) gU39Hcg.L$1;
            lNd998w = (LNd998w) gU39Hcg.L$0;
            ResultKt.throwOnFailure(obj);
            objRJCQt16 = ((Result) obj).getValue();
        }
        if (Result.m435isFailureimpl(objRJCQt16)) {
            objRJCQt16 = null;
        }
        lNd998w2.hKDYFgjB((MPCChatChannel) objRJCQt16);
        lNd998w.o5jRF(lNd998w.zqnm7T(mY3jR2).contains(mY3jR2.getCustomType()));
        return Unit.INSTANCE;
    }

    public final void hKDYFgjB(MPCChatChannel mPCChatChannel) {
        this.localChatChannel.setValue(mPCChatChannel);
    }

    public final void iQdQxA(String pulseCategory) {
        egPsQi(this, G3.LNd998w.TO_MOBILE_REVAMP_LONG_PRESS_SHEET_DISMISS, pulseCategory, null, 4, null);
    }

    public final void ii763sXT(p524r4.Bv3FS entry, String pulseCategory) {
        G3.LNd998w lNd998w = G3.LNd998w.TO_MOBILE_REVAMP_LONG_PRESS_SHEET_IMPRESSION;
        Companion companion = INSTANCE;
        List<CTAConfig> ctas = p524r4.VVpVRy.eszJ2B0a(k5jtefQd(), entry).getCtas();
        if (ctas == null) {
            ctas = CollectionsKt.emptyList();
        }
        ujRx4Hw0(lNd998w, pulseCategory, companion.eLbhX59K(ctas, entry.isFav(), oTNo2(), aDAs2Wj(), new RFQ3AA8(this)));
    }

    public final H3.MY3jR k5jtefQd() {
        H3.MY3jR mY3jR = this.configStore;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configStore");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object kNsovV(r4.Bv3FS.AAnYcst aAnYcst, String str, Continuation continuation) {
        HicDZW hicDZW;
        r4.PGzD6265.MY3jR item;
        Object objAXYSYCVY;
        LNd998w lNd998w;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i10 = hicDZW.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i10 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        Object obj = hicDZW.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = hicDZW.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            item = aAnYcst.getItem();
            com.paytm.android.pd.tomobilenew.usecase.AL02fFI aL02fFIZHXKq7 = zHXKq7();
            String deeplink = item.getDeeplink();
            hicDZW.L$0 = this;
            hicDZW.L$1 = aAnYcst;
            hicDZW.L$2 = item;
            hicDZW.label = 1;
            objAXYSYCVY = aL02fFIZHXKq7.aXYSYCVY(deeplink, str, hicDZW);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            lNd998w = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r4.PGzD6265.MY3jR mY3jR = (r4.PGzD6265.MY3jR) hicDZW.L$2;
            r4.Bv3FS.AAnYcst aAnYcst2 = (r4.Bv3FS.AAnYcst) hicDZW.L$1;
            lNd998w = (LNd998w) hicDZW.L$0;
            ResultKt.throwOnFailure(obj);
            Object value = ((Result) obj).getValue();
            item = mY3jR;
            aAnYcst = aAnYcst2;
            objAXYSYCVY = value;
        }
        if (Result.m435isFailureimpl(objAXYSYCVY)) {
            objAXYSYCVY = null;
        }
        lNd998w.hKDYFgjB((MPCChatChannel) objAXYSYCVY);
        if (lNd998w.l67YuttP() == null) {
            lNd998w.yuVF0a(!StringsKt.equals(item.getUserTypeFromDeeplink(), SDKConstants.TYPE_BANK, true));
            lNd998w.o5jRF(true);
        } else {
            List listZqnm7T = lNd998w.zqnm7T(aAnYcst);
            MPCChatChannel mPCChatChannelL67YuttP = lNd998w.l67YuttP();
            lNd998w.o5jRF(CollectionsKt.contains(listZqnm7T, mPCChatChannelL67YuttP != null ? mPCChatChannelL67YuttP.customType : null));
        }
        return Unit.INSTANCE;
    }

    public final MPCChatChannel l67YuttP() {
        return (MPCChatChannel) this.localChatChannel.getValue();
    }

    public final void l9JoL() {
        Toast.makeText(getContext(), getString(p760z3.VI3TfJlk.pd_new_suggestion_action_failed), 0).show();
    }

    public final void nixfT0(MPCChatChannel chatChannel) {
        Function1 function1CHqesYC = cHqesYC();
        if (function1CHqesYC == null) {
            l9JoL();
        } else {
            function1CHqesYC.invoke(chatChannel);
        }
    }

    public final void o5jRF(boolean z10) {
        this.showReminderCta.setValue(Boolean.valueOf(z10));
    }

    public final boolean oTNo2() {
        return ((Boolean) this.favActionRowState.getValue()).booleanValue();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p760z3.RFQ3AA8.eszJ2B0a().nyeBEo(this);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.MY3jR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                LNd998w.xUx1Ru(dialogInterface);
            }
        });
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            Context context = bottomSheetDialog.getContext();
            Intrinsics.checkNotNull(context);
            window.setNavigationBarColor(context.getColor(com.paytm.android.pd.tomobile.W7Cnq5.eTQUrp(context, Kc.AAnYcst.surface3)));
        }
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("long_press_entry") : null;
        p524r4.Bv3FS bv3FS = serializable instanceof p524r4.Bv3FS ? (p524r4.Bv3FS) serializable : null;
        if (bv3FS == null) {
            dismiss();
            return null;
        }
        if (savedInstanceState != null && cHqesYC() == null) {
            dismiss();
            return null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("source")) == null) {
            string = "";
        }
        String str = string;
        this.channelResolution = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new C1120LNd998w(bv3FS, this, str, savedInstanceState, null), 3, null);
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(726987917, true, new N1vNRFSd(bv3FS, this, str, composeView)));
        return composeView;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String string;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.actionPerformed) {
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("source")) == null) {
                string = "";
            }
            iQdQxA(string);
        }
        super.onDismiss(dialog);
    }

    public final void r3XKhbvb(Function1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.onFavourite = handler;
    }

    public final O3.RFQ3AA8 rVUZ0kT() {
        O3.RFQ3AA8 rfq3aa8 = this.communicator;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }

    public final void ujRx4Hw0(G3.LNd998w action, String pulseCategory, String option) {
        bPMWP().ivfTYNl(new G3.XbU7b(pulseCategory, action.getValue(), aIDER(), eLTtT(), option, null, null, null, null, null, null, null, 4064, null));
    }

    public final boolean verQq() {
        return ((Boolean) this.favProgressState.getValue()).booleanValue();
    }

    public final void wfoNLtWI(String actionText, String pulseCategory) {
        ujRx4Hw0(G3.LNd998w.TO_MOBILE_REVAMP_LONG_PRESS_SHEET_CLICK, pulseCategory, actionText);
    }

    public final void yuVF0a(boolean z10) {
        this.favActionRowState.setValue(Boolean.valueOf(z10));
    }

    public final com.paytm.android.pd.tomobilenew.usecase.AL02fFI zHXKq7() {
        com.paytm.android.pd.tomobilenew.usecase.AL02fFI aL02fFI = this.suggestionChannelResolver;
        if (aL02fFI != null) {
            return aL02fFI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("suggestionChannelResolver");
        return null;
    }

    public final List zqnm7T(p524r4.Bv3FS entry) {
        List<String> reminderCustomTypes = p524r4.VVpVRy.eszJ2B0a(k5jtefQd(), entry).getReminderCustomTypes();
        return reminderCustomTypes == null ? CollectionsKt.emptyList() : reminderCustomTypes;
    }
}
