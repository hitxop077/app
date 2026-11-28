package com.paytm.android.pd.base.viewmodel;

import B3.MY3jR;
import O3.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.JQAVH;
import kotlinx.coroutines.channels.W7Cnq5;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "LB3/MY3jR;", "STATE", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseViewModel;", "LO3/RFQ3AA8;", "communicator", "<init>", "(LO3/RFQ3AA8;)V", "nextState", "", "pRC4y", "(LB3/MY3jR;)V", "Lkotlinx/coroutines/channels/W7Cnq5;", "zYD7SXW6", "Lkotlinx/coroutines/channels/W7Cnq5;", "_states", "Lkotlinx/coroutines/flow/HicDZW;", "xINpNt2d", "Lkotlinx/coroutines/flow/HicDZW;", "n40GqHTQ", "()Lkotlinx/coroutines/flow/HicDZW;", "states", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class VPDBaseLegacyViewModel<STATE extends MY3jR> extends VPDBaseViewModel {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final HicDZW states;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final W7Cnq5 _states;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPDBaseLegacyViewModel(RFQ3AA8 communicator) {
        super(communicator);
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        W7Cnq5 w7Cnq5AXYSYCVY = JQAVH.aXYSYCVY(IntCompanionObject.MAX_VALUE, null, null, 6, null);
        this._states = w7Cnq5AXYSYCVY;
        this.states = Lx1jI.gOqrBax(w7Cnq5AXYSYCVY);
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final HicDZW getStates() {
        return this.states;
    }

    public final void pRC4y(MY3jR nextState) {
        Intrinsics.checkNotNullParameter(nextState, "nextState");
        this._states.eLbhX59K(nextState);
    }
}
