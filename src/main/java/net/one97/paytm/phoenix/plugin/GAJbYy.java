package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAuthProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GAJbYy extends net.one97.paytm.phoenix.core.AAnYcst implements Si.NUIvmoc {
    public Ei.N1vNRFSd fdmP9GD;
    public boolean gmzPK;
    public Fi.RFQ3AA8 njNibPNp;
    public String vo5p9AUA;
    public int xINpNt2d;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements MY3jR {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Ref.ObjectRef eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef zDWsfFRp;

        public AAnYcst(H5Event h5Event, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = objectRef;
            this.zDWsfFRp = objectRef2;
        }

        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiFailure(IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkResponse networkResponse;
            byte[] bArr;
            NetworkResponse networkResponse2;
            Integer numValueOf = (iJRPaytmDataModel == null || (networkResponse2 = iJRPaytmDataModel.getNetworkResponse()) == null) ? null : Integer.valueOf(networkResponse2.statusCode);
            int i10 = 0;
            String strOptString = "Unable to process your request";
            if (numValueOf == null || numValueOf.intValue() != 400) {
                if ((numValueOf != null && numValueOf.intValue() == 401) || ((numValueOf != null && numValueOf.intValue() == 430) || (numValueOf != null && numValueOf.intValue() == 435))) {
                    strOptString = "Invalid Authorization";
                } else {
                    if (numValueOf != null && numValueOf.intValue() == 530) {
                        strOptString = "Invalid SSO token";
                    } else {
                        if (numValueOf != null && numValueOf.intValue() == 711) {
                            strOptString = "Invalid clientID";
                        } else if (networkCustomError != null && (networkResponse = networkCustomError.networkResponse) != null && (bArr = networkResponse.data) != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                                strOptString = jSONObject.optString("message");
                                if (TextUtils.isEmpty(strOptString)) {
                                    strOptString = jSONObject.optString("responseMessage");
                                }
                                if (jSONObject.has("responseCode")) {
                                    Object obj = jSONObject.get("responseCode");
                                    if (Intrinsics.areEqual(obj, "991")) {
                                        i10 = -8;
                                    } else if (!Intrinsics.areEqual(obj, "430") && !Intrinsics.areEqual(obj, "435")) {
                                        if (!Intrinsics.areEqual(obj, "530")) {
                                            if (!Intrinsics.areEqual(obj, "711")) {
                                                if (Intrinsics.areEqual(obj, "827")) {
                                                    i10 = -5;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (JSONException e10) {
                                e10.getMessage();
                            }
                        }
                        i10 = -6;
                    }
                    i10 = -7;
                }
                i10 = -9;
            }
            Fi.RFQ3AA8 rfq3aa8 = GAJbYy.this.njNibPNp;
            if (rfq3aa8 != null) {
                rfq3aa8.dUI84(this.aXYSYCVY, i10, strOptString);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) throws JSONException {
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof p712xd.Lx1jI)) {
                Fi.RFQ3AA8 rfq3aa8 = GAJbYy.this.njNibPNp;
                if (rfq3aa8 != null) {
                    rfq3aa8.dUI84(this.aXYSYCVY, -9, "Failed to fetch AuthCode");
                    return;
                }
                return;
            }
            p712xd.Lx1jI lx1jI = (p712xd.Lx1jI) iJRPaytmDataModel;
            if ("991".equals(lx1jI.getResponseCode())) {
                Fi.RFQ3AA8 rfq3aa9 = GAJbYy.this.njNibPNp;
                if (rfq3aa9 != null) {
                    rfq3aa9.dUI84(this.aXYSYCVY, -8, "Device Not Verified");
                    return;
                }
                return;
            }
            if ("1503".equals(lx1jI.getResponseCode())) {
                Fi.RFQ3AA8 rfq3aa10 = GAJbYy.this.njNibPNp;
                if (rfq3aa10 != null) {
                    rfq3aa10.dUI84(this.aXYSYCVY, -7, "Invalid token");
                    return;
                }
                return;
            }
            Ref.ObjectRef objectRef = this.eLbhX59K;
            String data = lx1jI.getData();
            T t10 = data;
            if (data == null) {
                t10 = "";
            }
            objectRef.element = t10;
            GAJbYy.this.myMyVU((String) this.eLbhX59K.element, (String) this.zDWsfFRp.element, this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w implements MY3jR {
        public final /* synthetic */ Ref.BooleanRef aXYSYCVY;
        public final /* synthetic */ FragmentActivity eLbhX59K;
        public final /* synthetic */ H5Event zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements net.one97.paytm.phoenix.util.LksRT6.MY3jR {
            public final /* synthetic */ GAJbYy aXYSYCVY;
            public final /* synthetic */ H5Event eLbhX59K;
            public final /* synthetic */ Ref.BooleanRef eszJ2B0a;
            public final /* synthetic */ FragmentActivity zDWsfFRp;

            public AAnYcst(Ref.BooleanRef booleanRef, GAJbYy gAJbYy, H5Event h5Event, FragmentActivity fragmentActivity) {
                this.eszJ2B0a = booleanRef;
                this.aXYSYCVY = gAJbYy;
                this.eLbhX59K = h5Event;
                this.zDWsfFRp = fragmentActivity;
            }

            @Override // net.one97.paytm.phoenix.util.LksRT6.MY3jR
            public void aXYSYCVY(boolean z10) {
                net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
                net.one97.paytm.phoenix.util.LksRT6.eszJ2B0a.aXYSYCVY(null);
                this.eszJ2B0a.element = false;
                if (!z10) {
                    Fi.RFQ3AA8 rfq3aa8 = this.aXYSYCVY.njNibPNp;
                    if (rfq3aa8 != null) {
                        rfq3aa8.dUI84(this.eLbhX59K, -1, "User denied consent");
                        return;
                    }
                    return;
                }
                this.aXYSYCVY.gmzPK = z10;
                Pi.MY3jR archServiceProviderImpl = this.aXYSYCVY.getArchServiceProviderImpl();
                if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
                    mY3jRDUI84.rJCQt16(false);
                }
                this.aXYSYCVY.f4bPf(this.eLbhX59K, this.zDWsfFRp);
            }

            @Override // net.one97.paytm.phoenix.util.LksRT6.MY3jR
            public void eLbhX59K() {
                this.eszJ2B0a.element = false;
            }

            @Override // net.one97.paytm.phoenix.util.LksRT6.MY3jR
            public void eszJ2B0a(String str, Si.NUIvmoc nUIvmoc) throws JSONException {
                this.aXYSYCVY.sendCustomErrorMessage(this.eLbhX59K, Fi.AAnYcst.UNKNOWN_ERROR, "Login Skipped");
            }

            @Override // net.one97.paytm.phoenix.util.LksRT6.MY3jR
            public void zDWsfFRp() {
                Pi.MY3jR archServiceProviderImpl;
                Activity activity;
                H5Event h5Event = this.eLbhX59K;
                if (h5Event == null || (archServiceProviderImpl = this.aXYSYCVY.getArchServiceProviderImpl()) == null || (activity = h5Event.getActivity()) == null) {
                    return;
                }
                Si.VI3TfJlk.eszJ2B0a.eLbhX59K(h5Event, activity, archServiceProviderImpl);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ FragmentActivity $activity;
            final /* synthetic */ String $appUniqueId;
            final /* synthetic */ JSONObject $data;
            int label;
            final /* synthetic */ GAJbYy this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(FragmentActivity fragmentActivity, GAJbYy gAJbYy, JSONObject jSONObject, String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$activity = fragmentActivity;
                this.this$0 = gAJbYy;
                this.$data = jSONObject;
                this.$appUniqueId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$activity, this.this$0, this.$data, this.$appUniqueId, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FragmentManager supportFragmentManager;
                Oi.MY3jR mY3jRQ1ORKN;
                net.one97.paytm.phoenix.fragmented.Db8eU7XV db8eU7XVJZtQfzH;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$activity.isFinishing() || this.$activity.isDestroyed() || this.$activity.getSupportFragmentManager().tV9jQB5()) {
                    return Unit.INSTANCE;
                }
                Pi.MY3jR archServiceProviderImpl = this.this$0.getArchServiceProviderImpl();
                if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (db8eU7XVJZtQfzH = mY3jRQ1ORKN.jZtQfzH()) == null || (supportFragmentManager = db8eU7XVJZtQfzH.getChildFragmentManager()) == null) {
                    supportFragmentManager = this.$activity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                }
                if (supportFragmentManager.ixFdeR()) {
                    return Unit.INSTANCE;
                }
                Ei.N1vNRFSd n1vNRFSdEszJ2B0a = Ei.N1vNRFSd.INSTANCE.eszJ2B0a(this.$data, this.$appUniqueId);
                n1vNRFSdEszJ2B0a.egPsQi(this.this$0.njNibPNp);
                n1vNRFSdEszJ2B0a.show(supportFragmentManager, n1vNRFSdEszJ2B0a.getTag());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w(Ref.BooleanRef booleanRef, FragmentActivity fragmentActivity, H5Event h5Event) {
            this.aXYSYCVY = booleanRef;
            this.eLbhX59K = fragmentActivity;
            this.zDWsfFRp = h5Event;
        }

        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiFailure(IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            GAJbYy.this.eImdmIyv(networkCustomError, this.zDWsfFRp, this.eLbhX59K);
        }

        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) throws JSONException, UnsupportedEncodingException {
            String strFk0tr;
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof Vi.LNd998w)) {
                return;
            }
            Object objOpt = new JSONObject(((Vi.LNd998w) iJRPaytmDataModel).getResponseRaw()).opt("response");
            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject = (JSONObject) objOpt;
            boolean zOptBoolean = jSONObject.optBoolean("consentRequired");
            boolean zOptBoolean2 = jSONObject.optBoolean("consentGiven");
            if (!zOptBoolean || zOptBoolean2) {
                GAJbYy.this.eTQUrp(this.zDWsfFRp, this.eLbhX59K);
                return;
            }
            String string = jSONObject.toString();
            if (string == null || string.length() == 0) {
                return;
            }
            Yi.O5Z56VT6.MY3jR containerData = GAJbYy.this.getContainerData();
            String str = (containerData == null || (strFk0tr = containerData.fk0tr()) == null) ? "" : strFk0tr;
            AAnYcst aAnYcst = new AAnYcst(this.aXYSYCVY, GAJbYy.this, this.zDWsfFRp, this.eLbhX59K);
            Ref.BooleanRef booleanRef = this.aXYSYCVY;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            net.one97.paytm.phoenix.util.Db8eU7XV db8eU7XV = net.one97.paytm.phoenix.util.Db8eU7XV.eszJ2B0a;
            db8eU7XV.oZ7qYn(false);
            db8eU7XV.dUI84(false);
            db8eU7XV.osx7Pl0E(false);
            net.one97.paytm.phoenix.util.QChIE25g.MY3jR mY3jR = net.one97.paytm.phoenix.util.QChIE25g.eszJ2B0a;
            mY3jR.q1ORKN(false);
            mY3jR.rjljd6i(false);
            mY3jR.uTIfLNK0("");
            mY3jR.zPJpxWz("");
            mY3jR.qLLw0g("");
            net.one97.paytm.phoenix.util.LksRT6.eszJ2B0a.aXYSYCVY(aAnYcst);
            androidx.lifecycle.IMpOqqn.eszJ2B0a(this.eLbhX59K).eLbhX59K(new MY3jR(this.eLbhX59K, GAJbYy.this, jSONObject, str, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface MY3jR {
        void onApiFailure(IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError);

        void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements MY3jR {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ FragmentActivity eLbhX59K;

        public N1vNRFSd(H5Event h5Event, FragmentActivity fragmentActivity) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = fragmentActivity;
        }

        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiFailure(IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            GAJbYy.this.eImdmIyv(networkCustomError, this.aXYSYCVY, this.eLbhX59K);
        }

        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) throws JSONException {
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof p712xd.HicDZW)) {
                Fi.RFQ3AA8 rfq3aa8 = GAJbYy.this.njNibPNp;
                if (rfq3aa8 != null) {
                    rfq3aa8.dUI84(this.aXYSYCVY, -14, "Failed to fetch OpenID");
                    return;
                }
                return;
            }
            GAJbYy gAJbYy = GAJbYy.this;
            String openId = ((p712xd.HicDZW) iJRPaytmDataModel).getResponse().getOpenId();
            Intrinsics.checkNotNullExpressionValue(openId, "getOpenId(...)");
            gAJbYy.addDataInResult("openId", openId);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(GAJbYy.this, this.aXYSYCVY, null, false, 6, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements MY3jR {
        public final /* synthetic */ GAJbYy aXYSYCVY;
        public final /* synthetic */ Ref.ObjectRef eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;
        public final /* synthetic */ FragmentActivity ivfTYNl;
        public final /* synthetic */ H5Event zDWsfFRp;

        public RFQ3AA8(Ref.ObjectRef objectRef, GAJbYy gAJbYy, Ref.ObjectRef objectRef2, H5Event h5Event, FragmentActivity fragmentActivity) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = gAJbYy;
            this.eLbhX59K = objectRef2;
            this.zDWsfFRp = h5Event;
            this.ivfTYNl = fragmentActivity;
        }

        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiFailure(IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.aXYSYCVY.eImdmIyv(networkCustomError, this.zDWsfFRp, this.ivfTYNl);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0016  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) throws JSONException {
            T t10;
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof p712xd.HicDZW)) {
                Fi.RFQ3AA8 rfq3aa8 = this.aXYSYCVY.njNibPNp;
                if (rfq3aa8 != null) {
                    rfq3aa8.dUI84(this.zDWsfFRp, -14, "Failed to fetch OpenID");
                    return;
                }
                return;
            }
            Ref.ObjectRef objectRef = this.eszJ2B0a;
            p712xd.JQAVH response = ((p712xd.HicDZW) iJRPaytmDataModel).getResponse();
            if (response != null) {
                String openId = response.getOpenId();
                t10 = openId;
                if (openId == null) {
                    t10 = "";
                }
            } else {
                t10 = "";
            }
            objectRef.element = t10;
            this.aXYSYCVY.myMyVU((String) this.eLbhX59K.element, (String) this.eszJ2B0a.element, this.zDWsfFRp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class W7Cnq5 implements MY3jR {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ FragmentActivity eLbhX59K;

        public W7Cnq5(H5Event h5Event, FragmentActivity fragmentActivity) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = fragmentActivity;
        }

        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiFailure(IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            GAJbYy.this.eImdmIyv(networkCustomError, this.aXYSYCVY, this.eLbhX59K);
        }

        @Override // net.one97.paytm.phoenix.plugin.GAJbYy.MY3jR
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) throws JSONException, UnsupportedEncodingException {
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof p654vd.MY3jR)) {
                Fi.RFQ3AA8 rfq3aa8 = GAJbYy.this.njNibPNp;
                if (rfq3aa8 != null) {
                    rfq3aa8.dUI84(this.aXYSYCVY, -5, "Failed to save consent");
                    return;
                }
                return;
            }
            if (GAJbYy.this.gmzPK) {
                GAJbYy.this.eTQUrp(this.aXYSYCVY, this.eLbhX59K);
                return;
            }
            Fi.RFQ3AA8 rfq3aa9 = GAJbYy.this.njNibPNp;
            if (rfq3aa9 != null) {
                rfq3aa9.dUI84(this.aXYSYCVY, -1, "User denied consent");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b implements PaytmCommonApiListener {
        public final /* synthetic */ MY3jR njNibPNp;

        public XbU7b(MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.njNibPNp.onApiFailure(iJRPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            this.njNibPNp.onApiSuccess(iJRPaytmDataModel);
        }
    }

    public GAJbYy() {
        super("paytmFetchAuthCode", "paytmFetchOpenId");
        this.zYD7SXW6 = "clientID not passed";
    }

    public static final void d3penA(GAJbYy gAJbYy, H5Event h5Event, FragmentActivity fragmentActivity, Observable observable, Object obj) {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            Fi.RFQ3AA8 rfq3aa8 = gAJbYy.njNibPNp;
            if (rfq3aa8 != null) {
                rfq3aa8.dUI84(h5Event, -2, "user login failed");
            }
        } else {
            gAJbYy.c1pvtY(h5Event, fragmentActivity);
        }
        Pi.MY3jR archServiceProviderImpl = gAJbYy.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) == null) {
            return;
        }
        observableZDWsfFRp.deleteObservers();
    }

    public static /* synthetic */ void egsKh(GAJbYy gAJbYy, Context context, String str, CJRCommonNetworkCall.MethodType methodType, HashMap map, HashMap map2, IJRPaytmDataModel iJRPaytmDataModel, MY3jR mY3jR, String str2, Boolean bool, int i10, Object obj) {
        gAJbYy.z3luKc(context, str, methodType, map, map2, iJRPaytmDataModel, mY3jR, (i10 & 128) != 0 ? null : str2, (i10 & 256) != 0 ? Boolean.TRUE : bool);
    }

    public static final void ydGaB1bU(p497q7.JmXmcSi jmXmcSi, FragmentActivity fragmentActivity, View view) {
        jmXmcSi.cancel();
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, fragmentActivity, "paytmmp://login?screen=signOutLogin", null, null, 8, null);
    }

    public final void c1pvtY(H5Event h5Event, FragmentActivity fragmentActivity) {
        String bridgeName = h5Event.getBridgeName();
        if (Intrinsics.areEqual(bridgeName, "paytmFetchAuthCode")) {
            wtGiK9b(h5Event, fragmentActivity);
        } else if (Intrinsics.areEqual(bridgeName, "paytmFetchOpenId")) {
            jdF33N(h5Event, fragmentActivity);
        }
    }

    public final void ceTXybVl(final H5Event h5Event, final FragmentActivity fragmentActivity) throws JSONException {
        Pi.MY3jR archServiceProviderImpl;
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAuthProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAuthProvider phoenixAuthProvider = (PhoenixAuthProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAuthProvider == null) {
            sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'PhoenixAuthProvider'");
            return;
        }
        Intent intentLogin = phoenixAuthProvider.login(fragmentActivity, null);
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) != null && (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) != null) {
            observableZDWsfFRp.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.LV4CzgpJ
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) {
                    GAJbYy.d3penA(this.eszJ2B0a, h5Event, fragmentActivity, observable, obj);
                }
            });
        }
        if (intentLogin == null || (archServiceProviderImpl = getArchServiceProviderImpl()) == null || (mY3jREszJ2B0a = archServiceProviderImpl.eszJ2B0a()) == null) {
            return;
        }
        mY3jREszJ2B0a.yxejkub(intentLogin, 567, "paytmLogin");
    }

    public final void eImdmIyv(NetworkCustomError networkCustomError, H5Event h5Event, FragmentActivity fragmentActivity) {
        Fi.RFQ3AA8 rfq3aa8;
        NetworkResponse networkResponse;
        byte[] bArr;
        int i10 = 0;
        String strOptString = "Unable to process your request";
        if (networkCustomError != null && (networkResponse = networkCustomError.networkResponse) != null && (bArr = networkResponse.data) != null) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                strOptString = jSONObject.optString("message");
                if (jSONObject.has("code")) {
                    Object obj = jSONObject.get("code");
                    if (Intrinsics.areEqual(obj, "ER_4500")) {
                        i10 = -12;
                    } else if (Intrinsics.areEqual(obj, "ER_4501")) {
                        Ei.N1vNRFSd n1vNRFSd = this.fdmP9GD;
                        if (n1vNRFSd != null) {
                            n1vNRFSd.dismiss();
                        }
                        int i11 = this.xINpNt2d;
                        if (i11 <= 0) {
                            this.xINpNt2d = i11 + 1;
                            Si.VI3TfJlk vI3TfJlk = Si.VI3TfJlk.eszJ2B0a;
                            vI3TfJlk.ivfTYNl(this);
                            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
                            if (archServiceProviderImpl != null) {
                                vI3TfJlk.eLbhX59K(h5Event, fragmentActivity, archServiceProviderImpl);
                            }
                        } else if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
                            sgXstV(fragmentActivity);
                        }
                        i10 = -13;
                    } else if (Intrinsics.areEqual(obj, "ER_4003")) {
                        i10 = -15;
                    } else if (Intrinsics.areEqual(obj, "ER_4002")) {
                        i10 = -16;
                    } else if (Intrinsics.areEqual(obj, "ER_5009")) {
                        i10 = -17;
                    } else if (Intrinsics.areEqual(obj, "ER_5005")) {
                        i10 = -18;
                    }
                }
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        if (i10 == -13 || (rfq3aa8 = this.njNibPNp) == null) {
            return;
        }
        rfq3aa8.dUI84(h5Event, i10, strOptString);
    }

    public final void eTQUrp(H5Event h5Event, FragmentActivity fragmentActivity) throws JSONException, UnsupportedEncodingException {
        String bridgeName = h5Event.getBridgeName();
        if (Intrinsics.areEqual(bridgeName, "paytmFetchAuthCode")) {
            mK94T(h5Event, fragmentActivity);
        } else if (Intrinsics.areEqual(bridgeName, "paytmFetchOpenId")) {
            jdF33N(h5Event, fragmentActivity);
        }
    }

    public final void f4bPf(H5Event h5Event, FragmentActivity fragmentActivity) {
        HashMap map = new HashMap();
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(fragmentActivity));
        String str = this.vo5p9AUA;
        Intrinsics.checkNotNull(str);
        map.put("client_id", str);
        String string = new JSONObject().put("consent", this.gmzPK).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        egsKh(this, fragmentActivity, net.one97.paytm.phoenix.util.SFMiYa.eszJ2B0a.qLLw0g(), CJRCommonNetworkCall.MethodType.POST, map, null, new p654vd.MY3jR(), new W7Cnq5(h5Event, fragmentActivity), string, null, 256, null);
    }

    public final void fk0tr(H5Event h5Event, FragmentActivity fragmentActivity) throws JSONException {
        Fi.RFQ3AA8 rfq3aa8;
        JSONObject params = h5Event.getParams();
        String string = params != null ? params.getString("clientId") : null;
        this.vo5p9AUA = string;
        if ((string == null || string.length() == 0) && (rfq3aa8 = this.njNibPNp) != null) {
            rfq3aa8.dUI84(h5Event, 2, this.zYD7SXW6);
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(fragmentActivity);
        if (strZDWsfFRp == null || strZDWsfFRp.length() == 0) {
            ceTXybVl(h5Event, fragmentActivity);
        } else {
            c1pvtY(h5Event, fragmentActivity);
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        this.xINpNt2d = 0;
        if (!isValidParam(event)) {
            return true;
        }
        this.njNibPNp = bridgeContext;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return false;
        }
        fk0tr(event, containerActivity);
        return true;
    }

    public final void jdF33N(H5Event h5Event, FragmentActivity fragmentActivity) {
        JSONObject params = h5Event.getParams();
        String string = params != null ? params.getString("clientId") : null;
        if (!TextUtils.isEmpty(string)) {
            nyeBEo(fragmentActivity, string, new N1vNRFSd(h5Event, fragmentActivity));
            return;
        }
        Fi.RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8 != null) {
            rfq3aa8.dUI84(h5Event, 2, this.zYD7SXW6);
        }
    }

    @Override // Si.NUIvmoc
    public void lJEvO(H5Event event, Activity activity, Pi.MY3jR mY3jR) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof FragmentActivity ? (FragmentActivity) activity : null) != null) {
            fk0tr(event, (FragmentActivity) activity);
        }
    }

    public final void mK94T(H5Event h5Event, FragmentActivity fragmentActivity) throws JSONException, UnsupportedEncodingException {
        String str;
        PackageInfo packageInfo;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        JSONObject params = h5Event.getParams();
        String string = params != null ? params.getString("clientId") : null;
        if (TextUtils.isEmpty(string)) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.zYD7SXW6);
            return;
        }
        if (!p497q7.Lx1jI.eGN7m5(fragmentActivity)) {
            sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "Message empty!");
            return;
        }
        String strIQPti = GTMLoader.pGHyP().iQPti();
        if (strIQPti == null || strIQPti.length() == 0) {
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "trust login url empty");
            return;
        }
        HashMap map = new HashMap();
        map.put("Authorization", "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=");
        map.put("sessionToken", p497q7.VVpVRy.zDWsfFRp(fragmentActivity));
        map.put("reqClientId", string);
        map.put("Content-Type", "application/x-www-form-urlencoded");
        HashMap map2 = new HashMap();
        String strAB0u11 = p497q7.Lx1jI.aB0u11(fragmentActivity);
        if (strAB0u11 == null) {
            strAB0u11 = "";
        }
        map2.put("deviceIdentifier", strAB0u11);
        map2.put("playStore", String.valueOf(p497q7.Bv3FS.q1ORKN(fragmentActivity)));
        map2.put("client", "androidapp");
        PackageManager packageManager = fragmentActivity.getPackageManager();
        if (packageManager == null || (packageInfo = packageManager.getPackageInfo(fragmentActivity.getPackageName(), 0)) == null || (str = packageInfo.versionName) == null) {
            str = "";
        }
        map2.put("version", str);
        map2.put("osVersion", Build.VERSION.RELEASE);
        String strMyMyVU = p497q7.Lx1jI.myMyVU(fragmentActivity);
        if (strMyMyVU == null) {
            strMyMyVU = "";
        }
        map2.put("language", strMyMyVU);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String strEncode = URLEncoder.encode(StringsKt.replace$default(MODEL, " ", "_", false, 4, (Object) null), "UTF-8");
        if (strEncode == null) {
            strEncode = "";
        }
        map2.put(PayUtility.DEVICE_NAME, strEncode);
        String strH50zL1N = p497q7.Lx1jI.h50zL1N(fragmentActivity);
        if (strH50zL1N == null) {
            strH50zL1N = "";
        }
        map2.put(SDKConstants.LATITUDE, strH50zL1N);
        String strSxIF4R1 = p497q7.Lx1jI.sxIF4R1(fragmentActivity);
        map2.put("long", strSxIF4R1 != null ? strSxIF4R1 : "");
        map2.put("child_site_id", "1");
        map2.put("site_id", "1");
        String strIQPti2 = GTMLoader.pGHyP().iQPti();
        Intrinsics.checkNotNullExpressionValue(strIQPti2, "getH5TrustLoginUrl(...)");
        egsKh(this, fragmentActivity, strIQPti2, CJRCommonNetworkCall.MethodType.POST, map, map2, new p712xd.Lx1jI(), new AAnYcst(h5Event, objectRef, objectRef2), null, null, 384, null);
        nyeBEo(fragmentActivity, string, new RFQ3AA8(objectRef2, this, objectRef, h5Event, fragmentActivity));
    }

    public final void myMyVU(String str, String str2, H5Event h5Event) throws JSONException {
        if (str == null || str2 == null) {
            return;
        }
        addDataInResult("authId", str);
        addDataInResult("openId", str2);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
    }

    public final void nyeBEo(FragmentActivity fragmentActivity, String str, MY3jR mY3jR) {
        HashMap map = new HashMap();
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(fragmentActivity));
        map.put("client_id", str);
        map.put("Content-Type", "application/json");
        egsKh(this, fragmentActivity, net.one97.paytm.phoenix.util.SFMiYa.eszJ2B0a.rjljd6i(), CJRCommonNetworkCall.MethodType.GET, map, null, new p712xd.HicDZW(), mY3jR, null, null, 384, null);
    }

    public final void sgXstV(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        net.one97.paytm.phoenix.util.LksRT6.MY3jR mY3jREszJ2B0a = net.one97.paytm.phoenix.util.LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.eLbhX59K();
        }
        p227hc.LNd998w.rtsRj(activity, false);
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(activity);
        jmXmcSi.setTitle(activity.getResources().getString(R.string.jr_h5_sessionTimeOutTitle));
        jmXmcSi.zDWsfFRp(activity.getResources().getString(R.string.jr_h5_sessionTimeOutMessage));
        jmXmcSi.setCancelable(false);
        jmXmcSi.eLbhX59K(-3, activity.getResources().getString(R.string.jr_h5_OK), new View.OnClickListener() { // from class: net.one97.paytm.phoenix.plugin.SiyNFU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GAJbYy.ydGaB1bU(jmXmcSi, activity, view);
            }
        });
        jmXmcSi.show();
    }

    @Override // Si.NUIvmoc
    public void um2Aw(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        net.one97.paytm.phoenix.util.LksRT6.MY3jR mY3jREszJ2B0a = net.one97.paytm.phoenix.util.LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.eszJ2B0a("SkipLogin", this);
        }
    }

    public final void wtGiK9b(H5Event h5Event, FragmentActivity fragmentActivity) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (TextUtils.isEmpty(this.vo5p9AUA)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(fragmentActivity));
        String str = this.vo5p9AUA;
        Intrinsics.checkNotNull(str);
        map.put("client_id", str);
        p497q7.BgOcqi.eLbhX59K(h5Event.getActivity());
        HashMap map2 = new HashMap();
        map2.put("locale=", SDKConstants.GA_LABEL_ENG_LANG);
        z3luKc(fragmentActivity, net.one97.paytm.phoenix.util.SFMiYa.eszJ2B0a.eLbhX59K(), CJRCommonNetworkCall.MethodType.GET, map, map2, new Vi.LNd998w(), new LNd998w(booleanRef, fragmentActivity, h5Event), null, Boolean.FALSE);
    }

    public final void z3luKc(Context context, String str, CJRCommonNetworkCall.MethodType methodType, HashMap map, HashMap map2, IJRPaytmDataModel iJRPaytmDataModel, MY3jR mY3jR, String str2, Boolean bool) {
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(context, str, new XbU7b(mY3jR), map, map2, methodType, str2, iJRPaytmDataModel, CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        if (bool == null || bool.booleanValue()) {
            cJRCommonNetworkCallAXYSYCVY.setDefaultParamsNeeded(true);
        } else {
            cJRCommonNetworkCallAXYSYCVY.setDefaultParamsNeeded(false);
        }
        cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
    }
}
