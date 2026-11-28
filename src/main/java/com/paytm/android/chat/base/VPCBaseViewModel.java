package com.paytm.android.chat.base;

import com.paytm.android.chat.base.JQAVH;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 \u0017*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0018B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00018\u00008\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/paytm/android/chat/base/VPCBaseViewModel;", "Lcom/paytm/android/chat/base/JQAVH;", "STATE", "Lcom/paytm/android/chat/base/BaseViewModel;", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "<init>", "(Lcom/paytm/android/chat/AAnYcst;)V", "nextState", "", "mdZSo", "(Lcom/paytm/android/chat/base/JQAVH;)V", "Lio/reactivex/rxjava3/subjects/MY3jR;", "kotlin.jvm.PlatformType", "vo5p9AUA", "Lio/reactivex/rxjava3/subjects/MY3jR;", "_states", "Lio/reactivex/rxjava3/subjects/LNd998w;", "gmzPK", "Lio/reactivex/rxjava3/subjects/LNd998w;", "pRC4y", "()Lio/reactivex/rxjava3/subjects/LNd998w;", "states", "zYD7SXW6", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class VPCBaseViewModel<STATE extends JQAVH> extends BaseViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p269io.reactivex.rxjava3.subjects.LNd998w states;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final p269io.reactivex.rxjava3.subjects.MY3jR _states;
    public static final int xINpNt2d = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCBaseViewModel(com.paytm.android.chat.AAnYcst chatCommunicator) {
        super(chatCommunicator);
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        p269io.reactivex.rxjava3.subjects.MY3jR mY3jRSMxPLer = p269io.reactivex.rxjava3.subjects.MY3jR.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(mY3jRSMxPLer, "create(...)");
        this._states = mY3jRSMxPLer;
        this.states = mY3jRSMxPLer;
    }

    public final void mdZSo(JQAVH nextState) {
        Intrinsics.checkNotNullParameter(nextState, "nextState");
        this._states.onNext(nextState);
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final p269io.reactivex.rxjava3.subjects.LNd998w getStates() {
        return this.states;
    }
}
