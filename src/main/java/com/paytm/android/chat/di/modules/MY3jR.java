package com.paytm.android.chat.di.modules;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.google.gson.Gson;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {

    /* JADX INFO: renamed from: com.paytm.android.chat.di.modules.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0962MY3jR extends SuspendLambda implements Function2 {
        int label;

        public C0962MY3jR(Continuation<? super C0962MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0962MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List<String> list, Continuation<? super Unit> continuation) {
            return ((C0962MY3jR) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final p644v3.MY3jR aXYSYCVY() {
        return p644v3.MY3jR.zPJpxWz.eszJ2B0a();
    }

    public final Resources eLbhX59K(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        Resources resources = application.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    public final p157f3.MY3jR eszJ2B0a(com.paytm.android.chat.data.repository.RFQ3AA8 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new p157f3.AAnYcst(new C0962MY3jR(null));
    }

    public final Context ivfTYNl(Application application, com.paytm.android.chat.AAnYcst chatCommunicator) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return chatCommunicator.zPJpxWz(applicationContext);
    }

    public final Gson osx7Pl0E() {
        return new Gson();
    }

    public final com.paytm.android.chat.managers.syncing.LNd998w zDWsfFRp() {
        return com.paytm.android.chat.managers.syncing.LNd998w.rjljd6i.eszJ2B0a();
    }
}
