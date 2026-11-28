package net.one97.storefront.client.internal;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.PriorityQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\rJ\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u000bJ\u001a\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010\u0012R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006\""}, d2 = {"Lnet/one97/storefront/client/internal/SFAdapterManager;", "", "<init>", "()V", "taskSet", "Ljava/util/HashSet;", "Lnet/one97/storefront/client/internal/Task;", "Lkotlin/collections/HashSet;", "taskQueue", "Ljava/util/PriorityQueue;", "isTaskRunning", "", "taskCallback", "Lnet/one97/storefront/client/internal/SFAdapterManager$TaskCallback;", "isEnabled", "isOnHold", "isWalkthroughRunning", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "addTask", "", "task", "setTaskCallback", "callback", "runTask", "onTaskComplete", "setWalkthroughEnabledValue", "value", "logD", Item.KEY_TAG, "msg", "TaskCallback", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFAdapterManager {
    public static final int $stable = 8;
    private String TAG;
    private boolean isEnabled;
    private boolean isOnHold;
    private boolean isTaskRunning;
    private boolean isWalkthroughRunning;
    private TaskCallback taskCallback;
    private final PriorityQueue<Task> taskQueue;
    private final HashSet<Task> taskSet = new HashSet<>();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\b"}, d2 = {"Lnet/one97/storefront/client/internal/SFAdapterManager$TaskCallback;", "", "onStartTask", "", "task", "Lnet/one97/storefront/client/internal/Task;", "onTaskComplete", "Lkotlin/Function0;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface TaskCallback {
        void onStartTask(Task task, Function0<Unit> onTaskComplete);
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFAdapterManager$runTask$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, SFAdapterManager.class, "onTaskComplete", "onTaskComplete()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((SFAdapterManager) this.receiver).onTaskComplete();
        }
    }

    public SFAdapterManager() {
        final Comparator comparator = new Comparator() { // from class: net.one97.storefront.client.internal.SFAdapterManager$special$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues(Integer.valueOf(((Task) t10).getPriority().getValue()), Integer.valueOf(((Task) t11).getPriority().getValue()));
            }
        };
        final Comparator comparatorNullsLast = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
        this.taskQueue = new PriorityQueue<>(new Comparator() { // from class: net.one97.storefront.client.internal.SFAdapterManager$special$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                int iCompare = comparator.compare(t10, t11);
                return iCompare != 0 ? iCompare : comparatorNullsLast.compare(((Task) t11).getPos(), ((Task) t10).getPos());
            }
        });
        this.isEnabled = true;
        this.TAG = SFAdapterManager.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTaskComplete() {
        logD(this.TAG, "onTaskComplete() called");
        this.isTaskRunning = false;
        if (this.isEnabled) {
            runTask();
        }
    }

    private final void runTask() {
        Object view;
        logD(this.TAG, "runTask() called " + this.taskQueue + " SFAdapterManager =  " + this);
        if (this.taskQueue.isEmpty() || this.isOnHold) {
            logD(this.TAG, "runTask() queue is empty or onHold = " + this.isOnHold);
            return;
        }
        if (this.isWalkthroughRunning) {
            Task task = (Task) CollectionsKt.first(this.taskQueue);
            if ((task != null ? task.getPriority() : null) != AdapterUpdatePriority.UPDATE) {
                this.isOnHold = true;
                logD(this.TAG, "runTask() priority is not Update so holding task now, will run after walkthrough ends");
                return;
            }
        }
        logD(this.TAG, "runTask() priority is Update or isWalkthroughRunning = " + this.isWalkthroughRunning + " , so not holding, will run now");
        this.isTaskRunning = true;
        Task taskPoll = this.taskQueue.poll();
        if (taskPoll != null && (view = taskPoll.getView()) != null && (view instanceof View)) {
            this.taskSet.remove(taskPoll);
        }
        if (taskPoll != null) {
            if (taskPoll.getShouldExecute()) {
                TaskCallback taskCallback = this.taskCallback;
                if (taskCallback != null) {
                    taskCallback.onStartTask(taskPoll, new AnonymousClass2(this));
                    return;
                }
                return;
            }
            logD(this.TAG, "runTask() Task is not supposed to execute, so skipping task = " + taskPoll + " , and calling onTaskComplete()");
            onTaskComplete();
        }
    }

    public final void addTask(Task task) {
        Object next;
        Intrinsics.checkNotNullParameter(task, "task");
        Object view = task.getView();
        if (view != null && (view instanceof View)) {
            View view2 = (View) view;
            logD(this.TAG, "addTask() called for view type : " + view2.getType() + " task= " + task + ", priority = " + task.getPriority() + " , cacheResponse = " + view2.isCacheResponse() + " , view= " + view);
            if (this.taskSet.contains(task)) {
                Iterator<T> it2 = this.taskSet.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual((Task) next, task));
                Task task2 = (Task) next;
                if (task2 == null) {
                    logD(this.TAG, "addTask() existing task is null , new Task adding in taskSet");
                    this.taskSet.add(task);
                } else {
                    if (task2.getPriority() == task.getPriority()) {
                        logD(this.TAG, "addTask() called with: task = " + task + ", priority = " + task.getPriority() + " , " + view2.getType() + " " + view + " already added");
                        if (!this.isEnabled || this.isTaskRunning) {
                            return;
                        }
                        runTask();
                        return;
                    }
                    if (task2.getPriority() == AdapterUpdatePriority.REMOVE && task.getPriority() == AdapterUpdatePriority.UPDATE) {
                        task2.setShouldExecute(false);
                        this.taskSet.remove(task2);
                        this.taskSet.add(task);
                        logD(this.TAG, "addTask() adding task = " + task + ", priority = " + task.getPriority() + " , as Existing priority is " + task2.getPriority() + " ");
                    } else {
                        this.taskSet.add(task);
                    }
                }
            } else {
                logD(this.TAG, "addTask() new Task adding in taskSet");
                this.taskSet.add(task);
            }
        }
        logD(this.TAG, "addTask() called with: task = " + task + ", priority = " + task.getPriority());
        this.taskQueue.add(task);
        if (this.isOnHold && AdapterUpdatePriority.UPDATE == task.getPriority()) {
            this.isOnHold = false;
            logD(this.TAG, "addTask() queue was onHold due to walkthrough, but newer task is Update so , marking onHold false");
        }
        boolean z10 = this.isEnabled;
        if (z10 && !this.isTaskRunning) {
            runTask();
            return;
        }
        logD(this.TAG, "addTask() isEnabled = " + z10 + ", isTaskRunning = " + this.isTaskRunning);
    }

    public final void isEnabled(boolean isEnabled) {
        logD(this.TAG, "isEnabled() called with: isEnabled = " + isEnabled);
        this.isEnabled = isEnabled;
        if (!isEnabled || this.isTaskRunning) {
            return;
        }
        runTask();
    }

    public final void setTaskCallback(TaskCallback callback) {
        logD(this.TAG, "setTaskCallback() called with: callback = " + callback);
        this.taskCallback = callback;
    }

    public final void setWalkthroughEnabledValue(boolean value) {
        this.isWalkthroughRunning = value;
        logD(this.TAG, "setWalkthroughEnabledValue() called for value " + value);
        if (value) {
            return;
        }
        this.isOnHold = false;
        runTask();
    }

    public final void logD(String tag, String msg) {
    }
}
