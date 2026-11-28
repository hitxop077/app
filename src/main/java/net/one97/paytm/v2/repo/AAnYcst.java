package net.one97.paytm.v2.repo;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.RedirectTrail;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.Lx1jI;
import kotlinx.coroutines.channels.O5Z56VT6;
import net.one97.paytm.common.entity.vipcashback.CampaignData;
import net.one97.paytm.common.entity.vipcashback.CashbackVoucherListModal;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst implements W7Cnq5 {
    public final String aXYSYCVY;
    public int dUI84;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $offersTag;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX INFO: renamed from: net.one97.paytm.v2.repo.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2084MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ JmXmcSi njNibPNp;

            public C2084MY3jR(JmXmcSi jmXmcSi) {
                this.njNibPNp = jmXmcSi;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkError) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(networkError, "networkError");
                if ((model instanceof p411nc.XbU7b) && YcaGN.rjljd6i(this.njNibPNp)) {
                    Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new net.one97.paytm.vipcashback.helper.XbU7b.MY3jR(model, networkError, i10)));
                }
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                if ((model instanceof p411nc.XbU7b) && YcaGN.rjljd6i(this.njNibPNp)) {
                    Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8(model)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$offersTag = str;
            this.this$0 = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$offersTag, this.this$0, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                CJRCommonNetworkCall cJRCommonNetworkCallIvfTYNl = net.one97.paytm.vipcashback.utils.XbU7b.eszJ2B0a.ivfTYNl(this.$offersTag, new C2084MY3jR(jmXmcSi));
                if (p497q7.Lx1jI.eGN7m5(this.this$0.eszJ2B0a)) {
                    if (YcaGN.rjljd6i(jmXmcSi)) {
                        Lx1jI.rjljd6i(jmXmcSi.eLbhX59K(new net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst()));
                    }
                    if (cJRCommonNetworkCallIvfTYNl != null) {
                        cJRCommonNetworkCallIvfTYNl.performNetworkRequest();
                    }
                } else if (cJRCommonNetworkCallIvfTYNl != null && YcaGN.rjljd6i(jmXmcSi)) {
                    Lx1jI.rjljd6i(jmXmcSi.eLbhX59K(new net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd(cJRCommonNetworkCallIvfTYNl)));
                }
                Function0 function0 = new Function0() { // from class: net.one97.paytm.v2.repo.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
        this.aXYSYCVY = "after_id";
        this.eLbhX59K = "page_number";
        this.zDWsfFRp = "page_size";
        this.ivfTYNl = "offer_tag";
        this.osx7Pl0E = "page_offset";
        this.dUI84 = 1;
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public Object aXYSYCVY(String str, Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(str, this, null));
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd eLbhX59K(String filter, String pageNo) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(pageNo, "pageNo");
        AfGFIA afGFIA = new AfGFIA();
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        String strRjljd6i = net.one97.paytm.vipcashback.utils.XbU7b.MY3jR.rjljd6i(net.one97.paytm.vipcashback.utils.XbU7b.eszJ2B0a, filter, pageNo, false, 4, null);
        if (strRjljd6i == null) {
            strRjljd6i = "";
        }
        commonUtility.yxejkub(methodType, strRjljd6i, CommonMethods.eszJ2B0a.gOqrBax(), new CashbackVoucherListModal(), null, afGFIA, "voucherlist", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd eszJ2B0a(String str, String str2, Boolean bool, String dealIdsList) {
        Intrinsics.checkNotNullParameter(dealIdsList, "dealIdsList");
        return new AfGFIA();
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd ivfTYNl(String str, int i10, int i11) throws UnsupportedEncodingException {
        AfGFIA afGFIA = new AfGFIA();
        String strXAepMXB = Tp.N1vNRFSd.eszJ2B0a.xAepMXB();
        if (!TextUtils.isEmpty(strXAepMXB)) {
            String str2 = strXAepMXB + "?" + this.aXYSYCVY + SFMiYa.EQUAL_TO + i10 + "&" + this.eLbhX59K + SFMiYa.EQUAL_TO + this.dUI84 + "&" + this.zDWsfFRp + "=20&" + this.osx7Pl0E + SFMiYa.EQUAL_TO + i11;
            if (!TextUtils.isEmpty(str)) {
                String str3 = this.ivfTYNl;
                String strEncode = URLEncoder.encode(str, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                str2 = str2 + "&" + str3 + SFMiYa.EQUAL_TO + StringsKt.replace$default(strEncode, ku.XbU7b.ANY_NON_NULL_MARKER, "%20", false, 4, (Object) null);
            }
            CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str2, CommonMethods.eszJ2B0a.gOqrBax(), new CampaignData(), null, afGFIA, "CashbackLanding", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        }
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd zDWsfFRp(String offersTag) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(offersTag, "offersTag");
        AfGFIA afGFIA = new AfGFIA();
        String strTV9jQB5 = Tp.N1vNRFSd.eszJ2B0a.tV9jQB5();
        String strEncode = URLEncoder.encode(offersTag, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, strTV9jQB5 + StringsKt.replace$default(strEncode, ku.XbU7b.ANY_NON_NULL_MARKER, "%20", false, 4, (Object) null), CommonMethods.eszJ2B0a.gOqrBax(), new p411nc.XbU7b(), null, afGFIA, "myvoucherdetails", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }
}
