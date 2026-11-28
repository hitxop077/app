package net.one97.paytm.referral.utility;

import android.content.Context;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements AAnYcst {
    public static final int vo5p9AUA = 8;
    public QLaNltKD njNibPNp;

    /* JADX INFO: renamed from: net.one97.paytm.referral.utility.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C1964MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventCategory;
        final /* synthetic */ ArrayList<String> $labels;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1964MY3jR(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, Continuation<? super C1964MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$eventCategory = str;
            this.$eventAction = str2;
            this.$labels = arrayList;
            this.$screenName = str3;
            this.$verticalId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1964MY3jR(this.$context, this.$eventCategory, this.$eventAction, this.$labels, this.$screenName, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            if (context != null) {
                String str = this.$eventCategory;
                String str2 = this.$eventAction;
                ArrayList<String> arrayList = this.$labels;
                String str3 = this.$screenName;
                String str4 = this.$verticalId;
                net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
                if (hicDZWELbhX59K != null) {
                    hicDZWELbhX59K.sendNewCustomGTMEventsWithMultipleLabel(context, str, str2, arrayList, "", str3, str4);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1964MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(QLaNltKD qLaNltKD) {
        this.njNibPNp = qLaNltKD;
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        QLaNltKD qLaNltKD = this.njNibPNp;
        if (qLaNltKD != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C1964MY3jR(context, str, str2, arrayList, str3, str4, null), 3, null);
        }
    }
}
