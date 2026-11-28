package net.one97.paytm.passbook.uthlisting.data.repo;

import Jg.UthSearchFilterMetaDataModel;
import android.content.Context;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS implements p325ki.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;

        public MY3jR(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (iJRPaytmDataModel instanceof UthSearchFilterMetaDataModel) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                continuation.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, iJRPaytmDataModel, networkCustomError)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof UthSearchFilterMetaDataModel) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel)));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x010a  */
    /* JADX WARN: Code duplicated, block: B:20:0x010c  */
    /* JADX WARN: Code duplicated, block: B:24:0x013d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0171  */
    @Override // p325ki.AAnYcst
    public Object eszJ2B0a(boolean z10, boolean z11, String str, String str2, String str3, ApiRequestPriority apiRequestPriority, Continuation continuation) {
        String str4;
        String str5;
        String str6;
        Object orThrow;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        String strCS1hSU = gTMLoader.cS1hSU();
        if (strCS1hSU != null) {
            strCS1hSU = ((Object) strCS1hSU) + "?client=androidapp";
        }
        if (strCS1hSU != null) {
            strCS1hSU = ((Object) strCS1hSU) + "&pthVersion=103";
        }
        if (!z10 || !z11) {
            if (z10) {
                boolean zAaT6EaG = gTMLoader.aaT6EaG();
                strCS1hSU = ((Object) (((Object) strCS1hSU) + "&type=search,passbookMenu")) + "&activeSearch=" + zAaT6EaG;
            }
            if (z11) {
                boolean zRGuJugJ = gTMLoader.rGuJugJ();
                str5 = ((Object) (((Object) strCS1hSU) + "&type=filter,passbookMenu")) + "&activeFilters=" + zRGuJugJ;
            } else {
                str4 = strCS1hSU;
            }
            Pair pair = TuplesKt.to("Authorization", "{userToken=" + str + "}");
            Pair pair2 = TuplesKt.to("Content-Type", "application/json");
            Pair pair3 = TuplesKt.to("Accept-Encoding", "gzip");
            Pair pair4 = TuplesKt.to("userId", str2);
            if (str3 == null) {
                str6 = "";
            } else {
                str6 = str3;
            }
            HashMap mapHashMapOf = MapsKt.hashMapOf(pair, pair2, pair3, pair4, TuplesKt.to("openSource", str6));
            MY3jR mY3jR = new MY3jR(safeContinuation);
            Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
            CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
            String simpleName = Reflection.getOrCreateKotlinClass(Bv3FS.class).getSimpleName();
            new p597th.RFQ3AA8(applicationContext, str4, methodType, userFacing, simpleName != null ? simpleName : "", new UthSearchFilterMetaDataModel(null, null, null, null, null, null, null, null, null, null, 1023, null), mY3jR).rtsRj(mapHashMapOf).rJCQt16(apiRequestPriority).oZ7qYn();
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return orThrow;
        }
        boolean zAaT6EaG2 = gTMLoader.aaT6EaG();
        boolean zRGuJugJ2 = gTMLoader.rGuJugJ();
        str5 = ((Object) (((Object) (((Object) strCS1hSU) + "&type=search,filter,autoComplete,passbookMenu")) + "&activeSearch=" + zAaT6EaG2)) + "&activeFilters=" + zRGuJugJ2;
        str4 = str5;
        Pair pair5 = TuplesKt.to("Authorization", "{userToken=" + str + "}");
        Pair pair6 = TuplesKt.to("Content-Type", "application/json");
        Pair pair7 = TuplesKt.to("Accept-Encoding", "gzip");
        Pair pair8 = TuplesKt.to("userId", str2);
        if (str3 == null) {
            str6 = "";
        } else {
            str6 = str3;
        }
        HashMap mapHashMapOf2 = MapsKt.hashMapOf(pair5, pair6, pair7, pair8, TuplesKt.to("openSource", str6));
        MY3jR mY3jR2 = new MY3jR(safeContinuation);
        Context applicationContext2 = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        CJRCommonNetworkCall.MethodType methodType2 = CJRCommonNetworkCall.MethodType.GET;
        CJRCommonNetworkCall.UserFacing userFacing2 = CJRCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName2 = Reflection.getOrCreateKotlinClass(Bv3FS.class).getSimpleName();
        new p597th.RFQ3AA8(applicationContext2, str4, methodType2, userFacing2, simpleName2 != null ? simpleName2 : "", new UthSearchFilterMetaDataModel(null, null, null, null, null, null, null, null, null, null, 1023, null), mY3jR2).rtsRj(mapHashMapOf2).rJCQt16(apiRequestPriority).oZ7qYn();
        orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
