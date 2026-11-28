package com.paytm.android.chat.activity;

import Z1.RXa.UMYqOM;
import android.app.Activity;
import android.content.Intent;
import com.paytm.android.chat.base.APCComposeBaseActivity;
import com.paytm.android.chat.ui.screen.ZDPWXd;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.viewmodels.VPCShareSplit;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 82\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u0004:\u00019B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0015¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u001a\u001a\u00020\b2\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015j\u0002`\u0018H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001b\u00100\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00102R\u0018\u00107\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00102¨\u0006:"}, d2 = {"Lcom/paytm/android/chat/activity/APCShareSplit;", "Lcom/paytm/android/chat/base/APCComposeBaseActivity;", "Lcom/paytm/android/chat/viewmodels/VPCShareSplit;", "LY2/XR9Xco;", "Lcom/paytm/android/chat/base/Lx1jI;", "Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "<init>", "()V", "", "utI2b6", "tEbMphw", "(Landroidx/compose/runtime/SFMiYa;I)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "init", "sRtu3PUY", "onPause", "onResume", "rIHX3", "()Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "Lkotlin/Pair;", "", "Lb3/MY3jR$RFQ3AA8;", "Lcom/paytm/android/chat/viewmodels/ShareSplitBillData;", "result", "rVVCuD", "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "xINpNt2d", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "gmzPK", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "fdmP9GD", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vo5p9AUA", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "vskcqLTQ", "Lkotlin/Lazy;", "dUMDR3", "()Lcom/paytm/android/chat/viewmodels/VPCShareSplit;", "viewModel", "pz7TsV", "Ljava/lang/String;", "messageId", "dNE3s", "channelUrl", "i2VlO", "source", "zigsCJW", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APCShareSplit extends APCComposeBaseActivity<VPCShareSplit, Y2.XR9Xco> implements com.paytm.android.chat.base.Lx1jI {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String channelUrl;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String messageId;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPCShareSplit.class), new com.paytm.android.chat.base.RFQ3AA8(this), new com.paytm.android.chat.base.LNd998w(this), null, 8, null);

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ca3iT = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public AAnYcst() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-235020912, i10, -1, "com.paytm.android.chat.activity.APCShareSplit.Compose.<anonymous> (APCShareSplit.kt:37)");
            }
            ZDPWXd.eImdmIyv(APCShareSplit.this.dUMDR3(), sFMiYa, 0);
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

    /* JADX INFO: renamed from: com.paytm.android.chat.activity.APCShareSplit$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Activity activity, String splitMessageId, String channelUrl, String from) {
            Intrinsics.checkNotNullParameter(splitMessageId, "splitMessageId");
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(from, "from");
            if (activity != null) {
                Intent intent = new Intent(activity, (Class<?>) APCShareSplit.class);
                intent.putExtra("chat_key_message_identifier", splitMessageId);
                intent.putExtra("channelUrl", channelUrl);
                intent.putExtra("navigate_from", from);
                activity.startActivity(intent);
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ APCShareSplit njNibPNp;

            public MY3jR(APCShareSplit aPCShareSplit) {
                this.njNibPNp = aPCShareSplit;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(VPCShareSplit.AAnYcst aAnYcst, Continuation continuation) {
                if (Intrinsics.areEqual(aAnYcst, VPCShareSplit.AAnYcst.MY3jR.eszJ2B0a)) {
                    this.njNibPNp.finish();
                    return Unit.INSTANCE;
                }
                if (!(aAnYcst instanceof VPCShareSplit.AAnYcst.C1062AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                Object objRVVCuD = this.njNibPNp.rVVCuD(((VPCShareSplit.AAnYcst.C1062AAnYcst) aAnYcst).eszJ2B0a(), continuation);
                return objRVVCuD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRVVCuD : Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCShareSplit.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.Qq2TyU2J qq2TyU2JKHUok5hr = APCShareSplit.this.dUMDR3().getShareSplitEvents();
                MY3jR mY3jR = new MY3jR(APCShareSplit.this);
                this.label = 1;
                if (qq2TyU2JKHUok5hr.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit qfNLGfG(APCShareSplit aPCShareSplit, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aPCShareSplit.tEbMphw(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public VPCShareSplit dUMDR3() {
        return (VPCShareSplit) this.viewModel.getValue();
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity, net.one97.paytm.activity.PaytmActivity
    public net.one97.paytm.utils.XaeRKn getSystemBarInsetMode() {
        return net.one97.paytm.utils.XaeRKn.NAVIGATION_BAR;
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

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public void init() {
        jac3rpKK(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.transparent), false);
        androidx.lifecycle.IMpOqqn.eszJ2B0a(this).zDWsfFRp(new RFQ3AA8(null));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        dUMDR3().fxjjp3L(false);
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        dUMDR3().fxjjp3L(true);
    }

    @Override // com.paytm.android.chat.base.Lx1jI
    /* JADX INFO: renamed from: rIHX3, reason: merged with bridge method [inline-methods] */
    public com.paytm.android.chat.viewmodels.ANdw3bYe ixFdeR() {
        String str;
        utI2b6();
        String str2 = this.messageId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageId");
            str2 = null;
            str = null;
        } else {
            str = null;
        }
        com.paytm.android.chat.activity.groups.TPlO3 tPlO3 = com.paytm.android.chat.activity.groups.TPlO3.NONE;
        String str3 = str;
        com.paytm.android.chat.activity.groups.Q5YIo q5YIo = com.paytm.android.chat.activity.groups.Q5YIo.CHAT;
        String str4 = this.channelUrl;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelUrl");
            str4 = str3;
        }
        return new com.paytm.android.chat.viewmodels.ANdw3bYe(str2, tPlO3, q5YIo, null, str4, this.source, null, 72, null);
    }

    public final Object rVVCuD(Pair pair, Continuation continuation) {
        String string;
        String str = (String) pair.component1();
        b3.MY3jR.RFQ3AA8 rfq3aa8 = (b3.MY3jR.RFQ3AA8) pair.component2();
        if (((Y2.XR9Xco) dUMDR3().getState().getValue()).q1ORKN()) {
            string = getString(com.paytm.android.chat.LksRT6.chat_msg_share_split_text_creator, ((Y2.XR9Xco) dUMDR3().getState().getValue()).ivfTYNl());
        } else {
            string = ((Y2.XR9Xco) dUMDR3().getState().getValue()).rjljd6i() ? getString(com.paytm.android.chat.LksRT6.chat_msg_share_split_text_non_creator_masked, ((Y2.XR9Xco) dUMDR3().getState().getValue()).ivfTYNl()) : getString(com.paytm.android.chat.LksRT6.chat_msg_share_split_text_non_creator, ((Y2.XR9Xco) dUMDR3().getState().getValue()).osx7Pl0E(), ((Y2.XR9Xco) dUMDR3().getState().getValue()).ivfTYNl());
        }
        Intrinsics.checkNotNull(string);
        Object objPXVfQS = AppUtilKt.pXVfQS(this, rfq3aa8.eszJ2B0a(), string + " " + str, continuation);
        return objPXVfQS == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPXVfQS : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void sRtu3PUY() {
        N2.MY3jR.eszJ2B0a().qLLw0g(this);
        utI2b6();
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public void tEbMphw(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-67197478);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-67197478, i11, -1, "com.paytm.android.chat.activity.APCShareSplit.Compose (APCShareSplit.kt:35)");
            }
            Xc.XbU7b.zPJpxWz(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-235020912, true, new AAnYcst(), sFMiYaMK94T, 54), sFMiYaMK94T, 54);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.activity.MCUSO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return APCShareSplit.qfNLGfG(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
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

    private final void utI2b6() {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("chat_key_message_identifier")) != null) {
            this.messageId = stringExtra;
            Intent intent2 = getIntent();
            if (intent2 != null && (stringExtra2 = intent2.getStringExtra("channelUrl")) != null) {
                this.channelUrl = stringExtra2;
                Intent intent3 = getIntent();
                if (intent3 != null) {
                    stringExtra3 = intent3.getStringExtra(UMYqOM.exHiatWaNHuyE);
                } else {
                    stringExtra3 = null;
                }
                this.source = stringExtra3;
                return;
            }
            throw new IllegalStateException("'channelUrl' is required");
        }
        throw new IllegalStateException("'chat_key_message_identifier' is required");
    }
}
