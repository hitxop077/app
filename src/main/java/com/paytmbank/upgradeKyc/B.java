package com.paytmbank.upgradeKyc;

import S8.Kuh1mAB7;
import S8.W7Cnq5;
import X7.KycOrderSummaryModel;
import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class B extends Q5YIo {
    public final S8.MY3jR njNibPNp;
    public final AfGFIA vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2147a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f2149c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation continuation) {
            super(2, continuation);
            this.f2149c = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return B.this.new MY3jR(this.f2149c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KycOrderSummaryModel kycOrderSummaryModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f2147a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                S8.MY3jR mY3jRHdY4U1I = B.this.hdY4U1I();
                String str = this.f2149c;
                this.f2147a = 1;
                obj = mY3jRHdY4U1I.aXYSYCVY(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) obj;
            if (kuh1mAB7.eLbhX59K() == W7Cnq5.SUCCESS && (kycOrderSummaryModel = (KycOrderSummaryModel) kuh1mAB7.eszJ2B0a()) != null) {
                B b10 = B.this;
                String created_at = kycOrderSummaryModel.getCreated_at();
                kycOrderSummaryModel.setCreated_at(created_at != null ? b10.n40GqHTQ(created_at) : null);
            }
            B.this.vo5p9AUA.setValue(kuh1mAB7);
            return Unit.INSTANCE;
        }
    }

    public B(Application application, S8.MY3jR kycRepository) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(kycRepository, "kycRepository");
        this.njNibPNp = kycRepository;
        this.vo5p9AUA = new AfGFIA();
    }

    public final S8.MY3jR hdY4U1I() {
        return this.njNibPNp;
    }

    public final void mdZSo(String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(orderId, null), 3, null);
    }

    public final String n40GqHTQ(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            Date date = simpleDateFormat.parse(str);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("h:mm a, d MMM y");
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone(SFMiYa.INDIAN_TIME_ZONE));
            String str2 = date != null ? simpleDateFormat2.format(date) : str;
            Intrinsics.checkNotNull(str2);
            return str2;
        } catch (Exception e10) {
            e10.getMessage();
            return str;
        }
    }

    public final ZKBAd pRC4y() {
        return this.vo5p9AUA;
    }
}
