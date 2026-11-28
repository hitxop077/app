package com.paytm.android.chat.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.AWBQ0Hz;
import com.paytm.android.chat.base.APCComposeBaseActivity;
import com.paytm.android.chat.ui.screen.Ncz6mJ;
import com.paytm.android.chat.viewmodels.VPCContactsSearchVM;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import p217h2.GroupH5Config;
import p217h2.SplitEligibility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001m\b\u0007\u0018\u0000 z2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001{B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\bH\u0015¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0014¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\bH\u0014¢\u0006\u0004\b#\u0010\u0005R\u001b\u0010(\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR+\u0010^\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010\u001c\"\u0004\b]\u0010\nR+\u0010b\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010[\u001a\u0004\b`\u0010\u001c\"\u0004\ba\u0010\nR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001c\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00140g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010kR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001b\u0010u\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010%\u001a\u0004\bs\u0010tR\u0014\u0010y\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010x¨\u0006|"}, d2 = {"Lcom/paytm/android/chat/activity/ChatSearchActivity;", "Lcom/paytm/android/chat/base/APCComposeBaseActivity;", "Lcom/paytm/android/chat/viewmodels/VPCContactsSearchVM;", "LY2/HicDZW;", "<init>", "()V", "", OAuthDataProviderImpl.IS_DARK_MODE, "", "jpIDt", "(Z)V", "pWVfDNv", "jbJcSKo", "aYNvW", "idA9qq", "lCjgB6Qn", "isFromEmbeddedView", "jLPNJQ", "Lcom/paytm/android/chat/contact/N1vNRFSd$AAnYcst;", p497q7.SFMiYa.CONTACT_MSG, "", p497q7.SFMiYa.INTENT_QUERY, "cVesuPTl", "(Lcom/paytm/android/chat/contact/N1vNRFSd$AAnYcst;Ljava/lang/String;)V", "z8FYmQ", "fl0uGCpi", "uvpAZ", "jjhZYMmG", "()Z", "nhkrxQ", "sRtu3PUY", "init", "tEbMphw", "(Landroidx/compose/runtime/SFMiYa;I)V", "onStart", "onDestroy", "xINpNt2d", "Lkotlin/Lazy;", "pShAnnp", "()Lcom/paytm/android/chat/viewmodels/VPCContactsSearchVM;", "viewModel", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "fdmP9GD", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "gmzPK", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vskcqLTQ", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vo5p9AUA", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "LR2/N1vNRFSd;", "pz7TsV", "LR2/N1vNRFSd;", "v8p4FNN", "()LR2/N1vNRFSd;", "setAnalyticsManager", "(LR2/N1vNRFSd;)V", "analyticsManager", "LS2/MY3jR;", "dNE3s", "LS2/MY3jR;", "getSessionManager", "()LS2/MY3jR;", "setSessionManager", "(LS2/MY3jR;)V", "sessionManager", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "i2VlO", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sKXAQ1t", "()Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "setSharedPrefs", "(Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;)V", "sharedPrefs", "Lcom/paytm/android/chat/GU39Hcg;", "zigsCJW", "Lcom/paytm/android/chat/GU39Hcg;", "xcLzV", "()Lcom/paytm/android/chat/GU39Hcg;", "setGenericChatInteractionHelper", "(Lcom/paytm/android/chat/GU39Hcg;)V", "genericChatInteractionHelper", "<set-?>", "ca3iT", "Landroidx/compose/runtime/FjjWA4N;", "nQhc4EwB", "mOqPmzTu", "showCreateGroupButton", "bBHqyf", "gYrer6", "oXeC8", "showCreateSplitButton", "Lh2/AL02fFI;", "xnFvJEz", "Lh2/AL02fFI;", "splitEligibility", "", "cOkM2", "Ljava/util/List;", "chatWhitelistedUsers", "Ljava/lang/String;", "chatContactAccessPrivacyPolicyUrl", "com/paytm/android/chat/activity/ChatSearchActivity$finishBroadcast$1", "ytgMq", "Lcom/paytm/android/chat/activity/ChatSearchActivity$finishBroadcast$1;", "finishBroadcast", "Lh2/XR9Xco;", "lw3QOa", "dJso1", "()Lh2/XR9Xco;", "groupH5Config", "Landroid/content/BroadcastReceiver;", "qLTwSRg", "Landroid/content/BroadcastReceiver;", "mReceiver", "kEFka3", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSearchActivity extends APCComposeBaseActivity<VPCContactsSearchVM, Y2.HicDZW> {

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int nhkrxQ = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N showCreateSplitButton;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public List chatWhitelistedUsers;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N showCreateGroupButton;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public S2.MY3jR sessionManager;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy groupH5Config;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final BroadcastReceiver mReceiver;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String chatContactAccessPrivacyPolicyUrl;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPCContactsSearchVM.class), new RFQ3AA8(this), new Function0() { // from class: com.paytm.android.chat.activity.ANa7XE
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChatSearchActivity.jm5yZfKh(this.njNibPNp);
        }
    }, new LNd998w(null, this));

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public SplitEligibility splitEligibility;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final ChatSearchActivity$finishBroadcast$1 finishBroadcast;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public com.paytm.android.chat.GU39Hcg genericChatInteractionHelper;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatSearchActivity.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChatSearchActivity.this.pWVfDNv();
            ChatSearchActivity.this.jbJcSKo();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.activity.ChatSearchActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(new Intent("finish_contact_search_activity"));
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.paytm.android.chat.activity.ChatSearchActivity$finishBroadcast$1] */
    public ChatSearchActivity() {
        Boolean bool = Boolean.FALSE;
        this.showCreateGroupButton = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.showCreateSplitButton = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.splitEligibility = new SplitEligibility(null, null, null, null, 15, null);
        this.chatWhitelistedUsers = CollectionsKt.emptyList();
        this.chatContactAccessPrivacyPolicyUrl = "";
        this.finishBroadcast = new BroadcastReceiver() { // from class: com.paytm.android.chat.activity.ChatSearchActivity$finishBroadcast$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "finish_contact_search_activity")) {
                    this.eszJ2B0a.finish();
                }
            }
        };
        this.groupH5Config = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.CpUzy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatSearchActivity.pnM8H(this.njNibPNp);
            }
        });
        this.mReceiver = new BroadcastReceiver() { // from class: com.paytm.android.chat.activity.ChatSearchActivity$mReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                this.eszJ2B0a.vo5p9AUA().onLogout();
                this.eszJ2B0a.pShAnnp().mO2eijT();
            }
        };
    }

    public static final Unit d2pAT(ChatSearchActivity chatSearchActivity) {
        chatSearchActivity.pShAnnp().fxjjp3L();
        return Unit.INSTANCE;
    }

    public static final Unit e6J7pX(ChatSearchActivity chatSearchActivity, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        chatSearchActivity.tEbMphw(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit fUgw8K(ChatSearchActivity chatSearchActivity, com.paytm.android.chat.contact.N1vNRFSd.AAnYcst contact, String searchQuery) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        chatSearchActivity.cVesuPTl(contact, searchQuery);
        return Unit.INSTANCE;
    }

    private final void fl0uGCpi() {
        nimiGA().gA0EO(this, this.chatContactAccessPrivacyPolicyUrl);
    }

    public static final Unit j22Ow9vN(ChatSearchActivity chatSearchActivity) {
        chatSearchActivity.uvpAZ();
        return Unit.INSTANCE;
    }

    public static final Unit jMJwZ(ChatSearchActivity chatSearchActivity) {
        chatSearchActivity.pShAnnp().lRish(!p497q7.VX4rr.eLbhX59K(chatSearchActivity));
        return Unit.INSTANCE;
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 jm5yZfKh(ChatSearchActivity chatSearchActivity) {
        return chatSearchActivity.fdmP9GD();
    }

    private final void jpIDt(boolean isDarkMode) {
        int iZ3luKc = com.paytm.android.chat.Bv3FS.z3luKc(this, Kc.AAnYcst.surface4);
        jac3rpKK(iZ3luKc, !isDarkMode);
        unpHX(iZ3luKc, !isDarkMode);
    }

    public static final Unit kZTVc(ChatSearchActivity chatSearchActivity) {
        chatSearchActivity.pShAnnp().lRish(!p497q7.VX4rr.eLbhX59K(chatSearchActivity));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pWVfDNv() {
        this.splitEligibility = njNibPNp().o2Yc6s8();
        this.chatWhitelistedUsers = njNibPNp().zPJpxWz();
        this.chatContactAccessPrivacyPolicyUrl = njNibPNp().aB0u11();
    }

    public static final GroupH5Config pnM8H(ChatSearchActivity chatSearchActivity) {
        return chatSearchActivity.njNibPNp().qLLw0g();
    }

    public static final Unit rpQQ1bZ(ChatSearchActivity chatSearchActivity) {
        chatSearchActivity.fl0uGCpi();
        return Unit.INSTANCE;
    }

    public static final Unit v5dmPkk(ChatSearchActivity chatSearchActivity) {
        chatSearchActivity.jLPNJQ(true);
        return Unit.INSTANCE;
    }

    public static final Unit vuQglJb(ChatSearchActivity chatSearchActivity) {
        chatSearchActivity.idA9qq();
        return Unit.INSTANCE;
    }

    public static final Unit wF4dOnYr(ChatSearchActivity chatSearchActivity) {
        chatSearchActivity.aYNvW();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void x1WJE9FH(ChatSearchActivity chatSearchActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        chatSearchActivity.jLPNJQ(z10);
    }

    private final void z8FYmQ() {
        aedbszp.MY3jR.aXYSYCVY(this).eLbhX59K(this.finishBroadcast, new IntentFilter("finish_contact_search_activity"));
    }

    public final void aYNvW() {
        lCjgB6Qn();
        v8p4FNN().rjljd6i("contact-screen", R2.W7Cnq5.SPLIT_BILL_CTA_CLICK, com.paytm.android.chat.activity.groups.Q5YIo.NEW_CHAT.getTitle(), String.valueOf(vo5p9AUA().zPJpxWz()));
    }

    public final void cVesuPTl(com.paytm.android.chat.contact.N1vNRFSd.AAnYcst contact, String query) {
        if (contact.eLbhX59K().length() > 0) {
            com.paytm.android.chat.GU39Hcg.nyeBEo(xcLzV(), this, contact.eszJ2B0a(), contact.eLbhX59K(), contact.zDWsfFRp(), false, 16, null);
            if (!p497q7.IJQvNt.aXYSYCVY(query)) {
                v8p4FNN().rjljd6i("contact-screen", R2.W7Cnq5.SEARCH_RESULT_CLICK, query, String.valueOf(query.length()));
            }
            finish();
        }
    }

    public final GroupH5Config dJso1() {
        return (GroupH5Config) this.groupH5Config.getValue();
    }

    public final boolean gYrer6() {
        return ((Boolean) this.showCreateSplitButton.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.managers.syncing.MY3jR gmzPK() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    public final void idA9qq() {
        v8p4FNN().rjljd6i("chat-home-screen", R2.W7Cnq5.GROUP_CREATION_START_CLICK, new String[0]);
        lCjgB6Qn();
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public void init() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), p310k3.MY3jR.aXYSYCVY(), null, new AAnYcst(null), 2, null);
        z8FYmQ();
    }

    public final void jLPNJQ(boolean isFromEmbeddedView) {
        if (isFromEmbeddedView) {
            v8p4FNN().rjljd6i("chat-home-screen", R2.W7Cnq5.CONTACT_ACCESS_CLICK, new String[0]);
        }
        p126e3.RFQ3AA8.eLbhX59K(this, "contact-screen", new Function0() { // from class: com.paytm.android.chat.activity.LzHtV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatSearchActivity.d2pAT(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.chat.activity.IvVqPzQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatSearchActivity.kZTVc(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.chat.activity.IDClkQ0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatSearchActivity.jMJwZ(this.njNibPNp);
            }
        });
    }

    public final void jbJcSKo() {
        boolean zContains = this.chatWhitelistedUsers.contains(sKXAQ1t().eImdmIyv());
        boolean z10 = true;
        mOqPmzTu(zContains || this.splitEligibility.canUserSeeGroups(sKXAQ1t().eImdmIyv()));
        if (!zContains && !this.splitEligibility.canUserSeeSplitOnNewChat(sKXAQ1t().eImdmIyv())) {
            z10 = false;
        }
        oXeC8(z10);
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public boolean jjhZYMmG() {
        return true;
    }

    public final void lCjgB6Qn() {
        String createSplitUrl = dJso1().getCreateSplitUrl();
        String aid = dJso1().getAid();
        if (createSplitUrl == null || aid == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("sParams", com.paytm.android.chat.utils.PGzD6265.aXYSYCVY(njNibPNp().fIz14cTt()));
        nimiGA().bsO5Vo(this, aid, createSplitUrl, bundle, false);
    }

    public final void mOqPmzTu(boolean z10) {
        this.showCreateGroupButton.setValue(Boolean.valueOf(z10));
    }

    public final boolean nQhc4EwB() {
        return ((Boolean) this.showCreateGroupButton.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void nhkrxQ() {
        super.nhkrxQ();
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        jpIDt(boolAkPTh9t.booleanValue());
    }

    public final void oXeC8(boolean z10) {
        this.showCreateSplitButton.setValue(Boolean.valueOf(z10));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        aedbszp.MY3jR.aXYSYCVY(this).osx7Pl0E(this.finishBroadcast);
        super.onDestroy();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (p497q7.VX4rr.eLbhX59K(this)) {
            pShAnnp().lRish(false);
            pShAnnp().mO2eijT();
        } else {
            pShAnnp().lRish(true);
            x1WJE9FH(this, false, 1, null);
        }
    }

    public VPCContactsSearchVM pShAnnp() {
        return (VPCContactsSearchVM) this.viewModel.getValue();
    }

    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sKXAQ1t() {
        com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR = this.sharedPrefs;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPrefs");
        return null;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void sRtu3PUY() {
        N2.MY3jR.eszJ2B0a().fk0tr(this);
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public void tEbMphw(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1120233120);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1120233120, i11, -1, "com.paytm.android.chat.activity.ChatSearchActivity.Compose (ChatSearchActivity.kt:127)");
            }
            VPCContactsSearchVM vPCContactsSearchVMPShAnnp = pShAnnp();
            boolean zNQhc4EwB = nQhc4EwB();
            boolean zGYrer6 = gYrer6();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function2() { // from class: com.paytm.android.chat.activity.PI2oT3rO
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatSearchActivity.fUgw8K(this.njNibPNp, (com.paytm.android.chat.contact.N1vNRFSd.AAnYcst) obj, (String) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function2 function2 = (Function2) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.activity.IGmZk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatSearchActivity.vuQglJb(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function0 function0 = (Function0) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.activity.FtzTzIH2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatSearchActivity.wF4dOnYr(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function0 function1 = (Function0) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q4 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.activity.HUx1xD
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatSearchActivity.v5dmPkk(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            Function0 function3 = (Function0) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q5 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV5 = new Function0() { // from class: com.paytm.android.chat.activity.HTDmd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatSearchActivity.rpQQ1bZ(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            Function0 function4 = (Function0) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q6 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV6 = new Function0() { // from class: com.paytm.android.chat.activity.GJpNs6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatSearchActivity.j22Ow9vN(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            Ncz6mJ.gA0EO(vPCContactsSearchVMPShAnnp, function2, function0, function1, zNQhc4EwB, zGYrer6, function3, function4, (Function0) objSgXstV6, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.activity.EfnyevO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSearchActivity.e6J7pX(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void uvpAZ() {
        v8p4FNN().rjljd6i("contact-screen", R2.W7Cnq5.SEARCH_ICON_CLICK, new String[0]);
    }

    public final R2.N1vNRFSd v8p4FNN() {
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.contact.GU39Hcg vo5p9AUA() {
        com.paytm.android.chat.contact.GU39Hcg gU39Hcg = this.contactsManager;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsManager");
        return null;
    }

    public final com.paytm.android.chat.GU39Hcg xcLzV() {
        com.paytm.android.chat.GU39Hcg gU39Hcg = this.genericChatInteractionHelper;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genericChatInteractionHelper");
        return null;
    }
}
