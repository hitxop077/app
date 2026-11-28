package com.paytm.android.chat.base;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.PxxW8Q1;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.base.BaseViewModel;
import com.paytm.android.chat.utils.AliKj1I;
import com.paytm.android.chat.utils.AppUtilKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH$¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0005J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\u0005J\u001d\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u0005J\u0019\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u001f\u0010\nJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"R\"\u0010(\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00107\u001a\u0002018\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b#\u00104\"\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0014\u0010B\u001a\u00028\u00008$X¤\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u001c\u0010G\u001a\u00020C8 @ X \u000e¢\u0006\f\u001a\u0004\b2\u0010D\"\u0004\bE\u0010FR\u001c\u0010L\u001a\u00020H8 @ X \u000e¢\u0006\f\u001a\u0004\b*\u0010I\"\u0004\bJ\u0010KR\u0011\u0010P\u001a\u00020M8F¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/paytm/android/chat/base/ChatBaseActivity;", "Lcom/paytm/android/chat/base/BaseViewModel;", "VM", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/content/Context;", "context", "", "xnFvJEz", "(Landroid/content/Context;)V", "qLTwSRg", "ytgMq", "sRtu3PUY", "nhkrxQ", "z4RQA", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "i2VlO", "c7YX1WU9", "", "color", "", "isLight", "jac3rpKK", "(IZ)V", "unpHX", "onResume", "base", "attachBaseContext", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "ldrPnFf5", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "njNibPNp", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "fdmP9GD", "setViewModelFactory", "(Landroidx/lifecycle/KpPYc30$RFQ3AA8;)V", "viewModelFactory", "Lo3/RFQ3AA8;", "vo5p9AUA", "Lo3/RFQ3AA8;", "kbvYIwF", "()Lo3/RFQ3AA8;", "setAssistedFieldViewModelFactoryProvider", "(Lo3/RFQ3AA8;)V", "assistedFieldViewModelFactoryProvider", "Lcom/paytm/android/chat/data/MY3jR;", "gmzPK", "Lcom/paytm/android/chat/data/MY3jR;", "()Lcom/paytm/android/chat/data/MY3jR;", "setConfigStore$imsdk_release", "(Lcom/paytm/android/chat/data/MY3jR;)V", "configStore", "Lcom/paytm/android/chat/AAnYcst;", "zYD7SXW6", "Lcom/paytm/android/chat/AAnYcst;", "nimiGA", "()Lcom/paytm/android/chat/AAnYcst;", "setChatCommunicator$imsdk_release", "(Lcom/paytm/android/chat/AAnYcst;)V", "chatCommunicator", "xINpNt2d", "()Lcom/paytm/android/chat/base/BaseViewModel;", "viewModel", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "Landroidx/core/view/PxxW8Q1;", "getWindowInsetsController", "()Landroidx/core/view/PxxW8Q1;", "windowInsetsController", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ChatBaseActivity<VM extends BaseViewModel> extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public com.paytm.android.chat.data.MY3jR configStore;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public KpPYc30.RFQ3AA8 viewModelFactory;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public p434o3.RFQ3AA8 assistedFieldViewModelFactoryProvider;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public com.paytm.android.chat.AAnYcst chatCommunicator;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ ChatBaseActivity<VM> this$0;

        /* JADX INFO: renamed from: com.paytm.android.chat.base.ChatBaseActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0921MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ChatBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0921MY3jR(ChatBaseActivity<VM> chatBaseActivity, Continuation<? super C0921MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = chatBaseActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0921MY3jR c0921MY3jR = new C0921MY3jR(this.this$0, continuation);
                c0921MY3jR.L$0 = obj;
                return c0921MY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Long l10, Continuation<? super Unit> continuation) {
                return ((C0921MY3jR) create(l10, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Long l10 = (Long) this.L$0;
                Long lOsx7Pl0E = this.this$0.vo5p9AUA().osx7Pl0E();
                long jLongValue = lOsx7Pl0E != null ? lOsx7Pl0E.longValue() : 0L;
                if (l10 != null && l10.longValue() > jLongValue) {
                    this.this$0.vo5p9AUA().rjljd6i(l10);
                    this.this$0.vo5p9AUA().onLogout();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ChatBaseActivity<VM> chatBaseActivity, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.this$0 = chatBaseActivity;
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
                kotlinx.coroutines.flow.HicDZW hicDZWSgXstV = kotlinx.coroutines.flow.Lx1jI.sgXstV(AliKj1I.aXYSYCVY(this.this$0.nimiGA().d3penA(), this.this$0.getLifecycle(), null, 2, null), p310k3.MY3jR.aXYSYCVY());
                C0921MY3jR c0921MY3jR = new C0921MY3jR(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWSgXstV, c0921MY3jR, this) == coroutine_suspended) {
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

    private final void xnFvJEz(Context context) {
        try {
            if (com.paytm.android.chat.MY3jR.zDWsfFRp.eLbhX59K()) {
                return;
            }
            AppUtilKt.hOK23P5(context);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context base) {
        try {
            com.paytm.android.chat.AAnYcst aAnYcstETQUrp = N2.MY3jR.eszJ2B0a().eTQUrp();
            Intrinsics.checkNotNull(base);
            base = aAnYcstETQUrp.zPJpxWz(base);
        } catch (Exception unused) {
        }
        super.attachBaseContext(base);
        xnFvJEz(base);
    }

    public abstract void c7YX1WU9();

    public final KpPYc30.RFQ3AA8 fdmP9GD() {
        KpPYc30.RFQ3AA8 rfq3aa8 = this.viewModelFactory;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final PxxW8Q1 getWindowInsetsController() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        return new PxxW8Q1(getWindow(), decorView);
    }

    public abstract com.paytm.android.chat.managers.syncing.MY3jR gmzPK();

    public final void jac3rpKK(int color, boolean isLight) {
        getWindow().setStatusBarColor(color);
        getWindowInsetsController().ivfTYNl(isLight);
    }

    public final p434o3.RFQ3AA8 kbvYIwF() {
        p434o3.RFQ3AA8 rfq3aa8 = this.assistedFieldViewModelFactoryProvider;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assistedFieldViewModelFactoryProvider");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final KpPYc30.RFQ3AA8 ldrPnFf5() {
        return this instanceof Lx1jI ? new p434o3.AAnYcst(kbvYIwF(), ((Lx1jI) this).ixFdeR()) : fdmP9GD();
    }

    public final com.paytm.android.chat.AAnYcst nimiGA() {
        com.paytm.android.chat.AAnYcst aAnYcst = this.chatCommunicator;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chatCommunicator");
        return null;
    }

    public final com.paytm.android.chat.data.MY3jR njNibPNp() {
        com.paytm.android.chat.data.MY3jR mY3jR = this.configStore;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configStore");
        return null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        z4RQA();
        super.onCreate(savedInstanceState);
        i2VlO();
        if (!com.paytm.android.chat.MY3jR.zDWsfFRp.eLbhX59K()) {
            xnFvJEz(this);
        }
        AppUtilKt.htsFy(this, null, 2, null);
        qLTwSRg();
        sRtu3PUY();
        c7YX1WU9();
        nhkrxQ();
        ytgMq();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        gmzPK().jAM6dcNA();
    }

    public final void qLTwSRg() {
        jac3rpKK(fc6oya3h.RFQ3AA8.eLbhX59K(this, NUIvmoc.white), true);
    }

    public abstract void sRtu3PUY();

    public final void unpHX(int color, boolean isLight) {
        getWindow().setNavigationBarColor(color);
        getWindowInsetsController().zDWsfFRp(isLight);
    }

    public abstract com.paytm.android.chat.contact.GU39Hcg vo5p9AUA();

    public abstract BaseViewModel xINpNt2d();

    public final void ytgMq() {
        IMpOqqn.eszJ2B0a(this).zDWsfFRp(new MY3jR(this, null));
    }

    public void i2VlO() {
    }

    public void nhkrxQ() {
    }

    public void z4RQA() {
    }
}
