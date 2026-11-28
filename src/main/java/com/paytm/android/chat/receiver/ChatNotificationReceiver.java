package com.paytm.android.chat.receiver;

import R2.N1vNRFSd;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.notification.RFQ3AA8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/paytm/android/chat/receiver/ChatNotificationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "eszJ2B0a", "Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "chatNotificationHelper", "LR2/N1vNRFSd;", "aXYSYCVY", "LR2/N1vNRFSd;", "analyticsManager", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "eLbhX59K", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sharedPrefs", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "zDWsfFRp", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "repository", "Lkotlinx/coroutines/QLaNltKD;", "ivfTYNl", "Lkotlinx/coroutines/QLaNltKD;", "scope", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatNotificationReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public RFQ3AA8 chatNotificationHelper;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final QLaNltKD scope = YcaGN.eszJ2B0a(p310k3.MY3jR.eszJ2B0a());

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Intent $intent;
        int label;
        final /* synthetic */ ChatNotificationReceiver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, ChatNotificationReceiver chatNotificationReceiver, Intent intent, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = chatNotificationReceiver;
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.this$0, this.$intent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                AppUtilKt.hOK23P5(application);
                this.this$0.chatNotificationHelper = N2.MY3jR.eszJ2B0a().jAM6dcNA();
                this.this$0.analyticsManager = N2.MY3jR.eszJ2B0a().osx7Pl0E();
                this.this$0.sharedPrefs = N2.MY3jR.eszJ2B0a().mK94T();
                this.this$0.repository = N2.MY3jR.eszJ2B0a().nyeBEo();
            }
            Intent intent = this.$intent;
            if (intent != null) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Lx1jI.zDWsfFRp(this.scope, null, null, new MY3jR(context, this, intent, null), 3, null);
    }
}
