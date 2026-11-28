package com.paytm.android.pd.tomobilenew.reminders;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.activity.NUIvmoc;
import androidx.activity.UjGBKKw;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.IMpOqqn;
import com.paytm.android.pd.base.activities.APDBase;
import com.paytm.android.pd.tomobilenew.reminders.usecase.ReminderPulseData;
import com.paytm.android.pd.tomobilenew.usecase.ZKBAd;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import p554s4.O5Z56VT6;
import p760z3.Bv3FS;
import p760z3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/reminders/APDReminders;", "Lcom/paytm/android/pd/base/activities/APDBase;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/paytm/android/pd/tomobilenew/usecase/ZKBAd;", "njNibPNp", "Lcom/paytm/android/pd/tomobilenew/usecase/ZKBAd;", "fdmP9GD", "()Lcom/paytm/android/pd/tomobilenew/usecase/ZKBAd;", "setLaunchSetReminderForSelectedChannel", "(Lcom/paytm/android/pd/tomobilenew/usecase/ZKBAd;)V", "launchSetReminderForSelectedChannel", "Lr4/O5Z56VT6;", "vo5p9AUA", "Lkotlin/Lazy;", "xINpNt2d", "()Lr4/O5Z56VT6;", "config", "gmzPK", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APDReminders extends APDBase {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ZKBAd launchSetReminderForSelectedChannel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy config = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APDReminders.gmzPK(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ O5Z56VT6 $selectedChannelType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(O5Z56VT6 o5z56vt6, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$selectedChannelType = o5z56vt6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APDReminders.this.new AAnYcst(this.$selectedChannelType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ZKBAd zKBAdFdmP9GD = APDReminders.this.fdmP9GD();
                APDReminders aPDReminders = APDReminders.this;
                O5Z56VT6 o5z56vt6 = this.$selectedChannelType;
                ReminderPulseData reminderPulseData = new ReminderPulseData(APDReminders.this.xINpNt2d().getSource(), G3.RFQ3AA8.KEY_TO_MOBILE_SUGGESTION_WITHOUT_TABS.getValue());
                this.label = 1;
                if (zKBAdFdmP9GD.eszJ2B0a(aPDReminders, o5z56vt6, reminderPulseData, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.APDReminders$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, p524r4.O5Z56VT6 config) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Intent intent = new Intent(context, (Class<?>) APDReminders.class);
            intent.putExtra("config", config);
            p761z4.MY3jR.eszJ2B0a(intent, context);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final p524r4.O5Z56VT6 gmzPK(APDReminders aPDReminders) {
        Serializable serializableExtra = aPDReminders.getIntent().getSerializableExtra("config");
        p524r4.O5Z56VT6 o5z56vt6 = serializableExtra instanceof p524r4.O5Z56VT6 ? (p524r4.O5Z56VT6) serializableExtra : null;
        if (o5z56vt6 != null) {
            return o5z56vt6;
        }
        throw new IllegalArgumentException("Startup data is required");
    }

    public static final boolean i2VlO(APDReminders aPDReminders, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDReminders.z4RQA();
    }

    public static final boolean xnFvJEz(APDReminders aPDReminders, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDReminders.z4RQA();
    }

    public final ZKBAd fdmP9GD() {
        ZKBAd zKBAd = this.launchSetReminderForSelectedChannel;
        if (zKBAd != null) {
            return zKBAd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launchSetReminderForSelectedChannel");
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti("reminder");
        com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b xbU7b = fragmentIQPti instanceof com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b ? (com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b) fragmentIQPti : null;
        if (xbU7b == null || !xbU7b.dtqdTx()) {
            super.onBackPressed();
        }
    }

    @Override // com.paytm.android.pd.base.activities.APDBase, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        UjGBKKw.MY3jR mY3jR = UjGBKKw.ivfTYNl;
        NUIvmoc.aXYSYCVY(this, mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDReminders.i2VlO(this.njNibPNp, (Resources) obj));
            }
        }), mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDReminders.xnFvJEz(this.njNibPNp, (Resources) obj));
            }
        }));
        super.onCreate(savedInstanceState);
        p760z3.RFQ3AA8.eszJ2B0a().eszJ2B0a(this);
        setContentView(VVpVRy.activity_reminders);
        getSupportFragmentManager().rtsRj().n84TFkA9(Bv3FS.fragment_container, com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b.INSTANCE.eszJ2B0a(new com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b.AAnYcst(false, xINpNt2d().getSource(), G3.RFQ3AA8.KEY_TO_MOBILE_SUGGESTION_WITHOUT_TABS.getValue(), 1, null)), "reminder").qLLw0g();
        try {
            O5Z56VT6 searchSelectionType = xINpNt2d().getSearchSelectionType();
            if (searchSelectionType != null) {
                Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new AAnYcst(searchSelectionType, null), 3, null);
            }
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final p524r4.O5Z56VT6 xINpNt2d() {
        return (p524r4.O5Z56VT6) this.config.getValue();
    }
}
