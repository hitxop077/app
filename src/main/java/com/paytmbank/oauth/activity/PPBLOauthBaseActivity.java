package com.paytmbank.oauth.activity;

import android.location.Location;
import android.os.Bundle;
import com.paytmbank.oauth.activity.PPBLOauthBaseActivity;
import com.paytmbank.oauth.utils.OAuthUtils;
import g2e9ul.N1vNRFSd;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.activity.PaytmActivity;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class PPBLOauthBaseActivity extends PaytmActivity {
    public final Lazy njNibPNp = LazyKt.lazy(new Function0() { // from class: r8.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PPBLOauthBaseActivity.z4RQA(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        public final /* synthetic */ Location $location;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Location location, Continuation continuation) {
            super(2, continuation);
            this.$location = location;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PPBLOauthBaseActivity.this.new MY3jR(this.$location, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Lx1jI.tsmgBj0M(PPBLOauthBaseActivity.this, this.$location);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void kbvYIwF(PPBLOauthBaseActivity pPBLOauthBaseActivity, Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        location.getLatitude();
        location.getLongitude();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, pPBLOauthBaseActivity.new MY3jR(location, null), 3, null);
    }

    public static final N1vNRFSd z4RQA(final PPBLOauthBaseActivity pPBLOauthBaseActivity) {
        return new N1vNRFSd() { // from class: r8.VVpVRy
            @Override // g2e9ul.N1vNRFSd
            public final void onLocationChanged(Location location) {
                PPBLOauthBaseActivity.kbvYIwF(this.njNibPNp, location);
            }
        };
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        androidx.appcompat.app.N1vNRFSd.sgXstV(1);
        super.onCreate(bundle);
        OAuthUtils.eszJ2B0a.eszJ2B0a(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        nimiGA();
    }

    public final void nimiGA() {
    }
}
