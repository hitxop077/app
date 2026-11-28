package M8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class UjGBKKw extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B7egvu f395b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjGBKKw(B7egvu b7egvu, Continuation continuation) {
        super(2, continuation);
        this.f395b = b7egvu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UjGBKKw(this.f395b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new UjGBKKw(this.f395b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f394a;
        SQB1Upd sQB1Upd = null;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            B7egvu b7egvu = this.f395b;
            this.f394a = 1;
            int i11 = B7egvu.dNE3s;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eszJ2B0a(), new CWlPQz9u(b7egvu, null), this);
            if (objDUI84 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objDUI84 = Unit.INSTANCE;
            }
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        B7egvu b7egvu2 = this.f395b;
        int i12 = B7egvu.dNE3s;
        b7egvu2.lF33E().dNE3s.setText(b7egvu2.tGEOvI2().getUserDetails().getName());
        b7egvu2.lF33E().i2VlO.setText(b7egvu2.tGEOvI2().getUserDetails().getPhone());
        Context context = b7egvu2.getContext();
        if (context != null) {
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ImageView userIv = b7egvu2.lF33E().pz7TsV;
            Intrinsics.checkNotNullExpressionValue(userIv, "userIv");
            String profile = b7egvu2.tGEOvI2().getUserDetails().getProfile();
            int i13 = S9Hj6Bxi.bank_pps_profile_logout_pps;
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i13);
            Drawable drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i13);
            TextView nameInitialsTv = b7egvu2.lF33E().zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(nameInitialsTv, "nameInitialsTv");
            bankMTPpsUtils.loadProfileImage(userIv, profile, drawableOsx7Pl0E, drawableOsx7Pl0E2, nameInitialsTv, b7egvu2.tGEOvI2().getUserDetails().getName(), b7egvu2.tGEOvI2().getUserDetails().getProfileBgColor(), (128 & 128) != 0 ? null : null);
        }
        this.f395b.d();
        ((ShimmerFrameLayout) this.f395b.vskcqLTQ.getValue()).zDWsfFRp();
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        bankPpsExtensions.gone((ShimmerFrameLayout) this.f395b.vskcqLTQ.getValue());
        RecyclerView appsRv = this.f395b.lF33E().vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(appsRv, "appsRv");
        bankPpsExtensions.show(appsRv);
        B7egvu b7egvu3 = this.f395b;
        SQB1Upd sQB1Upd2 = new SQB1Upd(b7egvu3.fdmP9GD, b7egvu3);
        Intrinsics.checkNotNullParameter(sQB1Upd2, "<set-?>");
        b7egvu3.zYD7SXW6 = sQB1Upd2;
        RecyclerView recyclerView = this.f395b.lF33E().vo5p9AUA;
        SQB1Upd sQB1Upd3 = this.f395b.zYD7SXW6;
        if (sQB1Upd3 != null) {
            sQB1Upd = sQB1Upd3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(sQB1Upd);
        return Unit.INSTANCE;
    }
}
