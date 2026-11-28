package com.paytm.taskpilot;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/paytm/taskpilot/Task;", "Lcom/paytm/taskpilot/BaseTask;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doTaskInternal", "android-module-taskpilot_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Task extends BaseTask {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Task(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    public abstract Object doTask(Continuation<? super XR9Xco.MY3jR> continuation);

    @Override // com.paytm.taskpilot.BaseTask
    public final Object doTaskInternal(Continuation<? super XR9Xco.MY3jR> continuation) {
        return doTask(continuation);
    }
}
